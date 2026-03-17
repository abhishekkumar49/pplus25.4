package com.csc.fsg.life.rest.am.config;

/* Modifications: ENH1286 */

public class AmEndpointApiVersion
{
	private String protocolVersion = null;
	private String resourceVersion = null;

	public String getProtocolVersion()
	{
		return protocolVersion;
	}

	public void setProtocolVersion(String protocolVersion)
	{
		this.protocolVersion = protocolVersion;
	}

	public String getResourceVersion()
	{
		return resourceVersion;
	}

	public void setResourceVersion(String resourceVersion)
	{
		this.resourceVersion = resourceVersion;
	}
}