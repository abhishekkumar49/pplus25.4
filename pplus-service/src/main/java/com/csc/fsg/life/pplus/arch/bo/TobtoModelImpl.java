package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the TOBTO table.
**/
@Alias("TOBTO")
public class TobtoModelImpl 
	extends BaseBusinessObject
	implements TobtoModel
{

	private String companyCode;
	private String contractType;
	private Date effectiveDate;
	private String compArrangemnt;

	/**
	   Creates a new TobtoModelImpl object.
	**/
	public TobtoModelImpl()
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
	   Creates a new TobtoModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public TobtoModelImpl(TobtoModel model)
	{
		companyCode = model.getCompanyCode();
		contractType = model.getContractType();
		effectiveDate = model.getEffectiveDate();
		compArrangemnt = model.getCompArrangemnt();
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
	 *  Sets a new value to the contractType property.
	 *	@param value New value for contractType property.
	 *  @see #getContractType
	 */
	public void setContractType(String value)
	{
		this.contractType = value;
	}

	/**
	 *  Returns the current value of the contractType property.
#renderdoc($columnData)
	 *	@return The value of the contractType property.
	 *  @see #setContractType
	 */
	public String getContractType()
	{
		return this.contractType;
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
	 *  Sets a new value to the compArrangemnt property.
	 *	@param value New value for compArrangemnt property.
	 *  @see #getCompArrangemnt
	 */
	public void setCompArrangemnt(String value)
	{
		this.compArrangemnt = value;
	}

	/**
	 *  Returns the current value of the compArrangemnt property.
#renderdoc($columnData)
	 *	@return The value of the compArrangemnt property.
	 *  @see #setCompArrangemnt
	 */
	public String getCompArrangemnt()
	{
		return this.compArrangemnt;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\ncontractType: ");
        buf.append(contractType);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\ncompArrangemnt: ");
        buf.append(compArrangemnt);
        return buf.toString();
    }
}
