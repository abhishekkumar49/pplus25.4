package com.csc.fsg.life.rest.pplus.model;

import java.util.ArrayList;
import java.util.List;

/* Modifications:ENH1371 */
public class PolicySubmitInput {
	
	private String policyNumber;
	private String companyCode;
	private String insuredLastName;
	private String userArea1;
	private String userArea2;
	private String billingFrequency;
	private Double anticipatedAnnualDeposit;
	private String billingClientNum;
	private String billingOption;
	private String systemSourceCode;
	private String reversalCode;
	private Long adminSequenceNo;
	private String coverageSequenceNo;
	private String fundNo;
	private Double modalPremium;
	private Double trxAmount;
	private String statutoryCompanyCode;
	private String jointInd;
	private String premiumClassCode;
	private String specialClassCode;
	private String specialClassComm;
	private String ratingFactorComm;
	private String nonStandardInd;
	private String coverageQualifier;
	private String agentConflictOverrideInd ;
	private String deleteOriginationCode;
	private String adminPolicyNumber;
	private String concurrencyCode;
	private String confirmationInd;
	private String confirmationIdName;
	private String premiumInd;
	private String productCode2;
	private String trxCode;
	private PolicyGeneralInfoAddInput policyGeneralInfoAddInput;
	private PolicyDatesAddInput policyDatesAddInput;
	private PolicySubmitProcessingRulesAddInput policySubmitProcessingRulesAddInput;
	private PolicyMiscellaneousAddInput policyMiscellaneousAddInput;
	private PolicyCaseInfoAddInput policyCaseInfoAddInput;
	private PolicyServicingProducerAddInput policyServicingProducerAddInput;
	private List<PolicyAgtProfileInput> policyAgtProfileInput = new ArrayList<PolicyAgtProfileInput>();
	public String getPolicyNumber() {
		return policyNumber;
	}
	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getInsuredLastName() {
		return insuredLastName;
	}
	public void setInsuredLastName(String insuredLastName) {
		this.insuredLastName = insuredLastName;
	}
	public String getUserArea1() {
		return userArea1;
	}
	public void setUserArea1(String userArea1) {
		this.userArea1 = userArea1;
	}
	public String getUserArea2() {
		return userArea2;
	}
	public void setUserArea2(String userArea2) {
		this.userArea2 = userArea2;
	}
	public String getBillingFrequency() {
		return billingFrequency;
	}
	public void setBillingFrequency(String billingFrequency) {
		this.billingFrequency = billingFrequency;
	}
	public Double getAnticipatedAnnualDeposit() {
		return anticipatedAnnualDeposit;
	}
	public void setAnticipatedAnnualDeposit(Double anticipatedAnnualDeposit) {
		this.anticipatedAnnualDeposit = anticipatedAnnualDeposit;
	}
	public String getBillingClientNum() {
		return billingClientNum;
	}
	public void setBillingClientNum(String billingClientNum) {
		this.billingClientNum = billingClientNum;
	}
	public String getBillingOption() {
		return billingOption;
	}
	public void setBillingOption(String billingOption) {
		this.billingOption = billingOption;
	}
	public String getSystemSourceCode() {
		return systemSourceCode;
	}
	public void setSystemSourceCode(String systemSourceCode) {
		this.systemSourceCode = systemSourceCode;
	}
	public String getReversalCode() {
		return reversalCode;
	}
	public void setReversalCode(String reversalCode) {
		this.reversalCode = reversalCode;
	}
	public Long getAdminSequenceNo() {
		return adminSequenceNo;
	}
	public void setAdminSequenceNo(Long adminSequenceNo) {
		this.adminSequenceNo = adminSequenceNo;
	}
	public String getCoverageSequenceNo() {
		return coverageSequenceNo;
	}
	public void setCoverageSequenceNo(String coverageSequenceNo) {
		this.coverageSequenceNo = coverageSequenceNo;
	}
	public String getFundNo() {
		return fundNo;
	}
	public void setFundNo(String fundNo) {
		this.fundNo = fundNo;
	}
	public Double getModalPremium() {
		return modalPremium;
	}
	public void setModalPremium(Double modalPremium) {
		this.modalPremium = modalPremium;
	}
	public Double getTrxAmount() {
		return trxAmount;
	}
	public void setTrxAmount(Double trxAmount) {
		this.trxAmount = trxAmount;
	}
	public String getStatutoryCompanyCode() {
		return statutoryCompanyCode;
	}
	public void setStatutoryCompanyCode(String statutoryCompanyCode) {
		this.statutoryCompanyCode = statutoryCompanyCode;
	}
	public String getJointInd() {
		return jointInd;
	}
	public void setJointInd(String jointInd) {
		this.jointInd = jointInd;
	}
	public String getPremiumClassCode() {
		return premiumClassCode;
	}
	public void setPremiumClassCode(String premiumClassCode) {
		this.premiumClassCode = premiumClassCode;
	}
	public String getSpecialClassCode() {
		return specialClassCode;
	}
	public void setSpecialClassCode(String specialClassCode) {
		this.specialClassCode = specialClassCode;
	}
	public String getSpecialClassComm() {
		return specialClassComm;
	}
	public void setSpecialClassComm(String specialClassComm) {
		this.specialClassComm = specialClassComm;
	}
	public String getRatingFactorComm() {
		return ratingFactorComm;
	}
	public void setRatingFactorComm(String ratingFactorComm) {
		this.ratingFactorComm = ratingFactorComm;
	}
	public String getNonStandardInd() {
		return nonStandardInd;
	}
	public void setNonStandardInd(String nonStandardInd) {
		this.nonStandardInd = nonStandardInd;
	}
	public String getCoverageQualifier() {
		return coverageQualifier;
	}
	public void setCoverageQualifier(String coverageQualifier) {
		this.coverageQualifier = coverageQualifier;
	}
	public String getAgentConflictOverrideInd() {
		return agentConflictOverrideInd;
	}
	public void setAgentConflictOverrideInd(String agentConflictOverrideInd) {
		this.agentConflictOverrideInd = agentConflictOverrideInd;
	}
	public String getDeleteOriginationCode() {
		return deleteOriginationCode;
	}
	public void setDeleteOriginationCode(String deleteOriginationCode) {
		this.deleteOriginationCode = deleteOriginationCode;
	}
	public String getAdminPolicyNumber() {
		return adminPolicyNumber;
	}
	public void setAdminPolicyNumber(String adminPolicyNumber) {
		this.adminPolicyNumber = adminPolicyNumber;
	}
	public String getConcurrencyCode() {
		return concurrencyCode;
	}
	public void setConcurrencyCode(String concurrencyCode) {
		this.concurrencyCode = concurrencyCode;
	}
	public String getConfirmationInd() {
		return confirmationInd;
	}
	public void setConfirmationInd(String confirmationInd) {
		this.confirmationInd = confirmationInd;
	}
	public String getConfirmationIdName() {
		return confirmationIdName;
	}
	public void setConfirmationIdName(String confirmationIdName) {
		this.confirmationIdName = confirmationIdName;
	}
	public String getPremiumInd() {
		return premiumInd;
	}
	public void setPremiumInd(String premiumInd) {
		this.premiumInd = premiumInd;
	}
	public String getProductCode2() {
		return productCode2;
	}
	public void setProductCode2(String productCode2) {
		this.productCode2 = productCode2;
	}
	
