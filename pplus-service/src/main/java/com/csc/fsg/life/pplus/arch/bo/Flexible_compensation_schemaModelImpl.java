package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the FLEXIBLE_COMPENSATION_SCHEMA table.
**/
@Alias("FLEXIBLE_COMPENSATION_SCHEMA")
public class Flexible_compensation_schemaModelImpl 
	extends BaseBusinessObject
	implements Flexible_compensation_schemaModel
{

	private Integer schemaId;
	private String schemaName;
	private Integer numberOfPercents;
	private String lastChgOperator;
	private Date lastChgDate;
	private Timestamp timeStamp;

	/**
	   Creates a new Flexible_compensation_schemaModelImpl object.
	**/
	public Flexible_compensation_schemaModelImpl()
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
	   Creates a new Flexible_compensation_schemaModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Flexible_compensation_schemaModelImpl(Flexible_compensation_schemaModel model)
	{
		schemaId = model.getSchemaId();
		schemaName = model.getSchemaName();
		numberOfPercents = model.getNumberOfPercents();
		lastChgOperator = model.getLastChgOperator();
		lastChgDate = model.getLastChgDate();
		timeStamp = model.getTimeStamp();
	}

	/**
	 *  Sets a new value to the schemaId property.
	 *	@param value New value for schemaId property.
	 *  @see #getSchemaId
	 */
	public void setSchemaId(Integer value)
	{
		this.schemaId = value;
	}

	/**
	 *  Returns the current value of the schemaId property.
#renderdoc($columnData)
	 *	@return The value of the schemaId property.
	 *  @see #setSchemaId
	 */
	public Integer getSchemaId()
	{
		return this.schemaId;
	}	
	
	/**
	 *  Sets a new value to the schemaName property.
	 *	@param value New value for schemaName property.
	 *  @see #getSchemaName
	 */
	public void setSchemaName(String value)
	{
		this.schemaName = value;
	}

	/**
	 *  Returns the current value of the schemaName property.
#renderdoc($columnData)
	 *	@return The value of the schemaName property.
	 *  @see #setSchemaName
	 */
	public String getSchemaName()
	{
		return this.schemaName;
	}	
	
	/**
	 *  Sets a new value to the numberOfPercents property.
	 *	@param value New value for numberOfPercents property.
	 *  @see #getNumberOfPercents
	 */
	public void setNumberOfPercents(Integer value)
	{
		this.numberOfPercents = value;
	}

	/**
	 *  Returns the current value of the numberOfPercents property.
#renderdoc($columnData)
	 *	@return The value of the numberOfPercents property.
	 *  @see #setNumberOfPercents
	 */
	public Integer getNumberOfPercents()
	{
		return this.numberOfPercents;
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
	 *  Sets a new value to the lastChgDate property.
	 *	@param value New value for lastChgDate property.
	 *  @see #getLastChgDate
	 */
	public void setLastChgDate(Date value)
	{
		this.lastChgDate = value;
	}

	/**
	 *  Returns the current value of the lastChgDate property.
#renderdoc($columnData)
	 *	@return The value of the lastChgDate property.
	 *  @see #setLastChgDate
	 */
	public Date getLastChgDate()
	{
		return this.lastChgDate;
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
		buf.append("\nschemaId: ");
        buf.append(schemaId);
		buf.append("\nschemaName: ");
        buf.append(schemaName);
		buf.append("\nnumberOfPercents: ");
        buf.append(numberOfPercents);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChgDate: ");
        buf.append(lastChgDate);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
