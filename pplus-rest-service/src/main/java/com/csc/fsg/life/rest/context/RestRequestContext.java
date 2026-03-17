package com.csc.fsg.life.rest.context;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.csc.fsg.life.rest.param.RestServiceParam;

@Component
@Scope(value = WebApplicationContext.SCOPE_REQUEST)
public class RestRequestContext
{
	private boolean isAnonFilterInEffect = false;
	private RestServiceParam restServiceParam = null;

	public RestRequestContext()
	{
		restServiceParam = new RestServiceParam();
	}

	public boolean isAnonFilterInEffect()
	{
		return isAnonFilterInEffect;
	}

	public void setAnonFilterInEffect(boolean isAnonFilterInEffect)
	{
		this.isAnonFilterInEffect = isAnonFilterInEffect;
	}

	public RestServiceParam getRestServiceParam()
	{
		return restServiceParam;
	}
}
