package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

/*Modifications: ENH1273 */

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

public interface Rtrxs2TobroModel extends UserContextAware {

	/**
	 * Sets a new value to the companyCode property.
	 * 
	 * @param value
	 *            New value for companyCode property.
	 * @see #getCompanyCode
	 */
	public void setCompanyCode(String value);

	/**
	 * Returns the current value of the companyCode property.
	 * 
	 * @return The value of the companyCode property.
	 * @see #setCompanyCode
	 */
	@MetaData(size = 3)
	public String getCompanyCode();

	/**
	 * Sets a new value to the policyNumber property.
	 * 
	 * @param value
	 *            New value for policyNumber property.
	 * @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value);

	/**
	 * Returns the current value of the policyNumber property.
	 * 
	 * @return The value of the policyNumber property.
	 * @see #setPolicyNumber
	 */
	@MetaData(size = 15)
	public String getPolicyNumber();

	/**
	 * Sets a new value to the transactionCd property.
	 * 
	 * @param value
	 *            New value for transactionCd property.
	 * @see #getTransactionCd
	 */
	public void setTransactionCd(String value);

	/**
	 * Returns the current value of the transactionCd property.
	 * 
	 * @see #setTransactionCd
	 */
	@MetaData(size = 4)
	public String getTransactionCd();
	
	/**
	 *  Sets a new value to the effDate property.  
	 *  @param value New value for effDate property.
	 *  @see #getEffDate
	 */
	public void setEffDate(Date value);
	
	/**
	 *  Returns the current value of the effDate property.
	 *  @return The value of the effDate property.
	 *  @see #setEffDate
	 */
	public Date getEffDate();
	
	/**
	 * Sets a new value to the dateProcessed property.
	 * 
	 * @param value
	 *            New value for dateProcessed property.
	 * @see #getDateProcessed
	 */
	public void setDateProcessed(Long value);

	/**
	 * Returns the current value of the dateProcessed property.
	 * 
	 * @see #setDateProcessed
	 */
	@MetaData(size = 7)
	public Long getDateProcessed();
	
	/**
	 * Sets a new value to the timeProcessed property.
	 * 
	 * @param value
	 *            New value for timeProcessed property.
	 * @see #getTimeProcessed
	 */
	public void setTimeProcessed(Long value);

	/**
	 * Returns the current value of the timeProcessed property.
	 * 
	 * @see #setTimeProcessed
	 */
	@MetaData(size = 7)
	public Long getTimeProcessed();
	
	/**
	 * Sets a new value to the groupProcessInd property.
	 * 
	 * @param value
	 *            New value for groupProcessInd property.
	 * @see #getGroupProcessInd
	 */
	public void setGroupProcessInd(String value);
	
	/**
	 * Returns the current value of the groupProcessInd property.
	 * 
	 * @return The value of the groupProcessInd property.
	 * @see #setGroupProcessInd
	 */
	@MetaData(size = 1)
	public String getGroupProcessInd();

	/**
	 * Returns the current value of the SequenceNumber property.
	 * 
	 * @return The value of the SequenceNumber property.
	 * @see #setSequenceNumber
	 */
	@MetaData(size = 2)
	public Long getSequenceNumber();
	
	/**
	 * Sets a new value to the SequenceNumber property.
	 * 
	 * @param value
	 *            New value for SequenceNumber property.
	 * @see #getSequenceNumber
	 */
	public void setSequenceNumber(Long value);

	/**
	 * Sets a new value to the producerGroup property.
	 * 
	 * @param value
	 *            New value for producerGroup property.
	 * @see #getProducerGroup
	 */
	public void setProducerGroup(String value);

	/**
	 * Returns the current value of the producerGroup property.
	 * 
	 * @return The value of the producerGroup property.
	 * @see #setProducerGroup
	 */
	@MetaData(size = 2)
	public String getProducerGroup();

	/**
	 * Sets a new value to the level1AgentRoleCode property.
	 * 
	 * @param value
	 *            New value for level1AgentRoleCode property.
	 * @see #getLevel1RoleCode
	 */
	public void setLevel1AgentRoleCode(String value);

