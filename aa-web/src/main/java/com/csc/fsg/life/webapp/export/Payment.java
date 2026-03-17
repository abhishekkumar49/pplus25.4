package com.csc.fsg.life.webapp.export;

import com.csc.fsg.life.webapp.util.StringUtility;

/* Modifications : PPLUSDEV-13571*/

public class Payment extends CommonData {

	private String cyclNo;
	private String insuredLastName;
	private String policyStatus;
	private String coverageQualifier;
	private String premiumCategory;
	private String commissionInd;
	private String multiplePaymtInd;
	private String ten35Indicator;
	private String initialPayInd;
	private String percentOverride;
	private String durationOver;
	private String durationAdj;
	private String surrenderedAmt;
	private String surrdByFileCD;
	private String userArea1;
	private String userArea2;
	private String trxDescription;
	private String percentOverInd;
	private String specialClassCode;
	private String premiumClassCode;
	private String sequenceCapInd;
	private String plan1stDepDate;
	private String premRateFactor;
	private String contraPremiumInd;
	private String commRteVarCodeA;
	private String commRteVarCodeB;
	private String commRteVarCodeC;
	private String specClassComCd;
	private String specClassComInd;
	private String specClassPrem;
	private String ratFactCommCode;
	private String ratFactCommInd;
	private String ratFactPremium;
	private String basisAmount;
	private String priorPaidtoDate;
	private String paidtoDate;
	private String nonStandardInd;
	private String retAgentID;
	private String retAgentPro;

	private String cvgType;
	private String cvgEffDate;
	private String cvgAppSignDate;
	private String cvgPlanCode;
	private String cvgPiece;

	private String flatExtraCommissionCode;
	private String flatExtraCommissionInd;
	private String flatExtraPremium;
	private String totalPolicyCommission;
	private String lastFinAcitivityDatae;
	private String premiumDuration;
	private String approverUserId;
	private String approvalDate;

	public String getCyclNo() {
		return cyclNo;
	}

	public void setCyclNo(String cyclNo) {
		this.cyclNo = cyclNo;
	}

	public String getInsuredLastName() {
		return StringUtility.getLeftJustifiedString(insuredLastName, 35);
	}

	public void setInsuredLastName(String insuredLastName) {
		this.insuredLastName = insuredLastName;
	}

	public String getPolicyStatus() {
		return StringUtility.getLeftJustifiedString(policyStatus, 1);
	}

	public void setPolicyStatus(String policyStatus) {
		this.policyStatus = policyStatus;
	}

	public String getCoverageQualifier() {
		return StringUtility.getLeftJustifiedString(coverageQualifier, 40);
	}

	public void setCoverageQualifier(String coverageQualifier) {
		this.coverageQualifier = coverageQualifier;
	}

	public String getPremiumCategory() {
		return StringUtility.getLeftJustifiedString(premiumCategory, 1);
	}

	public void setPremiumCategory(String premiumCategory) {
		this.premiumCategory = premiumCategory;
	}

	public String getCommissionInd() {
		return StringUtility.getLeftJustifiedString(commissionInd, 1);
	}

	public void setCommissionInd(String commissionInd) {
		this.commissionInd = commissionInd;
	}

	public String getMultiplePaymtInd() {
		multiplePaymtInd = "00";
		return multiplePaymtInd;
	}

	public void setMultiplePaymtInd(String multiplePaymtInd) {
		this.multiplePaymtInd = multiplePaymtInd;
	}

	public String getTen35Indicator() {
		return StringUtility.getLeftJustifiedString(ten35Indicator, 1);
	}

	public void setTen35Indicator(String ten35Indicator) {
		this.ten35Indicator = ten35Indicator;
	}

	public String getInitialPayInd() {
		return StringUtility.getLeftJustifiedString(initialPayInd, 1);
	}

	public void setInitialPayInd(String initialPayInd) {
		this.initialPayInd = initialPayInd;
	}

	public String getPercentOverride(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(percentOverride, 3, 2, "0", formatForCSV);
	}

	public void setPercentOverride(String percentOverride) {
		this.percentOverride = percentOverride;
	}

	public String getDurationOver() {
		return StringUtility.getDecimalAsJustifiedString(durationOver, 3, 0, "0", false);
	}

	public void setDurationOver(String durationOver) {
		this.durationOver = durationOver;
	}

	public String getDurationAdj() {
		return StringUtility.getDecimalAsJustifiedString(durationAdj, 3, 0, "0", false);
	}

	public void setDurationAdj(String durationAdj) {
		this.durationAdj = durationAdj;
	}

	public String getSurrenderedAmt(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(surrenderedAmt, 9, 2, "0", formatForCSV);
	}

	public void setSurrenderedAmt(String surrenderedAmt) {
		this.surrenderedAmt = surrenderedAmt;
	}

