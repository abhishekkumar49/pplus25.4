package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the ACRS3 table.
**/
@Alias("ACRS3")
public class Acrs3ModelImpl 
	extends BaseBusinessObject
	implements Acrs3Model
{

	private String companyCode;
	private String agentId;
	private String agentProfile;
	private Date terminationDte;
	private Integer sequenceNumber;
	private String productGrouping;
	private String flexCompSchemaType;
	private Integer flexCompSchemaId;

	/**
	   Creates a new Acrs3ModelImpl object.
	**/
	public Acrs3ModelImpl()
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
	   Creates a new Acrs3ModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Acrs3ModelImpl(Acrs3Model model)
	{
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		terminationDte = model.getTerminationDte();
		sequenceNumber = model.getSequenceNumber();
		productGrouping = model.getProductGrouping();
		flexCompSchemaType = model.getFlexCompSchemaType();
		flexCompSchemaId = model.getFlexCompSchemaId();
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
	 *  Sets a new value to the agentId property.
	 *	@param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value)
	{
		this.agentId = value;
	}

	/**
	 *  Returns the current value of the agentId property.
#renderdoc($columnData)
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId()
	{
		return this.agentId;
	}	
	
	/**
	 *  Sets a new value to the agentProfile property.
	 *	@param value New value for agentProfile property.
	 *  @see #getAgentProfile
	 */
	public void setAgentProfile(String value)
	{
		this.agentProfile = value;
	}

	/**
	 *  Returns the current value of the agentProfile property.
#renderdoc($columnData)
	 *	@return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	public String getAgentProfile()
	{
		return this.agentProfile;
	}	
	
	/**
	 *  Sets a new value to the terminationDte property.
	 *	@param value New value for terminationDte property.
	 *  @see #getTerminationDte
	 */
	public void setTerminationDte(Date value)
	{
		this.terminationDte = value;
	}

	/**
	 *  Returns the current value of the terminationDte property.
#renderdoc($columnData)
	 *	@return The value of the terminationDte property.
	 *  @see #setTerminationDte
	 */
	public Date getTerminationDte()
	{
		return this.terminationDte;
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
	 *  Sets a new value to the productGrouping property.
	 *	@param value New value for productGrouping property.
	 *  @see #getProductGrouping
	 */
	public void setProductGrouping(String value)
	{
		this.productGrouping = value;
	}

	/**
	 *  Returns the current value of the productGrouping property.
#renderdoc($columnData)
	 *	@return The value of the productGrouping property.
	 *  @see #setProductGrouping
	 */
	public String getProductGrouping()
	{
		return this.productGrouping;
	}	
	
	/**
	 *  Sets a new value to the flexCompSchemaType property.
	 *	@param value New value for flexCompSchemaType property.
	 *  @see #getFlexCompSchemaType
	 */
	public void setFlexCompSchemaType(String value)
	{
		this.flexCompSchemaType = value;
	}

	/**
	 *  Returns the current value of the flexCompSchemaType property.
#renderdoc($columnData)
	 *	@return The value of the flexCompSchemaType property.
	 *  @see #setFlexCompSchemaType
	 */
	public String getFlexCompSchemaType()
	{
		return this.flexCompSchemaType;
	}	
	
	/**
	 *  Sets a new value to the flexCompSchemaId property.
	 *	@param value New value for flexCompSchemaId property.
	 *  @see #getFlexCompSchemaId
	 */
	public void setFlexCompSchemaId(Integer value)
	{
		this.flexCompSchemaId = value;
	}

	/**
	 *  Returns the current value of the flexCompSchemaId property.
#renderdoc($columnData)
	 *	@return The value of the flexCompSchemaId property.
	 *  @see #setFlexCompSchemaId
	 */
	public Integer getFlexCompSchemaId()
	{
		return this.flexCompSchemaId;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\nagentProfile: ");
        buf.append(agentProfile);
		buf.append("\nterminationDte: ");
        buf.append(terminationDte);
		buf.append("\nsequenceNumber: ");
        buf.append(sequenceNumber);
		buf.append("\nproductGrouping: ");
        buf.append(productGrouping);
		buf.append("\nflexCompSchemaType: ");
        buf.append(flexCompSchemaType);
		buf.append("\nflexCompSchemaId: ");
        buf.append(flexCompSchemaId);
        return buf.toString();
    }
}
