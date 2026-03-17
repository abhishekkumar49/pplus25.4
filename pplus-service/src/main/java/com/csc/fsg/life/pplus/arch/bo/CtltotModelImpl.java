package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the CTLTOT table.
**/
@Alias("CTLTOT")
public class CtltotModelImpl 
	extends BaseBusinessObject
	implements CtltotModel
{

	private Date processDte;
	private String processStepId;
	private Integer concProcessId;
	private String processFileId;
	private String lastChgOperator;
	private Date lastChangeDte;
	private String processStepName;
	private String processFileName;
	private Long recordCount;
	private Double regularAmount;
	private Double reversalAmount;
	private Timestamp timeStamp;

	/**
	   Creates a new CtltotModelImpl object.
	**/
	public CtltotModelImpl()
	{
	}

	/**
	   Creates this object and initializes all fields
	   and sub-objects with default values.   In addition, initializes 
	   the user context.
	   @param userContext the user context.
	   @throws BusinessObjectException If there is an initialization problem.
	**/
    public void init(UserContext userContext) 
        throws BusinessObjectException
    {
        if (isInitialized())
        	return;
        	
        setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	   Creates a new CtltotModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public CtltotModelImpl(CtltotModel model)
	{
		processDte = model.getProcessDte();
		processStepId = model.getProcessStepId();
		concProcessId = model.getConcProcessId();
		processFileId = model.getProcessFileId();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		processStepName = model.getProcessStepName();
		processFileName = model.getProcessFileName();
		recordCount = model.getRecordCount();
		regularAmount = model.getRegularAmount();
		reversalAmount = model.getReversalAmount();
		timeStamp = model.getTimeStamp();
	}

	/**
	 *  Sets a new value to the processDte property.
	 *	@param value New value for processDte property.
	 *  @see #getProcessDte
	 */
	public void setProcessDte(Date value)
	{
		this.processDte = value;
	}

	/**
	 *  Returns the current value of the processDte property.
#renderdoc($columnData)
	 *	@return The value of the processDte property.
	 *  @see #setProcessDte
	 */
	public Date getProcessDte()
	{
		return this.processDte;
	}	
	
	/**
	 *  Sets a new value to the processStepId property.
	 *	@param value New value for processStepId property.
	 *  @see #getProcessStepId
	 */
	public void setProcessStepId(String value)
	{
		this.processStepId = value;
	}

	/**
	 *  Returns the current value of the processStepId property.
#renderdoc($columnData)
	 *	@return The value of the processStepId property.
	 *  @see #setProcessStepId
	 */
	public String getProcessStepId()
	{
		return this.processStepId;
	}	
	
	/**
	 *  Sets a new value to the concProcessId property.
	 *	@param value New value for concProcessId property.
	 *  @see #getConcProcessId
	 */
	public void setConcProcessId(Integer value)
	{
		this.concProcessId = value;
	}

	/**
	 *  Returns the current value of the concProcessId property.
#renderdoc($columnData)
	 *	@return The value of the concProcessId property.
	 *  @see #setConcProcessId
	 */
	public Integer getConcProcessId()
	{
		return this.concProcessId;
	}	
	
	/**
	 *  Sets a new value to the processFileId property.
	 *	@param value New value for processFileId property.
	 *  @see #getProcessFileId
	 */
	public void setProcessFileId(String value)
	{
		this.processFileId = value;
	}

	/**
	 *  Returns the current value of the processFileId property.
#renderdoc($columnData)
	 *	@return The value of the processFileId property.
	 *  @see #setProcessFileId
	 */
	public String getProcessFileId()
	{
		return this.processFileId;
	}	
	
	/**
	 *  Sets a new value to the lastChgOperator property.
	 *	@param value New value for lastChgOperator property.
	 *  @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value)
	{
		this.lastChgOperator = value;
	}

	/**
	 *  Returns the current value of the lastChgOperator property.
#renderdoc($columnData)
	 *	@return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	public String getLastChgOperator()
	{
		return this.lastChgOperator;
	}	
	
	/**
	 *  Sets a new value to the lastChangeDte property.
	 *	@param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value)
	{
		this.lastChangeDte = value;
	}

	/**
	 *  Returns the current value of the lastChangeDte property.
#renderdoc($columnData)
	 *	@return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte()
	{
		return this.lastChangeDte;
	}	
	
	/**
	 *  Sets a new value to the processStepName property.
	 *	@param value New value for processStepName property.
	 *  @see #getProcessStepName
	 */
	public void setProcessStepName(String value)
	{
		this.processStepName = value;
	}

	/**
	 *  Returns the current value of the processStepName property.
#renderdoc($columnData)
	 *	@return The value of the processStepName property.
	 *  @see #setProcessStepName
	 */
	public String getProcessStepName()
	{
		return this.processStepName;
	}	
	
	/**
	 *  Sets a new value to the processFileName property.
	 *	@param value New value for processFileName property.
	 *  @see #getProcessFileName
	 */
	public void setProcessFileName(String value)
	{
		this.processFileName = value;
	}

	/**
	 *  Returns the current value of the processFileName property.
#renderdoc($columnData)
	 *	@return The value of the processFileName property.
	 *  @see #setProcessFileName
	 */
	public String getProcessFileName()
	{
		return this.processFileName;
	}	
	
	/**
	 *  Sets a new value to the recordCount property.
	 *	@param value New value for recordCount property.
	 *  @see #getRecordCount
	 */
	public void setRecordCount(Long value)
	{
		this.recordCount = value;
	}

	/**
	 *  Returns the current value of the recordCount property.
#renderdoc($columnData)
	 *	@return The value of the recordCount property.
	 *  @see #setRecordCount
	 */
	public Long getRecordCount()
	{
		return this.recordCount;
	}	
	
	/**
	 *  Sets a new value to the regularAmount property.
	 *	@param value New value for regularAmount property.
	 *  @see #getRegularAmount
	 */
	public void setRegularAmount(Double value)
	{
		this.regularAmount = value;
	}

	/**
	 *  Returns the current value of the regularAmount property.
#renderdoc($columnData)
	 *	@return The value of the regularAmount property.
	 *  @see #setRegularAmount
	 */
	public Double getRegularAmount()
	{
		return this.regularAmount;
	}	
	
	/**
	 *  Sets a new value to the reversalAmount property.
	 *	@param value New value for reversalAmount property.
	 *  @see #getReversalAmount
	 */
	public void setReversalAmount(Double value)
	{
		this.reversalAmount = value;
	}

	/**
	 *  Returns the current value of the reversalAmount property.
#renderdoc($columnData)
	 *	@return The value of the reversalAmount property.
	 *  @see #setReversalAmount
	 */
	public Double getReversalAmount()
	{
		return this.reversalAmount;
	}	
	
	/**
	 *  Sets a new value to the timeStamp property.
	 *	@param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value)
	{
		this.timeStamp = value;
	}

	/**
	 *  Returns the current value of the timeStamp property.
#renderdoc($columnData)
	 *	@return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	public Timestamp getTimeStamp()
	{
		return this.timeStamp;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\nprocessDte: ");
        buf.append(processDte);
		buf.append("\nprocessStepId: ");
        buf.append(processStepId);
		buf.append("\nconcProcessId: ");
        buf.append(concProcessId);
		buf.append("\nprocessFileId: ");
        buf.append(processFileId);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\nprocessStepName: ");
        buf.append(processStepName);
		buf.append("\nprocessFileName: ");
        buf.append(processFileName);
		buf.append("\nrecordCount: ");
        buf.append(recordCount);
		buf.append("\nregularAmount: ");
        buf.append(regularAmount);
		buf.append("\nreversalAmount: ");
        buf.append(reversalAmount);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
