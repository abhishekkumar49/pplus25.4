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
import com.csc.fsg.life.pplus.arch.bo.PifModel;
import com.csc.fsg.life.pplus.policy.bo.RoleInfo;

/* Modifications: T0202 */

@Service("signingAgentsService")
public class SigningAgentsServiceImpl extends MasterPolicyService implements
		SigningAgentsService {

	public SigningAgentsServiceImpl() {
		eventId = "E0165";
	}
    
	// Overloaded Inquire
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("SigningAgentsService.inquire");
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
	
    // Overloaded Add
    public void add(ServiceParam param, RoleInfo roleInfo)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("SigningAgentsService.add");
		smi.addInputObject(roleInfo);
        
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Overloaded Update
    public void update(ServiceParam param, RoleInfo roleInfo)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("SigningAgentsService.update");
        smi.addInputObject(roleInfo);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Overloaded Delete
    public void delete(ServiceParam param, RoleInfo roleInfo)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("SigningAgentsService.delete");
		smi.addInputObject(roleInfo);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    @Override
	public PifModel selectByPrimaryKey(UserContext context, PifModel requestData) throws DataAccessException {
		return this.masterSelectPifByPrimaryKey(context, requestData);
	}

	@Override
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) throws DataAccessException {
		return this.masterInquireAPRByCompanyCodeAgentId(model, context);
	}
}
