package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1323 */

public class CountyInput {

	protected String stateCode;
	protected String statutoryCompanyCode;
	protected String appointmentType;
	protected String countyCode;
	protected String countyTerminationDate;
	protected String countyEffectiveDate;
	protected String countyStatus;
	protected String countyTerminationReason;
	protected String userArea;
	
	public void setStateCode(String value) {
		this.stateCode = value;
	}

	public String getStateCode() {
		return this.stateCode;
	}
	
	public void setStatutoryCompanyCode(String statutoryCompanyCode) {
		this.statutoryCompanyCode = statutoryCompanyCode;
	}

	public String getStatutoryCompanyCode() {
		return statutoryCompanyCode;
	}

	public void setAppointmentType(String appointmentType) {
		this.appointmentType = appointmentType;
	}

	public String getAppointmentType() {
		return appointmentType;
	}

	public void setCountyCode(String value) {
		this.countyCode = value;
	}

	public String getCountyCode() {
		return this.countyCode;
	}

	public void setCountyTerminationDate(String countyTerminationDate) {
		this.countyTerminationDate = countyTerminationDate;
	}

	public String getCountyTerminationDate() {
		return countyTerminationDate;
	}

	public void setCountyEffectiveDate(String countyEffectiveDate) {
		this.countyEffectiveDate = countyEffectiveDate;
	}

	public String getCountyEffectiveDate() {
		return countyEffectiveDate;
	}

	public void setCountyStatus(String value) {
		this.countyStatus = value;
	}

	public String getCountyStatus() {
		return this.countyStatus;
	}

	public void setCountyTerminationReason(String countyTerminationReason) {
		this.countyTerminationReason = countyTerminationReason;
	}

	public String getCountyTerminationReason() {
		return countyTerminationReason;
	}
	
	public void setUserArea(String value) {
		this.userArea = value;
	}

	public String getUserArea() {
		return this.userArea;
	}

}
