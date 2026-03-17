package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1323 */

public class AppointmentLoaInput {
	protected String apptLoa;
	protected String effectiveDate;
	protected String status;
	protected String terminationDate;
	protected String terminationReason;
	protected String loaComment;

	public String getApptLoa() {
		return apptLoa;
	}

	public void setApptLoa(String apptLoa) {
		this.apptLoa = apptLoa;
	}

	public String getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getTerminationDate() {
		return terminationDate;
	}

	public void setTerminationDate(String terminationDate) {
		this.terminationDate = terminationDate;
	}

	public String getTerminationReason() {
		return terminationReason;
	}

	public void setTerminationReason(String terminationReason) {
		this.terminationReason = terminationReason;
	}

	public String getLoaComment() {
		return loaComment;
	}

	public void setLoaComment(String loaComment) {
		this.loaComment = loaComment;
	}

}
