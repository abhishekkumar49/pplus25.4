package com.csc.fsg.life.rest.cognito.security;

import java.util.List;

import com.csc.fsg.life.rest.security.UserProfile;

/* Modifications: T0243 */

public class CognitoUserProfile extends UserProfile
{
	private String userName = null;
	private List<String> roles = null;
	private String partyId = null;
	
	public String getUserName() {
		return userName;
	}
	
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	public List<String> getRoles() {
		return roles;
	}
	
	public void setRoles(List<String> roles) {
		this.roles = roles;
	}
	
	public String getPartyId() {
		return partyId;
	}

	public void setPartyId(String partyId) {
		this.partyId = partyId;
	}
	
}