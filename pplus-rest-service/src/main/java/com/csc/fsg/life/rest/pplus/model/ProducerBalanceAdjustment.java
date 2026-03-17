package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;

/* Modifications: ENH1323 */

public class ProducerBalanceAdjustment extends ResourceWrapper {
	
	private Double primaryAccountBalance;
	private Double deficitAccount1Balance;
	private Double deficitAccount2Balance;
	private Double deferredAccountBalance;
	private Date eventDate;
	private Long checkNumber;
	private String checkDate;
	private String accountAffected;
	private String debitCreditCode;
	private Double amount;
	private String earningsSourceR;
	private String businessCodeR;
	private String descriptionOfTransaction;
	private String reasonCode;
	private String generateAccountingEntries;
	private String generalLedgerAccountNumber;
	private String assigneeTaxID;
	private String companyCode;
	private String agentId;
	

	public Double getPrimaryAccountBalance() {
		return primaryAccountBalance;
	}

	public void setPrimaryAccountBalance(Double primaryAccountBalance) {
		this.primaryAccountBalance = primaryAccountBalance;
	}
	
	public Double getDeficitAccount1Balance() {
		return deficitAccount1Balance;
	}

	public void setDeficitAccount1Balance(Double deficitAccount1Balance) {
		this.deficitAccount1Balance = deficitAccount1Balance;
	}
	
	public Double getDeficitAccount2Balance() {
		return deficitAccount2Balance;
	}

	public void setDeficitAccount2Balance(Double deficitAccount2Balance) {
		this.deficitAccount2Balance = deficitAccount2Balance;
	}
	
	public Double getDeferredAccountBalance() {
		return deferredAccountBalance;
	}

	public void setDeferredAccountBalance(Double deferredAccountBalance) {
		this.deferredAccountBalance = deferredAccountBalance;
	}
	
	public Date getEventDate() {
		return eventDate;
	}

	public void setEventDate(Date value) {
		this.eventDate = value;
	}

	public Long getCheckNumber() {
		return checkNumber;
	}

	public void setCheckNumber(Long checkNumber) {
		this.checkNumber = checkNumber;
	}
	
	public String getCheckDate() {
		return checkDate;
	}

	public void setCheckDate(String checkDate) {
		this.checkDate = checkDate;
	}
	
	public String getAccountAffected() {
		return accountAffected;
	}

	public void setAccountAffected(String accountAffected) {
		this.accountAffected = accountAffected;
	}
	
	public String getDebitCreditCode() {
		return debitCreditCode;
	}

	public void setDebitCreditCode(String debitCreditCode) {
		this.debitCreditCode = debitCreditCode;
	}
	
	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}
	
	public String getEarningsSourceR() {
		return earningsSourceR;
	}

	public void setEarningsSourceR(String earningsSourceR) {
		this.earningsSourceR = earningsSourceR;
	}
	
	public String getBusinessCodeR() {
		return businessCodeR;
	}

	public void setBusinessCodeR(String businessCodeR) {
		this.businessCodeR = businessCodeR;
	}
	
	public String getDescriptionOfTransaction() {
		return descriptionOfTransaction;
	}

	public void setDescriptionOfTransaction(String descriptionOfTransaction) {
		this.descriptionOfTransaction = descriptionOfTransaction;
	}
	
	public String getReasonCode() {
		return reasonCode;
	}

	public void setReasonCode(String reasonCode) {
		this.reasonCode = reasonCode;
	}
	
	public String getGenerateAccountingEntries() {
		return generateAccountingEntries;
	}

	public void setGenerateAccountingEntries(String generateAccountingEntries) {
		this.generateAccountingEntries = generateAccountingEntries;
	}
	
	public String getGeneralLedgerAccountNumber() {
		return generalLedgerAccountNumber;
	}

	public void setGeneralLedgerAccountNumber(String generalLedgerAccountNumber) {
		this.generalLedgerAccountNumber = generalLedgerAccountNumber;
	}
	
	public String getAssigneeTaxID() {
		return assigneeTaxID;
	}

	public void setAssigneeTaxID(String assigneeTaxID) {
		this.assigneeTaxID = assigneeTaxID;
	}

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
}
