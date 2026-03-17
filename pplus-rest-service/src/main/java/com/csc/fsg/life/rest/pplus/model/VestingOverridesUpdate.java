package com.csc.fsg.life.rest.pplus.model;

import com.csc.fsg.life.biz.meta.MetaData;

/* Modifications : ENH1359 */

public class VestingOverridesUpdate {

	private String commVestingCode;
	private String serviceFees;
	private String expenseAllowance;
	private String assetBasedCommission;
	private String commissionDuration;
	private String serviceFeesDuration;
	private String expenseAllowanceDuration;
	private String assetBasedCommissionDuration;
	private String vestingRules;
	
	public String getCommVestingCode() {
		return commVestingCode;
	}

	public void setCommVestingCode(String commVestingCode) {
		this.commVestingCode = commVestingCode;
	}
	
	public String getServiceFees() {
		return serviceFees;
	}

	public void setServiceFees(String serviceFees) {
		this.serviceFees = serviceFees;
	}
	
	public String getExpenseAllowance() {
		return expenseAllowance;
	}

	public void setExpenseAllowance(String expenseAllowance) {
		this.expenseAllowance = expenseAllowance;
	}
	
	public String getAssetBasedCommission() {
		return assetBasedCommission;
	}

	public void setAssetBasedCommission(String assetBasedCommission) {
		this.assetBasedCommission = assetBasedCommission;
	}

	@MetaData (avref="Number1Through99")
	public String getCommissionDuration() {
		return commissionDuration;
	}

	public void setCommissionDuration(String commissionDuration) {
		this.commissionDuration = commissionDuration;
	}

	@MetaData (avref="Number1Through99")
	public String getServiceFeesDuration() {
		return serviceFeesDuration;
	}

	public void setServiceFeesDuration(String serviceFeesDuration) {
		this.serviceFeesDuration = serviceFeesDuration;
	}
	
	@MetaData (avref="Number1Through99")
	public String getExpenseAllowanceDuration() {
		return expenseAllowanceDuration;
	}

	public void setExpenseAllowanceDuration(String expenseAllowanceDuration) {
		this.expenseAllowanceDuration = expenseAllowanceDuration;
	}

	@MetaData (avref="Number1Through99")
	public String getAssetBasedCommissionDuration() {
		return assetBasedCommissionDuration;
	}

	public void setAssetBasedCommissionDuration(String assetBasedCommissionDuration) {
		this.assetBasedCommissionDuration = assetBasedCommissionDuration;
	}
	
	public String getVestingRules() {
		return vestingRules;
	}

	public void setVestingRules(String vestingRules) {
		this.vestingRules = vestingRules;
	}
}
