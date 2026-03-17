package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0190, T0199 */

/**
 * Data transfer class that represents data in the VLOGA table.
 */
@Alias("VLOGA")
public class VlogaModelImpl 
	extends BaseBusinessObject
	implements VlogaModel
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
	private String logLabel;
	private String logTrxCompanyCode;
	private String logTrxProductCode;
	private String logTrxPolicyNumber;
	private String logTrxAgentId;
	private String logTrxAgentProfile;
	private String logTrxCode;
	private Date logTrxEffectiveDate;
	private String logTrxOriginatorCode;
	private Integer logTrxFileCode;
	private String logTrxReversalCode;
	private Integer logTrxReversalFileCode;
	private String logTrxErrorArea;
	private String logTrxCopybook;
	private byte[] logTrxImage;

	/**
	 * Creates a new VlogaModelImpl object.
	 */
	public VlogaModelImpl()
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
	 * Creates a new VlogaModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public VlogaModelImpl(VlogaModel model)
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
		logTrxCompanyCode = model.getLogTrxCompanyCode();
		logTrxProductCode = model.getLogTrxProductCode();
		logTrxPolicyNumber = model.getLogTrxPolicyNumber();
		logTrxAgentId = model.getLogTrxAgentId();
		logTrxAgentProfile = model.getLogTrxAgentProfile();
		logTrxCode = model.getLogTrxCode();
		logTrxEffectiveDate = model.getLogTrxEffectiveDate();
		logTrxOriginatorCode = model.getLogTrxOriginatorCode();
		logTrxFileCode = model.getLogTrxFileCode();
		logTrxReversalCode = model.getLogTrxReversalCode();
		logTrxReversalFileCode = model.getLogTrxReversalFileCode();
		logTrxErrorArea = model.getLogTrxErrorArea();
		logTrxCopybook = model.getLogTrxCopybook();
		logTrxImage = model.getLogTrxImage();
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
	 *  Sets a new value to the logEndTimestamp property.
	 *	@param value New value for logEndTimestamp property.
	 *  @see #getLogEndTimestamp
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
	 * Sets a new value to the logTrxCompanyCode property.
	 * 
	 * @param value
	 *        New value for logTrxCompanyCode property.
	 * @see #getLogTrxCompanyCode
	 */
	public void setLogTrxCompanyCode(String value)
	{
		this.logTrxCompanyCode = value;
	}

	/**
	 * Returns the current value of the logTrxCompanyCode property.
	 * 
	 * @return The value of the logTrxCompanyCode property.
	 * @see #setLogTrxCompanyCode
	 */
	public String getLogTrxCompanyCode()
	{
		return this.logTrxCompanyCode;
	}	
	
	/**
	 * Sets a new value to the logTrxProductCode property.
	 * 
	 * @param value
	 *        New value for logTrxProductCode property.
	 * @see #getLogTrxProductCode
	 */
	public void setLogTrxProductCode(String value)
	{
		this.logTrxProductCode = value;
	}

	/**
	 * Returns the current value of the logTrxProductCode property.
	 * 
	 * @return The value of the logTrxProductCode property.
	 * @see #setLogTrxProductCode
	 */
	public String getLogTrxProductCode()
	{
		return this.logTrxProductCode;
	}	
	
	/**
	 * Sets a new value to the logTrxPolicyNumber property.
	 * 
	 * @param value
	 *        New value for logTrxPolicyNumber property.
	 * @see #getLogTrxPolicyNumber
	 */
	public void setLogTrxPolicyNumber(String value)
	{
		this.logTrxPolicyNumber = value;
	}

	/**
	 * Returns the current value of the logTrxPolicyNumber property.
	 * 
	 * @return The value of the logTrxPolicyNumber property.
	 * @see #setLogTrxPolicyNumber
	 */
	public String getLogTrxPolicyNumber()
	{
		return this.logTrxPolicyNumber;
	}	
	
	/**
	 * Sets a new value to the logTrxAgentId property.
	 * 
	 * @param value
	 *        New value for logTrxAgentId property.
	 * @see #getLogTrxAgentId
	 */
	public void setLogTrxAgentId(String logTrxAgentId) {
		this.logTrxAgentId = logTrxAgentId;
	}

	/**
	 * Returns the current value of the logTrxAgentId property.
	 * 
	 * @return The value of the logTrxAgentId property.
	 * @see #setLogTrxAgentId
	 */
	public String getLogTrxAgentId() {
		return logTrxAgentId;
	}

	/**
	 * Sets a new value to the logTrxAgentProfile property.
	 * 
	 * @param value
	 *        New value for logTrxAgentProfile property.
	 * @see #getLogTrxAgentProfile
	 */
	public void setLogTrxAgentProfile(String logTrxAgentProfile) {
		this.logTrxAgentProfile = logTrxAgentProfile;
	}
	
	/**
	 * Returns the current value of the logTrxAgentProfile property.
	 * 
	 * @return The value of the logTrxAgentProfile property.
	 * @see #setLogTrxAgentProfile
	 */
	public String getLogTrxAgentProfile() {
		return logTrxAgentProfile;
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
	 * Sets a new value to the logTrxEffectiveDate property.
	 * 
	 * @param value
	 *        New value for logTrxEffectiveDate property.
	 * @see #getLogTrxEffectiveDate
	 */
	public void setLogTrxEffectiveDate(Date value)
	{
		this.logTrxEffectiveDate = value;
	}

	/**
	 * Returns the current value of the logTrxEffectiveDate property.
	 * 
	 * @return The value of the logTrxEffectiveDate property.
	 * @see #setLogTrxEffectiveDate
	 */
	public Date getLogTrxEffectiveDate()
	{
		return this.logTrxEffectiveDate;
	}	
	
	/**
	 * Sets a new value to the logTrxOriginatorCode property.
	 * 
	 * @param value
	 *        New value for logTrxOriginatorCode property.
	 * @see #getLogTrxOriginatorCode
	 */
	public void setLogTrxOriginatorCode(String value)
	{
		this.logTrxOriginatorCode = value;
	}

	/**
	 * Returns the current value of the logTrxOriginatorCode property.
	 * 
	 * @return The value of the logTrxOriginatorCode property.
	 * @see #setLogTrxOriginatorCode
	 */
	public String getLogTrxOriginatorCode()
	{
		return this.logTrxOriginatorCode;
	}	
	
	/**
	 * Sets a new value to the logTrxFileCode property.
	 * 
	 * @param value
	 *        New value for logTrxFileCode property.
	 * @see #getLogTrxFileCode
	 */
	public void setLogTrxFileCode(Integer value)
	{
		this.logTrxFileCode = value;
	}

	/**
	 * Returns the current value of the logTrxFileCode property.
	 * 
	 * @return The value of the logTrxFileCode property.
	 * @see #setLogTrxFileCode
	 */
	public Integer getLogTrxFileCode()
	{
		return this.logTrxFileCode;
	}	
	
	/**
	 * Sets a new value to the logTrxReversalCode property.
	 * 
	 * @param value
	 *        New value for logTrxReversalCode property.
	 * @see #getLogTrxReversalCode
	 */
	public void setLogTrxReversalCode(String value)
	{
		this.logTrxReversalCode = value;
	}

	/**
	 * Returns the current value of the logTrxReversalCode property.
	 * 
	 * @return The value of the logTrxReversalCode property.
	 * @see #setLogTrxReversalCode
	 */
	public String getLogTrxReversalCode()
	{
		return this.logTrxReversalCode;
	}	
	
	/**
	 * Sets a new value to the logTrxReversalFileCode property.
	 * 
	 * @param value
	 *        New value for logTrxReversalFileCode property.
	 * @see #getLogTrxReversalFileCode
	 */
	public void setLogTrxReversalFileCode(Integer value)
	{
		this.logTrxReversalFileCode = value;
	}

	/**
	 * Returns the current value of the logTrxReversalFileCode property.
	 * 
	 * @return The value of the logTrxReversalFileCode property.
	 * @see #setLogTrxReversalFileCode
	 */
	public Integer getLogTrxReversalFileCode()
	{
		return this.logTrxReversalFileCode;
	}	
	
	/**
	 * Sets a new value to the logTrxErrorArea property.
	 * 
	 * @param value
	 *        New value for logTrxErrorArea property.
	 * @see #getLogTrxErrorArea
	 */
	public void setLogTrxErrorArea(String value)
	{
		this.logTrxErrorArea = value;
	}

	/**
	 * Returns the current value of the logTrxErrorArea property.
	 * 
	 * @return The value of the logTrxErrorArea property.
	 * @see #setLogTrxErrorArea
	 */
	public String getLogTrxErrorArea()
	{
		return this.logTrxErrorArea;
	}	
	
	/**
	 * Sets a new value to the logTrxCopybook property.
	 * 
	 * @param value
	 *        New value for logTrxCopybook property.
	 * @see #getLogTrxCopybook
	 */
	public void setLogTrxCopybook(String value)
	{
		this.logTrxCopybook = value;
	}

	/**
	 * Returns the current value of the logTrxCopybook property.
	 * 
	 * @return The value of the logTrxCopybook property.
	 * @see #setLogTrxCopybook
	 */
	public String getLogTrxCopybook()
	{
		return this.logTrxCopybook;
	}	
	
	/**
	 * Sets a new value to the logTrxImage property.
	 * 
	 * @param value
	 *        New value for logTrxImage property.
	 * @see #getLogTrxImage
	 */
	public void setLogTrxImage(byte[] value)
	{
		this.logTrxImage = value;
	}

	/**
	 * Returns the current value of the logTrxImage property.
	 * 
	 * @return The value of the logTrxImage property.
	 * @see #setLogTrxImage
	 */
	public byte[] getLogTrxImage()
	{
		return this.logTrxImage;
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
		buf.append("\nlogTrxCompanyCode: ");
        buf.append(logTrxCompanyCode);
		buf.append("\nlogTrxProductCode: ");
        buf.append(logTrxProductCode);
		buf.append("\nlogTrxPolicyNumber: ");
        buf.append(logTrxPolicyNumber);
        buf.append("\nlogTrxAgentId: ");
        buf.append(logTrxAgentId);
        buf.append("\nlogTrxAgentProfile: ");
        buf.append(logTrxAgentProfile);
		buf.append("\nlogTrxCode: ");
        buf.append(logTrxCode);
		buf.append("\nlogTrxEffectiveDate: ");
        buf.append(logTrxEffectiveDate);
		buf.append("\nlogTrxOriginatorCode: ");
        buf.append(logTrxOriginatorCode);
		buf.append("\nlogTrxFileCode: ");
        buf.append(logTrxFileCode);
		buf.append("\nlogTrxReversalCode: ");
        buf.append(logTrxReversalCode);
		buf.append("\nlogTrxReversalFileCode: ");
        buf.append(logTrxReversalFileCode);
		buf.append("\nlogTrxErrorArea: ");
        buf.append(logTrxErrorArea);
		buf.append("\nlogTrxCopybook: ");
        buf.append(logTrxCopybook);
		buf.append("\nlogLabel: ");
        buf.append(logLabel);
        return buf.toString();
    }
}
