package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.producer.bo.MassTerminationRecord;
import com.csc.fsg.life.pplus.producer.bo.PendingMassTerminationRecord;

/**
 *  Modification ENH905B, T0202
 */

@Service("massProducerTerminationService")
public class MassProducerTerminationServiceImpl extends MasterProducerService
		implements MassProducerTerminationService {
	
	public MassProducerTerminationServiceImpl() {
		eventId = "E0031";
	}

	// Add
    public void add(ServiceParam param, MassTerminationRecord massTerminationRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this);
		smi.setEventName("MassProducerTermination2Service.add");
        smi.addInputObject(massTerminationRecord);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, MassTerminationRecord massTerminationRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       // ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this);
    	ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("MassProducerTermination2Service.update");
        smi.addInputObject(massTerminationRecord);
      

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    public void delete(ServiceParam param, PendingMassTerminationRecord massTerminationRecord)
	throws BusinessException, ServiceManagerException
	{
		// build service manager input
	   // ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this);
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0221", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("MassProducerTermination2Service.delete");
	    smi.addInputObject(massTerminationRecord);
	  
	
		// invoke the event using Service Manager
		invoke(param, smi);
	}
    
    /**
	 * Retrieve Agent's details from APR.
	 * 
	 * @param UserContext User session-specific run-time information.
	 * @param AprModel Data container holding the key information for fetching the record.
	 * 
	 * @return List of AprModel records.
	 */ 
    public List<AprModel> selectListFromAPR(UserContext userContext,AprModel aprModel)
    		throws DataAccessException {
    	ServiceParam param = new ServiceParam();
    	param.setUserContext(userContext);
		return masterSelectListFromAPR(param, aprModel);
	}

	/**
	 * Fetches a APR record based upon Company Code and Agent ID
	 * 
	 * @param userContext
	 *            User session-specific run-time information
	 * @param model
	 *            Object containing query parameters
	 * @return AprModel APR record present in the database
	 * @throws DataAccessException
	 */
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) 
			throws DataAccessException {
		return masterInquireAPRByCompanyCodeAgentId(model, context);
	}

	/**
	   Find matching Agreement.
	**/
	public List<AcrModel> selectListFromACR(AcrModel acrmodel, UserContext context)
	{
		return masterSelectListFromACR(acrmodel, context);
	}

	// inquire MPR 
    public List<MprModel> inquireMPR(MprModel model, UserContext context)
    		throws DataAccessException
	{
		return masterInquireMPR(model, context);
	}
    
	public List<AcrHindexModel> inquireACRHINDEX(AcrHindexModel model, UserContext context) 
			throws DataAccessException {
		return this.masterInquireACRHINDEX(model, context);
	}
	
	// Inquire
 	public CompModel getAppointmentIndicator(UserContext context, CompModel model)
 			throws DataAccessException {
 		return masterGetAppointmentIndicator(context, model);
 	}

}
