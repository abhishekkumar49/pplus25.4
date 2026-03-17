package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;

/* Modifications: ENH1359 */

public class PolicyCaseInformation {

	private String caseIsBilled;
	private String adminClassCode;
	private String originalSigningAgent;
	private String caseName;
	private String caseIdentifier;
	private String adminProductCode;
	private Date caseEffectiveDate;
	private String adminSeriesCode;
	private String groupFirstPolicyEntered;

	public String getCaseIsBilled() {
		return caseIsBilled;
	}

	public void setCaseIsBilled(String caseIsBilled) {
		this.caseIsBilled = caseIsBilled;
	}

	public String getAdminClassCode() {
		return adminClassCode;
	}

	public void setAdminClassCode(String adminClassCode) {
		this.adminClassCode = adminClassCode;
	}

	public String getOriginalSigningAgent() {
		return originalSigningAgent;
	}

	public void setOriginalSigningAgent(String originalSigningAgent) {
		this.originalSigningAgent = originalSigningAgent;
	}

	public String getCaseName() {
		return caseName;
	}

	public void setCaseName(String caseName) {
		this.caseName = caseName;
	}

	public String getCaseIdentifier() {
		return caseIdentifier;
	}

	public void setCaseIdentifier(String caseIdentifier) {
		this.caseIdentifier = caseIdentifier;
	}

	public String getAdminProductCode() {
		return adminProductCode;
	}

	public void setAdminProductCode(String adminProductCode) {
		this.adminProductCode = adminProductCode;
	}

	public Date getCaseEffectiveDate() {
		return caseEffectiveDate;
	}

	public void setCaseEffectiveDate(Date caseEffectiveDate) {
		this.caseEffectiveDate = caseEffectiveDate;
	}

	public String getAdminSeriesCode() {
		return adminSeriesCode;
	}

	public void setAdminSeriesCode(String adminSeriesCode) {
		this.adminSeriesCode = adminSeriesCode;
	}

	public String getGroupFirstPolicyEntered() {
		return groupFirstPolicyEntered;
	}

	public void setGroupFirstPolicyEntered(String groupFirstPolicyEntered) {
		this.groupFirstPolicyEntered = groupFirstPolicyEntered;
	}
}
