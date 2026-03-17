package com.csc.fsg.life.pplus.arch.bo;

/* Modifications: ENH1273 */

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

public class ValidationWarningErrorRecordImpl extends BaseBusinessObject implements ValidationWarningErrorRecord {

	private String companyCode;
	private String policyNumber;
	private String level1RoleCode;
	private String level1AgentID;
	private String level1Profile;
	private Integer hierarchyLevel;
	private String agentId;
	private String agentProfile;
	private String errorCode;
	private String errorMessage;

	/**
	 * Creates a new ValidationWarningErrorRecordImpl object.
	 **/
	public ValidationWarningErrorRecordImpl() {
	}

	/**
	 * Creates this object and initializes all fields and sub-objects with
	 * default values. In addition, initializes the user context.
	 * 
	 * @param userContext
	 *            the user context.
	 * @throws BusinessObjectException
	 *             If there is an initialization problem.
	 **/
	public void init(UserContext userContext) throws BusinessObjectException {
		if (isInitialized())
			return;
		setUserContext(userContext);

	}

	/**
	 * Creates a new ValidationWarningErrorRecordImpl object as a clone of the
	 * specified model.
	 * 
	 * @param model
	 *            the model object to copy.
	 **/
	public ValidationWarningErrorRecordImpl(ValidationWarningErrorRecord model) {
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		level1RoleCode = model.getLevel1RoleCode();
		level1AgentID = model.getLevel1AgentID();
		level1Profile = model.getLevel1Profile();
		hierarchyLevel = model.getHierarchyLevel();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		errorCode = model.getErrorCode();
		errorMessage = model.getErrorMessage();
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	/**
	 * Sets a new value to the Level1RoleCode( property.
	 * 
	 * @param value
	 *            New value for Level1RoleCode( property.
	 * @see #getLevel1RoleCode(
	 */
	public void setLevel1RoleCode(String value) {
		this.level1RoleCode = value;
	}

	/**
	 * Returns the current value of the Level1RoleCode property.
	 *
	 * @@MetaData (size=2)
	 *
	 * @return The value of the Level1RoleCode property.
	 * @see #setLevel1RoleCode
	 */
	public String getLevel1RoleCode() {
		return this.level1RoleCode;
	}

	/**
	 * Sets a new value to the Level1AgentID property.
	 * 
	 * @param value
	 *            New value for Level1AgentID property.
	 * @see #getLevel1AgentID
	 */
	public void setLevel1AgentID(String value) {
		this.level1AgentID = value;
	}

	/**
	 * Returns the current value of the Level1AgentID property.
	 *
	 * @@MetaData (size=10)
	 *
	 * @return The value of the Level1AgentID property.
	 * @see #setLevel1AgentID
	 */
	public String getLevel1AgentID() {
		return this.level1AgentID;
	}

	/**
	 * Sets a new value to the Level1Profile property.
	 * 
	 * @param value
	 *            New value for Level1Profile property.
	 * @see #getLevel1Profile
	 */
	public void setLevel1Profile(String value) {
		this.level1Profile = value;
	}

	/**
	 * Returns the current value of the Level1Profile property.
	 *
	 * @@MetaData (size=3)
	 *
	 * @return The value of the Level1Profile property.
	 * @see #setLevel1Profile
	 */
	public String getLevel1Profile() {
		return this.level1Profile;
	}

	public void setHierarchyLevel(Integer value) {
		this.hierarchyLevel = value;
	}

	public Integer getHierarchyLevel() {
		return this.hierarchyLevel;
	}

	/**
	 * Sets a new value to the agentId property.
	 * 
	 * @param value
	 *            New value for agentId property.
	 * @see #getAgentId
	 */
	public void setAgentId(String value) {
		this.agentId = value;
	}

	/**
	 * Returns the current value of the agentId property.
	 *
	 * @@MetaData (size=10)
	 *
	 * @return The value of the agentId property.
	 * @see #setAgentId
	 */
	public String getAgentId() {
		return this.agentId;
	}

	/**
	 * Sets a new value to the agentProfile property.
	 * 
	 * @param value
	 *            New value for agentProfile property.
	 * @see #getAgentProfile
	 */
	public void setAgentProfile(String value) {
		this.agentProfile = value;
	}

	/**
	 * Returns the current value of the agentProfile property.
	 *
	 * @@MetaData (size=3)
	 *
	 * @return The value of the agentProfile property.
	 * @see #setAgentProfile
	 */
	public String getAgentProfile() {
		return this.agentProfile;
	}

	/**
	 * Sets a new value to the errorCode property.
	 * 
	 * @param value
	 *            New value for errorCode property.
	 * @see #getErrorCode
	 */
	public void setErrorCode(String value) {
		this.errorCode = value;
	}

	/**
	 * Returns the current value of the errorCode property.
	 * #renderdoc(pcolumnName: ERROR_CODE columnType: CHAR precision: 4 scale: 0
	 * isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: errorCode modelColumnType: String modelColumnSize: 4
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the errorCode property.
	 * @see #setErrorCode
	 */
	public String getErrorCode() {
		return this.errorCode;
	}

	/**
	 * Sets a new value to the errorMessage property.
	 * 
	 * @param value
	 *            New value for errorMessage property.
	 * @see #getErrorMessage
	 */
	public void setErrorMessage(String value) {
		this.errorMessage = value;
	}

	/**
	 * Returns the current value of the errorMessage property.
	 * #renderdoc(pcolumnName: ERROR_MESSAGE columnType: CHAR precision: 32
	 * scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: errorMessage modelColumnType: String modelColumnSize: 32
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the errorMessage property.
	 * @see #setErrorMessage
	 */
	public String getErrorMessage() {
		return this.errorMessage;
	}
}
