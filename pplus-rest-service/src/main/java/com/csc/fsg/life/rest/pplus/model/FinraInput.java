package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1323 */

public class FinraInput {

	protected String stateCode;
	protected String finraSeriesCode;
	protected String effectiveDate;
	protected String licenseNumber;
	protected String terminationDate;
	protected String terminationReason;
	protected String userArea;
	
	public void setStateCode(String value) {
		this.stateCode = value;
	}

	public String getStateCode() {
		return this.stateCode;
	}
	
	public void setFinraSeriesCode(String value) {
		this.finraSeriesCode = value;
	}

	public String getFinraSeriesCode() {
		return this.finraSeriesCode;
	}
	
	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public String getEffectiveDate() {
		return effectiveDate;
	}
	
	public void setLicenseNumber(String value) {
		this.licenseNumber = value;
	}

	public String getLicenseNumber() {
		return this.licenseNumber;
	}
	
	public void setTerminationDate(String terminationDate) {
		this.terminationDate = terminationDate;
	}

	public String getTerminationDate() {
		return terminationDate;
	}
	
	public void setTerminationReason(String terminationReason) {
		this.terminationReason = terminationReason;
	}

	public String getTerminationReason() {
		return terminationReason;
	}
	
	public void setUserArea(String value) {
		this.userArea = value;
	}

	public String getUserArea() {
		return this.userArea;
	}
}
