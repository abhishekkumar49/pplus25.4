package com.csc.fsg.life.rest.pplus.response;

import com.csc.fsg.life.rest.pplus.model.ProducerBalanceAdjustmentInitData;

/* Modifications: ENH1323 */

public class ProducerBalanceAdjustmentResponse extends PPlusBaseResponse {

	private ProducerBalanceAdjustmentInitData producerBalanceAdjustmentInitData;

	public ProducerBalanceAdjustmentInitData getProducerBalanceAdjustmentInitData() {
		return producerBalanceAdjustmentInitData;
	}

	public void setProducerBalanceAdjustmentInitData(ProducerBalanceAdjustmentInitData producerBalanceAdjustmentInitData) {
		this.producerBalanceAdjustmentInitData = producerBalanceAdjustmentInitData;
	}

}
