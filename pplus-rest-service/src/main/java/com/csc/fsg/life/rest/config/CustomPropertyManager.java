package com.csc.fsg.life.rest.config;

import jakarta.annotation.PostConstruct;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

/* Modifications: ENH1299, ENH1332 */

@Component
public class CustomPropertyManager
{
	static private final String ENVIRONMENT_ID_PROPERTY = "com.csc.fsg.life.rest.config.CustomPropertyManager.environmentId";
	static private final String ENCRYPTION_KEY_PROPERTY = "com.csc.fsg.life.rest.config.CustomPropertyManager.encryptionKey";
	static private final String INITIALIZATION_VECTOR_PROPERTY = "com.csc.fsg.life.rest.config.CustomPropertyManager.initializationVector";
	
	static private final String OPENAM_AUTH_USERNAME = "com.csc.fsg.life.rest.service.SecurityServiceImpl.openAmAuthUsername";
	static private final String OPENAM_AUTH_PASSWORD = "com.csc.fsg.life.rest.service.SecurityServiceImpl.openAmAuthPassword";

	private String envId = null;
	private String encryptionKey = null;			// must be initialized to a 128 bit value
	private String initializationVector = null;		// must be initialized to a 16 bytes value
	private String openAmAuthUsername = null;
	private String openAmAuthPassword = null;

	@PostConstruct
	private void init()
	{
		envId = System.getProperty(ENVIRONMENT_ID_PROPERTY);
		if (!StringUtils.hasText(envId))
			throw new ConfigurationException("Environment ID not found. "
										   + "It must be provided as custom System property "
										   + ENVIRONMENT_ID_PROPERTY
										   + ".");
		
		openAmAuthUsername = System.getProperty(OPENAM_AUTH_USERNAME);
		if (!StringUtils.hasText(openAmAuthUsername))
			throw new ConfigurationException("OpenAM Authorized Username not found. "
										   + "It must be provided as a custom System property "
										   + OPENAM_AUTH_USERNAME);

		openAmAuthPassword = System.getProperty(OPENAM_AUTH_PASSWORD);
		if (!StringUtils.hasText(openAmAuthPassword))
			throw new ConfigurationException("OpenAM Authorized Password not found. "
										   + "It must be provided as a custom System property "
										   + OPENAM_AUTH_PASSWORD);

		encryptionKey = System.getProperty(ENCRYPTION_KEY_PROPERTY);
		if (!StringUtils.hasText(encryptionKey) || encryptionKey.length() != 16)
			throw new ConfigurationException("Encryption key not found. "
										   + "It must be provided as a custom System property "
										   + ENCRYPTION_KEY_PROPERTY
										   + ", and its value must be a String exactly 16 characters long.");
		
		initializationVector = System.getProperty(INITIALIZATION_VECTOR_PROPERTY);
		if (!StringUtils.hasText(initializationVector) || initializationVector.length() != 16)
			throw new ConfigurationException("Encryption initialization vector not found. "
										   + "It must be provided as a custom System property "
										   + INITIALIZATION_VECTOR_PROPERTY
										   + ", and its value must be a String exactly 16 characters long.");
	}

	public String getEnvId()
	{
		return envId;
	}

	public String getEncryptionKey()
	{
		return encryptionKey;
	}

	public String getInitializationVector()
	{
		return initializationVector;
	}
	
	public String getOpenAmAuthUsername()
	{
		return openAmAuthUsername;
	}

	public String getOpenAmAuthPassword()
	{
		return openAmAuthPassword;
	}
}
