package com.csc.fsg.life.rest.am.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class AmAuthzQuery
{
	private List<String> resources = new ArrayList<>();
	private String application = null;
	private AmAuthzSubject subject = null;

	public List<String> getResources()
	{
		return resources;
	}

	public void addResource(String resource)
	{
		resources.add(resource);
	}

	public String getApplication()
	{
		return application;
	}

	public void setApplication(String application)
	{
		this.application = application;
	}

	public AmAuthzSubject getSubject()
	{
		return subject;
	}

	public void setSubject(AmAuthzSubject subject)
	{
		this.subject = subject;
	}
}
