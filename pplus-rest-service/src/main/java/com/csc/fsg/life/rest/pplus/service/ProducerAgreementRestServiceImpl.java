package com.csc.fsg.life.rest.pplus.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.avm.RulesManagerAvmImpl;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.common.util.NumberHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.FlexCompSchemaData;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_schemaModel;
import com.csc.fsg.life.pplus.arch.bo.HmDownlineSearchModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.ProductGroupingSchemaData;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupModel;
import com.csc.fsg.life.pplus.arch.bo.SchemaCellData;
import com.csc.fsg.life.pplus.arch.bo.SchemaColumnData;
import com.csc.fsg.life.pplus.arch.bo.TobtoModel;
import com.csc.fsg.life.pplus.arch.bo.TobwoModel;
import com.csc.fsg.life.pplus.arch.service.AgentProfileService;
import com.csc.fsg.life.pplus.arch.service.AgreementInquiryMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.HierarchyManagementService;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionAgentCommissionData;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionFlexCompData;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionPlanTableOverrideData;
import com.csc.fsg.life.pplus.producer.bo.AgentProfileKey;
import com.csc.fsg.life.pplus.producer.bo.AgentProfileProducerInfo;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.producer.bo.CommissionHierarchyIndex;
import com.csc.fsg.life.pplus.producer.bo.CommissionHierarchyIndexCommHierIndex;
import com.csc.fsg.life.pplus.producer.bo.ContractInq;
import com.csc.fsg.life.pplus.producer.bo.ContractInqPplusContract;
import com.csc.fsg.life.pplus.producer.copyobject.AgentProfileCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentProfileKeyCopyObject;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.Agreement;
import com.csc.fsg.life.rest.pplus.model.AgreementAdvisorBillingAbilityInfo;
import com.csc.fsg.life.rest.pplus.model.AgreementFlexCompData;
import com.csc.fsg.life.rest.pplus.model.AgreementMiscellaneousInfo;
import com.csc.fsg.life.rest.pplus.model.AgreementPayInfo;
import com.csc.fsg.life.rest.pplus.model.AgreementRateOverrideInfo;
import com.csc.fsg.life.rest.pplus.model.AgreementResource;
import com.csc.fsg.life.rest.pplus.model.AgreementRiaBillingGroup;
import com.csc.fsg.life.rest.pplus.model.DeleteRateOverrideInfo;
import com.csc.fsg.life.rest.pplus.model.DeleteRateOvverideUpdate;
import com.csc.fsg.life.rest.pplus.model.UpdateAgreementRateOverrideInfo;
import com.csc.fsg.life.rest.pplus.model.ProdAgreementUpdateInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreement;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreementBillingInfo;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreementFlexCompData;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreementAddInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAgreementResource;
import com.csc.fsg.life.rest.pplus.model.ProductAnnuityGroup1;
import com.csc.fsg.life.rest.pplus.model.ProductAnnuityGroup2;
import com.csc.fsg.life.rest.pplus.model.ProductExecLifeGroup1;
import com.csc.fsg.life.rest.pplus.model.ProductExecLifeGroup2;
import com.csc.fsg.life.rest.pplus.model.ProductExecLifeGroup3;
import com.csc.fsg.life.rest.pplus.model.ProductTermLifeGroup1;
import com.csc.fsg.life.rest.util.RestDateHelper;
import com.csc.fsg.life.rules.IRulesManager;

/* Modifications: ENH1299, ENH1332,ENH1371,ENH1405 */

@Service
public class ProducerAgreementRestServiceImpl extends PPlusBaseServiceImpl implements ProducerAgreementRestService {

	@Autowired
	protected AgentProfileService agentProfileService = null;

	@Autowired
	protected AgreementInquiryMaintenanceService agreementInquiryMaintenanceService = null;

	@Autowired
	protected HierarchyManagementService hierarchyManagementService = null;

	private List<ProductGroupingSchemaData> productGroupingSchemaDataTableModel = new ArrayList<ProductGroupingSchemaData>();

	protected List<FlexCompSchemaData> flexCompSchemaDataTableModel = null;

	private AgentCommissionPlanTableOverrideData agentCommissionPlanTableOverrideDataLocal;

	public AgentCommissionPlanTableOverrideData getAgentCommissionPlanTableOverrideDataLocal() {
		return agentCommissionPlanTableOverrideDataLocal;
	}

	public void setAgentCommissionPlanTableOverrideDataLocal(
			AgentCommissionPlanTableOverrideData agentCommissionPlanTableOverrideDataLocal) {
		this.agentCommissionPlanTableOverrideDataLocal = agentCommissionPlanTableOverrideDataLocal;
	}

	public static final String TEMP_SCHEMA_GROUP = "0";
	public static final String COLUMN_TYPE_DOUBLE = "Double";
	private ContractInq contractInq;

	@Override
	public AgreementResource getActiveAgreements(RestServiceParam restParam, String companyCode, String producerId,
			String policyNumber, String effectiveDate, String signedDate) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();

		AgentProfileKey agentProfilekey = new AgentProfileKeyCopyObject();
		if (companyCode != null && !companyCode.isEmpty()) {
			if (validateFieldValueFromAVM(param.getUserContext(), AgentTemplate.class, "CompanyCode", companyCode)) {
				agentProfilekey.setCompanyCode(companyCode);
			} else {
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid Company Code", HttpStatus.BAD_REQUEST));
			}
		}
		try {
			if (effectiveDate != null && effectiveDate.trim().length() != 0)
				agentProfilekey.setEffectiveDate(RestDateHelper.toDate(effectiveDate));
			else if (signedDate != null && signedDate.trim().length() != 0)
				agentProfilekey.setEffectiveDate(RestDateHelper.toDate(signedDate));
		} catch (ParseException pex) {
			throw new RestServiceException(new ErrorDetails("Please enter valid date format", HttpStatus.BAD_REQUEST));
		}
		agentProfilekey.setProducerId(DAOUtils.getJustifiedString(producerId, 10));

		if (policyNumber != null && policyNumber.trim().length() != 0)
			agentProfilekey.setRequestId(DAOUtils.getJustifiedString(policyNumber, 15));

		AgentProfileCopyObject agentProfile = (AgentProfileCopyObject) agentProfileService.inquire(param,
				agentProfilekey);
		AgreementResource agreementResource = new AgreementResource();

