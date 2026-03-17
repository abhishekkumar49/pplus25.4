package com.csc.fsg.life.rest.pplus.model;

/* Modifications : ENH1359 */

public class AdditionalEftAllocationView {

	private String priority;
	private String paymentAccount;
	private String amountOrPercent;
	private Double allocationAmount;
	private String eftRoutingNumber;
	private String eftAccountNumber;
	private String eftStatus;
	
	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}


	public String getPaymentAccount() {
		return paymentAccount;
	}

	public void setPaymentAccount(String paymentAccount) {
		this.paymentAccount = paymentAccount;
	}

	public String getAmountOrPercent() {
		return amountOrPercent;
	}

	public void setAmountOrPercent(String amountOrPercent) {
		this.amountOrPercent = amountOrPercent;
	}
	
	public Double getAllocationAmount() {
		return allocationAmount;
	}

	public void setAllocationAmount(Double allocationAmount) {
		this.allocationAmount = allocationAmount;
	}
	
	public String getEftRoutingNumber() {
		return eftRoutingNumber;
	}

	public void setEftRoutingNumber(String eftRoutingNumber) {
		this.eftRoutingNumber = eftRoutingNumber;
	}
	
	public String getEftAccountNumber() {
		return eftAccountNumber;
	}

	public void setEftAccountNumber(String eftAccountNumber) {
		this.eftAccountNumber = eftAccountNumber;
	}
	
	public String getEftStatus() {
		return eftStatus;
	}

	public void setEftStatus(String eftStatus) {
		this.eftStatus = eftStatus;
	}
}
