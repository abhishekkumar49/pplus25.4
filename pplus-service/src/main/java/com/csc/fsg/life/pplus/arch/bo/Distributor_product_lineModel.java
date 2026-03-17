package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/*Modifications:PPREL14-323 */
/**'
   Data transfer interface that represents data in the DISTRIBUTOR_PRODUCT_LINE table.
**/
public interface Distributor_product_lineModel 
	extends UserContextAware{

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
	@MetaData (size=2,  avref="PRODUCT_LINE")	
	public String getProductLine();
	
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
