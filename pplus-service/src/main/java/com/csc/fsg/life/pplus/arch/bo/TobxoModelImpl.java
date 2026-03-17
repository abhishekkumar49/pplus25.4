package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1261, PPLUS-1509, T0199 */ 

/**
   Data transfer class that represents data in the TOBXO table.
**/
@Alias("TOBXO")
public class TobxoModelImpl 
	extends BusinessRuleModelImpl
	implements TobxoModel
{

	private String companyCode;
	private String variationCode1;
	private String variationCode2;
	private String advancePlanCode;
	private Date effectiveDate;
	private String covPlanCode;
	private String trxType;
	private Integer termDuration;
	private Integer paidToDuration;
	private String userArea;
	private String termRecoupRule;
	private Double recoupPct;

	/**
	   Creates a new TobxoModelImpl object.
	**/
	public TobxoModelImpl()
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
	   Creates a new TobxoModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public TobxoModelImpl(TobxoModel model)
	{
		companyCode = model.getCompanyCode();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		advancePlanCode = model.getAdvancePlanCode();
		effectiveDate = model.getEffectiveDate();
		covPlanCode = model.getCovPlanCode();
		trxType = model.getTrxType();
		termDuration = model.getTermDuration();
		paidToDuration = model.getPaidToDuration();
		userArea = model.getUserArea();
		termRecoupRule = model.getTermRecoupRule();
		recoupPct = model.getRecoupPct();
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
	 *  Sets a new value to the advancePlanCode property.
	 *	@param value New value for advancePlanCode property.
	 *  @see #getAdvancePlanCode
	 */
	public void setAdvancePlanCode(String value)
	{
		this.advancePlanCode = value;
	}

	/**
	 *  Returns the current value of the advancePlanCode property.
#renderdoc($columnData)
	 *	@return The value of the advancePlanCode property.
	 *  @see #setAdvancePlanCode
	 */
	public String getAdvancePlanCode()
	{
		return this.advancePlanCode;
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
	 *  Sets a new value to the covPlanCode property.
	 *	@param value New value for covPlanCode property.
	 *  @see #getCovPlanCode
	 */
	public void setCovPlanCode(String value)
	{
		this.covPlanCode = value;
	}

	/**
	 *  Returns the current value of the covPlanCode property.
#renderdoc($columnData)
	 *	@return The value of the covPlanCode property.
	 *  @see #setCovPlanCode
	 */
	public String getCovPlanCode()
	{
		return this.covPlanCode;
	}	
	
	/**
	 *  Sets a new value to the trxType property.
	 *	@param value New value for trxType property.
	 *  @see #getTrxType
	 */
	public void setTrxType(String value)
	{
		this.trxType = value;
	}

	/**
	 *  Returns the current value of the trxType property.
#renderdoc($columnData)
	 *	@return The value of the trxType property.
	 *  @see #setTrxType
	 */
	public String getTrxType()
	{
		return this.trxType;
	}	
	
	/**
	 *  Sets a new value to the termDuration property.
	 *	@param value New value for termDuration property.
	 *  @see #getTermDuration
	 */
	public void setTermDuration(Integer value)
	{
		this.termDuration = value;
	}

	/**
	 *  Returns the current value of the termDuration property.
#renderdoc($columnData)
	 *	@return The value of the termDuration property.
	 *  @see #setTermDuration
	 */
	public Integer getTermDuration()
	{
		return this.termDuration;
	}	
	
	/**
	 *  Sets a new value to the paidToDuration property.
	 *	@param value New value for paidToDuration property.
	 *  @see #getPaidToDuration
	 */
	public void setPaidToDuration(Integer value)
	{
		this.paidToDuration = value;
	}

	/**
	 *  Returns the current value of the paidToDuration property.
#renderdoc($columnData)
	 *	@return The value of the paidToDuration property.
	 *  @see #setPaidToDuration
	 */
	public Integer getPaidToDuration()
	{
		return this.paidToDuration;
	}	
	
	/**
	 *  Sets a new value to the userArea property.
	 *	@param value New value for userArea property.
	 *  @see #getUserArea
	 */
	public void setUserArea(String value)
	{
		this.userArea = value;
	}

	/**
	 *  Returns the current value of the userArea property.
#renderdoc($columnData)
	 *	@return The value of the userArea property.
	 *  @see #setUserArea
	 */
	public String getUserArea()
	{
		return this.userArea;
	}	
	
	/**
	 *  Sets a new value to the termRecoupRule property.
	 *	@param value New value for termRecoupRule property.
	 *  @see #getTermRecoupRule
	 */
	public void setTermRecoupRule(String value)
	{
		this.termRecoupRule = value;
	}

	/**
	 *  Returns the current value of the termRecoupRule property.
#renderdoc($columnData)
	 *	@return The value of the termRecoupRule property.
	 *  @see #setTermRecoupRule
	 */
	public String getTermRecoupRule()
	{
		return this.termRecoupRule;
	}	
	
	/**
	 *  Sets a new value to the recoupPct property.
	 *	@param value New value for recoupPct property.
	 *  @see #getRecoupPct
	 */
	public void setRecoupPct(Double value)
	{
		this.recoupPct = value;
	}

	/**
	 *  Returns the current value of the recoupPct property.
#renderdoc($columnData)
	 *	@return The value of the recoupPct property.
	 *  @see #setRecoupPct
	 */
	public Double getRecoupPct()
	{
		return this.recoupPct;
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
		buf.append("\nadvancePlanCode: ");
        buf.append(advancePlanCode);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\ncovPlanCode: ");
        buf.append(covPlanCode);
		buf.append("\ntrxType: ");
        buf.append(trxType);
		buf.append("\ntermDuration: ");
        buf.append(termDuration);
		buf.append("\npaidToDuration: ");
        buf.append(paidToDuration);
		buf.append("\nuserArea: ");
        buf.append(userArea);
		buf.append("\ntermRecoupRule: ");
        buf.append(termRecoupRule);
        buf.append("\nrecoupPct: ");
        buf.append(recoupPct);
        return buf.toString();
    }
}
