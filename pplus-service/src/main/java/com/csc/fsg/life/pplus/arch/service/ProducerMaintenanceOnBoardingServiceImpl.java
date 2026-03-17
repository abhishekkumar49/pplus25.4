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
import com.csc.fsg.life.pplus.arch.bo.BgcextModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.dao.BgcextDAO;
import com.csc.fsg.life.pplus.arch.dao.BgcextDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.ProducerOnBoardingRecord;

/* Modifications: ENH1247, PPLUS-313*/

@Service("producerMaintenanceOnBoardingService")
public class ProducerMaintenanceOnBoardingServiceImpl extends BusinessService
    implements ProducerMaintenanceOnBoardingService
{
	
	public ProducerMaintenanceOnBoardingServiceImpl() {
		eventId = "E0101";
	}
    
    // Add
    public void add(ServiceParam param, ProducerOnBoardingRecord producerOnBoardingRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProducerMaintenanceOnBoardingService.add");
        smi.addInputObject(producerOnBoardingRecord);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, ProducerOnBoardingRecord producerOnBoardingRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerMaintenanceOnBoardingService.update");
        smi.addInputObject(producerOnBoardingRecord);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, ProducerOnBoardingRecord producerOnBoardingRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerMaintenanceOnBoardingService.delete");
        smi.addInputObject(producerOnBoardingRecord);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Inquire
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0278", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("ProducerMaintenanceOnBoardingServic.inquire");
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
    
    //Add data in BGCEXT table for extract generation
    public void insertExtractData(BgcextModel model, UserContext context)
	throws DataAccessException {
    	getBgcextDAO(context).insertBGCEXT(model);
    	
    }
    
    private BgcextDAO getBgcextDAO(UserContext userContext) {
		return (new BgcextDAOImpl(userContext));
	}
    
    //Select records from BGCEXT table
    public List<BgcextModel> selectListFromBGCEXT(BgcextModel model, UserContext context)
    throws DataAccessException	{
    	List<BgcextModel> result = null;

    	BgcextDAO bgcextDAO = new BgcextDAOImpl(context);
    	result = bgcextDAO.selectListFromBGCEXT(model);
    			
    	if (result == null)
    		result = new ArrayList<BgcextModel>();

    	return result;
    }
}
