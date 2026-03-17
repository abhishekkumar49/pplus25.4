package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;

public class AgreementAdvisorBillingAbilityInfo extends ResourceWrapper {

	private String billingPermission;
	private Integer hierarchyLevel;
	private String agentId;
	private String agentProfile;
	private String superiorAgentId;
	private String superiorAgtPro;
	private Date effectiveDte;

	public String getBillingPermission() {
		return billingPermission;
	}
	public void setBillingPermission(String billingPermission) {
		this.billingPermission = billingPermission;
	}
	public Integer getHierarchyLevel() {
		return hierarchyLevel;
	}
	public void setHierarchyLevel(Integer hierarchyLevel) {
		this.hierarchyLevel = hierarchyLevel;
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
	public Date getEffectiveDte() {
		return effectiveDte;
	}
	public void setEffectiveDte(Date effectiveDte) {
		this.effectiveDte = effectiveDte;
	}

}