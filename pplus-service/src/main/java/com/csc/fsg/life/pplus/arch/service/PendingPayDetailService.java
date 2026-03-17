package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecordsApayOccursData;

/* Modifications: T0202 */

@ServiceMetaData(functionalId = "producer.financial.pendingpayService")
public interface PendingPayDetailService extends Service
{
    
	// Inquire
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquire(ServiceParam param, ProducerPaymentRecordsApayOccursData producerPaymentRecordsApayOccursData)
    	throws BusinessException, ServiceManagerException;
}
