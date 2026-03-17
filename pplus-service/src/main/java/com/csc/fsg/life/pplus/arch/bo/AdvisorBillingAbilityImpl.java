package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

/* Modifications: ENH1322 */

@Alias("BILLING_ABILITY")
public class AdvisorBillingAbilityImpl extends BaseBusinessObject implements AdvisorBillingAbility {

	private String companyCode;
	private String agentId;
	private String agentProfile;
	private Date effectiveDte;
	private Integer hierarchyLevel;
	private String superiorAgentId;
	private String superiorAgtPro;
	private String billingPermission;
	private String contractTypeCode;
	private boolean disabledBillingAbility = true;
	
	public void setCompanyCode(String value) {
		this.companyCode = value;
	}

	public String getCompanyCode() {
		return this.companyCode;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getAgentProfile() {
		return agentProfile;
	}

	public void setAgentProfile(String agentProfile) {
		this.agentProfile = agentProfile;
	}

	public Date getEffectiveDte() {
		return effectiveDte;
	}

	public void setEffectiveDte(Date effectiveDte) {
		this.effectiveDte = effectiveDte;
	}

	public Integer getHierarchyLevel() {
		return hierarchyLevel;
	}

	public void setHierarchyLevel(Integer hierarchyLevel) {
		this.hierarchyLevel = hierarchyLevel;
	}

	public String getSuperiorAgentId() {
		return superiorAgentId;
	}

	public void setSuperiorAgentId(String superiorAgentId) {
		this.superiorAgentId = superiorAgentId;
	}

	public String getSuperiorAgtPro() {
		return superiorAgtPro;
	}

	public void setSuperiorAgtPro(String superiorAgtPro) {
		this.superiorAgtPro = superiorAgtPro;
	}

	public void setBillingPermission(String billingPermission) {
		this.billingPermission = billingPermission;
	}

	public String getBillingPermission() {
		return this.billingPermission;
	}

	public boolean isBillingAbility() {
		if (getBillingPermission() != null && getBillingPermission().equalsIgnoreCase("Y"))
			return true;
		
		return false;
	}

	public void setBillingAbility(boolean billingAbility) {
		if (billingAbility)
			setBillingPermission("Y");
		else
			setBillingPermission("N");
	}

	public String getContractTypeCode() {
		return contractTypeCode;
	}
	public void setContractTypeCode(String contractTypeCode) {
		this.contractTypeCode = contractTypeCode;
	}
	
	public boolean isDisabledBillingAbility() {
		return disabledBillingAbility;
	}

	public void setDisabledBillingAbility(boolean disabledBillingAbility) {
		this.disabledBillingAbility = disabledBillingAbility;
	}
}
