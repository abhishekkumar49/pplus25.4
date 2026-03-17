package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the TOBJO table.
**/
public interface TobjoModel 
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
	 *  Sets a new value to the licenseAloa1Code property.  
	 *  @param value New value for licenseAloa1Code property.
	 *  @see #getLicenseAloa1Code
	 */
	public void setLicenseAloa1Code(String value);
	
	/**
	 *  Returns the current value of the licenseAloa1Code property.
	 *  @return The value of the licenseAloa1Code property.
	 *  @see #setLicenseAloa1Code
	 */
	@MetaData (size=3)	
	public String getLicenseAloa1Code();
	
	/**
	 *  Sets a new value to the licenseAloa2Code property.  
	 *  @param value New value for licenseAloa2Code property.
	 *  @see #getLicenseAloa2Code
	 */
	public void setLicenseAloa2Code(String value);
	
	/**
	 *  Returns the current value of the licenseAloa2Code property.
	 *  @return The value of the licenseAloa2Code property.
	 *  @see #setLicenseAloa2Code
	 */
	@MetaData (size=3)	
	public String getLicenseAloa2Code();
	
	/**
	 *  Sets a new value to the licenseAloa3Code property.  
	 *  @param value New value for licenseAloa3Code property.
	 *  @see #getLicenseAloa3Code
	 */
	public void setLicenseAloa3Code(String value);
	
	/**
	 *  Returns the current value of the licenseAloa3Code property.
	 *  @return The value of the licenseAloa3Code property.
	 *  @see #setLicenseAloa3Code
	 */
	@MetaData (size=3)	
	public String getLicenseAloa3Code();
	
	/**
	 *  Sets a new value to the licenseAloa4Code property.  
	 *  @param value New value for licenseAloa4Code property.
	 *  @see #getLicenseAloa4Code
	 */
	public void setLicenseAloa4Code(String value);
	
	/**
	 *  Returns the current value of the licenseAloa4Code property.
	 *  @return The value of the licenseAloa4Code property.
	 *  @see #setLicenseAloa4Code
	 */
	@MetaData (size=3)	
	public String getLicenseAloa4Code();
	
	/**
	 *  Sets a new value to the licenseAloa5Code property.  
	 *  @param value New value for licenseAloa5Code property.
	 *  @see #getLicenseAloa5Code
	 */
	public void setLicenseAloa5Code(String value);
	
	/**
	 *  Returns the current value of the licenseAloa5Code property.
	 *  @return The value of the licenseAloa5Code property.
	 *  @see #setLicenseAloa5Code
	 */
	@MetaData (size=3)	
	public String getLicenseAloa5Code();
	

}
