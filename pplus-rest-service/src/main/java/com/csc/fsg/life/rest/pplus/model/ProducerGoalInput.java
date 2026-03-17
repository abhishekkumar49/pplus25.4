package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1359 */

public class ProducerGoalInput {

	private String producerProfile;
	private String goalLevel;
	private String goalType;
	private String targetDate;
	private String beginDate;
	private Double goalAmount;
	private String achivementDate;
	private String statusDate;
	private Double actualAmount;


	public String getProducerProfile() {
		return producerProfile;
	}

	public void setProducerProfile(String producerProfile) {
		this.producerProfile = producerProfile;
	}

	public String getGoalLevel() {
		return goalLevel;
	}

	public void setGoalLevel(String goalLevel) {
		this.goalLevel = goalLevel;
	}

	public String getGoalType() {
		return goalType;
	}

	public void setGoalType(String goalType) {
		this.goalType = goalType;
	}

	public String getTargetDate() {
		return targetDate;
	}

	public void setTargetDate(String targetDate) {
		this.targetDate = targetDate;
	}

	public String getBeginDate() {
		return beginDate;
	}

	public void setBeginDate(String beginDate) {
		this.beginDate = beginDate;
	}

	public Double getGoalAmount() {
		return goalAmount;
	}

	public void setGoalAmount(Double goalAmount) {
		this.goalAmount = goalAmount;
	}

	public String getAchivementDate() {
		return achivementDate;
	}

	public void setAchivementDate(String achivementDate) {
		this.achivementDate = achivementDate;
	}

	public String getStatusDate() {
		return statusDate;
	}

	public void setStatusDate(String statusDate) {
		this.statusDate = statusDate;
	}

	public Double getActualAmount() {
		return actualAmount;
	}

	public void setActualAmount(Double actualAmount) {
		this.actualAmount = actualAmount;
	}
}