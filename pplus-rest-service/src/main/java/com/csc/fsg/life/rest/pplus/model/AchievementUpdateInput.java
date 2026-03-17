package com.csc.fsg.life.rest.pplus.model;

import com.csc.fsg.life.biz.meta.MetaData;

/* Modifications:  ENH1359 */

public class AchievementUpdateInput {

	private String oldAchievement;
	private String newAchievement;
	private String dodMonth;
	private String dodYear;
	private Long numberOfYearsachievementEarned;

	@MetaData(avref = "AchievementCode")
	public String getOldAchievement() {
		return oldAchievement;
	}

	public void setOldAchievement(String oldAchievement) {
		this.oldAchievement = oldAchievement;
	}

	@MetaData(avref = "AchievementCode")
	public String getNewAchievement() {
		return newAchievement;
	}

	public void setNewAchievement(String newAchievement) {
		this.newAchievement = newAchievement;
	}

	@MetaData(avref = "DodMonth")
	public String getDodMonth() {
		return dodMonth;
	}

	public void setDodMonth(String dodMonth) {
		this.dodMonth = dodMonth;
	}

	@MetaData(avref = "DodYear")
	public String getDodYear() {
		return dodYear;
	}

	public void setDodYear(String dodYear) {
		this.dodYear = dodYear;
	}

	public Long getNumberOfYearsachievementEarned() {
		return numberOfYearsachievementEarned;
	}

	public void setNumberOfYearsachievementEarned(Long numberOfYearsachievementEarned) {
		this.numberOfYearsachievementEarned = numberOfYearsachievementEarned;
	}

}
