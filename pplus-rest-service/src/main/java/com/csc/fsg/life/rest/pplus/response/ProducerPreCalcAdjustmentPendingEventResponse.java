package com.csc.fsg.life.rest.pplus.response;

/* Modifications : ENH1359 */

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.ProducerPreCalcAdjustment;

public class ProducerPreCalcAdjustmentPendingEventResponse  extends PPlusBaseResponse{

	private List<ProducerPreCalcAdjustment> prodPreCalcAdjList;

	public List<ProducerPreCalcAdjustment> getProdPreCalcAdjList() {
		return prodPreCalcAdjList;
	}

	public void setProdPreCalcAdjList(List<ProducerPreCalcAdjustment> prodPreCalcAdjList) {
		this.prodPreCalcAdjList = prodPreCalcAdjList;
	}

}
