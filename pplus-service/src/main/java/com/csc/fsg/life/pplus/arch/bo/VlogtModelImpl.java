package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0190, T0199 */

/**
 * Data transfer class that represents data in the VLOGT table.
 */
@Alias("VLOGT")
public class VlogtModelImpl 
	extends BaseBusinessObject
	implements VlogtModel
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
	private String logItaxTableId;
	private String logItaxRequestType;
	private String logItaxCompanyCode;
	private String logItaxPlanCode;
	private String logItaxProductCode;
	private Date logItaxEffectiveDate;
	private String logItaxReturnStatus;
	private String logItaxEntryNumber;
	private String logItaxVariation;
	private String logItaxIssueState;
	private String logItaxLob;
	private String logItaxFavCode;
	private String logItaxFundNumber;
	private String logItaxProgramIdent;
	private String logItaxRequestEntry;
	private String logItaxCopybook;
	private byte[] logItaxImage;

	/**
	 * Creates a new VlogtModelImpl object.
	 */
	public VlogtModelImpl()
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
	 * Creates a new VlogtModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public VlogtModelImpl(VlogtModel model)
	{
		logSequenceNo = model.getLogSequenceNo();
		logSubSeqNo = model.getLogSubSeqNo();
		logSequenceUow = model.getLogSequenceUow();
		logSequenceTrx = model.getLogSequenceTrx();
		logSequenceSub = model.getLogSequenceSub();
		logBegTimestamp = model.getLogBegTimestamp();
		logEndTimestamp = model.getLogEndTimestamp();
		logElapsedTime = model.getLogElapsedTime();
		logTaskId = model.getLogTaskId();
		logItaxTableId = model.getLogItaxTableId();
		logItaxRequestType = model.getLogItaxRequestType();
		logItaxCompanyCode = model.getLogItaxCompanyCode();
		logItaxPlanCode = model.getLogItaxPlanCode();
		logItaxProductCode = model.getLogItaxProductCode();
		logItaxEffectiveDate = model.getLogItaxEffectiveDate();
		logItaxReturnStatus = model.getLogItaxReturnStatus();
		logItaxEntryNumber = model.getLogItaxEntryNumber();
		logItaxVariation = model.getLogItaxVariation();
		logItaxIssueState = model.getLogItaxIssueState();
		logItaxLob = model.getLogItaxLob();
		logItaxFavCode = model.getLogItaxFavCode();
		logItaxFundNumber = model.getLogItaxFundNumber();
		logItaxProgramIdent = model.getLogItaxProgramIdent();
		logItaxRequestEntry = model.getLogItaxRequestEntry();
		logItaxCopybook = model.getLogItaxCopybook();
		logItaxImage = model.getLogItaxImage();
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
	 * Return a Long value of the sequence number with no decimal.
	 */
	public Long getLogSequenceNoDisplay()
	{
		if (logSequenceNo == null)
			return Long.valueOf(0);
		
		return Long.valueOf(logSequenceNo.longValue());
	}

	/**
	 * Sets a new value to the logSubSeqNo property.
	 * 
	 * @param value
	 *        New value for logSubSeqNo property.
	 * @see #getLogSubSeqNo
	 */
	public void setLogSubSeqNo(Integer value)
	{
		this.logSubSeqNo = value;
	}

	/**
	 * Returns the current value of the logSubSeqNo property.
	 * 
	 * @return The value of the logSubSeqNo property.
	 * @see #setLogSubSeqNo
	 */
	public Integer getLogSubSeqNo()
	{
		return this.logSubSeqNo;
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
	 * Sets a new value to the logItaxTableId property.
	 * 
	 * @param value
	 *        New value for logItaxTableId property.
	 * @see #getLogItaxTableId
	 */
	public void setLogItaxTableId(String value)
	{
		this.logItaxTableId = value;
	}

	/**
	 * Returns the current value of the logItaxTableId property.
	 * 
	 * @return The value of the logItaxTableId property.
	 * @see #setLogItaxTableId
	 */
	public String getLogItaxTableId()
	{
		return this.logItaxTableId;
	}	
	
	/**
	 * Sets a new value to the logItaxRequestType property.
	 * 
	 * @param value
	 *        New value for logItaxRequestType property.
	 * @see #getLogItaxRequestType
	 */
	public void setLogItaxRequestType(String value)
	{
		this.logItaxRequestType = value;
	}

	/**
	 * Returns the current value of the logItaxRequestType property.
	 * 
	 * @return The value of the logItaxRequestType property.
	 * @see #setLogItaxRequestType
	 */
	public String getLogItaxRequestType()
	{
		return this.logItaxRequestType;
	}	
	
	/**
	 * Sets a new value to the logItaxCompanyCode property.
	 * 
	 * @param value
	 *        New value for logItaxCompanyCode property.
	 * @see #getLogItaxCompanyCode
	 */
	public void setLogItaxCompanyCode(String value)
	{
		this.logItaxCompanyCode = value;
	}

	/**
	 * Returns the current value of the logItaxCompanyCode property.
	 * 
	 * @return The value of the logItaxCompanyCode property.
	 * @see #setLogItaxCompanyCode
	 */
	public String getLogItaxCompanyCode()
	{
		return this.logItaxCompanyCode;
	}	
	
	/**
	 * Sets a new value to the logItaxPlanCode property.
	 * 
	 * @param value
	 *        New value for logItaxPlanCode property.
	 * @see #getLogItaxPlanCode
	 */
	public void setLogItaxPlanCode(String value)
	{
		this.logItaxPlanCode = value;
	}

	/**
	 * Returns the current value of the logItaxPlanCode property.
	 * 
	 * @return The value of the logItaxPlanCode property.
	 * @see #setLogItaxPlanCode
	 */
	public String getLogItaxPlanCode()
	{
		return this.logItaxPlanCode;
	}	
	
	/**
	 * Sets a new value to the logItaxProductCode property.
	 * 
	 * @param value
	 *        New value for logItaxProductCode property.
	 * @see #getLogItaxProductCode
	 */
	public void setLogItaxProductCode(String value)
	{
		this.logItaxProductCode = value;
	}

	/**
	 * Returns the current value of the logItaxProductCode property.
	 * 
	 * @return The value of the logItaxProductCode property.
	 * @see #setLogItaxProductCode
	 */
	public String getLogItaxProductCode()
	{
		return this.logItaxProductCode;
	}	
	
	/**
	 * Sets a new value to the logItaxEffectiveDate property.
	 * 
	 * @param value
	 *        New value for logItaxEffectiveDate property.
	 * @see #getLogItaxEffectiveDate
	 */
	public void setLogItaxEffectiveDate(Date value)
	{
		this.logItaxEffectiveDate = value;
	}

	/**
	 * Returns the current value of the logItaxEffectiveDate property.
	 * 
	 * @return The value of the logItaxEffectiveDate property.
	 * @see #setLogItaxEffectiveDate
	 */
	public Date getLogItaxEffectiveDate()
	{
		return this.logItaxEffectiveDate;
	}	
	
	/**
	 * Sets a new value to the logItaxReturnStatus property.
	 * 
	 * @param value
	 *        New value for logItaxReturnStatus property.
	 * @see #getLogItaxReturnStatus
	 */
	public void setLogItaxReturnStatus(String value)
	{
		this.logItaxReturnStatus = value;
	}

	/**
	 * Returns the current value of the logItaxReturnStatus property.
	 * 
	 * @return The value of the logItaxReturnStatus property.
	 * @see #setLogItaxReturnStatus
	 */
	public String getLogItaxReturnStatus()
	{
		return this.logItaxReturnStatus;
	}	
	
	/**
	 * Sets a new value to the logItaxEntryNumber property.
	 * 
	 * @param value
	 *        New value for logItaxEntryNumber property.
	 * @see #getLogItaxEntryNumber
	 */
	public void setLogItaxEntryNumber(String value)
	{
		this.logItaxEntryNumber = value;
	}

	/**
	 * Returns the current value of the logItaxEntryNumber property.
	 * 
	 * @return The value of the logItaxEntryNumber property.
	 * @see #setLogItaxEntryNumber
	 */
	public String getLogItaxEntryNumber()
	{
		return this.logItaxEntryNumber;
	}	
	
	/**
	 * Sets a new value to the logItaxVariation property.
	 * 
	 * @param value
	 *        New value for logItaxVariation property.
	 * @see #getLogItaxVariation
	 */
	public void setLogItaxVariation(String value)
	{
		this.logItaxVariation = value;
	}

	/**
	 * Returns the current value of the logItaxVariation property.
	 * 
	 * @return The value of the logItaxVariation property.
	 * @see #setLogItaxVariation
	 */
	public String getLogItaxVariation()
	{
		return this.logItaxVariation;
	}	
	
	/**
	 * Sets a new value to the logItaxIssueState property.
	 * 
	 * @param value
	 *        New value for logItaxIssueState property.
	 * @see #getLogItaxIssueState
	 */
	public void setLogItaxIssueState(String value)
	{
		this.logItaxIssueState = value;
	}

	/**
	 * Returns the current value of the logItaxIssueState property.
	 * 
	 * @return The value of the logItaxIssueState property.
	 * @see #setLogItaxIssueState
	 */
	public String getLogItaxIssueState()
	{
		return this.logItaxIssueState;
	}	
	
	/**
	 * Sets a new value to the logItaxLob property.
	 * 
	 * @param value
	 *        New value for logItaxLob property.
	 * @see #getLogItaxLob
	 */
	public void setLogItaxLob(String value)
	{
		this.logItaxLob = value;
	}

	/**
	 * Returns the current value of the logItaxLob property.
	 * 
	 * @return The value of the logItaxLob property.
	 * @see #setLogItaxLob
	 */
	public String getLogItaxLob()
	{
		return this.logItaxLob;
	}	
	
	/**
	 * Sets a new value to the logItaxFavCode property.
	 * 
	 * @param value
	 *        New value for logItaxFavCode property.
	 * @see #getLogItaxFavCode
	 */
	public void setLogItaxFavCode(String value)
	{
		this.logItaxFavCode = value;
	}

	/**
	 * Returns the current value of the logItaxFavCode property.
	 * 
	 * @return The value of the logItaxFavCode property.
	 * @see #setLogItaxFavCode
	 */
	public String getLogItaxFavCode()
	{
		return this.logItaxFavCode;
	}	
	
	/**
	 * Sets a new value to the logItaxFundNumber property.
	 * 
	 * @param value
	 *        New value for logItaxFundNumber property.
	 * @see #getLogItaxFundNumber
	 */
	public void setLogItaxFundNumber(String value)
	{
		this.logItaxFundNumber = value;
	}

	/**
	 * Returns the current value of the logItaxFundNumber property.
	 * 
	 * @return The value of the logItaxFundNumber property.
	 * @see #setLogItaxFundNumber
	 */
	public String getLogItaxFundNumber()
	{
		return this.logItaxFundNumber;
	}	
	
	/**
	 * Sets a new value to the logItaxProgramIdent property.
	 * 
	 * @param value
	 *        New value for logItaxProgramIdent property.
	 * @see #getLogItaxProgramIdent
	 */
	public void setLogItaxProgramIdent(String value)
	{
		this.logItaxProgramIdent = value;
	}

	/**
	 * Returns the current value of the logItaxProgramIdent property.
	 * 
	 * @return The value of the logItaxProgramIdent property.
	 * @see #setLogItaxProgramIdent
	 */
	public String getLogItaxProgramIdent()
	{
		return this.logItaxProgramIdent;
	}	
	
	/**
	 * Sets a new value to the logItaxRequestEntry property.
	 * 
	 * @param value
	 *        New value for logItaxRequestEntry property.
	 * @see #getLogItaxRequestEntry
	 */
	public void setLogItaxRequestEntry(String value)
	{
		this.logItaxRequestEntry = value;
	}

	/**
	 * Returns the current value of the logItaxRequestEntry property.
	 * 
	 * @return The value of the logItaxRequestEntry property.
	 * @see #setLogItaxRequestEntry
	 */
	public String getLogItaxRequestEntry()
	{
		return this.logItaxRequestEntry;
	}	
	
	/**
	 * Sets a new value to the logItaxCopybook property.
	 * 
	 * @param value
	 *        New value for logItaxCopybook property.
	 * @see #getLogItaxCopybook
	 */
	public void setLogItaxCopybook(String value)
	{
		this.logItaxCopybook = value;
	}

	/**
	 * Returns the current value of the logItaxCopybook property.
	 * 
	 * @return The value of the logItaxCopybook property.
	 * @see #setLogItaxCopybook
	 */
	public String getLogItaxCopybook()
	{
		return this.logItaxCopybook;
	}	
	
	/**
	 * Sets a new value to the logItaxImage property.
	 * 
	 * @param value
	 *        New value for logItaxImage property.
	 * @see #getLogItaxImage
	 */
	public void setLogItaxImage(byte[] value)
	{
		this.logItaxImage = value;
	}

	/**
	 * Returns the current value of the logItaxImage property.
	 * 
	 * @return The value of the logItaxImage property.
	 * @see #setLogItaxImage
	 */
	public byte[] getLogItaxImage()
	{
		return this.logItaxImage;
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
		buf.append("\nlogSubSeqNo: ");
        buf.append(logSubSeqNo);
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
		buf.append("\nlogItaxTableId: ");
        buf.append(logItaxTableId);
		buf.append("\nlogItaxRequestType: ");
        buf.append(logItaxRequestType);
		buf.append("\nlogItaxCompanyCode: ");
        buf.append(logItaxCompanyCode);
		buf.append("\nlogItaxPlanCode: ");
        buf.append(logItaxPlanCode);
		buf.append("\nlogItaxProductCode: ");
        buf.append(logItaxProductCode);
		buf.append("\nlogItaxEffectiveDate: ");
        buf.append(logItaxEffectiveDate);
		buf.append("\nlogItaxReturnStatus: ");
        buf.append(logItaxReturnStatus);
		buf.append("\nlogItaxEntryNumber: ");
        buf.append(logItaxEntryNumber);
		buf.append("\nlogItaxVariation: ");
        buf.append(logItaxVariation);
		buf.append("\nlogItaxIssueState: ");
        buf.append(logItaxIssueState);
		buf.append("\nlogItaxLob: ");
        buf.append(logItaxLob);
		buf.append("\nlogItaxFavCode: ");
        buf.append(logItaxFavCode);
		buf.append("\nlogItaxFundNumber: ");
        buf.append(logItaxFundNumber);
		buf.append("\nlogItaxProgramIdent: ");
        buf.append(logItaxProgramIdent);
		buf.append("\nlogItaxRequestEntry: ");
        buf.append(logItaxRequestEntry);
		buf.append("\nlogItaxCopybook: ");
        buf.append(logItaxCopybook);
        return buf.toString();
    }
}

