package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the TOBQO table.
**/
public interface TobqoModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCode property.  
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the companyCode property.
	 *  @return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	@MetaData (size=3)	
	public String getCompanyCode();
	
	/**
	 *  Sets a new value to the variationCode1 property.  
	 *  @param value New value for variationCode1 property.
	 *  @see #getVariationCode1
	 */
	public void setVariationCode1(String value);
	
	/**
	 *  Returns the current value of the variationCode1 property.
	 *  @return The value of the variationCode1 property.
	 *  @see #setVariationCode1
	 */
	@MetaData (size=1)	
	public String getVariationCode1();
	
	/**
	 *  Sets a new value to the variationCode2 property.  
	 *  @param value New value for variationCode2 property.
	 *  @see #getVariationCode2
	 */
	public void setVariationCode2(String value);
	
	/**
	 *  Returns the current value of the variationCode2 property.
	 *  @return The value of the variationCode2 property.
	 *  @see #setVariationCode2
	 */
	@MetaData (size=1)	
	public String getVariationCode2();
	
	/**
	 *  Sets a new value to the trxType property.  
	 *  @param value New value for trxType property.
	 *  @see #getTrxType
	 */
	public void setTrxType(String value);
	
	/**
	 *  Returns the current value of the trxType property.
	 *  @return The value of the trxType property.
	 *  @see #setTrxType
	 */
	@MetaData (size=4)	
	public String getTrxType();
	
	/**
	 *  Sets a new value to the payCode property.  
	 *  @param value New value for payCode property.
	 *  @see #getPayCode
	 */
	public void setPayCode(String value);
	
	/**
	 *  Returns the current value of the payCode property.
	 *  @return The value of the payCode property.
	 *  @see #setPayCode
	 */
	@MetaData (size=4)	
	public String getPayCode();
	
	/**
	 *  Sets a new value to the duration property.  
	 *  @param value New value for duration property.
	 *  @see #getDuration
	 */
	public void setDuration(Integer value);
	
	/**
	 *  Returns the current value of the duration property.
	 *  @return The value of the duration property.
	 *  @see #setDuration
	 */
	@MetaData (size=4)	
	public Integer getDuration();
	
	/**
	 *  Sets a new value to the agentRoleCode property.  
	 *  @param value New value for agentRoleCode property.
	 *  @see #getAgentRoleCode
	 */
	public void setAgentRoleCode(String value);
	
	/**
	 *  Returns the current value of the agentRoleCode property.
	 *  @return The value of the agentRoleCode property.
	 *  @see #setAgentRoleCode
	 */
	@MetaData (size=2)	
	public String getAgentRoleCode();
	
	/**
	 *  Sets a new value to the levelIndicator property.  
	 *  @param value New value for levelIndicator property.
	 *  @see #getLevelIndicator
	 */
	public void setLevelIndicator(Integer value);
	
	/**
	 *  Returns the current value of the levelIndicator property.
	 *  @return The value of the levelIndicator property.
	 *  @see #setLevelIndicator
	 */
	@MetaData (size=4)	
	public Integer getLevelIndicator();
	
	/**
	 *  Sets a new value to the premiumCategory property.  
	 *  @param value New value for premiumCategory property.
	 *  @see #getPremiumCategory
	 */
	public void setPremiumCategory(String value);
	
	/**
	 *  Returns the current value of the premiumCategory property.
	 *  @return The value of the premiumCategory property.
	 *  @see #setPremiumCategory
	 */
	@MetaData (size=1)	
	public String getPremiumCategory();
	
	/**
	 *  Sets a new value to the effectiveDate property.  
	 *  @param value New value for effectiveDate property.
	 *  @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value);
	
	/**
	 *  Returns the current value of the effectiveDate property.
	 *  @return The value of the effectiveDate property.
	 *  @see #setEffectiveDate
	 */
	public Date getEffectiveDate();
	
	/**
	 *  Sets a new value to the userArea property.  
	 *  @param value New value for userArea property.
	 *  @see #getUserArea
	 */
	public void setUserArea(String value);
	
	/**
	 *  Returns the current value of the userArea property.
	 *  @return The value of the userArea property.
	 *  @see #setUserArea
	 */
	@MetaData (size=8)	
	public String getUserArea();
	
	/**
	 *  Sets a new value to the detailCompElemnt property.  
	 *  @param value New value for detailCompElemnt property.
	 *  @see #getDetailCompElemnt
	 */
	public void setDetailCompElemnt(String value);
	
	/**
	 *  Returns the current value of the detailCompElemnt property.
	 *  @return The value of the detailCompElemnt property.
	 *  @see #setDetailCompElemnt
	 */
	@MetaData (size=6)	
	public String getDetailCompElemnt();
	

}
