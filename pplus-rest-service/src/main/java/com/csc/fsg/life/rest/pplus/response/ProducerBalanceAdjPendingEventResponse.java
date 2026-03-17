package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.ProducerBalanceAdjustment;

/*Modifications: ENH1323 */

public class ProducerBalanceAdjPendingEventResponse extends PPlusBaseResponse {

	private List<ProducerBalanceAdjustment> prodBalAdjList;

	public List<ProducerBalanceAdjustment> getProdBalAdjList() {
		return prodBalAdjList;
	}

	public void setProdBalAdjList(List<ProducerBalanceAdjustment> prodBalAdjList) {
		this.prodBalAdjList = prodBalAdjList;
	}

}
