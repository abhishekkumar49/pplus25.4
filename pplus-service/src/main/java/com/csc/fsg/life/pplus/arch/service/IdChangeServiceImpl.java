package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;

/* Modifications: T0202 */

@Service("idChangeService")
public class IdChangeServiceImpl extends BusinessService
    implements IdChangeService
{
	public IdChangeServiceImpl() {
		eventId = "E0201";
	}
    
    // Add
    public void add(ServiceParam param, IdChange idChange)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("IdChangeService.add");
        smi.addInputObject(idChange);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, IdChange idChange)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("IdChangeService.update");
        smi.addInputObject(idChange);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, IdChange idChange)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("IdChangeService.delete");
        smi.addInputObject(idChange);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
 // Inquire
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0025", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("OfficeAddService.inquire");
		inquiryRequest.setUserContext(param.getUserContext());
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
}
