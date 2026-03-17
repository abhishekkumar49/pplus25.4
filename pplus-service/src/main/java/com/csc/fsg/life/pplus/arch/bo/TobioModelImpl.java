package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the TOBIO table.
**/
@Alias("TOBIO")
public class TobioModelImpl 
	extends BusinessRuleModelImpl
	implements TobioModel
{

	private String companyCode;
	private String stateCode;
	private String variationCode1;
	private String variationCode2;
	private String planCode;
	private Date effectiveDate;
	private String appSignedDateVr;
	private String policyEffDateVr;
	private String hoRecvdDateVr;

	/**
	   Creates a new TobioModelImpl object.
	**/
	public TobioModelImpl()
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
	   Creates a new TobioModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public TobioModelImpl(TobioModel model)
	{
		companyCode = model.getCompanyCode();
		stateCode = model.getStateCode();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		planCode = model.getPlanCode();
		effectiveDate = model.getEffectiveDate();
		appSignedDateVr = model.getAppSignedDateVr();
		policyEffDateVr = model.getPolicyEffDateVr();
		hoRecvdDateVr = model.getHoRecvdDateVr();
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
	 *  Sets a new value to the appSignedDateVr property.
	 *	@param value New value for appSignedDateVr property.
	 *  @see #getAppSignedDateVr
	 */
	public void setAppSignedDateVr(String value)
	{
		this.appSignedDateVr = value;
	}

	/**
	 *  Returns the current value of the appSignedDateVr property.
#renderdoc($columnData)
	 *	@return The value of the appSignedDateVr property.
	 *  @see #setAppSignedDateVr
	 */
	public String getAppSignedDateVr()
	{
		return this.appSignedDateVr;
	}	
	
	/**
	 *  Sets a new value to the policyEffDateVr property.
	 *	@param value New value for policyEffDateVr property.
	 *  @see #getPolicyEffDateVr
	 */
	public void setPolicyEffDateVr(String value)
	{
		this.policyEffDateVr = value;
	}

	/**
	 *  Returns the current value of the policyEffDateVr property.
#renderdoc($columnData)
	 *	@return The value of the policyEffDateVr property.
	 *  @see #setPolicyEffDateVr
	 */
	public String getPolicyEffDateVr()
	{
		return this.policyEffDateVr;
	}	
	
	/**
	 *  Sets a new value to the hoRecvdDateVr property.
	 *	@param value New value for hoRecvdDateVr property.
	 *  @see #getHoRecvdDateVr
	 */
	public void setHoRecvdDateVr(String value)
	{
		this.hoRecvdDateVr = value;
	}

	/**
	 *  Returns the current value of the hoRecvdDateVr property.
#renderdoc($columnData)
	 *	@return The value of the hoRecvdDateVr property.
	 *  @see #setHoRecvdDateVr
	 */
	public String getHoRecvdDateVr()
	{
		return this.hoRecvdDateVr;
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
		buf.append("\nappSignedDateVr: ");
        buf.append(appSignedDateVr);
		buf.append("\npolicyEffDateVr: ");
        buf.append(policyEffDateVr);
		buf.append("\nhoRecvdDateVr: ");
        buf.append(hoRecvdDateVr);
        return buf.toString();
    }
}
