package com.csc.fsg.life.rest.pplus.model;

import java.util.List;

/* Modifications: ENH1323 */

public class TemplateContractAgreements {

	private String contract;
	private String companyCode;
	private String contractEffectiveDate;
	private String terminationDate;
	private String status;
	private String replacementContractType;
	private String commissionVestingCode;
	private String commissionVestingDuration;
	private String abcQualifier;
	private String abcFactor;
	private String serviceFeeVestingCode;
	private String serviceFeeVestingDuration;
	private String expAllowanceVestingCode;
	private Long expAllowanceVestingDuration;
	private String abcVestingCode;
	private Long abcVestingDuration;
	private String templateInd;
	private String vestingRule;
	private String durationCalcRule;
	private String templateId;
	private Long abcNoOfYears;
	private Long abcNoOfMonths;
	private String segmentId;
	private List<TemplateAgreementInput> templateAgreementsInput;

	public void setContract(String value) {
		this.contract = value;
	}

	public String getContract() {
		return this.contract;
	}

	public void setSegmentId(String value) {
		this.segmentId = value;
	}

	public String getSegmentId() {
		return this.segmentId;
	}

	public void setCompanyCode(String value) {
		this.companyCode = value;
	}

	public String getCompanyCode() {
		return this.companyCode;
	}

	public void setContractEffectiveDate(String value) {
		this.contractEffectiveDate = value;
	}

	public String getContractEffectiveDate() {
		return this.contractEffectiveDate;
	}

	public void setStatus(String value) {
		this.status = value;
	}

	public String getStatus() {
		return this.status;
	}

	public void setReplacementContractType(String value) {
		this.replacementContractType = value;
	}

	public String getReplacementContractType() {
		return this.replacementContractType;
	}

	public void setCommissionVestingCode(String value) {
		this.commissionVestingCode = value;
	}

	public String getCommissionVestingCode() {
		return this.commissionVestingCode;
	}

	public void setCommissionVestingDuration(String value) {
		this.commissionVestingDuration = value;
	}

	public String getCommissionVestingDuration() {
		return this.commissionVestingDuration;
	}

	public void setAbcQualifier(String value) {
		this.abcQualifier = value;
	}

	public String getAbcQualifier() {
		return this.abcQualifier;
	}

	public void setAbcFactor(String value) {
		this.abcFactor = value;
	}

	public String getAbcFactor() {
		return this.abcFactor;
	}

	public void setServiceFeeVestingCode(String value) {
		this.serviceFeeVestingCode = value;
	}

	public String getServiceFeeVestingCode() {
		return this.serviceFeeVestingCode;
	}

	public void setServiceFeeVestingDuration(String value) {
		this.serviceFeeVestingDuration = value;
	}

	public String getServiceFeeVestingDuration() {
		return this.serviceFeeVestingDuration;
	}

	public void setExpAllowanceVestingCode(String value) {
		this.expAllowanceVestingCode = value;
	}

	public String getExpAllowanceVestingCode() {
		return this.expAllowanceVestingCode;
	}

	public void setExpAllowanceVestingDuration(Long value) {
		this.expAllowanceVestingDuration = value;
	}

	public Long getExpAllowanceVestingDuration() {
		return this.expAllowanceVestingDuration;
	}

	public void setAbcVestingCode(String value) {
		this.abcVestingCode = value;
	}

	public String getAbcVestingCode() {
		return this.abcVestingCode;
	}

	public void setAbcVestingDuration(Long value) {
		this.abcVestingDuration = value;
	}

	public Long getAbcVestingDuration() {
		return this.abcVestingDuration;
	}

	public void setTemplateInd(String value) {
		this.templateInd = value;
	}

	public String getTemplateInd() {
		return this.templateInd;
	}

	public void setVestingRule(String value) {
		this.vestingRule = value;
	}

	public String getVestingRule() {
		return this.vestingRule;
	}

	public void setDurationCalcRule(String value) {
		this.durationCalcRule = value;
	}

	public String getDurationCalcRule() {
		return this.durationCalcRule;
	}

	public void setTerminationDate(String value) {
		this.terminationDate = value;
	}

	public String getTerminationDate() {
		return this.terminationDate;
	}

	public void setTemplateId(String value) {
		this.templateId = value;
	}

	public String getTemplateId() {
		return this.templateId;
	}

	public void setAbcNoOfYears(Long value) {
		this.abcNoOfYears = value;
	}

	public Long getAbcNoOfYears() {
		return this.abcNoOfYears;
	}

	public void setAbcNoOfMonths(Long value) {
		this.abcNoOfMonths = value;
	}

	public Long getAbcNoOfMonths() {
		return this.abcNoOfMonths;
	}

	public List<TemplateAgreementInput> getTemplateAgreementsInput() {
		return templateAgreementsInput;
	}

	public void setTemplateAgreementsInput(List<TemplateAgreementInput> templateAgreementsInput) {
		this.templateAgreementsInput = templateAgreementsInput;
	}

}