		try {
			if (agentProfile != null && agentProfile.getAgentProfileProducerInfo() != null) {
				List<Agreement> agreements = new ArrayList<Agreement>();
				for (AgentProfileProducerInfo agentAgreementInfo : agentProfile.getAgentProfileProducerInfo()) {
					Agreement agreement = new Agreement();
					agreement.setAgreementDescription(agentAgreementInfo.getAgreementDescription());
					agreement.setProducerProfile(agentAgreementInfo.getProducerProfile());
					agreement.setCompanyCode(agentProfile.getCompanyCode());
					agreement.setProducerId(agentProfile.getProducerId());
					agreements.add(agreement);
				}
				agreementResource.setActiveAgreements(agreements);
			}

			return agreementResource;
		} finally {
			userContext.setProductCode(null);
		}
	}

	@Override
	public ProducerAgreementResource getAllActiveAgreements(RestServiceParam restParam, String companyCode,
			String producerId) throws DataAccessException, BusinessException, ParseException {
		ProducerAgreementResource producerAgreementResource = null;
		ServiceParam param = restParam.getServiceParam();
		AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
		acrHindexMod.init(restParam.getUserContext());
		acrHindexMod.setAgentId(producerId);
		acrHindexMod.setCompanyCode(companyCode);
		acrHindexMod.setRecordType("CX");

		List<AcrHindexModel> acrHindexModelList = agreementInquiryMaintenanceService.inquireACRHINDEX(acrHindexMod,
				restParam.getUserContext());

		producerAgreementResource = buildData(acrHindexModelList, restParam, companyCode, producerId);
		return producerAgreementResource;
	}

	public ProducerAgreementResource buildData(List<AcrHindexModel> acrHindexModelList, RestServiceParam restParam,
			String companyCode, String producerId) throws ParseException, ServiceManagerException, BusinessException {
		ProducerAgreementResource producerAgreementResource = new ProducerAgreementResource();
		List<ProducerAgreement> producerAgreementList = new ArrayList<ProducerAgreement>();
		for (AcrHindexModel acrHindexModel : acrHindexModelList) {
			if (acrHindexModel.getTerminationDte() == null
					|| acrHindexModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd"))) {
				ServiceParam param = restParam.getServiceParam();
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				inquiryRequest.init(restParam.getUserContext());
				inquiryRequest.setCompanyCode(companyCode);
				inquiryRequest.setAgentId(producerId);
				inquiryRequest.setAgentProfile(acrHindexModel.getAgentProfile());
				inquiryRequest.setPplusTermDate(acrHindexModel.getTerminationDte());
				AgentCommission agentCommission = (AgentCommission) agreementInquiryMaintenanceService
						.inquireAgentCommission(param, inquiryRequest);
				ProducerAgreement producerAgreement = new ProducerAgreement();
				AgreementPayInfo agreementPayInfo = new AgreementPayInfo();
				List<AgreementRateOverrideInfo> agreementRateOverrideInfoList = new ArrayList<>();
				List<AgentCommissionPlanTableOverrideData> overRideDataList = agentCommission
						.getAgentCommissionPlanTableOverrideData();
				AgreementMiscellaneousInfo agreementMiscellaneousInfo = new AgreementMiscellaneousInfo();
				producerAgreement.setAgentProfile(agentCommission.getAgentProfile());
				producerAgreement.setHierarchyLevel(String.valueOf(agentCommission.getAgentCommissionAgentCommissionData().getHierarchyLevel()));
				producerAgreement.setContractTypeCode(
						agentCommission.getAgentCommissionAgentCommissionData().getContractTypeCode());
				producerAgreement.setCompanyCode(agentCommission.getCompanyCode());
				producerAgreement
						.setDistTableId(agentCommission.getAgentCommissionAgentCommissionData().getDistTableId());
				producerAgreement
						.setEffectiveDate(agentCommission.getAgentCommissionAgentCommissionData().getEffectiveDate());
				producerAgreement.setAdvancePlanCode(
						agentCommission.getAgentCommissionAgentCommissionData().getAdvancePlanCode());
				producerAgreement.setSuperiorAgentId(agentCommission.getSuperiorAgentId());
				producerAgreement.setSuperiorAgentProfile(agentCommission.getSuperiorAgentProfile());
				if (agentCommission.getSuperiorAgentProfile().equalsIgnoreCase("***"))
					producerAgreement.setSuperiorProducer("Y");
				else
					producerAgreement.setSuperiorProducer("N");
				producerAgreement
						.setServiceDate(agentCommission.getAgentCommissionAgentCommissionData().getServiceDate());
				producerAgreement.setTerminationDte(
						agentCommission.getAgentCommissionAgentCommissionData().getTerminationDate());
				producerAgreement.setBypassAuthValidation(agentCommission.getAgentCommissionAgentCommissionData().getReferralFeeInd());
				producerAgreement.setTerminationReason(agentCommission.getAgentCommissionAgentCommissionData().getTerminationReason());
				producerAgreement.setExpenseAllowInd(agentCommission.getAgentCommissionAgentCommissionData().getExpenseAllowanceInd());
				producerAgreement.setAgentTerminStat(
						agentCommission.getAgentCommissionAgentCommissionData().getAgentTermStatus());
				producerAgreement
						.setServiceFeeInd(agentCommission.getAgentCommissionAgentCommissionData().getServiceFeeInd());
				producerAgreement
						.setReversionCode(agentCommission.getAgentCommissionAgentCommissionData().getReversionCode());
				producerAgreement.setNetCommissionInd(
						agentCommission.getAgentCommissionAgentCommissionData().getNetCommissionInd());
				producerAgreement.setRevertLevel(
						String.valueOf(agentCommission.getAgentCommissionAgentCommissionData().getRevertLevel()));
				producerAgreement.setNetCommEligDte(
						agentCommission.getAgentCommissionAgentCommissionData().getNetCommEligibilityDate());
				producerAgreement
						.setRevertAgentId(agentCommission.getAgentCommissionAgentCommissionData().getRevertAgentId());
				producerAgreement
						.setRevertAgentPro(agentCommission.getAgentCommissionAgentCommissionData().getRevertAgentPro());
				producerAgreement.setComments(agentCommission.getAgentCommissionAgentCommissionData().getUserArea2());
				if (!agentCommission.getAgentCommissionAgentCommissionData().getAddressPointerInd().equalsIgnoreCase("Y")) {
					producerAgreement.setAgreementAddressPointer("N");
				}
				producerAgreement.setSkipCommissionCalc(
						agentCommission.getAgentCommissionAgentCommissionData().getSkipCalculationsInd());
				producerAgreement.setAgreementsUsedFor(agentCommission.getAgentCommissionAgentCommissionData().getUserArea1());
				// setting Data for PaymentInfo
				agreementPayInfo.setPayAtProfileLvl(agentCommission.getPayAtAcrLevel());
				agreementPayInfo.setPaymentMethod(agentCommission.getPaymentMethod());
				producerAgreement.setAgreementPayInfo(agreementPayInfo);
				// setting Data for Rate Override Information
				for (AgentCommissionPlanTableOverrideData overRideDate : overRideDataList) {
					AgreementRateOverrideInfo agreementRateOverrideInfo = new AgreementRateOverrideInfo();
					agreementRateOverrideInfo.setCommissionRateOverride(overRideDate.getCommissionRateOverride());
					agreementRateOverrideInfo.setCoveragePlanCode(overRideDate.getCoveragePlanCode());
					agreementRateOverrideInfo.setProductCode(overRideDate.getProductCode());
					agreementRateOverrideInfo.setTableEntryOverride(overRideDate.getTableEntryOverride());
					agreementRateOverrideInfoList.add(agreementRateOverrideInfo);
				}
				producerAgreement.setAgreementRateOverrideInfo(agreementRateOverrideInfoList);
				SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
				agreementMiscellaneousInfo.setBrokerDealerNum(
						agentCommission.getAgentCommissionAgentCommissionData().getBrokerDealerNum());
				agreementMiscellaneousInfo
						.setOtherBdCode(agentCommission.getAgentCommissionAgentCommissionData().getOtherBdCode());
				agreementMiscellaneousInfo
						.setBdBranchNum(agentCommission.getAgentCommissionAgentCommissionData().getBdBranchNum());
				agreementMiscellaneousInfo
						.setOsjInd(agentCommission.getAgentCommissionAgentCommissionData().getOsjInd());
				agreementMiscellaneousInfo
						.setTranslNumber(agentCommission.getAgentCommissionAgentCommissionData().getTranslNumber());
				agreementMiscellaneousInfo
						.setRegionNumber(agentCommission.getAgentCommissionAgentCommissionData().getRegionNumber());
				agreementMiscellaneousInfo
						.setWaccIndicator(agentCommission.getAgentCommissionAgentCommissionData().getWaccIndicator());
				agreementMiscellaneousInfo
						.setHouseAccount(agentCommission.getAgentCommissionAgentCommissionData().getHouseAccount());
				agreementMiscellaneousInfo
						.setFicaInd(agentCommission.getAgentCommissionAgentCommissionData().getFicaInd());
				agreementMiscellaneousInfo
						.setPositionType(agentCommission.getAgentCommissionAgentCommissionData().getPositionTypeInd());
				// Format the Date object to a String
				Date date = agentCommission.getAgentCommissionAgentCommissionData().getDartEffectiveDate();
				Date date1 = agentCommission.getAgentCommissionAgentCommissionData().getDartTerminDate();
				if (date != null) {
					String dartEffDateString = dateFormat.format(date);
					agreementMiscellaneousInfo.setDartEffectiveDate(dartEffDateString);
				}
				if (date1 != null) {
					String dartTerDateString = dateFormat.format(date1);
					agreementMiscellaneousInfo.setDartTerminDate(dartTerDateString);

				}

				agreementMiscellaneousInfo
						.setRoleType(agentCommission.getAgentCommissionAgentCommissionData().getRoleType());
				producerAgreement.setAgreementMiscellaneousInfo(agreementMiscellaneousInfo);
				producerAgreementList.add(producerAgreement);
			}
		}
		producerAgreementResource.setAllActiveAgreementList(producerAgreementList);
		return producerAgreementResource;
	}

	@Override
	public ProducerAgreementResource getActiveAgreementsBillingInfo(RestServiceParam restParam, String companyCode,
			String producerId) throws DataAccessException, BusinessException, ParseException {
		ProducerAgreementResource producerAgreementResource = null;
		ServiceParam param = restParam.getServiceParam();
		AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
		acrHindexMod.init(restParam.getUserContext());
		acrHindexMod.setAgentId(producerId);
		acrHindexMod.setCompanyCode(companyCode);
		acrHindexMod.setRecordType("CX");

		List<AcrHindexModel> acrHindexModelList = agreementInquiryMaintenanceService.inquireACRHINDEX(acrHindexMod,
				restParam.getUserContext());
		producerAgreementResource = buildBillingData(acrHindexModelList, restParam, companyCode, producerId);
		return producerAgreementResource;
	}

	public ProducerAgreementResource buildBillingData(List<AcrHindexModel> acrHindexModelList,
			RestServiceParam restParam, String companyCode, String producerId)
			throws ParseException, ServiceManagerException, BusinessException {
		ProducerAgreementResource producerAgreementResource = new ProducerAgreementResource();

		List<ProducerAgreementBillingInfo> producerAgreementBillingInfoList = new ArrayList<ProducerAgreementBillingInfo>();
		for (AcrHindexModel acrHindexModel : acrHindexModelList) {
			if (acrHindexModel.getTerminationDte() == null
					|| acrHindexModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd"))) {
				ServiceParam param = restParam.getServiceParam();
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				inquiryRequest.init(restParam.getUserContext());
				inquiryRequest.setCompanyCode(companyCode);
				inquiryRequest.setAgentId(producerId);
				inquiryRequest.setAgentProfile(acrHindexModel.getAgentProfile());
				inquiryRequest.setPplusTermDate(acrHindexModel.getTerminationDte());
				inquiryRequest.setPplusDateKey(acrHindexModel.getTerminationDte());
				inquiryRequest.setStartDate(acrHindexModel.getEffectiveDte());
				AgentCommission agentCommission = (AgentCommission) agreementInquiryMaintenanceService
						.inquireAgentCommission(param, inquiryRequest);
				ProducerAgreementBillingInfo producerAgreementBillingInfo = new ProducerAgreementBillingInfo();
				AgreementPayInfo agreementPayInfo = new AgreementPayInfo();
				List<AgreementAdvisorBillingAbilityInfo> agreementAdvisorBillingAbilityInfoList = new ArrayList<>();
				List<AgreementRiaBillingGroup> agreementRiaBillingGroupoList = new ArrayList<>();

				producerAgreementBillingInfo.setAgentProfile(agentCommission.getAgentProfile());
				producerAgreementBillingInfo.setHierarchyLevel(String.valueOf(agentCommission.getAgentCommissionAgentCommissionData().getHierarchyLevel()));
				producerAgreementBillingInfo.setContractTypeCode(
						agentCommission.getAgentCommissionAgentCommissionData().getContractTypeCode());
				producerAgreementBillingInfo
						.setEffectiveDate(agentCommission.getAgentCommissionAgentCommissionData().getEffectiveDate());

				// setting Data for Advisor Ability Billing Info
				if (isValidRIAContract(agentCommission,restParam,companyCode)) {
					CommissionHierarchyIndex commissionHierarchyIndex = (CommissionHierarchyIndex) getBean(
							"commissionHierarchyIndex");
					commissionHierarchyIndex = (CommissionHierarchyIndex) agreementInquiryMaintenanceService
							.inquireHierarchyIndex(param, inquiryRequest);
					for (CommissionHierarchyIndexCommHierIndex commissionHierarchyIndexData : commissionHierarchyIndex
							.getCommissionHierarchyIndexCommHierIndex()) {
						AgreementAdvisorBillingAbilityInfo agreementAdvisorBillingAbilityInfo = new AgreementAdvisorBillingAbilityInfo();
						agreementAdvisorBillingAbilityInfo
								.setHierarchyLevel(commissionHierarchyIndexData.getHierarchyLevel().intValue());
						agreementAdvisorBillingAbilityInfo.setAgentId(commissionHierarchyIndexData.getAgentId());
						agreementAdvisorBillingAbilityInfo.setAgentProfile(commissionHierarchyIndexData.getAgentProfile());
						agreementAdvisorBillingAbilityInfo
								.setSuperiorAgentId(commissionHierarchyIndexData.getSuperiorAgentId());
						agreementAdvisorBillingAbilityInfo
								.setSuperiorAgtPro(commissionHierarchyIndexData.getSuperiorAgentProfile());
						agreementAdvisorBillingAbilityInfo.setEffectiveDte(commissionHierarchyIndexData.getEffectiveDate());
						agreementAdvisorBillingAbilityInfo
								.setBillingPermission(commissionHierarchyIndexData.getBillingPermission());
						agreementAdvisorBillingAbilityInfoList.add(agreementAdvisorBillingAbilityInfo);

					}
//				producerAgreementBillingInfo
//				.setAgreementAdvisorBillingAbilityInfo(agreementAdvisorBillingAbilityInfoList);

					HmDownlineSearchModel model = (HmDownlineSearchModel) getBean("hmDownlineSearchModel");
					model.setCompanyCode(companyCode);
					model.setSuperiorAgentId(acrHindexModel.getAgentId());
					model.setSuperiorAgtPro(acrHindexModel.getAgentProfile());
					model.setEffectiveDate(new Date());
					model.setTerminationDate(new Date());
					model.setHindexEffectiveDate(new Date());
					List<HmDownlineSearchModel> downRecordsList = null;
					downRecordsList = hierarchyManagementService.searchHierarchyDownline(param, model);
					for (HmDownlineSearchModel downRecord : downRecordsList) {
						AgreementAdvisorBillingAbilityInfo agreementAdvisorBillingAbilityInfo = new AgreementAdvisorBillingAbilityInfo();
						agreementAdvisorBillingAbilityInfo.setHierarchyLevel(downRecord.getHierarchyLevel());
						agreementAdvisorBillingAbilityInfo.setAgentId(downRecord.getAgentId());
						agreementAdvisorBillingAbilityInfo.setAgentProfile(downRecord.getAgentProfile());
						agreementAdvisorBillingAbilityInfo.setSuperiorAgentId(downRecord.getSuperiorAgentId());
						agreementAdvisorBillingAbilityInfo.setSuperiorAgtPro(downRecord.getSuperiorAgtPro());
						agreementAdvisorBillingAbilityInfo.setEffectiveDte(downRecord.getEffectiveDate());
						agreementAdvisorBillingAbilityInfo.setBillingPermission(downRecord.getBillingPermission());
						agreementAdvisorBillingAbilityInfoList.add(agreementAdvisorBillingAbilityInfo);

					}
				}
				producerAgreementBillingInfo
						.setAgreementAdvisorBillingAbilityInfo(agreementAdvisorBillingAbilityInfoList);
				// setting Data for RIA Billing Info
				boolean validContract = isValidRIAContract(agentCommission, restParam, companyCode);
				if (validContract && agentCommission.getAgentCommissionAgentCommissionData().getBillingPermission()
						.equalsIgnoreCase("Y")) {
					RiaBillingGroupModel billingGroupModel = (RiaBillingGroupModel) getBean("riaBillingGroupModel");
					billingGroupModel.init(restParam.getUserContext());
					billingGroupModel.setCompanyCode(companyCode);
					billingGroupModel.setAgentId(acrHindexModel.getAgentId());
					billingGroupModel.setAgentProfile(acrHindexModel.getAgentProfile());
					List<RiaBillingGroupModel> riaBillingGroupPolicyModelList = agreementInquiryMaintenanceService
							.getACRBillingGroups(billingGroupModel, restParam.getUserContext());
					for (RiaBillingGroupModel riaBillingList : riaBillingGroupPolicyModelList) {
						AgreementRiaBillingGroup agreementRiaBillingGroup = new AgreementRiaBillingGroup();
						agreementRiaBillingGroup.setGroupName(riaBillingList.getGroupName());
						agreementRiaBillingGroup.setGroupNumber(riaBillingList.getGroupNum());
						agreementRiaBillingGroup.setGroupFrequency(riaBillingList.getRiaBillingFrequency());
						agreementRiaBillingGroupoList.add(agreementRiaBillingGroup);
					}
				}
				producerAgreementBillingInfo.setAgreementRiaBillingGroup(agreementRiaBillingGroupoList);
				producerAgreementBillingInfoList.add(producerAgreementBillingInfo);
			}
		}
		producerAgreementResource.setActiveAgreementBillingInfo(producerAgreementBillingInfoList);
		return producerAgreementResource;
	}

	@Override
	public ProducerAgreementResource getActiveAgreementsFlexCompData(RestServiceParam restParam, String companyCode,
			String producerId) throws DataAccessException, BusinessException, ParseException {
		ProducerAgreementResource producerAgreementResource = null;
		ServiceParam param = restParam.getServiceParam();
		AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
		acrHindexMod.init(restParam.getUserContext());
		acrHindexMod.setAgentId(producerId);
		acrHindexMod.setCompanyCode(companyCode);
		acrHindexMod.setRecordType("CX");
		List<AcrHindexModel> acrHindexModelList = agreementInquiryMaintenanceService.inquireACRHINDEX(acrHindexMod,
				restParam.getUserContext());
		producerAgreementResource = buildFlexCompData(acrHindexModelList, restParam, companyCode, producerId);
		return producerAgreementResource;
	}

	public ProducerAgreementResource buildFlexCompData(List<AcrHindexModel> acrHindexModelList,
			RestServiceParam restParam, String companyCode, String producerId)
			throws ParseException, ServiceManagerException, BusinessException {
		ProducerAgreementResource producerAgreementResource = new ProducerAgreementResource();
		List<ProducerAgreementFlexCompData> producerAgreementFlexCompDataList = new ArrayList<ProducerAgreementFlexCompData>();
		for (AcrHindexModel acrHindexModel : acrHindexModelList) {
			if (acrHindexModel.getTerminationDte() == null
					|| acrHindexModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd"))) {
				ServiceParam param = restParam.getServiceParam();
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				inquiryRequest.init(restParam.getUserContext());
				inquiryRequest.setCompanyCode(companyCode);
				inquiryRequest.setAgentId(producerId);
				inquiryRequest.setAgentProfile(acrHindexModel.getAgentProfile());
				inquiryRequest.setPplusTermDate(acrHindexModel.getTerminationDte());
				inquiryRequest.setStartDate(acrHindexModel.getEffectiveDte());

				AgentCommission agentCommission = (AgentCommission) agreementInquiryMaintenanceService
						.inquireAgentCommission(param, inquiryRequest);
				ProducerAgreementFlexCompData producerAgreementFlexCompData = new ProducerAgreementFlexCompData();
				producerAgreementFlexCompData.setAgentProfile(agentCommission.getAgentProfile());
				producerAgreementFlexCompData.setHierarchyLevel(String.valueOf(agentCommission.getAgentCommissionAgentCommissionData().getHierarchyLevel()));
				producerAgreementFlexCompData.setContractTypeCode(
						agentCommission.getAgentCommissionAgentCommissionData().getContractTypeCode());
				producerAgreementFlexCompData
						.setEffectiveDate(agentCommission.getAgentCommissionAgentCommissionData().getEffectiveDate());

				// Setting Data for FlexComp Data
				List<AgreementFlexCompData> agreementFlexCompDataList = new ArrayList<>();
				List<ProductAnnuityGroup1> productAnnuityGroup1List = new ArrayList<>();
				List<ProductAnnuityGroup2> productAnnuityGroup2List = new ArrayList<>();
				List<ProductExecLifeGroup1> productExecLifeGroup1List = new ArrayList<>();
				List<ProductExecLifeGroup2> productExecLifeGroup2List = new ArrayList<>();
				List<ProductExecLifeGroup3> productExecLifeGroup3List = new ArrayList<>();
				List<ProductTermLifeGroup1> productTermLifeGroup1List = new ArrayList<>();
				List<AgentCommissionFlexCompData> flexCompDataList = agentCommission.getAgentCommissionFlexCompData();
				List<String> flexCompList = new ArrayList<String>();
				if (isValidContract(agentCommission,restParam,companyCode)) {
				for (AgentCommissionFlexCompData flexCompData : flexCompDataList) {
					if (!flexCompList.contains(flexCompData.getProductGrouping())) {

						flexCompList.add(flexCompData.getProductGrouping());
					}
				}
				if (flexCompList.size() > 0) {
					List<CommissionHierarchyIndexCommHierIndex> hierarchyLevelList = new ArrayList<CommissionHierarchyIndexCommHierIndex>();
					CommissionHierarchyIndex commissionHierarchyIndex = (CommissionHierarchyIndex) getBean(
							"commissionHierarchyIndex");
					commissionHierarchyIndex = (CommissionHierarchyIndex) agreementInquiryMaintenanceService
							.inquireHierarchyIndex(param, inquiryRequest);
					hierarchyLevelList = commissionHierarchyIndex.getCommissionHierarchyIndexCommHierIndex();

					List<FlexCompSchemaData> flexCompSchemaData = new ArrayList<FlexCompSchemaData>();
					List<ProductGroupingSchemaData> productGroupingSchemaData = new ArrayList<ProductGroupingSchemaData>();

					String[] hierarchyLevels = new String[hierarchyLevelList.size()];
					String[] hierarchyLevelsNames = new String[hierarchyLevelList.size()];

					for (int i = 0; i < hierarchyLevels.length; i++) {
						String hierarchyLevelString = (hierarchyLevelList.get(i)).getHierarchyLevel().toString();
						hierarchyLevels[i] = NumberHelper.zeroFill(hierarchyLevelString, 2);
					}
					for (int i = 0; i < hierarchyLevels.length; i++) {
						String hierarchyLevelNameString = (hierarchyLevelList.get(i)).getProducerName();
						hierarchyLevelsNames[i] = hierarchyLevelNameString;
					}

					for (int i = hierarchyLevels.length - 1; i >= 0; i--) {
						FlexCompSchemaData schemaData = (FlexCompSchemaData) getBean("flexCompSchemaData");
						schemaData.setLevel(hierarchyLevels[i]);
						schemaData.setProducerName(hierarchyLevelsNames[i]);
						flexCompSchemaData.add(schemaData);
					}
					Map<String, ProductGroupingSchemaData> flexCompMap = new HashMap<String, ProductGroupingSchemaData>();
					for (int i = 0; i < agentCommission.getAgentCommissionFlexCompData().size(); i++) {
						AgentCommissionFlexCompData flexCompData = agentCommission.getAgentCommissionFlexCompData()
								.get(i);
						ProductGroupingSchemaData prodGroupingSchemaData = null;
						if (flexCompMap.get(flexCompData.getProductGrouping()) != null) {
							prodGroupingSchemaData = flexCompMap.get(flexCompData.getProductGrouping());
						} else {
							prodGroupingSchemaData = (ProductGroupingSchemaData) getBean("productGroupingSchemaData");
							prodGroupingSchemaData.setProductGrouping(flexCompData.getProductGrouping());
							prodGroupingSchemaData.setSchemaGroup(TEMP_SCHEMA_GROUP);
							prodGroupingSchemaData.getSchemaGroupColumnsMap().put(TEMP_SCHEMA_GROUP,
									new ArrayList<SchemaColumnData>());
							prodGroupingSchemaData.setExistingProductGrouping(true);
							flexCompMap.put(flexCompData.getProductGrouping(), prodGroupingSchemaData);
							productGroupingSchemaData.add(prodGroupingSchemaData);
						}
						// Build the Schema Column.
						SchemaColumnData schemaColumn = (SchemaColumnData) getBean("schemaColumnData");
						schemaColumn.setSchemaType(flexCompData.getFlexCompSchemaType());
						schemaColumn.setSchemaId(flexCompData.getFlexCompSchemaId());
						schemaColumn.setColumnHeader(
								getSchemaTypeDisplayValue(flexCompData.getFlexCompSchemaType(), restParam));
						schemaColumn.setDataType(COLUMN_TYPE_DOUBLE);
						schemaColumn.setLength(9);
						schemaColumn.setPrecision(4);
						prodGroupingSchemaData.getSchemaGroupColumnsMap().get(TEMP_SCHEMA_GROUP).add(schemaColumn);
					}
					updateProductGroupingSchemaDataTableModel(productGroupingSchemaData);
					int i = 0;
					for (ProductGroupingSchemaData prodGroupingList : productGroupingSchemaData) {
						flexCompSchemaDataTableModel = new ArrayList<FlexCompSchemaData>();
						ProductGroupingSchemaData prodGroupingSchemaData = null;
						prodGroupingSchemaData = getProductGroupingSchemaDataSelectedObject(String.valueOf(i));
						getPopulateSchemaTable(flexCompSchemaData, prodGroupingSchemaData, restParam, companyCode,
								flexCompSchemaDataTableModel);
						i++;
						AgreementFlexCompData agreementFlexCompData = new AgreementFlexCompData();
						agreementFlexCompData.setProductGrouping(prodGroupingList.getProductGrouping());
						agreementFlexCompData.setSchemaGroup(prodGroupingList.getSchemaGroup());

						if (prodGroupingList.getProductGrouping().equals("01")) {
							if (prodGroupingList.getSchemaGroup().equals("1")) {
								for (FlexCompSchemaData flexCompData : flexCompSchemaDataTableModel) {
									ProductAnnuityGroup1 productAnnuityGroup1 = new ProductAnnuityGroup1();
									productAnnuityGroup1.setLevel(flexCompData.getLevel());
									productAnnuityGroup1.setProducerName(flexCompData.getProducerName());
									int count = 0;
									for (SchemaCellData schemaData : flexCompData.getCells()) {
										if (count == 0) {
											productAnnuityGroup1.setFYAnnuities(schemaData.getCellValue());
										} else if (count == 1) {
											productAnnuityGroup1.setRenewalAnnuities(schemaData.getCellValue());
										} else if (count == 2) {
											productAnnuityGroup1.setFYAnnuityTrails(schemaData.getCellValue());
										} else if (count == 3) {
											productAnnuityGroup1.setRenewalAnnuityTrails(schemaData.getCellValue());
										}
										count++;
									}
									productAnnuityGroup1List.add(productAnnuityGroup1);
									agreementFlexCompData.setProductAnnuityGroup1(productAnnuityGroup1List);
								}
							} else if (prodGroupingList.getSchemaGroup().equals("2")) {
								for (FlexCompSchemaData flexCompData : flexCompSchemaDataTableModel) {
									ProductAnnuityGroup2 productAnnuityGroup2 = new ProductAnnuityGroup2();
									productAnnuityGroup2.setLevel(flexCompData.getLevel());
									productAnnuityGroup2.setProducerName(flexCompData.getProducerName());
									int count = 0;
									for (SchemaCellData schemaData : flexCompData.getCells()) {
										if (count == 0) {
											productAnnuityGroup2.setFirstYear(schemaData.getCellValue());
										} else if (count == 1) {
											productAnnuityGroup2.setRenewal(schemaData.getCellValue());
										}
										count++;
									}
									productAnnuityGroup2List.add(productAnnuityGroup2);
									agreementFlexCompData.setProductAnnuityGroup2(productAnnuityGroup2List);
								}
							}
						}
						if (prodGroupingList.getProductGrouping().equals("02")) {
							if (prodGroupingList.getSchemaGroup().equals("1")) {
								for (FlexCompSchemaData flexCompData : flexCompSchemaDataTableModel) {
									ProductExecLifeGroup1 productExecLifeGroup1 = new ProductExecLifeGroup1();
									productExecLifeGroup1.setLevel(flexCompData.getLevel());
									productExecLifeGroup1.setProducerName(flexCompData.getProducerName());
									int count = 0;
									for (SchemaCellData schemaData : flexCompData.getCells()) {
										if (count == 0) {
											productExecLifeGroup1.setFirstYearTarget(schemaData.getCellValue());
										} else if (count == 1) {
											productExecLifeGroup1.setFirstYearExcess(schemaData.getCellValue());
										} else if (count == 2) {
											productExecLifeGroup1.setFYLifeTrails(schemaData.getCellValue());
										} else if (count == 3) {
											productExecLifeGroup1.setRenewalLifeTrails(schemaData.getCellValue());
										} else if (count == 4) {
											productExecLifeGroup1.setRenewal(schemaData.getCellValue());
										}
										count++;
									}
									productExecLifeGroup1List.add(productExecLifeGroup1);
									agreementFlexCompData.setProductExecLifeGroup1(productExecLifeGroup1List);
								}
							} else if (prodGroupingList.getSchemaGroup().equals("2")) {
								for (FlexCompSchemaData flexCompData : flexCompSchemaDataTableModel) {
									ProductExecLifeGroup2 productExecLifeGroup2 = new ProductExecLifeGroup2();
									productExecLifeGroup2.setLevel(flexCompData.getLevel());
									productExecLifeGroup2.setProducerName(flexCompData.getProducerName());
									int count = 0;
									for (SchemaCellData schemaData : flexCompData.getCells()) {
										if (count == 0) {
											productExecLifeGroup2.setFirstYearLife(schemaData.getCellValue());
										} else if (count == 1) {
											productExecLifeGroup2.setRenewalLife(schemaData.getCellValue());
										} else if (count == 2) {
											productExecLifeGroup2.setFYLifeTrails(schemaData.getCellValue());
										} else if (count == 3) {
											productExecLifeGroup2.setRenewalLifeTrails(schemaData.getCellValue());
										}
										count++;
									}
									productExecLifeGroup2List.add(productExecLifeGroup2);
									agreementFlexCompData.setProductExecLifeGroup2(productExecLifeGroup2List);
								}
							} else if (prodGroupingList.getSchemaGroup().equals("3")) {
								for (FlexCompSchemaData flexCompData : flexCompSchemaDataTableModel) {
									ProductExecLifeGroup3 productExecLifeGroup3 = new ProductExecLifeGroup3();
									productExecLifeGroup3.setLevel(flexCompData.getLevel());
									productExecLifeGroup3.setProducerName(flexCompData.getProducerName());
									int count = 0;
									for (SchemaCellData schemaData : flexCompData.getCells()) {
										if (count == 0) {
											productExecLifeGroup3.setFirstYear(schemaData.getCellValue());
										} else if (count == 1) {
											productExecLifeGroup3.setRenewal(schemaData.getCellValue());
										}
										count++;
									}
									productExecLifeGroup3List.add(productExecLifeGroup3);
									agreementFlexCompData.setProductExecLifeGroup3(productExecLifeGroup3List);
								}
							}
						}
						if (prodGroupingList.getProductGrouping().equals("03")) {
							if (prodGroupingList.getSchemaGroup().equals("1")) {
								for (FlexCompSchemaData flexCompData : flexCompSchemaDataTableModel) {
									ProductTermLifeGroup1 productTermLifeGroup1 = new ProductTermLifeGroup1();
									productTermLifeGroup1.setLevel(flexCompData.getLevel());
									productTermLifeGroup1.setProducerName(flexCompData.getProducerName());
									int count = 0;
									for (SchemaCellData schemaData : flexCompData.getCells()) {
										if (count == 0) {
											productTermLifeGroup1.setRenewal(schemaData.getCellValue());
										} else if (count == 1) {
											productTermLifeGroup1.setFirstYearTarget(schemaData.getCellValue());
										} else if (count == 2) {
											productTermLifeGroup1.setFYLifeTrails(schemaData.getCellValue());
										}
										count++;
									}
									productTermLifeGroup1List.add(productTermLifeGroup1);
									agreementFlexCompData.setProductTermLifeGroup1(productTermLifeGroup1List);
								}
							}
						}
						agreementFlexCompDataList.add(agreementFlexCompData);
					}
				}
				}
				producerAgreementFlexCompData.setAgreementFlexCompData(agreementFlexCompDataList);
				producerAgreementFlexCompDataList.add(producerAgreementFlexCompData);
			}
		}
		producerAgreementResource.setActiveAgreementFlexCompData(producerAgreementFlexCompDataList);
		return producerAgreementResource;

	}

	private void updateProductGroupingSchemaDataTableModel(List<ProductGroupingSchemaData> productGroupingSchemaData) {

		if (productGroupingSchemaData.size() > 0) {
			productGroupingSchemaDataTableModel.clear();
			for (int i = 0; i < productGroupingSchemaData.size(); i++)
				productGroupingSchemaDataTableModel.add((ProductGroupingSchemaData) productGroupingSchemaData.get(i));
		} else {
//			productGroupingSchemaDataTableModel = null;
			productGroupingSchemaDataTableModel.clear();
		}
	}

	public void getPopulateSchemaTable(List<FlexCompSchemaData> flexCompSchemaData,
			ProductGroupingSchemaData prodGroupingSchemaData, RestServiceParam restParam, String companyCode,
			List<FlexCompSchemaData> flexCompSchemaDataTableModel) {
		try {
			if (prodGroupingSchemaData.getSchemaGroup() != null
					&& prodGroupingSchemaData.getSchemaGroup().equals(TEMP_SCHEMA_GROUP)) {
				prodGroupingSchemaData.setSchemaGroup(getSchemaGroup(prodGroupingSchemaData, restParam, companyCode));
				ArrayList<SchemaColumnData> schemaColumnsData = prodGroupingSchemaData.getSchemaGroupColumnsMap()
						.get(TEMP_SCHEMA_GROUP);
				prodGroupingSchemaData.getSchemaGroupColumnsMap().put(prodGroupingSchemaData.getSchemaGroup(),
						schemaColumnsData);
				prodGroupingSchemaData.getSchemaGroupColumnsMap().remove(TEMP_SCHEMA_GROUP);
			}
			populateFlexCompSchemaTable(flexCompSchemaData,
					prodGroupingSchemaData.getSchemaGroupColumnsMap().get(prodGroupingSchemaData.getSchemaGroup()),
					restParam, flexCompSchemaDataTableModel);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String getSchemaGroup(ProductGroupingSchemaData prodGroupingSchemaData, RestServiceParam restParam,
			String companyCode) throws DataAccessException, BusinessException {
		TobwoModel tobwoModel = (TobwoModel) getBean("tobwoModel");
		tobwoModel.setProductGrouping(prodGroupingSchemaData.getProductGrouping());
		tobwoModel.setCompanyCode(companyCode);
		List<String> schemaTypes = new ArrayList<String>();
		Set<String> schemaTypeSet = new HashSet<String>();
		for (SchemaColumnData column : prodGroupingSchemaData.getSchemaGroupColumnsMap().get(TEMP_SCHEMA_GROUP)) {
			if (StringUtils.hasText(column.getSchemaType())) {
				schemaTypes.add(column.getSchemaType());
				schemaTypeSet.add(column.getSchemaType());
			}
		}
		tobwoModel.setSchemaTypes(schemaTypes);
		List<TobwoModel> schemaGroups = agreementInquiryMaintenanceService.getSchemaGroupsFromTOBWO(tobwoModel,
				restParam.getUserContext());
		if (schemaGroups != null && schemaGroups.size() > 0) {
			if (schemaGroups.size() == 1) {
				return String.valueOf(schemaGroups.get(0).getSchemaGroup());
			} else {
				for (int i = 0; i < schemaGroups.size(); i++) {
					boolean schemaTypeExist = true;
					tobwoModel.setSchemaGroup(schemaGroups.get(i).getSchemaGroup());
					List<TobwoModel> modelList = agreementInquiryMaintenanceService.inquireTOBWO(tobwoModel,
							restParam.getUserContext());
					if (modelList.size() == schemaTypes.size()) {
						for (TobwoModel model : modelList) {
							if (!schemaTypeSet.contains(model.getFlexCompSchemaType())) {
								schemaTypeExist = false;
								break;
							}
						}
						if (schemaTypeExist)
							return String.valueOf(schemaGroups.get(i).getSchemaGroup());
					}
				}
			}
		}
		return null;
	}

	private void populateFlexCompSchemaTable(List<FlexCompSchemaData> flexCompSchemaData,
			ArrayList<SchemaColumnData> schemaColumns, RestServiceParam restParam,
			List<FlexCompSchemaData> flexCompSchemaDataTableModel) throws BusinessException {
		boolean isSchemaDataValid = true;
		for (SchemaColumnData columnData : schemaColumns) {
			// If Schema Id exists but Schema Name does not exist, get the Schema Name from
			// the database.
			if ((columnData.getSchemaId() != null && columnData.getSchemaId() != 0)
					&& !StringUtils.hasText(columnData.getSchemaName())) {
				Flexible_compensation_schemaModel model = (Flexible_compensation_schemaModel) getBean(
						"flexible_compensation_schemaModel");
				ServiceParam param = restParam.getServiceParam();
				model.setSchemaId(columnData.getSchemaId().intValue());
				model = agreementInquiryMaintenanceService.getSchemaNameBySchemaId(model, param);

				if (StringUtils.hasText(model.getSchemaName()))
					columnData.setSchemaName(model.getSchemaName());
			}
			if (StringUtils.hasText(columnData.getSchemaName())) {
				if (columnData.getSchemaName().split("-").length > flexCompSchemaData.size()) {
					isSchemaDataValid = false;
					break;
				}
			}
		}
		if (!isSchemaDataValid) {
		} else {
			for (int i = 0; i < flexCompSchemaData.size(); i++) {
				FlexCompSchemaData schemaData = (FlexCompSchemaData) flexCompSchemaData.get(i);
				ArrayList<SchemaCellData> schemaCells = new ArrayList<SchemaCellData>();
				for (int columnCount = 0; columnCount < schemaColumns.size(); columnCount++) {
					SchemaCellData schemaCell = (SchemaCellData) getBean("schemaCellData");
					if (Integer.parseInt(schemaData.getLevel()) == 1) {
						schemaCell.setCellValue("100.0000");
						schemaCell.setDisabled(true);
					} else {
						schemaCell.setCellValue("0.0000");
						schemaCell.setDisabled(false);
						schemaCell.setOnBlurJSFunction(
								"cellValueChanged(this," + "'" + schemaColumns.get(columnCount).getColumnHeader() + "'"
										+ "," + schemaColumns.get(columnCount).getLength() + ","
										+ schemaColumns.get(columnCount).getPrecision() + ");");
					}
					if (StringUtils.hasText(schemaColumns.get(columnCount).getSchemaName())) {
						String schemaValues[] = schemaColumns.get(columnCount).getSchemaName().split("-");
						if (i >= flexCompSchemaData.size() - schemaValues.length)
							schemaCell.setCellValue(schemaValues[(schemaValues.length - 1)
									- (i - (flexCompSchemaData.size() - schemaValues.length))]);
					}
					schemaCells.add(schemaCell);
				}
				schemaData.setCells(schemaCells);
				flexCompSchemaDataTableModel.add(schemaData);
			}
		} // End else if
	}

	protected ProductGroupingSchemaData getProductGroupingSchemaDataSelectedObject(String rowIndex) {
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;

		return (ProductGroupingSchemaData) productGroupingSchemaDataTableModel.get(Integer.parseInt(rowIndex));
	}

	private String getSchemaTypeDisplayValue(String schemaTypeCoreValue, RestServiceParam restParam) {
		Map<String, String> schemaTypeMap = getAllowableValues("SCHEMA_TYPE", restParam);
		return schemaTypeMap.get(schemaTypeCoreValue);
	}

	protected Map<String, String> getAllowableValues(String string, RestServiceParam restParam) {
		Map<String, String> keys = AllowableValuesHelper.createKeys(restParam.getUserContext(), false);
		IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
		return rulesManager.getCoreAndDisplayValues(string, keys);
	}

	// Add Agreements
	@Override
	public boolean addProdAgreement(RestServiceParam restParam,
			ProducerAgreementAddInput producerAgreementAddInput, String companyCode,
			String producerId, String rateOverride) throws BusinessException, DataAccessException {
		AgentCommission agentCommission = (AgentCommission) getBean("agentCommission");
		boolean status = false;
		try {
			if (validateAddProdAgreement(restParam, producerAgreementAddInput, producerId,rateOverride)) {
				agentCommission = buildAddInputData(restParam, producerAgreementAddInput,
						producerId,rateOverride, companyCode);
				// restParam.getUserContext().setCompanyCode(producerAgreementInput.getCompanyCode().toUpperCase());
				ServiceParam param = restParam.getServiceParam();
				param.getUserContext().setCompanyCode(companyCode.toUpperCase());
				agreementInquiryMaintenanceService.add(param, agentCommission);
				status = true;
			} else {
				throw new RestServiceException(new ErrorDetails("Invalid Data", HttpStatus.BAD_REQUEST));
			}
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;

	}

	private boolean validateAddProdAgreement(RestServiceParam restParam,
			ProducerAgreementAddInput producerAgreementAddInput, String producerId,String rateOverride) {
		boolean isValidData = true;

		if (producerAgreementAddInput.getAgentProfile() == null
				|| producerAgreementAddInput.getAgentProfile().trim().length() == 0) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field AgentProfile", HttpStatus.BAD_REQUEST));
		} else if (producerAgreementAddInput.getAgentProfile().trim().length() > 0
				&& producerAgreementAddInput.getAgentProfile().trim().length() < 3) {
			if (producerAgreementAddInput.getAgentProfile().trim().length() == 1)
				producerAgreementAddInput
						.setAgentProfile("00" + producerAgreementAddInput.getAgentProfile().trim());
			else
				producerAgreementAddInput
						.setAgentProfile("0" + producerAgreementAddInput.getAgentProfile().trim());
		}
		if (producerAgreementAddInput.getHierarchyLevel() == null
				|| producerAgreementAddInput.getHierarchyLevel().trim().length() == 0) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Level", HttpStatus.BAD_REQUEST));
		}
		// Validation for Agent Hierarchy Level
		else if ((Integer.valueOf(producerAgreementAddInput.getHierarchyLevel()) < 1)
				|| (Integer.valueOf(producerAgreementAddInput.getHierarchyLevel()) > 98)) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Please enter a numeric value between 01 - 98 for Level", HttpStatus.BAD_REQUEST));

		}
		if (producerAgreementAddInput.getContractTypeCode() == null
				|| producerAgreementAddInput.getContractTypeCode().trim().length() == 0) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Contract", HttpStatus.BAD_REQUEST));
		}
