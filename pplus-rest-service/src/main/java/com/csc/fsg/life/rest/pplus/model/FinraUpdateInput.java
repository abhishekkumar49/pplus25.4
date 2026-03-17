package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1323 */

public class FinraUpdateInput {

	protected String stateCode;
	protected String finraSeriesCode;
	protected String effectiveDate;
	protected String licenseNumber;
	protected String oldFinraTerminationDate;
	protected String finraTerminationDate;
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
	
	public void setOldFinraTerminationDate(String oldFinraTerminationDate) {
		this.oldFinraTerminationDate = oldFinraTerminationDate;
	}

	public String getOldFinraTerminationDate() {
		return oldFinraTerminationDate;
	}
	
	public void setFinraTerminationDate(String finraTerminationDate) {
		this.finraTerminationDate = finraTerminationDate;
	}

	public String getFinraTerminationDate() {
		return finraTerminationDate;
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
