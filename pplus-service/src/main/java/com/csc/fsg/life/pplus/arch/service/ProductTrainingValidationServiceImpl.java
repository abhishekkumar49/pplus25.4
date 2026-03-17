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
import com.csc.fsg.life.pplus.producer.bo.ProductTrainingValidation;


@Service("productTrainingValidationService")
public class ProductTrainingValidationServiceImpl extends BusinessService
    implements ProductTrainingValidationService
{

	public ProductTrainingValidationServiceImpl() {
		eventId = "E0004";
	}
	
	@Override
    public Object add(ServiceParam param, ProductTrainingValidation prodTrngValidation)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProductTrainingValidationService.add");
        smi.addInputObject(prodTrngValidation);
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
