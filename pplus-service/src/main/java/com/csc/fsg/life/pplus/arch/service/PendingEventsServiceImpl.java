package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.DtrxModel;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.dao.DtrxDAO;
import com.csc.fsg.life.pplus.arch.dao.DtrxDAOImpl;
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

@Service("pendingEventsService")
public class PendingEventsServiceImpl extends MasterPolicyService implements PendingEventsService {

	public PendingEventsServiceImpl() {
		eventId = "E0045";
	}

	// Inquire
	@Override
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
			throws BusinessException, ServiceManagerException {
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PendingEventsService.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);
		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	// Pending Events Inquiry
	@Override
	public Object inquiryTrxArea(ServiceParam param, InquiryRequest inquiryRequest)
			throws BusinessException, ServiceManagerException {
		// build service manager input

		ServiceManagerInput smi = new ServiceManagerInput(param, "E0175", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyRepositionService.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	// Delete
	@Override
	public void delete(ServiceParam param, MailingLabelRequestAdd mailingLabelRequestAdd)
			throws BusinessException, ServiceManagerException {
		masterMailingLabelsDelete(param, mailingLabelRequestAdd);
	}

	@Override
	public void update(ServiceParam param, MassPolicyProducerOfficeChange massPolicyProducerOfficeChange)
			throws BusinessException, ServiceManagerException {
		masterUpdateMassPolicyProducerOfficeChange(param, massPolicyProducerOfficeChange);
	}

	@Override
	public void delete(ServiceParam param, PendingMassTerminationRecord massTerminationRecord)
			throws BusinessException, ServiceManagerException {
		masterMassProducerTerminationDelete(param, massTerminationRecord);
	}

	@Override
	public void update(ServiceParam param, MassSupProdChange massSupProdChange)
			throws BusinessException, ServiceManagerException {
		masterMassSuperiorProducerChangeUpdate(param, massSupProdChange);
	}

	@Override
	public void update(ServiceParam param, AgentPolicyCommissionAdjustment agentPolicyCommissionAdjustment)
			throws BusinessException, ServiceManagerException {
		masterPolicyAdjustmentsUpdate(param, agentPolicyCommissionAdjustment);
	}

	@Override
	public void update(ServiceParam param, AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx)
			throws BusinessException, ServiceManagerException {
		masterPolicyAdvancesUpdate(param, advanceBalanceAdjustmentTrx);
	}

	@Override
	public void update(ServiceParam param, PaymentTransaction paymentTransaction)
			throws BusinessException, ServiceManagerException {
		masterPolicyDepositsUpdate(param, paymentTransaction);
	}

	@Override
	public void update(ServiceParam param, AgentHierarchyChangeTrx agentHierarchyChangeTrx)
			throws BusinessException, ServiceManagerException {
		masterPolicyHierarchyReplacementUpdate(param, agentHierarchyChangeTrx);
	}

	@Override
	public void update(ServiceParam param, WritingAgentChangeTransaction writingAgentChangeTransaction)
			throws BusinessException, ServiceManagerException {
		masterPolicyProducerChangeUpdate(param, writingAgentChangeTransaction);
	}

	@Override
	public void update(ServiceParam param, AgentChangeTransaction agentChangeTransaction)
			throws BusinessException, ServiceManagerException {
		masterPolicyProducerReplacementUpdate(param, agentChangeTransaction);
	}

	@Override
	public void update(ServiceParam param, RepositionTrx repositionTrx)
			throws BusinessException, ServiceManagerException {
		masterPolicyRepositionUpdate(param, repositionTrx);
	}

	@Override
	public void deleteBalAdj(ServiceParam param, BalanceAdjustment balanceAdjustment)
			throws BusinessException, ServiceManagerException {
		masterDeleteBalAdj(param, balanceAdjustment);
	}

	@Override
	public void deleteFinMain(ServiceParam param, FinancialMaintenance financialMaintenance)
			throws BusinessException, ServiceManagerException {
		masterDeleteFinMain(param, financialMaintenance);
	}

	@Override
	public void deleteCoverageAddTransaction(ServiceParam param, CoverageAddTrx coverageAddTrx)
			throws BusinessException, ServiceManagerException {
		masterDeleteCoverageAddTransaction(param, coverageAddTrx);
	}

	// Delete EA
	@Override
	public void deletePolicyAddTransaction(ServiceParam param, PolicyAddTrx policyAddTrx)
			throws BusinessException, ServiceManagerException {
		masterDeletePolicyAddTransaction(param, policyAddTrx);
	}

	@Override
	public Producer findProducer(ServiceParam param, Producer request) throws DataAccessException {
		return masterfindProducer(param, request);
	}

	@Override
	public void update(ServiceParam param, IdChange idChange) throws BusinessException, ServiceManagerException {
		masterIdChangeUpdate(param, idChange);
	}

	@Override
	public Object findPolicy(ServiceParam param, InquiryRequest inquiryRequest)
			throws BusinessException, ServiceManagerException {
		return masterFindPolicy(param, inquiryRequest);
	}

	@Override
	public AgencyModel selectByPrimaryKey(UserContext context, AgencyModel requestModel) throws DataAccessException {
		return masterSelectAgencyByPrimaryKey(context, requestModel);
	}

	@Override
	public void deletePreCalc(ServiceParam param, PreCalculatedAdjustment preCalculatedAdjustment)
			throws BusinessException, ServiceManagerException {
		masterDeletePreCalc(param, preCalculatedAdjustment);
	}

	@Override
	public Object inquireAgent(ServiceParam param, InquiryRequest inquiryRequest)
			throws BusinessException, ServiceManagerException {
		return masterInquireAgent(param, inquiryRequest);
	}

	public Object approvePaymentTransaction(ServiceParam param, PaymentTransaction paymentTransaction)
			throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0228", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Transaction.update");
		smi.addInputObject(paymentTransaction);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public Object approvePreCalculatedAdjustmentTransaction(ServiceParam param,
			PreCalculatedAdjustment preCalculatedAdjustment) throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0228", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Transaction.update");
		smi.addInputObject(preCalculatedAdjustment);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public Object approveRepositionTrx(ServiceParam param, RepositionTrx repositionTrx)
			throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0228", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Transaction.update");
		smi.addInputObject(repositionTrx);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public Object approveWritingAgentChangeTransaction(ServiceParam param,
			WritingAgentChangeTransaction writingAgentChangeTransaction)
			throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0228", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Transaction.update");
		smi.addInputObject(writingAgentChangeTransaction);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public Object approveAgentChangeTransaction(ServiceParam param, AgentChangeTransaction agentChangeTransaction)
			throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0228", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Transaction.update");
		smi.addInputObject(agentChangeTransaction);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public Object approveAgentHierarchyChangeTrx(ServiceParam param, AgentHierarchyChangeTrx agentHierarchyChangeTrx)
			throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0228", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Transaction.update");
		smi.addInputObject(agentHierarchyChangeTrx);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public Object approveFinancialMaintenance(ServiceParam param, FinancialMaintenance financialMaintenance)
			throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0228", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Transaction.update");
		smi.addInputObject(financialMaintenance);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public Object approveBalanceAdjustment(ServiceParam param, BalanceAdjustment balanceAdjustment)
			throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0228", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Transaction.update");
		smi.addInputObject(balanceAdjustment);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public Object approveAgentPolicyCommissionAdjustment(ServiceParam param,
			AgentPolicyCommissionAdjustment agentPolicyCommissionAdjustment)
			throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0228", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Transaction.update");
		smi.addInputObject(agentPolicyCommissionAdjustment);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public Object approveAdvanceBalanceAdjustmentTrx(ServiceParam param,
			AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx) throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0228", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Transaction.update");
		smi.addInputObject(advanceBalanceAdjustmentTrx);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}

	public void withdrawApproval(ServiceParam param, Object obj) throws BusinessException, ServiceManagerException {
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0228", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("Transaction.delete");
		smi.addInputObject(obj);

		// invoke the event using Service Manager
		invoke(param, smi);
	}
	
	public List<DtrxModel> getAllPendingEventRecords(DtrxModel dtrxModel, UserContext context) throws DataAccessException {
		DtrxDAO dtrxDAO = new DtrxDAOImpl(context);
		return dtrxDAO.selectAllPendingEventRecords(dtrxModel);
	}
}
