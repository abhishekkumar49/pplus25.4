package com.csc.fsg.life.rest.am.security;

import org.springframework.beans.factory.annotation.Autowired;

import com.csc.fsg.life.rest.am.config.AmConfig;
import com.csc.fsg.life.rest.security.SecurityConfig;

/* Modifications: T0243, T0260 */

public class AmSecurityConfig extends SecurityConfig
{
	@Autowired
	private AmConfig amConfig = null;

	public AmConfig getAmConfig()
	{
		return amConfig;
	}

	public void setAmConfig(AmConfig amConfig)
	{
		this.amConfig = amConfig;
	}
}