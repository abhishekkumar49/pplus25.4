package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the TOBJO table.
**/
@Alias("TOBJO")
public class TobjoModelImpl 
	extends BusinessRuleModelImpl
	implements TobjoModel
{

	private String companyCode;
	private String stateCode;
	private String variationCode1;
	private String variationCode2;
	private String planCode;
	private Date effectiveDate;
	private String licenseAloa1Code;
	private String licenseAloa2Code;
	private String licenseAloa3Code;
	private String licenseAloa4Code;
	private String licenseAloa5Code;

	/**
	   Creates a new TobjoModelImpl object.
	**/
	public TobjoModelImpl()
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
	   Creates a new TobjoModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public TobjoModelImpl(TobjoModel model)
	{
		companyCode = model.getCompanyCode();
		stateCode = model.getStateCode();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		planCode = model.getPlanCode();
		effectiveDate = model.getEffectiveDate();
		licenseAloa1Code = model.getLicenseAloa1Code();
		licenseAloa2Code = model.getLicenseAloa2Code();
		licenseAloa3Code = model.getLicenseAloa3Code();
		licenseAloa4Code = model.getLicenseAloa4Code();
		licenseAloa5Code = model.getLicenseAloa5Code();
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
	 *  Sets a new value to the stateCode property.
	 *	@param value New value for stateCode property.
	 *  @see #getStateCode
	 */
	public void setStateCode(String value)
	{
		this.stateCode = value;
	}

	/**
	 *  Returns the current value of the stateCode property.
#renderdoc($columnData)
	 *	@return The value of the stateCode property.
	 *  @see #setStateCode
	 */
	public String getStateCode()
	{
		return this.stateCode;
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
	 *  Sets a new value to the planCode property.
	 *	@param value New value for planCode property.
	 *  @see #getPlanCode
	 */
	public void setPlanCode(String value)
	{
		this.planCode = value;
	}

	/**
	 *  Returns the current value of the planCode property.
#renderdoc($columnData)
	 *	@return The value of the planCode property.
	 *  @see #setPlanCode
	 */
	public String getPlanCode()
	{
		return this.planCode;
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
	 *  Sets a new value to the licenseAloa1Code property.
	 *	@param value New value for licenseAloa1Code property.
	 *  @see #getLicenseAloa1Code
	 */
	public void setLicenseAloa1Code(String value)
	{
		this.licenseAloa1Code = value;
	}

	/**
	 *  Returns the current value of the licenseAloa1Code property.
#renderdoc($columnData)
	 *	@return The value of the licenseAloa1Code property.
	 *  @see #setLicenseAloa1Code
	 */
	public String getLicenseAloa1Code()
	{
		return this.licenseAloa1Code;
	}	
	
	/**
	 *  Sets a new value to the licenseAloa2Code property.
	 *	@param value New value for licenseAloa2Code property.
	 *  @see #getLicenseAloa2Code
	 */
	public void setLicenseAloa2Code(String value)
	{
		this.licenseAloa2Code = value;
	}

	/**
	 *  Returns the current value of the licenseAloa2Code property.
#renderdoc($columnData)
	 *	@return The value of the licenseAloa2Code property.
	 *  @see #setLicenseAloa2Code
	 */
	public String getLicenseAloa2Code()
	{
		return this.licenseAloa2Code;
	}	
	
	/**
	 *  Sets a new value to the licenseAloa3Code property.
	 *	@param value New value for licenseAloa3Code property.
	 *  @see #getLicenseAloa3Code
	 */
	public void setLicenseAloa3Code(String value)
	{
		this.licenseAloa3Code = value;
	}

	/**
	 *  Returns the current value of the licenseAloa3Code property.
#renderdoc($columnData)
	 *	@return The value of the licenseAloa3Code property.
	 *  @see #setLicenseAloa3Code
	 */
	public String getLicenseAloa3Code()
	{
		return this.licenseAloa3Code;
	}	
	
	/**
	 *  Sets a new value to the licenseAloa4Code property.
	 *	@param value New value for licenseAloa4Code property.
	 *  @see #getLicenseAloa4Code
	 */
	public void setLicenseAloa4Code(String value)
	{
		this.licenseAloa4Code = value;
	}

	/**
	 *  Returns the current value of the licenseAloa4Code property.
#renderdoc($columnData)
	 *	@return The value of the licenseAloa4Code property.
	 *  @see #setLicenseAloa4Code
	 */
	public String getLicenseAloa4Code()
	{
		return this.licenseAloa4Code;
	}	
	
	/**
	 *  Sets a new value to the licenseAloa5Code property.
	 *	@param value New value for licenseAloa5Code property.
	 *  @see #getLicenseAloa5Code
	 */
	public void setLicenseAloa5Code(String value)
	{
		this.licenseAloa5Code = value;
	}

	/**
	 *  Returns the current value of the licenseAloa5Code property.
#renderdoc($columnData)
	 *	@return The value of the licenseAloa5Code property.
	 *  @see #setLicenseAloa5Code
	 */
	public String getLicenseAloa5Code()
	{
		return this.licenseAloa5Code;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nstateCode: ");
        buf.append(stateCode);
		buf.append("\nvariationCode1: ");
        buf.append(variationCode1);
		buf.append("\nvariationCode2: ");
        buf.append(variationCode2);
		buf.append("\nplanCode: ");
        buf.append(planCode);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\nlicenseAloa1Code: ");
        buf.append(licenseAloa1Code);
		buf.append("\nlicenseAloa2Code: ");
        buf.append(licenseAloa2Code);
		buf.append("\nlicenseAloa3Code: ");
        buf.append(licenseAloa3Code);
		buf.append("\nlicenseAloa4Code: ");
        buf.append(licenseAloa4Code);
		buf.append("\nlicenseAloa5Code: ");
        buf.append(licenseAloa5Code);
        return buf.toString();
    }
}