	public String getSurrdByFileCD() {
		return StringUtility.getDecimalAsJustifiedString(surrdByFileCD, 5, 0, "0", false);
	}

	public void setSurrdByFileCD(String surrdByFileCD) {
		this.surrdByFileCD = surrdByFileCD;
	}

	public String getUserArea1() {
		return StringUtility.getLeftJustifiedString(userArea1, 60);
	}

	public void setUserArea1(String userArea1) {
		this.userArea1 = userArea1;
	}

	public String getUserArea2() {
		return StringUtility.getLeftJustifiedString(userArea2, 60);
	}

	public void setUserArea2(String userArea2) {
		this.userArea2 = userArea2;
	}

	public String getTrxDescription() {
		return StringUtility.getLeftJustifiedString(trxDescription, 40);
	}

	public void setTrxDescription(String trxDescription) {
		this.trxDescription = trxDescription;
	}

	public String getPercentOverInd() {
		return StringUtility.getLeftJustifiedString(percentOverInd, 1);
	}

	public void setPercentOverInd(String percentOverInd) {
		this.percentOverInd = percentOverInd;
	}

	public String getSpecialClassCode() {
		return StringUtility.getLeftJustifiedString(specialClassCode, 2);
	}

	public void setSpecialClassCode(String specialClassCode) {
		this.specialClassCode = specialClassCode;
	}

	public String getPremiumClassCode() {
		return StringUtility.getLeftJustifiedString(premiumClassCode, 1);
	}

	public void setPremiumClassCode(String premiumClassCode) {
		this.premiumClassCode = premiumClassCode;
	}

	public String getSequenceCapInd() {
		return StringUtility.getLeftJustifiedString(sequenceCapInd, 1);
	}

	public void setSequenceCapInd(String sequenceCapInd) {
		this.sequenceCapInd = sequenceCapInd;
	}

	public String getPlan1stDepDate() {
		return StringUtility.getLeftJustifiedString(plan1stDepDate, 8);
	}

	public void setPlan1stDepDate(String plan1stDepDate) {
		this.plan1stDepDate = plan1stDepDate;
	}

	public String getPremRateFactor(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(premRateFactor, 2, 3, "0", formatForCSV);
	}

	public void setPremRateFactor(String premRateFactor) {
		this.premRateFactor = premRateFactor;
	}

	public String getContraPremiumInd() {
		return StringUtility.getLeftJustifiedString(contraPremiumInd, 1);
	}

	public void setContraPremiumInd(String contraPremiumInd) {
		this.contraPremiumInd = contraPremiumInd;
	}

	public String getCommRteVarCodeA() {
		return StringUtility.getLeftJustifiedString(commRteVarCodeA, 2);
	}

	public void setCommRteVarCodeA(String commRteVarCodeA) {
		this.commRteVarCodeA = commRteVarCodeA;
	}

	public String getCommRteVarCodeB() {
		return StringUtility.getLeftJustifiedString(commRteVarCodeB, 2);
	}

	public void setCommRteVarCodeB(String commRteVarCodeB) {
		this.commRteVarCodeB = commRteVarCodeB;
	}

	public String getCommRteVarCodeC() {
		return StringUtility.getLeftJustifiedString(commRteVarCodeC, 2);
	}

	public void setCommRteVarCodeC(String commRteVarCodeC) {
		this.commRteVarCodeC = commRteVarCodeC;
	}

	public String getSpecClassComCd() {
		return StringUtility.getLeftJustifiedString(specClassComCd, 1);
	}

	public void setSpecClassComCd(String specClassComCd) {
		this.specClassComCd = specClassComCd;
	}

	public String getSpecClassComInd() {
		return StringUtility.getLeftJustifiedString(specClassComInd, 1);
	}

	public void setSpecClassComInd(String specClassComInd) {
		this.specClassComInd = specClassComInd;
	}

	public String getSpecClassPrem() {
		return StringUtility.getDecimalAsJustifiedString(specClassPrem, 9, 2, "0", false);
	}

	public void setSpecClassPrem(String specClassPrem) {
		this.specClassPrem = specClassPrem;
	}

	public String getRatFactCommCode() {
		return StringUtility.getLeftJustifiedString(ratFactCommCode, 1);
	}

	public void setRatFactCommCode(String ratFactCommCode) {
		this.ratFactCommCode = ratFactCommCode;
	}

	public String getRatFactCommInd() {
		return StringUtility.getLeftJustifiedString(ratFactCommInd, 1);
	}

	public void setRatFactCommInd(String ratFactCommInd) {
		this.ratFactCommInd = ratFactCommInd;
	}

	public String getRatFactPremium() {
		return StringUtility.getDecimalAsJustifiedString(ratFactPremium, 9, 2, "0", false);
	}

	public void setRatFactPremium(String ratFactPremium) {
		this.ratFactPremium = ratFactPremium;
	}

