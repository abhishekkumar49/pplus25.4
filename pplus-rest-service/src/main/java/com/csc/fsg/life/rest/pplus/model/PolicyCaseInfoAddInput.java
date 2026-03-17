package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1359 */

public class PolicyCaseInfoAddInput {

	private String adminClassCode;
	private String originalSigningAgent;
	private String caseName;
	private String caseIdentifier;
	private String caseEffectiveDate;
	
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

	public String getCaseEffectiveDate() {
		return caseEffectiveDate;
	}

	public void setCaseEffectiveDate(String caseEffectiveDate) {
		this.caseEffectiveDate = caseEffectiveDate;
	}

}
