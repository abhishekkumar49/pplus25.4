package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the DISTRIBUTOR_DEFINITION table.
**/
@Alias("DISTRIBUTOR_DEFINITION")
public class Distributor_definitionModelImpl 
	extends BaseBusinessObject
	implements Distributor_definitionModel
{

	private String companyCode;
	private String producerType;
	private Integer hierarchyLevel;
	private String lastChgOperator;
	private Date lastChangeDte;
	private Timestamp timeStamp;

	/**
	   Creates a new Distributor_definitionModelImpl object.
	**/
	public Distributor_definitionModelImpl()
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
        setProducerType(getDefaultString("producerType", Distributor_definitionModel.class));
	}

	/**
	   Creates a new Distributor_definitionModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Distributor_definitionModelImpl(Distributor_definitionModel model)
	{
		companyCode = model.getCompanyCode();
		producerType = model.getProducerType();
		hierarchyLevel = model.getHierarchyLevel();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		timeStamp = model.getTimeStamp();
	}

	/**
	 *  Sets a new value to the companyCode property.
	 *	@param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		this.companyCode = value;
	}

	/**
	 *  Returns the current value of the companyCode property.
#renderdoc($columnData)
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}	
	
	/**
	 *  Sets a new value to the producerType property.
	 *	@param value New value for producerType property.
	 *  @see #getProducerType
	 */
	public void setProducerType(String value)
	{
		this.producerType = value;
	}

	/**
	 *  Returns the current value of the producerType property.
#renderdoc($columnData)
	 *	@return The value of the producerType property.
	 *  @see #setProducerType
	 */
	public String getProducerType()
	{
		return this.producerType;
	}	
	
	/**
	 *  Sets a new value to the hierarchyLevel property.
	 *	@param value New value for hierarchyLevel property.
	 *  @see #getHierarchyLevel
	 */
	public void setHierarchyLevel(Integer value)
	{
		this.hierarchyLevel = value;
	}

	/**
	 *  Returns the current value of the hierarchyLevel property.
#renderdoc($columnData)
	 *	@return The value of the hierarchyLevel property.
	 *  @see #setHierarchyLevel
	 */
	public Integer getHierarchyLevel()
	{
		return this.hierarchyLevel;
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
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nproducerType: ");
        buf.append(producerType);
		buf.append("\nhierarchyLevel: ");
        buf.append(hierarchyLevel);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
