package com.csc.fsg.life.rest.config;

public class ConfigurationException
	extends RuntimeException
{
	static private final long serialVersionUID = 8832718923848054577L;

	public ConfigurationException()
	{
		super();
	}

	public ConfigurationException(String message)
	{
		super(message);
	}
}
