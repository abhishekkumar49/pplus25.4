package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.policy.bo.AdvanceBalanceAdjustmentTrx;
import com.csc.fsg.life.pplus.policy.bo.AgentChangeTransaction;

/* Modifications: T0202, ENH1273, ENH1292*/

@ServiceMetaData (functionalId="policy.maintenance.policyProducerReplacementService")
public interface PolicyProducerReplacementService extends Service {
	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public Object add(ServiceParam param, AgentChangeTransaction agentChangeTransaction) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public Object addR(ServiceParam param, AgentChangeTransaction agentChangeTransaction) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public Object update(ServiceParam param, AgentChangeTransaction agentChangeTransaction) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public Object updateR(ServiceParam param, AgentChangeTransaction agentChangeTransaction) throws BusinessException, ServiceManagerException;
	
	// Inquire Agent Name
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireAgentName(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
}
