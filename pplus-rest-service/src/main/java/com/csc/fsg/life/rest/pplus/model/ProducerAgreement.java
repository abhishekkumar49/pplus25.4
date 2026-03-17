package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;
import java.util.List;

public class ProducerAgreement extends ResourceWrapper {
	private String agentProfile;
	private String hierarchyLevel;
	private String contractTypeCode;
	private String companyCode;
	private String distTableId;
	private Date   effectiveDate;
	private String advancePlanCode;
	private String superiorAgentId;
	private String superiorAgentProfile;
	private String superiorProducer;
	private Date   serviceDate;
	private Date   terminationDte;
	private String bypassAuthValidation;
	private String terminationReason;
	private String expenseAllowInd;
	private String agentTerminStat;
	private String serviceFeeInd;
	private String reversionCode;
	private String netCommissionInd;
	private String revertLevel;
	private Date   netCommEligDte;
	private String revertAgentId;
	private String revertAgentPro;
	private String comments;
	private String agreementAddressPointer;
	private String skipCommissionCalc;
	private String agreementsUsedFor;

	// Payment Information Fields
	private AgreementPayInfo agreementPayInfo;
	
	// Miscellaneous Information Fields
	private AgreementMiscellaneousInfo agreementMiscellaneousInfo;
	
	// Rate Override Information Fields
	private List<AgreementRateOverrideInfo> agreementRateOverrideInfo;
	
	public AgreementMiscellaneousInfo getAgreementMiscellaneousInfo() {
		return agreementMiscellaneousInfo;
	}

	public void setAgreementMiscellaneousInfo(AgreementMiscellaneousInfo agreementMiscellaneousInfo) {
		this.agreementMiscellaneousInfo = agreementMiscellaneousInfo;
	}

	public List<AgreementRateOverrideInfo> getAgreementRateOverrideInfo() {
		return agreementRateOverrideInfo;
	}

	public void setAgreementRateOverrideInfo(List<AgreementRateOverrideInfo> agreementRateOverrideInfo) {
		this.agreementRateOverrideInfo = agreementRateOverrideInfo;
	}

	public AgreementPayInfo getAgreementPayInfo() {
		return agreementPayInfo;
	}

	public void setAgreementPayInfo(AgreementPayInfo agreementPayInfo) {
		this.agreementPayInfo = agreementPayInfo;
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

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getDistTableId() {
		return distTableId;
	}

	public void setDistTableId(String distTableId) {
		this.distTableId = distTableId;
	}

	
	public String getAdvancePlanCode() {
		return advancePlanCode;
	}

	public void setAdvancePlanCode(String advancePlanCode) {
		this.advancePlanCode = advancePlanCode;
	}

	public String getSuperiorAgentId() {
		return superiorAgentId;
	}

	public void setSuperiorAgentId(String superiorAgentId) {
		this.superiorAgentId = superiorAgentId;
	}

	public String getSuperiorAgentProfile() {
		return superiorAgentProfile;
	}

	public void setSuperiorAgentProfile(String superiorAgentProfile) {
		this.superiorAgentProfile = superiorAgentProfile;
	}

	public String getBypassAuthValidation() {
		return bypassAuthValidation;
	}

	public void setBypassAuthValidation(String bypassAuthValidation) {
		this.bypassAuthValidation = bypassAuthValidation;
	}

	public String getTerminationReason() {
		return terminationReason;
	}

	public void setTerminationReason(String terminationReason) {
		this.terminationReason = terminationReason;
	}

	public String getExpenseAllowInd() {
		return expenseAllowInd;
	}

	public void setExpenseAllowInd(String expenseAllowInd) {
		this.expenseAllowInd = expenseAllowInd;
	}

	public String getAgentTerminStat() {
		return agentTerminStat;
	}

	public void setAgentTerminStat(String agentTerminStat) {
		this.agentTerminStat = agentTerminStat;
	}

	public String getServiceFeeInd() {
		return serviceFeeInd;
	}

	public void setServiceFeeInd(String serviceFeeInd) {
		this.serviceFeeInd = serviceFeeInd;
	}

	public String getReversionCode() {
		return reversionCode;
	}

	public void setReversionCode(String reversionCode) {
		this.reversionCode = reversionCode;
	}

	public String getNetCommissionInd() {
		return netCommissionInd;
	}

	public void setNetCommissionInd(String netCommissionInd) {
		this.netCommissionInd = netCommissionInd;
	}

	public String getRevertLevel() {
		return revertLevel;
	}

	public void setRevertLevel(String revertLevel) {
		this.revertLevel = revertLevel;
	}

		public String getRevertAgentId() {
		return revertAgentId;
	}

	public void setRevertAgentId(String revertAgentId) {
		this.revertAgentId = revertAgentId;
	}

	public String getRevertAgentPro() {
		return revertAgentPro;
	}

	public void setRevertAgentPro(String revertAgentPro) {
		this.revertAgentPro = revertAgentPro;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getAgreementAddressPointer() {
		return agreementAddressPointer;
	}

	public void setAgreementAddressPointer(String agreementAddressPointer) {
		this.agreementAddressPointer = agreementAddressPointer;
	}

	public String getSkipCommissionCalc() {
		return skipCommissionCalc;
	}

	public void setSkipCommissionCalc(String skipCommissionCalc) {
		this.skipCommissionCalc = skipCommissionCalc;
	}

	public String getAgreementsUsedFor() {
		return agreementsUsedFor;
	}

	public void setAgreementsUsedFor(String agreementsUsedFor) {
		this.agreementsUsedFor = agreementsUsedFor;
	}

	public String getSuperiorProducer() {
		return superiorProducer;
	}

	public void setSuperiorProducer(String superiorProducer) {
		this.superiorProducer = superiorProducer;
	}

	public Date getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public Date getServiceDate() {
		return serviceDate;
	}

	public void setServiceDate(Date serviceDate) {
		this.serviceDate = serviceDate;
	}

	public Date getTerminationDte() {
		return terminationDte;
	}

	public void setTerminationDte(Date terminationDte) {
		this.terminationDte = terminationDte;
	}

	public Date getNetCommEligDte() {
		return netCommEligDte;
	}

	public void setNetCommEligDte(Date netCommEligDte) {
		this.netCommEligDte = netCommEligDte;
	}


}
