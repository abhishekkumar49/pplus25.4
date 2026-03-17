package com.csc.fsg.life.rest.pplus.model;

public class AgreementRateOverrideInfo{
	
	private String coveragePlanCode;
	private String productCode;
	private Double CommissionRateOverride;
	private String tableEntryOverride;
	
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
	
}
