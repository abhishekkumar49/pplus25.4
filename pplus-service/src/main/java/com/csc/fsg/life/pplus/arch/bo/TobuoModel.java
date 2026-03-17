package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the TOBUO table.
**/
public interface TobuoModel 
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
	 *  Sets a new value to the trxCode property.  
	 *  @param value New value for trxCode property.
	 *  @see #getTrxCode
	 */
	public void setTrxCode(String value);
	
	/**
	 *  Returns the current value of the trxCode property.
	 *  @return The value of the trxCode property.
	 *  @see #setTrxCode
	 */
	@MetaData (size=4)	
	public String getTrxCode();
	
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
	@MetaData (size=1, avref = "PREMIUM_CATEGORY")	
	public String getPremiumCategory();
	
	/**
	 *  Sets a new value to the occurNumber property.  
	 *  @param value New value for occurNumber property.
	 *  @see #getOccurNumber
	 */
	public void setOccurNumber(Integer value);
	
	/**
	 *  Returns the current value of the occurNumber property.
	 *  @return The value of the occurNumber property.
	 *  @see #setOccurNumber
	 */
	@MetaData (size=4)	
	public Integer getOccurNumber();
	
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
	 *  Sets a new value to the flexCompSchemaType property.  
	 *  @param value New value for flexCompSchemaType property.
	 *  @see #getFlexCompSchemaType
	 */
	public void setFlexCompSchemaType(String value);
	
	/**
	 *  Returns the current value of the flexCompSchemaType property.
	 *  @return The value of the flexCompSchemaType property.
	 *  @see #setFlexCompSchemaType
	 */
	@MetaData (size=2, avref = "SCHEMA_TYPE")	
	public String getFlexCompSchemaType();
	

}
