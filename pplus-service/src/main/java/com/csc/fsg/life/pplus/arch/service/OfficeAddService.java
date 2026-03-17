package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="office.add.officeAddService")
public interface OfficeAddService extends Service {

	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void add(ServiceParam param, AgencyCB agencyCB) throws BusinessException, ServiceManagerException;
	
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
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireAgent(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
}
