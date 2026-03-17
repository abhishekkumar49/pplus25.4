package com.csc.fsg.life.rest.am.model;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class AmAuthzResponse
{
	private String resource = null;
	private Long ttl = null;
	private Map<String, Boolean> actions = null;

	public String getResource()
	{
		return resource;
	}

	public void setResource(String resource)
	{
		this.resource = resource;
	}

	public Long getTtl()
	{
		return ttl;
	}

	public void setTtl(Long ttl)
	{
		this.ttl = ttl;
	}

	public Map<String, Boolean> getActions()
	{
		return actions;
	}

	public void setActions(Map<String, Boolean> actions)
	{
		this.actions = actions;
	}
}
