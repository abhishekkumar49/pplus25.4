package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;

/* Modifications: ENH1259, T0202 */

@Service("officeMaintenanceMultiAddressService")
public class OfficeMaintenanceMultiAddressServiceImpl extends
		MasterProducerService implements OfficeMaintenanceMultiAddressService {

	public OfficeMaintenanceMultiAddressServiceImpl() {
		eventId = "E0300";
	}
    
    // Inquire
    public Object inquireAddresses(ServiceParam param,InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0261", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("OfficeMaintenanceMultiAddressService.inquire");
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
    
    /**
	 * Retrieve AddressDetail records
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param inquiryRequest
	 *            Data container holding the key information used to identify
	 *            the fetched AddressDetail.
	 * 
	 * @return The retrieved instance of AddressDetail.
	 * 
	 * @exception BusinessException
	 * @exception ServiceManagerException
	 */
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException {
		return masterInquireAddress(param, inquiryRequest);
	}

	/**
	 * Adds a new AddressDetail
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * @param addressDetail
	 *            AddressDetail to be added
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	public void add(ServiceParam param, AddressDetail addressDetail) throws BusinessException, ServiceManagerException {
		masterAddAddressPanel(param, addressDetail);
	}

	/**
	 * Updates a selected AddressDetail
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * @param addressDetail
	 *            AddressDetail to be updated
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	public void update(ServiceParam param, AddressDetail addressDetail) throws BusinessException, ServiceManagerException {
		masterUpdateAddressPanel(param, addressDetail);
	}

	/**
	 * Deletes a selected AddressDetail
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * @param addressDetail
	 *            AddressDetail to be deleted
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	public void delete(ServiceParam param, AddressDetail addressDetail) throws BusinessException, ServiceManagerException {
		masterDeleteAddressPanel(param, addressDetail);
	}
    
}
