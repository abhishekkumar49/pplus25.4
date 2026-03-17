package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.dao.AprAddrDAO;
import com.csc.fsg.life.pplus.arch.dao.AprAddrDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.producer.bo.AddressDetailUpdate;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateUpdate;

/*Modifications: ENH1290*/


@Service("addressTemplateMaintenanceService")
public class AddressTemplateMaintenanceServiceImpl extends BusinessService
    implements AddressTemplateMaintenanceService
{

	public AddressTemplateMaintenanceServiceImpl() {
		eventId = "E0260";
	}
    
    // Inquire
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input

        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AddressTemplateMaintenanceService.inquire");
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
    
    // Add
    public void add(ServiceParam param, AddressDetail addressDetail)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("AddressTemplateMaintenanceService.add");
        smi.addInputObject(addressDetail);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void updateTemplateForDonot(ServiceParam param, AddressDetailUpdate addressDetailUpdateObj)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AddressTemplateMaintenanceService.update");
        smi.addInputObject(addressDetailUpdateObj);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
	@Override
	public Object updateTemplate(ServiceParam param, AddressDetailUpdate addressDetailUpdateObj)
			throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AddressTemplateMaintenanceService.update");
		smi.addInputObject(addressDetailUpdateObj);

		// invoke the event using Service Manager

		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);

	}

    // Delete
    public void delete(ServiceParam param, AddressDetail addressDetail)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("AddressTemplateMaintenanceService.delete");
        smi.addInputObject(addressDetail);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    @Override
	public List<AprAprPfContractAcrAddrModel> updateProducerAddressFilter(UserContext userContext, AprAprPfContractAcrAddrModel model)
			throws DataAccessException {
		
    	AprAddrDAO dao = new AprAddrDAOImpl(userContext);
		return dao.selectListFromAprAddrByCompanyCodeAndTemplateId(model);
	}
}