	/**
	 * Returns the current value of the level1AgentRoleCode property.
	 *
	 * @@MetaData (size=2)
	 *
	 * @return The value of the level1AgentRoleCode property.
	 * @see #setLevel1RoleCode
	 */
	@MetaData(size = 2, avref="RoleCode")
	public String getLevel1AgentRoleCode();

	/**
	 * Sets a new value to the Level1AgentId property.
	 * 
	 * @param value
	 *            New value for Level1AgentId property.
	 * @see #getLevel1AgentId
	 */
	public void setLevel1AgentId(String value);

	/**
	 * Returns the current value of the Level1AgentId property.
	 *
	 * @@MetaData (size=10)
	 *
	 * @return The value of the Level1AgentId property.
	 * @see #setLevel1AgentId
	 */
	@MetaData(size = 10)
	public String getLevel1AgentId();

	/**
	 * Sets a new value to the Level1AgentProfile property.
	 * 
	 * @param value
	 *            New value for Level1AgentProfile property.
	 * @see #getLevel1Profile
	 */
	public void setLevel1AgentProfile(String value);

	/**
	 * Returns the current value of the Level1AgentProfile property.
	 *
	 * @@MetaData (size=3)
	 *
	 * @return The value of the Level1AgentProfile property.
	 * @see #setLevel1AgentProfile
	 */
	@MetaData(size = 3)
	public String getLevel1AgentProfile();

	/**
	 * Sets a new value to the HierarchyLevel property.
	 * 
	 * @param value
	 *            New value for HierarchyLevel property.
	 * @see #getHierarchyLevel
	 */
	public void setHierarchyLevel(Integer value);

	/**
	 * Returns the current value of the HierarchyLevel property.
	 *
	 * @@MetaData (size=2)
	 *
	 * @return The value of the HierarchyLevel property.
	 * @see #setHierarchyLevel
	 */
	@MetaData (size=2)
	public Integer getHierarchyLevel();

	/**
	 * Sets a new value to the AgentId property.
	 * 
	 * @param value
	 *            New value for AgentId property.
	 * @see #getAgentId
	 */
	public void setAgentId(String value);

	/**
	 * Returns the current value of the agentId property.
	 *
	 * @@MetaData (size=10)
	 *
	 * @return The value of the agentId property.
	 * @see #setAgentId
	 */
	@MetaData(size = 10)
	public String getAgentId();

	/**
	 * Sets a new value to the agentProfile property.
	 * 
	 * @param value
	 *            New value for agentProfile property.
	 * @see #getAgentProfile
	 */
	public void setAgentProfile(String value);

	/**
	 * Returns the current value of the agentProfile property.
	 * 
	 * @return The value of the agentProfile property.
	 * @see #setAgentProfile
	 */
	@MetaData(size = 3)
	public String getAgentProfile();
	
	
	
	/**
	 * Sets a new value to the hierarchyAgentId property.
	 * 
	 * @param value
	 *            New value for hierarchyAgentId property.
	 * @see #getAgentId
	 */
	public void setHierarchyAgentId(String value);

	/**
	 * Returns the current value of the hierarchyAgentId property.
	 *
	 * @@MetaData (size=10)
	 *
	 * @return The value of the hierarchyAgentId property.
	 * @see #setAgentId
	 */
	@MetaData(size = 10)
	public String getHierarchyAgentId();

	/**
	 * Sets a new value to the hierarchyAgentProfile property.
	 * 
	 * @param value
	 *            New value for hierarchyAgentProfile property.
	 * @see #getAgentProfile
	 */
	public void setHierarchyAgentProfile(String value);

	/**
	 * Returns the current value of the hierarchyAgentProfile property.
	 * 
	 * @return The value of the hierarchyAgentProfile property.
	 * @see #setAgentProfile
	 */
	@MetaData(size = 3)
	public String getHierarchyAgentProfile();
	
