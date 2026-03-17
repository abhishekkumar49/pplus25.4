package com.csc.fsg.life.rest.security;

import org.springframework.beans.factory.annotation.Autowired;

import com.csc.fsg.life.common.util.ApplicationContextUtils;
import com.csc.fsg.life.rest.context.RestRequestContext;

/* Modifications: T0243 */

public class SecurityConfig {
	
	private boolean isSecurityEnabled = true;
	private String pplusAuthTokenHeaderName = null;
	private String defaultCallerRole = null;
	private String shiroFilterName = null;
	private String anonymousTokenValue = null;
	
	private UserProfile anonymousUserProfile = null;

	public boolean isSecurityEnabled() {
		RestRequestContext requestContext = ApplicationContextUtils.getBean(RestRequestContext.class);
		return isSecurityEnabled && !requestContext.isAnonFilterInEffect();
	}

	public void setSecurityEnabled(boolean isSecurityEnabled) {
		this.isSecurityEnabled = isSecurityEnabled;
	}

	public String getPplusAuthTokenHeaderName() {
		return pplusAuthTokenHeaderName;
	}

	public void setPplusAuthTokenHeaderName(String pplusCookieName) {
		this.pplusAuthTokenHeaderName = pplusCookieName;
	}

	public String getDefaultCallerRole() {
		return defaultCallerRole;
	}

	public void setDefaultCallerRole(String defaultCallerRole) {
		this.defaultCallerRole = defaultCallerRole;
	}

	public String getShiroFilterName() {
		return shiroFilterName;
	}

	public void setShiroFilterName(String shiroFilterName) {
		this.shiroFilterName = shiroFilterName;
	}

	public String getAnonymousTokenValue() {
		return anonymousTokenValue;
	}

	public void setAnonymousTokenValue(String anonymousTokenValue) {
		this.anonymousTokenValue = anonymousTokenValue;
	}

	public UserProfile getAnonymousUserProfile() {
		return anonymousUserProfile;
	}

	public void setAnonymousUserProfile(UserProfile anonymousUserProfile) {
		this.anonymousUserProfile = anonymousUserProfile;
	}
}
