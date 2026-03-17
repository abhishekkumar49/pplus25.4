package com.csc.fsg.life.rest.shiro.security;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.shiro.mgt.AuthorizingSecurityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

/* Modifications: T0260 */

@Configuration
public class ShiroAuthorizingSecurityManagerFactory
{
	static private final Log log = LogFactory.getLog(ShiroAuthorizingSecurityManagerFactory.class);

	@Value("${cognito.default.enabled}")
	private String isCognitoSecurityInEffect = Boolean.FALSE.toString();

	@Autowired
	@Qualifier("amShiroSecurityManager")
	private AuthorizingSecurityManager amShiroSecurityManager = null;

	@Autowired
	@Qualifier("cognitoShiroSecurityManager")
	private AuthorizingSecurityManager cognitoShiroSecurityManager = null;

	@Primary
	@Bean(name = "shiroSecurityManager")
	public AuthorizingSecurityManager shiroSecurityManager()
	{
		if (Boolean.TRUE.toString().equals(isCognitoSecurityInEffect)) {
			log.info("Shiro Authorizing Security Manager in effect: Cognito");
			return cognitoShiroSecurityManager;
		}
		else {
			log.info("Shiro Authorizing Security Manager in effect: OpenAM");
			return amShiroSecurityManager;
		}
	}
}