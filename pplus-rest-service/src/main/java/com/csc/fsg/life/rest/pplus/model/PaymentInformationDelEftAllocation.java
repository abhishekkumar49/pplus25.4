package com.csc.fsg.life.rest.pplus.model;

/* Modifications:  ENH1371 */

public class PaymentInformationDelEftAllocation {

	private String paymentMethod;
	private String paymentAccount;
	private String statementMethod;
	private String paymentFrequency;
	private String accountNumber;
	private String routingNumber;
	private String status;
	private AdditionalEftAllocationViewDel additionalEftAllocationDel;
	
	public AdditionalEftAllocationViewDel getAdditionalEftAllocationDel() {
		return additionalEftAllocationDel;
	}

	public void setAdditionalEftAllocationDel(AdditionalEftAllocationViewDel additionalEftAllocationDel) {
		this.additionalEftAllocationDel = additionalEftAllocationDel;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getPaymentAccount() {
		return paymentAccount;
	}

	public void setPaymentAccount(String paymentAccount) {
		this.paymentAccount = paymentAccount;
	}

	public String getStatementMethod() {
		return statementMethod;
	}

	public void setStatementMethod(String statementMethod) {
		this.statementMethod = statementMethod;
	}

	public String getPaymentFrequency() {
		return paymentFrequency;
	}

	public void setPaymentFrequency(String paymentFrequency) {
		this.paymentFrequency = paymentFrequency;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getRoutingNumber() {
		return routingNumber;
	}

	public void setRoutingNumber(String routingNumber) {
		this.routingNumber = routingNumber;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
}
