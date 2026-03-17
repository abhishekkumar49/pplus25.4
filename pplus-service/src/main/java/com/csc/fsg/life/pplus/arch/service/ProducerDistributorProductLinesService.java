package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;

/* Modifications: T0202 */

@ServiceMetaData (functionalId = "producer.maintenance.producerdistributorproductlinesService")
public interface ProducerDistributorProductLinesService extends Service
{
    // Inquire
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireProductTrainingRecords(
			ServiceParam param, InquiryRequest inquiryRequest) throws ServiceManagerException, BusinessException;
}
