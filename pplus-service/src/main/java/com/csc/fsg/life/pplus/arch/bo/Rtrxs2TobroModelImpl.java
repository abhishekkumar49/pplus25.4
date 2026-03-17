package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1273 */

@Alias("RTRXS2_TOBRO")
public class Rtrxs2TobroModelImpl extends BaseBusinessObject implements Rtrxs2TobroModel {

	private String companyCode;
	private String policyNumber;
	private String agentId;
	private String agentProfile;
	private String transactionCd;
	private Date effDate;
	private Long dateProcessed;
	private Long timeProcessed;
	private String groupProcessInd;
	private Long sequenceNumber;
	private String producerGroup;
	private String level1AgentRoleCode;
	private String level1AgentId;
	private String level1AgentProfile;
	private Integer hierarchyLevel;
	private String hierarchyAgentId;
	private String hierarchyAgentProfile;
	private String stateCode;
	private Date validationDate;
	private String licenseLoa;
	private String apptLoa;
	private String countyCode;
	private String finraSeriesCode;
	private String productTraining;
	private String errorCode;
	private String errorMessage;

	/**
	 * Creates a new Rtrxs2ModelImpl object.
	 **/
	public Rtrxs2TobroModelImpl() {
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
	 * Creates a new Rtrxs2TobroModelImpl object as a clone of the
	 * specified model.
	 * 
	 * @param model
	 *            the model object to copy.
	 **/
	public Rtrxs2TobroModelImpl(Rtrxs2TobroModel model) {
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		transactionCd = model.getTransactionCd();
		effDate = model.getEffDate();
		dateProcessed = model.getDateProcessed();
		timeProcessed = model.getTimeProcessed();
		groupProcessInd = model.getGroupProcessInd();
		sequenceNumber=model.getSequenceNumber();
		producerGroup = model.getProducerGroup();
		level1AgentRoleCode = model.getLevel1AgentRoleCode();
		level1AgentId = model.getLevel1AgentId();
		level1AgentProfile = model.getLevel1AgentProfile();
		hierarchyLevel = model.getHierarchyLevel();
		hierarchyAgentId = model.getHierarchyAgentId();
		hierarchyAgentProfile = model.getHierarchyAgentProfile();
		stateCode=model.getStateCode();
		validationDate=model.getValidationDate();
		licenseLoa=model.getLicenseLoa();
		apptLoa=model.getApptLoa();
		countyCode=model.getCountyCode();
		finraSeriesCode=model.getFinraSeriesCode();
		productTraining=model.getProductTraining();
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

	public String getTransactionCd() {
		return transactionCd;
	}

	public void setTransactionCd(String transactionCd) {
		this.transactionCd = transactionCd;
	}
	
	public Date getEffDate() {
		return effDate;
	}

	public void setEffDate(Date effDate) {
		this.effDate = effDate;
	}
	
	public Long getDateProcessed() {
		return dateProcessed;
	}

	public void setDateProcessed(Long dateProcessed) {
		this.dateProcessed = dateProcessed;
	}
	
	public Long getTimeProcessed() {
		return timeProcessed;
	}

	public void setTimeProcessed(Long timeProcessed) {
		this.timeProcessed = timeProcessed;
	}
	
	public String getGroupProcessInd() {
		return groupProcessInd;
	}

	public void setGroupProcessInd(String groupProcessInd) {
		this.groupProcessInd = groupProcessInd;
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
	 * Sets a new value to the hierarchyAgentId property.
	 * 
	 * @param value
	 *            New value for hierarchyAgentId property.
	 * @see #getAgentId
	 */
	public void setHierarchyAgentId(String value) {
		this.hierarchyAgentId = value;
	}

	/**
	 * Returns the current value of the hierarchyAgentId property.
	 *
	 * @@MetaData (size=10)
	 *
	 * @return The value of the hierarchyAgentId property.
	 * @see #setAgentId
	 */
	public String getHierarchyAgentId() {
		return this.hierarchyAgentId;
	}

	/**
	 * Sets a new value to the hierarchyAgentProfile property.
	 * 
	 * @param value
	 *            New value for hierarchyAgentProfile property.
	 * @see #getAgentProfile
	 */
	public void setHierarchyAgentProfile(String value) {
		this.hierarchyAgentProfile = value;
	}

	/**
	 * Returns the current value of the hierarchyAgentProfile property.
	 *
	 * @@MetaData (size=3)
	 *
	 * @return The value of the hierarchyAgentProfile property.
	 * @see #setAgentProfile
	 */
	public String getHierarchyAgentProfile() {
		return this.hierarchyAgentProfile;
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
	
	public void setValidationDate(Date value) {
		this.validationDate = value;
		
	}
	
	public Date getValidationDate() {
		return this.validationDate;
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

	public Long getSequenceNumber() {
		return this.sequenceNumber;
	}

	public void setSequenceNumber(Long value) {
		this.sequenceNumber = value;
		
	}
	
}
