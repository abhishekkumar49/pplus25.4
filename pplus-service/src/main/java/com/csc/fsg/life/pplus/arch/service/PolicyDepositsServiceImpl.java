package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CovcommModel;
import com.csc.fsg.life.pplus.arch.bo.PcrModel;
import com.csc.fsg.life.pplus.arch.bo.Pcrs1Model;
import com.csc.fsg.life.pplus.arch.dao.CovcommDAO;
import com.csc.fsg.life.pplus.arch.dao.CovcommDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PcrDAO;
import com.csc.fsg.life.pplus.arch.dao.PcrDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Pcrs1DAO;
import com.csc.fsg.life.pplus.arch.dao.Pcrs1DAOImpl;
import com.csc.fsg.life.pplus.policy.bo.PaymentTransaction;

/* Modifications: PPLUSDEV-5871, ENH1292 */

@Service("policyDepositsService")
public class PolicyDepositsServiceImpl extends BusinessService
    implements PolicyDepositsService
{

	public PolicyDepositsServiceImpl() {
		eventId = "E0207";
	}
	// Add
    public Object add(ServiceParam param, PaymentTransaction  paymentTransaction)
    	throws BusinessException, ServiceManagerException
    	{
	    	// build service manager input
	        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
			smi.setEventName("AppointmentMaintenanceService.add");
	        smi.addInputObject(paymentTransaction);
	
	     // invoke the event using Service Manager
	     	ServiceManagerResult result = invoke(param, smi);

	     			// verify that we have a result
	     	List returnObjects = result.getReturnObjects();
	     		if (returnObjects == null || returnObjects.size() == 0)
	     			return null;

	     		// return the first return object
	     		return returnObjects.get(0);
    	}
    
    // Update
    public Object update(ServiceParam param, PaymentTransaction paymentTransaction)
    	throws BusinessException, ServiceManagerException
    	{
	    	// build service manager input
	        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
			smi.setEventName("AppointmentMaintenanceService.update");
	        smi.addInputObject(paymentTransaction);
	
			// invoke the event using Service Manager
	        ServiceManagerResult result = invoke(param, smi);

 			// verify that we have a result
	        List returnObjects = result.getReturnObjects();
	        if (returnObjects == null || returnObjects.size() == 0)
	        	return null;

	        // return the first return object
	        return returnObjects.get(0);
}
    	
    
    // Inquire COVCOMM
	public List<CovcommModel> inquireCOVCOMM(CovcommModel covcommModel, UserContext context)
		throws DataAccessException
	{
		List<CovcommModel> result = new ArrayList<CovcommModel>();
		
		CovcommDAO covcommDao = new CovcommDAOImpl(context);	
		result = covcommDao.selectListFromCOVCOMM(covcommModel);

		if (result == null)
			result = new ArrayList<CovcommModel>();

		return result;
		
	}
	
	// Inquire PCRS1
	public List<Pcrs1Model> inquirePCRS1(Pcrs1Model pcrs1Model, UserContext context)
		throws DataAccessException
	{
		
		List<Pcrs1Model> result = new ArrayList<Pcrs1Model>();
		
		Pcrs1DAO pcrs1Dao = new Pcrs1DAOImpl(context);
		result = pcrs1Dao.selectListFromPCRS1(pcrs1Model);

		if (result == null)
			result = new ArrayList<Pcrs1Model>();

		return result;
		
	}
	
	public List <PcrModel> selectListFromPCR(PcrModel model, UserContext context)
	throws DataAccessException
	{
		List<PcrModel> result = new ArrayList<PcrModel>();
		
		PcrDAO pcrDao = new PcrDAOImpl(context);
		result = pcrDao.selectListFromPCR(model);

		if (result == null)
			result = new ArrayList<PcrModel>();

		return result;
	}

	// Add
	public Object addRealTime(ServiceParam param, PaymentTransaction paymentTransaction)
			throws BusinessException, ServiceManagerException {

		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "REALT", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("AppointmentMaintenanceService.add");
		smi.addInputObject(paymentTransaction);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			return null;

		// return the first return object
		return returnObjects.get(0);
	}
		
	// Update Real Time
	public Object updateRealTime(ServiceParam param, PaymentTransaction paymentTransaction)
			throws BusinessException, ServiceManagerException {
		// build service manager input

		ServiceManagerInput smi = new ServiceManagerInput(param, "REALT", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AppointmentMaintenanceService.update");
		smi.addInputObject(paymentTransaction);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			return null;

		// return the first return object
		return returnObjects.get(0);
	}
}
