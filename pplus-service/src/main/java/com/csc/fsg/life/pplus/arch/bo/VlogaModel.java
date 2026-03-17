package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: T0190 */

/**
 * Data transfer interface that represents data in the VLOGA table.
 */
public interface VlogaModel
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
	 * Sets a new value to the logTrxCompanyCode property.
	 * 
	 * @param value
	 *        New value for logTrxCompanyCode property.
	 * @see #getLogTrxCompanyCode
	 */
	public void setLogTrxCompanyCode(String value);

	/**
	 * Returns the current value of the logTrxCompanyCode property.
	 * 
	 * @return The value of the logTrxCompanyCode property.
	 * @see #setLogTrxCompanyCode
	 */
	@MetaData(size = 3)
	public String getLogTrxCompanyCode();

	/**
	 * Sets a new value to the logTrxProductCode property.
	 * 
	 * @param value
	 *        New value for logTrxProductCode property.
	 * @see #getLogTrxProductCode
	 */
	public void setLogTrxProductCode(String value);

	/**
	 * Returns the current value of the logTrxProductCode property.
	 * 
	 * @return The value of the logTrxProductCode property.
	 * @see #setLogTrxProductCode
	 */
	@MetaData(size = 2)
	public String getLogTrxProductCode();

	/**
	 * Sets a new value to the logTrxPolicyNumber property.
	 * 
	 * @param value
	 *        New value for logTrxPolicyNumber property.
	 * @see #getLogTrxPolicyNumber
	 */
	public void setLogTrxPolicyNumber(String value);

	/**
	 * Returns the current value of the logTrxPolicyNumber property.
	 * 
	 * @return The value of the logTrxPolicyNumber property.
	 * @see #setLogTrxPolicyNumber
	 */
	@MetaData(size = 15)
	public String getLogTrxPolicyNumber();

	/**
	 * Sets a new value to the logTrxAgentId property.
	 * 
	 * @param value
	 *        New value for logTrxAgentId property.
	 * @see #getLogTrxAgentId
	 */
	public void setLogTrxAgentId(String value);

	/**
	 * Returns the current value of the logTrxAgentId property.
	 * 
	 * @return The value of the logTrxAgentId property.
	 * @see #setLogTrxAgentId
	 */
	@MetaData(size = 10)
	public String getLogTrxAgentId();
	
	/**
	 * Sets a new value to the logTrxAgentProfile property.
	 * 
	 * @param value
	 *        New value for logTrxAgentProfile property.
	 * @see #getLogTrxAgentProfile
	 */
	public void setLogTrxAgentProfile(String value);

	/**
	 * Returns the current value of the logTrxAgentProfile property.
	 * 
	 * @return The value of the logTrxAgentProfile property.
	 * @see #setLogTrxAgentProfile
	 */
	@MetaData(size = 3)
	public String getLogTrxAgentProfile();
	
	/**
	 * Sets a new value to the logTrxCode property.
	 * 
	 * @param value
	 *        New value for logTrxCode property.
	 * @see #getLogTrxCode
	 */
	public void setLogTrxCode(String value);

	/**
	 * Returns the current value of the logTrxCode property.
	 * 
	 * @return The value of the logTrxCode property.
	 * @see #setLogTrxCode
	 */
	@MetaData(size = 4)
	public String getLogTrxCode();

	/**
	 * Sets a new value to the logTrxEffectiveDate property.
	 * 
	 * @param value
	 *        New value for logTrxEffectiveDate property.
	 * @see #getLogTrxEffectiveDate
	 */
	public void setLogTrxEffectiveDate(Date value);

	/**
	 * Returns the current value of the logTrxEffectiveDate property.
	 * 
	 * @return The value of the logTrxEffectiveDate property.
	 * @see #setLogTrxEffectiveDate
	 */
	public Date getLogTrxEffectiveDate();

	/**
	 * Sets a new value to the logTrxOriginatorCode property.
	 * 
	 * @param value
	 *        New value for logTrxOriginatorCode property.
	 * @see #getLogTrxOriginatorCode
	 */
	public void setLogTrxOriginatorCode(String value);

	/**
	 * Returns the current value of the logTrxOriginatorCode property.
	 * 
	 * @return The value of the logTrxOriginatorCode property.
	 * @see #setLogTrxOriginatorCode
	 */
	@MetaData(size = 8)
	public String getLogTrxOriginatorCode();

	/**
	 * Sets a new value to the logTrxFileCode property.
	 * 
	 * @param value
	 *        New value for logTrxFileCode property.
	 * @see #getLogTrxFileCode
	 */
	public void setLogTrxFileCode(Integer value);

	/**
	 * Returns the current value of the logTrxFileCode property.
	 * 
	 * @return The value of the logTrxFileCode property.
	 * @see #setLogTrxFileCode
	 */
	@MetaData(size = 7)
	public Integer getLogTrxFileCode();

	/**
	 * Sets a new value to the logTrxReversalCode property.
	 * 
	 * @param value
	 *        New value for logTrxReversalCode property.
	 * @see #getLogTrxReversalCode
	 */
	public void setLogTrxReversalCode(String value);

	/**
	 * Returns the current value of the logTrxReversalCode property.
	 * 
	 * @return The value of the logTrxReversalCode property.
	 * @see #setLogTrxReversalCode
	 */
	@MetaData(size = 1)
	public String getLogTrxReversalCode();

	/**
	 * Sets a new value to the logTrxReversalFileCode property.
	 * 
	 * @param value
	 *        New value for logTrxReversalFileCode property.
	 * @see #getLogTrxReversalFileCode
	 */
	public void setLogTrxReversalFileCode(Integer value);

	/**
	 * Returns the current value of the logTrxReversalFileCode property.
	 * 
	 * @return The value of the logTrxReversalFileCode property.
	 * @see #setLogTrxReversalFileCode
	 */
	@MetaData(size = 7)
	public Integer getLogTrxReversalFileCode();

	/**
	 * Sets a new value to the logTrxErrorArea property.
	 * 
	 * @param value
	 *        New value for logTrxErrorArea property.
	 * @see #getLogTrxErrorArea
	 */
	public void setLogTrxErrorArea(String value);

	/**
	 * Returns the current value of the logTrxErrorArea property.
	 * 
	 * @return The value of the logTrxErrorArea property.
	 * @see #setLogTrxErrorArea
	 */
	@MetaData(size = 40)
	public String getLogTrxErrorArea();

	/**
	 * Sets a new value to the logTrxCopybook property.
	 * 
	 * @param value
	 *        New value for logTrxCopybook property.
	 * @see #getLogTrxCopybook
	 */
	public void setLogTrxCopybook(String value);

	/**
	 * Returns the current value of the logTrxCopybook property.
	 * 
	 * @return The value of the logTrxCopybook property.
	 * @see #setLogTrxCopybook
	 */
	@MetaData(size = 8)
	public String getLogTrxCopybook();

	/**
	 * Sets a new value to the logTrxImage property.
	 * 
	 * @param value
	 *        New value for logTrxImage property.
	 * @see #getLogTrxImage
	 */
	public void setLogTrxImage(byte[] value);

	/**
	 * Returns the current value of the logTrxImage property.
	 * 
	 * @return The value of the logTrxImage property.
	 * @see #setLogTrxImage
	 */
	@MetaData(size = 64000)
	public byte[] getLogTrxImage();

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
