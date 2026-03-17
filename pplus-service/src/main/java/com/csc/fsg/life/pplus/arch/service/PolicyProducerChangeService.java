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
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.TobroModel;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransaction;

/* Modifications: ENH1146B, T0202, ENH1273 ,PPLUS-5870*/

@ServiceMetaData(functionalId = "policy.maintenance.policyProducerChangeService")
public interface PolicyProducerChangeService extends Service {

	// Inquire ProducerGroup
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireProducerGroup(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Inquire Agent Name
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireAgentName(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	// Get Error Messages
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<TobroModel> getErrorMessagesByCompanyCodeAndErrorCodes(TobroModel model, UserContext context) throws BusinessException, DataAccessException;

	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public Object add(ServiceParam param, WritingAgentChangeTransaction writingAgentChangeTransaction) throws BusinessException,
			ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public Object update(ServiceParam param, WritingAgentChangeTransaction writingAgentChangeTransaction) throws BusinessException,
			ServiceManagerException;

	
	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public Object dynamicAdd(ServiceParam param,String processesType , WritingAgentChangeTransaction writingAgentChangeTransaction) throws BusinessException,
				ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public Object dynamicUpdate(ServiceParam param, String processesType , WritingAgentChangeTransaction writingAgentChangeTransaction) throws BusinessException,
				ServiceManagerException;
	
}
