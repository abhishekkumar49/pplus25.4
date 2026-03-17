package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;

/* Modifications: ENH1359 */

public class PolicySequence {

	private Long sequence;
	private Long duration;
	private Date effectiveDate;
	private Double maxSequenceAmount;
	private Double firstYearCurrentYearDeposit;
	private Double firstYearPreviousYearDeposit;
	private Double renewalCurrentYearDeposit;
	private Double renewalPreviousYearDeposit;
	
	public Long getSequence() {
		return sequence;
	}

	public void setSequence(Long sequence) {
		this.sequence = sequence;
	}
	
	public Long getDuration() {
		return duration;
	}

	public void setDuration(Long duration) {
		this.duration = duration;
	}
	
	public Date getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}
	
	public Double getMaxSequenceAmount() {
		return maxSequenceAmount;
	}

	public void setMaxSequenceAmount(Double maxSequenceAmount) {
		this.maxSequenceAmount = maxSequenceAmount;
	}
	
	public Double getFirstYearCurrentYearDeposit() {
		return firstYearCurrentYearDeposit;
	}

	public void setFirstYearCurrentYearDeposit(Double firstYearCurrentYearDeposit) {
		this.firstYearCurrentYearDeposit = firstYearCurrentYearDeposit;
	}
	
	public Double getFirstYearPreviousYearDeposit() {
		return firstYearPreviousYearDeposit;
	}

	public void setFirstYearPreviousYearDeposit(Double firstYearPreviousYearDeposit) {
		this.firstYearPreviousYearDeposit = firstYearPreviousYearDeposit;
	}
	
	public Double getRenewalCurrentYearDeposit() {
		return renewalCurrentYearDeposit;
	}

	public void setRenewalCurrentYearDeposit(Double renewalCurrentYearDeposit) {
		this.renewalCurrentYearDeposit = renewalCurrentYearDeposit;
	}
	
	public Double getRenewalPreviousYearDeposit() {
		return renewalPreviousYearDeposit;
	}

	public void setRenewalPreviousYearDeposit(Double renewalPreviousYearDeposit) {
		this.renewalPreviousYearDeposit = renewalPreviousYearDeposit;
	}
}
