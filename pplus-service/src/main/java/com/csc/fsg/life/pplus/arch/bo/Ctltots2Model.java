package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the CTLTOTS2 table.
**/
public interface Ctltots2Model 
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
	@MetaData (size=3)	
	public String getProcessFileId();
	
	/**
	 *  Sets a new value to the sequenceNum property.  
	 *  @param value New value for sequenceNum property.
	 *  @see #getSequenceNum
	 */
	public void setSequenceNum(Integer value);
	
	/**
	 *  Returns the current value of the sequenceNum property.
	 *  @return The value of the sequenceNum property.
	 *  @see #setSequenceNum
	 */
	@MetaData (size=5)	
	public Integer getSequenceNum();
	
	/**
	 *  Sets a new value to the controlType property.  
	 *  @param value New value for controlType property.
	 *  @see #getControlType
	 */
	public void setControlType(String value);
	
	/**
	 *  Returns the current value of the controlType property.
	 *  @return The value of the controlType property.
	 *  @see #setControlType
	 */
	@MetaData (size=12)	
	public String getControlType();
	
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
	

}
