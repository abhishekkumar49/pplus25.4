package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1323 */

public class ContedDeleteInput {
	
	protected String state;
	protected String productTraining;
	protected String effectiveDate;
	

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}
	
	public void setProductTraining(String value) {
		this.productTraining = value;
	}

	public String getProductTraining() {
		return this.productTraining;
	}

	public void setEffectiveDate(String value) {
		this.effectiveDate = value;
	}

	public String getEffectiveDate() {
		return this.effectiveDate;
	}
}
