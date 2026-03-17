package com.csc.fsg.life.webapp.pplus.ws;

import java.util.Arrays;
import java.util.List;

import jakarta.annotation.Resource;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import jakarta.xml.ws.WebServiceContext;
import jakarta.xml.ws.handler.MessageContext;

import org.apache.cxf.jaxws.context.WrappedMessageContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.config.CommonApplicationConfigBean;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.BgcheckModel;
import com.csc.fsg.life.pplus.arch.bo.BgcheckModelImpl;
import com.csc.fsg.life.pplus.arch.service.ProducerHistoryNonFinancialService;
import com.csc.fsg.life.pplus.arch.service.ProducerOnBoardingTemplateService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;

/* Modifications: ENH1250, T0202 */

@WebService(endpointInterface = "com.csc.fsg.life.webapp.pplus.ws.AgentBGCheckStatus", serviceName = "agentBGCheckStatus")
public class AgentBGCheckServiceImpl implements AgentBGCheckStatus {

	@Autowired
	protected UserContext userContext;
	@Autowired
	protected CommonApplicationConfigBean appContext;
	@Autowired
	ProducerHistoryNonFinancialService producerHistoryNonFinancialService;
	@Autowired
	ProducerOnBoardingTemplateService producerOnBoardingTemplateService;
	@Resource
	WebServiceContext webServiceContext;

	@SuppressWarnings("unused")
	private boolean login(String user, String pwd, String env) {
		// Check LDAP
		char[] userPwd = null;
		try {
			if (pwd != null)
				userPwd = pwd.toCharArray();

			PPlusUserContext userContextPP = (PPlusUserContext) userContext;
			// userContextPP.login(user, userPwd, new EmptyLoginListener());

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		} finally {
			if (userPwd != null)
				Arrays.fill(userPwd, ' ');
		}
		return true;
	}

	public static String getCxfEndpointproperty(MessageContext msgContext, String propertyName) {
		String value = null;
		WrappedMessageContext wContext = (WrappedMessageContext) msgContext;
		if (wContext.getWrappedMessage() != null) {
			Object objValue = wContext.getWrappedMessage().getContextualProperty(propertyName);
			if (objValue != null) {
				value = (String) objValue;
			}
		}
		return value;
	}


	@Override
    @WebMethod(action = "status")
	public @WebResult(name="statusResponse") StatusResponse status(@WebParam(name="statusRequest") StatusRequest statusRequest) {

		// USE HTTP HEADERS FOR BASIC AUTHENTICATION
//		org.apache.cxf.message.Message message = PhaseInterceptorChain.getCurrentMessage();

//		SoapMessage soapMessage = (SoapMessage) message;
//		List<Header> list = soapMessage.getHeaders();
//		for (Header header : list) {
//			System.out.println(((Element) header.getObject()).getNodeName() + " : " + ((Element) header.getObject()).getTextContent());
//		}

		MessageContext messageContext = webServiceContext.getMessageContext();
		String env = getCxfEndpointproperty(messageContext, "env");
		// if(!login(u, up, env)) {
		// throw new ServiceException(new Exception("Invalid Credentials"));
		// }else {
		init(env);
		// }
//		OnlineHistoryModel model = new OnlineHistoryModelImpl();
//		model.setCompanyCode(parameters.getCompanyCode());
//		model.setAgentId(DAOUtils.getJustifiedString(parameters.getAgentId().trim(), 10).toUpperCase());
//		model.setHistRecType("BGCHG");
//		model.setFieldLabel("LB003");
//		List<OnlineHistoryModel> results = producerHistoryNonFinancialService.fetchList(model, userContext);
//		OnlineHistoryModel result = null;
//		ServiceResponse status = new ServiceResponse();
//		if (results.size() >= 1) {
//			result = results.get(0);
//			status.setCompanyCode(result.getCompanyCode());
//			status.setAgentId(result.getAgentId());
//			status.setCode(result.getNewData());
//		} else {
//			// not yet processed or invalid request
//			status.setCompanyCode(parameters.getCompanyCode());
//			status.setAgentId(DAOUtils.getJustifiedString(parameters.getAgentId().trim(), 10).toUpperCase());
//			status.setCode("Q");
//		}
		
		BgcheckModel model = new BgcheckModelImpl();
		model.setCompanyCode(statusRequest.getCompanyCode());
		model.setAgentId(DAOUtils.getJustifiedString(statusRequest.getAgentId().trim(), 10).toUpperCase());
		StatusResponse status = new StatusResponse();
		try {
			List<BgcheckModel> results = producerOnBoardingTemplateService.lookupBGCHECK(model, userContext);
			BgcheckModel result = null;
			
			if (results.size() >= 1) {
				result = results.get(0);
				status.setCompanyCode(result.getCompanyCode());
				status.setAgentId(result.getAgentId());
				status.setRequestStatus(result.getRequestStatus());
				status.setResult(result.getResults());
			} else {
				// not yet processed or invalid request
				status.setCompanyCode(statusRequest.getCompanyCode());
				status.setAgentId(DAOUtils.getJustifiedString(statusRequest.getAgentId().trim(), 10).toUpperCase());
				status.setRequestStatus("Q");
				status.setResult("Q");
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			e.printStackTrace();
		}
		
		return status;
	}
	private void init(String env) {

		// set application environment
		userContext.setApplicationEnvironmentBean(appContext.getEnvironment(env));

		// set the loggedinenvrioment
		userContext.setLoggedInEnvironment(env);

		// userContext.setCompanyCode(getCompanyCode());

		// log environment info
		System.out.println("Environment: " + userContext.getApplicationEnvironment());

	}

}

