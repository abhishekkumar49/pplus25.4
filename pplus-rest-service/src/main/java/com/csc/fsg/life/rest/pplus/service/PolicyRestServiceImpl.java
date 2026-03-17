package com.csc.fsg.life.rest.pplus.service;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.avm.RulesManagerAvmImpl;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.HiermngModel;
import com.csc.fsg.life.pplus.arch.bo.HmDownlineSearchModel;
import com.csc.fsg.life.pplus.arch.bo.HmReportModel;
import com.csc.fsg.life.pplus.arch.bo.HmReportModelImpl;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.service.HierarchyManagementService;
import com.csc.fsg.life.pplus.arch.service.PolicyCoverageService;
import com.csc.fsg.life.pplus.arch.service.PolicyGeneralService;
import com.csc.fsg.life.pplus.arch.service.PolicyServicingProducerService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionPlanTableOverrideData;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionSequenceCapLimitsInfoArea;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionServicingAgentsInfo;
import com.csc.fsg.life.pplus.policy.bo.PolicyCoverageInq;
import com.csc.fsg.life.pplus.policy.bo.PolicyCoverageInqCoverageIoArea;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.producer.bo.CommissionHierarchyIndex;
import com.csc.fsg.life.pplus.producer.bo.CommissionHierarchyIndexCommHierIndex;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrxTransactionInformation;
import com.csc.fsg.life.pplus.producer.copyobject.PolicyAddTrxTransactionInformationProducerInfoCopyObject;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.NotFoundException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.AgreementRateOverrideInfo;
import com.csc.fsg.life.rest.pplus.model.Policy;
import com.csc.fsg.life.rest.pplus.model.PolicyAddInput;
import com.csc.fsg.life.rest.pplus.model.PolicyCaseInformation;
import com.csc.fsg.life.rest.pplus.model.PolicyCoverage;
import com.csc.fsg.life.rest.pplus.model.PolicyDates;
import com.csc.fsg.life.rest.pplus.model.PolicyDepositAllocation;
import com.csc.fsg.life.rest.pplus.model.PolicyGeneralInformation;
import com.csc.fsg.life.rest.pplus.model.PolicyMiscellaneousDetails;
import com.csc.fsg.life.rest.pplus.model.PolicyNonStandardDeposit;
import com.csc.fsg.life.rest.pplus.model.PolicyOriginalWritingProducers;
import com.csc.fsg.life.rest.pplus.model.PolicyProcessingRules;
import com.csc.fsg.life.rest.pplus.model.PolicySequence;
import com.csc.fsg.life.rest.pplus.model.PolicyServicingOfficeProducer;
import com.csc.fsg.life.rest.pplus.model.PolicyServicingProducer;
import com.csc.fsg.life.rest.pplus.model.PolicyServicingProducerAgreement;
import com.csc.fsg.life.rest.pplus.model.PolicyServicingProducerHierarchy;
import com.csc.fsg.life.rest.pplus.model.PolicySubmitInput;
import com.csc.fsg.life.rest.pplus.model.ServicingProducerDisplayHierarchy;
import com.csc.fsg.life.rest.pplus.model.ServicingProducerPrintHierarchy;
import com.csc.fsg.life.rest.pplus.response.PolicyCoverageSequenceResponse;
import com.csc.fsg.life.rest.pplus.response.PolicyServicingProducerResponse;
import com.csc.fsg.life.rest.pplus.response.PolicySummaryResponse;
import com.csc.fsg.life.rest.util.RestDateHelper;
import com.csc.fsg.life.rules.IRulesManager;


/* Modifications: ENH1359,ENH1371,ENH1385 */

@Service
public class PolicyRestServiceImpl extends PPlusBaseServiceImpl implements PolicyRestService {

	@Autowired
	CoreService coreService = null;
	
	@Autowired
	private PolicyGeneralService policyGeneralService = null;

	@Autowired
	protected PolicyGeneralService service = null;
	
	@Autowired
	private PolicyCoverageService policyCoverageService = null;
		
	@Autowired
	private PolicyServicingProducerService policyServicingProducerService =  null;
	
	@Autowired
	private HierarchyManagementService hierarchyManagementService =  null;

	public static final String REPORT_PRODUCERS_WITH_NO_ACTIVE_ACRS = "com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.PRODUCERS_WITH_NO_ACTIVE_ACRS";


