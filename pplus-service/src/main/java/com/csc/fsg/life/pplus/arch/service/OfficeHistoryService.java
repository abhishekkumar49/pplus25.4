package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;

/* Modifications: ENH1351 */
/**
 * This class provides services to the Office History Non Financial page.
 */
@ServiceMetaData (functionalId="office.officehistory.maintenanceService")
public interface OfficeHistoryService extends Service{
	/**
	 * Retrieve non financial history records.
	 * 
	 * @param param User session-specific run-time information.
	 * 
	 * @param InquiryRequest Data container holding the key information used to identify
	 *            			 the fetched non financial history records.
	 * 
	 * @return The retrieved instance of non financial history records.
	 * 
	 * @exception BusinessException
	 * @exception ServiceManagerException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
			throws BusinessException, ServiceManagerException;

}
