package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="office.maintenance.officeCommNumberService")
public interface OfficeMaintenanceCommNumberService extends Service {

	// Inquire Communication Numbers
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireCommunicationNo(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, AgencyCB agencyCB) throws BusinessException, ServiceManagerException;
	
}
