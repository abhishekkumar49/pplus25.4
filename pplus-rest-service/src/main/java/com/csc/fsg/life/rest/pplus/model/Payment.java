package com.csc.fsg.life.rest.pplus.model;

import java.time.LocalDate;
import java.util.Date;

import com.csc.fsg.life.rest.util.RestDateHelper;
import com.fasterxml.jackson.annotation.JsonSetter;

/* Modifications: ENH1332 */ 

public class Payment extends ResourceWrapper {

	private String paidAgentId;
	private LocalDate processDate;
	private LocalDate effectiveDate;
	private String policyNumber;
	private String transId;
	private String distributedAgentId;
	private String distributedAccountId;
	private String originalTrxCode;
	private String reversalCode;
	private String paidAgentNumber;
	private String distributionSplit;
	private String debitCreditInd;
	private String contraPremiumInd;
	private String heldIndicator;
	private String realAmountPaid;
	
	public String getPaidAgentId() {
		return paidAgentId;
	}

	public void setPaidAgentId(String paidAgentId) {
		this.paidAgentId = paidAgentId;
	}

	public LocalDate getProcessDate() {
		return processDate;
	}
	
	/*
	 * @JsonSetter("processDate") public void setProcessDate(LocalDate processDate)
	 * { this.processDate = processDate; }
	 */

	public void setProcessDate(Date processDate) {
		this.processDate = RestDateHelper.toLocalDate(processDate);
	}
	 

	public LocalDate getEffectiveDate() {
		return effectiveDate;
	}
	/*
	 * public void setEffectiveDate(LocalDate effectiveDate) { this.effectiveDate =
	 * effectiveDate; }
	 */

	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = RestDateHelper.toLocalDate(effectiveDate);
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getTransId() {
		return transId;
	}

	public void setTransId(String transId) {
		this.transId = transId;
	}

	public String getDistributedAgentId() {
		return distributedAgentId;
	}

	public void setDistributedAgentId(String distributedAgentId) {
		this.distributedAgentId = distributedAgentId;
	}

	public String getDistributedAccountId() {
		return distributedAccountId;
	}

	public void setDistributedAccountId(String distributedAccountId) {
		this.distributedAccountId = distributedAccountId;
	}

	public String getOriginalTrxCode() {
		return originalTrxCode;
	}

	public void setOriginalTrxCode(String originalTrxCode) {
		this.originalTrxCode = originalTrxCode;
	}

	public String getReversalCode() {
		return reversalCode;
	}

	public void setReversalCode(String reversalCode) {
		this.reversalCode = reversalCode;
	}

	public String getPaidAgentNumber() {
		return paidAgentNumber;
	}

	public void setPaidAgentNumber(String paidAgentNumber) {
		this.paidAgentNumber = paidAgentNumber;
	}

	public String getDistributionSplit() {
		return distributionSplit;
	}

	public void setDistributionSplit(String distributionSplit) {
		this.distributionSplit = distributionSplit;
	}

	public String getDebitCreditInd() {
		return debitCreditInd;
	}

	public void setDebitCreditInd(String debitCreditInd) {
		this.debitCreditInd = debitCreditInd;
	}

	public String getContraPremiumInd() {
		return contraPremiumInd;
	}

	public void setContraPremiumInd(String contraPremiumInd) {
		this.contraPremiumInd = contraPremiumInd;
	}

	public String getHeldIndicator() {
		return heldIndicator;
	}

	public void setHeldIndicator(String heldIndicator) {
		this.heldIndicator = heldIndicator;
	}

	public String getRealAmountPaid() {
		return realAmountPaid;
	}

	public void setRealAmountPaid(String realAmountPaid) {
		this.realAmountPaid = realAmountPaid;
	}
}
