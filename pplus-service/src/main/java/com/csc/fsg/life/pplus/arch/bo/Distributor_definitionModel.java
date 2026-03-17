package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the DISTRIBUTOR_DEFINITION table.
**/
public interface Distributor_definitionModel 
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
	 *  Sets a new value to the producerType property.  
	 *  @param value New value for producerType property.
	 *  @see #getProducerType
	 */
	public void setProducerType(String value);
	
	/**
	 *  Returns the current value of the producerType property.
	 *  @return The value of the producerType property.
	 *  @see #setProducerType
	 */
	@MetaData (size=2, avref="AgentType") 	
	public String getProducerType();
	
	/**
	 *  Sets a new value to the hierarchyLevel property.  
	 *  @param value New value for hierarchyLevel property.
	 *  @see #getHierarchyLevel
	 */
	public void setHierarchyLevel(Integer value);
	
	/**
	 *  Returns the current value of the hierarchyLevel property.
	 *  @return The value of the hierarchyLevel property.
	 *  @see #setHierarchyLevel
	 */
	@MetaData (size=4)	
	public Integer getHierarchyLevel();
	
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
	 *  Sets a new value to the lastChangeDte property.  
	 *  @param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value);
	
	/**
	 *  Returns the current value of the lastChangeDte property.
	 *  @return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte();
	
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
