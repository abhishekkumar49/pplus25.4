package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1359 */

public class PolicyDatesAddInput {

	private String policyEffectiveDate;
	private String policyIssueDate;
	private String policyStatus;
	private String applicationSignedDate;
	private String underwritingStatus;
	private String underwritingAcceptanceDate;
	private String insuredDateOfBirth;
	private String depositsPaidToDate;
	private String hoReceivedDate;
	private String lastChgOperator;
	private String processDate;
	
	public void setPolicyEffectiveDate(String policyEffectiveDate) {
		this.policyEffectiveDate = policyEffectiveDate;
	}

	public String getPolicyEffectiveDate() {
		return policyEffectiveDate;
	}

	public void setPolicyIssueDate(String policyIssueDate) {
		this.policyIssueDate = policyIssueDate;
	}

	public String getPolicyIssueDate() {
		return policyIssueDate;
	}

	public void setPolicyStatus(String policyStatus) {
		this.policyStatus = policyStatus;
	}

	public String getPolicyStatus() {
		return policyStatus;
	}

	public void setApplicationSignedDate(String applicationSignedDate) {
		this.applicationSignedDate = applicationSignedDate;
	}

	public String getApplicationSignedDate() {
		return applicationSignedDate;
	}

	public void setUnderwritingStatus(String underwritingStatus) {
		this.underwritingStatus = underwritingStatus;
	}

	public String getUnderwritingStatus() {
		return underwritingStatus;
	}

	public void setUnderwritingAcceptanceDate(String underwritingAcceptanceDate) {
		this.underwritingAcceptanceDate = underwritingAcceptanceDate;
	}

	public String getUnderwritingAcceptanceDate() {
		return underwritingAcceptanceDate;
	}

	public void setInsuredDateOfBirth(String insuredDateOfBirth) {
		this.insuredDateOfBirth = insuredDateOfBirth;
	}

	public String getInsuredDateOfBirth() {
		return insuredDateOfBirth;
	}

	public void setDepositsPaidToDate(String depositsPaidToDate) {
		this.depositsPaidToDate = depositsPaidToDate;
	}

	public String getDepositsPaidToDate() {
		return depositsPaidToDate;
	}

	public void setHoReceivedDate(String hoReceivedDate) {
		this.hoReceivedDate = hoReceivedDate;
	}

	public String getHoReceivedDate() {
		return hoReceivedDate;
	}

	public String getLastChgOperator() {
		return lastChgOperator;
	}

	public void setLastChgOperator(String lastChgOperator) {
		this.lastChgOperator = lastChgOperator;
	}
	
	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	public String getProcessDate() {
		return processDate;
	}
}
