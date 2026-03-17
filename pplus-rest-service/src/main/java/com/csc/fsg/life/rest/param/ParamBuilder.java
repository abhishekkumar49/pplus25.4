package com.csc.fsg.life.rest.param;

import jakarta.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.config.ApplicationEnvironmentBean;
import com.csc.fsg.life.common.util.ApplicationContextUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.service.HighValueDiscoveryService;
import com.csc.fsg.life.rest.config.CustomPropertyManager;
import com.csc.fsg.life.rest.config.RestEnvironmentFactory;
import com.csc.fsg.life.rest.context.RestRequestContext;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.UnauthorizedException;
import com.csc.fsg.life.rest.security.SecurityConfig;
import com.csc.fsg.life.rest.security.SecurityService;
import com.csc.fsg.life.rest.security.UserProfile;

/* Modifications: T0235, T0243, ENH1323 */

@Component
public class ParamBuilder
{
	static private final Log log = LogFactory.getLog("com.csc.fsg");

	@Autowired
	private HttpServletRequest request = null;

	@Autowired
	private CustomPropertyManager propManager = null;

	@Autowired
	private RestEnvironmentFactory envFactory = null;

	@Autowired
//	@Qualifier("cognitoSecurityConfig")
	private SecurityConfig securityConfig = null;

	@SuppressWarnings("rawtypes")
	@Autowired
	private SecurityService securityService = null;
	
	@Autowired
	private HighValueDiscoveryService highValueDiscoveryService = null;
	
	public RestServiceParam buildRestServiceParam()
	{
		String authToken = getAuthHeader();
		return buildRestServiceParam(authToken);
	}

	private String getAuthHeader()
	{
		if (!securityConfig.isSecurityEnabled())
			return securityConfig.getAnonymousTokenValue();

		HttpServletRequest httpRequest = (HttpServletRequest) request;
		String authHeaderValue = httpRequest.getHeader(securityConfig.getPplusAuthTokenHeaderName());

		if (StringUtils.hasText(authHeaderValue))
			return authHeaderValue.trim();
		else
			throw new UnauthorizedException(null, "JWT is missing");
	}

	private RestServiceParam buildRestServiceParam(String authToken)
	{
		RestRequestContext requestContext = ApplicationContextUtils.getBean(RestRequestContext.class);
		RestServiceParam restServiceParam = requestContext.getRestServiceParam();
		if (StringUtils.hasText(restServiceParam.getAuthToken())) {
			assert (restServiceParam.getAuthToken().equals(authToken));
			return restServiceParam;
		}
		
		UserProfile userProfile = securityService.validateToken(authToken);
		String username = userProfile.getUsername();
		//AmLdapProfile profile = amService.getLdapProfile(authToken, username);

		String envId = propManager.getEnvId();
		ApplicationEnvironmentBean environment = envFactory.getEnvironment(envId);
		ApplicationEnvironmentBean.setEnvironment(environment);
		UserContext userContext = ApplicationContextUtils.getBean(UserContext.class);
		userContext.setApplicationEnvironmentBean(environment);
		userContext.setLoggedInEnvironment(envId);
		
		if (username != null &&  username.length() > 8)
			userContext.setUserId(username.substring(0, 8));
		else
			userContext.setUserId(username);
		userContext.setSsoToken("");

		ServiceParam serviceParam = new ServiceParam();
		serviceParam.setUserContext(userContext);
		serviceParam.setErrorOverrideInd("N");
		serviceParam.setRealtimeInd("R");
		serviceParam.setTrxCode("");
		serviceParam.setDcRcRevisedInd(null);
		serviceParam.setDcRcRevisedKey(null);
		serviceParam.setRemoveRestrict(false);
		serviceParam.setRemoveSuspend(false);
		serviceParam.setInvocationOrigin(ServiceParam.INVOCATION_UI);
		
		if (environment.getHighValueChar() == Character.MIN_VALUE)
			setHighValueChar(environment, serviceParam);

		restServiceParam.setAuthToken(authToken);
		//restServiceParam.setLdapProfile(profile);
		restServiceParam.setEnvironment(environment);
		restServiceParam.setServiceParam(serviceParam);
		return restServiceParam;
	}
	
	/**
	 * Determine applicable value of the High-Value character.<br>
	 */
	private void setHighValueChar(ApplicationEnvironmentBean environment, ServiceParam serviceParam) {
		try {
			char highValueChar = 0;
			highValueChar = highValueDiscoveryService.discoverHighValueCharacter(serviceParam);
			environment.setHighValueChar(highValueChar);
		} catch (BusinessException e) {
			e.printStackTrace();
			throw new InternalServerErrorException("Unable to establish value of wild-card character for access to Business Rules tables.");
		}
	}
}