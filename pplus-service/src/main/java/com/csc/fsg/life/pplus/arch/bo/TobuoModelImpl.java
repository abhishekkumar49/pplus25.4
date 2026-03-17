package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the TOBUO table.
**/
@Alias("TOBUO")
public class TobuoModelImpl 
	extends BaseBusinessObject
	implements TobuoModel
{

	private String companyCode;
	private String variationCode1;
	private String variationCode2;
	private Integer duration;
	private String trxCode;
	private String premiumCategory;
	private Integer occurNumber;
	private Date effectiveDate;
	private String flexCompSchemaType;

	/**
	   Creates a new TobuoModelImpl object.
	**/
	public TobuoModelImpl()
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
	   Creates a new TobuoModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public TobuoModelImpl(TobuoModel model)
	{
		companyCode = model.getCompanyCode();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		duration = model.getDuration();
		trxCode = model.getTrxCode();
		premiumCategory = model.getPremiumCategory();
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
	 *  Sets a new value to the variationCode1 property.
	 *	@param value New value for variationCode1 property.
	 *  @see #getVariationCode1
	 */
	public void setVariationCode1(String value)
	{
		this.variationCode1 = value;
	}

	/**
	 *  Returns the current value of the variationCode1 property.
#renderdoc($columnData)
	 *	@return The value of the variationCode1 property.
	 *  @see #setVariationCode1
	 */
	public String getVariationCode1()
	{
		return this.variationCode1;
	}	
	
	/**
	 *  Sets a new value to the variationCode2 property.
	 *	@param value New value for variationCode2 property.
	 *  @see #getVariationCode2
	 */
	public void setVariationCode2(String value)
	{
		this.variationCode2 = value;
	}

	/**
	 *  Returns the current value of the variationCode2 property.
#renderdoc($columnData)
	 *	@return The value of the variationCode2 property.
	 *  @see #setVariationCode2
	 */
	public String getVariationCode2()
	{
		return this.variationCode2;
	}	
	
	/**
	 *  Sets a new value to the duration property.
	 *	@param value New value for duration property.
	 *  @see #getDuration
	 */
	public void setDuration(Integer value)
	{
		this.duration = value;
	}

	/**
	 *  Returns the current value of the duration property.
#renderdoc($columnData)
	 *	@return The value of the duration property.
	 *  @see #setDuration
	 */
	public Integer getDuration()
	{
		return this.duration;
	}	
	
	/**
	 *  Sets a new value to the trxCode property.
	 *	@param value New value for trxCode property.
	 *  @see #getTrxCode
	 */
	public void setTrxCode(String value)
	{
		this.trxCode = value;
	}

	/**
	 *  Returns the current value of the trxCode property.
#renderdoc($columnData)
	 *	@return The value of the trxCode property.
	 *  @see #setTrxCode
	 */
	public String getTrxCode()
	{
		return this.trxCode;
	}	
	
	/**
	 *  Sets a new value to the premiumCategory property.
	 *	@param value New value for premiumCategory property.
	 *  @see #getPremiumCategory
	 */
	public void setPremiumCategory(String value)
	{
		this.premiumCategory = value;
	}

	/**
	 *  Returns the current value of the premiumCategory property.
#renderdoc($columnData)
	 *	@return The value of the premiumCategory property.
	 *  @see #setPremiumCategory
	 */
	public String getPremiumCategory()
	{
		return this.premiumCategory;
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
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nvariationCode1: ");
        buf.append(variationCode1);
		buf.append("\nvariationCode2: ");
        buf.append(variationCode2);
		buf.append("\nduration: ");
        buf.append(duration);
		buf.append("\ntrxCode: ");
        buf.append(trxCode);
		buf.append("\npremiumCategory: ");
        buf.append(premiumCategory);
		buf.append("\noccurNumber: ");
        buf.append(occurNumber);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\nflexCompSchemaType: ");
        buf.append(flexCompSchemaType);
        return buf.toString();
    }
}
