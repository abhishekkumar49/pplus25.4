package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;

import org.apache.ibatis.type.Alias;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0190, T0199 */

/**
 * Data transfer class that represents data in the VLOG table.
 */
@Alias("VLOG")
public class VlogModelImpl 
	extends BaseBusinessObject
	implements VlogModel
{
	private Double logSequenceNo;
	private Double logSequenceUow;
	private Double logSequenceTrx;
	private Double logSequenceSub;
	private Timestamp logBegTimestamp;
	private Timestamp logEndTimestamp;
	private Double logElapsedTime;
	private String logTaskId;
	private String log1stProgram;
	private String log2ndProgram;
	private String log3rdProgram;
	private String log4thProgram;
	private String log5thProgram;
	private String logOverrideCode;
	private String logTableAction;
	private String logLabel;
	private String logResponseCode;
	private String logMsgCopybook;
	private String logJobName;
	private String logStepName;
	private String logPgmName;
	private Double logBegCpuSec;
	private Double logEndCpuSec;
	private Double logTotCpuSec;
	private String logTrxCode;
	private String logTrxType;
	private String logProductCode;
	private String logEventId;
	private String logEventCode;
	private String logMessageKey;
	private String logMsgImage;

	/**
	 * Creates a new VlogModelImpl object.
	 */
	public VlogModelImpl()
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
	 * Creates a new VlogModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public VlogModelImpl(VlogModel model)
	{
		logSequenceNo = model.getLogSequenceNo();
		logSequenceUow = model.getLogSequenceUow();
		logSequenceTrx = model.getLogSequenceTrx();
		logSequenceSub = model.getLogSequenceSub();
		logBegTimestamp = model.getLogBegTimestamp();
		logEndTimestamp = model.getLogEndTimestamp();
		logElapsedTime = model.getLogElapsedTime();
		logTaskId = model.getLogTaskId();
		log1stProgram = model.getLog1stProgram();
		log2ndProgram = model.getLog2ndProgram();
		log3rdProgram = model.getLog3rdProgram();
		log4thProgram = model.getLog4thProgram();
		log5thProgram = model.getLog5thProgram();
		logOverrideCode = model.getLogOverrideCode();
		logTableAction = model.getLogTableAction();
		logLabel = model.getLogLabel();
		logResponseCode = model.getLogResponseCode();
		logMsgCopybook = model.getLogMsgCopybook();
		logJobName = model.getLogJobName();
		logStepName = model.getLogStepName();
		logPgmName = model.getLogPgmName();
		logBegCpuSec = model.getLogBegCpuSec();
		logEndCpuSec = model.getLogEndCpuSec();
		logTotCpuSec = model.getLogTotCpuSec();
		logTrxCode = model.getLogTrxCode();
		logTrxType = model.getLogTrxType();
		logProductCode = model.getLogProductCode();
		logEventId = model.getLogEventId();
		logEventCode = model.getLogEventCode();
		logMessageKey = model.getLogMessageKey();
		logMsgImage = model.getLogMsgImage();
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
	 * Sets a new value to the log1stProgram property.
	 * 
	 * @param value
	 *        New value for log1stProgram property.
	 * @see #getLog1stProgram
	 */
	public void setLog1stProgram(String value)
	{
		this.log1stProgram = value;
	}

	/**
	 * Returns the current value of the log1stProgram property.
	 * 
	 * @return The value of the log1stProgram property.
	 * @see #setLog1stProgram
	 */
	public String getLog1stProgram()
	{
		return this.log1stProgram;
	}	
	
	/**
	 * Sets a new value to the log2ndProgram property.
	 * 
	 * @param value
	 *        New value for log2ndProgram property.
	 * @see #getLog2ndProgram
	 */
	public void setLog2ndProgram(String value)
	{
		this.log2ndProgram = value;
	}

	/**
	 * Returns the current value of the log2ndProgram property.
	 * 
	 * @return The value of the log2ndProgram property.
	 * @see #setLog2ndProgram
	 */
	public String getLog2ndProgram()
	{
		return this.log2ndProgram;
	}	
	
	/**
	 * Sets a new value to the log3rdProgram property.
	 * 
	 * @param value
	 *        New value for log3rdProgram property.
	 * @see #getLog3rdProgram
	 */
	public void setLog3rdProgram(String value)
	{
		this.log3rdProgram = value;
	}

	/**
	 * Returns the current value of the log3rdProgram property.
	 * 
	 * @return The value of the log3rdProgram property.
	 * @see #setLog3rdProgram
	 */
	public String getLog3rdProgram()
	{
		return this.log3rdProgram;
	}	
	
	/**
	 * Sets a new value to the log4thProgram property.
	 * 
	 * @param value
	 *        New value for log4thProgram property.
	 * @see #getLog4thProgram
	 */
	public void setLog4thProgram(String value)
	{
		this.log4thProgram = value;
	}

	/**
	 * Returns the current value of the log4thProgram property.
	 * 
	 * @return The value of the log4thProgram property.
	 * @see #setLog4thProgram
	 */
	public String getLog4thProgram()
	{
		return this.log4thProgram;
	}	
	
	/**
	 * Sets a new value to the log5thProgram property.
	 * 
	 * @param value
	 *        New value for log5thProgram property.
	 * @see #getLog5thProgram
	 */
	public void setLog5thProgram(String value)
	{
		this.log5thProgram = value;
	}

	/**
	 * Returns the current value of the log5thProgram property.
	 * 
	 * @return The value of the log5thProgram property.
	 * @see #setLog5thProgram
	 */
	public String getLog5thProgram()
	{
		return this.log5thProgram;
	}	
	
	/**
	 * Sets a new value to the logOverrideCode property.
	 * 
	 * @param value
	 *        New value for logOverrideCode property.
	 * @see #getLogOverrideCode
	 */
	public void setLogOverrideCode(String value)
	{
		this.logOverrideCode = value;
	}

	/**
	 * Returns the current value of the logOverrideCode property.
	 * 
	 * @return The value of the logOverrideCode property.
	 * @see #setLogOverrideCode
	 */
	public String getLogOverrideCode()
	{
		return this.logOverrideCode;
	}	
	
	/**
	 * Sets a new value to the logTableAction property.
	 * 
	 * @param value
	 *        New value for logTableAction property.
	 * @see #getLogTableAction
	 */
	public void setLogTableAction(String value)
	{
		this.logTableAction = value;
	}

	/**
	 * Returns the current value of the logTableAction property.
	 * 
	 * @return The value of the logTableAction property.
	 * @see #setLogTableAction
	 */
	public String getLogTableAction()
	{
		return this.logTableAction;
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
	 * Sets a new value to the logResponseCode property.
	 * 
	 * @param value
	 *        New value for logResponseCode property.
	 * @see #getLogResponseCode
	 */
	public void setLogResponseCode(String value)
	{
		this.logResponseCode = value;
	}

	/**
	 * Returns the current value of the logResponseCode property.
	 * 
	 * @return The value of the logResponseCode property.
	 * @see #setLogResponseCode
	 */
	public String getLogResponseCode()
	{
		return this.logResponseCode;
	}	
	
	/**
	 * Sets a new value to the logMsgCopybook property.
	 * 
	 * @param value
	 *        New value for logMsgCopybook property.
	 * @see #getLogMsgCopybook
	 */
	public void setLogMsgCopybook(String value)
	{
		this.logMsgCopybook = value;
	}

	/**
	 * Returns the current value of the logMsgCopybook property.
	 * 
	 * @return The value of the logMsgCopybook property.
	 * @see #setLogMsgCopybook
	 */
	public String getLogMsgCopybook()
	{
		return this.logMsgCopybook;
	}	
	
	/**
	 * Sets a new value to the logJobName property.
	 * 
	 * @param value
	 *        New value for logJobName property.
	 * @see #getLogJobName
	 */
	public void setLogJobName(String value)
	{
		this.logJobName = value;
	}

	/**
	 * Returns the current value of the logJobName property.
	 * 
	 * @return The value of the logJobName property.
	 * @see #setLogJobName
	 */
	public String getLogJobName()
	{
		return this.logJobName;
	}	
	
	/**
	 * Sets a new value to the logStepName property.
	 * 
	 * @param value
	 *        New value for logStepName property.
	 * @see #getLogStepName
	 */
	public void setLogStepName(String value)
	{
		this.logStepName = value;
	}

	/**
	 * Returns the current value of the logStepName property.
	 * 
	 * @return The value of the logStepName property.
	 * @see #setLogStepName
	 */
	public String getLogStepName()
	{
		return this.logStepName;
	}	
	
	/**
	 * Sets a new value to the logPgmName property.
	 * 
	 * @param value
	 *        New value for logPgmName property.
	 * @see #getLogPgmName
	 */
	public void setLogPgmName(String value)
	{
		this.logPgmName = value;
	}

	/**
	 * Returns the current value of the logPgmName property.
	 * 
	 * @return The value of the logPgmName property.
	 * @see #setLogPgmName
	 */
	public String getLogPgmName()
	{
		return this.logPgmName;
	}	
	
	/**
	 * Sets a new value to the logBegCpuSec property.
	 * 
	 * @param value
	 *        New value for logBegCpuSec property.
	 * @see #getLogBegCpuSec
	 */
	public void setLogBegCpuSec(Double value)
	{
		this.logBegCpuSec = value;
	}

	/**
	 * Returns the current value of the logBegCpuSec property.
	 * 
	 * @return The value of the logBegCpuSec property.
	 * @see #setLogBegCpuSec
	 */
	public Double getLogBegCpuSec()
	{
		return this.logBegCpuSec;
	}	
	
	/**
	 * Sets a new value to the logEndCpuSec property.
	 * 
	 * @param value
	 *        New value for logEndCpuSec property.
	 * @see #getLogEndCpuSec
	 */
	public void setLogEndCpuSec(Double value)
	{
		this.logEndCpuSec = value;
	}

	/**
	 * Returns the current value of the logEndCpuSec property.
	 * 
	 * @return The value of the logEndCpuSec property.
	 * @see #setLogEndCpuSec
	 */
	public Double getLogEndCpuSec()
	{
		return this.logEndCpuSec;
	}	
	
	/**
	 * Sets a new value to the logTotCpuSec property.
	 * 
	 * @param value
	 *        New value for logTotCpuSec property.
	 * @see #getLogTotCpuSec
	 */
	public void setLogTotCpuSec(Double value)
	{
		this.logTotCpuSec = value;
	}

	/**
	 * Returns the current value of the logTotCpuSec property.
	 * 
	 * @return The value of the logTotCpuSec property.
	 * @see #setLogTotCpuSec
	 */
	public Double getLogTotCpuSec()
	{
		return this.logTotCpuSec;
	}	
	
	/**
	 * Sets a new value to the logTrxCode property.
	 * 
	 * @param value
	 *        New value for logTrxCode property.
	 * @see #getLogTrxCode
	 */
	public void setLogTrxCode(String value)
	{
		this.logTrxCode = value;
	}

	/**
	 * Returns the current value of the logTrxCode property.
	 * 
	 * @return The value of the logTrxCode property.
	 * @see #setLogTrxCode
	 */
	public String getLogTrxCode()
	{
		return this.logTrxCode;
	}	
	
	/**
	 * Sets a new value to the logTrxType property.
	 * 
	 * @param value
	 *        New value for logTrxType property.
	 * @see #getLogTrxType
	 */
	public void setLogTrxType(String value)
	{
		this.logTrxType = value;
	}

	/**
	 * Returns the current value of the logTrxType property.
	 * 
	 * @return The value of the logTrxType property.
	 * @see #setLogTrxType
	 */
	public String getLogTrxType()
	{
		return this.logTrxType;
	}	
	
	/**
	 * Sets a new value to the logProductCode property.
	 * 
	 * @param value
	 *        New value for logProductCode property.
	 * @see #getLogProductCode
	 */
	public void setLogProductCode(String value)
	{
		this.logProductCode = value;
	}

	/**
	 * Returns the current value of the logProductCode property.
	 * 
	 * @return The value of the logProductCode property.
	 * @see #setLogProductCode
	 */
	public String getLogProductCode()
	{
		return this.logProductCode;
	}	
	
	/**
	 * Sets a new value to the logEventId property.
	 * 
	 * @param value
	 * 			New value for logEventId property.
	 * @see #getLogEventId
	 */
	public void setLogEventId(String logEventId) {
		this.logEventId = logEventId;
	}
	
	/**
	 * Returns the current value of the logEventId property.
	 * 
	 * @return The value of the logEventId property.
	 * @see #setLogEventId
	 */
	public String getLogEventId() {
		return logEventId;
	}

	/**
	 * Sets a new value to the logEventCode property.
	 * 
	 * @param value
	 * 			New value for logEventCode property.
	 * @see #getLogEventCode
	 */
	public void setLogEventCode(String logEventCode) {
		this.logEventCode = logEventCode;
	}
	
	/**
	 * Returns the current value of the logEventCode property.
	 * 
	 * @return The value of the logEventCode property.
	 * @see #setLogEventCode
	 */
	public String getLogEventCode() {
		return logEventCode;
	}

	/**
	 * Sets a new value to the logMessageKey property.
	 * 
	 * @param value
	 *        New value for logMessageKey property.
	 * @see #getLogMessageKey
	 */
	public void setLogMessageKey(String value)
	{
		this.logMessageKey = value;
	}

	/**
	 * Returns the current value of the logMessageKey property.
	 * 
	 * @return The value of the logMessageKey property.
	 * @see #setLogMessageKey
	 */
	public String getLogMessageKey()
	{
		return this.logMessageKey;
	}	
	
	/**
	 * Sets a new value to the logMsgImage property.
	 * 
	 * @param value
	 *        New value for logMsgImage property.
	 * @see #getLogMsgImage
	 */
	public void setLogMsgImage(String value)
	{
		this.logMsgImage = value;
	}

	/**
	 * Returns the current value of the logMsgImage property.
	 * 
	 * @return The value of the logMsgImage property.
	 * @see #setLogMsgImage
	 */
	public String getLogMsgImage()
	{
		return this.logMsgImage;
	}	

	public String getLogMsgImageDisplay()
	{
		if (logMsgImage == null)
			return "";

		if (logMsgImage.length() > 100)
			return logMsgImage.substring(0, 100) + "...";

		return logMsgImage;
	}

	public String getCallChain()
	{
		StringBuffer callChain = new StringBuffer();

		addProgram(log5thProgram, callChain);
		addProgram(log4thProgram, callChain);
		addProgram(log3rdProgram, callChain);
		addProgram(log2ndProgram, callChain);
		addProgram(log1stProgram, callChain);

		return callChain.toString();
	}

	private void addProgram(String prog, StringBuffer callChain)
	{
		if (!StringUtils.hasText(prog))
			return;

		if (callChain.length() > 0)
			callChain.append("=>");
		callChain.append(prog);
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
		buf.append("\nlog1stProgram: ");
        buf.append(log1stProgram);
		buf.append("\nlog2ndProgram: ");
        buf.append(log2ndProgram);
		buf.append("\nlog3rdProgram: ");
        buf.append(log3rdProgram);
		buf.append("\nlog4thProgram: ");
        buf.append(log4thProgram);
		buf.append("\nlog5thProgram: ");
        buf.append(log5thProgram);
		buf.append("\nlogOverrideCode: ");
        buf.append(logOverrideCode);
		buf.append("\nlogTableAction: ");
        buf.append(logTableAction);
		buf.append("\nlogLabel: ");
        buf.append(logLabel);
		buf.append("\nlogResponseCode: ");
        buf.append(logResponseCode);
		buf.append("\nlogMsgCopybook: ");
        buf.append(logMsgCopybook);
		buf.append("\nlogJobName: ");
        buf.append(logJobName);
		buf.append("\nlogStepName: ");
        buf.append(logStepName);
		buf.append("\nlogPgmName: ");
        buf.append(logPgmName);
		buf.append("\nlogBegCpuSec: ");
        buf.append(logBegCpuSec);
		buf.append("\nlogEndCpuSec: ");
        buf.append(logEndCpuSec);
		buf.append("\nlogTotCpuSec: ");
        buf.append(logTotCpuSec);
		buf.append("\nlogTrxCode: ");
        buf.append(logTrxCode);
		buf.append("\nlogTrxType: ");
        buf.append(logTrxType);
		buf.append("\nlogProductCode: ");
        buf.append(logProductCode);
        buf.append("\nlogEventId: ");
        buf.append(logEventId);
        buf.append("\nlogEventCode: ");
        buf.append(logEventCode);
		buf.append("\nlogMessageKey: ");
        buf.append(logMessageKey);
		buf.append("\nlogMsgImage: ");
        buf.append(logMsgImage);
        return buf.toString();
    }
}
