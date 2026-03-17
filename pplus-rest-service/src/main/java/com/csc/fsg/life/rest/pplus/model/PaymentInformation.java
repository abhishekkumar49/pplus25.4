package com.csc.fsg.life.rest.pplus.model;

import java.util.ArrayList;
import java.util.List;

/* Modifications:  ENH1323 */

public class PaymentInformation {

	private String paymentMethod;
	private String paymentAccount;
	private String statementMethod;
	private String paymentFrequency;
	private String accountNumber;
	private String routingNumber;
	private String status;
	private List<AdditionalEftAllocation> additionalEftAllocation = new ArrayList<AdditionalEftAllocation>();
	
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
	
	public List<AdditionalEftAllocation> getAdditionalEftAllocation() {
		return additionalEftAllocation;
	}

	public void seAadditionalEftAllocation(List<AdditionalEftAllocation> additionalEftAllocation) {
		this.additionalEftAllocation = additionalEftAllocation;
	}
}
