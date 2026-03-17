package com.csc.fsg.life.rest.pplus.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* Modifications: ENH1323 */

public class MasterProducer extends ResourceWrapper {

	private String gender;
	private String payNameCode;
	private String prefix;
	private String firstName;
	private String middelName;
	private String lastName;
	private String suffix;
	private String nickName;
	private String spouseName;
	private String corporateName;
	private Date birthDate;
	private String nationalProducerNumber;
	private String userArea1;
	private String mprPodEligibility;
	private String masterAgentId;
	private String corpTaxNumber;
	private String taxNumber;
	private String agentStatus;
	private String payeeInd;
	private String payAddrCode;
	private String templateInd;
	private List<DebtManagementGroupInfo> debtManagementGroupInfo = new ArrayList<DebtManagementGroupInfo>();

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

	public Date getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(Date birthDate) {
		this.birthDate = birthDate;
	}

	public String getNationalProducerNumber() {
		return nationalProducerNumber;
	}

	public void setNationalProducerNumber(String nationalProducerNumber) {
		this.nationalProducerNumber = nationalProducerNumber;
	}

	public String getUserArea1() {
		return userArea1;
	}

	public void setUserArea1(String userArea1) {
		this.userArea1 = userArea1;
	}

	public String getMprPodEligibility() {
		return mprPodEligibility;
	}

	public void setMprPodEligibility(String mprPodEligibility) {
		this.mprPodEligibility = mprPodEligibility;
	}

	public String getMasterAgentId() {
		return masterAgentId;
	}

	public void setMasterAgentId(String masterAgentId) {
		this.masterAgentId = masterAgentId;
	}

	public String getCorpTaxNumber() {
		return corpTaxNumber;
	}

	public void setCorpTaxNumber(String corpTaxNumber) {
		this.corpTaxNumber = corpTaxNumber;
	}

	public String getTaxNumber() {
		return taxNumber;
	}

	public void setTaxNumber(String taxNumber) {
		this.taxNumber = taxNumber;
	}

	public String getAgentStatus() {
		return agentStatus;
	}

	public void setAgentStatus(String agentStatus) {
		this.agentStatus = agentStatus;
	}

	public String getPayeeInd() {
		return payeeInd;
	}

	public void setPayeeInd(String payeeInd) {
		this.payeeInd = payeeInd;
	}

	public String getPayAddrCode() {
		return payAddrCode;
	}

	public void setPayAddrCode(String payAddrCode) {
		this.payAddrCode = payAddrCode;
	}

	public String getTemplateInd() {
		return templateInd;
	}

	public void setTemplateInd(String templateInd) {
		this.templateInd = templateInd;
	}
	
	public List<DebtManagementGroupInfo> getDebtManagementGroupInfo() {
		return debtManagementGroupInfo;
	}

	public void setDebtManagementGroupInfo(List<DebtManagementGroupInfo> debtManagementGroupInfo) {
		this.debtManagementGroupInfo = debtManagementGroupInfo;
	}
}