package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.dao.AprAprPfDAO;
import com.csc.fsg.life.pplus.arch.dao.AprAprPfDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateUpdate;

/* Modifications: T0202, ENH1290 */

@Service("producerTemplateMaintenanceService")
public class ProducerTemplateMaintenanceServiceImpl extends
		MasterProducerService implements ProducerTemplateMaintenanceService {

	@Override
	public Object inquireTemplate(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		return this.masterInquireTemplate(param, inquiryRequest);
	}

	@Override
	public void updateTemplateForDonot(ServiceParam param, AgentTemplateUpdate agentTemplateUpdateObj)
			throws BusinessException, ServiceManagerException {
		this.masterUpdateTemplate(param, agentTemplateUpdateObj);
	}

	@Override
	public Object updateTemplate(ServiceParam param, AgentTemplateUpdate agentTemplateUpdateObj)
			throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0246", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Template.update");
		smi.addInputObject(agentTemplateUpdateObj);

		// invoke the event using Service Manager
				
		ServiceManagerResult result = invoke(param, smi);

				// verify that we have a result
				List returnObjects = result.getReturnObjects();
				if (returnObjects == null || returnObjects.size() == 0)
					throw new BusinessServiceException("No record found");

				// return the first return object
				return returnObjects.get(0);
		
	}

	@Override
	public void deleteTemplate(ServiceParam param, AgentTemplate agentTemplate)
			throws BusinessException, ServiceManagerException {
		this.masterDeleteTemplate(param, agentTemplate);
	}
	
	public List<AprAprPfContractAcrAddrModel> getProducerList(AprAprPfContractAcrAddrModel model, UserContext context)
			throws DataAccessException {
		List<AprAprPfContractAcrAddrModel> result = null;

		AprAprPfDAO dao = new AprAprPfDAOImpl(context);
		result = dao.selectListFromAprByCompanyCodeAndTemplateId(model);

		if (result == null)
			result = new ArrayList<AprAprPfContractAcrAddrModel>();

		return result;
	}

	 // Inquire
    public Agency inquireAgency(ServiceParam param, Agency requestModel)
    	throws BusinessException, ServiceManagerException {
    	return this. masterFindOfficeAgency(param, requestModel);
    }
}
