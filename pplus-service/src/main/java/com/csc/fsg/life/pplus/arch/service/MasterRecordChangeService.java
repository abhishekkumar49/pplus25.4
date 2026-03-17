package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;

/* Modifications: T0202 */

@ServiceMetaData(functionalId = "producer.maintenance.demographics.masterRecordChangeService")
public interface MasterRecordChangeService extends Service {
	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public Object inquire(ServiceParam param, InquiryRequest masterRecordChange)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
    public void update(ServiceParam param, MasterRecordChange masterRecordChange)
    	throws BusinessException, ServiceManagerException;
	

}
