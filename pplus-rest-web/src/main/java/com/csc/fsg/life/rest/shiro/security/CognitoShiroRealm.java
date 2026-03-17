package com.csc.fsg.life.rest.shiro.security;

import java.util.HashSet;

import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.subject.PrincipalCollection;
import org.springframework.beans.factory.annotation.Autowired;

import com.csc.fsg.life.common.util.ApplicationContextUtils;
import com.csc.fsg.life.rest.context.RestRequestContext;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.param.UserRole;
import com.csc.fsg.life.rest.security.SecurityService;
import com.csc.fsg.life.rest.security.UserProfile;

/* Modifications: T0243, ENH1332 */

public class CognitoShiroRealm
	extends ShiroRealm
{
	@SuppressWarnings("rawtypes")
	@Autowired
	private SecurityService securityService = null;

	/**
	 * @see org.apache.shiro.realm.AuthorizingRealm#doGetAuthorizationInfo(org.apache.shiro.subject.PrincipalCollection)
	 */
	@Override
	protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals)
	{
		UserProfile userProfile = securityService.validateToken(principals.getPrimaryPrincipal().toString());

		SimpleAuthorizationInfo info = new SimpleAuthorizationInfo(new HashSet<>());
		for (String roleName : userProfile.getRoles()) {
			if (roleName.toLowerCase().contains(UserRole.ROLE_CSR))
				info.addRole(UserRole.ROLE_CSR);
			else if (roleName.toLowerCase().contains(UserRole.ROLE_PRODUCER))
				info.addRole(UserRole.ROLE_PRODUCER);
			else if (roleName.toLowerCase().contains(UserRole.ROLE_POLICYADMIN))
				info.addRole(UserRole.ROLE_POLICYADMIN);
		}

		RestRequestContext requestContext = ApplicationContextUtils.getBean(RestRequestContext.class);
		RestServiceParam restServiceParam = requestContext.getRestServiceParam();
		restServiceParam.setUserRoles(info.getRoles());
		return info;
	}
}
