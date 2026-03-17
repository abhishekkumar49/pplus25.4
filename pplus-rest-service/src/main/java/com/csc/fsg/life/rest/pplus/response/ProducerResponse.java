package com.csc.fsg.life.rest.pplus.response;

import com.csc.fsg.life.rest.pplus.model.MasterProducer;
import com.csc.fsg.life.rest.pplus.model.Producer;

/* Modifications: ENH1323 */

public class ProducerResponse extends PPlusBaseResponse {
	
	private Producer producerData;
	private MasterProducer masterProducer;
	
	public Producer getProducerData() {
		return producerData;
	}

	public void setProducerData(Producer producerData) {
		this.producerData = producerData;
	}
	
	public MasterProducer getMasterProducer() {
		return masterProducer;
	}

	public void setMasterProducer(MasterProducer masterProducer) {
		this.masterProducer = masterProducer;
	}
}
