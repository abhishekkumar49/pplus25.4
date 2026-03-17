package com.csc.fsg.life.webapp.export;

import com.csc.fsg.life.webapp.util.StringUtility;

public class CostOfInsurance extends CommonData {

	private String insuredLastName;
	private String policyStatus;
	private String totalPolicyRecoupments;
	private String coverageQualifier;
	private String cvgType;
	private String cvgEffDte;
	private String cvgAppSignDte;
	private String cvgPlanCode;
	private String cvgPiece;
	private String userArea1;
	private String userArea2;
	private String specialClassCode;
	private String premiumClassCode;
	private String commRteVarCdeA;
	private String commRteVarCdeB;
	private String commRteVarCdeC;
	private String totalPolicyCommissions;
	private String lastFinActivityDate;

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

	public String getTotalPolicyRecoupments(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(totalPolicyRecoupments, 9, 2, "0", formatForCSV);
	}

	public void setTotalPolicyRecoupments(String totalPolicyRecoupments) {
		this.totalPolicyRecoupments = totalPolicyRecoupments;
	}

	public String getCoverageQualifier() {
		return StringUtility.getLeftJustifiedString(coverageQualifier, 40);
	}

	public void setCoverageQualifier(String coverageQualifier) {
		this.coverageQualifier = coverageQualifier;
	}

	public String getCvgType() {
		return StringUtility.getLeftJustifiedString(cvgType, 2);
	}

	public void setCvgType(String cvgType) {
		this.cvgType = cvgType;
	}

	public String getCvgEffDte() {
		return StringUtility.getLeftJustifiedString(cvgEffDte, 8);
	}

	public void setCvgEffDte(String cvgEffDte) {
		this.cvgEffDte = cvgEffDte;
	}

	public String getCvgAppSignDte() {
		return StringUtility.getLeftJustifiedString(cvgAppSignDte, 8);
	}

	public void setCvgAppSignDte(String cvgAppSignDte) {
		this.cvgAppSignDte = cvgAppSignDte;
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

	public String getCommRteVarCdeA() {
		return StringUtility.getLeftJustifiedString(commRteVarCdeA, 2);
	}

	public void setCommRteVarCdeA(String commRteVarCdeA) {
		this.commRteVarCdeA = commRteVarCdeA;
	}

	public String getCommRteVarCdeB() {
		return StringUtility.getLeftJustifiedString(commRteVarCdeB, 2);
	}

	public void setCommRteVarCdeB(String commRteVarCdeB) {
		this.commRteVarCdeB = commRteVarCdeB;
	}

	public String getCommRteVarCdeC() {
		return StringUtility.getLeftJustifiedString(commRteVarCdeC, 2);
	}

	public void setCommRteVarCdeC(String commRteVarCdeC) {
		this.commRteVarCdeC = commRteVarCdeC;
	}

	public String getTotalPolicyCommissions(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(totalPolicyCommissions, 9, 2, "0", formatForCSV);
	}

	public void setTotalPolicyCommissions(String totalPolicyCommissions) {
		this.totalPolicyCommissions = totalPolicyCommissions;
	}

	public String getLastFinActivityDate() {
		return StringUtility.getLeftJustifiedString(lastFinActivityDate, 8, "0");
	}

	public void setLastFinActivityDate(String lastFinActivityDate) {
		this.lastFinActivityDate = lastFinActivityDate;
	}
}
