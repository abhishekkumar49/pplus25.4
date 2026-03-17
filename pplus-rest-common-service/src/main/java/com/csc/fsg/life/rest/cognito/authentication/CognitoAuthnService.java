package com.csc.fsg.life.rest.cognito.authentication;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.cognito.authentication.CognitoAuthenticator;
//import com.csc.fsg.life.cognito.authentication.CognitoAuthenticator;
import com.csc.fsg.life.rest.exception.UnauthorizedException;
import com.csc.fsg.life.rest.security.AuthenticationService;
import com.csc.fsg.life.rest.security.AuthnResponse;

import software.amazon.awssdk.services.cognitoidentityprovider.model.CognitoIdentityProviderException;

/* Modifications: T0243, T0260 */

@Service("cognitoAuthnService")
public class CognitoAuthnService
	implements AuthenticationService
{
	@Autowired
	private CognitoAuthenticator authenticator = null;

	@Override
	public AuthnResponse login(String userName, String password)
	{
		if (!StringUtils.hasText(userName))
			throw new UnauthorizedException();
		if (!StringUtils.hasText(password))
			throw new UnauthorizedException();

		String idToken = null;

		try {
			idToken = authenticator.performSRPAuthentication(userName, password);
		}
		catch (CognitoIdentityProviderException e) {
			e.printStackTrace();
			throw new UnauthorizedException(null, e.getMessage());
		}
		AuthnResponse response = new AuthnResponse();
		response.setTokenId(idToken);
		response.setSuccessUrl("");
		return response;
	}

	@Override
	public void logout(String authToken)
	{
		throw new UnsupportedOperationException("Operation not supported for Cognito Security");
	}
}