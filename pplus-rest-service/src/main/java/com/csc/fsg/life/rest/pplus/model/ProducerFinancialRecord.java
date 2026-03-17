package com.csc.fsg.life.rest.pplus.model;

public class ProducerFinancialRecord extends ResourceWrapper
{
	private String financialAmountType;
	private String financialAmount;
	/**
	 * @return the financialAmountType
	 */
	public String getFinancialAmountType() {
		return financialAmountType;
	}
	/**
	 * @param financialAmountType the financialAmountType to set
	 */
	public void setFinancialAmountType(String financialAmountType) {
		this.financialAmountType = financialAmountType;
	}
	/**
	 * @return the financialAmount
	 */
	public String getFinancialAmount() {
		return financialAmount;
	}
	/**
	 * @param financialAmount the financialAmount to set
	 */
	public void setFinancialAmount(String financialAmount) {
		this.financialAmount = financialAmount;
	}
}
