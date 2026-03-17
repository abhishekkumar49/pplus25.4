package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the TOBIO table.
**/
public interface TobioModel 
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
	 *  Sets a new value to the stateCode property.  
	 *  @param value New value for stateCode property.
	 *  @see #getStateCode
	 */
	public void setStateCode(String value);
	
	/**
	 *  Returns the current value of the stateCode property.
	 *  @return The value of the stateCode property.
	 *  @see #setStateCode
	 */
	@MetaData (size=3)	
	public String getStateCode();
	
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
	 *  Sets a new value to the planCode property.  
	 *  @param value New value for planCode property.
	 *  @see #getPlanCode
	 */
	public void setPlanCode(String value);
	
	/**
	 *  Returns the current value of the planCode property.
	 *  @return The value of the planCode property.
	 *  @see #setPlanCode
	 */
	@MetaData (size=6)	
	public String getPlanCode();
	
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
	 *  Sets a new value to the appSignedDateVr property.  
	 *  @param value New value for appSignedDateVr property.
	 *  @see #getAppSignedDateVr
	 */
	public void setAppSignedDateVr(String value);
	
	/**
	 *  Returns the current value of the appSignedDateVr property.
	 *  @return The value of the appSignedDateVr property.
	 *  @see #setAppSignedDateVr
	 */
	@MetaData (size=1)	
	public String getAppSignedDateVr();
	
	/**
	 *  Sets a new value to the policyEffDateVr property.  
	 *  @param value New value for policyEffDateVr property.
	 *  @see #getPolicyEffDateVr
	 */
	public void setPolicyEffDateVr(String value);
	
	/**
	 *  Returns the current value of the policyEffDateVr property.
	 *  @return The value of the policyEffDateVr property.
	 *  @see #setPolicyEffDateVr
	 */
	@MetaData (size=1)	
	public String getPolicyEffDateVr();
	
	/**
	 *  Sets a new value to the hoRecvdDateVr property.  
	 *  @param value New value for hoRecvdDateVr property.
	 *  @see #getHoRecvdDateVr
	 */
	public void setHoRecvdDateVr(String value);
	
	/**
	 *  Returns the current value of the hoRecvdDateVr property.
	 *  @return The value of the hoRecvdDateVr property.
	 *  @see #setHoRecvdDateVr
	 */
	@MetaData (size=1)	
	public String getHoRecvdDateVr();
	

}
