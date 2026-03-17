package com.csc.fsg.life.rest.security;

import com.csc.fsg.life.rest.cognito.security.CognitoUserProfile;

/* Modifications: T0243 */

public interface SecurityService<O, I> extends AuthenticationService {
	
	public UserProfile validateToken(String authToken);
	
	default UserProfile getLdapProfile(String authToken, String userId)  {
		throw new UnsupportedOperationException("Operation Not supported");
	}

	default SecurityOutput<O> evaluateAuthorization (SecurityInput<I> input) {
		throw new UnsupportedOperationException("Operation Not supported");
	}
	
	default boolean isLdapProfileSupported()  {
		return false;
	}
}