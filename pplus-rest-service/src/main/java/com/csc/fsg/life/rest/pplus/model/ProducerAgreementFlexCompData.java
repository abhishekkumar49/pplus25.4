package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;
import java.util.List;

/* Modifications: ENH1371*/

public class ProducerAgreementFlexCompData extends ResourceWrapper {
	private String agentProfile;
	private String hierarchyLevel;
	private String contractTypeCode;
	private Date effectiveDate;
	
	// FlexComp Data
	private List<AgreementFlexCompData> agreementFlexCompData;

	public List<AgreementFlexCompData> getAgreementFlexCompData() {
		return agreementFlexCompData;
	}

	public void setAgreementFlexCompData(List<AgreementFlexCompData> agreementFlexCompDataList) {
		this.agreementFlexCompData = agreementFlexCompDataList;
	}

	public String getAgentProfile() {
		return agentProfile;
	}

	public void setAgentProfile(String agentProfile) {
		this.agentProfile = agentProfile;
	}

	public String getHierarchyLevel() {
		return hierarchyLevel;
	}

	public void setHierarchyLevel(String hierarchyLevel) {
		this.hierarchyLevel = hierarchyLevel;
	}

	public String getContractTypeCode() {
		return contractTypeCode;
	}

	public void setContractTypeCode(String contractTypeCode) {
		this.contractTypeCode = contractTypeCode;
	}

	public Date getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}
}
