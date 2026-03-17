package com.csc.fsg.life.rest.pplus.model;

import java.util.List;

/* Modifications: ENH1323 */

public class LicenseInput {

	protected String action;
	protected String stateCode;
	protected String licenseType;
	protected String CorporateAgentId;
	protected String ResidentInd;
	protected String CountryCode;
	protected String licRenewalDate;
	protected String LicenseNumber;
	protected String licUserArea;
	protected List<LicenseLoaInput> loaInputList;

	
	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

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

	public String getCorporateAgentId() {
		return CorporateAgentId;
	}

	public void setCorporateAgentId(String corporateAgentId) {
		CorporateAgentId = corporateAgentId;
	}

	public String getResidentInd() {
		return ResidentInd;
	}

	public void setResidentInd(String residentInd) {
		ResidentInd = residentInd;
	}

	public String getCountryCode() {
		return CountryCode;
	}

	public void setCountryCode(String countryCode) {
		CountryCode = countryCode;
	}

	public String getLicRenewalDate() {
		return licRenewalDate;
	}

	public void setLicRenewalDate(String licRenewalDate) {
		this.licRenewalDate = licRenewalDate;
	}

	public String getLicenseNumber() {
		return LicenseNumber;
	}

	public void setLicenseNumber(String licenseNumber) {
		LicenseNumber = licenseNumber;
	}

	public String getLicUserArea() {
		return licUserArea;
	}

	public void setLicUserArea(String licUserArea) {
		this.licUserArea = licUserArea;
	}

	public List<LicenseLoaInput> getLoaInputList() {
		return loaInputList;
	}

	public void setLoaInputList(List<LicenseLoaInput> loaInputList) {
		this.loaInputList = loaInputList;
	}
	
}
