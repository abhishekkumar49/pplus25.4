package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

/* Modifications: T0199 */

@Alias("ACRHINDEX")
public class AcrHindexModelImpl extends BaseBusinessObject implements AcrHindexModel{
	
	private String companyCode;
	private String agentId;
	private String agentProfile;
	private Date terminationDte;
	private Date effectiveDte;
	private Integer hierarchyLevel;
	private String contractTypeCode;
	private String userArea1;
	private String superiorAgentId;
	private String superiorAgtPro;
	private String recordType;
	private String terminationReason;
	private String advancePlanCode;
	
	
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
	public String getAgentProfile() {
		return agentProfile;
	}
	public void setAgentProfile(String agentProfile) {
		this.agentProfile = agentProfile;
	}
	public Date getTerminationDte() {
		return terminationDte;
	}
	public void setTerminationDte(Date terminationDte) {
		this.terminationDte = terminationDte;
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
	public String getContractTypeCode() {
		return contractTypeCode;
	}
	public void setContractTypeCode(String contractTypeCode) {
		this.contractTypeCode = contractTypeCode;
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
	public String getUserArea1() {
		return userArea1;
	}
	public void setUserArea1(String userArea1) {
		this.userArea1 = userArea1;
	}
	public void setRecordType(String value)
	{
		this.recordType = value;
	}
	public String getRecordType()
	{
		return this.recordType;
	}
	public String getTerminationReason() {
		return terminationReason;
	}
	public void setTerminationReason(String terminationReason) {
		this.terminationReason = terminationReason;
	}
	public String getAdvancePlanCode() {
		return advancePlanCode;
	}
	public void setAdvancePlanCode(String advancePlanCode) {
		this.advancePlanCode = advancePlanCode;
	}	
}
