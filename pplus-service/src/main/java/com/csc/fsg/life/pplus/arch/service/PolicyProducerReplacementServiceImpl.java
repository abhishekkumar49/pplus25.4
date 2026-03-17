package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.policy.bo.AdvanceBalanceAdjustmentTrx;
import com.csc.fsg.life.pplus.policy.bo.AgentChangeTransaction;

/* Modifications: T0202, ENH1273, ENH1292 */

@Service("policyProducerReplacementService")
public class PolicyProducerReplacementServiceImpl extends MasterPolicyService
		implements PolicyProducerReplacementService {

	public PolicyProducerReplacementServiceImpl() {
		eventId = "E0189";
	}
    
	// Inquire
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0036", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyProducerReplacementService.inquire");
        smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            throw new BusinessServiceException("No record found");
        
        // return the first return object
    	return returnObjects.get(0);
    }
	
    
    
    // Add
	public Object add(ServiceParam param, AgentChangeTransaction agentChangeTransaction)
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PolicyProducerReplacementService.add");
		smi.addInputObject(agentChangeTransaction);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			return null;

		// return the first return object
		return returnObjects.get(0);
	}

	// Add
	public Object addR(ServiceParam param, AgentChangeTransaction agentChangeTransaction)
			throws BusinessException, ServiceManagerException {

		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "REALT", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PolicyProducerReplacementService.add");
		smi.addInputObject(agentChangeTransaction);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			return null;

		// return the first return object
		return returnObjects.get(0);
	}
		
    // Update
	public Object update(ServiceParam param, AgentChangeTransaction agentChangeTransaction)
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyProducerReplacementService.update");
		smi.addInputObject(agentChangeTransaction);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			return null;

		// return the first return object
		return returnObjects.get(0);
	}
	
	// Update Real Time
	public Object updateR(ServiceParam param, AgentChangeTransaction agentChangeTransaction)
			throws BusinessException, ServiceManagerException {
		// build service manager input

		ServiceManagerInput smi = new ServiceManagerInput(param, "REALT", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyProducerReplacementService.update");
		smi.addInputObject(agentChangeTransaction);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			return null;

		// return the first return object
		return returnObjects.get(0);
	}
        
    // Inquire Agent Name
	public Object inquireAgentName(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException,
			ServiceManagerException {
		return masterInquireAgentName(param, inquiryRequest);
	}
  
}
