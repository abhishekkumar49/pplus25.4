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
import com.csc.fsg.life.pplus.producer.bo.ProducerAlternateNamesNameRecords;

/* Modifications: ENH1260, T0202 */

@Service("producerAlternateNameService")
public class ProducerAlternateNameServiceImpl extends BusinessService
		implements ProducerAlternateNameService {

	public ProducerAlternateNameServiceImpl() {
	}
	
	//Update Producer Alternate Names
    public void updateProdAltNames(ServiceParam param, ProducerAlternateNamesNameRecords prodAltNames) throws BusinessException, ServiceManagerException{
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0009", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerAlternateName.update");
        smi.addInputObject(prodAltNames);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
   //Add Producer Alternate Names
    public void addProdAltNames(ServiceParam param, ProducerAlternateNamesNameRecords prodAltNames) throws BusinessException, ServiceManagerException{
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0009", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProducerAlternateName.add");
        smi.addInputObject(prodAltNames);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    //Delete Producer Alternate Names
    public void deleteProdAltNames(ServiceParam param, ProducerAlternateNamesNameRecords prodAltNames) throws BusinessException, ServiceManagerException{
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0009", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerAlternateName.delete");
        smi.addInputObject(prodAltNames);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Inquire for Producer Alternate Names
    public Object inquire(ServiceParam param, InquiryRequest altNamesInquiryRequest) throws BusinessException, ServiceManagerException{
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0011", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("ProducerAlternateName.inquire");
        smi.addInputObject(altNamesInquiryRequest);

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
