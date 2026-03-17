package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1405 */

public class TaxIdChangeInput {

	private String oldTaxId;
	private String newTaxId;

	public String getOldTaxId() {
		return oldTaxId;
	}

	public void setOldTaxId(String oldTaxId) {
		this.oldTaxId = oldTaxId;
	}

	public String getNewTaxId() {
		return newTaxId;
	}

	public void setNewTaxId(String newTaxId) {
		this.newTaxId = newTaxId;
	}

}
