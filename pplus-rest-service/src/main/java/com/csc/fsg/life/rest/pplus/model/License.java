package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;

/* Modifications: ENH1323 */

public class License extends ResourceWrapper {

	protected String stateCode;
	protected String licenseType;
	protected String LicenseNumber;
	protected String CorporateAgentId;
	protected String CountryCode;
	protected String ResidentInd;
	protected Date licExpirationDate;
	protected String licUserArea;
	protected Date licLastChangeDate;
	protected String licLastChangeOperator;
	protected String licLOA;
	protected Date licLoaEffectiveDate;
	protected String licLoaStatus;
	protected Date LicLoaTermDate;
	protected String licLoaTermReason;
	protected String LoaTermReason;
	protected String loaUserArea;
	protected Date loaLastChangeDate;
	protected String loaLastChangeOperator;
	protected Date terminationDate;
	/*
	 * protected Timestamp timestampLic; protected Timestamp timestampLoa;
	 */

	public String getStateCode() {
		return stateCode;
	}

	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	public String getLicenseType() {
		return licenseType;
	}

	public void setLicenseType(String licenseType) {
		this.licenseType = licenseType;
	}

	public String getLicenseNumber() {
		return LicenseNumber;
	}

	public void setLicenseNumber(String licenseNumber) {
		LicenseNumber = licenseNumber;
	}

	public String getCorporateAgentId() {
		return CorporateAgentId;
	}

	public void setCorporateAgentId(String corporateAgentId) {
		CorporateAgentId = corporateAgentId;
	}

	public String getCountryCode() {
		return CountryCode;
	}

	public void setCountryCode(String countryCode) {
		CountryCode = countryCode;
	}

	public String getResidentInd() {
		return ResidentInd;
	}

	public void setResidentInd(String residentInd) {
		ResidentInd = residentInd;
	}

	public Date getLicExpirationDate() {
		return licExpirationDate;
	}

	public void setLicExpirationDate(Date licExpirationDate) {
		this.licExpirationDate = licExpirationDate;
	}

	public String getLicUserArea() {
		return licUserArea;
	}

	public void setLicUserArea(String licUserArea) {
		this.licUserArea = licUserArea;
	}

	public Date getLicLastChangeDate() {
		return licLastChangeDate;
	}

	public void setLicLastChangeDate(Date licLastChangeDate) {
		this.licLastChangeDate = licLastChangeDate;
	}

	public String getLicLastChangeOperator() {
		return licLastChangeOperator;
	}

	public void setLicLastChangeOperator(String licLastChangeOperator) {
		this.licLastChangeOperator = licLastChangeOperator;
	}

	public String getLicLOA() {
		return licLOA;
	}

	public void setLicLOA(String licLOA) {
		this.licLOA = licLOA;
	}

	public Date getLicLoaEffectiveDate() {
		return licLoaEffectiveDate;
	}

	public void setLicLoaEffectiveDate(Date licLoaEffectiveDate) {
		this.licLoaEffectiveDate = licLoaEffectiveDate;
	}

	public String getLicLoaStatus() {
		return licLoaStatus;
	}

	public void setLicLoaStatus(String licLoaStatus) {
		this.licLoaStatus = licLoaStatus;
	}

	public Date getLicLoaTermDate() {
		return LicLoaTermDate;
	}

	public void setLicLoaTermDate(Date licLoaTermDate) {
		LicLoaTermDate = licLoaTermDate;
	}

	public String getLicLoaTermReason() {
		return licLoaTermReason;
	}

	public void setLicLoaTermReason(String licLoaTermReason) {
		this.licLoaTermReason = licLoaTermReason;
	}

	public String getLoaTermReason() {
		return LoaTermReason;
	}

	public void setLoaTermReason(String loaTermReason) {
		LoaTermReason = loaTermReason;
	}

	public String getLoaUserArea() {
		return loaUserArea;
	}

	public void setLoaUserArea(String loaUserArea) {
		this.loaUserArea = loaUserArea;
	}

	public Date getLoaLastChangeDate() {
		return loaLastChangeDate;
	}

	public void setLoaLastChangeDate(Date loaLastChangeDate) {
		this.loaLastChangeDate = loaLastChangeDate;
	}

	public String getLoaLastChangeOperator() {
		return loaLastChangeOperator;
	}

	public void setLoaLastChangeOperator(String loaLastChangeOperator) {
		this.loaLastChangeOperator = loaLastChangeOperator;
	}

	public Date getTerminationDate() {
		return terminationDate;
	}

	public void setTerminationDate(Date terminationDate) {
		this.terminationDate = terminationDate;
	}

}
