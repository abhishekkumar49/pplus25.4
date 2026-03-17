package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the ACRS3 table.
**/
public interface Acrs3Model 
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
	 *  Sets a new value to the agentId property.  
	 *  @param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value);
	
	/**
	 *  Returns the current value of the agentId property.
	 *  @return The value of the agentId property.
	 *  @see #setAgentId
	 */
	@MetaData (size=10)	
	public String getAgentId();
	
	/**
	 *  Sets a new value to the agentProfile property.  
	 *  @param value New value for agentProfile property.
	 *  @see #getAgentProfile
	 */
	public void setAgentProfile(String value);
	
	/**
	 *  Returns the current value of the agentProfile property.
	 *  @return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	@MetaData (size=3)	
	public String getAgentProfile();
	
	/**
	 *  Sets a new value to the terminationDte property.  
	 *  @param value New value for terminationDte property.
	 *  @see #getTerminationDte
	 */
	public void setTerminationDte(Date value);
	
	/**
	 *  Returns the current value of the terminationDte property.
	 *  @return The value of the terminationDte property.
	 *  @see #setTerminationDte
	 */
	public Date getTerminationDte();
	
	/**
	 *  Sets a new value to the sequenceNumber property.  
	 *  @param value New value for sequenceNumber property.
	 *  @see #getSequenceNumber
	 */
	public void setSequenceNumber(Integer value);
	
	/**
	 *  Returns the current value of the sequenceNumber property.
	 *  @return The value of the sequenceNumber property.
	 *  @see #setSequenceNumber
	 */
	@MetaData (size=4)	
	public Integer getSequenceNumber();
	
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
	@MetaData (size=2)	
	public String getFlexCompSchemaType();
	
	/**
	 *  Sets a new value to the flexCompSchemaId property.  
	 *  @param value New value for flexCompSchemaId property.
	 *  @see #getFlexCompSchemaId
	 */
	public void setFlexCompSchemaId(Integer value);
	
	/**
	 *  Returns the current value of the flexCompSchemaId property.
	 *  @return The value of the flexCompSchemaId property.
	 *  @see #setFlexCompSchemaId
	 */
	@MetaData (size=11)	
	public Integer getFlexCompSchemaId();
	

}
