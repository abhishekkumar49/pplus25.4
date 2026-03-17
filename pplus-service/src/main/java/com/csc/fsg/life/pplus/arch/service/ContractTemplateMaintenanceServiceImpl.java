package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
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
import com.csc.fsg.life.pplus.arch.dao.AprAprPfContractDao;
import com.csc.fsg.life.pplus.arch.dao.AprAprPfContractDaoImpl;
import com.csc.fsg.life.pplus.arch.dao.AprAprPfDAO;
import com.csc.fsg.life.pplus.arch.dao.AprAprPfDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateUpdate;
import com.csc.fsg.life.pplus.template.bo.ContractTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractTemplateUpdate;

/* Modifications: ENH1290, PPLUSDEV-7142 */

@Service("contractTemplateMaintenanceService")
public class ContractTemplateMaintenanceServiceImpl extends BusinessService
    implements ContractTemplateMaintenanceService
{

	public ContractTemplateMaintenanceServiceImpl() {
		eventId = "E0248";
	}
    
	// Inquire Contracts
    public Object inquireContracts(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0249", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("ContractTemplateMaintenanceService.inquire");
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
    
    
    // Inquire Contract
    public Object inquireContract(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("ContractTemplateMaintenanceService.inquire");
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
    
 // Overloaded Add
    public void addTemplateForDonot(ServiceParam param, ContractTemplateUpdate contractTemplate)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ContractTemplateMaintenanceService.add");
        smi.addInputObject(contractTemplate);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    @Override
   	public Object addTemplate(ServiceParam param, ContractTemplateUpdate contractTemplateUpdateObj)
   			throws BusinessException, ServiceManagerException {
   		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
   		smi.setEventName("Template.update");
   		smi.addInputObject(contractTemplateUpdateObj);

   		// invoke the event using Service Manager

   		ServiceManagerResult result = invoke(param, smi);

   		// verify that we have a result
   		List returnObjects = result.getReturnObjects();
   		if (returnObjects == null || returnObjects.size() == 0)
   			throw new BusinessServiceException("No record found");

   		// return the first return object
   		return returnObjects.get(0);

   	}
    
    // Overloaded Update
    public void updateTemplateForDonot(ServiceParam param, ContractTemplateUpdate contractTemplateUpdate)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ContractTemplateMaintenanceService.update");
        smi.addInputObject(contractTemplateUpdate);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    @Override
	public Object updateTemplate(ServiceParam param, ContractTemplateUpdate contractTemplateUpdateObj)
			throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId , this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ContractTemplateMaintenanceService.update");
		smi.addInputObject(contractTemplateUpdateObj);

		// invoke the event using Service Manager

		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);

	}
    
 // Overloaded Delete
    public void delete(ServiceParam param, ContractTemplate contractTemplate)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ContractTemplateMaintenanceService.delete");
        smi.addInputObject(contractTemplate);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
	@Override
	public List<AprAprPfContractAcrAddrModel> getContractTemplateProducerFilterData(UserContext userContext,
			AprAprPfContractAcrAddrModel model)throws BusinessException, DataAccessException {
		List<AprAprPfContractAcrAddrModel> result = null;
		AprAprPfContractDao aprAprPfDAO = new AprAprPfContractDaoImpl(userContext);
		result = aprAprPfDAO.selectListFromAprAprPfContract(model);
		if (result == null)
			result = new ArrayList<AprAprPfContractAcrAddrModel>();

		return result;
	}
	@Override
	public List<AprAprPfContractAcrAddrModel> getContractTemplateProducerAddFilterData(UserContext userContext,
			AprAprPfContractAcrAddrModel model)throws BusinessException, DataAccessException {
		List<AprAprPfContractAcrAddrModel> result = null;
		AprAprPfContractDao  aprAprPfDAO = new AprAprPfContractDaoImpl(userContext);
		result = aprAprPfDAO.selectListFromAprAprPfContractAdd(model);
		if (result == null)
			result = new ArrayList<AprAprPfContractAcrAddrModel>();

		return result;
	}
		
    
}
