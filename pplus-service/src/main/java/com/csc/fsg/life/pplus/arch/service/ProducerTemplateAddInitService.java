package com.csc.fsg.life.pplus.arch.service;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="templates.add.templateaddService")
public interface ProducerTemplateAddInitService extends Service {

	/**
	 * Retrieve Agent Template record
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param inquiryRequest
	 *            Data container holding the key information used to identify
	 *            the fetched Agent Template record.
	 * 
	 * @return The retrieved instance of AgentTemplateCopyObject.
	 * 
	 * @exception BusinessException
	 * @exception ServiceManagerException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireTemplate(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	/**
	 * Retrieve Agent Personal record
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param inquiryRequest
	 *            Data container holding the key information used to identify
	 *            the fetched Agent Personal record.
	 * 
	 * @return The retrieved instance of AgentPersonal.
	 * 
	 * @exception BusinessException
	 * @exception ServiceManagerException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireAgent(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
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
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) throws BusinessException, DataAccessException;

}
