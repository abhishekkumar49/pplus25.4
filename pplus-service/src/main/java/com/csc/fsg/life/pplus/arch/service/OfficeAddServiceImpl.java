package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;

/* Modifications: T0202 */

@Service("officeAddService")
public class OfficeAddServiceImpl extends MasterProducerService implements
		OfficeAddService {

	public OfficeAddServiceImpl() {
		eventId = "E0025";
	}
    
    // Add
    public void add(ServiceParam param, AgencyCB agencyCB)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("OfficeAddService.add");
        smi.addInputObject(agencyCB);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    /**
	 * Retrieve Agent Personal record
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param inquiryRequest
	 *            Data container holding the key information used to identify
	 *            the fetched Agent Personal record.
	 * 
	 * @return The retrieved instance of AgentPersonal.
	 * 
	 * @exception BusinessException
	 * @exception ServiceManagerException
	 */
    public Object inquireAgent(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException {
		return masterInquireAgent(param, inquiryRequest);
	}
}
