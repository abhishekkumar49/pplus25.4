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
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ContedModel;
import com.csc.fsg.life.pplus.arch.bo.ContedModelImpl;
import com.csc.fsg.life.pplus.arch.dao.AprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.ContedDAO;
import com.csc.fsg.life.pplus.arch.dao.ContedDAOImpl;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerContEducationSegment;

/* Modifications: ENH1248, T0202, ENH1312 */

@Service("producerAuthorizationContEducationService")
public class ProducerAuthorizationContEducationServiceImpl extends MasterProducerService
    implements ProducerAuthorizationContEducationService
{
	public ProducerAuthorizationContEducationServiceImpl() {
		eventId = "E0509";
	}
	
	//Inquires MasterCompanyCode and MasterAgentId from APR Table
	public AprModel getCmpnyCodeAgntId(AprModelImpl model,UserContext context)
	throws BusinessException
	{
		AprModel result = new AprModelImpl();
			
		try
		{
			AprDAOImpl dao = new AprDAOImpl(context);
			result = dao.selectByCompanyCodeAgentId(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
		
		if (result == null)
			result = new AprModelImpl();
		
		return result;
	}
	
	//Inquires Index
	public List<ContedModel> getContedIndex(ContedModelImpl model, UserContext context)
	throws BusinessException
	{
		List<ContedModel> result = null;
	
		try
		{
			ContedDAOImpl dao = new ContedDAOImpl(context);
			result = dao.selectListFromCONTED(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
	
		if (result == null)
			result = new ArrayList<ContedModel>();
	
		return result;
}
	//Inquires Index report
	public List<ContedModel> getContedIndexReport(ContedModel model, UserContext context)
	throws BusinessException
	{
		List<ContedModel> result = null;
		try
		{
			ContedDAOImpl dao = new ContedDAOImpl(context);
			result = dao.selectListFromCONTEDReport(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
		if (result == null)
			result = new ArrayList<ContedModel>();
		return result;
} 
	public void exportData(ContedModel model, UserContext context)
			throws DataAccessException {

			ContedDAOImpl dao = new ContedDAOImpl(context);
			 dao.insertDataCONTED(model);

	}
	//Inquires Detail Fields
	public ContedModel getContedDetails(ContedModelImpl model,PPlusUserContext context)
	throws BusinessException
	{
		ContedModel result = new ContedModelImpl();
			
		try
		{
			ContedDAOImpl dao = new ContedDAOImpl(context);
			result = dao.selectByPrimaryKey(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
		
		if (result == null)
			result = new ContedModelImpl();
		
		return result;
	}
	
    
    // Add
    public void add(ServiceParam param, ProducerContEducationSegment producerContEducationSegment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
    	ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProducerAuthorizationContedService.add");
        smi.addInputObject(producerContEducationSegment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, ProducerContEducationSegment producerContEducationSegment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AgreementInquiryMaintenanceService.update");
        smi.addInputObject(producerContEducationSegment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, ProducerContEducationSegment producerContEducationSegment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("AgreementInquiryMaintenanceService.delete");
        smi.addInputObject(producerContEducationSegment);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    @Override
	public int getContedExportRecord(ContedModel model, UserContext context)
			throws BusinessServiceException {
		int result = 0;

		try {
			ContedDAOImpl dao = new ContedDAOImpl(context);
			result = dao.selectContedExportRecordCount(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause()
					.getMessage());
		}

		return result;

	}
    
    @Override
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) 
			throws DataAccessException {
		return this.masterInquireAPRByCompanyCodeAgentId(model, context);
	}

	@Override
	public ContedModel getContinuedEducationRecord(UserContext context, ContedModel model)
			throws BusinessException, DataAccessException {
		ContedDAO contedDao= new ContedDAOImpl(context);
		return contedDao.selectByPrimaryKey(model);
	}
}
