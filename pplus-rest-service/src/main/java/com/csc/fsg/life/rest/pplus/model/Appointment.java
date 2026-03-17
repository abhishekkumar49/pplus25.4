package com.csc.fsg.life.rest.pplus.model;

import java.sql.Timestamp;
import java.util.Date;

/* Modifications: ENH1323 */

public class Appointment extends ResourceWrapper {

	private String mstrCompanyCode;
	private String mstrAgentId;
	private String statutoryCompanyCode;
	private String stateCode;
	private String appointmentType;
	private String corporateTaxOrAgentId;
	private String apptLastChangedId;
	private Date apptLastChangedDate;
	private String AppointmentComment;
	private Timestamp timeStamp;

	private String loaCode;
	private Date appointmentLoaTermDate;
	private Date appointmentLoaEffDate;
	private String appointmentLoaStatus;
	private String appointmentLoaTermReason;
	private String loaLastChangeOperator;
	private Date loaLastChangedDte;
	private String loaComment;
	private Timestamp loaTimeStamp;
	private Date appointmentLoaCompletionDate;
	private Date appointmentLoaSubmitDate;
	private String apptRequestStatus;
	private String licenseNumber;
	private String companyCode;
	private String agentId;

	public String getMstrCompanyCode() {
		return mstrCompanyCode;
	}

	public void setMstrCompanyCode(String mstrCompanyCode) {
		this.mstrCompanyCode = mstrCompanyCode;
	}

	public String getMstrAgentId() {
		return mstrAgentId;
	}

	public void setMstrAgentId(String mstrAgentId) {
		this.mstrAgentId = mstrAgentId;
	}

	public String getStatutoryCompanyCode() {
		return statutoryCompanyCode;
	}

	public void setStatutoryCompanyCode(String statutoryCompanyCode) {
		this.statutoryCompanyCode = statutoryCompanyCode;
	}

	public String getStateCode() {
		return stateCode;
	}

	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	public String getAppointmentType() {
		return appointmentType;
	}

	public void setAppointmentType(String appointmentType) {
		this.appointmentType = appointmentType;
	}

	public String getCorporateTaxOrAgentId() {
		return corporateTaxOrAgentId;
	}

	public void setCorporateTaxOrAgentId(String corporateTaxOrAgentId) {
		this.corporateTaxOrAgentId = corporateTaxOrAgentId;
	}

	public String getApptLastChangedId() {
		return apptLastChangedId;
	}

	public void setApptLastChangedId(String apptLastChangedId) {
		this.apptLastChangedId = apptLastChangedId;
	}

	public Date getApptLastChangedDate() {
		return apptLastChangedDate;
	}

	public void setApptLastChangedDate(Date apptLastChangedDate) {
		this.apptLastChangedDate = apptLastChangedDate;
	}

	public String getAppointmentComment() {
		return AppointmentComment;
	}

	public void setAppointmentComment(String appointmentComment) {
		AppointmentComment = appointmentComment;
	}

	public Timestamp getTimeStamp() {
		return timeStamp;
	}

	public void setTimeStamp(Timestamp timeStamp) {
		this.timeStamp = timeStamp;
	}

	public String getLoaCode() {
		return loaCode;
	}

	public void setLoaCode(String loaCode) {
		this.loaCode = loaCode;
	}

	public Date getAppointmentLoaTermDate() {
		return appointmentLoaTermDate;
	}

	public void setAppointmentLoaTermDate(Date appointmentLoaTermDate) {
		this.appointmentLoaTermDate = appointmentLoaTermDate;
	}

	public Date getAppointmentLoaEffDate() {
		return appointmentLoaEffDate;
	}

	public void setAppointmentLoaEffDate(Date appointmentLoaEffDate) {
		this.appointmentLoaEffDate = appointmentLoaEffDate;
	}

	public String getAppointmentLoaStatus() {
		return appointmentLoaStatus;
	}

	public void setAppointmentLoaStatus(String appointmentLoaStatus) {
		this.appointmentLoaStatus = appointmentLoaStatus;
	}

	public String getAppointmentLoaTermReason() {
		return appointmentLoaTermReason;
	}

	public void setAppointmentLoaTermReason(String appointmentLoaTermReason) {
		this.appointmentLoaTermReason = appointmentLoaTermReason;
	}

	public String getLoaLastChangeOperator() {
		return loaLastChangeOperator;
	}

	public void setLoaLastChangeOperator(String loaLastChangeOperator) {
		this.loaLastChangeOperator = loaLastChangeOperator;
	}

	public Date getLoaLastChangedDte() {
		return loaLastChangedDte;
	}

	public void setLoaLastChangedDte(Date loaLastChangedDte) {
		this.loaLastChangedDte = loaLastChangedDte;
	}

	public String getLoaComment() {
		return loaComment;
	}

	public void setLoaComment(String loaComment) {
		this.loaComment = loaComment;
	}

	public Timestamp getLoaTimeStamp() {
		return loaTimeStamp;
	}

	public void setLoaTimeStamp(Timestamp loaTimeStamp) {
		this.loaTimeStamp = loaTimeStamp;
	}

	public Date getAppointmentLoaCompletionDate() {
		return appointmentLoaCompletionDate;
	}

	public void setAppointmentLoaCompletionDate(Date appointmentLoaCompletionDate) {
		this.appointmentLoaCompletionDate = appointmentLoaCompletionDate;
	}

	public Date getAppointmentLoaSubmitDate() {
		return appointmentLoaSubmitDate;
	}

	public void setAppointmentLoaSubmitDate(Date appointmentLoaSubmitDate) {
		this.appointmentLoaSubmitDate = appointmentLoaSubmitDate;
	}

	public String getApptRequestStatus() {
		return apptRequestStatus;
	}

	public void setApptRequestStatus(String apptRequestStatus) {
		this.apptRequestStatus = apptRequestStatus;
	}

	public String getLicenseNumber() {
		return licenseNumber;
	}

	public void setLicenseNumber(String licenseNumber) {
		this.licenseNumber = licenseNumber;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

}
