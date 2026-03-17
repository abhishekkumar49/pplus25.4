package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.TobroModel;
import com.csc.fsg.life.pplus.arch.dao.TobroDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrx;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;

/* Modifications: T0202, ENH1273 */

@Service("producerCorrectionService")
public class ProducerCorrectionServiceImpl extends MasterSearchService
		implements ProducerCorrectionService {

	public ProducerCorrectionServiceImpl() {
		eventId = "E0198";
	}
    
    // Update EA
    public Object updatePolicyAddTransaction(ServiceParam param, PolicyAddTrx policyAddTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerCorrectionService.updatePolicyAdd");
        smi.addInputObject(policyAddTrx);

        //invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            return null;
        
        // return the first return object
    	return returnObjects.get(0);
    }
    
    // Delete EA
    public void deletePolicyAddTransaction(ServiceParam param, PolicyAddTrx policyAddTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerCorrectionService.deletePolicyAdd");
        smi.addInputObject(policyAddTrx);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update GS
    public void updateCoverageAddTransaction(ServiceParam param, CoverageAddTrx coverageAddTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0200", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerCorrectionService.updateCoverageAdd");
        smi.addInputObject(coverageAddTrx);

        //invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete GS
    public void deleteCoverageAddTransaction(ServiceParam param, CoverageAddTrx coverageAddTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0200", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerCorrectionService.deleteCoverageAdd");
        smi.addInputObject(coverageAddTrx);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Inquire TOBRO
	public TobroModel selectByPrimaryKey(TobroModel model, UserContext context)
	throws DataAccessException
	{
		TobroModel result = null;

		TobroDAOImpl tobroDao = new TobroDAOImpl(context);
		result = tobroDao.selectByPrimaryKey(model);
		
		return result;
	}
	
	/**
	 * Returns a Producer Object from the database on the basis of the query
	 * parameters
	 * 
	 * @param param
	 *            User session-specific run-time information
	 * @param producer
	 *            Object containing query parameters
	 * @return An instance of a new producer object
	 * @throws DataAccessException
	 */
	public Producer findProducer(ServiceParam param, Producer request)
			throws DataAccessException {
		return masterfindProducer(param, request);
	}
	
}
