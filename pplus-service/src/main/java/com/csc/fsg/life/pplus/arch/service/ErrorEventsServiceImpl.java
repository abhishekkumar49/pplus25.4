package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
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
import com.csc.fsg.life.pplus.arch.bo.ErrorEvent;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.bo.Rtrxs2TobroModel;
import com.csc.fsg.life.pplus.arch.bo.TobroModel;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAO;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Rtrxs2TobroDAO;
import com.csc.fsg.life.pplus.arch.dao.Rtrxs2TobroDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobroDAO;
import com.csc.fsg.life.pplus.arch.dao.TobroDAOImpl;

/* Modifications: T0202, ENH1273, ENH1291 */

@Service("errorEventsService")
public class ErrorEventsServiceImpl extends MasterSearchService implements
		ErrorEventsService {

	public ErrorEventsServiceImpl() {
		eventId = "E0220";
	}
    
    // Inquire
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("ErrorEventsService.inquire");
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
    
    // Delete
    public void delete(ServiceParam param, ErrorEvent errorEvent)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ErrorEventsService.delete");
        smi.addInputObject(errorEvent);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    public void deleteTrxFromRtrx(RtrxModel model, UserContext context)
	throws DataAccessException
	{
    	RtrxDAO rtrxDao = new RtrxDAOImpl(context);
    	rtrxDao.deleteRtrx(model);
		
	}
    
    public List<RtrxModel> SelectListFromRtrx(RtrxModel model, UserContext context)
	throws BusinessException
	{
		List<RtrxModel> result = null;
	
		try
		{
			
			RtrxDAO rtrxDao = new RtrxDAOImpl(context);
	    	result=rtrxDao.selectListFromRTRX(model);
			
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
	
		if (result == null)
			result = new ArrayList<RtrxModel>();
	
		return result;
	}
    
	public List<RtrxModel> getAllErrorEventRecords(RtrxModel requestData, UserContext context)
			throws BusinessException {
		List<RtrxModel> result = null;

		try {

			RtrxDAO rtrxDao = new RtrxDAOImpl(context);
			result = rtrxDao.selectAllErrorEventRecords(requestData);

		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (result == null)
			result = new ArrayList<RtrxModel>();

		return result;
	}
    
	@SuppressWarnings("unchecked")
	public List<TobroModel> selectErrorMessagesFromTOBROByErrorCodes(TobroModel model, UserContext context)
			throws BusinessException {
		List<TobroModel> result = null;

		try {

			TobroDAO tobroDao = new TobroDAOImpl(context);
			result = tobroDao.selectErrorMessagesFromTOBROByErrorCodes(model);

		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (result == null)
			result = new ArrayList<TobroModel>();

		return result;
	}
    
    // Pending Events Inquiry
    public Object inquiryTrxArea(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException {
    	return masterInquiryTrxArea(param, inquiryRequest);
    }
    
    public Producer findProducer(ServiceParam param, Producer request)
			throws DataAccessException {
		return masterfindProducer(param, request);
	}
    
	public Object findPolicy(ServiceParam param, InquiryRequest inquiryRequest)
			throws BusinessException, ServiceManagerException {
		return masterFindPolicy(param, inquiryRequest);
	}	
	
	public Object inquireAgent(ServiceParam param, InquiryRequest inquiryRequest)
			throws BusinessException, ServiceManagerException {
		return masterInquireAgent(param, inquiryRequest);
	}
    	
	public AgencyModel selectByPrimaryKey(UserContext context,
			AgencyModel requestModel) throws DataAccessException {
		return masterSelectAgencyByPrimaryKey(context, requestModel);
	}
	
	public List<Rtrxs2TobroModel> selectListFromRtrxs2Tobro(UserContext context, Rtrxs2TobroModel requestModel)
			throws DataAccessException {

		Rtrxs2TobroDAO rtrxDao = new Rtrxs2TobroDAOImpl(context);
		return rtrxDao.selectListFromRtrxs2Tobro(requestModel);
	}
}
