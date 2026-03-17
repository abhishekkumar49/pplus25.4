package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1247 */
/**
   Data transfer interface that represents data in the BGCEXT table.
**/
public interface BgcextModel 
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
	 *  Sets a new value to the mstrCompanyCode property.  
	 *  @param value New value for mstrCompanyCode property.
	 *  @see #getMstrCompanyCode
	 */
	public void setMstrCompanyCode(String value);
	
	/**
	 *  Returns the current value of the mstrCompanyCode property.
	 *  @return The value of the mstrCompanyCode property.
	 *  @see #setMstrCompanyCode
	 */
	@MetaData (size=3)	
	public String getMstrCompanyCode();
	
	/**
	 *  Sets a new value to the mstrAgentId property.  
	 *  @param value New value for mstrAgentId property.
	 *  @see #getMstrAgentId
	 */
	public void setMstrAgentId(String value);
	
	/**
	 *  Returns the current value of the mstrAgentId property.
	 *  @return The value of the mstrAgentId property.
	 *  @see #setMstrAgentId
	 */
	@MetaData (size=10)	
	public String getMstrAgentId();
	
	/**
	 *  Sets a new value to the requestType property.  
	 *  @param value New value for requestType property.
	 *  @see #getRequestType
	 */
	public void setRequestType(String value);
	
	/**
	 *  Returns the current value of the requestType property.
	 *  @return The value of the requestType property.
	 *  @see #setRequestType
	 */
	@MetaData (size=1)	
	public String getRequestType();
	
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
	
	/**
	 *  Sets a new value to the identityNumber property.  
	 *  @param value New value for identityNumber property.
	 *  @see #getIdentityNumber
	 */
	public void setIdentityNumber(Integer value);
	
	/**
	 *  Returns the current value of the identityNumber property.
	 *  @return The value of the identityNumber property.
	 *  @see #setIdentityNumber
	 */
	@MetaData (size=11)	
	public Integer getIdentityNumber();
	

}
