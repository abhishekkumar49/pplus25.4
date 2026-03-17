package com.csc.fsg.life.rest.pplus.model;


import java.util.Date;
import java.util.List;

/* Modifications: ENH1371*/

public class ProducerAgreementBillingInfo extends  ResourceWrapper {
	private String agentProfile;
	private String hierarchyLevel;
	private String contractTypeCode;
	private Date effectiveDate;
	
	// Advisor Billing Ability Information
	private List<AgreementAdvisorBillingAbilityInfo> agreementAdvisorBillingAbilityInfo;
	
	private List<AgreementRiaBillingGroup> agreementRiaBillingGroup;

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

	public List<AgreementAdvisorBillingAbilityInfo> getAgreementAdvisorBillingAbilityInfo() {
		return agreementAdvisorBillingAbilityInfo;
	}

	public void setAgreementAdvisorBillingAbilityInfo(
			List<AgreementAdvisorBillingAbilityInfo> agreementAdvisorBillingAbilityInfo) {
		this.agreementAdvisorBillingAbilityInfo = agreementAdvisorBillingAbilityInfo;
	}

	public List<AgreementRiaBillingGroup> getAgreementRiaBillingGroup() {
		return agreementRiaBillingGroup;
	}

	public void setAgreementRiaBillingGroup(List<AgreementRiaBillingGroup> agreementRiaBillingGroup) {
		this.agreementRiaBillingGroup = agreementRiaBillingGroup;
	}
}

