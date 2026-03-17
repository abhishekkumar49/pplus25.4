package com.csc.fsg.life.rest.pplus.model;

/* Modifications : ENH1359 */

import java.util.Date;

public class ProducerPreCalcAdjustment extends ResourceWrapper {
	
	private String companyCode;
	private String agentId;
	private Date eventDate;
	private String earningsSource;
	private String businessCode;
	private String commissionType;
	private String planId;
	private String effectOnPrimaryAccount;
	private String updateEarnings;
	private String updateStatementExtract;
	private String updateCheckAmount;
	private Long duration;
	private Double preCalculatedCommissionAmount;
	private String accountId;
	private String profile;
	private String productGroup;
	private String compElementGroup;
	private Long controlNumber;
	private String variationCode;
	private String generateAccountingEntries;
	private String accountNumber;
	private String description;
	private String reasonCode;
	private PolicyGroupInput policyGroup;
	private ProducerGroup producerGroup;
	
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

	public Date getEventDate() {
		return eventDate;
	}

	public void setEventDate(Date eventDate) {
		this.eventDate = eventDate;
	}
	
	public String getEarningsSource() {
		return earningsSource;
	}

	public void setEarningsSource(String earningsSource) {
		this.earningsSource = earningsSource;
	}
	
	public String getBusinessCode() {
		return businessCode;
	}

	public void setBusinessCode(String businessCode) {
		this.businessCode = businessCode;
	}
	
	public String getCommissionType() {
		return commissionType;
	}

	public void setCommissionType(String commissionType) {
		this.commissionType = commissionType;
	}
	
	public String getPlanId() {
		return planId;
	}

	public void setPlanId(String planId) {
		this.planId = planId;
	}
	
	public String getEffectOnPrimaryAccount() {
		return effectOnPrimaryAccount;
	}

	public void setEffectOnPrimaryAccount(String effectOnPrimaryAccount) {
		this.effectOnPrimaryAccount = effectOnPrimaryAccount;
	}
	
	public String getUpdateEarnings() {
		return updateEarnings;
	}

	public void setUpdateEarnings(String updateEarnings) {
		this.updateEarnings = updateEarnings;
	}
	
	public String getUpdateStatementExtract() {
		return updateStatementExtract;
	}

	public void setUpdateStatementExtract(String updateStatementExtract) {
		this.updateStatementExtract = updateStatementExtract;
	}
	
	public String getUpdateCheckAmount() {
		return updateCheckAmount;
	}

	public void setUpdateCheckAmount(String updateCheckAmount) {
		this.updateCheckAmount = updateCheckAmount;
	}
	
	public Long getDuration() {
		return duration;
	}

	public void setDuration(Long duration) {
		this.duration = duration;
	}
	
	public Double getPreCalculatedCommissionAmount() {
		return preCalculatedCommissionAmount;
	}

	public void setPreCalculatedCommissionAmount(Double preCalculatedCommissionAmount) {
		this.preCalculatedCommissionAmount = preCalculatedCommissionAmount;
	}
	
	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}
	
	public String getProfile() {
		return profile;
	}

	public void setProfile(String profile) {
		this.profile = profile;
	}
	
	public String getProductGroup() {
		return productGroup;
	}

	public void setProductGroup(String productGroup) {
		this.productGroup = productGroup;
	}
	
	public Long getControlNumber() {
		return controlNumber;
	}

	public void setControlNumber(Long controlNumber) {
		this.controlNumber = controlNumber;
	}
	
	public String getCompElementGroup() {
		return compElementGroup;
	}

	public void setCompElementGroup(String compElementGroup) {
		this.compElementGroup = compElementGroup;
	}
	
	public String getVariationCode() {
		return variationCode;
	}

	public void setVariationCode(String variationCode) {
		this.variationCode = variationCode;
	}
	
	public String getGenerateAccountingEntries() {
		return generateAccountingEntries;
	}

	public void setGenerateAccountingEntries(String generateAccountingEntries) {
		this.generateAccountingEntries = generateAccountingEntries;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getReasonCode() {
		return reasonCode;
	}

	public void setReasonCode(String reasonCode) {
		this.reasonCode = reasonCode;
	}
	
	public PolicyGroupInput getPolicyGroup() {
		return policyGroup;
	}

	public void setPolicyGroup(PolicyGroupInput policyGroup) {
		this.policyGroup = policyGroup;
	}
	
	public ProducerGroup getProducerGroup() {
		return producerGroup;
	}

	public void setProducerGroup(ProducerGroup producerGroup) {
		this.producerGroup = producerGroup;
	}

}
