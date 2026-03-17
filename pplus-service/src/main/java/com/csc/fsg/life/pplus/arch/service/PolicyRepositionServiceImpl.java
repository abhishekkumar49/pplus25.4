package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.policy.bo.RepositionTrx;

/* Modifications: PPLUSDEV-5875*/


@Service("policyRepositionService")
public class PolicyRepositionServiceImpl extends BusinessService
    implements PolicyRepositionService
{

	public PolicyRepositionServiceImpl() {
		eventId = "E0209";
	}
    
    // Add
    public void add(ServiceParam param, RepositionTrx repositionTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PolicyRepositionService.add");
        smi.addInputObject(repositionTrx);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
   
    // Delete
    public void update(ServiceParam param, RepositionTrx repositionTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyRepositionService.delete");
        smi.addInputObject(repositionTrx);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
 
 // Add
    public void dynamicAdd(ServiceParam param,String eventId ,RepositionTrx repositionTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PolicyRepositionService.add");
        smi.addInputObject(repositionTrx);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
   
    // Delete
    public void dynamicUpdate(ServiceParam param, String eventId ,RepositionTrx repositionTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyRepositionService.delete");
        smi.addInputObject(repositionTrx);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
}
