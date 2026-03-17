package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.policy.bo.AgentPolicyCommissionAdjustment;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecord;

/* Modifications: T0202, ENH1292 */

@ServiceMetaData (functionalId="policy.maintenance.policyAdjustmentService")
public interface PolicyAdjustmentsService extends Service {

	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object getPolicyHierarchy(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updatePolicyHierarchy(ServiceParam param, PolicyHierarchyRecord policyHierarchyRecord) throws BusinessException,
			ServiceManagerException;

	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void add(ServiceParam param, AgentPolicyCommissionAdjustment agentPolicyCommissionAdjustment) throws BusinessException,
			ServiceManagerException;
	
	// Add
		@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
		public void addRealTime(ServiceParam param, AgentPolicyCommissionAdjustment agentPolicyCommissionAdjustment) throws BusinessException,
				ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, AgentPolicyCommissionAdjustment agentPolicyCommissionAdjustment) throws BusinessException,
			ServiceManagerException;
	
	// Update
		@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
		public void updateRealTime(ServiceParam param, AgentPolicyCommissionAdjustment agentPolicyCommissionAdjustment) throws BusinessException,
				ServiceManagerException;


}
