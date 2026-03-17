package com.csc.fsg.life.rest.am.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

/* Modifications: ENH1286 */

@JsonInclude(Include.NON_NULL)
public class AmAuthnResponse
{
	private String tokenId = null;
	private String successUrl = null;

	public String getTokenId()
	{
		return tokenId;
	}

	public void setTokenId(String tokenId)
	{
		this.tokenId = tokenId;
	}

	public String getSuccessUrl()
	{
		return successUrl;
	}

	public void setSuccessUrl(String successUrl)
	{
		this.successUrl = successUrl;
	}
}