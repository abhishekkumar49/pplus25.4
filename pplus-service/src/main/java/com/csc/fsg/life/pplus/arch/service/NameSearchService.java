package com.csc.fsg.life.pplus.arch.service;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;

/* Modifications: T0202 */

@ServiceMetaData(functionalId="search.alpha.namesearchService")
public interface NameSearchService extends Service {

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Agency findOfficeAgency(ServiceParam param, Agency requestData) throws BusinessException, DataAccessException;
	
	// InquireNotepads
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireNotepads(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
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
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Producer findProducer(ServiceParam param, Producer producer) throws BusinessException, DataAccessException;
	
}
