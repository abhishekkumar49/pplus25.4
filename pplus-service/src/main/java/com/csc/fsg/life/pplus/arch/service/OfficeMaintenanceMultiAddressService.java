package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;

/* Modifications: ENH1259, T0202 */

@ServiceMetaData (functionalId="office.maintenance.officeaddressService")
public interface OfficeMaintenanceMultiAddressService extends Service {

	// InquireAddresses
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireAddresses(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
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
	
	
}
