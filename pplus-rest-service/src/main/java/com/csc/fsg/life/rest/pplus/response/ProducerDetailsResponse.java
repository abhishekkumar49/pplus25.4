package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.ProducerDetailsRecord;

/* Modifications: ENH1332 */

public class ProducerDetailsResponse extends PPlusBaseResponse {
	private List<ProducerDetailsRecord> producerDetailsRecords;

	public List<ProducerDetailsRecord> getProducerDetailsRecords() {
		return producerDetailsRecords;
	}

	public void setProducerDetailsRecords(List<ProducerDetailsRecord> producerDetailsRecords) {
		this.producerDetailsRecords = producerDetailsRecords;
	}

}
