package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PcrModel;
import com.csc.fsg.life.pplus.arch.bo.PifModel;
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModel;
import com.csc.fsg.life.pplus.arch.bo.PolhistModel;
import com.csc.fsg.life.pplus.arch.bo.Pprs1Model;
import com.csc.fsg.life.pplus.arch.bo.TobtoModel;
import com.csc.fsg.life.pplus.arch.dao.AgencyDAO;
import com.csc.fsg.life.pplus.arch.dao.AgencyDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AprMprDAO;
import com.csc.fsg.life.pplus.arch.dao.AprMprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PcrDAO;
import com.csc.fsg.life.pplus.arch.dao.PcrDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PifDAO;
import com.csc.fsg.life.pplus.arch.dao.PifDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PolHistPremiumDAO;
import com.csc.fsg.life.pplus.arch.dao.PolHistPremiumDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PolhistDAO;
import com.csc.fsg.life.pplus.arch.dao.PolhistDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Pprs1DAO;
import com.csc.fsg.life.pplus.arch.dao.Pprs1DAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobtoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobtoDAOImpl;
import com.csc.fsg.life.pplus.policy.bo.AdvanceBalanceAdjustmentTrx;
import com.csc.fsg.life.pplus.policy.bo.AgentChangeTransaction;
import com.csc.fsg.life.pplus.policy.bo.AgentPolicyCommissionAdjustment;
import com.csc.fsg.life.pplus.policy.bo.PaymentTransaction;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecord;
import com.csc.fsg.life.pplus.policy.bo.RepositionTrx;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransaction;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrx;

/* Modifications: T0202, ENH1319 */

public class MasterPolicyService extends MasterProducerService {
	
	public PifModel masterSelectPifByPrimaryKey(UserContext context, PifModel model) 
			throws DataAccessException {
		return getPifDao(context).selectByPrimaryKey(model);
	}

	private PifDAO getPifDao(UserContext context) {
		return (new PifDAOImpl(context));
	}

	public ArrayList<PcrModel> masterGetPcrList(ServiceParam param, PcrModel pcrModel) 
			throws DataAccessException {
		return (ArrayList<PcrModel>) getPcrDao(param.getUserContext()).selectListFromPCR(pcrModel);
	}

	private PcrDAO getPcrDao(UserContext context) {
		return (new PcrDAOImpl(context));
	}

	public Object masterFindPolicy(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0046", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyCommission.inquire");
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
	
