package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: T0190, PPLUS-659 */

/**
 * Data transfer interface that represents data in the VLOGS table.
 */
public interface VlogsModel
	extends UserContextAware
{
	/**
	 * Sets a new value to the logSequenceNo property.
	 * 
	 * @param value
	 *        New value for logSequenceNo property.
	 * @see #getLogSequenceNo
	 */
	public void setLogSequenceNo(Double value);

	/**
	 * Returns the current value of the logSequenceNo property.
	 * 
	 * @return The value of the logSequenceNo property.
	 * @see #setLogSequenceNo
	 */
	@MetaData(size = 14)
	public Double getLogSequenceNo();

	/**
	 * Returns the current value of the logSubSeqNo property.
	 * 
	 * @return The value of the logSubSeqNo property.
	 * @see #setLogSubSeqNo
	 */
	@MetaData(size = 6)
	public Integer getLogSubSeqNo() ;

	/**
	 * Sets a new value to the logSubSeqNo property.
	 * 
	 * @param value
	 *        New value for logSubSeqNo property.
	 * @see #getLogSubSeqNo
	 */
	public void setLogSubSeqNo(Integer logSubSeqNo);
	
	/**
	 * Return a Long value of the sequence number with no decimal.
	 */
	public Long getLogSequenceNoDisplay();

	/**
	 * Sets a new value to the logSequenceUow property.
	 * 
	 * @param value
	 *        New value for logSequenceUow property.
	 * @see #getLogSequenceUow
	 */
	public void setLogSequenceUow(Double value);

	/**
	 * Returns the current value of the logSequenceUow property.
	 * 
	 * @return The value of the logSequenceUow property.
	 * @see #setLogSequenceUow
	 */
	@MetaData(size = 14)
	public Double getLogSequenceUow();

	/**
	 * Sets a new value to the logSequenceTrx property.
	 * 
	 * @param value
	 *        New value for logSequenceTrx property.
	 * @see #getLogSequenceTrx
	 */
	public void setLogSequenceTrx(Double value);

	/**
	 * Returns the current value of the logSequenceTrx property.
	 * 
	 * @return The value of the logSequenceTrx property.
	 * @see #setLogSequenceTrx
	 */
	@MetaData(size = 14)
	public Double getLogSequenceTrx();

	/**
	 * Sets a new value to the logSequenceSub property.
	 * 
	 * @param value
	 *        New value for logSequenceSub property.
	 * @see #getLogSequenceSub
	 */
	public void setLogSequenceSub(Double value);

	/**
	 * Returns the current value of the logSequenceSub property.
	 * 
	 * @return The value of the logSequenceSub property.
	 * @see #setLogSequenceSub
	 */
	@MetaData(size = 14)
	public Double getLogSequenceSub();

	/**
	 * Sets a new value to the logBegTimestamp property.
	 * 
	 * @param value
	 *        New value for logBegTimestamp property.
	 * @see #getLogBegTimestamp
	 */
	public void setLogBegTimestamp(Timestamp value);

	/**
	 * Returns the current value of the logBegTimestamp property.
	 * 
	 * @return The value of the logBegTimestamp property.
	 * @see #setLogBegTimestamp
	 */
	@MetaData(size = 26)
	public Timestamp getLogBegTimestamp();

	/**
	 * Sets a new value to the logEndTimestamp property.
	 * 
	 * @param value
	 *        New value for logEndTimestamp property.
	 * @see #getLogEndTimestamp
	 */
	public void setLogEndTimestamp(Timestamp value);

	/**
	 * Returns the current value of the logEndTimestamp property.
	 * 
	 * @return The value of the logEndTimestamp property.
	 * @see #setLogEndTimestamp
	 */
	@MetaData(size = 26)
	public Timestamp getLogEndTimestamp();

	/**
	 * Sets a new value to the logElapsedTime property.
	 * 
	 * @param value
	 *        New value for logElapsedTime property.
	 * @see #getLogElapsedTime
	 */
	public void setLogElapsedTime(Double value);

	/**
	 * Returns the current value of the logElapsedTime property.
	 * 
	 * @return The value of the logElapsedTime property.
	 * @see #setLogElapsedTime
	 */
	@MetaData(size = 17, scale = 6)
	public Double getLogElapsedTime();

	/**
	 * Sets a new value to the logTaskId property.
	 * 
	 * @param value
	 *        New value for logTaskId property.
	 * @see #getLogTaskId
	 */
	public void setLogTaskId(String value);

	/**
	 * Returns the current value of the logTaskId property.
	 * 
	 * @return The value of the logTaskId property.
	 * @see #setLogTaskId
	 */
	@MetaData(size = 8)
	public String getLogTaskId();

	/**
	 * Returns the current value of the logSegCompanyCode property.
	 * 
	 * @return The value of the logSegCompanyCode property.
	 * @see #setLogSegCompanyCode
	 */
	@MetaData(size = 3)
	public String getLogSegCompanyCode(); 

	/**
	 * Sets a new value to the logSegCompanyCode property.
	 * 
	 * @param value
	 *        New value for logSegCompanyCode property.
	 * @see #getLogSegCompanyCode
	 */
	public void setLogSegCompanyCode(String logSegCompanyCode);

	/**
	 * Returns the current value of the logSegProductCode property.
	 * 
	 * @return The value of the logSegProductCode property.
	 * @see #setLogSegProductCode
	 */
	@MetaData(size = 2)
	public String getLogSegProductCode();

	/**
	 * Sets a new value to the logSegProductCode property.
	 * 
	 * @param value
	 *        New value for logSegProductCode property.
	 * @see #getLogSegProductCode
	 */
	public void setLogSegProductCode(String logSegProductCode);

	/**
	 * Returns the current value of the logSegPolicyNumber property.
	 * 
	 * @return The value of the logSegPolicyNumber property.
	 * @see #setLogSegPolicyNumber
	 */
	@MetaData(size = 15)
	public String getLogSegPolicyNumber();

	/**
	 * Sets a new value to the logSegPolicyNumber property.
	 * 
	 * @param value
	 *        New value for logSegPolicyNumber property.
	 * @see #getLogSegPolicyNumber
	 */
	public void setLogSegPolicyNumber(String logSegPolicyNumber);

	/**
	 * Returns the current value of the logSegAgentId property.
	 * 
	 * @return The value of the logSegAgentId property.
	 * @see #setLogSegAgentId
	 */
	@MetaData(size = 10)
	public String getLogSegAgentId();

	/**
	 * Sets a new value to the logSegAgentId property.
	 * 
	 * @param value
	 *        New value for logSegAgentId property.
	 * @see #getLogSegAgentId
	 */
	public void setLogSegAgentId(String logSegAgentId);

	/**
	 * Returns the current value of the logSegAgencyId property.
	 * 
	 * @return The value of the logSegAgencyId property.
	 * @see #setLogSegAgencyId
	 */
	@MetaData(size = 6)
	public String getLogSegAgencyId();

	/**
	 * Sets a new value to the logSegAgencyId property.
	 * 
	 * @param value
	 *        New value for logSegAgencyId property.
	 * @see #getLogSegAgencyId
	 */
	public void setLogSegAgencyId(String logSegAgencyId);

	/**
	 * Returns the current value of the logSegStartTypeDate property.
	 * 
	 * @return The value of the logSegStartTypeDate property.
	 * @see #setLogSegStartTypeDate
	 */
	public Date getLogSegStartTypeDate();

	/**
	 * Sets a new value to the logSegStartTypeDate property.
	 * 
	 * @param value
	 *        New value for logSegStartTypeDate property.
	 * @see #getLogSegStartTypeDate
	 */
	public void setLogSegStartTypeDate(Date logSegStartTypeDate);

	/**
	 * Returns the current value of the logSegEndTypeDate property.
	 * 
	 * @return The value of the logSegEndTypeDate property.
	 * @see #setLogSegEndTypeDate
	 */
	public Date getLogSegEndTypeDate();

	/**
	 * Sets a new value to the logSegEndTypeDate property.
	 * 
	 * @param value
	 *        New value for logSegEndTypeDate property.
	 * @see #getLogSegEndTypeDate
	 */
	public void setLogSegEndTypeDate(Date logSegEndTypeDate);

	/**
	 * Returns the current value of the logSegStatCoCode property.
	 * 
	 * @return The value of the logSegStatCoCode property.
	 * @see #setLogSegStatCoCode
	 */
	@MetaData(size = 3)
	public String getLogSegStatCoCode();

	/**
	 * Sets a new value to the logSegStatCoCode property.
	 * 
	 * @param value
	 *        New value for logSegStatCoCode property.
	 * @see #getLogSegStatCoCode
	 */
	public void setLogSegStatCoCode(String logSegStatCoCode);

	/**
	 * Returns the current value of the logSegPlanCode property.
	 * 
	 * @return The value of the logSegPlanCode property.
	 * @see #setLogSegPlanCode
	 */
	@MetaData(size = 6)
	public String getLogSegPlanCode();

	/**
	 * Sets a new value to the logSegPlanCode property.
	 * 
	 * @param value
	 *        New value for logSegPlanCode property.
	 * @see #getLogSegPlanCode
	 */
	public void setLogSegPlanCode(String logSegPlanCode);

	/**
	 * Returns the current value of the logSegCvgQualifier property.
	 * 
	 * @return The value of the logSegCvgQualifier property.
	 * @see #setLogSegCvgQualifier
	 */
	@MetaData(size = 40)
	public String getLogSegCvgQualifier();

	/**
	 * Sets a new value to the logSegCvgQualifier property.
	 * 
	 * @param value
	 *        New value for logSegCvgQualifier property.
	 * @see #getLogSegCvgQualifier
	 */
	public void setLogSegCvgQualifier(String logSegCvgQualifier);

	/**
	 * Returns the current value of the logSegAgentProfile property.
	 * 
	 * @return The value of the logSegAgentProfile property.
	 * @see #setLogSegAgentProfile
	 */
	@MetaData(size = 3)
	public String getLogSegAgentProfile();

	/**
	 * Sets a new value to the logSegAgentProfile property.
	 * 
	 * @param value
	 *        New value for logSegAgentProfile property.
	 * @see #getLogSegAgentProfile
	 */
	public void setLogSegAgentProfile(String logSegAgentProfile);

	/**
	 * Returns the current value of the logSegLvl1AgentId property.
	 * 
	 * @return The value of the logSegLvl1AgentId property.
	 * @see #setLogSegLvl1AgentId
	 */
	@MetaData(size = 10)
	public String getLogSegLvl1AgentId();

	/**
	 * Sets a new value to the logSegLvl1AgentId property.
	 * 
	 * @param value
	 *        New value for logSegLvl1AgentId property.
	 * @see #getLogSegLvl1AgentId
	 */
	public void setLogSegLvl1AgentId(String logSegLvl1AgentId);

	/**
	 * Returns the current value of the logSegLvl1AgentProf property.
	 * 
	 * @return The value of the logSegLvl1AgentProf property.
	 * @see #setLogSegLvl1AgentProf
	 */
	@MetaData(size = 3)
	public String getLogSegLvl1AgentProf();

	/**
	 * Sets a new value to the logSegLvl1AgentProf property.
	 * 
	 * @param value
	 *        New value for logSegLvl1AgentProf property.
	 * @see #getLogSegLvl1AgentProf
	 */
	public void setLogSegLvl1AgentProf(String logSegLvl1AgentProf);

	/**
	 * Returns the current value of the logSegProdGroupCode property.
	 * 
	 * @return The value of the logSegProdGroupCode property.
	 * @see #setLogSegProdGroupCode
	 */
	@MetaData(size = 2)
	public String getLogSegProdGroupCode();

	/**
	 * Sets a new value to the logSegProdGroupCode property.
	 * 
	 * @param value
	 *        New value for logSegProdGroupCode property.
	 * @see #getLogSegProdGroupCode
	 */
	public void setLogSegProdGroupCode(String logSegProdGroupCode);

	/**
	 * Returns the current value of the logSegRoleCode property.
	 * 
	 * @return The value of the logSegRoleCode property.
	 * @see #setLogSegRoleCode
	 */
	@MetaData(size = 2)
	public String getLogSegRoleCode();

	/**
	 * Sets a new value to the logSegRoleCode property.
	 * 
	 * @param value
	 *        New value for logSegRoleCode property.
	 * @see #getLogSegRoleCode
	 */
	public void setLogSegRoleCode(String logSegRoleCode);

	/**
	 * Returns the current value of the logSegTaxId property.
	 * 
	 * @return The value of the logSegTaxId property.
	 * @see #setLogSegTaxId
	 */
	@MetaData(size = 10)
	public String getLogSegTaxId();

	/**
	 * Sets a new value to the logSegTaxId property.
	 * 
	 * @param value
	 *        New value for logSegTaxId property.
	 * @see #getLogSegTaxId
	 */
	public void setLogSegTaxId(String logSegTaxId);

	/**
	 * Returns the current value of the logSegAddressType property.
	 * 
	 * @return The value of the logSegAddressType property.
	 * @see #setLogSegAddressType
	 */
	@MetaData(size = 6)
	public String getLogSegAddressType();

	/**
	 * Sets a new value to the logSegAddressType property.
	 * 
	 * @param value
	 *        New value for logSegAddressType property.
	 * @see #getLogSegAddressType
	 */
	public void setLogSegAddressType(String logSegAddressType);

	/**
	 * Returns the current value of the logSegFrequencyCode property.
	 * 
	 * @return The value of the logSegFrequencyCode property.
	 * @see #setLogSegFrequencyCode
	 */
	@MetaData(size = 2)
	public String getLogSegFrequencyCode();

	/**
	 * Sets a new value to the logSegFrequencyCode property.
	 * 
	 * @param value
	 *        New value for logSegFrequencyCode property.
	 * @see #getLogSegFrequencyCode
	 */
	public void setLogSegFrequencyCode(String logSegFrequencyCode);

	/**
	 * Returns the current value of the logSegContractType property.
	 * 
	 * @return The value of the logSegContractType property.
	 * @see #setLogSegContractType
	 */
	@MetaData(size = 6)
	public String getLogSegContractType();

	/**
	 * Sets a new value to the logSegContractType property.
	 * 
	 * @param value
	 *        New value for logSegContractType property.
	 * @see #getLogSegContractType
	 */
	public void setLogSegContractType(String logSegContractType);

	/**
	 * Returns the current value of the logSegHierLevel property.
	 * 
	 * @return The value of the logSegHierLevel property.
	 * @see #setLogSegHierLevel
	 */
	public String getLogSegHierLevel();

	/**
	 * Sets a new value to the logSegHierLevel property.
	 * 
	 * @param value
	 *        New value for logSegHierLevel property.
	 * @see #getLogSegHierLevel
	 */
	public void setLogSegHierLevel(String logSegHierLevel);

	/**
	 * Returns the current value of the logSegStateCode property.
	 * 
	 * @return The value of the logSegStateCode property.
	 * @see #setLogSegStateCode
	 */
	@MetaData(size =3)
	public String getLogSegStateCode();

	/**
	 * Sets a new value to the logSegStateCode property.
	 * 
	 * @param value
	 *        New value for logSegStateCode property.
	 * @see #getLogSegStateCode
	 */
	public void setLogSegStateCode(String logSegStateCode);
	
	/**
	 * Returns the current value of the logSegLicenseType property.
	 * 
	 * @return The value of the logSegLicenseType property.
	 * @see #setLogSegLicenseType
	 */
	@MetaData(size =1)
	public String getLogSegLicenseType();

	/**
	 * Sets a new value to the logSegLicenseType property.
	 * 
	 * @param value
	 *        New value for logSegLicenseType property.
	 * @see #getLogSegLicenseType
	 */
	public void setLogSegLicenseType(String logSegLicenseType);

	/**
	 * Returns the current value of the logSegFinraSeriesCode property.
	 * 
	 * @return The value of the logSegFinraSeriesCode property.
	 * @see #setLogSegFinraSeriesCode
	 */
	@MetaData(size =2)
	public String getLogSegFinraSeriesCode();

	/**
	 * Sets a new value to the logSegFinraSeriesCode property.
	 * 
	 * @param value
	 *        New value for logSegFinraSeriesCode property.
	 * @see #getLogSegFinraSeriesCode
	 */
	public void setLogSegFinraSeriesCode(String logSegFinraSeriesCode);

	/**
	 * Returns the current value of the logSegAppointmentType property.
	 * 
	 * @return The value of the logSegAppointmentType property.
	 * @see #setLogSegAppointmentType
	 */
	@MetaData(size =1)
	public String getLogSegAppointmentType();

	/**
	 * Sets a new value to the logSegAppointmentType property.
	 * 
	 * @param value
	 *        New value for logSegAppointmentType property.
	 * @see #getLogSegAppointmentType
	 */
	public void setLogSegAppointmentType(String logSegAppointmentType);

	/**
	 * Returns the current value of the logSegProductTraining property.
	 * 
	 * @return The value of the logSegProductTraining property.
	 * @see #setLogSegProductTraining
	 */
	@MetaData(size =6)
	public String getLogSegProductTraining();

	/**
	 * Sets a new value to the logSegProductTraining property.
	 * 
	 * @param value
	 *        New value for logSegProductTraining property.
	 * @see #getLogSegProductTraining
	 */
	public void setLogSegProductTraining(String logSegProductTraining);

	/**
	 * Returns the current value of the logSegProducerType property.
	 * 
	 * @return The value of the logSegProducerType property.
	 * @see #setLogSegProducerType
	 */
	@MetaData(size =1)
	public String getLogSegProducerType();

	/**
	 * Sets a new value to the logSegProducerType property.
	 * 
	 * @param value
	 *        New value for logSegProducerType property.
	 * @see #getLogSegProducerType
	 */
	public void setLogSegProducerType(String logSegProducerType);

	/**
	 * Returns the current value of the logSegProductLine property.
	 * 
	 * @return The value of the logSegProductLine property.
	 * @see #setLogSegProductLine
	 */
	@MetaData(size =2)
	public String getLogSegProductLine();

	/**
	 * Sets a new value to the logSegProductLine property.
	 * 
	 * @param value
	 *        New value for logSegProductLine property.
	 * @see #getLogSegProductLine
	 */
	public void setLogSegProductLine(String logSegProductLine);

	/**
	 * Returns the current value of the logSegNoteType property.
	 * 
	 * @return The value of the logSegNoteType property.
	 * @see #setLogSegNoteType
	 */
	@MetaData(size =4)
	public String getLogSegNoteType();

	/**
	 * Sets a new value to the logSegNoteType property.
	 * 
	 * @param value
	 *        New value for logSegNoteType property.
	 * @see #getLogSegNoteType
	 */
	public void setLogSegNoteType(String logSegNoteType);

	/**
	 * Returns the current value of the logSeggoalType property.
	 * 
	 * @return The value of the logSeggoalType property.
	 * @see #setLogSeggoalType
	 */
	@MetaData(size =10)
	public String getLogSeggoalType();

	/**
	 * Sets a new value to the logSeggoalType property.
	 * 
	 * @param value
	 *        New value for logSeggoalType property.
	 * @see #getLogSeggoalType
	 */
	public void setLogSeggoalType(String logSeggoalType);

	/**
	 * Returns the current value of the logSegGoalLevel property.
	 * 
	 * @return The value of the logSegGoalLevel property.
	 * @see #setLogSegGoalLevel
	 */
	@MetaData(size =2)
	public String getLogSegGoalLevel();

	/**
	 * Sets a new value to the logSegGoalLevel property.
	 * 
	 * @param value
	 *        New value for logSegGoalLevel property.
	 * @see #getLogSegGoalLevel
	 */
	public void setLogSegGoalLevel(String logSegGoalLevel);

	/**
	 * Returns the current value of the logSegDistTblId property.
	 * 
	 * @return The value of the logSegDistTblId property.
	 * @see #setLogSegDistTblId
	 */
	@MetaData(size =3)
	public String getLogSegDistTblId();

	/**
	 * Sets a new value to the logSegDistTblId property.
	 * 
	 * @param value
	 *        New value for logSegDistTblId property.
	 * @see #getLogSegDistTblId
	 */
	public void setLogSegDistTblId(String logSegDistTblId);

	/**
	 * Returns the current value of the logSegAgentAccountId property.
	 * 
	 * @return The value of the logSegAgentAccountId property.
	 * @see #setLogSegAgentAccountId
	 */
	@MetaData(size =6)
	public String getLogSegAgentAccountId();

	/**
	 * Sets a new value to the logSegAgentAccountId property.
	 * 
	 * @param value
	 *        New value for logSegAgentAccountId property.
	 * @see #getLogSegAgentAccountId
	 */
	public void setLogSegAgentAccountId(String logSegAgentAccoutnId);

	/**
	 * Returns the current value of the logSegCompElemOrGrp property.
	 * 
	 * @return The value of the logSegCompElemOrGrp property.
	 * @see #setLogSegCompElemOrGrp
	 */
	@MetaData(size =6)
	public String getLogSegCompElemOrGrp();

	/**
	 * Sets a new value to the logSegCompElemOrGrp property.
	 * 
	 * @param value
	 *        New value for logSegCompElemOrGrp property.
	 * @see #getLlogSegCompElemOrGrp
	 */
	public void setLogSegCompElemOrGrp(String logSegCompElemOrGrp);

	/**
	 * Returns the current value of the logSegProductOrGrp property.
	 * 
	 * @return The value of the logSegProductOrGrp property.
	 * @see #setLogSegProductOrGrp
	 */
	@MetaData(size =8)
	public String getLogSegProductOrGrp();

	/**
	 * Sets a new value to the logSegProductOrGrp property.
	 * 
	 * @param value
	 *        New value for logSegProductOrGrp property.
	 * @see #getLogSegProductOrGrp
	 */
	public void setLogSegProductOrGrp(String logSegProductOrGrp);

	/**
	 * Returns the current value of the logSegCheckpointId property.
	 * 
	 * @return The value of the logSegCheckpointId property.
	 * @see #setLogSegCheckpointId
	 */
	@MetaData(size =6)
	public String getLogSegCheckpointId();

	/**
	 * Sets a new value to the logSegCheckpointId property.
	 * 
	 * @param value
	 *        New value for logSegCheckpointId property.
	 * @see #getLogSegCheckpointId
	 */
	public void setLogSegCheckpointId(String logSegCheckpointId);

	/**
	 * Returns the current value of the logSegSchemaId property.
	 * 
	 * @return The value of the logSegSchemaId property.
	 * @see #setLogSegSchemaId
	 */
	public String getLogSegSchemaId();

	/**
	 * Sets a new value to the logSegSchemaId property.
	 * 
	 * @param value
	 *        New value for logSegSchemaId property.
	 * @see #getLogSegSchemaId
	 */
	public void setLogSegSchemaId(String logSegSchemaId);

	/**
	 * Returns the current value of the logSegOriginatorCode property.
	 * 
	 * @return The value of the logSegOriginatorCode property.
	 * @see #setLogSegOriginatorCode
	 */
	@MetaData(size =8)
	public String getLogSegOriginatorCode();

	/**
	 * Sets a new value to the logSegOriginatorCode property.
	 * 
	 * @param value
	 *        New value for logSegOriginatorCode property.
	 * @see #getLogSegOriginatorCode
	 */
	public void setLogSegOriginatorCode(String logSegOriginatorCode);

	/**
	 * Returns the current value of the logSegErrorArea property.
	 * 
	 * @return The value of the logSegErrorArea property.
	 * @see #setLogSegErrorArea
	 */
	@MetaData(size =40)
	public String getLogSegErrorArea();

	/**
	 * Sets a new value to the logSegErrorArea property.
	 * 
	 * @param value
	 *        New value for logSegErrorArea property.
	 * @see #getLogSegErrorArea
	 */
	public void setLogSegErrorArea(String logSegErrorArea);

	/**
	 *Returns the current value of the logSegCopybook property.
	 * 
	 * @return The value of the logSegCopybook property.
	 * @see #setLogSegCopybook
	 */
	@MetaData(size =8)
	public String getLogSegCopybook();

	/**
	 * Sets a new value to the logSegCopybook property.
	 * 
	 * @param value
	 *        New value for logSegCopybook property.
	 * @see #getLogSegCopybook
	 */
	public void setLogSegCopybook(String logSegCopybook);

	/**
	 * Returns the current value of the logSegImage property.
	 * 
	 * @return The value of the logSegImage property.
	 * @see #setLogSegImage
	 */
	@MetaData(size = 64000)
	public byte[] getLogSegImage();

	/**
	 * Sets a new value to the logSegImage property.
	 * 
	 * @param value
	 *        New value for logSegImage property.
	 * @see #getLogSegImage
	 */
	public void setLogSegImage(byte[] logSegImage);
	
	/**
	 * Sets a new value to the logLabel property.
	 * 
	 * @param value
	 *        New value for logLabel property.
	 * @see #getLogLabel
	 */
	public void setLogLabel(String value);

	/**
	 * Returns the current value of the logLabel property.
	 * 
	 * @return The value of the logLabel property.
	 * @see #setLogLabel
	 */
	@MetaData(size = 15)
	public String getLogLabel();

}

