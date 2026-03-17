package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.TemplateContract;

/* Modifications: ENH1323 */

public class TemplateContractResponse extends PPlusBaseResponse {

	private List<TemplateContract> templateContractsList;

	public List<TemplateContract> getTemplateList() {
		return templateContractsList;
	}

	public void setTemplateList(List<TemplateContract> templateContractsList) {
		this.templateContractsList = templateContractsList;
	}

}
