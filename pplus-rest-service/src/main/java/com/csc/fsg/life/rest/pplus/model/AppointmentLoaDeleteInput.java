package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1323 */

public class AppointmentLoaDeleteInput {

	protected String action;
	protected String stateCode;
	protected String statutoryCompanyCode;
	protected String appointmentType;
	protected String loaCode;
	protected String TerminationDate;

	public String getLoaCode() {
		return loaCode;
	}

	public void setLoaCode(String loaCode) {
		this.loaCode = loaCode;
	}

	public String getTerminationDate() {
		return TerminationDate;
	}

	public void setTerminationDate(String terminationDate) {
		TerminationDate = terminationDate;
	}
	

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

	public String getStatutoryCompanyCode() {
		return statutoryCompanyCode;
	}

	public void setStatutoryCompanyCode(String statutoryCompanyCode) {
		this.statutoryCompanyCode = statutoryCompanyCode;
	}

	public String getAppointmentType() {
		return appointmentType;
	}

	public void setAppointmentType(String appointmentType) {
		this.appointmentType = appointmentType;
	}
}
