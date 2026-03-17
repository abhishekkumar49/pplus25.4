package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: T0190 */

/**
 * Data transfer interface that represents data in the VLOG table.
 */
public interface VlogModel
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
	 * Sets a new value to the log1stProgram property.
	 * 
	 * @param value
	 *        New value for log1stProgram property.
	 * @see #getLog1stProgram
	 */
	public void setLog1stProgram(String value);

	/**
	 * Returns the current value of the log1stProgram property.
	 * 
	 * @return The value of the log1stProgram property.
	 * @see #setLog1stProgram
	 */
	@MetaData(size = 8)
	public String getLog1stProgram();

	/**
	 * Sets a new value to the log2ndProgram property.
	 * 
	 * @param value
	 *        New value for log2ndProgram property.
	 * @see #getLog2ndProgram
	 */
	public void setLog2ndProgram(String value);

	/**
	 * Returns the current value of the log2ndProgram property.
	 * 
	 * @return The value of the log2ndProgram property.
	 * @see #setLog2ndProgram
	 */
	@MetaData(size = 8)
	public String getLog2ndProgram();

	/**
	 * Sets a new value to the log3rdProgram property.
	 * 
	 * @param value
	 *        New value for log3rdProgram property.
	 * @see #getLog3rdProgram
	 */
	public void setLog3rdProgram(String value);

	/**
	 * Returns the current value of the log3rdProgram property.
	 * 
	 * @return The value of the log3rdProgram property.
	 * @see #setLog3rdProgram
	 */
	@MetaData(size = 8)
	public String getLog3rdProgram();

	/**
	 * Sets a new value to the log4thProgram property.
	 * 
	 * @param value
	 *        New value for log4thProgram property.
	 * @see #getLog4thProgram
	 */
	public void setLog4thProgram(String value);

	/**
	 * Returns the current value of the log4thProgram property.
	 * 
	 * @return The value of the log4thProgram property.
	 * @see #setLog4thProgram
	 */
	@MetaData(size = 8)
	public String getLog4thProgram();

	/**
	 * Sets a new value to the log5thProgram property.
	 * 
	 * @param value
	 *        New value for log5thProgram property.
	 * @see #getLog5thProgram
	 */
	public void setLog5thProgram(String value);

	/**
	 * Returns the current value of the log5thProgram property.
	 * 
	 * @return The value of the log5thProgram property.
	 * @see #setLog5thProgram
	 */
	@MetaData(size = 8)
	public String getLog5thProgram();

	/**
	 * Sets a new value to the logOverrideCode property.
	 * 
	 * @param value
	 *        New value for logOverrideCode property.
	 * @see #getLogOverrideCode
	 */
	public void setLogOverrideCode(String value);

	/**
	 * Returns the current value of the logOverrideCode property.
	 * 
	 * @return The value of the logOverrideCode property.
	 * @see #setLogOverrideCode
	 */
	@MetaData(size = 1)
	public String getLogOverrideCode();

	/**
	 * Sets a new value to the logTableAction property.
	 * 
	 * @param value
	 *        New value for logTableAction property.
	 * @see #getLogTableAction
	 */
	public void setLogTableAction(String value);

	/**
	 * Returns the current value of the logTableAction property.
	 * 
	 * @return The value of the logTableAction property.
	 * @see #setLogTableAction
	 */
	@MetaData(size = 1)
	public String getLogTableAction();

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

	/**
	 * Sets a new value to the logResponseCode property.
	 * 
	 * @param value
	 *        New value for logResponseCode property.
	 * @see #getLogResponseCode
	 */
	public void setLogResponseCode(String value);

	/**
	 * Returns the current value of the logResponseCode property.
	 * 
	 * @return The value of the logResponseCode property.
	 * @see #setLogResponseCode
	 */
	@MetaData(size = 8)
	public String getLogResponseCode();

	/**
	 * Sets a new value to the logMsgCopybook property.
	 * 
	 * @param value
	 *        New value for logMsgCopybook property.
	 * @see #getLogMsgCopybook
	 */
	public void setLogMsgCopybook(String value);

	/**
	 * Returns the current value of the logMsgCopybook property.
	 * 
	 * @return The value of the logMsgCopybook property.
	 * @see #setLogMsgCopybook
	 */
	@MetaData(size = 8)
	public String getLogMsgCopybook();

	/**
	 * Sets a new value to the logJobName property.
	 * 
	 * @param value
	 *        New value for logJobName property.
	 * @see #getLogJobName
	 */
	public void setLogJobName(String value);

	/**
	 * Returns the current value of the logJobName property.
	 * 
	 * @return The value of the logJobName property.
	 * @see #setLogJobName
	 */
	@MetaData(size = 8)
	public String getLogJobName();

	/**
	 * Sets a new value to the logStepName property.
	 * 
	 * @param value
	 *        New value for logStepName property.
	 * @see #getLogStepName
	 */
	public void setLogStepName(String value);

	/**
	 * Returns the current value of the logStepName property.
	 * 
	 * @return The value of the logStepName property.
	 * @see #setLogStepName
	 */
	@MetaData(size = 8)
	public String getLogStepName();

	/**
	 * Sets a new value to the logPgmName property.
	 * 
	 * @param value
	 *        New value for logPgmName property.
	 * @see #getLogPgmName
	 */
	public void setLogPgmName(String value);

	/**
	 * Returns the current value of the logPgmName property.
	 * 
	 * @return The value of the logPgmName property.
	 * @see #setLogPgmName
	 */
	@MetaData(size = 8)
	public String getLogPgmName();

	/**
	 * Sets a new value to the logBegCpuSec property.
	 * 
	 * @param value
	 *        New value for logBegCpuSec property.
	 * @see #getLogBegCpuSec
	 */
	public void setLogBegCpuSec(Double value);

	/**
	 * Returns the current value of the logBegCpuSec property.
	 * 
	 * @return The value of the logBegCpuSec property.
	 * @see #setLogBegCpuSec
	 */
	@MetaData(size = 17, scale = 6)
	public Double getLogBegCpuSec();

	/**
	 * Sets a new value to the logEndCpuSec property.
	 * 
	 * @param value
	 *        New value for logEndCpuSec property.
	 * @see #getLogEndCpuSec
	 */
	public void setLogEndCpuSec(Double value);

	/**
	 * Returns the current value of the logEndCpuSec property.
	 * 
	 * @return The value of the logEndCpuSec property.
	 * @see #setLogEndCpuSec
	 */
	@MetaData(size = 17, scale = 6)
	public Double getLogEndCpuSec();

	/**
	 * Sets a new value to the logTotCpuSec property.
	 * 
	 * @param value
	 *        New value for logTotCpuSec property.
	 * @see #getLogTotCpuSec
	 */
	public void setLogTotCpuSec(Double value);

	/**
	 * Returns the current value of the logTotCpuSec property.
	 * 
	 * @return The value of the logTotCpuSec property.
	 * @see #setLogTotCpuSec
	 */
	@MetaData(size = 17, scale = 6)
	public Double getLogTotCpuSec();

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
	 * Sets a new value to the logTrxType property.
	 * 
	 * @param value
	 *        New value for logTrxType property.
	 * @see #getLogTrxType
	 */
	public void setLogTrxType(String value);

	/**
	 * Returns the current value of the logTrxType property.
	 * 
	 * @return The value of the logTrxType property.
	 * @see #setLogTrxType
	 */
	@MetaData(size = 5)
	public String getLogTrxType();

	/**
	 * Sets a new value to the logProductCode property.
	 * 
	 * @param value
	 *        New value for logProductCode property.
	 * @see #getLogProductCode
	 */
	public void setLogProductCode(String value);

	/**
	 * Returns the current value of the logProductCode property.
	 * 
	 * @return The value of the logProductCode property.
	 * @see #setLogProductCode
	 */
	@MetaData(size = 2)
	public String getLogProductCode();

	/**
	 * Sets a new value to the logEventId property.
	 * 
	 * @param value
	 * 			New value for logEventId property.
	 * @see #getLogEventId
	 */
	public void setLogEventId(String value);
	
	/**
	 * Returns the current value of the logEventId property.
	 * 
	 * @return The value of the logEventId property.
	 * @see #setLogEventId
	 */
	@MetaData(size = 5)
	public String getLogEventId();
	
	/**
	 * Sets a new value to the logEventCode property.
	 * 
	 * @param value
	 * 			New value for logEventCode property.
	 * @see #getLogEventCode
	 */
	public void setLogEventCode(String value);
	
	/**
	 * Returns the current value of the logEventCode property.
	 * 
	 * @return The value of the logEventCode property.
	 * @see #setLogEventCode
	 */
	@MetaData(size = 6)
	public String getLogEventCode();
	
	/**
	 * Sets a new value to the logMessageKey property.
	 * 
	 * @param value
	 *        New value for logMessageKey property.
	 * @see #getLogMessageKey
	 */
	public void setLogMessageKey(String value);

	/**
	 * Returns the current value of the logMessageKey property.
	 * 
	 * @return The value of the logMessageKey property.
	 * @see #setLogMessageKey
	 */
	@MetaData(size = 20)
	public String getLogMessageKey();

	/**
	 * Sets a new value to the logMsgImage property.
	 * 
	 * @param value
	 *        New value for logMsgImage property.
	 * @see #getLogMsgImage
	 */
	public void setLogMsgImage(String value);

	/**
	 * Returns the current value of the logMsgImage property.
	 * 
	 * @return The value of the logMsgImage property.
	 * @see #setLogMsgImage
	 */
	@MetaData(size = 1000)
	public String getLogMsgImage();

	public String getLogMsgImageDisplay();

	public String getCallChain();
}

