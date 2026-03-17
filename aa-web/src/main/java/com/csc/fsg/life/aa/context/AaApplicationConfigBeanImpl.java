package com.csc.fsg.life.aa.context;

import com.csc.fsg.life.common.config.AuthorizationEnvironmentProvider;

/* Modifications: ENH1220 */

/**
 * Configuration class for AA.
 */
public class AaApplicationConfigBeanImpl
	implements AaApplicationConfigBean, AuthorizationEnvironmentProvider
{
	private String importExportLocation = "";
	private String authorizationEnvironment = null;

	/**
	 * Set value of importExportLocation
	 * 
	 * @param importExportLocation
	 *            New value of importExportLocation.
	 */
	public void setImportExportLocation(String importExportLocation)
	{
		this.importExportLocation = importExportLocation;
	}

	/**
	 * Return value of importExportLocation.
	 * 
	 * @return String
	 */
	public String getImportExportLocation()
	{
		return importExportLocation;
	}

	/**
	 * @return Current value of the property {@code authorizationEnvironment}
	 */
	public String getAuthorizationEnvironment()
	{
		return authorizationEnvironment;
	}

	/**
	 * @param authorizationEnvironment
	 *        New value of the property {@code authorizationEnvironment}
	 */
	public void setAuthorizationEnvironment(String authorizationEnvironment)
	{
		this.authorizationEnvironment = authorizationEnvironment;
	}
}
