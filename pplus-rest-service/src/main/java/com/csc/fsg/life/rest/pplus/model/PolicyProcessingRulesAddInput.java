package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1359 */

public class PolicyProcessingRulesAddInput {

	private String netCommissionQualifiedInd;
	private String advanceEligible;
	private String commissionOptionCode;
	
	public String getAdvanceEligible() {
		return advanceEligible;
	}

	public void setAdvanceEligible(String advanceEligible) {
		this.advanceEligible = advanceEligible;
	}
	
	public String getNetCommissionQualifiedInd() {
		return netCommissionQualifiedInd;
	}

	public void setNetCommissionQualifiedInd(String netCommissionQualifiedInd) {
		this.netCommissionQualifiedInd = netCommissionQualifiedInd;
	}
	
	public String getCommissionOptionCode() {
		return commissionOptionCode;
	}

	public void setCommissionOptionCode(String commissionOptionCode) {
		this.commissionOptionCode = commissionOptionCode;
	}
}
