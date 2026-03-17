package com.csc.fsg.life.rest.pplus.model;

public class UpdateAgreementRateOverrideInfo {
	private String coveragePlanCode;
	private String productCode;
	private Double CommissionRateOverride;
	private String tableEntryOverride;
	private String newCoveragePlanCode;
	private String newProductCode;

	public String getCoveragePlanCode() {
		return coveragePlanCode;
	}

	public void setCoveragePlanCode(String coveragePlanCode) {
		this.coveragePlanCode = coveragePlanCode;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public Double getCommissionRateOverride() {
		return CommissionRateOverride;
	}

	public void setCommissionRateOverride(Double commissionRateOverride) {
		CommissionRateOverride = commissionRateOverride;
	}

	public String getTableEntryOverride() {
		return tableEntryOverride;
	}

	public void setTableEntryOverride(String tableEntryOverride) {
		this.tableEntryOverride = tableEntryOverride;
	}

	public String getNewCoveragePlanCode() {
		return newCoveragePlanCode;
	}

	public void setNewCoveragePlanCode(String newCoveragePlanCode) {
		this.newCoveragePlanCode = newCoveragePlanCode;
	}

	public String getNewProductCode() {
		return newProductCode;
	}

	public void setNewProductCode(String newProductCode) {
		this.newProductCode = newProductCode;
	}

}
