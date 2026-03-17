package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the TOBTO table.
**/
public interface TobtoModel 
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
	 *  Sets a new value to the contractType property.  
	 *  @param value New value for contractType property.
	 *  @see #getContractType
	 */
	public void setContractType(String value);
	
	/**
	 *  Returns the current value of the contractType property.
	 *  @return The value of the contractType property.
	 *  @see #setContractType
	 */
	@MetaData (size=6)	
	public String getContractType();
	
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
	 *  Sets a new value to the compArrangemnt property.  
	 *  @param value New value for compArrangemnt property.
	 *  @see #getCompArrangemnt
	 */
	public void setCompArrangemnt(String value);
	
	/**
	 *  Returns the current value of the compArrangemnt property.
	 *  @return The value of the compArrangemnt property.
	 *  @see #setCompArrangemnt
	 */
	@MetaData (size=2, avref = "COMP_ARRANGEMENT")	
	public String getCompArrangemnt();
	

}
