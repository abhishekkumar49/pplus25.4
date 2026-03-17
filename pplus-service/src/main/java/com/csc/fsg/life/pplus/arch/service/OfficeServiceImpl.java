package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.dao.AgencyDAO;
import com.csc.fsg.life.pplus.arch.dao.AgencyDAOImpl;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;

/* Modifications: T0202, ENH1312 */

@Service("officeService")
public class OfficeServiceImpl extends MasterProducerService implements
		OfficeService {

	public OfficeServiceImpl() {
		eventId = "E0025";
	}
    
	private AgencyDAO getAgencyDao(UserContext context) {
		return (new AgencyDAOImpl(context));
	}
	
    // Inquire
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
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
    
    public Object inquireAgent(ServiceParam param, InquiryRequest inquiryRequest)
			throws BusinessException, ServiceManagerException {
		return masterInquireAgent(param, inquiryRequest);
	}
    
    @Override
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) 
			throws DataAccessException {
		return this.masterInquireAPRByCompanyCodeAgentId(model, context);
	}
    
    @Override
	public MprModel inquireMPRByMasterCompanyCodeAgentId(MprModel model, UserContext context) 
			throws DataAccessException {
		return this.masterInquireMPRByMasterCompanyCodeAgentId(model, context);
	}
    
    // Update
    public void update(ServiceParam param, AgencyCB agencyCB)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("OfficeAddService.update");
        smi.addInputObject(agencyCB);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, AgencyCB agencyCB)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("OfficeAddService.delete");
        smi.addInputObject(agencyCB);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    @Override
	public void addIdChange(ServiceParam param, IdChange idChange) 
			throws BusinessException, ServiceManagerException {
		this.masterAddIdChange(param, idChange);
	}
    
    @Override
	public List<AgencyModel> getAgencyList(UserContext context, AgencyModel requestModel) throws DataAccessException {
		return getAgencyDao(context).selectListFromAGENCY(requestModel);
	}
}
