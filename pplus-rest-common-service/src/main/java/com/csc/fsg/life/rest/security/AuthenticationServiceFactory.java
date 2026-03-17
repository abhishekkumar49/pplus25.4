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
public class AuthenticationServiceFactory
{
	static private final Log log = LogFactory.getLog(AuthenticationServiceFactory.class);

	@Value("${cognito.default.enabled}")
	private String isCognitoSecurityInEffect = Boolean.FALSE.toString();

	@Autowired
	@Qualifier("amAuthnService")
	private AuthenticationService amAuthnService = null;

	@Autowired
	@Qualifier("cognitoAuthnService")
	private AuthenticationService cognitoAuthnService = null;

	@Primary
	@Bean
	public AuthenticationService authenticationProvider()
	{
		if (Boolean.TRUE.toString().equals(isCognitoSecurityInEffect)) {
			log.info("REST Authentication Service in effect: Cognito");
			return cognitoAuthnService;
		}
		else {
			log.info("REST Authentication Service in effect: OpenAM");
			return amAuthnService;
		}
	}
}