package com.csc.fsg.life.webapp.aa.home;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.faces.context.FacesContext;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.AatrxModel;
import com.csc.fsg.life.aa.arch.bo.AbcTrxModel;
import com.csc.fsg.life.aa.arch.bo.BetrxModel;
import com.csc.fsg.life.aa.arch.bo.EatrxAgtModel;
import com.csc.fsg.life.aa.arch.bo.EatrxModel;
import com.csc.fsg.life.aa.arch.bo.GstrxAgtModel;
import com.csc.fsg.life.aa.arch.bo.GstrxModel;
import com.csc.fsg.life.aa.arch.bo.NatrxAgtModel;
import com.csc.fsg.life.aa.arch.bo.NatrxModel;
import com.csc.fsg.life.aa.arch.bo.XatrxModel;
import com.csc.fsg.life.aa.arch.bo.XttrxModel;
import com.csc.fsg.life.aa.arch.service.AdvanceService;
import com.csc.fsg.life.aa.arch.service.AssetBasedCommissionService;
import com.csc.fsg.life.aa.arch.service.CostOfInsuranceService;
import com.csc.fsg.life.aa.arch.service.CoverageAddService;
import com.csc.fsg.life.aa.arch.service.PaymentService;
import com.csc.fsg.life.aa.arch.service.PolicyAddService;
import com.csc.fsg.life.aa.arch.service.PolicyDeleteService;
import com.csc.fsg.life.aa.arch.service.TerminationService;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.aa.common.AaSessionData;
import com.csc.fsg.life.webapp.export.Advance;
import com.csc.fsg.life.webapp.export.AssetBasedCommission;
import com.csc.fsg.life.webapp.export.CostOfInsurance;
import com.csc.fsg.life.webapp.export.CoverageAdd;
import com.csc.fsg.life.webapp.export.ExportReport;
import com.csc.fsg.life.webapp.export.Payment;
import com.csc.fsg.life.webapp.export.PolicyAdd;
import com.csc.fsg.life.webapp.export.PolicyDeleteAndKeyChange;
import com.csc.fsg.life.webapp.export.PolicyTermination;
import com.csc.fsg.life.webapp.export.RetainedCommission;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.OutputFileBuilder;


/* Modification: ENH0789, PPLUSDEV-13571, ENH1524, ENH1452, ENH1466/ENH1501 */


/**
 * Basic backing bean for the Home page.
 */
/**
 * 
 */
public class HomeCustomBackingBean extends HomeBackingBean {

	private FacesErrorUtil errorUtil = null;
	private final String policyAddFileNamePrefix = "POLADD_";
	private final String policyTerminationFileNamePrefix = "TERM_";
	private final String assetBasedCommissioFilenamePrefix = "ABC_";
	private final String coverageAddFilenamePrefix = "COVADD_";
	private final String paymentFilenamePrefix = "PAY_";
	private final String costOfInsuranceFileNamePrefix = "COI_";
	private final String retainedCommissionFilenamePrefix = "RETCOMM_";
	private final String policyDeleteFilenamePrefix = "POLDEL_";
	private final String policyKeyChangeFilenamePrefix = "POLKEYCHG_";
	private final String advanceFilenamePrefix = "ADV_";
	
	private final String polAddName="POLICY ADDS";
	private final String advName="ADVANCES";
	private final String abcName="ABCS";
	private final String polDelName="POLICY DELETES";
	private final String payName ="PAYMENTS";
	private final String retComName = "RETAINED COMMSISSIONS";
	private final String covAddName="COVERAGE ADDS";
	private final String coiName = "COST OF INSURANCE";
	private final String termName= "TERMINATIONS";
	private final String polKeyChg ="POLICY KEY CHANGES"; 
	
	private List<ExportReport> trxsReport = new ArrayList<ExportReport>();
	private StringBuffer data;
	private Map<String, StringBuffer> trxDataMap;
	private static final String rowDelim = "@";

