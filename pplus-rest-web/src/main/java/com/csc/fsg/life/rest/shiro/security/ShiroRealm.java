package com.csc.fsg.life.rest.shiro.security;

import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.SimpleAuthenticationInfo;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.realm.AuthorizingRealm;

/* Modifications: ENH1299, T0234, T0243 */

public abstract class ShiroRealm
	extends AuthorizingRealm
{
	static private final String SHIRO_REALM_NAME = "auth";

	/**
	 * @see org.apache.shiro.realm.AuthenticatingRealm#doGetAuthenticationInfo(org.apache.shiro.authc.AuthenticationToken)
	 */
	@Override
	protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken shiroToken)
		throws AuthenticationException
	{
		UsernamePasswordToken token = (UsernamePasswordToken) shiroToken;
		AuthenticationInfo info = new SimpleAuthenticationInfo(token.getUsername(), token.getCredentials(), SHIRO_REALM_NAME);
		return info;
	}
}
