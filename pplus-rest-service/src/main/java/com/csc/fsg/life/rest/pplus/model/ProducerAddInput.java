package com.csc.fsg.life.rest.pplus.model;

import java.util.List;

/* Modifications:  ENH1323 */

public class ProducerAddInput {

	private String action;
	private String taxId;
	private String companyCode;
	private String templateId;
	private String templateName;
	private String effectiveDate;
	private String gender;
	private String payNameCode;
	private String producertype;
	private String producerId;
	private String excludeThisProducerIdFromDebtManagement;
	private String availableDebtManagementGroup;
	private String ssnVerified;
	private String nationalProducerNumber;
	private String dealerId;
	private String crd;
	private String prefix;
	private String firstName;
	private String middelName;
	private String lastName;
	private String suffix;
	private String nickName;
	private String spouseName;
	private String corporateName;
	private String birthDate;
	private String region;
	private String office;
	private String isTheTaxidEligibleForPayOnDemand;
	private String excludeThisProducerIdFromPayonDemand;
	private AddressInformation addressInfo;
	private PaymentInformation paymentInfo;
	private MiscellaneousInformation miscellaneousInfo;
	private List<TemplateContractAgreements> templateContractsAgreements;
	private List<ProducerCommissionOptions> producerCommissionOptions;
	

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getTaxId() {
		return taxId;
	}

	public void setTaxId(String taxId) {
		this.taxId = taxId;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getTemplateId() {
		return templateId;
	}

	public void setTemplateId(String templateId) {
		this.templateId = templateId;
	}

	public String getTemplateName() {
		return templateName;
	}

	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}

	public String getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getPayNameCode() {
		return payNameCode;
	}

	public void setPayNameCode(String payNameCode) {
		this.payNameCode = payNameCode;
	}

	public String getProducertype() {
		return producertype;
	}

	public void setProducertype(String producertype) {
		this.producertype = producertype;
	}

	public String getProducerId() {
		return producerId;
	}

	public void setProducerId(String producerId) {
		this.producerId = producerId;
	}

	public String getExcludeThisProducerIdFromDebtManagement() {
		return excludeThisProducerIdFromDebtManagement;
	}

	public void setExcludeThisProducerIdFromDebtManagement(String excludeThisProducerIdFromDebtManagement) {
		this.excludeThisProducerIdFromDebtManagement = excludeThisProducerIdFromDebtManagement;
	}

	public String getAvailableDebtManagementGroup() {
		return availableDebtManagementGroup;
	}

	public void setAvailableDebtManagementGroup(String availableDebtManagementGroup) {
		this.availableDebtManagementGroup = availableDebtManagementGroup;
	}

	public String getSsnVerified() {
		return ssnVerified;
	}

	public void setSsnVerified(String ssnVerified) {
		this.ssnVerified = ssnVerified;
	}

	public String getNationalProducerNumber() {
		return nationalProducerNumber;
	}

	public void setNationalProducerNumber(String nationalProducerNumber) {
		this.nationalProducerNumber = nationalProducerNumber;
	}

	public String getDealerId() {
		return dealerId;
	}

	public void setDealerId(String dealerId) {
		this.dealerId = dealerId;
	}

	public String getCrd() {
		return crd;
	}

	public void setCrd(String crd) {
		this.crd = crd;
	}

	public String getPrefix() {
		return prefix;
	}

	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddelName() {
		return middelName;
	}

	public void setMiddelName(String middelName) {
		this.middelName = middelName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getSuffix() {
		return suffix;
	}

	public void setSuffix(String suffix) {
		this.suffix = suffix;
	}

	public String getNickName() {
		return nickName;
	}

	public void setNickName(String nickName) {
		this.nickName = nickName;
	}

	public String getSpouseName() {
		return spouseName;
	}

	public void setSpouseName(String spouseName) {
		this.spouseName = spouseName;
	}

	public String getCorporateName() {
		return corporateName;
	}

	public void setCorporateName(String corporateName) {
		this.corporateName = corporateName;
	}

	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public String getOffice() {
		return office;
	}

	public void setOffice(String office) {
		this.office = office;
	}

	public String getIsTheTaxidEligibleForPayOnDemand() {
		return isTheTaxidEligibleForPayOnDemand;
	}

	public void setIsTheTaxidEligibleForPayOnDemand(String isTheTaxidEligibleForPayOnDemand) {
		this.isTheTaxidEligibleForPayOnDemand = isTheTaxidEligibleForPayOnDemand;
	}

	public String getExcludeThisProducerIdFromPayonDemand() {
		return excludeThisProducerIdFromPayonDemand;
	}

	public void setExcludeThisProducerIdFromPayonDemand(String excludeThisProducerIdFromPayonDemand) {
		this.excludeThisProducerIdFromPayonDemand = excludeThisProducerIdFromPayonDemand;
	}

	public AddressInformation getAddressInfo() {
		return addressInfo;
	}

	public void setAddressInfo(AddressInformation addressInfo) {
		this.addressInfo = addressInfo;
	}

	public PaymentInformation getPaymentInfo() {
		return paymentInfo;
	}

	public void setPaymentInfo(PaymentInformation paymentInfo) {
		this.paymentInfo = paymentInfo;
	}

	public MiscellaneousInformation getMiscellaneousInfo() {
		return miscellaneousInfo;
	}

	public void setMiscellaneousInfo(MiscellaneousInformation miscellaneousInfo) {
		this.miscellaneousInfo = miscellaneousInfo;
	}
	
	public List<TemplateContractAgreements> getTemplateContractsAgreements() {
		return templateContractsAgreements;
	}

	public void setTemplateContractsAgreements(List<TemplateContractAgreements> templateContractsAgreements) {
		this.templateContractsAgreements = templateContractsAgreements;
	}
	
	public List<ProducerCommissionOptions> getProducerCommissionOptions() {
		return producerCommissionOptions;
	}

	public void setProducerCommissionOptions(List<ProducerCommissionOptions> producerCommissionOptions) {
		this.producerCommissionOptions = producerCommissionOptions;
	}
	
}