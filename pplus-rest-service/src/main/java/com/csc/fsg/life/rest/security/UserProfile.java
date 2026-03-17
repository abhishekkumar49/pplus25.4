package com.csc.fsg.life.rest.security;

import java.util.List;

import org.springframework.util.CollectionUtils;

import com.csc.fsg.life.rest.am.model.AmUserProfileResponse;

/* Modifications: T0243 */

public class UserProfile
{
	private static String username = null;
	private static List<String> roles = null;
	private static String email = null;
	private static String partyId=null;
	
	/**
	 * The constructor has package visibility, in order to restrict access to
	 * the logic used to create a profile.
	 */
	/*
	 * UserProfile(AmUserProfileResponse profile) { if (profile != null) { username
	 * = profile.getUserName();
	 * 
	 * List<String> pid = profile.getPartyid(); if (!CollectionUtils.isEmpty(pid))
	 * partyId = pid.get(0); } }
	 */
	
	public String getUsername() {
		return username;
	}
	
	@SuppressWarnings("static-access")
	public void setUsername(String username) {
		this.username = username;
	}
	
	public List<String> getRoles() {
		return roles;
	}
	
	@SuppressWarnings("static-access")
	public void setRoles(List<String> roles) {
		this.roles = roles;
	}
	
	public String getEmail() {
		return email;
	}
	
	@SuppressWarnings("static-access")
	public void setEmail(String email) {
		this.email = email;
	}

	public String getPartyId() {
		// TODO Auto-generated method stub
		return partyId;
	}
	
	@SuppressWarnings("static-access")
	public void setPartyId(String partyId) {
		this.partyId = partyId;
	}
	
}
