package com.csc.fsg.life.pplus.arch.bo;

/* Modifications: ENH1273 */

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

public interface ValidationWarningErrorRecord extends UserContextAware {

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
	 * Sets a new value to the level1RoleCode property.
	 * 
	 * @param value
	 *            New value for level1RoleCode property.
	 * @see #getLevel1RoleCode
	 */
	public void setLevel1RoleCode(String value);

	/**
	 * Returns the current value of the level1RoleCode property.
	 *
	 * @@MetaData (size=2)
	 *
	 * @return The value of the level1RoleCode property.
	 * @see #setLevel1RoleCode
	 */
	@MetaData(size = 2, avref="RoleCode")
	public String getLevel1RoleCode();

	/**
	 * Sets a new value to the Level1AgentID property.
	 * 
	 * @param value
	 *            New value for Level1AgentID property.
	 * @see #getLevel1AgentID
	 */
	public void setLevel1AgentID(String value);

	/**
	 * Returns the current value of the Level1AgentID property.
	 *
	 * @@MetaData (size=10)
	 *
	 * @return The value of the Level1AgentID property.
	 * @see #setLevel1AgentID
	 */
	@MetaData(size = 10)
	public String getLevel1AgentID();

	/**
	 * Sets a new value to the Level1Profile property.
	 * 
	 * @param value
	 *            New value for Level1Profile property.
	 * @see #getLevel1Profile
	 */
	public void setLevel1Profile(String value);

	/**
	 * Returns the current value of the Level1Profile property.
	 *
	 * @@MetaData (size=3)
	 *
	 * @return The value of the Level1Profile property.
	 * @see #setLevel1Profile
	 */
	@MetaData(size = 3)
	public String getLevel1Profile();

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
	@MetaData(size = 4)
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