	public String getTrxCode() {
		return trxCode;
	}
	public void setTrxCode(String trxCode) {
		this.trxCode = trxCode;
	}
	public PolicyGeneralInfoAddInput getPolicyGeneralInfoAddInput() {
		return policyGeneralInfoAddInput;
	}
	public void setPolicyGeneralInfoAddInput(PolicyGeneralInfoAddInput policyGeneralInfoAddInput) {
		this.policyGeneralInfoAddInput = policyGeneralInfoAddInput;
	}
	public PolicyDatesAddInput getPolicyDatesAddInput() {
		return policyDatesAddInput;
	}
	public void setPolicyDatesAddInput(PolicyDatesAddInput policyDatesAddInput) {
		this.policyDatesAddInput = policyDatesAddInput;
	}
	public PolicySubmitProcessingRulesAddInput getPolicySubmitProcessingRulesAddInput() {
		return policySubmitProcessingRulesAddInput;
	}
	public void setPolicySubmitProcessingRulesAddInput(
			PolicySubmitProcessingRulesAddInput policySubmitProcessingRulesAddInput) {
		this.policySubmitProcessingRulesAddInput = policySubmitProcessingRulesAddInput;
	}
	public PolicyMiscellaneousAddInput getPolicyMiscellaneousAddInput() {
		return policyMiscellaneousAddInput;
	}
	public void setPolicyMiscellaneousAddInput(PolicyMiscellaneousAddInput policyMiscellaneousAddInput) {
		this.policyMiscellaneousAddInput = policyMiscellaneousAddInput;
	}
	public PolicyCaseInfoAddInput getPolicyCaseInfoAddInput() {
		return policyCaseInfoAddInput;
	}
	public void setPolicyCaseInfoAddInput(PolicyCaseInfoAddInput policyCaseInfoAddInput) {
		this.policyCaseInfoAddInput = policyCaseInfoAddInput;
	}
	public PolicyServicingProducerAddInput getPolicyServicingProducerAddInput() {
		return policyServicingProducerAddInput;
	}
	public void setPolicyServicingProducerAddInput(PolicyServicingProducerAddInput policyServicingProducerAddInput) {
		this.policyServicingProducerAddInput = policyServicingProducerAddInput;
	}
	public List<PolicyAgtProfileInput> getPolicyAgtProfileInput() {
		return policyAgtProfileInput;
	}
	public void setPolicyAgtProfileInput(List<PolicyAgtProfileInput> policyAgtProfileInput) {
		this.policyAgtProfileInput = policyAgtProfileInput;
	}
	
}
