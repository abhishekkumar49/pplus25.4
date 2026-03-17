package com.csc.fsg.life.rest.am.config;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;

/* Modifications: ENH1286, T0243, T0260 */

public class AmConfig
{
	@Autowired
	private AmAuthnConfig authnConfig = null;

	private boolean isAltUserIdMappingEnabled = false;
	private Map<String, String> altUserIdMapping = Collections.unmodifiableMap(Collections.emptyMap());

	public String getAmUrlBase()
	{
		return authnConfig.getAmUrlBase();
	}

	public String getAmAuthTokenHeaderName()
	{
		return authnConfig.getAmAuthTokenHeaderName();
	}

	public String getUserIdAttributeName()
	{
		return authnConfig.getUserIdAttributeName();
	}

	public Map<String, String> getAmStandardHeaders()
	{
		return authnConfig.getAmStandardHeaders();
	}

	public AmAuthnConfig getAuthnConfig()
	{
		return authnConfig;
	}

	public void setAuthnConfig(AmAuthnConfig authnConfig)
	{
		this.authnConfig = authnConfig;
	}

	public boolean isAltUserIdMappingEnabled()
	{
		return isAltUserIdMappingEnabled;
	}

	public void setAltUserIdMappingEnabled(boolean isAltUserIdMappingEnabled)
	{
		this.isAltUserIdMappingEnabled = isAltUserIdMappingEnabled;
	}

	public Map<String, String> getAltUserIdMapping()
	{
		return altUserIdMapping;
	}

	public void setAltUserIdMapping(Map<String, String> altUserIdMapping)
	{
		Map<String, String> caseInsensitiveKeyMap = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
		caseInsensitiveKeyMap.putAll(altUserIdMapping);
		this.altUserIdMapping = Collections.unmodifiableMap(caseInsensitiveKeyMap);
	}
}