package com.csc.fsg.life.rest.pplus.model;

import java.util.List;

/* Modifications: ENH1323 */

public class ProducerUpdateInput {

	private String producerType;
	private String crdNumber;
	private String status;
	private String inactiveBeginDate;
	private String inactiveEndDate;
	private String inactiveStatus;
	private String terminationDate;
	private String terminationReason;
	private String ssnVerified;
	private String region;
	private String office;
	private String nickName;
	private String spouseName;
	private String socialSecurityNumber;
	private String corporateTaxId;
	private String effectiveDate;
	private String lastName;
	private String firstName;
	private String prefix;
	private String suffix;
	private String gender;
	private String birthDate;
	private String corporateName;
	private String middleName;
	private String payNameCode;
	private String nationalProducerNumber;
	private String dealerId;
	private MiscellaneousUpdateInfo miscellaneousUpdateInfo;
	private List<ProducerCommissionOptionsUpdate> producerCommissionOptions;
	
	public String getProducerType() {
		return producerType;
	}

	public void setProducerType(String producerType) {
		this.producerType = producerType;
	}
	
	public String getCrdNumber() {
		return crdNumber;
	}

	public void setCrdNumber(String crdNumber) {
		this.crdNumber = crdNumber;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	public String getInactiveBeginDate() {
		return inactiveBeginDate;
	}

	public void setInactiveBeginDate(String inactiveBeginDate) {
		this.inactiveBeginDate = inactiveBeginDate;
	}

	public String getInactiveEndDate() {
		return inactiveEndDate;
	}

	public void setInactiveEndDate(String inactiveEndDate) {
		this.inactiveEndDate = inactiveEndDate;
	}
	
	public String getInactiveStatus() {
		return inactiveStatus;
	}

	public void setInactiveStatus(String inactiveStatus) {
		this.inactiveStatus = inactiveStatus;
	}
	
	public String getTerminationDate() {
		return terminationDate;
	}

	public void setTerminationDate(String terminationDate) {
		this.terminationDate = terminationDate;
	}
	
	public String getTerminationReason() {
		return terminationReason;
	}

	public void setTerminationReason(String terminationReason) {
		this.terminationReason = terminationReason;
	}
	
	public String getSsnVerified() {
		return ssnVerified;
	}

	public void setSsnVerified(String ssnVerified) {
		this.ssnVerified = ssnVerified;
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
	
	public String getDealerId() {
		return dealerId;
	}

	public void setDealerId(String dealerId) {
		this.dealerId = dealerId;
	}

	public String getSocialSecurityNumber() {
		return socialSecurityNumber;
	}

	public void setSocialSecurityNumber(String socialSecurityNumber) {
		this.socialSecurityNumber = socialSecurityNumber;
	}

	public String getCorporateTaxId() {
		return corporateTaxId;
	}

	public void setCorporateTaxId(String corporateTaxId) {
		this.corporateTaxId = corporateTaxId;
	}

	public String getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public String getLastName() {
		return lastName;
	}
	
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getPrefix() {
		return prefix;
	}

	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}

	public String getSuffix() {
		return suffix;
	}

	public void setSuffix(String suffix) {
		this.suffix = suffix;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}
	
	public String getCorporateName() {
		return corporateName;
	}

	public void setCorporateName(String corporateName) {
		this.corporateName = corporateName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}
	
	public String getPayNameCode() {
		return payNameCode;
	}

	public void setPayNameCode(String payNameCode) {
		this.payNameCode = payNameCode;
	}

	public String getNationalProducerNumber() {
		return nationalProducerNumber;
	}

	public void setNationalProducerNumber(String nationalProducerNumber) {
		this.nationalProducerNumber = nationalProducerNumber;
	}

	public MiscellaneousUpdateInfo getMiscellaneousUpdateInfo() {
		return miscellaneousUpdateInfo;
	}

	public void setMiscellaneousUpdateInfo(MiscellaneousUpdateInfo miscellaneousUpdateInfo) {
		this.miscellaneousUpdateInfo = miscellaneousUpdateInfo;
	}
	
	public List<ProducerCommissionOptionsUpdate> getProducerCommissionOptions() {
		return producerCommissionOptions;
	}

	public void setProducerCommissionOptions(List<ProducerCommissionOptionsUpdate> producerCommissionOptions) {
		this.producerCommissionOptions = producerCommissionOptions;
	}
}
