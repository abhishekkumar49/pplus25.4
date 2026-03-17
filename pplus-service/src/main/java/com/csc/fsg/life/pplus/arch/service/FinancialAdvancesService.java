package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="producer.financial.advancesService")
public interface FinancialAdvancesService extends Service {

	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	// Inquire Agent Name
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireAgentName(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
}
