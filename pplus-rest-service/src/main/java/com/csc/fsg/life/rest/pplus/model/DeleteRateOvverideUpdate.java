package com.csc.fsg.life.rest.pplus.model;

import java.util.List;

public class DeleteRateOvverideUpdate {

	private String hierarchyLevel;
	private String contractTypeCode;
	private String effectiveDate;
	private String agentProfile;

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

	public String getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public String getAgentProfile() {
		return agentProfile;
	}

	public void setAgentProfile(String agentProfile) {
		this.agentProfile = agentProfile;
	}

	// Delete Rate Override Fields
	private List<DeleteRateOverrideInfo> deleteRateOvverideInfo;

	public List<DeleteRateOverrideInfo> getDeleteRateOvverideInfo() {
		return deleteRateOvverideInfo;
	}

	public void setDeleteRateOvverideInfo(List<DeleteRateOverrideInfo> deleteRateOvverideInfo) {
		this.deleteRateOvverideInfo = deleteRateOvverideInfo;
	}

}