	/**
	 * Sets a new value to the stateCode property.
	 * 
	 * @param value
	 *            New value for stateCode property.
	 * @see #getStateCode
	 */
	public void setStateCode(String value);

	/**
	 * Returns the current value of the StateCode property.
	 * 
	 * @return The value of the StateCode property.
	 * @see #setStateCode
	 */
	@MetaData(size = 3, avref="LicenseStateCode")
	public String getStateCode();
	
	/**
	 * Sets a new value to the ValidationDate property.
	 * 
	 * @param value
	 *            New value for ValidationDate property.
	 * @see #getValidationDate
	 */
	public void setValidationDate(Date value);

	/**
	 * Returns the current value of the ValidationDate property.
	 * 
	 * @return The value of the ValidationDate property.
	 * @see #setValidationDate
	 */
	public Date getValidationDate();
	
	/**
	 * Sets a new value to the licenseLoa property.
	 * 
	 * @param value
	 *            New value for licenseLoa property.
	 * @see #getLicenseLoa
	 */
	public void setLicenseLoa(String value);

	/**
	 * Returns the current value of the licenseLoa property.
	 * 
	 * @return The value of the licenseLoa property.
	 * @see #setLicenseLoa
	 */
	@MetaData(size = 3, avref="LobCode")
	public String getLicenseLoa();
	
	/**
	 * Sets a new value to the ApptLoa property.
	 * 
	 * @param value
	 *            New value for ApptLoa property.
	 * @see #getApptLoa
	 */
	public void setApptLoa(String value);

	/**
	 * Returns the current value of the ApptLoa property.
	 * 
	 * @return The value of the ApptLoa property.
	 * @see #setApptLoa
	 */
	@MetaData(size = 3, avref="LobCode")
	public String getApptLoa();
	
	/**
	 * Sets a new value to the countyCode property.
	 * 
	 * @param value
	 *            New value for countyCode property.
	 * @see #getCountyCode
	 */
	public void setCountyCode(String value);

	/**
	 * Returns the current value of the countyCode property.
	 * 
	 * @return The value of the countyCode property.
	 * @see #setCountyCode
	 */
	@MetaData(size = 6, avref="IssueCounty")
	public String getCountyCode();
	
	/**
	 * Sets a new value to the finraSeriesCode property.
	 * 
	 * @param value
	 *            New value for finraSeriesCode property.
	 * @see #getFinraSeriesCode
	 */
	public void setFinraSeriesCode(String value);

	/**
	 * Returns the current value of the finraSeriesCode property.
	 * 
	 * @return The value of the finraSeriesCode property.
	 * @see #setFinraSeriesCode
	 */
	@MetaData(size = 2, avref="FINRASeriesCode")
	public String getFinraSeriesCode();
	
	/**
	 * Sets a new value to the ProductTraining property.
	 * 
	 * @param value
	 *            New value for ProductTraining property.
	 * @see #getProductTraining
	 */
	public void setProductTraining(String value);

	/**
	 * Returns the current value of the ProductTraining property.
	 * 
	 * @return The value of the ProductTraining property.
	 * @see #setProductTraining
	 */
	@MetaData(size = 6, avref="ProductTraining")
	public String getProductTraining();
	
	
	/**
	 * Sets a new value to the errorCode property.
	 * 
	 * @param value
	 *            New value for errorCode property.
	 * @see #getErrorCode
	 */
	public void setErrorCode(String value);

	/**
	 * Returns the current value of the errorCode property.
	 * 
	 * @return The value of the errorCode property.
	 * @see #setErrorCode
	 */
	@MetaData(size = 3)
	public String getErrorCode();

	/**
	 * Sets a new value to the errorMessage property.
	 * 
	 * @param value
	 *            New value for errorMessage property.
	 * @see #getErrorMessage
	 */
	public void setErrorMessage(String value);

	/**
	 * Returns the current value of the errorMessage property.
	 * 
	 * @return The value of the errorMessage property.
	 * @see #setErrorMessage
	 */
	@MetaData(size = 32)
	public String getErrorMessage();
	
}
