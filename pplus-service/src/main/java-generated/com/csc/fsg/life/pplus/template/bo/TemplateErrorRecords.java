package com.csc.fsg.life.pplus.template.bo;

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
 * Interface for TemplateErrorRecords object.
 */
public interface TemplateErrorRecords
	extends UserContextAware  

{
    
    /**
     * Get the value of errorSevertyType.
     * @return the value of errorSevertyType.
	 * @see #setErrorSevertyType
     */
    @MetaData (size=1, scale=0, offset=0, required=false)
    public String getErrorSevertyType();
    	
    /**
     * Set the value of errorSevertyType.
	 * @param value the new value of errorSevertyType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrorSevertyType
     */
    public void setErrorSevertyType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of totalCount.
     * @return the value of totalCount.
	 * @see #setTotalCount
     */
    @MetaData (size=4, scale=0, offset=1, required=false)
    public Long getTotalCount();
    	
    /**
     * Set the value of totalCount.
	 * @param value the new value of totalCount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTotalCount
     */
    public void setTotalCount(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of totalErrCount.
     * @return the value of totalErrCount.
	 * @see #setTotalErrCount
     */
    @MetaData (size=4, scale=0, offset=5, required=false)
    public Long getTotalErrCount();
    	
    /**
     * Set the value of totalErrCount.
	 * @param value the new value of totalErrCount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTotalErrCount
     */
    public void setTotalErrCount(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of TemplateErrorRecordsErrorDataArea.
	 * @return the value of TemplateErrorRecordsErrorDataArea
     */
    @MetaData (size=58, occurrenceCount=500, offset=9)
    public List<TemplateErrorRecordsErrorDataArea> getTemplateErrorRecordsErrorDataArea();
    
    /**
     * Create an new instance of TemplateErrorRecordsErrorDataAreaCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public TemplateErrorRecordsErrorDataArea createTemplateErrorRecordsErrorDataArea() throws BusinessObjectException;
    
    /**
	 * Remove an object from the TemplateErrorRecordsErrorDataArea list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeTemplateErrorRecordsErrorDataArea(TemplateErrorRecordsErrorDataArea value) throws BusinessObjectException;
    
}
