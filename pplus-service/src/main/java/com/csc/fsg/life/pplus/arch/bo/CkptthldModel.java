package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the CKPTTHLD table.
**/
public interface CkptthldModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the checkpointId property.  
	 *  @param value New value for checkpointId property.
	 *  @see #getCheckpointId
	 */
	public void setCheckpointId(String value);
	
	/**
	 *  Returns the current value of the checkpointId property.
	 *  @return The value of the checkpointId property.
	 *  @see #setCheckpointId
	 */
	@MetaData (size=6, avref="CheckpointId")	
	public String getCheckpointId();
	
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
	 *  Sets a new value to the checkpointName property.  
	 *  @param value New value for checkpointName property.
	 *  @see #getCheckpointName
	 */
	public void setCheckpointName(String value);
	
	/**
	 *  Returns the current value of the checkpointName property.
	 *  @return The value of the checkpointName property.
	 *  @see #setCheckpointName
	 */
	@MetaData (size=60)	
	public String getCheckpointName();
	
	/**
	 *  Sets a new value to the countThreshold property.  
	 *  @param value New value for countThreshold property.
	 *  @see #getCountThreshold
	 */
	public void setCountThreshold(Long value);
	
	/**
	 *  Returns the current value of the countThreshold property.
	 *  @return The value of the countThreshold property.
	 *  @see #setCountThreshold
	 */
	@MetaData (size=15)	
	public Long getCountThreshold();
	
	/**
	 *  Sets a new value to the amountThreshold property.  
	 *  @param value New value for amountThreshold property.
	 *  @see #getAmountThreshold
	 */
	public void setAmountThreshold(Double value);
	
	/**
	 *  Returns the current value of the amountThreshold property.
	 *  @return The value of the amountThreshold property.
	 *  @see #setAmountThreshold
	 */
	@MetaData (size=15, scale=2)
	public Double getAmountThreshold();
	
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
