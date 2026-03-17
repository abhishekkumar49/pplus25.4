package com.csc.fsg.life.pplus.arch.bo;

import java.text.ParseException;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1273 */

@Alias("RTRXTEMP")
public class RtrxTempModelImpl extends BaseBusinessObject implements RtrxTempModel {

	private String companyCode;
	private String policyNumber;
	private String agentId;
	private String agentProfile;
	private String producerGroup;
	private String level1AgentRoleCode;
	private String level1AgentId;
	private String level1AgentProfile;
	private Integer hierarchyLevel;
	private String stateCode;
	private String validationDate;
	private String licenseLoa;
	private String apptLoa;
	private String countyCode;
	private String finraSeriesCode;
	private String productTraining;
	private String errorCode;
	private String errorMessage;
	private String event;

	/**
	 * Creates a new RtrxTempModelImpl object.
	 **/
	public RtrxTempModelImpl() {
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

		// Initialize all fields to their default values from AVM.
	}

	/**
	 * Creates a new RtrxTempModelImpl object as a clone of the
	 * specified model.
	 * 
	 * @param model
	 *            the model object to copy.
	 **/
	public RtrxTempModelImpl(RtrxTempModel model) {
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		producerGroup = model.getProducerGroup();
		level1AgentRoleCode = model.getLevel1AgentRoleCode();
		level1AgentId = model.getLevel1AgentId();
		level1AgentProfile = model.getLevel1AgentProfile();
		hierarchyLevel = model.getHierarchyLevel();
		stateCode=model.getStateCode();
		validationDate=model.getValidationDate();
		licenseLoa=model.getLicenseLoa();
		apptLoa=model.getApptLoa();
		countyCode=model.getCountyCode();
		finraSeriesCode=model.getFinraSeriesCode();
		productTraining=model.getProductTraining();
		errorCode = model.getErrorCode();
		errorMessage = model.getErrorMessage();
		event = model.getEvent();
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
	 * Sets a new value to the ProducerGroup property.
	 * 
	 * @param value
	 *            New value for ProducerGroup property.
	 * @see #getProducerGroup
	 */
	public void setProducerGroup(String value) {
		this.producerGroup = value;
	}

	/**
	 * Returns the current value of the ProducerGroup property.
	 *
	 * @@MetaData (size=2)
	 *
	 * @return The value of the ProducerGroup property.
	 * @see #setProducerGroup
	 */
	public String getProducerGroup() {
		return this.producerGroup;
	}

	/**
	 * Sets a new value to the Level1AgentRoleCode( property.
	 * 
	 * @param value
	 *            New value for Level1AgentRoleCode( property.
	 * @see #getLevel1AgentRoleCode(
	 */
	public void setLevel1AgentRoleCode(String value) {
		this.level1AgentRoleCode = value;
	}

	/**
	 * Returns the current value of the Level1AgentRoleCode property.
	 *
	 * @@MetaData (size=2)
	 *
	 * @return The value of the Level1AgentRoleCode property.
	 * @see #setLevel1AgentRoleCode
	 */
	public String getLevel1AgentRoleCode() {
		return this.level1AgentRoleCode;
	}

	/**
	 * Sets a new value to the Level1AgentId property.
	 * 
	 * @param value
	 *            New value for Level1AgentId property.
	 * @see #getLevel1AgentId
	 */
	public void setLevel1AgentId(String value) {
		this.level1AgentId = value;
	}

	/**
	 * Returns the current value of the Level1AgentId property.
	 *
	 * @@MetaData (size=10)
	 *
	 * @return The value of the Level1AgentId property.
	 * @see #setLevel1AgentId
	 */
	public String getLevel1AgentId() {
		return this.level1AgentId;
	}

	/**
	 * Sets a new value to the Level1AgentProfile property.
	 * 
	 * @param value
	 *            New value for Level1AgentProfile property.
	 * @see #getLevel1AgentProfile
	 */
	public void setLevel1AgentProfile(String value) {
		this.level1AgentProfile = value;
	}

	/**
	 * Returns the current value of the Level1AgentProfile property.
	 *
	 * @@MetaData (size=3)
	 *
	 * @return The value of the Level1AgentProfile property.
	 * @see #setLevel1AgentProfile
	 */
	public String getLevel1AgentProfile() {
		return this.level1AgentProfile;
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

	public void setStateCode(String value) {
		this.stateCode = value;

	}

	public String getStateCode() {
		return this.stateCode;
	}

	public void setValidationDate(String value) {
		this.validationDate = value;

	}

	public String getValidationDate() {
		try {
			if (this.validationDate != null && !this.validationDate.isEmpty())
				return DateHelper.toFormattedString(DateHelper.parseDate(this.validationDate, "mm/dd/yyyy"));
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return null;
	}

	public void setLicenseLoa(String value) {
		this.licenseLoa = value;

	}

	public String getLicenseLoa() {
		return this.licenseLoa;
	}

	public void setApptLoa(String value) {
		this.apptLoa = value;
	}

	public String getApptLoa() {
		return this.apptLoa;
	}

	public void setCountyCode(String value) {
		this.countyCode = value;

	}

	public String getCountyCode() {
		return this.countyCode;
	}

	public void setFinraSeriesCode(String value) {
		this.finraSeriesCode = value;

	}

	public String getFinraSeriesCode() {
		return this.finraSeriesCode;
	}

	public void setProductTraining(String value) {
		this.productTraining = value;

	}

	public String getProductTraining() {
		return this.productTraining;
	}

	public void setEvent(String value) {
		this.event = value;

	}

	public String getEvent() {
		return this.event;
	}

}
