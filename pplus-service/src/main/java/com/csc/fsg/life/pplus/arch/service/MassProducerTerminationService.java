package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.producer.bo.MassTerminationRecord;
import com.csc.fsg.life.pplus.producer.bo.PendingMassTerminationRecord;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="producer.maintenance.massProducerTerminationService")
public interface MassProducerTerminationService extends Service
{
    
    // Add
	@ServiceMetaData (serviceEventType = ServiceEventType.ADD)
    public void add(ServiceParam param, MassTerminationRecord massTerminationRecord)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void update(ServiceParam param, MassTerminationRecord massTerminationRecord)
    	throws BusinessException, ServiceManagerException;
    
	@ServiceMetaData (serviceEventType = ServiceEventType.DELETE)
	public void delete(ServiceParam param, PendingMassTerminationRecord massTerminationRecord)
	throws BusinessException, ServiceManagerException;
	
	/**
	 * Retrieve Agent's records
	 * 
	 * @param UserContext User session-specific run-time information.
	 * @param AprModel Data container holding the key information for fetching the record.
	 * 
	 * @return List of AprModel records.
	 * @exception DataAccessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AprModel> selectListFromAPR(UserContext userContext, AprModel aprModel) throws BusinessException, DataAccessException;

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
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) throws BusinessException, DataAccessException;
    
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrModel> selectListFromACR(AcrModel acrmodel, UserContext userContext) throws BusinessException, DataAccessException;
    
    // inquire MPR 
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<MprModel> inquireMPR(MprModel model, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrHindexModel> inquireACRHINDEX(AcrHindexModel model, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public CompModel getAppointmentIndicator(UserContext context, CompModel model) throws BusinessException, DataAccessException;
	
}
