package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1359 */

public class PolicyGroupInput {

	private String policy;
	private String insuredName;
	private String planCode;
	private Double premium;
	private String statutoryCompany;
	
	
	public String getPolicy() {
		return policy;
	}

	public void setPolicy(String policy) {
		this.policy = policy;
	}
	
	public String getInsuredName() {
		return insuredName;
	}

	public void setInsuredName(String insuredName) {
		this.insuredName = insuredName;
	}
	
	public String getPlanCode() {
		return planCode;
	}

	public void setPlanCode(String planCode) {
		this.planCode = planCode;
	}
	
	
	public Double getPremium() {
		return premium;
	}

	public void setPremium(Double premium) {
		this.premium = premium;
	}
	
	public void setStatutoryCompany(String statutoryCompany) {
		this.statutoryCompany = statutoryCompany;
	}
	
	public String getStatutoryCompany() {
		return statutoryCompany;
	}

}
