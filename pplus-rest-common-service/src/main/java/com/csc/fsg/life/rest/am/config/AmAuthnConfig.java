package com.csc.fsg.life.rest.am.config;

import java.util.Collections;
import java.util.Map;

import org.springframework.util.StringUtils;

/* Modifications: ENH1286 */

public class AmAuthnConfig
{
	private String amUrlBase = null;
	private String amAuthTokenHeaderName = null;
	private String userIdAttributeName = null;
	private String policySetName = null;

	private Map<String, String> amStandardHeaders = null;
	private Map<String, AmEndpointApiVersion> amApiVersions = null;

	public String getAmUrlBase()
	{
		return amUrlBase;
	}

	public String getPolicySetName() {
		return policySetName;
	}

	public void setPolicySetName(String policySetName) {
		this.policySetName = policySetName;
	}

	public void setAmUrlBase(String amUrlBase)
	{
		this.amUrlBase = amUrlBase;
	}

	public String getAmAuthTokenHeaderName()
	{
		return amAuthTokenHeaderName;
	}

	public void setAmAuthTokenHeaderName(String amAuthTokenHeaderName)
	{
		this.amAuthTokenHeaderName = amAuthTokenHeaderName;
	}

	public String getUserIdAttributeName()
	{
		return userIdAttributeName;
	}

	public void setUserIdAttributeName(String userIdAttributeName)
	{
		this.userIdAttributeName = userIdAttributeName;
	}

	public Map<String, String> getAmStandardHeaders()
	{
		return amStandardHeaders;
	}

	public void setAmStandardHeaders(Map<String, String> amStandardHeaders)
	{
		this.amStandardHeaders = Collections.unmodifiableMap(amStandardHeaders);
	}

	public void setAmApiVersions(Map<String, AmEndpointApiVersion> apiVersions)
	{
		this.amApiVersions = Collections.unmodifiableMap(apiVersions);
	}

	public String getAmApiVersionHeaderForEndpoint(String endpoint)
	{
		if (amApiVersions == null)
			return null;

		AmEndpointApiVersion version = amApiVersions.get(endpoint);
		if (version == null)
			return null;

		StringBuilder buf = new StringBuilder();

		String protocolVersion = version.getProtocolVersion();
		if (StringUtils.hasText(protocolVersion)) {
			buf.append("protocol=");
			buf.append(protocolVersion);
		}

		String resourceVersion = version.getResourceVersion();
		if (StringUtils.hasText(resourceVersion)) {
			if (buf.length() > 0)
				buf.append(", ");
			buf.append("resource=");
			buf.append(resourceVersion);
		}

		return (buf.length() > 0) ? buf.toString() : null;
	}
}