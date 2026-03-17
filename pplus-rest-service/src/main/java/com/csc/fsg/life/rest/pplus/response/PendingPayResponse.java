package com.csc.fsg.life.rest.pplus.response;

import java.time.LocalDate;
import java.util.List;

import com.csc.fsg.life.rest.pplus.model.Payment;

/* Modifications: ENH1332 */

public class PendingPayResponse extends PPlusBaseResponse {

	private String companyCode;
	private String producerID;
	private String netPendingPayBalanceAmount;
	private String prevAccountBalanceAmount;
	private LocalDate nextScheduledPayDate;

	private List<Payment> payments;

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getProducerID() {
		return producerID;
	}

	public void setProducerID(String producerID) {
		this.producerID = producerID;
	}

	public String getNetPendingPayBalanceAmount() {
		return netPendingPayBalanceAmount;
	}

	public void setNetPendingPayBalanceAmount(String netPendingPayBalanceAmount) {
		this.netPendingPayBalanceAmount = netPendingPayBalanceAmount;
	}

	public String getPrevAccountBalanceAmount() {
		return prevAccountBalanceAmount;
	}

	public void setPrevAccountBalanceAmount(String prevAccountBalanceAmount) {
		this.prevAccountBalanceAmount = prevAccountBalanceAmount;
	}

	public LocalDate getNextScheduledPayDate() {
		return nextScheduledPayDate;
	}

	public void setNextScheduledPayDate(LocalDate nextScheduledPayDate) {
		this.nextScheduledPayDate = nextScheduledPayDate;
	}

	public List<Payment> getPayments() {
		return payments;
	}

	public void setPayments(List<Payment> payments) {
		this.payments = payments;
	}

}
