package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1323 */

public class ContedInput {

	protected String state;
	protected String productTraining;
	protected String effectiveDate;
	protected String expirationDate;
	protected String numberOfHours;
	protected String userId;
	protected String registrationSubmitDate;
	protected String registrationStatus;
	protected String courseCompletionDate;

	public void setState(String value) {
		this.state = value;
	}

	public String getState() {
		return this.state;
	}

	public void setProductTraining(String value) {
		this.productTraining = value;
	}

	public String getProductTraining() {
		return this.productTraining;
	}

	public void setEffectiveDate(String value) {
		this.effectiveDate = value;
	}

	public String getEffectiveDate() {
		return this.effectiveDate;
	}

	public void setExpirationDate(String value) {
		this.expirationDate = value;
	}

	public String getExpirationDate() {
		return this.expirationDate;
	}

	public void setNumberOfHours(String value) {
		this.numberOfHours = value;
	}

	public String getNumberOfHours() {
		return this.numberOfHours;
	}

	public void setUserId(String value) {
		this.userId = value;
	}

	public String getUserId() {
		return this.userId;
	}

	public void setRegistrationSubmitDate(String value) {
		this.registrationSubmitDate = value;
	}

	public String getRegistrationSubmitDate() {
		return this.registrationSubmitDate;
	}

	public void setCourseCompletionDate(String value) {
		this.courseCompletionDate = value;
	}

	public String getCourseCompletionDate() {
		return this.courseCompletionDate;
	}

	public void setRegistrationStatus(String value) {
		this.registrationStatus = value;
	}

	public String getRegistrationStatus() {
		return this.registrationStatus;
	}
}
