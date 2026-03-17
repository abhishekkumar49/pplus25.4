package com.csc.fsg.life.pplus.producer.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingMetadata.MaskOptionType;
import com.csc.fsg.life.context.UserContextAware;

/* $#(c)
 * This software contains trade secrets and confidential information,
 * which are proprietary to Computer Sciences Corporation. The use,
 * reproduction, distribution, or disclosure of this software, in whole
 * or in part, without the express written permission of Computer
 * Sciences Corporation is prohibited. This software is also an
 * unpublished work protected under the copyright laws of the United
 * States of America and other countries. If this software becomes
 * published, the following notice shall apply:
 * 
 * Copyright (c) 1994 - 2014 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
 
/**
 * Interface for DistributorProductLineRecords object.
 */
public interface DistributorProductLineRecords
	extends UserContextAware  

{
    
    /**
     * Get the value of noDistributorsInd.
     * @return the value of noDistributorsInd.
	 * @see #setNoDistributorsInd
     */
    @MetaData (size=1, scale=0, offset=0, required=false)
    public boolean getNoDistributorsInd();
    	
    /**
     * Set the value of noDistributorsInd.
	 * @param value the new value of noDistributorsInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNoDistributorsInd
     */
    public void setNoDistributorsInd(boolean value) throws BusinessObjectException;
    
    /**
     * Get the value of noProductLinesInd.
     * @return the value of noProductLinesInd.
	 * @see #setNoProductLinesInd
     */
    @MetaData (size=1, scale=0, offset=1, required=false)
    public boolean getNoProductLinesInd();
    	
    /**
     * Set the value of noProductLinesInd.
	 * @param value the new value of noProductLinesInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNoProductLinesInd
     */
    public void setNoProductLinesInd(boolean value) throws BusinessObjectException;
    
    /**
     * Get the value of hierarchyIssuesInd.
     * @return the value of hierarchyIssuesInd.
	 * @see #setHierarchyIssuesInd
     */
    @MetaData (size=1, scale=0, offset=2, required=false)
    public boolean getHierarchyIssuesInd();
    	
    /**
     * Set the value of hierarchyIssuesInd.
	 * @param value the new value of hierarchyIssuesInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyIssuesInd
     */
    public void setHierarchyIssuesInd(boolean value) throws BusinessObjectException;
    
    /**
     * Get the value of numberOfOccurrences.
     * @return the value of numberOfOccurrences.
	 * @see #setNumberOfOccurrences
     */
    @MetaData (size=4, scale=0, offset=3, required=false)
    public Long getNumberOfOccurrences();
    	
    /**
     * Set the value of numberOfOccurrences.
	 * @param value the new value of numberOfOccurrences.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumberOfOccurrences
     */
    public void setNumberOfOccurrences(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of DistributorProductLineRecordsDistributorProductLineIndex.
	 * @return the value of DistributorProductLineRecordsDistributorProductLineIndex
     */
    @MetaData (size=117, occurrenceCount=5000, offset=7)
    public List<DistributorProductLineRecordsDistributorProductLineIndex> getDistributorProductLineRecordsDistributorProductLineIndex();
    
    /**
     * Create an new instance of DistributorProductLineRecordsDistributorProductLineIndexCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public DistributorProductLineRecordsDistributorProductLineIndex createDistributorProductLineRecordsDistributorProductLineIndex() throws BusinessObjectException;
    
    /**
	 * Remove an object from the DistributorProductLineRecordsDistributorProductLineIndex list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeDistributorProductLineRecordsDistributorProductLineIndex(DistributorProductLineRecordsDistributorProductLineIndex value) throws BusinessObjectException;
    
}
