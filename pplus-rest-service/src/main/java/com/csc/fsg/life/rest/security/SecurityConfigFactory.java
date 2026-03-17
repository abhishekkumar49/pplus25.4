package com.csc.fsg.life.rest.security;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

/* Modifications: T0260 */

@Configuration
public class SecurityConfigFactory
{
	static private final Log log = LogFactory.getLog(SecurityConfigFactory.class);

	@Value("${cognito.default.enabled}")
	private String isCognitoSecurityInEffect = Boolean.FALSE.toString();

	@Autowired
//	@Qualifier("amSecurityConfig")
	private SecurityConfig amSecurityConfig = null;

	@Autowired
//	@Qualifier("cognitoSecurityConfig")
	private SecurityConfig cognitoSecurityConfig = null;

	@Primary
	@Bean
	public SecurityConfig securityConfigProvider()
	{
		if (Boolean.TRUE.toString().equals(isCognitoSecurityInEffect)) {
			log.info("REST Security Provider in effect: Cognito");
			return cognitoSecurityConfig;
		}
		else {
			log.info("REST Security Provider in effect: OpenAM");
			return amSecurityConfig;
		}
	}
}