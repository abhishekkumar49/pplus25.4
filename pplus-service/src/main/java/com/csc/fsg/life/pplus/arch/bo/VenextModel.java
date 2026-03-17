package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;
/* Modifications: ENH1247 */

/**'
   Data transfer interface that represents data in the VENEXT table.
**/
public interface VenextModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the vendorId property.  
	 *  @param value New value for vendorId property.
	 *  @see #getVendorId
	 */
	public void setVendorId(String value);
	
	/**
	 *  Returns the current value of the vendorId property.
	 *  @return The value of the vendorId property.
	 *  @see #setVendorId
	 */
	@MetaData (size=2, avref="Vendor") 	
	public String getVendorId();
	
	/**
	 *  Sets a new value to the extractType property.  
	 *  @param value New value for extractType property.
	 *  @see #getExtractType
	 */
	public void setExtractType(String value);
	
	/**
	 *  Returns the current value of the extractType property.
	 *  @return The value of the extractType property.
	 *  @see #setExtractType
	 */
	@MetaData (size=2, avref="ExtractType") 	
	public String getExtractType();
	
	/**
	 *  Sets a new value to the courseId property.  
	 *  @param value New value for courseId property.
	 *  @see #getCourseId
	 */
	public void setCourseId(String value);
	
	/**
	 *  Returns the current value of the courseId property.
	 *  @return The value of the courseId property.
	 *  @see #setCourseId
	 */
	@MetaData (size=6)	
	public String getCourseId();
	
	/**
	 *  Sets a new value to the vendorCourseId property.  
	 *  @param value New value for vendorCourseId property.
	 *  @see #getVendorCourseId
	 */
	public void setVendorCourseId(String value);
	
	/**
	 *  Returns the current value of the vendorCourseId property.
	 *  @return The value of the vendorCourseId property.
	 *  @see #setVendorCourseId
	 */
	@MetaData (size=50)	
	public String getVendorCourseId();
	
	/**
	 *  Sets a new value to the extractFrequency property.  
	 *  @param value New value for extractFrequency property.
	 *  @see #getExtractFrequency
	 */
	public void setExtractFrequency(String value);
	
	/**
	 *  Returns the current value of the extractFrequency property.
	 *  @return The value of the extractFrequency property.
	 *  @see #setExtractFrequency
	 */
	@MetaData (size=2, avref="ExtractFrequency") 	
	public String getExtractFrequency();
	
	/**
	 *  Sets a new value to the nextExtractDate property.  
	 *  @param value New value for nextExtractDate property.
	 *  @see #getNextExtractDate
	 */
	public void setNextExtractDate(Date value);
	
	/**
	 *  Returns the current value of the nextExtractDate property.
	 *  @return The value of the nextExtractDate property.
	 *  @see #setNextExtractDate
	 */
	public Date getNextExtractDate();
	
	/**
	 *  Sets a new value to the lastExtractDate property.  
	 *  @param value New value for lastExtractDate property.
	 *  @see #getLastExtractDate
	 */
	public void setLastExtractDate(Date value);
	
	/**
	 *  Returns the current value of the lastExtractDate property.
	 *  @return The value of the lastExtractDate property.
	 *  @see #setLastExtractDate
	 */
	public Date getLastExtractDate();
	
	/**
	 *  Sets a new value to the lastChgOperator property.  
	 *  @param value New value for lastChgOperator property.
	 *  @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value);
	
	/**
	 *  Returns the current value of the lastChgOperator property.
	 *  @return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	@MetaData (size=8)	
	public String getLastChgOperator();
	
	/**
	 *  Sets a new value to the lastChgDate property.  
	 *  @param value New value for lastChgDate property.
	 *  @see #getLastChgDate
	 */
	public void setLastChgDate(Date value);
	
	/**
	 *  Returns the current value of the lastChgDate property.
	 *  @return The value of the lastChgDate property.
	 *  @see #setLastChgDate
	 */
	public Date getLastChgDate();
	
	/**
	 *  Sets a new value to the timeStamp property.  
	 *  @param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value);
	
	/**
	 *  Returns the current value of the timeStamp property.
	 *  @return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	@MetaData (size=26)	
	public Timestamp getTimeStamp();
	

}
