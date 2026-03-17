package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0190, PPLUS-659, T0199 */

/**
 * Data transfer class that represents data in the VLOGS table.
 */
@Alias("VLOGS")
public class VlogsModelImpl 
	extends BaseBusinessObject
	implements VlogsModel
{
	private Double logSequenceNo;
	private Integer logSubSeqNo;
	private Double logSequenceUow;
	private Double logSequenceTrx;
	private Double logSequenceSub;
	private Timestamp logBegTimestamp;
	private Timestamp logEndTimestamp;
	private Double logElapsedTime;
	private String logTaskId;
	private String logSegCompanyCode;
	private String logSegProductCode;
	private String logSegPolicyNumber;
	private String logSegAgentId;
	private String logSegAgencyId;
	private Date logSegStartTypeDate;
	private Date logSegEndTypeDate;
	private String logSegStatCoCode;
	private String logSegPlanCode;
	private String logSegCvgQualifier;
	private String logSegAgentProfile;
	private String logSegLvl1AgentId;
	private String logSegLvl1AgentProf;
	private String logSegProdGroupCode;
	private String logSegRoleCode;
	private String logSegTaxId;
	private String logSegAddressType;
	private String logSegFrequencyCode;
	private String logSegContractType;
	private String logSegHierLevel;
	private String logSegStateCode;
	private String logSegLicenseType;
	private String logSegFinraSeriesCode;
	private String logSegAppointmentType;
	private String logSegProductTraining;
	private String logSegProducerType;
	private String logSegProductLine;
	private String logSegNoteType;
	private String logSeggoalType;
	private String logSegGoalLevel;
	private String logSegDistTblId;
	private String logSegAgentAccountId;
	private String logSegCompElemOrGrp;
	private String logSegProductOrGrp;
	private String logSegCheckpointId;
	private String logSegSchemaId;
	private String logSegOriginatorCode;
	private String logSegErrorArea;
	private String logSegCopybook;
	private byte[] logSegImage;
	private String logLabel;

	/**
	 * Creates a new VlogsModelImpl object.
	 */
	public VlogsModelImpl()
	{
	}

	/**
	 * Creates this object and initializes all fields and sub-objects with
	 * default values. In addition, initializes the user context.
	 * 
	 * @param userContext
	 *        the user context.
	 * @throws BusinessObjectException
	 *         If there is an initialization problem.
	 */
	@Override
	public void init(UserContext userContext) 
        throws BusinessObjectException
    {
        if (isInitialized())
        	return;
        	
        setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	 * Creates a new VlogsModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public VlogsModelImpl(VlogsModel model)
	{
		logSequenceNo = model.getLogSequenceNo();
		logSequenceUow = model.getLogSequenceUow();
		logSequenceTrx = model.getLogSequenceTrx();
		logSequenceSub = model.getLogSequenceSub();
		logBegTimestamp = model.getLogBegTimestamp();
		logEndTimestamp = model.getLogEndTimestamp();
		logElapsedTime = model.getLogElapsedTime();
		logTaskId = model.getLogTaskId();
		logSegCompanyCode = model.getLogSegCompanyCode();
		logSegProductCode = model.getLogSegProductCode();
		logSegPolicyNumber = model.getLogSegPolicyNumber();
		logSegAgentId = model.getLogSegAgentId();
		logSegAgencyId = model.getLogSegAgencyId();
		logSegStartTypeDate = model.getLogSegStartTypeDate();
		logSegEndTypeDate = model.getLogSegEndTypeDate();
		logSegStatCoCode = model.getLogSegStatCoCode();
		logSegPlanCode = model.getLogSegPlanCode();
		logSegCvgQualifier = model.getLogSegCvgQualifier();
		logSegAgentProfile = model.getLogSegAgentProfile();
		logSegLvl1AgentId = model.getLogSegLvl1AgentId();
		logSegLvl1AgentProf = model.getLogSegLvl1AgentProf();
		logSegProdGroupCode = model.getLogSegProdGroupCode();
		logSegRoleCode = model.getLogSegRoleCode();
		logSegTaxId = model.getLogSegTaxId();
		logSegAddressType = model.getLogSegAddressType();
		logSegFrequencyCode = model.getLogSegFrequencyCode();
		logSegContractType = model.getLogSegContractType();
		logSegHierLevel = model.getLogSegHierLevel();
		logSegStateCode = model.getLogSegStateCode();
		logSegLicenseType = model.getLogSegLicenseType();
		logSegFinraSeriesCode = model.getLogSegFinraSeriesCode();
		logSegAppointmentType = model.getLogSegAppointmentType();
		logSegProductTraining = model.getLogSegProductTraining();
		logSegProducerType = model.getLogSegProducerType();
		logSegProductLine = model.getLogSegProducerType();
		logSegNoteType = model.getLogSegNoteType();
		logSeggoalType = model.getLogSeggoalType();
		logSegGoalLevel = model.getLogSegGoalLevel();
		logSegDistTblId = model.getLogSegDistTblId();
		logSegAgentAccountId = model.getLogSegAgentAccountId();
		logSegCompElemOrGrp = model.getLogSegCompElemOrGrp();
		logSegProductOrGrp = model.getLogSegProductOrGrp();
		logSegCheckpointId = model.getLogSegCheckpointId();
		logSegSchemaId = model.getLogSegSchemaId();
		logSegOriginatorCode = model.getLogSegOriginatorCode();
		logSegErrorArea = model.getLogSegErrorArea();
		logSegCopybook = model.getLogSegCopybook();
		logSegImage = model.getLogSegImage();
		logLabel = model.getLogLabel();
	}

	/**
	 * Sets a new value to the logSequenceNo property.
	 * 
	 * @param value
	 *        New value for logSequenceNo property.
	 * @see #getLogSequenceNo
	 */
	public void setLogSequenceNo(Double value)
	{
		this.logSequenceNo = value;
	}

	/**
	 * Returns the current value of the logSequenceNo property.
	 * 
	 * @return The value of the logSequenceNo property.
	 * @see #setLogSequenceNo
	 */
	public Double getLogSequenceNo()
	{
		return this.logSequenceNo;
	}	

	/**
	 * Return a String value of the sequence number with no decimal.
	 */
	public Long getLogSequenceNoDisplay()
	{
		if (logSequenceNo == null)
			return Long.valueOf(0);
		
		return Long.valueOf(logSequenceNo.longValue());
	}

	/**
	 * Sets a new value to the logSequenceUow property.
	 * 
	 * @param value
	 *        New value for logSequenceUow property.
	 * @see #getLogSequenceUow
	 */
	public void setLogSequenceUow(Double value)
	{
		this.logSequenceUow = value;
	}

	/**
	 * Returns the current value of the logSequenceUow property.
	 * 
	 * @return The value of the logSequenceUow property.
	 * @see #setLogSequenceUow
	 */
	public Double getLogSequenceUow()
	{
		return this.logSequenceUow;
	}	
	
	/**
	 * Sets a new value to the logSequenceTrx property.
	 * 
	 * @param value
	 *        New value for logSequenceTrx property.
	 * @see #getLogSequenceTrx
	 */
	public void setLogSequenceTrx(Double value)
	{
		this.logSequenceTrx = value;
	}

	/**
	 * Returns the current value of the logSequenceTrx property.
	 * 
	 * @return The value of the logSequenceTrx property.
	 * @see #setLogSequenceTrx
	 */
	public Double getLogSequenceTrx()
	{
		return this.logSequenceTrx;
	}	
	
	/**
	 * Sets a new value to the logSequenceSub property.
	 * 
	 * @param value
	 *        New value for logSequenceSub property.
	 * @see #getLogSequenceSub
	 */
	public void setLogSequenceSub(Double value)
	{
		this.logSequenceSub = value;
	}

	/**
	 * Returns the current value of the logSequenceSub property.
	 * 
	 * @return The value of the logSequenceSub property.
	 * @see #setLogSequenceSub
	 */
	public Double getLogSequenceSub()
	{
		return this.logSequenceSub;
	}	
	
	/**
	 * Sets a new value to the logBegTimestamp property.
	 * 
	 * @param value
	 *        New value for logBegTimestamp property.
	 * @see #getLogBegTimestamp
	 */
	public void setLogBegTimestamp(Timestamp value)
	{
		this.logBegTimestamp = value;
	}

	/**
	 * Returns the current value of the logBegTimestamp property.
	 * 
	 * @return The value of the logBegTimestamp property.
	 * @see #setLogBegTimestamp
	 */
	public Timestamp getLogBegTimestamp()
	{
		return this.logBegTimestamp;
	}	
	
	/**
	 * Sets a new value to the logEndTimestamp property.
	 * 
	 * @param value
	 *        New value for logEndTimestamp property.
	 * @see #getLogEndTimestamp
	 */
	public void setLogEndTimestamp(Timestamp value)
	{
		this.logEndTimestamp = value;
	}

	/**
	 * Returns the current value of the logEndTimestamp property.
	 * 
	 * @return The value of the logEndTimestamp property.
	 * @see #setLogEndTimestamp
	 */
	public Timestamp getLogEndTimestamp()
	{
		return this.logEndTimestamp;
	}	
	
	/**
	 * Sets a new value to the logElapsedTime property.
	 * 
	 * @param value
	 *        New value for logElapsedTime property.
	 * @see #getLogElapsedTime
	 */
	public void setLogElapsedTime(Double value)
	{
		this.logElapsedTime = value;
	}

	/**
	 * Returns the current value of the logElapsedTime property.
	 * 
	 * @return The value of the logElapsedTime property.
	 * @see #setLogElapsedTime
	 */
	public Double getLogElapsedTime()
	{
		return this.logElapsedTime;
	}	
	
	/**
	 * Sets a new value to the logTaskId property.
	 * 
	 * @param value
	 *        New value for logTaskId property.
	 * @see #getLogTaskId
	 */
	public void setLogTaskId(String value)
	{
		this.logTaskId = value;
	}

	/**
	 * Returns the current value of the logTaskId property.
	 * 
	 * @return The value of the logTaskId property.
	 * @see #setLogTaskId
	 */
	public String getLogTaskId()
	{
		return this.logTaskId;
	}	
	
	/**
	 * Returns the current value of the logSubSeqNo property.
	 * 
	 * @return The value of the logSubSeqNo property.
	 * @see #setLogSubSeqNo
	 */
	public Integer getLogSubSeqNo() {
		return logSubSeqNo;
	}

	/**
	 * Sets a new value to the logSubSeqNo property.
	 * 
	 * @param value
	 *        New value for logSubSeqNo property.
	 * @see #getLogSubSeqNo
	 */
	public void setLogSubSeqNo(Integer logSubSeqNo) {
		this.logSubSeqNo = logSubSeqNo;
	}

	/**
	 * Returns the current value of the logSegCompanyCode property.
	 * 
	 * @return The value of the logSegCompanyCode property.
	 * @see #setLogSegCompanyCode
	 */
	public String getLogSegCompanyCode() {
		return logSegCompanyCode;
	}

	/**
	 * Sets a new value to the logSegCompanyCode property.
	 * 
	 * @param value
	 *        New value for logSegCompanyCode property.
	 * @see #getLogSegCompanyCode
	 */
	public void setLogSegCompanyCode(String logSegCompanyCode) {
		this.logSegCompanyCode = logSegCompanyCode;
	}

	/**
	 * Returns the current value of the logSegProductCode property.
	 * 
	 * @return The value of the logSegProductCode property.
	 * @see #setLogSegProductCode
	 */
	public String getLogSegProductCode() {
		return logSegProductCode;
	}

	/**
	 * Sets a new value to the logSegProductCode property.
	 * 
	 * @param value
	 *        New value for logSegProductCode property.
	 * @see #getLogSegProductCode
	 */
	public void setLogSegProductCode(String logSegProductCode) {
		this.logSegProductCode = logSegProductCode;
	}

	/**
	 * Returns the current value of the logSegPolicyNumber property.
	 * 
	 * @return The value of the logSegPolicyNumber property.
	 * @see #setLogSegPolicyNumber
	 */
	public String getLogSegPolicyNumber() {
		return logSegPolicyNumber;
	}

	/**
	 * Sets a new value to the logSegPolicyNumber property.
	 * 
	 * @param value
	 *        New value for logSegPolicyNumber property.
	 * @see #getLogSegPolicyNumber
	 */
	public void setLogSegPolicyNumber(String logSegPolicyNumber) {
		this.logSegPolicyNumber = logSegPolicyNumber;
	}

	/**
	 * Returns the current value of the logSegAgentId property.
	 * 
	 * @return The value of the logSegAgentId property.
	 * @see #setLogSegAgentId
	 */
	public String getLogSegAgentId() {
		return logSegAgentId;
	}

	/**
	 * Sets a new value to the logSegAgentId property.
	 * 
	 * @param value
	 *        New value for logSegAgentId property.
	 * @see #getLogSegAgentId
	 */
	public void setLogSegAgentId(String logSegAgentId) {
		this.logSegAgentId = logSegAgentId;
	}

	/**
	 * Returns the current value of the logSegAgencyId property.
	 * 
	 * @return The value of the logSegAgencyId property.
	 * @see #setLogSegAgencyId
	 */
	public String getLogSegAgencyId() {
		return logSegAgencyId;
	}

	/**
	 * Sets a new value to the logSegAgencyId property.
	 * 
	 * @param value
	 *        New value for logSegAgencyId property.
	 * @see #getLogSegAgencyId
	 */
	public void setLogSegAgencyId(String logSegAgencyId) {
		this.logSegAgencyId = logSegAgencyId;
	}

	/**
	 * Returns the current value of the logSegStartTypeDate property.
	 * 
	 * @return The value of the logSegStartTypeDate property.
	 * @see #setLogSegStartTypeDate
	 */
	public Date getLogSegStartTypeDate() {
		return logSegStartTypeDate;
	}

	/**
	 * Sets a new value to the logSegStartTypeDate property.
	 * 
	 * @param value
	 *        New value for logSegStartTypeDate property.
	 * @see #getLogSegStartTypeDate
	 */
	public void setLogSegStartTypeDate(Date logSegStartTypeDate) {
		this.logSegStartTypeDate = logSegStartTypeDate;
	}

	/**
	 * Returns the current value of the logSegEndTypeDate property.
	 * 
	 * @return The value of the logSegEndTypeDate property.
	 * @see #setLogSegEndTypeDate
	 */
	public Date getLogSegEndTypeDate() {
		return logSegEndTypeDate;
	}

	/**
	 * Sets a new value to the logSegEndTypeDate property.
	 * 
	 * @param value
	 *        New value for logSegEndTypeDate property.
	 * @see #getLogSegEndTypeDate
	 */
	public void setLogSegEndTypeDate(Date logSegEndTypeDate) {
		this.logSegEndTypeDate = logSegEndTypeDate;
	}

	/**
	 * Returns the current value of the logSegStatCoCode property.
	 * 
	 * @return The value of the logSegStatCoCode property.
	 * @see #setLogSegStatCoCode
	 */
	public String getLogSegStatCoCode() {
		return logSegStatCoCode;
	}

	/**
	 * Sets a new value to the logSegStatCoCode property.
	 * 
	 * @param value
	 *        New value for logSegStatCoCode property.
	 * @see #getLogSegStatCoCode
	 */
	public void setLogSegStatCoCode(String logSegStatCoCode) {
		this.logSegStatCoCode = logSegStatCoCode;
	}

	/**
	 * Returns the current value of the logSegPlanCode property.
	 * 
	 * @return The value of the logSegPlanCode property.
	 * @see #setLogSegPlanCode
	 */
	public String getLogSegPlanCode() {
		return logSegPlanCode;
	}

	/**
	 * Sets a new value to the logSegPlanCode property.
	 * 
	 * @param value
	 *        New value for logSegPlanCode property.
	 * @see #getLogSegPlanCode
	 */
	public void setLogSegPlanCode(String logSegPlanCode) {
		this.logSegPlanCode = logSegPlanCode;
	}

	/**
	 * Returns the current value of the logSegCvgQualifier property.
	 * 
	 * @return The value of the logSegCvgQualifier property.
	 * @see #setLogSegCvgQualifier
	 */
	public String getLogSegCvgQualifier() {
		return logSegCvgQualifier;
	}

	/**
	 * Sets a new value to the logSegCvgQualifier property.
	 * 
	 * @param value
	 *        New value for logSegCvgQualifier property.
	 * @see #getLogSegCvgQualifier
	 */
	public void setLogSegCvgQualifier(String logSegCvgQualifier) {
		this.logSegCvgQualifier = logSegCvgQualifier;
	}

	/**
	 * Returns the current value of the logSegAgentProfile property.
	 * 
	 * @return The value of the logSegAgentProfile property.
	 * @see #setLogSegAgentProfile
	 */
	public String getLogSegAgentProfile() {
		return logSegAgentProfile;
	}

	/**
	 * Sets a new value to the logSegAgentProfile property.
	 * 
	 * @param value
	 *        New value for logSegAgentProfile property.
	 * @see #getLogSegAgentProfile
	 */
	public void setLogSegAgentProfile(String logSegAgentProfile) {
		this.logSegAgentProfile = logSegAgentProfile;
	}

	/**
	 * Returns the current value of the logSegLvl1AgentId property.
	 * 
	 * @return The value of the logSegLvl1AgentId property.
	 * @see #setLogSegLvl1AgentId
	 */
	public String getLogSegLvl1AgentId() {
		return logSegLvl1AgentId;
	}

	/**
	 * Sets a new value to the logSegLvl1AgentId property.
	 * 
	 * @param value
	 *        New value for logSegLvl1AgentId property.
	 * @see #getLogSegLvl1AgentId
	 */
	public void setLogSegLvl1AgentId(String logSegLvl1AgentId) {
		this.logSegLvl1AgentId = logSegLvl1AgentId;
	}

	/**
	 * Returns the current value of the logSegLvl1AgentProf property.
	 * 
	 * @return The value of the logSegLvl1AgentProf property.
	 * @see #setLogSegLvl1AgentProf
	 */
	public String getLogSegLvl1AgentProf() {
		return logSegLvl1AgentProf;
	}

	/**
	 * Sets a new value to the logSegLvl1AgentProf property.
	 * 
	 * @param value
	 *        New value for logSegLvl1AgentProf property.
	 * @see #getLogSegLvl1AgentProf
	 */
	public void setLogSegLvl1AgentProf(String logSegLvl1AgentProf) {
		this.logSegLvl1AgentProf = logSegLvl1AgentProf;
	}

	/**
	 * Returns the current value of the logSegProdGroupCode property.
	 * 
	 * @return The value of the logSegProdGroupCode property.
	 * @see #setLogSegProdGroupCode
	 */
	public String getLogSegProdGroupCode() {
		return logSegProdGroupCode;
	}

	/**
	 * Sets a new value to the logSegProdGroupCode property.
	 * 
	 * @param value
	 *        New value for logSegProdGroupCode property.
	 * @see #getLogSegProdGroupCode
	 */
	public void setLogSegProdGroupCode(String logSegProdGroupCode) {
		this.logSegProdGroupCode = logSegProdGroupCode;
	}

	/**
	 * Returns the current value of the logSegRoleCode property.
	 * 
	 * @return The value of the logSegRoleCode property.
	 * @see #setLogSegRoleCode
	 */
	public String getLogSegRoleCode() {
		return logSegRoleCode;
	}

	/**
	 * Sets a new value to the logSegRoleCode property.
	 * 
	 * @param value
	 *        New value for logSegRoleCode property.
	 * @see #getLogSegRoleCode
	 */
	public void setLogSegRoleCode(String logSegRoleCode) {
		this.logSegRoleCode = logSegRoleCode;
	}

	/**
	 * Returns the current value of the logSegTaxId property.
	 * 
	 * @return The value of the logSegTaxId property.
	 * @see #setLogSegTaxId
	 */
	public String getLogSegTaxId() {
		return logSegTaxId;
	}

	/**
	 * Sets a new value to the logSegTaxId property.
	 * 
	 * @param value
	 *        New value for logSegTaxId property.
	 * @see #getLogSegTaxId
	 */
	public void setLogSegTaxId(String logSegTaxId) {
		this.logSegTaxId = logSegTaxId;
	}

	/**
	 * Returns the current value of the logSegAddressType property.
	 * 
	 * @return The value of the logSegAddressType property.
	 * @see #setLogSegAddressType
	 */
	public String getLogSegAddressType() {
		return logSegAddressType;
	}

	/**
	 * Sets a new value to the logSegAddressType property.
	 * 
	 * @param value
	 *        New value for logSegAddressType property.
	 * @see #getLogSegAddressType
	 */
	public void setLogSegAddressType(String logSegAddressType) {
		this.logSegAddressType = logSegAddressType;
	}

	/**
	 * Returns the current value of the logSegFrequencyCode property.
	 * 
	 * @return The value of the logSegFrequencyCode property.
	 * @see #setLogSegFrequencyCode
	 */
	public String getLogSegFrequencyCode() {
		return logSegFrequencyCode;
	}

	/**
	 * Sets a new value to the logSegFrequencyCode property.
	 * 
	 * @param value
	 *        New value for logSegFrequencyCode property.
	 * @see #getLogSegFrequencyCode
	 */
	public void setLogSegFrequencyCode(String logSegFrequencyCode) {
		this.logSegFrequencyCode = logSegFrequencyCode;
	}

	/**
	 * Returns the current value of the logSegContractType property.
	 * 
	 * @return The value of the logSegContractType property.
	 * @see #setLogSegContractType
	 */
	public String getLogSegContractType() {
		return logSegContractType;
	}

	/**
	 * Sets a new value to the logSegContractType property.
	 * 
	 * @param value
	 *        New value for logSegContractType property.
	 * @see #getLogSegContractType
	 */
	public void setLogSegContractType(String logSegContractType) {
		this.logSegContractType = logSegContractType;
	}

	/**
	 * Returns the current value of the logSegHierLevel property.
	 * 
	 * @return The value of the logSegHierLevel property.
	 * @see #setLogSegHierLevel
	 */
	public String getLogSegHierLevel() {
		return logSegHierLevel;
	}

	/**
	 * Sets a new value to the logSegHierLevel property.
	 * 
	 * @param value
	 *        New value for logSegHierLevel property.
	 * @see #getLogSegHierLevel
	 */
	public void setLogSegHierLevel(String logSegHierLevel) {
		this.logSegHierLevel = logSegHierLevel;
	}

	/**
	 * Returns the current value of the logSegStateCode property.
	 * 
	 * @return The value of the logSegStateCode property.
	 * @see #setLogSegStateCode
	 */
	public String getLogSegStateCode() {
		return logSegStateCode;
	}

	/**
	 * Sets a new value to the logSegStateCode property.
	 * 
	 * @param value
	 *        New value for logSegStateCode property.
	 * @see #getLogSegStateCode
	 */
	public void setLogSegStateCode(String logSegStateCode) {
		this.logSegStateCode = logSegStateCode;
	}

	/**
	 * Returns the current value of the logSegLicenseType property.
	 * 
	 * @return The value of the logSegLicenseType property.
	 * @see #setLogSegLicenseType
	 */
	public String getLogSegLicenseType() {
		return logSegLicenseType;
	}

	/**
	 * Sets a new value to the logSegLicenseType property.
	 * 
	 * @param value
	 *        New value for logSegLicenseType property.
	 * @see #getLogSegLicenseType
	 */
	public void setLogSegLicenseType(String logSegLicenseType) {
		this.logSegLicenseType = logSegLicenseType;
	}

	/**
	 * Returns the current value of the logSegFinraSeriesCode property.
	 * 
	 * @return The value of the logSegFinraSeriesCode property.
	 * @see #setLogSegFinraSeriesCode
	 */
	public String getLogSegFinraSeriesCode() {
		return logSegFinraSeriesCode;
	}

	/**
	 * Sets a new value to the logSegFinraSeriesCode property.
	 * 
	 * @param value
	 *        New value for logSegFinraSeriesCode property.
	 * @see #getLogSegFinraSeriesCode
	 */
	public void setLogSegFinraSeriesCode(String logSegFinraSeriesCode) {
		this.logSegFinraSeriesCode = logSegFinraSeriesCode;
	}

	/**
	 * Returns the current value of the logSegAppointmentType property.
	 * 
	 * @return The value of the logSegAppointmentType property.
	 * @see #setLogSegAppointmentType
	 */
	public String getLogSegAppointmentType() {
		return logSegAppointmentType;
	}

	/**
	 * Sets a new value to the logSegAppointmentType property.
	 * 
	 * @param value
	 *        New value for logSegAppointmentType property.
	 * @see #getLogSegAppointmentType
	 */
	public void setLogSegAppointmentType(String logSegAppointmentType) {
		this.logSegAppointmentType = logSegAppointmentType;
	}

	/**
	 * Returns the current value of the logSegProductTraining property.
	 * 
	 * @return The value of the logSegProductTraining property.
	 * @see #setLogSegProductTraining
	 */
	public String getLogSegProductTraining() {
		return logSegProductTraining;
	}

	/**
	 * Sets a new value to the logSegProductTraining property.
	 * 
	 * @param value
	 *        New value for logSegProductTraining property.
	 * @see #getLogSegProductTraining
	 */
	public void setLogSegProductTraining(String logSegProductTraining) {
		this.logSegProductTraining = logSegProductTraining;
	}

	/**
	 * Returns the current value of the logSegProducerType property.
	 * 
	 * @return The value of the logSegProducerType property.
	 * @see #setLogSegProducerType
	 */
	public String getLogSegProducerType() {
		return logSegProducerType;
	}

	/**
	 * Sets a new value to the logSegProducerType property.
	 * 
	 * @param value
	 *        New value for logSegProducerType property.
	 * @see #getLogSegProducerType
	 */
	public void setLogSegProducerType(String logSegProducerType) {
		this.logSegProducerType = logSegProducerType;
	}

	/**
	 * Returns the current value of the logSegProductLine property.
	 * 
	 * @return The value of the logSegProductLine property.
	 * @see #setLogSegProductLine
	 */
	public String getLogSegProductLine() {
		return logSegProductLine;
	}

	/**
	 * Sets a new value to the logSegProductLine property.
	 * 
	 * @param value
	 *        New value for logSegProductLine property.
	 * @see #getLogSegProductLine
	 */
	public void setLogSegProductLine(String logSegProductLine) {
		this.logSegProductLine = logSegProductLine;
	}

	/**
	 * Returns the current value of the logSegNoteType property.
	 * 
	 * @return The value of the logSegNoteType property.
	 * @see #setLogSegNoteType
	 */
	public String getLogSegNoteType() {
		return logSegNoteType;
	}

	/**
	 * Sets a new value to the logSegNoteType property.
	 * 
	 * @param value
	 *        New value for logSegNoteType property.
	 * @see #getLogSegNoteType
	 */
	public void setLogSegNoteType(String logSegNoteType) {
		this.logSegNoteType = logSegNoteType;
	}

	/**
	 * Returns the current value of the logSeggoalType property.
	 * 
	 * @return The value of the logSeggoalType property.
	 * @see #setLogSeggoalType
	 */
	public String getLogSeggoalType() {
		return logSeggoalType;
	}

	/**
	 * Sets a new value to the logSeggoalType property.
	 * 
	 * @param value
	 *        New value for logSeggoalType property.
	 * @see #getLogSeggoalType
	 */
	public void setLogSeggoalType(String logSeggoalType) {
		this.logSeggoalType = logSeggoalType;
	}

	/**
	 * Returns the current value of the logSegGoalLevel property.
	 * 
	 * @return The value of the logSegGoalLevel property.
	 * @see #setLogSegGoalLevel
	 */
	public String getLogSegGoalLevel() {
		return logSegGoalLevel;
	}

	/**
	 * Sets a new value to the logSegGoalLevel property.
	 * 
	 * @param value
	 *        New value for logSegGoalLevel property.
	 * @see #getLogSegGoalLevel
	 */
	public void setLogSegGoalLevel(String logSegGoalLevel) {
		this.logSegGoalLevel = logSegGoalLevel;
	}

	/**
	 * Returns the current value of the logSegDistTblId property.
	 * 
	 * @return The value of the logSegDistTblId property.
	 * @see #setLogSegDistTblId
	 */
	public String getLogSegDistTblId() {
		return logSegDistTblId;
	}

	/**
	 * Sets a new value to the logSegDistTblId property.
	 * 
	 * @param value
	 *        New value for logSegDistTblId property.
	 * @see #getLogSegDistTblId
	 */
	public void setLogSegDistTblId(String logSegDistTblId) {
		this.logSegDistTblId = logSegDistTblId;
	}

	/**
	 * Returns the current value of the logSegAgentAccountId property.
	 * 
	 * @return The value of the logSegAgentAccountId property.
	 * @see #setLogSegAgentAccountId
	 */
	public String getLogSegAgentAccountId() {
		return logSegAgentAccountId;
	}

	/**
	 * Sets a new value to the logSegAgentAccountId property.
	 * 
	 * @param value
	 *        New value for logSegAgentAccountId property.
	 * @see #getLogSegAgentAccountId
	 */
	public void setLogSegAgentAccountId(String logSegAgentAccountId) {
		this.logSegAgentAccountId = logSegAgentAccountId;
	}

	/**
	 * Returns the current value of the logSegCompElemOrGrp property.
	 * 
	 * @return The value of the logSegCompElemOrGrp property.
	 * @see #setLogSegCompElemOrGrp
	 */
	public String getLogSegCompElemOrGrp() {
		return logSegCompElemOrGrp;
	}

	/**
	 * Sets a new value to the logSegCompElemOrGrp property.
	 * 
	 * @param value
	 *        New value for logSegCompElemOrGrp property.
	 * @see #getLlogSegCompElemOrGrp
	 */
	public void setLogSegCompElemOrGrp(String logSegCompElemOrGrp) {
		this.logSegCompElemOrGrp = logSegCompElemOrGrp;
	}

	/**
	 * Returns the current value of the logSegProductOrGrp property.
	 * 
	 * @return The value of the logSegProductOrGrp property.
	 * @see #setLogSegProductOrGrp
	 */
	public String getLogSegProductOrGrp() {
		return logSegProductOrGrp;
	}

	/**
	 * Sets a new value to the logSegProductOrGrp property.
	 * 
	 * @param value
	 *        New value for logSegProductOrGrp property.
	 * @see #getLogSegProductOrGrp
	 */
	public void setLogSegProductOrGrp(String logSegProductOrGrp) {
		this.logSegProductOrGrp = logSegProductOrGrp;
	}

	/**
	 * Returns the current value of the logSegCheckpointId property.
	 * 
	 * @return The value of the logSegCheckpointId property.
	 * @see #setLogSegCheckpointId
	 */
	public String getLogSegCheckpointId() {
		return logSegCheckpointId;
	}

	/**
	 * Sets a new value to the logSegCheckpointId property.
	 * 
	 * @param value
	 *        New value for logSegCheckpointId property.
	 * @see #getLogSegCheckpointId
	 */
	public void setLogSegCheckpointId(String logSegCheckpointId) {
		this.logSegCheckpointId = logSegCheckpointId;
	}

	/**
	 * Returns the current value of the logSegSchemaId property.
	 * 
	 * @return The value of the logSegSchemaId property.
	 * @see #setLogSegSchemaId
	 */
	public String getLogSegSchemaId() {
		return logSegSchemaId;
	}

	/**
	 * Sets a new value to the logSegSchemaId property.
	 * 
	 * @param value
	 *        New value for logSegSchemaId property.
	 * @see #getLogSegSchemaId
	 */
	public void setLogSegSchemaId(String logSegSchemaId) {
		this.logSegSchemaId = logSegSchemaId;
	}

	/**
	 * Returns the current value of the logSegOriginatorCode property.
	 * 
	 * @return The value of the logSegOriginatorCode property.
	 * @see #setLogSegOriginatorCode
	 */
	public String getLogSegOriginatorCode() {
		return logSegOriginatorCode;
	}

	/**
	 * Sets a new value to the logSegOriginatorCode property.
	 * 
	 * @param value
	 *        New value for logSegOriginatorCode property.
	 * @see #getLogSegOriginatorCode
	 */
	public void setLogSegOriginatorCode(String logSegOriginatorCode) {
		this.logSegOriginatorCode = logSegOriginatorCode;
	}

	/**
	 * Returns the current value of the logSegErrorArea property.
	 * 
	 * @return The value of the logSegErrorArea property.
	 * @see #setLogSegErrorArea
	 */
	public String getLogSegErrorArea() {
		return logSegErrorArea;
	}

	/**
	 * Sets a new value to the logSegErrorArea property.
	 * 
	 * @param value
	 *        New value for logSegErrorArea property.
	 * @see #getLogSegErrorArea
	 */
	public void setLogSegErrorArea(String logSegErrorArea) {
		this.logSegErrorArea = logSegErrorArea;
	}

	/**
	 *Returns the current value of the logSegCopybook property.
	 * 
	 * @return The value of the logSegCopybook property.
	 * @see #setLogSegCopybook
	 */
	public String getLogSegCopybook() {
		return logSegCopybook;
	}

	/**
	 * Sets a new value to the logSegCopybook property.
	 * 
	 * @param value
	 *        New value for logSegCopybook property.
	 * @see #getLogSegCopybook
	 */
	public void setLogSegCopybook(String logSegCopybook) {
		this.logSegCopybook = logSegCopybook;
	}

	/**
	 * Returns the current value of the logSegImage property.
	 * 
	 * @return The value of the logSegImage property.
	 * @see #setLogSegImage
	 */
	public byte[] getLogSegImage() {
		return logSegImage;
	}

	/**
	 * Sets a new value to the logSegImage property.
	 * 
	 * @param value
	 *        New value for logSegImage property.
	 * @see #getLogSegImage
	 */
	public void setLogSegImage(byte[] logSegImage) {
		this.logSegImage = logSegImage;
	}
	
	/**
	 * Sets a new value to the logLabel property.
	 * 
	 * @param value
	 *        New value for logLabel property.
	 * @see #getLogLabel
	 */
	public void setLogLabel(String value)
	{
		this.logLabel = value;
	}

	/**
	 * Returns the current value of the logLabel property.
	 * 
	 * @return The value of the logLabel property.
	 * @see #setLogLabel
	 */
	public String getLogLabel()
	{
		return this.logLabel;
	}

	/**
	 * Dumps model class to a string.
	 */
	@Override
	public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\nlogSequenceNo: ");
        buf.append(logSequenceNo);
		buf.append("\nlogSequenceUow: ");
        buf.append(logSequenceUow);
		buf.append("\nlogSequenceTrx: ");
        buf.append(logSequenceTrx);
		buf.append("\nlogSequenceSub: ");
        buf.append(logSequenceSub);
		buf.append("\nlogBegTimestamp: ");
        buf.append(logBegTimestamp);
		buf.append("\nlogEndTimestamp: ");
        buf.append(logEndTimestamp);
		buf.append("\nlogElapsedTime: ");
        buf.append(logElapsedTime);
		buf.append("\nlogTaskId: ");
        buf.append(logTaskId);
		buf.append("\nlogSegCompanyCode: ");
        buf.append(logSegCompanyCode);
		buf.append("\nlogSegProductCode: ");
        buf.append(logSegProductCode);
		buf.append("\nlogSegPolicyNumber: ");
        buf.append(logSegPolicyNumber);
		buf.append("\nlogSegAgentId: ");
        buf.append(logSegAgentId);
		buf.append("\nlogSegAgencyId: ");
        buf.append(logSegAgencyId);
		buf.append("\nlogSegStartTypeDate: ");
        buf.append(logSegStartTypeDate);
		buf.append("\nlogSegEndTypeDate: ");
        buf.append(logSegEndTypeDate);
		buf.append("\nlogSegStatCoCode: ");
        buf.append(logSegStatCoCode);
		buf.append("\nlogSegPlanCode: ");
        buf.append(logSegPlanCode);
		buf.append("\nlogSegCvgQualifier: ");
        buf.append(logSegCvgQualifier);
		buf.append("\nlogSegAgentProfile: ");
        buf.append(logSegAgentProfile);
		buf.append("\nlogSegLvl1AgentId: ");
        buf.append(logSegLvl1AgentId);
		buf.append("\nlogSegLvl1AgentProf: ");
        buf.append(logSegLvl1AgentProf);
		buf.append("\nlogSegProdGroupCode: ");
        buf.append(logSegProdGroupCode);
		buf.append("\nlogSegRoleCode: ");
        buf.append(logSegRoleCode);
		buf.append("\nlogSegTaxId: ");
        buf.append(logSegTaxId);
		buf.append("\nlogSegAddressType: ");
        buf.append(logSegAddressType);
		buf.append("\nlogSegFrequencyCode: ");
        buf.append(logSegFrequencyCode);
		buf.append("\nlogSegContractType: ");
        buf.append(logSegContractType);
        buf.append("\nlogSegHierLevel: ");
        buf.append(logSegHierLevel);
        buf.append("\nlogSegStateCode: ");
        buf.append(logSegStateCode);
		buf.append("\nlogSegLicenseType: ");
        buf.append(logSegLicenseType);
		buf.append("\nlogSegFinraSeriesCode: ");
        buf.append(logSegFinraSeriesCode);
        buf.append("\nlogSegAppointmentType: ");
        buf.append(logSegAppointmentType);
		buf.append("\nlogSegProductTraining: ");
        buf.append(logSegProductTraining);
		buf.append("\nlogSegProducerType: ");
        buf.append(logSegProducerType);
		buf.append("\nlogSegProductLine: ");
        buf.append(logSegProductLine);
		buf.append("\nlogSegNoteType: ");
        buf.append(logSegNoteType);
		buf.append("\nlogSeggoalType: ");
        buf.append(logSeggoalType);
        buf.append("\nlogSegGoalLevel: ");
        buf.append(logSegGoalLevel);
        buf.append("\nlogSegDistTblId: ");
        buf.append(logSegDistTblId);
		buf.append("\nlogSegAgentAccountId: ");
        buf.append(logSegAgentAccountId);
		buf.append("\nlogSegCompElemOrGrp: ");
        buf.append(logSegCompElemOrGrp);
        buf.append("\nlogSegProductOrGrp: ");
        buf.append(logSegProductOrGrp);
        buf.append("\nlogSegCheckpointId: ");
        buf.append(logSegCheckpointId);
		buf.append("\nlogSegSchemaId: ");
        buf.append(logSegSchemaId);
		buf.append("\nlogSegOriginatorCode: ");
        buf.append(logSegOriginatorCode);
		buf.append("\nlogSegErrorArea: ");
        buf.append(logSegErrorArea);
		buf.append("\nlogSegCopybook: ");
        buf.append(logSegCopybook);
		buf.append("\nlogSegImage: ");
        buf.append(logSegImage);
        buf.append("\nlogLabel: ");
        buf.append(logLabel);
        return buf.toString();
    }
}
