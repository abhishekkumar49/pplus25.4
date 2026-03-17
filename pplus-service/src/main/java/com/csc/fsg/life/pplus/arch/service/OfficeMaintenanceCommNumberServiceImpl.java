package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;

/* Modifications: T0202 */

@Service("officeMaintenanceCommNumberService")
public class OfficeMaintenanceCommNumberServiceImpl extends
		MasterProducerService implements OfficeMaintenanceCommNumberService {

	public OfficeMaintenanceCommNumberServiceImpl() {
	}
    
    //Inquire Communication Numbers		
	public Object inquireCommunicationNo(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException{
    	// build service manager input
      	
        return masterInquireOffice(param, inquiryRequest);
    }
    
    // Update
    public void update(ServiceParam param, AgencyCB agencyCB)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0300", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("OfficeMaintenanceMultiAddressService.update");
        smi.addInputObject(agencyCB);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
}
