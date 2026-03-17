package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1332 */

public class ProducerDetailsRecord extends ResourceWrapper {
	private String companyCode;
	private String agentId;
	private String agentName;
	private String agentStatus;
	private String agencyName;
	private String agentUserArea1;
	private String agentNpn;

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

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getAgentStatus() {
		return agentStatus;
	}

	public void setAgentStatus(String agentStatus) {
		this.agentStatus = agentStatus;
	}

	public String getAgencyName() {
		return agencyName;
	}

	public void setAgencyName(String agencyName) {
		this.agencyName = agencyName;
	}

	public String getAgentUserArea1() {
		return agentUserArea1;
	}

	public void setAgentUserArea1(String agentUserArea1) {
		this.agentUserArea1 = agentUserArea1;
	}

	public String getAgentNpn() {
		return agentNpn;
	}

	public void setAgentNpn(String agentNpn) {
		this.agentNpn = agentNpn;
	}

}
