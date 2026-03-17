package com.csc.fsg.life.rest.pplus.service;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Contracts;
import com.csc.fsg.life.pplus.arch.bo.DebtManagementGroupModel;
import com.csc.fsg.life.pplus.arch.bo.Distributor_product_lineModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprAprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.service.AgentValidationService;
import com.csc.fsg.life.pplus.arch.service.AgreementInquiryMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.AgreementTemplateMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.ContractTemplateMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.DistributorProductLinesService;
import com.csc.fsg.life.pplus.arch.service.MasterRecordChangeService;
import com.csc.fsg.life.pplus.arch.service.PendingEventsService;
import com.csc.fsg.life.pplus.arch.service.ProdBalanceAdjustmentsService;
import com.csc.fsg.life.pplus.arch.service.ProdPreCalcAdjustmentsService;
import com.csc.fsg.life.pplus.arch.service.ProducerAchievementsService;
import com.csc.fsg.life.pplus.arch.service.ProducerAddService;
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationLicenseService;
import com.csc.fsg.life.pplus.arch.service.ProducerGoalsService;
import com.csc.fsg.life.pplus.arch.service.ProducerInitialService;
import com.csc.fsg.life.pplus.arch.service.ProducerInqChgDelService;
import com.csc.fsg.life.pplus.arch.service.ProducerSummaryService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.TaxIdSearchService;
import com.csc.fsg.life.pplus.office.bo.CompanyRules;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionFlexCompData;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionPlanTableOverrideData;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecordsErrorDataArea;
import com.csc.fsg.life.pplus.policy.copyobject.ValidationWarningErrorRecordsCopyObject;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplates;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatesAcrData;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAchievementArea;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAgentPlan;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAllocationArea;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalMiscellaneousDeductions;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplates;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplatesAgtList;
import com.csc.fsg.life.pplus.producer.bo.DistributorProdLineRecord;
import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalIndex;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalIndexGoalAchievementOccurs;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalRecord;
import com.csc.fsg.life.pplus.producer.bo.ProducerSummaryRecord;
import com.csc.fsg.life.pplus.producer.bo.ProducerSummaryRecordFinancialAmounts;
import com.csc.fsg.life.pplus.producer.copyobject.AgentValidationCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerSummaryRecordCopyObject;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplateContracts;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.NotFoundException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.Achievement;
import com.csc.fsg.life.rest.pplus.model.AchievementDeleteInp;
import com.csc.fsg.life.rest.pplus.model.AchievementUpdateInput;
import com.csc.fsg.life.rest.pplus.model.AdditionalEftAllocation;
import com.csc.fsg.life.rest.pplus.model.AgentValidationInputData;
import com.csc.fsg.life.rest.pplus.model.AgentValidationOutputData;
import com.csc.fsg.life.rest.pplus.model.AgentValidationResource;
import com.csc.fsg.life.rest.pplus.model.DebtManagementGroupInfo;
import com.csc.fsg.life.rest.pplus.model.DistributorInput;
import com.csc.fsg.life.rest.pplus.model.DistributorProdLine;
import com.csc.fsg.life.rest.pplus.model.Goal;
import com.csc.fsg.life.rest.pplus.model.GoalDeleteInput;
import com.csc.fsg.life.rest.pplus.model.MasterProducer;
import com.csc.fsg.life.rest.pplus.model.Producer;
import com.csc.fsg.life.rest.pplus.model.ProducerAchievementInput;
import com.csc.fsg.life.rest.pplus.model.ProducerAddInput;
import com.csc.fsg.life.rest.pplus.model.ProducerBalanceAdjustment;
import com.csc.fsg.life.rest.pplus.model.ProducerCommissionOptions;
import com.csc.fsg.life.rest.pplus.model.ProducerCommissionOptionsUpdate;
import com.csc.fsg.life.rest.pplus.model.ProducerDetailsRecord;
import com.csc.fsg.life.rest.pplus.model.ProducerFinancialRecord;
import com.csc.fsg.life.rest.pplus.model.ProducerGoalInput;
import com.csc.fsg.life.rest.pplus.model.ProducerMasterRecordChange;
import com.csc.fsg.life.rest.pplus.model.ProducerPreCalcAdjustment;
import com.csc.fsg.life.rest.pplus.model.ProducerUpdateInput;
import com.csc.fsg.life.rest.pplus.model.Template;
import com.csc.fsg.life.rest.pplus.model.TemplateAgreement;
import com.csc.fsg.life.rest.pplus.model.TemplateAgreementInput;
import com.csc.fsg.life.rest.pplus.model.TemplateAgreementOverrideData;
import com.csc.fsg.life.rest.pplus.model.TemplateContract;
import com.csc.fsg.life.rest.pplus.model.TemplateContractAgreements;
import com.csc.fsg.life.rest.pplus.model.TemplateProducer;
import com.csc.fsg.life.rest.pplus.response.DistributorLineResponse;
import com.csc.fsg.life.rest.pplus.response.MasterRecordChangeResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerAchievementResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerDetailsResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerGoalResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerResponse;
import com.csc.fsg.life.rest.pplus.response.ProducerSummaryResponse;
import com.csc.fsg.life.rest.pplus.response.TemplateAgreementResponse;
import com.csc.fsg.life.rest.pplus.response.TemplateContractResponse;
import com.csc.fsg.life.rest.pplus.response.TemplateProducerResponse;
import com.csc.fsg.life.rest.pplus.response.TemplateResponse;
import com.csc.fsg.life.rest.util.RestDateHelper;

/* Modifications: ENH1299, ENH1332, ENH1323, ENH1359 */

@Service
public class ProducerRestServiceImpl extends PPlusBaseServiceImpl implements ProducerRestService {
	@Autowired
	CoreService coreService = null;

	@Autowired
	protected ProducerSummaryService service = null;

	@Autowired
	protected TaxIdSearchService taxIdSearchService = null;

	@Autowired
	private AgentValidationService agentValidationService = null;

	@Autowired
	private DetailedSearchService detailedSearchService = null;

	@Autowired
	private AgreementInquiryMaintenanceService agreementInquiryMaintenanceService = null;

	@Autowired
	ProducerTemplateAddInitService producerTemplateAddInitService = null;

	@Autowired
	ProducerAddService producerAddService = null;
	
	@Autowired
	ProducerInitialService producerInitialService = null;
	
	@Autowired
	private ContractTemplateMaintenanceService contractTemplateService = null;
	
	@Autowired
	private ProducerTemplateMaintenanceService prodTempService = null;
	
	List<DebtManagementGroupInfo> debtManagementGroupInfo1 = new ArrayList<DebtManagementGroupInfo>();
	
	List<AgentPersonalAllocationArea>  agentPersonalAllocationAreaList = new ArrayList<AgentPersonalAllocationArea>();
	
	List<AgentPersonalAgentPlan> agentPersonalAgentPlanList = new ArrayList<AgentPersonalAgentPlan>();
	
	@Autowired
	private ProducerInqChgDelService producerInqChgDelService = null;
	
	@Autowired
	private ProdBalanceAdjustmentsService prodBalanceAdjustmentsService = null;
	
	@Autowired
	private PendingEventsService pendingEventsService = null;
	
	List<ProducerBalanceAdjustment> producerBalAdjList = new ArrayList<ProducerBalanceAdjustment>();
	
	@Autowired
	private ProdPreCalcAdjustmentsService prodPreCalcAdjustmentsService = null;
	
	List<ProducerPreCalcAdjustment> producerPreCalcList = new ArrayList<ProducerPreCalcAdjustment>();
	
	@Autowired
	private ProducerGoalsService producerGoalsService= null;
	
	@Autowired
	private ProducerAchievementsService producerAchievementsService = null;
	
	@Autowired
	private DistributorProductLinesService distributorProductLinesService = null;
	
	@Autowired
	protected MasterRecordChangeService masterservice = null;


	public ProducerSummaryResponse getProducerSummary(RestServiceParam restParam, String companyCode, String producerId)
			throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();

		InquiryRequest inquiryRequest = (InquiryRequest) coreService.getBean("inquiryRequest");
		inquiryRequest.init(userContext);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(producerId);

		ProducerSummaryRecord producerSummaryRecord = (ProducerSummaryRecordCopyObject) service
				.inquireProducerSummaryRecord(param, inquiryRequest);

		if (producerSummaryRecord == null || producerSummaryRecord.getProducerSummaryRecordFinancialAmounts() == null
				|| producerSummaryRecord.getProducerSummaryRecordFinancialAmounts().size() == 0)
			throw new NotFoundException("Producer Summary not found");

