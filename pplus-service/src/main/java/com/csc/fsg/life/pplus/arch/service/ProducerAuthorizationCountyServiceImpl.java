package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModel;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.dao.ApptDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.ApptctyDAO;
import com.csc.fsg.life.pplus.arch.dao.ApptctyDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.ProducerCountyAppointmentSegment;

/**
 *  Modification ENH905B, T0202, ENH1323
 */

@Service("producerAuthorizationCountyService")
public class ProducerAuthorizationCountyServiceImpl extends MasterProducerService
    implements ProducerAuthorizationCountyService
{
	public ProducerAuthorizationCountyServiceImpl() {
		eventId = "E0507";
	}
    
    // Add
    public void add(ServiceParam param, ProducerCountyAppointmentSegment producerCountyAppointmentSegment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
    	ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProducerAuthorizationCountyService.add");
        smi.addInputObject(producerCountyAppointmentSegment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, ProducerCountyAppointmentSegment producerCountyAppointmentSegment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
    	ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerAuthorizationCountyService.update");
        smi.addInputObject(producerCountyAppointmentSegment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, ProducerCountyAppointmentSegment producerCountyAppointmentSegment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
    	ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerAuthorizationCountyService.delete");
        smi.addInputObject(producerCountyAppointmentSegment);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Inquire county List
    public List<ApptctyModel> inquireSelectListFromAPPTCTY(ApptctyModel model, UserContext context)
	throws DataAccessException
	{
    	return getApptctyDAO(context).selectListFromAPPTCTY(model);
	}
    
    private ApptctyDAO getApptctyDAO(UserContext userContext) {
		return (new ApptctyDAOImpl(userContext));
	}
    
   //Inquires Unique County Record
    public ApptctyModel getApptctyPrimaryDetails(ApptctyModel model,UserContext context)
	throws BusinessException
	{
    	ApptctyModel result = new ApptctyModelImpl();
			
		try
		{
			ApptctyDAOImpl dao = new ApptctyDAOImpl(context);
			result = dao.selectByPrimaryKey(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
		
		return result;
	}
    
    //Inquires Appointment
    public List<ApptModel> inquireAPPT(ApptModel model, UserContext context)
	throws DataAccessException
	{
    	List<ApptModel> result = null;
    	
		try
		{
			ApptDAOImpl dao = new ApptDAOImpl(context);
			result = dao.selectListFromAPPT(model);
		}
		catch (DataAccessException e)
		{
			try {
				throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
			} catch (BusinessServiceException e1) {
				e1.printStackTrace();
			}
		}
	
		if (result == null)
			result = new ArrayList<ApptModel>();
	
		return result;
    	
	}
	
    @Override
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) 
			throws DataAccessException {
		return this.masterInquireAPRByCompanyCodeAgentId(model, context);
	}
    
    //Inquires Unique County Record
    @Override
	public ApptctyModel getApptctyPrimaryDetailsForAPI(ApptctyModel model, UserContext context)
			throws BusinessException {
		ApptctyModel result = new ApptctyModelImpl();

		try {
			ApptctyDAOImpl dao = new ApptctyDAOImpl(context);
			result = dao.selectByPrimaryKeyForAPI(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return result;
	}
    
}
