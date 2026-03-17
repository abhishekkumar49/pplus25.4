package com.csc.fsg.life.rest.shiro.security;

import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import org.apache.shiro.web.filter.authc.AnonymousFilter;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.common.util.ApplicationContextUtils;
import com.csc.fsg.life.rest.context.RestRequestContext;

@Component
public class ShiroAnonymousFilter
	extends AnonymousFilter
{
	@Override
	protected boolean onPreHandle(ServletRequest request, ServletResponse response, Object mappedValue)
	{
		RestRequestContext requestContext = ApplicationContextUtils.getBean(RestRequestContext.class);
		requestContext.setAnonFilterInEffect(true);
		return super.onPreHandle(request, response, mappedValue);
	}
}
