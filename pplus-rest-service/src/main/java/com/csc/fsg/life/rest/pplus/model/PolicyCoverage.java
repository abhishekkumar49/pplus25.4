package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;

/* Modifications: ENH1359 */

public class PolicyCoverage extends ResourceWrapper{

	private String policyNumber;
	private String companyCode;
	private String coveragePhase;
	private String coverageType;
	private String planCode;
	private String plan;
	private String status;
	private String duration;
	private String producerGroup;
	private String issueAge;
	private String targetPremium;
	private String residentState;
	private String issueCounty;
	private String specialClassCode;
	private String annualPremium;
	private Date lastChangedOn;
	private Date effectiveDate;
	private Date issueDate;
	private Date applicationDate;
	private Date hoReceivedDate;
	private Date statusDate;
	private String faceAmount;
	private String modalDeposit;
	private String nonStandardDeposit;
	private String issueState;
	private String policyDeliveryState;
	private String applicationSignedState;
	private String depositClassCode;
	private String lastChangedBy;
	private PolicyDepositAllocation policyDepositAllocation;
	private PolicyNonStandardDeposit policyNonStandardDeposit;
	private PolicySequence policySequence;
	
	
	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getCompanyCode() {
		return companyCode;
	}
	
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getCoveragePhase() {
		return coveragePhase;
	}
	
	public void setCoveragePhase(String coveragePhase) {
		this.coveragePhase = coveragePhase;
	}
	
	public String getCoverageType() {
		return coverageType;
	}
	
	public void setCoverageType(String coverageType) {
		this.coverageType = coverageType;
	}
	
	public String getPlanCode() {
		return planCode;
	}
	
	public void setPlanCode(String planCode) {
		this.planCode = planCode;
	}
	
	public String getPlan() {
		return plan;
	}
	
	public void setPlan(String plan) {
		this.plan = plan;
	}
	
	public String getStatus() {
		return status;
	}
	
	public void setStatus(String status) {
		this.status = status;
	}
	
	public String getDuration() {
		return duration;
	}
	
	public void setDuration(String duration) {
		this.duration = duration;
	}
	
	public String getProducerGroup() {
		return producerGroup;
	}
	
	public void setProducerGroup(String producerGroup) {
		this.producerGroup = producerGroup;
	}
	
	public String getIssueAge() {
		return issueAge;
	}
	
	public void setIssueAge(String issueAge) {
		this.issueAge = issueAge;
	}
	
	public String getTargetPremium() {
		return targetPremium;
	}
	
	public void setTargetPremium(String targetPremium) {
		this.targetPremium = targetPremium;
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

	public String getSpecialClassCode() {
		return specialClassCode;
	}
	
	public void setSpecialClassCode(String specialClassCode) {
		this.specialClassCode = specialClassCode;
	}
	
	public String getAnnualPremium() {
		return annualPremium;
	}
	
	public void setAnnualPremium(String annualPremium) {
		this.annualPremium = annualPremium;
	}
	
	public Date getLastChangedOn() {
		return lastChangedOn;
	}
	
	public void setLastChangedOn(Date lastChangedOn) {
		this.lastChangedOn = lastChangedOn;
	}
	
	public Date getEffectiveDate() {
		return effectiveDate;
	}
	
	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}
	
	public Date getIssueDate() {
		return issueDate;
	}
	
	public void setIssueDate(Date issueDate) {
		this.issueDate = issueDate;
	}
	
	public Date getApplicationDate() {
		return applicationDate;
	}
	
	public void setApplicationDate(Date applicationDate) {
		this.applicationDate = applicationDate;
	}
	
	public Date getHoReceivedDate() {
		return hoReceivedDate;
	}
	
	public void setHoReceivedDate(Date hoReceivedDate) {
		this.hoReceivedDate = hoReceivedDate;
	}
	
	public Date getStatusDate() {
		return statusDate;
	}
	
	public void setStatusDate(Date statusDate) {
		this.statusDate = statusDate;
	}
	
	public String getFaceAmount() {
		return faceAmount;
	}
	
	public void setFaceAmount(String faceAmount) {
		this.faceAmount = faceAmount;
	}
	
	public String getModalDeposit() {
		return modalDeposit;
	}
	
	public void setModalDeposit(String modalDeposit) {
		this.modalDeposit = modalDeposit;
	}
	
	public String getNonStandardDeposit() {
		return nonStandardDeposit;
	}
	
	public void setNonStandardDeposit(String nonStandardDeposit) {
		this.nonStandardDeposit = nonStandardDeposit;
	}
	
	public String getIssueState() {
		return issueState;
	}
	
	public void setIssueState(String issueState) {
		this.issueState = issueState;
	}
	
	public String getPolicyDeliveryState() {
		return policyDeliveryState;
	}
	
	public void setPolicyDeliveryState(String policyDeliveryState) {
		this.policyDeliveryState = policyDeliveryState;
	}
	
	public String getApplicationSignedState() {
		return applicationSignedState;
	}
	
	public void setApplicationSignedState(String applicationSignedState) {
		this.applicationSignedState = applicationSignedState;
	}
	
	public String getDepositClassCode() {
		return depositClassCode;
	}
	
	public void setDepositClassCode(String depositClassCode) {
		this.depositClassCode = depositClassCode;
	}
	
	public String getLastChangedBy() {
		return lastChangedBy;
	}
	
	public void setLastChangedBy(String lastChangedBy) {
		this.lastChangedBy = lastChangedBy;
	}
	
	public PolicyDepositAllocation getPolicyDepositAllocation() {
		return policyDepositAllocation;
	}

	public void setPolicyDepositAllocation(PolicyDepositAllocation policyDepositAllocation) {
		this.policyDepositAllocation = policyDepositAllocation;
	}
	
	public PolicyNonStandardDeposit getPolicyNonStandardDeposit() {
		return policyNonStandardDeposit;
	}

	public void setPolicyNonStandardDeposit(PolicyNonStandardDeposit policyNonStandardDeposit) {
		this.policyNonStandardDeposit = policyNonStandardDeposit;
	}
	
	public PolicySequence getPolicySequence() {
		return policySequence;
	}

	public void setPolicySequence(PolicySequence policySequence) {
		this.policySequence = policySequence;
	}
}
