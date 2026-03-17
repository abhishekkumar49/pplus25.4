package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1359 */

public class PolicyGeneralInfoAddInput {

	private String productCode1;
	private String planCode;
	private String lineOfBusinessCode;
	private Long issueAge;
	private String issueState;
	private String gender;
	private String replacementType;
	private String residentState;
	private String issueCounty;
	private Long noOfLives;
	private String applicationSignedState;
	private String policyDeliveryState;
	private String teamId;
	
	public String getProductCode1() {
		return productCode1;
	}

	public void setProductCode1(String productCode1) {
		this.productCode1 = productCode1;
	}

	public String getPlanCode() {
		return planCode;
	}

	public void setPlanCode(String planCode) {
		this.planCode = planCode;
	}

	public String getLineOfBusinessCode() {
		return lineOfBusinessCode;
	}

	public void setLineOfBusinessCode(String lineOfBusinessCode) {
		this.lineOfBusinessCode = lineOfBusinessCode;
	}

	public Long getIssueAge() {
		return issueAge;
	}

	public void setIssueAge(Long issueAge) {
		this.issueAge = issueAge;
	}

	public String getIssueState() {
		return issueState;
	}

	public void setIssueState(String issueState) {
		this.issueState = issueState;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getReplacementType() {
		return replacementType;
	}

	public void setReplacementType(String replacementType) {
		this.replacementType = replacementType;
	}

	public String getResidentState() {
		return residentState;
	}

	public void setResidentState(String residentState) {
		this.residentState = residentState;
	}

	public String getIssueCounty() {
		return issueCounty;
	}

	public void setIssueCounty(String issueCounty) {
		this.issueCounty = issueCounty;
	}

	public Long getNoOfLives() {
		return noOfLives;
	}

	public void setNoOfLives(Long noOfLives) {
		this.noOfLives = noOfLives;
	}

	public String getApplicationSignedState() {
		return applicationSignedState;
	}

	public void setApplicationSignedState(String applicationSignedState) {
		this.applicationSignedState = applicationSignedState;
	}

	public String getPolicyDeliveryState() {
		return policyDeliveryState;
	}

	public void setPolicyDeliveryState(String policyDeliveryState) {
		this.policyDeliveryState = policyDeliveryState;
	}

	public String getTeamId() {
		return teamId;
	}

	public void setTeamId(String teamId) {
		this.teamId = teamId;
	}
}