		try {
			// Product Code is required for construction of AVM keys
			userContext.setProductCode("C");

			ProducerSummaryResponse producerSummaryData = new ProducerSummaryResponse();
			producerSummaryData.setCompanyCode(producerSummaryRecord.getCompanyCode());
			producerSummaryData.setProducerId(producerSummaryRecord.getAgentId());
			List<ProducerFinancialRecord> producerFinancialRecords = new ArrayList<ProducerFinancialRecord>();

			for (ProducerSummaryRecordFinancialAmounts financialAmount : producerSummaryRecord
					.getProducerSummaryRecordFinancialAmounts()) {
				ProducerFinancialRecord producerFinancialRecord = new ProducerFinancialRecord();
				producerFinancialRecord.setFinancialAmount(financialAmount.getFinancialAmount().toString());
				producerFinancialRecord.setFinancialAmountType(financialAmount.getFinancialAmountType());
				producerFinancialRecords.add(producerFinancialRecord);
			}
			producerSummaryData.setProducerFinancialRecords(producerFinancialRecords);
			return producerSummaryData;
		} finally {
			userContext.setProductCode(null);
		}
	}

	public ProducerDetailsResponse getProducersFromTaxId(RestServiceParam restParam, String taxId)
			throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		AprModel inquiryRequest = (AprModel) coreService.getBean("aprModel");
		inquiryRequest.setMstrAgentId(taxId);
		List<AprModel> aprList = agreementInquiryMaintenanceService.selectListFromAPR(param, inquiryRequest);
		if (aprList == null || aprList == null || aprList.size() == 0)
			throw new NotFoundException("No Producers found");

		try {
			// Product Code is required for construction of AVM keys
			userContext.setProductCode("C");

			ProducerDetailsResponse producerDetailsData = new ProducerDetailsResponse();
			List<ProducerDetailsRecord> producerDetailsRecords = new ArrayList<ProducerDetailsRecord>();

			for (AprModel aprModel : aprList) {
				ProducerDetailsRecord producerDetailsRecord = new ProducerDetailsRecord();
				producerDetailsRecord.setAgencyName(aprModel.getAgencyNumber());
				producerDetailsRecord.setAgentId(aprModel.getAgentId());

				if (aprModel.getCorporateName() != null && aprModel.getCorporateName().trim().length() > 0)
					producerDetailsRecord.setAgentName(aprModel.getCorporateName());
				else
					producerDetailsRecord.setAgentName(aprModel.getFirstName() + aprModel.getLastName());
				producerDetailsRecord.setAgentStatus(aprModel.getAgentStatus());
				/* producerDetailsRecord.setAgentUserArea1(aprModel.getUserArea1()); */
				producerDetailsRecord.setCompanyCode(aprModel.getCompanyCode());
				producerDetailsRecords.add(producerDetailsRecord);
			}
			producerDetailsData.setProducerDetailsRecords(producerDetailsRecords);
			return producerDetailsData;
		} finally {
			userContext.setProductCode(null);
		}
	}
	// agent validation implementation

	public AgentValidationResource validateAgent(RestServiceParam restParam, AgentValidationInputData inputData)
			throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		AgentValidationResource response = new AgentValidationResource();
		AgentValidationCopyObject agentValidation = null;

		try {
			agentValidation = new AgentValidationCopyObject();
		} catch (Exception e) {
			throw new InternalServerErrorException(e);
		}

		if (!inputData.getCompanycode().trim().equals("")) {
			agentValidation.getAgentValidationLinkInputArea().setCompanyCode(inputData.getCompanycode());
		} else {
			throw new RestServiceException(new ErrorDetails("Please Enter  Company Code", HttpStatus.BAD_REQUEST));
		}
		if (!inputData.getResidentState().trim().equals("")) {
			agentValidation.getAgentValidationLinkInputArea().setResidentState(inputData.getResidentState());
		}
		if (!inputData.getApplictionSignedDate().trim().equals("")) {
			try {
				agentValidation.getAgentValidationLinkInputArea()
						.setApplicationDate(RestDateHelper.toDate(inputData.getApplictionSignedDate()));
			} catch (ParseException parseException) {
				throw new InternalServerErrorException(parseException.getMessage());
			}
		}
		if (!inputData.getLevel1AgentId().trim().equals("")) {
			if (isProducerExist(restParam, inputData.getCompanycode(), inputData.getLevel1AgentId().trim()))
				agentValidation.getAgentValidationLinkInputArea().setLevel1AgentId(inputData.getLevel1AgentId());
			else
				throw new RestServiceException(new ErrorDetails("APR not found", HttpStatus.BAD_REQUEST));
		} else {
			throw new RestServiceException(new ErrorDetails("Please Enter Level 1 Agent ID", HttpStatus.BAD_REQUEST));
		}
		if (!inputData.getLevel1AgentProfile().trim().equals("")) {
			agentValidation.getAgentValidationLinkInputArea().setLevel1AgentProfile(inputData.getLevel1AgentProfile());
		} else {
			throw new RestServiceException(
					new ErrorDetails("Please Enter Level 1 Agent profile", HttpStatus.BAD_REQUEST));
		}
		if (!inputData.getLevel1AgentRoleCode().trim().equals("")) {
			agentValidation.getAgentValidationLinkInputArea()
					.setLevel1AgentRoleCode(inputData.getLevel1AgentRoleCode());
		}
		if (!inputData.getStatutaryCompanyCode().trim().equals("")) {
			agentValidation.getAgentValidationLinkInputArea()
					.setStatutoryCompanyCode(inputData.getStatutaryCompanyCode());
		}
		if (!inputData.getEffectiveDate().trim().equals("")) {
			try {
				agentValidation.getAgentValidationLinkInputArea()
						.setEffectiveDate(RestDateHelper.toDate(inputData.getEffectiveDate()));
			} catch (ParseException parseException) {
				throw new RestServiceException(new ErrorDetails("Invalid Date Format", HttpStatus.BAD_REQUEST));
			}
		}
		if (!inputData.getPolicyEffectiveDate().trim().equals("")) {
			try {
				agentValidation.getAgentValidationLinkInputArea()
						.setPolicyEffectiveDate(RestDateHelper.toDate(inputData.getPolicyEffectiveDate()));
			} catch (ParseException parseException) {
				throw new RestServiceException(new ErrorDetails("Invalid Date Format", HttpStatus.BAD_REQUEST));
			}
		} else {
			throw new RestServiceException(
					new ErrorDetails("Please Enter Policy Effective Date", HttpStatus.BAD_REQUEST));
		}
		if (!inputData.getCoveragePlanCode().trim().equals("")) {
			agentValidation.getAgentValidationLinkInputArea().setCoveragePlanCode(inputData.getCoveragePlanCode());
		}
		if (!inputData.getIssueState().trim().equals("")) {
			agentValidation.getAgentValidationLinkInputArea().setStateCode(inputData.getIssueState());
		}
		if (!inputData.getProductCode().trim().equals("")) {
			agentValidation.getAgentValidationLinkInputArea().setProductCode(inputData.getProductCode());
		}
		else if(inputData.getProductCode().trim().length()==0) {
			agentValidation.getAgentValidationLinkInputArea().setProductCode("**");	
		}
		if (!inputData.getApplicationSignedState().trim().equals("")) {
			agentValidation.getAgentValidationLinkInputArea().setPcrApplnState(inputData.getApplicationSignedState());
		} else {
			agentValidation.getAgentValidationLinkInputArea().setPcrApplnState(inputData.getIssueState());
		}
		if (!inputData.getDeliveryState().trim().equals("")) {
			agentValidation.getAgentValidationLinkInputArea().setPcrDeliveryState(inputData.getDeliveryState());
		} else {
			agentValidation.getAgentValidationLinkInputArea().setPcrDeliveryState(inputData.getIssueState());
		}
		if (!inputData.getIssueCounty().trim().equals("")) {
			agentValidation.getAgentValidationLinkInputArea().setIssueCounty(inputData.getIssueCounty());
		}

		agentValidation.getAgentValidationLinkInputArea().setTrxCode("EA");

		ValidationWarningErrorRecordsCopyObject agentObjList = (ValidationWarningErrorRecordsCopyObject) agentValidationService
				.agentValidation(param, agentValidation);

		List<AgentValidationOutputData> agentsValidatingOutputDataModelList = buildOutPutObject(
				agentObjList.getValidationWarningErrorRecordsErrorDataArea());

		if (agentsValidatingOutputDataModelList != null) {
			if (agentObjList.getErrorWarningProcessInd().trim().equalsIgnoreCase("W")
					|| agentObjList.getErrorWarningProcessInd().trim().equals(""))
				response.setErrorWarningProcessInd("PASS");
			else if (agentObjList.getErrorWarningProcessInd().trim().equalsIgnoreCase("E"))
				response.setErrorWarningProcessInd("FAIL");

			if (inputData.getPolicyNumber() != null && !inputData.getPolicyNumber().trim().equals(""))
				response.setPolicyNumber(inputData.getPolicyNumber());
			else
				response.setPolicyNumber("");
			response.setAgentsValidatingOutputDataModelList(agentsValidatingOutputDataModelList);

			return response;
		}

		return null;
	}

	private boolean isProducerExist(RestServiceParam restParam, String companycode, String producerId)
			throws DataAccessException, BusinessException {
		AprModel request = (AprModel) getBean("aprModel");
		request.setCompanyCode(companycode);
		request.setAgentId(DAOUtils.getJustifiedString(producerId.trim().toUpperCase(), 10));
		AprModel aprResult = null;
		aprResult = detailedSearchService.inquireAPRByCompanyCodeAgentId(request, restParam.getUserContext());
		if (aprResult == null || aprResult.getMstrAgentId() == null) {
			return false;
		}
		return true;
	}

	List<AgentValidationOutputData> buildOutPutObject(List<ValidationWarningErrorRecordsErrorDataArea> list) {
		List<AgentValidationOutputData> agentsValidatingOutputDataModel = new ArrayList<AgentValidationOutputData>();
		if (list != null) {
			for (ValidationWarningErrorRecordsErrorDataArea validationWarningErrorRecordsErrorDataArea : list) {
				AgentValidationOutputData agtValidatingOutputDataModel = new AgentValidationOutputData();
				agtValidatingOutputDataModel
						.setCompanyCode(validationWarningErrorRecordsErrorDataArea.getCompanyCode());
				agtValidatingOutputDataModel.setApptLoa(validationWarningErrorRecordsErrorDataArea.getApptLoa());
				agtValidatingOutputDataModel.setCountyCode(validationWarningErrorRecordsErrorDataArea.getCountyCode());
				agtValidatingOutputDataModel.setErrorCode(validationWarningErrorRecordsErrorDataArea.getErrorCode());
				agtValidatingOutputDataModel
						.setErrorMessage(validationWarningErrorRecordsErrorDataArea.getErrorDescription());
				agtValidatingOutputDataModel
						.setFinraSeriesCode(validationWarningErrorRecordsErrorDataArea.getFinraSeriesCode());
				agtValidatingOutputDataModel.setLevel(validationWarningErrorRecordsErrorDataArea.getHierarchyLevel());
				agtValidatingOutputDataModel
						.setLevel1ProducerId(validationWarningErrorRecordsErrorDataArea.getLevel1AgentId());
				agtValidatingOutputDataModel
						.setLevel1Profile(validationWarningErrorRecordsErrorDataArea.getLevel1AgentProfile());
				agtValidatingOutputDataModel
						.setLevel1RoleCode(validationWarningErrorRecordsErrorDataArea.getLevel1AgentRoleCd());
				agtValidatingOutputDataModel.setLicLoa(validationWarningErrorRecordsErrorDataArea.getLicenseLoa());
				/*
				 * agtValidatingOutputDataModel.setPolicyNumber(
				 * validationWarningErrorRecordsErrorDataArea.getPolicyNumber());
				 */
				agtValidatingOutputDataModel
						.setProducerGroup(validationWarningErrorRecordsErrorDataArea.getProducerGroup());
				agtValidatingOutputDataModel.setProducerId(validationWarningErrorRecordsErrorDataArea.getAgentId());
				agtValidatingOutputDataModel
						.setProductTraining(validationWarningErrorRecordsErrorDataArea.getProductTraining());
				agtValidatingOutputDataModel.setProfile(validationWarningErrorRecordsErrorDataArea.getAgentProfile());
				agtValidatingOutputDataModel.setState(validationWarningErrorRecordsErrorDataArea.getStateCode());
				agtValidatingOutputDataModel
						.setValidationDate(validationWarningErrorRecordsErrorDataArea.getValidationDate());
				agentsValidatingOutputDataModel.add(agtValidatingOutputDataModel);
			}
			// agentsValidatingOutputDataModel.add("ErrorWarningProcessInd:"+errorWarningProcessInd);
		} else
			agentsValidatingOutputDataModel = null;

		return agentsValidatingOutputDataModel;
	}

	public void verifyProducer(RestServiceParam restParam, String companyCode, String producerId, String taxId)
			throws BusinessException {
		if (validateCompanyCode(companyCode)) {
			AprModel request = (AprModel) getBean("aprModel");
			request.setCompanyCode(companyCode);
			request.setAgentId(DAOUtils.getJustifiedString(producerId.trim().toUpperCase(), 10));
			AprModel aprResult = null;
			aprResult = detailedSearchService.inquireAPRByCompanyCodeAgentId(request, restParam.getUserContext());

			if (aprResult == null || aprResult.getMstrAgentId() == null
					|| !aprResult.getMstrAgentId().substring(5, 9).trim().equalsIgnoreCase(taxId.trim())) {

				throw new RestServiceException(
						new ErrorDetails("Producer Verification Failed", HttpStatus.BAD_REQUEST));
			}
		} else {
			throw new RestServiceException(new ErrorDetails("Producer Verification Failed", HttpStatus.BAD_REQUEST));
		}

	}

	private boolean validateCompanyCode(String companyCode) {
		if (companyCode != null && companyCode.length() > 3)
			return false;
		return true;
	}

	public ProducerResponse getProducerDetails(RestServiceParam restParam, String companyCode, String producerId)
			throws ServiceManagerException, BusinessException {
		ProducerResponse producerResponse = inquireProducer(restParam, companyCode, producerId);
		return producerResponse;
	}

	/**
	 * Method to inquire the producer data
	 */
	private ProducerResponse inquireProducer(RestServiceParam restParam, String companyCode, String agentId)
			throws ServiceManagerException, BusinessException {

		ProducerResponse producerResponse = null;

		AgentPersonal agentPersonal = (AgentPersonal) getAgentPersonalInfo(restParam, companyCode, agentId);
		if (agentPersonal != null)
			producerResponse = buildData(agentPersonal);
		else
			throw new NotFoundException("Producer Details not found");

		return producerResponse;
	}

	private ProducerResponse buildData(AgentPersonal agentPersonalModel) {
		ProducerResponse producerResponse = new ProducerResponse();
		Producer producer = new Producer();
		producer.setSocialSecurityNumber(agentPersonalModel.getTaxNumber());
		producer.setCompanyCode(agentPersonalModel.getCompanyCode());
		producer.setProducerId(agentPersonalModel.getAgentId());
		producer.setEffectiveDate(agentPersonalModel.getEffectiveDate());
		producer.setTerminationDate(agentPersonalModel.getTerminationDate());
		producer.setLastChangeOperator(agentPersonalModel.getLastChangeOperator());
		producer.setLastChangeDate(agentPersonalModel.getLastChangeDate());
		producer.setStatusLastChangeDate(agentPersonalModel.getLastStatusChangeDate());
		producer.setInactiveBeginDate(agentPersonalModel.getInactiveBeginDate());
		producer.setInactiveEndDate(agentPersonalModel.getInactiveEndDate());
		producer.setStatus(agentPersonalModel.getAgentStatus());
		// producer.setTaxNumber(agentPersonalModel.getTaxNumber());
		producer.setInactiveStatus(agentPersonalModel.getInactiveReasonCode());
		producer.setTerminationReason(agentPersonalModel.getTerminationReasonCode());
		producer.setLastName(agentPersonalModel.getLastName());
		producer.setFirstName(agentPersonalModel.getFirstName());
		producer.setPrefix(agentPersonalModel.getNamePrefix());
		producer.setSuffix(agentPersonalModel.getNameSuffix());
		producer.setGender(agentPersonalModel.getSexCode());
		producer.setBirthDate(agentPersonalModel.getBirthDate());
		producer.setCorporateName(agentPersonalModel.getCorporateName());
		producer.setOffice(agentPersonalModel.getAgencyNumber());
		producer.setMaximumAdvanceBal(agentPersonalModel.getMaximumAdvanceBalance());
		producer.setProtectedCommissionLimit(agentPersonalModel.getProtectedCommissionLimit());
		producer.setUserArea1(agentPersonalModel.getUserArea1());
		producer.setUserArea2(agentPersonalModel.getUserArea2());
		producer.setNetCommissionInd(agentPersonalModel.getNetCommissionInd());
		producer.setNetCommissionEligibleDate(agentPersonalModel.getNetCommEligibilityDate());
		producer.setSsnVerified(agentPersonalModel.getSsnVerifyInd());
		producer.setMiddleName(agentPersonalModel.getMiddleName());
		producer.setEoPolicyNumber(agentPersonalModel.getEoPolicyNumber());
		producer.setEoEffectiveDate(agentPersonalModel.getEoEffectiveDate());
		producer.setEoEndDate(agentPersonalModel.getEoEndDate());
		producer.setIsTheTaxidEligibleForPayOnDemand(agentPersonalModel.getMprPodEligibility());
		producer.setEmployeeInd(agentPersonalModel.getEmployeeInd());
		producer.setCrdNumberLabel(agentPersonalModel.getCrdNumber());
		producer.setTimeStamp(agentPersonalModel.getTimeStamp());
		producer.setHoldingCompensation(agentPersonalModel.getHoldCode());
		producer.setAdvanceIntersetRate(agentPersonalModel.getAdvanceInterestRateCode());
		// producer.setAdvanceRateCode(agentPersonalModel.getInterestRateCode1());
		producer.setMinimumCheckOverride(agentPersonalModel.getMinCheckOverride());
		producer.setTemplateId(agentPersonalModel.getTemplateId());
		producer.setPayNameCode(agentPersonalModel.getPayNameCode());
		producer.setNationalProducerNumber(agentPersonalModel.getNationalProdNo());
		producer.setCorporateTaxId(agentPersonalModel.getCorpTaxNumber());
		producer.setExcludeThisProducerIdFormPayonDemand(agentPersonalModel.getPodExclusion());
		producer.setNickName(agentPersonalModel.getMprNickName());
		producer.setSpouseName(agentPersonalModel.getMprSpouseName());
		producer.setTcc(agentPersonalModel.getMasterCompanyCode());
		producer.setProducerType(agentPersonalModel.getAgentType());
		producer.setDealerId(agentPersonalModel.getBrkDealerIdInd());
		producer.setRegion(agentPersonalModel.getRegionCode());
		producer.setAssignments(agentPersonalModel.getPayeeInd());
		if (agentPersonalModel.getAgentPersonalAgentPlan().size() > 0) {
			producer.setProductName(agentPersonalModel.getAgentPersonalAgentPlan().get(0).getPlanCode());
			producer.setCommOption1(agentPersonalModel.getAgentPersonalAgentPlan().get(0).getCommissionOptInd1());
			producer.setCommOption2(agentPersonalModel.getAgentPersonalAgentPlan().get(0).getCommissionOptInd2());
			producer.setCommOption3(agentPersonalModel.getAgentPersonalAgentPlan().get(0).getCommissionOptInd3());
			producer.setCommOption4(agentPersonalModel.getAgentPersonalAgentPlan().get(0).getCommissionOptInd4());
			producer.setCommOption5(agentPersonalModel.getAgentPersonalAgentPlan().get(0).getCommissionOptInd5());
			producer.setCommOption6(agentPersonalModel.getAgentPersonalAgentPlan().get(0).getCommissionOptInd6());
		} else {
			producer.setProductName("");
			producer.setCommOption1("");
			producer.setCommOption2("");
			producer.setCommOption3("");
			producer.setCommOption4("");
			producer.setCommOption5("");
			producer.setCommOption6("");
		}
		producerResponse.setProducerData(producer);
		return producerResponse;
	}

	/**
	 * Get the Producer Information.
	 */
	public AgentPersonal getAgentPersonalInfo(RestServiceParam restParam, String companyCode, String agentId)
			throws ServiceManagerException, BusinessException {

		AgentPersonal agentPersonal = null;
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(restParam.getUserContext());

		if (companyCode != null && agentId != null) {
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));
			agentPersonal = (AgentPersonal) producerTemplateAddInitService.inquireAgent(restParam.getServiceParam(),
					inquiryRequest);
		} else {
			agentPersonal = (AgentPersonal) getBean("agentPersonal");
			agentPersonal.init(restParam.getUserContext());
		}
		return agentPersonal;
	}

	@Override
	public String addProducer(RestServiceParam restParam, ProducerAddInput producer) throws BusinessException {
		String producerId = null;
		AgentPersonal agentPersonal = (AgentPersonal) getBean("agentPersonal");
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		validate(restParam, producer);
		agentPersonal = buildInputData(restParam, producer);

		if (producer.getExcludeThisProducerIdFromDebtManagement().equalsIgnoreCase("Y"))
			agentPersonal.setDebtMgmtGroupInd("Y");
		else
			agentPersonal.setDebtMgmtGroupInd("N");

		if (!agentPersonal.getHoldCode().trim().equals("") && !agentPersonal.getHoldCode().equals("N")
				&& agentPersonal.getDebtMgmtGroupNum() != 0) {
			agentPersonal.setDebtMgmtGroupNum(0L);
			agentPersonal.setDebtMgmtGroupInd("Y");
		}

		inquiryRequest.setCompanyCode(agentPersonal.getCompanyCode());
		inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(agentPersonal.getAgencyNumber().trim(), 6));

		/*
		 * try { AgencyCB officeBO = (AgencyCB)
		 * producerAddService.inquireOffice(restParam.getServiceParam(),
		 * inquiryRequest); } catch (BusinessException be) { String messKey =
		 * be.getMessages().get(0).getCode().substring(0, 4); if (messKey == null ||
		 * !messKey.equalsIgnoreCase("C309")) throw new NotFoundException(messKey);
		 * 
		 * if (messKey != null && messKey.equalsIgnoreCase("C309")) { throw new
		 * NotFoundException("Office Id does not exist"); } }
		 */
		try {
			restParam.getUserContext().setCompanyCode(producer.getCompanyCode().toUpperCase());
			agentPersonal.setAgentStatus("A");
			producerAddService.add(restParam.getServiceParam(), agentPersonal);
			producerId = agentPersonal.getAgentId();
			if (producer.getTemplateId() != null || !producer.getTemplateId().equalsIgnoreCase("")) {
				//validateForTemplateData(restParam, producer, agentPersonal);
				buildInputContractTemplateData(restParam, producer, agentPersonal);
			}
			
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return producerId;

	}

	private void validate(RestServiceParam restParam, ProducerAddInput producerInput) {
		if (producerInput.getAction().trim().equals(""))
			throw new RestServiceException(new ErrorDetails("Missing value in the field Action ", HttpStatus.BAD_REQUEST));
		else if (!(producerInput.getAction().equalsIgnoreCase("Y") || producerInput.getAction().equalsIgnoreCase("N"))) {
			throw new RestServiceException(new ErrorDetails("Invalid value in the field Action", HttpStatus.BAD_REQUEST));
		}
		
		if (producerInput.getCompanyCode().trim().equals(""))
			throw new NotFoundException("Missing value in the field Company Code ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentTemplate.class, "companyCode",
				producerInput.getCompanyCode())) {
			throw new RestServiceException(new ErrorDetails("Invalid Company Code ", HttpStatus.BAD_REQUEST));
		}
		
		if (producerInput.getTaxId() == null || producerInput.getTaxId().trim().equals(""))
			throw new RestServiceException(new ErrorDetails("Missing value in the field Tax Id ", HttpStatus.BAD_REQUEST));
		
		if (producerInput.getEffectiveDate().trim().equals(""))
			throw new NotFoundException("Missing value in the field Effective Date");
		if (producerInput.getGender().trim().equals(""))
			throw new NotFoundException("Missing value in the field Gender ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonal.class, "SexCode",
				producerInput.getGender())) {
			throw new RestServiceException(new ErrorDetails("Invalid Gender Code ", HttpStatus.BAD_REQUEST));
		} else if ((producerInput.getGender().equalsIgnoreCase("M") || producerInput.getGender().equalsIgnoreCase("F"))
				&& (producerInput.getPayNameCode().equalsIgnoreCase("I"))
				&& (producerInput.getLastName().trim().equals(""))) {
			throw new NotFoundException("Please enter the Last Name ");
		} else if ((producerInput.getGender().equalsIgnoreCase("M") || producerInput.getGender().equalsIgnoreCase("F"))
				&& (producerInput.getPayNameCode().equalsIgnoreCase("C"))) {
			throw new NotFoundException("Sex/Pay Code/Name mismatch");
		} else if ((producerInput.getGender().equalsIgnoreCase("M") || producerInput.getGender().equalsIgnoreCase("F"))
				&& (producerInput.getPayNameCode().equalsIgnoreCase("N")
						&& producerInput.getCorporateName().trim().equals(""))) {
			throw new NotFoundException("Please Enter Corporate Name");
		} else if (producerInput.getGender().equalsIgnoreCase("E")
				&& producerInput.getPayNameCode().equalsIgnoreCase("C")
				&& producerInput.getCorporateName().trim().equals("")) {
			throw new NotFoundException("Please Enter Corporate Name");
		} else if (producerInput.getGender().equalsIgnoreCase("E")
				&& (producerInput.getPayNameCode().equalsIgnoreCase("I")
						|| producerInput.getPayNameCode().equalsIgnoreCase("N"))) {
			throw new NotFoundException("Sex/Pay Code/Name mismatch ");
		}
		if (producerInput.getPayNameCode().trim().equals(""))
			throw new NotFoundException("Missing value in the field PayNameCode ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonal.class, "mprPayNameCode",
				producerInput.getPayNameCode())) {
			throw new RestServiceException(new ErrorDetails("Invalid PayName Code", HttpStatus.BAD_REQUEST));
		}
		if (producerInput.getProducertype().trim().equals(""))
			throw new NotFoundException("Missing value in the field Producer Type ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonal.class, "AgentType",
				producerInput.getProducertype())) {
			throw new RestServiceException(new ErrorDetails("Invalid Producer Type", HttpStatus.BAD_REQUEST));
		}
		if (producerInput.getOffice().trim().equals(""))
			throw new NotFoundException("Missing value in the field Office ");

		if (producerInput.getRegion().trim().equals(""))
			throw new NotFoundException("Missing value in the field Region ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonal.class, "RegionCode",
				producerInput.getRegion())) {
			throw new RestServiceException(new ErrorDetails("Invalid Region Code", HttpStatus.BAD_REQUEST));
		}

		if (producerInput.getAddressInfo().getLine1().trim().equals(""))
			throw new NotFoundException("Missing value in the field Line1 ");
		if (producerInput.getAddressInfo().getPostalCode().trim().equals(""))
			throw new NotFoundException("Missing value in the field Zip/PostalCode ");
		if (producerInput.getAddressInfo().getCity().trim().equals(""))
			throw new NotFoundException("Missing value in the field City ");
		if (producerInput.getAddressInfo().getState().trim().equals(""))
			throw new NotFoundException("Missing value in the field State ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonal.class, "StateCode",
				producerInput.getAddressInfo().getState())) {
			throw new RestServiceException(new ErrorDetails("Invalid State Code", HttpStatus.BAD_REQUEST));
		}

		if (producerInput.getAddressInfo().getCountryCode().trim().equals(""))
			throw new NotFoundException("Missing value in the field Country Code ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonal.class, "CountryCode",
				producerInput.getAddressInfo().getCountryCode())) {
			throw new RestServiceException(new ErrorDetails("Invalid Country Code", HttpStatus.BAD_REQUEST));
		}
		
		if (producerInput.getPaymentInfo().getPaymentMethod().equalsIgnoreCase("E")) {
			if (producerInput.getPaymentInfo().getRoutingNumber() != null
					&& producerInput.getPaymentInfo().getRoutingNumber().trim().length() > 0) {
				if ((producerInput.getPaymentInfo().getRoutingNumber().length() != 9)
						|| (!producerInput.getPaymentInfo().getRoutingNumber().matches("[0-9]+"))) {
					throw new RestServiceException(
							new ErrorDetails("Please enter 9 digit valid Routing Number", HttpStatus.BAD_REQUEST));
				} 
			}
		}
			
		if (!producerInput.getPaymentInfo().getPaymentAccount().trim().equals("")
				&& !validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAllocationArea.class,
						"eftAccountType", producerInput.getPaymentInfo().getPaymentAccount())) {
			throw new RestServiceException(new ErrorDetails("Invalid Payment Account", HttpStatus.BAD_REQUEST));
		}

		if (producerInput.getPaymentInfo().getPaymentMethod().trim().equals(""))
			throw new NotFoundException("Missing value in the field Payment Method ");
		else if (producerInput.getPaymentInfo().getPaymentMethod().equalsIgnoreCase("E")
				&& ((producerInput.getPaymentInfo().getPaymentAccount().trim().equals(""))
				|| (producerInput.getPaymentInfo().getAccountNumber().trim().equals(""))
				|| (producerInput.getPaymentInfo().getRoutingNumber().trim().equals(""))))
			throw new NotFoundException("Please Enter Payment Account, Routing Number And Account Number ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalPayInformation.class,
				"paymentMethod", producerInput.getPaymentInfo().getPaymentMethod())) {
			throw new RestServiceException(new ErrorDetails("Invalid Payment Method", HttpStatus.BAD_REQUEST));
		} else if (!producerInput.getPaymentInfo().getPaymentMethod().equalsIgnoreCase("E")) {
			if (producerInput.getPaymentInfo().getRoutingNumber().trim().length() > 0
					|| !producerInput.getPaymentInfo().getAccountNumber().trim().equals(""))
				throw new RestServiceException(new ErrorDetails(
						"Payment Method must be Electronic Fund If Account, Account Type and/or Routing Number is entered",
						HttpStatus.BAD_REQUEST));
		}
		
		if (producerInput.getPaymentInfo().getStatementMethod().trim().equals(""))
			throw new NotFoundException("Missing value in the field Statement Method ");
		else if (!(producerInput.getPaymentInfo().getStatementMethod().equalsIgnoreCase("E")||
				 producerInput.getPaymentInfo().getStatementMethod().equalsIgnoreCase("N")||
				 producerInput.getPaymentInfo().getStatementMethod().equalsIgnoreCase("P"))) {
			throw new RestServiceException(new ErrorDetails("Invalid Statement Method", HttpStatus.BAD_REQUEST));
		}

		if (producerInput.getPaymentInfo().getPaymentFrequency().trim().equals(""))
			throw new NotFoundException("Missing value in the field Payment Frequency ");
		else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalMiscellaneousDeductions.class,
				"FrequencyCode", producerInput.getPaymentInfo().getPaymentFrequency())) {
			throw new RestServiceException(new ErrorDetails("Invalid Payment Frequency", HttpStatus.BAD_REQUEST));
		}
		
		if (producerInput.getPaymentInfo().getStatus().equals("")
				&& producerInput.getPaymentInfo().getPaymentMethod().equalsIgnoreCase("E"))
			throw new NotFoundException("EFT status should not be blank when payment method is Electronic Funds ");
		else if (!producerInput.getPaymentInfo().getStatus().trim().equals("")
				&& !validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAllocationArea.class,
						"eftStatus", producerInput.getPaymentInfo().getStatus())) {
			throw new RestServiceException(new ErrorDetails("Invalid Status ", HttpStatus.BAD_REQUEST));
		}
		if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonal.class, "advanceInterestRateCode",
				producerInput.getMiscellaneousInfo().getAdvanceIntersetRate())
				&& (!producerInput.getMiscellaneousInfo().getAdvanceIntersetRate().trim().equals(""))) {
			throw new RestServiceException(
					new ErrorDetails("Invalid Advance Interest Rate Code ", HttpStatus.BAD_REQUEST));
		}
		if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonal.class, "holdCode",
				producerInput.getMiscellaneousInfo().getHoldingCompensation())
				&& (!producerInput.getMiscellaneousInfo().getHoldingCompensation().trim().equals(""))) {
			throw new RestServiceException(
					new ErrorDetails("Invalid Holding Compensation  Code ", HttpStatus.BAD_REQUEST));
		}
		
		if (!(producerInput.getMiscellaneousInfo().getEligibleForNetCommission().equalsIgnoreCase("Y")
				|| producerInput.getMiscellaneousInfo().getEligibleForNetCommission().equalsIgnoreCase("N")
				|| producerInput.getMiscellaneousInfo().getEligibleForNetCommission().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails(
					"Invalid Net Commission Ind ", HttpStatus.BAD_REQUEST));
		} else if (producerInput.getMiscellaneousInfo().getEligibleForNetCommission().equalsIgnoreCase("Y")
				&& producerInput.getMiscellaneousInfo().getNetCommissionDate().trim().equals("")) {
			throw new RestServiceException(new ErrorDetails(
					"Net Commission Date is Required if Net Commission Ind is Y ", HttpStatus.BAD_REQUEST));
		}
		
		if (!(producerInput.getMiscellaneousInfo().getEmployeeInd().equalsIgnoreCase("Y")
				|| producerInput.getMiscellaneousInfo().getEmployeeInd().equalsIgnoreCase("N")
				|| producerInput.getMiscellaneousInfo().getEmployeeInd().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails(
					"Invalid Employee Ind ", HttpStatus.BAD_REQUEST));
		}
	}

	private AgentPersonal buildInputData(RestServiceParam param, ProducerAddInput producerInput) 
			throws BusinessException {
		AgentPersonal agentPersonal = (AgentPersonal) getBean("agentPersonal");
		AgentPersonalAllocationArea agentPersonalAllocationArea = (AgentPersonalAllocationArea) getBean(
				"agentPersonalAllocationArea");
		AgentPersonalPayInformation payInformation = (AgentPersonalPayInformation) getBean(
				"agentPersonalPayInformation");
		// payInformation.setProductType("");
		agentPersonalAllocationArea.setEftPriorityNumber(10L);
		agentPersonalAllocationArea.setAllocationType("D");
		agentPersonalAllocationArea.setAllocationAmount(0.00);
		agentPersonalAllocationArea.setAccountNum(producerInput.getPaymentInfo().getAccountNumber());
		agentPersonalAllocationArea.setEftStatus(producerInput.getPaymentInfo().getStatus());
		agentPersonalAllocationArea.setTransRouteNum(producerInput.getPaymentInfo().getRoutingNumber());
		agentPersonalAllocationArea.setEftAccountType(producerInput.getPaymentInfo().getPaymentAccount());
		agentPersonal.getAgentPersonalAllocationArea().clear();
		agentPersonal.getAgentPersonalAllocationArea().add(agentPersonalAllocationArea);
		payInformation.setPaymentMethod(producerInput.getPaymentInfo().getPaymentMethod());
		payInformation.setStatementMethod(producerInput.getPaymentInfo().getStatementMethod());
		payInformation.setFrequencyCode(producerInput.getPaymentInfo().getPaymentFrequency());
		agentPersonal.getAgentPersonalPayInformation().clear();
		agentPersonal.getAgentPersonalPayInformation().add(payInformation);
		if (producerInput.getPaymentInfo().getPaymentMethod().equalsIgnoreCase("E")) {
			agentPersonalAllocationAreaList.clear();
			buildEFTAllocation(producerInput, param);
			if (agentPersonalAllocationAreaList.size() > 0) {
				for (AgentPersonalAllocationArea model : agentPersonalAllocationAreaList) {
					agentPersonal.getAgentPersonalAllocationArea().add(model);
				}
			}
		}
			
		agentPersonal.setMasterAgentId(producerInput.getTaxId());
		if (producerInput.getGender().equalsIgnoreCase("E"))
			agentPersonal.setCorpTaxNumber(producerInput.getTaxId());
		else if (producerInput.getGender().equalsIgnoreCase("M") || producerInput.getGender().equalsIgnoreCase("F"))
			agentPersonal.setTaxNumber(producerInput.getTaxId());
		agentPersonal.setTemplateId(producerInput.getTemplateId());
		agentPersonal.setTemplateInd("N");
		agentPersonal.setCompanyCode(producerInput.getCompanyCode());

		if (producerInput.getAction().equalsIgnoreCase("Y"))
			agentPersonal = autoGenerateAgentId(param, agentPersonal);
		else
			agentPersonal.setAgentId(producerInput.getProducerId());

		try {
			agentPersonal.setEffectiveDate(RestDateHelper.toDate(producerInput.getEffectiveDate()));
		} catch (ParseException pex) {
			throw new RestServiceException(new ErrorDetails(
					"Please enter a valid  date  format in the field Effective Date", HttpStatus.BAD_REQUEST));
		}
		if (!compareDate(producerInput.getEffectiveDate())) {
			throw new RestServiceException(
					new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
		}

		agentPersonal.setSexCode(producerInput.getGender());
		agentPersonal.setPayNameCode(producerInput.getPayNameCode());
		agentPersonal.setAgentType(producerInput.getProducertype());
		agentPersonal.setNationalProdNo(producerInput.getNationalProducerNumber());
		agentPersonal.setSsnVerifyInd(producerInput.getSsnVerified());
		agentPersonal.setCrdNumber(producerInput.getCrd());
		if ((producerInput.getGender().equalsIgnoreCase("E") && producerInput.getPayNameCode().equalsIgnoreCase("C"))
				|| ((producerInput.getGender().equalsIgnoreCase("F") || producerInput.getGender().equalsIgnoreCase("M"))
						&& producerInput.getPayNameCode().equalsIgnoreCase("N"))) {
			agentPersonal.setNamePrefix("");
			agentPersonal.setFirstName("");
			agentPersonal.setMiddleName("");
			agentPersonal.setLastName("");
			agentPersonal.setNameSuffix("");
			agentPersonal.setMprNickName("");
			agentPersonal.setMprSpouseName("");
			agentPersonal.setCorporateName(producerInput.getCorporateName());
		} else if ((producerInput.getGender().equalsIgnoreCase("E")
				&& (producerInput.getPayNameCode().equalsIgnoreCase("I")
						|| producerInput.getPayNameCode().equalsIgnoreCase("N")))
				|| ((producerInput.getGender().equalsIgnoreCase("F") || producerInput.getGender().equalsIgnoreCase("M"))
						&& producerInput.getPayNameCode().equalsIgnoreCase("C"))) {
			agentPersonal.setNamePrefix("");
			agentPersonal.setFirstName("");
			agentPersonal.setMiddleName("");
			agentPersonal.setLastName("");
			agentPersonal.setNameSuffix("");
			agentPersonal.setMprNickName("");
			agentPersonal.setMprSpouseName("");
			agentPersonal.setCorporateName("");
		} else if ((producerInput.getGender().equalsIgnoreCase("F") || producerInput.getGender().equalsIgnoreCase("M"))
				&& producerInput.getPayNameCode().equalsIgnoreCase("I")) {
			agentPersonal.setNamePrefix(producerInput.getPrefix());
			agentPersonal.setFirstName(producerInput.getFirstName());
			agentPersonal.setMiddleName(producerInput.getMiddelName());
			agentPersonal.setLastName(producerInput.getLastName());
			agentPersonal.setNameSuffix(producerInput.getSuffix());
			agentPersonal.setMprNickName(producerInput.getNickName());
			agentPersonal.setMprSpouseName(producerInput.getSpouseName());
			agentPersonal.setCorporateName("");
		}
		agentPersonal.setMprPayNameCode(producerInput.getPayNameCode());
		agentPersonal.setAgencyNumber(producerInput.getOffice());
		if (!producerInput.getBirthDate().trim().equals("")) {
			try {
				agentPersonal.setBirthDate(RestDateHelper.toDate(producerInput.getBirthDate()));
			} catch (ParseException pex) {
				throw new RestServiceException(new ErrorDetails(
						"Please enter a valid  date  format in the field  Birth Date", HttpStatus.BAD_REQUEST));
			}
			if (!compareDate(producerInput.getBirthDate())) {
				throw new RestServiceException(
						new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
			}
		}
		
		agentPersonal.setOverCtrNumber(producerInput.getDealerId());
		agentPersonal.setMprPodEligibility(producerInput.getIsTheTaxidEligibleForPayOnDemand());
		agentPersonal.setPodExclusion(producerInput.getExcludeThisProducerIdFromPayonDemand());
		agentPersonal.setAddressLine1(producerInput.getAddressInfo().getLine1());
		agentPersonal.setAddressLine2(producerInput.getAddressInfo().getLine2());
		agentPersonal.setAddressLine3(producerInput.getAddressInfo().getLine3());
		agentPersonal.setAddressLine4(producerInput.getAddressInfo().getLine4());
		agentPersonal.setZipPostalCode(producerInput.getAddressInfo().getPostalCode());
		agentPersonal.setCityCode(producerInput.getAddressInfo().getCity());
		agentPersonal.setStateCode(producerInput.getAddressInfo().getState());
		agentPersonal.setCountryCode(producerInput.getAddressInfo().getCountryCode());
		agentPersonal.setAgentStatus(producerInput.getPaymentInfo().getStatus());
		agentPersonal.setMaximumAdvanceBalance(producerInput.getMiscellaneousInfo().getMaximumAdvanceBalance());
		agentPersonal.setAdvanceInterestRateCode(producerInput.getMiscellaneousInfo().getAdvanceIntersetRate());
		agentPersonal.setNetCommissionInd(producerInput.getMiscellaneousInfo().getEligibleForNetCommission());
		if (producerInput.getMiscellaneousInfo().getEligibleForNetCommission().equalsIgnoreCase("Y")) {
			try {
				agentPersonal.setNetCommEligibilityDate(
						RestDateHelper.toDate(producerInput.getMiscellaneousInfo().getNetCommissionDate()));
			} catch (ParseException pex) {
				throw new RestServiceException(new ErrorDetails(
						"Please enter a valid  date  format in the field Net Commission Eligibility Date",
						HttpStatus.BAD_REQUEST));
			}
		}
		agentPersonal.setProtectedCommissionLimit(producerInput.getMiscellaneousInfo().getProtectedCommissionLimit());
		agentPersonal.setMinCheckOverride(producerInput.getMiscellaneousInfo().getMinimumCheckOverride());
		agentPersonal.setMinCheckOverrideInd("N");
		agentPersonal.setRegionCode(producerInput.getRegion());
		agentPersonal.setHoldCode(producerInput.getMiscellaneousInfo().getHoldingCompensation());
		agentPersonal.setEmployeeInd(producerInput.getMiscellaneousInfo().getEmployeeInd());
		agentPersonal.setEoPolicyNumber(producerInput.getMiscellaneousInfo().getEoPolicyNumber());
		agentPersonal.setDebtMgmtGroupInd("N");
		if (!producerInput.getMiscellaneousInfo().getEoEffectiveDate().trim().equals("")) {
			try {
				agentPersonal.setEoEffectiveDate(
						RestDateHelper.toDate(producerInput.getMiscellaneousInfo().getEoEffectiveDate()));
			} catch (ParseException pex) {
				throw new RestServiceException(new ErrorDetails(
						"Please enter a valid  date  format in the field EO Effective Date", HttpStatus.BAD_REQUEST));
			}
			if (!compareDate(producerInput.getMiscellaneousInfo().getEoEffectiveDate())) {
				throw new RestServiceException(
						new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
			}
		}
		if (!producerInput.getMiscellaneousInfo().getEoEndDate().trim().equals("")) {
			try {
				agentPersonal.setEoEndDate(RestDateHelper.toDate(producerInput.getMiscellaneousInfo().getEoEndDate()));
			} catch (ParseException pex) {
				throw new RestServiceException(new ErrorDetails(
						"Please enter a valid  date  format in the field EO End Date", HttpStatus.BAD_REQUEST));
			}
			if (!compareDate(producerInput.getMiscellaneousInfo().getEoEndDate())) {
				throw new RestServiceException(
						new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
			}
		}
		agentPersonal.setUserArea1(producerInput.getMiscellaneousInfo().getUserArea1());
		agentPersonal.setUserArea2(producerInput.getMiscellaneousInfo().getUserArea2());
		agentPersonal.setPayeeInd("N");
		agentPersonal.setPayAddrCode("1");
		if (!producerInput.getAvailableDebtManagementGroup().equalsIgnoreCase(""))
			agentPersonal.setDebtMgmtGroupNum(new Long(producerInput.getAvailableDebtManagementGroup()));
		
		
		if (producerInput.getProducerCommissionOptions().size() > 0) {
			if (validateCommissionOption(param, producerInput))
				buildAgentCommission(param, producerInput);
			if (agentPersonalAgentPlanList.size() > 0) {
				for (AgentPersonalAgentPlan model : agentPersonalAgentPlanList) {
					agentPersonal.getAgentPersonalAgentPlan().add(model);
				}
			}
		}
		return agentPersonal;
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
	
	private AgentPersonal autoGenerateAgentId(RestServiceParam param, AgentPersonal agentPersonal)
			throws ServiceManagerException, BusinessException {
		if (agentPersonal.getAgentId() != null && agentPersonal.getAgentId().trim().length() > 0) {
			agentPersonal.setAgentId(DAOUtils.getJustifiedString(agentPersonal.getAgentId().trim(), 10));
		} else {
			CompanyRules companyRules = (CompanyRules) getBean("companyRules");
			companyRules.init(param.getUserContext());
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(param.getUserContext());
			inquiryRequest.setCompanyCode(agentPersonal.getCompanyCode());

			companyRules = (CompanyRules) producerAddService.inquireNextAvailableAgentId(param.getServiceParam(),
					inquiryRequest);
			String agentId = companyRules.getNextAvailablePid().toString(); // Auto generated Agent ID
			agentPersonal.setAgentId(getLeadingZeroFilledString(agentId, 10));
		}
		return agentPersonal;
	}

	/**
	 * Fills leading zeroes in a string to the specified size.
	 **/
	public static String getLeadingZeroFilledString(String str, int size) {
		if (str == null)
			return "";
		else {
			StringBuffer justifyString = new StringBuffer();
			int adjustmentLength = size - str.trim().length();
			for (int i = 0; i < adjustmentLength; i++)
				justifyString.append('0');
			return justifyString.toString() + str.trim();
		}
	}

	@Override
	public ProducerResponse getMasterProducerDataByMasterAgentId(RestServiceParam restParam, String companyCode, String masterAgentId) 
			throws BusinessException {
		AgentPersonal agentPersonal = (AgentPersonal) getBean("agentPersonal");
		ProducerResponse producer = null;
		MprModel mprRequestData = (MprModel) getBean("mprModel");
		agentPersonal.init(restParam.getUserContext());

		agentPersonal.setCompanyCode(companyCode);
		agentPersonal.setTaxNumber(masterAgentId);

		/** checking if MPRs exist with the entered Agent ID */

		mprRequestData.setTaxNumber(DAOUtils.getJustifiedString(masterAgentId.trim(), 10));
		mprRequestData.setMstrCompanyCode(companyCode);
		List<MprModel> mprData = new ArrayList<MprModel>();
		try {
			mprData = producerInitialService.inquireMPR(mprRequestData, restParam.getUserContext());
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				throw new NotFoundException(sqlState);
			} else {
				e.printStackTrace();
				throw new NotFoundException("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			throw new NotFoundException(e.getMessage());
		}
		// Only one record should EVER exist so error out if another one exists

		if (mprData.size() > 1) {
			throw new NotFoundException("Multiple MPRs with this Tax ID already exist");
		}

		producer = initializeAgentPersonal(restParam, companyCode, masterAgentId);

		return producer;
	}
	
	private ProducerResponse initializeAgentPersonal(RestServiceParam param, String companyCode, String masterAgentId) throws CopyObjectException,
			BusinessObjectException {
		String fullTaxId = "";
		ProducerResponse producerData = null;
		AgentPersonal agentPersonal = (AgentPersonal) getBean("agentPersonal");
		MasterRecordChange masterRecord = null;
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		agentPersonal.init(param.getUserContext());

		AgentPersonalAgentPlan agentPersonalAgentPlan = (AgentPersonalAgentPlan) getBean("agentPersonalAgentPlan");
		agentPersonalAgentPlan.init(param.getUserContext());

		fullTaxId = masterAgentId.trim();
		param.getUserContext().setCompanyCode(companyCode.toUpperCase());
		inquiryRequest.setMasterAgentId(DAOUtils.getJustifiedString(fullTaxId, 10));
		inquiryRequest.setCompanyCode(param.getUserContext().getCompanyCode());
		try {

			masterRecord = (MasterRecordChange) producerAddService.inquireMasterAgentByTaxId(param.getServiceParam(),
					inquiryRequest);
		} catch (BusinessException e) {
			String errorCode = ((BusinessMessage) (e.getMessages().get(0))).getCode();
			if (errorCode == null || !errorCode.equalsIgnoreCase("C075"))
				throw new NotFoundException(e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (masterRecord != null) {
			getAgentPersonalDebtMgmtGroupNumOptions(param, companyCode, masterAgentId);
			producerData = buildMprData(masterRecord);
		} else {
			throw new NotFoundException("Master Producer Data Not Exist");
		}
		if (agentPersonal.getNationalProdNo().equalsIgnoreCase("0"))
			agentPersonal.setNationalProdNo(" ");

		return producerData;
	}
	
	private ProducerResponse buildMprData(MasterRecordChange mprModel) {
		ProducerResponse producerResponse = new ProducerResponse();
		MasterProducer masterProducerRecord = new MasterProducer();
		masterProducerRecord.setMasterAgentId(DAOUtils.getJustifiedString(mprModel.getMasterAgentId().trim(), 10));
		masterProducerRecord.setGender(mprModel.getSexCode());
		masterProducerRecord.setPayNameCode(mprModel.getPayNameCode());
		masterProducerRecord.setNationalProducerNumber(mprModel.getNationalProdNo());
		masterProducerRecord.setBirthDate(mprModel.getBirthDate());
		masterProducerRecord.setUserArea1(mprModel.getUserArea1());
		masterProducerRecord.setMprPodEligibility(mprModel.getMprPodEligibility());

		if (debtManagementGroupInfo1.size() > 0) {
			for (DebtManagementGroupInfo model : debtManagementGroupInfo1) {
				masterProducerRecord.getDebtManagementGroupInfo().add(model);
			}
		}

		if (mprModel.getSexCode().equalsIgnoreCase("E")) {
			masterProducerRecord.setCorpTaxNumber(mprModel.getCorptaxnum());
			masterProducerRecord.setCorporateName(mprModel.getCorporateName());
		} else {
			if ("N".equalsIgnoreCase(masterProducerRecord.getPayNameCode())) {
				masterProducerRecord.setCorporateName(mprModel.getCorporateName());
			}
			masterProducerRecord.setTaxNumber(mprModel.getTaxNumber());
			masterProducerRecord.setLastName(mprModel.getLastName());
			masterProducerRecord.setSuffix(mprModel.getNameSuffix());
			masterProducerRecord.setPrefix(mprModel.getNamePrefix());
			masterProducerRecord.setFirstName(mprModel.getFirstName());
			masterProducerRecord.setMiddelName(mprModel.getMiddleName());
			masterProducerRecord.setSpouseName(mprModel.getSpouseName());
			masterProducerRecord.setNickName(mprModel.getNickName());
		}
		masterProducerRecord.setAgentStatus("A");
		masterProducerRecord.setPayeeInd("N");
		masterProducerRecord.setPayAddrCode("1");
		masterProducerRecord.setTemplateInd("N");

		producerResponse.setMasterProducer(masterProducerRecord);
		return producerResponse;
	}
	
	public void getAgentPersonalDebtMgmtGroupNumOptions(RestServiceParam param, String companyCode,
			String masterAgentId) {
		debtManagementGroupInfo1.clear();
		List<DebtManagementGroupModel> debtManagementGroups = new ArrayList<>();
		MprAprAprpfModel aprAprpfModel = (MprAprAprpfModel) getBean("mprAprAprpfModel");
		aprAprpfModel.setCompanyCode(companyCode);
		aprAprpfModel.setMstrAgentId(masterAgentId);
		try {
			debtManagementGroups = producerAddService.getDebtManagementGroups(param.getUserContext(), aprAprpfModel);
		} catch (DataAccessException | BusinessException e) {
			e.printStackTrace();
		}
		if (debtManagementGroups != null && debtManagementGroups.size() > 0) {

			for (DebtManagementGroupModel model : debtManagementGroups) {
				DebtManagementGroupInfo debtManagementGroupInfo = new DebtManagementGroupInfo();
				debtManagementGroupInfo.setDebtMgmtGroupNum(model.getDebtManagementGroup());
				debtManagementGroupInfo.setDebtMgmtGroupName(model.getDebtManagementGroupName());
				debtManagementGroupInfo1.add(debtManagementGroupInfo);
			}
		}
	}
		
	@Override
	public TemplateResponse getTemplatesByCompanyCode(RestServiceParam restParam, String companyCode)
			throws BusinessException {

		TemplateResponse template = null;
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		InquiryRequest inquiryRequest = (InquiryRequest) coreService.getBean("inquiryRequest");
		inquiryRequest.init(userContext);
		inquiryRequest.setCompanyCode(companyCode);
		AgentTemplates agentTemplate = (AgentTemplates) ((ProducerInitialService) coreService
				.getBean("producerInitialService")).inquire(param, inquiryRequest);
		if (agentTemplate == null)
			throw new NotFoundException("No Templates found");

		template = buildTemplateData(agentTemplate);

		return template;
	}

	private TemplateResponse buildTemplateData(AgentTemplates agentTemplate) {
		TemplateResponse templateResponse = new TemplateResponse();
		List<Template> templateList = new ArrayList<Template>();
		for (AgentTemplatesAgtList apptctyModel : agentTemplate.getAgentTemplatesAgtList()) {
			Template template = new Template();
			template.setTemplateId(apptctyModel.getAgentId());
			template.setTemplateName(apptctyModel.getName());

			templateList.add(template);
		}
		templateResponse.setTemplateList(templateList);
		return templateResponse;
	}

	public TemplateContractResponse getTemplateContractsByCompanyCodeAgentId(RestServiceParam restParam,
			String companyCode, String templateId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		List<TemplateContract> templateContractsList = new ArrayList<TemplateContract>();
		TemplateContractResponse templateContractsResponse = new TemplateContractResponse();

		InquiryRequest inquiryRequest = (InquiryRequest) coreService.getBean("inquiryRequest");
		inquiryRequest.init(userContext);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(templateId.trim(), 10));

		ContractsTemplate contractsTemplate = (ContractsTemplate) contractTemplateService.inquireContracts(param,
				inquiryRequest);

		if (contractsTemplate == null || contractsTemplate.getContractsTemplateContracts() == null
				|| contractsTemplate.getContractsTemplateContracts().size() == 0)
			throw new NotFoundException("Contracts not found");
		else {
			for (ContractsTemplateContracts contractRecord : contractsTemplate.getContractsTemplateContracts()) {
				TemplateContract templateCon = new TemplateContract();
				templateCon.setContract(contractRecord.getContractType());
				templateCon.setEffectiveDate(contractRecord.getEffectiveDate());
				templateCon.setStatus(contractRecord.getStatusCode());
				templateCon.setAbcFactor(contractRecord.getAbcFactor().toString());
				templateCon.setAbcQualifier(contractRecord.getAbcQualifier());
				templateCon.setAbcVestingCode(contractRecord.getAbcVestingCode());
				templateCon.setAbcVestingDuration(contractRecord.getAbcVestingDuration());
				templateCon.setCommissionVestingCode(contractRecord.getCommissionVestingCode());
				templateCon.setCommissionVestingDuration(contractRecord.getCommissionVestingDuration().toString());
				templateCon.setDurationCalcRule(contractRecord.getDurationCalcRule());
				templateCon.setExpAllowanceVestingCode(contractRecord.getExpAllowanceVestingCode());
				templateCon.setExpAllowanceVestingDuration(contractRecord.getExpAllowanceVestingDuration());
				templateCon.setLastChangeDte(contractRecord.getLastChangeDate());
				templateCon.setLastChangeOper(contractRecord.getLastChangeOperator());
				templateCon.setReplacementContractType(contractRecord.getReplacementContractType());
				templateCon.setServiceFeeVestingCode(contractRecord.getServiceFeeVestingCode());
				templateCon.setServiceFeeVestingDuration(contractRecord.getServiceFeeVestingDuration().toString());
				templateCon.setTemplateId(contractRecord.getTemplateId());
				templateCon.setTemplateInd(contractRecord.getTemplateInd());
				templateCon.setTerminationDate(contractRecord.getTerminationDate());
				templateCon.setVestingRule(contractRecord.getVestingRule());
				templateCon.setSegmentId(contractRecord.getSegmentId());
				templateContractsList.add(templateCon);
			}
		}
		templateContractsResponse.setTemplateList(templateContractsList);
		return templateContractsResponse;
	}

	public TemplateAgreementResponse getTemplateAgreementsByCompanyCodeAgentId(RestServiceParam restParam,
			String companyCode, String templateId, String contractId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		List<TemplateAgreement> templateAgreementList = new ArrayList<TemplateAgreement>();
		TemplateAgreementResponse templateAgreementResponse = new TemplateAgreementResponse();
		List<AgentCommissionTemplatesAcrData> agreementsList = new ArrayList<AgentCommissionTemplatesAcrData>();

		InquiryRequest inquiryRequest = (InquiryRequest) coreService.getBean("inquiryRequest");
		inquiryRequest.init(userContext);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(templateId.trim(), 10));

		AgentCommissionTemplates agentCommissionTemplates = (AgentCommissionTemplates) ((AgreementTemplateMaintenanceService) coreService
				.getBean("agreementTemplateMaintenanceService")).inquire(param, inquiryRequest);
		if (agentCommissionTemplates.getAgentCommissionTemplatesAcrData().size() == 0)
			throw new RestServiceException(new ErrorDetails("Agreement does not exist", HttpStatus.BAD_REQUEST));
		else {
			agreementsList = agentCommissionTemplates.getAgentCommissionTemplatesAcrData();
			for (Iterator<AgentCommissionTemplatesAcrData> iterator = agreementsList.iterator(); iterator.hasNext();) {
				AgentCommissionTemplatesAcrData agentCommissionTemplatesAcrData = iterator.next();
				if (contractId.contains(agentCommissionTemplatesAcrData.getContractTypeCode())) {
					TemplateAgreement agreement = new TemplateAgreement();
					agreement.setContract(agentCommissionTemplatesAcrData.getContractTypeCode());
					agreement.setEffectiveDate(agentCommissionTemplatesAcrData.getEffectiveDate());
					agreement.setLevel(agentCommissionTemplatesAcrData.getHierarchyLevel().toString());
					agreement.setSuperiorProducerId(agentCommissionTemplatesAcrData.getTemplateSupId());
					agreement.setSuperiorProducerProfile(agentCommissionTemplatesAcrData.getTemplateSupPro());
					agreement.setTerminationDate(agentCommissionTemplatesAcrData.getTerminationDate());
					agreement.setUserArea1(agentCommissionTemplatesAcrData.getUserArea1());
					agreement.setProfile(agentCommissionTemplatesAcrData.getAgentProfile());
					agreement.setAdvancePlanCode(agentCommissionTemplatesAcrData.getAdvancePlanCode());
					agreement.setBdBranchNum(agentCommissionTemplatesAcrData.getBdBranchNum());
					agreement.setBrokerDealerNum(agentCommissionTemplatesAcrData.getBrokerDealerNum());
					agreement.setDartEffectiveDte(agentCommissionTemplatesAcrData.getDartEffectiveDate());
					agreement.setDartTerminDte(agentCommissionTemplatesAcrData.getDartTerminDate());
					agreement.setDistTableId(agentCommissionTemplatesAcrData.getDistTableId());
					agreement.setExpenseAllowInd(agentCommissionTemplatesAcrData.getExpenseAllowanceInd());
					agreement.setHouseAccount(agentCommissionTemplatesAcrData.getHouseAccount());
					agreement.setLastChangeDte(agentCommissionTemplatesAcrData.getLastChangeDate());
					agreement.setLastChgOperator(agentCommissionTemplatesAcrData.getLstChngeOperator());
					agreement.setNetCommEligDte(agentCommissionTemplatesAcrData.getNetCommEligibilityDate());
					agreement.setNetCommissionInd(agentCommissionTemplatesAcrData.getNetCommissionInd());
					agreement.setPositionTypeInd(agentCommissionTemplatesAcrData.getPositionTypeInd());
					agreement.setReferralFeeInd(agentCommissionTemplatesAcrData.getReferralFeeInd());
					agreement.setRegionNumber(agentCommissionTemplatesAcrData.getRegionNumber());
					agreement.setReversionCode(agentCommissionTemplatesAcrData.getReversionCode());
					agreement.setRevertAgentId(agentCommissionTemplatesAcrData.getRevertAgentId());
					agreement.setRevertAgentPro(agentCommissionTemplatesAcrData.getRevertAgentPro());
					agreement.setRevertLevel(agentCommissionTemplatesAcrData.getRevertLevel());
					agreement.setServiceDate(agentCommissionTemplatesAcrData.getServiceDate());
					agreement.setServiceFeeInd(agentCommissionTemplatesAcrData.getServiceFeeInd());
					agreement.setTemplateId(agentCommissionTemplatesAcrData.getTemplateId());
					agreement.setTemplateInd(agentCommissionTemplatesAcrData.getTemplateInd());
					agreement.setTemplateSupId(agentCommissionTemplatesAcrData.getTemplateSupId());
					agreement.setUserArea2(agentCommissionTemplatesAcrData.getUserArea2());
					agreement.setWaccIndicator(agentCommissionTemplatesAcrData.getWaccIndicator());
					if (agentCommissionTemplatesAcrData.getAgentCommissionTemplatesAcrDataPlanTableOverrideData()
							.size() > 0) {
						for (int i = 0; i < agentCommissionTemplatesAcrData
								.getAgentCommissionTemplatesAcrDataPlanTableOverrideData().size(); i++) {
							TemplateAgreementOverrideData record = new TemplateAgreementOverrideData();
							record.setCommissionRateOverride(agentCommissionTemplatesAcrData
									.getAgentCommissionTemplatesAcrDataPlanTableOverrideData().get(i)
									.getCommissionRateOverride().toString());
							record.setCoveragePlanCode(agentCommissionTemplatesAcrData
									.getAgentCommissionTemplatesAcrDataPlanTableOverrideData().get(i)
									.getCoveragePlanCode());
							record.setProductCode(agentCommissionTemplatesAcrData
									.getAgentCommissionTemplatesAcrDataPlanTableOverrideData().get(i).getProductCode());
							record.setTableEntryOverride(agentCommissionTemplatesAcrData
									.getAgentCommissionTemplatesAcrDataPlanTableOverrideData().get(i)
									.getTableEntryOverride());
							agreement.getTemplateAgreementOverrideData().add(record);
						}
					}

					templateAgreementList.add(agreement);
				}
			}
		}
		templateAgreementResponse.setTemplateAgreementList(templateAgreementList);
		return templateAgreementResponse;
	}

	public TemplateProducerResponse getTemplateProducerDataByCompanyCodeAgentId(RestServiceParam restParam,
			String companyCode, String templateId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		List<TemplateProducer> templateProducerData = new ArrayList<TemplateProducer>();
		TemplateProducerResponse templateProducerResponse = new TemplateProducerResponse();

		InquiryRequest inquiryRequest = (InquiryRequest) coreService.getBean("inquiryRequest");
		inquiryRequest.init(userContext);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(templateId.trim(), 10));

		AgentTemplate agentTemplate = (AgentTemplate) prodTempService.inquireTemplate(param, inquiryRequest);

		if (agentTemplate == null)
			throw new NotFoundException("Producer Template not found");
		else {

			TemplateProducer templateProducerRecord = new TemplateProducer();
			templateProducerRecord.setEffectiveDate(agentTemplate.getEffectiveDate());
			templateProducerRecord.setAgencyNumber(agentTemplate.getAgencyNumber());
			templateProducerRecord.setEligibleForNetCommission(agentTemplate.getNetCommissionInd());
			templateProducerRecord.setEmployeeInd(agentTemplate.getEmployeeInd());
			templateProducerRecord.setMaxAdvanceBalance(agentTemplate.getMaximumAdvanceBalance().toString());
			templateProducerRecord.setMinCheckOverride(agentTemplate.getMinCheckOverride().toString());
			templateProducerRecord.setNetCommEligibilityDate(agentTemplate.getNetCommEligibilityDate());
			templateProducerRecord
					.setPaymentFrequency(agentTemplate.getAgentTemplatePayInformation().get(0).getFrequencyCode());
			templateProducerRecord
					.setPaymentMethod(agentTemplate.getAgentTemplatePayInformation().get(0).getPaymentMethod());
			templateProducerRecord.setPodExclusion(agentTemplate.getPodExclusion());
			templateProducerRecord.setProducertype(agentTemplate.getAgentType());
			templateProducerRecord.setProtectedCommissionLimit(agentTemplate.getProtectedCommissionLimit().toString());
			templateProducerRecord.setReasonForHoldingCompensation(agentTemplate.getHoldCode());
			templateProducerRecord.setRegionCode(agentTemplate.getRegionCode());
			templateProducerRecord
					.setStatementMethod(agentTemplate.getAgentTemplatePayInformation().get(0).getStatementMethod());
			templateProducerRecord.setUserArea1(agentTemplate.getUserArea1());
			templateProducerRecord.setUserArea2(agentTemplate.getUserArea2());
			templateProducerRecord.setAddressLine1(agentTemplate.getAddressLine1());
			templateProducerRecord.setAddressLine2(agentTemplate.getAddressLine2());
			templateProducerRecord.setAddressLine3(agentTemplate.getAddressLine3());
			templateProducerRecord.setAddressLine4(agentTemplate.getAddressLine4());
			templateProducerRecord.setZip(agentTemplate.getZipPostalCode());
			templateProducerRecord.setCityCode(agentTemplate.getCityCode());
			templateProducerRecord.setStateCode(agentTemplate.getStateCode());
			templateProducerRecord.setCountryCode(agentTemplate.getCountryCode());
			templateProducerData.add(templateProducerRecord);

		}

		templateProducerResponse.setTemplateProducerList(templateProducerData);
		return templateProducerResponse;
	}

	private void buildInputContractTemplateData(RestServiceParam param, ProducerAddInput producerInput,
			AgentPersonal agentPersonal) throws BusinessException {
		if (!producerInput.getTemplateId().equalsIgnoreCase("")) {
			List<TemplateContractAgreements> contractList = new ArrayList<TemplateContractAgreements>();
			contractList.addAll(producerInput.getTemplateContractsAgreements());
			Iterator<TemplateContractAgreements> iterator = contractList.iterator();
			while (iterator.hasNext()) {
				TemplateContractAgreements templateContractAgreements = iterator.next();
				UserContext userContext = param.getUserContext();
				Contracts contracts = (Contracts) getBean("contracts");
				contracts.init(userContext);
				contracts.setCompanyCode(templateContractAgreements.getCompanyCode());
				if (producerInput.getAction().equalsIgnoreCase("Y")) {
					contracts.setAgentId(DAOUtils.getJustifiedString(agentPersonal.getAgentId(), 10));
				} else
					contracts.setAgentId(DAOUtils.getJustifiedString(producerInput.getProducerId().trim(), 10));
				contracts.setSegmentId(templateContractAgreements.getSegmentId());
				contracts.setContractType(templateContractAgreements.getContract());
				try {
					contracts.setTerminationDate(DateHelper.parseDate9s("99991231", "yyyyMMdd"));
				} catch (BusinessObjectException e) {
					e.printStackTrace();
				} catch (ParseException e) {
					e.printStackTrace();
				}
				contracts.setTemplateId(
						DAOUtils.getJustifiedString(templateContractAgreements.getTemplateId().trim(), 10));
				contracts.setLastChangeOperator(userContext.getUserId());
				contracts.setLastChangeDate(new Date(System.currentTimeMillis()));
				if (!templateContractAgreements.getContractEffectiveDate().equalsIgnoreCase("")) {
					try {
						contracts.setEffectiveDate(
								RestDateHelper.toDate(templateContractAgreements.getContractEffectiveDate()));
					} catch (ParseException pex) {
						throw new RestServiceException(
								new ErrorDetails("Please enter a valid  date  format in the field Effective Date",
										HttpStatus.BAD_REQUEST));
					}
					if (!compareDate(templateContractAgreements.getContractEffectiveDate())) {
						throw new RestServiceException(new ErrorDetails(
								"Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
					}
				}
				contracts.setStatusCode("A");
				// contracts.setReplacementContractType(templateContractsAgreements.getReplacementContractType());
				contracts.setCommissionVestingCode(templateContractAgreements.getCommissionVestingCode());
				contracts.setCommissionVestingDuration(
						Long.valueOf(templateContractAgreements.getCommissionVestingDuration()));
				contracts.setAbcQualifier(templateContractAgreements.getAbcQualifier());
				if (contracts.getAbcQualifier().equalsIgnoreCase("C")) {
					if (templateContractAgreements.getAbcNoOfMonths() == 0) {
						throw new RestServiceException(
								new ErrorDetails("The ABC factor must be 01 - 99", HttpStatus.BAD_REQUEST));
					} else
						contracts.setAbcFactor(Long.valueOf(templateContractAgreements.getAbcNoOfMonths()));
				}

				if (contracts.getAbcQualifier().equalsIgnoreCase("P"))
					if (templateContractAgreements.getAbcNoOfYears() == 0l) {
						throw new RestServiceException(
								new ErrorDetails("The ABC factor must be 01 - 99", HttpStatus.BAD_REQUEST));
					} else
						contracts.setAbcFactor(Long.valueOf(templateContractAgreements.getAbcNoOfYears()));

				contracts.setServiceFeeVestingCode(templateContractAgreements.getServiceFeeVestingCode());
				if (!templateContractAgreements.getServiceFeeVestingCode().equalsIgnoreCase("")
						&& !templateContractAgreements.getServiceFeeVestingCode().equalsIgnoreCase("N"))
					contracts.setServiceFeeVestingDuration(
							new Long(templateContractAgreements.getServiceFeeVestingDuration()));
				else
					contracts.setServiceFeeVestingDuration(new Long("00"));
				contracts.setExpAllowanceVestingCode(templateContractAgreements.getExpAllowanceVestingCode());
				if (!templateContractAgreements.getExpAllowanceVestingCode().equalsIgnoreCase("")
						&& !templateContractAgreements.getExpAllowanceVestingCode().equalsIgnoreCase("N"))
					contracts.setExpAllowanceVestingDuration(
							new Long(templateContractAgreements.getExpAllowanceVestingDuration()));
				else
					contracts.setExpAllowanceVestingDuration(new Long("00"));
				contracts.setAbcVestingCode(templateContractAgreements.getAbcVestingCode());
				if (!templateContractAgreements.getAbcVestingCode().equalsIgnoreCase("")
						&& !templateContractAgreements.getAbcVestingCode().equalsIgnoreCase("N"))
					contracts.setAbcVestingDuration(new Long(templateContractAgreements.getAbcVestingDuration()));
				else
					contracts.setAbcVestingDuration(new Long("00"));
				contracts.setVestingRule(templateContractAgreements.getVestingRule());
				contracts.setDurationCalcRule(templateContractAgreements.getDurationCalcRule());
				contracts.setSegmentId(templateContractAgreements.getSegmentId());
				contracts.setNewTermDate(null);
				contracts.setTemplateInd("N");
				producerAddService.addContracts(param.getServiceParam(), contracts);
				if (templateContractAgreements.getTemplateAgreementsInput().size() > 0) {
					buildInputAgreementTemplateData(param, templateContractAgreements, producerInput, agentPersonal);
				}
			}
		}
	}

	private void buildInputAgreementTemplateData(RestServiceParam param,
			TemplateContractAgreements templateContractAgreements, ProducerAddInput producerInput,
			AgentPersonal agentPersonal) throws BusinessException {
		List<TemplateAgreementInput> agreementList = new ArrayList<TemplateAgreementInput>();
		agreementList.addAll(templateContractAgreements.getTemplateAgreementsInput());
		UserContext userContext = param.getUserContext();
		Iterator<TemplateAgreementInput> iterator = agreementList.iterator();
		while (iterator.hasNext()) {
			TemplateAgreementInput templateAgreementInputData = (TemplateAgreementInput) iterator.next();

			AgentCommission agentCommission = (AgentCommission) getBean("agentCommission");
			agentCommission.init(userContext);
			agentCommission.setCompanyCode(templateAgreementInputData.getCompanyCode());
			if (producerInput.getAction().equalsIgnoreCase("Y")) {
				agentCommission.setAgentId(DAOUtils.getJustifiedString(agentPersonal.getAgentId(), 10));
			} else
				agentCommission.setAgentId(DAOUtils.getJustifiedString(producerInput.getProducerId().trim(), 10));
			agentCommission.setAgentProfile(templateAgreementInputData.getProfile());
			agentCommission.getAgentCommissionAgentCommissionData()
					.setContractTypeCode(templateAgreementInputData.getContract());
			agentCommission.getAgentCommissionAgentCommissionData().setTemplateInd("N");
			agentCommission.getAgentCommissionAgentCommissionData()
					.setTemplateId(DAOUtils.getJustifiedString(templateAgreementInputData.getTemplateId().trim(), 10));
			agentCommission.getAgentCommissionAgentCommissionData()
					.setCompanyCode(templateAgreementInputData.getCompanyCode());
			agentCommission.setCompanyCode(templateAgreementInputData.getCompanyCode());
			if (producerInput.getAction().equalsIgnoreCase("Y")) {
				agentCommission.getAgentCommissionAgentCommissionData()
						.setAgentId(DAOUtils.getJustifiedString(agentPersonal.getAgentId(), 10));
			} else
				agentCommission.getAgentCommissionAgentCommissionData()
						.setAgentId(DAOUtils.getJustifiedString(producerInput.getProducerId().trim(), 10));
			agentCommission.getAgentCommissionAgentCommissionData()
					.setAgentProfile(templateAgreementInputData.getProfile());
			agentCommission.getAgentCommissionAgentCommissionData()
					.setHierarchyLevel(Long.valueOf(templateAgreementInputData.getLevel()));
			if (!templateAgreementInputData.getAgreementEffectiveDate().equalsIgnoreCase("")) {
				try {
					agentCommission.getAgentCommissionAgentCommissionData().setEffectiveDate(
							RestDateHelper.toDate(templateAgreementInputData.getAgreementEffectiveDate()));
				} catch (ParseException pex) {
					throw new RestServiceException(
							new ErrorDetails("Please enter a valid  date  format in the field Agreement Effective Date",
									HttpStatus.BAD_REQUEST));
				}
				if (!compareDate(templateAgreementInputData.getAgreementEffectiveDate())) {
					throw new RestServiceException(
							new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
				}
			}
			agentCommission.setSuperiorAgentId(
					DAOUtils.getJustifiedString(templateAgreementInputData.getTemplateSupId().trim(), 10));
			agentCommission.setSuperiorAgentProfile(templateAgreementInputData.getTemplateSupPro());
			if (!templateAgreementInputData.getNetCommissionInd().equalsIgnoreCase(""))
				agentCommission.getAgentCommissionAgentCommissionData()
						.setNetCommissionInd(templateAgreementInputData.getNetCommissionInd());
			else
				agentCommission.getAgentCommissionAgentCommissionData().setNetCommissionInd("N");

			if (!templateAgreementInputData.getNetCommEligDte().equalsIgnoreCase("")) {
				try {
					agentCommission.getAgentCommissionAgentCommissionData().setNetCommEligibilityDate(
							RestDateHelper.toDate(templateAgreementInputData.getNetCommEligDte()));
				} catch (ParseException pex) {
					throw new RestServiceException(new ErrorDetails(
							"Please enter a valid  date  format in the field Net Comm Date", HttpStatus.BAD_REQUEST));
				}
				if (!compareDate(templateAgreementInputData.getNetCommEligDte())) {
					throw new RestServiceException(
							new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
				}
			}
			agentCommission.getAgentCommissionAgentCommissionData().setLastChangeOperator(userContext.getUserId());
			agentCommission.getAgentCommissionAgentCommissionData()
					.setLastChangeDate(new Date(System.currentTimeMillis()));
			agentCommission.setLastChangeDate(new Date(System.currentTimeMillis()));
			agentCommission.setLastChangeOperator(userContext.getUserId());
			agentCommission.getAgentCommissionAgentCommissionData()
					.setAdvancePlanCode(templateAgreementInputData.getAdvancePlanCode());
			if (!templateAgreementInputData.getSkipCommissionInd().equalsIgnoreCase(""))
				agentCommission.getAgentCommissionAgentCommissionData()
						.setSkipCalculationsInd(templateAgreementInputData.getSkipCommissionInd());
			else
				agentCommission.getAgentCommissionAgentCommissionData().setSkipCalculationsInd("N");
			if (!templateAgreementInputData.getReferralFeeInd().equalsIgnoreCase(""))
				agentCommission.getAgentCommissionAgentCommissionData()
						.setReferralFeeInd(templateAgreementInputData.getReferralFeeInd());
			else
				agentCommission.getAgentCommissionAgentCommissionData().setReferralFeeInd("N");
			if (!templateAgreementInputData.getExpenseAllowInd().equalsIgnoreCase(""))
				agentCommission.getAgentCommissionAgentCommissionData()
						.setExpenseAllowanceInd(templateAgreementInputData.getExpenseAllowInd());
			else
				agentCommission.getAgentCommissionAgentCommissionData().setExpenseAllowanceInd("N");

			if (!templateAgreementInputData.getServiceFeeInd().equalsIgnoreCase(""))
				agentCommission.getAgentCommissionAgentCommissionData()
						.setServiceFeeInd(templateAgreementInputData.getServiceFeeInd());
			else
				agentCommission.getAgentCommissionAgentCommissionData().setServiceFeeInd("N");

			if (agentCommission.getAgentCommissionAgentCommissionData().getTerminationDate() == null) {
				try {
					agentCommission.getAgentCommissionAgentCommissionData()
							.setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				} catch (ParseException e) {

				}
			}

			agentCommission.getAgentCommissionAgentCommissionData()
					.setWaccIndicator(templateAgreementInputData.getWaccIndicator());
			try {
				agentCommission.getAgentCommissionAgentCommissionData()
						.setServiceDate(RestDateHelper.toDate(templateAgreementInputData.getServiceDate()));
			} catch (ParseException pex) {
				throw new RestServiceException(new ErrorDetails(
						"Please enter a valid  date  format in the field Service Date", HttpStatus.BAD_REQUEST));
			}
			if (!compareDate(templateAgreementInputData.getServiceDate())) {
				throw new RestServiceException(
						new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
			}
			if (!templateAgreementInputData.getDartEffectiveDte().equalsIgnoreCase("")) {
				try {
					agentCommission.getAgentCommissionAgentCommissionData().setDartEffectiveDate(
							RestDateHelper.toDate(templateAgreementInputData.getDartEffectiveDte()));
				} catch (ParseException pex) {
					throw new RestServiceException(
							new ErrorDetails("Please enter a valid  date  format in the field Dart Effective Date",
									HttpStatus.BAD_REQUEST));
				}
				if (!compareDate(templateAgreementInputData.getDartEffectiveDte())) {
					throw new RestServiceException(
							new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
				}
			}
			if (!templateAgreementInputData.getDartTerminDte().equalsIgnoreCase("")) {
				try {
					agentCommission.getAgentCommissionAgentCommissionData()
							.setDartTerminDate(RestDateHelper.toDate(templateAgreementInputData.getDartTerminDte()));
				} catch (ParseException pex) {
					throw new RestServiceException(
							new ErrorDetails("Please enter a valid  date  format in the field Dart Termination Date",
									HttpStatus.BAD_REQUEST));
				}
				if (!compareDate(templateAgreementInputData.getDartTerminDte())) {
					throw new RestServiceException(
							new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
				}
			}
			agentCommission.getAgentCommissionAgentCommissionData()
					.setReversionCode(templateAgreementInputData.getReversionCode());
			agentCommission.getAgentCommissionAgentCommissionData()
					.setRevertLevel(new Long(templateAgreementInputData.getRevertLevel()));
			agentCommission.getAgentCommissionAgentCommissionData()
					.setRevertAgentId(templateAgreementInputData.getRevertAgentId());
			agentCommission.getAgentCommissionAgentCommissionData()
					.setRevertAgentPro(templateAgreementInputData.getRevertAgentPro());
			agentCommission.getAgentCommissionAgentCommissionData()
					.setPositionTypeInd(templateAgreementInputData.getPositionTypeInd());
			agentCommission.getAgentCommissionAgentCommissionData()
					.setUserArea1(templateAgreementInputData.getUserArea1());
			agentCommission.getAgentCommissionAgentCommissionData()
					.setUserArea2(templateAgreementInputData.getUserArea2());
			if (templateAgreementInputData.getTemplateAgreementFlexComp().size() > 0) {
				for (int i = 0; i < templateAgreementInputData.getTemplateAgreementFlexComp().size(); i++) {
					AgentCommissionFlexCompData agentCommissionFlexCompData = (AgentCommissionFlexCompData) getBean(
							"agentCommissionFlexCompData");
					if (!templateAgreementInputData.getTemplateAgreementFlexComp().get(i).getFlexCompSchemaId()
							.equalsIgnoreCase(""))
						agentCommissionFlexCompData.setFlexCompSchemaId(Long.valueOf(templateAgreementInputData
								.getTemplateAgreementFlexComp().get(i).getFlexCompSchemaId()));
					else
						agentCommissionFlexCompData.setFlexCompSchemaId(new Long("00"));
					agentCommissionFlexCompData.setFlexCompSchemaType(
							templateAgreementInputData.getTemplateAgreementFlexComp().get(i).getFlexCompSchemaType());
					agentCommissionFlexCompData.setProductGrouping(
							templateAgreementInputData.getTemplateAgreementFlexComp().get(i).getProductGrouping());
					agentCommissionFlexCompData.setFlexCompSchemaIdAlfa(getLeadingZeroFilledString(
							templateAgreementInputData.getTemplateAgreementFlexComp().get(i).getFlexCompSchemaId(), 9));
					agentCommission.getAgentCommissionFlexCompData().add(agentCommissionFlexCompData);
				}
			}

			if (templateAgreementInputData.getTemplateAgreementOverrideData().size() > 0) {
				for (int i = 0; i < templateAgreementInputData.getTemplateAgreementOverrideData().size(); i++) {
					AgentCommissionPlanTableOverrideData agentCommissionPlanTableOverrideData = (AgentCommissionPlanTableOverrideData) getBean(
							"agentCommissionPlanTableOverrideData");
					agentCommissionPlanTableOverrideData.setCoveragePlanCode(
							templateAgreementInputData.getTemplateAgreementOverrideData().get(i).getCoveragePlanCode());
					agentCommissionPlanTableOverrideData.setProductCode(
							templateAgreementInputData.getTemplateAgreementOverrideData().get(i).getProductCode());
					if (!templateAgreementInputData.getTemplateAgreementOverrideData().get(i)
							.getCommissionRateOverride().equalsIgnoreCase("")) {
						agentCommissionPlanTableOverrideData
								.setCommissionRateOverride(Double.parseDouble(templateAgreementInputData
										.getTemplateAgreementOverrideData().get(i).getCommissionRateOverride()));
					} else
						agentCommissionPlanTableOverrideData.setCommissionRateOverride(0.0);
					agentCommissionPlanTableOverrideData.setTableEntryOverride(templateAgreementInputData
							.getTemplateAgreementOverrideData().get(i).getTableEntryOverride());

					if (templateAgreementInputData.getTemplateAgreementOverrideData().get(i)
							.getCommissionRateOverride() != null) {
						agentCommissionPlanTableOverrideData.setOverrideIndicator("R");
					}
					if (templateAgreementInputData.getTemplateAgreementOverrideData().get(i)
							.getTableEntryOverride() != null
							&& !templateAgreementInputData.getTemplateAgreementOverrideData().get(i)
									.getTableEntryOverride().trim().equals("")) {
						agentCommissionPlanTableOverrideData.setOverrideIndicator("T");
					}
					agentCommission.getAgentCommissionPlanTableOverrideData().add(agentCommissionPlanTableOverrideData);
				}
			}

			param.getUserContext().setCompanyCode(agentCommission.getCompanyCode().toUpperCase());
			producerAddService.addAgreement(param.getServiceParam(), agentCommission);
		}
	}

	private void buildEFTAllocation(ProducerAddInput producerInput, RestServiceParam restParam)
			throws BusinessObjectException {
		if (producerInput.getPaymentInfo().getAdditionalEftAllocation().size() > 0) {

			for (AdditionalEftAllocation p : producerInput.getPaymentInfo().getAdditionalEftAllocation()) {
				AgentPersonalAllocationArea agentPersonalAllocationArea1 = (AgentPersonalAllocationArea) getBean(
						"agentPersonalAllocationArea");
				if (p.getPriority() != null && !p.getPriority().trim().equals("")) {
					String priorityNo = p.getPriority();
					Long finalPriorityNo = Long.parseLong(priorityNo);
					agentPersonalAllocationArea1.setEftPriorityNumber(finalPriorityNo);
				} else {
					agentPersonalAllocationArea1.setEftPriorityNumber(0L);
				}
				if (!p.getPaymentAccount().trim().equals("")) {
					agentPersonalAllocationArea1.setEftAccountType(p.getPaymentAccount());
				}
				if (p.getAllocationAmount() != null && !p.getAllocationAmount().equals(0.0)) {
					agentPersonalAllocationArea1.setAllocationAmount(p.getAllocationAmount());
				}
				if (p.getEftRoutingNumber() != null && !p.getEftRoutingNumber().trim().equals("")) {
					agentPersonalAllocationArea1.setTransRouteNum(p.getEftRoutingNumber());
				} else {
					agentPersonalAllocationArea1.setTransRouteNum("0");
				}
				if (!p.getEftAccountNumber().trim().equals("")) {
					agentPersonalAllocationArea1.setAccountNum(p.getEftAccountNumber());
				}
				if (p.getEftStatus() != null) {
					agentPersonalAllocationArea1.setEftStatus(p.getEftStatus());
				}
				if (p.getAmountOrPercent() != null && !p.getAmountOrPercent().trim().equals("")) {
					agentPersonalAllocationArea1.setAllocationType(p.getAmountOrPercent());
				}
				agentPersonalAllocationAreaList.add(agentPersonalAllocationArea1);
			}
			if (validateEFTAllocation(agentPersonalAllocationAreaList, restParam)) {
				if (agentPersonalAllocationAreaList != null && agentPersonalAllocationAreaList.size() > 0) {
					double percentAmount = 0;
					for (int i = 0; i < agentPersonalAllocationAreaList.size(); i++) {
						if (agentPersonalAllocationAreaList.get(i).getAllocationType().equalsIgnoreCase("P")) {
							percentAmount = percentAmount
									+ agentPersonalAllocationAreaList.get(i).getAllocationAmount();
						}
					}

					if (percentAmount > 100)
						throw new RestServiceException(
								new ErrorDetails("Sum of % allocation cannot exceed 100%", HttpStatus.BAD_REQUEST));

				}
				if (agentPersonalAllocationAreaList != null && agentPersonalAllocationAreaList.size() > 0) {
					for (int i = 0; i < agentPersonalAllocationAreaList.size(); i++) {
						Long priority1 = agentPersonalAllocationAreaList.get(i).getEftPriorityNumber();
						String routingNumber1 = agentPersonalAllocationAreaList.get(i).getTransRouteNum();
						String accNumber1 = agentPersonalAllocationAreaList.get(i).getAccountNum();
						for (int j = i + 1; j < agentPersonalAllocationAreaList.size(); j++) {
							Long priority2 = agentPersonalAllocationAreaList.get(j).getEftPriorityNumber();
							String routingNumber2 = agentPersonalAllocationAreaList.get(j).getTransRouteNum();
							String accNumber2 = agentPersonalAllocationAreaList.get(j).getAccountNum();
							if (priority1.equals(priority2))
								throw new RestServiceException(
										new ErrorDetails("Records cannot have same priority", HttpStatus.BAD_REQUEST));
							else if (routingNumber1.equals(routingNumber2) && accNumber1.equals(accNumber2))
								throw new RestServiceException(new ErrorDetails(
										"Duplicate account number/routing number", HttpStatus.BAD_REQUEST));
						}
					}
				}
			} else
				agentPersonalAllocationAreaList.clear();
		}
	}

	private boolean validateEFTAllocation(List<AgentPersonalAllocationArea> agentPersonalAllocationAreaList,
			RestServiceParam restParam) {
		boolean isValidData = true;
		for (int i = 0; i < agentPersonalAllocationAreaList.size(); i++) {
			AgentPersonalAllocationArea agentPersonalAllocationArea1 = agentPersonalAllocationAreaList.get(i);
			if (agentPersonalAllocationArea1.getEftPriorityNumber().equals(0L)) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Please Enter Priority", HttpStatus.BAD_REQUEST));
			} else if ((Double.valueOf(String.valueOf(agentPersonalAllocationArea1.getEftPriorityNumber()))).isNaN()) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Priority Number", HttpStatus.BAD_REQUEST));
			} else if (agentPersonalAllocationArea1.getEftPriorityNumber() < 0L
					|| agentPersonalAllocationArea1.getEftPriorityNumber() > 9L) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Priority Number", HttpStatus.BAD_REQUEST));
			}

			if (agentPersonalAllocationArea1.getEftAccountType().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Payment Account", HttpStatus.BAD_REQUEST));
			} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAllocationArea.class,
					"EftAccountType", agentPersonalAllocationArea1.getEftAccountType().toString())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Payment Account", HttpStatus.BAD_REQUEST));
			}

			if (agentPersonalAllocationArea1.getAllocationType().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field AmountOrPercent", HttpStatus.BAD_REQUEST));
			} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAllocationArea.class,
					"AllocationType", agentPersonalAllocationArea1.getAllocationType().toString())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Amount or Percent Allocation Type", HttpStatus.BAD_REQUEST));
			}

			if (agentPersonalAllocationArea1.getAllocationAmount().equals(0.0)) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Allocation Amount", HttpStatus.BAD_REQUEST));
			}

			if (agentPersonalAllocationArea1.getTransRouteNum().equals("0")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Eft Routing Number", HttpStatus.BAD_REQUEST));
			}

			if (agentPersonalAllocationArea1.getAccountNum().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Account Number", HttpStatus.BAD_REQUEST));
			}

			if (agentPersonalAllocationArea1.getTransRouteNum().trim().length() > 0) {
				if (agentPersonalAllocationArea1.getTransRouteNum().length() != 9) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Please enter 9 digit valid Routing Number", HttpStatus.BAD_REQUEST));
				} else if (!agentPersonalAllocationArea1.getTransRouteNum().matches("[0-9]+")) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Routing Number is invalid", HttpStatus.BAD_REQUEST));
				}
			}

			if (!agentPersonalAllocationArea1.getEftStatus().equalsIgnoreCase("")) {
				if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAllocationArea.class,
						"EftStatus", agentPersonalAllocationArea1.getEftStatus().toString())) {
					isValidData = false;
					throw new RestServiceException(new ErrorDetails("Invalid Status", HttpStatus.BAD_REQUEST));
				}
			}

		}
		return isValidData;
	}

	private void buildAgentCommission(RestServiceParam param, ProducerAddInput producerInput) throws BusinessException {
		agentPersonalAgentPlanList.clear();
		
		if (producerInput.getProducerCommissionOptions().size() > 0) {
			for (ProducerCommissionOptions producerCommissionRecord : producerInput.getProducerCommissionOptions()) {
				AgentPersonalAgentPlan agentPersonalAgentPlan = (AgentPersonalAgentPlan) getBean(
						"agentPersonalAgentPlan");

				if (!producerCommissionRecord.getProductCode().trim().equals("")) {
					agentPersonalAgentPlan.setPlanCode(producerCommissionRecord.getProductCode());
				}

				if (producerCommissionRecord.getCommissionOptInd1().equalsIgnoreCase("Y")) {
					agentPersonalAgentPlan.setCommissionOptInd1("Y");
				} else
					agentPersonalAgentPlan.setCommissionOptInd1("N");

				if (producerCommissionRecord.getCommissionOptInd2().equalsIgnoreCase("Y")) {
					agentPersonalAgentPlan.setCommissionOptInd2("Y");
				} else
					agentPersonalAgentPlan.setCommissionOptInd2("N");

				if (producerCommissionRecord.getCommissionOptInd3().equalsIgnoreCase("Y")) {
					agentPersonalAgentPlan.setCommissionOptInd3("Y");
				} else
					agentPersonalAgentPlan.setCommissionOptInd3("N");

				if (producerCommissionRecord.getCommissionOptInd4().equalsIgnoreCase("Y")) {
					agentPersonalAgentPlan.setCommissionOptInd4("Y");
				} else
					agentPersonalAgentPlan.setCommissionOptInd4("N");

				if (producerCommissionRecord.getCommissionOptInd5().equalsIgnoreCase("Y")) {
					agentPersonalAgentPlan.setCommissionOptInd5("Y");
				} else
					agentPersonalAgentPlan.setCommissionOptInd5("N");

				if (producerCommissionRecord.getCommissionOptInd6().equalsIgnoreCase("Y")) {
					agentPersonalAgentPlan.setCommissionOptInd6("Y");
				} else
					agentPersonalAgentPlan.setCommissionOptInd6("N");

				agentPersonalAgentPlanList.add(agentPersonalAgentPlan);
			}
		}
	}

	private boolean validateCommissionOption(RestServiceParam restParam, ProducerAddInput producerInput) {
		boolean isValidData = true;
		for (int i = 0; i < producerInput.getProducerCommissionOptions().size(); i++) {
			ProducerCommissionOptions producerCommissionOptions = producerInput.getProducerCommissionOptions().get(i);
			if (producerCommissionOptions.getProductCode().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Product Code", HttpStatus.BAD_REQUEST));
			} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAgentPlan.class, "PlanCode",
					producerCommissionOptions.getProductCode().toString())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Product Code", HttpStatus.BAD_REQUEST));
			}

			if (!producerCommissionOptions.getCommissionOptInd1().trim().equals("")) {
				if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAgentPlan.class,
						"CommissionOptInd1", producerCommissionOptions.getCommissionOptInd1().toString())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Invalid Commission Option1", HttpStatus.BAD_REQUEST));
				}
			}

			if (!producerCommissionOptions.getCommissionOptInd2().trim().equals("")) {
				if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAgentPlan.class,
						"CommissionOptInd2", producerCommissionOptions.getCommissionOptInd2().toString())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Invalid Commission Option2", HttpStatus.BAD_REQUEST));
				}
			}

			if (!producerCommissionOptions.getCommissionOptInd3().trim().equals("")) {
				if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAgentPlan.class,
						"CommissionOptInd3", producerCommissionOptions.getCommissionOptInd3().toString())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Invalid Commission Option3", HttpStatus.BAD_REQUEST));
				}
			}

			if (!producerCommissionOptions.getCommissionOptInd4().trim().equals("")) {
				if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAgentPlan.class,
						"CommissionOptInd4", producerCommissionOptions.getCommissionOptInd4().toString())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Invalid Commission Option4", HttpStatus.BAD_REQUEST));
				}
			}

			if (!producerCommissionOptions.getCommissionOptInd5().trim().equals("")) {
				if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAgentPlan.class,
						"CommissionOptInd5", producerCommissionOptions.getCommissionOptInd5().toString())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Invalid Commission Option5", HttpStatus.BAD_REQUEST));
				}
			}

			if (!producerCommissionOptions.getCommissionOptInd6().trim().equals("")) {
				if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalAgentPlan.class,
						"CommissionOptInd6", producerCommissionOptions.getCommissionOptInd6().toString())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Invalid Commission Option6", HttpStatus.BAD_REQUEST));
				}
			}
		}
		return isValidData;
	}
	
	@Override
	public boolean updateProducerData(RestServiceParam restParam, ProducerUpdateInput producerUpdateInput,
			String companyCode, String producerId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		boolean status = false;

		AgentPersonal agentPersonal = (AgentPersonal) getAgentPersonalInfo(restParam, companyCode, producerId);
		agentPersonalAgentPlanList.clear();
		;
		if (agentPersonal != null) {
			if (validateForProducerUpdate(restParam, producerUpdateInput)) {
				AgentPersonal agentPersonalData = (AgentPersonal) coreService.getBean("agentPersonal");
				agentPersonalData = agentPersonal;

				agentPersonalData = buildUpdateData(restParam, producerUpdateInput, agentPersonal, agentPersonalData);
				restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
				if (producerUpdateInput.getProducerCommissionOptions().size() > 0) {
					Iterator<ProducerCommissionOptionsUpdate> producerCommissionUpdate = producerUpdateInput
							.getProducerCommissionOptions().iterator();
					while (producerCommissionUpdate.hasNext()) {
						ProducerCommissionOptionsUpdate producerCommissionRecord = producerCommissionUpdate.next();
						if (!producerCommissionRecord.getProductCode().equalsIgnoreCase("")) {
							if (producerCommissionRecord.getAction().equalsIgnoreCase("A")) {
								if (validateUpdateCommissionOption(param, producerUpdateInput))
									buildUpdateAgentCommission(param, producerCommissionRecord);
							} else if (producerCommissionRecord.getAction().equalsIgnoreCase("U")) {
								if (agentPersonal.getAgentPersonalAgentPlan().size() == 0)
									throw new RestServiceException(new ErrorDetails(
											"Producer Commission does not exist", HttpStatus.BAD_REQUEST));
								else {

									if (validateUpdateCommissionOption(param, producerUpdateInput)) {
										for (AgentPersonalAgentPlan agentPersonalAgentPlan : agentPersonalData
												.getAgentPersonalAgentPlan()) {
											AgentPersonalAgentPlan agentPersonalAgentPlan1 = (AgentPersonalAgentPlan) getBean(
													"agentPersonalAgentPlan");
											if (agentPersonalAgentPlan.getPlanCode()
													.equalsIgnoreCase(producerCommissionRecord.getProductCode())) {
												agentPersonalAgentPlan1.setCommissionOptInd1(
														producerCommissionRecord.getCommissionOptInd1());
												agentPersonalAgentPlan1.setCommissionOptInd2(
														producerCommissionRecord.getCommissionOptInd2());
												agentPersonalAgentPlan1.setCommissionOptInd3(
														producerCommissionRecord.getCommissionOptInd3());
												agentPersonalAgentPlan1.setCommissionOptInd4(
														producerCommissionRecord.getCommissionOptInd4());
												agentPersonalAgentPlan1.setCommissionOptInd5(
														producerCommissionRecord.getCommissionOptInd5());
												agentPersonalAgentPlan1.setCommissionOptInd6(
														producerCommissionRecord.getCommissionOptInd6());
												agentPersonalAgentPlan1
														.setPlanCode(producerCommissionRecord.getProductCode());
												int pos = agentPersonalData.getAgentPersonalAgentPlan()
														.indexOf(agentPersonalAgentPlan);
												agentPersonalData.getAgentPersonalAgentPlan().remove(pos);
												agentPersonalData.getAgentPersonalAgentPlan().add(pos,
														agentPersonalAgentPlan1);
												break;
											}
										}
									}
								}
							} else if (producerCommissionRecord.getAction().equalsIgnoreCase("D")) {
								// List<ProducerCommissionOptionsUpdate> tempList = new
								// ArrayList<ProducerCommissionOptionsUpdate>();
								// tempList.add(producerCommissionRecord);
								if (agentPersonal.getAgentPersonalAgentPlan().size() == 0)
									throw new RestServiceException(new ErrorDetails(
											"Producer Commission does not exist", HttpStatus.BAD_REQUEST));
								else if (agentPersonal.getAgentPersonalAgentPlan().size() > 0) {
									for (AgentPersonalAgentPlan agentPersonalAgentPlan : agentPersonal
											.getAgentPersonalAgentPlan()) {
										if (agentPersonalAgentPlan.getPlanCode()
												.equalsIgnoreCase(producerCommissionRecord.getProductCode())) {
											int pos = agentPersonalData.getAgentPersonalAgentPlan()
													.indexOf(agentPersonalAgentPlan);
											agentPersonalData.getAgentPersonalAgentPlan().remove(pos);
											break;
										}
									}
								}
							}

						}
					}
					agentPersonalData.getAgentPersonalAgentPlan().addAll(agentPersonalAgentPlanList);
					long counter = 0;
					for (Iterator<AgentPersonalAgentPlan> iterator = agentPersonalData.getAgentPersonalAgentPlan()
							.iterator(); iterator.hasNext();) {
						iterator.next();
						counter++;
					}
					if (counter == 0) {
						// counter = 99;
					}
					agentPersonalData.setAgentPlanRecCtr(counter);
				}
				producerInqChgDelService.update(param, agentPersonalData);
				status = true;
			}
		}

		return status;
	}

	private boolean validateForProducerUpdate(RestServiceParam restParam, ProducerUpdateInput producerUpdateInput) {
		boolean isValidData = true;
		if (producerUpdateInput.getRegion().trim().equalsIgnoreCase("")) {
			isValidData = false;
			throw new NotFoundException("Missing value in the field Region ");
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonal.class, "RegionCode",
				producerUpdateInput.getRegion())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Region Code", HttpStatus.BAD_REQUEST));
		}

		if (producerUpdateInput.getStatus().trim().equalsIgnoreCase("")) {
			isValidData = false;
			throw new NotFoundException("Missing value in the field status ");
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonal.class, "AgentStatus",
				producerUpdateInput.getStatus())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Agent Status ", HttpStatus.BAD_REQUEST));
		}

		if (producerUpdateInput.getProducerType().trim().equalsIgnoreCase("")) {
			isValidData = false;
			throw new NotFoundException("Missing value in the field Producer Type");
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonal.class, "AgentType",
				producerUpdateInput.getProducerType())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Producer Type ", HttpStatus.BAD_REQUEST));
		}

		if (producerUpdateInput.getOffice().trim().equalsIgnoreCase("")) {
			isValidData = false;
			throw new NotFoundException("Missing value in the field Office");
		}
		
		if (!(producerUpdateInput.getMiscellaneousUpdateInfo().getEligibleForNetCommission().equalsIgnoreCase("Y")
				|| producerUpdateInput.getMiscellaneousUpdateInfo().getEligibleForNetCommission().equalsIgnoreCase("N")
				|| producerUpdateInput.getMiscellaneousUpdateInfo().getEligibleForNetCommission().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid Net Commission Ind ", HttpStatus.BAD_REQUEST));
		}
		
		if (!(producerUpdateInput.getMiscellaneousUpdateInfo().getEmployeeInd().equalsIgnoreCase("Y")
				|| producerUpdateInput.getMiscellaneousUpdateInfo().getEmployeeInd().equalsIgnoreCase("N")
				|| producerUpdateInput.getMiscellaneousUpdateInfo().getEmployeeInd().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid Employee Ind ", HttpStatus.BAD_REQUEST));
		}
		
		if (!(producerUpdateInput.getMiscellaneousUpdateInfo().getExcludeThisProducerIdFormPayonDemand().equalsIgnoreCase("Y")
				|| producerUpdateInput.getMiscellaneousUpdateInfo().getExcludeThisProducerIdFormPayonDemand().equalsIgnoreCase("N")
				|| producerUpdateInput.getMiscellaneousUpdateInfo().getExcludeThisProducerIdFormPayonDemand().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid POD Exclusion ", HttpStatus.BAD_REQUEST));
		}
		
		if (!(producerUpdateInput.getSsnVerified().equalsIgnoreCase("Y")
				|| producerUpdateInput.getSsnVerified().equalsIgnoreCase("N")
				|| producerUpdateInput.getSsnVerified().trim().equals(""))) {
			throw new RestServiceException(new ErrorDetails("Invalid SSN Verified", HttpStatus.BAD_REQUEST));
		}

		if (producerUpdateInput.getStatus().equalsIgnoreCase("I")) {
			if (producerUpdateInput.getInactiveBeginDate() == null
					|| producerUpdateInput.getInactiveBeginDate().toString().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails(
						"Agent status is Inactive, Inactive Begin Date is required", HttpStatus.BAD_REQUEST));
			}

			if (producerUpdateInput.getInactiveStatus().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Agent status is Inactive, Reason code is required", HttpStatus.BAD_REQUEST));
			} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonal.class, "InactiveReasonCode",
					producerUpdateInput.getInactiveStatus())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid reason for inactive status", HttpStatus.BAD_REQUEST));
			}

			if (!producerUpdateInput.getInactiveBeginDate().equalsIgnoreCase("")) {
				Date beginDate;
				Date effDate;
				try {
					beginDate = DateHelper.parseDate9s(producerUpdateInput.getInactiveBeginDate(), "yyyyMMdd");
					effDate = DateHelper.parseDate9s(producerUpdateInput.getEffectiveDate(), "yyyyMMdd");
					if (!beginDate.after(effDate)) {
						isValidData = false;
						throw new RestServiceException(new ErrorDetails(
								"The Inactive Begin Date must be greater than the Producer Effective Date",
								HttpStatus.BAD_REQUEST));
					}
				} catch (ParseException e) {
					e.printStackTrace();
					throw new RestServiceException(new ErrorDetails(e.getMessage(), HttpStatus.BAD_REQUEST));
				}

			}
			if (!producerUpdateInput.getInactiveEndDate().equalsIgnoreCase("")) {
				Date endDate;
				Date beginDate;
				try {
					endDate = DateHelper.parseDate9s(producerUpdateInput.getInactiveEndDate(), "yyyyMMdd");
					beginDate = DateHelper.parseDate9s(producerUpdateInput.getInactiveBeginDate(), "yyyyMMdd");
					if (endDate.before(beginDate)) {
						isValidData = false;
						throw new RestServiceException(new ErrorDetails(
								"Inactive End Date should be after the Inactive Begin date", HttpStatus.BAD_REQUEST));
					}
				} catch (ParseException e) {
					e.printStackTrace();
					throw new RestServiceException(new ErrorDetails(e.getMessage(), HttpStatus.BAD_REQUEST));
				}
			}
		} else {
			if (producerUpdateInput.getStatus().equalsIgnoreCase("T")) {

				if (producerUpdateInput.getTerminationDate() == null
						|| producerUpdateInput.getTerminationDate().toString().trim().equals("")) {
					isValidData = false;
					throw new RestServiceException(new ErrorDetails(
							"Agent status is Terminated, Termination Date is required", HttpStatus.BAD_REQUEST));
				}

				if (producerUpdateInput.getTerminationReason().equalsIgnoreCase("")) {

					isValidData = false;
					throw new RestServiceException(new ErrorDetails("Agent status is Terminated, Reason code is required",
							HttpStatus.BAD_REQUEST));
				} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonal.class,
						"TerminationReasonCode", producerUpdateInput.getTerminationReason())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Invalid Term Reason Code", HttpStatus.BAD_REQUEST));
				}

				if (!producerUpdateInput.getTerminationDate().equalsIgnoreCase("")) {
					if (!compareDate(producerUpdateInput.getTerminationDate())) {
						throw new RestServiceException(new ErrorDetails(
								"Termination Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
					}
				}
				if (!producerUpdateInput.getTerminationDate().equalsIgnoreCase("")
						&& !producerUpdateInput.getEffectiveDate().equalsIgnoreCase("")) {
					try {
						Date effDate;
						Date termDate;
						effDate = DateHelper.parseDate9s(producerUpdateInput.getEffectiveDate(), "yyyyMMdd");
						termDate = DateHelper.parseDate9s(producerUpdateInput.getTerminationDate(), "yyyyMMdd");
						if (effDate.after(termDate)) {
							isValidData = false;
							throw new RestServiceException(new ErrorDetails(
									"The Termination Date must be greater than the Producer Effective Date",
									HttpStatus.BAD_REQUEST));
						}
					} catch (ParseException e) {
						e.printStackTrace();
						throw new RestServiceException(new ErrorDetails(e.getMessage(), HttpStatus.BAD_REQUEST));
					}
				}
			}
		}

		if (producerUpdateInput.getMiscellaneousUpdateInfo().getEligibleForNetCommission().equalsIgnoreCase("Y")) {

			if (producerUpdateInput.getMiscellaneousUpdateInfo().getNetCommissionDate() == null || producerUpdateInput
					.getMiscellaneousUpdateInfo().getNetCommissionDate().toString().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails(
						"Eligible for Net Commissions is checked, Net Commission Eligibility Date is required field",
						HttpStatus.BAD_REQUEST));
			} else {
				if (!compareDate(producerUpdateInput.getMiscellaneousUpdateInfo().getNetCommissionDate())) {
					throw new RestServiceException(new ErrorDetails(
							"Net Commission Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
				}
			}
			if (!producerUpdateInput.getMiscellaneousUpdateInfo().getNetCommissionDate().equalsIgnoreCase("")
					&& !producerUpdateInput.getEffectiveDate().equalsIgnoreCase("")) {
				Date netCommDate;
				Date effDate;
				try {
					netCommDate = DateHelper.parseDate9s(
							producerUpdateInput.getMiscellaneousUpdateInfo().getNetCommissionDate(), "yyyyMMdd");
					effDate = DateHelper.parseDate9s(producerUpdateInput.getEffectiveDate(), "yyyyMMdd");
					if (netCommDate.before(effDate)) {
						isValidData = false;
						throw new RestServiceException(new ErrorDetails(
								"Net Commission Eligibility Date must be on or after the Producer Effective Date",
								HttpStatus.BAD_REQUEST));
					}
				} catch (ParseException e) {
					e.printStackTrace();
					throw new RestServiceException(new ErrorDetails(e.getMessage(), HttpStatus.BAD_REQUEST));
				}

			}
		}

		if (producerUpdateInput.getMiscellaneousUpdateInfo().getEoPolicyNumber() != null
				&& !producerUpdateInput.getMiscellaneousUpdateInfo().getEoPolicyNumber().equalsIgnoreCase("")) {
			if (producerUpdateInput.getMiscellaneousUpdateInfo().getEoEffectiveDate().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Please enter E&O Effective Date", HttpStatus.BAD_REQUEST));
			} else {
				if (!compareDate(producerUpdateInput.getMiscellaneousUpdateInfo().getEoEffectiveDate())) {
					throw new RestServiceException(new ErrorDetails(
							"EO Effective Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
				}
			}

			if (producerUpdateInput.getMiscellaneousUpdateInfo().getEoEndDate().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Please enter E&O End Date", HttpStatus.BAD_REQUEST));
			} else {
				if (!compareDate(producerUpdateInput.getMiscellaneousUpdateInfo().getEoEndDate())) {
					throw new RestServiceException(new ErrorDetails(
							"EO End Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
				}
			}
			if (!producerUpdateInput.getMiscellaneousUpdateInfo().getEoEndDate().equalsIgnoreCase("")
					&& !producerUpdateInput.getMiscellaneousUpdateInfo().getEoEffectiveDate().equalsIgnoreCase("")) {
				Date eoEffDate;
				Date eoEndDate;
				try {
					eoEffDate = DateHelper.parseDate9s(
							producerUpdateInput.getMiscellaneousUpdateInfo().getEoEffectiveDate(), "yyyyMMdd");
					eoEndDate = DateHelper.parseDate9s(producerUpdateInput.getMiscellaneousUpdateInfo().getEoEndDate(),
							"yyyyMMdd");
					if (!eoEffDate.before(eoEndDate)) {
						isValidData = false;
						throw new RestServiceException(new ErrorDetails(
								"E&O End Date must be greater than the E&O Effective Date", HttpStatus.BAD_REQUEST));
					}
				} catch (ParseException e) {
					e.printStackTrace();
					throw new RestServiceException(new ErrorDetails(e.getMessage(), HttpStatus.BAD_REQUEST));
				}

			}
		} else if (!producerUpdateInput.getMiscellaneousUpdateInfo().getEoEndDate().equalsIgnoreCase("")
				|| !producerUpdateInput.getMiscellaneousUpdateInfo().getEoEffectiveDate().equalsIgnoreCase("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("E&O End Date and E&O Effective Date are entered, Policy Number not entered",
							HttpStatus.BAD_REQUEST));
		}

		if (producerUpdateInput.getStatus().equalsIgnoreCase("A")
				|| producerUpdateInput.getStatus().equalsIgnoreCase("V")) {
			if (!producerUpdateInput.getInactiveBeginDate().equalsIgnoreCase("")
					|| !producerUpdateInput.getInactiveEndDate().equalsIgnoreCase("")
					|| !producerUpdateInput.getInactiveStatus().equalsIgnoreCase("")
					|| !producerUpdateInput.getTerminationDate().equalsIgnoreCase("")
					|| !producerUpdateInput.getTerminationReason().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Please enter valid status", HttpStatus.BAD_REQUEST));
			}
		}

		if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonal.class, "holdCode",
				producerUpdateInput.getMiscellaneousUpdateInfo().getHoldingCompensation())
				&& (!producerUpdateInput.getMiscellaneousUpdateInfo().getHoldingCompensation().trim().equals(""))) {
			throw new RestServiceException(
					new ErrorDetails("Invalid Holding Compensation  Code ", HttpStatus.BAD_REQUEST));
		}

		if (!validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonal.class, "advanceInterestRateCode",
				producerUpdateInput.getMiscellaneousUpdateInfo().getAdvanceInterestRate())
				&& (!producerUpdateInput.getMiscellaneousUpdateInfo().getAdvanceInterestRate().trim().equals(""))) {
			throw new RestServiceException(
					new ErrorDetails("Invalid Advance Interest Rate Code ", HttpStatus.BAD_REQUEST));
		}
		return isValidData;
	}

	private AgentPersonal buildUpdateData(RestServiceParam param, ProducerUpdateInput producerUpdateInput,
			AgentPersonal agentPersonal, AgentPersonal agentPersonalData) throws BusinessException {
		agentPersonalData.setMasterAgentId(DAOUtils.getJustifiedString(agentPersonal.getMasterAgentId().trim().toUpperCase(), 10));
		agentPersonalData.setMasterCompanyCode(agentPersonal.getMasterCompanyCode());
		agentPersonalData.setAgentId(DAOUtils.getJustifiedString(agentPersonal.getAgentId().trim().toUpperCase(), 10));
		agentPersonalData.setCompanyCode(agentPersonal.getCompanyCode());
		if (producerUpdateInput.getGender().equalsIgnoreCase("E"))
			agentPersonalData.setCorpTaxNumber(producerUpdateInput.getCorporateTaxId());
		else if (producerUpdateInput.getGender().equalsIgnoreCase("M")
				|| producerUpdateInput.getGender().equalsIgnoreCase("F"))
			agentPersonalData.setTaxNumber(producerUpdateInput.getSocialSecurityNumber());
		agentPersonalData.setTemplateId(producerUpdateInput.getMiscellaneousUpdateInfo().getTemplateId());
		agentPersonalData.setTemplateInd("N");
		try {
			agentPersonalData.setEffectiveDate(RestDateHelper.toDate(producerUpdateInput.getEffectiveDate()));
		} catch (BusinessObjectException e1) {
			e1.printStackTrace();
		} catch (ParseException e1) {
			e1.printStackTrace();
		}
		agentPersonalData.setSexCode(producerUpdateInput.getGender());
		agentPersonalData.setPayNameCode(producerUpdateInput.getPayNameCode());
		agentPersonalData.setAgentType(producerUpdateInput.getProducerType());
		agentPersonalData.setNationalProdNo(agentPersonal.getNationalProdNo());
		agentPersonalData.setSsnVerifyInd(producerUpdateInput.getSsnVerified());
		agentPersonalData.setCrdNumber(producerUpdateInput.getCrdNumber());
		if ((producerUpdateInput.getGender().equalsIgnoreCase("E")
				&& producerUpdateInput.getPayNameCode().equalsIgnoreCase("C"))
				|| ((producerUpdateInput.getGender().equalsIgnoreCase("F")
						|| producerUpdateInput.getGender().equalsIgnoreCase("M"))
						&& producerUpdateInput.getPayNameCode().equalsIgnoreCase("N"))) {
			agentPersonalData.setNamePrefix("");
			agentPersonalData.setFirstName("");
			agentPersonalData.setMiddleName("");
			agentPersonalData.setLastName("");
			agentPersonalData.setNameSuffix("");
			agentPersonalData.setMprNickName("");
			agentPersonalData.setMprSpouseName("");
			agentPersonalData.setCorporateName(producerUpdateInput.getCorporateName());
		} else if ((producerUpdateInput.getGender().equalsIgnoreCase("E")
				&& (producerUpdateInput.getPayNameCode().equalsIgnoreCase("I")
						|| producerUpdateInput.getPayNameCode().equalsIgnoreCase("N")))
				|| ((producerUpdateInput.getGender().equalsIgnoreCase("F")
						|| producerUpdateInput.getGender().equalsIgnoreCase("M"))
						&& producerUpdateInput.getPayNameCode().equalsIgnoreCase("C"))) {
			agentPersonalData.setNamePrefix("");
			agentPersonalData.setFirstName("");
			agentPersonalData.setMiddleName("");
			agentPersonalData.setLastName("");
			agentPersonalData.setNameSuffix("");
			agentPersonalData.setMprNickName("");
			agentPersonalData.setMprSpouseName("");
			agentPersonalData.setCorporateName("");
		} else if ((producerUpdateInput.getGender().equalsIgnoreCase("F")
				|| producerUpdateInput.getGender().equalsIgnoreCase("M"))
				&& producerUpdateInput.getPayNameCode().equalsIgnoreCase("I")) {
			agentPersonalData.setNamePrefix(producerUpdateInput.getPrefix());
			agentPersonalData.setFirstName(producerUpdateInput.getFirstName());
			agentPersonalData.setMiddleName(producerUpdateInput.getMiddleName());
			agentPersonalData.setLastName(producerUpdateInput.getLastName());
			agentPersonalData.setNameSuffix(producerUpdateInput.getSuffix());
			agentPersonalData.setMprNickName(producerUpdateInput.getNickName());
			agentPersonalData.setMprSpouseName(producerUpdateInput.getSpouseName());
			agentPersonalData.setCorporateName("");
		}
		agentPersonalData.setMprPayNameCode(producerUpdateInput.getPayNameCode());
		agentPersonalData.setAgencyNumber(producerUpdateInput.getOffice());
		agentPersonalData.setOverCtrNumber(producerUpdateInput.getDealerId());
		agentPersonalData.setMprPodEligibility(
				producerUpdateInput.getMiscellaneousUpdateInfo().getIsTheTaxidEligibleForPayOnDemand());
		agentPersonalData.setPodExclusion(
				producerUpdateInput.getMiscellaneousUpdateInfo().getExcludeThisProducerIdFormPayonDemand());
		agentPersonalData.setAgentStatus(producerUpdateInput.getStatus());
		agentPersonalData
				.setMaximumAdvanceBalance(producerUpdateInput.getMiscellaneousUpdateInfo().getMaximumAdvanceBalance());
		agentPersonalData
				.setAdvanceInterestRateCode(producerUpdateInput.getMiscellaneousUpdateInfo().getAdvanceInterestRate());
		agentPersonalData
				.setNetCommissionInd(producerUpdateInput.getMiscellaneousUpdateInfo().getEligibleForNetCommission());
		if (producerUpdateInput.getMiscellaneousUpdateInfo().getEligibleForNetCommission().equalsIgnoreCase("Y")) {
			try {
				agentPersonalData.setNetCommEligibilityDate(
						RestDateHelper.toDate(producerUpdateInput.getMiscellaneousUpdateInfo().getNetCommissionDate()));
			} catch (ParseException pex) {
				throw new RestServiceException(new ErrorDetails(
						"Please enter a valid  date  format in the field Net Commission Eligibility Date",
						HttpStatus.BAD_REQUEST));
			}
		}

		agentPersonalData.setProtectedCommissionLimit(
				producerUpdateInput.getMiscellaneousUpdateInfo().getProtectedCommissionLimit());
		agentPersonalData
				.setMinCheckOverride(producerUpdateInput.getMiscellaneousUpdateInfo().getMinimumCheckOverride());
		agentPersonalData.setMinCheckOverrideInd("N");
		agentPersonalData.setRegionCode(producerUpdateInput.getRegion());
		agentPersonalData.setHoldCode(producerUpdateInput.getMiscellaneousUpdateInfo().getHoldingCompensation());
		agentPersonalData.setEmployeeInd(producerUpdateInput.getMiscellaneousUpdateInfo().getEmployeeInd());
		agentPersonalData.setEoPolicyNumber(producerUpdateInput.getMiscellaneousUpdateInfo().getEoPolicyNumber());
		agentPersonalData.setDebtMgmtGroupInd("N");

		if (!producerUpdateInput.getMiscellaneousUpdateInfo().getEoPolicyNumber().equalsIgnoreCase("")) {
			if (!producerUpdateInput.getMiscellaneousUpdateInfo().getEoEffectiveDate().trim().equals("")) {
				try {
					agentPersonalData.setEoEffectiveDate(RestDateHelper
							.toDate(producerUpdateInput.getMiscellaneousUpdateInfo().getEoEffectiveDate()));
				} catch (ParseException pex) {
					throw new RestServiceException(
							new ErrorDetails("Please enter a valid  date  format in the field EO Effective Date",
									HttpStatus.BAD_REQUEST));
				}
			}
			if (!producerUpdateInput.getMiscellaneousUpdateInfo().getEoEndDate().trim().equals("")) {
				try {
					agentPersonalData.setEoEndDate(
							RestDateHelper.toDate(producerUpdateInput.getMiscellaneousUpdateInfo().getEoEndDate()));
				} catch (ParseException pex) {
					throw new RestServiceException(new ErrorDetails(
							"Please enter a valid  date  format in the field EO End Date", HttpStatus.BAD_REQUEST));
				}
			}
		} else {
			agentPersonalData.setEoEffectiveDate(null);
			agentPersonalData.setEoEndDate(null);
		}
		agentPersonalData.setUserArea1(producerUpdateInput.getMiscellaneousUpdateInfo().getUserArea1());
		agentPersonalData.setUserArea2(producerUpdateInput.getMiscellaneousUpdateInfo().getUserArea2());
		if (!producerUpdateInput.getMiscellaneousUpdateInfo().getHoldingCompensation().trim().equals("")
				&& !producerUpdateInput.getMiscellaneousUpdateInfo().getHoldingCompensation().equals("N")
				&& agentPersonalData.getDebtMgmtGroupNum() != 0) {
			agentPersonalData.setDebtMgmtGroupNum(0L);
			agentPersonalData.setDebtMgmtGroupInd("N");
		}
		
		if (producerUpdateInput.getStatus().equalsIgnoreCase("I")) {
			if (!producerUpdateInput.getInactiveBeginDate().trim().equals("")) {
				try {
					agentPersonalData
							.setInactiveBeginDate(RestDateHelper.toDate(producerUpdateInput.getInactiveBeginDate()));
				} catch (ParseException pex) {
					throw new RestServiceException(
							new ErrorDetails("Please enter a valid  date  format in the field Inactive Begin Date",
									HttpStatus.BAD_REQUEST));
				}
			}

			if (!producerUpdateInput.getInactiveEndDate().trim().equals("")) {
				try {
					agentPersonalData
							.setInactiveEndDate(RestDateHelper.toDate(producerUpdateInput.getInactiveEndDate()));
				} catch (ParseException pex) {
					throw new RestServiceException(
							new ErrorDetails("Please enter a valid  date  format in the field Inactive End Date",
									HttpStatus.BAD_REQUEST));
				}
			}

			agentPersonalData.setInactiveReasonCode(producerUpdateInput.getInactiveStatus());
		} else {
			agentPersonalData.setInactiveBeginDate(null);
			agentPersonalData.setInactiveEndDate(null);
			agentPersonalData.setInactiveReasonCode("");
		}
		
		if (producerUpdateInput.getStatus().equalsIgnoreCase("T")) {
			if (!producerUpdateInput.getTerminationDate().trim().equals("")) {
				try {
					agentPersonalData
							.setTerminationDate(RestDateHelper.toDate(producerUpdateInput.getTerminationDate()));
				} catch (ParseException pex) {
					throw new RestServiceException(
							new ErrorDetails("Please enter a valid  date  format in the field Termination Date",
									HttpStatus.BAD_REQUEST));
				}
			}

			agentPersonalData.setTerminationReasonCode(producerUpdateInput.getTerminationReason());
		} else {
			agentPersonalData.setTerminationDate(null);
			agentPersonalData.setTerminationReasonCode("");
		}
		agentPersonalData.setTimeStamp(agentPersonal.getTimeStamp());
		return agentPersonalData;
	}

	private boolean validateUpdateCommissionOption(ServiceParam param, ProducerUpdateInput producerUpdateInput) {
		boolean isValidData = true;
		for (int i = 0; i < producerUpdateInput.getProducerCommissionOptions().size(); i++) {
			ProducerCommissionOptionsUpdate producerCommissionOptions = producerUpdateInput
					.getProducerCommissionOptions().get(i);
			if (producerCommissionOptions.getProductCode().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Product Code", HttpStatus.BAD_REQUEST));
			} else if (!validateFieldValueFromAVM(param.getUserContext(), AgentPersonalAgentPlan.class, "PlanCode",
					producerCommissionOptions.getProductCode().toString())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Product Code", HttpStatus.BAD_REQUEST));
			}

			if (!producerCommissionOptions.getCommissionOptInd1().trim().equals("")) {
				if (!validateFieldValueFromAVM(param.getUserContext(), AgentPersonalAgentPlan.class,
						"CommissionOptInd1", producerCommissionOptions.getCommissionOptInd1().toString())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Invalid Commission Option1", HttpStatus.BAD_REQUEST));
				}
			}

			if (!producerCommissionOptions.getCommissionOptInd2().trim().equals("")) {
				if (!validateFieldValueFromAVM(param.getUserContext(), AgentPersonalAgentPlan.class,
						"CommissionOptInd2", producerCommissionOptions.getCommissionOptInd2().toString())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Invalid Commission Option2", HttpStatus.BAD_REQUEST));
				}
			}

			if (!producerCommissionOptions.getCommissionOptInd3().trim().equals("")) {
				if (!validateFieldValueFromAVM(param.getUserContext(), AgentPersonalAgentPlan.class,
						"CommissionOptInd3", producerCommissionOptions.getCommissionOptInd3().toString())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Invalid Commission Option3", HttpStatus.BAD_REQUEST));
				}
			}

			if (!producerCommissionOptions.getCommissionOptInd4().trim().equals("")) {
				if (!validateFieldValueFromAVM(param.getUserContext(), AgentPersonalAgentPlan.class,
						"CommissionOptInd4", producerCommissionOptions.getCommissionOptInd4().toString())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Invalid Commission Option4", HttpStatus.BAD_REQUEST));
				}
			}

			if (!producerCommissionOptions.getCommissionOptInd5().trim().equals("")) {
				if (!validateFieldValueFromAVM(param.getUserContext(), AgentPersonalAgentPlan.class,
						"CommissionOptInd5", producerCommissionOptions.getCommissionOptInd5().toString())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Invalid Commission Option5", HttpStatus.BAD_REQUEST));
				}
			}

			if (!producerCommissionOptions.getCommissionOptInd6().trim().equals("")) {
				if (!validateFieldValueFromAVM(param.getUserContext(), AgentPersonalAgentPlan.class,
						"CommissionOptInd6", producerCommissionOptions.getCommissionOptInd6().toString())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Invalid Commission Option6", HttpStatus.BAD_REQUEST));
				}
			}
		}
		return isValidData;
	}

	private void buildUpdateAgentCommission(ServiceParam param,
			ProducerCommissionOptionsUpdate producerCommissionRecord) throws BusinessException {
		AgentPersonalAgentPlan agentPersonalAgentPlan = (AgentPersonalAgentPlan) getBean("agentPersonalAgentPlan");

		if (!producerCommissionRecord.getProductCode().trim().equals("")) {

			agentPersonalAgentPlan.setPlanCode(producerCommissionRecord.getProductCode());

			if (producerCommissionRecord.getCommissionOptInd1().equalsIgnoreCase("Y")) {
				agentPersonalAgentPlan.setCommissionOptInd1("Y");
			} else
				agentPersonalAgentPlan.setCommissionOptInd1("N");

			if (producerCommissionRecord.getCommissionOptInd2().equalsIgnoreCase("Y")) {
				agentPersonalAgentPlan.setCommissionOptInd2("Y");
			} else
				agentPersonalAgentPlan.setCommissionOptInd2("N");

			if (producerCommissionRecord.getCommissionOptInd3().equalsIgnoreCase("Y")) {
				agentPersonalAgentPlan.setCommissionOptInd3("Y");
			} else
				agentPersonalAgentPlan.setCommissionOptInd3("N");

			if (producerCommissionRecord.getCommissionOptInd4().equalsIgnoreCase("Y")) {
				agentPersonalAgentPlan.setCommissionOptInd4("Y");
			} else
				agentPersonalAgentPlan.setCommissionOptInd4("N");

			if (producerCommissionRecord.getCommissionOptInd5().equalsIgnoreCase("Y")) {
				agentPersonalAgentPlan.setCommissionOptInd5("Y");
			} else
				agentPersonalAgentPlan.setCommissionOptInd5("N");

			if (producerCommissionRecord.getCommissionOptInd6().equalsIgnoreCase("Y")) {
				agentPersonalAgentPlan.setCommissionOptInd6("Y");
			} else
				agentPersonalAgentPlan.setCommissionOptInd6("N");

			agentPersonalAgentPlanList.add(agentPersonalAgentPlan);
		}
	}

	@Override
	public boolean deleteProducerFromApr(RestServiceParam restParam, String decryptedCompanyCode,
			String decryptedProducerId) throws BusinessException {

		boolean status = false;
		ServiceParam param = restParam.getServiceParam();
		AgentPersonal agentPersonal = getAgentPersonalInfo(restParam, decryptedCompanyCode, decryptedProducerId);
		if (agentPersonal != null) {
			producerInqChgDelService.delete(param, agentPersonal);
			status = true;
		} else {
			throw new NotFoundException("Producer Details not found");
		}

		return status;
	}
	
	public void validateGoalDeleteData(ServiceParam param, GoalDeleteInput goal) {
		if (goal.getBeginDate().equalsIgnoreCase("") || goal.getBeginDate() == null) {
			throw new RestServiceException(new ErrorDetails("Please enter Begin Date", HttpStatus.BAD_REQUEST));
		}

		if (goal.getTargetDate().equalsIgnoreCase("") || goal.getTargetDate() == null) {
			throw new RestServiceException(new ErrorDetails("Please enter Target Date", HttpStatus.BAD_REQUEST));
		}
		if (goal.getGoalAmount().equals(0.0) || goal.getGoalAmount() == null) {
			throw new RestServiceException(new ErrorDetails("Please enter Goal Amount", HttpStatus.BAD_REQUEST));
		}
		if (goal.getGoalLevel().equalsIgnoreCase("") || goal.getGoalLevel() == null) {
			throw new RestServiceException(new ErrorDetails("Please enter Goal Level", HttpStatus.BAD_REQUEST));
		}
		if (goal.getGoalType().equalsIgnoreCase("") || goal.getGoalType() == null) {
			throw new RestServiceException(new ErrorDetails("Please enter Goal Type", HttpStatus.BAD_REQUEST));
		}
		if (!validateFieldValueFromAVM(param.getUserContext(), ProducerGoalRecord.class, "goalType",
				goal.getGoalType())) {
			throw new RestServiceException(new ErrorDetails("Please enter a valid goal type", HttpStatus.BAD_REQUEST));
		}

		if (!validateFieldValueFromAVM(param.getUserContext(), ProducerGoalRecord.class, "goalLevel",
				goal.getGoalLevel())) {
			throw new RestServiceException(new ErrorDetails("Please enter a valid goal level", HttpStatus.BAD_REQUEST));
		}
	}
	
	public boolean deleteGoalRecord(RestServiceParam restParam, GoalDeleteInput goalInput,String producerId,  String companyCode)
			throws BusinessException, ParseException {
		boolean isDeleted = false;
		ServiceParam param = restParam.getServiceParam();
		//validateGoalData(param, goalInput);
		validateGoalData(goalInput.getBeginDate(),goalInput.getTargetDate(),goalInput.getGoalLevel(),
				goalInput.getGoalType(),goalInput.getProducerProfile(),goalInput.getGoalAmount());
		validateAVMValues(param, goalInput.getGoalType(), goalInput.getGoalLevel());
		ProducerGoalIndex producerGoalIndex = getGoalIndexData(param, companyCode, producerId);
		if (producerGoalIndex != null) {
			for (Iterator<ProducerGoalIndexGoalAchievementOccurs> iterator = producerGoalIndex
					.getProducerGoalIndexGoalAchievementOccurs().iterator(); iterator.hasNext();) {
				ProducerGoalIndexGoalAchievementOccurs goalObj = iterator.next();
				if ((goalObj.getAgentProfile().equalsIgnoreCase(goalInput.getProducerProfile()))
						&& (goalObj.getGoalLevel().equalsIgnoreCase(goalInput.getGoalLevel()))
						&& (goalObj.getGoalType().equalsIgnoreCase(goalInput.getGoalType()))
						&& (goalObj.getBeginDate().equals(RestDateHelper.toDate(goalInput.getBeginDate())))
						&& (goalObj.getTargetDate().equals(RestDateHelper.toDate(goalInput.getTargetDate())))
						&& (goalObj.getGoalAmount().equals(goalInput.getGoalAmount()))) {
					ProducerGoalRecord producerGoalRecord = buildDeleteRecord(goalObj);
					if (goalInput.getGoalLevel().equalsIgnoreCase("01")) {
						producerGoalRecord.setCompanyCode("TCC");
						AprModel aprResult = getProducerData(param, companyCode, producerId);
						producerGoalRecord.setMstrAgentId(aprResult.getMstrAgentId());
					} else if (goalInput.getGoalLevel().equalsIgnoreCase("02")
							|| goalInput.getGoalLevel().equalsIgnoreCase("03")) {
						producerGoalRecord.setCompanyCode(companyCode);
						producerGoalRecord.setAgentId(DAOUtils.getJustifiedString(producerId.trim().toUpperCase(), 10));
					}
					restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
					producerGoalsService.delete(restParam.getServiceParam(), producerGoalRecord);
					isDeleted = true;
				} /*
					 * else throw new NotFoundException("Record Not Found");
					 */
			}
		} else {
			throw new RestServiceException(new ErrorDetails(" Record Not Found", HttpStatus.BAD_REQUEST));
		}
		if (!isDeleted) {
			throw new RestServiceException(new ErrorDetails(" Record Not Found", HttpStatus.BAD_REQUEST));
		}
		return isDeleted;
	}
	
	private ProducerGoalIndex getGoalIndexData(ServiceParam param, String companyCode, String producerId) 
			throws  BusinessException{
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(producerId);
		inquiryRequest.setGoalLevel("02");

		ProducerGoalIndex producerGoalIndex = (ProducerGoalIndex) producerGoalsService.inquireAgents(param,
				inquiryRequest);
		return producerGoalIndex;
	}
	
	private AprModel getProducerData(ServiceParam param, String companyCode, String producerId) 
			throws DataAccessException, BusinessException {
		ProducerAuthorizationLicenseService producerRecord = (ProducerAuthorizationLicenseService) coreService
				.getBean("producerAuthorizationLicenseService");
		AprModel request = (AprModelImpl) getBean("aprModel");
		request.setCompanyCode(companyCode);
		request.setAgentId(DAOUtils.getJustifiedString(producerId.trim().toUpperCase(), 10));
		AprModel aprResult = null;
		aprResult = producerRecord.inquireAPRByCompanyCodeAgentId(request, param.getUserContext());

		if (aprResult == null || aprResult.getMstrAgentId() == null) {
			throw new RestServiceException(new ErrorDetails("Producer does not exist", HttpStatus.BAD_REQUEST));
		}
		return aprResult;
	}
	
	private ProducerGoalRecord buildDeleteRecord(ProducerGoalIndexGoalAchievementOccurs goalObj) 
			throws BusinessObjectException {
		ProducerGoalRecord producerGoalRecord = (ProducerGoalRecord) getBean("producerGoalRecord");

		producerGoalRecord.setLastChangeDate(new Date(System.currentTimeMillis()));
		producerGoalRecord.setAgentProfile(goalObj.getAgentProfile());
		producerGoalRecord.setBeginDate(goalObj.getBeginDate());
		producerGoalRecord.setGoalAmount(goalObj.getGoalAmount());
		producerGoalRecord.setGoalLevel(goalObj.getGoalLevel());
		producerGoalRecord.setGoalType(goalObj.getGoalType());
		producerGoalRecord.setTargetDate(goalObj.getTargetDate());
		producerGoalRecord.setActualAmount(goalObj.getActualAmount());
		
		producerGoalRecord.setAgencyId(goalObj.getAgencyId());
		producerGoalRecord.setLastChangeDate(new Date(System.currentTimeMillis()));
		producerGoalRecord.setLastChangeOperator(goalObj.getLastChangeOperator());
		producerGoalRecord.setTimeStamp(goalObj.getTimeStamp());
		// producerGoalRecord.setLastChangeDate(goalObj.getLastChangeDate());

		return producerGoalRecord;
	}
	
	@Override
	public boolean addGoal(RestServiceParam restParam, ProducerGoalInput goalInput, String companyCode, String agentId)
			throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		boolean counter = false;
		try {
			if (goalInput != null) {
				ProducerGoalRecord producerGoalRecord = buildGoalDataForInsertion(param, goalInput);
				if (producerGoalRecord.getGoalLevel().equalsIgnoreCase("01")) {
					producerGoalRecord.setCompanyCode("TCC");
					AprModel aprResult = getProducerData(param, companyCode, agentId);
					producerGoalRecord.setMstrAgentId(aprResult.getMstrAgentId());
					producerGoalRecord.setLastChangeDate(new Date(System.currentTimeMillis()));
					producerGoalRecord.setLastChangeOperator(param.getUserContext().getUserId());
				}

				if (producerGoalRecord.getGoalLevel().equalsIgnoreCase("02")) {
					producerGoalRecord.setCompanyCode(companyCode);
					producerGoalRecord.setAgentId(DAOUtils.getJustifiedString(agentId.trim().toUpperCase(), 10));
					producerGoalRecord.setLastChangeDate(new Date(System.currentTimeMillis()));
					producerGoalRecord.setLastChangeOperator(param.getUserContext().getUserId());
				}

				if (producerGoalRecord.getGoalLevel().equalsIgnoreCase("03")) {
					producerGoalRecord.setCompanyCode(companyCode);
					producerGoalRecord.setAgentId(DAOUtils.getJustifiedString(agentId.trim().toUpperCase(), 10));
					producerGoalRecord.setAgentProfile(goalInput.getProducerProfile());
					producerGoalRecord.setLastChangeDate(new Date(System.currentTimeMillis()));
					producerGoalRecord.setLastChangeOperator(param.getUserContext().getUserId());
				}

				param.getUserContext().setCompanyCode(companyCode.toUpperCase());

				producerGoalsService.add(param, producerGoalRecord);
				counter = true;
			}
		} finally {
			userContext.setProductCode(null);
		}
		return counter;
	}

	public ProducerGoalRecord buildGoalDataForInsertion(ServiceParam param, ProducerGoalInput goalInput)
			throws BusinessObjectException {
		//validateAddInput(param, goalInput);
		validateGoalData(goalInput.getBeginDate(),goalInput.getTargetDate(),goalInput.getGoalLevel(),
				goalInput.getGoalType(),goalInput.getProducerProfile(),goalInput.getGoalAmount());
		validateAVMValues(param, goalInput.getGoalType(), goalInput.getGoalLevel());
		ProducerGoalRecord goal = (ProducerGoalRecord) getBean("producerGoalRecord");
		if (goalInput.getBeginDate() != null && !goalInput.getBeginDate().isEmpty()) {
			try {
				goal.setBeginDate(RestDateHelper.toDate(goalInput.getBeginDate()));
			} catch (ParseException e) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid  date  format", HttpStatus.BAD_REQUEST));
			}
		} else {
			throw new RestServiceException(new ErrorDetails("Please enter a valid Begin date", HttpStatus.BAD_REQUEST));
		}
		goal.setGoalType(goalInput.getGoalType());
		goal.setGoalAmount(goalInput.getGoalAmount());
		goal.setGoalLevel(goalInput.getGoalLevel());
		if (goalInput.getTargetDate() != null && !goalInput.getTargetDate().isEmpty()) {
			try {
				goal.setTargetDate(RestDateHelper.toDate(goalInput.getTargetDate()));
			} catch (ParseException e) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid  date  format", HttpStatus.BAD_REQUEST));
			}
		} else {
			throw new RestServiceException(
					new ErrorDetails("Please enter a valid Target date", HttpStatus.BAD_REQUEST));
		}
		if (goalInput.getAchivementDate() != null && !goalInput.getAchivementDate().isEmpty()) {
			try {
				goal.setAchievementDate(RestDateHelper.toDate(goalInput.getAchivementDate()));
			} catch (ParseException e) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid  date  format", HttpStatus.BAD_REQUEST));
			}
		} else {
			try {
				goal.setAchievementDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}

		if (goalInput.getStatusDate() != null && !goalInput.getStatusDate().isEmpty()) {
			try {
				goal.setStatusDate(RestDateHelper.toDate(goalInput.getStatusDate()));
			} catch (ParseException e) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid  date  format", HttpStatus.BAD_REQUEST));
			}
		} else {
			try {
				goal.setStatusDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} catch (BusinessObjectException e) {
				e.printStackTrace();
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}

		if (goal.getBeginDate().after(goal.getTargetDate()) || goal.getBeginDate().after(goal.getStatusDate())
				|| goal.getBeginDate().after(goal.getAchievementDate())) {
			throw new RestServiceException(
					new ErrorDetails("Begin date must be less than or equal to the Target, Status and Achievement date",
							HttpStatus.BAD_REQUEST));
		}

		return goal;
	}
	
	private void validateGoalData(String beginDate,String targetDate, String goalLevel, String goalType,
			String producerProfile, Double goalAmount) {
		if (beginDate.equalsIgnoreCase("") || beginDate == null) {
			throw new RestServiceException(new ErrorDetails("Please enter Begin Date", HttpStatus.BAD_REQUEST));
		} else if (beginDate != null && !beginDate.isEmpty()) {
			try {
				RestDateHelper.toDate(beginDate);
			} catch (ParseException e) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid  date  format", HttpStatus.BAD_REQUEST));
			}
		}

		if (targetDate.equalsIgnoreCase("") || targetDate == null) {
			throw new RestServiceException(new ErrorDetails("Please enter Target Date", HttpStatus.BAD_REQUEST));
		} else if (targetDate != null && !targetDate.isEmpty()) {
			try {
				RestDateHelper.toDate(targetDate);
			} catch (ParseException e) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid  date  format", HttpStatus.BAD_REQUEST));
			}
		}
		if (goalLevel.equalsIgnoreCase("") || goalLevel == null) {
			throw new RestServiceException(new ErrorDetails("Please enter Goal Level", HttpStatus.BAD_REQUEST));
		}
		if (goalType.equalsIgnoreCase("") || goalType == null) {
			throw new RestServiceException(new ErrorDetails("Please enter Goal Type", HttpStatus.BAD_REQUEST));
		}
		if (goalLevel.equalsIgnoreCase("03")) {
			if (producerProfile.equalsIgnoreCase("") || producerProfile == null) {
				throw new RestServiceException(
						new ErrorDetails("Please enter Producer Profile", HttpStatus.BAD_REQUEST));
			}
		} else if (goalLevel.equalsIgnoreCase("01") || goalLevel.equalsIgnoreCase("02")) {
			if (!producerProfile.isEmpty()) {
				throw new RestServiceException(
						new ErrorDetails("Producer Profile is not Required", HttpStatus.BAD_REQUEST));
			}

		}
		if (goalAmount.equals(0.0) || goalAmount == null) {
			throw new RestServiceException(new ErrorDetails("Please enter Goal Amount", HttpStatus.BAD_REQUEST));
		}

	}
	
	private void validateAVMValues( ServiceParam param,String goalType, String goalLevel ) {
		if (!validateFieldValueFromAVM(param.getUserContext(), ProducerGoalRecord.class, "goalType",
				goalType)) {
			throw new RestServiceException(new ErrorDetails("Please enter a valid goal type", HttpStatus.BAD_REQUEST));
		}

		if (!validateFieldValueFromAVM(param.getUserContext(), ProducerGoalRecord.class, "goalLevel",
				goalLevel)) {
			throw new RestServiceException(new ErrorDetails("Please enter a valid goal level", HttpStatus.BAD_REQUEST));
		}
	}
	
	@Override
	public ProducerGoalResponse getProducerGoalData(RestServiceParam restParam, String companyCode,
			String producerId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		ProducerGoalIndex producerGoalIndex = null;
		producerGoalIndex = getGoalIndexData(param, companyCode, producerId);

		if (producerGoalIndex != null) {
			ProducerGoalResponse goalData = new ProducerGoalResponse();
			goalData.setGoalList(new ArrayList<Goal>());
			for (Iterator<ProducerGoalIndexGoalAchievementOccurs> iterator = producerGoalIndex
					.getProducerGoalIndexGoalAchievementOccurs().iterator(); iterator.hasNext();) {
				ProducerGoalIndexGoalAchievementOccurs goalObj = iterator.next();
				Goal goal = new Goal();
				goal.setBeginDate(goalObj.getBeginDate());
				goal.setTargetDate(goalObj.getTargetDate());
				goal.setGoalType(goalObj.getGoalType());
				goal.setGoalLevel(goalObj.getGoalLevel());
				goal.setGoalAmount(goalObj.getGoalAmount());
				goal.setProducerProfile(goalObj.getAgentProfile());
				goal.setAchivementDate(goalObj.getAchievementDate());
				goal.setActualAmount(goalObj.getActualAmount());
				goal.setStatusDate(goalObj.getStatusDate());
				goal.setLastChangedBy(goalObj.getLastChangeOperator());
				goal.setLastChangedDate(goalObj.getLastChangeDate());
				goalData.getGoalList().add(goal);
			}
			return goalData;
		} else {
			throw new NotFoundException("Goal List  not found");
		}
	}
	
	@Override
	public boolean updateGoal(RestServiceParam restParam, ProducerGoalInput goalInput, String companyCode, String producerId)
			throws BusinessException, ParseException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		boolean isUpdate = false;
		validateGoalData(goalInput.getBeginDate(),goalInput.getTargetDate(),goalInput.getGoalLevel(),
				goalInput.getGoalType(),goalInput.getProducerProfile(),goalInput.getGoalAmount());
		validateAVMValues(param, goalInput.getGoalType(), goalInput.getGoalLevel());
		try {
			if (goalInput != null) {

				ProducerGoalIndex producerGoalIndex = getGoalIndexData(param, companyCode, producerId);
				if (producerGoalIndex != null) {
					for (Iterator<ProducerGoalIndexGoalAchievementOccurs> iterator = producerGoalIndex
							.getProducerGoalIndexGoalAchievementOccurs().iterator(); iterator.hasNext();) {
						ProducerGoalIndexGoalAchievementOccurs goalObj = iterator.next();
						if ((goalObj.getAgentProfile().equalsIgnoreCase(goalInput.getProducerProfile()))
								&& (goalObj.getGoalLevel().equalsIgnoreCase(goalInput.getGoalLevel()))
								&& (goalObj.getGoalType().equalsIgnoreCase(goalInput.getGoalType()))
								&& (goalObj.getTargetDate().equals(RestDateHelper.toDate(goalInput.getTargetDate())))) {
							ProducerGoalRecord producerGoalRecord = buildUpdateRecord(goalObj, goalInput);

							param.getUserContext().setCompanyCode(companyCode.toUpperCase());

							producerGoalsService.update(param, producerGoalRecord);
							isUpdate = true;
						}
					}
				} else {
					throw new RestServiceException(new ErrorDetails(" Record Not Found", HttpStatus.BAD_REQUEST));
				}
				if (!isUpdate) {
					throw new RestServiceException(new ErrorDetails(" Record Not Found", HttpStatus.BAD_REQUEST));
				}
			}
		} finally {
			userContext.setProductCode(null);
		}
		return isUpdate;
	}
	
	private ProducerGoalRecord buildUpdateRecord(ProducerGoalIndexGoalAchievementOccurs goalObj, ProducerGoalInput goalInput) 
			throws BusinessObjectException {
		ProducerGoalRecord producerGoalRecord = (ProducerGoalRecord) getBean("producerGoalRecord");

		producerGoalRecord.setAgentId(goalObj.getAgentId());
		producerGoalRecord.setCompanyCode(goalObj.getCompanyCode());
		producerGoalRecord.setMstrAgentId(goalObj.getMstrAgentId());
		producerGoalRecord.setAgentProfile(goalObj.getAgentProfile());
		producerGoalRecord.setGoalLevel(goalObj.getGoalLevel());
		producerGoalRecord.setGoalType(goalObj.getGoalType());
		producerGoalRecord.setTargetDate(goalObj.getTargetDate());
		producerGoalRecord.setGoalAmount(goalInput.getGoalAmount());
		producerGoalRecord.setActualAmount(goalInput.getActualAmount());
		try {
			producerGoalRecord.setBeginDate(RestDateHelper.toDate(goalInput.getBeginDate()));
		} catch (ParseException e) {
			throw new RestServiceException(
					new ErrorDetails("Please enter a valid  date  format", HttpStatus.BAD_REQUEST));
		}
		if (!goalInput.getStatusDate().equalsIgnoreCase("")) {
			try {
				producerGoalRecord.setStatusDate(RestDateHelper.toDate(goalInput.getStatusDate()));
			} catch (ParseException e) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid  date  format", HttpStatus.BAD_REQUEST));
			}
		}else {
			try {
				producerGoalRecord.setStatusDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		if (!goalInput.getAchivementDate().equalsIgnoreCase("")) {
			try {
				producerGoalRecord.setAchievementDate(RestDateHelper.toDate(goalInput.getAchivementDate()));
			} catch (ParseException e) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid  date  format", HttpStatus.BAD_REQUEST));
			}
		}else {
			try {
				producerGoalRecord.setAchievementDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		producerGoalRecord.setLastChangeDate(new Date(System.currentTimeMillis()));
		producerGoalRecord.setLastChangeOperator(goalObj.getLastChangeOperator());
		producerGoalRecord.setTimeStamp(goalObj.getTimeStamp());

		return producerGoalRecord;
	}
	
	public ProducerAchievementResponse getProducerAchievementData(RestServiceParam restParam, String companyCode,
			String producerId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		AgentPersonal agentPersonal = fetchAgentPersonalData(restParam, companyCode, producerId);
		if(agentPersonal.getAgentPersonalAchievementArea().size()>0)
		{
			ProducerAchievementResponse achievementData = new ProducerAchievementResponse();
			achievementData.setAchievementList(new ArrayList<Achievement>());
			for(int j=0; j<agentPersonal.getAgentPersonalAchievementArea().size();j++)
			{
				Achievement achievement = new Achievement();
				achievement.setDateOfDesignation(
						agentPersonal.getAgentPersonalAchievementArea().get(j).getAchievementDate().substring(4, 6)
						+ "/" 
						+ agentPersonal.getAgentPersonalAchievementArea().get(j).getAchievementDate().substring(0, 4));
				achievement.setAchievement(agentPersonal.getAgentPersonalAchievementArea().get(j).getAchievementCode());
				achievement.setAchievementYears(agentPersonal.getAgentPersonalAchievementArea().get(j).getAchievementYears());
				achievementData.getAchievementList().add(achievement);
			}
			return achievementData;
		} else {
			throw new NotFoundException("Achievement List  not found");
		}
	}
	
	private AgentPersonal fetchAgentPersonalData(RestServiceParam restParam, String companyCode, String producerId)
			throws  BusinessException {
		ServiceParam param = restParam.getServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(producerId, 10));
		
		AgentPersonal agentPersonal = (AgentPersonal)getBean("agentPersonal");

		agentPersonal = (AgentPersonal) producerAchievementsService.inquireAgent(param, inquiryRequest);
		return agentPersonal;
	}
	
	@Override
	public boolean addAchievement(RestServiceParam restParam, ProducerAchievementInput achievementInput, String companyCode, String agentId)
			throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		boolean counter = false;
		AgentPersonal agentPersonal= fetchAgentPersonalData(restParam, companyCode,agentId);
		agentPersonal.init(restParam.getUserContext());
		validate(param,achievementInput,agentPersonal);
		try {
			if (achievementInput != null) {
				buildInputData(achievementInput,agentPersonal);
				param.getUserContext().setCompanyCode(companyCode.toUpperCase());

				producerAchievementsService.update(param, agentPersonal);
				counter = true;
			}
		} finally {
			userContext.setProductCode(null);
		}
		return counter;
	}
	
	private void buildInputData(ProducerAchievementInput achievementInput, AgentPersonal agentPersonal) 
			throws BusinessObjectException {
		AgentPersonalAchievementArea agentPersonalAchievementArea = (AgentPersonalAchievementArea)getBean("agentPersonalAchievementArea");
		agentPersonalAchievementArea.setAchievementCode(achievementInput.getAchievement());
		agentPersonalAchievementArea.setAchievementYyyyR(achievementInput.getDodYear());
		agentPersonalAchievementArea.setAchievementMmR(achievementInput.getDodMonth());
		agentPersonalAchievementArea.setAchievementYears(achievementInput.getNumberOfYearsachievementEarned());
		agentPersonal.getAgentPersonalAchievementArea().add(agentPersonalAchievementArea);
	}
	
	private void validate(ServiceParam param, ProducerAchievementInput producerAchievementInput,
			AgentPersonal agentPersonal) {
		if (agentPersonal.getAgentPersonalAchievementArea().size() >= 15) {
			throw new RestServiceException(
					new ErrorDetails("Maximum number of achievements entered (15)", HttpStatus.BAD_REQUEST));
		}

		if (producerAchievementInput.getAchievement().trim().equalsIgnoreCase("")) {
			throw new RestServiceException(
					new ErrorDetails("missing value in the field Achievement Code", HttpStatus.BAD_REQUEST));
		}
		if (!producerAchievementInput.getAchievement().trim().equalsIgnoreCase("")) {
			for (int i = 0; i < agentPersonal.getAgentPersonalAchievementArea().size(); i++) {
				if (agentPersonal.getAgentPersonalAchievementArea().get(i).getAchievementCode()
						.equals(producerAchievementInput.getAchievement())) {
					throw new RestServiceException(
							new ErrorDetails("Duplicate Achievement Code", HttpStatus.BAD_REQUEST));
				}
			}
		}

		if (producerAchievementInput.getNumberOfYearsachievementEarned().equals(Long.valueOf("0"))) {
			throw new RestServiceException(
					new ErrorDetails("missing value in the field Achievement Years", HttpStatus.BAD_REQUEST));
		}

		if (producerAchievementInput.getDodMonth().trim().equalsIgnoreCase("")) {
			throw new RestServiceException(
					new ErrorDetails("missing value in the field Date Of Designation Month", HttpStatus.BAD_REQUEST));
		}
		if (producerAchievementInput.getDodYear().trim().equalsIgnoreCase("")) {
			throw new RestServiceException(
					new ErrorDetails("missing value in the field Date Of Designation Year", HttpStatus.BAD_REQUEST));
		}
		if (!validateFieldValueFromAVM(param.getUserContext(), ProducerAchievementInput.class, "achievement",
				(producerAchievementInput.getAchievement()))) {
			throw new RestServiceException(
					new ErrorDetails("Please enter a valid Achievement Code", HttpStatus.BAD_REQUEST));
		}
		if (!validateFieldValueFromAVM(param.getUserContext(), ProducerAchievementInput.class, "dodMonth",
				(producerAchievementInput.getDodMonth()))) {
			throw new RestServiceException(
					new ErrorDetails("Please enter a valid Date Of Designation Month", HttpStatus.BAD_REQUEST));
		}
		if (!validateFieldValueFromAVM(param.getUserContext(), ProducerAchievementInput.class, "dodYear",
				(producerAchievementInput.getDodYear()))) {
			throw new RestServiceException(
					new ErrorDetails("Please enter a valid Date Of Designation Year", HttpStatus.BAD_REQUEST));
		}
	}
	
	public boolean deleteAchievementRecord(RestServiceParam restParam, AchievementDeleteInp achievementInput, String companyCode,
			String agentId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		boolean counter = false;
		AgentPersonal agentPersonal= fetchAgentPersonalData(restParam, companyCode,agentId);
		agentPersonal.init(restParam.getUserContext());
		try {
			if (achievementInput.getAchievementCode().equalsIgnoreCase("")) {
				throw new RestServiceException(
						new ErrorDetails("missing value in the field Achievement Code", HttpStatus.BAD_REQUEST));

			} else if (!validateFieldValueFromAVM(param.getUserContext(), ProducerAchievementInput.class, "achievement",
					achievementInput.getAchievementCode())) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid Achievement Code", HttpStatus.BAD_REQUEST));
			} else {
				for (int i = 0; i < agentPersonal.getAgentPersonalAchievementArea().size(); i++) {
					if (agentPersonal.getAgentPersonalAchievementArea().get(i).getAchievementCode()
							.equalsIgnoreCase(achievementInput.getAchievementCode())) {
						agentPersonal.getAgentPersonalAchievementArea()
								.remove(agentPersonal.getAgentPersonalAchievementArea().get(i));
						counter = true;
					}
				}
				param.getUserContext().setCompanyCode(companyCode.toUpperCase());

				producerAchievementsService.update(param, agentPersonal);
			}
			if (!counter) {
				throw new RestServiceException(new ErrorDetails(" Record Not Found", HttpStatus.BAD_REQUEST));
			}
		} finally {
			userContext.setProductCode(null);
		}
		return counter;
	}
	
	public boolean updateAchievement(RestServiceParam restParam, AchievementUpdateInput achievementInput, String companyCode, String agentId)
			throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		boolean counter = false;
		AgentPersonal agentPersonal = fetchAgentPersonalData(restParam, companyCode, agentId);
		agentPersonal.init(restParam.getUserContext());
		validate(param, achievementInput, agentPersonal);
		try {
			if (achievementInput != null) {
				if (!agentPersonal.getAgentPersonalAchievementArea().isEmpty()) {
					for (int i = 0; i < agentPersonal.getAgentPersonalAchievementArea().size(); i++) {
						if (agentPersonal.getAgentPersonalAchievementArea().get(i).getAchievementCode()
								.equalsIgnoreCase(achievementInput.getOldAchievement())) {
							agentPersonal.getAgentPersonalAchievementArea()
									.remove(agentPersonal.getAgentPersonalAchievementArea().get(i));
							counter = true;
						}
					}
					if (!counter) {
						throw new RestServiceException(new ErrorDetails(" Record Not Found", HttpStatus.BAD_REQUEST));
					}

					for (int i = 0; i < agentPersonal.getAgentPersonalAchievementArea().size(); i++) {
						if (agentPersonal.getAgentPersonalAchievementArea().get(i).getAchievementCode()
								.equalsIgnoreCase(achievementInput.getNewAchievement())) {
							throw new RestServiceException(
									new ErrorDetails(" S023 - AGENT REC DB REPL ERROR", HttpStatus.BAD_REQUEST));
						}
					}

					buildUpdateData(achievementInput, agentPersonal);
					param.getUserContext().setCompanyCode(companyCode.toUpperCase());

					producerAchievementsService.update(param, agentPersonal);
				} else
					throw new RestServiceException(new ErrorDetails(" Record Not Found", HttpStatus.BAD_REQUEST));
			}
		} finally {
			userContext.setProductCode(null);
		}
		return counter;
	}
	
	private void buildUpdateData(AchievementUpdateInput achievementInput, AgentPersonal agentPersonal) 
			throws BusinessObjectException {
		AgentPersonalAchievementArea agentPersonalAchievementArea = (AgentPersonalAchievementArea) getBean(
				"agentPersonalAchievementArea");
		agentPersonalAchievementArea.setAchievementCode(achievementInput.getNewAchievement());
		agentPersonalAchievementArea.setAchievementYyyyR(achievementInput.getDodYear());
		agentPersonalAchievementArea.setAchievementMmR(achievementInput.getDodMonth());
		agentPersonalAchievementArea.setAchievementYears(achievementInput.getNumberOfYearsachievementEarned());
		agentPersonal.getAgentPersonalAchievementArea().add(agentPersonalAchievementArea);
	}
	
	private void validate(ServiceParam param, AchievementUpdateInput producerAchievementInput,
			AgentPersonal agentPersonal) {
		if (agentPersonal.getAgentPersonalAchievementArea().size() >= 15) {
			throw new RestServiceException(
					new ErrorDetails("Maximum number of achievements entered (15)", HttpStatus.BAD_REQUEST));
		}

		if (producerAchievementInput.getNewAchievement().trim().equalsIgnoreCase("")) {
			throw new RestServiceException(
					new ErrorDetails("missing value in the field New Achievement Code", HttpStatus.BAD_REQUEST));
		}

		if (producerAchievementInput.getOldAchievement().trim().equalsIgnoreCase("")) {
			throw new RestServiceException(
					new ErrorDetails("missing value in the field Old Achievement Code", HttpStatus.BAD_REQUEST));
		}

		if (producerAchievementInput.getNumberOfYearsachievementEarned().equals(Long.valueOf("0"))) {
			throw new RestServiceException(
					new ErrorDetails("missing value in the field Achievement Years", HttpStatus.BAD_REQUEST));
		}

		if (producerAchievementInput.getDodMonth().trim().equalsIgnoreCase("")) {
			throw new RestServiceException(
					new ErrorDetails("missing value in the field Date Of Designation Month", HttpStatus.BAD_REQUEST));
		}
		if (producerAchievementInput.getDodYear().trim().equalsIgnoreCase("")) {
			throw new RestServiceException(
					new ErrorDetails("missing value in the field Date Of Designation Year", HttpStatus.BAD_REQUEST));
		}
		if (!validateFieldValueFromAVM(param.getUserContext(), AchievementUpdateInput.class, "newAchievement",
				(producerAchievementInput.getNewAchievement()))) {
			throw new RestServiceException(
					new ErrorDetails("Please enter a valid New Achievement Code", HttpStatus.BAD_REQUEST));
		}
		if (!validateFieldValueFromAVM(param.getUserContext(), AchievementUpdateInput.class, "oldAchievement",
				(producerAchievementInput.getOldAchievement()))) {
			throw new RestServiceException(
					new ErrorDetails("Please enter a valid Old Achievement Code", HttpStatus.BAD_REQUEST));
		}
		if (!validateFieldValueFromAVM(param.getUserContext(), AchievementUpdateInput.class, "dodMonth",
				(producerAchievementInput.getDodMonth()))) {
			throw new RestServiceException(
					new ErrorDetails("Please enter a valid Date Of Designation Month", HttpStatus.BAD_REQUEST));
		}
		if (!validateFieldValueFromAVM(param.getUserContext(), AchievementUpdateInput.class, "dodYear",
				(producerAchievementInput.getDodYear()))) {
			throw new RestServiceException(
					new ErrorDetails("Please enter a valid Date Of Designation Year", HttpStatus.BAD_REQUEST));
		}

	}
	
	public DistributorLineResponse getProducerDistributorData(RestServiceParam restParam, String companyCode,
			String producerId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		List<Distributor_product_lineModel> distributor_product_lineModel = fetchDistributorProdLineData(restParam, companyCode, producerId);
		if(distributor_product_lineModel.size()>0)
		{
			DistributorLineResponse distributorData = new DistributorLineResponse();
			distributorData.setDistributorList(new ArrayList<DistributorProdLine>());
			for(int j=0; j<distributor_product_lineModel.size();j++)
			{
				DistributorProdLine distributor = new DistributorProdLine();
				distributor.setProductLine(distributor_product_lineModel.get(j).getProductLine());
				distributor.setLastChangedDate(distributor_product_lineModel.get(j).getLastChangeDte());
				distributor.setLastChangedBy(distributor_product_lineModel.get(j).getLastChgOperator());
				distributor.setTime(distributor_product_lineModel.get(j).getTimeStamp());
				distributorData.getDistributorList().add(distributor);
			}
			return distributorData;
		} else {
			throw new NotFoundException("Distributor List  not found");
		}
	}
	
	private List<Distributor_product_lineModel> fetchDistributorProdLineData( RestServiceParam restParam,String companyCode,String producerId) 
			throws DataAccessException, BusinessException {
		Distributor_product_lineModel model = (Distributor_product_lineModel) getBean("distributor_product_lineModel");
		AprModel producerData = getProducerData(restParam.getServiceParam(), companyCode, producerId);
		model.setMstrCompanyCode("TCC");
		model.setMstrAgentId(producerData.getMstrAgentId());
		List<Distributor_product_lineModel> distributorData = new ArrayList<Distributor_product_lineModel>();
		distributorData = distributorProductLinesService.getDistributorProductLineList(restParam.getUserContext(), model);
		return distributorData;
	}
	
	@Override
	public boolean addDistributor(RestServiceParam restParam, DistributorInput distributorInput, String companyCode, String agentId)
			throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		boolean counter = false;
		AprModel producerData = getProducerData(restParam.getServiceParam(), companyCode, agentId);
		if (distributorInput.getProductLine().equalsIgnoreCase("")){
			throw new RestServiceException(
					new ErrorDetails("Please enter Product Line", HttpStatus.BAD_REQUEST));
		}else if (!validateFieldValueFromAVM(param.getUserContext(), DistributorInput.class, "productLine",
				(distributorInput.getProductLine()))) {
			throw new RestServiceException(
					new ErrorDetails("Please enter a valid Product Line", HttpStatus.BAD_REQUEST));
		}
		try {
			if (distributorInput != null) {
				DistributorProdLineRecord distributorProdLineRecord = (DistributorProdLineRecord) getBean("distributorProdLineRecord");
				distributorProdLineRecord.setMstrCompanyCode("TCC");
				distributorProdLineRecord.setMstrAgentId(producerData.getMstrAgentId());
				distributorProdLineRecord.setProductLine(distributorInput.getProductLine());
				
				param.getUserContext().setCompanyCode(companyCode.toUpperCase());

				distributorProductLinesService.addDistributorProductLine(param, distributorProdLineRecord);
				counter = true;
			}
		} finally {
			userContext.setProductCode(null);
		}
		return counter;
	}
	
	public boolean deleteDistributorRecord(RestServiceParam restParam, DistributorInput distributorInput, String companyCode,
			String agentId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		boolean counter = false;
		try {
			if (distributorInput.getProductLine().equalsIgnoreCase("")) {
				throw new RestServiceException(
						new ErrorDetails("missing value in the field Product Line Code", HttpStatus.BAD_REQUEST));
			} else if (!validateFieldValueFromAVM(param.getUserContext(), DistributorInput.class, "productLine",
					distributorInput.getProductLine())) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a valid Product Line Code", HttpStatus.BAD_REQUEST));
			} else {
				List<Distributor_product_lineModel> distributor_product_lineModel = fetchDistributorProdLineData(
						restParam, companyCode, agentId);
				if (distributor_product_lineModel.size() > 0) {
					// for (int = 0; j < distributor_product_lineModel.size(); j++) {
					for (Distributor_product_lineModel productLineRecord : distributor_product_lineModel) {
						if (productLineRecord.getProductLine().equalsIgnoreCase(distributorInput.getProductLine())) {
							DistributorProdLineRecord distributorProdLineRecord = (DistributorProdLineRecord) getBean(
									"distributorProdLineRecord");
							distributorProdLineRecord.setMstrAgentId(productLineRecord.getMstrAgentId());
							distributorProdLineRecord.setMstrCompanyCode(productLineRecord.getMstrCompanyCode());
							distributorProdLineRecord.setProductLine(productLineRecord.getProductLine().toString());
							distributorProdLineRecord.setTimeStamp(format(productLineRecord.getTimeStamp(),
									productLineRecord.getTimeStamp().getNanos()));
							distributorProdLineRecord.setLastChangeDate(productLineRecord.getLastChangeDte());
							distributorProdLineRecord.setLastChangeOperator(productLineRecord.getLastChgOperator());
							param.getUserContext().setCompanyCode(companyCode.toUpperCase());
							distributorProductLinesService.deleteDistributorProductLine(param,
									distributorProdLineRecord);
							counter = true;
						}
					}

				}
			}
			if (!counter) {
				throw new RestServiceException(
						new ErrorDetails(" Product Line Code doesn't Exist", HttpStatus.BAD_REQUEST));
			}
		}
		finally {
			userContext.setProductCode(null);
		}
		return counter;
	}
	
	private String format(Date date , int nanos) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss");
		String[] zeroes={"0","0","0","0","0","0"};
		String zeroesString="";
		char [] nanoSec=(date.toString().substring(date.toString().lastIndexOf(".")+1)).toCharArray();
		for(int i=0;i<nanoSec.length;i++)
			zeroes[i]=(nanoSec[i]+"").trim();
		for (int i=0;i<zeroes.length;i++)
			zeroesString+=zeroes[i];
		return dateFormat.format(date) +  "."+ zeroesString.trim();
	}
	
	/**
	 * Fetching Master Record Change Details
	 */
	
	@Override
	public MasterRecordChangeResponse getMasterRecordChangeData(RestServiceParam restParam, String companyCode,
			String producerId) throws DataAccessException, BusinessException {
		MasterRecordChangeResponse masterRecordChangeResponse = null;
		InquiryRequest masterInquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		masterInquiryRequest.init(restParam.getUserContext());
		masterInquiryRequest.setCompanyCode(companyCode);
		AgentPersonal agentPersonal = (AgentPersonal) getAgentPersonalInfo(restParam, companyCode, producerId);
		if (agentPersonal.getSexCode().equals("E"))
			masterInquiryRequest.setMasterAgentId(DAOUtils
					.getJustifiedString(agentPersonal.getCorpTaxNumber() + agentPersonal.getCorpTaxSuffix(), 10));
		else
			masterInquiryRequest.setMasterAgentId(
					DAOUtils.getJustifiedString(agentPersonal.getTaxNumber() + agentPersonal.getTaxSuffix(), 10));
		MasterRecordChange masterRecordChange = (MasterRecordChange) masterservice.inquire(restParam.getServiceParam(), masterInquiryRequest);
		masterRecordChangeResponse = buildMasterRecordChangeData(masterRecordChange);
		return masterRecordChangeResponse;
	}
	
	private MasterRecordChangeResponse buildMasterRecordChangeData(MasterRecordChange masterRecordChange) {
		MasterRecordChangeResponse masterRecordChangeResponse = new MasterRecordChangeResponse();
		ProducerMasterRecordChange masterRecordChange1 = new ProducerMasterRecordChange();
		masterRecordChange1.setGender(masterRecordChange.getSexCode());
		masterRecordChange1.setSocialSecurityNum(masterRecordChange.getTaxNumber());
		masterRecordChange1.setCorpTaxNum(masterRecordChange.getCorptaxnum());
		masterRecordChange1.setPaynameCode(masterRecordChange.getPayNameCode());
		masterRecordChange1.setNationalProducerNum(masterRecordChange.getNationalProdNo());
		masterRecordChange1.setNamePrefix(masterRecordChange.getNamePrefix());
		masterRecordChange1.setFirstname(masterRecordChange.getFirstName());
		masterRecordChange1.setMiddleName(masterRecordChange.getMiddleName());
		masterRecordChange1.setLastName(masterRecordChange.getLastName());
		masterRecordChange1.setNickName(masterRecordChange.getNickName());
		masterRecordChange1.setSpouseName(masterRecordChange.getSpouseName());
		masterRecordChange1.setCorporateName(masterRecordChange.getCorporateName());
		masterRecordChange1.setBirthDate(masterRecordChange.getBirthDate());
		masterRecordChange1.setDealerId(masterRecordChange.getOverCtrNumber());
		masterRecordChange1.setUserArea_1(masterRecordChange.getUserArea1());
		masterRecordChange1.setIsTaxIdPayOnDemand(masterRecordChange.getMprPodEligibility());
		masterRecordChangeResponse.setMasterRecordChangeList(masterRecordChange1);
		return masterRecordChangeResponse;
		
	}
}
