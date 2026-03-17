package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1280 */

/**'
   Data transfer interface that represents data in the AGT_STATE_TAX_EXEMPT table.
**/
public interface StateTaxExemptionsModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the checkpointId property.  
	 *  @param value New value for checkpointId property.
	 *  @see #getCheckpointId
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the checkpointId property.
	 *  @return The value of the checkpointId property.
	 *  @see #setCheckpointId
	 */
	@MetaData (size=6)	
	public String getCompanyCode();

	/**
	 *  Sets a new value to the checkpointId property.  
	 *  @param value New value for checkpointId property.
	 *  @see #getCheckpointId
	 */
	public void setAgentId(String value);
	
	/**
	 *  Returns the current value of the checkpointId property.
	 *  @return The value of the checkpointId property.
	 *  @see #setCheckpointId
	 */
	@MetaData (size=6)	
	public String getAgentId();	
	
	/**
	 *  Sets a new value to the checkpointId property.  
	 *  @param value New value for checkpointId property.
	 *  @see #getCheckpointId
	 */
	public void setStateCode(String value);
	
	/**
	 *  Returns the current value of the checkpointId property.
	 *  @return The value of the checkpointId property.
	 *  @see #setCheckpointId
	 */
	@MetaData (size=6, avref="StateCode")	
	public String getStateCode();
	
	/**
	 *  Sets a new value to the lastChgOperator property.  
	 *  @param value New value for lastChgOperator property.
	 *  @see #getLastChgOperator
	 */
	public void setStateExempt(String value);
	
	/**
	 *  Returns the current value of the lastChgOperator property.
	 *  @return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	@MetaData (size=8, avref="StateExemptInd")	
	public String getStateExempt();
	
	/**
	 *  Sets a new value to the lastChangeDte property.  
	 *  @param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setOverridePercent(String value);
	
	/**
	 *  Returns the current value of the lastChangeDte property.
	 *  @return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public String getOverridePercent();
	
	/**
	 *  Sets a new value to the lastChangeDte property.  
	 *  @param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setExemptionTerminationDate(Date value);
	
	/**
	 *  Returns the current value of the lastChangeDte property.
	 *  @return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getExemptionTerminationDate();
	
}
