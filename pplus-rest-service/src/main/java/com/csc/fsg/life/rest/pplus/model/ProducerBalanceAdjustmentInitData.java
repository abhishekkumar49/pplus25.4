package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1323 */

public class ProducerBalanceAdjustmentInitData extends ResourceWrapper {

	private Double primaryAccountBalance;
	private Double deficitAccount1Balance;
	private Double deficitAccount2Balance;
	private Double deferredAccountBalance;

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

}
