package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the FLEXIBLE_COMPENSATION_PERCENT table.
**/
public interface Flexible_compensation_percentModel 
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
	 *  Sets a new value to the hierarchyPosition property.  
	 *  @param value New value for hierarchyPosition property.
	 *  @see #getHierarchyPosition
	 */
	public void setHierarchyPosition(Integer value);
	
	/**
	 *  Returns the current value of the hierarchyPosition property.
	 *  @return The value of the hierarchyPosition property.
	 *  @see #setHierarchyPosition
	 */
	@MetaData (size=4)	
	public Integer getHierarchyPosition();
	
	/**
	 *  Sets a new value to the hierarchyPercent property.  
	 *  @param value New value for hierarchyPercent property.
	 *  @see #getHierarchyPercent
	 */
	public void setHierarchyPercent(Double value);
	
	/**
	 *  Returns the current value of the hierarchyPercent property.
	 *  @return The value of the hierarchyPercent property.
	 *  @see #setHierarchyPercent
	 */
	@MetaData (size=9, scale=4)
	public Double getHierarchyPercent();
	

}
