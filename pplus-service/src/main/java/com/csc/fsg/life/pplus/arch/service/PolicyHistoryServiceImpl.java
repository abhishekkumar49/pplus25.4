package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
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
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModel;
import com.csc.fsg.life.pplus.arch.bo.PolhistValidationModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_AdvanceModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_asset_based_commModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_contract_changeModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_coverage_addModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_policy_addModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_premiumModel;
import com.csc.fsg.life.pplus.arch.dao.AgthistDAO;
import com.csc.fsg.life.pplus.arch.dao.AgthistDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PolHistPremiumDAO;
import com.csc.fsg.life.pplus.arch.dao.PolHistPremiumDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PolhistValidationDAO;
import com.csc.fsg.life.pplus.arch.dao.PolhistValidationDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Polhist_AdvanceDAO;
import com.csc.fsg.life.pplus.arch.dao.Polhist_AdvanceDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Polhist_asset_based_commDAO;
import com.csc.fsg.life.pplus.arch.dao.Polhist_asset_based_commDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Polhist_contract_changeDAO;
import com.csc.fsg.life.pplus.arch.dao.Polhist_contract_changeDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Polhist_coverage_addDAO;
import com.csc.fsg.life.pplus.arch.dao.Polhist_coverage_addDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Polhist_policy_addDAO;
import com.csc.fsg.life.pplus.arch.dao.Polhist_policy_addDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Polhist_premiumDAO;
import com.csc.fsg.life.pplus.arch.dao.Polhist_premiumDAOImpl;
import com.csc.fsg.life.pplus.policy.bo.RestoreArchiveRecords;

/* Modifications: T0202, ENH1273 ,PPLUSDEV-5643*/

@Service("policyHistoryService")
public class PolicyHistoryServiceImpl extends MasterPolicyService implements
		PolicyHistoryService {
	
	public PolicyHistoryServiceImpl() {
		eventId = "E0024";
	}

	public List<PolHistPremiumModel> getPolicyHistoryIndexRecords(
			PolHistPremiumModel model, UserContext context)
			throws BusinessException {
		List<PolHistPremiumModel> result = null;

		try {
			PolHistPremiumDAO polhistDao = new PolHistPremiumDAOImpl(context);
			result = polhistDao.selectListFromPolHistPremium(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause()
					.getMessage());
		}

		if (result == null)
			result = new ArrayList<PolHistPremiumModel>();

		return result;
	}

	public List<AgthistModel> getfetchProducerHistoryRecords(
			AgthistModel model, UserContext context) throws BusinessException {
		List<AgthistModel> result = null;
		try {
			AgthistDAO prodhistoryDao = new AgthistDAOImpl(context);
			result = prodhistoryDao.selectListFromAGTHIST(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause()
					.getMessage());
		}

		if (result == null)
			result = new ArrayList<AgthistModel>();

		return result;
	}

	public Polhist_premiumModel getPolicyDetails(Polhist_premiumModel model,
			UserContext context) throws DataAccessException {
		return getPolhist_premiumDao(context).selectByPrimaryKey(model);
	}

	private Polhist_premiumDAO getPolhist_premiumDao(UserContext context) {
		return (new Polhist_premiumDAOImpl(context));
	}

	public Polhist_policy_addModel getPolicyAddDetails(
			Polhist_policy_addModel model, UserContext context)
			throws DataAccessException {
		return getPolhist_policy_addDao(context).selectByPrimaryKey(model);
	}

	private Polhist_policy_addDAO getPolhist_policy_addDao(UserContext context) {
		return (new Polhist_policy_addDAOImpl(context));
	}

	public Polhist_contract_changeModel getPolicyContractDetails(
			Polhist_contract_changeModel model, UserContext context)
			throws DataAccessException {
		return getPolhist_contract_changeDao(context).selectByPrimaryKey(model);
	}

	private Polhist_contract_changeDAO getPolhist_contract_changeDao(
			UserContext context) {
		return (new Polhist_contract_changeDAOImpl(context));
	}

	public Polhist_coverage_addModel getPolicyCoverageDetails(
			Polhist_coverage_addModel model, UserContext context)
			throws DataAccessException {
		return getPolhist_coverage_addDao(context).selectByPrimaryKey(model);
	}

	private Polhist_coverage_addDAO getPolhist_coverage_addDao(
			UserContext context) {
		return (new Polhist_coverage_addDAOImpl(context));
	}
	
	public Polhist_asset_based_commModel getPolicyAssetBasedCommDetails(
			Polhist_asset_based_commModel model, UserContext context)
			throws DataAccessException {
		return getPolhist_asset_based_commDao(context).selectByPrimaryKey(model);
	}

	private Polhist_asset_based_commDAO getPolhist_asset_based_commDao(
			UserContext context) {
		return (new Polhist_asset_based_commDAOImpl(context));
	}	
	
	// Add
    public Object restoreHistoryRecords(ServiceParam param, RestoreArchiveRecords restoreArcRecords)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PolicyHistoryService.add");
        smi.addInputObject(restoreArcRecords);
        
    	// invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            //throw new BusinessServiceException("No record found");
        	return null;
        
        // return the first return object
    	return returnObjects.get(0);
    }
    
    @Override
	public Object inquiryTrxArea(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException {
		return this.masterInquiryTrxArea(param, inquiryRequest);
	}
	
	public List<PolhistValidationModel> getValidationErrors(PolhistValidationModel model, UserContext context)
			throws BusinessException {
		List<PolhistValidationModel> result = null;

		try {
			PolhistValidationDAO polhistDao = new PolhistValidationDAOImpl(context);
			result = polhistDao.selectListFromPOLHIST_VALIDATION(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (result == null)
			result = new ArrayList<PolhistValidationModel>();

		return result;
	}
	
	public List<PolhistValidationModel> showValidationErrors(PolhistValidationModel request, UserContext context)
			throws BusinessException {
		List<PolhistValidationModel> result = null;

		try {
			PolhistValidationDAO polhistDao = new PolhistValidationDAOImpl(context);
			result = polhistDao.selectListFromPOLHIST_VALIDATIONAndTOBRO(request);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (result == null)
			result = new ArrayList<PolhistValidationModel>();

		return result;
	}
	public Polhist_AdvanceModel getPolicyHistoryAdvace(Polhist_AdvanceModel model, UserContext context)
			throws DataAccessException {
		return getPolhist_advanceDao(context).selectByPrimaryKey(model);
	}
	
	private Polhist_AdvanceDAO getPolhist_advanceDao(UserContext context) {
		return (new Polhist_AdvanceDAOImpl(context));
	}
}
