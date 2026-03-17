package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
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
import com.csc.fsg.life.pplus.policy.bo.RestoreArchiveRecords;

/* Modifications: T0202, ENH1273 ,PPLUSDEV-5643 */

@ServiceMetaData(functionalId = "policy.maintenance.policyhistoryService")
public interface PolicyHistoryService extends Service {
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PolHistPremiumModel> getPolicyHistoryIndexRecords(PolHistPremiumModel model, UserContext context) throws BusinessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AgthistModel> getfetchProducerHistoryRecords(AgthistModel inquiryRequest, UserContext context) throws BusinessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Polhist_premiumModel getPolicyDetails(Polhist_premiumModel model, UserContext context) throws BusinessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Polhist_policy_addModel getPolicyAddDetails(Polhist_policy_addModel model, UserContext context) throws BusinessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Polhist_contract_changeModel getPolicyContractDetails(Polhist_contract_changeModel model, UserContext context) throws BusinessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Polhist_coverage_addModel getPolicyCoverageDetails(Polhist_coverage_addModel model, UserContext context) throws BusinessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Polhist_asset_based_commModel getPolicyAssetBasedCommDetails(Polhist_asset_based_commModel model, UserContext context) throws BusinessException;

	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public Object restoreHistoryRecords(ServiceParam param, RestoreArchiveRecords restoreArcRecords) throws BusinessException, ServiceManagerException;
	
	// Pending Events Inquiry
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquiryTrxArea(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PolhistValidationModel> getValidationErrors(PolhistValidationModel model, UserContext context) throws BusinessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PolhistValidationModel> showValidationErrors(PolhistValidationModel request, UserContext context) throws BusinessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Polhist_AdvanceModel getPolicyHistoryAdvace(Polhist_AdvanceModel request, UserContext context) throws BusinessException;

}
