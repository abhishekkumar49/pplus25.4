package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import java.util.List;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications :ENH1146 */

/**'
   Data transfer interface that represents data in the TOBWO table.
**/
public interface TobwoModel 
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
	 *  Sets a new value to the productGrouping property.  
	 *  @param value New value for productGrouping property.
	 *  @see #getProductGrouping
	 */
	public void setProductGrouping(String value);
	
	/**
	 *  Returns the current value of the productGrouping property.
	 *  @return The value of the productGrouping property.
	 *  @see #setProductGrouping
	 */
	@MetaData (size=2)	
	public String getProductGrouping();
	
	/**
	 *  Sets a new value to the schemaGroup property.  
	 *  @param value New value for schemaGroup property.
	 *  @see #getSchemaGroup
	 */
	public void setSchemaGroup(Integer value);
	
	/**
	 *  Returns the current value of the schemaGroup property.
	 *  @return The value of the schemaGroup property.
	 *  @see #setSchemaGroup
	 */
	@MetaData (size=4, avref = "SCHEMA_GROUP")	
	public Integer getSchemaGroup();
	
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
	
	/**
	 * @return the schemaTypes
	 */
	public List<String> getSchemaTypes() ;

	/**
	 * @param schemaTypes the schemaTypes to set
	 */
	public void setSchemaTypes(List<String> schemaTypes);

}
