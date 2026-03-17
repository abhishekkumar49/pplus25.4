package com.csc.fsg.life.rest.shiro.security;

import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletRequest;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.ApplicationContextUtils;
import com.csc.fsg.life.rest.am.model.AmLdapProfile;
import com.csc.fsg.life.rest.config.CustomPropertyManager;
import com.csc.fsg.life.rest.context.RestRequestContext;
import com.csc.fsg.life.rest.param.RestServiceParam;

@Component
public class ShiroOwnerAuthorizationManager
{
	@Autowired
	private CustomPropertyManager propManager = null;

	/*@Autowired
	private PortfolioService portfolioService = null;*/

	//@Autowired
	//private CompanyUpdateService companyUpdateService = null;

	/**
	 * This method is used to validate the user access against the wma policy
	 * 
	 * @exception BusinessException
	 */
	protected boolean validateOwnerAccess(ServletRequest request, String authToken)
		throws BusinessException
	{
		RestRequestContext requestContext = ApplicationContextUtils.getBean(RestRequestContext.class);
		RestServiceParam param = requestContext.getRestServiceParam();
		AmLdapProfile profile = param.getLdapProfile();
		String username = profile.getUserName();
		String directoryId = profile.getPartyId();

		// TODO: +++ This is questionable:
		//             1: Assuming Policy Number sent in clear text as part of a URL
		//             2: No sensitivity to Company Code
		StringBuffer reqUrl = ((HttpServletRequest) request).getRequestURL();
		String requestUrl = reqUrl.substring(reqUrl.indexOf(request.getServletContext().getContextPath()) + request.getServletContext().getContextPath().length());
		List<String> policies = getUserPolicies(directoryId, username);

		for (String policy : policies)
			if (requestUrl.contains(policy))
				return true;

		return false;
	}

	private List<String> getUserPolicies(String directoryId, String username)
		throws BusinessException
	{
		/*RestServiceParam restServiceParam = getUserContext(propManager.getEnvId(), username);
		PortfolioInquiryRequest portfolioRequest = new PortfolioInquiryRequest();

		portfolioRequest.setDirectoryId(directoryId);
		List<PortfolioPolicyCandidate> portfolio = portfolioService.fetchPortfolioPolicyCandidates(restServiceParam.getServiceParam(), portfolioRequest);*/

		List<String> policyNbrs = new ArrayList<>();
		/*for (PortfolioPolicyCandidate item : portfolio)
			if (!"CLI".equalsIgnoreCase(item.getRoleCode()) && !"T".equalsIgnoreCase(item.getPolicyStatus()))
				policyNbrs.add(item.getMasterId());
*/
		return policyNbrs;
	}

	private RestServiceParam getUserContext(String environmentName, String username)
		throws BusinessException
	{
		RestRequestContext requestContext = ApplicationContextUtils.getBean(RestRequestContext.class);
		RestServiceParam param = requestContext.getRestServiceParam();
		ServiceParam serviceParam = param.getServiceParam();

		/*Date aartDate = companyUpdateService.getAARTDate(serviceParam, null);
		PPlusUserContext userContext = (PPlusUserContext) param.getUserContext();
		userContext.setAartDate(aartDate);*/
		return param;
	}
}
