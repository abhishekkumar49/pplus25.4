package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the FLEXIBLE_COMPENSATION_SCHEMA table.
**/
public interface Flexible_compensation_schemaModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the schemaId property.  
	 *  @param value New value for schemaId property.
	 *  @see #getSchemaId
	 */
	public void setSchemaId(Integer value);
	
	/**
	 *  Returns the current value of the schemaId property.
	 *  @return The value of the schemaId property.
	 *  @see #setSchemaId
	 */
	@MetaData (size=11)	
	public Integer getSchemaId();
	
	/**
	 *  Sets a new value to the schemaName property.  
	 *  @param value New value for schemaName property.
	 *  @see #getSchemaName
	 */
	public void setSchemaName(String value);
	
	/**
	 *  Returns the current value of the schemaName property.
	 *  @return The value of the schemaName property.
	 *  @see #setSchemaName
	 */
	@MetaData (size=784)	
	public String getSchemaName();
	
	/**
	 *  Sets a new value to the numberOfPercents property.  
	 *  @param value New value for numberOfPercents property.
	 *  @see #getNumberOfPercents
	 */
	public void setNumberOfPercents(Integer value);
	
	/**
	 *  Returns the current value of the numberOfPercents property.
	 *  @return The value of the numberOfPercents property.
	 *  @see #setNumberOfPercents
	 */
	@MetaData (size=4)	
	public Integer getNumberOfPercents();
	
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
