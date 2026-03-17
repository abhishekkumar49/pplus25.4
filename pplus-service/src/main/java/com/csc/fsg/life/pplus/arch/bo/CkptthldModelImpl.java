package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the CKPTTHLD table.
**/
@Alias("CKPTTHLD")
public class CkptthldModelImpl 
	extends BaseBusinessObject
	implements CkptthldModel
{

	private String checkpointId;
	private String lastChgOperator;
	private Date lastChangeDte;
	private String checkpointName;
	private Long countThreshold;
	private Double amountThreshold;
	private Timestamp timeStamp;

	/**
	   Creates a new CkptthldModelImpl object.
	**/
	public CkptthldModelImpl()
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
	   Creates a new CkptthldModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public CkptthldModelImpl(CkptthldModel model)
	{
		checkpointId = model.getCheckpointId();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		checkpointName = model.getCheckpointName();
		countThreshold = model.getCountThreshold();
		amountThreshold = model.getAmountThreshold();
		timeStamp = model.getTimeStamp();
	}

	/**
	 *  Sets a new value to the checkpointId property.
	 *	@param value New value for checkpointId property.
	 *  @see #getCheckpointId
	 */
	public void setCheckpointId(String value)
	{
		this.checkpointId = value;
	}

	/**
	 *  Returns the current value of the checkpointId property.
#renderdoc($columnData)
	 *	@return The value of the checkpointId property.
	 *  @see #setCheckpointId
	 */
	public String getCheckpointId()
	{
		return this.checkpointId;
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
	 *  Sets a new value to the checkpointName property.
	 *	@param value New value for checkpointName property.
	 *  @see #getCheckpointName
	 */
	public void setCheckpointName(String value)
	{
		this.checkpointName = value;
	}

	/**
	 *  Returns the current value of the checkpointName property.
#renderdoc($columnData)
	 *	@return The value of the checkpointName property.
	 *  @see #setCheckpointName
	 */
	public String getCheckpointName()
	{
		return this.checkpointName;
	}	
	
	/**
	 *  Sets a new value to the countThreshold property.
	 *	@param value New value for countThreshold property.
	 *  @see #getCountThreshold
	 */
	public void setCountThreshold(Long value)
	{
		this.countThreshold = value;
	}

	/**
	 *  Returns the current value of the countThreshold property.
#renderdoc($columnData)
	 *	@return The value of the countThreshold property.
	 *  @see #setCountThreshold
	 */
	public Long getCountThreshold()
	{
		return this.countThreshold;
	}	
	
	/**
	 *  Sets a new value to the amountThreshold property.
	 *	@param value New value for amountThreshold property.
	 *  @see #getAmountThreshold
	 */
	public void setAmountThreshold(Double value)
	{
		this.amountThreshold = value;
	}

	/**
	 *  Returns the current value of the amountThreshold property.
#renderdoc($columnData)
	 *	@return The value of the amountThreshold property.
	 *  @see #setAmountThreshold
	 */
	public Double getAmountThreshold()
	{
		return this.amountThreshold;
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
		buf.append("\ncheckpointId: ");
        buf.append(checkpointId);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\ncheckpointName: ");
        buf.append(checkpointName);
		buf.append("\ncountThreshold: ");
        buf.append(countThreshold);
		buf.append("\namountThreshold: ");
        buf.append(amountThreshold);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
