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
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.TobroModel;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransaction;

/* Modifications: ENH1146B, T0202, ENH1273 , PPLUS-5870*/

@Service("policyProducerChangeService")
public class PolicyProducerChangeServiceImpl extends MasterPolicyService
    implements PolicyProducerChangeService
{

	public PolicyProducerChangeServiceImpl() {
		eventId = "E0217";
	}
    
    // Inquire ProducerGroup
    public Object inquireProducerGroup(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyProducerChangeService.inquireProducerGroup");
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
    
	public List<TobroModel> getErrorMessagesByCompanyCodeAndErrorCodes(TobroModel model, UserContext context)
			throws BusinessException, DataAccessException {
		return masterGetErrorMessagesByCompanyCodeAndErrorCodes(model, context);
	}
    
    // Add
    public Object add(ServiceParam param, WritingAgentChangeTransaction writingAgentChangeTransaction)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0206", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PolicyProducerChangeService.add");
        smi.addInputObject(writingAgentChangeTransaction);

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
    public Object update(ServiceParam param, WritingAgentChangeTransaction writingAgentChangeTransaction)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0206", this, ServiceManagerInput.EVENT_MODE_UPDATE);
    	smi.setEventName("PolicyProducerChangeService.update");
        smi.addInputObject(writingAgentChangeTransaction);

      //invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            return null;
        
        // return the first return object
    	return returnObjects.get(0);
    }
    
 // DynamicUpdate
    public Object dynamicUpdate(ServiceParam param, String processesType ,WritingAgentChangeTransaction writingAgentChangeTransaction)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        //ServiceManagerInput smi = new ServiceManagerInput(param, "E0206", this, ServiceManagerInput.EVENT_MODE_UPDATE);
    	ServiceManagerInput smi = new ServiceManagerInput(param, processesType.trim(), this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyProducerChangeService.update");
        smi.addInputObject(writingAgentChangeTransaction);

      //invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            return null;
        
        // return the first return object
    	return returnObjects.get(0);
    }
 
    // DynamicAdd
    
    public Object dynamicAdd(ServiceParam param,String processesType,WritingAgentChangeTransaction writingAgentChangeTransaction)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, processesType.trim(), this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PolicyProducerChangeService.add");
        smi.addInputObject(writingAgentChangeTransaction);

        //invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            return null;
        
        // return the first return object
    	return returnObjects.get(0);
    }

}
