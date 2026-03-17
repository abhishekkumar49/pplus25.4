package com.csc.fsg.life.rest.cognito.security;

import java.net.MalformedURLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.cognito.authorization.CognitoTokenHelper;
import com.csc.fsg.life.cognito.exception.InvalidCognitoTokenException;
import com.csc.fsg.life.rest.cognito.authentication.CognitoAuthnService;
import com.csc.fsg.life.rest.exception.UnauthorizedException;
import com.csc.fsg.life.rest.security.SecurityConfig;
import com.csc.fsg.life.rest.security.SecurityService;
import com.csc.fsg.life.rest.security.UserProfile;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.proc.BadJOSEException;
import com.nimbusds.jwt.JWTClaimsSet;

/* Modifications: T0243, T0247, T0260 */

@SuppressWarnings("rawtypes")
@Service("cognitoService")
public class CognitoService extends CognitoAuthnService
	implements SecurityService
{
	static private final String USERNAME_CLAIM = "cognito:username";
	static private final String GROUPS_CLAIM = "cognito:groups";
	static private final String DIRECTORY_ID_CLAIM = "custom:directoryid";

	@Autowired
	private SecurityConfig securityConfig = null;

	@Autowired
	private CognitoTokenHelper tokenHelper = null;

	@Override
	public CognitoUserProfile validateToken(String authToken) {
		CognitoUserProfile userProfile = new CognitoUserProfile();

		if (!securityConfig.isSecurityEnabled()) {
			userProfile.setUserName(securityConfig.getAnonymousUserProfile().getUsername());
			return userProfile;
		}

		if (!StringUtils.hasText(authToken))
			throw new UnauthorizedException();

		JWTClaimsSet claimsSet = null;

		try {
			claimsSet = tokenHelper.getClaimsFromToken(authToken);
		}
		catch (InvalidCognitoTokenException | ParseException | MalformedURLException | JOSEException | BadJOSEException e) {
			e.printStackTrace();
			throw new UnauthorizedException(null, e.getMessage());
		}

		Date now = new Date();
		Date notBefore = claimsSet.getNotBeforeTime();
		if (notBefore != null && now.before(notBefore))
			throw new UnauthorizedException(null, "JWT not yet effective");

		Date expTime = claimsSet.getExpirationTime();
		if (now.after(expTime))
			throw new UnauthorizedException(null, "Expired JWT");

		return buildUserProfile(claimsSet);
	}

	private CognitoUserProfile buildUserProfile(JWTClaimsSet claimsSet) {
		CognitoUserProfile userProfile = new CognitoUserProfile();
		userProfile.setUserName((String) claimsSet.getClaim(USERNAME_CLAIM));
		userProfile.setPartyId((String) claimsSet.getClaim(DIRECTORY_ID_CLAIM));

		@SuppressWarnings("unchecked")
		List<String> groups = (List<String>) claimsSet.getClaim(GROUPS_CLAIM);
		if (groups != null)
			userProfile.setRoles(groups);
		else
			userProfile.setRoles(new ArrayList<String>());

		return userProfile;
	}
}