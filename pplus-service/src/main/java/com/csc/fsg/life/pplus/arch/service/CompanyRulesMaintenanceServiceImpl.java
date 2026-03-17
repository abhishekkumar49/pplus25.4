package com.csc.fsg.life.pplus.arch.service;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.dao.CompDAO;
import com.csc.fsg.life.pplus.arch.dao.CompDAOImpl;
import com.csc.fsg.life.pplus.office.bo.CompanyRules;

/* Modifications: ENH1154 */

@Service("companyRulesMaintenanceService")
public class CompanyRulesMaintenanceServiceImpl extends BusinessService
    implements CompanyRulesMaintenanceService
{

	public CompanyRulesMaintenanceServiceImpl() {
		eventId = "E0043";
	}
    
    // Inquire
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("CompanyRulesMaintenanceService.inquire");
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
    
    // Update
    public void update(ServiceParam param, CompanyRules companyRules)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("CompanyRulesMaintenanceService.update");
        smi.addInputObject(companyRules);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Inquire
	public CompModel getUpdateModeIndicator(ServiceParam param, CompModel model)
			throws DataAccessException {
		CompDAO compDao = new CompDAOImpl(param.getUserContext());
		return compDao.selectUpdateModeIndFromCOMP(model);
	}
	
	// Inquire
	public CompModel getAppointmentIndicator(UserContext context, CompModel model)
			throws DataAccessException {
		CompDAO compDao = new CompDAOImpl(context);
		return compDao.selectAppointmentIndFromCOMP(model);
	}
}
