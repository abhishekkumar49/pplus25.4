package com.csc.fsg.life.pplus.arch.service;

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
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrx;

/* Modifications: T0202, ENH1273, PPLUSDEV-5873 */

@Service("policyHierarchyReplacementService")
public class PolicyHierarchyReplacementServiceImpl extends MasterPolicyService
		implements PolicyHierarchyReplacementService {

	public PolicyHierarchyReplacementServiceImpl() {
		eventId = "E0190";
	}
  
    // Inquire ProducerGroup
	public Object inquireProducerHierarchy(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		return masterInquireProducerHierarchy(param, inquiryRequest);
	}
    
 // Inquire Agent Name
    public Object inquireAgentName(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0224", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyProducerChangeService.inquireAgentName");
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
    
 // Inquire Agent Hierarchy Change
    public Object inquireChangeAgent(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0225", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyProducerChangeService.inquireChangeAgent");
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
    
    // Update
    public Object update(ServiceParam param, AgentHierarchyChangeTrx agentHierarchyChangeTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0190", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyHierarchyReplacementService.update");
        smi.addInputObject(agentHierarchyChangeTrx);
        
        //invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            return null;
        
        // return the first return object
    	return returnObjects.get(0);
    }
    
    // Add
    public Object add(ServiceParam param, AgentHierarchyChangeTrx agentHierarchyChangeTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0190", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PolicyHierarchyReplacementService.add");
        smi.addInputObject(agentHierarchyChangeTrx);

        //invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            return null;
        
        // return the first return object
    	return returnObjects.get(0);
    }
    
 // Update
    public Object dynamicUpdate(ServiceParam param,String eventId, AgentHierarchyChangeTrx agentHierarchyChangeTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param,eventId.trim(), this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyHierarchyReplacementService.update");
        smi.addInputObject(agentHierarchyChangeTrx);
        
        //invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            return null;
        
        // return the first return object
    	return returnObjects.get(0);
    }
    
    // Dynamic Add
    public Object dynamicAdd(ServiceParam param,String eventId, AgentHierarchyChangeTrx agentHierarchyChangeTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId.trim(), this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PolicyHierarchyReplacementService.add");
        smi.addInputObject(agentHierarchyChangeTrx);

        //invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            return null;
        
        // return the first return object
    	return returnObjects.get(0);
    }
    public AprModel selectAgentNameFromAPR(AprModel model, UserContext context)
			throws DataAccessException {
		return this.masterSelectAgentNameFromAPR(model, context);
	}
	
}
