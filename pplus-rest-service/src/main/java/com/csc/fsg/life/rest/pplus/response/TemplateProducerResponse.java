package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.TemplateProducer;

/* Modifications: ENH1323 */

public class TemplateProducerResponse extends PPlusBaseResponse {
	private List<TemplateProducer> templateProducerList;

	public List<TemplateProducer> getTemplateProducerList() {
		return templateProducerList;
	}

	public void setTemplateProducerList(List<TemplateProducer> templateProducerList) {
		this.templateProducerList = templateProducerList;
	}

}
