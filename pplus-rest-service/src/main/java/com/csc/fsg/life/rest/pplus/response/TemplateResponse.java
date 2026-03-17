package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.Template;

/* Modifications: ENH1323 */

public class TemplateResponse extends PPlusBaseResponse {

	private List<Template> templateList;

	public List<Template> getTemplateList() {
		return templateList;
	}

	public void setTemplateList(List<Template> templateList) {
		this.templateList = templateList;
	}
}
