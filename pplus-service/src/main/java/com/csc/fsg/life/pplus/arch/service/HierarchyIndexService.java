package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;

@ServiceMetaData (functionalId = "producer.maintenance.agreements")
public interface HierarchyIndexService extends Service {
	/**
	 * Fetches CommissionHierarchyIndex
	 * 
	 * @param param
	 *            User session-specific run-time information
	 * @param inquiryRequest
	 *            Data container holding the key information used to identify
	 *            the fetched CommissionHierarchyIndex
	 * @return An instance of CommissionHierarchyIndex object
	 * @throws BusinessException
	 * @throws ServiceManagerException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

}
