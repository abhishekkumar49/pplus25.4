package com.csc.fsg.life.rest.param;

import java.util.HashSet;
import java.util.Set;

import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.config.ApplicationEnvironmentBean;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.rest.am.model.AmLdapProfile;

public class RestServiceParam
{
	private String authToken = null;
	private AmLdapProfile ldapProfile = null;
	private Set<UserRole> userRoles = new HashSet<>();

	private ApplicationEnvironmentBean environment = null;
	private ServiceParam serviceParam;

	public String getAuthToken()
	{
		return authToken;
	}

	protected void setAuthToken(String authToken)
	{
		this.authToken = authToken;
	}

	public AmLdapProfile getLdapProfile()
	{
		return ldapProfile;
	}

	protected void setLdapProfile(AmLdapProfile ldapProfile)
	{
		this.ldapProfile = ldapProfile;
	}

	public boolean isUserInRole(UserRole role)
	{
		if (role == null)
			return false;

		return userRoles.contains(role);
	}

	public boolean hasUserRoles()
	{
		return !userRoles.isEmpty();
	}

	public void setUserRoles(Set<String> userRoles)
	{
		for (String userRole : userRoles)
			this.userRoles.add(UserRole.fromString(userRole));
	}

	public ApplicationEnvironmentBean getEnvironment()
	{
		return environment;
	}

	protected void setEnvironment(ApplicationEnvironmentBean environment)
	{
		this.environment = environment;
	}

	public ServiceParam getServiceParam()
	{
		return serviceParam;
	}

	protected void setServiceParam(ServiceParam serviceParam)
	{
		this.serviceParam = serviceParam;
	}

	public UserContext getUserContext()
	{
		if (serviceParam == null)
			return null;
		else
			return serviceParam.getUserContext();
	}
}
