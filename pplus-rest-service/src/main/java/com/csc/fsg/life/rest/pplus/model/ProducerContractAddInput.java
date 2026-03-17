package com.csc.fsg.life.rest.pplus.model;

import com.csc.fsg.life.biz.meta.MetaData;

/*Modifications : ENH1359 */

public class ProducerContractAddInput {
	private String effectiveDate;
	private String companyCode;
	private String templateId;
	private String contract;
	private VestingOverridesInput vestingOverridesInput;
	private AssetBasedCommissionInput assetBasedCommissionInput;
	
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
	
	public VestingOverridesInput getVestingOverridesInput() {
		return vestingOverridesInput;
	}

	public void setVestingOverridesInput(VestingOverridesInput vestingOverridesInput) {
		this.vestingOverridesInput = vestingOverridesInput;
	}
	
	public AssetBasedCommissionInput getAssetBasedCommissionInput() {
		return assetBasedCommissionInput;
	}

	public void setAssetBasedCommissionInput(AssetBasedCommissionInput assetBasedCommissionInput) {
		this.assetBasedCommissionInput = assetBasedCommissionInput;
	}
}
