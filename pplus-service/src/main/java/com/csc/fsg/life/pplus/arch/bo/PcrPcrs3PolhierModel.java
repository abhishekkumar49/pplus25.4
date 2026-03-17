package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import java.util.List;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1271 */

/**
   Data transfer interface that represents data in the PCR, PCRS3 and POLHIER tables.
 **/
public interface PcrPcrs3PolhierModel 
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
	 *  Sets a new value to the policyNumberFrom property.  
	 *  @param value New value for policyNumberFrom property.
	 *  @see #getPolicyNumberFrom
	 */
	public void setPolicyNumberFrom(String value);

	/**
	 *  Returns the current value of the policyNumberFrom property.
	 *  @return The value of the policyNumberFrom property.
	 *  @see #setPolicyNumberFrom
	 */
	@MetaData (size=15)	
	public String getPolicyNumberFrom();
	
	/**
	 *  Sets a new value to the policyNumberTo property.  
	 *  @param value New value for policyNumberTo property.
	 *  @see #getPolicyNumberTo
	 */
	public void setPolicyNumberTo(String value);

	/**
	 *  Returns the current value of the policyNumberTo property.
	 *  @return The value of the policyNumberTo property.
	 *  @see #setPolicyNumberTo
	 */
	@MetaData (size=15)	
	public String getPolicyNumberTo();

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
	 *  Sets a new value to the policyFromDate property.  
	 *  @param value New value for policyFromDate property.
	 *  @see #getPolicyFromDate
	 */
	public void setPolicyFromDate(Date value);

	/**
	 *  Returns the current value of the policyFromDate property.
	 *  @return The value of the policyFromDate property.
	 *  @see #setPolicyFromDate
	 */
	public Date getPolicyFromDate();
	
	/**
	 *  Sets a new value to the policyThruDate property.  
	 *  @param value New value for policyThruDate property.
	 *  @see #getPolicyThruDate
	 */
	public void setPolicyThruDate(Date value);

	/**
	 *  Returns the current value of the policyThruDate property.
	 *  @return The value of the policyThruDate property.
	 *  @see #setPolicyThruDate
	 */
	public Date getPolicyThruDate();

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
	 *  Sets a new value to the currentAgentId property.  
	 *  @param value New value for currentAgentId property.
	 *  @see #getCurrentAgentId
	 */
	public void setCurrentAgentId(String value);

	/**
	 *  Returns the current value of the currentAgentId property.
	 *  @return The value of the currentAgentId property.
	 *  @see #setCurrentAgentId
	 */
	@MetaData (size=10)	
	public String getCurrentAgentId();

	/**
	 *  Sets a new value to the currentAgentProfile property.  
	 *  @param value New value for currentAgentProfile property.
	 *  @see #getCurrentAgentProfile
	 */
	public void setCurrentAgentProfile(String value);

	/**
	 *  Returns the current value of the currentAgentProfile property.
	 *  @return The value of the currentAgentProfile property.
	 *  @see #setCurrentAgentProfile
	 */
	@MetaData (size=3)	
	public String getCurrentAgentProfile();
	
	/**
	 *  Sets a new value to the currentLevel1AgentId property.  
	 *  @param value New value for currentLevel1AgentId property.
	 *  @see #getCurrentLevel1AgentId
	 */
	public void setCurrentLevel1AgentId(String value);

	/**
	 *  Returns the current value of the currentLevel1AgentId property.
	 *  @return The value of the currentLevel1AgentId property.
	 *  @see #setCurrentLevel1AgentId
	 */
	@MetaData (size=10)	
	public String getCurrentLevel1AgentId();

	/**
	 *  Sets a new value to the currentLevel1AgentProfile property.  
	 *  @param value New value for currentLevel1AgentProfile property.
	 *  @see #getCurrentLevel1AgentProfile
	 */
	public void setCurrentLevel1AgentProfile(String value);

	/**
	 *  Returns the current value of the currentLevel1AgentProfile property.
	 *  @return The value of the currentLevel1AgentProfile property.
	 *  @see #setCurrentLevel1AgentProfile
	 */
	@MetaData (size=3)	
	public String getCurrentLevel1AgentProfile();

	/**
	 *  Sets a new value to the productCode property.  
	 *  @param value New value for productCode property.
	 *  @see #getProductCode
	 */
	public void setProductCode(String value);

	/**
	 *  Returns the current value of the productCode property.
	 *  @return The value of the productCode property.
	 *  @see #setProductCode
	 */
	@MetaData (size=3)	
	public String getProductCode();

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
	 *  Sets a new value to the commOptionCode  property.  
	 *  @param value New value for commOptionCode  property.
	 *  @see #getCommOptionCode
	 */
	public void setCommOptionCode(String value);

	/**
	 *  Returns the current value of the commOptionCode  property.
	 *  @return The value of the commOptionCode  property.
	 *  @see #setCommOptionCode
	 */
	@MetaData (size=11, avref="CommOptionCode")	
	public String getCommOptionCode();

	/**
	 *  Sets a new value to the outstandingAdvanceBalance property.  
	 *  @param value New value for outstandingAdvanceBalance property.
	 *  @see #getOutstandingAdvanceBalance
	 */
	public void setOutstandingAdvanceBalance(String value);

	/**
	 *  Returns the current value of the outstandingAdvanceBalance property.
	 *  @return The value of the outstandingAdvanceBalance property.
	 *  @see #setOutstandingAdvanceBalance
	 */
	@MetaData (size=11)	
	public String getOutstandingAdvanceBalance();

	/**
	 *  Sets a new value to the servicingOffice property.  
	 *  @param value New value for servicingOffice property.
	 *  @see #getServicingOffice
	 */
	public void setServicingOffice(String value);

	/**
	 *  Returns the current value of the servicingOffice property.
	 *  @return The value of the servicingOffice property.
	 *  @see #setServicingOffice
	 */
	@MetaData (size=11)	
	public String getServicingOffice();

	/**
	 *  Sets a new value to the servicingProducerId property.  
	 *  @param value New value for servicingProducerId property.
	 *  @see #getServicingProducerId
	 */
	public void setServicingProducerId(String value);

	/**
	 *  Returns the current value of the servicingProducerId property.
	 *  @return The value of the servicingProducerId property.
	 *  @see #setServicingProducerId
	 */
	@MetaData (size=11)	
	public String getServicingProducerId();

	/**
	 *  Sets a new value to the servicingProducerProfile property.  
	 *  @param value New value for servicingProducerId property.
	 *  @see #getServicingProducerProfile
	 */
	public void setServicingProducerProfile(String value);

	/**
	 *  Returns the current value of the servicingProducerProfile property.
	 *  @return The value of the servicingProducerId property.
	 *  @see #setServicingProducerProfile
	 */
	@MetaData (size=11)	
	public String getServicingProducerProfile();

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
	 *  Sets a new value to the policySelected  property.  
	 *  @param value New value for policySelected  property.
	 *  @see #getPolicySelected
	 */
	public void setPolicySelected(boolean value);

	/**
	 *  Returns the current value of the policySelected  property.
	 *  @return The value of the policySelected  property.
	 *  @see #setPolicySelected
	 */
	@MetaData (size=1, required=false)
	public boolean getPolicySelected();

	/**
	 *  Sets a new value to the replaceHierarchy property.  
	 *  @param value New value for replaceHierarchy property.
	 *  @see #getReplaceHierarchy
	 */
	public void setReplaceHierarchy(boolean value);

	/**
	 *  Returns the current value of the replaceHierarchy property.
	 *  @return The value of the replaceHierarchy property.
	 *  @see #setReplaceHierarchy
	 */
	@MetaData (size=1, required=false)	
	public boolean getReplaceHierarchy();
	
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
	 * @return Current value of property <em>policyStatusList</em>.
	 */
	public List<String> getPolicyStatusList();
	
	/**
	 * @param policyStatusList the policyStatusList to set
	 */
	public void setPolicyStatusList(List<String> policyStatusList) ;
	
	/**
	 * @return Current value of property <em>policyList</em>.
	 */
	public List<String> getPolicyList();
	
	/**
	 * @param policyList the policyList to set
	 */
	public void setPolicyList(List<String> policyList) ;

}
