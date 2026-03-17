package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1323 */

public class TemplateAgreementFlexComp {

	private String productGrouping;
	private String flexCompSchemaType;
	private String flexCompSchemaId;

	public void setProductGrouping(String value) {
		this.productGrouping = value;
	}

	public String getProductGrouping() {
		return this.productGrouping;
	}

	public void setFlexCompSchemaType(String value) {
		this.flexCompSchemaType = value;
	}

	public String getFlexCompSchemaType() {
		return this.flexCompSchemaType;
	}

	public void setFlexCompSchemaId(String value) {
		this.flexCompSchemaId = value;
	}

	public String getFlexCompSchemaId() {
		return this.flexCompSchemaId;
	}
}
