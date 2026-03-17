package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: T0190 */

/**
 * Data transfer interface that represents data in the VLOGE table.
 */
public interface VlogeModel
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
	 * Sets a new value to the logExtrCompanyCode property.
	 * 
	 * @param value
	 *        New value for logExtrCompanyCode property.
	 * @see #getLogExtrCompanyCode
	 */
	public void setLogExtrCompanyCode(String value);

	/**
	 * Returns the current value of the logExtrCompanyCode property.
	 * 
	 * @return The value of the logExtrCompanyCode property.
	 * @see #setLogExtrCompanyCode
	 */
	@MetaData(size = 3)
	public String getLogExtrCompanyCode();

	/**
	 * Sets a new value to the logExtrProductCode property.
	 * 
	 * @param value
	 *        New value for logExtrProductCode property.
	 * @see #getLogExtrProductCode
	 */
	public void setLogExtrProductCode(String value);

	/**
	 * Returns the current value of the logExtrProductCode property.
	 * 
	 * @return The value of the logExtrProductCode property.
	 * @see #setLogExtrProductCode
	 */
	@MetaData(size = 2)
	public String getLogExtrProductCode();

	/**
	 * Sets a new value to the logExtrPolicyNumber property.
	 * 
	 * @param value
	 *        New value for logExtrPolicyNumber property.
	 * @see #getLogExtrPolicyNumber
	 */
	public void setLogExtrPolicyNumber(String value);

	/**
	 * Returns the current value of the logExtrPolicyNumber property.
	 * 
	 * @return The value of the logExtrPolicyNumber property.
	 * @see #setLogExtrPolicyNumber
	 */
	@MetaData(size = 15)
	public String getLogExtrPolicyNumber();

	/**
	 * Sets a new value to the logExtrAgentId property.
	 * 
	 * @param value
	 *        New value for logExtrAgentId property.
	 * @see #getLogExtrAgentId
	 */
	public void setLogExtrAgentId(String value);

	/**
	 * Returns the current value of the logExtrAgentId property.
	 * 
	 * @return The value of the logExtrAgentId property.
	 * @see #setLogExtrAgentId
	 */
	@MetaData(size = 10)
	public String getLogExtrAgentId();

	/**
	 * Sets a new value to the logExtrAgentProfile property.
	 * 
	 * @param value
	 *        New value for logExtrAgentProfile property.
	 * @see #getLogExtrAgentProfile
	 */
	public void setLogExtrAgentProfile(String value);

	/**
	 * Returns the current value of the logExtrAgentProfile property.
	 * 
	 * @return The value of the logExtrAgentProfile property.
	 * @see #setLogExtrAgentProfile
	 */
	@MetaData(size = 3)
	public String getLogExtrAgentProfile();

	/**
	 * Sets a new value to the logExtrTrxCode property.
	 * 
	 * @param value
	 *        New value for logExtrTrxCode property.
	 * @see #getLogExtrTrxCode
	 */
	public void setLogExtrTrxCode(String value);

	/**
	 * Returns the current value of the logExtrTrxCode property.
	 * 
	 * @return The value of the logExtrTrxCode property.
	 * @see #setLogExtrTrxCode
	 */
	@MetaData(size = 4)
	public String getLogExtrTrxCode();

	/**
	 * Sets a new value to the LogExtrPayTrxCode property.
	 * 
	 * @param value
	 *        New value for LogExtrPayTrxCode property.
	 * @see #getLogExtrPayTrxCode
	 */
	public void setLogExtrPayTrxCode(String value);

	/**
	 * Returns the current value of the LogExtrPayTrxCode property.
	 * 
	 * @return The value of the LogExtrPayTrxCode property.
	 * @see #setLogExtrPayTrxCode
	 */
	@MetaData(size = 4)
	public String getLogExtrPayTrxCode();
	
	/**
	 * Sets a new value to the logExtrEffectiveDate property.
	 * 
	 * @param value
	 *        New value for logExtrEffectiveDate property.
	 * @see #getLogExtrEffectiveDate
	 */
	public void setLogExtrEffectiveDate(Date value);

	/**
	 * Returns the current value of the logExtrEffectiveDate property.
	 * 
	 * @return The value of the logExtrEffectiveDate property.
	 * @see #setLogExtrEffectiveDate
	 */
	public Date getLogExtrEffectiveDate();

	/**
	 * Sets a new value to the logExtrOriginatorCode property.
	 * 
	 * @param value
	 *        New value for logExtrOriginatorCode property.
	 * @see #getLogExtrOriginatorCode
	 */
	public void setLogExtrOriginatorCode(String value);

	/**
	 * Returns the current value of the logExtrOriginatorCode property.
	 * 
	 * @return The value of the logExtrOriginatorCode property.
	 * @see #setLogExtrOriginatorCode
	 */
	@MetaData(size = 8)
	public String getLogExtrOriginatorCode();

	/**
	 * Sets a new value to the logExtrType property.
	 * 
	 * @param value
	 *        New value for logExtrType property.
	 * @see #getLogExtrType
	 */
	public void setLogExtrType(String value);

	/**
	 * Returns the current value of the logExtrType property.
	 * 
	 * @return The value of the logExtrType property.
	 * @see #setLogExtrType
	 */
	@MetaData(size = 5)
	public String getLogExtrType();

	/**
	 * Sets a new value to the logExtrCopybook property.
	 * 
	 * @param value
	 *        New value for logExtrCopybook property.
	 * @see #getLogExtrCopybook
	 */
	public void setLogExtrCopybook(String value);

	/**
	 * Returns the current value of the logExtrCopybook property.
	 * 
	 * @return The value of the logExtrCopybook property.
	 * @see #setLogExtrCopybook
	 */
	@MetaData(size = 8)
	public String getLogExtrCopybook();

	/**
	 * Sets a new value to the logExtrImage property.
	 * 
	 * @param value
	 *        New value for logExtrImage property.
	 * @see #getLogExtrImage
	 */
	public void setLogExtrImage(byte[] value);

	/**
	 * Returns the current value of the logExtrImage property.
	 * 
	 * @return The value of the logExtrImage property.
	 * @see #setLogExtrImage
	 */
	@MetaData(size = 64000)
	public byte[] getLogExtrImage();
}

