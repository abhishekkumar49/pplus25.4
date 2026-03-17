package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;

/* Modifications : ENH 1359 */

public class ProducerContract extends ResourceWrapper{

	private Date effectiveDate;
	private String companyCode;
	private String templateId;
	private String contract;
	private String lastChangeOper;
	private Date lastChangeDte;
	private String agentId;
	private VestingOverridesInput vestingOverridesInput;
	private AssetBasedCommissionInput assetBasedCommissionInput;
	
	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	
	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}
	
	public Date getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(Date effectiveDate) {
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
	
	
	public void setLastChangeOper(String value) {
		this.lastChangeOper = value;
	}

	public String getLastChangeOper() {
		return this.lastChangeOper;
	}

	public void setLastChangeDte(Date value) {
		this.lastChangeDte = value;
	}

	public Date getLastChangeDte() {
		return this.lastChangeDte;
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
