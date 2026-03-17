package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.BgcheckModel;
import com.csc.fsg.life.pplus.arch.dao.BgcheckDAO;
import com.csc.fsg.life.pplus.arch.dao.BgcheckDAOImpl;
import com.csc.fsg.life.pplus.template.bo.ProducerOnBoardingTemplateRecord;

/* Modifications: ENH1247, ENH1250*/

@Service("producerOnBoardingTemplateService")
public class ProducerOnBoardingTemplateServiceImpl extends BusinessService
    implements ProducerOnBoardingTemplateService
{
	
	public ProducerOnBoardingTemplateServiceImpl() {
		eventId = "E0285";
	}
    
    // Add
    public void add(ServiceParam param, ProducerOnBoardingTemplateRecord producerOnBoardingTemplateRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProducerOnBoardingTemplateService.add");
        smi.addInputObject(producerOnBoardingTemplateRecord);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, ProducerOnBoardingTemplateRecord producerOnBoardingTemplateRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerOnBoardingTemplateService.update");
        smi.addInputObject(producerOnBoardingTemplateRecord);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, ProducerOnBoardingTemplateRecord producerOnBoardingTemplateRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerOnBoardingTemplateService.delete");
        smi.addInputObject(producerOnBoardingTemplateRecord);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Inquire
    @SuppressWarnings("unchecked")
	public List<BgcheckModel> selectListFromBGCHECK(BgcheckModel model, UserContext context)
    throws DataAccessException	{
    	List<BgcheckModel> result = null;

    	BgcheckDAO bgcheckDAO = new BgcheckDAOImpl(context);
    	result = bgcheckDAO.selectListFromBGCHECK(model);
    			
    	if (result == null)
    		result = new ArrayList<BgcheckModel>();

    	return result;
    }

    // Inquire
    @SuppressWarnings("unchecked")
	public List<BgcheckModel> lookupBGCHECK(BgcheckModel model, UserContext context)
    throws DataAccessException	{
    	List<BgcheckModel> result = null;

    	BgcheckDAO bgcheckDAO = new BgcheckDAOImpl(context);
    	result = bgcheckDAO.lookupBGCHECK(model);
    			
    	if (result == null)
    		result = new ArrayList<BgcheckModel>();

    	return result;
    }
}
