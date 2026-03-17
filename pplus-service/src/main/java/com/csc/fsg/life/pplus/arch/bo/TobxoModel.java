package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1261, PPLUS-1509 */ 

/**
   Data transfer interface that represents data in the TOBXO table.
**/
public interface TobxoModel 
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
	 *  Sets a new value to the advancePlanCode property.  
	 *  @param value New value for advancePlanCode property.
	 *  @see #getAdvancePlanCode
	 */
	public void setAdvancePlanCode(String value);
	
	/**
	 *  Returns the current value of the advancePlanCode property.
	 *  @return The value of the advancePlanCode property.
	 *  @see #setAdvancePlanCode
	 */
	@MetaData (size=6)	
	public String getAdvancePlanCode();
	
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
	 *  Sets a new value to the covPlanCode property.  
	 *  @param value New value for covPlanCode property.
	 *  @see #getCovPlanCode
	 */
	public void setCovPlanCode(String value);
	
	/**
	 *  Returns the current value of the covPlanCode property.
	 *  @return The value of the covPlanCode property.
	 *  @see #setCovPlanCode
	 */
	@MetaData (size=6)	
	public String getCovPlanCode();
	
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
	 *  Sets a new value to the termDuration property.  
	 *  @param value New value for termDuration property.
	 *  @see #getTermDuration
	 */
	public void setTermDuration(Integer value);
	
	/**
	 *  Returns the current value of the termDuration property.
	 *  @return The value of the termDuration property.
	 *  @see #setTermDuration
	 */
	@MetaData (size=5)	
	public Integer getTermDuration();
	
	/**
	 *  Sets a new value to the paidToDuration property.  
	 *  @param value New value for paidToDuration property.
	 *  @see #getPaidToDuration
	 */
	public void setPaidToDuration(Integer value);
	
	/**
	 *  Returns the current value of the paidToDuration property.
	 *  @return The value of the paidToDuration property.
	 *  @see #setPaidToDuration
	 */
	@MetaData (size=5)	
	public Integer getPaidToDuration();
	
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
	 *  Sets a new value to the termRecoupRule property.  
	 *  @param value New value for termRecoupRule property.
	 *  @see #getTermRecoupRule
	 */
	public void setTermRecoupRule(String value);
	
	/**
	 *  Returns the current value of the termRecoupRule property.
	 *  @return The value of the termRecoupRule property.
	 *  @see #setTermRecoupRule
	 */
	@MetaData (size=2)	
	public String getTermRecoupRule();
	
	/**
	 *  Sets a new value to the recoupPct property.  
	 *  @param value New value for recoupPct property.
	 *  @see #getRecoupPct
	 */
	public void setRecoupPct(Double value);
	
	/**
	 *  Returns the current value of the recoupPct property.
	 *  @return The value of the recoupPct property.
	 *  @see #setRecoupPct
	 */
	@MetaData (size=11, scale=4)	
	public Double getRecoupPct();
	

}