	// Update Policy
    public void masterUpdatePolicy(ServiceParam param, PolicyCommission policyCommission)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0046", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("Policy.update");
        smi.addInputObject(policyCommission);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }

	public List<PolHistPremiumModel> masterGetPolicyHistoryIndexRecords(PolHistPremiumModel model, UserContext context)
			throws BusinessException {
		
		List<PolHistPremiumModel> result = null;
		try {
			PolHistPremiumDAO polhistDao = new PolHistPremiumDAOImpl(context);
			result = polhistDao.selectListFromPolHistPremium(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (result == null)
			result = new ArrayList<PolHistPremiumModel>();

		return result;
	}

	private AprMprDAO getAprMprDAO(UserContext context) {
		return new AprMprDAOImpl(context);
	}

	public AgencyModel masterSelectAgencyByPrimaryKey(UserContext context, AgencyModel requestModel) 
			throws DataAccessException {
		return getAgencyDao(context).selectByPrimaryKey(requestModel);
	}

	private AgencyDAO getAgencyDao(UserContext context) {
		return (new AgencyDAOImpl(context));
	}

	// Inquire Agent Name
	public Object masterInquireAgentName(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0224", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyProducerChangeService.inquireAgentName");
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

	public Object masterFindActiveAcr(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0186", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgreementInquiryMaintenanceService.findActiveAcr");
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
	public Object masterInquiryTrxArea(ServiceParam param, InquiryRequest inquiryRequest) 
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

	// Inquire ProducerGroup
	public Object masterInquireProducerGroup(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0217", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyProducerChangeService.inquireProducerGroup");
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

	// Inquire ProducerGroup
	public Object masterInquireProducerHierarchy(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0223", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyProducerChangeService.inquireProducerGroup");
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

	// Inquire
	public Object masterGetPolicyHierarchy(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0227", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyAdjustmentsService.inquire");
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

	// Update
	public void masterUpdatePolicyHierarchy(ServiceParam param, PolicyHierarchyRecord policyHierarchyRecord)
			throws BusinessException, ServiceManagerException {
		// build service manager input

		ServiceManagerInput smi = new ServiceManagerInput(param, "E0227", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyAdjustmentsService.update");
		smi.addInputObject(policyHierarchyRecord);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public List<TobtoModel> masterInquireContract35List(TobtoModel model, UserContext context) 
			throws DataAccessException {
		List<TobtoModel> result = null;

		TobtoDAO tobtoDao = getTobtDAO(context);
		result = tobtoDao.selectListFromTOBTO(model);

		if (result == null)
			result = new ArrayList<TobtoModel>();

		return result;
	}

	private TobtoDAO getTobtDAO(UserContext context) {
		return (new TobtoDAOImpl(context));
	}

	public Object masterFindPolicyWithGroupNumber(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0053", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyCommission.inquire");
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

	public List<PcrModel> masterSelectListFromPCR(PcrModel pcrModel, UserContext context) {
		return getPcrDao(context).selectListFromPCR(pcrModel);
	}

	// Inquire
	public Object masterInquirePolicyNotepads(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0100", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyNotepadService.inquire");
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

	// Inquire
	public Object masterInquirePolicyNotepad(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0243", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyNotepadService.inquire");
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

	public List masterFindPolicyHistory(PolhistModel polHistModel, ServiceParam param) {
		
		PolhistDAO polHistDao = new PolhistDAOImpl(param.getUserContext());
		List polHistData = polHistDao.selectListFromPOLHIST(polHistModel);
		return polHistData;
	}

	// Update Policy Adjustments
	public void masterPolicyAdjustmentsUpdate(ServiceParam param, AgentPolicyCommissionAdjustment agentPolicyCommissionAdjustment)
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0205", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyAdjustmentsService.update");
		smi.addInputObject(agentPolicyCommissionAdjustment);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Update Policy Advances
	public void masterPolicyAdvancesUpdate(ServiceParam param, AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx)
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0188", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyAdvancesService.update");
		smi.addInputObject(advanceBalanceAdjustmentTrx);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Update
	public void masterPolicyDepositsUpdate(ServiceParam param, PaymentTransaction paymentTransaction) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0207", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AppointmentMaintenanceService.update");
		smi.addInputObject(paymentTransaction);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public void masterPolicyHierarchyReplacementUpdate(ServiceParam param, AgentHierarchyChangeTrx agentHierarchyChangeTrx)
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0190", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyHierarchyReplacementService.update");
		smi.addInputObject(agentHierarchyChangeTrx);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public void masterPolicyProducerChangeUpdate(ServiceParam param, WritingAgentChangeTransaction writingAgentChangeTransaction)
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0206", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyProducerChangeService.update");
		smi.addInputObject(writingAgentChangeTransaction);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	// Update Policy Producer Replacement
	public void masterPolicyProducerReplacementUpdate(ServiceParam param, AgentChangeTransaction agentChangeTransaction)
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0189", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyProducerReplacementService.update");
		smi.addInputObject(agentChangeTransaction);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	public void masterPolicyRepositionUpdate(ServiceParam param, RepositionTrx repositionTrx) 
			throws BusinessException, ServiceManagerException {
		
		// build service manager input
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0209", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyRepositionService.delete");
		smi.addInputObject(repositionTrx);

		// invoke the event using Service Manager
		invoke(param, smi);
	}
	
	public List<Pprs1Model> masterSelectListFromPPRS1(Pprs1Model model, UserContext userContext) 
			throws DataAccessException {
		List<Pprs1Model> result = null;

		Pprs1DAO pprs1Dao = getPprs1DAO(userContext);
		result = pprs1Dao.selectListFromPPRS1(model);

		if (result == null)
			result = new ArrayList<Pprs1Model>();

		return result;
	}
	
	private Pprs1DAO getPprs1DAO(UserContext context) {
		return (new Pprs1DAOImpl(context));
	}
}
