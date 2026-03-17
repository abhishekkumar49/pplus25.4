package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1332 */

public class NoteInput {

	private String noteType;
	private String distTableId;
	private String beginDate;
	private String endDate;
	private String noteResolution;
	private String noteSeverity;
	private String textArea;

	public String getDistTableId() {
		return distTableId;
	}

	public void setDistTableId(String distTableId) {
		this.distTableId = distTableId;
	}

	public String getNoteType() {
		return noteType;
	}

	public void setNoteType(String noteType) {
		this.noteType = noteType;
	}

	public String getBeginDate() {
		return beginDate;
	}

	public void setBeginDate(String beginDate) {
		this.beginDate = beginDate;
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
}
