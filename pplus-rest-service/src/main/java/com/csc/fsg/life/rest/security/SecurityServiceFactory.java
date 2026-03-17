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
public class SecurityServiceFactory
{
	static private final Log log = LogFactory.getLog(SecurityConfigFactory.class);

	@Value("${cognito.default.enabled}")
	private String isCognitoSecurityInEffect = Boolean.FALSE.toString();

	@Autowired
	@Qualifier("amService")
	private SecurityService<?, ?> amService = null;

	@Autowired
	@Qualifier("cognitoService")
	private SecurityService<?, ?> cognitoService = null;

	@Primary
	@Bean
	public SecurityService<?, ?> securityServiceProvider()
	{
		if (Boolean.TRUE.toString().equals(isCognitoSecurityInEffect)) {
			log.info("REST Security Service in effect: Cognito");
			return cognitoService;
		}
		else {
			log.info("REST Security Service in effect: OpenAM");
			return amService;
		}
	}
}