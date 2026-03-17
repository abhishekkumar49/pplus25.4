package com.csc.fsg.life.rest.model;

import com.csc.fsg.life.rest.am.model.AmUserProfileResponse;
import com.csc.fsg.life.rest.security.UserProfile;

/* Modifications: ENH1286 */

public class AnonymousUserProfile extends AmUserProfileResponse {
	private String callerRole = null;

	public String getCallerRole() {
		return callerRole;
	}

	public void setCallerRole(String callerRole) {
		this.callerRole = callerRole;
	}

	@Override
	public String getUserName() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getPartyId() {
		// TODO Auto-generated method stub
		return null;
	}
}