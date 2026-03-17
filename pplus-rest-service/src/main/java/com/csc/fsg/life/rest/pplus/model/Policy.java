package com.csc.fsg.life.rest.pplus.model;

import java.util.ArrayList;
import java.util.List;

/* Modifications: ENH1359 */

public class Policy extends ResourceWrapper {

	private String policyNumber;
	private String companyCode;
	private String insuredLastName;
	private String userArea1;
	private String userArea2;
	private String billingFrequency;
	private Double anticipatedAnnualDeposit;
	private String billingClientNum;
	private String billingOption;
	private PolicyGeneralInformation policyGeneralInformation;
	private PolicyDates policyDates;
	private PolicyProcessingRules policyProcessingRules;
	private PolicyMiscellaneousDetails policyMiscellaneousDetails;
	private List<PolicyOriginalWritingProducers> policyOriginalWritingProducers = new ArrayList<PolicyOriginalWritingProducers>();
	private PolicyCaseInformation policyCaseInformation;
	private PolicyServicingOfficeProducer policyServicingOfficeProducer;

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

	public PolicyGeneralInformation getPolicyGeneralInformation() {
		return policyGeneralInformation;
	}

	public void setPolicyGeneralInformation(PolicyGeneralInformation policyGeneralInformation) {
		this.policyGeneralInformation = policyGeneralInformation;
	}

	public PolicyDates getPolicyDates() {
		return policyDates;
	}

	public void setPolicyDates(PolicyDates policyDates) {
		this.policyDates = policyDates;
	}

	public PolicyProcessingRules getPolicyProcessingRules() {
		return policyProcessingRules;
	}

	public void setPolicyProcessingRules(PolicyProcessingRules policyProcessingRules) {
		this.policyProcessingRules = policyProcessingRules;
	}

	public PolicyMiscellaneousDetails getPolicyMiscellaneousDetails() {
		return policyMiscellaneousDetails;
	}

	public void setPolicyMiscellaneousDetails(PolicyMiscellaneousDetails policyMiscellaneousDetails) {
		this.policyMiscellaneousDetails = policyMiscellaneousDetails;
	}

	public List<PolicyOriginalWritingProducers> getPolicyOriginalWritingProducers() {
		return policyOriginalWritingProducers;
	}

	public void setPolicyOriginalWritingProducers(List<PolicyOriginalWritingProducers> policyOriginalWritingProducers) {
		this.policyOriginalWritingProducers = policyOriginalWritingProducers;
	}

	public PolicyCaseInformation getPolicyCaseInformation() {
		return policyCaseInformation;
	}

	public void setPolicyCaseInformation(PolicyCaseInformation policyCaseInformation) {
		this.policyCaseInformation = policyCaseInformation;
	}

	public PolicyServicingOfficeProducer getPolicyServicingOfficeProducer() {
		return policyServicingOfficeProducer;
	}

	public void setPolicyServicingOfficeProducer(PolicyServicingOfficeProducer policyServicingOfficeProducer) {
		this.policyServicingOfficeProducer = policyServicingOfficeProducer;
	}
}
