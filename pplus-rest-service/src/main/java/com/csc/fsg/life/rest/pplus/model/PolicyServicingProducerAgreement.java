package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;
import java.util.List;

/* Modifications: ENH1385*/

public class PolicyServicingProducerAgreement {

	private Integer hierarchyLevel;
	private String contractTypecode;
	private String companyCode;
	private Date agreementEffectiveDate;
	private Date agreementTerminationDate;
	private String superiorAgentId;
	private String superiorAgentProfile;

	// Display Hierarchy Info
	private List<ServicingProducerDisplayHierarchy> servicingProducerDisplayHierarchyRecords;

	// print Hierarchy Info
	private List<ServicingProducerPrintHierarchy> servicingProducerPrintEntireHierarchyRecords;

	public Integer getHierarchyLevel() {
		return hierarchyLevel;
	}

	public void setHierarchyLevel(Integer hierarchyLevel) {
		this.hierarchyLevel = hierarchyLevel;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getSuperiorAgentId() {
		return superiorAgentId;
	}

	public Date getAgreementEffectiveDate() {
		return agreementEffectiveDate;
	}

	public void setAgreementEffectiveDate(Date agreementEffectiveDate) {
		this.agreementEffectiveDate = agreementEffectiveDate;
	}

	public Date getAgreementTerminationDate() {
		return agreementTerminationDate;
	}

	public void setAgreementTerminationDate(Date agreementTerminationDate) {
		this.agreementTerminationDate = agreementTerminationDate;
	}

	public void setSuperiorAgentId(String superiorAgentId) {
		this.superiorAgentId = superiorAgentId;
	}

	public String getContractTypecode() {
		return contractTypecode;
	}

	public void setContractTypecode(String contractTypecode) {
		this.contractTypecode = contractTypecode;
	}

	public String getSuperiorAgentProfile() {
		return superiorAgentProfile;
	}

	public void setSuperiorAgentProfile(String superiorAgentProfile) {
		this.superiorAgentProfile = superiorAgentProfile;
	}

	public List<ServicingProducerDisplayHierarchy> getServicingProducerDisplayHierarchyRecords() {
		return servicingProducerDisplayHierarchyRecords;
	}

	public void setServicingProducerDisplayHierarchyRecords(
			List<ServicingProducerDisplayHierarchy> servicingProducerDisplayHierarchyRecords) {
		this.servicingProducerDisplayHierarchyRecords = servicingProducerDisplayHierarchyRecords;
	}

	public List<ServicingProducerPrintHierarchy> getServicingProducerPrintEntireHierarchyRecords() {
		return servicingProducerPrintEntireHierarchyRecords;
	}

	public void setServicingProducerPrintEntireHierarchyRecords(
			List<ServicingProducerPrintHierarchy> servicingProducerPrintEntireHierarchyRecords) {
		this.servicingProducerPrintEntireHierarchyRecords = servicingProducerPrintEntireHierarchyRecords;
	}
}
