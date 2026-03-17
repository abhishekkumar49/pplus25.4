package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.Goal;

/* Modifications: ENH1359 */

public class ProducerGoalResponse extends PPlusBaseResponse{

	
	private List<Goal> goalList;

	public List<Goal> getGoalList() {
		return goalList;
	}

	public void setGoalList(List<Goal> goalList) {
		this.goalList = goalList;
	}
}
