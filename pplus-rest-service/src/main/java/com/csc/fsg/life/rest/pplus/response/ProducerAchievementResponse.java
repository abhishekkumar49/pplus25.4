package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.Achievement;

/* Modifications: ENH1359 */

public class ProducerAchievementResponse extends PPlusBaseResponse{

	private List<Achievement> achievementList;

	public List<Achievement> getAchievementList() {
		return achievementList;
	}

	public void setAchievementList(List<Achievement> achievementList) {
		this.achievementList = achievementList;
	}
}
