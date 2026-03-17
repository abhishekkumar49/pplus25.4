package com.csc.fsg.life.webapp.export;

import com.csc.fsg.life.webapp.util.StringUtility;

public class PolicyTermination extends CommonData {

	private String insuredLastName;
	private String policyStatus;
	private String ten35Indicator;
	private String freeWithdrawAmt;
	private String processAmount;
	private String userArea1;
	private String userArea2;
	private String totalPolicyCommisions;
	private String totalPolicyRecoupments;
	private String lastFinActivityDate;
	private String pcrStatusDate;
	private String chrgbkMethod;
	private String chrgbkHistMode;
	private String lastSurrdProcessDate;
	private String lastSurrdFileCode;
	private String lastSurrdPremium;
	private String auxiliaryTrxInd;
	private String underwritingStatusCode;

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

	public String getTen35Indicator() {
		return StringUtility.getLeftJustifiedString(ten35Indicator, 1);
	}

	public void setTen35Indicator(String ten35Indicator) {
		this.ten35Indicator = ten35Indicator;
	}

	public String getFreeWithdrawAmt(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(freeWithdrawAmt, 9, 2, "0", formatForCSV);
	}

	public void setFreeWithdrawAmt(String freeWithdrawAmt) {
		this.freeWithdrawAmt = freeWithdrawAmt;
	}

	public String getProcessAmount(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(processAmount, 9, 2, "0", formatForCSV);
	}

	public void setProcessAmount(String processAmount) {
		this.processAmount = processAmount;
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

	public String getTotalPolicyCommisions(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(totalPolicyCommisions, 9, 2, "0", formatForCSV);
	}

	public void setTotalPolicyCommisions(String totalPolicyCommisions) {
		this.totalPolicyCommisions = totalPolicyCommisions;
	}

	public String getTotalPolicyRecoupments(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(totalPolicyRecoupments, 9, 2, "0", formatForCSV);
	}

	public void setTotalPolicyRecoupments(String totalPolicyRecoupments) {
		this.totalPolicyRecoupments = totalPolicyRecoupments;
	}

	public String getLastFinActivityDate() {
		return StringUtility.getLeftJustifiedString(lastFinActivityDate, 8, "0");
	}

	public void setLastFinActivityDate(String lastFinActivityDate) {
		this.lastFinActivityDate = lastFinActivityDate;
	}

	public String getPcrStatusDate() {
		return StringUtility.getLeftJustifiedString(pcrStatusDate, 8, "0");
	}

	public void setPcrStatusDate(String pcrStatusDate) {
		this.pcrStatusDate = pcrStatusDate;
	}

	public String getChrgbkMethod() {
		return StringUtility.getLeftJustifiedString(chrgbkMethod, 1);
	}

	public void setChrgbkMethod(String chrgbkMethod) {
		this.chrgbkMethod = chrgbkMethod;
	}
	
	public String getChrgbkHistMode() {
		return StringUtility.getLeftJustifiedString(chrgbkHistMode, 1);
	}

	public void setChrgbkHistMode(String chrgbkHistMode) {
		this.chrgbkHistMode = chrgbkHistMode;
	}

	public String getLastSurrdProcessDate() {
		return StringUtility.getLeftJustifiedString(lastSurrdProcessDate, 8, "0");
	}

	public void setLastSurrdProcessDate(String lastSurrdProcessDate) {
		this.lastSurrdProcessDate = lastSurrdProcessDate;
	}

	public String getLastSurrdFileCode() {
		return StringUtility.getLeftJustifiedString(lastSurrdFileCode, 5, "0");
	}

	public void setLastSurrdFileCode(String lastSurrdFileCode) {
		this.lastSurrdFileCode = lastSurrdFileCode;
	}

	public String getLastSurrdPremium(boolean formatForCSV) {
		return StringUtility.getDecimalAsJustifiedString(lastSurrdPremium, 9, 2, "0", formatForCSV);
	}

	public void setLastSurrdPremium(String lastSurrdPremium) {
		this.lastSurrdPremium = lastSurrdPremium;
	}

	public String getAuxiliaryTrxInd() {
		return StringUtility.getLeftJustifiedString(auxiliaryTrxInd, 1);
	}

	public void setAuxiliaryTrxInd(String auxiliaryTrxInd) {
		this.auxiliaryTrxInd = auxiliaryTrxInd;
	}

	public String getUnderwritingStatusCode() {
		return StringUtility.getLeftJustifiedString(underwritingStatusCode, 2);
	}

	public void setUnderwritingStatusCode(String underwritingStatusCode) {
		this.underwritingStatusCode = underwritingStatusCode;
	}
}
