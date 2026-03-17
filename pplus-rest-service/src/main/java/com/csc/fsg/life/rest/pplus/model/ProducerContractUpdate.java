package com.csc.fsg.life.rest.pplus.model;

import com.csc.fsg.life.biz.meta.MetaData;

/* Modifications : ENH1359 */

public class ProducerContractUpdate {

	private String effectiveDate;
	private String companyCode;
	private String templateId;
	private String contract;
	private VestingOverridesUpdate vestingOverridesUpdate;
	private AssetBasedCommissionUpdate assetBasedCommissionUpdate;
	
	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	
	public String getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}
	
	public String getTemplateId() {
		return templateId;
	}

	public void setTemplateId(String templateId) {
		this.templateId = templateId;
	}
	
	@MetaData (avref="ContractTypeCode")
	public String getContract() {
		return contract;
	}

	public void setContract(String contract) {
		this.contract = contract;
	}
	
	public VestingOverridesUpdate getVestingOverridesUpdate() {
		return vestingOverridesUpdate;
	}

	public void setVestingOverridesUpdate(VestingOverridesUpdate vestingOverridesUpdate) {
		this.vestingOverridesUpdate = vestingOverridesUpdate;
	}
	
	public AssetBasedCommissionUpdate getAssetBasedCommissionUpdate() {
		return assetBasedCommissionUpdate;
	}

	public void setAssetBasedCommissionUpdate(AssetBasedCommissionUpdate assetBasedCommissionUpdate) {
		this.assetBasedCommissionUpdate = assetBasedCommissionUpdate;
	}
}
