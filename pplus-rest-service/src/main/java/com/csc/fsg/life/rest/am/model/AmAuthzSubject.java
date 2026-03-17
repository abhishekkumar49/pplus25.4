package com.csc.fsg.life.rest.am.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class AmAuthzSubject
{
	private String ssoToken;
	private String jwt;

	public String getSsoToken()
	{
		return ssoToken;
	}

	public void setSsoToken(String ssoToken)
	{
		this.ssoToken = ssoToken;
	}

	public String getJwt()
	{
		return jwt;
	}

	public void setJwt(String jwt)
	{
		this.jwt = jwt;
	}
}