//		else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
//				"ContractTypeCode", producerAgreementAddInput.getContractTypeCode())) {
//			isValidData = false;
//			throw new RestServiceException(new ErrorDetails("Invalid Contract Type", HttpStatus.BAD_REQUEST));
//		}
		if (producerAgreementAddInput.getEffectiveDate() == null
				|| producerAgreementAddInput.getEffectiveDate().trim().length() == 0) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field EffectiveDate", HttpStatus.BAD_REQUEST));
		}else if(!compareDate(producerAgreementAddInput.getEffectiveDate())) {
			throw new RestServiceException(
					new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
		}		
		if (!(producerAgreementAddInput.getSuperiorProducerInd().equalsIgnoreCase("Y")
				|| producerAgreementAddInput.getSuperiorProducerInd().equalsIgnoreCase("N")
				|| producerAgreementAddInput.getSuperiorProducerInd().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid Superior Producer", HttpStatus.BAD_REQUEST));

		}
		if (producerAgreementAddInput.getSuperiorProducerInd().equalsIgnoreCase("Y")) {
			if (producerAgreementAddInput.getSuperiorAgentId().trim().length() != 0
					|| producerAgreementAddInput.getSuperiorAgentProfile().trim().length() != 0) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Please Make NoSuperiorProducer Field to 'N'", HttpStatus.BAD_REQUEST));
			}
		} else if (producerAgreementAddInput.getSuperiorProducerInd().equalsIgnoreCase("N")) {
			// Validation for Agent superior ID
			if (producerAgreementAddInput.getSuperiorAgentId() == null
					|| producerAgreementAddInput.getSuperiorAgentId().trim().length() == 0) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Superior Agent ID", HttpStatus.BAD_REQUEST));
			}

			// Validation to Prepend 0's for Superior Agent Profile Length less than 3
			if (producerAgreementAddInput.getSuperiorAgentProfile().trim().length() > 0
					&& producerAgreementAddInput.getSuperiorAgentProfile().trim().length() < 3) {
				if (producerAgreementAddInput.getSuperiorAgentProfile().trim().length() == 1)
					producerAgreementAddInput.setSuperiorAgentProfile(
							"00" + producerAgreementAddInput.getSuperiorAgentProfile());
				else
					producerAgreementAddInput.setSuperiorAgentProfile(
							"0" + producerAgreementAddInput.getSuperiorAgentProfile());
			}

		}
		if (!(producerAgreementAddInput.getAgreementPayInfo().getPayAtProfileLvl().equalsIgnoreCase("Y")
				|| producerAgreementAddInput.getAgreementPayInfo().getPayAtProfileLvl().equalsIgnoreCase("N")
				|| producerAgreementAddInput.getAgreementPayInfo().getPayAtProfileLvl().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid PayAtProfileLevel", HttpStatus.BAD_REQUEST));

		}
		if (producerAgreementAddInput.getAgreementPayInfo().getPayAtProfileLvl().equalsIgnoreCase("N")
				|| producerAgreementAddInput.getAgreementPayInfo().getPayAtProfileLvl().trim().equals("")) {
			if (producerAgreementAddInput.getAgreementPayInfo().getPaymentMethod().trim().length() != 0) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Please Make PayAtProfileLevel Field to 'Y'", HttpStatus.BAD_REQUEST));
			}
		} else if (producerAgreementAddInput.getAgreementPayInfo().getPayAtProfileLvl()
				.equalsIgnoreCase("Y")) {
			if (producerAgreementAddInput.getAgreementPayInfo().getPaymentMethod().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing Value in the field PaymentMethod", HttpStatus.BAD_REQUEST));
			} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommission.class, "PaymentMethod",
					producerAgreementAddInput.getAgreementPayInfo().getPaymentMethod())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid PaymentMethod", HttpStatus.BAD_REQUEST));
			}
		}
		if (!(producerAgreementAddInput.getNetCommissionInd().equalsIgnoreCase("Y")
				|| producerAgreementAddInput.getNetCommissionInd().equalsIgnoreCase("N")
				|| producerAgreementAddInput.getNetCommissionInd().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid NetCommisionInd", HttpStatus.BAD_REQUEST));

		}
		if (producerAgreementAddInput.getNetCommissionInd().equalsIgnoreCase("N") || producerAgreementAddInput.getNetCommissionInd().trim().equals("")) {
			if (producerAgreementAddInput.getNetCommEligDate().trim().length() !=0) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Please Make NetCommission Field to 'Y'", HttpStatus.BAD_REQUEST));
			}
		} else if (producerAgreementAddInput.getNetCommissionInd().equalsIgnoreCase("Y")) {
			if (producerAgreementAddInput.getNetCommEligDate().trim().length() == 0) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing Value in the field NetCommissionEligDate", HttpStatus.BAD_REQUEST));
			}else if(!compareDate(producerAgreementAddInput.getNetCommEligDate())) {
				throw new RestServiceException(
						new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
			}
			else if((producerAgreementAddInput.getNetCommEligDate().trim().length()) != 0
					&& producerAgreementAddInput.getEffectiveDate().trim().length() != 0) {
				try {
					if ((RestDateHelper.toDate(producerAgreementAddInput.getNetCommEligDate()))
							.before(RestDateHelper.toDate(producerAgreementAddInput.getEffectiveDate()))) {
						throw new RestServiceException(
								new ErrorDetails("The Net Commission Eligibility Date must be equal to or greater than the Agreement Effective Date"
										,HttpStatus.BAD_REQUEST));
					}
				} catch (ParseException e) {
					e.printStackTrace();
				}
		}
		}		
		if (producerAgreementAddInput.getSuperiorProducerInd().equalsIgnoreCase("Y")) {
		if (producerAgreementAddInput.getReversionCode().equalsIgnoreCase("N")
				|| producerAgreementAddInput.getReversionCode()
						.equalsIgnoreCase("L")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("You cannot use this reversion selection if there is no superior producer", HttpStatus.BAD_REQUEST));
		}
		}
		if (!producerAgreementAddInput.getReversionCode().trim().equals("")
				|| producerAgreementAddInput.getReversionCode().trim().length() != 0) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
					"ReversionCode", producerAgreementAddInput.getReversionCode())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid ReversionCode", HttpStatus.BAD_REQUEST));
			}
			if((producerAgreementAddInput.getRevertAgentId().trim().length() != 0 || producerAgreementAddInput.getRevertAgentPro().trim().length() != 0)
					&& producerAgreementAddInput.getRevertLevel().trim().length() != 0){
					isValidData = false;
					throw new RestServiceException(new ErrorDetails(
							"You cannot provide both RevertAgent and RevertLevel", HttpStatus.BAD_REQUEST));
			}
			if (producerAgreementAddInput.getRevertLevel().trim().length() != 0 || !producerAgreementAddInput.getRevertLevel().trim().equals("")) {
				if (!(producerAgreementAddInput.getReversionCode().trim().equalsIgnoreCase("L"))) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Select ReversionCode as Use Revert Level ", HttpStatus.BAD_REQUEST));
				}
				else if (producerAgreementAddInput.getReversionCode().equalsIgnoreCase("L")) {
					if (producerAgreementAddInput.getRevertLevel().length() <= 0
							|| producerAgreementAddInput.getRevertLevel().length() > 98) {
						isValidData = false;
						throw new RestServiceException(
								new ErrorDetails("Please enter a valid level number (02-98)", HttpStatus.BAD_REQUEST));

					}
				}				
			} else if (producerAgreementAddInput.getReversionCode().trim().equalsIgnoreCase("L")) {
				if (producerAgreementAddInput.getRevertLevel().trim().length() == 0 || producerAgreementAddInput.getRevertLevel().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Please Enter value for RevertLevel ", HttpStatus.BAD_REQUEST));
				}
			}
			if (producerAgreementAddInput.getRevertAgentId().trim().length() != 0
					|| producerAgreementAddInput.getRevertAgentPro().trim().length() != 0) {
				if (!(producerAgreementAddInput.getReversionCode().trim().equalsIgnoreCase("O"))) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Select ReversionCode as Other Producer ", HttpStatus.BAD_REQUEST));
				}
			} else if (producerAgreementAddInput.getReversionCode().trim().equalsIgnoreCase("O")) {
				if (producerAgreementAddInput.getRevertAgentId().trim().equals("")
						|| producerAgreementAddInput.getRevertAgentPro().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(new ErrorDetails(
							"Please Enter value for RevertAgentID or RevertAgentProfile", HttpStatus.BAD_REQUEST));
				}
			}
		}else {
			if (producerAgreementAddInput.getRevertAgentId().trim().length() != 0
					|| producerAgreementAddInput.getRevertAgentPro().trim().length() != 0 || producerAgreementAddInput.getRevertLevel().trim().length() != 0 ) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails(
						"Please Enter value for ReversionCode or Remove RevertAgent, RevertLevel", HttpStatus.BAD_REQUEST));
			}
		}
		if (!producerAgreementAddInput.getAgentTerminStat().trim().equals("")
				|| producerAgreementAddInput.getAgentTerminStat().trim().length() != 0) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
					"AgentTermStatus", producerAgreementAddInput.getAgentTerminStat())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Agent Termination Status", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerAgreementAddInput.getAdvancePlanCode().trim().equals("")
				|| producerAgreementAddInput.getAdvancePlanCode().trim().length() != 0) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
					"AdvancePlanCode", producerAgreementAddInput.getAdvancePlanCode())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Advance Rule Value", HttpStatus.BAD_REQUEST));
			}
		}
		if (!producerAgreementAddInput.getAgreementMiscellaneousInfo().getWaccIndicator().trim().equals("")
				|| producerAgreementAddInput.getAgreementMiscellaneousInfo().getWaccIndicator().trim()
						.length() != 0) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
					"WaccIndicator",
					producerAgreementAddInput.getAgreementMiscellaneousInfo().getWaccIndicator())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Generate downstream extract", HttpStatus.BAD_REQUEST));
			}
		}
		if (!producerAgreementAddInput.getAgreementMiscellaneousInfo().getPositionType().trim().equals("")
				|| producerAgreementAddInput.getAgreementMiscellaneousInfo().getPositionType().trim()
						.length() != 0) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
					"PositionTypeInd",
					producerAgreementAddInput.getAgreementMiscellaneousInfo().getPositionType())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid PositionType", HttpStatus.BAD_REQUEST));
			}
		}
		if (!producerAgreementAddInput.getAgreementMiscellaneousInfo().getRoleType().trim().equals("")
				|| producerAgreementAddInput.getAgreementMiscellaneousInfo().getRoleType().trim()
						.length() != 0) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
					"RoleType", producerAgreementAddInput.getAgreementMiscellaneousInfo().getRoleType())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid RoleType", HttpStatus.BAD_REQUEST));
			}
		}
		if (!producerAgreementAddInput.getAgreementMiscellaneousInfo().getRegionNumber().trim().equals("")
				|| producerAgreementAddInput.getAgreementMiscellaneousInfo().getRegionNumber().trim()
						.length() != 0) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
					"RegionNumber",
					producerAgreementAddInput.getAgreementMiscellaneousInfo().getRegionNumber())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid RegionNumber", HttpStatus.BAD_REQUEST));
			}
		}
		if(!producerAgreementAddInput.getServiceDate().trim().equals("")|| producerAgreementAddInput.getServiceDate().trim().length() != 0)
			if(!compareDate(producerAgreementAddInput.getServiceDate())) {
						throw new RestServiceException(
								new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
					}

		try {
			if(producerAgreementAddInput.getAgreementMiscellaneousInfo().getDartTerminDate().trim().length() != 0) {
				if (!compareDate(producerAgreementAddInput.getAgreementMiscellaneousInfo().getDartTerminDate())) {
					throw new RestServiceException(
							new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
				}
			}
			if(producerAgreementAddInput.getAgreementMiscellaneousInfo().getDartEffectiveDate().trim().length() != 0) {
				if (!compareDate(producerAgreementAddInput.getAgreementMiscellaneousInfo().getDartEffectiveDate())) {
					throw new RestServiceException(
							new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
				}
			}
			// Checking Access Effective Date must be lesser than Access Termination Date
			if (producerAgreementAddInput.getAgreementMiscellaneousInfo().getDartEffectiveDate().trim().length() == 0) {
				if (producerAgreementAddInput.getAgreementMiscellaneousInfo().getDartTerminDate().trim().length() !=0 ) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Access Termination Date cannot be entered without Access Effective Date",
									HttpStatus.BAD_REQUEST));

				}
			} else {
				if (producerAgreementAddInput.getAgreementMiscellaneousInfo().getDartTerminDate().trim().length() !=0 && producerAgreementAddInput.getAgreementMiscellaneousInfo().getDartEffectiveDate().trim().length() !=0) {
					if ((RestDateHelper.toDate(producerAgreementAddInput.getAgreementMiscellaneousInfo().getDartTerminDate())).before(RestDateHelper.toDate(producerAgreementAddInput.getAgreementMiscellaneousInfo().getDartEffectiveDate()))) {
						isValidData = false;
						throw new RestServiceException(
								new ErrorDetails("Access Termination Date cannot be less than Access Effective Date",
										HttpStatus.BAD_REQUEST));
					}
				}

			}			
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		if (!(producerAgreementAddInput.getExpenseAllowInd().equalsIgnoreCase("N")
				|| producerAgreementAddInput.getExpenseAllowInd().equalsIgnoreCase("Y")|| producerAgreementAddInput.getExpenseAllowInd().trim().equals(""))) {
			throw new RestServiceException(
					new ErrorDetails("Please Make ExpenseAllowInd Field to 'Y' or 'N'", HttpStatus.BAD_REQUEST));
		}
		if (!(producerAgreementAddInput.getBypassAuthValidation().equalsIgnoreCase("N")
				|| producerAgreementAddInput.getBypassAuthValidation().equalsIgnoreCase("Y") || producerAgreementAddInput.getBypassAuthValidation().trim().equals(""))){
					throw new RestServiceException(
							new ErrorDetails("Please Make BypassAuthValidation Field to 'Y' or 'N'", HttpStatus.BAD_REQUEST));
				}
		if (!(producerAgreementAddInput.getSkipCommissionCalc().equalsIgnoreCase("N")
				|| producerAgreementAddInput.getSkipCommissionCalc().equalsIgnoreCase("Y")|| producerAgreementAddInput.getSkipCommissionCalc().trim().equals(""))) {
			throw new RestServiceException(
					new ErrorDetails("Please Make SkipCommissionCalc Field to 'Y' or 'N'", HttpStatus.BAD_REQUEST));
		}
		if (!(producerAgreementAddInput.getServiceFeeInd().trim().equalsIgnoreCase("Y") || producerAgreementAddInput.getServiceFeeInd().trim().equalsIgnoreCase("N")|| producerAgreementAddInput.getServiceFeeInd().trim().equals(""))) {
			throw new RestServiceException(
					new ErrorDetails("Please Make ServiceFeeInd Field to 'Y' or 'N'", HttpStatus.BAD_REQUEST));
		}
		if (!(producerAgreementAddInput.getAgreementMiscellaneousInfo().getFicaInd().equalsIgnoreCase("Y")
				|| producerAgreementAddInput.getAgreementMiscellaneousInfo().getFicaInd()
						.equalsIgnoreCase("N")
				|| producerAgreementAddInput.getAgreementMiscellaneousInfo().getFicaInd().trim()
						.equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid FicaInd", HttpStatus.BAD_REQUEST));

		}
		if (!(producerAgreementAddInput.getAgreementMiscellaneousInfo().getHouseAccount()
				.equalsIgnoreCase("Y")
				|| producerAgreementAddInput.getAgreementMiscellaneousInfo().getHouseAccount()
						.equalsIgnoreCase("N")
				|| producerAgreementAddInput.getAgreementMiscellaneousInfo().getHouseAccount().trim()
						.equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid HouseAccount", HttpStatus.BAD_REQUEST));

		}
		// Validation for Rate Override Info
		if (rateOverride.equalsIgnoreCase("Y")) {
			for (AgreementRateOverrideInfo agreementRateOverrideInfo : producerAgreementAddInput
					.getAgreementRateOverrideInfo()) {
				if (agreementRateOverrideInfo.getProductCode() == null
						|| agreementRateOverrideInfo.getProductCode().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Please enter a Product Code", HttpStatus.BAD_REQUEST));

				} else if (!agreementRateOverrideInfo.getProductCode().trim().equals("")
						|| agreementRateOverrideInfo.getProductCode().trim().length() != 0) {
					if (!validateFieldValueFromAVM(restParam.getUserContext(),
							AgentCommissionPlanTableOverrideData.class, "ProductCode",
							agreementRateOverrideInfo.getProductCode())) {
						isValidData = false;
						throw new RestServiceException(new ErrorDetails("Invalid ProductCode", HttpStatus.BAD_REQUEST));
					}
				}

				if (agreementRateOverrideInfo.getCoveragePlanCode() == null
						|| agreementRateOverrideInfo.getCoveragePlanCode().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Please enter a coverage Plan Code", HttpStatus.BAD_REQUEST));
				} else if (agreementRateOverrideInfo.getCoveragePlanCode() != null
						&& !agreementRateOverrideInfo.getCoveragePlanCode().trim().equals("")
						&& (agreementRateOverrideInfo.getCoveragePlanCode().length() > 6)) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Coverage Plan Code must be within 6 characters", HttpStatus.BAD_REQUEST));
				}

				if ((agreementRateOverrideInfo.getCommissionRateOverride() == null
						|| agreementRateOverrideInfo.getCommissionRateOverride().equals(0.0))
						&& (agreementRateOverrideInfo.getTableEntryOverride() == null
								|| agreementRateOverrideInfo.getTableEntryOverride().trim().equals(""))) {
					isValidData = false;
					throw new RestServiceException(new ErrorDetails(
							"Please enter either a Commission Rate or a Table Rate entry", HttpStatus.BAD_REQUEST));
				} else if (agreementRateOverrideInfo.getCommissionRateOverride() != null
						&& !agreementRateOverrideInfo.getCommissionRateOverride().equals(0.0)
						&& agreementRateOverrideInfo.getTableEntryOverride() != null
						&& !agreementRateOverrideInfo.getTableEntryOverride().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("You cannot enter both the Commission Rate and the Table Rate Entry",
									HttpStatus.BAD_REQUEST));
				}

				if (agreementRateOverrideInfo.getCommissionRateOverride() != null
						&& (agreementRateOverrideInfo.getCommissionRateOverride() < 0.00
								|| agreementRateOverrideInfo.getCommissionRateOverride() > 200.00)) {
					isValidData = false;
					throw new RestServiceException(new ErrorDetails(
							"The Commission rate must be between 0.00 and 200.00", HttpStatus.BAD_REQUEST));
				}

				if (agreementRateOverrideInfo.getTableEntryOverride() != null
						&& !agreementRateOverrideInfo.getTableEntryOverride().trim().equals("")
						&& (agreementRateOverrideInfo.getTableEntryOverride().length() < 3
								|| agreementRateOverrideInfo.getTableEntryOverride().length() > 3)) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Table Rate entry must be of 3 characters", HttpStatus.BAD_REQUEST));
				}
			}
			List<String> coverageProductDuplicates = new ArrayList<String>();
//		if(producerAgreementAddInput.getAgreementRateOverrideInfo().stream().filter(i -> Collections.frequency(producerAgreementAddInput.getAgreementRateOverrideInfo(), i.getCoveragePlanCode())>1).collect(Collectors.toSet()).size()>0)
			for (AgreementRateOverrideInfo agreementRateOverrideInfo : producerAgreementAddInput
					.getAgreementRateOverrideInfo()) {
				if (coverageProductDuplicates.contains(agreementRateOverrideInfo.getCoveragePlanCode() + "-"
						+ agreementRateOverrideInfo.getProductCode())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("This Coverage Plan Code / Product Code combination already exists",
									HttpStatus.BAD_REQUEST));
				} else {
					coverageProductDuplicates.add(agreementRateOverrideInfo.getCoveragePlanCode() + "-"
							+ agreementRateOverrideInfo.getProductCode());
				}
			}
		} else if (!rateOverride.equalsIgnoreCase("N")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Please Make rateOverride Field to 'Y' or 'N'", HttpStatus.BAD_REQUEST));
		}
		return isValidData;
	}

	private AgentCommission buildAddInputData(RestServiceParam param,
			ProducerAgreementAddInput producerAgreementAddInput, String producerId,
			String rateOverride, String companyCode) throws BusinessException, BusinessObjectException {
		AgentCommission agentCommission = (AgentCommission) getBean("agentCommission");
		AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
		acrHindexMod.init(param.getUserContext());
		acrHindexMod.setAgentId(producerId);
		acrHindexMod.setCompanyCode(companyCode);
		acrHindexMod.setRecordType("CX");
		List<AcrHindexModel> acrHindexModelList = agreementInquiryMaintenanceService.inquireACRHINDEX(acrHindexMod,
				param.getUserContext());
		if (producerAgreementAddInput.getAgentProfile() != null
				|| !producerAgreementAddInput.getAgentProfile().trim().equalsIgnoreCase("")) {
			if (!acrHindexModelList.isEmpty()) {
				for (Iterator<AcrHindexModel> iterator = acrHindexModelList.iterator(); iterator.hasNext();) {
					AcrHindexModel acrHindex = (AcrHindexModel) iterator.next();
					if (producerAgreementAddInput.getAgentProfile()
							.equalsIgnoreCase(acrHindex.getAgentProfile())) {
						throw new RestServiceException(
								new ErrorDetails("Duplicate Agent Profile", HttpStatus.BAD_REQUEST));

					}
				}
			}
		}
		ServiceParam restParam = param.getServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(restParam.getUserContext());
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(producerId);
		contractInq = (ContractInq) agreementInquiryMaintenanceService.inquireContracts(restParam, inquiryRequest);
		List<String> contractList = new ArrayList<String>();
		for (ContractInqPplusContract contract : contractInq.getContractInqPplusContract()) {
			String contractTypeCode = contract.getContractType();
			if (contractTypeCode.equalsIgnoreCase(producerAgreementAddInput.getContractTypeCode())) {
				contractList.add(contractTypeCode);
			}
		}
		if (!contractList.contains(producerAgreementAddInput.getContractTypeCode())) {
			throw new RestServiceException(new ErrorDetails("Invalid Contract Type", HttpStatus.BAD_REQUEST));
		}	
		agentCommission.setLastChangeDate(new Date(System.currentTimeMillis()));
		agentCommission.getAgentCommissionAgentCommissionData().setLastChangeDate(new Date(System.currentTimeMillis()));
		agentCommission.getAgentCommissionAgentCommissionData().setReferralFeeInd("N");
		agentCommission.getAgentCommissionAgentCommissionData().setSkipCalculationsInd("N");
		agentCommission.getAgentCommissionAgentCommissionData().setExpenseAllowanceInd("N");
		agentCommission.getAgentCommissionAgentCommissionData().setNetCommissionInd("N");
		agentCommission.getAgentCommissionAgentCommissionData().setServiceFeeInd("N");
		agentCommission.getAgentCommissionAgentCommissionData().setFicaInd("N");
		agentCommission.getAgentCommissionAgentCommissionData().setHouseAccount("N");

		if (producerAgreementAddInput.getBypassAuthValidation().equalsIgnoreCase("N")
				|| producerAgreementAddInput.getBypassAuthValidation().equalsIgnoreCase("Y"))
			agentCommission.getAgentCommissionAgentCommissionData()
					.setReferralFeeInd(producerAgreementAddInput.getBypassAuthValidation());
		if (producerAgreementAddInput.getSkipCommissionCalc().equalsIgnoreCase("N")
				|| producerAgreementAddInput.getSkipCommissionCalc().equalsIgnoreCase("Y"))
			agentCommission.getAgentCommissionAgentCommissionData()
					.setSkipCalculationsInd(producerAgreementAddInput.getSkipCommissionCalc());
		if (producerAgreementAddInput.getExpenseAllowInd().equalsIgnoreCase("N")
				|| producerAgreementAddInput.getExpenseAllowInd().equalsIgnoreCase("Y"))
			agentCommission.getAgentCommissionAgentCommissionData()
					.setExpenseAllowanceInd(producerAgreementAddInput.getExpenseAllowInd());
		if (producerAgreementAddInput.getServiceFeeInd().trim().equalsIgnoreCase("Y")
				|| producerAgreementAddInput.getServiceFeeInd().trim().equalsIgnoreCase("N")) {
			agentCommission.getAgentCommissionAgentCommissionData()
					.setServiceFeeInd(producerAgreementAddInput.getServiceFeeInd().toUpperCase());
		}
		if (producerAgreementAddInput.getNetCommissionInd().equalsIgnoreCase("N")
				|| producerAgreementAddInput.getNetCommissionInd().equalsIgnoreCase("Y")) {
			agentCommission.getAgentCommissionAgentCommissionData()
					.setNetCommissionInd(producerAgreementAddInput.getNetCommissionInd());
		}
		agentCommission.getAgentCommissionAgentCommissionData().setTemplateInd("N");
		agentCommission.setAgentId(DAOUtils.getJustifiedString(producerId, 10));
		agentCommission.setAgentProfile(producerAgreementAddInput.getAgentProfile());
		agentCommission.setCompanyCode(companyCode.toUpperCase());
		try {
			agentCommission.getAgentCommissionAgentCommissionData()
			.setHierarchyLevel(Long.parseLong(producerAgreementAddInput.getHierarchyLevel()));
			}catch (NumberFormatException e) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid number for HierarchyLevel", HttpStatus.BAD_REQUEST));
			}
		agentCommission.getAgentCommissionAgentCommissionData()
				.setContractTypeCode(producerAgreementAddInput.getContractTypeCode());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setDistTableId(producerAgreementAddInput.getDistTableId());
		try {
			agentCommission.getAgentCommissionAgentCommissionData()
					.setEffectiveDate(RestDateHelper.toDate(producerAgreementAddInput.getEffectiveDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		agentCommission.getAgentCommissionAgentCommissionData()
				.setAdvancePlanCode(producerAgreementAddInput.getAdvancePlanCode());
		if (producerAgreementAddInput.getSuperiorAgentId().trim().length() != 0)
			agentCommission.setSuperiorAgentId(
					DAOUtils.getJustifiedString(producerAgreementAddInput.getSuperiorAgentId(), 10));
		else
			agentCommission.setSuperiorAgentId(DAOUtils.getJustifiedString("**********", 10));
		if (producerAgreementAddInput.getSuperiorAgentProfile().trim().length() != 0)
			agentCommission.setSuperiorAgentProfile(producerAgreementAddInput.getSuperiorAgentProfile());
		else
			agentCommission.setSuperiorAgentProfile("***");		
		try {
			if(producerAgreementAddInput.getServiceDate() == null || producerAgreementAddInput.getServiceDate().trim().length() ==0) {
				agentCommission.getAgentCommissionAgentCommissionData().setServiceDate(
						RestDateHelper.toDate(producerAgreementAddInput.getEffectiveDate()));
				}else {
					agentCommission.getAgentCommissionAgentCommissionData()
					.setServiceDate(RestDateHelper.toDate(producerAgreementAddInput.getServiceDate()));
				}			
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		agentCommission.getAgentCommissionAgentCommissionData()
				.setAgentTermStatus(producerAgreementAddInput.getAgentTerminStat());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setReversionCode(producerAgreementAddInput.getReversionCode());
		if (!producerAgreementAddInput.getReversionCode().trim().equals("")
				|| producerAgreementAddInput.getReversionCode().trim().length() != 0) {
			agentCommission.getAgentCommissionAgentCommissionData().setRevertAgentId(
					DAOUtils.getJustifiedString(producerAgreementAddInput.getRevertAgentId(), 10));
			agentCommission.getAgentCommissionAgentCommissionData()
					.setRevertAgentPro(producerAgreementAddInput.getRevertAgentPro());
			if(!producerAgreementAddInput.getRevertLevel().trim().equals("")
				|| producerAgreementAddInput.getRevertLevel().trim().length() != 0) {
			try {
			agentCommission.getAgentCommissionAgentCommissionData()
					.setRevertLevel(Long.parseLong(producerAgreementAddInput.getRevertLevel())); 
			}catch (NumberFormatException e) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid number for RevertLevel", HttpStatus.BAD_REQUEST));
			}}
		}		
		try {
			if(producerAgreementAddInput.getNetCommEligDate() == null || producerAgreementAddInput.getNetCommEligDate().trim().length() ==0) {
			agentCommission.getAgentCommissionAgentCommissionData().setNetCommEligibilityDate(
					RestDateHelper.toDate(producerAgreementAddInput.getEffectiveDate()));
			}else {
				agentCommission.getAgentCommissionAgentCommissionData().setNetCommEligibilityDate(
						RestDateHelper.toDate(producerAgreementAddInput.getNetCommEligDate()));
			}
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		agentCommission.getAgentCommissionAgentCommissionData()
				.setUserArea2(producerAgreementAddInput.getComments());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setAddressPointerInd(producerAgreementAddInput.getAgreementAddressPointer());

		if (producerAgreementAddInput.getAgreementPayInfo().getPayAtProfileLvl().equalsIgnoreCase("N")
				|| producerAgreementAddInput.getAgreementPayInfo().getPayAtProfileLvl().equalsIgnoreCase("Y"))
			agentCommission
					.setPayAtAcrLevel(producerAgreementAddInput.getAgreementPayInfo().getPayAtProfileLvl());
		if (producerAgreementAddInput.getAgreementPayInfo().getPayAtProfileLvl().length() != 0)
			agentCommission
					.setPaymentMethod(producerAgreementAddInput.getAgreementPayInfo().getPaymentMethod());

		agentCommission.getAgentCommissionAgentCommissionData().setBrokerDealerNum(
				producerAgreementAddInput.getAgreementMiscellaneousInfo().getBrokerDealerNum());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setOtherBdCode(producerAgreementAddInput.getAgreementMiscellaneousInfo().getOtherBdCode());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setBdBranchNum(producerAgreementAddInput.getAgreementMiscellaneousInfo().getBdBranchNum());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setOsjInd(producerAgreementAddInput.getAgreementMiscellaneousInfo().getOsjInd());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setTranslNumber(producerAgreementAddInput.getAgreementMiscellaneousInfo().getTranslNumber());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setRegionNumber(producerAgreementAddInput.getAgreementMiscellaneousInfo().getRegionNumber());
		agentCommission.getAgentCommissionAgentCommissionData().setWaccIndicator(
				producerAgreementAddInput.getAgreementMiscellaneousInfo().getWaccIndicator());
		if (producerAgreementAddInput.getAgreementMiscellaneousInfo().getHouseAccount().trim().equalsIgnoreCase("N")
				|| producerAgreementAddInput.getAgreementMiscellaneousInfo().getHouseAccount().trim()
						.equalsIgnoreCase("Y"))
			agentCommission.getAgentCommissionAgentCommissionData()
					.setHouseAccount(producerAgreementAddInput.getAgreementMiscellaneousInfo().getHouseAccount());
		if (producerAgreementAddInput.getAgreementMiscellaneousInfo().getFicaInd().trim().equalsIgnoreCase("N")
				|| producerAgreementAddInput.getAgreementMiscellaneousInfo().getFicaInd().trim().equalsIgnoreCase("Y"))
			agentCommission.getAgentCommissionAgentCommissionData()
					.setFicaInd(producerAgreementAddInput.getAgreementMiscellaneousInfo().getFicaInd());
		agentCommission.getAgentCommissionAgentCommissionData().setPositionTypeInd(
				producerAgreementAddInput.getAgreementMiscellaneousInfo().getPositionType());
		try {
			if (producerAgreementAddInput.getAgreementMiscellaneousInfo().getDartEffectiveDate().trim().length() != 0)
				agentCommission.getAgentCommissionAgentCommissionData().setDartEffectiveDate(RestDateHelper
						.toDate(producerAgreementAddInput.getAgreementMiscellaneousInfo().getDartEffectiveDate()));
			if (producerAgreementAddInput.getAgreementMiscellaneousInfo().getDartTerminDate().trim().length() != 0)
				agentCommission.getAgentCommissionAgentCommissionData().setDartTerminDate(RestDateHelper
						.toDate(producerAgreementAddInput.getAgreementMiscellaneousInfo().getDartTerminDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		agentCommission.getAgentCommissionAgentCommissionData()
				.setRoleType(producerAgreementAddInput.getAgreementMiscellaneousInfo().getRoleType());
		// setting Data for Rate Override Information
		if (rateOverride.equalsIgnoreCase("Y")) {
			List<AgentCommissionPlanTableOverrideData> rateOverRideList = agentCommission
					.getAgentCommissionPlanTableOverrideData();
			for (AgreementRateOverrideInfo agreementRateOverrideInfo : producerAgreementAddInput
					.getAgreementRateOverrideInfo()) {
				agentCommissionPlanTableOverrideDataLocal = (AgentCommissionPlanTableOverrideData) getBean(
						"agentCommissionPlanTableOverrideData");
				agentCommissionPlanTableOverrideDataLocal.init(param.getUserContext());
				agentCommissionPlanTableOverrideDataLocal
						.setCoveragePlanCode(agreementRateOverrideInfo.getCoveragePlanCode());
				agentCommissionPlanTableOverrideDataLocal.setProductCode(agreementRateOverrideInfo.getProductCode());
				if (agreementRateOverrideInfo.getCommissionRateOverride() != null) {
					agentCommissionPlanTableOverrideDataLocal.setOverrideIndicator("R");
				}
				if (agreementRateOverrideInfo.getTableEntryOverride() != null
						&& !agreementRateOverrideInfo.getTableEntryOverride().trim().equals("")) {
					agentCommissionPlanTableOverrideDataLocal.setOverrideIndicator("T");
				}
				agentCommissionPlanTableOverrideDataLocal
						.setCommissionRateOverride(agreementRateOverrideInfo.getCommissionRateOverride());
				agentCommissionPlanTableOverrideDataLocal
						.setTableEntryOverride(agreementRateOverrideInfo.getTableEntryOverride());
				rateOverRideList.add(agentCommissionPlanTableOverrideDataLocal);
			}
		}
		return agentCommission;
	}
	
	public boolean compareDate(String date) {
		// define the expected date format 
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd"); 
        // set lenient to false to apply strict date parsing 
        dateFormat.setLenient(false); 
        try { 
            // parse the user input into a Date object 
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
	
	@Override
	public boolean updateProdAgreement(RestServiceParam restParam, ProdAgreementUpdateInput prodAgreementUpdateInput,
			String companyCode, String producerId, String rateOverride)
			throws BusinessException, DataAccessException, ParseException {
		AgentCommission agentCommission = (AgentCommission) getBean("agentCommission");
		boolean status = false;
		try {
			if (validateProdAgreement(restParam, prodAgreementUpdateInput, producerId, rateOverride)) {
				agentCommission = buildUpdateInputData(restParam, prodAgreementUpdateInput, producerId, rateOverride,
						companyCode);
				ServiceParam param = restParam.getServiceParam();
				param.getUserContext().setCompanyCode(companyCode.toUpperCase());
				agreementInquiryMaintenanceService.update(param, agentCommission);
				status = true;
			} else {
				throw new RestServiceException(new ErrorDetails("Invalid Data", HttpStatus.BAD_REQUEST));
			}
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;

	}

	private boolean validateProdAgreement(RestServiceParam restParam, ProdAgreementUpdateInput prodAgreementUpdateInput,
			String producerId, String rateOverride) {
		boolean isValidData = true;

		if (prodAgreementUpdateInput.getAgentProfile() == null
				|| prodAgreementUpdateInput.getAgentProfile().trim().length() == 0) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field AgentProfile", HttpStatus.BAD_REQUEST));
		} else if (prodAgreementUpdateInput.getAgentProfile().trim().length() > 0
				&& prodAgreementUpdateInput.getAgentProfile().trim().length() < 3) {
			if (prodAgreementUpdateInput.getAgentProfile().trim().length() == 1)
				prodAgreementUpdateInput.setAgentProfile("00" + prodAgreementUpdateInput.getAgentProfile().trim());
			else
				prodAgreementUpdateInput.setAgentProfile("0" + prodAgreementUpdateInput.getAgentProfile().trim());
		}
		if (prodAgreementUpdateInput.getHierarchyLevel() == null
				|| prodAgreementUpdateInput.getHierarchyLevel().trim().length() == 0) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Level", HttpStatus.BAD_REQUEST));
		}
		// Validation for Agent Hierarchy Level
		else if ((Integer.valueOf(prodAgreementUpdateInput.getHierarchyLevel()) < 1)
				|| (Integer.valueOf(prodAgreementUpdateInput.getHierarchyLevel()) > 98)) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Please enter a numeric value between 01 - 98 for Level", HttpStatus.BAD_REQUEST));

		}
		if (prodAgreementUpdateInput.getContractTypeCode() == null
				|| prodAgreementUpdateInput.getContractTypeCode().trim().length() == 0) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Contract", HttpStatus.BAD_REQUEST));
		}
//			else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
//					"contractTypeCode", prodAgreementUpdateInput.getContractTypeCode())) {
//				isValidData = false;
//				throw new RestServiceException(new ErrorDetails("Invalid Contract Type", HttpStatus.BAD_REQUEST));
//			}
		if (prodAgreementUpdateInput.getEffectiveDate() == null
				|| prodAgreementUpdateInput.getEffectiveDate().trim().length() == 0) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field EffectiveDate", HttpStatus.BAD_REQUEST));
		} else if (!compareDate(prodAgreementUpdateInput.getEffectiveDate())) {
			throw new RestServiceException(
					new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
		}

		if (!(prodAgreementUpdateInput.getSuperiorProducerInd().equalsIgnoreCase("Y")
				|| prodAgreementUpdateInput.getSuperiorProducerInd().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getSuperiorProducerInd().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid Superior Producer", HttpStatus.BAD_REQUEST));

		}
		if (prodAgreementUpdateInput.getSuperiorProducerInd().equalsIgnoreCase("Y")) {
			if (prodAgreementUpdateInput.getSuperiorAgentId().trim().length() != 0
					|| prodAgreementUpdateInput.getSuperiorAgentProfile().trim().length() != 0) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Please Make SuperiorProducerInd Field to 'N'", HttpStatus.BAD_REQUEST));
			}
		} else if (prodAgreementUpdateInput.getSuperiorProducerInd().equalsIgnoreCase("N")) {
			// Validation for Agent superior ID
			if (prodAgreementUpdateInput.getSuperiorAgentId() == null
					|| prodAgreementUpdateInput.getSuperiorAgentId().trim().length() == 0) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Superior Agent ID", HttpStatus.BAD_REQUEST));
			}

			// Validation to Prepend 0's for Superior Agent Profile Length less than 3
			if (prodAgreementUpdateInput.getSuperiorAgentProfile().trim().length() > 0
					&& prodAgreementUpdateInput.getSuperiorAgentProfile().trim().length() < 3) {
				if (prodAgreementUpdateInput.getSuperiorAgentProfile().trim().length() == 1)
					prodAgreementUpdateInput
							.setSuperiorAgentProfile("00" + prodAgreementUpdateInput.getSuperiorAgentProfile());
				else
					prodAgreementUpdateInput
							.setSuperiorAgentProfile("0" + prodAgreementUpdateInput.getSuperiorAgentProfile());
			}

		}
		if (!(prodAgreementUpdateInput.getAgreementPayInfo().getPayAtProfileLvl().equalsIgnoreCase("Y")
				|| prodAgreementUpdateInput.getAgreementPayInfo().getPayAtProfileLvl().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getAgreementPayInfo().getPayAtProfileLvl().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid PayAtProfileLevel", HttpStatus.BAD_REQUEST));

		}
		if (prodAgreementUpdateInput.getAgreementPayInfo().getPayAtProfileLvl().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getAgreementPayInfo().getPayAtProfileLvl().trim().equals("")) {
			if (prodAgreementUpdateInput.getAgreementPayInfo().getPaymentMethod().trim().length() != 0) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Please Make PayAtProfileLevel Field to 'Y'", HttpStatus.BAD_REQUEST));
			}
		} else if (prodAgreementUpdateInput.getAgreementPayInfo().getPayAtProfileLvl().equalsIgnoreCase("Y")) {
			if (prodAgreementUpdateInput.getAgreementPayInfo().getPaymentMethod().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing Value in the field PaymentMethod", HttpStatus.BAD_REQUEST));
			} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommission.class, "PaymentMethod",
					prodAgreementUpdateInput.getAgreementPayInfo().getPaymentMethod())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid PaymentMethod", HttpStatus.BAD_REQUEST));
			}
		}
		if (!(prodAgreementUpdateInput.getNetCommissionInd().equalsIgnoreCase("Y")
				|| prodAgreementUpdateInput.getNetCommissionInd().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getNetCommissionInd().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid NetCommisionInd", HttpStatus.BAD_REQUEST));

		}
		if (prodAgreementUpdateInput.getNetCommissionInd().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getNetCommissionInd().trim().equals("")) {
			if (prodAgreementUpdateInput.getNetCommEligDate().trim().length() != 0) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Please Make NetCommission Field to 'Y'", HttpStatus.BAD_REQUEST));
			}
		} else if (prodAgreementUpdateInput.getNetCommissionInd().equalsIgnoreCase("Y")) {
			if (prodAgreementUpdateInput.getNetCommEligDate().trim().length() == 0) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing Value in the field NetCommissionEligDate", HttpStatus.BAD_REQUEST));
			} else if (!compareDate(prodAgreementUpdateInput.getNetCommEligDate())) {
				throw new RestServiceException(
						new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
			} else if ((prodAgreementUpdateInput.getNetCommEligDate().trim().length()) != 0
					&& prodAgreementUpdateInput.getEffectiveDate().trim().length() != 0) {
				try {
					if ((RestDateHelper.toDate(prodAgreementUpdateInput.getNetCommEligDate()))
							.before(RestDateHelper.toDate(prodAgreementUpdateInput.getEffectiveDate()))) {
						throw new RestServiceException(new ErrorDetails(
								"The Net Commission Eligibility Date must be equal to or greater than the Agreement Effective Date",
								HttpStatus.BAD_REQUEST));
					}
				} catch (ParseException e) {
					e.printStackTrace();
				}
			}
		}
		if (!(prodAgreementUpdateInput.getExpenseAllowInd().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getExpenseAllowInd().equalsIgnoreCase("Y")
				|| prodAgreementUpdateInput.getExpenseAllowInd().trim().equals(""))) {
			throw new RestServiceException(
					new ErrorDetails("Please Make ExpenseAllowInd Field to 'Y' or 'N'", HttpStatus.BAD_REQUEST));
		}
		if (!(prodAgreementUpdateInput.getBypassAuthValidation().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getBypassAuthValidation().equalsIgnoreCase("Y")
				|| prodAgreementUpdateInput.getBypassAuthValidation().trim().equals(""))) {
			throw new RestServiceException(
					new ErrorDetails("Please Make BypassAuthValidation Field to 'Y' or 'N'", HttpStatus.BAD_REQUEST));
		}
		if (!(prodAgreementUpdateInput.getSkipCommissionCalc().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getSkipCommissionCalc().equalsIgnoreCase("Y")
				|| prodAgreementUpdateInput.getSkipCommissionCalc().trim().equals(""))) {
			throw new RestServiceException(
					new ErrorDetails("Please Make SkipCommissionCalc Field to 'Y' or 'N'", HttpStatus.BAD_REQUEST));
		}
		if (!(prodAgreementUpdateInput.getServiceFeeInd().trim().equalsIgnoreCase("Y")
				|| prodAgreementUpdateInput.getServiceFeeInd().trim().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getServiceFeeInd().trim().equals(""))) {
			throw new RestServiceException(
					new ErrorDetails("Please Make ServiceFeeInd Field to 'Y' or 'N'", HttpStatus.BAD_REQUEST));
		}
		if (!prodAgreementUpdateInput.getServiceDate().trim().equals("")
				|| prodAgreementUpdateInput.getServiceDate().trim().length() != 0)
			if (!compareDate(prodAgreementUpdateInput.getServiceDate())) {
				throw new RestServiceException(
						new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
			}
		if (prodAgreementUpdateInput.getSuperiorProducerInd().equalsIgnoreCase("Y")) {
			if (prodAgreementUpdateInput.getReversionCode().equalsIgnoreCase("N")
					|| prodAgreementUpdateInput.getReversionCode().equalsIgnoreCase("L")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("You cannot use this reversion selection if there is no superior producer",
								HttpStatus.BAD_REQUEST));
			}
		}
		if (!prodAgreementUpdateInput.getReversionCode().trim().equals("")
				|| prodAgreementUpdateInput.getReversionCode().trim().length() != 0) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
					"ReversionCode", prodAgreementUpdateInput.getReversionCode())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid ReversionCode", HttpStatus.BAD_REQUEST));
			}
			if ((prodAgreementUpdateInput.getRevertAgentId().trim().length() != 0
					|| prodAgreementUpdateInput.getRevertAgentPro().trim().length() != 0)
					&& prodAgreementUpdateInput.getRevertLevel().trim().length() != 0) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("You cannot provide both RevertAgent and RevertLevel",
						HttpStatus.BAD_REQUEST));
			}
			if (prodAgreementUpdateInput.getRevertLevel().trim().length() != 0
					|| !prodAgreementUpdateInput.getRevertLevel().trim().equals("")) {
				if (!(prodAgreementUpdateInput.getReversionCode().trim().equalsIgnoreCase("L"))) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Select ReversionCode as Use Revert Level ", HttpStatus.BAD_REQUEST));
				} else if (prodAgreementUpdateInput.getReversionCode().equalsIgnoreCase("L")) {
					if (prodAgreementUpdateInput.getRevertLevel().length() <= 0
							|| prodAgreementUpdateInput.getRevertLevel().length() > 98) {
						isValidData = false;
						throw new RestServiceException(
								new ErrorDetails("Please enter a valid level number (02-98)", HttpStatus.BAD_REQUEST));

					}
				}
			} else if (prodAgreementUpdateInput.getReversionCode().trim().equalsIgnoreCase("L")) {
				if (prodAgreementUpdateInput.getRevertLevel().trim().length() == 0
						|| prodAgreementUpdateInput.getRevertLevel().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Please Enter value for RevertLevel ", HttpStatus.BAD_REQUEST));
				}
			}
			if (prodAgreementUpdateInput.getRevertAgentId().trim().length() != 0
					|| prodAgreementUpdateInput.getRevertAgentPro().trim().length() != 0) {
				if (!(prodAgreementUpdateInput.getReversionCode().trim().equalsIgnoreCase("O"))) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Select ReversionCode as Other Producer ", HttpStatus.BAD_REQUEST));
				}
			} else if (prodAgreementUpdateInput.getReversionCode().trim().equalsIgnoreCase("O")) {
				if (prodAgreementUpdateInput.getRevertAgentId().trim().equals("")
						|| prodAgreementUpdateInput.getRevertAgentPro().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(new ErrorDetails(
							"Please Enter value for RevertAgentID or RevertAgentProfile", HttpStatus.BAD_REQUEST));
				}
			}
		} else {
			if (prodAgreementUpdateInput.getRevertAgentId().trim().length() != 0
					|| prodAgreementUpdateInput.getRevertAgentPro().trim().length() != 0
					|| prodAgreementUpdateInput.getRevertLevel().trim().length() != 0) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Please Enter value for ReversionCode or Remove RevertAgent, RevertLevel",
								HttpStatus.BAD_REQUEST));
			}
		}
		if (!prodAgreementUpdateInput.getAgentTerminStat().trim().equals("")
				|| prodAgreementUpdateInput.getAgentTerminStat().trim().length() != 0) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
					"AgentTermStatus", prodAgreementUpdateInput.getAgentTerminStat())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Agent Termination Status", HttpStatus.BAD_REQUEST));
			}
		}
		if (!prodAgreementUpdateInput.getTerminationReason().trim().equals("")
				|| prodAgreementUpdateInput.getTerminationReason().trim().length() != 0) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
					"TerminationReason", prodAgreementUpdateInput.getTerminationReason())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid TerminationReason", HttpStatus.BAD_REQUEST));
			}
		}

		if (!prodAgreementUpdateInput.getAdvancePlanCode().trim().equals("")
				|| prodAgreementUpdateInput.getAdvancePlanCode().trim().length() != 0) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
					"AdvancePlanCode", prodAgreementUpdateInput.getAdvancePlanCode())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Advance Rule Value", HttpStatus.BAD_REQUEST));
			}
		}
		if (!prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getWaccIndicator().trim().equals("")
				|| prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getWaccIndicator().trim().length() != 0) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
					"WaccIndicator", prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getWaccIndicator())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Generate downstream extract", HttpStatus.BAD_REQUEST));
			}
		}
		if (!prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getPositionType().trim().equals("")
				|| prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getPositionType().trim().length() != 0) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
					"PositionTypeInd", prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getPositionType())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid PositionType", HttpStatus.BAD_REQUEST));
			}
		}
		if (!prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getRoleType().trim().equals("")
				|| prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getRoleType().trim().length() != 0) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
					"RoleType", prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getRoleType())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid RoleType", HttpStatus.BAD_REQUEST));
			}
		}
		if (!prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getRegionNumber().trim().equals("")
				|| prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getRegionNumber().trim().length() != 0) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentCommissionAgentCommissionData.class,
					"RegionNumber", prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getRegionNumber())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid RegionNumber", HttpStatus.BAD_REQUEST));
			}
		}
		try {
			if (prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getDartTerminDate().trim().length() != 0) {
				if (!compareDate(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getDartTerminDate())) {
					throw new RestServiceException(
							new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
				}
			}
			if (prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getDartEffectiveDate().trim().length() != 0) {
				if (!compareDate(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getDartEffectiveDate())) {
					throw new RestServiceException(
							new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
				}
			}
			// Checking Access Effective Date must be lesser than Access Termination Date
			if (prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getDartEffectiveDate().trim().length() == 0) {
				if (prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getDartTerminDate().trim().length() != 0) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Access Termination Date cannot be entered without Access Effective Date",
									HttpStatus.BAD_REQUEST));

				}
			} else {
				if (prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getDartTerminDate().trim().length() != 0
						&& prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getDartEffectiveDate().trim()
								.length() != 0) {
					if ((RestDateHelper
							.toDate(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getDartTerminDate()))
									.before(RestDateHelper.toDate(prodAgreementUpdateInput
											.getAgreementMiscellaneousInfo().getDartEffectiveDate()))) {
						isValidData = false;
						throw new RestServiceException(
								new ErrorDetails("Access Termination Date cannot be less than Access Effective Date",
										HttpStatus.BAD_REQUEST));
					}
				}

			}
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		if (!(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getFicaInd().equalsIgnoreCase("Y")
				|| prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getFicaInd().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getFicaInd().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid FicaInd", HttpStatus.BAD_REQUEST));

		}
		if (!(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getHouseAccount().equalsIgnoreCase("Y")
				|| prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getHouseAccount().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getHouseAccount().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid HouseAccount", HttpStatus.BAD_REQUEST));

		}
		if (!(prodAgreementUpdateInput.getReplaceAgreementInd().equalsIgnoreCase("Y")
				|| prodAgreementUpdateInput.getReplaceAgreementInd().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getReplaceAgreementInd().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid ReplaceAgreementInd", HttpStatus.BAD_REQUEST));

		} else if (!(prodAgreementUpdateInput.getReplaceAgreementInd().equalsIgnoreCase("Y"))) {
			if (prodAgreementUpdateInput.getTerminationDate().trim().length() != 0
					|| prodAgreementUpdateInput.getTerminationReason().trim().length() != 0)
				throw new RestServiceException(
						new ErrorDetails("Please Make ReplaceAgreementInd to Y", HttpStatus.BAD_REQUEST));

		} else if ((prodAgreementUpdateInput.getReplaceAgreementInd().equalsIgnoreCase("Y"))) {
			if (prodAgreementUpdateInput.getTerminationDate().trim().length() == 0
					|| prodAgreementUpdateInput.getTerminationReason().trim().length() == 0
					|| prodAgreementUpdateInput.getReversionCode().trim().length() == 0)
				throw new RestServiceException(new ErrorDetails(
						"Please Enter TerminationDate, TerminationReason and ReversionCode", HttpStatus.BAD_REQUEST));

		}
		// Validation for Rate Override Info
		if (rateOverride.equalsIgnoreCase("ADD")) {
			for (AgreementRateOverrideInfo agreementRateOverrideInfo : prodAgreementUpdateInput
					.getAgreementRateOverrideInfo()) {
				if (agreementRateOverrideInfo.getProductCode() == null
						|| agreementRateOverrideInfo.getProductCode().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Please enter a Product Code", HttpStatus.BAD_REQUEST));

				} else if (!agreementRateOverrideInfo.getProductCode().trim().equals("")
						|| agreementRateOverrideInfo.getProductCode().trim().length() != 0) {
					if (!validateFieldValueFromAVM(restParam.getUserContext(),
							AgentCommissionPlanTableOverrideData.class, "ProductCode",
							agreementRateOverrideInfo.getProductCode())) {
						isValidData = false;
						throw new RestServiceException(new ErrorDetails("Invalid ProductCode", HttpStatus.BAD_REQUEST));
					}
				}

				if (agreementRateOverrideInfo.getCoveragePlanCode() == null
						|| agreementRateOverrideInfo.getCoveragePlanCode().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Please enter a coverage Plan Code", HttpStatus.BAD_REQUEST));
				} else if (agreementRateOverrideInfo.getCoveragePlanCode() != null
						&& !agreementRateOverrideInfo.getCoveragePlanCode().trim().equals("")
						&& (agreementRateOverrideInfo.getCoveragePlanCode().length() > 6)) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Coverage Plan Code must be within 6 characters", HttpStatus.BAD_REQUEST));
				}
				if ((agreementRateOverrideInfo.getCommissionRateOverride() == null
						|| agreementRateOverrideInfo.getCommissionRateOverride().equals(0.0))
						&& (agreementRateOverrideInfo.getTableEntryOverride() == null
								|| agreementRateOverrideInfo.getTableEntryOverride().trim().equals(""))) {
					isValidData = false;
					throw new RestServiceException(new ErrorDetails(
							"Please enter either a Commission Rate or a Table Rate entry", HttpStatus.BAD_REQUEST));
				} else if (agreementRateOverrideInfo.getCommissionRateOverride() != null
						&& !agreementRateOverrideInfo.getCommissionRateOverride().equals(0.0)
						&& agreementRateOverrideInfo.getTableEntryOverride() != null
						&& !agreementRateOverrideInfo.getTableEntryOverride().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("You cannot enter both the Commission Rate and the Table Rate Entry",
									HttpStatus.BAD_REQUEST));
				}
				if (agreementRateOverrideInfo.getCommissionRateOverride() != null
						&& (agreementRateOverrideInfo.getCommissionRateOverride() < 0.00
								|| agreementRateOverrideInfo.getCommissionRateOverride() > 200.00)) {
					isValidData = false;
					throw new RestServiceException(new ErrorDetails(
							"The Commission rate must be between 0.00 and 200.00", HttpStatus.BAD_REQUEST));
				}

				if (agreementRateOverrideInfo.getTableEntryOverride() != null
						&& !agreementRateOverrideInfo.getTableEntryOverride().trim().equals("")
						&& (agreementRateOverrideInfo.getTableEntryOverride().length() < 3
								|| agreementRateOverrideInfo.getTableEntryOverride().length() > 3)) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Table Rate entry must be of 3 characters", HttpStatus.BAD_REQUEST));
				}
			}
		} else if (rateOverride.equalsIgnoreCase("UPDATE")) {
			for (UpdateAgreementRateOverrideInfo agreementUpdateRateOverrideInfo : prodAgreementUpdateInput
					.getUpdateAgreementRateOverrideInfo()) {
				if (agreementUpdateRateOverrideInfo.getProductCode() == null
						|| agreementUpdateRateOverrideInfo.getProductCode().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Please enter a Product Code", HttpStatus.BAD_REQUEST));

				} else if (!agreementUpdateRateOverrideInfo.getProductCode().trim().equals("")
						|| agreementUpdateRateOverrideInfo.getProductCode().trim().length() != 0) {
					if (!validateFieldValueFromAVM(restParam.getUserContext(),
							AgentCommissionPlanTableOverrideData.class, "ProductCode",
							agreementUpdateRateOverrideInfo.getProductCode())) {
						isValidData = false;
						throw new RestServiceException(new ErrorDetails("Invalid ProductCode", HttpStatus.BAD_REQUEST));
					}
				}
				if (agreementUpdateRateOverrideInfo.getNewProductCode() == null
						|| agreementUpdateRateOverrideInfo.getNewProductCode().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Missing value in the field New Product Code", HttpStatus.BAD_REQUEST));

				} else if (!agreementUpdateRateOverrideInfo.getNewProductCode().trim().equals("")
						|| agreementUpdateRateOverrideInfo.getNewProductCode().trim().length() != 0) {
					if (!validateFieldValueFromAVM(restParam.getUserContext(),
							AgentCommissionPlanTableOverrideData.class, "ProductCode",
							agreementUpdateRateOverrideInfo.getNewProductCode())) {
						isValidData = false;
						throw new RestServiceException(
								new ErrorDetails("Invalid NewProductCode", HttpStatus.BAD_REQUEST));
					}
				}

				if (agreementUpdateRateOverrideInfo.getCoveragePlanCode() == null
						|| agreementUpdateRateOverrideInfo.getCoveragePlanCode().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Please enter a coverage Plan Code", HttpStatus.BAD_REQUEST));
				} else if (agreementUpdateRateOverrideInfo.getCoveragePlanCode() != null
						&& !agreementUpdateRateOverrideInfo.getCoveragePlanCode().trim().equals("")
						&& (agreementUpdateRateOverrideInfo.getCoveragePlanCode().length() > 6)) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Coverage Plan Code must be within 6 characters", HttpStatus.BAD_REQUEST));
				}
				if (agreementUpdateRateOverrideInfo.getNewCoveragePlanCode() == null
						|| agreementUpdateRateOverrideInfo.getNewCoveragePlanCode().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(new ErrorDetails("Missing value in the field New Coverage Plan Code",
							HttpStatus.BAD_REQUEST));
				} else if (agreementUpdateRateOverrideInfo.getNewCoveragePlanCode() != null
						&& !agreementUpdateRateOverrideInfo.getNewCoveragePlanCode().trim().equals("")
						&& (agreementUpdateRateOverrideInfo.getNewCoveragePlanCode().length() > 6)) {
					isValidData = false;
					throw new RestServiceException(new ErrorDetails(
							"New Coverage Plan Code must be within 6 characters", HttpStatus.BAD_REQUEST));
				}
				if ((agreementUpdateRateOverrideInfo.getCommissionRateOverride() == null
						|| agreementUpdateRateOverrideInfo.getCommissionRateOverride().equals(0.0))
						&& (agreementUpdateRateOverrideInfo.getTableEntryOverride() == null
								|| agreementUpdateRateOverrideInfo.getTableEntryOverride().trim().equals(""))) {
					isValidData = false;
					throw new RestServiceException(new ErrorDetails(
							"Please enter either a Commission Rate or a Table Rate entry", HttpStatus.BAD_REQUEST));
				} else if (agreementUpdateRateOverrideInfo.getCommissionRateOverride() != null
						&& !agreementUpdateRateOverrideInfo.getCommissionRateOverride().equals(0.0)
						&& agreementUpdateRateOverrideInfo.getTableEntryOverride() != null
						&& !agreementUpdateRateOverrideInfo.getTableEntryOverride().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("You cannot enter both the Commission Rate and the Table Rate Entry",
									HttpStatus.BAD_REQUEST));
				}
				if (agreementUpdateRateOverrideInfo.getCommissionRateOverride() != null
						&& (agreementUpdateRateOverrideInfo.getCommissionRateOverride() < 0.00
								|| agreementUpdateRateOverrideInfo.getCommissionRateOverride() > 200.00)) {
					isValidData = false;
					throw new RestServiceException(new ErrorDetails(
							"The Commission rate must be between 0.00 and 200.00", HttpStatus.BAD_REQUEST));
				}
				if (agreementUpdateRateOverrideInfo.getTableEntryOverride() != null
						&& !agreementUpdateRateOverrideInfo.getTableEntryOverride().trim().equals("")
						&& (agreementUpdateRateOverrideInfo.getTableEntryOverride().length() < 3
								|| agreementUpdateRateOverrideInfo.getTableEntryOverride().length() > 3)) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Table Rate entry must be of 3 characters", HttpStatus.BAD_REQUEST));
				}
			}
		} else if (!rateOverride.equalsIgnoreCase("N")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Please Make rateOverride Field to 'ADD/UPDATE' or 'N'", HttpStatus.BAD_REQUEST));
		}

		return isValidData;
	}

	private AgentCommission buildUpdateInputData(RestServiceParam param,
			ProdAgreementUpdateInput prodAgreementUpdateInput, String producerId, String rateOverride,
			String companyCode) throws BusinessException, BusinessObjectException, ParseException {
		AgentCommission agentCommission = (AgentCommission) getBean("agentCommission");
		AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
		acrHindexMod.init(param.getUserContext());
		acrHindexMod.setAgentId(producerId);
		acrHindexMod.setCompanyCode(companyCode);
		acrHindexMod.setRecordType("CX");
		List<AcrHindexModel> valuesBO = agreementInquiryMaintenanceService.inquireACRHINDEX(acrHindexMod,
				param.getUserContext());
		List<AcrHindexModel> acrHindexModelList = new ArrayList<AcrHindexModel>();
		for (int i = 0; i < valuesBO.size(); i++) {
			AcrHindexModel acrHindModel = valuesBO.get(i);
			if (acrHindModel.getTerminationDte() == null)
				try {
					acrHindModel.setTerminationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				} catch (ParseException e1) {
					e1.printStackTrace();
				}
			try {
				if (acrHindModel.getTerminationDte() == null
						|| acrHindModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))
					acrHindexModelList.add(acrHindModel);
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		if (prodAgreementUpdateInput.getAgentProfile() != null
				|| !prodAgreementUpdateInput.getAgentProfile().trim().equalsIgnoreCase("")) {
			if (!acrHindexModelList.isEmpty()) {
				int found = 0;
				for (Iterator<AcrHindexModel> iterator = acrHindexModelList.iterator(); iterator.hasNext();) {
					AcrHindexModel acrHindex = (AcrHindexModel) iterator.next();
					if (prodAgreementUpdateInput.getAgentProfile().equalsIgnoreCase(acrHindex.getAgentProfile())) {
						found = 1;
						InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
						inquiryRequest.init(param.getUserContext());
						inquiryRequest.setCompanyCode(companyCode);
						inquiryRequest.setAgentId(DAOUtils.getJustifiedString(producerId.trim(), 10));
						inquiryRequest.setAgentProfile(acrHindex.getAgentProfile());
						inquiryRequest.setPplusTermDate(acrHindex.getTerminationDte());
						inquiryRequest.setPplusDateKey(acrHindex.getTerminationDte());
						inquiryRequest.setStartDate(acrHindex.getEffectiveDte());
						agentCommission = (AgentCommission) agreementInquiryMaintenanceService
								.inquireAgentCommission(param.getServiceParam(), inquiryRequest);
						break;

					}
				}
				if (found == 0)
					throw new RestServiceException(new ErrorDetails("Agent Profile Not Found", HttpStatus.BAD_REQUEST));

			}
		}
		ServiceParam restParam = param.getServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(restParam.getUserContext());
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(producerId);
		contractInq = (ContractInq) agreementInquiryMaintenanceService.inquireContracts(restParam, inquiryRequest);
		List<String> contractList = new ArrayList<String>();
		for (ContractInqPplusContract contract : contractInq.getContractInqPplusContract()) {
			String contractTypeCode = contract.getContractType();
			if (contractTypeCode.equalsIgnoreCase(prodAgreementUpdateInput.getContractTypeCode())) {
				contractList.add(contractTypeCode);
			}
		}
		if (!contractList.contains(prodAgreementUpdateInput.getContractTypeCode())) {
			throw new RestServiceException(new ErrorDetails("Invalid Contract Type", HttpStatus.BAD_REQUEST));
		}

		if (rateOverride.equalsIgnoreCase("ADD")) {
			List<String> coverageProductDuplicates = new ArrayList<String>();
			if (agentCommission.getAgentCommissionPlanTableOverrideData().size() > 0) {
				for (AgentCommissionPlanTableOverrideData OverRideList : agentCommission
						.getAgentCommissionPlanTableOverrideData()) {
					coverageProductDuplicates
							.add(OverRideList.getCoveragePlanCode() + "-" + OverRideList.getProductCode());
				}
			}
			for (AgreementRateOverrideInfo agreementRateOverrideInfo : prodAgreementUpdateInput
					.getAgreementRateOverrideInfo()) {
				if (coverageProductDuplicates
						.contains(agreementRateOverrideInfo.getCoveragePlanCode().trim().toUpperCase() + "-"
								+ agreementRateOverrideInfo.getProductCode().trim().toUpperCase())) {
					throw new RestServiceException(
							new ErrorDetails("This Coverage Plan Code / Product Code combination already exists",
									HttpStatus.BAD_REQUEST));
				} else {
					coverageProductDuplicates.add(agreementRateOverrideInfo.getCoveragePlanCode().trim().toUpperCase()
							+ "-" + agreementRateOverrideInfo.getProductCode().trim().toUpperCase());
				}
			}
		}
		if (rateOverride.equalsIgnoreCase("UPDATE")) {
			List<String> coverageProductList = new ArrayList<String>();
			if (agentCommission.getAgentCommissionPlanTableOverrideData().size() > 0) {
				for (AgentCommissionPlanTableOverrideData OverRideList : agentCommission
						.getAgentCommissionPlanTableOverrideData()) {
					coverageProductList.add(OverRideList.getCoveragePlanCode() + "-" + OverRideList.getProductCode());
				}
			}
			for (UpdateAgreementRateOverrideInfo agreementProductRateOverrideInfo : prodAgreementUpdateInput
					.getUpdateAgreementRateOverrideInfo()) {
				if (!(agreementProductRateOverrideInfo.getCoveragePlanCode().trim() + "-"
						+ agreementProductRateOverrideInfo.getProductCode().trim())
								.equalsIgnoreCase(agreementProductRateOverrideInfo.getNewCoveragePlanCode().trim() + "-"
										+ agreementProductRateOverrideInfo.getNewProductCode().trim())) {
					if (!coverageProductList
							.contains(agreementProductRateOverrideInfo.getCoveragePlanCode().trim().toUpperCase() + "-"
									+ agreementProductRateOverrideInfo.getProductCode().trim().toUpperCase())) {
						throw new RestServiceException(
								new ErrorDetails("This Coverage Plan Code / Product Code combination doesn't exists",
										HttpStatus.BAD_REQUEST));
					}
					if (coverageProductList.contains(
							agreementProductRateOverrideInfo.getNewCoveragePlanCode().trim().toUpperCase() + "-"
									+ agreementProductRateOverrideInfo.getNewProductCode().trim().toUpperCase())) {
						throw new RestServiceException(new ErrorDetails(
								"This New Coverage Plan Code / New Product Code combination already exists",
								HttpStatus.BAD_REQUEST));
					} else {
						coverageProductList.add(
								agreementProductRateOverrideInfo.getNewCoveragePlanCode().trim().toUpperCase() + "-"
										+ agreementProductRateOverrideInfo.getNewProductCode().trim().toUpperCase());
					}
				}
			}
		}
		agentCommission.setLastChangeDate(new Date(System.currentTimeMillis()));
		agentCommission.setLastChangeOperator(param.getUserContext().getUserId());
		agentCommission.getAgentCommissionAgentCommissionData().setLastChangeDate(new Date(System.currentTimeMillis()));
		agentCommission.getAgentCommissionAgentCommissionData()
				.setLastChangeOperator(param.getUserContext().getUserId());
		agentCommission.getAgentCommissionAgentCommissionData().setAgentId(DAOUtils.getJustifiedString(producerId, 10));
		agentCommission.getAgentCommissionAgentCommissionData().setCompanyCode(companyCode.toUpperCase());
		agentCommission.getAgentCommissionAgentCommissionData().setReferralFeeInd("N");
		agentCommission.getAgentCommissionAgentCommissionData().setSkipCalculationsInd("N");
		agentCommission.getAgentCommissionAgentCommissionData().setExpenseAllowanceInd("N");
		agentCommission.getAgentCommissionAgentCommissionData().setNetCommissionInd("N");
		agentCommission.getAgentCommissionAgentCommissionData().setTemplateInd("N");
		agentCommission.getAgentCommissionAgentCommissionData().setFicaInd("N");
		agentCommission.getAgentCommissionAgentCommissionData().setHouseAccount("N");
		agentCommission.getAgentCommissionAgentCommissionData()
				.setTimeStamp(agentCommission.getAgentCommissionAgentCommissionData().getTimeStamp());
		if (prodAgreementUpdateInput.getTerminationDate().trim().length() != 0) {
			if (RestDateHelper.toDate(prodAgreementUpdateInput.getTerminationDate())
					.compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd")) == 0)
				agentCommission.getAgentCommissionAgentCommissionData().setDartTerminDate(null);
		}

		Date oldTermDate = agentCommission.getAgentCommissionAgentCommissionData().getTerminationDate();
		if (oldTermDate == null)
			oldTermDate = DateHelper.parseDate9s("99999999", "yyyyMMdd");

		if (prodAgreementUpdateInput.getTerminationDate().trim().length() == 0)
			try {
				agentCommission.setNewTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		else
			agentCommission.setNewTerminationDate(RestDateHelper.toDate(prodAgreementUpdateInput.getTerminationDate()));
		if (oldTermDate != null)
			agentCommission.getAgentCommissionAgentCommissionData().setTerminationDate(oldTermDate);
		if (!agentCommission.getAgentCommissionAgentCommissionData().getReversionCode().equalsIgnoreCase("L"))
			agentCommission.getAgentCommissionAgentCommissionData().setRevertLevel(new Long(0));
		if (prodAgreementUpdateInput.getBypassAuthValidation().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getBypassAuthValidation().equalsIgnoreCase("Y"))
			agentCommission.getAgentCommissionAgentCommissionData()
					.setReferralFeeInd(prodAgreementUpdateInput.getBypassAuthValidation());
		if (prodAgreementUpdateInput.getSkipCommissionCalc().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getSkipCommissionCalc().equalsIgnoreCase("Y"))
			agentCommission.getAgentCommissionAgentCommissionData()
					.setSkipCalculationsInd(prodAgreementUpdateInput.getSkipCommissionCalc());
		if (prodAgreementUpdateInput.getExpenseAllowInd().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getExpenseAllowInd().equalsIgnoreCase("Y"))
			agentCommission.getAgentCommissionAgentCommissionData()
					.setExpenseAllowanceInd(prodAgreementUpdateInput.getExpenseAllowInd());
		if (prodAgreementUpdateInput.getServiceFeeInd().trim().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getServiceFeeInd().trim().equalsIgnoreCase("Y")) {
			agentCommission.getAgentCommissionAgentCommissionData()
					.setServiceFeeInd(prodAgreementUpdateInput.getServiceFeeInd().toUpperCase());
		}
		if (prodAgreementUpdateInput.getNetCommissionInd().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getNetCommissionInd().equalsIgnoreCase("Y"))
			agentCommission.getAgentCommissionAgentCommissionData()
					.setNetCommissionInd(prodAgreementUpdateInput.getNetCommissionInd());
		agentCommission.setAgentId(DAOUtils.getJustifiedString(producerId, 10));
		agentCommission.setAgentProfile(prodAgreementUpdateInput.getAgentProfile());
		try {
			agentCommission.getAgentCommissionAgentCommissionData()
					.setHierarchyLevel(Long.parseLong(prodAgreementUpdateInput.getHierarchyLevel()));
		} catch (NumberFormatException e) {
			throw new RestServiceException(
					new ErrorDetails("Please enter a valid number for HierarchyLevel", HttpStatus.BAD_REQUEST));
		}
		agentCommission.getAgentCommissionAgentCommissionData()
				.setContractTypeCode(prodAgreementUpdateInput.getContractTypeCode());
		agentCommission.setCompanyCode(companyCode.toUpperCase());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setDistTableId(prodAgreementUpdateInput.getDistTableId());
		try {
			agentCommission.getAgentCommissionAgentCommissionData()
					.setEffectiveDate(RestDateHelper.toDate(prodAgreementUpdateInput.getEffectiveDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		agentCommission.setReplaceInd(prodAgreementUpdateInput.getReplaceAgreementInd());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setTerminationReason(prodAgreementUpdateInput.getTerminationReason());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setAdvancePlanCode(prodAgreementUpdateInput.getAdvancePlanCode());
		if (prodAgreementUpdateInput.getSuperiorAgentId().trim().length() != 0)
			agentCommission
					.setSuperiorAgentId(DAOUtils.getJustifiedString(prodAgreementUpdateInput.getSuperiorAgentId(), 10));
		else
			agentCommission.setSuperiorAgentId(DAOUtils.getJustifiedString("**********", 10));
		if (prodAgreementUpdateInput.getSuperiorAgentProfile().trim().length() != 0)
			agentCommission.setSuperiorAgentProfile(prodAgreementUpdateInput.getSuperiorAgentProfile().trim());
		else
			agentCommission.setSuperiorAgentProfile("***");
		try {
			if (prodAgreementUpdateInput.getServiceDate() == null
					|| prodAgreementUpdateInput.getServiceDate().trim().length() == 0) {
				agentCommission.getAgentCommissionAgentCommissionData()
						.setServiceDate(RestDateHelper.toDate(prodAgreementUpdateInput.getEffectiveDate()));
			} else {
				agentCommission.getAgentCommissionAgentCommissionData()
						.setServiceDate(RestDateHelper.toDate(prodAgreementUpdateInput.getServiceDate()));
			}
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		agentCommission.getAgentCommissionAgentCommissionData()
				.setTerminationReason(prodAgreementUpdateInput.getTerminationReason());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setAgentTermStatus(prodAgreementUpdateInput.getAgentTerminStat());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setReversionCode(prodAgreementUpdateInput.getReversionCode());
		if (prodAgreementUpdateInput.getReversionCode() == null
				|| prodAgreementUpdateInput.getReversionCode().trim().length() != 0) {
			agentCommission.getAgentCommissionAgentCommissionData()
					.setRevertAgentId(DAOUtils.getJustifiedString(prodAgreementUpdateInput.getRevertAgentId(), 10));
			agentCommission.getAgentCommissionAgentCommissionData()
					.setRevertAgentPro(prodAgreementUpdateInput.getRevertAgentPro());
			if (!prodAgreementUpdateInput.getRevertLevel().trim().equals("")
					|| prodAgreementUpdateInput.getRevertLevel().trim().length() != 0) {
				try {
					agentCommission.getAgentCommissionAgentCommissionData()
							.setRevertLevel(Long.parseLong(prodAgreementUpdateInput.getRevertLevel()));
				} catch (NumberFormatException e) {
					throw new RestServiceException(
							new ErrorDetails("Please enter a valid number for RevertLevel", HttpStatus.BAD_REQUEST));
				}
			}
		}
		try {
			if (prodAgreementUpdateInput.getNetCommEligDate() == null
					|| prodAgreementUpdateInput.getNetCommEligDate().trim().length() == 0) {
				agentCommission.getAgentCommissionAgentCommissionData()
						.setNetCommEligibilityDate(RestDateHelper.toDate(prodAgreementUpdateInput.getEffectiveDate()));
			} else {
				agentCommission.getAgentCommissionAgentCommissionData().setNetCommEligibilityDate(
						RestDateHelper.toDate(prodAgreementUpdateInput.getNetCommEligDate()));
			}
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();

		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		agentCommission.getAgentCommissionAgentCommissionData().setUserArea2(prodAgreementUpdateInput.getComments());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setAddressPointerInd(prodAgreementUpdateInput.getAgreementAddressPointer());

		if (prodAgreementUpdateInput.getAgreementPayInfo().getPayAtProfileLvl().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getAgreementPayInfo().getPayAtProfileLvl().equalsIgnoreCase("Y"))
			agentCommission.setPayAtAcrLevel(prodAgreementUpdateInput.getAgreementPayInfo().getPayAtProfileLvl());
		if (prodAgreementUpdateInput.getAgreementPayInfo().getPayAtProfileLvl().length() != 0)
			agentCommission.setPaymentMethod(prodAgreementUpdateInput.getAgreementPayInfo().getPaymentMethod());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setBrokerDealerNum(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getBrokerDealerNum());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setOtherBdCode(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getOtherBdCode());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setBdBranchNum(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getBdBranchNum());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setOsjInd(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getOsjInd());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setTranslNumber(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getTranslNumber());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setRegionNumber(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getRegionNumber());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setWaccIndicator(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getWaccIndicator());
		if (prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getHouseAccount().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getHouseAccount().equalsIgnoreCase("Y"))
			agentCommission.getAgentCommissionAgentCommissionData()
					.setHouseAccount(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getHouseAccount());
		if (prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getFicaInd().equalsIgnoreCase("N")
				|| prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getFicaInd().equalsIgnoreCase("Y"))
			agentCommission.getAgentCommissionAgentCommissionData()
					.setFicaInd(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getFicaInd());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setPositionTypeInd(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getPositionType());
		try {
			if (prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getDartEffectiveDate().trim().length() != 0)
				agentCommission.getAgentCommissionAgentCommissionData().setDartEffectiveDate(RestDateHelper
						.toDate(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getDartEffectiveDate()));
			if (prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getDartTerminDate().trim().length() != 0)
				agentCommission.getAgentCommissionAgentCommissionData().setDartTerminDate(RestDateHelper
						.toDate(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getDartTerminDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
		agentCommission.getAgentCommissionAgentCommissionData()
				.setRoleType(prodAgreementUpdateInput.getAgreementMiscellaneousInfo().getRoleType());
		// setting Data for Rate Override Information
		if (rateOverride.equalsIgnoreCase("ADD")) {
			List<AgentCommissionPlanTableOverrideData> rateOverRideList = agentCommission
					.getAgentCommissionPlanTableOverrideData();
			for (AgreementRateOverrideInfo agreementRateOverrideInfo : prodAgreementUpdateInput
					.getAgreementRateOverrideInfo()) {
				agentCommissionPlanTableOverrideDataLocal = (AgentCommissionPlanTableOverrideData) getBean(
						"agentCommissionPlanTableOverrideData");
				agentCommissionPlanTableOverrideDataLocal.init(param.getUserContext());
				agentCommissionPlanTableOverrideDataLocal
						.setCoveragePlanCode(agreementRateOverrideInfo.getCoveragePlanCode());
				agentCommissionPlanTableOverrideDataLocal.setProductCode(agreementRateOverrideInfo.getProductCode());
				if (agreementRateOverrideInfo.getCommissionRateOverride() != null) {
					agentCommissionPlanTableOverrideDataLocal.setOverrideIndicator("R");
				}
				if (agreementRateOverrideInfo.getTableEntryOverride() != null
						&& !agreementRateOverrideInfo.getTableEntryOverride().trim().equals("")) {
					agentCommissionPlanTableOverrideDataLocal.setOverrideIndicator("T");
				}
				agentCommissionPlanTableOverrideDataLocal
						.setCommissionRateOverride(agreementRateOverrideInfo.getCommissionRateOverride());
				agentCommissionPlanTableOverrideDataLocal
						.setTableEntryOverride(agreementRateOverrideInfo.getTableEntryOverride());
				rateOverRideList.add(agentCommissionPlanTableOverrideDataLocal);
			}

		} else if (rateOverride.equalsIgnoreCase("UPDATE")) {
			if (agentCommission.getAgentCommissionPlanTableOverrideData().size() > 0) {
				int count = -1;
				for (AgentCommissionPlanTableOverrideData rateOverRideList : agentCommission
						.getAgentCommissionPlanTableOverrideData()) {
					count++;
					for (UpdateAgreementRateOverrideInfo updateRateOverride : prodAgreementUpdateInput
							.getUpdateAgreementRateOverrideInfo()) {
						if ((updateRateOverride.getCoveragePlanCode()
								.equalsIgnoreCase(rateOverRideList.getCoveragePlanCode()))
								&& (updateRateOverride.getProductCode()
										.equalsIgnoreCase(rateOverRideList.getProductCode()))) {
							agentCommissionPlanTableOverrideDataLocal = (AgentCommissionPlanTableOverrideData) agentCommission
									.getAgentCommissionPlanTableOverrideData().get(count);
							if (!updateRateOverride.getNewCoveragePlanCode().trim().equals("")
									|| updateRateOverride.getNewCoveragePlanCode() != null)
								agentCommissionPlanTableOverrideDataLocal
										.setCoveragePlanCode(updateRateOverride.getNewCoveragePlanCode());
							if (!updateRateOverride.getNewProductCode().trim().equals("")
									|| updateRateOverride.getNewProductCode() != null)
								agentCommissionPlanTableOverrideDataLocal
										.setProductCode(updateRateOverride.getNewProductCode());
							if (updateRateOverride.getCommissionRateOverride() != null)
								agentCommissionPlanTableOverrideDataLocal
										.setCommissionRateOverride(updateRateOverride.getCommissionRateOverride());
							if (!updateRateOverride.getTableEntryOverride().trim().equals("")
									|| updateRateOverride.getTableEntryOverride() != null)
								agentCommissionPlanTableOverrideDataLocal
										.setTableEntryOverride(updateRateOverride.getTableEntryOverride());
							if (updateRateOverride.getCommissionRateOverride() != null) {
								agentCommissionPlanTableOverrideDataLocal.setOverrideIndicator("R");
							}
							if (updateRateOverride.getTableEntryOverride() != null
									&& !updateRateOverride.getTableEntryOverride().trim().equals("")) {
								agentCommissionPlanTableOverrideDataLocal.setOverrideIndicator("T");
							}
						}
					}
				}
			}
		}
		return agentCommission;
	}

	@Override
	public boolean deleteRateOverride(RestServiceParam restParam, DeleteRateOvverideUpdate deleteRateOvverideUpdate,
			String companyCode, String producerId, String rateOverride)
			throws BusinessException, DataAccessException, ParseException {
		AgentCommission agentCommission = (AgentCommission) getBean("agentCommission");
		boolean status = false;
		try {
			if (validateAgreement(restParam, deleteRateOvverideUpdate, producerId, rateOverride)) {
				agentCommission = buildDeleteInputData(restParam, deleteRateOvverideUpdate, producerId, rateOverride,
						companyCode);
				ServiceParam param = restParam.getServiceParam();
				param.getUserContext().setCompanyCode(companyCode.toUpperCase());
				agreementInquiryMaintenanceService.update(param, agentCommission);
				status = true;
			} else {
				throw new RestServiceException(new ErrorDetails("Invalid Data", HttpStatus.BAD_REQUEST));
			}
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;

	}

	private boolean validateAgreement(RestServiceParam restParam, DeleteRateOvverideUpdate deleteRateOvverideUpdate,
			String producerId, String rateOverride) {
		boolean isValidData = true;

		if (deleteRateOvverideUpdate.getAgentProfile() == null
				|| deleteRateOvverideUpdate.getAgentProfile().trim().length() == 0) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field AgentProfile", HttpStatus.BAD_REQUEST));
		} else if (deleteRateOvverideUpdate.getAgentProfile().trim().length() > 0
				&& deleteRateOvverideUpdate.getAgentProfile().trim().length() < 3) {
			if (deleteRateOvverideUpdate.getAgentProfile().trim().length() == 1)
				deleteRateOvverideUpdate.setAgentProfile("00" + deleteRateOvverideUpdate.getAgentProfile().trim());
			else
				deleteRateOvverideUpdate.setAgentProfile("0" + deleteRateOvverideUpdate.getAgentProfile().trim());
		}
		if (deleteRateOvverideUpdate.getHierarchyLevel() == null
				|| deleteRateOvverideUpdate.getHierarchyLevel().trim().length() == 0) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Level", HttpStatus.BAD_REQUEST));
		}
		// Validation for Agent Hierarchy Level
		else if ((Integer.valueOf(deleteRateOvverideUpdate.getHierarchyLevel()) < 1)
				|| (Integer.valueOf(deleteRateOvverideUpdate.getHierarchyLevel()) > 98)) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Please enter a numeric value between 01 - 98 for Level", HttpStatus.BAD_REQUEST));

		}
		if (deleteRateOvverideUpdate.getContractTypeCode() == null
				|| deleteRateOvverideUpdate.getContractTypeCode().trim().length() == 0) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Contract", HttpStatus.BAD_REQUEST));
		}
		if (deleteRateOvverideUpdate.getEffectiveDate() == null
				|| deleteRateOvverideUpdate.getEffectiveDate().trim().length() == 0) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field EffectiveDate", HttpStatus.BAD_REQUEST));
		}

				// Validation for Rate Override Info
		if (rateOverride.equalsIgnoreCase("Y")) {
			for (DeleteRateOverrideInfo deleteRateOverrideInfo : deleteRateOvverideUpdate.getDeleteRateOvverideInfo()) {
				if (deleteRateOverrideInfo.getProductCode() == null
						|| deleteRateOverrideInfo.getProductCode().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Please enter a Product Code", HttpStatus.BAD_REQUEST));

				} else if (!deleteRateOverrideInfo.getProductCode().trim().equals("")
						|| deleteRateOverrideInfo.getProductCode().trim().length() != 0) {
					if (!validateFieldValueFromAVM(restParam.getUserContext(),
							AgentCommissionPlanTableOverrideData.class, "ProductCode",
							deleteRateOverrideInfo.getProductCode())) {
						isValidData = false;
						throw new RestServiceException(new ErrorDetails("Invalid ProductCode", HttpStatus.BAD_REQUEST));
					}
				}

				if (deleteRateOverrideInfo.getCoveragePlanCode() == null
						|| deleteRateOverrideInfo.getCoveragePlanCode().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Please enter a coverage Plan Code", HttpStatus.BAD_REQUEST));
				} else if (deleteRateOverrideInfo.getCoveragePlanCode() != null
						&& !deleteRateOverrideInfo.getCoveragePlanCode().trim().equals("")
						&& (deleteRateOverrideInfo.getCoveragePlanCode().length() > 6)) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Coverage Plan Code must be within 6 characters", HttpStatus.BAD_REQUEST));
				}
			}
		} else if (!rateOverride.equalsIgnoreCase("N")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Please Make rateOverride Field to 'Y' or 'N'", HttpStatus.BAD_REQUEST));
		}

		return isValidData;
	}

	private AgentCommission buildDeleteInputData(RestServiceParam param,
			DeleteRateOvverideUpdate deleteRateOvverideUpdate, String producerId, String rateOverride,
			String companyCode) throws BusinessException, BusinessObjectException, ParseException {
		AgentCommission agentCommission = (AgentCommission) getBean("agentCommission");
		AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
		acrHindexMod.init(param.getUserContext());
		acrHindexMod.setAgentId(producerId);
		acrHindexMod.setCompanyCode(companyCode);
		acrHindexMod.setRecordType("CX");
		List<AcrHindexModel> valuesBO = agreementInquiryMaintenanceService.inquireACRHINDEX(acrHindexMod,
				param.getUserContext());
		List<AcrHindexModel> acrHindexModelList = new ArrayList<AcrHindexModel>();
		for (int i = 0; i < valuesBO.size(); i++) {
			AcrHindexModel acrHindModel = valuesBO.get(i);
			if (acrHindModel.getTerminationDte() == null)
				try {
					acrHindModel.setTerminationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				} catch (ParseException e1) {
					e1.printStackTrace();
				}
			try {
				if (acrHindModel.getTerminationDte() == null
						|| acrHindModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))
					acrHindexModelList.add(acrHindModel);
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		if (deleteRateOvverideUpdate.getAgentProfile() != null
				|| !deleteRateOvverideUpdate.getAgentProfile().trim().equalsIgnoreCase("")) {
			if (!acrHindexModelList.isEmpty()) {
				int found = 0;
				for (Iterator<AcrHindexModel> iterator = acrHindexModelList.iterator(); iterator.hasNext();) {
					AcrHindexModel acrHindex = (AcrHindexModel) iterator.next();
					if (deleteRateOvverideUpdate.getAgentProfile().equalsIgnoreCase(acrHindex.getAgentProfile())) {
						found = 1;
						InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
						inquiryRequest.init(param.getUserContext());
						inquiryRequest.setCompanyCode(companyCode);
						inquiryRequest.setAgentId(DAOUtils.getJustifiedString(producerId.trim(), 10));
						inquiryRequest.setAgentProfile(acrHindex.getAgentProfile());
						inquiryRequest.setPplusTermDate(acrHindex.getTerminationDte());
						inquiryRequest.setPplusDateKey(acrHindex.getTerminationDte());
						inquiryRequest.setStartDate(acrHindex.getEffectiveDte());
						agentCommission = (AgentCommission) agreementInquiryMaintenanceService
								.inquireAgentCommission(param.getServiceParam(), inquiryRequest);
						break;

					}
				}
				if (found == 0)
					throw new RestServiceException(new ErrorDetails("Agent Profile Not Found", HttpStatus.BAD_REQUEST));

			}
		}
		ServiceParam restParam = param.getServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(restParam.getUserContext());
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(producerId);
		contractInq = (ContractInq) agreementInquiryMaintenanceService.inquireContracts(restParam, inquiryRequest);
		List<String> contractList = new ArrayList<String>();
		for (ContractInqPplusContract contract : contractInq.getContractInqPplusContract()) {
			String contractTypeCode = contract.getContractType();
			if (contractTypeCode.equalsIgnoreCase(deleteRateOvverideUpdate.getContractTypeCode())) {
				contractList.add(contractTypeCode);
			}
		}
		if (!contractList.contains(deleteRateOvverideUpdate.getContractTypeCode())) {
			throw new RestServiceException(new ErrorDetails("Invalid Contract Type", HttpStatus.BAD_REQUEST));
		}
		if (rateOverride.equalsIgnoreCase("Y")) {
			List<String> coverageProductList = new ArrayList<String>();
			List<String> coverageProductDuplicates = new ArrayList<String>();
			if (agentCommission.getAgentCommissionPlanTableOverrideData().size() > 0) {
				for (AgentCommissionPlanTableOverrideData OverRideList : agentCommission
						.getAgentCommissionPlanTableOverrideData()) {
					coverageProductList.add(OverRideList.getCoveragePlanCode() + "-" + OverRideList.getProductCode());
				}
			}
			for (DeleteRateOverrideInfo deleteRateOverrideInfo : deleteRateOvverideUpdate.getDeleteRateOvverideInfo()) {
				if (!coverageProductList.contains(deleteRateOverrideInfo.getCoveragePlanCode().trim().toUpperCase()
						+ "-" + deleteRateOverrideInfo.getProductCode().trim().toUpperCase())) {
					throw new RestServiceException(
							new ErrorDetails("This Coverage Plan Code / Product Code combination doesn't exists",
									HttpStatus.BAD_REQUEST));
				}
				if (coverageProductDuplicates.contains(deleteRateOverrideInfo.getCoveragePlanCode().trim().toUpperCase()
						+ "-" + deleteRateOverrideInfo.getProductCode().trim().toUpperCase())) {
					throw new RestServiceException(
							new ErrorDetails("This Coverage Plan Code / Product Code combination already exists",
									HttpStatus.BAD_REQUEST));
				} else {
					coverageProductDuplicates.add(deleteRateOverrideInfo.getCoveragePlanCode().trim().toUpperCase()
							+ "-" + deleteRateOverrideInfo.getProductCode().trim().toUpperCase());
				}
			}
		}

		agentCommission.setAgentProfile(deleteRateOvverideUpdate.getAgentProfile());
		agentCommission.getAgentCommissionAgentCommissionData()
				.setHierarchyLevel(Long.parseLong(deleteRateOvverideUpdate.getHierarchyLevel()));
		agentCommission.getAgentCommissionAgentCommissionData()
				.setContractTypeCode(deleteRateOvverideUpdate.getContractTypeCode());
		try {
			agentCommission.getAgentCommissionAgentCommissionData()
					.setEffectiveDate(RestDateHelper.toDate(deleteRateOvverideUpdate.getEffectiveDate()));
		} catch (BusinessObjectException e2) {
			e2.printStackTrace();
		} catch (ParseException e2) {
			e2.printStackTrace();
		}
				
		// setting Data for Rate Override Information

		if (rateOverride.equalsIgnoreCase("Y")) {
			if (agentCommission.getAgentCommissionPlanTableOverrideData().size() > 0) {
					agentCommission = deletingData(deleteRateOvverideUpdate.getDeleteRateOvverideInfo(), agentCommission);
			}
		}

		return agentCommission;
	}

	private AgentCommission deletingData(List<DeleteRateOverrideInfo> deleteRateOverrideInfo,
			AgentCommission agentCommission)
			throws BusinessObjectException {
		ArrayList<String> deleteRateOverrideInfoData = new ArrayList<>();
		for (DeleteRateOverrideInfo deleteRateOverride : deleteRateOverrideInfo) {
			deleteRateOverrideInfoData
					.add(deleteRateOverride.getProductCode().toUpperCase() + deleteRateOverride.getCoveragePlanCode().toUpperCase());
		}
		Iterator<AgentCommissionPlanTableOverrideData> iterator = agentCommission.getAgentCommissionPlanTableOverrideData().iterator();
		while (iterator.hasNext()) {
			AgentCommissionPlanTableOverrideData agentCommissionPlanTableOverrideData = (AgentCommissionPlanTableOverrideData) iterator
					.next();
			if (deleteRateOverrideInfoData.contains(agentCommissionPlanTableOverrideData.getProductCode()
					+ agentCommissionPlanTableOverrideData.getCoveragePlanCode())) {
				iterator.remove();

			}
		}
		return agentCommission; 
	}

	@Override
	public ProducerAgreementResource getTerminatedAgreements(RestServiceParam restParam, String companyCode,
			String producerId) throws DataAccessException, BusinessException, ParseException {
		ProducerAgreementResource producerAgreementResource = null;
		ServiceParam param = restParam.getServiceParam();
		AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
		acrHindexMod.init(restParam.getUserContext());
		acrHindexMod.setAgentId(producerId);
		acrHindexMod.setCompanyCode(companyCode);
		acrHindexMod.setRecordType("CX");

		List<AcrHindexModel> acrHindexModelList = agreementInquiryMaintenanceService.inquireACRHINDEX(acrHindexMod,
				restParam.getUserContext());

		producerAgreementResource = buildTerminatedData(acrHindexModelList, restParam, companyCode, producerId);
		return producerAgreementResource;
	}

	public ProducerAgreementResource buildTerminatedData(List<AcrHindexModel> acrHindexModelList,
			RestServiceParam restParam, String companyCode, String producerId)
			throws ParseException, ServiceManagerException, BusinessException {
		ProducerAgreementResource producerAgreementResource = new ProducerAgreementResource();
		List<ProducerAgreement> producerAgreementList = new ArrayList<ProducerAgreement>();
		for (AcrHindexModel acrHindexModel : acrHindexModelList) {
			if (acrHindexModel.getTerminationDte() != null
					&& !acrHindexModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd"))) {
				ServiceParam param = restParam.getServiceParam();
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				inquiryRequest.init(restParam.getUserContext());
				inquiryRequest.setCompanyCode(companyCode);
				inquiryRequest.setAgentId(producerId);
				inquiryRequest.setAgentProfile(acrHindexModel.getAgentProfile());
				inquiryRequest.setPplusTermDate(acrHindexModel.getTerminationDte());
				AgentCommission agentCommission = (AgentCommission) agreementInquiryMaintenanceService
						.inquireAgentCommission(param, inquiryRequest);
				ProducerAgreement producerAgreement = new ProducerAgreement();
				AgreementPayInfo agreementPayInfo = new AgreementPayInfo();
				List<AgreementRateOverrideInfo> agreementRateOverrideInfoList = new ArrayList<>();
				List<AgentCommissionPlanTableOverrideData> overRideDataList = agentCommission
						.getAgentCommissionPlanTableOverrideData();
				AgreementMiscellaneousInfo agreementMiscellaneousInfo = new AgreementMiscellaneousInfo();
				producerAgreement.setAgentProfile(agentCommission.getAgentProfile());
				producerAgreement.setHierarchyLevel(
						String.valueOf(agentCommission.getAgentCommissionAgentCommissionData().getHierarchyLevel()));
				producerAgreement.setContractTypeCode(
						agentCommission.getAgentCommissionAgentCommissionData().getContractTypeCode());
				producerAgreement.setCompanyCode(agentCommission.getCompanyCode());
				producerAgreement
						.setDistTableId(agentCommission.getAgentCommissionAgentCommissionData().getDistTableId());
				producerAgreement
						.setEffectiveDate(agentCommission.getAgentCommissionAgentCommissionData().getEffectiveDate());
				producerAgreement.setAdvancePlanCode(
						agentCommission.getAgentCommissionAgentCommissionData().getAdvancePlanCode());
				producerAgreement.setSuperiorAgentId(agentCommission.getSuperiorAgentId());
				producerAgreement.setSuperiorAgentProfile(agentCommission.getSuperiorAgentProfile());
				if (agentCommission.getSuperiorAgentProfile().equalsIgnoreCase("***"))
					producerAgreement.setSuperiorProducer("Y");
				else
					producerAgreement.setSuperiorProducer("N");
				producerAgreement
						.setServiceDate(agentCommission.getAgentCommissionAgentCommissionData().getServiceDate());
				producerAgreement.setTerminationDte(
						agentCommission.getAgentCommissionAgentCommissionData().getTerminationDate());
				producerAgreement.setBypassAuthValidation(
						agentCommission.getAgentCommissionAgentCommissionData().getReferralFeeInd());
				producerAgreement.setTerminationReason(
						agentCommission.getAgentCommissionAgentCommissionData().getTerminationReason());
				producerAgreement.setExpenseAllowInd(
						agentCommission.getAgentCommissionAgentCommissionData().getExpenseAllowanceInd());
				producerAgreement.setAgentTerminStat(
						agentCommission.getAgentCommissionAgentCommissionData().getAgentTermStatus());
				producerAgreement
						.setServiceFeeInd(agentCommission.getAgentCommissionAgentCommissionData().getServiceFeeInd());
				producerAgreement
						.setReversionCode(agentCommission.getAgentCommissionAgentCommissionData().getReversionCode());
				producerAgreement.setNetCommissionInd(
						agentCommission.getAgentCommissionAgentCommissionData().getNetCommissionInd());
				producerAgreement.setRevertLevel(
						String.valueOf(agentCommission.getAgentCommissionAgentCommissionData().getRevertLevel()));
				producerAgreement.setNetCommEligDte(
						agentCommission.getAgentCommissionAgentCommissionData().getNetCommEligibilityDate());
				producerAgreement
						.setRevertAgentId(agentCommission.getAgentCommissionAgentCommissionData().getRevertAgentId());
				producerAgreement
						.setRevertAgentPro(agentCommission.getAgentCommissionAgentCommissionData().getRevertAgentPro());
				producerAgreement.setComments(agentCommission.getAgentCommissionAgentCommissionData().getUserArea2());
				if (!agentCommission.getAgentCommissionAgentCommissionData().getAddressPointerInd()
						.equalsIgnoreCase("Y")) {
					producerAgreement.setAgreementAddressPointer("N");
				}
				producerAgreement.setSkipCommissionCalc(
						agentCommission.getAgentCommissionAgentCommissionData().getSkipCalculationsInd());
				producerAgreement
						.setAgreementsUsedFor(agentCommission.getAgentCommissionAgentCommissionData().getUserArea1());
				// setting Data for PaymentInfo
				agreementPayInfo.setPayAtProfileLvl(agentCommission.getPayAtAcrLevel());
				agreementPayInfo.setPaymentMethod(agentCommission.getPaymentMethod());
				producerAgreement.setAgreementPayInfo(agreementPayInfo);
				// setting Data for Rate Override Information
				for (AgentCommissionPlanTableOverrideData overRideData : overRideDataList) {
					AgreementRateOverrideInfo agreementRateOverrideInfo = new AgreementRateOverrideInfo();
					agreementRateOverrideInfo.setCommissionRateOverride(overRideData.getCommissionRateOverride());
					agreementRateOverrideInfo.setCoveragePlanCode(overRideData.getCoveragePlanCode());
					agreementRateOverrideInfo.setProductCode(overRideData.getProductCode());
					agreementRateOverrideInfo.setTableEntryOverride(overRideData.getTableEntryOverride());
					agreementRateOverrideInfoList.add(agreementRateOverrideInfo);
				}
				producerAgreement.setAgreementRateOverrideInfo(agreementRateOverrideInfoList);
				SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
				agreementMiscellaneousInfo.setBrokerDealerNum(
						agentCommission.getAgentCommissionAgentCommissionData().getBrokerDealerNum());
				agreementMiscellaneousInfo
						.setOtherBdCode(agentCommission.getAgentCommissionAgentCommissionData().getOtherBdCode());
				agreementMiscellaneousInfo
						.setBdBranchNum(agentCommission.getAgentCommissionAgentCommissionData().getBdBranchNum());
				agreementMiscellaneousInfo
						.setOsjInd(agentCommission.getAgentCommissionAgentCommissionData().getOsjInd());
				agreementMiscellaneousInfo
						.setTranslNumber(agentCommission.getAgentCommissionAgentCommissionData().getTranslNumber());
				agreementMiscellaneousInfo
						.setRegionNumber(agentCommission.getAgentCommissionAgentCommissionData().getRegionNumber());
				agreementMiscellaneousInfo
						.setWaccIndicator(agentCommission.getAgentCommissionAgentCommissionData().getWaccIndicator());
				agreementMiscellaneousInfo
						.setHouseAccount(agentCommission.getAgentCommissionAgentCommissionData().getHouseAccount());
				agreementMiscellaneousInfo
						.setFicaInd(agentCommission.getAgentCommissionAgentCommissionData().getFicaInd());
				agreementMiscellaneousInfo
						.setPositionType(agentCommission.getAgentCommissionAgentCommissionData().getPositionTypeInd());
				// Format the Date object to a String
				Date date = agentCommission.getAgentCommissionAgentCommissionData().getDartEffectiveDate();
				Date date1 = agentCommission.getAgentCommissionAgentCommissionData().getDartTerminDate();
				if (date != null) {
					String dartEffDateString = dateFormat.format(date);
					agreementMiscellaneousInfo.setDartEffectiveDate(dartEffDateString);
				}
				if (date1 != null) {
					String dartTerDateString = dateFormat.format(date1);
					agreementMiscellaneousInfo.setDartTerminDate(dartTerDateString);

				}

				agreementMiscellaneousInfo
						.setRoleType(agentCommission.getAgentCommissionAgentCommissionData().getRoleType());
				producerAgreement.setAgreementMiscellaneousInfo(agreementMiscellaneousInfo);
				producerAgreementList.add(producerAgreement);
			}
		}
		producerAgreementResource.setAllTerminatedAgreementList(producerAgreementList);
		return producerAgreementResource;
	}

	@Override
	public ProducerAgreementResource getTerminatedAgreementsBillingInfo(RestServiceParam restParam, String companyCode,
			String producerId) throws DataAccessException, BusinessException, ParseException {
		ProducerAgreementResource producerAgreementResource = null;
		ServiceParam param = restParam.getServiceParam();
		AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
		acrHindexMod.init(restParam.getUserContext());
		acrHindexMod.setAgentId(producerId);
		acrHindexMod.setCompanyCode(companyCode);
		acrHindexMod.setRecordType("CX");

		List<AcrHindexModel> acrHindexModelList = agreementInquiryMaintenanceService.inquireACRHINDEX(acrHindexMod,
				restParam.getUserContext());
		producerAgreementResource = buildTermBillingData(acrHindexModelList, restParam, companyCode, producerId);
		return producerAgreementResource;
	}

	public ProducerAgreementResource buildTermBillingData(List<AcrHindexModel> acrHindexModelList,
			RestServiceParam restParam, String companyCode, String producerId)
			throws ParseException, ServiceManagerException, BusinessException {
		ProducerAgreementResource producerAgreementResource = new ProducerAgreementResource();

		List<ProducerAgreementBillingInfo> producerAgreementBillingInfoList = new ArrayList<ProducerAgreementBillingInfo>();
		for (AcrHindexModel acrHindexModel : acrHindexModelList) {
			if (acrHindexModel.getTerminationDte() != null
					&& !acrHindexModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd"))) {
				ServiceParam param = restParam.getServiceParam();
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				inquiryRequest.init(restParam.getUserContext());
				inquiryRequest.setCompanyCode(companyCode);
				inquiryRequest.setAgentId(producerId);
				inquiryRequest.setAgentProfile(acrHindexModel.getAgentProfile());
				inquiryRequest.setEffectiveDate(acrHindexModel.getEffectiveDte());
				inquiryRequest.setPplusTermDate(acrHindexModel.getTerminationDte());
				inquiryRequest.setPplusDateKey(acrHindexModel.getTerminationDte());
				inquiryRequest.setStartDate(acrHindexModel.getEffectiveDte());
				AgentCommission agentCommission = (AgentCommission) agreementInquiryMaintenanceService
						.inquireAgentCommission(param, inquiryRequest);
				ProducerAgreementBillingInfo producerAgreementBillingInfo = new ProducerAgreementBillingInfo();
				List<AgreementAdvisorBillingAbilityInfo> agreementAdvisorBillingAbilityInfoList = new ArrayList<>();
				List<AgreementRiaBillingGroup> agreementRiaBillingGroupoList = new ArrayList<>();

				producerAgreementBillingInfo.setAgentProfile(agentCommission.getAgentProfile());
				producerAgreementBillingInfo.setHierarchyLevel(
						String.valueOf(agentCommission.getAgentCommissionAgentCommissionData().getHierarchyLevel()));
				producerAgreementBillingInfo.setContractTypeCode(
						agentCommission.getAgentCommissionAgentCommissionData().getContractTypeCode());
				producerAgreementBillingInfo
						.setEffectiveDate(agentCommission.getAgentCommissionAgentCommissionData().getEffectiveDate());

				// setting Data for Advisor Ability Billing Info
				if (isValidRIAContract(agentCommission, restParam, companyCode)) {
					CommissionHierarchyIndex commissionHierarchyIndex = (CommissionHierarchyIndex) getBean(
							"commissionHierarchyIndex");
					commissionHierarchyIndex = (CommissionHierarchyIndex) agreementInquiryMaintenanceService
							.inquireHierarchyIndex(param, inquiryRequest);
					for (CommissionHierarchyIndexCommHierIndex commissionHierarchyIndexData : commissionHierarchyIndex
							.getCommissionHierarchyIndexCommHierIndex()) {
						AgreementAdvisorBillingAbilityInfo agreementAdvisorBillingAbilityInfo = new AgreementAdvisorBillingAbilityInfo();
						agreementAdvisorBillingAbilityInfo
								.setHierarchyLevel(commissionHierarchyIndexData.getHierarchyLevel().intValue());
						agreementAdvisorBillingAbilityInfo.setAgentId(commissionHierarchyIndexData.getAgentId());
						agreementAdvisorBillingAbilityInfo
								.setAgentProfile(commissionHierarchyIndexData.getAgentProfile());
						agreementAdvisorBillingAbilityInfo
								.setSuperiorAgentId(commissionHierarchyIndexData.getSuperiorAgentId());
						agreementAdvisorBillingAbilityInfo
								.setSuperiorAgtPro(commissionHierarchyIndexData.getSuperiorAgentProfile());
						agreementAdvisorBillingAbilityInfo
								.setEffectiveDte(commissionHierarchyIndexData.getEffectiveDate());
						agreementAdvisorBillingAbilityInfo
								.setBillingPermission(commissionHierarchyIndexData.getBillingPermission());
						agreementAdvisorBillingAbilityInfoList.add(agreementAdvisorBillingAbilityInfo);

					}

					HmDownlineSearchModel model = (HmDownlineSearchModel) getBean("hmDownlineSearchModel");
					model.setCompanyCode(companyCode);
					model.setSuperiorAgentId(acrHindexModel.getAgentId());
					model.setSuperiorAgtPro(acrHindexModel.getAgentProfile());
					model.setEffectiveDate(new Date());
					model.setTerminationDate(new Date());
					model.setHindexEffectiveDate(new Date());
					List<HmDownlineSearchModel> downRecordsList = null;
					downRecordsList = hierarchyManagementService.searchHierarchyDownline(param, model);
					for (HmDownlineSearchModel downRecord : downRecordsList) {
						AgreementAdvisorBillingAbilityInfo agreementAdvisorBillingAbilityInfo = new AgreementAdvisorBillingAbilityInfo();
						agreementAdvisorBillingAbilityInfo.setHierarchyLevel(downRecord.getHierarchyLevel());
						agreementAdvisorBillingAbilityInfo.setAgentId(downRecord.getAgentId());
						agreementAdvisorBillingAbilityInfo.setAgentProfile(downRecord.getAgentProfile());
						agreementAdvisorBillingAbilityInfo.setSuperiorAgentId(downRecord.getSuperiorAgentId());
						agreementAdvisorBillingAbilityInfo.setSuperiorAgtPro(downRecord.getSuperiorAgtPro());
						agreementAdvisorBillingAbilityInfo.setEffectiveDte(downRecord.getEffectiveDate());
						agreementAdvisorBillingAbilityInfo.setBillingPermission(downRecord.getBillingPermission());
						agreementAdvisorBillingAbilityInfoList.add(agreementAdvisorBillingAbilityInfo);

					}
				}
				producerAgreementBillingInfo
						.setAgreementAdvisorBillingAbilityInfo(agreementAdvisorBillingAbilityInfoList);
				// setting Data for RIA Billing Info
				boolean validContract = isValidRIAContract(agentCommission, restParam, companyCode);
				if (validContract && agentCommission.getAgentCommissionAgentCommissionData().getBillingPermission()
						.equalsIgnoreCase("Y")) {
					RiaBillingGroupModel billingGroupModel = (RiaBillingGroupModel) getBean("riaBillingGroupModel");
					billingGroupModel.init(restParam.getUserContext());
					billingGroupModel.setCompanyCode(companyCode);
					billingGroupModel.setAgentId(acrHindexModel.getAgentId());
					billingGroupModel.setAgentProfile(acrHindexModel.getAgentProfile());
					List<RiaBillingGroupModel> riaBillingGroupPolicyModelList = agreementInquiryMaintenanceService
							.getACRBillingGroups(billingGroupModel, restParam.getUserContext());
					for (RiaBillingGroupModel riaBillingList : riaBillingGroupPolicyModelList) {
						AgreementRiaBillingGroup agreementRiaBillingGroup = new AgreementRiaBillingGroup();
						agreementRiaBillingGroup.setGroupName(riaBillingList.getGroupName());
						agreementRiaBillingGroup.setGroupNumber(riaBillingList.getGroupNum());
						agreementRiaBillingGroup.setGroupFrequency(riaBillingList.getRiaBillingFrequency());
						agreementRiaBillingGroupoList.add(agreementRiaBillingGroup);
					}
				}
				producerAgreementBillingInfo.setAgreementRiaBillingGroup(agreementRiaBillingGroupoList);
				producerAgreementBillingInfoList.add(producerAgreementBillingInfo);
			}
		}
		producerAgreementResource.setTerminatedAgreementBillingInfo(producerAgreementBillingInfoList);
		return producerAgreementResource;
	}

	private boolean isValidRIAContract(AgentCommission agentCommission, RestServiceParam restParam,
			String companyCode) {
		boolean valid = false;
		TobtoModel tobto = (TobtoModel) getBean("tobtoModel");
		tobto.setContractType(agentCommission.getAgentCommissionAgentCommissionData().getContractTypeCode());
		tobto.setEffectiveDate(agentCommission.getAgentCommissionAgentCommissionData().getEffectiveDate());
		tobto.setCompanyCode(companyCode);
		tobto.setCompArrangemnt("02");
		List<TobtoModel> results = null;
		try {
			results = agreementInquiryMaintenanceService.inquireTOBTO(tobto, restParam.getUserContext());
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			e.printStackTrace();
		}
		if (results != null && !results.isEmpty())
			valid = true;
		return valid;

	}
	
	private boolean isValidContract(AgentCommission agentCommission, RestServiceParam restParam,
			String companyCode) {
		boolean valid = false;
		TobtoModel tobto = (TobtoModel) getBean("tobtoModel");
		try {
			tobto.init(restParam.getUserContext());
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
		tobto.setContractType(agentCommission.getAgentCommissionAgentCommissionData().getContractTypeCode());
		tobto.setEffectiveDate(agentCommission.getAgentCommissionAgentCommissionData().getEffectiveDate());
		tobto.setCompanyCode(companyCode);
		tobto.setCompArrangemnt("01");
		List<TobtoModel> results = null;
		try {
			results = agreementInquiryMaintenanceService.inquireTOBTO(tobto, restParam.getUserContext());
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			e.printStackTrace();
		}
		if (results != null && !results.isEmpty())
			valid = true;
		return valid;
	}

	@Override
	public ProducerAgreementResource getTerminatedAgreementsFlexCompData(RestServiceParam restParam, String companyCode,
			String producerId) throws DataAccessException, BusinessException, ParseException {
		ProducerAgreementResource producerAgreementResource = null;
		ServiceParam param = restParam.getServiceParam();
		AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
		acrHindexMod.init(restParam.getUserContext());
		acrHindexMod.setAgentId(producerId);
		acrHindexMod.setCompanyCode(companyCode);
		acrHindexMod.setRecordType("CX");

		List<AcrHindexModel> acrHindexModelList = agreementInquiryMaintenanceService.inquireACRHINDEX(acrHindexMod,
				restParam.getUserContext());
		producerAgreementResource = buildTermFlexCompData(acrHindexModelList, restParam, companyCode, producerId);
		return producerAgreementResource;
	}

	public ProducerAgreementResource buildTermFlexCompData(List<AcrHindexModel> acrHindexModelList,
			RestServiceParam restParam, String companyCode, String producerId)
			throws ParseException, ServiceManagerException, BusinessException {
		ProducerAgreementResource producerAgreementResource = new ProducerAgreementResource();
		List<ProducerAgreementFlexCompData> producerAgreementFlexCompDataList = new ArrayList<ProducerAgreementFlexCompData>();
		for (AcrHindexModel acrHindexModel : acrHindexModelList) {
			if (acrHindexModel.getTerminationDte() != null
					&& !acrHindexModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd"))) {
				ServiceParam param = restParam.getServiceParam();
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				inquiryRequest.init(restParam.getUserContext());
				inquiryRequest.setCompanyCode(companyCode);
				inquiryRequest.setAgentId(producerId);
				inquiryRequest.setAgentProfile(acrHindexModel.getAgentProfile());
				inquiryRequest.setPplusTermDate(acrHindexModel.getTerminationDte());
				inquiryRequest.setStartDate(acrHindexModel.getEffectiveDte());
				AgentCommission agentCommission = (AgentCommission) agreementInquiryMaintenanceService
						.inquireAgentCommission(param, inquiryRequest);
				ProducerAgreementFlexCompData producerAgreementFlexCompData = new ProducerAgreementFlexCompData();
				producerAgreementFlexCompData.setAgentProfile(agentCommission.getAgentProfile());
				producerAgreementFlexCompData.setHierarchyLevel(
						String.valueOf(agentCommission.getAgentCommissionAgentCommissionData().getHierarchyLevel()));
				producerAgreementFlexCompData.setContractTypeCode(
						agentCommission.getAgentCommissionAgentCommissionData().getContractTypeCode());
				producerAgreementFlexCompData
						.setEffectiveDate(agentCommission.getAgentCommissionAgentCommissionData().getEffectiveDate());
				// Setting Data for FlexComp Data
				List<AgreementFlexCompData> agreementFlexCompDataList = new ArrayList<>();
				List<ProductAnnuityGroup1> productAnnuityGroup1List = new ArrayList<>();
				List<ProductAnnuityGroup2> productAnnuityGroup2List = new ArrayList<>();
				List<ProductExecLifeGroup1> productExecLifeGroup1List = new ArrayList<>();
				List<ProductExecLifeGroup2> productExecLifeGroup2List = new ArrayList<>();
				List<ProductExecLifeGroup3> productExecLifeGroup3List = new ArrayList<>();
				List<ProductTermLifeGroup1> productTermLifeGroup1List = new ArrayList<>();
				List<AgentCommissionFlexCompData> flexCompDataList = agentCommission.getAgentCommissionFlexCompData();
				List<String> flexCompList = new ArrayList<String>();
				if (isValidContract(agentCommission,restParam,companyCode)) {
				for (AgentCommissionFlexCompData flexCompData : flexCompDataList) {
					if (!flexCompList.contains(flexCompData.getProductGrouping())) {

						flexCompList.add(flexCompData.getProductGrouping());
					}
				}
				if (flexCompList.size() > 0) {
					List<CommissionHierarchyIndexCommHierIndex> hierarchyLevelList = new ArrayList<CommissionHierarchyIndexCommHierIndex>();
					CommissionHierarchyIndex commissionHierarchyIndex = (CommissionHierarchyIndex) getBean(
							"commissionHierarchyIndex");
					commissionHierarchyIndex = (CommissionHierarchyIndex) agreementInquiryMaintenanceService
							.inquireHierarchyIndex(param, inquiryRequest);
					hierarchyLevelList = commissionHierarchyIndex.getCommissionHierarchyIndexCommHierIndex();

					List<FlexCompSchemaData> flexCompSchemaData = new ArrayList<FlexCompSchemaData>();
					List<ProductGroupingSchemaData> productGroupingSchemaData = new ArrayList<ProductGroupingSchemaData>();

					String[] hierarchyLevels = new String[hierarchyLevelList.size()];
					String[] hierarchyLevelsNames = new String[hierarchyLevelList.size()];

					for (int i = 0; i < hierarchyLevels.length; i++) {
						String hierarchyLevelString = (hierarchyLevelList.get(i)).getHierarchyLevel().toString();
						hierarchyLevels[i] = NumberHelper.zeroFill(hierarchyLevelString, 2);
					}
					for (int i = 0; i < hierarchyLevels.length; i++) {
						String hierarchyLevelNameString = (hierarchyLevelList.get(i)).getProducerName();
						hierarchyLevelsNames[i] = hierarchyLevelNameString;
					}

					for (int i = hierarchyLevels.length - 1; i >= 0; i--) {
						FlexCompSchemaData schemaData = (FlexCompSchemaData) getBean("flexCompSchemaData");
						schemaData.setLevel(hierarchyLevels[i]);
						schemaData.setProducerName(hierarchyLevelsNames[i]);
						flexCompSchemaData.add(schemaData);
					}
					Map<String, ProductGroupingSchemaData> flexCompMap = new HashMap<String, ProductGroupingSchemaData>();
					for (int i = 0; i < agentCommission.getAgentCommissionFlexCompData().size(); i++) {
						AgentCommissionFlexCompData flexCompData = agentCommission.getAgentCommissionFlexCompData()
								.get(i);
						ProductGroupingSchemaData prodGroupingSchemaData = null;
						if (flexCompMap.get(flexCompData.getProductGrouping()) != null) {
							prodGroupingSchemaData = flexCompMap.get(flexCompData.getProductGrouping());
						} else {
							prodGroupingSchemaData = (ProductGroupingSchemaData) getBean("productGroupingSchemaData");
							prodGroupingSchemaData.setProductGrouping(flexCompData.getProductGrouping());
							prodGroupingSchemaData.setSchemaGroup(TEMP_SCHEMA_GROUP);
							prodGroupingSchemaData.getSchemaGroupColumnsMap().put(TEMP_SCHEMA_GROUP,
									new ArrayList<SchemaColumnData>());
							prodGroupingSchemaData.setExistingProductGrouping(true);
							flexCompMap.put(flexCompData.getProductGrouping(), prodGroupingSchemaData);
							productGroupingSchemaData.add(prodGroupingSchemaData);
						}
						// Build the Schema Column.
						SchemaColumnData schemaColumn = (SchemaColumnData) getBean("schemaColumnData");
						schemaColumn.setSchemaType(flexCompData.getFlexCompSchemaType());
						schemaColumn.setSchemaId(flexCompData.getFlexCompSchemaId());
						schemaColumn.setColumnHeader(
								getSchemaTypeDisplayValue(flexCompData.getFlexCompSchemaType(), restParam));
						schemaColumn.setDataType(COLUMN_TYPE_DOUBLE);
						schemaColumn.setLength(9);
						schemaColumn.setPrecision(4);
						prodGroupingSchemaData.getSchemaGroupColumnsMap().get(TEMP_SCHEMA_GROUP).add(schemaColumn);
					}
					updateProductGroupingSchemaDataTableModel(productGroupingSchemaData);
					int i = 0;
					for (ProductGroupingSchemaData prodGroupingList : productGroupingSchemaData) {
						flexCompSchemaDataTableModel = new ArrayList<FlexCompSchemaData>();
						ProductGroupingSchemaData prodGroupingSchemaData = null;
						prodGroupingSchemaData = getProductGroupingSchemaDataSelectedObject(String.valueOf(i));
						getPopulateSchemaTable(flexCompSchemaData, prodGroupingSchemaData, restParam, companyCode,
								flexCompSchemaDataTableModel);
						i++;
						AgreementFlexCompData agreementFlexCompData = new AgreementFlexCompData();
						agreementFlexCompData.setProductGrouping(prodGroupingList.getProductGrouping());
						agreementFlexCompData.setSchemaGroup(prodGroupingList.getSchemaGroup());

						if (prodGroupingList.getProductGrouping().equals("01")) {
							if (prodGroupingList.getSchemaGroup().equals("1")) {
								for (FlexCompSchemaData flexCompData : flexCompSchemaDataTableModel) {
									ProductAnnuityGroup1 productAnnuityGroup1 = new ProductAnnuityGroup1();
									productAnnuityGroup1.setLevel(flexCompData.getLevel());
									productAnnuityGroup1.setProducerName(flexCompData.getProducerName());
									int count = 0;
									for (SchemaCellData schemaData : flexCompData.getCells()) {
										if (count == 0) {
											productAnnuityGroup1.setFYAnnuities(schemaData.getCellValue());
										} else if (count == 1) {
											productAnnuityGroup1.setRenewalAnnuities(schemaData.getCellValue());
										} else if (count == 2) {
											productAnnuityGroup1.setFYAnnuityTrails(schemaData.getCellValue());
										} else if (count == 3) {
											productAnnuityGroup1.setRenewalAnnuityTrails(schemaData.getCellValue());
										}
										count++;
									}
									productAnnuityGroup1List.add(productAnnuityGroup1);
									agreementFlexCompData.setProductAnnuityGroup1(productAnnuityGroup1List);
								}
							} else if (prodGroupingList.getSchemaGroup().equals("2")) {
								for (FlexCompSchemaData flexCompData : flexCompSchemaDataTableModel) {
									ProductAnnuityGroup2 productAnnuityGroup2 = new ProductAnnuityGroup2();
									productAnnuityGroup2.setLevel(flexCompData.getLevel());
									productAnnuityGroup2.setProducerName(flexCompData.getProducerName());
									int count = 0;
									for (SchemaCellData schemaData : flexCompData.getCells()) {
										if (count == 0) {
											productAnnuityGroup2.setFirstYear(schemaData.getCellValue());
										} else if (count == 1) {
											productAnnuityGroup2.setRenewal(schemaData.getCellValue());
										}
										count++;
									}
									productAnnuityGroup2List.add(productAnnuityGroup2);
									agreementFlexCompData.setProductAnnuityGroup2(productAnnuityGroup2List);
								}
							}
						}
						if (prodGroupingList.getProductGrouping().equals("02")) {
							if (prodGroupingList.getSchemaGroup().equals("1")) {
								for (FlexCompSchemaData flexCompData : flexCompSchemaDataTableModel) {
									ProductExecLifeGroup1 productExecLifeGroup1 = new ProductExecLifeGroup1();
									productExecLifeGroup1.setLevel(flexCompData.getLevel());
									productExecLifeGroup1.setProducerName(flexCompData.getProducerName());
									int count = 0;
									for (SchemaCellData schemaData : flexCompData.getCells()) {
										if (count == 0) {
											productExecLifeGroup1.setFirstYearTarget(schemaData.getCellValue());
										} else if (count == 1) {
											productExecLifeGroup1.setFirstYearExcess(schemaData.getCellValue());
										} else if (count == 2) {
											productExecLifeGroup1.setFYLifeTrails(schemaData.getCellValue());
										} else if (count == 3) {
											productExecLifeGroup1.setRenewalLifeTrails(schemaData.getCellValue());
										} else if (count == 4) {
											productExecLifeGroup1.setRenewal(schemaData.getCellValue());
										}
										count++;
									}
									productExecLifeGroup1List.add(productExecLifeGroup1);
									agreementFlexCompData.setProductExecLifeGroup1(productExecLifeGroup1List);
								}
							} else if (prodGroupingList.getSchemaGroup().equals("2")) {
								for (FlexCompSchemaData flexCompData : flexCompSchemaDataTableModel) {
									ProductExecLifeGroup2 productExecLifeGroup2 = new ProductExecLifeGroup2();
									productExecLifeGroup2.setLevel(flexCompData.getLevel());
									productExecLifeGroup2.setProducerName(flexCompData.getProducerName());
									int count = 0;
									for (SchemaCellData schemaData : flexCompData.getCells()) {
										if (count == 0) {
											productExecLifeGroup2.setFirstYearLife(schemaData.getCellValue());
										} else if (count == 1) {
											productExecLifeGroup2.setRenewalLife(schemaData.getCellValue());
										} else if (count == 2) {
											productExecLifeGroup2.setFYLifeTrails(schemaData.getCellValue());
										} else if (count == 3) {
											productExecLifeGroup2.setRenewalLifeTrails(schemaData.getCellValue());
										}
										count++;
									}
									productExecLifeGroup2List.add(productExecLifeGroup2);
									agreementFlexCompData.setProductExecLifeGroup2(productExecLifeGroup2List);
								}
							} else if (prodGroupingList.getSchemaGroup().equals("3")) {
								for (FlexCompSchemaData flexCompData : flexCompSchemaDataTableModel) {
									ProductExecLifeGroup3 productExecLifeGroup3 = new ProductExecLifeGroup3();
									productExecLifeGroup3.setLevel(flexCompData.getLevel());
									productExecLifeGroup3.setProducerName(flexCompData.getProducerName());
									int count = 0;
									for (SchemaCellData schemaData : flexCompData.getCells()) {
										if (count == 0) {
											productExecLifeGroup3.setFirstYear(schemaData.getCellValue());
										} else if (count == 1) {
											productExecLifeGroup3.setRenewal(schemaData.getCellValue());
										}
										count++;
									}
									productExecLifeGroup3List.add(productExecLifeGroup3);
									agreementFlexCompData.setProductExecLifeGroup3(productExecLifeGroup3List);
								}
							}
						}
						if (prodGroupingList.getProductGrouping().equals("03")) {
							if (prodGroupingList.getSchemaGroup().equals("1")) {
								for (FlexCompSchemaData flexCompData : flexCompSchemaDataTableModel) {
									ProductTermLifeGroup1 productTermLifeGroup1 = new ProductTermLifeGroup1();
									productTermLifeGroup1.setLevel(flexCompData.getLevel());
									productTermLifeGroup1.setProducerName(flexCompData.getProducerName());
									int count = 0;
									for (SchemaCellData schemaData : flexCompData.getCells()) {
										if (count == 0) {
											productTermLifeGroup1.setRenewal(schemaData.getCellValue());
										} else if (count == 1) {
											productTermLifeGroup1.setFirstYearTarget(schemaData.getCellValue());
										} else if (count == 2) {
											productTermLifeGroup1.setFYLifeTrails(schemaData.getCellValue());
										}
										count++;
									}
									productTermLifeGroup1List.add(productTermLifeGroup1);
									agreementFlexCompData.setProductTermLifeGroup1(productTermLifeGroup1List);
								}
							}
						}
						agreementFlexCompDataList.add(agreementFlexCompData);
					}
				}
				}
				producerAgreementFlexCompData.setAgreementFlexCompData(agreementFlexCompDataList);
				producerAgreementFlexCompDataList.add(producerAgreementFlexCompData);
			}
		}
		producerAgreementResource.setTerminatedAgreementFlexCompData(producerAgreementFlexCompDataList);
		return producerAgreementResource;
	}
	
	// Delete Agreement records
	@Override
	public boolean deleteActiveAgreement(RestServiceParam restParam, String companyCode, String producerId,
			String agentProfile) throws BusinessException, DataAccessException, ParseException {
		AgentCommission agentCommission = (AgentCommission) getBean("agentCommission");
		boolean status = false;
		AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
		acrHindexMod.init(restParam.getUserContext());
		acrHindexMod.setAgentId(producerId);
		acrHindexMod.setCompanyCode(companyCode);
		acrHindexMod.setRecordType("CX");
		List<AcrHindexModel> valuesBO = agreementInquiryMaintenanceService.inquireACRHINDEX(acrHindexMod,
				restParam.getUserContext());
		List<AcrHindexModel> acrHindexModelList = new ArrayList<AcrHindexModel>();
		for (int i = 0; i < valuesBO.size(); i++) {
			AcrHindexModel acrHindModel = valuesBO.get(i);

			if (acrHindModel.getTerminationDte() == null)
				try {
					acrHindModel.setTerminationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				} catch (ParseException e1) {
					e1.printStackTrace();
				}
			try {
				if (acrHindModel.getTerminationDte() == null
						|| acrHindModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))
					acrHindexModelList.add(acrHindModel);
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		if (agentProfile != null) {
			if (!acrHindexModelList.isEmpty()) {
				int found = 0;
				for (Iterator<AcrHindexModel> iterator = acrHindexModelList.iterator(); iterator.hasNext();) {
					AcrHindexModel acrHindex = (AcrHindexModel) iterator.next();
					if (agentProfile.equalsIgnoreCase(acrHindex.getAgentProfile())) {
						found = 1;
						InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
						inquiryRequest.init(restParam.getUserContext());
						inquiryRequest.setCompanyCode(companyCode);
						inquiryRequest.setAgentId(DAOUtils.getJustifiedString(producerId.trim(), 10));
						inquiryRequest.setAgentProfile(acrHindex.getAgentProfile());
						inquiryRequest.setPplusTermDate(acrHindex.getTerminationDte());
						inquiryRequest.setPplusDateKey(acrHindex.getTerminationDte());
						inquiryRequest.setStartDate(acrHindex.getEffectiveDte());
						agentCommission = (AgentCommission) agreementInquiryMaintenanceService
								.inquireAgentCommission(restParam.getServiceParam(), inquiryRequest);
						break;

					}
				}
				if (found == 0)
					throw new RestServiceException(new ErrorDetails("Agent Profile Not Found", HttpStatus.BAD_REQUEST));
			}else {
				throw new RestServiceException(new ErrorDetails("No Agreements Exist for this Producer", HttpStatus.BAD_REQUEST));
			}
		}
		try {
			ServiceParam param = restParam.getServiceParam();
			param.getUserContext().setCompanyCode(companyCode.toUpperCase());
			agreementInquiryMaintenanceService.delete(param, agentCommission);
			status = true;
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;
	}
}
