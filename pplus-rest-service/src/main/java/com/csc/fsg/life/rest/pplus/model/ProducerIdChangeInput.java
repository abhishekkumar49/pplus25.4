package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1405 */

public class ProducerIdChangeInput {

	private String oldProducerId;
	private String newProducerId;
	
	public String getOldProducerId() {
		return oldProducerId;
	}
	public void setOldProducerId(String oldProducerId) {
		this.oldProducerId = oldProducerId;
	}
	public String getNewProducerId() {
		return newProducerId;
	}
	public void setNewProducerId(String newProducerId) {
		this.newProducerId = newProducerId;
	}
	
}