	public PolicySummaryResponse getPolicySummary(RestServiceParam restParam, String companyCode, String policyNum)
			throws BusinessException {
		PolicySummaryResponse policyRes = null;
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		InquiryRequest inquiryRequest = (InquiryRequest) coreService.getBean("inquiryRequest");
		inquiryRequest.init(userContext);

		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyNum, 15));
		restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
		PolicyCommission policyComm = (PolicyCommission) service.findPolicy(param, inquiryRequest);
		if (policyComm == null) {
			throw new NotFoundException("Policy Summary not found");
		}
		else {
			policyRes = buildPolicyData(policyComm, restParam);
		}
		return policyRes;
	}

	private PolicySummaryResponse buildPolicyData(PolicyCommission policyComm, RestServiceParam restParam) {
		PolicySummaryResponse policyResponse = new PolicySummaryResponse();
		Policy policyRec = new Policy();
		policyRec.setCompanyCode(policyComm.getCompanyCode());
		policyRec.setInsuredLastName(policyComm.getInsuredLastName());
		policyRec.setUserArea1(policyComm.getUserArea1());
		policyRec.setUserArea2(policyComm.getUserArea2());
		policyRec.setPolicyNumber(policyComm.getPolicyNumber());
		policyRec.setBillingFrequency(policyComm.getBillingFrequency());
		policyRec.setAnticipatedAnnualDeposit(policyComm.getAnticipatedAnnualPrem());
		policyRec.setBillingClientNum(policyComm.getBillingClientNumber());
		policyRec.setBillingOption(policyComm.getBillOptionCode());
		PolicyGeneralInformation policyGeneralInformation = new PolicyGeneralInformation();
		Map<String, String> keys = AllowableValuesHelper.createKeys(restParam.getUserContext(), false);
		IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
		Map<String, String> coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues("ProductCode", keys);
		Iterator i = coreAndDisplayDomain.entrySet().iterator();
		while (i.hasNext()) {
			Map.Entry<String, String> map = (Map.Entry<String, String>) i.next();
			if (map.getKey().toString()
					.equalsIgnoreCase((policyComm.getProductPrefix() + policyComm.getProductSuffix()))) {
				policyGeneralInformation.setProductCode(map.getValue().toString());
			}
		}

		policyGeneralInformation.setPolicyDuration(policyComm.getPolicyDuration());
		policyGeneralInformation.setPlanCode(policyComm.getCoveragePlanCode());
		policyGeneralInformation.setLineOfBusinessCode(policyComm.getLineOfBusinessCode());
		policyGeneralInformation.setIssueAge(policyComm.getIssueAge());
		policyGeneralInformation.setIssueState(policyComm.getIssueState());
		policyGeneralInformation.setGender(policyComm.getInsuredSex());
		policyGeneralInformation.setAllocateDepositsAt(policyComm.getPremiumIndicator());
		policyGeneralInformation.setReplacementType(policyComm.getReplacementType());
		policyGeneralInformation.setResidentState(policyComm.getResidentState());
		policyGeneralInformation.setIssueCounty(policyComm.getIssueCounty());
		policyGeneralInformation.setTradingPartnerId(policyComm.getTradePartnerIdNum());
		policyGeneralInformation.setClearingHouseName(policyComm.getClearinghouseName());
		policyGeneralInformation.setNoOfLives(policyComm.getNumberOfLives());
		policyGeneralInformation.setApplicationSignedState(policyComm.getPcrApplnState());
		policyGeneralInformation.setPolicyDeliveryState(policyComm.getPcrDeliveryState());
		policyGeneralInformation.setProductLine(policyComm.getProductLine());
		policyGeneralInformation.setProductGrouping(policyComm.getProductGrouping());
		policyGeneralInformation.setTeamId(policyComm.getTeamId());
		policyRec.setPolicyGeneralInformation(policyGeneralInformation);

		PolicyDates policyDates = new PolicyDates();
		policyDates.setPolicyEffectiveDate(policyComm.getPolicyEffectiveDate());
		policyDates.setRecordStatus(policyComm.getPcrStatus());
		policyDates.setRecordStatusDate(policyComm.getPcrStatusDate());
		policyDates.setPolicyIssueDate(policyComm.getPolicyIssueDate());
		policyDates.setPolicyStatus(policyComm.getPolicyStatus());
		policyDates.setRestrictionEffectiveDate(policyComm.getRestrictionEffectiveDate());
		policyDates.setApplicationSignedDate(policyComm.getApplicationSignedDate());
		policyDates.setUnderwritingStatus(policyComm.getUnderwritingStatusCode());
		policyDates.setUnderwritingAcceptanceDate(policyComm.getUnderwritingAcceptDate());
		policyDates.setInsuredDateOfBirth(DateHelper.parseDate(policyComm.getInsuredDob()));
		policyDates.setCommissionEndDate(policyComm.getCommissionEndDate());
		policyDates.setDepositsPaidToDate(policyComm.getPaidToDate());
		policyDates.setArchiveDate(policyComm.getArchiveDate());
		policyDates.setHoReceivedDate(policyComm.getPcrHoRecvdDate());
		policyDates.setRestrictionType(policyComm.getRestrictionCode());
		policyDates.setInitialDepositDate(policyComm.getInitialPremEffDate());
		policyDates.setLastChgOperator(policyComm.getLastChangeOperator());
		policyDates.setLastChangeDate(policyComm.getLastChangeDate());
		policyDates.setLastFinancialActDate(policyComm.getLastFinActivityDate());
		policyDates.setLastNonFinancialActDate(policyComm.getLastNonFinActivityDate());
		policyRec.setPolicyDates(policyDates);

		PolicyProcessingRules policyProcessingRules = new PolicyProcessingRules();
		policyProcessingRules.setAdvanceEligible(policyComm.getAdvanceIndicator());
		policyProcessingRules.setNetCommissionAmt(policyComm.getRetainedCommBalance());
		policyProcessingRules.setCommissionOptionCode(policyComm.getCommissionOptionCode());
		policyProcessingRules.setMaximumAdvanceAmt(policyComm.getMaximumAdvanceAmount());
		policyProcessingRules.setTotalAdvanceBalance(policyComm.getAdvanceBalanceAmount());
		policyProcessingRules.setAbcEffectiveDate(policyComm.getAbcEffectiveDate());
		policyProcessingRules.setNetCommissionQualifiedInd(policyComm.getNetCommissionInd());
		policyProcessingRules.setNetCommissionEligibilityDate(policyComm.getNetCommEligibilityDate());
		policyProcessingRules.setAssetBasedCompMethod(policyComm.getAbcValuationMethod());
		policyProcessingRules.setLastAbcValuationDate(policyComm.getLastAbcValuationDate());
		policyProcessingRules.setNextAbcValuationDate(policyComm.getNextAbcValuationDate());
		policyProcessingRules.setHighWaterMarkPremiumAmt(policyComm.getHighWaterPremAmount());
		policyProcessingRules.setAnnualAccumulatedPremium(policyComm.getAnnualAccumPrem());
		policyProcessingRules.setRiaCompInd(policyComm.getRiaInd());
		policyProcessingRules.setRiaFeeStartDate(policyComm.getRiaEffectiveDte());
		policyProcessingRules.setNextRiaFeeDate(policyComm.getNextRiaFeeDte());
		policyProcessingRules.setRiaCompMethod(policyComm.getRiaValMthd());
		policyProcessingRules.setRiaBillingFrequency(policyComm.getRiaBillFreq());
		policyRec.setPolicyProcessingRules(policyProcessingRules);

		PolicyMiscellaneousDetails policyMiscellaneousDetails = new PolicyMiscellaneousDetails();
		policyMiscellaneousDetails.setTargetDepositsIndicator(policyComm.getTargetIndicator());
		policyMiscellaneousDetails.setFaceAmount(policyComm.getFaceAmount());
		policyMiscellaneousDetails.setPensionCode(policyComm.getPensionCode());
		policyMiscellaneousDetails.setParticipationCode(policyComm.getParticipationCode());
		policyMiscellaneousDetails.setQualificationCode(policyComm.getQualificationCode());
		policyMiscellaneousDetails.setGroupIndCode(policyComm.getGroupIndCode());
		policyMiscellaneousDetails.setNonStandardInd(policyComm.getNonStandardInd());
		policyMiscellaneousDetails.setCusip(policyComm.getCusip());
		policyMiscellaneousDetails.setProductTypeCode(policyComm.getProductTypeCode());
		policyMiscellaneousDetails.setMarketingGroup(policyComm.getMarketGroupCode());
		policyRec.setPolicyMiscellaneousDetails(policyMiscellaneousDetails);

		policyRec.getPolicyOriginalWritingProducers().clear();
		if (policyComm.getPolicyCommissionOriginalLevel1Info().size() > 0) {
			for (int j = 0; j < policyComm.getPolicyCommissionOriginalLevel1Info().size(); j++) {
				PolicyOriginalWritingProducers record = new PolicyOriginalWritingProducers();
				record.setOriginalLevel1AgentId(
						policyComm.getPolicyCommissionOriginalLevel1Info().get(j).getOriginalLevel1AgentId());
				record.setOriginalLevel1AgentProfile(
						policyComm.getPolicyCommissionOriginalLevel1Info().get(j).getOriginalLevel1AgentProfile());
				policyRec.getPolicyOriginalWritingProducers().add(record);
			}
		}

		PolicyCaseInformation policyCaseInformation = new PolicyCaseInformation();
		policyCaseInformation.setCaseIsBilled(policyComm.getBillingIndicator());
		policyCaseInformation.setAdminClassCode(policyComm.getAdmnClassCode());
		policyCaseInformation.setOriginalSigningAgent(policyComm.getOriginalSigningAgent());
		policyCaseInformation.setCaseName(policyComm.getPlanName());
		policyCaseInformation.setCaseIdentifier(policyComm.getPlanId());
		policyCaseInformation.setAdminProductCode(policyComm.getAproductCode());
		policyCaseInformation.setCaseEffectiveDate(policyComm.getPlanEffectiveDate());
		policyCaseInformation.setAdminSeriesCode(policyComm.getAseriesCode());
		policyCaseInformation.setGroupFirstPolicyEntered(policyComm.getGroupFirstPolNum());
		policyRec.setPolicyCaseInformation(policyCaseInformation);

		PolicyServicingOfficeProducer policyServicingOfficeProducer = new PolicyServicingOfficeProducer();
		policyServicingOfficeProducer.setServicingOfficeId(policyComm.getServicingAgencyCode());
		policyServicingOfficeProducer.setServicingProducerId(policyComm.getServicingAgent());
		policyServicingOfficeProducer.setProfile(policyComm.getServicingAgentProfile());
		AgencyModel requestModel = (AgencyModel) getBean("agencyModel");
		requestModel.setAgencyNumber(policyComm.getServicingAgencyCode());
		requestModel.setCompanyCode(policyComm.getCompanyCode());
		AgencyModel agencyModel = null;
		try {
			agencyModel = service.selectByPrimaryKey(restParam.getUserContext(), requestModel);
			if (agencyModel == null) {
				policyServicingOfficeProducer.setServicingOfficeName("");
			} else {
				policyServicingOfficeProducer.setServicingOfficeName(agencyModel.getAgencyName());
			}
		} catch (DataAccessException | BusinessException e) {
			e.printStackTrace();
		}

		for (PolicyCommissionServicingAgentsInfo servicingAgentInfo : policyComm
				.getPolicyCommissionServicingAgentsInfo()) {
			if (servicingAgentInfo.getServicingAgentId().equalsIgnoreCase(policyComm.getServicingAgent())
					&& servicingAgentInfo.getServicingAgentProfile()
							.equalsIgnoreCase(policyComm.getServicingAgentProfile())) {
				policyServicingOfficeProducer.setTerminationDate(servicingAgentInfo.getServProdTermDate());
				policyServicingOfficeProducer.setEffectiveDate(servicingAgentInfo.getServProdEffDate());
			}
		}

		AprModel aprModel = (AprModel) getBean("aprModel");
		aprModel.setCompanyCode(policyComm.getCompanyCode());
		aprModel.setAgentId(policyComm.getServicingAgent());
		try {
			aprModel = service.inquireAPRByCompanyCodeAgentId(aprModel, restParam.getUserContext());
			if (aprModel == null) {
				policyServicingOfficeProducer.setServicingProducerName("");
			} else {
				MprModel mprModel = (MprModel) getBean("mprModel");
				if (aprModel != null) {
					mprModel.setMstrCompanyCode(aprModel.getMstrCompanyCode());
					mprModel.setMstrAgentId(aprModel.getMstrAgentId());
					mprModel = service.inquireMPRByMasterCompanyCodeAgentId(mprModel, restParam.getUserContext());
					if (mprModel != null) {
						if (mprModel.getPayNameCode().equalsIgnoreCase("I")) {
							policyServicingOfficeProducer
									.setServicingProducerName(mprModel.getFirstName() + " " + mprModel.getLastName());
						} else if (mprModel.getPayNameCode().equalsIgnoreCase("C")
								|| mprModel.getPayNameCode().equalsIgnoreCase("N")) {
							policyServicingOfficeProducer.setServicingProducerName(mprModel.getCorporateName());
						}
					}
				}
			}

		} catch (DataAccessException | BusinessException e) {
			e.printStackTrace();
		}
		policyRec.setPolicyServicingOfficeProducer(policyServicingOfficeProducer);

		policyResponse.setPolicyData(policyRec);
		return policyResponse;
	}
	
	@Override
	public String addPolicy(RestServiceParam restParam, PolicyAddInput policy) throws BusinessException {
		String policyId = null;
		PolicyAddTrx policyAdd = (PolicyAddTrx) coreService.getBean("policyAddTrx");
		validate(restParam, policy);
		policyAdd = buildInputData(restParam, policy);
		try {
			restParam.getUserContext().setCompanyCode(policy.getCompanyCode().toUpperCase());
			policyGeneralService.addPolicyRealTime(restParam.getServiceParam(), policyAdd);
			policyId = policyAdd.getPolicyNumber();

		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return policyId;
	}

	private PolicyAddTrx buildInputData(RestServiceParam param, PolicyAddInput policy) throws BusinessException {
		PolicyAddTrx policyAddTrx = (PolicyAddTrx) getBean("policyAddTrx");
		PolicyAddTrxTransactionInformation trxInfo = (PolicyAddTrxTransactionInformation) policyAddTrx
				.getPolicyAddTrxTransactionInformation();

		policyAddTrx.setCompanyCode(policy.getCompanyCode());
		policyAddTrx.setPolicyNumber(DAOUtils.getJustifiedString(policy.getPolicyNumber(), 15));
		policyAddTrx.setTrxCode(policy.getTrxCode());
		policyAddTrx.setSystemSourceCode(policy.getSystemSourceCode());
		policyAddTrx.setReversalCode(policy.getReversalCode());
		policyAddTrx.setTrxAmount(policy.getTrxAmount());
		policyAddTrx.setAdminSequenceNo(policy.getAdminSequenceNo());
		policyAddTrx.setCoverageSequenceNo(policy.getCoverageSequenceNo());
		policyAddTrx.setFundNumber(policy.getFundNo());
		policyAddTrx.setConfirmationIdInd(policy.getConfirmationInd());
		policyAddTrx.setConfirmationId(policy.getConfirmationIdName());

		trxInfo.setInsuredLastName(policy.getInsuredLastName());
		trxInfo.setAnticipatedAnnualPrem(policy.getAnticipatedAnnualDeposit());
		trxInfo.setModalPremium(policy.getModalPremium());
		trxInfo.setBillingClientNumber(policy.getBillingClientNum());
		trxInfo.setBillingFrequency(policy.getBillingFrequency());
		trxInfo.setBillOptionCode(policy.getBillingOption());
		trxInfo.setUserArea1(policy.getUserArea1());
		trxInfo.setUserArea2(policy.getUserArea2());
		trxInfo.setStatutoryCompanyCode(policy.getStatutoryCompanyCode());
		trxInfo.setJointInd(policy.getJointInd());
		trxInfo.setPremiumClassCode(policy.getPremiumClassCode());
		trxInfo.setCoverageQualifier(policy.getCoverageQualifier());
		trxInfo.setAgentConflictOverrideInd(policy.getAgentConflictOverrideInd());
		trxInfo.setDeleteOriginationCode(policy.getDeleteOriginationCode());
		trxInfo.setAdminPolicyNumber(policy.getAdminPolicyNumber());
		trxInfo.setConcurrencyCode(policy.getConcurrencyCode());

		// Policy Miscellaneous
		trxInfo.setCoverageFaceAmount(policy.getPolicyMiscellaneousAddInput().getFaceAmount());
		policyAddTrx.setGroupProcessIndicator(policy.getPremiumInd());
		trxInfo.setGroupIndividualCode(policy.getPolicyMiscellaneousAddInput().getGroupIndCode());
		trxInfo.setMarketGroupCode(policy.getPolicyMiscellaneousAddInput().getMarketingGroup());
		trxInfo.setParticipationCode(policy.getPolicyMiscellaneousAddInput().getParticipationCode());
		trxInfo.setPensionCode(policy.getPolicyMiscellaneousAddInput().getPensionCode());
		trxInfo.setQualificationCode(policy.getPolicyMiscellaneousAddInput().getQualificationCode());
		trxInfo.setGroupIndividualCode(policy.getPolicyMiscellaneousAddInput().getGroupIndCode());
		trxInfo.setTargetIndicator(policy.getPolicyMiscellaneousAddInput().getTargetDepositsIndicator());
		trxInfo.setNonStandardInd(policy.getPolicyMiscellaneousAddInput().getNonStandardInd());

		// Policy General
		trxInfo.setIssueState(policy.getPolicyGeneralInfoAddInput().getIssueState());
		trxInfo.setIssueAge(policy.getPolicyGeneralInfoAddInput().getIssueAge());
		trxInfo.setCoveragePlanCode(policy.getPolicyGeneralInfoAddInput().getPlanCode());
		trxInfo.setInsuredSex(policy.getPolicyGeneralInfoAddInput().getGender());
		trxInfo.setNumberOfLives(policy.getPolicyGeneralInfoAddInput().getNoOfLives());
		trxInfo.setLineOfBusinessCode(policy.getPolicyGeneralInfoAddInput().getLineOfBusinessCode());
		trxInfo.setReplacementType(policy.getPolicyGeneralInfoAddInput().getReplacementType());
		trxInfo.setResidentState(policy.getPolicyGeneralInfoAddInput().getResidentState());
		trxInfo.setIssueCounty(policy.getPolicyGeneralInfoAddInput().getIssueCounty());
		trxInfo.setPcrApplnState(policy.getPolicyGeneralInfoAddInput().getApplicationSignedState());
		trxInfo.setPcrDeliveryState(policy.getPolicyGeneralInfoAddInput().getPolicyDeliveryState());
		;
		trxInfo.setTeamId(policy.getPolicyGeneralInfoAddInput().getTeamId());
		policyAddTrx.setProductCode(policy.getPolicyGeneralInfoAddInput().getProductCode1());
		trxInfo.setProductCode(policy.getProductCode2());

		// Policy Dates
		try {
			trxInfo.setIssueDate(RestDateHelper.toDate(policy.getPolicyDatesAddInput().getPolicyIssueDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		try {
			trxInfo.setApplicationSignedDate(
					RestDateHelper.toDate(policy.getPolicyDatesAddInput().getApplicationSignedDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		try {
			trxInfo.setPaidToDate(RestDateHelper.toDate(policy.getPolicyDatesAddInput().getDepositsPaidToDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		try {
			trxInfo.setUnderwritingAcceptDate(
					RestDateHelper.toDate(policy.getPolicyDatesAddInput().getUnderwritingAcceptanceDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		try {
			trxInfo.setInsuredDob(RestDateHelper.toDate(policy.getPolicyDatesAddInput().getInsuredDateOfBirth()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		try {
			trxInfo.setPcrHoRecvdDate(RestDateHelper.toDate(policy.getPolicyDatesAddInput().getHoReceivedDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		try {
			policyAddTrx
					.setEffectiveDate(RestDateHelper.toDate(policy.getPolicyDatesAddInput().getPolicyEffectiveDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}

		trxInfo.setPolicyStatus(policy.getPolicyDatesAddInput().getPolicyStatus());

		trxInfo.setUnderwritingStatusCode(policy.getPolicyDatesAddInput().getUnderwritingStatus());
		policyAddTrx.setOriginatorCode(policy.getPolicyDatesAddInput().getLastChgOperator());
		try {
			policyAddTrx.setProcessDate(RestDateHelper.toDate(policy.getPolicyDatesAddInput().getProcessDate()));
		} catch (BusinessObjectException e1) {
			e1.printStackTrace();
		} catch (ParseException e1) {
			e1.printStackTrace();
		}
		
		try {
			trxInfo.setIssueDate(RestDateHelper.toDate(policy.getPolicyDatesAddInput().getPolicyIssueDate()));
		} catch (BusinessObjectException e1) {
			e1.printStackTrace();
		} catch (ParseException e1) {
			e1.printStackTrace();
		}

		// Policy Processing Rules
		trxInfo.setCommissionIndicator(policy.getPolicyProcessingRulesAddInput().getNetCommissionQualifiedInd());
		trxInfo.setAdvanceIndicator(policy.getPolicyProcessingRulesAddInput().getAdvanceEligible());
		trxInfo.setCommOptionCode(policy.getPolicyProcessingRulesAddInput().getCommissionOptionCode());

		// Policy Servicing Office
		trxInfo.setServicingAgencyCode(policy.getPolicyServicingProducerAddInput().getServicingOfficeId());
		trxInfo.setServicingAgent(policy.getPolicyServicingProducerAddInput().getServicingProducerId());
		trxInfo.setServicingAgentProfile(policy.getPolicyServicingProducerAddInput().getProfile());

		// Policy Case Info
		try {
			trxInfo.setPlanEffectiveDate(
					RestDateHelper.toDate(policy.getPolicyCaseInfoAddInput().getCaseEffectiveDate()));
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		} catch (ParseException e) {
			e.printStackTrace();
		}
		;
		trxInfo.setPlanName(policy.getPolicyCaseInfoAddInput().getCaseName());
		trxInfo.setAdmnClassCode(policy.getPolicyCaseInfoAddInput().getAdminClassCode());
		trxInfo.setSigningAgent(policy.getPolicyCaseInfoAddInput().getOriginalSigningAgent());
		trxInfo.setPlanId(policy.getPolicyCaseInfoAddInput().getCaseIdentifier());

		if (policy.getPolicyAgtProfileInput().size() > 0) {
			policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo()
					.clear();
			for (int i = 0; i < policy.getPolicyAgtProfileInput().size(); i++) {
				PolicyAddTrxTransactionInformationProducerInfoCopyObject producerInfo = (PolicyAddTrxTransactionInformationProducerInfoCopyObject) trxInfo
						.createPolicyAddTrxTransactionInformationProducerInfo();
				producerInfo.setLevel1AgentId(DAOUtils.getJustifiedString(policy.getPolicyAgtProfileInput().get(i).getL1AgtId(), 10));
				producerInfo.setLevel1AgentProfile(policy.getPolicyAgtProfileInput().get(i).getL1AgtPro());
				producerInfo.setProductionPercent1st(policy.getPolicyAgtProfileInput().get(i).getProdPct1st());
				producerInfo.setProductionPercentRnl(policy.getPolicyAgtProfileInput().get(i).getProdPctRnl());
				producerInfo.setCommissionPercent1st(policy.getPolicyAgtProfileInput().get(i).getCommPct1st());
				producerInfo.setCommissionPercentRnl(policy.getPolicyAgtProfileInput().get(i).getCommPctRnl());
				producerInfo.setSalesGroup(policy.getPolicyAgtProfileInput().get(i).getSalesGroup());

				if (producerInfo.isPolicyAddTrxTransactionInformationProducerInfoPopulated())
					policyAddTrx.getPolicyAddTrxTransactionInformation()
							.getPolicyAddTrxTransactionInformationProducerInfo().add(producerInfo);
			}
		}

		return policyAddTrx;
	}

	private void validate(RestServiceParam restParam, PolicyAddInput policy) {

		if (policy.getCompanyCode().trim().equals(""))
			throw new NotFoundException("Missing value in the field Company Code ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentTemplate.class, "companyCode",
				policy.getCompanyCode())) {
			throw new RestServiceException(new ErrorDetails("Invalid Company Code ", HttpStatus.BAD_REQUEST));
		}

		if (policy.getPolicyDatesAddInput().getPolicyEffectiveDate().trim().equals("")) {
			throw new NotFoundException("Missing value in the field Effective Date");
		} else if (!compareDate(policy.getPolicyDatesAddInput().getPolicyEffectiveDate())) {
			throw new RestServiceException(new ErrorDetails("Effective Date must be between 01/01/1900 and 12/31/9999",
					HttpStatus.BAD_REQUEST));
		}

		if (!policy.getPolicyGeneralInfoAddInput().getGender().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "InsuredSex",
					policy.getPolicyGeneralInfoAddInput().getGender())) {
				throw new RestServiceException(new ErrorDetails("Invalid Gender Code ", HttpStatus.BAD_REQUEST));
			}
		}

		if (policy.getPolicyGeneralInfoAddInput().getPlanCode().trim().equals(""))
			throw new NotFoundException("Missing value in the field Plan Code ");

		if (policy.getPolicyGeneralInfoAddInput().getResidentState().trim().equals(""))
			throw new NotFoundException("Missing value in the field Resident State ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "ResidentState",
				policy.getPolicyGeneralInfoAddInput().getResidentState())) {
			throw new RestServiceException(new ErrorDetails("Invalid Resident State", HttpStatus.BAD_REQUEST));
		}

		if (policy.getPolicyGeneralInfoAddInput().getIssueState().trim().equals(""))
			throw new NotFoundException("Missing value in the field Issue State ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "IssueState",
				policy.getPolicyGeneralInfoAddInput().getIssueState())) {
			throw new RestServiceException(new ErrorDetails("Invalid Issue State", HttpStatus.BAD_REQUEST));
		}

		if (policy.getPolicyDatesAddInput().getPolicyIssueDate().trim().equals("")) {
			throw new NotFoundException("Missing value in the field Issue Date ");
		} else if (!compareDate(policy.getPolicyDatesAddInput().getPolicyIssueDate())) {
			throw new RestServiceException(
					new ErrorDetails("Issue Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
		}
		
		if (policy.getPolicyDatesAddInput().getProcessDate().trim().equals("")) {
			throw new NotFoundException("Missing value in the field Process Date");
		} else if (!compareDate(policy.getPolicyDatesAddInput().getProcessDate())) {
			throw new RestServiceException(
					new ErrorDetails("Process Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
		}

		if (policy.getPolicyDatesAddInput().getApplicationSignedDate().trim().equals("")) {
			throw new NotFoundException("Missing value in the field App Signed Date ");
		} else if (!compareDate(policy.getPolicyDatesAddInput().getApplicationSignedDate())) {
			throw new RestServiceException(new ErrorDetails("App Signed Date must be between 01/01/1900 and 12/31/9999",
					HttpStatus.BAD_REQUEST));
		}

		if (policy.getPolicyDatesAddInput().getHoReceivedDate().trim().equals("")) {
			throw new NotFoundException("Missing value in the field Ho Received Date ");
		} else if (!compareDate(policy.getPolicyDatesAddInput().getHoReceivedDate())) {
			throw new RestServiceException(new ErrorDetails(
					"HO Received Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
		}

		if (policy.getPolicyDatesAddInput().getUnderwritingAcceptanceDate().trim().equals("")) {
			throw new NotFoundException("Missing value in the field Underwriting Acc Date ");
		} else if (!compareDate(policy.getPolicyDatesAddInput().getUnderwritingAcceptanceDate())) {
			throw new RestServiceException(new ErrorDetails(
					"Underwriting Acceptance Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
		}

		if (!policy.getPolicyDatesAddInput().getDepositsPaidToDate().trim().equals("")) {
			if (!compareDate(policy.getPolicyDatesAddInput().getDepositsPaidToDate())) {
				throw new RestServiceException(new ErrorDetails(
						"Deposits Paid to Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyDatesAddInput().getDepositsPaidToDate().trim().equals("")) {
			if (!compareDate(policy.getPolicyDatesAddInput().getDepositsPaidToDate())) {
				throw new RestServiceException(new ErrorDetails(
						"Deposits Paid to Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyServicingProducerAddInput().getServicingProducerId().equalsIgnoreCase("")) {
			if (policy.getPolicyServicingProducerAddInput().getProfile().equalsIgnoreCase("")) {
				throw new NotFoundException("Missing value in the field Servicing Profile");
			} else if (policy.getPolicyServicingProducerAddInput().getEffectiveDate().equalsIgnoreCase("")) {
				throw new NotFoundException("Missing value in the field Servicing Effective Date");
			}
		}

		if (!policy.getPolicyServicingProducerAddInput().getServicingProducerId().equalsIgnoreCase("")
				&& !policy.getPolicyServicingProducerAddInput().getProfile().equalsIgnoreCase("")) {
			if (policy.getPolicyServicingProducerAddInput().getEffectiveDate().equalsIgnoreCase("")) {
				throw new NotFoundException("Missing value in the field Servicing Effective Date");
			}
		}

		if (!policy.getPolicyDatesAddInput().getInsuredDateOfBirth().trim().equals("")) {
			if (!compareDate(policy.getPolicyDatesAddInput().getInsuredDateOfBirth())) {
				throw new RestServiceException(new ErrorDetails("Insured DOB must be between 01/01/1900 and 12/31/9999",
						HttpStatus.BAD_REQUEST));
			}
		}

		if (policy.getInsuredLastName().trim().equals(""))
			throw new NotFoundException("Missing value in the field Insured Last Name");

		if (policy.getPolicyGeneralInfoAddInput().getLineOfBusinessCode().equals(""))
			throw new NotFoundException("Missing value in the field Line Of Business");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "LineOfBusinessCode",
				policy.getPolicyGeneralInfoAddInput().getLineOfBusinessCode())) {
			throw new RestServiceException(new ErrorDetails("Invalid LOB Code", HttpStatus.BAD_REQUEST));
		}

		if (!policy.getPolicyDatesAddInput().getPolicyStatus().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "PolicyStatus",
					policy.getPolicyDatesAddInput().getPolicyStatus())) {
				throw new RestServiceException(new ErrorDetails("Invalid Policy Status", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getBillingFrequency().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "BillingFrequency",
					policy.getBillingFrequency())) {
				throw new RestServiceException(new ErrorDetails("Invalid Billing Frequency", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyMiscellaneousAddInput().getPensionCode().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "PensionCode",
					policy.getPolicyMiscellaneousAddInput().getPensionCode())) {
				throw new RestServiceException(new ErrorDetails("Invalid Pension Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyMiscellaneousAddInput().getParticipationCode().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "ParticipationCode",
					policy.getPolicyMiscellaneousAddInput().getParticipationCode())) {
				throw new RestServiceException(new ErrorDetails("Invalid Participation Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyMiscellaneousAddInput().getQualificationCode().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "QualificationCode",
					policy.getPolicyMiscellaneousAddInput().getQualificationCode())) {
				throw new RestServiceException(new ErrorDetails("Invalid Qualification Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyMiscellaneousAddInput().getGroupIndCode().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "GroupIndCode",
					policy.getPolicyMiscellaneousAddInput().getGroupIndCode())) {
				throw new RestServiceException(
						new ErrorDetails("Invalid Group Individual Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPremiumInd().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "PremiumIndicator",
					policy.getPremiumInd())) {
				throw new RestServiceException(new ErrorDetails("Invalid Group Process Ind", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyGeneralInfoAddInput().getReplacementType().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "ReplacementType",
					policy.getPolicyGeneralInfoAddInput().getReplacementType())) {
				throw new RestServiceException(new ErrorDetails("Invalid Replacement Type", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyMiscellaneousAddInput().getNonStandardInd().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "NonStandardInd",
					policy.getPolicyMiscellaneousAddInput().getNonStandardInd())) {
				throw new RestServiceException(new ErrorDetails("Invalid Non Standard Ind", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyDatesAddInput().getUnderwritingStatus().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "UnderwritingStatusCode",
					policy.getPolicyDatesAddInput().getUnderwritingStatus())) {
				throw new RestServiceException(
						new ErrorDetails("Invalid Underwriting Status Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyGeneralInfoAddInput().getIssueCounty().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "IssueCounty",
					policy.getPolicyGeneralInfoAddInput().getIssueCounty())) {
				throw new RestServiceException(new ErrorDetails("Invalid Issue County", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyProcessingRulesAddInput().getCommissionOptionCode().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "CommissionOptionCode",
					policy.getPolicyProcessingRulesAddInput().getCommissionOptionCode())) {
				throw new RestServiceException(new ErrorDetails("Invalid Comm Option Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyGeneralInfoAddInput().getApplicationSignedState().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "PcrApplnState",
					policy.getPolicyGeneralInfoAddInput().getApplicationSignedState())) {
				throw new RestServiceException(
						new ErrorDetails("Invalid Application Signed State", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyGeneralInfoAddInput().getPolicyDeliveryState().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "PcrDeliveryState",
					policy.getPolicyGeneralInfoAddInput().getPolicyDeliveryState())) {
				throw new RestServiceException(new ErrorDetails("Invalid Delivery State", HttpStatus.BAD_REQUEST));
			}
		}

		if (!(policy.getJointInd().equalsIgnoreCase("Y") || policy.getJointInd().equalsIgnoreCase("N")
				|| policy.getJointInd().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid Joint Ind", HttpStatus.BAD_REQUEST));
		}

		if (!(policy.getPolicyMiscellaneousAddInput().getTargetDepositsIndicator().equalsIgnoreCase("N")
				|| policy.getPolicyMiscellaneousAddInput().getTargetDepositsIndicator().equalsIgnoreCase("T")
				|| policy.getPolicyMiscellaneousAddInput().getTargetDepositsIndicator().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid Target Ind", HttpStatus.BAD_REQUEST));
		}

		if (!(policy.getPolicyProcessingRulesAddInput().getAdvanceEligible().equalsIgnoreCase("N")
				|| policy.getPolicyProcessingRulesAddInput().getAdvanceEligible().equalsIgnoreCase("Y")
				|| policy.getPolicyProcessingRulesAddInput().getAdvanceEligible().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid Advance Eligible", HttpStatus.BAD_REQUEST));
		}

		if (!(policy.getPolicyProcessingRulesAddInput().getNetCommissionQualifiedInd().equalsIgnoreCase("N")
				|| policy.getPolicyProcessingRulesAddInput().getNetCommissionQualifiedInd().equalsIgnoreCase("Y")
				|| policy.getPolicyProcessingRulesAddInput().getNetCommissionQualifiedInd().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid Net Commission Ind", HttpStatus.BAD_REQUEST));
		}
		
		if (!policy.getPolicyGeneralInfoAddInput().getProductCode1().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionPlanTableOverrideData.class, "ProductCode",
					policy.getPolicyGeneralInfoAddInput().getProductCode1())) {
				throw new RestServiceException(new ErrorDetails("Invalid Product Code 1", HttpStatus.BAD_REQUEST));
			}
		}
		
		if (!policy.getProductCode2().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionPlanTableOverrideData.class, "ProductCode",
					policy.getProductCode2())) {
				throw new RestServiceException(new ErrorDetails("Invalid Product Code 2", HttpStatus.BAD_REQUEST));
			}
		}
		
		if (!(policy.getConfirmationInd().equalsIgnoreCase("N") || policy.getConfirmationInd().equalsIgnoreCase("Y")
				|| policy.getConfirmationInd().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid Confirmation Ind", HttpStatus.BAD_REQUEST));
		}
		
		if (!policy.getBillingOption().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyAddInput.class, "BillingOption",
					policy.getBillingOption())) {
				throw new RestServiceException(new ErrorDetails("Invalid Billing Option ", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getSystemSourceCode().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyAddInput.class, "SystemSourceCode",
					policy.getSystemSourceCode())) {
				throw new RestServiceException(new ErrorDetails("Invalid System Source Code", HttpStatus.BAD_REQUEST));
			}
		}
		
		if (!policy.getPremiumClassCode().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyAddInput.class, "PremiumClassCode",
					policy.getPremiumClassCode())) {
				throw new RestServiceException(new ErrorDetails("Invalid Premium Class Code", HttpStatus.BAD_REQUEST));
			}
		}
	}

	public boolean compareDate(String date) {
		try {
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
			Date dateStart = dateFormat.parse("1900-01-01");
			Date dateEnd = dateFormat.parse("9999-12-31");
			if (date != null) {
				Date enteredDate = dateFormat.parse(date);
				if (enteredDate.after(dateStart) && enteredDate.before(dateEnd))
					return true;
				else
					return false;

			}
		} catch (ParseException e) {
			throw new RestServiceException(new ErrorDetails("Please enter valid Date format", HttpStatus.BAD_REQUEST));
		}
		return false;
	}
	
	public PolicyCoverageSequenceResponse getPolicyCoverageSequence(RestServiceParam restParam, String companyCode,
			String policyNum) throws BusinessException {
		PolicyCoverageSequenceResponse policyCoverageSeqResponse = null;
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		InquiryRequest inquiryRequest = (InquiryRequest) coreService.getBean("inquiryRequest");
		inquiryRequest.init(userContext);

		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyNum, 15));
		restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
		PolicyCommission policyComm = (PolicyCommission) coreService.getBean("policyCommission");
		policyComm = (PolicyCommission) service.findPolicy(param, inquiryRequest);
		if (policyComm == null) {
			throw new NotFoundException("Policy Summary not found");
		}

		else {
			policyCoverageSeqResponse = fetchPolicyCoverageSeqData(policyComm, restParam);
		}
		return policyCoverageSeqResponse;
	}

	private PolicyCoverageSequenceResponse fetchPolicyCoverageSeqData(PolicyCommission policyComm,
			RestServiceParam restParam) {
		PolicyCoverageSequenceResponse policyResponse = new PolicyCoverageSequenceResponse();
		if (policyComm.getPremiumIndicator().equalsIgnoreCase("C")) {
			try {
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				PolicyCoverageInq policyCoverageInq = (PolicyCoverageInq) getBean("policyCoverageInq");
				ServiceParam param = restParam.getServiceParam();
				UserContext userContext = param.getUserContext();
				inquiryRequest.init(userContext);
				inquiryRequest.setCompanyCode(policyComm.getCompanyCode());

				inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyComm.getPolicyNumber(), 15));
				policyCoverageInq = (PolicyCoverageInq) policyCoverageService.inquire(param, inquiryRequest);
				if (policyCoverageInq.getPolicyCoverageInqCoverageIoArea().size() > 0) {
					List<PolicyCoverage> coverageList = new ArrayList<PolicyCoverage>();
					for (int i = 0; i < policyCoverageInq.getPolicyCoverageInqCoverageIoArea().size(); i++) {
						PolicyCoverage policyCovSeq = new PolicyCoverage();
						PolicyCoverageInqCoverageIoArea policyCoverageInqCoverageIoAreaRecord = policyCoverageInq
								.getPolicyCoverageInqCoverageIoArea().get(i);
						policyCovSeq.setCompanyCode(policyCoverageInqCoverageIoAreaRecord.getCompanyCode());
						policyCovSeq.setPolicyNumber(policyCoverageInqCoverageIoAreaRecord.getPolicyNumber());
						policyCovSeq.setCoveragePhase(policyCoverageInqCoverageIoAreaRecord.getCoveragePhase());
						policyCovSeq.setCoverageType(policyCoverageInqCoverageIoAreaRecord.getCoverageType());
						policyCovSeq.setPlanCode(policyCoverageInqCoverageIoAreaRecord.getPlanCode());
						if (policyCoverageInqCoverageIoAreaRecord.getCoveragePhase().equalsIgnoreCase("01"))
							policyCovSeq.setPlan(policyCoverageInqCoverageIoAreaRecord.getPlanCode());

						if (policyCoverageInqCoverageIoAreaRecord.getStatusCode().equalsIgnoreCase("A"))
							policyCovSeq.setStatus("Active");
						if (policyCoverageInqCoverageIoAreaRecord.getStatusCode().equalsIgnoreCase("S"))
							policyCovSeq.setStatus("Submit Advance");
						if (policyCoverageInqCoverageIoAreaRecord.getStatusCode().equalsIgnoreCase("T"))
							policyCovSeq.setStatus("Terminated");

						policyCovSeq.setDuration(policyCoverageInqCoverageIoAreaRecord.getCovDuration().toString());
						policyCovSeq.setProducerGroup(policyCoverageInqCoverageIoAreaRecord.getProducerGroupCode());
						policyCovSeq.setIssueAge(policyCoverageInqCoverageIoAreaRecord.getIssueAge().toString());
						policyCovSeq.setTargetPremium("");
						policyCovSeq.setResidentState(policyCoverageInqCoverageIoAreaRecord.getCovResidentState());
						policyCovSeq.setIssueCounty(policyCoverageInqCoverageIoAreaRecord.getCovIssueCounty());
						policyCovSeq.setSpecialClassCode(policyCoverageInqCoverageIoAreaRecord.getSpecialClassCode());
						policyCovSeq.setAnnualPremium("");
						policyCovSeq.setLastChangedOn(policyCoverageInqCoverageIoAreaRecord.getLastChangeDate());
						policyCovSeq.setEffectiveDate(policyCoverageInqCoverageIoAreaRecord.getEffectiveDate());
						policyCovSeq.setIssueDate(policyCoverageInqCoverageIoAreaRecord.getIssueDate());
						policyCovSeq
								.setApplicationDate(policyCoverageInqCoverageIoAreaRecord.getApplicationSignedDate());
						policyCovSeq.setHoReceivedDate(policyCoverageInqCoverageIoAreaRecord.getCovHoRecvdDate());
						policyCovSeq.setStatusDate(policyCoverageInqCoverageIoAreaRecord.getStatusDate());
						policyCovSeq.setFaceAmount(policyCoverageInqCoverageIoAreaRecord.getFaceAmount().toString());
						policyCovSeq
								.setModalDeposit(policyCoverageInqCoverageIoAreaRecord.getModalPremium().toString());
						policyCovSeq.setNonStandardDeposit(
								policyCoverageInqCoverageIoAreaRecord.getNonStandardPremium().toString());
						policyCovSeq.setIssueState(policyCoverageInqCoverageIoAreaRecord.getCovIssueState());
						policyCovSeq
								.setPolicyDeliveryState(policyCoverageInqCoverageIoAreaRecord.getCovDeliveryState());
						policyCovSeq
								.setApplicationSignedState(policyCoverageInqCoverageIoAreaRecord.getCovApplnState());
						policyCovSeq.setDepositClassCode(policyCoverageInqCoverageIoAreaRecord.getPremiumClassCode());
						policyCovSeq.setLastChangedBy(policyCoverageInqCoverageIoAreaRecord.getLastChangeOperator());

						PolicyDepositAllocation policyDepositAllocationRec = new PolicyDepositAllocation();
						policyDepositAllocationRec.setFirstYearRegularDeposit(
								policyCoverageInqCoverageIoAreaRecord.getFregularPremiums());
						policyDepositAllocationRec
								.setRenewalRegularDeposit(policyCoverageInqCoverageIoAreaRecord.getRregularPremiums());
						policyDepositAllocationRec
								.setFirstYearDumpInDeposit(policyCoverageInqCoverageIoAreaRecord.getFdumpInPremiums());
						policyDepositAllocationRec
								.setRenewalDumpInDeposit(policyCoverageInqCoverageIoAreaRecord.getRdumpInPremiums());
						policyDepositAllocationRec
								.setFirstYearTotalDeposit(policyCoverageInqCoverageIoAreaRecord.getFregularPremiums()
										+ policyCoverageInqCoverageIoAreaRecord.getFdumpInPremiums());
						policyDepositAllocationRec
								.setRenewalTotalDeposit(policyCoverageInqCoverageIoAreaRecord.getRregularPremiums()
										+ policyCoverageInqCoverageIoAreaRecord.getRdumpInPremiums());
						policyDepositAllocationRec.setFirstYearCategory1Deposit(
								policyCoverageInqCoverageIoAreaRecord.getFcategory1Premiums());
						policyDepositAllocationRec.setRenewalCategory1Deposit(
								policyCoverageInqCoverageIoAreaRecord.getRcategory1Premiums());
						policyDepositAllocationRec.setFirstYearCategory2Deposit(
								policyCoverageInqCoverageIoAreaRecord.getFcategory2Premiums());
						policyDepositAllocationRec.setRenewalCategory2Deposit(
								policyCoverageInqCoverageIoAreaRecord.getRcategory2Premiums());
						policyDepositAllocationRec.setFirstYearCategory3Deposit(
								policyCoverageInqCoverageIoAreaRecord.getRcategory3Premiums());
						policyDepositAllocationRec
								.setFirstYearTotal(policyCoverageInqCoverageIoAreaRecord.getFcategory1Premiums()
										+ policyCoverageInqCoverageIoAreaRecord.getFcategory2Premiums()
										+ policyCoverageInqCoverageIoAreaRecord.getFcategory3Premiums());
						policyDepositAllocationRec
								.setRenewalTotal(policyCoverageInqCoverageIoAreaRecord.getRcategory1Premiums()
										+ policyCoverageInqCoverageIoAreaRecord.getRcategory2Premiums()
										+ policyCoverageInqCoverageIoAreaRecord.getRcategory3Premiums());
						policyDepositAllocationRec.setFirstYearNonCommissionableDeposit(
								policyCoverageInqCoverageIoAreaRecord.getFnonCommissionablePremiums());
						policyDepositAllocationRec.setRenewalNonCommissionableDeposit(
								policyCoverageInqCoverageIoAreaRecord.getRnonCommissionablePremiums());
						policyDepositAllocationRec
								.setFirstYearCOIBasisCommissions(policyCoverageInqCoverageIoAreaRecord.getCoiBasis());
						policyCovSeq.setPolicyDepositAllocation(policyDepositAllocationRec);

						PolicyNonStandardDeposit policyNonStandardDepositRec = new PolicyNonStandardDeposit();
						policyNonStandardDepositRec
								.setStandardDeposit(policyCoverageInqCoverageIoAreaRecord.getModalPremium());
						policyNonStandardDepositRec
								.setSpecialClassDeposit(policyCoverageInqCoverageIoAreaRecord.getSpecialClassPremium());
						policyNonStandardDepositRec
								.setFlatExtraDeposit(policyCoverageInqCoverageIoAreaRecord.getFlatExtraPremium());
						policyNonStandardDepositRec
								.setSpecialClassCode(policyCoverageInqCoverageIoAreaRecord.getSpecialClassCode());
						if (policyCoverageInqCoverageIoAreaRecord
								.getPolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode().size() != 0)
							policyNonStandardDepositRec.setFlatExtraCode(policyCoverageInqCoverageIoAreaRecord
									.getPolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode().get(0)
									.getFlatExtraCommissionCode());
						else
							policyNonStandardDepositRec.setFlatExtraCode("");
						policyNonStandardDepositRec
								.setRatingDeposit(policyCoverageInqCoverageIoAreaRecord.getRatingFactorPremium());
						policyNonStandardDepositRec
								.setRatingCode(policyCoverageInqCoverageIoAreaRecord.getRatingFactorCommissionCode());
						policyCovSeq.setPolicyNonStandardDeposit(policyNonStandardDepositRec);
						coverageList.add(policyCovSeq);
					}
					policyResponse.setPolicyCoverageList(coverageList);
				}
			} catch (DataAccessException | BusinessException e) {
				e.printStackTrace();
			}

		} else if (policyComm.getPremiumIndicator().equalsIgnoreCase("P")) {
			PolicySequence policySequenceRec = new PolicySequence();
			List<PolicyCommissionSequenceCapLimitsInfoArea> sequenceList = policyComm
					.getPolicyCommissionSequenceCapLimitsInfoArea();
			List<PolicyCoverage> c1 = new ArrayList<PolicyCoverage>();
			for (int i = 0; i < sequenceList.size(); i++) {
				PolicyCoverage policyCovSeq = new PolicyCoverage();
				if (!sequenceList.get(i).getProducerGroupCode().equalsIgnoreCase("")) {
					policySequenceRec.setSequence(new Long(i + 1));
					policySequenceRec.setDuration(sequenceList.get(i).getSequenceDuration());
					policySequenceRec.setEffectiveDate(sequenceList.get(i).getSequenceEffectiveDate());
					policySequenceRec.setMaxSequenceAmount(sequenceList.get(i).getSequenceCapAmount());
					policySequenceRec.setFirstYearCurrentYearDeposit(
							sequenceList.get(i).getPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums()
									.getFirstYearPremiumsPaid());
					policySequenceRec.setFirstYearPreviousYearDeposit(
							sequenceList.get(i).getPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums()
									.getFirstYearPremiumsPaid());
					policySequenceRec.setRenewalCurrentYearDeposit(
							sequenceList.get(i).getPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums()
									.getRenewalPremiumsPaid());
					policySequenceRec.setRenewalPreviousYearDeposit(
							sequenceList.get(i).getPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums()
									.getRenewalPremiumsPaid());
					policyCovSeq.setPolicySequence(policySequenceRec);
					c1.add(policyCovSeq);
				}
			}

			policyResponse.setPolicyCoverageList(c1);
		}

		return policyResponse;
	}
	
	@Override
	public String submitPolicy(RestServiceParam restParam, PolicySubmitInput policy) throws BusinessException {
		String policyId = null;
		PolicyAddTrx policyAdd = (PolicyAddTrx) coreService.getBean("policyAddTrx");
		validate(restParam, policy);
		policyAdd = buildInputData(restParam, policy);
		try {
			restParam.getUserContext().setCompanyCode(policy.getCompanyCode().toUpperCase());
			policyGeneralService.addPolicyRealTime(restParam.getServiceParam(), policyAdd);
			policyId = policyAdd.getPolicyNumber();

		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return policyId;
	}

	private PolicyAddTrx buildInputData(RestServiceParam param, PolicySubmitInput policy) throws BusinessException {
		PolicyAddTrx policyAddTrx = (PolicyAddTrx) getBean("policyAddTrx");
		PolicyAddTrxTransactionInformation trxInfo = (PolicyAddTrxTransactionInformation) policyAddTrx
				.getPolicyAddTrxTransactionInformation();

		policyAddTrx.setCompanyCode(policy.getCompanyCode());
		policyAddTrx.setPolicyNumber(DAOUtils.getJustifiedString(policy.getPolicyNumber(), 15));
		policyAddTrx.setTrxCode(policy.getTrxCode());
		policyAddTrx.setSystemSourceCode(policy.getSystemSourceCode());
		policyAddTrx.setReversalCode(policy.getReversalCode());
		policyAddTrx.setTrxAmount(policy.getTrxAmount());
		policyAddTrx.setAdminSequenceNo(policy.getAdminSequenceNo());
		policyAddTrx.setCoverageSequenceNo(policy.getCoverageSequenceNo());
		policyAddTrx.setFundNumber(policy.getFundNo());
		policyAddTrx.setConfirmationIdInd(policy.getConfirmationInd());
		policyAddTrx.setConfirmationId(policy.getConfirmationIdName());

		trxInfo.setInsuredLastName(policy.getInsuredLastName());
		trxInfo.setAnticipatedAnnualPrem(policy.getAnticipatedAnnualDeposit());
		trxInfo.setModalPremium(policy.getModalPremium());
		trxInfo.setBillingClientNumber(policy.getBillingClientNum());
		trxInfo.setBillingFrequency(policy.getBillingFrequency());
		trxInfo.setBillOptionCode(policy.getBillingOption());
		trxInfo.setUserArea1(policy.getUserArea1());
		trxInfo.setUserArea2(policy.getUserArea2());
		trxInfo.setStatutoryCompanyCode(policy.getStatutoryCompanyCode());
		trxInfo.setJointInd(policy.getJointInd());
		trxInfo.setPremiumClassCode(policy.getPremiumClassCode());
		trxInfo.setCoverageQualifier(policy.getCoverageQualifier());
		trxInfo.setAgentConflictOverrideInd(policy.getAgentConflictOverrideInd());
		trxInfo.setDeleteOriginationCode(policy.getDeleteOriginationCode());
		trxInfo.setAdminPolicyNumber(policy.getAdminPolicyNumber());
		trxInfo.setConcurrencyCode(policy.getConcurrencyCode());
		trxInfo.setSpecialClassCode(policy.getSpecialClassCode());
		trxInfo.setSpecialClassCommissionCode(policy.getSpecialClassComm());
		trxInfo.setNonStandardInd(policy.getNonStandardInd());
		trxInfo.setRatingFactorCommissionCode(policy.getRatingFactorComm());
		
		// Policy Miscellaneous
		trxInfo.setCoverageFaceAmount(policy.getPolicyMiscellaneousAddInput().getFaceAmount());
		policyAddTrx.setGroupProcessIndicator(policy.getPremiumInd());
		trxInfo.setGroupIndividualCode(policy.getPolicyMiscellaneousAddInput().getGroupIndCode());
		trxInfo.setMarketGroupCode(policy.getPolicyMiscellaneousAddInput().getMarketingGroup());
		trxInfo.setParticipationCode(policy.getPolicyMiscellaneousAddInput().getParticipationCode());
		trxInfo.setPensionCode(policy.getPolicyMiscellaneousAddInput().getPensionCode());
		trxInfo.setQualificationCode(policy.getPolicyMiscellaneousAddInput().getQualificationCode());
		trxInfo.setGroupIndividualCode(policy.getPolicyMiscellaneousAddInput().getGroupIndCode());
		trxInfo.setTargetIndicator(policy.getPolicyMiscellaneousAddInput().getTargetDepositsIndicator());
		trxInfo.setNonStandardInd(policy.getPolicyMiscellaneousAddInput().getNonStandardInd());

		// Policy General
		trxInfo.setIssueState(policy.getPolicyGeneralInfoAddInput().getIssueState());
		trxInfo.setIssueAge(policy.getPolicyGeneralInfoAddInput().getIssueAge());
		trxInfo.setCoveragePlanCode(policy.getPolicyGeneralInfoAddInput().getPlanCode());
		trxInfo.setInsuredSex(policy.getPolicyGeneralInfoAddInput().getGender());
		trxInfo.setNumberOfLives(policy.getPolicyGeneralInfoAddInput().getNoOfLives());
		trxInfo.setLineOfBusinessCode(policy.getPolicyGeneralInfoAddInput().getLineOfBusinessCode());
		trxInfo.setReplacementType(policy.getPolicyGeneralInfoAddInput().getReplacementType());
		trxInfo.setResidentState(policy.getPolicyGeneralInfoAddInput().getResidentState());
		trxInfo.setIssueCounty(policy.getPolicyGeneralInfoAddInput().getIssueCounty());
		trxInfo.setPcrApplnState(policy.getPolicyGeneralInfoAddInput().getApplicationSignedState());
		trxInfo.setPcrDeliveryState(policy.getPolicyGeneralInfoAddInput().getPolicyDeliveryState());
		trxInfo.setTeamId(policy.getPolicyGeneralInfoAddInput().getTeamId());
		policyAddTrx.setProductCode(policy.getPolicyGeneralInfoAddInput().getProductCode1());
		trxInfo.setProductCode(policy.getProductCode2());

		// Policy Dates
		try {
			trxInfo.setIssueDate(RestDateHelper.toDate(policy.getPolicyDatesAddInput().getPolicyIssueDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		try {
			trxInfo.setApplicationSignedDate(
					RestDateHelper.toDate(policy.getPolicyDatesAddInput().getApplicationSignedDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		try {
			trxInfo.setPaidToDate(RestDateHelper.toDate(policy.getPolicyDatesAddInput().getDepositsPaidToDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		try {
			trxInfo.setUnderwritingAcceptDate(
					RestDateHelper.toDate(policy.getPolicyDatesAddInput().getUnderwritingAcceptanceDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		try {
			trxInfo.setInsuredDob(RestDateHelper.toDate(policy.getPolicyDatesAddInput().getInsuredDateOfBirth()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		try {
			trxInfo.setPcrHoRecvdDate(RestDateHelper.toDate(policy.getPolicyDatesAddInput().getHoReceivedDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		try {
			policyAddTrx
					.setEffectiveDate(RestDateHelper.toDate(policy.getPolicyDatesAddInput().getPolicyEffectiveDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}

		trxInfo.setPolicyStatus(policy.getPolicyDatesAddInput().getPolicyStatus());

		trxInfo.setUnderwritingStatusCode(policy.getPolicyDatesAddInput().getUnderwritingStatus());
		policyAddTrx.setOriginatorCode(policy.getPolicyDatesAddInput().getLastChgOperator());
		try {
			policyAddTrx.setProcessDate(RestDateHelper.toDate(policy.getPolicyDatesAddInput().getProcessDate()));
		} catch (BusinessObjectException e1) {
			e1.printStackTrace();
		} catch (ParseException e1) {
			e1.printStackTrace();
		}
		
		try {
			trxInfo.setIssueDate(RestDateHelper.toDate(policy.getPolicyDatesAddInput().getPolicyIssueDate()));
		} catch (BusinessObjectException e1) {
			e1.printStackTrace();
		} catch (ParseException e1) {
			e1.printStackTrace();
		}

		// Policy Processing Rules
		trxInfo.setCommissionIndicator(policy.getPolicySubmitProcessingRulesAddInput().getNetCommissionQualifiedInd());
		trxInfo.setAdvanceIndicator(policy.getPolicySubmitProcessingRulesAddInput().getAdvanceEligible());
		trxInfo.setCommOptionCode(policy.getPolicySubmitProcessingRulesAddInput().getCommissionOptionCode());
		trxInfo.setCommissionMethod(policy.getPolicySubmitProcessingRulesAddInput().getCommissionMethod());
		
		// Policy Servicing Office
		trxInfo.setServicingAgencyCode(policy.getPolicyServicingProducerAddInput().getServicingOfficeId());
		trxInfo.setServicingAgent(policy.getPolicyServicingProducerAddInput().getServicingProducerId());
		trxInfo.setServicingAgentProfile(policy.getPolicyServicingProducerAddInput().getProfile());

		// Policy Case Info
		try {
			trxInfo.setPlanEffectiveDate(
					RestDateHelper.toDate(policy.getPolicyCaseInfoAddInput().getCaseEffectiveDate()));
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		} catch (ParseException e) {
			e.printStackTrace();
		}
		;
		trxInfo.setPlanName(policy.getPolicyCaseInfoAddInput().getCaseName());
		trxInfo.setAdmnClassCode(policy.getPolicyCaseInfoAddInput().getAdminClassCode());
		trxInfo.setSigningAgent(policy.getPolicyCaseInfoAddInput().getOriginalSigningAgent());
		trxInfo.setPlanId(policy.getPolicyCaseInfoAddInput().getCaseIdentifier());

		if (policy.getPolicyAgtProfileInput().size() > 0) {
			policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo()
					.clear();
			for (int i = 0; i < policy.getPolicyAgtProfileInput().size(); i++) {
				PolicyAddTrxTransactionInformationProducerInfoCopyObject producerInfo = (PolicyAddTrxTransactionInformationProducerInfoCopyObject) trxInfo
						.createPolicyAddTrxTransactionInformationProducerInfo();
				producerInfo.setLevel1AgentId(DAOUtils.getJustifiedString(policy.getPolicyAgtProfileInput().get(i).getL1AgtId(), 10));
				producerInfo.setLevel1AgentProfile(policy.getPolicyAgtProfileInput().get(i).getL1AgtPro());
				producerInfo.setProductionPercent1st(policy.getPolicyAgtProfileInput().get(i).getProdPct1st());
				producerInfo.setProductionPercentRnl(policy.getPolicyAgtProfileInput().get(i).getProdPctRnl());
				producerInfo.setCommissionPercent1st(policy.getPolicyAgtProfileInput().get(i).getCommPct1st());
				producerInfo.setCommissionPercentRnl(policy.getPolicyAgtProfileInput().get(i).getCommPctRnl());
				producerInfo.setSalesGroup(policy.getPolicyAgtProfileInput().get(i).getSalesGroup());

				if (producerInfo.isPolicyAddTrxTransactionInformationProducerInfoPopulated())
					policyAddTrx.getPolicyAddTrxTransactionInformation()
							.getPolicyAddTrxTransactionInformationProducerInfo().add(producerInfo);
			}
		}

		return policyAddTrx;
	}

	private void validate(RestServiceParam restParam, PolicySubmitInput policy) {

		if (policy.getCompanyCode().trim().equals(""))
			throw new NotFoundException("Missing value in the field Company Code ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentTemplate.class, "companyCode",
				policy.getCompanyCode())) {
			throw new RestServiceException(new ErrorDetails("Invalid Company Code ", HttpStatus.BAD_REQUEST));
		}

		if (policy.getPolicyDatesAddInput().getPolicyEffectiveDate().trim().equals("")) {
			throw new NotFoundException("Missing value in the field Effective Date");
		} else if (!compareDate(policy.getPolicyDatesAddInput().getPolicyEffectiveDate())) {
			throw new RestServiceException(new ErrorDetails("Effective Date must be between 01/01/1900 and 12/31/9999",
					HttpStatus.BAD_REQUEST));
		}

		if (!policy.getPolicyGeneralInfoAddInput().getGender().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "InsuredSex",
					policy.getPolicyGeneralInfoAddInput().getGender())) {
				throw new RestServiceException(new ErrorDetails("Invalid Gender Code ", HttpStatus.BAD_REQUEST));
			}
		}

		if (policy.getPolicyGeneralInfoAddInput().getPlanCode().trim().equals(""))
			throw new NotFoundException("Missing value in the field Plan Code ");

		if (policy.getPolicyGeneralInfoAddInput().getResidentState().trim().equals(""))
			throw new NotFoundException("Missing value in the field Resident State ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "ResidentState",
				policy.getPolicyGeneralInfoAddInput().getResidentState())) {
			throw new RestServiceException(new ErrorDetails("Invalid Resident State", HttpStatus.BAD_REQUEST));
		}

		if (policy.getPolicyGeneralInfoAddInput().getIssueState().trim().equals(""))
			throw new NotFoundException("Missing value in the field Issue State ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "IssueState",
				policy.getPolicyGeneralInfoAddInput().getIssueState())) {
			throw new RestServiceException(new ErrorDetails("Invalid Issue State", HttpStatus.BAD_REQUEST));
		}

		if (policy.getPolicyDatesAddInput().getPolicyIssueDate().trim().equals("")) {
			throw new NotFoundException("Missing value in the field Issue Date ");
		} else if (!compareDate(policy.getPolicyDatesAddInput().getPolicyIssueDate())) {
			throw new RestServiceException(
					new ErrorDetails("Issue Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
		}
		
		if (policy.getPolicyDatesAddInput().getProcessDate().trim().equals("")) {
			throw new NotFoundException("Missing value in the field Process Date");
		} else if (!compareDate(policy.getPolicyDatesAddInput().getProcessDate())) {
			throw new RestServiceException(
					new ErrorDetails("Process Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
		}

		if (policy.getPolicyDatesAddInput().getApplicationSignedDate().trim().equals("")) {
			throw new NotFoundException("Missing value in the field App Signed Date ");
		} else if (!compareDate(policy.getPolicyDatesAddInput().getApplicationSignedDate())) {
			throw new RestServiceException(new ErrorDetails("App Signed Date must be between 01/01/1900 and 12/31/9999",
					HttpStatus.BAD_REQUEST));
		}

		if (policy.getPolicyDatesAddInput().getHoReceivedDate().trim().equals("")) {
			throw new NotFoundException("Missing value in the field Ho Received Date ");
		} else if (!compareDate(policy.getPolicyDatesAddInput().getHoReceivedDate())) {
			throw new RestServiceException(new ErrorDetails(
					"HO Received Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
		}

		if (policy.getPolicyDatesAddInput().getUnderwritingAcceptanceDate().trim().equals("")) {
			throw new NotFoundException("Missing value in the field Underwriting Acc Date ");
		} else if (!compareDate(policy.getPolicyDatesAddInput().getUnderwritingAcceptanceDate())) {
			throw new RestServiceException(new ErrorDetails(
					"Underwriting Acceptance Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
		}

		if (!policy.getPolicyDatesAddInput().getDepositsPaidToDate().trim().equals("")) {
			if (!compareDate(policy.getPolicyDatesAddInput().getDepositsPaidToDate())) {
				throw new RestServiceException(new ErrorDetails(
						"Deposits Paid to Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyDatesAddInput().getDepositsPaidToDate().trim().equals("")) {
			if (!compareDate(policy.getPolicyDatesAddInput().getDepositsPaidToDate())) {
				throw new RestServiceException(new ErrorDetails(
						"Deposits Paid to Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyServicingProducerAddInput().getServicingProducerId().equalsIgnoreCase("")) {
			if (policy.getPolicyServicingProducerAddInput().getProfile().equalsIgnoreCase("")) {
				throw new NotFoundException("Missing value in the field Servicing Profile");
			} else if (policy.getPolicyServicingProducerAddInput().getEffectiveDate().equalsIgnoreCase("")) {
				throw new NotFoundException("Missing value in the field Servicing Effective Date");
			}
		}

		if (!policy.getPolicyServicingProducerAddInput().getServicingProducerId().equalsIgnoreCase("")
				&& !policy.getPolicyServicingProducerAddInput().getProfile().equalsIgnoreCase("")) {
			if (policy.getPolicyServicingProducerAddInput().getEffectiveDate().equalsIgnoreCase("")) {
				throw new NotFoundException("Missing value in the field Servicing Effective Date");
			}
		}

		if (!policy.getPolicyDatesAddInput().getInsuredDateOfBirth().trim().equals("")) {
			if (!compareDate(policy.getPolicyDatesAddInput().getInsuredDateOfBirth())) {
				throw new RestServiceException(new ErrorDetails("Insured DOB must be between 01/01/1900 and 12/31/9999",
						HttpStatus.BAD_REQUEST));
			}
		}

		if (policy.getInsuredLastName().trim().equals(""))
			throw new NotFoundException("Missing value in the field Insured Last Name");

		if (policy.getPolicyGeneralInfoAddInput().getLineOfBusinessCode().equals(""))
			throw new NotFoundException("Missing value in the field Line Of Business");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "LineOfBusinessCode",
				policy.getPolicyGeneralInfoAddInput().getLineOfBusinessCode())) {
			throw new RestServiceException(new ErrorDetails("Invalid LOB Code", HttpStatus.BAD_REQUEST));
		}

		if (!policy.getPolicyDatesAddInput().getPolicyStatus().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "PolicyStatus",
					policy.getPolicyDatesAddInput().getPolicyStatus())) {
				throw new RestServiceException(new ErrorDetails("Invalid Policy Status", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getBillingFrequency().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "BillingFrequency",
					policy.getBillingFrequency())) {
				throw new RestServiceException(new ErrorDetails("Invalid Billing Frequency", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyMiscellaneousAddInput().getPensionCode().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "PensionCode",
					policy.getPolicyMiscellaneousAddInput().getPensionCode())) {
				throw new RestServiceException(new ErrorDetails("Invalid Pension Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyMiscellaneousAddInput().getParticipationCode().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "ParticipationCode",
					policy.getPolicyMiscellaneousAddInput().getParticipationCode())) {
				throw new RestServiceException(new ErrorDetails("Invalid Participation Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyMiscellaneousAddInput().getQualificationCode().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "QualificationCode",
					policy.getPolicyMiscellaneousAddInput().getQualificationCode())) {
				throw new RestServiceException(new ErrorDetails("Invalid Qualification Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyMiscellaneousAddInput().getGroupIndCode().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "GroupIndCode",
					policy.getPolicyMiscellaneousAddInput().getGroupIndCode())) {
				throw new RestServiceException(
						new ErrorDetails("Invalid Group Individual Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPremiumInd().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "PremiumIndicator",
					policy.getPremiumInd())) {
				throw new RestServiceException(new ErrorDetails("Invalid Group Process Ind", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyGeneralInfoAddInput().getReplacementType().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "ReplacementType",
					policy.getPolicyGeneralInfoAddInput().getReplacementType())) {
				throw new RestServiceException(new ErrorDetails("Invalid Replacement Type", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyMiscellaneousAddInput().getNonStandardInd().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "NonStandardInd",
					policy.getPolicyMiscellaneousAddInput().getNonStandardInd())) {
				throw new RestServiceException(new ErrorDetails("Invalid Non Standard Ind", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyDatesAddInput().getUnderwritingStatus().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "UnderwritingStatusCode",
					policy.getPolicyDatesAddInput().getUnderwritingStatus())) {
				throw new RestServiceException(
						new ErrorDetails("Invalid Underwriting Status Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyGeneralInfoAddInput().getIssueCounty().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "IssueCounty",
					policy.getPolicyGeneralInfoAddInput().getIssueCounty())) {
				throw new RestServiceException(new ErrorDetails("Invalid Issue County", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicySubmitProcessingRulesAddInput().getCommissionOptionCode().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "CommissionOptionCode",
					policy.getPolicySubmitProcessingRulesAddInput().getCommissionOptionCode())) {
				throw new RestServiceException(new ErrorDetails("Invalid Comm Option Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyGeneralInfoAddInput().getApplicationSignedState().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "PcrApplnState",
					policy.getPolicyGeneralInfoAddInput().getApplicationSignedState())) {
				throw new RestServiceException(
						new ErrorDetails("Invalid Application Signed State", HttpStatus.BAD_REQUEST));
			}
		}

		if (!policy.getPolicyGeneralInfoAddInput().getPolicyDeliveryState().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyCommission.class, "PcrDeliveryState",
					policy.getPolicyGeneralInfoAddInput().getPolicyDeliveryState())) {
				throw new RestServiceException(new ErrorDetails("Invalid Delivery State", HttpStatus.BAD_REQUEST));
			}
		}

		if (!(policy.getJointInd().equalsIgnoreCase("Y") || policy.getJointInd().equalsIgnoreCase("N")
				|| policy.getJointInd().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid Joint Ind", HttpStatus.BAD_REQUEST));
		}

		if (!(policy.getPolicyMiscellaneousAddInput().getTargetDepositsIndicator().equalsIgnoreCase("N")
				|| policy.getPolicyMiscellaneousAddInput().getTargetDepositsIndicator().equalsIgnoreCase("T")
				|| policy.getPolicyMiscellaneousAddInput().getTargetDepositsIndicator().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid Target Ind", HttpStatus.BAD_REQUEST));
		}

		if (!(policy.getPolicySubmitProcessingRulesAddInput().getAdvanceEligible().equalsIgnoreCase("N")
				|| policy.getPolicySubmitProcessingRulesAddInput().getAdvanceEligible().equalsIgnoreCase("Y")
				|| policy.getPolicySubmitProcessingRulesAddInput().getAdvanceEligible().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid Advance Eligible", HttpStatus.BAD_REQUEST));
		}

		if (!(policy.getPolicySubmitProcessingRulesAddInput().getNetCommissionQualifiedInd().equalsIgnoreCase("N")
				|| policy.getPolicySubmitProcessingRulesAddInput().getNetCommissionQualifiedInd().equalsIgnoreCase("Y")
				|| policy.getPolicySubmitProcessingRulesAddInput().getNetCommissionQualifiedInd().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid Net Commission Ind", HttpStatus.BAD_REQUEST));
		}
		
		if (!policy.getPolicyGeneralInfoAddInput().getProductCode1().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionPlanTableOverrideData.class, "ProductCode",
					policy.getPolicyGeneralInfoAddInput().getProductCode1())) {
				throw new RestServiceException(new ErrorDetails("Invalid Product Code 1", HttpStatus.BAD_REQUEST));
			}
		}
		
		if (!policy.getProductCode2().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionPlanTableOverrideData.class, "ProductCode",
					policy.getProductCode2())) {
				throw new RestServiceException(new ErrorDetails("Invalid Product Code 2", HttpStatus.BAD_REQUEST));
			}
		}
		
		if (!(policy.getConfirmationInd().equalsIgnoreCase("N") || policy.getConfirmationInd().equalsIgnoreCase("Y")
				|| policy.getConfirmationInd().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid Confirmation Ind", HttpStatus.BAD_REQUEST));
		}
		
		if (!policy.getBillingOption().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyAddInput.class, "BillingOption",
					policy.getBillingOption())) {
				throw new RestServiceException(new ErrorDetails("Invalid Billing Option ", HttpStatus.BAD_REQUEST));
			}
		}
		
		if (!policy.getTrxCode().trim().equals("")) {
			
			if(!policy.getTrxCode().trim().equalsIgnoreCase("NEA"))
			{
				throw new RestServiceException(new ErrorDetails("Invalid trxCode", HttpStatus.BAD_REQUEST));	
			}
		}
		
		if (!policy.getSystemSourceCode().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyAddInput.class, "SystemSourceCode",
					policy.getSystemSourceCode())) {
				throw new RestServiceException(new ErrorDetails("Invalid System Source Code", HttpStatus.BAD_REQUEST));
			}
		}
		
		if (!policy.getPremiumClassCode().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), PolicyAddInput.class, "PremiumClassCode",
					policy.getPremiumClassCode())) {
				throw new RestServiceException(new ErrorDetails("Invalid Premium Class Code", HttpStatus.BAD_REQUEST));
			}
		}
	}

	public PolicyServicingProducerResponse getPolicyServicingProducer(RestServiceParam restParam, String companyCode,
			String policyNum, String defaultServProd) throws BusinessException {
		PolicyServicingProducerResponse policyRes = null;
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		InquiryRequest inquiryRequest = (InquiryRequest) coreService.getBean("inquiryRequest");
		inquiryRequest.init(userContext);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyNum, 15));
		restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
		PolicyCommission policyComm = (PolicyCommission) service.findPolicy(param, inquiryRequest);
		List<PolicyCommissionServicingAgentsInfo> servicingInfoList = new ArrayList<>();

		if (!(defaultServProd.equalsIgnoreCase("Y") || defaultServProd.equalsIgnoreCase("N"))) {
			throw new RestServiceException(
					new ErrorDetails("Please Make showDefaultServicingProducer Field to 'Y' or 'N'", HttpStatus.BAD_REQUEST));
		}

		for (PolicyCommissionServicingAgentsInfo servicingAgentInfo : policyComm
				.getPolicyCommissionServicingAgentsInfo()) {
			if (servicingAgentInfo.getServicingAgentId().equalsIgnoreCase(policyComm.getServicingAgent())
					&& servicingAgentInfo.getServicingAgentProfile().equalsIgnoreCase(
							policyComm.getServicingAgentProfile())
					&& defaultServProd.equalsIgnoreCase("Y")) {
				servicingInfoList.add(servicingAgentInfo);
				break;
			}
			if (!(servicingAgentInfo.getServicingAgentId().equalsIgnoreCase(policyComm.getServicingAgent())
					&& servicingAgentInfo.getServicingAgentProfile()
							.equalsIgnoreCase(policyComm.getServicingAgentProfile()))
					&& defaultServProd.equalsIgnoreCase("N")) {
				servicingInfoList.add(servicingAgentInfo);
			}
		}
		policyRes = buildServicingProducerData(servicingInfoList, policyComm, restParam);
		return policyRes;
	}

	private PolicyServicingProducerResponse buildServicingProducerData(
			List<PolicyCommissionServicingAgentsInfo> servicingInfoList, PolicyCommission policyComm,
			RestServiceParam restParam) {

		PolicyServicingProducerResponse policyServicingProducerResponse = new PolicyServicingProducerResponse();
		List<PolicyServicingProducer> policyServicingProducer = new ArrayList<PolicyServicingProducer>();

		for (PolicyCommissionServicingAgentsInfo servicingAgentInfo : servicingInfoList) {
			PolicyServicingProducer policyServicingProducers = new PolicyServicingProducer();
			policyServicingProducers.setTerminationDate(servicingAgentInfo.getServProdTermDate());
			policyServicingProducers.setEffectiveDate(servicingAgentInfo.getServProdEffDate());
			policyServicingProducers.setServicingProducerId(servicingAgentInfo.getServicingAgentId());
			policyServicingProducers.setServicingProducerprofile(servicingAgentInfo.getServicingAgentProfile());
			policyServicingProducers.setLastChangeBy(policyComm.getLastChangeOperator());
			policyServicingProducers.setLastChangeDate(policyComm.getLastChangeDate());

			AprModel aprModel = (AprModel) getBean("aprModel");
			aprModel.setCompanyCode(policyComm.getCompanyCode());
			aprModel.setAgentId(servicingAgentInfo.getServicingAgentId());
			try {
				aprModel = service.inquireAPRByCompanyCodeAgentId(aprModel, restParam.getUserContext());
				if (aprModel == null) {
					policyServicingProducers.setServicingProducerName("");
				} else {
					MprModel mprModel = (MprModel) getBean("mprModel");
					if (aprModel != null) {
						mprModel.setMstrCompanyCode(aprModel.getMstrCompanyCode());
						mprModel.setMstrAgentId(aprModel.getMstrAgentId());
						mprModel = service.inquireMPRByMasterCompanyCodeAgentId(mprModel, restParam.getUserContext());
						if (mprModel != null) {
							if (mprModel.getPayNameCode().equalsIgnoreCase("I")) {
								policyServicingProducers.setServicingProducerName(
										mprModel.getFirstName() + " " + mprModel.getLastName());
							} else if (mprModel.getPayNameCode().equalsIgnoreCase("C")
									|| mprModel.getPayNameCode().equalsIgnoreCase("N")) {
								policyServicingProducers.setServicingProducerName(mprModel.getCorporateName());
							}
						}
					}
				}
			} catch (DataAccessException | BusinessException e) {
				e.printStackTrace();
			}
			List<PolicyServicingProducerAgreement> policyServicingProducerAgreementList = new ArrayList<PolicyServicingProducerAgreement>();
			try {
				AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
				ServiceParam param = restParam.getServiceParam();
				acrHindexMod.init(param.getUserContext());
				acrHindexMod.setCompanyCode(param.getUserContext().getCompanyCode());
				acrHindexMod.setAgentId(servicingAgentInfo.getServicingAgentId());
				acrHindexMod.setAgentProfile(servicingAgentInfo.getServicingAgentProfile());
				acrHindexMod.setRecordType("CX");

				List<AcrHindexModel> acrHindexModelList = policyServicingProducerService
						.getAgreementListByAgentIdProfile(acrHindexMod, param.getUserContext());
				for (AcrHindexModel acrHindexModel : acrHindexModelList) {
					PolicyServicingProducerAgreement policyServicingProducerAgreement = new PolicyServicingProducerAgreement();
					policyServicingProducerAgreement.setHierarchyLevel(acrHindexModel.getHierarchyLevel());
					policyServicingProducerAgreement.setContractTypecode(acrHindexModel.getContractTypeCode());
					policyServicingProducerAgreement.setAgreementEffectiveDate(acrHindexModel.getEffectiveDte());
					policyServicingProducerAgreement.setSuperiorAgentId(acrHindexModel.getSuperiorAgentId());
					policyServicingProducerAgreement.setSuperiorAgentProfile(acrHindexModel.getSuperiorAgtPro());
					policyServicingProducerAgreement.setAgreementTerminationDate(acrHindexModel.getTerminationDte());
					policyServicingProducerAgreementList.add(policyServicingProducerAgreement);
				}
			} catch (DataAccessException | BusinessException e) {
				e.printStackTrace();
			}
			policyServicingProducers.setPolicyServicingProducerAgreement(policyServicingProducerAgreementList);
			policyServicingProducer.add(policyServicingProducers);
		}
		policyServicingProducerResponse.setPolicyServicingProducerList(policyServicingProducer);
		return policyServicingProducerResponse;

	}
	
	public PolicyServicingProducerResponse getServicingProducerHierarchy(RestServiceParam restParam, String companyCode,
			String policyNum, String defaultServProd, String displayHierarchy, String printHierarchy)
			throws BusinessException {
		PolicyServicingProducerResponse policyHierarchyRes = null;
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		InquiryRequest inquiryRequest = (InquiryRequest) coreService.getBean("inquiryRequest");
		inquiryRequest.init(userContext);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyNum, 15));
		restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
		PolicyCommission policyComm = (PolicyCommission) service.findPolicy(param, inquiryRequest);
		List<PolicyCommissionServicingAgentsInfo> servicingInfoList = new ArrayList<>();

		if (!(defaultServProd.equalsIgnoreCase("Y") || defaultServProd.equalsIgnoreCase("N"))) {
			throw new RestServiceException(new ErrorDetails(
					"Please Make showDefaultServicingProducer Field to 'Y' or 'N'", HttpStatus.BAD_REQUEST));
		}
		if (!(displayHierarchy.equalsIgnoreCase("Y") || displayHierarchy.equalsIgnoreCase("N"))) {
			throw new RestServiceException(
					new ErrorDetails("Please Make showDisplayHierarchy Field to 'Y' or 'N'", HttpStatus.BAD_REQUEST));
		}
		if (!(printHierarchy.equalsIgnoreCase("Y") || printHierarchy.equalsIgnoreCase("N"))) {
			throw new RestServiceException(
					new ErrorDetails("Please Make showPrintHierarchy Field to 'Y' or 'N'", HttpStatus.BAD_REQUEST));
		}

		if ((displayHierarchy.equalsIgnoreCase("N") && printHierarchy.equalsIgnoreCase("N"))) {
			throw new RestServiceException(
					new ErrorDetails("Please enter Y for either of them or both", HttpStatus.BAD_REQUEST));
		}

		for (PolicyCommissionServicingAgentsInfo servicingAgentInfo : policyComm
				.getPolicyCommissionServicingAgentsInfo()) {
			if (servicingAgentInfo.getServicingAgentId().equalsIgnoreCase(policyComm.getServicingAgent())
					&& servicingAgentInfo.getServicingAgentProfile().equalsIgnoreCase(
							policyComm.getServicingAgentProfile())
					&& defaultServProd.equalsIgnoreCase("Y")) {
				servicingInfoList.add(servicingAgentInfo);
				break;
			}
			if (!(servicingAgentInfo.getServicingAgentId().equalsIgnoreCase(policyComm.getServicingAgent())
					&& servicingAgentInfo.getServicingAgentProfile()
							.equalsIgnoreCase(policyComm.getServicingAgentProfile()))
					&& defaultServProd.equalsIgnoreCase("N")) {
				servicingInfoList.add(servicingAgentInfo);
			}
		}
		policyHierarchyRes = buildServicingProducerHierarchyData(servicingInfoList, policyComm, restParam,
				displayHierarchy, printHierarchy);
		return policyHierarchyRes;
	}

	private PolicyServicingProducerResponse buildServicingProducerHierarchyData(
			List<PolicyCommissionServicingAgentsInfo> servicingInfoList, PolicyCommission policyComm,
			RestServiceParam restParam, String displayHierarchy, String printHierarchy) {

		PolicyServicingProducerResponse policyServicingProducerResponse = new PolicyServicingProducerResponse();
		List<PolicyServicingProducerHierarchy> policyServicingProducer = new ArrayList<PolicyServicingProducerHierarchy>();

		for (PolicyCommissionServicingAgentsInfo servicingAgentInfo : servicingInfoList) {
			PolicyServicingProducerHierarchy policyServicingProducers = new PolicyServicingProducerHierarchy();
			policyServicingProducers.setPolicyServicingProducerid(servicingAgentInfo.getServicingAgentId());
			policyServicingProducers.setPolicyServicingProducerprofile(servicingAgentInfo.getServicingAgentProfile());
			AprModel aprModel = (AprModel) getBean("aprModel");
			aprModel.setCompanyCode(policyComm.getCompanyCode());
			aprModel.setAgentId(servicingAgentInfo.getServicingAgentId());
			try {
				aprModel = service.inquireAPRByCompanyCodeAgentId(aprModel, restParam.getUserContext());
				if (aprModel == null) {
					policyServicingProducers.setPolicyServicingProducername("");
				} else {
					MprModel mprModel = (MprModel) getBean("mprModel");
					if (aprModel != null) {
						mprModel.setMstrCompanyCode(aprModel.getMstrCompanyCode());
						mprModel.setMstrAgentId(aprModel.getMstrAgentId());
						mprModel = service.inquireMPRByMasterCompanyCodeAgentId(mprModel, restParam.getUserContext());
						if (mprModel != null) {
							if (mprModel.getPayNameCode().equalsIgnoreCase("I")) {
								policyServicingProducers.setPolicyServicingProducername(
										mprModel.getFirstName() + " " + mprModel.getLastName());
							} else if (mprModel.getPayNameCode().equalsIgnoreCase("C")
									|| mprModel.getPayNameCode().equalsIgnoreCase("N")) {
								policyServicingProducers.setPolicyServicingProducername(mprModel.getCorporateName());
							}
						}
					}
				}
			} catch (DataAccessException | BusinessException e) {
				e.printStackTrace();
			}
			List<PolicyServicingProducerAgreement> policyServicingProducerAgreementList = new ArrayList<PolicyServicingProducerAgreement>();
			try {
				AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
				ServiceParam param = restParam.getServiceParam();
				acrHindexMod.init(param.getUserContext());
				acrHindexMod.setCompanyCode(param.getUserContext().getCompanyCode());
				acrHindexMod.setAgentId(servicingAgentInfo.getServicingAgentId());
				acrHindexMod.setAgentProfile(servicingAgentInfo.getServicingAgentProfile());
				acrHindexMod.setRecordType("CX");

				List<AcrHindexModel> acrHindexModelList = policyServicingProducerService
						.getAgreementListByAgentIdProfile(acrHindexMod, param.getUserContext());
				for (AcrHindexModel acrHindexModel : acrHindexModelList) {
					PolicyServicingProducerAgreement policyServicingProducerAgreement = new PolicyServicingProducerAgreement();
					policyServicingProducerAgreement.setHierarchyLevel(acrHindexModel.getHierarchyLevel());
					policyServicingProducerAgreement.setContractTypecode(acrHindexModel.getContractTypeCode());
					policyServicingProducerAgreement.setAgreementEffectiveDate(acrHindexModel.getEffectiveDte());
					policyServicingProducerAgreement.setSuperiorAgentId(acrHindexModel.getSuperiorAgentId());
					policyServicingProducerAgreement.setSuperiorAgentProfile(acrHindexModel.getSuperiorAgtPro());
					policyServicingProducerAgreement.setAgreementTerminationDate(acrHindexModel.getTerminationDte());
					policyServicingProducerAgreementList.add(policyServicingProducerAgreement);

					// display hierarchy Info
					List<ServicingProducerDisplayHierarchy> servicingProducerDisplayHierarchyList = new ArrayList<ServicingProducerDisplayHierarchy>();
					if (displayHierarchy.equalsIgnoreCase("Y") && acrHindexModel.getSuperiorAgentId() != null
							&& !acrHindexModel.getSuperiorAgentId().startsWith("*")) {
						InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
						inquiryRequest.init(restParam.getUserContext());
						CommissionHierarchyIndex commissionHierarchyIndex = (CommissionHierarchyIndex) getBean(
								"commissionHierarchyIndex");
						commissionHierarchyIndex.init(restParam.getUserContext());

						inquiryRequest.setCompanyCode(restParam.getUserContext().getCompanyCode());
						inquiryRequest.setAgentId(DAOUtils
								.getJustifiedString(servicingAgentInfo.getServicingAgentId().trim(), 10).toUpperCase());
						inquiryRequest.setAgentProfile(servicingAgentInfo.getServicingAgentProfile());
						inquiryRequest.setPplusDateKey(acrHindexModel.getTerminationDte());
						inquiryRequest.setPplusTermDate(acrHindexModel.getTerminationDte());
						inquiryRequest.setStartDate(new Date());
						inquiryRequest.setEffectiveDate(new Date());
						List<CommissionHierarchyIndexCommHierIndex> hierarchyLevelList = new ArrayList<CommissionHierarchyIndexCommHierIndex>();
						commissionHierarchyIndex = (CommissionHierarchyIndex) policyServicingProducerService
								.inquireHierarchyIndex(param, inquiryRequest);
						hierarchyLevelList = commissionHierarchyIndex.getCommissionHierarchyIndexCommHierIndex();
						for (CommissionHierarchyIndexCommHierIndex hierarchyList : hierarchyLevelList) {
							ServicingProducerDisplayHierarchy servicingProducerDisplayHierarchy = new ServicingProducerDisplayHierarchy();
							servicingProducerDisplayHierarchy.setLevel(hierarchyList.getHierarchyLevel());
							servicingProducerDisplayHierarchy.setProducerId(hierarchyList.getAgentId());
							servicingProducerDisplayHierarchy.setProfile(hierarchyList.getAgentProfile());
							servicingProducerDisplayHierarchy.setProducerName(hierarchyList.getProducerName());
							servicingProducerDisplayHierarchy.setContract(hierarchyList.getContractTypeCode());
							servicingProducerDisplayHierarchy.setEffectiveDate(hierarchyList.getEffectiveDate());
							servicingProducerDisplayHierarchy.setTerminationDate(hierarchyList.getTerminationDate());
							servicingProducerDisplayHierarchyList.add(servicingProducerDisplayHierarchy);

						}
					}
					policyServicingProducerAgreement
							.setServicingProducerDisplayHierarchyRecords(servicingProducerDisplayHierarchyList);
					// print hierarchy Info
					List<ServicingProducerPrintHierarchy> servicingProducerPrintHierarchyList = new ArrayList<ServicingProducerPrintHierarchy>();
					if (printHierarchy.equalsIgnoreCase("Y") && (acrHindexModel.getHierarchyLevel().intValue() != 1
							|| ((acrHindexModel.getEffectiveDte() != null
									&& !acrHindexModel.getEffectiveDte().after(new Date()))
									|| (acrHindexModel.getTerminationDte() != null
											&& !acrHindexModel.getTerminationDte().before(new Date()))))) {

						HiermngModel model = (HiermngModel) getBean("hiermngModel");
						String userId = ((PPlusUserContext) param.getUserContext()).getUserId8();
						model.setUserId(userId);
						model.setEffectiveDate(new Date());
						model.setAcrTermDte(new Date());
						model.setCompanyCode(restParam.getUserContext().getCompanyCode());
						model.setAgentId(DAOUtils
								.getJustifiedString(servicingAgentInfo.getServicingAgentId().trim(), 10).toUpperCase());
						model.setAgentProfile(servicingAgentInfo.getServicingAgentProfile());
						List<HmReportModel> rawData = hierarchyManagementService.getEntireHierarchyReportData(param,
								model);
						
						if (rawData != null && rawData.size() > 0) {
							HmReportModel prototype = rawData.get(0);
							ServicingProducerPrintHierarchy servicingProducerPrintHierarchy = new ServicingProducerPrintHierarchy();
							servicingProducerPrintHierarchy.setLevel(prototype.getHierarchyLevel());
							servicingProducerPrintHierarchy
									.setSuperiorProducer_profileId(prototype.getAgentId() + "-" + prototype.getAgentProfile());
							if (prototype.getCorporateName() != null
									&& !prototype.getCorporateName().trim().equals("")) {
								servicingProducerPrintHierarchy.setProducerName(prototype.getCorporateName());
							} else {
								servicingProducerPrintHierarchy
										.setProducerName(prototype.getLastName() + " " + prototype.getFirstName());
							}
							servicingProducerPrintHierarchy.setContractType(prototype.getContractType());
							servicingProducerPrintHierarchyList.add(servicingProducerPrintHierarchy);
						}

						if (rawData != null && rawData.size() > 0) {
							for (HmReportModel printHierarchyList : rawData) {
								ServicingProducerPrintHierarchy servicingProducerPrintHierarchy = new ServicingProducerPrintHierarchy();
								servicingProducerPrintHierarchy.setLevel(printHierarchyList.getSubHierLvl());
								servicingProducerPrintHierarchy
										.setProducer_profileId(printHierarchyList.getSubordAgentId() + "-"
												+ printHierarchyList.getSubordAgentPro());
								servicingProducerPrintHierarchy.setSuperiorAgent(
										printHierarchyList.getAgentId() + "-" + printHierarchyList.getAgentProfile());
								if (printHierarchyList.getSubCorpName() != null
										&& !printHierarchyList.getSubCorpName().trim().equals("")) {
									servicingProducerPrintHierarchy
											.setProducerName(printHierarchyList.getSubCorpName());
								} else {
									servicingProducerPrintHierarchy.setProducerName(printHierarchyList.getSubLastName()
											+ " " + printHierarchyList.getSubFirstName());
								}
								servicingProducerPrintHierarchy
										.setContractType(printHierarchyList.getSubContractType());
								servicingProducerPrintHierarchyList.add(servicingProducerPrintHierarchy);
							}
						}
					}
					policyServicingProducerAgreement
							.setServicingProducerPrintEntireHierarchyRecords(servicingProducerPrintHierarchyList);
				}
			} catch (DataAccessException | BusinessException e) {
				e.printStackTrace();
			}
			policyServicingProducers.setPolicyServicingProducerAgreements(policyServicingProducerAgreementList);
			policyServicingProducer.add(policyServicingProducers);
		}
		policyServicingProducerResponse.setPolicyServicingProducerHierarchyList(policyServicingProducer);
		return policyServicingProducerResponse;
	}
	
}
