package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1332 */

public class Note extends ResourceWrapper {

	private String companycode;
	private String agencyNumber;
	private String noteType;
	private String changeDate;
	private String beginDate;
	private String endDate;
	private String noteResolution;
	private String noteSeverity;
	private String textArea;

	public String getCompanycode() {
		return companycode;
	}

	public void setCompanycode(String companycode) {
		this.companycode = companycode;
	}

	public String getChangeDate() {
		return changeDate;
	}

	public void setChangeDate(String changeDate) {
		this.changeDate = changeDate;
	}

	public String getAgencyNumber() {
		return agencyNumber;
	}

	public void setAgencyNumber(String agencyNumber) {
		this.agencyNumber = agencyNumber;
	}

	public String getNoteType() {
		return noteType;
	}

	public void setNoteType(String noteType) {
		this.noteType = noteType;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getNoteResolution() {
		return noteResolution;
	}

	public void setNoteResolution(String noteResolution) {
		this.noteResolution = noteResolution;
	}

	public String getNoteSeverity() {
		return noteSeverity;
	}

	public void setNoteSeverity(String noteSeverity) {
		this.noteSeverity = noteSeverity;
	}

	public String getTextArea() {
		return textArea;
	}

	public void setTextArea(String textArea) {
		this.textArea = textArea;
	}

	public String getBeginDate() {
		return beginDate;
	}

	public void setBeginDate(String beginDate) {
		this.beginDate = beginDate;
	}

}
