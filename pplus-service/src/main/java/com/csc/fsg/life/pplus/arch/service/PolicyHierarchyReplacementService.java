package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.TobroModel;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrx;

/* Modifications: T0202, ENH1273, PPLUSDEV-5873 */

@ServiceMetaData (functionalId="policy.maintenance.policyhierarchyreplacementService")
public interface PolicyHierarchyReplacementService extends Service {

	// Inquire ProducerGroup
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireProducerHierarchy(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Inquire Agent Name
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireAgentName(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Inquire Agent Hierarchy Change
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireChangeAgent(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public Object update(ServiceParam param, AgentHierarchyChangeTrx agentHierarchyChangeTrx) throws BusinessException, ServiceManagerException;

	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public Object add(ServiceParam param, AgentHierarchyChangeTrx agentHierarchyChangeTrx) throws BusinessException, ServiceManagerException;
	
	// dynamic Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public Object dynamicUpdate(ServiceParam param,String eventId, AgentHierarchyChangeTrx agentHierarchyChangeTrx) throws BusinessException, ServiceManagerException;

	// dynamic Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public Object dynamicAdd(ServiceParam param,String eventId,AgentHierarchyChangeTrx agentHierarchyChangeTrx) throws BusinessException, ServiceManagerException;
		
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public AprModel selectAgentNameFromAPR(AprModel model, UserContext context) throws BusinessException, DataAccessException;
	
}
