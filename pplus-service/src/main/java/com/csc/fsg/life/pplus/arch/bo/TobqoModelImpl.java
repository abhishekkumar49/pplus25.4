package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the TOBQO table.
**/
@Alias("TOBQO")
public class TobqoModelImpl 
	extends BusinessRuleModelImpl
	implements TobqoModel
{

	private String companyCode;
	private String variationCode1;
	private String variationCode2;
	private String trxType;
	private String payCode;
	private Integer duration;
	private String agentRoleCode;
	private Integer levelIndicator;
	private String premiumCategory;
	private Date effectiveDate;
	private String userArea;
	private String detailCompElemnt;

	/**
	   Creates a new TobqoModelImpl object.
	**/
	public TobqoModelImpl()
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
	   Creates a new TobqoModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public TobqoModelImpl(TobqoModel model)
	{
		companyCode = model.getCompanyCode();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		trxType = model.getTrxType();
		payCode = model.getPayCode();
		duration = model.getDuration();
		agentRoleCode = model.getAgentRoleCode();
		levelIndicator = model.getLevelIndicator();
		premiumCategory = model.getPremiumCategory();
		effectiveDate = model.getEffectiveDate();
		userArea = model.getUserArea();
		detailCompElemnt = model.getDetailCompElemnt();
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
	 *  Sets a new value to the payCode property.
	 *	@param value New value for payCode property.
	 *  @see #getPayCode
	 */
	public void setPayCode(String value)
	{
		this.payCode = value;
	}

	/**
	 *  Returns the current value of the payCode property.
#renderdoc($columnData)
	 *	@return The value of the payCode property.
	 *  @see #setPayCode
	 */
	public String getPayCode()
	{
		return this.payCode;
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
	 *  Sets a new value to the agentRoleCode property.
	 *	@param value New value for agentRoleCode property.
	 *  @see #getAgentRoleCode
	 */
	public void setAgentRoleCode(String value)
	{
		this.agentRoleCode = value;
	}

	/**
	 *  Returns the current value of the agentRoleCode property.
#renderdoc($columnData)
	 *	@return The value of the agentRoleCode property.
	 *  @see #setAgentRoleCode
	 */
	public String getAgentRoleCode()
	{
		return this.agentRoleCode;
	}	
	
	/**
	 *  Sets a new value to the levelIndicator property.
	 *	@param value New value for levelIndicator property.
	 *  @see #getLevelIndicator
	 */
	public void setLevelIndicator(Integer value)
	{
		this.levelIndicator = value;
	}

	/**
	 *  Returns the current value of the levelIndicator property.
#renderdoc($columnData)
	 *	@return The value of the levelIndicator property.
	 *  @see #setLevelIndicator
	 */
	public Integer getLevelIndicator()
	{
		return this.levelIndicator;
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
	 *  Sets a new value to the detailCompElemnt property.
	 *	@param value New value for detailCompElemnt property.
	 *  @see #getDetailCompElemnt
	 */
	public void setDetailCompElemnt(String value)
	{
		this.detailCompElemnt = value;
	}

	/**
	 *  Returns the current value of the detailCompElemnt property.
#renderdoc($columnData)
	 *	@return The value of the detailCompElemnt property.
	 *  @see #setDetailCompElemnt
	 */
	public String getDetailCompElemnt()
	{
		return this.detailCompElemnt;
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
		buf.append("\ntrxType: ");
        buf.append(trxType);
		buf.append("\npayCode: ");
        buf.append(payCode);
		buf.append("\nduration: ");
        buf.append(duration);
		buf.append("\nagentRoleCode: ");
        buf.append(agentRoleCode);
		buf.append("\nlevelIndicator: ");
        buf.append(levelIndicator);
		buf.append("\npremiumCategory: ");
        buf.append(premiumCategory);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\nuserArea: ");
        buf.append(userArea);
		buf.append("\ndetailCompElemnt: ");
        buf.append(detailCompElemnt);
        return buf.toString();
    }
}
