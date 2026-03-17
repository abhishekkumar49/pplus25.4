package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1323 */

public class TemplateAgreementOverrideData {

	private String coveragePlanCode;
	private String productCode;
	private String commissionRateOverride;
	private String tableEntryOverride;

	public void setCoveragePlanCode(String value) {
		this.coveragePlanCode = value;
	}

	public String getCoveragePlanCode() {
		return this.coveragePlanCode;
	}

	public void setProductCode(String value) {
		this.productCode = value;
	}

	public String getProductCode() {
		return this.productCode;
	}

	public void setCommissionRateOverride(String value) {
		this.commissionRateOverride = value;
	}

	public String getCommissionRateOverride() {
		return this.commissionRateOverride;
	}

	public void setTableEntryOverride(String value) {
		this.tableEntryOverride = value;
	}

	public String getTableEntryOverride() {
		return this.tableEntryOverride;
	}

}
