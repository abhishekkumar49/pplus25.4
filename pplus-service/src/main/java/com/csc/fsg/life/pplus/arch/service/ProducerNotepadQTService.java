package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;

/* Modifications: T0202 */

@ServiceMetaData(functionalId = "producer.maintain.notesQTService")
public interface ProducerNotepadQTService extends Service
{
	 
	// InquireNotepads
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireNotepads(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	// InquireNotepad
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireNotepad(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
}
