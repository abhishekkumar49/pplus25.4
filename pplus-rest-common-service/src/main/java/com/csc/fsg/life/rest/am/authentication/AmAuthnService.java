package com.csc.fsg.life.rest.am.authentication;

import java.util.Arrays;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import com.csc.fsg.life.rest.am.config.AmAuthnConfig;
import com.csc.fsg.life.rest.exception.UnauthorizedException;
import com.csc.fsg.life.rest.security.AuthenticationService;
import com.csc.fsg.life.rest.security.AuthnResponse;

/* Modifications: ENH1286, T0243, T0260 */

@Service("amAuthnService")
public class AmAuthnService
	implements AuthenticationService
{
	static protected final String HEADER_USER_NAME = "X-OpenAM-Username";
	static protected final String HEADER_PASSWORD = "X-OpenAM-Password";

	static protected final String ENDPOINT_SESSIONS = "/sessions";
	static protected final String ENDPOINT_AUTHENTICATE = "/authenticate";
	static protected final String ACTION_LOGOUT = ENDPOINT_SESSIONS + "?_action=logout";

	static protected final String HEADER_ACCEPT_API_VERSION = "Accept-API-Version";

	@Autowired
	protected AmAuthnConfig authnConfig = null;

	public AuthnResponse login(String userName, String password)
	{
		if (!StringUtils.hasText(userName))
			throw new UnauthorizedException();
		if (!StringUtils.hasText(password))
			throw new UnauthorizedException();

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
		headers.set(HEADER_USER_NAME, userName);
		headers.set(HEADER_PASSWORD, password);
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

			ResponseEntity<AuthnResponse> httpResponse = restTemplate.exchange(url, HttpMethod.POST, entity, AuthnResponse.class);
			AuthnResponse authenticationResponse = httpResponse.getBody();
			return authenticationResponse;
		}
		catch (HttpStatusCodeException e) {
			if (e.getStatusCode() == HttpStatus.UNAUTHORIZED)
				throw new UnauthorizedException();
			else
				throw e;
		}
	}

	public void logout(String authToken)
	{
		if (!StringUtils.hasText(authToken))
			throw new UnauthorizedException();

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
		headers.set(authnConfig.getAmAuthTokenHeaderName(), authToken);
		headers.set(HEADER_ACCEPT_API_VERSION, authnConfig.getAmApiVersionHeaderForEndpoint(ENDPOINT_SESSIONS));

		for (Map.Entry<String, String> standardHeader : authnConfig.getAmStandardHeaders().entrySet())
			headers.set(standardHeader.getKey(), standardHeader.getValue());

		StringBuilder buf = new StringBuilder();
		buf.append(authnConfig.getAmUrlBase());
		buf.append(ACTION_LOGOUT);
		String url = buf.toString();

		try {
			HttpEntity<String> entity = new HttpEntity<>(headers);
			RestTemplate restTemplate = new RestTemplate();
			restTemplate.exchange(url, HttpMethod.POST, entity, Void.class);
		}
		catch (HttpStatusCodeException e) {
			if (e.getStatusCode() == HttpStatus.UNAUTHORIZED)
				throw new UnauthorizedException();
			else
				throw e;
		}
	}
}