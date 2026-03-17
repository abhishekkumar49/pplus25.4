package com.csc.fsg.life.rest.am.security;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import com.csc.fsg.life.rest.am.authentication.AmAuthnService;
import com.csc.fsg.life.rest.am.config.AmConfig;
import com.csc.fsg.life.rest.am.model.AmAuthnResponse;
import com.csc.fsg.life.rest.am.model.AmAuthzQuery;
import com.csc.fsg.life.rest.am.model.AmAuthzResponse;
import com.csc.fsg.life.rest.am.model.AmTokenValidationResponse;
import com.csc.fsg.life.rest.am.model.AmUserProfileResponse;
import com.csc.fsg.life.rest.config.CustomPropertyManager;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.UnauthorizedException;
import com.csc.fsg.life.rest.security.SecurityInput;
import com.csc.fsg.life.rest.security.SecurityOutput;
import com.csc.fsg.life.rest.security.SecurityService;
import com.csc.fsg.life.rest.security.UserProfile;

/* Modifications: ENH1286, T0243, T0260 */

@Service("amService")
@Profile("openam")
public class AmService
	extends AmAuthnService
	implements SecurityService<AmAuthzResponse[], AmAuthzQuery>
{
	static private final String ENDPOINT_USERS = "/users";
	static private final String ENDPOINT_POLICIES = "/policies";
	static private final String ACTION_VALIDATE_TOKEN = ENDPOINT_SESSIONS + "?_action=validate";
	static private final String ACTION_EVAL_AUTHORITY = ENDPOINT_POLICIES + "?_action=evaluate";

	static private String authToken = null;

	@Autowired
	private CustomPropertyManager propManager = null;

	private AmSecurityConfig securityConfig = null;
	private AmConfig amConfig = null;

	@Autowired
	private void setSecurityConfig(AmSecurityConfig securityConfig)
	{
		this.securityConfig = securityConfig;
		this.amConfig = securityConfig.getAmConfig();
	}

	public UserProfile validateToken(String authToken)
	{
		UserProfile userProfile = new UserProfile();
		
		if (!securityConfig.isSecurityEnabled()) {
			
			userProfile.setUsername(securityConfig.getAnonymousUserProfile().getUsername());
			return userProfile;
		}

		if (!StringUtils.hasText(authToken))
			throw new UnauthorizedException();

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
		headers.set(HEADER_ACCEPT_API_VERSION, authnConfig.getAmApiVersionHeaderForEndpoint(ENDPOINT_SESSIONS));
		headers.set(amConfig.getAmAuthTokenHeaderName(), authToken);

		for (Map.Entry<String, String> standardHeader : amConfig.getAmStandardHeaders().entrySet())
			headers.set(standardHeader.getKey(), standardHeader.getValue());

		StringBuilder buf = new StringBuilder();
		buf.append(amConfig.getAmUrlBase());
		buf.append(ACTION_VALIDATE_TOKEN);
		String url = buf.toString();

		HttpEntity<String> entity = new HttpEntity<>(headers);
		RestTemplate restTemplate = new RestTemplate();

		ResponseEntity<AmTokenValidationResponse> httpResponse = restTemplate.exchange(url, HttpMethod.POST, entity, AmTokenValidationResponse.class);
		AmTokenValidationResponse validationResponse = httpResponse.getBody();
		if (!validationResponse.isValid())
			throw new UnauthorizedException();
		userProfile.setUsername(validationResponse.getUid());
		return userProfile;
		//return new AmUserProfile(validationResponse.getUid(), null);
	}

	@SuppressWarnings("unchecked")
	public UserProfile getLdapProfile(String authToken, String userId)
	{
		UserProfile userProfile = new UserProfile();
		if (!securityConfig.isSecurityEnabled()){
			
			userProfile.setUsername(securityConfig.getAnonymousUserProfile().getUsername());
			return userProfile;
		}

		if (!StringUtils.hasText(authToken))
			throw new UnauthorizedException();

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
		headers.set(HEADER_ACCEPT_API_VERSION, authnConfig.getAmApiVersionHeaderForEndpoint(ENDPOINT_USERS));
		headers.set(amConfig.getAmAuthTokenHeaderName(), authToken);

		for (Map.Entry<String, String> standardHeader : amConfig.getAmStandardHeaders().entrySet())
			headers.set(standardHeader.getKey(), standardHeader.getValue());

		StringBuilder buf = new StringBuilder();
		buf.append(amConfig.getAmUrlBase());
		buf.append(ENDPOINT_USERS);
		buf.append('/');
		buf.append(userId);
		String url = buf.toString();

		HttpEntity<String> entity = new HttpEntity<>(headers);
		RestTemplate restTemplate = new RestTemplate();

		// Response is deserialized to JSONObject, rather than directly
		// to AmUserProfileResponse, in order to provide complete freedom in
		// choice of an existing property to be used for Party ID, if a client
		// should choose not to create a custom LDAP property dedicated
		// to Party ID.
		ResponseEntity<JSONObject> httpResponse = restTemplate.exchange(url, HttpMethod.GET, entity, JSONObject.class);
		JSONObject jsonProfile = httpResponse.getBody();

		AmUserProfileResponse profile = new AmUserProfileResponse();
		profile.setUsername((String) jsonProfile.get("username"));
		profile.setRealm((String) jsonProfile.get("realm"));
		profile.setPartyid((List<String>) jsonProfile.get("partyid"));

		if (amConfig.isAltUserIdMappingEnabled()) {
			String partyId = amConfig.getAltUserIdMapping().get(userId);
			profile.setPartyid(Arrays.asList(partyId));
		}
		else {
			String userIdAttrName = amConfig.getUserIdAttributeName();
			if (StringUtils.hasText(userIdAttrName)) {
				List<String> partyId = (List<String>) jsonProfile.get(userIdAttrName);
				profile.setPartyid(partyId);
			}
		}
		if (profile != null) {
			userProfile.setUsername(profile.getUserName()) ;
			List<String> pid = profile.getPartyid();
			if (!CollectionUtils.isEmpty(pid))
				userProfile.setPartyId(pid.get(0));
		}
		return userProfile;
	}
	
	@Override
	public SecurityOutput<AmAuthzResponse[]> evaluateAuthorization(SecurityInput<AmAuthzQuery> input)
	{
		AmAuthzQuery query = (AmAuthzQuery)input.getData();
		try {
			return evaluateAuthorization(query, authToken);
		}
		catch (InvalidAdminTokenException e) {
			authToken = createAdminToken();
			return evaluateAuthorization(query, authToken);
		}
	}

	private SecurityOutput<AmAuthzResponse[]> evaluateAuthorization(AmAuthzQuery query, String token)
	{
		if (token == null)
			throw new InvalidAdminTokenException();

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
		headers.set(HEADER_ACCEPT_API_VERSION, authnConfig.getAmApiVersionHeaderForEndpoint(ENDPOINT_POLICIES));
		headers.set(amConfig.getAmAuthTokenHeaderName(), token);		
		query.setApplication(amConfig.getAuthnConfig().getPolicySetName());
		HttpEntity<AmAuthzQuery> entity = new HttpEntity<>(query, headers);
		RestTemplate restTemplate = new RestTemplate();

		/*
		 * for (Map.Entry<String, String> standardHeader :
		 * amConfig.getAmStandardHeaders().entrySet())
		 * headers.set(standardHeader.getKey(), standardHeader.getValue());
		 */
		StringBuilder buf = new StringBuilder();
		buf.append(amConfig.getAmUrlBase());
		buf.append(ACTION_EVAL_AUTHORITY);
		String url = buf.toString();

		try {
			ResponseEntity<AmAuthzResponse[]> httpResponse = restTemplate.exchange(url, HttpMethod.POST, entity, AmAuthzResponse[].class);
			return new SecurityOutput<AmAuthzResponse[]>(httpResponse.getBody());
		}
		catch (HttpClientErrorException e) {
			if (e.getStatusCode() == HttpStatus.UNAUTHORIZED)
				throw new InvalidAdminTokenException();
			else if (e.getStatusCode() == HttpStatus.FORBIDDEN)
				throw new InternalServerErrorException("Authorized User is not permitted to evaluate OpenAM Authorization Policies");
			else
				throw e;
		}
	}

	private String createAdminToken()
	{
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
		headers.set(HEADER_USER_NAME, propManager.getOpenAmAuthUsername());
		headers.set(HEADER_PASSWORD, propManager.getOpenAmAuthPassword());
		headers.set(HEADER_ACCEPT_API_VERSION, authnConfig.getAmApiVersionHeaderForEndpoint(ENDPOINT_AUTHENTICATE));

		for (Map.Entry<String, String> standardHeader : authnConfig.getAmStandardHeaders().entrySet())
			headers.set(standardHeader.getKey(), standardHeader.getValue());

		StringBuilder buf = new StringBuilder();
		buf.append(authnConfig.getAmUrlBase());
		buf.append(ENDPOINT_AUTHENTICATE);
		String url = buf.toString();

		try {
			HttpEntity<String> entity = new HttpEntity<>(headers);
			RestTemplate restTemplate = new RestTemplate();

			ResponseEntity<AmAuthnResponse> httpResponse = restTemplate.exchange(url, HttpMethod.POST, entity, AmAuthnResponse.class);
			AmAuthnResponse authenticationResponse = httpResponse.getBody();
			return authenticationResponse.getTokenId();
		}
		catch (HttpStatusCodeException e) {
			if (e.getStatusCode() == HttpStatus.UNAUTHORIZED)
				throw new InternalServerErrorException("Invalid Authorized User Credentials");
			else
				throw e;
		}
	}
	
	@Override
	public boolean isLdapProfileSupported()  {
		return true;
	}
}