package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.ProducerPayInformation;

/* Modifications : ENH1359 */

public class ProducerPayInfoResponse extends PPlusBaseResponse{

private List<ProducerPayInformation> producerPayInformationList;
	
	public List<ProducerPayInformation> getProducerPayInformationList() {
		return producerPayInformationList;
	}

	public void setProducerPayInformationList(List<ProducerPayInformation> producerPayInformationList) {
		this.producerPayInformationList = producerPayInformationList;
	}
}
