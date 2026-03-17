package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1332 */

public class PotentialCompensationResource extends ResourceWrapper {
	
	private String companyCode;
	private String agentId;
	private String timeStamp;
	private String mprPodEligibility;
	private String podExclusion;
	private String eftStatus;
	private String paymentMethod;
	private Long podOccurrences;
	private Double pendGrossComp;
	private Double currentGrossComp;
	private Double outstandingPodAmt;
	private Double miscDeductionAmt;
	private Double deferredComp;
	private Double deficitAcctPayoff;
	private Double assignmentsAmt;
	private Double podPctAllowed;
	private Double minimumPodAmt;
	private Double maximumPodAmt;
	private Double netPodAvail;
	private Long numRequestAllowed;
	private Double podRequest;
	
	public String getCompanyCode() {
		return companyCode;
	}
	
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	
	public String getAgentId() {
		return agentId;
	}
	
	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}
	
	public String getTimeStamp() {
		return timeStamp;
	}
	
	public void setTimeStamp(String timeStamp) {
		this.timeStamp = timeStamp;
	}
	
	public String getMprPodEligibility() {
		return mprPodEligibility;
	}

	public void setMprPodEligibility(String mprPodEligibility) {
		this.mprPodEligibility = mprPodEligibility;
	}

	public String getPodExclusion() {
		return podExclusion;
	}

	public void setPodExclusion(String podExclusion) {
		this.podExclusion = podExclusion;
	}

	public String getEftStatus() {
		return eftStatus;
	}

	public void setEftStatus(String eftStatus) {
		this.eftStatus = eftStatus;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public Long getPodOccurrences() {
		return podOccurrences;
	}

	public void setPodOccurrences(Long podOccurrences) {
		this.podOccurrences = podOccurrences;
	}

	public Double getPendGrossComp() {
		return pendGrossComp;
	}

	public void setPendGrossComp(Double pendGrossComp) {
		this.pendGrossComp = pendGrossComp;
	}

	public Double getCurrentGrossComp() {
		return currentGrossComp;
	}

	public void setCurrentGrossComp(Double currentGrossComp) {
		this.currentGrossComp = currentGrossComp;
	}

	public Double getOutstandingPodAmt() {
		return outstandingPodAmt;
	}

	public void setOutstandingPodAmt(Double outstandingPodAmt) {
		this.outstandingPodAmt = outstandingPodAmt;
	}

	public Double getMiscDeductionAmt() {
		return miscDeductionAmt;
	}

	public void setMiscDeductionAmt(Double miscDeductionAmt) {
		this.miscDeductionAmt = miscDeductionAmt;
	}

	public Double getDeferredComp() {
		return deferredComp;
	}

	public void setDeferredComp(Double deferredComp) {
		this.deferredComp = deferredComp;
	}

	public Double getDeficitAcctPayoff() {
		return deficitAcctPayoff;
	}

	public void setDeficitAcctPayoff(Double deficitAcctPayoff) {
		this.deficitAcctPayoff = deficitAcctPayoff;
	}

	public Double getAssignmentsAmt() {
		return assignmentsAmt;
	}

	public void setAssignmentsAmt(Double assignmentsAmt) {
		this.assignmentsAmt = assignmentsAmt;
	}

	public Double getPodPctAllowed() {
		return podPctAllowed;
	}

	public void setPodPctAllowed(Double podPctAllowed) {
		this.podPctAllowed = podPctAllowed;
	}

	public Double getMinimumPodAmt() {
		return minimumPodAmt;
	}

	public void setMinimumPodAmt(Double minimumPodAmt) {
		this.minimumPodAmt = minimumPodAmt;
	}

	public Double getMaximumPodAmt() {
		return maximumPodAmt;
	}

	public void setMaximumPodAmt(Double maximumPodAmt) {
		this.maximumPodAmt = maximumPodAmt;
	}

	public Double getNetPodAvail() {
		return netPodAvail;
	}

	public void setNetPodAvail(Double netPodAvail) {
		this.netPodAvail = netPodAvail;
	}

	public Long getNumRequestAllowed() {
		return numRequestAllowed;
	}

	public void setNumRequestAllowed(Long numRequestAllowed) {
		this.numRequestAllowed = numRequestAllowed;
	}

	public Double getPodRequest() {
		return podRequest;
	}

	public void setPodRequest(Double podRequest) {
		this.podRequest = podRequest;
	}
}
