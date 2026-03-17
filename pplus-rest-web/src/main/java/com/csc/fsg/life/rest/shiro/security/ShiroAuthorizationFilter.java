package com.csc.fsg.life.rest.shiro.security;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.shiro.lang.util.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.authz.Permission;
import org.apache.shiro.session.Session;
//import org.apache.shiro.util.StringUtils;
import org.apache.shiro.web.filter.authz.PermissionsAuthorizationFilter;
import org.apache.shiro.web.servlet.ShiroHttpServletResponse;
import org.apache.shiro.web.session.mgt.DefaultWebSessionManager;
import org.apache.shiro.web.util.WebUtils;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMethod;

import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.ParamBuilder;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.security.SecurityConfig;
import com.fasterxml.jackson.databind.ObjectMapper;

/* Modifications: T0243 */

/**
 * This is the custom filter user to authenticate the request for PPlus REST
 * Services
 */
@Component
public class ShiroAuthorizationFilter
	extends PermissionsAuthorizationFilter
{
	static private final Log log = LogFactory.getLog("com.csc.fsg");


	@Autowired
	private ParamBuilder paramBuilder = null;

	@Autowired
//	@Qualifier("cognitoSecurityConfig")
	private SecurityConfig securityConfig = null;

	@Autowired
	private ShiroFilterFactory shiroFilterfactory = null;

	@Autowired
	private DefaultWebSessionManager shiroSessionManager = null;

	/**
	 * @see org.apache.shiro.web.filter.authz.PermissionsAuthorizationFilter#isAccessAllowed(jakarta.servlet.ServletRequest,
	 *      jakarta.servlet.ServletResponse, java.lang.Object)
	 */
	@Override
	public boolean isAccessAllowed(ServletRequest request, ServletResponse response, Object mappedValue)
		throws IOException
	{
		if (!securityConfig.isSecurityEnabled())
			return true;

		boolean isAllowed = false;

		try {
			RestServiceParam param = paramBuilder.buildRestServiceParam();
			AuthenticationToken shiroToken = createShiroToken(param);
			SecurityUtils.getSubject().login(shiroToken);
			SecurityUtils.getSubject().getSession();
			String[] perms = (String[]) mappedValue;

			String method = ((HttpServletRequest) request).getMethod();
			String[] resolvedPerms = buildPermissions(perms, method);
			isAllowed = super.isAccessAllowed(request, response, resolvedPerms);
		}
		catch (Exception e) {
			isAllowed = false;
			handleException(e, response);
		}

		return isAllowed;
	}

	private AuthenticationToken createShiroToken(RestServiceParam param)
	{
		String authToken = param.getAuthToken();
		AuthenticationToken shiroToken = (AuthenticationToken) new UsernamePasswordToken(authToken, authToken);
		return shiroToken;
	}

	/**
	 * This method appends the method name in the static permission
	 */
	private String[] buildPermissions(String[] configuredPerms, String method)
	{
		if (configuredPerms == null || configuredPerms.length < 1 || !StringUtils.hasText(method))
			return configuredPerms;

		String[] mappedPerms = new String[configuredPerms.length];
		for (int i = 0; i < configuredPerms.length; i++)
			mappedPerms[i] = configuredPerms[i] + ":" + method;

		return mappedPerms;
	}

	/**
	 * @see org.apache.shiro.web.filter.authz.AuthorizationFilter#onAccessDenied(jakarta.servlet.ServletRequest,
	 *      jakarta.servlet.ServletResponse)
	 */
	@Override
	protected boolean onAccessDenied(ServletRequest request, ServletResponse response)
		throws IOException
	{
		HttpServletResponse httpResponse = WebUtils.toHttp(response);
		if (httpResponse.getStatus() == HttpServletResponse.SC_OK) {
			httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

			if (!MediaTypes.HAL_JSON_VALUE.equals(httpResponse.getHeader(HttpHeaders.CONTENT_TYPE))) {
				httpResponse.addHeader(HttpHeaders.CONTENT_TYPE, MediaTypes.HAL_JSON_VALUE);
				ErrorDetails message = new ErrorDetails("User not authorized", HttpStatus.UNAUTHORIZED);
				String responseBody = new ObjectMapper().writeValueAsString(message);
				PrintWriter writer = httpResponse.getWriter();
				writer.write(responseBody);
				writer.flush();
			}
		}

		return false;
	}

	/**
	 * @see org.apache.shiro.web.servlet.AdviceFilter#executeChain(
	 *                   jakarta.servlet.ServletRequest,
	 *                   jakarta.servlet.ServletResponse, jakarta.servlet.FilterChain)
	 */

	@Override
	protected void executeChain(ServletRequest request, ServletResponse response, FilterChain chain)
		throws Exception
	{
		HttpServletRequest httpRequest = (HttpServletRequest) request;

		if (RequestMethod.HEAD.name().equals(httpRequest.getMethod())) {
			// Skip filtering of responses to requests with the method HEAD,
			// since by definition they do not contain anything in response
			// body.
			super.executeChain(request, response, chain);
		}
		else if (RequestMethod.OPTIONS.name().equals(httpRequest.getMethod())) {
			// TODO: +++ Delete this block when OPTIONS response is normalized
			super.executeChain(request, response, chain);
		}
		else if (httpRequest.getRequestURI().split(httpRequest.getContextPath())[1].startsWith("/schemas/")) {
			// TODO: +++ Delete this block when schema response is normalized
			super.executeChain(request, response, chain);
		}
		else {
			filterResponse(request, response, chain);
		}

		SecurityUtils.getSubject().logout();
		log.debug("Current active sessions count = " + shiroSessionManager.getSessionDAO().getActiveSessions().size());
	}

	private void filterResponse(ServletRequest request, ServletResponse response, FilterChain chain)
		throws IOException, ServletException
	{
		CapturingServletResponse responseWrapper = new CapturingServletResponse((HttpServletResponse) response);
		chain.doFilter(request, responseWrapper);

		try {
			String requestMethod = ((HttpServletRequest) request).getMethod();
			int responseStatus = responseWrapper.getStatus();
			if (requestMethod.equalsIgnoreCase(HttpMethod.GET.toString()) && responseStatus == HttpServletResponse.SC_OK && securityConfig.isSecurityEnabled()) {
				JSONObject resonseBody = filterResponse(request, responseWrapper);
				ShiroHttpServletResponse httpResponse = (ShiroHttpServletResponse) response;
				httpResponse.getResponse().getOutputStream().write(resonseBody.toJSONString().getBytes());
			}
			else {
				ShiroHttpServletResponse httpResponse = (ShiroHttpServletResponse) response;
				httpResponse.getResponse().getOutputStream().write(responseWrapper.getCaptureAsBytes());
			}
		}
		catch (Exception e) {
			// Just log the exception; it is not possible to change HTTP status
			// at this point, because response has already been committed.
			log.error(e);
			e.printStackTrace();
		}
	}

	private JSONObject filterResponse(ServletRequest request, CapturingServletResponse capturingResponseWrapper)
		throws Exception
	{
		JSONParser parser = new JSONParser();
		Session shiroSession = SecurityUtils.getSubject().getSession();
		Object shiroPrincipal = SecurityUtils.getSubject().getPrincipal();

		@SuppressWarnings("unchecked")
		List<Permission> userPermissions = (List<Permission>) shiroSession.getAttribute("permissions-" + shiroPrincipal);

		JSONObject jsonObject = (JSONObject) parser.parse(capturingResponseWrapper.getCaptureAsString());
		JsonPropertiesFilter filterResponse = new JsonPropertiesFilter();
		JSONObject responseJson = jsonObject;

		if (!((HttpServletRequest) request).getMethod().equalsIgnoreCase(HttpMethod.OPTIONS.name()))
			responseJson = filterResponse.filterLinks(jsonObject, request, userPermissions, shiroFilterfactory);

		responseJson = filterResponse.filterOptions(responseJson, request, userPermissions, shiroFilterfactory);
		JSONArray properties = filterResponse.getProperties(shiroSession.getAttribute("roles-" + shiroPrincipal), "config/userRolePermissions.json");
		responseJson = filterResponse.filterProperties(responseJson, request, properties);
		return responseJson;
	}

	private void handleException(Exception e, ServletResponse response)
		throws IOException
	{
		log.error(e);
		e.printStackTrace();

		HttpServletResponse httpResponse = WebUtils.toHttp(response);
		httpResponse.addHeader(HttpHeaders.CONTENT_TYPE, MediaTypes.HAL_JSON_VALUE);
		String responseBody = null;

		if (e instanceof RestServiceException) {
			RestServiceException restException = (RestServiceException) e;
			HttpStatus status = restException.getErrorDetails().getStatus();
			httpResponse.setStatus(status.value());
			ErrorDetails message = restException.getErrorDetails();
			responseBody = new ObjectMapper().writeValueAsString(message);
		}
		else {
			httpResponse.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
			ErrorDetails message = new ErrorDetails(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
			responseBody = new ObjectMapper().writeValueAsString(message);
		}

		PrintWriter writer = httpResponse.getWriter();
		writer.write(responseBody);
		writer.flush();
	}
}
