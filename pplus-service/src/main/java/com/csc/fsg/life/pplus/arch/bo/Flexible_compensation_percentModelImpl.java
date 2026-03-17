package com.csc.fsg.life.pplus.arch.bo;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the FLEXIBLE_COMPENSATION_PERCENT table.
**/
@Alias("FLEXIBLE_COMPENSATION_PERCENT")
public class Flexible_compensation_percentModelImpl 
	extends BaseBusinessObject
	implements Flexible_compensation_percentModel
{

	private Integer schemaId;
	private Integer sequenceNumber;
	private Integer hierarchyPosition;
	private Double hierarchyPercent;

	/**
	   Creates a new Flexible_compensation_percentModelImpl object.
	**/
	public Flexible_compensation_percentModelImpl()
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
	   Creates a new Flexible_compensation_percentModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Flexible_compensation_percentModelImpl(Flexible_compensation_percentModel model)
	{
		schemaId = model.getSchemaId();
		sequenceNumber = model.getSequenceNumber();
		hierarchyPosition = model.getHierarchyPosition();
		hierarchyPercent = model.getHierarchyPercent();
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
	 *  Sets a new value to the sequenceNumber property.
	 *	@param value New value for sequenceNumber property.
	 *  @see #getSequenceNumber
	 */
	public void setSequenceNumber(Integer value)
	{
		this.sequenceNumber = value;
	}

	/**
	 *  Returns the current value of the sequenceNumber property.
#renderdoc($columnData)
	 *	@return The value of the sequenceNumber property.
	 *  @see #setSequenceNumber
	 */
	public Integer getSequenceNumber()
	{
		return this.sequenceNumber;
	}	
	
	/**
	 *  Sets a new value to the hierarchyPosition property.
	 *	@param value New value for hierarchyPosition property.
	 *  @see #getHierarchyPosition
	 */
	public void setHierarchyPosition(Integer value)
	{
		this.hierarchyPosition = value;
	}

	/**
	 *  Returns the current value of the hierarchyPosition property.
#renderdoc($columnData)
	 *	@return The value of the hierarchyPosition property.
	 *  @see #setHierarchyPosition
	 */
	public Integer getHierarchyPosition()
	{
		return this.hierarchyPosition;
	}	
	
	/**
	 *  Sets a new value to the hierarchyPercent property.
	 *	@param value New value for hierarchyPercent property.
	 *  @see #getHierarchyPercent
	 */
	public void setHierarchyPercent(Double value)
	{
		this.hierarchyPercent = value;
	}

	/**
	 *  Returns the current value of the hierarchyPercent property.
#renderdoc($columnData)
	 *	@return The value of the hierarchyPercent property.
	 *  @see #setHierarchyPercent
	 */
	public Double getHierarchyPercent()
	{
		return this.hierarchyPercent;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\nschemaId: ");
        buf.append(schemaId);
		buf.append("\nsequenceNumber: ");
        buf.append(sequenceNumber);
		buf.append("\nhierarchyPosition: ");
        buf.append(hierarchyPosition);
		buf.append("\nhierarchyPercent: ");
        buf.append(hierarchyPercent);
        return buf.toString();
    }
}
