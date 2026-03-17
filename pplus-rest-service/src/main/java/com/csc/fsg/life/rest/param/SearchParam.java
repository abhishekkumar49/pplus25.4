package com.csc.fsg.life.rest.param;

public class SearchParam {
	
	private String policyNumber;
	private String producerType;
	private String payHoldIndicator;
	private String dateBasedOn;
	private String startDate;
	private String endDate;
	
	public String getPolicyNumber() {
		return policyNumber;
	}
	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}
	public String getProducerType() {
		return producerType;
	}
	public void setProducerType(String producerType) {
		this.producerType = producerType;
	}
	public String getPayHoldIndicator() {
		return payHoldIndicator;
	}
	public void setPayHoldIndicator(String payHoldIndicator) {
		this.payHoldIndicator = payHoldIndicator;
	}
	public String getDateBasedOn() {
		return dateBasedOn;
	}
	public void setDateBasedOn(String dateBasedOn) {
		this.dateBasedOn = dateBasedOn;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	
	
}
