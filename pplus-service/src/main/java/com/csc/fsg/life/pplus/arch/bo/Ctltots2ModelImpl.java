package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the CTLTOTS2 table.
**/
@Alias("CTLTOTS2")
public class Ctltots2ModelImpl 
	extends BaseBusinessObject
	implements Ctltots2Model
{

	private Date processDte;
	private String processStepId;
	private Integer concProcessId;
	private String processFileId;
	private Integer sequenceNum;
	private String controlType;
	private Long recordCount;
	private Double regularAmount;
	private Double reversalAmount;

	/**
	   Creates a new Ctltots2ModelImpl object.
	**/
	public Ctltots2ModelImpl()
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
	   Creates a new Ctltots2ModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Ctltots2ModelImpl(Ctltots2Model model)
	{
		processDte = model.getProcessDte();
		processStepId = model.getProcessStepId();
		concProcessId = model.getConcProcessId();
		processFileId = model.getProcessFileId();
		sequenceNum = model.getSequenceNum();
		controlType = model.getControlType();
		recordCount = model.getRecordCount();
		regularAmount = model.getRegularAmount();
		reversalAmount = model.getReversalAmount();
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
	 *  Sets a new value to the sequenceNum property.
	 *	@param value New value for sequenceNum property.
	 *  @see #getSequenceNum
	 */
	public void setSequenceNum(Integer value)
	{
		this.sequenceNum = value;
	}

	/**
	 *  Returns the current value of the sequenceNum property.
#renderdoc($columnData)
	 *	@return The value of the sequenceNum property.
	 *  @see #setSequenceNum
	 */
	public Integer getSequenceNum()
	{
		return this.sequenceNum;
	}	
	
	/**
	 *  Sets a new value to the controlType property.
	 *	@param value New value for controlType property.
	 *  @see #getControlType
	 */
	public void setControlType(String value)
	{
		this.controlType = value;
	}

	/**
	 *  Returns the current value of the controlType property.
#renderdoc($columnData)
	 *	@return The value of the controlType property.
	 *  @see #setControlType
	 */
	public String getControlType()
	{
		return this.controlType;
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
		buf.append("\nsequenceNum: ");
        buf.append(sequenceNum);
		buf.append("\ncontrolType: ");
        buf.append(controlType);
		buf.append("\nrecordCount: ");
        buf.append(recordCount);
		buf.append("\nregularAmount: ");
        buf.append(regularAmount);
		buf.append("\nreversalAmount: ");
        buf.append(reversalAmount);
        return buf.toString();
    }
}
