package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.PayFrequencyTrx;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="rules.company.companypayrulesService")
public interface CompanyPayRuleService extends Service {

	// Inquire PayFrequencies
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquirePayFrequencies(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Inquire PayFrequeny
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquirePayFrequency(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void add(ServiceParam param, PayFrequencyTrx payFrequencyTrx) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, PayFrequencyTrx payFrequencyTrx) throws BusinessException, ServiceManagerException;

	// Delete
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void delete(ServiceParam param, PayFrequencyTrx payFrequencyTrx) throws BusinessException, ServiceManagerException;
}
