package com.csc.fsg.life.rest.security;

/* Modifications: T0243 */

public interface AuthenticationService
{
	public AuthnResponse login(String userName, String password);

	public void logout(String authToken);
}
