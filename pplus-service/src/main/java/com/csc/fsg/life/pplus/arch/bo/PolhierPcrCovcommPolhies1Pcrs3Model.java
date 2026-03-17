package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1267 */

/**
   Data transfer interface that represents data in the POLHIER, PCR, COVCOMM, POLHIES1 and PCRS3 tables.
**/
public interface PolhierPcrCovcommPolhies1Pcrs3Model 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCode property.  
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the companyCode property.
	 *  @return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	@MetaData (size=3)	
	public String getCompanyCode();
	
	/**
	 *  Sets a new value to the policyNumber property.  
	 *  @param value New value for policyNumber property.
	 *  @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value);
	
	/**
	 *  Returns the current value of the policyNumber property.
	 *  @return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	@MetaData (size=15)	
	public String getPolicyNumber();
	
	/**
	 *  Sets a new value to the producerGrpCode property.  
	 *  @param value New value for producerGrpCode property.
	 *  @see #getProducerGrpCode
	 */
	public void setProducerGrpCode(String value);
	
	/**
	 *  Returns the current value of the producerGrpCode property.
	 *  @return The value of the producerGrpCode property.
	 *  @see #setProducerGrpCode
	 */
	@MetaData (size=2)	
	public String getProducerGrpCode();
	
	/**
	 *  Sets a new value to the lvl1AgentRoleCd property.  
	 *  @param value New value for lvl1AgentRoleCd property.
	 *  @see #getLvl1AgentRoleCd
	 */
	public void setLvl1AgentRoleCd(String value);
	
	/**
	 *  Returns the current value of the lvl1AgentRoleCd property.
	 *  @return The value of the lvl1AgentRoleCd property.
	 *  @see #setLvl1AgentRoleCd
	 */
	@MetaData (size=2)	
	public String getLvl1AgentRoleCd();
	
	/**
	 *  Sets a new value to the level1AgentId property.  
	 *  @param value New value for level1AgentId property.
	 *  @see #getLevel1AgentId
	 */
	public void setLevel1AgentId(String value);
	
	/**
	 *  Returns the current value of the level1AgentId property.
	 *  @return The value of the level1AgentId property.
	 *  @see #setLevel1AgentId
	 */
	@MetaData (size=10)	
	public String getLevel1AgentId();
	
	/**
	 *  Sets a new value to the level1AgentPro property.  
	 *  @param value New value for level1AgentPro property.
	 *  @see #getLevel1AgentPro
	 */
	public void setLevel1AgentPro(String value);
	
	/**
	 *  Returns the current value of the level1AgentPro property.
	 *  @return The value of the level1AgentPro property.
	 *  @see #setLevel1AgentPro
	 */
	@MetaData (size=3)	
	public String getLevel1AgentPro();
	
	/**
	 *  Sets a new value to the terminationDte property.  
	 *  @param value New value for terminationDte property.
	 *  @see #getTerminationDte
	 */
	public void setTerminationDte(Date value);
	
	/**
	 *  Returns the current value of the terminationDte property.
	 *  @return The value of the terminationDte property.
	 *  @see #setTerminationDte
	 */
	public Date getTerminationDte();
	
	/**
	 *  Sets a new value to the hierarchyLevel property.  
	 *  @param value New value for hierarchyLevel property.
	 *  @see #getHierarchyLevel
	 */
	public void setHierarchyLevel(String value);
	
	/**
	 *  Returns the current value of the hierarchyLevel property.
	 *  @return The value of the hierarchyLevel property.
	 *  @see #setHierarchyLevel
	 */
	@MetaData (size=2)	
	public String getHierarchyLevel();
	
	/**
	 *  Sets a new value to the agentId property.  
	 *  @param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value);
	
	/**
	 *  Returns the current value of the agentId property.
	 *  @return The value of the agentId property.
	 *  @see #setAgentId
	 */
	@MetaData (size=10)	
	public String getAgentId();
	
	/**
	 *  Sets a new value to the agentProfile property.  
	 *  @param value New value for agentProfile property.
	 *  @see #getAgentProfile
	 */
	public void setAgentProfile(String value);
	
	/**
	 *  Returns the current value of the agentProfile property.
	 *  @return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	@MetaData (size=3)	
	public String getAgentProfile();
	
	/**
	 *  Sets a new value to the policyEffectDte property.  
	 *  @param value New value for policyEffectDte property.
	 *  @see #getPolicyEffectDte
	 */
	public void setPolicyEffectDte(Date value);
	
	/**
	 *  Returns the current value of the policyEffectDte property.
	 *  @return The value of the policyEffectDte property.
	 *  @see #setPolicyEffectDte
	 */
	public Date getPolicyEffectDte();
	
	/**
	 *  Sets a new value to the contractTypeCode property.  
	 *  @param value New value for contractTypeCode property.
	 *  @see #getContractTypeCode
	 */
	public void setContractTypeCode(String value);
	
	/**
	 *  Returns the current value of the contractTypeCode property.
	 *  @return The value of the contractTypeCode property.
	 *  @see #setContractTypeCode
	 */
	@MetaData (size=6, avref="ContractTypeCode")	
	public String getContractTypeCode();
	
	/**
	 *  Sets a new value to the commRate property.  
	 *  @param value New value for commRate property.
	 *  @see #getCommRate
	 */
	public void setCommRate(String value);
	
	/**
	 *  Returns the current value of the commRate property.
	 *  @return The value of the commRate property.
	 *  @see #setCommRate
	 */
	@MetaData (size=11)	
	public String getCommRate();
	
	/**
	 *  Sets a new value to the tblEntryOride property.  
	 *  @param value New value for tblEntryOride property.
	 *  @see #getTblEntryOride
	 */
	public void setTblEntryOride(String value);
	
	/**
	 *  Returns the current value of the tblEntryOride property.
	 *  @return The value of the tblEntryOride property.
	 *  @see #setTblEntryOride
	 */
	@MetaData (size=3)	
	public String getTblEntryOride();
	
	/**
	 *  Sets a new value to the skipCalcInd property.  
	 *  @param value New value for skipCalcInd property.
	 *  @see #setSkipCalcInd
	 */
	public void setSkipCalcInd(String value);

	/**
	 *  Returns the current value of the skipCalcInd property.
	 *
	 *  @@MetaData (size=11)
	 *
	 *  @return The value of the skipCalcInd property.
	 *  @see #setSkipCalcInd
	 */
	public String getSkipCalcInd();
	
	/**
	 *  Sets a new value to the planCode property.  
	 *  @param value New value for planCode property.
	 *  @see #getPlanCode
	 */
	public void setPlanCode(String value);
	
	/**
	 *  Returns the current value of the planCode property.
	 *  @return The value of the planCode property.
	 *  @see #setPlanCode
	 */
	@MetaData (size=6)	
	public String getPlanCode();
	
	/**
	 *  Sets a new value to the policyStatus property.  
	 *  @param value New value for policyStatus property.
	 *  @see #getPolicyStatus
	 */
	public void setPolicyStatus(String value);
	
	/**
	 *  Returns the current value of the policyStatus property.
	 *  @return The value of the policyStatus property.
	 *  @see #setPolicyStatus
	 */
	@MetaData (size=1, avref="PolicyStatus")	
	public String getPolicyStatus();
	
	/**
	 *  Sets a new value to the issueState property.  
	 *  @param value New value for issueState property.
	 *  @see #getIssueState
	 */
	public void setIssueState(String value);
	
	/**
	 *  Returns the current value of the issueState property.
	 *  @return The value of the issueState property.
	 *  @see #setIssueState
	 */
	@MetaData (size=3, avref="StateCode")	
	public String getIssueState();
	
	/**
	 *  Sets a new value to the residentState property.  
	 *  @param value New value for residentState property.
	 *  @see #getResidentState
	 */
	public void setResidentState(String value);
	
	/**
	 *  Returns the current value of the residentState property.
	 *  @return The value of the residentState property.
	 *  @see #setResidentState
	 */
	@MetaData (size=3, avref="StateCode")	
	public String getResidentState();
	
	/**
	 *  Sets a new value to the defaultServicingAgentId property.  
	 *  @param value New value for defaultServicingAgentId property.
	 *  @see #getDefaultServicingAgentId
	 */
	public void setDefaultServicingAgentId(String value);
	
	/**
	 *  Returns the current value of the defaultServicingAgentId property.
	 *  @return The value of the defaultServicingAgentId property.
	 *  @see #setDefaultServicingAgentId
	 */
	@MetaData (size=10)	
	public String getDefaultServicingAgentId();
	
	/**
	 *  Sets a new value to the defaultServicingAgent property.  
	 *  @param value New value for defaultServicingAgent property.
	 *  @see #getDefaultServicingAgent
	 */
	public void setDefaultServicingAgent(String value);
	
	/**
	 *  Returns the current value of the defaultServicingAgent property.
	 *  @return The value of the defaultServicingAgent property.
	 *  @see #setDefaultServicingAgent
	 */
	@MetaData (size=1)	
	public String getDefaultServicingAgent();
	
	
	/**
	 *  Sets a new value to the productGrouping property.  
	 *  @param value New value for productGrouping property.
	 *  @see #getProductGrouping
	 */
	public void setProductGrouping(String value);
	
	/**
	 *  Returns the current value of the productGrouping property.
	 *  @return The value of the productGrouping property.
	 *  @see #setProductGrouping
	 */
	@MetaData (size=2, avref="PRODUCT_GROUPING")	
	public String getProductGrouping();
	
	/**
	 *  Sets a new value to the productLine property.  
	 *  @param value New value for productLine property.
	 *  @see #getProductLine
	 */
	public void setProductLine(String value);
	
	/**
	 *  Returns the current value of the productLine property.
	 *  @return The value of the productLine property.
	 *  @see #setProductLine
	 */
	@MetaData (size=2, avref="PRODUCT_LINE")	
	public String getProductLine();
	
	/**
	 *  Sets a new value to the validationInd property.  
	 *  @param value New value for validationInd property.
	 *  @see #getValidationInd
	 */
	public void setValidationInd(String value);
	
	/**
	 *  Returns the current value of the validationInd property.
	 *  @return The value of the validationInd property.
	 *  @see #setValidationInd
	 */
	@MetaData (size=1)	
	public String getValidationInd();
	
	/**
	 *  Sets a new value to the producerType property.  
	 *  @param value New value for producerType property.
	 *  @see #getProducerType
	 */
	public void setProducerType(String value);
	
	/**
	 *  Returns the current value of the producerType property.
	 *  @return The value of the producerType property.
	 *  @see #setProducerType
	 */
	@MetaData (size=2)	
	public String getProducerType();
	
}
