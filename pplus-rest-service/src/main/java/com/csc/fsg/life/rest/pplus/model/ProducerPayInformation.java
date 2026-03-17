package com.csc.fsg.life.rest.pplus.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* Modifications : ENH1359 */

public class ProducerPayInformation extends ResourceWrapper {

	private String companyCode;
	private String agentId;
	private String paymentMethod;
	private String paymentAccount;
	private String statementMethod;
	private String paymentFrequency;
	private String accountNumber;
	private String routingNumber;
	private String status;
	private Date lastPayDate;
	private Date nextPayDate;
	private String lastChangedBy;
	private Date lastChangedDate;
	private List<AdditionalEftAllocationView> additionalEftAllocation = new ArrayList<AdditionalEftAllocationView>();

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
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

	public Date getLastPayDate() {
		return lastPayDate;
	}

	public void setLastPayDate(Date lastPayDate) {
		this.lastPayDate = lastPayDate;
	}

	public Date getNextPayDate() {
		return nextPayDate;
	}

	public void setNextPayDate(Date nextPayDate) {
		this.nextPayDate = nextPayDate;
	}

	public String getLastChangedBy() {
		return lastChangedBy;
	}

	public void setLastChangedBy(String lastChangedBy) {
		this.lastChangedBy = lastChangedBy;
	}

	public Date getLastChangedDate() {
		return lastChangedDate;
	}

	public void setLastChangedDate(Date lastChangedDate) {
		this.lastChangedDate = lastChangedDate;
	}

	public List<AdditionalEftAllocationView> getAdditionalEftAllocation() {
		return additionalEftAllocation;
	}

	public void setAdditionalEftAllocationList(List<AdditionalEftAllocationView> additionalEftAllocation) {
		this.additionalEftAllocation = additionalEftAllocation;
	}
}
