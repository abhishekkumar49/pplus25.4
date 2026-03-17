package com.csc.fsg.life.rest.authn.controller;

import org.springframework.http.ResponseEntity;

import com.csc.fsg.life.rest.security.AuthnResponse;

/* Modifications: T0243 */

public interface AuthenticationController
{
	public ResponseEntity<AuthnResponse> login(String userName, String password);

	public ResponseEntity<Void> logout(String authToken);
}
