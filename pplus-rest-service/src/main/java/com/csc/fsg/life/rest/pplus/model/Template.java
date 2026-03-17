package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1323 */

public class Template extends ResourceWrapper {

	private String templateId;
	private String templateName;

	public String getTemplateId() {
		return templateId;
	}

	public void setTemplateId(String templateId) {
		this.templateId = templateId;
	}

	public String getTemplateName() {
		return templateName;
	}

	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}
}
