package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.office.bo.MassSupProdChange;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="masschanges.idchanges.superiorProducerChangeService")
public interface MassSuperiorProducerChangeService extends Service {

	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void add(ServiceParam param, MassSupProdChange massSupProdChange) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, MassSupProdChange massSupProdChange) throws BusinessException, ServiceManagerException;
	
	// Inquire Agent Name
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireAgentName(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
}
