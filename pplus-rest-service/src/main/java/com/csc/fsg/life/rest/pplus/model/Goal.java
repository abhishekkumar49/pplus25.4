package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;

/* Modifications: ENH1359 */

public class Goal extends ResourceWrapper {

	private String producerProfile;
	private String goalLevel;
	private String goalType;
	private Date targetDate;
	private Date beginDate;
	private Double goalAmount;
	private Date achivementDate;
	private Date statusDate;
	private Double actualAmount;
	private String lastChangedBy;
	private Date lastChangedDate;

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

	public Date getTargetDate() {
		return targetDate;
	}

	public void setTargetDate(Date targetDate) {
		this.targetDate = targetDate;
	}

	public Date getBeginDate() {
		return beginDate;
	}

	public void setBeginDate(Date date) {
		this.beginDate = date;
	}

	public Double getGoalAmount() {
		return goalAmount;
	}

	public void setGoalAmount(Double goalAmount) {
		this.goalAmount = goalAmount;
	}

	public Date getAchivementDate() {
		return achivementDate;
	}

	public void setAchivementDate(Date achivementDate) {
		this.achivementDate = achivementDate;
	}

	public Date getStatusDate() {
		return statusDate;
	}

	public void setStatusDate(Date statusDate) {
		this.statusDate = statusDate;
	}

	public Double getActualAmount() {
		return actualAmount;
	}

	public void setActualAmount(Double actualAmount) {
		this.actualAmount = actualAmount;
	}

	public String getLastChangedBy() {
		return lastChangedBy;
	}

	public void setLastChangedBy(String lastChangedBy) {
		this.lastChangedBy = lastChangedBy;
	}

	public Date getLastChangedDate() {
		return lastChangedDate;
	}

	public void setLastChangedDate(Date lastChangedDate) {
		this.lastChangedDate = lastChangedDate;
	}

}
