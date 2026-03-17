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
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.NiprModel;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;

/* Modifications: T0202, ENH1382 */

@ServiceMetaData (functionalId="producer.maintenance.demographicsService")
public interface ProducerDemographicsService extends Service {
	

	/**
	 * Adds a new AddressDetail
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * @param addressDetail
	 *            AddressDetail to be added
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void add(ServiceParam param, AddressDetail addressDetail) throws BusinessException, ServiceManagerException;

	/**
	 * Updates a selected AddressDetail
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * @param addressDetail
	 *            AddressDetail to be updated
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, AddressDetail addressDetail) throws BusinessException, ServiceManagerException;

	/**
	 * Deletes a selected AddressDetail
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * @param addressDetail
	 *            AddressDetail to be deleted
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void delete(ServiceParam param, AddressDetail addressDetail) throws BusinessException, ServiceManagerException;
	
	
	/**
	 * Retrieve AddressDetail records
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param inquiryRequest
	 *            Data container holding the key information used to identify
	 *            the fetched AddressDetail.
	 * 
	 * @return The retrieved instance of AddressDetail.
	 * 
	 * @exception BusinessException
	 * @exception ServiceManagerException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	
	// InquireAddresses
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireAddresses(ServiceParam param,InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireAgentCommission(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrHindexModel> inquireACRHINDEX(AcrHindexModel model, UserContext context) throws BusinessException, DataAccessException;
	
	// Update Agreement
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateAgreement(ServiceParam param, AgentCommission agentCommission) throws BusinessException, ServiceManagerException;

	//get Nipr
	public NiprModel selectXmlDataFromNipr(UserContext context, String npnNumber);
	
	public List<NiprModel> selectListXmlDataFromNipr(UserContext context, String npnNumber);
	
}
