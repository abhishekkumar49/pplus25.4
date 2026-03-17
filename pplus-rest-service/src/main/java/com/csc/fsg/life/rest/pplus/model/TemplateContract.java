package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;

/* Modifications: ENH1323 */

public class TemplateContract extends ResourceWrapper {

	private String contract;
	private Date effectiveDate;
	private Date terminationDate;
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
	private String lastChangeOper;
	private Date lastChangeDte;
	private String segmentId;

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

	public void setEffectiveDate(Date value) {
		this.effectiveDate = value;
	}

	public Date getEffectiveDate() {
		return this.effectiveDate;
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

	public void setTerminationDate(Date value) {
		this.terminationDate = value;
	}

	public Date getTerminationDate() {
		return this.terminationDate;
	}

	public void setTemplateId(String value) {
		this.templateId = value;
	}

	public String getTemplateId() {
		return this.templateId;
	}

	public void setLastChangeOper(String value) {
		this.lastChangeOper = value;
	}

	public String getLastChangeOper() {
		return this.lastChangeOper;
	}

	public void setLastChangeDte(Date value) {
		this.lastChangeDte = value;
	}

	public Date getLastChangeDte() {
		return this.lastChangeDte;
	}

}
