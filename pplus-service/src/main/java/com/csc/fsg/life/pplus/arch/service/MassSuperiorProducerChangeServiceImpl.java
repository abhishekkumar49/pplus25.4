package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.office.bo.MassSupProdChange;

/* Modifications: T0202 */

@Service("massSuperiorProducerChangeService")
public class MassSuperiorProducerChangeServiceImpl extends
		MasterProducerService implements MassSuperiorProducerChangeService {

	public MassSuperiorProducerChangeServiceImpl() {
		eventId = "E0197";
	}

    // Add
    public void add(ServiceParam param, MassSupProdChange massSupProdChange)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("MassSuperiorProducerChangeService.add");
        smi.addInputObject(massSupProdChange);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, MassSupProdChange massSupProdChange)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("MassSuperiorProducerChangeService.update");
        smi.addInputObject(massSupProdChange);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Inquire Agent Name
    public Object inquireAgentName(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	return masterInquireAgentName(param, inquiryRequest);
    }
}
