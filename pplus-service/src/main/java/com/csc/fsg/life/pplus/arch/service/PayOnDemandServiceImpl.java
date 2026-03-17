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
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.PayOnDemandRecord;

/* Modifications: ENH1243 */

@Service("payOnDemandService")
public class PayOnDemandServiceImpl extends BusinessService implements
		PayOnDemandService {
	
	// Inquire
	public Object inquire(ServiceParam param, InquiryRequest payOnDemandRequest)
			throws BusinessException, ServiceManagerException {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0287", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PayOnDemandService.inquire");
        smi.addInputObject(payOnDemandRequest);

		// invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            throw new BusinessServiceException("No record found");
        
        // return the first return object
    	return returnObjects.get(0);
    }
	
	// Inquire
	public Object inquireProducer(ServiceParam param, InquiryRequest payOnDemandRequest)
			throws BusinessException, ServiceManagerException {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0288", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PayOnDemandService.inquireProducer");
        smi.addInputObject(payOnDemandRequest);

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
    public void add(ServiceParam param, PayOnDemandRecord podRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0516", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PayOnDemandService.add");
        smi.addInputObject(podRecord);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
}
