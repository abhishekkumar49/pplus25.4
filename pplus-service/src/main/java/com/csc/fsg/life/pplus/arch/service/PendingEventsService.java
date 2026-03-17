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
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.DtrxModel;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.office.bo.MassSupProdChange;
import com.csc.fsg.life.pplus.policy.bo.AdvanceBalanceAdjustmentTrx;
import com.csc.fsg.life.pplus.policy.bo.AgentChangeTransaction;
import com.csc.fsg.life.pplus.policy.bo.AgentPolicyCommissionAdjustment;
import com.csc.fsg.life.pplus.policy.bo.PaymentTransaction;
import com.csc.fsg.life.pplus.policy.bo.RepositionTrx;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransaction;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrx;
import com.csc.fsg.life.pplus.producer.bo.BalanceAdjustment;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrx;
import com.csc.fsg.life.pplus.producer.bo.FinancialMaintenance;
import com.csc.fsg.life.pplus.producer.bo.MailingLabelRequestAdd;
import com.csc.fsg.life.pplus.producer.bo.MassPolicyProducerOfficeChange;
import com.csc.fsg.life.pplus.producer.bo.PendingMassTerminationRecord;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustment;

/* Modifications: T0202, ENH1152, ENH1291 */

@ServiceMetaData (functionalId="reports.pending.pendingEventsService")
public interface PendingEventsService extends Service {
	
	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Pending Events Inquiry
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquiryTrxArea(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	// Delete
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void delete(ServiceParam param, MailingLabelRequestAdd mailingLabelRequestAdd) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void delete(ServiceParam param, PendingMassTerminationRecord massTerminationRecord) throws BusinessException, ServiceManagerException;
		
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, MassSupProdChange massSupProdChange) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, AgentPolicyCommissionAdjustment agentPolicyCommissionAdjustment) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, PaymentTransaction paymentTransaction) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, AgentHierarchyChangeTrx agentHierarchyChangeTrx) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, WritingAgentChangeTransaction writingAgentChangeTransaction) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
    public void update(ServiceParam param, AgentChangeTransaction agentChangeTransaction) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
    public void update(ServiceParam param, RepositionTrx repositionTrx) throws BusinessException, ServiceManagerException;

	// Delete Bal Adj
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteBalAdj(ServiceParam param,BalanceAdjustment balanceAdjustment) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteFinMain(ServiceParam param,FinancialMaintenance financialMaintenance) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
    public void deleteCoverageAddTransaction(ServiceParam param, CoverageAddTrx coverageAddTrx) throws BusinessException, ServiceManagerException;

    // Delete EA
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
    public void deletePolicyAddTransaction(ServiceParam param, PolicyAddTrx policyAddTrx) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Producer findProducer(ServiceParam param, Producer producer) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public void update(ServiceParam param, IdChange idChange) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object findPolicy(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AgencyModel selectByPrimaryKey(UserContext context, AgencyModel requestModel) throws BusinessException, DataAccessException;
    
    // Delete PreCalc
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
 	public void deletePreCalc(ServiceParam param,PreCalculatedAdjustment preCalculatedAdjustment) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireAgent(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;	

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object approvePaymentTransaction(ServiceParam param, PaymentTransaction paymentTransaction)
			throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object approvePreCalculatedAdjustmentTransaction(ServiceParam param,
			PreCalculatedAdjustment preCalculatedAdjustment) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object approveRepositionTrx(ServiceParam param, RepositionTrx repositionTrx)
			throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object approveWritingAgentChangeTransaction(ServiceParam param,
			WritingAgentChangeTransaction writingAgentChangeTransaction)
			throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object approveAgentChangeTransaction(ServiceParam param, AgentChangeTransaction agentChangeTransaction)
			throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object approveAgentHierarchyChangeTrx(ServiceParam param,
			AgentHierarchyChangeTrx agentHierarchyChangeTrx) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object approveFinancialMaintenance(ServiceParam param, FinancialMaintenance financialMaintenance)
			throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object approveBalanceAdjustment(ServiceParam param, BalanceAdjustment balanceAdjustment)
			throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object approveAgentPolicyCommissionAdjustment(ServiceParam param,
			AgentPolicyCommissionAdjustment agentPolicyCommissionAdjustment)
			throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object approveAdvanceBalanceAdjustmentTrx(ServiceParam param,
			AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public void withdrawApproval(ServiceParam param, Object obj) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	void update(ServiceParam param, MassPolicyProducerOfficeChange massPolicyProducerOfficeChange)
			throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<DtrxModel> getAllPendingEventRecords(DtrxModel dtrxModel, UserContext context) throws BusinessException, DataAccessException; 
}
