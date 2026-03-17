package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.PayOnDemandRecord;

/* Modifications: ENH1243, T0202 */

@ServiceMetaData(functionalId = "producer.financial.payondemandService")
public interface PayOnDemandService extends Service {

	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquire(ServiceParam param, InquiryRequest payOnDemandRequest)
			throws BusinessException, ServiceManagerException;
	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireProducer(ServiceParam param, InquiryRequest payOnDemandRequest)
			throws BusinessException, ServiceManagerException;
	
	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void add(ServiceParam param, PayOnDemandRecord podRecord)
			throws BusinessException, ServiceManagerException;
	
}
