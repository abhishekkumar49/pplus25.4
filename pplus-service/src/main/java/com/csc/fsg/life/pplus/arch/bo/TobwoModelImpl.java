package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications :ENH1146, T0199 */

/**
   Data transfer class that represents data in the TOBWO table.
**/
@Alias("TOBWO")
public class TobwoModelImpl extends BaseBusinessObject implements TobwoModel
{
	private String companyCode;
	private String productGrouping;
	private Integer schemaGroup;
	private Integer occurNumber;
	private Date effectiveDate;
	private String flexCompSchemaType;
	private List<String> schemaTypes;

	/**
	   Creates a new TobwoModelImpl object.
	**/
	public TobwoModelImpl()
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
	   Creates a new TobwoModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public TobwoModelImpl(TobwoModel model)
	{
		companyCode = model.getCompanyCode();
		productGrouping = model.getProductGrouping();
		schemaGroup = model.getSchemaGroup();
		occurNumber = model.getOccurNumber();
		effectiveDate = model.getEffectiveDate();
		flexCompSchemaType = model.getFlexCompSchemaType();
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
	 *  Sets a new value to the schemaGroup property.
	 *	@param value New value for schemaGroup property.
	 *  @see #getSchemaGroup
	 */
	public void setSchemaGroup(Integer value)
	{
		this.schemaGroup = value;
	}

	/**
	 *  Returns the current value of the schemaGroup property.
#renderdoc($columnData)
	 *	@return The value of the schemaGroup property.
	 *  @see #setSchemaGroup
	 */
	public Integer getSchemaGroup()
	{
		return this.schemaGroup;
	}	
	
	/**
	 *  Sets a new value to the occurNumber property.
	 *	@param value New value for occurNumber property.
	 *  @see #getOccurNumber
	 */
	public void setOccurNumber(Integer value)
	{
		this.occurNumber = value;
	}

	/**
	 *  Returns the current value of the occurNumber property.
#renderdoc($columnData)
	 *	@return The value of the occurNumber property.
	 *  @see #setOccurNumber
	 */
	public Integer getOccurNumber()
	{
		return this.occurNumber;
	}	
	
	/**
	 *  Sets a new value to the effectiveDate property.
	 *	@param value New value for effectiveDate property.
	 *  @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value)
	{
		this.effectiveDate = value;
	}

	/**
	 *  Returns the current value of the effectiveDate property.
#renderdoc($columnData)
	 *	@return The value of the effectiveDate property.
	 *  @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return this.effectiveDate;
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
	 * @return the schemaTypes
	 */
	public List<String> getSchemaTypes() 
	{
		return schemaTypes;
	}

	/**
	 * @param schemaTypes the schemaTypes to set
	 */
	public void setSchemaTypes(List<String> schemaTypes) 
	{
		this.schemaTypes = schemaTypes;
	}

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nproductGrouping: ");
        buf.append(productGrouping);
		buf.append("\nschemaGroup: ");
        buf.append(schemaGroup);
		buf.append("\noccurNumber: ");
        buf.append(occurNumber);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\nflexCompSchemaType: ");
        buf.append(flexCompSchemaType);
        return buf.toString();
    }
}
