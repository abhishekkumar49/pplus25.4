package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1323 */

public class ProducerBalanceAdjustmentInput {
	
	private String eventDate;
	private String checkNumber;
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
	

	public String getEventDate() {
		return eventDate;
	}

	public void setEventDate(String eventDate) {
		this.eventDate = eventDate;
	}

	public String getCheckNumber() {
		return checkNumber;
	}

	public void setCheckNumber(String checkNumber) {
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
}
