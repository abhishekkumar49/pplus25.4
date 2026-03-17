package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1359 */

public class GoalDeleteInput {

	protected String goalLevel;
	protected String producerProfile;
	protected String goalType;
	protected Double goalAmount;
	protected String beginDate;
	protected String targetDate;

	public String getGoalLevel() {
		return goalLevel;
	}

	public void setGoalLevel(String goalLevel) {
		this.goalLevel = goalLevel;
	}

	public String getProducerProfile() {
		return producerProfile;
	}

	public void setProducerProfile(String producerProfile) {
		this.producerProfile = producerProfile;
	}

	public String getGoalType() {
		return goalType;
	}

	public void setGoalType(String goalType) {
		this.goalType = goalType;
	}

	public Double getGoalAmount() {
		return goalAmount;
	}

	public void setGoalAmount(Double goalAmount) {
		this.goalAmount = goalAmount;
	}

	public String getBeginDate() {
		return beginDate;
	}

	public void setBeginDate(String beginDate) {
		this.beginDate = beginDate;
	}

	public String getTargetDate() {
		return targetDate;
	}

	public void setTargetDate(String targetDate) {
		this.targetDate = targetDate;
	}
}
