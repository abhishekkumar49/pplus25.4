package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.TemplateAgreement;

/* Modifications: ENH1323 */

public class TemplateAgreementResponse extends PPlusBaseResponse {

	private List<TemplateAgreement> templateAgreementsList;

	public List<TemplateAgreement> getTemplateAgreementList() {
		return templateAgreementsList;
	}

	public void setTemplateAgreementList(List<TemplateAgreement> templateAgreementsList) {
		this.templateAgreementsList = templateAgreementsList;
	}

}
