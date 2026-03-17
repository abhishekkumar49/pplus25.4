package com.csc.fsg.life.security.jmeter;

import org.springframework.context.annotation.Configuration;

import com.csc.fsg.life.security.config.AuthenticationProviderFactory;

/* Modifications: T0260 */

@Configuration
public class CustomAuthenticationProviderFactory
	extends AuthenticationProviderFactory
{
	@Override
	protected boolean isLdapConfigured()
	{
		return true;
	}
}