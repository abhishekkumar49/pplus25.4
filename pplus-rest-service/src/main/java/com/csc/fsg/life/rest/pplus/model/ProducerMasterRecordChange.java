package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;

/* Modifications : ENH 1359 */

public class ProducerMasterRecordChange extends ResourceWrapper {

	private String gender;
	private String socialSecurityNum;
	private String corpTaxNum;
	private String paynameCode;
	private String nationalProducerNum;
	private String namePrefix;
	private String firstname;
	private String middleName;
	private String lastName;
	private String namesuffix;
	private String nickName;
	private String spouseName;
	private String corporateName;
	private Date birthDate;
	private String dealerId;
	private String userArea_1;
	private String isTaxIdPayOnDemand;

	
	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getSocialSecurityNum() {
		return socialSecurityNum;
	}

	public void setSocialSecurityNum(String socialSecurityNum) {
		this.socialSecurityNum = socialSecurityNum;
	}

	public String getCorpTaxNum() {
		return corpTaxNum;
	}

	public void setCorpTaxNum(String corpTaxNum) {
		this.corpTaxNum = corpTaxNum;
	}

	public String getPaynameCode() {
		return paynameCode;
	}

	public void setPaynameCode(String paynameCode) {
		this.paynameCode = paynameCode;
	}

	public String getNationalProducerNum() {
		return nationalProducerNum;
	}

	public void setNationalProducerNum(String nationalProducerNum) {
		this.nationalProducerNum = nationalProducerNum;
	}

	public String getNamePrefix() {
		return namePrefix;
	}

	public void setNamePrefix(String namePrefix) {
		this.namePrefix = namePrefix;
	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getNamesuffix() {
		return namesuffix;
	}

	public void setNamesuffix(String namesuffix) {
		this.namesuffix = namesuffix;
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

	public String getDealerId() {
		return dealerId;
	}

	public void setDealerId(String dealerId) {
		this.dealerId = dealerId;
	}

	public String getUserArea_1() {
		return userArea_1;
	}

	public void setUserArea_1(String userArea_1) {
		this.userArea_1 = userArea_1;
	}

	public String getIsTaxIdPayOnDemand() {
		return isTaxIdPayOnDemand;
	}

	public void setIsTaxIdPayOnDemand(String isTaxIdPayOnDemand) {
		this.isTaxIdPayOnDemand = isTaxIdPayOnDemand;
	}
}
