package com.csc.fsg.life.webapp.aa.home;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
import com.csc.fsg.life.webapp.export.Payment;
import com.csc.fsg.life.webapp.export.PolicyAdd;
import com.csc.fsg.life.webapp.export.PolicyDeleteAndKeyChange;
import com.csc.fsg.life.webapp.export.PolicyTermination;
import com.csc.fsg.life.webapp.export.RetainedCommission;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.OutputFileBuilder;
import com.csc.fsg.life.webapp.util.StringUtility;

/* Modification: ENH0789, PPLUSDEV-13571*/

public class VolumeReplicationProcessCustomBackingBean extends VolumeReplicationProcessBackingBean {

	private FacesErrorUtil errorUtil = null;
	// private Map<String, Long> trxRecordCountMap = new HashMap<String,
	// Long>();
	private StringBuffer data;
	private static final String rowDelim = "@";

	/**
	 * Default constructor.
	 */
	public VolumeReplicationProcessCustomBackingBean() {
		 errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.aa.home.VolumeReplicationProcessCustom");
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

	public String processExport() {
		AaSessionData session = (AaSessionData) getSessionData();
		session.clearSession();
		initializeRecordCounts();
		data = null;
		export = "";
		if (!validate()) {
			try {
				exportPolicyAddData();
				exportCoverageAddData();
				exportPaymentData();
				exportPolicyTerminationData();
				exportAssetBasedCommissionData();
				exportCostOfInsuranceData();
				exportRetainedCommissionData();
				exportPolicyDeleteData();
				exportAdvanceData();
				export = "Y";
			} catch (IOException ioe) {
				ioe.printStackTrace();
				FacesUtils.addErrorMessage(ioe.getMessage());
			}
		}
		return "VOLREP";
	}
	
	public String processSubmit() {
		try {
			OutputStream os = getOutputStreamToExportFile("text/plain", "Volume Replication.DAT");
			OutputFileBuilder outputFileBuilder = new OutputFileBuilder(os, false, null);
			outputFileBuilder.setData(data);
			outputFileBuilder.writeInOutputStream(null);
			// Close the stream, after adding all the transactions data in
			// the output stream.
			outputFileBuilder.closeStream();
			FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException ioe) {
			ioe.printStackTrace();
			FacesUtils.addErrorMessage(ioe.getMessage());
		}
		return "";
	}

	private void initializeRecordCounts() {
		advanceRecordCount = 0l;
		abcRecordCount = 0l;
		policyDeleteRecordCount = 0l;
		policyAddRecordCount = 0l;
		paymentRecordCount = 0l;
		retainedCommissionRecordCount = 0l;
		covAddRecordCount = 0l;
		coiRecordCount = 0l;
		terminationRecordCount = 0l;
		policyKeyChangeRecordCount = 0l;
		data = null;
	}

	private void exportPolicyAddData() throws IOException {
		for (int index = 1; index <= 10; index++) {
			String polNum = (String) callGetter(this, "policyNumber" + index);
			if (polNum != null && polNum.trim().length() != 0) {
				List<EatrxModel> policyAddList = getPolicyAddDataFromDB(polNum.toUpperCase());
				if (policyAddList != null && policyAddList.size() > 0)
					addPolicyAddDataInDatFile(policyAddList, index);
			}
		}
	}

	private List<EatrxModel> getPolicyAddDataFromDB(String policyNumber) {
		EatrxModel model = (EatrxModel) getBean("eatrxModel");
		model.setPolicyNumber(StringUtility.getRightJustifiedString(policyNumber, 15));
		model.setSearchInd("V");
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

	private void addPolicyAddDataInDatFile(List<EatrxModel> eatrxList, int index) throws IOException {
		List<PolicyAdd> policyAddList = buildPolicyAddList(eatrxList);
		Long totalPolicies = (Long) callGetter(this, "timesToReplicate" + index);
		Long totalPoliciesExported = 0l;
		if (policyAddList != null && policyAddList.size() > 0) {
			totalPoliciesExported = policyAddList.size() * totalPolicies;
			policyAddRecordCount = policyAddRecordCount + totalPoliciesExported;
		}

		for (long i = 1; i <= totalPolicies; i++) {
			String newPolNum = StringUtility
					.getRightJustifiedString((String) callGetter(this, "startingPolicyNumber" + index) + i, 15);
			for (PolicyAdd policyAdd : policyAddList) {
				buildRow(policyAdd.getCompanyCode(), newPolNum.toUpperCase(), policyAdd.getAgentId(),
						policyAdd.getAgentProfile(), policyAdd.getTrxCode(), policyAdd.getEffectiveDate(),
						policyAdd.getOnlineDateTimeStamp(), policyAdd.getGroupProcessesInd(), policyAdd.getFiller(10),
						policyAdd.getOperId(), policyAdd.getTermId(), policyAdd.getOriginatorCode(),
						policyAdd.getOnlineDeletedRevisedInd(), policyAdd.getSortClassCode(),
						policyAdd.getSortSequence(), policyAdd.getSortDate(), policyAdd.getFileCode(),
						policyAdd.getProcessDate(), policyAdd.getSystemSourceCode(), policyAdd.getReversalCode(),
						policyAdd.getReversalDate(), policyAdd.getReversalFileCode(), policyAdd.getSourceOfTrxCode(),
						policyAdd.getTrxAmt(false), policyAdd.getAdminSeqNo(), policyAdd.getCoverageSeqNo(),
						policyAdd.getExplodeIndicator(), policyAdd.getProductCode(), policyAdd.getFiller(5),
						policyAdd.getSystemDate(), policyAdd.getHourAndMinute(), policyAdd.getInterExternInd(),
						policyAdd.getBatchCode(), policyAdd.getSeqNo(), policyAdd.getClientIdNo(),
						policyAdd.getAdminPostNo(), policyAdd.getOrigEffectiveDate(), policyAdd.getRecordType(),
						policyAdd.getActionInd(), policyAdd.getHistoryProcessDate(), policyAdd.getConfirmationIdInd(),
						policyAdd.getConfirmationId(), policyAdd.getPplusFutureUse(25), policyAdd.getErrorArea(40),
						policyAdd.getFundNumber(), policyAdd.getFiller(38), policyAdd.getTradePartnerIdNum(),
						policyAdd.getClearinghouseName(), policyAdd.getTradePartnerCntlNum(),
						policyAdd.getClearinghouseCntlNum(), policyAdd.getDistribCustAcctNum(),
						policyAdd.getDistribTrxIdNum(), policyAdd.getApplicationCntlNum(),
						policyAdd.getPplusFutureUse(68), policyAdd.getInsuredLastName(),
						policyAdd.getAntAnnualPrem(false), policyAdd.getModalPremium(false),
						policyAdd.getCoverageFaceAmt(false), policyAdd.getIssueState(), policyAdd.getIssueDate(),
						policyAdd.getPolicyStatus(), policyAdd.getStatCompanyCode(), policyAdd.getProductCode2(),
						policyAdd.getCommissionInd(), policyAdd.getAdvanceIndicator(), policyAdd.getBillingClientNum(),
						policyAdd.getBillingFrequency(), policyAdd.getBillOptionCode(), policyAdd.getBeginSkipDate1(),
						policyAdd.getNumberOfskips1(), policyAdd.getRestartBillingDate1(),
						policyAdd.getBeginSkipDate2(), policyAdd.getNumberOfskips2(),
						policyAdd.getRestartBillingDate2(), policyAdd.getUserArea1(), policyAdd.getUserArea2(),
						policyAdd.getIssueAge(), policyAdd.getCoveragePlanCd(), policyAdd.getL1AgentId1(),
						policyAdd.getL1AgentPro1(), policyAdd.getCommPct1st1(false), policyAdd.getCommPctRnl1(false),
						policyAdd.getProdPct1st1(false), policyAdd.getProdPctRnl1(false), policyAdd.getSalesGroup(),
						policyAdd.getL1AgentId2(), policyAdd.getL1AgentPro2(), policyAdd.getCommPct1st2(false),
						policyAdd.getCommPctRnl2(false), policyAdd.getProdPct1st2(false), policyAdd.getProdPctRnl2(false),
						policyAdd.getSalesGroup(), policyAdd.getL1AgentId3(), policyAdd.getL1AgentPro3(),
						policyAdd.getCommPct1st3(false), policyAdd.getCommPctRnl3(false), policyAdd.getProdPct1st3(false),
						policyAdd.getProdPctRnl3(false), policyAdd.getSalesGroup(), policyAdd.getL1AgentId4(),
						policyAdd.getL1AgentPro4(), policyAdd.getCommPct1st4(false), policyAdd.getCommPctRnl4(false),
						policyAdd.getProdPct1st4(false), policyAdd.getProdPctRnl4(false), policyAdd.getSalesGroup(),
						policyAdd.getL1AgentId5(), policyAdd.getL1AgentPro5(), policyAdd.getCommPct1st5(false),
						policyAdd.getCommPctRnl5(false), policyAdd.getProdPct1st5(false), policyAdd.getProdPctRnl5(false),
						policyAdd.getSalesGroup(), policyAdd.getL1AgentId6(), policyAdd.getL1AgentPro6(),
						policyAdd.getCommPct1st6(false), policyAdd.getCommPctRnl6(false), policyAdd.getProdPct1st6(false),
						policyAdd.getProdPctRnl6(false), policyAdd.getSalesGroup(), policyAdd.getL1AgentId7(),
						policyAdd.getL1AgentPro7(), policyAdd.getCommPct1st7(false), policyAdd.getCommPctRnl7(false),
						policyAdd.getProdPct1st7(false), policyAdd.getProdPctRnl7(false), policyAdd.getSalesGroup(),
						policyAdd.getL1AgentId8(), policyAdd.getL1AgentPro8(), policyAdd.getCommPct1st8(false),
						policyAdd.getCommPctRnl8(false), policyAdd.getProdPct1st8(false), policyAdd.getProdPctRnl8(false),
						policyAdd.getSalesGroup(), policyAdd.getL1AgentId9(), policyAdd.getL1AgentPro9(),
						policyAdd.getCommPct1st9(false), policyAdd.getCommPctRnl9(false), policyAdd.getProdPct1st9(false),
						policyAdd.getProdPctRnl9(false), policyAdd.getSalesGroup(), policyAdd.getL1AgentId10(),
						policyAdd.getL1AgentPro10(), policyAdd.getCommPct1st10(false), policyAdd.getCommPctRnl10(false),
						policyAdd.getProdPct1st10(false), policyAdd.getProdPctRnl10(false), policyAdd.getSalesGroup(),
						policyAdd.getLineOfBusinessCode(), policyAdd.getServicingAgencyCode(),
						policyAdd.getServicingAgent(), policyAdd.getServicingAgentProfile(),
						policyAdd.getApplicationSignedDate(), policyAdd.getTotalPolicyAdvances(),
						policyAdd.getTotalRecoupmnets(), policyAdd.getMarketGroupCode(),
						policyAdd.getCommissionMethod(), policyAdd.getSpecialCaseIndicator(),
						policyAdd.getParticipationCode(), policyAdd.getPensionCode(), policyAdd.getQualificationCode(),
						policyAdd.getGroupIndividualCode(), policyAdd.getTargetIndicator(), policyAdd.getInsuredSex(),
						policyAdd.getNumberOfLives(), policyAdd.getFiller(7), policyAdd.getJointInd(),
						policyAdd.getPremiumClassCode(), policyAdd.getSpecialClassCode(),
						policyAdd.getReplacementType(), policyAdd.getCoverageQualifier(), policyAdd.getNonStandardInd(),
						policyAdd.getNonStandardPremium(), policyAdd.getSpecialClassCommissionCode(),
						policyAdd.getSpecialClassPremium(), policyAdd.getRatingFactorCommissionCode(),
						policyAdd.getRatingFactorPremium(), policyAdd.getFlatExtraCommissionCode1(),
						policyAdd.getFlatExtraCommissionCode2(), policyAdd.getFlatExtraCommissionCode3(),
						policyAdd.getFlatExtraCommissionCode4(), policyAdd.getFlatExtraCommissionCode5(),
						policyAdd.getFlatExtraCommissionCode6(), policyAdd.getFlatExtraPremium(),
						policyAdd.getPaidToDate(), policyAdd.getUnderwritingStatusCode(),
						policyAdd.getAgentConflictOverrideInd(), policyAdd.getDeleteOriginationCode(),
						policyAdd.getResidentState(), policyAdd.getIssueCounty(), policyAdd.getAdminPolNumber(),
						policyAdd.getPlanEffectiveDate(), policyAdd.getUnderwritingAcceptDate(),
						policyAdd.getPlanName(), policyAdd.getAdminClassCode(), policyAdd.getInsuredDob(),
						policyAdd.getSigningAgent(), policyAdd.getPlanId(), policyAdd.getConcurrencyCode(),
						policyAdd.getFiller(3), policyAdd.getCommOptionCode(), policyAdd.getOrigLevel1Id1(),
						policyAdd.getOrigLevel1Profile1(), policyAdd.getOrigLevel1Id2(),
						policyAdd.getOrigLevel1Profile2(), policyAdd.getOrigLevel1Id3(),
						policyAdd.getOrigLevel1Profile3(), policyAdd.getOrigLevel1Id4(),
						policyAdd.getOrigLevel1Profile4(), policyAdd.getOrigLevel1Id5(),
						policyAdd.getOrigLevel1Profile5(), policyAdd.getOrigLevel1Id6(),
						policyAdd.getOrigLevel1Profile6(), policyAdd.getOrigLevel1Id7(),
						policyAdd.getOrigLevel1Profile7(), policyAdd.getOrigLevel1Id8(),
						policyAdd.getOrigLevel1Profile8(), policyAdd.getOrigLevel1Id9(),
						policyAdd.getOrigLevel1Profile9(), policyAdd.getOrigLevel1Id10(),
						policyAdd.getOrigLevel1Profile10(), policyAdd.getPcrHoRecvdDate(), policyAdd.getPcrApplnState(),
						policyAdd.getPcrDeliveryState(), policyAdd.getTeamId());

			}
		}
		
	}

	private List<PolicyAdd> buildPolicyAddList(List<EatrxModel> eatrxModelList) {
		List<PolicyAdd> policyAddList = new ArrayList<PolicyAdd>();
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

			policyAdd.setSystemSourceCode(eatrxModel.getSystemSourceCode());
			policyAdd.setReversalCode(eatrxModel.getReversalCode());

			if (eatrxModel.getTrxAmt() != null)
				policyAdd.setTrxAmt(eatrxModel.getTrxAmt().toString());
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
		for (int index = 1; index <= 10; index++) {
			String polNum = (String) callGetter(this, "policyNumber" + index);
			if (polNum != null && polNum.trim().length() != 0) {
				List<GstrxModel> gsTrxModelList = getCoverageAddDataFromDB(polNum.toUpperCase());
				if (gsTrxModelList != null && gsTrxModelList.size() > 0)
					addCoverageAddDataInDatFile(gsTrxModelList, index);
			}
		}
	}

	private void addCoverageAddDataInDatFile(List<GstrxModel> gsTrxModelList, int index) throws IOException {

		List<CoverageAdd> coverageAddList = buildCoverageAddList(gsTrxModelList);
		Long totalPolicies = (Long) callGetter(this, "timesToReplicate" + index);
		Long totalPoliciesExported = 0l;
		if (coverageAddList != null && coverageAddList.size() > 0) {
			totalPoliciesExported = coverageAddList.size() * totalPolicies;
			covAddRecordCount = covAddRecordCount + totalPoliciesExported;
		}

		for (long i = 1; i <= totalPolicies; i++) {
			String newPolNum = StringUtility
					.getRightJustifiedString((String) callGetter(this, "startingPolicyNumber" + index) + i, 15);
			for (CoverageAdd coverageAdd : coverageAddList) {
				buildRow(coverageAdd.getCompanyCode(), newPolNum.toUpperCase(), coverageAdd.getAgentId(),
						coverageAdd.getAgentProfile(), coverageAdd.getTrxCode(), coverageAdd.getEffectiveDate(),
						coverageAdd.getOnlineDateTimeStamp(), coverageAdd.getGroupProcessesInd(),
						coverageAdd.getFiller(10), coverageAdd.getOperId(), coverageAdd.getTermId(),
						coverageAdd.getOriginatorCode(), coverageAdd.getOnlineDeletedRevisedInd(),
						coverageAdd.getSortClassCode(), coverageAdd.getSortSequence(), coverageAdd.getSortDate(),
						coverageAdd.getFileCode(), coverageAdd.getProcessDate(), coverageAdd.getSystemSourceCode(),
						coverageAdd.getReversalCode(), coverageAdd.getReversalDate(), coverageAdd.getReversalFileCode(),
						coverageAdd.getSourceOfTrxCode(), coverageAdd.getTrxAmt(false), coverageAdd.getAdminSeqNo(),
						coverageAdd.getCoverageSeqNo(), coverageAdd.getExplodeIndicator(), coverageAdd.getProductCode(),
						coverageAdd.getFiller(5), coverageAdd.getSystemDate(), coverageAdd.getHourAndMinute(),
						coverageAdd.getInterExternInd(), coverageAdd.getBatchCode(), coverageAdd.getSeqNo(),
						coverageAdd.getClientIdNo(), coverageAdd.getAdminPostNo(), coverageAdd.getOrigEffectiveDate(),
						coverageAdd.getRecordType(), coverageAdd.getActionInd(), coverageAdd.getHistoryProcessDate(),
						coverageAdd.getConfirmationIdInd(), coverageAdd.getConfirmationId(),
						coverageAdd.getPplusFutureUse(25), coverageAdd.getErrorArea(4), coverageAdd.getErrorArea(4),
						coverageAdd.getErrorArea(4), coverageAdd.getErrorArea(4), coverageAdd.getErrorArea(4),
						coverageAdd.getErrorArea(4), coverageAdd.getErrorArea(4), coverageAdd.getErrorArea(4),
						coverageAdd.getErrorArea(4), coverageAdd.getErrorArea(4), coverageAdd.getFundNumber(),
						coverageAdd.getFiller(38), coverageAdd.getTradePartnerIdNum(),
						coverageAdd.getClearinghouseName(), coverageAdd.getTradePartnerCntlNum(),
						coverageAdd.getClearinghouseCntlNum(), coverageAdd.getDistribCustAcctNum(),
						coverageAdd.getDistribTrxIdNum(), coverageAdd.getApplicationCntlNum(),
						coverageAdd.getFiller(68), coverageAdd.getInsuredLastName(), coverageAdd.getPolicyStatus(),
						coverageAdd.getCoverageQualifier(), coverageAdd.getOldCoverageQualifier(),
						coverageAdd.getOldCoverageType(), coverageAdd.getOldCvgeffDate(),
						coverageAdd.getOldCvgAppSignDte(), coverageAdd.getOldCvgPlanCode(), coverageAdd.getFiller(36),
						coverageAdd.getCoverageType(), coverageAdd.getModalPremium(false),
						coverageAdd.getCoverageFace(false), coverageAdd.getIssueAge(),
						coverageAdd.getAdvanceIndicator(), coverageAdd.getSpecialCaseIndicator(),
						coverageAdd.getIssueDate(), coverageAdd.getCoveragePlanCd(), coverageAdd.getSpecialClassCode(),
						coverageAdd.getPremiumClassCode(), coverageAdd.getProducerGroupCode(),
						coverageAdd.getL1AgentId1(), coverageAdd.getL1AgentPro1(), coverageAdd.getCommPct1st1(),
						coverageAdd.getCommPctRnl1(), coverageAdd.getProdPct1st1(), coverageAdd.getProdPctRnl1(),
						coverageAdd.getL1AgentId2(), coverageAdd.getL1AgentPro2(), coverageAdd.getCommPct1st2(),
						coverageAdd.getCommPctRnl2(), coverageAdd.getProdPct1st2(), coverageAdd.getProdPctRnl2(),
						coverageAdd.getL1AgentId3(), coverageAdd.getL1AgentPro3(), coverageAdd.getCommPct1st3(),
						coverageAdd.getCommPctRnl3(), coverageAdd.getProdPct1st3(), coverageAdd.getProdPctRnl3(),
						coverageAdd.getL1AgentId4(), coverageAdd.getL1AgentPro4(), coverageAdd.getCommPct1st4(),
						coverageAdd.getCommPctRnl4(), coverageAdd.getProdPct1st4(), coverageAdd.getProdPctRnl4(),
						coverageAdd.getL1AgentId5(), coverageAdd.getL1AgentPro5(), coverageAdd.getCommPct1st5(),
						coverageAdd.getCommPctRnl5(), coverageAdd.getProdPct1st5(), coverageAdd.getProdPctRnl5(),
						coverageAdd.getL1AgentId6(), coverageAdd.getL1AgentPro6(), coverageAdd.getCommPct1st6(),
						coverageAdd.getCommPctRnl6(), coverageAdd.getProdPct1st6(), coverageAdd.getProdPctRnl6(),
						coverageAdd.getL1AgentId7(), coverageAdd.getL1AgentPro7(), coverageAdd.getCommPct1st7(),
						coverageAdd.getCommPctRnl7(), coverageAdd.getProdPct1st7(), coverageAdd.getProdPctRnl7(),
						coverageAdd.getL1AgentId8(), coverageAdd.getL1AgentPro8(), coverageAdd.getCommPct1st8(),
						coverageAdd.getCommPctRnl8(), coverageAdd.getProdPct1st8(), coverageAdd.getProdPctRnl8(),
						coverageAdd.getL1AgentId9(), coverageAdd.getL1AgentPro9(), coverageAdd.getCommPct1st9(),
						coverageAdd.getCommPctRnl9(), coverageAdd.getProdPct1st9(), coverageAdd.getProdPctRnl9(),
						coverageAdd.getL1AgentId10(), coverageAdd.getL1AgentPro10(), coverageAdd.getCommPct1st10(),
						coverageAdd.getCommPctRnl10(), coverageAdd.getProdPct1st10(), coverageAdd.getProdPctRnl10(),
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
	}

	private List<GstrxModel> getCoverageAddDataFromDB(String policyNumber) {
		GstrxModel gstrxModel = (GstrxModel) getBean("gstrxModel");
		gstrxModel.setPolicyNumber(StringUtility.getRightJustifiedString(policyNumber, 15));
		gstrxModel.setSearchInd("V");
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

	private List<CoverageAdd> buildCoverageAddList(List<GstrxModel> gsTrxModelList) {
		List<CoverageAdd> coverageAddList = new ArrayList<CoverageAdd>();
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
				coverageAdd.setTrxAmt(gstrxModel.getTrxAmt().toString());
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
		for (int index = 1; index <= 10; index++) {
			String polNum = (String) callGetter(this, "policyNumber" + index);
			if (polNum != null && polNum.trim().length() != 0) {
				List<NatrxModel> natrxModelList = getPaymentDataFromDB(polNum.toUpperCase());
				if (natrxModelList != null && natrxModelList.size() > 0)
					addPaymentDataInDatFile(natrxModelList, index);
			}
		}
	}

	private void addPaymentDataInDatFile(List<NatrxModel> natrxModelList, int index) throws IOException {
		List<Payment> paymentList = buildPaymentList(natrxModelList);
		Long totalPolicies = (Long) callGetter(this, "timesToReplicate" + index);
		Long totalPoliciesExported = 0l;
		if (paymentList != null && paymentList.size() > 0) {
			totalPoliciesExported = paymentList.size() * totalPolicies;
			paymentRecordCount = paymentRecordCount + totalPoliciesExported;
		} else
			return;

		for (long i = 1; i <= totalPolicies; i++) {
			String newPolNum = StringUtility
					.getRightJustifiedString((String) callGetter(this, "startingPolicyNumber" + index) + i, 15);
			if (paymentList != null && paymentList.size() > 0) {
				for (Payment payment : paymentList) {
					buildRow(payment.getCompanyCode(), newPolNum.toUpperCase(), payment.getAgentId(),
							payment.getAgentProfile(), payment.getTrxCode(), payment.getEffectiveDate(),
							payment.getOnlineDateTimeStamp(), payment.getGroupProcessesInd(), payment.getFiller(10),
							payment.getOperId(), payment.getTermId(), payment.getOriginatorCode(),
							payment.getOnlineDeletedRevisedInd(), payment.getSortClassCode(), payment.getSortSequence(),
							payment.getSortDate(), payment.getFileCode(), payment.getProcessDate(),
							payment.getSystemSourceCode(), payment.getReversalCode(), payment.getReversalDate(),
							payment.getReversalFileCode(), payment.getSourceOfTrxCode(), payment.getTrxAmt(false),
							payment.getAdminSeqNo(), payment.getCoverageSeqNo(), payment.getExplodeIndicator(),
							payment.getProductCode(), payment.getFiller(5), payment.getSystemDate(),
							payment.getHourAndMinute(), payment.getInterExternInd(), payment.getBatchCode(),
							payment.getSeqNo(), payment.getClientIdNo(), payment.getAdminPostNo(),
							payment.getOrigEffectiveDate(), payment.getRecordType(), payment.getActionInd(),
							payment.getHistoryProcessDate(), payment.getConfirmationIdInd(),
							payment.getConfirmationId(), payment.getPplusFutureUse(25), payment.getErrorArea(40),
							payment.getFundNumber(), payment.getFiller(38), payment.getTradePartnerIdNum(),
							payment.getClearinghouseName(), payment.getTradePartnerCntlNum(),
							payment.getClearinghouseCntlNum(), payment.getDistribCustAcctNum(),
							payment.getDistribTrxIdNum(), payment.getApplicationCntlNum(), payment.getFiller(68),
							payment.getInsuredLastName(), payment.getPolicyStatus(), payment.getCoverageQualifier(),
							payment.getCvgType(), payment.getCvgEffDate(), payment.getCvgAppSignDate(),
							payment.getCvgPlanCode(), payment.getCvgPiece(), payment.getFiller(75),
							payment.getPremiumCategory(), payment.getCommissionInd(), payment.getMultiplePaymtInd(),
							payment.getTen35Indicator(), payment.getInitialPayInd(), payment.getPercentOverride(false),
							payment.getDurationOver(), payment.getDurationAdj(), payment.getSurrenderedAmt(false),
							payment.getSurrdByFileCD(), payment.getUserArea1(), payment.getUserArea2(),
							payment.getTrxDescription(), payment.getPercentOverInd(), payment.getSpecialClassCode(),
							payment.getPremiumClassCode(), payment.getSequenceCapInd(), payment.getPlan1stDepDate(),
							payment.getPremRateFactor(false), payment.getContraPremiumInd(),
							payment.getCommRteVarCodeA(), payment.getCommRteVarCodeB(), payment.getCommRteVarCodeC(),
							payment.getFiller(37), payment.getNonStandardInd(), payment.getSpecClassComCd(),
							payment.getSpecClassComInd(), payment.getSpecClassPrem(), payment.getRatFactCommCode(),
							payment.getRatFactCommInd(), payment.getRatFactPremium(),
							payment.getFlatExtraCommissionCode(), payment.getFlatExtraCommissionInd(),
							payment.getFlatExtraPremium(), payment.getFlatExtraCommissionCode(),
							payment.getFlatExtraCommissionInd(), payment.getFlatExtraPremium(),
							payment.getFlatExtraCommissionCode(), payment.getFlatExtraCommissionInd(),
							payment.getFlatExtraPremium(), payment.getFlatExtraCommissionCode(),
							payment.getFlatExtraCommissionInd(), payment.getFlatExtraPremium(),
							payment.getFlatExtraCommissionCode(), payment.getFlatExtraCommissionInd(),
							payment.getFlatExtraPremium(), payment.getFlatExtraCommissionCode(),
							payment.getFlatExtraCommissionInd(), payment.getFlatExtraPremium(),
							payment.getBasisAmount(false), payment.getPriorPaidtoDate(), payment.getPaidtoDate(),
							payment.getTotalPolicyCommission(), payment.getLastFinAcitivityDatae(),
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
	}

	private List<NatrxModel> getPaymentDataFromDB(String policyNumber) {
		NatrxModel natrxModel = (NatrxModel) getBean("natrxModel");
		natrxModel.setPolicyNumber(StringUtility.getRightJustifiedString(policyNumber, 15));
		natrxModel.setSearchInd("V");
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

	private List<Payment> buildPaymentList(List<NatrxModel> natrxModelList) {
		List<Payment> paymentList = new ArrayList<Payment>();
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
			payment.setSystemSourceCode(natrxModel.getSystemSorceCode());
			payment.setReversalCode(natrxModel.getReversalCode());
			if (natrxModel.getReversalDate() == null)
				payment.setReversalDate("");
			else
				payment.setReversalDate(natrxModel.getReversalDate());
			if (natrxModel.getTrxAmount() != null)
				payment.setTrxAmt(natrxModel.getTrxAmount().toString());
			else
				payment.setTrxAmt("");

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
		return paymentList;
	}

	private void exportPolicyTerminationData() throws IOException {
		for (int index = 1; index <= 10; index++) {
			String polNum = (String) callGetter(this, "policyNumber" + index);
			if (polNum != null && polNum.trim().length() != 0) {
				List<XttrxModel> terminationModelList = getPolicyTerminationDataFromDB(polNum.toUpperCase());
				if (terminationModelList != null && terminationModelList.size() > 0)
					addPolicyTerminationDataInDatFile(terminationModelList, index);
			}
		}
	}

	private List<XttrxModel> getPolicyTerminationDataFromDB(String policyNumber) {
		XttrxModel xttrxModel = (XttrxModel) getBean("xttrxModel");
		xttrxModel.setPolicyNumber(StringUtility.getRightJustifiedString(policyNumber, 15));
		xttrxModel.setSearchInd("V");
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

	private void addPolicyTerminationDataInDatFile(List<XttrxModel> xttrxModelList, int index) throws IOException {
		List<PolicyTermination> policyTerminationList = buildPolicyTerminationList(xttrxModelList);
		Long totalPolicies = (Long) callGetter(this, "timesToReplicate" + index);
		Long totalPoliciesExported = 0l;
		if (policyTerminationList != null && policyTerminationList.size() > 0) {
			totalPoliciesExported = policyTerminationList.size() * totalPolicies;
			terminationRecordCount = terminationRecordCount + totalPoliciesExported;
		} else
			return;

		for (long i = 1; i <= totalPolicies; i++) {
			String newPolNum = StringUtility
					.getRightJustifiedString((String) callGetter(this, "startingPolicyNumber" + index) + i, 15);

			for (PolicyTermination policyTermination : policyTerminationList) {
				buildRow(policyTermination.getCompanyCode(), newPolNum.toUpperCase(), policyTermination.getAgentId(),
						policyTermination.getAgentProfile(), policyTermination.getTrxCode(),
						policyTermination.getEffectiveDate(), policyTermination.getOnlineDateTimeStamp(),
						policyTermination.getGroupProcessesInd(), policyTermination.getFiller(10),
						policyTermination.getOperId(), policyTermination.getTermId(),
						policyTermination.getOriginatorCode(), policyTermination.getOnlineDeletedRevisedInd(),
						policyTermination.getSortClassCode(), policyTermination.getSortSequence(),
						policyTermination.getSortDate(), policyTermination.getFileCode(),
						policyTermination.getProcessDate(), policyTermination.getSystemSourceCode(),
						policyTermination.getReversalCode(), policyTermination.getReversalDate(),
						policyTermination.getReversalFileCode(), policyTermination.getSourceOfTrxCode(),
						policyTermination.getTrxAmt(false), policyTermination.getAdminSeqNo(),
						policyTermination.getCoverageSeqNo(), policyTermination.getExplodeIndicator(),
						policyTermination.getProductCode(), policyTermination.getFiller(5),
						policyTermination.getSystemDate(), policyTermination.getHourAndMinute(),
						policyTermination.getInterExternInd(), policyTermination.getBatchCode(),
						policyTermination.getSeqNo(), policyTermination.getClientIdNo(),
						policyTermination.getAdminPostNo(), policyTermination.getOrigEffectiveDate(),
						policyTermination.getRecordType(), policyTermination.getActionInd(),
						policyTermination.getHistoryProcessDate(), policyTermination.getConfirmationIdInd(),
						policyTermination.getConfirmationId(), policyTermination.getPplusFutureUse(25),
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
	}

	private List<PolicyTermination> buildPolicyTerminationList(List<XttrxModel> xttrxModelList) {

		List<PolicyTermination> policyTerminationList = new ArrayList<PolicyTermination>();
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

			policyTermination.setSystemSourceCode(xttrxModel.getSystemSourceCode());
			policyTermination.setReversalCode(xttrxModel.getReversalCode());

			if (xttrxModel.getTrxAmount() != null)
				policyTermination.setTrxAmt(xttrxModel.getTrxAmount().toString());
			else
				policyTermination.setTrxAmt("");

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
		return policyTerminationList;
	}

	private void exportAssetBasedCommissionData() throws IOException {
		for (int index = 1; index <= 10; index++) {
			String polNum = (String) callGetter(this, "policyNumber" + index);
			if (polNum != null && polNum.trim().length() != 0) {
				List<AbcTrxModel> abcTrxModelList = getAssetBasedCommissionDataFromDB(polNum.toUpperCase());
				if (abcTrxModelList != null && abcTrxModelList.size() > 0)
					addAssetBasedCommisionDataInOutputDatFile(abcTrxModelList, index);
			}
		}
	}

	private List<AbcTrxModel> getAssetBasedCommissionDataFromDB(String policyNumber) {
		AbcTrxModel abcTrxModel = (AbcTrxModel) getBean("abcTrxModel");
		abcTrxModel.setPolicyNumber(StringUtility.getRightJustifiedString(policyNumber, 15));
		abcTrxModel.setSearchInd("V");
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

	private void addAssetBasedCommisionDataInOutputDatFile(List<AbcTrxModel> abcTrxModelList, int index)
			throws IOException {

		List<AssetBasedCommission> assetBasedCommissionList = buildAssetBasedCommissionList(abcTrxModelList);
		Long totalPolicies = (Long) callGetter(this, "timesToReplicate" + index);
		Long totalPoliciesExported = 0l;
		if (assetBasedCommissionList != null && assetBasedCommissionList.size() > 0) {
			totalPoliciesExported = assetBasedCommissionList.size() * totalPolicies;
			abcRecordCount = abcRecordCount + totalPoliciesExported;
		} else
			return;

		for (long i = 1; i <= totalPolicies; i++) {
			String newPolNum = StringUtility
					.getRightJustifiedString((String) callGetter(this, "startingPolicyNumber" + index) + i, 15);
			for (AssetBasedCommission assetBasedCommission : assetBasedCommissionList) {
				buildRow(assetBasedCommission.getCompanyCode(), newPolNum.toUpperCase(),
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
						assetBasedCommission.getConfirmationIdInd(), assetBasedCommission.getConfirmationId(),
						assetBasedCommission.getPplusFutureUse(25), assetBasedCommission.getErrorArea(40),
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
	}

	private List<AssetBasedCommission> buildAssetBasedCommissionList(List<AbcTrxModel> abcTrxModelList) {
		List<AssetBasedCommission> assetBasedCommissionList = new ArrayList<AssetBasedCommission>();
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

			assetBasedCommission.setSystemSourceCode(abcTrxModel.getSystemSorceCode());
			assetBasedCommission.setReversalCode(abcTrxModel.getReversalCode());

			if (abcTrxModel.getTrxAmount() != null)
				assetBasedCommission.setTrxAmt(abcTrxModel.getTrxAmount().toString());
			else
				assetBasedCommission.setTrxAmt("");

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
		return assetBasedCommissionList;
	}

	private void exportCostOfInsuranceData() throws IOException {
		for (int index = 1; index <= 10; index++) {
			String polNum = (String) callGetter(this, "policyNumber" + index);
			if (polNum != null && polNum.trim().length() != 0) {
				List<XatrxModel> xatrxModelList = getCostOfInsuranceDataFromDB(polNum.toUpperCase());
				if (xatrxModelList != null && xatrxModelList.size() > 0)
					addCostOfInsuranceDataInDatFile(xatrxModelList, index);
			}
		}
	}

	private List<XatrxModel> getCostOfInsuranceDataFromDB(String policyNumber) {
		XatrxModel xatrxModel = (XatrxModel) getBean("xatrxModel");
		xatrxModel.setPolicyNumber(StringUtility.getRightJustifiedString(policyNumber, 15));
		xatrxModel.setSearchInd("V");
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

	private void addCostOfInsuranceDataInDatFile(List<XatrxModel> xatrxModelList, int index) throws IOException {

		List<CostOfInsurance> coiList = buildCostOfInsuranceList(xatrxModelList);
		Long totalPolicies = (Long) callGetter(this, "timesToReplicate" + index);
		Long totalPoliciesExported = 0l;
		if (coiList != null && coiList.size() > 0) {
			totalPoliciesExported = coiList.size() * totalPolicies;
			coiRecordCount = coiRecordCount + totalPoliciesExported;
		} else
			return;

		for (long i = 1; i <= totalPolicies; i++) {
			String newPolNum = StringUtility
					.getRightJustifiedString((String) callGetter(this, "startingPolicyNumber" + index) + i, 15);
			for (CostOfInsurance coi : coiList) {
				buildRow(coi.getCompanyCode(), newPolNum.toUpperCase(), coi.getAgentId(), coi.getAgentProfile(),
						coi.getTrxCode(), coi.getEffectiveDate(), coi.getOnlineDateTimeStamp(),
						coi.getGroupProcessesInd(), coi.getFiller(10), coi.getOperId(), coi.getTermId(),
						coi.getOriginatorCode(), coi.getOnlineDeletedRevisedInd(), coi.getSortClassCode(),
						coi.getSortSequence(), coi.getSortDate(), coi.getFileCode(), coi.getProcessDate(),
						coi.getSystemSourceCode(), coi.getReversalCode(), coi.getReversalDate(),
						coi.getReversalFileCode(), coi.getSourceOfTrxCode(), coi.getTrxAmt(false), coi.getAdminSeqNo(),
						coi.getCoverageSeqNo(), coi.getExplodeIndicator(), coi.getProductCode(), coi.getFiller(5),
						coi.getSystemDate(), coi.getHourAndMinute(), coi.getInterExternInd(), coi.getBatchCode(),
						coi.getSeqNo(), coi.getClientIdNo(), coi.getAdminPostNo(), coi.getOrigEffectiveDate(),
						coi.getRecordType(), coi.getActionInd(), coi.getHistoryProcessDate(),
						coi.getConfirmationIdInd(), coi.getConfirmationId(), coi.getPplusFutureUse(25),
						coi.getErrorArea(40), coi.getFundNumber(), coi.getFiller(38), coi.getTradePartnerIdNum(),
						coi.getClearinghouseName(), coi.getTradePartnerCntlNum(), coi.getClearinghouseCntlNum(),
						coi.getDistribCustAcctNum(), coi.getDistribTrxIdNum(), coi.getApplicationCntlNum(),
						coi.getPplusFutureUse(68), coi.getInsuredLastName(), coi.getPolicyStatus(),
						coi.getCoverageQualifier(), coi.getCvgType(), coi.getCvgEffDte(), coi.getCvgAppSignDte(),
						coi.getCvgPlanCode(), coi.getCvgPiece(), coi.getFiller(75), coi.getUserArea1(),
						coi.getUserArea2(), coi.getSpecialClassCode(), coi.getPremiumClassCode(),
						coi.getCommRteVarCdeA(), coi.getCommRteVarCdeB(), coi.getCommRteVarCdeC(), coi.getFiller(91),
						coi.getTotalPolicyCommissions(false), coi.getLastFinActivityDate(), coi.getFiller(27));
			}
		}
	}

	private List<CostOfInsurance> buildCostOfInsuranceList(List<XatrxModel> xatrxModelList) {

		List<CostOfInsurance> coiList = new ArrayList<CostOfInsurance>();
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

			coi.setSystemSourceCode(xatrxModel.getSystemSorceCode());
			coi.setReversalCode(xatrxModel.getReversalCode());

			if (xatrxModel.getTrxAmount() != null)
				coi.setTrxAmt(xatrxModel.getTrxAmount().toString());
			else
				coi.setTrxAmt("");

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

		return coiList;
	}

	private void exportRetainedCommissionData() throws IOException {
		for (int index = 1; index <= 10; index++) {
			String polNum = (String) callGetter(this, "policyNumber" + index);
			if (polNum != null && polNum.trim().length() != 0) {
				List<NatrxModel> natrxModelList = getPaymentDataFromDB(polNum.toUpperCase());
				if (natrxModelList != null && natrxModelList.size() > 0)
					addRetainedCommissionInOutputDatFile(natrxModelList, index);
			}
		}
	}

	private void addRetainedCommissionInOutputDatFile(List<NatrxModel> natrxModelList, int index) throws IOException {

		List<RetainedCommission> retainedCommissionList = buildRetainedCommissionList(natrxModelList);
		Long totalPolicies = (Long) callGetter(this, "timesToReplicate" + index);
		Long totalPoliciesExported = 0l;
		if (retainedCommissionList != null && retainedCommissionList.size() > 0) {
			totalPoliciesExported = retainedCommissionList.size() * totalPolicies;
			retainedCommissionRecordCount = retainedCommissionRecordCount + totalPoliciesExported;
		} else
			return;

		for (long i = 1; i <= totalPolicies; i++) {
			String newPolNum = StringUtility
					.getRightJustifiedString((String) callGetter(this, "startingPolicyNumber" + index) + i, 15);
			if (retainedCommissionList != null && retainedCommissionList.size() > 0) {
				for (RetainedCommission retainedCommission : retainedCommissionList) {
					buildRow(retainedCommission.getCompanyCode(), newPolNum.toUpperCase(),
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
							retainedCommission.getPplusFutureUse(25), retainedCommission.getErrorArea(40),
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
	}

	private List<RetainedCommission> buildRetainedCommissionList(List<NatrxModel> natrxModelList) {
		List<RetainedCommission> retainedCommissionList = new ArrayList<RetainedCommission>();
		for (NatrxModel natrxModel : natrxModelList) {
			List<NatrxAgtModel> natrxAgtModelList = getAgentListFromDB(natrxModel.getSeqNum());
			if (natrxAgtModelList != null && natrxAgtModelList.size() > 0) {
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
					retainedCommission.setSystemSourceCode(natrxModel.getSystemSorceCode());
					retainedCommission.setReversalCode(natrxModel.getReversalCode());
					if (natrxModel.getTrxAmount() != null)
						retainedCommission.setTrxAmt(natrxModel.getTrxAmount().toString());
					else
						retainedCommission.setTrxAmt("");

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
		for (int index = 1; index <= 10; index++) {
			String polNum = (String) callGetter(this, "policyNumber" + index);
			if (polNum != null && polNum.trim().length() != 0) {
				List<BetrxModel> betrxModelList = getPolicyDeleteDataFromDB(polNum.toUpperCase());
				if (betrxModelList != null && betrxModelList.size() > 0) {
					addPolicyDeleteInOutputDatFile(betrxModelList, index);
				}
			}
		}
	}

	private List<BetrxModel> getPolicyDeleteDataFromDB(String policyNumber) {
		BetrxModel betrxModel = (BetrxModel) getBean("betrxModel");
		betrxModel.setPolicyNumber(StringUtility.getRightJustifiedString(policyNumber, 15));
		betrxModel.setSearchInd("V");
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

	private void addPolicyDeleteInOutputDatFile(List<BetrxModel> betrxModelList, int index) throws IOException {

		List<PolicyDeleteAndKeyChange> policyDeleteAndKeyChangeList = buildPolicyDeleteAndKeyChangeList(betrxModelList,
				true);
		Long totalPolicies = (Long) callGetter(this, "timesToReplicate" + index);
		Long totalPoliciesExported = 0l;
		if (policyDeleteAndKeyChangeList != null && policyDeleteAndKeyChangeList.size() > 0) {
			totalPoliciesExported = policyDeleteAndKeyChangeList.size() * totalPolicies;
			policyDeleteRecordCount = policyDeleteRecordCount + totalPoliciesExported;
		} else
			return;

		for (long i = 1; i <= totalPolicies; i++) {
			String newPolNum = StringUtility
					.getRightJustifiedString((String) callGetter(this, "startingPolicyNumber" + index) + i, 15);
			if (policyDeleteAndKeyChangeList != null && policyDeleteAndKeyChangeList.size() > 0) {
				for (PolicyDeleteAndKeyChange polDelKeyChg : policyDeleteAndKeyChangeList) {
					buildRow(polDelKeyChg.getCompanyCode(), newPolNum.toUpperCase(), polDelKeyChg.getAgentId(),
							polDelKeyChg.getAgentProfile(), polDelKeyChg.getTrxCode(), polDelKeyChg.getEffectiveDate(),
							polDelKeyChg.getOnlineDateTimeStamp(), polDelKeyChg.getGroupProcessesInd(),
							polDelKeyChg.getFiller(10), polDelKeyChg.getOperId(), polDelKeyChg.getTermId(),
							polDelKeyChg.getOriginatorCode(), polDelKeyChg.getOnlineDeletedRevisedInd(),
							polDelKeyChg.getSortClassCode(), polDelKeyChg.getSortSequence(), polDelKeyChg.getSortDate(),
							polDelKeyChg.getFileCode(), polDelKeyChg.getProcessDate(),
							polDelKeyChg.getSystemSourceCode(), polDelKeyChg.getReversalCode(),
							polDelKeyChg.getReversalDate(), polDelKeyChg.getReversalFileCode(),
							polDelKeyChg.getSourceOfTrxCode(), polDelKeyChg.getTrxAmt(false),
							polDelKeyChg.getAdminSeqNo(), polDelKeyChg.getCoverageSeqNo(),
							polDelKeyChg.getExplodeIndicator(), polDelKeyChg.getProductCode(),
							polDelKeyChg.getFiller(5), polDelKeyChg.getSystemDate(), polDelKeyChg.getHourAndMinute(),
							polDelKeyChg.getInterExternInd(), polDelKeyChg.getBatchCode(), polDelKeyChg.getSeqNo(),
							polDelKeyChg.getClientIdNo(), polDelKeyChg.getAdminPostNo(),
							polDelKeyChg.getOrigEffectiveDate(), polDelKeyChg.getRecordType(),
							polDelKeyChg.getActionInd(), polDelKeyChg.getHistoryProcessDate(),
							polDelKeyChg.getConfirmationIdInd(), polDelKeyChg.getConfirmationId(),
							polDelKeyChg.getPplusFutureUse(25), polDelKeyChg.getErrorArea(40),
							polDelKeyChg.getFundNumber(), polDelKeyChg.getFiller(38),
							polDelKeyChg.getTradePartnerIdNum(), polDelKeyChg.getClearinghouseName(),
							polDelKeyChg.getTradePartnerCntlNum(), polDelKeyChg.getClearinghouseCntlNum(),
							polDelKeyChg.getDistribCustAcctNum(), polDelKeyChg.getDistribTrxIdNum(),
							polDelKeyChg.getApplicationCntlNum(), polDelKeyChg.getPplusFutureUse(68),
							polDelKeyChg.getOldPolicyNumber(), polDelKeyChg.getNewPolicyNumber(),
							polDelKeyChg.getFiller(37));
				}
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
		for (int index = 1; index <= 10; index++) {
			String polNum = (String) callGetter(this, "policyNumber" + index);
			if (polNum != null && polNum.trim().length() != 0) {
				List<AatrxModel> aatrxModelList = getAdvanceDataFromDB(polNum.toUpperCase());
				if (aatrxModelList != null && aatrxModelList.size() > 0)
					addAdvanceInOutputDatFile(aatrxModelList, index);
			}
		}
	}

	private List<AatrxModel> getAdvanceDataFromDB(String policyNumber) {
		AatrxModel aatrxModel = (AatrxModel) getBean("aatrxModel");
		aatrxModel.setPolicyNumber(StringUtility.getRightJustifiedString(policyNumber, 15));
		aatrxModel.setSearchInd("V");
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

	private void addAdvanceInOutputDatFile(List<AatrxModel> aatrxModelList, int index) throws IOException {

		List<Advance> advanceList = buildAdvanceList(aatrxModelList);
		Long totalPolicies = (Long) callGetter(this, "timesToReplicate" + index);
		Long totalPoliciesExported = 0l;
		if (advanceList != null && advanceList.size() > 0) {
			totalPoliciesExported = advanceList.size() * totalPolicies;
			advanceRecordCount = advanceRecordCount + totalPoliciesExported;
		} else
			return;

		for (long i = 1; i <= totalPolicies; i++) {
			String newPolNum = StringUtility
					.getRightJustifiedString((String) callGetter(this, "startingPolicyNumber" + index) + i, 15);
			for (Advance advance : advanceList) {
				buildRow(advance.getCompanyCode(), newPolNum.toUpperCase(), advance.getAgentId(),
						advance.getAgentProfile(), advance.getTrxCode(), advance.getEffectiveDate(),
						advance.getOnlineDateTimeStamp(), advance.getGroupProcessesInd(), advance.getFiller(10),
						advance.getOperId(), advance.getTermId(), advance.getOriginatorCode(),
						advance.getOnlineDeletedRevisedInd(), advance.getSortClassCode(), advance.getSortSequence(),
						advance.getSortDate(), advance.getFileCode(), advance.getProcessDate(),
						advance.getSystemSourceCode(), advance.getReversalCode(), advance.getReversalDate(),
						advance.getReversalFileCode(), advance.getSourceOfTrxCode(), advance.getTrxAmt(false),
						advance.getAdminSeqNo(), advance.getCoverageSeqNo(), advance.getExplodeIndicator(),
						advance.getProductCode(), advance.getFiller(5), advance.getSystemDate(),
						advance.getHourAndMinute(), advance.getInterExternInd(), advance.getBatchCode(),
						advance.getSeqNo(), advance.getClientIdNo(), advance.getAdminPostNo(),
						advance.getOrigEffectiveDate(), advance.getRecordType(), advance.getActionInd(),
						advance.getHistoryProcessDate(), advance.getConfirmationIdInd(), advance.getConfirmationId(),
						advance.getPplusFutureUse(25), advance.getErrorArea(40), advance.getFundNumber(),
						advance.getFiller(38), advance.getTradePartnerIdNum(), advance.getClearinghouseName(),
						advance.getTradePartnerCntlNum(), advance.getClearinghouseCntlNum(),
						advance.getDistribCustAcctNum(), advance.getDistribTrxIdNum(), advance.getApplicationCntlNum(),
						advance.getPplusFutureUse(68), advance.getGeneratingTrxCode(), advance.getBillOptionCode(),
						advance.getPremBasisForAdvance(false), advance.getTotalPolicyAdvances(false),
						advance.getTotalPolicyRecoupments(false), advance.getCoverageQualifier(),
						advance.getTargetBasisForAdvance(false), advance.getMipBasisForAdvance(false),
						advance.getAdvanceBasis(false), advance.getCvgType(), advance.getCvgEffDte(),
						advance.getCvgAppSignDte(), advance.getCvgPlanCode(), advance.getCvgPiece(),
						advance.getFiller(11));
			}
		}
	}

	private List<Advance> buildAdvanceList(List<AatrxModel> aatrxModelList) {
		List<Advance> advanceList = new ArrayList<Advance>();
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
			advance.setSystemSourceCode(aatrxModel.getSystemSorceCode());
			advance.setReversalCode(aatrxModel.getReversalCode());
			if (aatrxModel.getTrxAmount() != null)
				advance.setTrxAmt(aatrxModel.getTrxAmount().toString());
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
			advance.setPremBasisForAdvance(aatrxModel.getPremBasicForAdvance().toString());
			advance.setCoverageQualifier(aatrxModel.getCoverageQualifier());
			advance.setTargetBasisForAdvance(aatrxModel.getTargetBasicForAdvance().toString());
			advance.setMipBasisForAdvance(aatrxModel.getMipBasicForAdvance().toString());
			advance.setAdvanceBasis(aatrxModel.getAdvanceBasic().toString());

			advance.setFundNumber(aatrxModel.getFundNumber());
			advance.setConfirmationIdInd(aatrxModel.getConfirmationIdInd());
			advance.setConfirmationId(aatrxModel.getConfirmationId());

			advanceList.add(advance);
		}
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

	private Object callGetter(Object obj, String fieldName) {
		try {
			PropertyDescriptor pd = new PropertyDescriptor(fieldName, obj.getClass());
			return pd.getReadMethod().invoke(obj);
		} catch (IntrospectionException | IllegalAccessException | IllegalArgumentException
				| InvocationTargetException e) {
			e.printStackTrace();
		}
		return null;
	}

	private void buildRow(String... row) {
		String columnDelim = "";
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
	
	private boolean validate() {
		boolean isErrorExist = false;
		Set<String> startingPolNumSet = new HashSet<String>();
		Set<String> polNumSet = new HashSet<String>();
		for (int index = 1; index <= 10; index++) {
			String polNum = (String) callGetter(this, "policyNumber" + index);
			String startingPolNum = (String) callGetter(this, "startingPolicyNumber" + index);
			Long totalPolicies = (Long) callGetter(this, "timesToReplicate" + index);

			if ((polNum == null || polNum.trim().length() == 0)
					&& (startingPolNum == null || startingPolNum.trim().length() == 0) && totalPolicies == 0) {
				if (anyOfNextRowsFilled(index)) {
					FacesUtils.addErrorMessage("volRep", errorUtil.getMessage("blank_row"));
					isErrorExist = true;
				}
				break;
			} else if (!allFilled(polNum, startingPolNum, totalPolicies)) {
				FacesUtils.addErrorMessage("volRep", errorUtil.getMessage("all_fields_required_in_row"));
				isErrorExist = true;
				break;
			}
			
			if (polNum.trim().equalsIgnoreCase(startingPolNum.trim())) {
				FacesUtils.addErrorMessage("volRep", errorUtil.getMessage("starting_pol_num_and_pol_num_same"));
				isErrorExist = true;
				break;
			}
			
			if (polNumSet.contains(startingPolNum.trim().toUpperCase())) {
				FacesUtils.addErrorMessage("volRep", errorUtil.getMessage("starting_pol_num_and_pol_num_same"));
				isErrorExist = true;
				break;
			}
			
			if (startingPolNumSet.contains(polNum.trim().toUpperCase())) {
				FacesUtils.addErrorMessage("volRep", errorUtil.getMessage("starting_pol_num_and_pol_num_same"));
				isErrorExist = true;
				break;
			}
			
			int lengthOfStr =  Integer.valueOf(startingPolNum.length());
			int newPolNumLength = String.valueOf(totalPolicies).length() + lengthOfStr;
			if (newPolNumLength > 15) {
				FacesUtils.addErrorMessage("volRep", errorUtil.getMessage("starting_policy_exceed_for"));
				isErrorExist = true;
				break;
			}
			
			if (startingPolNumSet.contains(startingPolNum.trim().toUpperCase())) {
				FacesUtils.addErrorMessage("volRep", errorUtil.getMessage("duplicate_starting_policy"));
				isErrorExist = true;
				break;
			} else
				startingPolNumSet.add(startingPolNum.trim().toUpperCase());
			
			polNumSet.add(polNum.trim().toUpperCase());
		}
		
		return isErrorExist;
	}

	private boolean allFilled(String polNum, String startingPolNum, Long timeToReplicate) {
		boolean polNumFilled = false;
		boolean startingPolNumFilled = false;
		boolean timeToReplicateFilled = false;
		
		if (polNum != null && polNum.trim().length() > 0)
			polNumFilled = true;
		
		if (startingPolNum != null && startingPolNum.trim().length() > 0)
			startingPolNumFilled = true;
		
		if (timeToReplicate != null && timeToReplicate > 0)
			timeToReplicateFilled = true;
		
		if (polNumFilled && startingPolNumFilled && timeToReplicateFilled)
			return true;
		
		return false;
	}

	public boolean anyOfNextRowsFilled(int startingIndex) {
		boolean rowFilled = false;
		for (int localIndex = startingIndex; localIndex <= 10; localIndex++) {
			String polNumNext = (String) callGetter(this, "policyNumber" + localIndex);
			String startingPolNumNext = (String) callGetter(this, "startingPolicyNumber" + localIndex);
			Long timeToReplicateNext = (Long) callGetter(this, "timesToReplicate" + localIndex);
			if ((polNumNext != null && polNumNext.trim().length() > 0)
					|| (startingPolNumNext != null && startingPolNumNext.trim().length() > 0)
					|| timeToReplicateNext > 0) {
				rowFilled = true;
				break;
			}
		}
		return rowFilled;
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button. Reset the page to its
	 * initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("VolumeReplicationProcessBackingBean");
		return "VOLREP";
	}

	public void reset() {
		setPolicyNumber1("");
		setStartingPolicyNumber1("");
		setTimesToReplicate1(null);
		setPolicyNumber2("");
		setStartingPolicyNumber2("");
		setTimesToReplicate2(null);
		setPolicyNumber3("");
		setStartingPolicyNumber3("");
		setTimesToReplicate3(null);
		setPolicyNumber4("");
		setStartingPolicyNumber4("");
		setTimesToReplicate4(null);
		setPolicyNumber5("");
		setStartingPolicyNumber5("");
		setTimesToReplicate5(null);
		setPolicyNumber6("");
		setStartingPolicyNumber6("");
		setTimesToReplicate6(null);
		setPolicyNumber7("");
		setStartingPolicyNumber7("");
		setTimesToReplicate7(null);
		setPolicyNumber8("");
		setStartingPolicyNumber8("");
		setTimesToReplicate8(null);
		setPolicyNumber9("");
		setStartingPolicyNumber9("");
		setTimesToReplicate9(null);
		setPolicyNumber10("");
		setStartingPolicyNumber10("");
		setTimesToReplicate10(null);
	}
}
