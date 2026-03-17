package com.csc.fsg.life.filter;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;

import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.fasterxml.jackson.databind.ObjectMapper;

public class SecureChannelFilter
	implements Filter
{
	static public final String IS_UNSECURED_ACCESS_ALLOWED_PROPERTY = "com.csc.fsg.life.filter.SecureChannelFilter.isUnsecuredAccessAllowed";

	private boolean isUnsecuredAccessAllowed = false;

	public SecureChannelFilter()
	{
		String isUnsecuredAccessAllowedProperty = System.getProperty(IS_UNSECURED_ACCESS_ALLOWED_PROPERTY);
		isUnsecuredAccessAllowed = Boolean.TRUE.toString().equals(isUnsecuredAccessAllowedProperty);
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
		throws IOException, ServletException
	{
		if (request.isSecure() || isUnsecuredAccessAllowed) {
			chain.doFilter(request, response);
		}
		else {
			HttpServletResponse httpResponse = (HttpServletResponse) response;
			httpResponse.addHeader(HttpHeaders.CONTENT_TYPE, MediaTypes.HAL_JSON_VALUE);
			httpResponse.setStatus(HttpServletResponse.SC_FORBIDDEN);

			ErrorDetails message = new ErrorDetails("Only requests made using a secure channel are allowed.", HttpStatus.FORBIDDEN);
			PrintWriter writer = httpResponse.getWriter();
			writer.write(new ObjectMapper().writeValueAsString(message));
			writer.flush();
		}
	}

	public void init(FilterConfig config)
		throws ServletException
	{
	}

	public void destroy()
	{
	}
}
