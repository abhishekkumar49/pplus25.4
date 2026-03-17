package com.csc.fsg.life.rest.pplus.model;

import java.util.List;

/* Modifications: ENH1299, ENH1332 */

public class AgentValidationResource extends ResourceWrapper {
	
	private String errorWarningProcessInd;
	private String policyNumber;
	private List<AgentValidationOutputData> agentsValidatingOutputDataModelList;
	
	public String getPolicyNumber() {
		return policyNumber;
	}
	
	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}
	
	public String getErrorWarningProcessInd() {
		return errorWarningProcessInd;
	}
	
	public void setErrorWarningProcessInd(String errorWarningProcessInd) {
		this.errorWarningProcessInd = errorWarningProcessInd;
	}
	
	public List<AgentValidationOutputData> getAgentsValidatingOutputDataModelList() {
		return agentsValidatingOutputDataModelList;
	}
	
	public void setAgentsValidatingOutputDataModelList(
			List<AgentValidationOutputData> agentsValidatingOutputDataModelList) {
		this.agentsValidatingOutputDataModelList = agentsValidatingOutputDataModelList;
	}
}