	/**
	 * Default constructor.
	 */
	public HomeCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.aa.home.HomeCustom");
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();
		AaSessionData session = (AaSessionData) getSessionData();
		session.clearSession();
	}

	/**
	 * Respond to a click on the <em>Search</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSearch() {
		AaSessionData session = (AaSessionData) getSessionData();
		session.clearSession();
		export = "";
		validateSearch();
		if (FacesUtils.hasErrorMessages())
			return FacesUtils.getCurrentViewId();

		if (policyNumber != null && !policyNumber.isEmpty())
			session.setPolicyNumber(policyNumber);

		if (cycleIdentifier != null && !cycleIdentifier.isEmpty())
			session.setCycleIdentifier(cycleIdentifier);

		if (planCode != null && !planCode.isEmpty())
			session.setPlanCode(planCode);

		if (producerIdProfile != null && !producerIdProfile.isEmpty())
			session.setProducerId(producerIdProfile);

		if (profile != null && !profile.isEmpty())
			session.setProfile(profile);

		session.setMode(AaSessionData.MODE_TRANSACTION);
		session.setSelectedTrx(transactionType);
		return transactionType;
	}

	public void validateSearch() {
		if (producerIdProfile != null && !producerIdProfile.isEmpty()) {
			if (!transactionType.equalsIgnoreCase("POLADD") && !transactionType.equalsIgnoreCase("COVADD")
					&& !transactionType.equalsIgnoreCase("PAY"))
				FacesUtils.addErrorMessage("producerID", errorUtil.getMessage("search_not_consistent"));
		}

		if (!FacesUtils.hasErrorMessages() && planCode != null && !planCode.isEmpty()) {
			if (!transactionType.equalsIgnoreCase("POLADD") && !transactionType.equalsIgnoreCase("COVADD")
					&& !transactionType.equalsIgnoreCase("ABC"))
				FacesUtils.addErrorMessage("planCode", errorUtil.getMessage("plan_search"));
		}

		if (profile != null && !profile.isEmpty()) {
			if (producerIdProfile == null || producerIdProfile.isEmpty())
				FacesUtils.addErrorMessage("profile", errorUtil.getMessage("producer_must_be_entered"));

		}
	}

	public String processExport() throws DataAccessException, BusinessException, IOException {
		if (cycleIdentifierForExport == null)
			cycleIdentifierForExport = "";
		else
			cycleIdentifierForExport = cycleIdentifierForExport.trim().toUpperCase();

		if (exportMode != null && exportMode.equalsIgnoreCase("R")) {
			trxDataMap = new HashMap<String, StringBuffer>();
			data = null;
		} else if (exportMode != null && exportMode.equalsIgnoreCase("O")) {
			data = null;
			trxDataMap = null;
		}
		trxsReport.clear();

		exportPolicyAddData();
		exportCoverageAddData();
		exportPaymentData();
		exportPolicyTerminationData();
		exportAssetBasedCommissionData();
		exportCostOfInsuranceData();
		exportRetainedCommissionData();
		exportPolicyDeleteData();
		exportAdvanceData();
		addTotalInReport();
		export = "Y";
		//setCycleIdentifierForExport(null);
		FacesUtils.setSessionAttribute("Report", trxsReport);
		FacesUtils.setSessionAttribute("CycleIdentifier", cycleIdentifierForExport);

		return "HOME";
	}
	
	public void processSubmit() {
		try {
			OutputStream os = null;
			OutputFileBuilder outputFileBuilder = null;
			if (exportMode != null && exportMode.equalsIgnoreCase("R")) {
				if (cycleIdentifierForExport.trim().equals(""))
					os = getOutputStreamToExportFile("application/octet", "ALL" + ".zip");
				else
					os = getOutputStreamToExportFile("application/octet", cycleIdentifierForExport + ".zip");
				outputFileBuilder = new OutputFileBuilder(os, true, ",");
				if (trxDataMap != null) {
					for(Map.Entry<String, StringBuffer> trxData : trxDataMap.entrySet()){
						outputFileBuilder.setData(trxData.getValue());
						outputFileBuilder.writeInOutputStream(trxData.getKey());
					}
				}
			} else if (exportMode != null && exportMode.equalsIgnoreCase("O")) {
				os = getOutputStreamToExportFile("text/plain", cycleIdentifierForExport + ".DAT");
				outputFileBuilder = new OutputFileBuilder(os, false, null);
				outputFileBuilder.setData(data);
				outputFileBuilder.writeInOutputStream(null);
			}
			
			// Close the stream, after adding all the transactions data in
			// the output stream.
			outputFileBuilder.closeStream();
			FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException ioe) {
			ioe.printStackTrace();
			FacesUtils.addErrorMessage(ioe.getMessage());
		}
	}
	
	private void addTotalInReport() {
		int allTrxCount = 0;
		Double allTrxTotaldollar = 0.0;
		Double allTrxTotalRevDollar = 0.0;
		for (ExportReport report : trxsReport) {
			allTrxCount = allTrxCount + report.getTotalTrxs();
			allTrxTotaldollar = allTrxTotaldollar + Double.valueOf(report.getTotalDollars().replace("$", ""));
			allTrxTotalRevDollar = allTrxTotalRevDollar + Double.valueOf(report.getTotalReveralDollars().replace("$", ""));
		}
		ExportReport report =  new ExportReport();
		report.setTrxName("TOTAL");
		report.setTotalTrxs(allTrxCount);
		report.setTotalDollars("" + allTrxTotaldollar);
		report.setTotalReveralDollars("" + allTrxTotalRevDollar);
		trxsReport.add(report);
	}
	
	private void exportPolicyAddData() throws IOException {
		List<EatrxModel> policyAddList = getPolicyAddDataFromDB();
		if (policyAddList != null && policyAddList.size() > 0) {
			if (exportMode != null && exportMode.equalsIgnoreCase("R")) {
				addPolicyAddDataInOutputCsvFile(policyAddFileNamePrefix + cycleIdentifierForExport, policyAddList);
			} else if (exportMode != null && exportMode.equalsIgnoreCase("O")) {
				addPolicyAddDataInDatFile(policyAddList);
			}
		}
	}

	private List<EatrxModel> getPolicyAddDataFromDB() {
		EatrxModel model = (EatrxModel) getBean("eatrxModel");
		model.setCyclNo(cycleIdentifierForExport);
		model.setSearchInd("A");
		try {
			return getPolicyAddService().getPolicyAddData(getUserContext(), model);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		return null;
	}

	private void addPolicyAddDataInOutputCsvFile(String policyAddExportFileName, List<EatrxModel> eatrxModelList)
			throws IOException {

		buildRow("COMPANY_CODE", "POLICY_NUMBER", "TRX_CODE", "EFFECTIVE_DATE", "GROUP_PROCESS_IND",
				"ORIGINATOR_CODE", "PROCESS_DATE", "SYSTEM_SORCE_CODE", "REVERSAL_CODE", "TRX_AMOUNT",
				"ADMIN_SEQUENCE_NO", "COVERAGE_SEQ_NO", "PRODUCT_CODE1", "FUND_NUMBER", "INSURED_LAST_NAME",
				"ANT_ANNUAL_PREM", "MODAL_PREMIUM", "COVERAGE_FACE_AMT", "ISSUE_STATE", "ISSUE_DATE", "POLICY_STATUS",
				"STAT_COMPANY_CODE", "PRODUCT_CODE2", "COMMISSION_IND", "ADVANCE_INDICATOR", "BILLING_CLIENT_NUM",
				"BILLING_FREQUENCY", "BILL_OPTION_CODE", "USER_AREA1", "USER_AREA2", "ISSUE_AGE", "COVERAGE_PLAN_CD",
				"L1_AGENT_ID1", "L1_AGENT_PRO1", "COMM_PCT_1ST1", "COMM_PCT_RNL1", "PROD_PCT_1ST1", "PROD_PCT_RNL1",
				"SALES_GROUP1", "L1_AGENT_ID2", "L1_AGENT_PRO2", "COMM_PCT_1ST2", "COMM_PCT_RNL2", "PROD_PCT_1ST2",
				"PROD_PCT_RNL2", "SALES_GROUP2", "L1_AGENT_ID3", "L1_AGENT_PRO3", "COMM_PCT_1ST3", "COMM_PCT_RNL3",
				"PROD_PCT_1ST3", "PROD_PCT_RNL3", "SALES_GROUP3", "L1_AGENT_ID4", "L1_AGENT_PRO4", "COMM_PCT_1ST4",
				"COMM_PCT_RNL4", "PROD_PCT_1ST4", "PROD_PCT_RNL4", "SALES_GROUP4", "L1_AGENT_ID5", "L1_AGENT_PRO5",
				"COMM_PCT_1ST5", "COMM_PCT_RNL5", "PROD_PCT_1ST5", "PROD_PCT_RNL5", "SALES_GROUP5", "L1_AGENT_ID6",
				"L1_AGENT_PRO6", "COMM_PCT_1ST6", "COMM_PCT_RNL6", "PROD_PCT_1ST6", "PROD_PCT_RNL6", "SALES_GROUP6",
				"L1_AGENT_ID7", "L1_AGENT_PRO7", "COMM_PCT_1ST7", "COMM_PCT_RNL7", "PROD_PCT_1ST7", "PROD_PCT_RNL7",
				"SALES_GROUP7", "L1_AGENT_ID8", "L1_AGENT_PRO8", "COMM_PCT_1ST8", "COMM_PCT_RNL8", "PROD_PCT_1ST8",
				"PROD_PCT_RNL8", "SALES_GROUP8", "L1_AGENT_ID9", "L1_AGENT_PRO9", "COMM_PCT_1ST9", "COMM_PCT_RNL9",
				"PROD_PCT_1ST9", "PROD_PCT_RNL9", "SALES_GROUP9", "L1_AGENT_ID10", "L1_AGENT_PRO10", "COMM_PCT_1ST10",
				"COMM_PCT_RNL10", "PROD_PCT_1ST10", "PROD_PCT_RNL10", "SALES_GROUP10", "LOB_CODE", "SERVIC_AGENCY",
				"SERVIC_AGENT", "SERVIC_AGENT_PRO", "APP_SIGNED_DATE", "MARKET_GROUP_CODE", "COMMISSION_METHOD",
				"SPECIAL_CASE_IND", "PARTICIPATION_CODE", "PENSION_CODE", "QUALIFICATION_CODE", "GROUP_INDIV_CODE",
				"TARGET_INDICATOR", "INSURED_SEX", "NUMBER_OF_LIVES", "JOINT_IND", "PREMIUM_CLASS_CODE",
				"SPECIAL_CLASS_CODE", "REPLACEMENT_TYPE", "COVERAGE_QUALIFIER", "NON_STANDARD_IND",
				"SPECIAL_CLASS_COMM", "RATING_FACTOR_COMM", "PAID_TO_DATE", "UNDERWRITING_STAT", "AGENT_CONFL_OVERR",
				"DELETE_ORIG_CODE", "RESIDENT_STATE", "ISSUE_COUNTY", "ADMIN_POL_NUMBER", "PLAN_EFF_DATE",
				"UNDER_ACCEPT_DATE", "PLAN_NAME", "ADMN_CLASS_CODE", "INSURED_DOB", "SIGNING_AGENT", "PLAN_ID",
				"CONCURRENCY_CODE", "COMM_OPTION_CODE", "HOME_OFFICE_REC_DATE", "APPLICATION_STATE", "DELIVERY_STATE",
				"CONFIRMATION_ID_IND", "CONFIRMATION_ID","TEAM_ID","ORIG_PROCESS_DT_R","ADMIN_COMPANY_CODE");

		List<PolicyAdd> policyAddList = buildPolicyAddList(eatrxModelList);
		for (PolicyAdd policyAdd : policyAddList) {
			buildRow(policyAdd.getCompanyCode(), policyAdd.getPolicyNumber(), policyAdd.getTrxCode(),
					policyAdd.getEffectiveDate(), policyAdd.getGroupProcessesInd(), policyAdd.getOriginatorCode(),
					policyAdd.getProcessDate(), policyAdd.getSystemSourceCode(), policyAdd.getReversalCode(),
					policyAdd.getTrxAmt(true), policyAdd.getAdminSeqNo(), policyAdd.getCoverageSeqNo(),
					policyAdd.getProductCode(), policyAdd.getFundNumber(), policyAdd.getInsuredLastName(),
					policyAdd.getAntAnnualPrem(true), policyAdd.getModalPremium(true),
					policyAdd.getCoverageFaceAmt(true), policyAdd.getIssueState(), policyAdd.getIssueDate(),
					policyAdd.getPolicyStatus(), policyAdd.getStatCompanyCode(), policyAdd.getProductCode2(),
					policyAdd.getCommissionInd(), policyAdd.getAdvanceIndicator(), policyAdd.getBillingClientNum(),
					policyAdd.getBillingFrequency(), policyAdd.getBillOptionCode(), policyAdd.getUserArea1(),
					policyAdd.getUserArea2(), policyAdd.getIssueAge(), policyAdd.getCoveragePlanCd(),
					policyAdd.getL1AgentId1(), policyAdd.getL1AgentPro1(), policyAdd.getCommPct1st1(true),
					policyAdd.getCommPctRnl1(true), policyAdd.getProdPct1st1(true), policyAdd.getProdPctRnl1(true),
					policyAdd.getSalesGroup(), policyAdd.getL1AgentId2(), policyAdd.getL1AgentPro2(),
					policyAdd.getCommPct1st2(true), policyAdd.getCommPctRnl2(true), policyAdd.getProdPct1st2(true),
					policyAdd.getProdPctRnl2(true), policyAdd.getSalesGroup(), policyAdd.getL1AgentId3(),
					policyAdd.getL1AgentPro3(), policyAdd.getCommPct1st3(true), policyAdd.getCommPctRnl3(true),
					policyAdd.getProdPct1st3(true), policyAdd.getProdPctRnl3(true), policyAdd.getSalesGroup(),
					policyAdd.getL1AgentId4(), policyAdd.getL1AgentPro4(), policyAdd.getCommPct1st4(true),
					policyAdd.getCommPctRnl4(true), policyAdd.getProdPct1st4(true), policyAdd.getProdPctRnl4(true),
					policyAdd.getSalesGroup(), policyAdd.getL1AgentId5(), policyAdd.getL1AgentPro5(),
					policyAdd.getCommPct1st5(true), policyAdd.getCommPctRnl5(true), policyAdd.getProdPct1st5(true),
					policyAdd.getProdPctRnl5(true), policyAdd.getSalesGroup(), policyAdd.getL1AgentId6(),
					policyAdd.getL1AgentPro6(), policyAdd.getCommPct1st6(true), policyAdd.getCommPctRnl6(true),
					policyAdd.getProdPct1st6(true), policyAdd.getProdPctRnl6(true), policyAdd.getSalesGroup(),
					policyAdd.getL1AgentId7(), policyAdd.getL1AgentPro7(), policyAdd.getCommPct1st7(true),
					policyAdd.getCommPctRnl7(true), policyAdd.getProdPct1st7(true), policyAdd.getProdPctRnl7(true),
					policyAdd.getSalesGroup(), policyAdd.getL1AgentId8(), policyAdd.getL1AgentPro8(),
					policyAdd.getCommPct1st8(true), policyAdd.getCommPctRnl8(true), policyAdd.getProdPct1st8(true),
					policyAdd.getProdPctRnl8(true), policyAdd.getSalesGroup(), policyAdd.getL1AgentId9(),
					policyAdd.getL1AgentPro9(), policyAdd.getCommPct1st9(true), policyAdd.getCommPctRnl9(true),
					policyAdd.getProdPct1st9(true), policyAdd.getProdPctRnl9(true), policyAdd.getSalesGroup(),
					policyAdd.getL1AgentId10(), policyAdd.getL1AgentPro10(), policyAdd.getCommPct1st10(true),
					policyAdd.getCommPctRnl10(true), policyAdd.getProdPct1st10(true), policyAdd.getProdPctRnl10(true),
					policyAdd.getSalesGroup(), policyAdd.getLineOfBusinessCode(), policyAdd.getServicingAgencyCode(),
					policyAdd.getServicingAgent(), policyAdd.getServicingAgentProfile(),
					policyAdd.getApplicationSignedDate(), policyAdd.getMarketGroupCode(),
					policyAdd.getCommissionMethod(), policyAdd.getSpecialCaseIndicator(),
					policyAdd.getParticipationCode(), policyAdd.getPensionCode(), policyAdd.getQualificationCode(),
					policyAdd.getGroupIndividualCode(), policyAdd.getTargetIndicator(), policyAdd.getInsuredSex(),
					policyAdd.getNumberOfLives(), policyAdd.getJointInd(), policyAdd.getPremiumClassCode(),
					policyAdd.getSpecialClassCode(), policyAdd.getReplacementType(), policyAdd.getCoverageQualifier(),
					policyAdd.getNonStandardInd(), policyAdd.getSpecialClassCommissionCode(),
					policyAdd.getRatingFactorCommissionCode(), policyAdd.getPaidToDate(),
					policyAdd.getUnderwritingStatusCode(), policyAdd.getAgentConflictOverrideInd(),
					policyAdd.getDeleteOriginationCode(), policyAdd.getResidentState(), policyAdd.getIssueCounty(),
					policyAdd.getAdminPolNumber(), policyAdd.getPlanEffectiveDate(),
					policyAdd.getUnderwritingAcceptDate(), policyAdd.getPlanName(), policyAdd.getAdminClassCode(),
					policyAdd.getInsuredDob(), policyAdd.getSigningAgent(), policyAdd.getPlanId(),
					policyAdd.getConcurrencyCode(), policyAdd.getCommOptionCode(), policyAdd.getPcrHoRecvdDate(),
					policyAdd.getPcrApplnState(), policyAdd.getPcrDeliveryState(), policyAdd.getConfirmationIdInd(),
					policyAdd.getConfirmationId(), policyAdd.getTeamId(),policyAdd.getOrigProcessDate(),policyAdd.getAdminCompanyCd());
		}
		trxDataMap.put(policyAddExportFileName + ".csv", data);
		data = null;
	}

	private void addPolicyAddDataInDatFile(List<EatrxModel> eatrxList)
			throws IOException {
		List<PolicyAdd> policyAddList = buildPolicyAddList(eatrxList);
		for (PolicyAdd policyAdd : policyAddList) {
			buildRow(policyAdd.getCompanyCode(), policyAdd.getPolicyNumber(), policyAdd.getAgentId(),
					policyAdd.getAgentProfile(), policyAdd.getTrxCode(), policyAdd.getEffectiveDate(),
					policyAdd.getOnlineDateTimeStamp(), policyAdd.getGroupProcessesInd(), policyAdd.getFiller(10),
					policyAdd.getOperId(), policyAdd.getTermId(), policyAdd.getOriginatorCode(),
					policyAdd.getOnlineDeletedRevisedInd(), policyAdd.getSortClassCode(), policyAdd.getSortSequence(),
					policyAdd.getSortDate(), policyAdd.getFileCode(), policyAdd.getProcessDate(),
					policyAdd.getSystemSourceCode(), policyAdd.getReversalCode(), policyAdd.getReversalDate(),
					policyAdd.getReversalFileCode(), policyAdd.getSourceOfTrxCode(), policyAdd.getTrxAmt(false),
					policyAdd.getAdminSeqNo(), policyAdd.getCoverageSeqNo(), policyAdd.getExplodeIndicator(),
					policyAdd.getProductCode(), policyAdd.getFiller(5), policyAdd.getSystemDate(),
					policyAdd.getHourAndMinute(), policyAdd.getInterExternInd(), policyAdd.getBatchCode(),
					policyAdd.getSeqNo(), policyAdd.getClientIdNo(), policyAdd.getAdminPostNo(),
					policyAdd.getOrigEffectiveDate(), policyAdd.getRecordType(), policyAdd.getActionInd(),
					policyAdd.getHistoryProcessDate(), policyAdd.getConfirmationIdInd(), policyAdd.getConfirmationId(), policyAdd.getFiller(12),
					policyAdd.getOrigProcessDate(),policyAdd.getPplusFutureUse(5), policyAdd.getErrorArea(40), policyAdd.getFundNumber(),
					policyAdd.getFiller(38), policyAdd.getTradePartnerIdNum(), policyAdd.getClearinghouseName(),
					policyAdd.getTradePartnerCntlNum(), policyAdd.getClearinghouseCntlNum(),
					policyAdd.getDistribCustAcctNum(), policyAdd.getDistribTrxIdNum(),
					policyAdd.getApplicationCntlNum(), policyAdd.getPplusFutureUse(68), policyAdd.getInsuredLastName(),
					policyAdd.getAntAnnualPrem(false), policyAdd.getModalPremium(false),
					policyAdd.getCoverageFaceAmt(false), policyAdd.getIssueState(), policyAdd.getIssueDate(),
					policyAdd.getPolicyStatus(), policyAdd.getStatCompanyCode(), policyAdd.getProductCode2(),
					policyAdd.getCommissionInd(), policyAdd.getAdvanceIndicator(), policyAdd.getBillingClientNum(),
					policyAdd.getBillingFrequency(), policyAdd.getBillOptionCode(), policyAdd.getBeginSkipDate1(),
					policyAdd.getNumberOfskips1(), policyAdd.getRestartBillingDate1(), policyAdd.getBeginSkipDate2(),
					policyAdd.getNumberOfskips2(), policyAdd.getRestartBillingDate2(), policyAdd.getUserArea1(),
					policyAdd.getUserArea2(), policyAdd.getIssueAge(), policyAdd.getCoveragePlanCd(),
					policyAdd.getL1AgentId1(), policyAdd.getL1AgentPro1(), policyAdd.getCommPct1st1(false),
					policyAdd.getCommPctRnl1(false), policyAdd.getProdPct1st1(false), policyAdd.getProdPctRnl1(false),
					policyAdd.getSalesGroup(), policyAdd.getL1AgentId2(), policyAdd.getL1AgentPro2(),
					policyAdd.getCommPct1st2(false), policyAdd.getCommPctRnl2(false), policyAdd.getProdPct1st2(false),
					policyAdd.getProdPctRnl2(false), policyAdd.getSalesGroup(), policyAdd.getL1AgentId3(),
					policyAdd.getL1AgentPro3(), policyAdd.getCommPct1st3(false), policyAdd.getCommPctRnl3(false),
					policyAdd.getProdPct1st3(false), policyAdd.getProdPctRnl3(false), policyAdd.getSalesGroup(),
					policyAdd.getL1AgentId4(), policyAdd.getL1AgentPro4(), policyAdd.getCommPct1st4(false),
					policyAdd.getCommPctRnl4(false), policyAdd.getProdPct1st4(false), policyAdd.getProdPctRnl4(false),
					policyAdd.getSalesGroup(), policyAdd.getL1AgentId5(), policyAdd.getL1AgentPro5(),
					policyAdd.getCommPct1st5(false), policyAdd.getCommPctRnl5(false), policyAdd.getProdPct1st5(false),
					policyAdd.getProdPctRnl5(false), policyAdd.getSalesGroup(), policyAdd.getL1AgentId6(),
					policyAdd.getL1AgentPro6(), policyAdd.getCommPct1st6(false), policyAdd.getCommPctRnl6(false),
					policyAdd.getProdPct1st6(false), policyAdd.getProdPctRnl6(false), policyAdd.getSalesGroup(),
					policyAdd.getL1AgentId7(), policyAdd.getL1AgentPro7(), policyAdd.getCommPct1st7(false),
					policyAdd.getCommPctRnl7(false), policyAdd.getProdPct1st7(false), policyAdd.getProdPctRnl7(false),
					policyAdd.getSalesGroup(), policyAdd.getL1AgentId8(), policyAdd.getL1AgentPro8(),
					policyAdd.getCommPct1st8(false), policyAdd.getCommPctRnl8(false), policyAdd.getProdPct1st8(false),
					policyAdd.getProdPctRnl8(false), policyAdd.getSalesGroup(), policyAdd.getL1AgentId9(),
					policyAdd.getL1AgentPro9(), policyAdd.getCommPct1st9(false), policyAdd.getCommPctRnl9(false),
					policyAdd.getProdPct1st9(false), policyAdd.getProdPctRnl9(false), policyAdd.getSalesGroup(),
					policyAdd.getL1AgentId10(), policyAdd.getL1AgentPro10(), policyAdd.getCommPct1st10(false),
					policyAdd.getCommPctRnl10(false), policyAdd.getProdPct1st10(false), policyAdd.getProdPctRnl10(false),
					policyAdd.getSalesGroup(), policyAdd.getLineOfBusinessCode(), policyAdd.getServicingAgencyCode(),
					policyAdd.getServicingAgent(), policyAdd.getServicingAgentProfile(),
					policyAdd.getApplicationSignedDate(), policyAdd.getTotalPolicyAdvances(),
					policyAdd.getTotalRecoupmnets(), policyAdd.getMarketGroupCode(), policyAdd.getCommissionMethod(),
					policyAdd.getSpecialCaseIndicator(), policyAdd.getParticipationCode(), policyAdd.getPensionCode(),
					policyAdd.getQualificationCode(), policyAdd.getGroupIndividualCode(),
					policyAdd.getTargetIndicator(), policyAdd.getInsuredSex(), policyAdd.getNumberOfLives(),
					policyAdd.getFiller(7), policyAdd.getJointInd(), policyAdd.getPremiumClassCode(),
					policyAdd.getSpecialClassCode(), policyAdd.getReplacementType(), policyAdd.getCoverageQualifier(),
					policyAdd.getNonStandardInd(), policyAdd.getNonStandardPremium(),
					policyAdd.getSpecialClassCommissionCode(), policyAdd.getSpecialClassPremium(),
					policyAdd.getRatingFactorCommissionCode(), policyAdd.getRatingFactorPremium(),
					policyAdd.getFlatExtraCommissionCode1(), policyAdd.getFlatExtraCommissionCode2(),
					policyAdd.getFlatExtraCommissionCode3(), policyAdd.getFlatExtraCommissionCode4(),
					policyAdd.getFlatExtraCommissionCode5(), policyAdd.getFlatExtraCommissionCode6(),
					policyAdd.getFlatExtraPremium(), policyAdd.getPaidToDate(), policyAdd.getUnderwritingStatusCode(),
					policyAdd.getAgentConflictOverrideInd(), policyAdd.getDeleteOriginationCode(),
					policyAdd.getResidentState(), policyAdd.getIssueCounty(), policyAdd.getAdminPolNumber(),
					policyAdd.getPlanEffectiveDate(), policyAdd.getUnderwritingAcceptDate(), policyAdd.getPlanName(),
					policyAdd.getAdminClassCode(), policyAdd.getInsuredDob(), policyAdd.getSigningAgent(),
					policyAdd.getPlanId(), policyAdd.getConcurrencyCode(), policyAdd.getAdminCompanyCd(),
					policyAdd.getCommOptionCode(), policyAdd.getOrigLevel1Id1(), policyAdd.getOrigLevel1Profile1(),
					policyAdd.getOrigLevel1Id2(), policyAdd.getOrigLevel1Profile2(), policyAdd.getOrigLevel1Id3(),
					policyAdd.getOrigLevel1Profile3(), policyAdd.getOrigLevel1Id4(), policyAdd.getOrigLevel1Profile4(),
					policyAdd.getOrigLevel1Id5(), policyAdd.getOrigLevel1Profile5(), policyAdd.getOrigLevel1Id6(),
					policyAdd.getOrigLevel1Profile6(), policyAdd.getOrigLevel1Id7(), policyAdd.getOrigLevel1Profile7(),
					policyAdd.getOrigLevel1Id8(), policyAdd.getOrigLevel1Profile8(), policyAdd.getOrigLevel1Id9(),
					policyAdd.getOrigLevel1Profile9(), policyAdd.getOrigLevel1Id10(),
					policyAdd.getOrigLevel1Profile10(), policyAdd.getPcrHoRecvdDate(), policyAdd.getPcrApplnState(),
					policyAdd.getPcrDeliveryState(), policyAdd.getTeamId());

		}
	}

	private List<PolicyAdd> buildPolicyAddList(List<EatrxModel> eatrxModelList) {
		List<PolicyAdd> policyAddList = new ArrayList<PolicyAdd>();
		
		ExportReport report = new ExportReport();
		report.setTrxName(polAddName);
		report.setTotalTrxs(eatrxModelList.size());
		report.setTotalDollars("0.0");
		report.setTotalReveralDollars("0.0");
		trxsReport.add(report);
		
		for (EatrxModel eatrxModel : eatrxModelList) {
			PolicyAdd policyAdd = new PolicyAdd();
			List<EatrxAgtModel> agentList = getEartxAgtBySeqId(eatrxModel.getSeqNo());

			if (agentList != null) {
				policyAdd.setL1AgentId1(agentList.get(0).getL1AgtId());
				policyAdd.setL1AgentPro1(agentList.get(0).getL1AgtPro());
				policyAdd.setCommPct1st1(agentList.get(0).getCommPct1st().toString());
				policyAdd.setCommPctRnl1(agentList.get(0).getCommPctRnl().toString());
				policyAdd.setProdPct1st1(agentList.get(0).getProdPct1st().toString());
				policyAdd.setProdPctRnl1(agentList.get(0).getProdPctRnl().toString());

				policyAdd.setL1AgentId2(agentList.get(1).getL1AgtId());
				policyAdd.setL1AgentPro2(agentList.get(1).getL1AgtPro());
				policyAdd.setCommPct1st2(agentList.get(1).getCommPct1st().toString());
				policyAdd.setCommPctRnl2(agentList.get(1).getCommPctRnl().toString());
				policyAdd.setProdPct1st2(agentList.get(1).getProdPct1st().toString());
				policyAdd.setProdPctRnl2(agentList.get(1).getProdPctRnl().toString());

				policyAdd.setL1AgentId3(agentList.get(2).getL1AgtId());
				policyAdd.setL1AgentPro3(agentList.get(2).getL1AgtPro());
				policyAdd.setCommPct1st3(agentList.get(2).getCommPct1st().toString());
				policyAdd.setCommPctRnl3(agentList.get(2).getCommPctRnl().toString());
				policyAdd.setProdPct1st3(agentList.get(2).getProdPct1st().toString());
				policyAdd.setProdPctRnl3(agentList.get(2).getProdPctRnl().toString());

				policyAdd.setL1AgentId4(agentList.get(3).getL1AgtId());
				policyAdd.setL1AgentPro4(agentList.get(3).getL1AgtPro());
				policyAdd.setCommPct1st4(agentList.get(3).getCommPct1st().toString());
				policyAdd.setCommPctRnl4(agentList.get(3).getCommPctRnl().toString());
				policyAdd.setProdPct1st4(agentList.get(3).getProdPct1st().toString());
				policyAdd.setProdPctRnl4(agentList.get(3).getProdPctRnl().toString());

				policyAdd.setL1AgentId5(agentList.get(4).getL1AgtId());
				policyAdd.setL1AgentPro5(agentList.get(4).getL1AgtPro());
				policyAdd.setCommPct1st5(agentList.get(4).getCommPct1st().toString());
				policyAdd.setCommPctRnl5(agentList.get(4).getCommPctRnl().toString());
				policyAdd.setProdPct1st5(agentList.get(4).getProdPct1st().toString());
				policyAdd.setProdPctRnl5(agentList.get(4).getProdPctRnl().toString());

				policyAdd.setL1AgentId6(agentList.get(5).getL1AgtId());
				policyAdd.setL1AgentPro6(agentList.get(5).getL1AgtPro());
				policyAdd.setCommPct1st6(agentList.get(5).getCommPct1st().toString());
				policyAdd.setCommPctRnl6(agentList.get(5).getCommPctRnl().toString());
				policyAdd.setProdPct1st6(agentList.get(5).getProdPct1st().toString());
				policyAdd.setProdPctRnl6(agentList.get(5).getProdPctRnl().toString());

				policyAdd.setL1AgentId7(agentList.get(6).getL1AgtId());
				policyAdd.setL1AgentPro7(agentList.get(6).getL1AgtPro());
				policyAdd.setCommPct1st7(agentList.get(6).getCommPct1st().toString());
				policyAdd.setCommPctRnl7(agentList.get(6).getCommPctRnl().toString());
				policyAdd.setProdPct1st7(agentList.get(6).getProdPct1st().toString());
				policyAdd.setProdPctRnl7(agentList.get(6).getProdPctRnl().toString());

				policyAdd.setL1AgentId8(agentList.get(7).getL1AgtId());
				policyAdd.setL1AgentPro8(agentList.get(7).getL1AgtPro());
				policyAdd.setCommPct1st8(agentList.get(7).getCommPct1st().toString());
				policyAdd.setCommPctRnl8(agentList.get(7).getCommPctRnl().toString());
				policyAdd.setProdPct1st8(agentList.get(7).getProdPct1st().toString());
				policyAdd.setProdPctRnl8(agentList.get(7).getProdPctRnl().toString());

				policyAdd.setL1AgentId9(agentList.get(8).getL1AgtId());
				policyAdd.setL1AgentPro9(agentList.get(8).getL1AgtPro());
				policyAdd.setCommPct1st9(agentList.get(8).getCommPct1st().toString());
				policyAdd.setCommPctRnl9(agentList.get(8).getCommPctRnl().toString());
				policyAdd.setProdPct1st9(agentList.get(8).getProdPct1st().toString());
				policyAdd.setProdPctRnl9(agentList.get(8).getProdPctRnl().toString());

				policyAdd.setL1AgentId10(agentList.get(9).getL1AgtId());
				policyAdd.setL1AgentPro10(agentList.get(9).getL1AgtPro());
				policyAdd.setCommPct1st10(agentList.get(9).getCommPct1st().toString());
				policyAdd.setCommPctRnl10(agentList.get(9).getCommPctRnl().toString());
				policyAdd.setProdPct1st10(agentList.get(9).getProdPct1st().toString());
				policyAdd.setProdPctRnl10(agentList.get(9).getProdPctRnl().toString());
			}
			policyAdd.setSalesGroup("");
			policyAdd.setCompanyCode(eatrxModel.getCompanyCode());
			policyAdd.setPolicyNumber(eatrxModel.getPolicyNumber());
			policyAdd.setTrxCode(eatrxModel.getTrxCode());

			if (eatrxModel.getEffectiveDate() != null) {
				policyAdd.setEffectiveDate(DateHelper.toFormattedNumericString(eatrxModel.getEffectiveDate()));
			} else {
				policyAdd.setEffectiveDate("");
			}

			policyAdd.setGroupProcessesInd(eatrxModel.getGroupProcessesInd());
			policyAdd.setOriginatorCode(eatrxModel.getOriginatorCode());

			if (eatrxModel.getProcessDate() != null)
				policyAdd.setProcessDate(DateHelper.toFormattedNumericString(eatrxModel.getProcessDate()));
			else
				policyAdd.setProcessDate("");

			if (eatrxModel.getOrigProcessDate() != null) {
				policyAdd.setOrigProcessDate(DateHelper.toFormattedNumericString(eatrxModel.getOrigProcessDate()));
			} else {
				policyAdd.setOrigProcessDate(toFormattedNumericString(LocalDate.of(1, 1, 1)));
			}
			if (eatrxModel.getAdminCompanyCd() != null)
				policyAdd.setAdminCompanyCd(eatrxModel.getAdminCompanyCd().toString());
			else
				policyAdd.setAdminCompanyCd("   ");
			policyAdd.setSystemSourceCode(eatrxModel.getSystemSourceCode());
			policyAdd.setReversalCode(eatrxModel.getReversalCode());

			if (eatrxModel.getTrxAmt() != null) {
				policyAdd.setTrxAmt(eatrxModel.getTrxAmt().toString());
				
				String paTrxAmt = eatrxModel.getTrxAmt().toString();
				if(paTrxAmt.startsWith("-"));
				{
					paTrxAmt = toReadablePacked(eatrxModel.getTrxAmt(), 2);
				}
				policyAdd.setTrxAmt(paTrxAmt);
			}
			else
				policyAdd.setTrxAmt("");

			if (eatrxModel.getAdminSeqNo() != null)
				policyAdd.setAdminSeqNo(eatrxModel.getAdminSeqNo().toString());
			else
				policyAdd.setAdminSeqNo("");

			policyAdd.setCoverageSeqNo(eatrxModel.getCoverageSeqNo());
			policyAdd.setProductCode(eatrxModel.getProductCode1());
			policyAdd.setFundNumber(eatrxModel.getFundNo());
			policyAdd.setInsuredLastName(eatrxModel.getInsuredLastName());

			if (eatrxModel.getAntAnualPrem() != null)
				policyAdd.setAntAnnualPrem(eatrxModel.getAntAnualPrem().toString());
			else
				policyAdd.setAntAnnualPrem("");

			if (eatrxModel.getModelPremium() != null)
				policyAdd.setModalPremium(eatrxModel.getModelPremium().toString());
			else
				policyAdd.setModalPremium("");

			if (eatrxModel.getCoverageFaceAmt() != null)
				policyAdd.setCoverageFaceAmt(eatrxModel.getCoverageFaceAmt().toString());
			else
				policyAdd.setCoverageFaceAmt("");

			policyAdd.setIssueState(eatrxModel.getIssueState());

			if (eatrxModel.getIssueDate() != null)
				policyAdd.setIssueDate(DateHelper.toFormattedNumericString(eatrxModel.getIssueDate()));
			else
				policyAdd.setIssueDate("");

			policyAdd.setPolicyStatus(eatrxModel.getPolicyStatus());
			policyAdd.setStatCompanyCode(eatrxModel.getStateCompanyCode());
			policyAdd.setProductCode2(eatrxModel.getProductCode2());
			policyAdd.setCommissionInd(eatrxModel.getCommisionInd());
			policyAdd.setAdvanceIndicator(eatrxModel.getAdvanceInd());
			policyAdd.setBillingClientNum(eatrxModel.getBillingCountNo());// check
			policyAdd.setBillingFrequency(eatrxModel.getBillingFreq());
			policyAdd.setBillOptionCode(eatrxModel.getBillOptionCode());

			if (eatrxModel.getUserArea1() == null)
				policyAdd.setUserArea1("");
			else
				policyAdd.setUserArea1(eatrxModel.getUserArea1());

			if (eatrxModel.getUserArea2() == null)
				policyAdd.setUserArea2("");
			else
				policyAdd.setUserArea2(eatrxModel.getUserArea2());

			if (eatrxModel.getIssueAge() != null)
				policyAdd.setIssueAge(eatrxModel.getIssueAge().toString());
			else
				policyAdd.setIssueAge("");
			policyAdd.setCoveragePlanCd(eatrxModel.getCoveragePlan());
			policyAdd.setLineOfBusinessCode(eatrxModel.getLobCode());
			policyAdd.setServicingAgencyCode(eatrxModel.getServiceAgency());
			policyAdd.setServicingAgent(eatrxModel.getServiceAgent());
			policyAdd.setServicingAgentProfile(eatrxModel.getServiceAgentpro());

			if (eatrxModel.getAppSignedDate() != null)
				policyAdd.setApplicationSignedDate(DateHelper.toFormattedNumericString(eatrxModel.getAppSignedDate()));
			else
				policyAdd.setApplicationSignedDate("");

			policyAdd.setMarketGroupCode(eatrxModel.getMarketGroupCode());
			policyAdd.setCommissionMethod(eatrxModel.getCommisionMethod());
			policyAdd.setSpecialCaseIndicator(eatrxModel.getSpecialCaseInd());
			policyAdd.setParticipationCode(eatrxModel.getParticipationCode());
			policyAdd.setPensionCode(eatrxModel.getPensionCode());
			policyAdd.setQualificationCode(eatrxModel.getQualificationCode());
			policyAdd.setGroupIndividualCode(eatrxModel.getGroupIndCode());
			policyAdd.setTargetIndicator(eatrxModel.getTargetInd());

			if (eatrxModel.getNoOflives() != null)
				policyAdd.setNumberOfLives(eatrxModel.getNoOflives().toString());
			else
				policyAdd.setNumberOfLives("");

			policyAdd.setPremiumClassCode(eatrxModel.getPremiumClassCode());
			policyAdd.setSpecialClassCode(eatrxModel.getSpecialClassCode());
			policyAdd.setReplacementType(eatrxModel.getReplacementType());
			if (eatrxModel.getCoverageQualifier() == null)
				policyAdd.setCoverageQualifier("");
			else
				policyAdd.setCoverageQualifier(eatrxModel.getCoverageQualifier());

			policyAdd.setNonStandardInd(eatrxModel.getNonStdInd());
			policyAdd.setSpecialClassCommissionCode(eatrxModel.getSpecialClassCommison());
			policyAdd.setRatingFactorCommissionCode(eatrxModel.getRatingFactorcommison());

			if (eatrxModel.getPaidToDate() != null)
				policyAdd.setPaidToDate(DateHelper.toFormattedNumericString(eatrxModel.getPaidToDate()));
			else
				policyAdd.setPaidToDate("");

			policyAdd.setUnderwritingStatusCode(eatrxModel.getUnderWritingState());// check
			policyAdd.setAgentConflictOverrideInd(eatrxModel.getAgtConfolOver());
			policyAdd.setDeleteOriginationCode(eatrxModel.getDeleteOrigCode());
			policyAdd.setResidentState(eatrxModel.getResidentState());
			policyAdd.setIssueCounty(eatrxModel.getIssueCountry());
			policyAdd.setAdminPolNumber(eatrxModel.getAdminPolicyNo());
			if (eatrxModel.getPlanEffDate() != null)
				policyAdd.setPlanEffectiveDate(DateHelper.toFormattedNumericString(eatrxModel.getPlanEffDate()));
			else
				policyAdd.setPlanEffectiveDate("");
			if (eatrxModel.getUnderAcceptDate() != null)
				policyAdd.setUnderwritingAcceptDate(
						DateHelper.toFormattedNumericString(eatrxModel.getUnderAcceptDate()));
			else
				policyAdd.setUnderwritingAcceptDate("");

			if (eatrxModel.getPlanName() == null)
				policyAdd.setPlanName("");
			else
				policyAdd.setPlanName(eatrxModel.getPlanName());

			policyAdd.setAdminClassCode(eatrxModel.getAdminClassCode());
			if (eatrxModel.getInsuredDob() != null)
				policyAdd.setInsuredDob(DateHelper.toFormattedNumericString(eatrxModel.getInsuredDob()));
			else
				policyAdd.setInsuredDob("");
			policyAdd.setSigningAgent(eatrxModel.getSigningAgt());
			policyAdd.setPlanId(eatrxModel.getPlanId());
			policyAdd.setConcurrencyCode(eatrxModel.getConcurrencuyCode());
			policyAdd.setCommOptionCode(eatrxModel.getCommoptionCode());

			if (eatrxModel.getHomeOffcRecDate() != null)
				policyAdd.setPcrHoRecvdDate(DateHelper.toFormattedNumericString(eatrxModel.getHomeOffcRecDate()));
			else
				policyAdd.setPcrHoRecvdDate("");

			policyAdd.setPcrApplnState(eatrxModel.getApplicationState());
			policyAdd.setPcrDeliveryState(eatrxModel.getDeliveryState());
			policyAdd.setConfirmationIdInd(eatrxModel.getConfirmationIdind());
			policyAdd.setConfirmationId(eatrxModel.getConfirmationIdName());
			policyAdd.setInsuredSex(eatrxModel.getInsureerSex());
			policyAdd.setJointInd(eatrxModel.getJoinedId());
			policyAdd.setTeamId(eatrxModel.getTeamId());
			policyAddList.add(policyAdd);
		}
		return policyAddList;
	}

	private void exportCoverageAddData() throws IOException {
		List<GstrxModel> gsTrxModelList = getCoverageAddDataFromDB();
		if (gsTrxModelList != null && gsTrxModelList.size() > 0) {
			if (exportMode != null && exportMode.equalsIgnoreCase("R")) {
				addCoverageAddDataInOutputFile(coverageAddFilenamePrefix + cycleIdentifierForExport, gsTrxModelList);
			} else if (exportMode != null && exportMode.equalsIgnoreCase("O")) {
				addCoverageAddDataInDatFile(gsTrxModelList);
			}
		}
	}

	private void addCoverageAddDataInDatFile(List<GstrxModel> gsTrxModelList)
			throws IOException {

		List<CoverageAdd> coverageAddList = buildCoverageAddList(gsTrxModelList);
		for (CoverageAdd coverageAdd : coverageAddList) {
			buildRow(coverageAdd.getCompanyCode(), coverageAdd.getPolicyNumber(),
					coverageAdd.getAgentId(), coverageAdd.getAgentProfile(), coverageAdd.getTrxCode(),
					coverageAdd.getEffectiveDate(), coverageAdd.getOnlineDateTimeStamp(),
					coverageAdd.getGroupProcessesInd(), coverageAdd.getFiller(10), coverageAdd.getOperId(),
					coverageAdd.getTermId(), coverageAdd.getOriginatorCode(), coverageAdd.getOnlineDeletedRevisedInd(),
					coverageAdd.getSortClassCode(), coverageAdd.getSortSequence(), coverageAdd.getSortDate(),
					coverageAdd.getFileCode(), coverageAdd.getProcessDate(), coverageAdd.getSystemSourceCode(),
					coverageAdd.getReversalCode(), coverageAdd.getReversalDate(), coverageAdd.getReversalFileCode(),
					coverageAdd.getSourceOfTrxCode(), coverageAdd.getTrxAmt(false), coverageAdd.getAdminSeqNo(),
					coverageAdd.getCoverageSeqNo(), coverageAdd.getExplodeIndicator(), coverageAdd.getProductCode(),
					coverageAdd.getFiller(5), coverageAdd.getSystemDate(), coverageAdd.getHourAndMinute(),
					coverageAdd.getInterExternInd(), coverageAdd.getBatchCode(), coverageAdd.getSeqNo(),
					coverageAdd.getClientIdNo(), coverageAdd.getAdminPostNo(), coverageAdd.getOrigEffectiveDate(),
					coverageAdd.getRecordType(), coverageAdd.getActionInd(), coverageAdd.getHistoryProcessDate(),
					coverageAdd.getConfirmationIdInd(), coverageAdd.getConfirmationId(), coverageAdd.getFiller(12), coverageAdd.getOrigProcessDate(),
					coverageAdd.getPplusFutureUse(5), coverageAdd.getErrorArea(4), coverageAdd.getErrorArea(4),
					coverageAdd.getErrorArea(4), coverageAdd.getErrorArea(4), coverageAdd.getErrorArea(4),
					coverageAdd.getErrorArea(4), coverageAdd.getErrorArea(4), coverageAdd.getErrorArea(4),
					coverageAdd.getErrorArea(4), coverageAdd.getErrorArea(4), coverageAdd.getFundNumber(),
					coverageAdd.getFiller(38), coverageAdd.getTradePartnerIdNum(), coverageAdd.getClearinghouseName(),
					coverageAdd.getTradePartnerCntlNum(), coverageAdd.getClearinghouseCntlNum(),
					coverageAdd.getDistribCustAcctNum(), coverageAdd.getDistribTrxIdNum(),
					coverageAdd.getApplicationCntlNum(), coverageAdd.getFiller(68), coverageAdd.getInsuredLastName(),
					coverageAdd.getPolicyStatus(), coverageAdd.getCoverageQualifier(),
					coverageAdd.getOldCoverageQualifier(), coverageAdd.getOldCoverageType(),
					coverageAdd.getOldCvgeffDate(), coverageAdd.getOldCvgAppSignDte(), coverageAdd.getOldCvgPlanCode(),
					coverageAdd.getFiller(36), coverageAdd.getCoverageType(),

					coverageAdd.getModalPremium(false), coverageAdd.getCoverageFace(false), coverageAdd.getIssueAge(),
					coverageAdd.getAdvanceIndicator(), coverageAdd.getSpecialCaseIndicator(),
					coverageAdd.getIssueDate(), coverageAdd.getCoveragePlanCd(), coverageAdd.getSpecialClassCode(),
					coverageAdd.getPremiumClassCode(), coverageAdd.getProducerGroupCode(), coverageAdd.getL1AgentId1(),
					coverageAdd.getL1AgentPro1(), coverageAdd.getCommPct1st1(), coverageAdd.getCommPctRnl1(),
					coverageAdd.getProdPct1st1(), coverageAdd.getProdPctRnl1(), coverageAdd.getL1AgentId2(),
					coverageAdd.getL1AgentPro2(), coverageAdd.getCommPct1st2(), coverageAdd.getCommPctRnl2(),
					coverageAdd.getProdPct1st2(), coverageAdd.getProdPctRnl2(), coverageAdd.getL1AgentId3(),
					coverageAdd.getL1AgentPro3(), coverageAdd.getCommPct1st3(), coverageAdd.getCommPctRnl3(),
					coverageAdd.getProdPct1st3(), coverageAdd.getProdPctRnl3(), coverageAdd.getL1AgentId4(),
					coverageAdd.getL1AgentPro4(), coverageAdd.getCommPct1st4(), coverageAdd.getCommPctRnl4(),
					coverageAdd.getProdPct1st4(), coverageAdd.getProdPctRnl4(), coverageAdd.getL1AgentId5(),
					coverageAdd.getL1AgentPro5(), coverageAdd.getCommPct1st5(), coverageAdd.getCommPctRnl5(),
					coverageAdd.getProdPct1st5(), coverageAdd.getProdPctRnl5(), coverageAdd.getL1AgentId6(),
					coverageAdd.getL1AgentPro6(), coverageAdd.getCommPct1st6(), coverageAdd.getCommPctRnl6(),
					coverageAdd.getProdPct1st6(), coverageAdd.getProdPctRnl6(), coverageAdd.getL1AgentId7(),
					coverageAdd.getL1AgentPro7(), coverageAdd.getCommPct1st7(), coverageAdd.getCommPctRnl7(),
					coverageAdd.getProdPct1st7(), coverageAdd.getProdPctRnl7(), coverageAdd.getL1AgentId8(),
					coverageAdd.getL1AgentPro8(), coverageAdd.getCommPct1st8(), coverageAdd.getCommPctRnl8(),
					coverageAdd.getProdPct1st8(), coverageAdd.getProdPctRnl8(), coverageAdd.getL1AgentId9(),
					coverageAdd.getL1AgentPro9(), coverageAdd.getCommPct1st9(), coverageAdd.getCommPctRnl9(),
					coverageAdd.getProdPct1st9(), coverageAdd.getProdPctRnl9(), coverageAdd.getL1AgentId10(),
					coverageAdd.getL1AgentPro10(), coverageAdd.getCommPct1st10(), coverageAdd.getCommPctRnl10(),
					coverageAdd.getProdPct1st10(), coverageAdd.getProdPctRnl10(),
					coverageAdd.getApplicationSignedDate(), coverageAdd.getTotalPolicyAdvances(false),
					coverageAdd.getTotalRecoupments(false), coverageAdd.getNonStandardInd(),
					coverageAdd.getNonStandardPremium(false), coverageAdd.getSpecialClassCommissionCode(),
					coverageAdd.getSpecialClassPremium(false), coverageAdd.getRatingFactorCommissionCode(),
					coverageAdd.getRatingFactorPremium(false), coverageAdd.getFlatExtraCommissionCode1(),
					coverageAdd.getFlatExtraCommissionCode2(), coverageAdd.getFlatExtraCommissionCode3(),
					coverageAdd.getFlatExtraCommissionCode4(), coverageAdd.getFlatExtraCommissionCode5(),
					coverageAdd.getFlatExtraCommissionCode6(), coverageAdd.getFlatExtraPremium(false),
					coverageAdd.getUnderwritingStatusCode(), coverageAdd.getAgentConflictOverrideInd(),
					coverageAdd.getCommOptionCode(), coverageAdd.getInsuredDob(), coverageAdd.getSigningAgent(),
					coverageAdd.getPlanId(), coverageAdd.getCovHoRecvdDate(), coverageAdd.getCovIssueState(),
					coverageAdd.getCovResidentState(), coverageAdd.getCovApplnState(),
					coverageAdd.getCovDeliveryState(), coverageAdd.getCovIssueCounty(), coverageAdd.getUserArea1(),
					coverageAdd.getUserArea2(), coverageAdd.getTeamId());
		}
	}

	private List<GstrxModel> getCoverageAddDataFromDB() {
		GstrxModel gstrxModel = (GstrxModel) getBean("gstrxModel");
		gstrxModel.setCyclNo(cycleIdentifierForExport);
		gstrxModel.setSearchInd("A");
		try {
			return getCoverageAddService().getCoverageAddData(getUserContext(), gstrxModel);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		return null;
	}

	private void addCoverageAddDataInOutputFile(String coverageAddFilename, List<GstrxModel> gsTrxModelList)
			throws IOException {

		buildRow("COMPANY_CODE", "POLICY_NUMBER", "TRX_CODE", "EFFECTIVE_DATE", "GROUP_PROCESS_IND",
				"ORIGINATOR_CODE", "PROCESS_DATE", "SYSTEM_SORCE_CODE", "REVERSAL_CODE", "TRX_AMOUNT",
				"ADMIN_SEQUENCE_NO", "COVERAGE_SEQ_NO", "PRODUCT_CODE1", "FUND_NUMBER", "INSURED_LAST_NAME",
				"POLICY_STATUS", "COVERAGE_QUALIFIER", "OLD_COVERAGE_QUALIFIER", "COVERAGE_TYPE", "MODAL_PREMIUM",
				"COVERAGE_FACE", "ISSUE_AGE", "ADVANCE_INDICATOR", "SPECIAL_CASE_IND", "ISSUE_DATE",
				"COVERAGE_PLAN_CODE", "SPECIAL_CLASS_CODE", "PREMIUM_CLASS_CODE", "PRODUCER_GROUP_CD", "L1_AGENT_ID1",
				"L1_AGENT_PRO1", "COMM_PCT_1ST1", "COMM_PCT_RNL1", "PROD_PCT_1ST1", "PROD_PCT_RNL1", "L1_AGENT_ID2",
				"L1_AGENT_PRO2", "COMM_PCT_1ST2", "COMM_PCT_RNL2", "PROD_PCT_1ST2", "PROD_PCT_RNL2", "L1_AGENT_ID3",
				"L1_AGENT_PRO3", "COMM_PCT_1ST3", "COMM_PCT_RNL3", "PROD_PCT_1ST3", "PROD_PCT_RNL3", "L1_AGENT_ID4",
				"L1_AGENT_PRO4", "COMM_PCT_1ST4", "COMM_PCT_RNL4", "PROD_PCT_1ST4", "PROD_PCT_RNL4", "L1_AGENT_ID5",
				"L1_AGENT_PRO5", "COMM_PCT_1ST5", "COMM_PCT_RNL5", "PROD_PCT_1ST5", "PROD_PCT_RNL5", "L1_AGENT_ID6",
				"L1_AGENT_PRO6", "COMM_PCT_1ST6", "COMM_PCT_RNL6", "PROD_PCT_1ST6", "PROD_PCT_RNL6", "L1_AGENT_ID7",
				"L1_AGENT_PRO7", "COMM_PCT_1ST7", "COMM_PCT_RNL7", "PROD_PCT_1ST7", "PROD_PCT_RNL7", "L1_AGENT_ID8",
				"L1_AGENT_PRO8", "COMM_PCT_1ST8", "COMM_PCT_RNL8", "PROD_PCT_1ST8", "PROD_PCT_RNL8", "L1_AGENT_ID9",
				"L1_AGENT_PRO9", "COMM_PCT_1ST9", "COMM_PCT_RNL9", "PROD_PCT_1ST9", "PROD_PCT_RNL9", "L1_AGENT_ID10",
				"L1_AGENT_PRO10", "COMM_PCT_1ST10", "COMM_PCT_RNL10", "PROD_PCT_1ST10", "PROD_PCT_RNL10",
				"APP_SIGNED_DATE", "TOTAL_ADVANCES", "TOTAL_RECOUPMENTS", "NON_STANDARD_IND", "NON_STANDARD_PREM",
				"SPEC_CLASS_COMM_CD", "SPECIAL_CLASS_PREM", "RATE_FACT_COMM_CD", "RATE_FACT_PREM", "FLAT_EXTRA_PREMIUM",
				"UNDERWRT_STAT_CODE", "AGENT_CONFOVER_IND", "COMM_OPTION_CODE", "INSURED_DOB", "SIGNING_AGENT",
				"PLAN_ID", "HOME_OFFICE_REC_DATE", "ISSUE_STATE", "RESIDENT_STATE", "APPLICATION_STATE",
				"DELIVERY_STATE", "ISSUE_COUNTY", "USER_AREA1", "USER_AREA2", "CONFIRMATION_ID_IND", "CONFIRMATION_ID","TEAM_ID","ORIG_PROCESS_DT_R");

		List<CoverageAdd> coverageAddList = buildCoverageAddList(gsTrxModelList);
		for (CoverageAdd coverageAdd : coverageAddList) {
			buildRow(coverageAdd.getCompanyCode(), coverageAdd.getPolicyNumber(),
					coverageAdd.getTrxCode(), coverageAdd.getEffectiveDate(), coverageAdd.getGroupProcessesInd(),
					coverageAdd.getOriginatorCode(), coverageAdd.getProcessDate(), coverageAdd.getSystemSourceCode(),
					coverageAdd.getReversalCode(), coverageAdd.getTrxAmt(true), coverageAdd.getAdminSeqNo(),
					coverageAdd.getCoverageSeqNo(), coverageAdd.getProductCode(), coverageAdd.getFundNumber(),
					coverageAdd.getInsuredLastName(), coverageAdd.getPolicyStatus(), coverageAdd.getCoverageQualifier(),
					coverageAdd.getOldCoverageQualifier(), coverageAdd.getCoverageType(),
					coverageAdd.getModalPremium(true), coverageAdd.getCoverageFace(true), coverageAdd.getIssueAge(),
					coverageAdd.getAdvanceIndicator(), coverageAdd.getSpecialCaseIndicator(),
					coverageAdd.getIssueDate(), coverageAdd.getCoveragePlanCd(), coverageAdd.getSpecialClassCode(),
					coverageAdd.getPremiumClassCode(), coverageAdd.getProducerGroupCode(), coverageAdd.getL1AgentId1(),
					coverageAdd.getL1AgentPro1(), coverageAdd.getCommPct1st1(), coverageAdd.getCommPctRnl1(),
					coverageAdd.getProdPct1st1(), coverageAdd.getProdPctRnl1(), coverageAdd.getL1AgentId2(),
					coverageAdd.getL1AgentPro2(), coverageAdd.getCommPct1st2(), coverageAdd.getCommPctRnl2(),
					coverageAdd.getProdPct1st2(), coverageAdd.getProdPctRnl2(), coverageAdd.getL1AgentId3(),
					coverageAdd.getL1AgentPro3(), coverageAdd.getCommPct1st3(), coverageAdd.getCommPctRnl3(),
					coverageAdd.getProdPct1st3(), coverageAdd.getProdPctRnl3(), coverageAdd.getL1AgentId4(),
					coverageAdd.getL1AgentPro4(), coverageAdd.getCommPct1st4(), coverageAdd.getCommPctRnl4(),
					coverageAdd.getProdPct1st4(), coverageAdd.getProdPctRnl4(), coverageAdd.getL1AgentId5(),
					coverageAdd.getL1AgentPro5(), coverageAdd.getCommPct1st5(), coverageAdd.getCommPctRnl5(),
					coverageAdd.getProdPct1st5(), coverageAdd.getProdPctRnl5(), coverageAdd.getL1AgentId6(),
					coverageAdd.getL1AgentPro6(), coverageAdd.getCommPct1st6(), coverageAdd.getCommPctRnl6(),
					coverageAdd.getProdPct1st6(), coverageAdd.getProdPctRnl6(), coverageAdd.getL1AgentId7(),
					coverageAdd.getL1AgentPro7(), coverageAdd.getCommPct1st7(), coverageAdd.getCommPctRnl7(),
					coverageAdd.getProdPct1st7(), coverageAdd.getProdPctRnl7(), coverageAdd.getL1AgentId8(),
					coverageAdd.getL1AgentPro8(), coverageAdd.getCommPct1st8(), coverageAdd.getCommPctRnl8(),
					coverageAdd.getProdPct1st8(), coverageAdd.getProdPctRnl8(), coverageAdd.getL1AgentId9(),
					coverageAdd.getL1AgentPro9(), coverageAdd.getCommPct1st9(), coverageAdd.getCommPctRnl9(),
					coverageAdd.getProdPct1st9(), coverageAdd.getProdPctRnl9(), coverageAdd.getL1AgentId10(),
					coverageAdd.getL1AgentPro10(), coverageAdd.getCommPct1st10(), coverageAdd.getCommPctRnl10(),
					coverageAdd.getProdPct1st10(), coverageAdd.getProdPctRnl10(),
					coverageAdd.getApplicationSignedDate(), coverageAdd.getTotalPolicyAdvances(true),
					coverageAdd.getTotalRecoupments(true), coverageAdd.getNonStandardInd(),
					coverageAdd.getNonStandardPremium(true), coverageAdd.getSpecialClassCommissionCode(),
					coverageAdd.getSpecialClassPremium(true), coverageAdd.getRatingFactorCommissionCode(),
					coverageAdd.getRatingFactorPremium(true), coverageAdd.getFlatExtraPremium(true),
					coverageAdd.getUnderwritingStatusCode(), coverageAdd.getAgentConflictOverrideInd(),
					coverageAdd.getCommOptionCode(), coverageAdd.getInsuredDob(), coverageAdd.getSigningAgent(),
					coverageAdd.getPlanId(), coverageAdd.getCovHoRecvdDate(), coverageAdd.getCovIssueState(),
					coverageAdd.getCovResidentState(), coverageAdd.getCovApplnState(),
					coverageAdd.getCovDeliveryState(), coverageAdd.getCovIssueCounty(), coverageAdd.getUserArea1(),
					coverageAdd.getUserArea2(), coverageAdd.getConfirmationIdInd(), coverageAdd.getConfirmationId(), coverageAdd.getTeamId(), coverageAdd.getOrigProcessDate());
		}
		trxDataMap.put(coverageAddFilename + ".csv", data);
		data = null;
	}

	private List<CoverageAdd> buildCoverageAddList(List<GstrxModel> gsTrxModelList) {
		List<CoverageAdd> coverageAddList = new ArrayList<CoverageAdd>();
		ExportReport report = new ExportReport();
		report.setTrxName(covAddName);
		report.setTotalTrxs(gsTrxModelList.size());
		report.setTotalDollars("0.0");
		report.setTotalReveralDollars("0.0");
		trxsReport.add(report);
		for (GstrxModel gstrxModel : gsTrxModelList) {
			CoverageAdd coverageAdd = new CoverageAdd();
			List<GstrxAgtModel> gstrxAgtModelList = getGstrxBySeqId(gstrxModel.getSeqNum());
			if (gstrxAgtModelList != null) {

				coverageAdd.setL1AgentId1(gstrxAgtModelList.get(0).getL1AgtId());
				coverageAdd.setL1AgentPro1(gstrxAgtModelList.get(0).getL1AgtPro());
				coverageAdd.setCommPct1st1(gstrxAgtModelList.get(0).getCommPct1st().toString());
				coverageAdd.setCommPctRnl1(gstrxAgtModelList.get(0).getCommPctRnl().toString());
				coverageAdd.setProdPct1st1(gstrxAgtModelList.get(0).getProdPct1st().toString());
				coverageAdd.setProdPctRnl1(gstrxAgtModelList.get(0).getProdPctRnl().toString());

				coverageAdd.setL1AgentId2(gstrxAgtModelList.get(1).getL1AgtId());
				coverageAdd.setL1AgentPro2(gstrxAgtModelList.get(1).getL1AgtPro());
				coverageAdd.setCommPct1st2(gstrxAgtModelList.get(1).getCommPct1st().toString());
				coverageAdd.setCommPctRnl2(gstrxAgtModelList.get(1).getCommPctRnl().toString());
				coverageAdd.setProdPct1st2(gstrxAgtModelList.get(1).getProdPct1st().toString());
				coverageAdd.setProdPctRnl2(gstrxAgtModelList.get(1).getProdPctRnl().toString());

				coverageAdd.setL1AgentId3(gstrxAgtModelList.get(2).getL1AgtId());
				coverageAdd.setL1AgentPro3(gstrxAgtModelList.get(2).getL1AgtPro());
				coverageAdd.setCommPct1st3(gstrxAgtModelList.get(2).getCommPct1st().toString());
				coverageAdd.setCommPctRnl3(gstrxAgtModelList.get(2).getCommPctRnl().toString());
				coverageAdd.setProdPct1st3(gstrxAgtModelList.get(2).getProdPct1st().toString());
				coverageAdd.setProdPctRnl3(gstrxAgtModelList.get(2).getProdPctRnl().toString());

				coverageAdd.setL1AgentId4(gstrxAgtModelList.get(3).getL1AgtId());
				coverageAdd.setL1AgentPro4(gstrxAgtModelList.get(3).getL1AgtPro());
				coverageAdd.setCommPct1st4(gstrxAgtModelList.get(3).getCommPct1st().toString());
				coverageAdd.setCommPctRnl4(gstrxAgtModelList.get(3).getCommPctRnl().toString());
				coverageAdd.setProdPct1st4(gstrxAgtModelList.get(3).getProdPct1st().toString());
				coverageAdd.setProdPctRnl4(gstrxAgtModelList.get(3).getProdPctRnl().toString());

				coverageAdd.setL1AgentId5(gstrxAgtModelList.get(4).getL1AgtId());
				coverageAdd.setL1AgentPro5(gstrxAgtModelList.get(4).getL1AgtPro());
				coverageAdd.setCommPct1st5(gstrxAgtModelList.get(4).getCommPct1st().toString());
				coverageAdd.setCommPctRnl5(gstrxAgtModelList.get(4).getCommPctRnl().toString());
				coverageAdd.setProdPct1st5(gstrxAgtModelList.get(4).getProdPct1st().toString());
				coverageAdd.setProdPctRnl5(gstrxAgtModelList.get(4).getProdPctRnl().toString());

				coverageAdd.setL1AgentId6(gstrxAgtModelList.get(5).getL1AgtId());
				coverageAdd.setL1AgentPro6(gstrxAgtModelList.get(5).getL1AgtPro());
				coverageAdd.setCommPct1st6(gstrxAgtModelList.get(5).getCommPct1st().toString());
				coverageAdd.setCommPctRnl6(gstrxAgtModelList.get(5).getCommPctRnl().toString());
				coverageAdd.setProdPct1st6(gstrxAgtModelList.get(5).getProdPct1st().toString());
				coverageAdd.setProdPctRnl6(gstrxAgtModelList.get(5).getProdPctRnl().toString());

				coverageAdd.setL1AgentId7(gstrxAgtModelList.get(6).getL1AgtId());
				coverageAdd.setL1AgentPro7(gstrxAgtModelList.get(6).getL1AgtPro());
				coverageAdd.setCommPct1st7(gstrxAgtModelList.get(6).getCommPct1st().toString());
				coverageAdd.setCommPctRnl7(gstrxAgtModelList.get(6).getCommPctRnl().toString());
				coverageAdd.setProdPct1st7(gstrxAgtModelList.get(6).getProdPct1st().toString());
				coverageAdd.setProdPctRnl7(gstrxAgtModelList.get(6).getProdPctRnl().toString());

				coverageAdd.setL1AgentId8(gstrxAgtModelList.get(7).getL1AgtId());
				coverageAdd.setL1AgentPro8(gstrxAgtModelList.get(7).getL1AgtPro());
				coverageAdd.setCommPct1st8(gstrxAgtModelList.get(7).getCommPct1st().toString());
				coverageAdd.setCommPctRnl8(gstrxAgtModelList.get(7).getCommPctRnl().toString());
				coverageAdd.setProdPct1st8(gstrxAgtModelList.get(7).getProdPct1st().toString());
				coverageAdd.setProdPctRnl8(gstrxAgtModelList.get(7).getProdPctRnl().toString());

				coverageAdd.setL1AgentId9(gstrxAgtModelList.get(8).getL1AgtId());
				coverageAdd.setL1AgentPro9(gstrxAgtModelList.get(8).getL1AgtPro());
				coverageAdd.setCommPct1st9(gstrxAgtModelList.get(8).getCommPct1st().toString());
				coverageAdd.setCommPctRnl9(gstrxAgtModelList.get(8).getCommPctRnl().toString());
				coverageAdd.setProdPct1st9(gstrxAgtModelList.get(8).getProdPct1st().toString());
				coverageAdd.setProdPctRnl9(gstrxAgtModelList.get(8).getProdPctRnl().toString());

				coverageAdd.setL1AgentId10(gstrxAgtModelList.get(9).getL1AgtId());
				coverageAdd.setL1AgentPro10(gstrxAgtModelList.get(9).getL1AgtPro());
				coverageAdd.setCommPct1st10(gstrxAgtModelList.get(9).getCommPct1st().toString());
				coverageAdd.setCommPctRnl10(gstrxAgtModelList.get(9).getCommPctRnl().toString());
				coverageAdd.setProdPct1st10(gstrxAgtModelList.get(9).getProdPct1st().toString());
				coverageAdd.setProdPctRnl10(gstrxAgtModelList.get(9).getProdPctRnl().toString());

			}
			coverageAdd.setCompanyCode(gstrxModel.getCompanyCode());

			if (gstrxModel.getAdminSeqNo() != null)
				coverageAdd.setAdminSeqNo(gstrxModel.getAdminSeqNo().toString());
			else
				coverageAdd.setAdminSeqNo("");
			coverageAdd.setAdvanceIndicator(gstrxModel.getAdvanceInd());
			coverageAdd.setCovApplnState(gstrxModel.getApplicationState());

			if (gstrxModel.getAppSignedDate() != null)
				coverageAdd
						.setApplicationSignedDate(DateHelper.toFormattedNumericString(gstrxModel.getAppSignedDate()));
			else
				coverageAdd.setApplicationSignedDate("");

			coverageAdd.setCommOptionCode(gstrxModel.getCommoptionCode());
			coverageAdd.setCoverageSeqNo(gstrxModel.getCoverageSeqNo());

			if (gstrxModel.getCoverageFace() != null)
				coverageAdd.setCoverageFace(gstrxModel.getCoverageFace().toString());
			else
				coverageAdd.setCoverageFace("");

			coverageAdd.setCoveragePlanCd(gstrxModel.getCoveragePlan());
			coverageAdd.setCoverageQualifier(gstrxModel.getCoverageQualifier());
			coverageAdd.setCoverageType(gstrxModel.getCoverageType());

			if (gstrxModel.getOldCoverageQualifier() != null)
				coverageAdd.setOldCoverageQualifier(gstrxModel.getOldCoverageQualifier());
			else
				coverageAdd.setOldCoverageQualifier("");

			coverageAdd.setAgentConflictOverrideInd(gstrxModel.getAgentConfoverInd());

			if (gstrxModel.getTotalAdvances() != null)
				coverageAdd.setTotalPolicyAdvances(gstrxModel.getTotalAdvances().toString());
			else
				coverageAdd.setTotalPolicyAdvances("");

			if (gstrxModel.getUserArea1() == null)
				coverageAdd.setUserArea1("");
			else
				coverageAdd.setUserArea1(gstrxModel.getUserArea1());

			if (gstrxModel.getUserArea2() == null)
				coverageAdd.setUserArea2("");
			else
				coverageAdd.setUserArea2(gstrxModel.getUserArea2());

			coverageAdd.setUnderwritingStatusCode(gstrxModel.getUnderwrtStatCode());
			coverageAdd.setTrxCode(gstrxModel.getTrxCode());

			if (gstrxModel.getTrxAmt() != null)
			{
				coverageAdd.setTrxAmt(gstrxModel.getTrxAmt().toString());
				
				String caTrxAmt = gstrxModel.getTrxAmt().toString();
				if(caTrxAmt.startsWith("-")) 
				{
					caTrxAmt = toReadablePacked(gstrxModel.getTrxAmt(),2);
				}
				coverageAdd.setTrxAmt(caTrxAmt);
			}
			else
				coverageAdd.setTrxAmt("");

			if (gstrxModel.getTotalRecoupments() != null)
				coverageAdd.setTotalRecoupments(gstrxModel.getTotalRecoupments().toString());
			else
				coverageAdd.setTotalRecoupments("");

			coverageAdd.setSystemSourceCode(gstrxModel.getSystemSourceCode());

			if (gstrxModel.getSpecialClassPrem() != null)
				coverageAdd.setSpecialClassPremium(gstrxModel.getSpecialClassPrem().toString());
			else
				coverageAdd.setSpecialClassPremium("");

			coverageAdd.setSpecialClassCommissionCode(gstrxModel.getSpecialClassCommCode());
			coverageAdd.setSpecialClassCode(gstrxModel.getSpecialClassCode());
			coverageAdd.setSpecialCaseIndicator(gstrxModel.getSpecialCaseInd());
			coverageAdd.setSigningAgent(gstrxModel.getSigningAgt());
			coverageAdd.setReversalCode(gstrxModel.getReversalCode());
			coverageAdd.setCovResidentState(gstrxModel.getResidentState());

			if (gstrxModel.getRateFactPrem() != null)
				coverageAdd.setRatingFactorPremium(gstrxModel.getRateFactPrem().toString());
			else
				coverageAdd.setRatingFactorPremium("");
			coverageAdd.setProductCode(gstrxModel.getProductCode1());
			coverageAdd.setProducerGroupCode(gstrxModel.getProducerGroupCode());

			if (gstrxModel.getProcessDate() != null)
				coverageAdd.setProcessDate(DateHelper.toFormattedNumericString(gstrxModel.getProcessDate()));
			else
				coverageAdd.setProcessDate("");

			if (gstrxModel.getOrigProcessDate() != null)
				coverageAdd.setOrigProcessDate(DateHelper.toFormattedNumericString(gstrxModel.getOrigProcessDate()));
			else
				coverageAdd.setOrigProcessDate(toFormattedNumericString(LocalDate.of(1, 1, 1)));
			coverageAdd.setPremiumClassCode(gstrxModel.getPremiumClassCode());
			coverageAdd.setPolicyStatus(gstrxModel.getPolicyStatus());
			coverageAdd.setPolicyNumber(gstrxModel.getPolicyNumber());
			coverageAdd.setPlanId(gstrxModel.getPlanId());
			coverageAdd.setOriginatorCode(gstrxModel.getOriginatorCode());

			if (gstrxModel.getNonStandardPrem() != null)
				coverageAdd.setNonStandardPremium(gstrxModel.getNonStandardPrem().toString());
			else
				coverageAdd.setNonStandardPremium("");

			coverageAdd.setNonStandardInd(gstrxModel.getNonStandardInd());
			coverageAdd.setCovIssueCounty(gstrxModel.getIssueCounty());

			if (gstrxModel.getIssueAge() != null)
				coverageAdd.setIssueAge(gstrxModel.getIssueAge().toString());
			else
				coverageAdd.setIssueAge(gstrxModel.getIssueAge().toString());

			if (gstrxModel.getIssueDate() != null)
				coverageAdd.setIssueDate(DateHelper.toFormattedNumericString(gstrxModel.getIssueDate()));
			else
				coverageAdd.setIssueDate("");

			coverageAdd.setCovIssueState(gstrxModel.getIssueState());
			coverageAdd.setInsuredLastName(gstrxModel.getInsuredLastName());

			if (gstrxModel.getInsuredDob() != null)
				coverageAdd.setInsuredDob(DateHelper.toFormattedNumericString(gstrxModel.getInsuredDob()));
			else
				coverageAdd.setInsuredDob("");

			coverageAdd.setConfirmationIdInd(gstrxModel.getConfirmationIdind());
			coverageAdd.setConfirmationId(gstrxModel.getConfirmationIdName());

			if (gstrxModel.getHomeOffcRecDate() != null)
				coverageAdd.setCovHoRecvdDate(DateHelper.toFormattedNumericString(gstrxModel.getHomeOffcRecDate()));
			else
				coverageAdd.setCovHoRecvdDate("");

			coverageAdd.setCovDeliveryState(gstrxModel.getDeliveryState());

			if (gstrxModel.getEffectiveDate() != null)
				coverageAdd.setEffectiveDate(DateHelper.toFormattedNumericString(gstrxModel.getEffectiveDate()));
			else
				coverageAdd.setEffectiveDate("");

			if (gstrxModel.getAppSignedDate() != null)
				coverageAdd
						.setApplicationSignedDate(DateHelper.toFormattedNumericString(gstrxModel.getAppSignedDate()));
			else
				coverageAdd.setApplicationSignedDate("");

			if (gstrxModel.getFlatExtraPremium() != null)
				coverageAdd.setFlatExtraPremium(gstrxModel.getFlatExtraPremium().toString());
			else
				coverageAdd.setFlatExtraPremium(gstrxModel.getFlatExtraPremium().toString());

			coverageAdd.setGroupProcessesInd(gstrxModel.getGroupProcessesInd());
			coverageAdd.setFundNumber(gstrxModel.getFundNo());
			if (gstrxModel.getModelPremium() != null)
				coverageAdd.setModalPremium(gstrxModel.getModelPremium().toString());
			else
				coverageAdd.setModalPremium("");
			coverageAdd.setRatingFactorCommissionCode(gstrxModel.getRateFactCommCode());
			
			coverageAdd.setTeamId(gstrxModel.getTeamId());
			coverageAddList.add(coverageAdd);
		}
		return coverageAddList;
	}

	private void exportPaymentData() throws IOException {
		List<NatrxModel> natrxModelList = getPaymentDataFromDB();
		if (natrxModelList != null && natrxModelList.size() > 0) {
			if (exportMode != null && exportMode.equalsIgnoreCase("R")) {
				addPaymentDataInOutputCsvFile(paymentFilenamePrefix + cycleIdentifierForExport, natrxModelList);
			} else if (exportMode != null && exportMode.equalsIgnoreCase("O")) {
				addPaymentDataInDatFile(natrxModelList);
			}
		}
	}

	private void addPaymentDataInDatFile(List<NatrxModel> natrxModelList)
			throws IOException {
		List<Payment> paymentList = buildPaymentList(natrxModelList);
		if (paymentList != null && paymentList.size() > 0) {
			for (Payment payment : paymentList) {
				buildRow(payment.getFiller(0), payment.getCompanyCode(), payment.getPolicyNumber(),
						payment.getAgentId(), payment.getAgentProfile(), payment.getTrxCode(),
						payment.getEffectiveDate(), payment.getOnlineDateTimeStamp(), payment.getGroupProcessesInd(),
						payment.getFiller(10), payment.getOperId(), payment.getTermId(), payment.getOriginatorCode(),
						payment.getOnlineDeletedRevisedInd(), payment.getSortClassCode(), payment.getSortSequence(),
						payment.getSortDate(), payment.getFileCode(), payment.getProcessDate(),
						payment.getSystemSourceCode(), payment.getReversalCode(), payment.getReversalDate(),
						payment.getReversalFileCode(), payment.getSourceOfTrxCode(), payment.getTrxAmt(false),
						payment.getAdminSeqNo(), payment.getCoverageSeqNo(), payment.getExplodeIndicator(),
						payment.getProductCode(), payment.getFiller(5), payment.getSystemDate(),
						payment.getHourAndMinute(), payment.getInterExternInd(), payment.getBatchCode(),
						payment.getSeqNo(), payment.getClientIdNo(), payment.getAdminPostNo(),
						payment.getOrigEffectiveDate(), payment.getRecordType(), payment.getActionInd(),
						payment.getHistoryProcessDate(), payment.getConfirmationIdInd(), payment.getConfirmationId(), 
						payment.getFiller(12), payment.getOrigProcessDate(),
						payment.getPplusFutureUse(5), payment.getErrorArea(40), payment.getFundNumber(),
						payment.getFiller(38), payment.getTradePartnerIdNum(), payment.getClearinghouseName(),
						payment.getTradePartnerCntlNum(), payment.getClearinghouseCntlNum(),
						payment.getDistribCustAcctNum(), payment.getDistribTrxIdNum(), payment.getApplicationCntlNum(),
						payment.getFiller(68), payment.getInsuredLastName(), payment.getPolicyStatus(),
						payment.getCoverageQualifier(), payment.getCvgType(), payment.getCvgEffDate(),
						payment.getCvgAppSignDate(), payment.getCvgPlanCode(), payment.getCvgPiece(),
						payment.getFiller(75), payment.getPremiumCategory(), payment.getCommissionInd(),
						payment.getMultiplePaymtInd(), payment.getTen35Indicator(), payment.getInitialPayInd(),
						payment.getPercentOverride(false), payment.getDurationOver(), payment.getDurationAdj(),
						payment.getSurrenderedAmt(false), payment.getSurrdByFileCD(), payment.getUserArea1(),
						payment.getUserArea2(), payment.getTrxDescription(), payment.getPercentOverInd(),
						payment.getSpecialClassCode(), payment.getPremiumClassCode(), payment.getSequenceCapInd(),
						payment.getPlan1stDepDate(), payment.getPremRateFactor(false), payment.getContraPremiumInd(),
						payment.getCommRteVarCodeA(), payment.getCommRteVarCodeB(), payment.getCommRteVarCodeC(),
						payment.getFiller(37), payment.getNonStandardInd(), payment.getSpecClassComCd(),
						payment.getSpecClassComInd(), payment.getSpecClassPrem(), payment.getRatFactCommCode(),
						payment.getRatFactCommInd(), payment.getRatFactPremium(), payment.getFlatExtraCommissionCode(),
						payment.getFlatExtraCommissionInd(), payment.getFlatExtraPremium(),
						payment.getFlatExtraCommissionCode(), payment.getFlatExtraCommissionInd(),
						payment.getFlatExtraPremium(), payment.getFlatExtraCommissionCode(),
						payment.getFlatExtraCommissionInd(), payment.getFlatExtraPremium(),
						payment.getFlatExtraCommissionCode(), payment.getFlatExtraCommissionInd(),
						payment.getFlatExtraPremium(), payment.getFlatExtraCommissionCode(),
						payment.getFlatExtraCommissionInd(), payment.getFlatExtraPremium(),
						payment.getFlatExtraCommissionCode(), payment.getFlatExtraCommissionInd(),
						payment.getFlatExtraPremium(), payment.getBasisAmount(false), payment.getPriorPaidtoDate(),
						payment.getPaidtoDate(), payment.getTotalPolicyCommission(), payment.getLastFinAcitivityDatae(),
						payment.getPremiumDuration(), payment.getFiller(0), payment.getApproverUserId(),
						payment.getApprovalDate(), payment.getApproverUserId(), payment.getApprovalDate(),
						payment.getApproverUserId(), payment.getApprovalDate(), payment.getApproverUserId(),
						payment.getApprovalDate(), payment.getApproverUserId(), payment.getApprovalDate(),
						payment.getApproverUserId(), payment.getApprovalDate(), payment.getApproverUserId(),
						payment.getApprovalDate(), payment.getApproverUserId(), payment.getApprovalDate(),
						payment.getApproverUserId(), payment.getApprovalDate(), payment.getApproverUserId(),
						payment.getApprovalDate());
			}
		}
	}

	private List<NatrxModel> getPaymentDataFromDB() {
		NatrxModel natrxModel = (NatrxModel) getBean("natrxModel");
		natrxModel.setCyclNo(cycleIdentifierForExport);
		natrxModel.setSearchInd("A");
		try {
			return getPaymentService().getPaymentData(getUserContext(), natrxModel);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		return null;
	}

	private void addPaymentDataInOutputCsvFile(String fileName, List<NatrxModel> natrxModelList) throws IOException {

		buildRow("COMPANY_CODE", "POLICY_NUMBER", "TRX_CODE", "EFFECTIVE_DATE", "GROUP_PROCESS_IND",
				"ORIGINATOR_CODE", "ONLINE_DEL_REV_IND", "PROCESS_DATE", "SYSTEM_SORCE_CODE", "REVERSAL_CODE",
				"REVERSAL_DATE", "TRX_AMOUNT", "ADMIN_SEQUENCE_NO", "COVERAGE_SEQ_NO", "PRODUCT_CODE1", "FUND_NUMBER",
				"INSURED_LAST_NAME", "POLICY_STATUS", "COVERAGE_QUALIFIER", "PREMIUM_CATEGORY", "COMMISSION_IND",
				"MULTIPLE_PAYMT_IND", "TEN35_INDICATOR", "INITIAL_PAY_IND", "PERCENT_OVERRIDE", "DURATION_OVER",
				"DURATION_ADJ", "SURRENDERED_AMT", "SURRD_BY_FILE_CD", "USER_AREA1", "USER_AREA2", "TRX_DESCRIPTION",
				"PERCENT_OVER_IND", "SPECIAL_CLASS_CODE", "PREMIUM_CLASS_CODE", "SEQUENCE_CAP_IND", "PLAN1ST_DEP_DATE",
				"PREM_RATE_FACTOR", "CONTRA_PREMIUM_IND", "COMM_RTE_VAR_CDE_A", "COMM_RTE_VAR_CDE_B",
				"COMM_RTE_VAR_CDE_C", "NON_STANDARD_IND", "SPEC_CLASS_COM_CD", "SPEC_CLASS_COM_IND", "SPEC_CLASS_PREM",
				"RAT_FACT_COMM_CODE", "RAT_FACT_COMM_IND", "RAT_FACT_PREMIUM", "BASIS_AMOUNT", "PRIOR_PAID_TO_DATE",
				"PAID_TO_DATE", "CONFIRMATION_ID_IND", "CONFIRMATION_ID", "ORIG_PROCESS_DT_R");

		List<Payment> paymentList = buildPaymentList(natrxModelList);
		for (Payment payment : paymentList) {
			buildRow(payment.getCompanyCode(), payment.getPolicyNumber(), payment.getTrxCode(),
					payment.getEffectiveDate(), payment.getGroupProcessesInd(), payment.getOriginatorCode(),
					payment.getOnlineDeletedRevisedInd(), payment.getProcessDate(), payment.getSystemSourceCode(),
					payment.getReversalCode(), payment.getReversalDate(), payment.getTrxAmt(true),
					payment.getAdminSeqNo(), payment.getCoverageSeqNo(), payment.getProductCode(),
					payment.getFundNumber(), payment.getInsuredLastName(), payment.getPolicyStatus(),
					payment.getCoverageQualifier(), payment.getPremiumCategory(), payment.getCommissionInd(),
					payment.getMultiplePaymtInd(), payment.getTen35Indicator(), payment.getInitialPayInd(),
					payment.getPercentOverride(), payment.getDurationOver(), payment.getDurationAdj(),
					payment.getSurrenderedAmt(true), payment.getSurrdByFileCD(), payment.getUserArea1(),
					payment.getUserArea2(), payment.getTrxDescription(), payment.getPercentOverInd(),
					payment.getSpecialClassCode(), payment.getPremiumClassCode(), payment.getSequenceCapInd(),
					payment.getPlan1stDepDate(), payment.getPremRateFactor(true), payment.getContraPremiumInd(),
					payment.getCommRteVarCodeA(), payment.getCommRteVarCodeB(), payment.getCommRteVarCodeC(),
					payment.getNonStandardInd(), payment.getSpecClassComCd(), payment.getSpecClassComInd(),
					payment.getSpecClassPrem(), payment.getRatFactCommCode(), payment.getRatFactCommInd(),
					payment.getRatFactPremium(), payment.getBasisAmount(true), payment.getPriorPaidtoDate(),
					payment.getPaidtoDate(), payment.getConfirmationIdInd(), payment.getConfirmationId(), payment.getOrigProcessDate());
		}
		trxDataMap.put(fileName + ".csv", data);
		data = null;
	}

	private List<Payment> buildPaymentList(List<NatrxModel> natrxModelList) {
		List<Payment> paymentList = new ArrayList<Payment>();
		Double totalFrwdAdvTrxAmt = 0.0;
		Double totalReversal = 0.0;
		ExportReport report = new ExportReport();
		report.setTrxName(payName);
		report.setTotalTrxs(natrxModelList.size());
		
		for (NatrxModel natrxModel : natrxModelList) {
			Payment payment = new Payment();
			payment.setCompanyCode(natrxModel.getCompanyCode());
			payment.setPolicyNumber(natrxModel.getPolicyNumber());
			payment.setTrxCode(natrxModel.getTrxCode());
			if (natrxModel.getEffectiveDate() != null)
				payment.setEffectiveDate(DateHelper.toFormattedNumericString(natrxModel.getEffectiveDate()));
			else
				payment.setEffectiveDate("");
			payment.setGroupProcessesInd(natrxModel.getGroupProcessInd());
			payment.setOriginatorCode(natrxModel.getOriginatorCode());
			payment.setOnlineDeletedRevisedInd(natrxModel.getOnlineDelRevInd());
			if (natrxModel.getProcessDate() != null)
				payment.setProcessDate(DateHelper.toFormattedNumericString(natrxModel.getProcessDate()));
			else
				payment.setProcessDate("");
			
			if (natrxModel.getOrigProcessDate() != null)
				payment.setOrigProcessDate(DateHelper.toFormattedNumericString(natrxModel.getOrigProcessDate()));
			else
				payment.setOrigProcessDate(toFormattedNumericString(LocalDate.of(1, 1, 1)));
			payment.setSystemSourceCode(natrxModel.getSystemSorceCode());
			payment.setReversalCode(natrxModel.getReversalCode());
			if (natrxModel.getReversalDate() == null)
				payment.setReversalDate("");
			else
				payment.setReversalDate(natrxModel.getReversalDate());
			
			if (natrxModel.getTrxAmount() != null) {
				if (natrxModel.getReversalCode() != null && (natrxModel.getReversalCode().trim().equalsIgnoreCase("R")
						|| natrxModel.getReversalCode().trim().equalsIgnoreCase("Y"))) {
					totalReversal = totalReversal + natrxModel.getTrxAmount();
				} else {
					totalFrwdAdvTrxAmt = totalFrwdAdvTrxAmt + natrxModel.getTrxAmount();
				}
				String txmAmt=natrxModel.getTrxAmount().toString();
				if(txmAmt.startsWith("-"))
				{
					txmAmt=toReadablePacked(natrxModel.getTrxAmount(),2);
				}
				payment.setTrxAmt(txmAmt);
			} else {
				payment.setTrxAmt("");
			}

			if (natrxModel.getAdminSequenceNo() != null)
				payment.setAdminSeqNo(natrxModel.getAdminSequenceNo().toString());
			else
				payment.setAdminSeqNo("");

			payment.setCoverageSeqNo(natrxModel.getCoverageSeqNo());
			payment.setProductCode(natrxModel.getProductCode());
			payment.setFundNumber(natrxModel.getFundNumber());
			payment.setInsuredLastName(natrxModel.getInsuredLastName());
			payment.setPolicyStatus(natrxModel.getPolicyStatus());
			if (natrxModel.getCoverageQualifier() == null)
				payment.setCoverageQualifier("");
			else
				payment.setCoverageQualifier(natrxModel.getCoverageQualifier());
			payment.setPremiumCategory(natrxModel.getPremiumCategory());
			payment.setCommissionInd(natrxModel.getCommissionInd());
			if (natrxModel.getMultiplePaymtInd() != null)
				payment.setMultiplePaymtInd(natrxModel.getMultiplePaymtInd().toString());
			else
				payment.setMultiplePaymtInd("");
			payment.setTen35Indicator(natrxModel.getTen35Indicator());
			payment.setInitialPayInd(natrxModel.getInitialPayInd());
			if (natrxModel.getPercentOverride() != null)
				payment.setPercentOverride(natrxModel.getPercentOverride().toString());
			else
				payment.setPercentOverride(null);
			if (natrxModel.getDurationOver() != null)
				payment.setDurationOver(natrxModel.getDurationOver().toString());
			else
				payment.setDurationOver("");
			if (natrxModel.getDurationAdj() != null)
				payment.setDurationAdj(natrxModel.getDurationAdj().toString());
			else
				payment.setDurationAdj("");
			if (natrxModel.getSurrenderedAmt() != null)
				payment.setSurrenderedAmt(natrxModel.getSurrenderedAmt().toString());
			else
				payment.setSurrdByFileCD("");
			if (natrxModel.getSurrdByFileCD() != null)
				payment.setSurrdByFileCD(natrxModel.getSurrdByFileCD().toString());
			else
				payment.setSurrdByFileCD("");
			if (natrxModel.getUserArea1() == null)
				payment.setUserArea1("");
			else
				payment.setUserArea1(natrxModel.getUserArea1());
			if (natrxModel.getUserArea2() == null)
				payment.setUserArea2("");
			else
				payment.setUserArea2(natrxModel.getUserArea2());
			if (natrxModel.getTrxDescription() == null)
				payment.setTrxDescription("");
			else
				payment.setTrxDescription(natrxModel.getTrxDescription());
			payment.setPercentOverInd(natrxModel.getPercentOverInd());
			payment.setSpecialClassCode(natrxModel.getSpecialClassCode());
			payment.setPremiumClassCode(natrxModel.getPremiumClassCode());
			payment.setSequenceCapInd(natrxModel.getSequenceCapInd());
			if (natrxModel.getPlan1stDepDate() == null)
				payment.setPlan1stDepDate("");
			else
				payment.setPlan1stDepDate(natrxModel.getPlan1stDepDate());
			if (natrxModel.getPremRateFactor() != null)
				payment.setPremRateFactor(natrxModel.getPremRateFactor().toString());
			else
				payment.setPremRateFactor("");
			payment.setContraPremiumInd(natrxModel.getContraPremiumInd());
			payment.setCommRteVarCodeA(natrxModel.getCommRteVarCodeA());
			payment.setCommRteVarCodeB(natrxModel.getCommRteVarCodeB());
			payment.setCommRteVarCodeC(natrxModel.getCommRteVarCodeC());
			payment.setNonStandardInd(natrxModel.getNonStandardInd());
			payment.setSpecClassComCd(natrxModel.getSpecClassComCd());
			payment.setSpecClassComInd(natrxModel.getSpecClassComInd());
			if (natrxModel.getSpecClassPrem() != null)
				payment.setSpecClassPrem(natrxModel.getSpecClassPrem().toString());
			else
				payment.setSpecClassPrem("");
			payment.setRatFactCommCode(natrxModel.getRatFactCommCode());
			payment.setRatFactCommInd(natrxModel.getRatFactCommInd());
			if (natrxModel.getRatFactPremium() != null)
				payment.setRatFactPremium(natrxModel.getRatFactPremium().toString());
			else
				payment.setRatFactPremium("");
			if (natrxModel.getBasisAmount() != null)
				payment.setBasisAmount(natrxModel.getBasisAmount().toString());
			else
				payment.setBasisAmount("");
			if (natrxModel.getPriorPaidtoDate() != null)
				payment.setPriorPaidtoDate(DateHelper.toFormattedNumericString(natrxModel.getPriorPaidtoDate()));
			else
				payment.setPriorPaidtoDate("");
			if (natrxModel.getPaidtoDate() != null)
				payment.setPaidtoDate(DateHelper.toFormattedNumericString(natrxModel.getPaidtoDate()));
			else
				payment.setPaidtoDate("");
			payment.setConfirmationIdInd(natrxModel.getConfirmationIdInd());
			payment.setConfirmationId(natrxModel.getConfirmationId());
			paymentList.add(payment);
		}
		
		if (totalReversal != null)
			report.setTotalReveralDollars("" + totalReversal);
		if (totalFrwdAdvTrxAmt != null)
			report.setTotalDollars("" + totalFrwdAdvTrxAmt);
		
		trxsReport.add(report);
		return paymentList;
	}

	private void exportPolicyTerminationData() throws IOException {
		List<XttrxModel> terminationModelList = getPolicyTerminationDataFromDB();
		if (terminationModelList != null && terminationModelList.size() > 0) {
			if (exportMode != null && exportMode.equalsIgnoreCase("R"))
				addPolicyTerminationDataInCsvFile(policyTerminationFileNamePrefix + cycleIdentifierForExport,
						terminationModelList);
			else if (exportMode != null && exportMode.equalsIgnoreCase("O"))
				addPolicyTerminationDataInDatFile(terminationModelList);
		}
	}

	private List<XttrxModel> getPolicyTerminationDataFromDB() {
		XttrxModel xttrxModel = (XttrxModel) getBean("xttrxModel");
		xttrxModel.setCycleNumber(cycleIdentifierForExport);
		xttrxModel.setSearchInd("A");
		try {
			return getTerminationService().getPolicyTerminationData(getUserContext(), xttrxModel);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		return null;
	}

	private void addPolicyTerminationDataInCsvFile(String policyExportFileName, List<XttrxModel> xttrxModelList)
			throws IOException {

		buildRow("COMPANY_CODE", "POLICY_NUMBER", "TRX_CODE", "EFFECTIVE_DATE", "GROUP_PROCESS_IND",
				"ORIGINATOR_CODE", "PROCESS_DATE", "SYSTEM_SORCE_CODE", "REVERSAL_CODE", "TRX_AMOUNT",
				"ADMIN_SEQUENCE_NO", "COVERAGE_SEQ_NO", "PRODUCT_CODE1", "FUND_NUMBER", "INSURED_LAST_NAME",
				"POLICY_STATUS", "TEN35_INDICATOR", "FREE_WITHDRAW_AMT", "PROCESS_AMOUNT", "USER_AREA1", "USER_AREA2",
				"CONFIRMATION_ID_IND", "CONFIRMATION_ID", "ORIG_PROCESS_DT_R");

		List<PolicyTermination> policyTerminationList = buildPolicyTerminationList(xttrxModelList);
		for (PolicyTermination policyTermination : policyTerminationList) {
			buildRow(policyTermination.getCompanyCode(), policyTermination.getPolicyNumber(),
					policyTermination.getTrxCode(), policyTermination.getEffectiveDate(),
					policyTermination.getGroupProcessesInd(), policyTermination.getOriginatorCode(),
					policyTermination.getProcessDate(), policyTermination.getSystemSourceCode(),
					policyTermination.getReversalCode(), policyTermination.getTrxAmt(true),
					policyTermination.getAdminSeqNo(), policyTermination.getCoverageSeqNo(),
					policyTermination.getProductCode(), policyTermination.getFundNumber(),
					policyTermination.getInsuredLastName(), policyTermination.getPolicyStatus(),
					policyTermination.getTen35Indicator(), policyTermination.getFreeWithdrawAmt(true),
					policyTermination.getProcessAmount(true), policyTermination.getUserArea1(),
					policyTermination.getUserArea2(), policyTermination.getConfirmationIdInd(),
					policyTermination.getConfirmationId(), policyTermination.getOrigProcessDate());
		}
		trxDataMap.put(policyExportFileName + ".csv", data);
		data = null;
	}

	private void addPolicyTerminationDataInDatFile(List<XttrxModel> xttrxModelList)
			throws IOException {
		List<PolicyTermination> policyTerminationList = buildPolicyTerminationList(xttrxModelList);
		for (PolicyTermination policyTermination : policyTerminationList) {
			buildRow(policyTermination.getCompanyCode(), policyTermination.getPolicyNumber(),
					policyTermination.getAgentId(), policyTermination.getAgentProfile(), policyTermination.getTrxCode(),
					policyTermination.getEffectiveDate(), policyTermination.getOnlineDateTimeStamp(),
					policyTermination.getGroupProcessesInd(), policyTermination.getFiller(10),
					policyTermination.getOperId(), policyTermination.getTermId(), policyTermination.getOriginatorCode(),
					policyTermination.getOnlineDeletedRevisedInd(), policyTermination.getSortClassCode(),
					policyTermination.getSortSequence(), policyTermination.getSortDate(),
					policyTermination.getFileCode(), policyTermination.getProcessDate(),
					policyTermination.getSystemSourceCode(), policyTermination.getReversalCode(),
					policyTermination.getReversalDate(), policyTermination.getReversalFileCode(),
					policyTermination.getSourceOfTrxCode(), policyTermination.getTrxAmt(false),
					policyTermination.getAdminSeqNo(), policyTermination.getCoverageSeqNo(),
					policyTermination.getExplodeIndicator(), policyTermination.getProductCode(),
					policyTermination.getFiller(5), policyTermination.getSystemDate(),
					policyTermination.getHourAndMinute(), policyTermination.getInterExternInd(),
					policyTermination.getBatchCode(), policyTermination.getSeqNo(), policyTermination.getClientIdNo(),
					policyTermination.getAdminPostNo(), policyTermination.getOrigEffectiveDate(),
					policyTermination.getRecordType(), policyTermination.getActionInd(),
					policyTermination.getHistoryProcessDate(), policyTermination.getConfirmationIdInd(),
					policyTermination.getConfirmationId(), policyTermination.getFiller(12), policyTermination.getOrigProcessDate(), policyTermination.getPplusFutureUse(5),
					policyTermination.getErrorArea(40), policyTermination.getFundNumber(),
					policyTermination.getFiller(38), policyTermination.getTradePartnerIdNum(),
					policyTermination.getClearinghouseName(), policyTermination.getTradePartnerCntlNum(),
					policyTermination.getClearinghouseCntlNum(), policyTermination.getDistribCustAcctNum(),
					policyTermination.getDistribTrxIdNum(), policyTermination.getApplicationCntlNum(),
					policyTermination.getPplusFutureUse(68), policyTermination.getInsuredLastName(),
					policyTermination.getPolicyStatus(), policyTermination.getFiller(100),
					policyTermination.getTen35Indicator(), policyTermination.getFreeWithdrawAmt(false),
					policyTermination.getProcessAmount(false), policyTermination.getUserArea1(),
					policyTermination.getUserArea2(), policyTermination.getFiller(100),
					policyTermination.getTotalPolicyCommisions(false),
					policyTermination.getTotalPolicyRecoupments(false), policyTermination.getLastFinActivityDate(),
					policyTermination.getPcrStatusDate(), policyTermination.getChrgbkMethod(),
					policyTermination.getChrgbkHistMode(), policyTermination.getLastSurrdProcessDate(),
					policyTermination.getLastSurrdFileCode(), policyTermination.getLastSurrdPremium(false),
					policyTermination.getAuxiliaryTrxInd(), policyTermination.getUnderwritingStatusCode(),
					policyTermination.getFiller(218));

		}
	}

	private List<PolicyTermination> buildPolicyTerminationList(List<XttrxModel> xttrxModelList) {

		List<PolicyTermination> policyTerminationList = new ArrayList<PolicyTermination>();
		Double totalFrwdAdvTrxAmt = 0.0;
		Double totalReversal = 0.0;
		ExportReport report = new ExportReport();
		report.setTrxName(termName);
		report.setTotalTrxs(xttrxModelList.size());
		
		for (XttrxModel xttrxModel : xttrxModelList) {
			PolicyTermination policyTermination = new PolicyTermination();
			policyTermination.setCompanyCode(xttrxModel.getCompanyCode());
			policyTermination.setPolicyNumber(xttrxModel.getPolicyNumber());
			policyTermination.setTrxCode(xttrxModel.getTrxCode());

			if (xttrxModel.getEffectiveDate() != null) {
				policyTermination.setEffectiveDate(DateHelper.toFormattedNumericString(xttrxModel.getEffectiveDate()));
			} else {
				policyTermination.setEffectiveDate("");
			}

			policyTermination.setGroupProcessesInd(xttrxModel.getGroupProcessInd());
			policyTermination.setOriginatorCode(xttrxModel.getOriginatorCode());

			if (xttrxModel.getProcessDate() != null)
				policyTermination.setProcessDate(DateHelper.toFormattedNumericString(xttrxModel.getProcessDate()));
			else
				policyTermination.setProcessDate("");
			
			if (xttrxModel.getOrigProcessDate() != null)
				policyTermination.setOrigProcessDate(DateHelper.toFormattedNumericString(xttrxModel.getOrigProcessDate()));
			else
				policyTermination.setOrigProcessDate(toFormattedNumericString(LocalDate.of(1, 1, 1)));

			policyTermination.setSystemSourceCode(xttrxModel.getSystemSourceCode());
			policyTermination.setReversalCode(xttrxModel.getReversalCode());

			if (xttrxModel.getTrxAmount() != null) {
				if (xttrxModel.getReversalCode() != null && (xttrxModel.getReversalCode().trim().equalsIgnoreCase("R")
						|| xttrxModel.getReversalCode().trim().equalsIgnoreCase("R"))) {
					totalReversal = totalReversal + xttrxModel.getTrxAmount();

				} else {
					totalFrwdAdvTrxAmt = totalFrwdAdvTrxAmt + xttrxModel.getTrxAmount();
				}
				policyTermination.setTrxAmt(xttrxModel.getTrxAmount().toString());
				
				String termTrxAmt = xttrxModel.getTrxAmount().toString();
				if(termTrxAmt.startsWith("-"))
				{
					termTrxAmt = toReadablePacked(xttrxModel.getTrxAmount(), 2);
				}
				policyTermination.setTrxAmt(termTrxAmt);
			} else {
				policyTermination.setTrxAmt("");
			}
			if (xttrxModel.getAdminSeqNo() != null)
				policyTermination.setAdminSeqNo(xttrxModel.getAdminSeqNo().toString());
			else
				policyTermination.setAdminSeqNo("");
			policyTermination.setProductCode(xttrxModel.getProductCode1());
			policyTermination.setFundNumber(xttrxModel.getFundNo());
			policyTermination.setInsuredLastName(xttrxModel.getInsuredLastName());
			policyTermination.setPolicyStatus(xttrxModel.getPolicyStatus());

			if (xttrxModel.getUserArea1() == null)
				policyTermination.setUserArea1("");
			else
				policyTermination.setUserArea1(xttrxModel.getUserArea1());

			if (xttrxModel.getUserArea2() == null)
				policyTermination.setUserArea2("");
			else
				policyTermination.setUserArea2(xttrxModel.getUserArea2());

			policyTermination.setConfirmationIdInd(xttrxModel.getConfirmationIdInd());
			policyTermination.setConfirmationId(xttrxModel.getConfirmationId());
			policyTermination.setTen35Indicator(xttrxModel.getTen35Indicator());
			policyTermination.setFreeWithdrawAmt(xttrxModel.getFreeWithdrawAmt().toString());
			policyTermination.setCoverageSeqNo(xttrxModel.getCoverageSeqNumber());
			policyTermination.setProcessAmount(xttrxModel.getProcessAmount().toString());

			policyTerminationList.add(policyTermination);
		}
		if (totalReversal != null)
			report.setTotalReveralDollars("" + totalReversal);
		if (totalFrwdAdvTrxAmt != null)
			report.setTotalDollars("" + totalFrwdAdvTrxAmt);
		
		trxsReport.add(report);
		return policyTerminationList;
	}

	private void exportAssetBasedCommissionData() throws IOException {
		List<AbcTrxModel> abcTrxModelList = getAssetBasedCommissionDataFromDB();
		if (abcTrxModelList != null && abcTrxModelList.size() > 0) {
			if (exportMode != null && exportMode.equalsIgnoreCase("R"))
				addAssetBasedCommisionDataInOutputCsvFile(assetBasedCommissioFilenamePrefix + cycleIdentifierForExport,
						abcTrxModelList);
			else if (exportMode != null && exportMode.equalsIgnoreCase("O"))
				addAssetBasedCommisionDataInOutputDatFile(abcTrxModelList);
		}
	}

	private List<AbcTrxModel> getAssetBasedCommissionDataFromDB() {
		AbcTrxModel abcTrxModel = (AbcTrxModel) getBean("abcTrxModel");
		abcTrxModel.setCyclNo(cycleIdentifierForExport);
		abcTrxModel.setSearchInd("A");
		try {
			return getAbcService().getAbcTrxData(getUserContext(), abcTrxModel);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		return null;
	}

	private void addAssetBasedCommisionDataInOutputCsvFile(String assetBasedCommissionFilenamePrefix,
			List<AbcTrxModel> abcTrxModelList) throws IOException {

		buildRow("COMPANY_CODE", "POLICY_NUMBER", "TRX_CODE", "EFFECTIVE_DATE", "GROUP_PROCESS_IND",
				"ORIGINATOR_CODE", "PROCESS_DATE", "SYSTEM_SORCE_CODE", "REVERSAL_CODE", "TRX_AMOUNT",
				"ADMIN_SEQUENCE_NO", "COVERAGE_SEQ_NO", "PRODUCT_CODE1", "FUND_NUMBER", "PRIOR_ACCOUNT_VALUE",
				"CURRENT_ACCOUNT_VALUE", "STATUTORY_COMPANY_CODE", "PLAN_CODE", "LINE_OF_BUSINESS",
				"ABC_VALUATION_METHOD", "ABC_VALUATION_FREQUENCY", "LAST_VALUATION_DATE", "NEXT_VALUATION_DATE",
				"WAITING_PERIOD", "MINIMUM_ASSET_VALUE", "COMMISSION_INDICATOR", "CONFIRMATION_ID_IND",
				"CONFIRMATION_ID","ORIG_PROCESS_DT_R");

		List<AssetBasedCommission> assetBasedCommissionnList = buildAssetBasedCommissionList(abcTrxModelList);
		for (AssetBasedCommission assetBasedCommission : assetBasedCommissionnList) {
			buildRow(assetBasedCommission.getCompanyCode(), assetBasedCommission.getPolicyNumber(),
					assetBasedCommission.getTrxCode(), assetBasedCommission.getEffectiveDate(),
					assetBasedCommission.getGroupProcessesInd(), assetBasedCommission.getOriginatorCode(),
					assetBasedCommission.getProcessDate(), assetBasedCommission.getSystemSourceCode(),
					assetBasedCommission.getReversalCode(), assetBasedCommission.getTrxAmt(true),
					assetBasedCommission.getAdminSeqNo(), assetBasedCommission.getCoverageSeqNo(),
					assetBasedCommission.getProductCode(), assetBasedCommission.getFundNumber(),
					assetBasedCommission.getPriorAccountValue(true), assetBasedCommission.getCurrentAccountValue(true),
					assetBasedCommission.getStatutoryCompanyCode(), assetBasedCommission.getPlanCode(),
					assetBasedCommission.getLineOfBusiness(), assetBasedCommission.getAbcValuationMethod(),
					assetBasedCommission.getAbcValuationFrequency(), assetBasedCommission.getLastValuationDate(),
					assetBasedCommission.getNextValuationDate(), assetBasedCommission.getWaitingPeriod(),
					assetBasedCommission.getMinimumAssetValue(true), assetBasedCommission.getCommissionIndicator(),
					assetBasedCommission.getConfirmationIdInd(), assetBasedCommission.getConfirmationId(), assetBasedCommission.getOrigProcessDate());
		}
		trxDataMap.put(assetBasedCommissionFilenamePrefix + ".csv", data);
		data = null;
	}

	private void addAssetBasedCommisionDataInOutputDatFile(List<AbcTrxModel> abcTrxModelList) throws IOException {

		List<AssetBasedCommission> assetBasedCommissionnList = buildAssetBasedCommissionList(abcTrxModelList);
		for (AssetBasedCommission assetBasedCommission : assetBasedCommissionnList) {
			buildRow(assetBasedCommission.getCompanyCode(), assetBasedCommission.getPolicyNumber(),
					assetBasedCommission.getAgentId(), assetBasedCommission.getAgentProfile(),
					assetBasedCommission.getTrxCode(), assetBasedCommission.getEffectiveDate(),
					assetBasedCommission.getOnlineDateTimeStamp(), assetBasedCommission.getGroupProcessesInd(),
					assetBasedCommission.getFiller(10), assetBasedCommission.getOperId(),
					assetBasedCommission.getTermId(), assetBasedCommission.getOriginatorCode(),
					assetBasedCommission.getOnlineDeletedRevisedInd(), assetBasedCommission.getSortClassCode(),
					assetBasedCommission.getSortSequence(), assetBasedCommission.getSortDate(),
					assetBasedCommission.getFileCode(), assetBasedCommission.getProcessDate(),
					assetBasedCommission.getSystemSourceCode(), assetBasedCommission.getReversalCode(),
					assetBasedCommission.getReversalDate(), assetBasedCommission.getReversalFileCode(),
					assetBasedCommission.getSourceOfTrxCode(), assetBasedCommission.getTrxAmt(false),
					assetBasedCommission.getAdminSeqNo(), assetBasedCommission.getCoverageSeqNo(),
					assetBasedCommission.getExplodeIndicator(), assetBasedCommission.getProductCode(),
					assetBasedCommission.getFiller(5), assetBasedCommission.getSystemDate(),
					assetBasedCommission.getHourAndMinute(), assetBasedCommission.getInterExternInd(),
					assetBasedCommission.getBatchCode(), assetBasedCommission.getSeqNo(),
					assetBasedCommission.getClientIdNo(), assetBasedCommission.getAdminPostNo(),
					assetBasedCommission.getOrigEffectiveDate(), assetBasedCommission.getRecordType(),
					assetBasedCommission.getActionInd(), assetBasedCommission.getHistoryProcessDate(),
					assetBasedCommission.getConfirmationIdInd(), assetBasedCommission.getConfirmationId(), assetBasedCommission.getFiller(12),
					assetBasedCommission.getOrigProcessDate(),assetBasedCommission.getPplusFutureUse(5), assetBasedCommission.getErrorArea(40),
					assetBasedCommission.getFundNumber(), assetBasedCommission.getFiller(38),
					assetBasedCommission.getTradePartnerIdNum(), assetBasedCommission.getClearinghouseName(),
					assetBasedCommission.getTradePartnerCntlNum(), assetBasedCommission.getClearinghouseCntlNum(),
					assetBasedCommission.getDistribCustAcctNum(), assetBasedCommission.getDistribTrxIdNum(),
					assetBasedCommission.getApplicationCntlNum(), assetBasedCommission.getPplusFutureUse(68),
					assetBasedCommission.getPriorAccountValue(false),
					assetBasedCommission.getCurrentAccountValue(false),
					assetBasedCommission.getTotalPolicyCommission(false),
					assetBasedCommission.getStatutoryCompanyCode(), assetBasedCommission.getPlanCode(),
					assetBasedCommission.getLineOfBusiness(), assetBasedCommission.getLastFinActivityDate(),
					assetBasedCommission.getAbcValuationMethod(), assetBasedCommission.getAbcValuationFrequency(),
					assetBasedCommission.getLastValuationDate(), assetBasedCommission.getNextValuationDate(),
					assetBasedCommission.getWaitingPeriod(), assetBasedCommission.getMinimumAssetValue(false),
					assetBasedCommission.getCommissionIndicator());
		}
		
	}

	private List<AssetBasedCommission> buildAssetBasedCommissionList(List<AbcTrxModel> abcTrxModelList) {
		List<AssetBasedCommission> assetBasedCommissionList = new ArrayList<AssetBasedCommission>();
		Double totalFrwdAdvTrxAmt=0.0;
		Double totalReversal=0.0;
		ExportReport report = new ExportReport();
		report.setTrxName(abcName);
		report.setTotalTrxs(abcTrxModelList.size());
		for (AbcTrxModel abcTrxModel : abcTrxModelList) {
			AssetBasedCommission assetBasedCommission = new AssetBasedCommission();
			assetBasedCommission.setCompanyCode(abcTrxModel.getCompanyCode());
			assetBasedCommission.setPolicyNumber(abcTrxModel.getPolicyNumber());
			assetBasedCommission.setTrxCode(abcTrxModel.getTrxCode());

			if (abcTrxModel.getEffectiveDate() != null)
				assetBasedCommission
						.setEffectiveDate(DateHelper.toFormattedNumericString(abcTrxModel.getEffectiveDate()));
			else
				assetBasedCommission.setEffectiveDate("");

			assetBasedCommission.setGroupProcessesInd(abcTrxModel.getGroupProcessInd());
			assetBasedCommission.setOriginatorCode(abcTrxModel.getOriginatorCode());

			if (abcTrxModel.getProcessDate() != null)
				assetBasedCommission.setProcessDate(DateHelper.toFormattedNumericString(abcTrxModel.getProcessDate()));
			else
				assetBasedCommission.setProcessDate("");
			
			if (abcTrxModel.getOrigProcessDate() != null)
				assetBasedCommission.setOrigProcessDate(DateHelper.toFormattedNumericString(abcTrxModel.getOrigProcessDate()));
			else
				assetBasedCommission.setOrigProcessDate(toFormattedNumericString(LocalDate.of(1, 1, 1)));
			assetBasedCommission.setSystemSourceCode(abcTrxModel.getSystemSorceCode());
			assetBasedCommission.setReversalCode(abcTrxModel.getReversalCode());

			if (abcTrxModel.getTrxAmount() != null){
				if(abcTrxModel.getReversalCode() != null &&
						(abcTrxModel.getReversalCode().trim().equalsIgnoreCase("R")||abcTrxModel.getReversalCode().trim().equalsIgnoreCase("Y"))){
					totalReversal=totalReversal+abcTrxModel.getTrxAmount();
				}else{
					totalFrwdAdvTrxAmt=totalFrwdAdvTrxAmt+abcTrxModel.getTrxAmount();
				}
					assetBasedCommission.setTrxAmt(abcTrxModel.getTrxAmount().toString());
			
			String abcTrxAmt=abcTrxModel.getTrxAmount().toString();
			if(abcTrxAmt.startsWith("-"))
			{
				abcTrxAmt=toReadablePacked(abcTrxModel.getTrxAmount(),2);
			}
			assetBasedCommission.setTrxAmt(abcTrxAmt);
			}
			else{
				assetBasedCommission.setTrxAmt("");
			}

			if (abcTrxModel.getAdminSequenceNo() != null)
				assetBasedCommission.setAdminSeqNo(abcTrxModel.getAdminSequenceNo().toString());
			else
				assetBasedCommission.setAdminSeqNo("");

			assetBasedCommission.setCoverageSeqNo(abcTrxModel.getCoverageSeqNo());
			assetBasedCommission.setProductCode(abcTrxModel.getProductCode1());
			assetBasedCommission.setFundNumber(abcTrxModel.getFundNumber());

			if (abcTrxModel.getPriorAccountValue() != null)
				assetBasedCommission.setPriorAccountValue(abcTrxModel.getPriorAccountValue().toString());
			else
				assetBasedCommission.setPriorAccountValue("");

			if (abcTrxModel.getCurrentAccountValue() != null)
				assetBasedCommission.setCurrentAccountValue(abcTrxModel.getCurrentAccountValue().toString());
			else
				assetBasedCommission.setCurrentAccountValue("");

			assetBasedCommission.setStatutoryCompanyCode(abcTrxModel.getStatutoryCompanyCode());
			assetBasedCommission.setPlanCode(abcTrxModel.getPlanCode());
			assetBasedCommission.setLineOfBusiness(abcTrxModel.getLineOfBusiness());
			assetBasedCommission.setAbcValuationMethod(abcTrxModel.getAbcValuationMethod());
			assetBasedCommission.setAbcValuationFrequency(abcTrxModel.getAbcValuationFrequency());

			if (abcTrxModel.getLastValuationDate() != null)
				assetBasedCommission
						.setLastValuationDate(DateHelper.toFormattedNumericString(abcTrxModel.getLastValuationDate()));
			else
				assetBasedCommission.setLastValuationDate("");

			if (abcTrxModel.getNextValuationDate() != null)
				assetBasedCommission
						.setNextValuationDate(DateHelper.toFormattedNumericString(abcTrxModel.getNextValuationDate()));
			else
				assetBasedCommission.setNextValuationDate("");

			if (abcTrxModel.getWaitingPeriod() != null)
				assetBasedCommission.setWaitingPeriod(abcTrxModel.getWaitingPeriod().toString());
			else
				assetBasedCommission.setWaitingPeriod("");

			if (abcTrxModel.getMinimumAssetValue() != null)
				assetBasedCommission.setMinimumAssetValue(abcTrxModel.getMinimumAssetValue().toString());
			else
				assetBasedCommission.setMinimumAssetValue("");

			assetBasedCommission.setCommissionIndicator(abcTrxModel.getCommissionIndicator());
			assetBasedCommission.setConfirmationIdInd(abcTrxModel.getConfirmationIdind());
			assetBasedCommission.setConfirmationId(abcTrxModel.getConfirmationIdName());

			assetBasedCommissionList.add(assetBasedCommission);
		}
		if (totalFrwdAdvTrxAmt != null)
			report.setTotalDollars("" + totalFrwdAdvTrxAmt);
		if (totalReversal != null)
			report.setTotalReveralDollars("" + totalReversal);
		
		trxsReport.add(report);
		return assetBasedCommissionList;
	}

	private void exportCostOfInsuranceData() throws IOException {
		List<XatrxModel> xatrxModelList = getCostOfInsuranceDataFromDB();
		if (xatrxModelList != null && xatrxModelList.size() > 0) {
			if (exportMode != null && exportMode.equalsIgnoreCase("R"))
				addCostOfInsuranceDataInCsvFile(costOfInsuranceFileNamePrefix + cycleIdentifierForExport,
						xatrxModelList);
			else if (exportMode != null && exportMode.equalsIgnoreCase("O"))
				addCostOfInsuranceDataInDatFile(xatrxModelList);
		}
	}

	private List<XatrxModel> getCostOfInsuranceDataFromDB() {
		XatrxModel xatrxModel = (XatrxModel) getBean("xatrxModel");
		xatrxModel.setCyclNo(cycleIdentifierForExport);
		xatrxModel.setSearchInd("A");
		try {
			return getCostOfInsuranceService().getCostOfInsuranceData(getUserContext(), xatrxModel);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		return null;
	}

	private void addCostOfInsuranceDataInCsvFile(String exportFileName, List<XatrxModel> xatrxModelList)
			throws IOException {

		buildRow("COMPANY_CODE", "POLICY_NUMBER", "TRX_CODE", "EFFECTIVE_DATE", "GROUP_PROCESS_IND",
				"ORIGINATOR_CODE", "PROCESS_DATE", "SYSTEM_SORCE_CODE", "REVERSAL_CODE", "TRX_AMOUNT",
				"ADMIN_SEQUENCE_NO", "COVERAGE_SEQ_NO", "PRODUCT_CODE1", "FUND_NUMBER", "INSURED_LAST_NAME",
				"POLICY_STATUS", "COVERAGE_QUALIFIER", "USER_AREA1", "USER_AREA2", "SPECIAL_CLASS_CODE",
				"PREMIUM_CLASS_CODE", "COMM_RTE_VAR_CDE_A", "COMM_RTE_VAR_CDE_B", "COMM_RTE_VAR_CDE_C",
				"CONFIRMATION_ID_IND", "CONFIRMATION_ID","ORIG_PROCESS_DT_R");

		List<CostOfInsurance> coiList = buildCostOfInsuranceList(xatrxModelList);
		for (CostOfInsurance coi : coiList) {
			buildRow(coi.getCompanyCode(), coi.getPolicyNumber(), coi.getTrxCode(),
					coi.getEffectiveDate(), coi.getGroupProcessesInd(), coi.getOriginatorCode(), coi.getProcessDate(),
					coi.getSystemSourceCode(), coi.getReversalCode(), coi.getTrxAmt(true), coi.getAdminSeqNo(),
					coi.getCoverageSeqNo(), coi.getProductCode(), coi.getFundNumber(), coi.getInsuredLastName(),
					coi.getPolicyStatus(), coi.getCoverageQualifier(), coi.getUserArea1(), coi.getUserArea2(),
					coi.getSpecialClassCode(), coi.getPremiumClassCode(), coi.getCommRteVarCdeA(),
					coi.getCommRteVarCdeB(), coi.getCommRteVarCdeC(), coi.getConfirmationIdInd(),
					coi.getConfirmationId(),coi.getOrigProcessDate());
		}
		trxDataMap.put(exportFileName + ".csv", data);
		data = null;
	}

	private void addCostOfInsuranceDataInDatFile(List<XatrxModel> xatrxModelList)
			throws IOException {

		List<CostOfInsurance> coiList = buildCostOfInsuranceList(xatrxModelList);
		for (CostOfInsurance coi : coiList) {
			buildRow(coi.getCompanyCode(), coi.getPolicyNumber(), coi.getAgentId(),
					coi.getAgentProfile(), coi.getTrxCode(), coi.getEffectiveDate(), coi.getOnlineDateTimeStamp(),
					coi.getGroupProcessesInd(), coi.getFiller(10), coi.getOperId(), coi.getTermId(),
					coi.getOriginatorCode(), coi.getOnlineDeletedRevisedInd(), coi.getSortClassCode(),
					coi.getSortSequence(), coi.getSortDate(), coi.getFileCode(), coi.getProcessDate(),
					coi.getSystemSourceCode(), coi.getReversalCode(), coi.getReversalDate(), coi.getReversalFileCode(),
					coi.getSourceOfTrxCode(), coi.getTrxAmt(false), coi.getAdminSeqNo(), coi.getCoverageSeqNo(),
					coi.getExplodeIndicator(), coi.getProductCode(), coi.getFiller(5), coi.getSystemDate(),
					coi.getHourAndMinute(), coi.getInterExternInd(), coi.getBatchCode(), coi.getSeqNo(),
					coi.getClientIdNo(), coi.getAdminPostNo(), coi.getOrigEffectiveDate(), coi.getRecordType(),
					coi.getActionInd(), coi.getHistoryProcessDate(), coi.getConfirmationIdInd(),
					coi.getConfirmationId(), coi.getFiller(12), coi.getOrigProcessDate(), coi.getPplusFutureUse(5), coi.getErrorArea(40), coi.getFundNumber(),
					coi.getFiller(38), coi.getTradePartnerIdNum(), coi.getClearinghouseName(),
					coi.getTradePartnerCntlNum(), coi.getClearinghouseCntlNum(), coi.getDistribCustAcctNum(),
					coi.getDistribTrxIdNum(), coi.getApplicationCntlNum(), coi.getPplusFutureUse(68),
					coi.getInsuredLastName(), coi.getPolicyStatus(), coi.getCoverageQualifier(), coi.getCvgType(),
					coi.getCvgEffDte(), coi.getCvgAppSignDte(), coi.getCvgPlanCode(), coi.getCvgPiece(),
					coi.getFiller(75), coi.getUserArea1(), coi.getUserArea2(), coi.getSpecialClassCode(),
					coi.getPremiumClassCode(), coi.getCommRteVarCdeA(), coi.getCommRteVarCdeB(),
					coi.getCommRteVarCdeC(), coi.getFiller(91), coi.getTotalPolicyCommissions(false),
					coi.getLastFinActivityDate(), coi.getFiller(27));
		}
	}

	private List<CostOfInsurance> buildCostOfInsuranceList(List<XatrxModel> xatrxModelList) {

		List<CostOfInsurance> coiList = new ArrayList<CostOfInsurance>();
		Double totalFrwdAdvTrxAmt=0.0;
		Double totalReversal=0.0;
		ExportReport report = new ExportReport();
		report.setTrxName(coiName);
		report.setTotalTrxs(xatrxModelList.size());
		for (XatrxModel xatrxModel : xatrxModelList) {
			CostOfInsurance coi = new CostOfInsurance();
			coi.setCompanyCode(xatrxModel.getCompanyCode());
			coi.setPolicyNumber(xatrxModel.getPolicyNumber());
			coi.setTrxCode(xatrxModel.getTrxCode());

			if (xatrxModel.getEffectiveDate() != null)
				coi.setEffectiveDate(DateHelper.toFormattedNumericString(xatrxModel.getEffectiveDate()));
			else
				coi.setEffectiveDate("");

			coi.setGroupProcessesInd(xatrxModel.getGroupProcessInd());
			coi.setOriginatorCode(xatrxModel.getOriginatorCode());

			if (xatrxModel.getProcessDate() != null)
				coi.setProcessDate(DateHelper.toFormattedNumericString(xatrxModel.getProcessDate()));
			else
				coi.setProcessDate("");
			
			if (xatrxModel.getOrigProcessDate() != null)
				coi.setOrigProcessDate(DateHelper.toFormattedNumericString(xatrxModel.getOrigProcessDate()));
			else
				coi.setOrigProcessDate(toFormattedNumericString(LocalDate.of(1, 1, 1)));

			coi.setSystemSourceCode(xatrxModel.getSystemSorceCode());
			coi.setReversalCode(xatrxModel.getReversalCode());

			if (xatrxModel.getTrxAmount() != null){
				if(xatrxModel.getReversalCode()!=null &&
						(xatrxModel.getReversalCode().trim().equalsIgnoreCase("R")||xatrxModel.getReversalCode().trim().equalsIgnoreCase("Y"))){
					totalReversal=+xatrxModel.getTrxAmount();
				}else{
					totalFrwdAdvTrxAmt=+xatrxModel.getTrxAmount();
				}
				
				coi.setTrxAmt(xatrxModel.getTrxAmount().toString());
				
				String coiTrxAmt=xatrxModel.getTrxAmount().toString();
				if(coiTrxAmt.startsWith("-"))
				{
					coiTrxAmt=toReadablePacked(xatrxModel.getTrxAmount(),2);
				}
				coi.setTrxAmt(coiTrxAmt);
			}else{
				coi.setTrxAmt("");
			}

			if (xatrxModel.getAdminSequenceNo() != null)
				coi.setAdminSeqNo(xatrxModel.getAdminSequenceNo().toString());
			else
				coi.setAdminSeqNo("");
			coi.setProductCode(xatrxModel.getProductCode1());
			coi.setFundNumber(xatrxModel.getFundNumber());
			coi.setInsuredLastName(xatrxModel.getInsuredLastName());
			coi.setPolicyStatus(xatrxModel.getPolicyStatus());
			coi.setCoverageQualifier(xatrxModel.getCoverageQualifier());

			if (xatrxModel.getUserArea1() == null)
				coi.setUserArea1("");
			else
				coi.setUserArea1(xatrxModel.getUserArea1());

			if (xatrxModel.getUserArea2() == null)
				coi.setUserArea2("");
			else
				coi.setUserArea2(xatrxModel.getUserArea2());

			coi.setSpecialClassCode(xatrxModel.getSpecialClassCode());
			coi.setPremiumClassCode(xatrxModel.getPremiumClassCode());
			coi.setCommRteVarCdeA(xatrxModel.getCommRteVarCodeA());
			coi.setCommRteVarCdeB(xatrxModel.getCommRteVarCodeB());
			coi.setCommRteVarCdeC(xatrxModel.getCommRteVarCodeC());

			coi.setConfirmationIdInd(xatrxModel.getConfirmationIdInd());
			coi.setConfirmationId(xatrxModel.getConfirmationIdName());
			coi.setCoverageSeqNo(xatrxModel.getCoverageSeqNo());

			coiList.add(coi);
		}
		if (totalReversal != null)
			report.setTotalReveralDollars("" + totalReversal);
		if (totalFrwdAdvTrxAmt != null)
			report.setTotalDollars("" + totalFrwdAdvTrxAmt);
		
		trxsReport.add(report);
		return coiList;
	}

	private void exportRetainedCommissionData() throws IOException {
		List<NatrxModel> natrxModelList = getPaymentDataFromDB();
		if (natrxModelList != null && natrxModelList.size() > 0) {
			if (exportMode != null && exportMode.equalsIgnoreCase("R"))
				addRetainedCommissionInOutputCsvFile(retainedCommissionFilenamePrefix + cycleIdentifierForExport,
						natrxModelList);
			else if (exportMode != null && exportMode.equalsIgnoreCase("O"))
				addRetainedCommissionInOutputDatFile(natrxModelList);
		}
	}

	private void addRetainedCommissionInOutputCsvFile(String fileName, List<NatrxModel> natrxModelList)
			throws IOException {

		buildRow("COMPANY_CODE", "POLICY_NUMBER", "TRX_CODE", "EFFECTIVE_DATE", "GROUP_PROCESS_IND",
				"ORIGINATOR_CODE", "PROCESS_DATE", "SYSTEM_SORCE_CODE", "REVERSAL_CODE", "TRX_AMOUNT",
				"COVERAGE_SEQ_NO", "PRODUCT_CODE1", "FUND_NUMBER", "RET_AGENT_ROLE", "RET_AGENT_ID", "RET_AGENT_PRO",
				"RET_AMOUNT", "RET_JOURNAL_IND", "CONFIRMATION_ID_IND", "CONFIRMATION_ID", "ORIG_PROCESS_DT_R");

		List<RetainedCommission> retainedCommissionList = buildRetainedCommissionList(natrxModelList);
		if (retainedCommissionList != null && retainedCommissionList.size() > 0) {
			for (RetainedCommission retainedCommission : retainedCommissionList) {
				buildRow(retainedCommission.getCompanyCode(), retainedCommission.getPolicyNumber(),
						retainedCommission.getTrxCode(), retainedCommission.getEffectiveDate(),
						retainedCommission.getGroupProcessesInd(), retainedCommission.getOriginatorCode(),
						retainedCommission.getProcessDate(), retainedCommission.getSystemSourceCode(),
						retainedCommission.getReversalCode(), retainedCommission.getTrxAmt(true),
						retainedCommission.getCoverageSeqNo(), retainedCommission.getProductCode(),
						retainedCommission.getFundNumber(), retainedCommission.getRetAgentRole(),
						retainedCommission.getRetAgentId(), retainedCommission.getRetAgentPro(),
						retainedCommission.getRetAmount(true), retainedCommission.getRetJournalInd(),
						retainedCommission.getConfirmationIdInd(), retainedCommission.getConfirmationId(), retainedCommission.getOrigProcessDate());
			}
			trxDataMap.put(fileName + ".csv", data);
		}
		data = null;
	}

	private void addRetainedCommissionInOutputDatFile(List<NatrxModel> natrxModelList) throws IOException {

		List<RetainedCommission> retainedCommissionList = buildRetainedCommissionList(natrxModelList);
		if (retainedCommissionList != null && retainedCommissionList.size() > 0) {
			for (RetainedCommission retainedCommission : retainedCommissionList) {
				buildRow(retainedCommission.getCompanyCode(), retainedCommission.getPolicyNumber(),
						retainedCommission.getAgentId(), retainedCommission.getAgentProfile(),
						retainedCommission.getTrxCode(), retainedCommission.getEffectiveDate(),
						retainedCommission.getOnlineDateTimeStamp(), retainedCommission.getGroupProcessesInd(),
						retainedCommission.getFiller(10), retainedCommission.getOperId(),
						retainedCommission.getTermId(), retainedCommission.getOriginatorCode(),
						retainedCommission.getOnlineDeletedRevisedInd(), retainedCommission.getSortClassCode(),
						retainedCommission.getSortSequence(), retainedCommission.getSortDate(),
						retainedCommission.getFileCode(), retainedCommission.getProcessDate(),
						retainedCommission.getSystemSourceCode(), retainedCommission.getReversalCode(),
						retainedCommission.getReversalDate(), retainedCommission.getReversalFileCode(),
						retainedCommission.getSourceOfTrxCode(), retainedCommission.getTrxAmt(false),
						retainedCommission.getAdminSeqNo(), retainedCommission.getCoverageSeqNo(),
						retainedCommission.getExplodeIndicator(), retainedCommission.getProductCode(),
						retainedCommission.getFiller(5), retainedCommission.getSystemDate(),
						retainedCommission.getHourAndMinute(), retainedCommission.getInterExternInd(),
						retainedCommission.getBatchCode(), retainedCommission.getSeqNo(),
						retainedCommission.getClientIdNo(), retainedCommission.getAdminPostNo(),
						retainedCommission.getOrigEffectiveDate(), retainedCommission.getRecordType(),
						retainedCommission.getActionInd(), retainedCommission.getHistoryProcessDate(),
						retainedCommission.getConfirmationIdInd(), retainedCommission.getConfirmationId(),
						retainedCommission.getFiller(12), retainedCommission.getOrigProcessDate(),
						retainedCommission.getPplusFutureUse(5), retainedCommission.getErrorArea(40),
						retainedCommission.getFundNumber(), retainedCommission.getFiller(38),
						retainedCommission.getTradePartnerIdNum(), retainedCommission.getClearinghouseName(),
						retainedCommission.getTradePartnerCntlNum(), retainedCommission.getClearinghouseCntlNum(),
						retainedCommission.getDistribCustAcctNum(), retainedCommission.getDistribTrxIdNum(),
						retainedCommission.getApplicationCntlNum(), retainedCommission.getPplusFutureUse(68),
						retainedCommission.getRetAgentRole(), retainedCommission.getRetAgentId(),
						retainedCommission.getRetAgentPro(), retainedCommission.getRetAmount(false),
						retainedCommission.getRetJournalInd());
			}
			
		}
	}

	private List<RetainedCommission> buildRetainedCommissionList(List<NatrxModel> natrxModelList) {
		List<RetainedCommission> retainedCommissionList = new ArrayList<RetainedCommission>();
		int rcTrxCount = 0;
		Double totalAdvTrxAmt = 0.0;
		ExportReport report = new ExportReport();
		report.setTrxName(retComName);
		
		for (NatrxModel natrxModel : natrxModelList) {
			List<NatrxAgtModel> natrxAgtModelList = getAgentListFromDB(natrxModel.getSeqNum());
			if (natrxAgtModelList != null && natrxAgtModelList.size() > 0) {
				rcTrxCount = rcTrxCount + natrxAgtModelList.size();
				for (NatrxAgtModel agent : natrxAgtModelList) {
					RetainedCommission retainedCommission = new RetainedCommission();
					retainedCommission.setCompanyCode(natrxModel.getCompanyCode());
					retainedCommission.setPolicyNumber(natrxModel.getPolicyNumber());
					/*
					 * retainedCommission.setTrxCode(natrxModel.getTrxCode());
					 */
					retainedCommission.setTrxCode("RC");
					if (natrxModel.getEffectiveDate() != null)
						retainedCommission
								.setEffectiveDate(DateHelper.toFormattedNumericString(natrxModel.getEffectiveDate()));
					else
						retainedCommission.setEffectiveDate("");
					retainedCommission.setGroupProcessesInd(natrxModel.getGroupProcessInd());
					retainedCommission.setOriginatorCode(natrxModel.getOriginatorCode());
					if (natrxModel.getProcessDate() != null)
						retainedCommission
								.setProcessDate(DateHelper.toFormattedNumericString(natrxModel.getProcessDate()));
					else
						retainedCommission.setProcessDate("");
					if (natrxModel.getOrigProcessDate() != null)
						retainedCommission
								.setOrigProcessDate(DateHelper.toFormattedNumericString(natrxModel.getOrigProcessDate()));
					else
						retainedCommission.setOrigProcessDate(toFormattedNumericString(LocalDate.of(1, 1, 1)));
					retainedCommission.setSystemSourceCode(natrxModel.getSystemSorceCode());
					retainedCommission.setReversalCode(natrxModel.getReversalCode());
					if (natrxModel.getTrxAmount() != null) {
						totalAdvTrxAmt = totalAdvTrxAmt + agent.getRetAmount();
						retainedCommission.setRetAmount(agent.getRetAmount().toString());
					} else {
						retainedCommission.setRetAmount("");
					}

					retainedCommission.setCoverageSeqNo(natrxModel.getCoverageSeqNo());
					retainedCommission.setProductCode(natrxModel.getProductCode());
					retainedCommission.setFundNumber(natrxModel.getFundNumber());
					retainedCommission.setRetAgentRole(agent.getRetAgentRole());
					retainedCommission.setRetAgentId(agent.getRetAgentID());
					retainedCommission.setRetAgentPro(agent.getRetAgentPro());

					if (agent.getRetAmount() != null)
						retainedCommission.setRetAmount(agent.getRetAmount().toString());
					else
						retainedCommission.setRetAmount("");

					retainedCommission.setRetJournalInd(agent.getRetJournalInd());
					retainedCommission.setConfirmationIdInd(natrxModel.getConfirmationIdInd());
					retainedCommission.setConfirmationId(natrxModel.getConfirmationId());
					retainedCommissionList.add(retainedCommission);
				}
			}
		}
		if (rcTrxCount > 0) {
			report.setTotalTrxs(rcTrxCount);
			report.setTotalDollars("" + totalAdvTrxAmt);
			report.setTotalReveralDollars("0.0");
			trxsReport.add(report);
		} else {
			report.setTotalTrxs(0);
			report.setTotalDollars("0.0");
			report.setTotalReveralDollars("0.0");
			trxsReport.add(report);
		}
		
		return retainedCommissionList;
	}

	public List<NatrxAgtModel> getAgentListFromDB(Long seqNum) {
		NatrxAgtModel natrxAgtModel = (NatrxAgtModel) getBean("natrxAgtModel");
		natrxAgtModel.setSeqNum(seqNum);
		List<NatrxAgtModel> natrxAgtModelList = null;
		try {
			natrxAgtModelList = getPaymentService().getRetCommissionData(getUserContext(), natrxAgtModel);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}

		return natrxAgtModelList;
	}

	private void exportPolicyDeleteData() throws IOException {
		List<BetrxModel> betrxModelList = getPolicyDeleteDataFromDB();
		if (betrxModelList != null && betrxModelList.size() > 0) {
			if (exportMode != null && exportMode.equalsIgnoreCase("R")) {
				/* Policy Delete file creation from BETRX */
				addPolicyDeleteInOutputCsvFile(policyDeleteFilenamePrefix + cycleIdentifierForExport, betrxModelList);
				/* Policy Key Change file creation from BETRX */
				addPolicyKeyChangeInOutputCsvFile(policyKeyChangeFilenamePrefix + cycleIdentifierForExport,
						betrxModelList);
			} else if (exportMode != null && exportMode.equalsIgnoreCase("O")) {
				addPolicyDeleteInOutputDatFile(betrxModelList);
				addPolicyKeyChangeInOutputDatFile(betrxModelList);
			}
		}
	}

	private List<BetrxModel> getPolicyDeleteDataFromDB() {
		BetrxModel betrxModel = (BetrxModel) getBean("betrxModel");
		betrxModel.setCycleNumber(cycleIdentifierForExport);
		betrxModel.setSearchInd("A");
		try {
			return getPolicyDeleteService().getPolicyDeleteData(getUserContext(), betrxModel);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		}
		return null;
	}

	private void addPolicyKeyChangeInOutputCsvFile(String fileName, List<BetrxModel> betrxModelList)
			throws IOException {
		buildRow("COMPANY_CODE", "POLICY_NUMBER", "TRX_CODE", "EFFECTIVE_DATE", "GROUP_PROCESS_IND",
				"ORIGINATOR_CODE", "PROCESS_DATE", "SYSTEM_SORCE_CODE", "REVERSAL_CODE", "TRX_AMOUNT",
				"ADMIN_SEQUENCE_NO", "COVERAGE_SEQ_NO", "PRODUCT_CODE1", "FUND_NUMBER", "OLD_POLICY_NUMBER",
				"NEW_POLICY_NUMBER", "CONFIRMATION_ID_IND", "CONFIRMATION_ID","ORIG_PROCESS_DT_R");

		List<PolicyDeleteAndKeyChange> policyDeleteAndKeyChangeList = buildPolicyDeleteAndKeyChangeList(betrxModelList,
				false);
		for (PolicyDeleteAndKeyChange polDelKeyChg : policyDeleteAndKeyChangeList) {
			buildRow(polDelKeyChg.getCompanyCode(), polDelKeyChg.getPolicyNumber(),
					polDelKeyChg.getTrxCode(), polDelKeyChg.getEffectiveDate(), polDelKeyChg.getGroupProcessesInd(),
					polDelKeyChg.getOriginatorCode(), polDelKeyChg.getProcessDate(), polDelKeyChg.getSystemSourceCode(),
					polDelKeyChg.getReversalCode(), polDelKeyChg.getTrxAmt(true), polDelKeyChg.getAdminSeqNo(),
					polDelKeyChg.getCoverageSeqNo(), polDelKeyChg.getProductCode(), polDelKeyChg.getFundNumber(),
					polDelKeyChg.getOldPolicyNumber(), polDelKeyChg.getNewPolicyNumber(),
					polDelKeyChg.getConfirmationIdInd(), polDelKeyChg.getConfirmationId(), polDelKeyChg.getOrigProcessDate());
		}
		trxDataMap.put(fileName + ".csv", data);
		data = null;
	}

	private void addPolicyKeyChangeInOutputDatFile(List<BetrxModel> betrxModelList)
			throws IOException {

		List<PolicyDeleteAndKeyChange> policyDeleteAndKeyChangeList = buildPolicyDeleteAndKeyChangeList(betrxModelList,
				false);

		if (policyDeleteAndKeyChangeList != null && policyDeleteAndKeyChangeList.size() > 0) {
			for (PolicyDeleteAndKeyChange polDelKeyChg : policyDeleteAndKeyChangeList) {
				buildRow(polDelKeyChg.getCompanyCode(), polDelKeyChg.getPolicyNumber(),
						polDelKeyChg.getAgentId(), polDelKeyChg.getAgentProfile(), polDelKeyChg.getTrxCode(),
						polDelKeyChg.getEffectiveDate(), polDelKeyChg.getOnlineDateTimeStamp(),
						polDelKeyChg.getGroupProcessesInd(), polDelKeyChg.getFiller(10), polDelKeyChg.getOperId(),
						polDelKeyChg.getTermId(), polDelKeyChg.getOriginatorCode(),
						polDelKeyChg.getOnlineDeletedRevisedInd(), polDelKeyChg.getSortClassCode(),
						polDelKeyChg.getSortSequence(), polDelKeyChg.getSortDate(), polDelKeyChg.getFileCode(),
						polDelKeyChg.getProcessDate(), polDelKeyChg.getSystemSourceCode(),
						polDelKeyChg.getReversalCode(), polDelKeyChg.getReversalDate(),
						polDelKeyChg.getReversalFileCode(), polDelKeyChg.getSourceOfTrxCode(),
						polDelKeyChg.getTrxAmt(false), polDelKeyChg.getAdminSeqNo(), polDelKeyChg.getCoverageSeqNo(),
						polDelKeyChg.getExplodeIndicator(), polDelKeyChg.getProductCode(), polDelKeyChg.getFiller(5),
						polDelKeyChg.getSystemDate(), polDelKeyChg.getHourAndMinute(), polDelKeyChg.getInterExternInd(),
						polDelKeyChg.getBatchCode(), polDelKeyChg.getSeqNo(), polDelKeyChg.getClientIdNo(),
						polDelKeyChg.getAdminPostNo(), polDelKeyChg.getOrigEffectiveDate(),
						polDelKeyChg.getRecordType(), polDelKeyChg.getActionInd(), polDelKeyChg.getHistoryProcessDate(),
						polDelKeyChg.getConfirmationIdInd(), polDelKeyChg.getConfirmationId(),
						polDelKeyChg.getFiller(12), polDelKeyChg.getOrigProcessDate(),
						polDelKeyChg.getPplusFutureUse(5), polDelKeyChg.getErrorArea(40), polDelKeyChg.getFundNumber(),
						polDelKeyChg.getFiller(38), polDelKeyChg.getTradePartnerIdNum(),
						polDelKeyChg.getClearinghouseName(), polDelKeyChg.getTradePartnerCntlNum(),
						polDelKeyChg.getClearinghouseCntlNum(), polDelKeyChg.getDistribCustAcctNum(),
						polDelKeyChg.getDistribTrxIdNum(), polDelKeyChg.getApplicationCntlNum(),
						polDelKeyChg.getPplusFutureUse(68), polDelKeyChg.getOldPolicyNumber(),
						polDelKeyChg.getNewPolicyNumber(), polDelKeyChg.getFiller(37));
			}
			
		}
	}

	private void addPolicyDeleteInOutputCsvFile(String fileName, List<BetrxModel> betrxModelList) throws IOException {
		buildRow("COMPANY_CODE", "POLICY_NUMBER", "TRX_CODE", "EFFECTIVE_DATE", "GROUP_PROCESS_IND",
				"ORIGINATOR_CODE", "PROCESS_DATE", "SYSTEM_SORCE_CODE", "REVERSAL_CODE", "TRX_AMOUNT",
				"ADMIN_SEQUENCE_NO", "COVERAGE_SEQ_NO", "PRODUCT_CODE1", "FUND_NUMBER", "CONFIRMATION_ID_IND",
				"CONFIRMATION_ID", "ORIG_PROCESS_DT_R");

		List<PolicyDeleteAndKeyChange> policyDeleteAndKeyChangeList = buildPolicyDeleteAndKeyChangeList(betrxModelList,
				true);
		for (PolicyDeleteAndKeyChange polDelKeyChg : policyDeleteAndKeyChangeList) {
			buildRow(polDelKeyChg.getCompanyCode(), polDelKeyChg.getPolicyNumber(),
					polDelKeyChg.getTrxCode(), polDelKeyChg.getEffectiveDate(), polDelKeyChg.getGroupProcessesInd(),
					polDelKeyChg.getOriginatorCode(), polDelKeyChg.getProcessDate(), polDelKeyChg.getSystemSourceCode(),
					polDelKeyChg.getReversalCode(), polDelKeyChg.getTrxAmt(true), polDelKeyChg.getAdminSeqNo(),
					polDelKeyChg.getCoverageSeqNo(), polDelKeyChg.getProductCode(), polDelKeyChg.getFundNumber(),
					polDelKeyChg.getConfirmationIdInd(), polDelKeyChg.getConfirmationId(), polDelKeyChg.getOrigProcessDate());
		}
		trxDataMap.put(fileName + ".csv", data);
		data = null;
	}

	private void addPolicyDeleteInOutputDatFile(List<BetrxModel> betrxModelList)
			throws IOException {

		List<PolicyDeleteAndKeyChange> policyDeleteAndKeyChangeList = buildPolicyDeleteAndKeyChangeList(betrxModelList,
				true);

		if (policyDeleteAndKeyChangeList != null && policyDeleteAndKeyChangeList.size() > 0) {
			for (PolicyDeleteAndKeyChange polDelKeyChg : policyDeleteAndKeyChangeList) {
				buildRow(polDelKeyChg.getCompanyCode(), polDelKeyChg.getPolicyNumber(),
						polDelKeyChg.getAgentId(), polDelKeyChg.getAgentProfile(), polDelKeyChg.getTrxCode(),
						polDelKeyChg.getEffectiveDate(), polDelKeyChg.getOnlineDateTimeStamp(),
						polDelKeyChg.getGroupProcessesInd(), polDelKeyChg.getFiller(10), polDelKeyChg.getOperId(),
						polDelKeyChg.getTermId(), polDelKeyChg.getOriginatorCode(),
						polDelKeyChg.getOnlineDeletedRevisedInd(), polDelKeyChg.getSortClassCode(),
						polDelKeyChg.getSortSequence(), polDelKeyChg.getSortDate(), polDelKeyChg.getFileCode(),
						polDelKeyChg.getProcessDate(), polDelKeyChg.getSystemSourceCode(),
						polDelKeyChg.getReversalCode(), polDelKeyChg.getReversalDate(),
						polDelKeyChg.getReversalFileCode(), polDelKeyChg.getSourceOfTrxCode(),
						polDelKeyChg.getTrxAmt(false), polDelKeyChg.getAdminSeqNo(), polDelKeyChg.getCoverageSeqNo(),
						polDelKeyChg.getExplodeIndicator(), polDelKeyChg.getProductCode(), polDelKeyChg.getFiller(5),
						polDelKeyChg.getSystemDate(), polDelKeyChg.getHourAndMinute(), polDelKeyChg.getInterExternInd(),
						polDelKeyChg.getBatchCode(), polDelKeyChg.getSeqNo(), polDelKeyChg.getClientIdNo(),
						polDelKeyChg.getAdminPostNo(), polDelKeyChg.getOrigEffectiveDate(),
						polDelKeyChg.getRecordType(), polDelKeyChg.getActionInd(), polDelKeyChg.getHistoryProcessDate(),
						polDelKeyChg.getConfirmationIdInd(), polDelKeyChg.getConfirmationId(), polDelKeyChg.getFiller(12), polDelKeyChg.getOrigProcessDate(),
						polDelKeyChg.getPplusFutureUse(5), polDelKeyChg.getErrorArea(40), polDelKeyChg.getFundNumber(),
						polDelKeyChg.getFiller(38), polDelKeyChg.getTradePartnerIdNum(),
						polDelKeyChg.getClearinghouseName(), polDelKeyChg.getTradePartnerCntlNum(),
						polDelKeyChg.getClearinghouseCntlNum(), polDelKeyChg.getDistribCustAcctNum(),
						polDelKeyChg.getDistribTrxIdNum(), polDelKeyChg.getApplicationCntlNum(),
						polDelKeyChg.getPplusFutureUse(68), polDelKeyChg.getOldPolicyNumber(),
						polDelKeyChg.getNewPolicyNumber(), polDelKeyChg.getFiller(37));
			}
		}
	}

	private List<PolicyDeleteAndKeyChange> buildPolicyDeleteAndKeyChangeList(List<BetrxModel> betrxModelList,
			boolean isTrxDelete) {
		List<PolicyDeleteAndKeyChange> policyDelAndKeyChgList = new ArrayList<PolicyDeleteAndKeyChange>();
		for (BetrxModel betrxModel : betrxModelList) {
			if (isTrxDelete) {
				if (betrxModel.getTrxCode().trim().equals("BE") || betrxModel.getTrxCode().trim().equals("NBE"))
					populatePolicyDeleteAndKeyChangeList(policyDelAndKeyChgList, betrxModel);
			} else {
				if (betrxModel.getTrxCode().trim().equals("EE"))
					populatePolicyDeleteAndKeyChangeList(policyDelAndKeyChgList, betrxModel);
			}
		}
		
		ExportReport report =  new ExportReport();
		if (isTrxDelete)
			report.setTrxName(polDelName);
		else
			report.setTrxName(polKeyChg);
		report.setTotalTrxs(policyDelAndKeyChgList.size());
		report.setTotalDollars("0.0");
		report.setTotalReveralDollars("0.0");
		trxsReport.add(report);
		return policyDelAndKeyChgList;
	}

	private void populatePolicyDeleteAndKeyChangeList(List<PolicyDeleteAndKeyChange> policyDelAndKeyChgList,
			BetrxModel betrxModel) {
		PolicyDeleteAndKeyChange policyDeleteAndKeyChange = new PolicyDeleteAndKeyChange();
		policyDeleteAndKeyChange.setCompanyCode(betrxModel.getCompanyCode());
		policyDeleteAndKeyChange.setPolicyNumber(betrxModel.getPolicyNumber());
		policyDeleteAndKeyChange.setTrxCode(betrxModel.getTrxCode());
		if (betrxModel.getEffectiveDate() != null)
			policyDeleteAndKeyChange
					.setEffectiveDate(DateHelper.toFormattedNumericString(betrxModel.getEffectiveDate()));
		else
			policyDeleteAndKeyChange.setEffectiveDate("");
		policyDeleteAndKeyChange.setGroupProcessesInd(betrxModel.getGroupProcessInd());
		policyDeleteAndKeyChange.setOriginatorCode(betrxModel.getOriginatorCode());
		if (betrxModel.getProcessDate() != null)
			policyDeleteAndKeyChange.setProcessDate(DateHelper.toFormattedNumericString(betrxModel.getProcessDate()));
		else
			policyDeleteAndKeyChange.setProcessDate("");
		
		if (betrxModel.getOrigProcessDate() != null)
			policyDeleteAndKeyChange.setOrigProcessDate(DateHelper.toFormattedNumericString(betrxModel.getOrigProcessDate()));
		else
			policyDeleteAndKeyChange.setOrigProcessDate(toFormattedNumericString(LocalDate.of(1, 1, 1)));
		policyDeleteAndKeyChange.setSystemSourceCode(betrxModel.getSystemSourceCode());
		policyDeleteAndKeyChange.setReversalCode(betrxModel.getReversalCode());
		if (betrxModel.getTrxAmount() != null)
			policyDeleteAndKeyChange.setTrxAmt(betrxModel.getTrxAmount().toString());
		else
			policyDeleteAndKeyChange.setTrxAmt("");
		if (betrxModel.getAdminSeqNo() != null)
			policyDeleteAndKeyChange.setAdminSeqNo(betrxModel.getAdminSeqNo().toString());
		else
			policyDeleteAndKeyChange.setAdminSeqNo("");
		policyDeleteAndKeyChange.setCoverageSeqNo(betrxModel.getCoverageSeqNo());
		policyDeleteAndKeyChange.setProductCode(betrxModel.getProductCode1());
		policyDeleteAndKeyChange.setFundNumber(betrxModel.getFundNo());
		policyDeleteAndKeyChange.setOldPolicyNumber(betrxModel.getOldPolicyNumber());
		policyDeleteAndKeyChange.setNewPolicyNumber(betrxModel.getNewPolicyNumber());
		policyDeleteAndKeyChange.setConfirmationIdInd(betrxModel.getConfirmationIdInd());
		policyDeleteAndKeyChange.setConfirmationId(betrxModel.getConfirmationId());

		policyDelAndKeyChgList.add(policyDeleteAndKeyChange);
	}

	private void exportAdvanceData() throws IOException {
		List<AatrxModel> aatrxModelList = getAdvanceDataFromDB();
		if (aatrxModelList != null && aatrxModelList.size() > 0) {
			if (exportMode != null && exportMode.equalsIgnoreCase("R"))
				addAdvanceInOutputCsvFile(advanceFilenamePrefix + cycleIdentifierForExport,
						aatrxModelList);
			else if (exportMode != null && exportMode.equalsIgnoreCase("O"))
				addAdvanceInOutputDatFile(aatrxModelList);
		}
	}

	private List<AatrxModel> getAdvanceDataFromDB() {
		AatrxModel aatrxModel = (AatrxModel) getBean("aatrxModel");
		aatrxModel.setCyclNumber(cycleIdentifierForExport);
		aatrxModel.setSearchInd("A");
		try {
			return getAdvanceService().getAdvanceData(getUserContext(), aatrxModel);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		}
		return null;
	}

	private void addAdvanceInOutputCsvFile(String fileName, List<AatrxModel> aatrxModelList) throws IOException {
		buildRow("COMPANY_CODE", "POLICY_NUMBER", "TRX_CODE", "EFFECTIVE_DATE", "GROUP_PROCESS_IND",
				"ORIGINATOR_CODE", "PROCESS_DATE", "SYSTEM_SORCE_CODE", "REVERSAL_CODE", "TRX_AMOUNT",
				"ADMIN_SEQUENCE_NO", "COVERAGE_SEQ_NO", "PRODUCT_CODE1", "GENERATING_TRX_CDE", "BILL_OPTION_CODE",
				"PREM_BASIS_FOR_ADV", "COVERAGE_QUALIFIER", "TARGET_BASIS_ADV", "MIP_BASIS_FOR_ADV", "ADVANCE_BASIS",
				"FUND_NUMBER", "CONFIRMATION_ID_IND", "CONFIRMATION_ID", "ORIG_PROCESS_DT_R");

		List<Advance> advanceList = buildAdvanceList(aatrxModelList);
		for (Advance advance : advanceList) {
			buildRow(advance.getCompanyCode(), advance.getPolicyNumber(), advance.getTrxCode(),
					advance.getEffectiveDate(), advance.getGroupProcessesInd(), advance.getOriginatorCode(),
					advance.getProcessDate(), advance.getSystemSourceCode(), advance.getReversalCode(),
					advance.getTrxAmt(true), advance.getAdminSeqNo(), advance.getCoverageSeqNo(),
					advance.getProductCode(), advance.getGeneratingTrxCode(), advance.getBillOptionCode(),
					advance.getPremBasisForAdvance(true), advance.getCoverageQualifier(),
					advance.getTargetBasisForAdvance(true), advance.getMipBasisForAdvance(true),
					advance.getAdvanceBasis(true), advance.getFundNumber(), advance.getConfirmationIdInd(),
					advance.getConfirmationId(), advance.getOrigProcessDate());
		}
		trxDataMap.put(fileName + ".csv", data);
		data = null;
	}

	private void addAdvanceInOutputDatFile(List<AatrxModel> aatrxModelList)
			throws IOException {

		List<Advance> advanceList = buildAdvanceList(aatrxModelList);
		for (Advance advance : advanceList) {
			buildRow(advance.getCompanyCode(), advance.getPolicyNumber(), advance.getAgentId(),
					advance.getAgentProfile(), advance.getTrxCode(), advance.getEffectiveDate(),
					advance.getOnlineDateTimeStamp(), advance.getGroupProcessesInd(), advance.getFiller(10),
					advance.getOperId(), advance.getTermId(), advance.getOriginatorCode(),
					advance.getOnlineDeletedRevisedInd(), advance.getSortClassCode(), advance.getSortSequence(),
					advance.getSortDate(), advance.getFileCode(), advance.getProcessDate(),
					advance.getSystemSourceCode(), advance.getReversalCode(), advance.getReversalDate(),
					advance.getReversalFileCode(), advance.getSourceOfTrxCode(), advance.getTrxAmt(false),
					advance.getAdminSeqNo(), advance.getCoverageSeqNo(), advance.getExplodeIndicator(),
					advance.getProductCode(), advance.getFiller(5), advance.getSystemDate(), advance.getHourAndMinute(),
					advance.getInterExternInd(), advance.getBatchCode(), advance.getSeqNo(), advance.getClientIdNo(),
					advance.getAdminPostNo(), advance.getOrigEffectiveDate(), advance.getRecordType(),
					advance.getActionInd(), advance.getHistoryProcessDate(), advance.getConfirmationIdInd(),
					advance.getConfirmationId(), advance.getFiller(12), advance.getOrigProcessDate(), advance.getPplusFutureUse(5), advance.getErrorArea(40),
					advance.getFundNumber(), advance.getFiller(38), advance.getTradePartnerIdNum(),
					advance.getClearinghouseName(), advance.getTradePartnerCntlNum(), advance.getClearinghouseCntlNum(),
					advance.getDistribCustAcctNum(), advance.getDistribTrxIdNum(), advance.getApplicationCntlNum(),
					advance.getPplusFutureUse(68), advance.getGeneratingTrxCode(), advance.getBillOptionCode(),
					advance.getPremBasisForAdvance(false), advance.getTotalPolicyAdvances(false),
					advance.getTotalPolicyRecoupments(false), advance.getCoverageQualifier(),
					advance.getTargetBasisForAdvance(false), advance.getMipBasisForAdvance(false),
					advance.getAdvanceBasis(false), advance.getCvgType(), advance.getCvgEffDte(),
					advance.getCvgAppSignDte(), advance.getCvgPlanCode(), advance.getCvgPiece(), advance.getFiller(11));
		}
	}

	private List<Advance> buildAdvanceList(List<AatrxModel> aatrxModelList) {
		List<Advance> advanceList = new ArrayList<Advance>();
		Double totalFrwdAdvTrxAmt = 0.0;
		Double totalReversal = 0.0;
		ExportReport report = new ExportReport();
		report.setTrxName(advName);
		report.setTotalTrxs(aatrxModelList.size());
		
		for (AatrxModel aatrxModel : aatrxModelList) {
			Advance advance = new Advance();
			advance.setCompanyCode(aatrxModel.getCompanyCode());
			advance.setPolicyNumber(aatrxModel.getPolicyNumber());
			advance.setTrxCode(aatrxModel.getTrxCode());
			if (aatrxModel.getEffectiveDate() != null)
				advance.setEffectiveDate(DateHelper.toFormattedNumericString(aatrxModel.getEffectiveDate()));
			else
				advance.setEffectiveDate("");
			advance.setGroupProcessesInd(aatrxModel.getGroupProcessInd());
			advance.setOriginatorCode(aatrxModel.getOriginatorCode());
			if (aatrxModel.getProcessDate() != null)
				advance.setProcessDate(DateHelper.toFormattedNumericString(aatrxModel.getProcessDate()));
			else
				advance.setProcessDate("");
			if (aatrxModel.getOrigProcessDate() != null)
				advance.setOrigProcessDate(DateHelper.toFormattedNumericString(aatrxModel.getOrigProcessDate()));
			else
				advance.setOrigProcessDate(toFormattedNumericString(LocalDate.of(1, 1, 1)));
			
			advance.setSystemSourceCode(aatrxModel.getSystemSorceCode());
			advance.setReversalCode(aatrxModel.getReversalCode());
			if (aatrxModel.getReversalCode() != null && (aatrxModel.getReversalCode().trim().equalsIgnoreCase("R")
					|| aatrxModel.getReversalCode().trim().equalsIgnoreCase("Y"))) {
				totalReversal = totalReversal + aatrxModel.getPremBasicForAdvance();
			} else {
				totalFrwdAdvTrxAmt = totalFrwdAdvTrxAmt + aatrxModel.getPremBasicForAdvance();
			}
			if (aatrxModel.getTrxAmount() != null) {
				advance.setTrxAmt(aatrxModel.getTrxAmount().toString());
			
			String adAmt=aatrxModel.getTrxAmount().toString();
			if(adAmt.startsWith("-"))
			{
				adAmt=toReadablePacked(aatrxModel.getTrxAmount(),2);
			}
			advance.setTrxAmt(adAmt);
			}
			else
				advance.setTrxAmt("");
			if (aatrxModel.getAdminSequenceNumber() != null)
				advance.setAdminSeqNo(aatrxModel.getAdminSequenceNumber().toString());
			else
				advance.setAdminSeqNo("");
			advance.setCoverageSeqNo(aatrxModel.getCoverageSeqNumber());
			advance.setProductCode(aatrxModel.getProductCode1());

			advance.setGeneratingTrxCode(aatrxModel.getGeneratingTrxCode());
			advance.setBillOptionCode(aatrxModel.getBillOptionCode());
			
			if(aatrxModel.getPremBasicForAdvance() != null) 
			{
				advance.setPremBasisForAdvance(aatrxModel.getPremBasicForAdvance().toString());
				String pbAmt=aatrxModel.getPremBasicForAdvance().toString();
				if(pbAmt.startsWith("-"))
				{
					pbAmt=toReadablePacked(aatrxModel.getPremBasicForAdvance(),2);
				}
				advance.setPremBasisForAdvance(pbAmt);
			}else
				advance.setPremBasisForAdvance("");
			
			advance.setCoverageQualifier(aatrxModel.getCoverageQualifier());
			
			if(aatrxModel.getTargetBasicForAdvance() != null)
			{
				advance.setTargetBasisForAdvance(aatrxModel.getTargetBasicForAdvance().toString());
				String tbAmt=(aatrxModel.getTargetBasicForAdvance().toString());
				if(tbAmt.startsWith("-"))
				{
					tbAmt=toReadablePacked((aatrxModel.getTargetBasicForAdvance()),2);
				}
				advance.setTargetBasisForAdvance(tbAmt);
			}else
				advance.setTargetBasisForAdvance("");
			
			if(aatrxModel.getMipBasicForAdvance() != null)
			{
				advance.setMipBasisForAdvance(aatrxModel.getMipBasicForAdvance().toString());
				String minpAmt=(aatrxModel.getMipBasicForAdvance().toString());
				if(minpAmt.startsWith("-"))
				{
					minpAmt=toReadablePacked((aatrxModel.getMipBasicForAdvance()),2);
				}
				advance.setMipBasisForAdvance(minpAmt);
			}else
				advance.setMipBasisForAdvance("");
			
			if(aatrxModel.getAdvanceBasic() != null)
			{
				advance.setAdvanceBasis(aatrxModel.getAdvanceBasic().toString());
				String abAmt=(aatrxModel.getAdvanceBasic().toString());
				if(abAmt.startsWith("-"))
				{
					abAmt=toReadablePacked((aatrxModel.getAdvanceBasic()),2);
				}
				advance.setAdvanceBasis(abAmt);
			}
			else
				advance.setAdvanceBasis("");
			

			advance.setFundNumber(aatrxModel.getFundNumber());
			advance.setConfirmationIdInd(aatrxModel.getConfirmationIdInd());
			advance.setConfirmationId(aatrxModel.getConfirmationId());

			advanceList.add(advance);
		}
		if (totalFrwdAdvTrxAmt != null)
			report.setTotalDollars("" + totalFrwdAdvTrxAmt);
		if (totalReversal != null)
			report.setTotalReveralDollars("" + totalReversal);
		
		trxsReport.add(report);
		return advanceList;
	}

	public List<GstrxAgtModel> getGstrxBySeqId(Long seqNo) {
		GstrxAgtModel gstrxAgtModel = (GstrxAgtModel) getBean("gstrxAgtModel");
		List<GstrxAgtModel> gstrxAgtModelList = null;
		gstrxAgtModel.setSeqNum(seqNo);
		try {
			gstrxAgtModelList = getCoverageAddService().getCoverageAddAgentData(getUserContext(), gstrxAgtModel);
			int len = gstrxAgtModelList.size();
			int newAdd = 10 - len;

			for (int i = 0; i < newAdd; i++) {
				GstrxAgtModel gstrxAgtModels = (GstrxAgtModel) getBean("gstrxAgtModel");
				gstrxAgtModels.setL1AgtId("");
				gstrxAgtModels.setL1AgtPro("");
				gstrxAgtModels.setCommPct1st(0.0);
				gstrxAgtModels.setCommPctRnl(0.0);
				gstrxAgtModels.setProdPctRnl(0.0);
				gstrxAgtModels.setProdPct1st(0.0);
				gstrxAgtModels.setSeqNum(seqNo);
				gstrxAgtModelList.add(gstrxAgtModels);
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		return gstrxAgtModelList;
	}

	public List<EatrxAgtModel> getEartxAgtBySeqId(Long seqNo) {
		EatrxAgtModel eatrxAgtModel = (EatrxAgtModel) getBean("eatrxAgtModel");

		List<EatrxAgtModel> eatrxAgtModelList = null;
		eatrxAgtModel.setSeqNo(seqNo);
		try {
			eatrxAgtModelList = getPolicyAddService().getPolicyAddAgentData(getUserContext(), eatrxAgtModel);
			int len = eatrxAgtModelList.size();
			int newAdd = 10 - len;

			for (int i = 0; i < newAdd; i++) {
				EatrxAgtModel eatrxAgtMod = (EatrxAgtModel) getBean("eatrxAgtModel");
				eatrxAgtMod.setL1AgtId("");
				eatrxAgtMod.setL1AgtPro("");
				eatrxAgtMod.setCommPct1st(0.0);
				eatrxAgtMod.setCommPctRnl(0.0);
				eatrxAgtMod.setProdPctRnl(0.0);
				eatrxAgtMod.setProdPct1st(0.0);
				eatrxAgtMod.setSeqNo(seqNo);
				eatrxAgtModelList.add(eatrxAgtMod);
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		return eatrxAgtModelList;
	}

	/**
	 * Gets the Policy Add business service.
	 * 
	 * @return The service.
	 */
	private PolicyAddService getPolicyAddService() {
		return (PolicyAddService) getService("policyAddService");
	}

	/**
	 * Gets the Policy Delete business service.
	 * 
	 * @return The service.
	 */
	private TerminationService getTerminationService() {
		return (TerminationService) getService("terminationService");
	}

	/**
	 * Gets the ABCTrx business service.
	 * 
	 * @return The service.
	 */
	private AssetBasedCommissionService getAbcService() {
		return (AssetBasedCommissionService) getService("assetBasedCommissionService");
	}

	/**
	 * Gets the Cost Of InsuranceService business service.
	 * 
	 * @return The service.
	 */
	private CostOfInsuranceService getCostOfInsuranceService() {
		return (CostOfInsuranceService) getService("costOfInsuranceService");
	}

	/**
	 * Gets the Policy Add business service.
	 * 
	 * @return The service.
	 */
	private CoverageAddService getCoverageAddService() {
		return (CoverageAddService) getService("coverageAddService");
	}

	/**
	 * Gets the Payment Add business service.
	 * 
	 * @return The service.
	 */
	private PaymentService getPaymentService() {
		return (PaymentService) getService("paymentService");
	}

	/**
	 * Gets the Policy Delete business service.
	 * 
	 * @return The service.
	 */
	public PolicyDeleteService getPolicyDeleteService() {
		return (PolicyDeleteService) getService("policyDeleteService");
	}

	/**
	 * Gets the Advance business service.
	 * 
	 * @return The service.
	 */
	public AdvanceService getAdvanceService() {
		return (AdvanceService) getService("advanceService");
	}
	
	private void buildRow(String... row) {
		String columnDelim = "";
		if (exportMode != null && exportMode.equalsIgnoreCase("R"))
			columnDelim = ",";
		else if (exportMode != null && exportMode.equalsIgnoreCase("O"))
			columnDelim = "";
			
		if (data == null) {
			data = new StringBuffer();
		} else {
			data.append("\r\n");
			data.append(rowDelim);
		}
		boolean isFirstColumnValue = true;
		for (String cellValue : row) {
			if (columnDelim != null && columnDelim.trim().length() > 0) {
				if (isFirstColumnValue)
					isFirstColumnValue = false;
				else
					data.append(columnDelim);
			}
			data.append(cellValue);
		}
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button. Reset the page to its
	 * initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("HomeBackingBean");
		return "HOME";
	}
	
	
	/**
	 * @param date
	 * @return
	 */
	public static String toFormattedNumericString(LocalDate date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        return formatter.format(date);
    }

	public static String toReadablePacked(double value, int decimalPlaces) {
		boolean negative=value<0;
		long scaled=Math.round(Math.abs(value)* Math.pow(10, decimalPlaces));
		
		String s=String.format("%011d", scaled);
		if(negative) {
			char last=s.charAt(s.length() -1);
			char mapped=(char) ('p' + (last-'0'));
			s=s.substring(0, s.length()-1)+mapped;
			}
		return s;
			
	}
}
