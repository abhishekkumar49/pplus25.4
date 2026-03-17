package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the TOBGO table.
**/
public interface TobgoModel 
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
	 *  Sets a new value to the tableSubset property.  
	 *  @param value New value for tableSubset property.
	 *  @see #getTableSubset
	 */
	public void setTableSubset(String value);
	
	/**
	 *  Returns the current value of the tableSubset property.
	 *  @return The value of the tableSubset property.
	 *  @see #setTableSubset
	 */
	@MetaData (size=3)	
	public String getTableSubset();
	
	/**
	 * @return Current value of property <em>tableSubsetList</em>.
	 */
	public List<String> getTableSubsetList();
	
	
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
	 *  Sets a new value to the productTraining1 property.  
	 *  @param value New value for productTraining1 property.
	 *  @see #getProductTraining1
	 */
	public void setProductTraining1(String value);
	
	/**
	 *  Returns the current value of the productTraining1 property.
	 *  @return The value of the productTraining1 property.
	 *  @see #setProductTraining1
	 */
	@MetaData (size=6)	
	public String getProductTraining1();
	
	/**
	 *  Sets a new value to the courseHours1 property.  
	 *  @param value New value for courseHours1 property.
	 *  @see #getCourseHours1
	 */
	public void setCourseHours1(Integer value);
	
	/**
	 *  Returns the current value of the courseHours1 property.
	 *  @return The value of the courseHours1 property.
	 *  @see #setCourseHours1
	 */
	@MetaData (size=5)	
	public Integer getCourseHours1();
	
	/**
	 *  Sets a new value to the productTraining2 property.  
	 *  @param value New value for productTraining2 property.
	 *  @see #getProductTraining2
	 */
	public void setProductTraining2(String value);
	
	/**
	 *  Returns the current value of the productTraining2 property.
	 *  @return The value of the productTraining2 property.
	 *  @see #setProductTraining2
	 */
	@MetaData (size=6)	
	public String getProductTraining2();
	
	/**
	 *  Sets a new value to the courseHours2 property.  
	 *  @param value New value for courseHours2 property.
	 *  @see #getCourseHours2
	 */
	public void setCourseHours2(Integer value);
	
	/**
	 *  Returns the current value of the courseHours2 property.
	 *  @return The value of the courseHours2 property.
	 *  @see #setCourseHours2
	 */
	@MetaData (size=5)	
	public Integer getCourseHours2();
	
	/**
	 *  Sets a new value to the productTraining3 property.  
	 *  @param value New value for productTraining3 property.
	 *  @see #getProductTraining3
	 */
	public void setProductTraining3(String value);
	
	/**
	 *  Returns the current value of the productTraining3 property.
	 *  @return The value of the productTraining3 property.
	 *  @see #setProductTraining3
	 */
	@MetaData (size=6)	
	public String getProductTraining3();
	
	/**
	 *  Sets a new value to the courseHours3 property.  
	 *  @param value New value for courseHours3 property.
	 *  @see #getCourseHours3
	 */
	public void setCourseHours3(Integer value);
	
	/**
	 *  Returns the current value of the courseHours3 property.
	 *  @return The value of the courseHours3 property.
	 *  @see #setCourseHours3
	 */
	@MetaData (size=5)	
	public Integer getCourseHours3();
	
	/**
	 *  Sets a new value to the productTraining4 property.  
	 *  @param value New value for productTraining4 property.
	 *  @see #getProductTraining4
	 */
	public void setProductTraining4(String value);
	
	/**
	 *  Returns the current value of the productTraining4 property.
	 *  @return The value of the productTraining4 property.
	 *  @see #setProductTraining4
	 */
	@MetaData (size=6)	
	public String getProductTraining4();
	
	/**
	 *  Sets a new value to the courseHours4 property.  
	 *  @param value New value for courseHours4 property.
	 *  @see #getCourseHours4
	 */
	public void setCourseHours4(Integer value);
	
	/**
	 *  Returns the current value of the courseHours4 property.
	 *  @return The value of the courseHours4 property.
	 *  @see #setCourseHours4
	 */
	@MetaData (size=5)	
	public Integer getCourseHours4();
	
	/**
	 *  Sets a new value to the productTraining5 property.  
	 *  @param value New value for productTraining5 property.
	 *  @see #getProductTraining5
	 */
	public void setProductTraining5(String value);
	
	/**
	 *  Returns the current value of the productTraining5 property.
	 *  @return The value of the productTraining5 property.
	 *  @see #setProductTraining5
	 */
	@MetaData (size=6)	
	public String getProductTraining5();
	
	/**
	 *  Sets a new value to the courseHours5 property.  
	 *  @param value New value for courseHours5 property.
	 *  @see #getCourseHours5
	 */
	public void setCourseHours5(Integer value);
	
	/**
	 *  Returns the current value of the courseHours5 property.
	 *  @return The value of the courseHours5 property.
	 *  @see #setCourseHours5
	 */
	@MetaData (size=5)	
	public Integer getCourseHours5();
	

}
