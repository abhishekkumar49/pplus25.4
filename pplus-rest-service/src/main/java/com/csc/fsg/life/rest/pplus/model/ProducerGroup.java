package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1359 */

public class ProducerGroup {
	
	private String writingProducerId;
	private String writingProducerProfile;
	private String split;
	private Double rate;
	private String paidProducerLevel;
	
	public String getWritingProducerId() {
		return writingProducerId;
	}

	public void setWritingProducerId(String writingProducerId) {
		this.writingProducerId = writingProducerId;
	}
	
	public String getWritingProducerProfile() {
		return writingProducerProfile;
	}

	public void setWritingProducerProfile(String writingProducerProfile) {
		this.writingProducerProfile = writingProducerProfile;
	}
	
	public String getSplit() {
		return split;
	}

	public void setSplit(String split) {
		this.split = split;
	}
	
	public Double getRate() {
		return rate;
	}

	public void setRate(Double rate) {
		this.rate = rate;
	}
	
	public String getPaidProducerLevel() {
		return paidProducerLevel;
	}

	public void setPaidProducerLevel(String paidProducerLevel) {
		this.paidProducerLevel = paidProducerLevel;
	}
}
