package com.csc.fsg.life.rest.pplus.model;

import java.util.List;

/* Modifications: ENH1323 */

public class AppointmentInput {
	protected String action;
	protected String stateCode;
	protected String statutoryCompanyCode;
	protected String appointmentType;
	protected String corporationFirmOrTaxId;
	protected String submitDate;
	protected String requestStatus;
	protected String completionDate;
	protected String appointmentComments;
	protected List<AppointmentLoaInput> appointmentLoaInput;
	
	public String getRequestStatus() {
		return requestStatus;
	}

	public void setRequestStatus(String requestStatus) {
		this.requestStatus = requestStatus;
	}
	
	public String getSubmitDate() {
		return submitDate;
	}

	public void setSubmitDate(String submitDate) {
		this.submitDate = submitDate;
	}

	public String getCompletionDate() {
		return completionDate;
	}

	public void setCompletionDate(String completionDate) {
		this.completionDate = completionDate;
	}

	public String getAction() {
		return action;
	}

	public List<AppointmentLoaInput> getAppointmentLoaInput() {
		return appointmentLoaInput;
	}

	public void setAppointmentLoaInput(List<AppointmentLoaInput> appointmentLoaInput) {
		this.appointmentLoaInput = appointmentLoaInput;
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

	public String getCorporationFirmOrTaxId() {
		return corporationFirmOrTaxId;
	}

	public void setCorporationFirmOrTaxId(String corporationFirmOrTaxId) {
		this.corporationFirmOrTaxId = corporationFirmOrTaxId;
	}

	public String getAppointmentComments() {
		return appointmentComments;
	}

	public void setAppointmentComments(String appointmentComments) {
		this.appointmentComments = appointmentComments;
	}

}
