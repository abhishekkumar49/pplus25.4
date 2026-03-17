package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the TOBPO table.
**/
public interface TobpoModel 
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
	 *  Sets a new value to the productLine property.  
	 *  @param value New value for productLine property.
	 *  @see #getProductLine
	 */
	public void setProductLine(String value);
	
	/**
	 *  Returns the current value of the productLine property.
	 *  @return The value of the productLine property.
	 *  @see #setProductLine
	 */
	@MetaData (size=2)	
	public String getProductLine();
	
	/**
	 *  Sets a new value to the trainingType property.  
	 *  @param value New value for trainingType property.
	 *  @see #getTrainingType
	 */
	public void setTrainingType(String value);
	
	/**
	 *  Returns the current value of the trainingType property.
	 *  @return The value of the trainingType property.
	 *  @see #setTrainingType
	 */
	@MetaData (size=2)	
	public String getTrainingType();
	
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
	 *  Sets a new value to the coursePointer1 property.  
	 *  @param value New value for coursePointer1 property.
	 *  @see #getCoursePointer1
	 */
	public void setCoursePointer1(String value);
	
	/**
	 *  Returns the current value of the coursePointer1 property.
	 *  @return The value of the coursePointer1 property.
	 *  @see #setCoursePointer1
	 */
	@MetaData (size=3)	
	public String getCoursePointer1();
	
	/**
	 *  Sets a new value to the coursePointer2 property.  
	 *  @param value New value for coursePointer2 property.
	 *  @see #getCoursePointer2
	 */
	public void setCoursePointer2(String value);
	
	/**
	 *  Returns the current value of the coursePointer2 property.
	 *  @return The value of the coursePointer2 property.
	 *  @see #setCoursePointer2
	 */
	@MetaData (size=3)	
	public String getCoursePointer2();
	
	/**
	 *  Sets a new value to the coursePointer3 property.  
	 *  @param value New value for coursePointer3 property.
	 *  @see #getCoursePointer3
	 */
	public void setCoursePointer3(String value);
	
	/**
	 *  Returns the current value of the coursePointer3 property.
	 *  @return The value of the coursePointer3 property.
	 *  @see #setCoursePointer3
	 */
	@MetaData (size=3)	
	public String getCoursePointer3();
	
	/**
	 *  Sets a new value to the coursePointer4 property.  
	 *  @param value New value for coursePointer4 property.
	 *  @see #getCoursePointer4
	 */
	public void setCoursePointer4(String value);
	
	/**
	 *  Returns the current value of the coursePointer4 property.
	 *  @return The value of the coursePointer4 property.
	 *  @see #setCoursePointer4
	 */
	@MetaData (size=3)	
	public String getCoursePointer4();
	
	/**
	 *  Sets a new value to the coursePointer5 property.  
	 *  @param value New value for coursePointer5 property.
	 *  @see #getCoursePointer5
	 */
	public void setCoursePointer5(String value);
	
	/**
	 *  Returns the current value of the coursePointer5 property.
	 *  @return The value of the coursePointer5 property.
	 *  @see #setCoursePointer5
	 */
	@MetaData (size=3)	
	public String getCoursePointer5();
	

}
