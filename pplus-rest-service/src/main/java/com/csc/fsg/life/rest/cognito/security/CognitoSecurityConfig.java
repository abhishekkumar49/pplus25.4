package com.csc.fsg.life.rest.cognito.security;

import com.csc.fsg.life.rest.security.SecurityConfig;

/* Modifications: T0243 */

public class CognitoSecurityConfig extends SecurityConfig
{
	private String cognitoIdentityPoolUrl = null;
	private String publicKeyUrl = null;
	private String clientId = null;

	public String getCognitoIdentityPoolUrl() {
		return cognitoIdentityPoolUrl;
	}
	
	public void setCognitoIdentityPoolUrl(String cognitoIdentityPoolUrl) {
		this.cognitoIdentityPoolUrl = cognitoIdentityPoolUrl;
	}
	
	public String getPublicKeyUrl() {
		return publicKeyUrl;
	}
	
	public void setPublicKeyUrl(String publicKeyUrl) {
		this.publicKeyUrl = publicKeyUrl;
	}
	
	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}
}