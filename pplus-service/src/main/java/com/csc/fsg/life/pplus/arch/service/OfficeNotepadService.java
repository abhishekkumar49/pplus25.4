package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.Notepad;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="office.maintenance.officenotepadService")
public interface OfficeNotepadService extends Service {

	// InquireNotepads
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireNotepads(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// InquireNotepad
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireNotepad(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void add(ServiceParam param, Notepad notepad) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, Notepad notepad) throws BusinessException, ServiceManagerException;

	// Delete
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void delete(ServiceParam param, Notepad notepad) throws BusinessException, ServiceManagerException;
}
