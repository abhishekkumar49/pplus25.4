package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0190, T0199 */

/**
 * Data transfer class that represents data in the VLOGE table.
 */
@Alias("VLOGE")
public class VlogeModelImpl 
	extends BaseBusinessObject
	implements VlogeModel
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
	private String logExtrCompanyCode;
	private String logExtrProductCode;
	private String logExtrPolicyNumber;
	private String logExtrAgentId;
	private String logExtrAgentProfile;
	private String logExtrTrxCode;
	private String logExtrPayTrxCode;
	private Date logExtrEffectiveDate;
	private String logExtrOriginatorCode;
	private String logExtrType;
	private String logExtrCopybook;
	private byte[] logExtrImage;

	/**
	 * Creates a new VlogeModelImpl object.
	 */
	public VlogeModelImpl()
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
	 * Creates a new VlogeModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public VlogeModelImpl(VlogeModel model)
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
		logExtrCompanyCode = model.getLogExtrCompanyCode();
		logExtrProductCode = model.getLogExtrProductCode();
		logExtrPolicyNumber = model.getLogExtrPolicyNumber();
		logExtrAgentId = model.getLogExtrAgentId();
		logExtrAgentProfile = model.getLogExtrAgentProfile();
		logExtrTrxCode = model.getLogExtrTrxCode();
		logExtrPayTrxCode = model.getLogExtrPayTrxCode();
		logExtrEffectiveDate = model.getLogExtrEffectiveDate();
		logExtrOriginatorCode = model.getLogExtrOriginatorCode();
		logExtrType = model.getLogExtrType();
		logExtrCopybook = model.getLogExtrCopybook();
		logExtrImage = model.getLogExtrImage();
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
	 * Sets a new value to the logExtrCompanyCode property.
	 * 
	 * @param value
	 *        New value for logExtrCompanyCode property.
	 * @see #getLogExtrCompanyCode
	 */
	public void setLogExtrCompanyCode(String value)
	{
		this.logExtrCompanyCode = value;
	}

	/**
	 * Returns the current value of the logExtrCompanyCode property.
	 * 
	 * @return The value of the logExtrCompanyCode property.
	 * @see #setLogExtrCompanyCode
	 */
	public String getLogExtrCompanyCode()
	{
		return this.logExtrCompanyCode;
	}	
	
	/**
	 * Sets a new value to the logExtrProductCode property.
	 * 
	 * @param value
	 *        New value for logExtrProductCode property.
	 * @see #getLogExtrProductCode
	 */
	public void setLogExtrProductCode(String value)
	{
		this.logExtrProductCode = value;
	}

	/**
	 * Returns the current value of the logExtrProductCode property.
	 * 
	 * @return The value of the logExtrProductCode property.
	 * @see #setLogExtrProductCode
	 */
	public String getLogExtrProductCode()
	{
		return this.logExtrProductCode;
	}	
	
	/**
	 * Sets a new value to the logExtrPolicyNumber property.
	 * 
	 * @param value
	 *        New value for logExtrPolicyNumber property.
	 * @see #getLogExtrPolicyNumber
	 */
	public void setLogExtrPolicyNumber(String value)
	{
		this.logExtrPolicyNumber = value;
	}

	/**
	 * Returns the current value of the logExtrPolicyNumber property.
	 * 
	 * @return The value of the logExtrPolicyNumber property.
	 * @see #setLogExtrPolicyNumber
	 */
	public String getLogExtrPolicyNumber()
	{
		return this.logExtrPolicyNumber;
	}	

	/**
	 * Sets a new value to the logExtrAgentId property.
	 * 
	 * @param value
	 *        New value for logExtrAgentId property.
	 * @see #getLogExtrAgentId
	 */
	public void setLogExtrAgentId(String value)
	{
		this.logExtrAgentId = value;
	}

	/**
	 * Returns the current value of the logExtrAgentId property.
	 * 
	 * @return The value of the logExtrAgentId property.
	 * @see #setLogExtrAgentId
	 */
	public String getLogExtrAgentId()
	{
		return this.logExtrAgentId;
	}	

	/**
	 * Sets a new value to the logExtrAgentProfile property.
	 * 
	 * @param value
	 *        New value for logExtrAgentProfile property.
	 * @see #getLogExtrAgentProfile
	 */
	public void setLogExtrAgentProfile(String value)
	{
		this.logExtrAgentProfile = value;
	}

	/**
	 * Returns the current value of the logExtrAgentProfile property.
	 * 
	 * @return The value of the logExtrAgentProfile property.
	 * @see #setLogExtrAgentProfile
	 */
	public String getLogExtrAgentProfile()
	{
		return this.logExtrAgentProfile;
	}	
	
	/**
	 * Sets a new value to the logExtrTrxCode property.
	 * 
	 * @param value
	 *        New value for logExtrTrxCode property.
	 * @see #getLogExtrTrxCode
	 */
	public void setLogExtrTrxCode(String value)
	{
		this.logExtrTrxCode = value;
	}

	/**
	 * Returns the current value of the logExtrTrxCode property.
	 * 
	 * @return The value of the logExtrTrxCode property.
	 * @see #setLogExtrTrxCode
	 */
	public String getLogExtrTrxCode()
	{
		return this.logExtrTrxCode;
	}	
	
	/**
	 * Sets a new value to the logExtrPayTrxCode property.
	 * 
	 * @param value
	 *        New value for logExtrPayTrxCode property.
	 * @see #getLogExtrPayTrxCode
	 */
	public void setLogExtrPayTrxCode(String value)
	{
		this.logExtrPayTrxCode = value;
	}

	/**
	 * Returns the current value of the logExtrPayTrxCode property.
	 * 
	 * @return The value of the logExtrPayTrxCode property.
	 * @see #setLogExtrPayTrxCode
	 */
	public String getLogExtrPayTrxCode()
	{
		return this.logExtrPayTrxCode;
	}	
	
	/**
	 * Sets a new value to the logExtrEffectiveDate property.
	 * 
	 * @param value
	 *        New value for logExtrEffectiveDate property.
	 * @see #getLogExtrEffectiveDate
	 */
	public void setLogExtrEffectiveDate(Date value)
	{
		this.logExtrEffectiveDate = value;
	}

	/**
	 * Returns the current value of the logExtrEffectiveDate property.
	 * 
	 * @return The value of the logExtrEffectiveDate property.
	 * @see #setLogExtrEffectiveDate
	 */
	public Date getLogExtrEffectiveDate()
	{
		return this.logExtrEffectiveDate;
	}	
	
	/**
	 * Sets a new value to the logExtrOriginatorCode property.
	 * 
	 * @param value
	 *        New value for logExtrOriginatorCode property.
	 * @see #getLogExtrOriginatorCode
	 */
	public void setLogExtrOriginatorCode(String value)
	{
		this.logExtrOriginatorCode = value;
	}

	/**
	 * Returns the current value of the logExtrOriginatorCode property.
	 * 
	 * @return The value of the logExtrOriginatorCode property.
	 * @see #setLogExtrOriginatorCode
	 */
	public String getLogExtrOriginatorCode()
	{
		return this.logExtrOriginatorCode;
	}	
	
	/**
	 * Sets a new value to the logExtrType property.
	 * 
	 * @param value
	 *        New value for logExtrType property.
	 * @see #getLogExtrType
	 */
	public void setLogExtrType(String value)
	{
		this.logExtrType = value;
	}

	/**
	 * Returns the current value of the logExtrType property.
	 * 
	 * @return The value of the logExtrType property.
	 * @see #setLogExtrType
	 */
	public String getLogExtrType()
	{
		return this.logExtrType;
	}	
	
	/**
	 * Sets a new value to the logExtrCopybook property.
	 * 
	 * @param value
	 *        New value for logExtrCopybook property.
	 * @see #getLogExtrCopybook
	 */
	public void setLogExtrCopybook(String value)
	{
		this.logExtrCopybook = value;
	}

	/**
	 * Returns the current value of the logExtrCopybook property.
	 * 
	 * @return The value of the logExtrCopybook property.
	 * @see #setLogExtrCopybook
	 */
	public String getLogExtrCopybook()
	{
		return this.logExtrCopybook;
	}	
	
	/**
	 * Sets a new value to the logExtrImage property.
	 * 
	 * @param value
	 *        New value for logExtrImage property.
	 * @see #getLogExtrImage
	 */
	public void setLogExtrImage(byte[] value)
	{
		this.logExtrImage = value;
	}

	/**
	 * Returns the current value of the logExtrImage property.
	 * 
	 * @return The value of the logExtrImage property.
	 * @see #setLogExtrImage
	 */
	public byte[] getLogExtrImage()
	{
		return this.logExtrImage;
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
		buf.append("\nlogExtrCompanyCode: ");
        buf.append(logExtrCompanyCode);
		buf.append("\nlogExtrProductCode: ");
        buf.append(logExtrProductCode);
		buf.append("\nlogExtrPolicyNumber: ");
        buf.append(logExtrPolicyNumber);
        buf.append("\nlogExtrAgentId: ");
        buf.append(logExtrAgentId);
        buf.append("\nlogExtrAgentProfile: ");
        buf.append(logExtrAgentProfile);
		buf.append("\nlogExtrTrxCode: ");
        buf.append(logExtrTrxCode);
        buf.append("\nlogExtrPayTrxCode: ");
        buf.append(logExtrPayTrxCode);
		buf.append("\nlogExtrEffectiveDate: ");
        buf.append(logExtrEffectiveDate);
		buf.append("\nlogExtrOriginatorCode: ");
        buf.append(logExtrOriginatorCode);
		buf.append("\nlogExtrType: ");
        buf.append(logExtrType);
		buf.append("\nlogExtrCopybook: ");
        buf.append(logExtrCopybook);
        return buf.toString();
    }
}

