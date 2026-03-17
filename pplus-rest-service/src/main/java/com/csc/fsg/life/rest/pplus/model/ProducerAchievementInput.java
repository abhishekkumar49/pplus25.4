package com.csc.fsg.life.rest.pplus.model;

import com.csc.fsg.life.biz.meta.MetaData;

/* Modifications:  ENH1359 */

public class ProducerAchievementInput {

	private String achievement;
	private String dodMonth;
	private String dodYear;
	private Long numberOfYearsachievementEarned;
	
	@MetaData (avref="AchievementCode")
	public String getAchievement() {
		return achievement;
	}
	
	public void setAchievement(String achievement) {
		this.achievement = achievement;
	}
	
	@MetaData (avref="DodMonth")
	public String getDodMonth() {
		return dodMonth;
	}
	
	public void setDodMonth(String dodMonth) {
		this.dodMonth = dodMonth;
	}
	
	@MetaData (avref="DodYear")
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
