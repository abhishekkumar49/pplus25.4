package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: T0190 */

/**
 * Data transfer interface that represents data in the VLOGT table.
 */
public interface VlogtModel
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
	 * Return a Long value of the sequence number with no decimal.
	 */
	public Long getLogSequenceNoDisplay();

	/**
	 * Sets a new value to the logSubSeqNo property.
	 * 
	 * @param value
	 *        New value for logSubSeqNo property.
	 * @see #getLogSubSeqNo
	 */
	public void setLogSubSeqNo(Integer value);

	/**
	 * Returns the current value of the logSubSeqNo property.
	 * 
	 * @return The value of the logSubSeqNo property.
	 * @see #setLogSubSeqNo
	 */
	@MetaData(size = 6)
	public Integer getLogSubSeqNo();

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
	 * Sets a new value to the logItaxTableId property.
	 * 
	 * @param value
	 *        New value for logItaxTableId property.
	 * @see #getLogItaxTableId
	 */
	public void setLogItaxTableId(String value);

	/**
	 * Returns the current value of the logItaxTableId property.
	 * 
	 * @return The value of the logItaxTableId property.
	 * @see #setLogItaxTableId
	 */
	@MetaData(size = 3)
	public String getLogItaxTableId();

	/**
	 * Sets a new value to the logItaxRequestType property.
	 * 
	 * @param value
	 *        New value for logItaxRequestType property.
	 * @see #getLogItaxRequestType
	 */
	public void setLogItaxRequestType(String value);

	/**
	 * Returns the current value of the logItaxRequestType property.
	 * 
	 * @return The value of the logItaxRequestType property.
	 * @see #setLogItaxRequestType
	 */
	@MetaData(size = 4)
	public String getLogItaxRequestType();

	/**
	 * Sets a new value to the logItaxCompanyCode property.
	 * 
	 * @param value
	 *        New value for logItaxCompanyCode property.
	 * @see #getLogItaxCompanyCode
	 */
	public void setLogItaxCompanyCode(String value);

	/**
	 * Returns the current value of the logItaxCompanyCode property.
	 * 
	 * @return The value of the logItaxCompanyCode property.
	 * @see #setLogItaxCompanyCode
	 */
	@MetaData(size = 3)
	public String getLogItaxCompanyCode();

	/**
	 * Sets a new value to the logItaxPlanCode property.
	 * 
	 * @param value
	 *        New value for logItaxPlanCode property.
	 * @see #getLogItaxPlanCode
	 */
	public void setLogItaxPlanCode(String value);

	/**
	 * Returns the current value of the logItaxPlanCode property.
	 * 
	 * @return The value of the logItaxPlanCode property.
	 * @see #setLogItaxPlanCode
	 */
	@MetaData(size = 6)
	public String getLogItaxPlanCode();

	/**
	 * Sets a new value to the logItaxProductCode property.
	 * 
	 * @param value
	 *        New value for logItaxProductCode property.
	 * @see #getLogItaxProductCode
	 */
	public void setLogItaxProductCode(String value);

	/**
	 * Returns the current value of the logItaxProductCode property.
	 * 
	 * @return The value of the logItaxProductCode property.
	 * @see #setLogItaxProductCode
	 */
	@MetaData(size = 2)
	public String getLogItaxProductCode();

	/**
	 * Sets a new value to the logItaxEffectiveDate property.
	 * 
	 * @param value
	 *        New value for logItaxEffectiveDate property.
	 * @see #getLogItaxEffectiveDate
	 */
	public void setLogItaxEffectiveDate(Date value);

	/**
	 * Returns the current value of the logItaxEffectiveDate property.
	 * 
	 * @return The value of the logItaxEffectiveDate property.
	 * @see #setLogItaxEffectiveDate
	 */
	public Date getLogItaxEffectiveDate();

	/**
	 * Sets a new value to the logItaxReturnStatus property.
	 * 
	 * @param value
	 *        New value for logItaxReturnStatus property.
	 * @see #getLogItaxReturnStatus
	 */
	public void setLogItaxReturnStatus(String value);

	/**
	 * Returns the current value of the logItaxReturnStatus property.
	 * 
	 * @return The value of the logItaxReturnStatus property.
	 * @see #setLogItaxReturnStatus
	 */
	@MetaData(size = 4)
	public String getLogItaxReturnStatus();

	/**
	 * Sets a new value to the logItaxEntryNumber property.
	 * 
	 * @param value
	 *        New value for logItaxEntryNumber property.
	 * @see #getLogItaxEntryNumber
	 */
	public void setLogItaxEntryNumber(String value);

	/**
	 * Returns the current value of the logItaxEntryNumber property.
	 * 
	 * @return The value of the logItaxEntryNumber property.
	 * @see #setLogItaxEntryNumber
	 */
	@MetaData(size = 16)
	public String getLogItaxEntryNumber();

	/**
	 * Sets a new value to the logItaxVariation property.
	 * 
	 * @param value
	 *        New value for logItaxVariation property.
	 * @see #getLogItaxVariation
	 */
	public void setLogItaxVariation(String value);

	/**
	 * Returns the current value of the logItaxVariation property.
	 * 
	 * @return The value of the logItaxVariation property.
	 * @see #setLogItaxVariation
	 */
	@MetaData(size = 1)
	public String getLogItaxVariation();

	/**
	 * Sets a new value to the logItaxIssueState property.
	 * 
	 * @param value
	 *        New value for logItaxIssueState property.
	 * @see #getLogItaxIssueState
	 */
	public void setLogItaxIssueState(String value);

	/**
	 * Returns the current value of the logItaxIssueState property.
	 * 
	 * @return The value of the logItaxIssueState property.
	 * @see #setLogItaxIssueState
	 */
	@MetaData(size = 3)
	public String getLogItaxIssueState();

	/**
	 * Sets a new value to the logItaxLob property.
	 * 
	 * @param value
	 *        New value for logItaxLob property.
	 * @see #getLogItaxLob
	 */
	public void setLogItaxLob(String value);

	/**
	 * Returns the current value of the logItaxLob property.
	 * 
	 * @return The value of the logItaxLob property.
	 * @see #setLogItaxLob
	 */
	@MetaData(size = 3)
	public String getLogItaxLob();

	/**
	 * Sets a new value to the logItaxFavCode property.
	 * 
	 * @param value
	 *        New value for logItaxFavCode property.
	 * @see #getLogItaxFavCode
	 */
	public void setLogItaxFavCode(String value);

	/**
	 * Returns the current value of the logItaxFavCode property.
	 * 
	 * @return The value of the logItaxFavCode property.
	 * @see #setLogItaxFavCode
	 */
	@MetaData(size = 6)
	public String getLogItaxFavCode();

	/**
	 * Sets a new value to the logItaxFundNumber property.
	 * 
	 * @param value
	 *        New value for logItaxFundNumber property.
	 * @see #getLogItaxFundNumber
	 */
	public void setLogItaxFundNumber(String value);

	/**
	 * Returns the current value of the logItaxFundNumber property.
	 * 
	 * @return The value of the logItaxFundNumber property.
	 * @see #setLogItaxFundNumber
	 */
	@MetaData(size = 8)
	public String getLogItaxFundNumber();

	/**
	 * Sets a new value to the logItaxProgramIdent property.
	 * 
	 * @param value
	 *        New value for logItaxProgramIdent property.
	 * @see #getLogItaxProgramIdent
	 */
	public void setLogItaxProgramIdent(String value);

	/**
	 * Returns the current value of the logItaxProgramIdent property.
	 * 
	 * @return The value of the logItaxProgramIdent property.
	 * @see #setLogItaxProgramIdent
	 */
	@MetaData(size = 15)
	public String getLogItaxProgramIdent();

	/**
	 * Sets a new value to the logItaxRequestEntry property.
	 * 
	 * @param value
	 *        New value for logItaxRequestEntry property.
	 * @see #getLogItaxRequestEntry
	 */
	public void setLogItaxRequestEntry(String value);

	/**
	 * Returns the current value of the logItaxRequestEntry property.
	 * 
	 * @return The value of the logItaxRequestEntry property.
	 * @see #setLogItaxRequestEntry
	 */
	@MetaData(size = 16)
	public String getLogItaxRequestEntry();

	/**
	 * Sets a new value to the logItaxCopybook property.
	 * 
	 * @param value
	 *        New value for logItaxCopybook property.
	 * @see #getLogItaxCopybook
	 */
	public void setLogItaxCopybook(String value);

	/**
	 * Returns the current value of the logItaxCopybook property.
	 * 
	 * @return The value of the logItaxCopybook property.
	 * @see #setLogItaxCopybook
	 */
	@MetaData(size = 8)
	public String getLogItaxCopybook();

	/**
	 * Sets a new value to the logItaxImage property.
	 * 
	 * @param value
	 *        New value for logItaxImage property.
	 * @see #getLogItaxImage
	 */
	public void setLogItaxImage(byte[] value);

	/**
	 * Returns the current value of the logItaxImage property.
	 * 
	 * @return The value of the logItaxImage property.
	 * @see #setLogItaxImage
	 */
	@MetaData(size = 64000)
	public byte[] getLogItaxImage();
}