	public String getBasisAmount(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(basisAmount, 9, 2, "0", formatForCSV);
	}

	public void setBasisAmount(String basisAmount) {
		this.basisAmount = basisAmount;
	}

	public String getPriorPaidtoDate() {
		return StringUtility.getLeftJustifiedString(priorPaidtoDate, 8);
	}

	public void setPriorPaidtoDate(String priorPaidtoDate) {
		this.priorPaidtoDate = priorPaidtoDate;
	}

	public String getPaidtoDate() {
		return StringUtility.getLeftJustifiedString(paidtoDate, 8);
	}

	public void setPaidtoDate(String paidtoDate) {
		this.paidtoDate = paidtoDate;
	}

	public String getNonStandardInd() {
		return StringUtility.getLeftJustifiedString(nonStandardInd, 1);
	}

	public void setNonStandardInd(String nonStandardInd) {
		this.nonStandardInd = nonStandardInd;
	}

	public String getRetAgentID() {
		return retAgentID;
	}

	public void setRetAgentID(String retAgentID) {
		this.retAgentID = retAgentID;
	}

	public String getRetAgentPro() {
		return retAgentPro;
	}

	public void setRetAgentPro(String retAgentPro) {
		this.retAgentPro = retAgentPro;
	}

	public String getCvgType() {
		return StringUtility.getLeftJustifiedString(cvgType, 2);
	}

	public void setCvgType(String cvgType) {
		this.cvgType = cvgType;
	}

	public String getCvgEffDate() {
		return StringUtility.getLeftJustifiedString(cvgEffDate, 8);
	}

	public void setCvgEffDate(String cvgEffDate) {
		this.cvgEffDate = cvgEffDate;
	}

	public String getCvgAppSignDate() {
		return StringUtility.getLeftJustifiedString(cvgAppSignDate, 8);
	}

	public void setCvgAppSignDate(String cvgAppSignDate) {
		this.cvgAppSignDate = cvgAppSignDate;
	}

	public String getCvgPlanCode() {
		return StringUtility.getLeftJustifiedString(cvgPlanCode, 6);
	}

	public void setCvgPlanCode(String cvgPlanCode) {
		this.cvgPlanCode = cvgPlanCode;
	}

	public String getCvgPiece() {
		return StringUtility.getLeftJustifiedString(cvgPiece, 1);
	}

	public void setCvgPiece(String cvgPiece) {
		this.cvgPiece = cvgPiece;
	}

	public String getFlatExtraCommissionCode() {
		return StringUtility.getLeftJustifiedString(flatExtraCommissionCode, 1);
	}

	public void setFlatExtraCommissionCode(String flatExtraCommissionCode) {
		this.flatExtraCommissionCode = flatExtraCommissionCode;
	}

	public String getFlatExtraCommissionInd() {
		return StringUtility.getLeftJustifiedString(flatExtraCommissionInd, 1);
	}

	public void setFlatExtraCommissionInd(String flatExtraCommissionInd) {
		this.flatExtraCommissionInd = flatExtraCommissionInd;
	}

	public String getFlatExtraPremium() {
		return StringUtility.getDecimalAsJustifiedString(flatExtraPremium, 9, 2, "0", false);
	}

	public void setFlatExtraPremium(String flatExtraPremium) {
		this.flatExtraPremium = flatExtraPremium;
	}

	public String getTotalPolicyCommission() {
		return StringUtility.getDecimalAsJustifiedString(totalPolicyCommission, 9, 2, "0", false);
	}

	public void setTotalPolicyCommission(String totalPolicyCommission) {
		this.totalPolicyCommission = totalPolicyCommission;
	}

	public String getLastFinAcitivityDatae() {
		/*return StringUtility.getLeftJustifiedString(lastFinAcitivityDatae, 8);*/
		return StringUtility.getDecimalAsJustifiedString(lastFinAcitivityDatae, 8, 0, "0", false);
	}

	public void setLastFinAcitivityDatae(String lastFinAcitivityDatae) {
		this.lastFinAcitivityDatae = lastFinAcitivityDatae;
	}

	public String getPremiumDuration() {
		return StringUtility.getLeftJustifiedString(premiumDuration, 1);
	}

	public void setPremiumDuration(String premiumDuration) {
		this.premiumDuration = premiumDuration;
	}

	public String getApproverUserId() {
		return StringUtility.getLeftJustifiedString(approverUserId, 1);
	}

	public void setApproverUserId(String approverUserId) {
		this.approverUserId = approverUserId;
	}

	public String getApprovalDate() {
		return StringUtility.getLeftJustifiedString(approvalDate, 1);
	}

	public void setApprovalDate(String approvalDate) {
		this.approvalDate = approvalDate;
	}

	public String getPercentOverride() {
		return StringUtility.getDecimalAsJustifiedString(surrenderedAmt, 9, 2, "0", false);
	}
}
