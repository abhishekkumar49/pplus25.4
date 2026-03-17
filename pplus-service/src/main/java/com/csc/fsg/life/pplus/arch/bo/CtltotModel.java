package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the CTLTOT table.
**/
public interface CtltotModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the processDte property.  
	 *  @param value New value for processDte property.
	 *  @see #getProcessDte
	 */
	public void setProcessDte(Date value);
	
	/**
	 *  Returns the current value of the processDte property.
	 *  @return The value of the processDte property.
	 *  @see #setProcessDte
	 */
	public Date getProcessDte();
	
	/**
	 *  Sets a new value to the processStepId property.  
	 *  @param value New value for processStepId property.
	 *  @see #getProcessStepId
	 */
	public void setProcessStepId(String value);
	
	/**
	 *  Returns the current value of the processStepId property.
	 *  @return The value of the processStepId property.
	 *  @see #setProcessStepId
	 */
	@MetaData (size=3)	
	public String getProcessStepId();
	
	/**
	 *  Sets a new value to the concProcessId property.  
	 *  @param value New value for concProcessId property.
	 *  @see #getConcProcessId
	 */
	public void setConcProcessId(Integer value);
	
	/**
	 *  Returns the current value of the concProcessId property.
	 *  @return The value of the concProcessId property.
	 *  @see #setConcProcessId
	 */
	@MetaData (size=6)	
	public Integer getConcProcessId();
	
	/**
	 *  Sets a new value to the processFileId property.  
	 *  @param value New value for processFileId property.
	 *  @see #getProcessFileId
	 */
	public void setProcessFileId(String value);
	
	/**
	 *  Returns the current value of the processFileId property.
	 *  @return The value of the processFileId property.
	 *  @see #setProcessFileId
	 */
	@MetaData (size=3, avref="ProcessFile")	
	public String getProcessFileId();
	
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
	 *  Sets a new value to the processStepName property.  
	 *  @param value New value for processStepName property.
	 *  @see #getProcessStepName
	 */
	public void setProcessStepName(String value);
	
	/**
	 *  Returns the current value of the processStepName property.
	 *  @return The value of the processStepName property.
	 *  @see #setProcessStepName
	 */
	@MetaData (size=60)	
	public String getProcessStepName();
	
	/**
	 *  Sets a new value to the processFileName property.  
	 *  @param value New value for processFileName property.
	 *  @see #getProcessFileName
	 */
	public void setProcessFileName(String value);
	
	/**
	 *  Returns the current value of the processFileName property.
	 *  @return The value of the processFileName property.
	 *  @see #setProcessFileName
	 */
	@MetaData (size=60)	
	public String getProcessFileName();
	
	/**
	 *  Sets a new value to the recordCount property.  
	 *  @param value New value for recordCount property.
	 *  @see #getRecordCount
	 */
	public void setRecordCount(Long value);
	
	/**
	 *  Returns the current value of the recordCount property.
	 *  @return The value of the recordCount property.
	 *  @see #setRecordCount
	 */
	@MetaData (size=15)	
	public Long getRecordCount();
	
	/**
	 *  Sets a new value to the regularAmount property.  
	 *  @param value New value for regularAmount property.
	 *  @see #getRegularAmount
	 */
	public void setRegularAmount(Double value);
	
	/**
	 *  Returns the current value of the regularAmount property.
	 *  @return The value of the regularAmount property.
	 *  @see #setRegularAmount
	 */
	@MetaData (size=15, scale=2)
	public Double getRegularAmount();
	
	/**
	 *  Sets a new value to the reversalAmount property.  
	 *  @param value New value for reversalAmount property.
	 *  @see #getReversalAmount
	 */
	public void setReversalAmount(Double value);
	
	/**
	 *  Returns the current value of the reversalAmount property.
	 *  @return The value of the reversalAmount property.
	 *  @see #setReversalAmount
	 */
	@MetaData (size=15, scale=2)
	public Double getReversalAmount();
	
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
