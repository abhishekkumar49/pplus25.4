package com.csc.fsg.life.rest.pplus.model;

import java.util.List;

import com.csc.fsg.life.biz.meta.MetaData;

/* Modifications : ENH1359 */

public class ProducerPayInformationUpdate {

	private String paymentMethod;
	private String paymentAccount;
	private String statementMethod;
	private String paymentFrequency;
	private String accountNumber;
	private String routingNumber;
	private String status;
	private List<AdditionalEftAllocationView> additionalEftAllocationView;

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

	@MetaData(avref = "FrequencyCode")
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
	
	public List<AdditionalEftAllocationView> getAdditionalEftAllocationView() {
		return additionalEftAllocationView;
	}

	public void setAdditionalEftAllocationView(List<AdditionalEftAllocationView> additionalEftAllocationView) {
		this.additionalEftAllocationView = additionalEftAllocationView;
	}
	
}
