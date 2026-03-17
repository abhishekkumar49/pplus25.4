package com.csc.fsg.life.rest.pplus.model;

import com.csc.fsg.life.biz.meta.MetaData;

/* Modifications : ENH1359 */

public class ProducerAltNamesDeleteInput {

	private String producerNameType;

	@MetaData(avref = "ProdNameType")
	public String getProducerNameType() {
		return producerNameType;
	}

	public void setProducerNameType(String producerNameType) {
		this.producerNameType = producerNameType;
	}
	
}
