package com.csc.fsg.life.pplus.arch.bo;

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
 * Interface for NameSearch object.
 */
public interface NameSearch
	extends UserContextAware  

{
    
    /**
     * Get the value of numberOfOccurrences.
     * @return the value of numberOfOccurrences.
	 * @see #setNumberOfOccurrences
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public Long getNumberOfOccurrences();
    	
    /**
     * Set the value of numberOfOccurrences.
	 * @param value the new value of numberOfOccurrences.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumberOfOccurrences
     */
    public void setNumberOfOccurrences(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of moreOccursIndicator.
     * @return the value of moreOccursIndicator.
	 * @see #setMoreOccursIndicator
     */
    @MetaData (size=1, scale=0, offset=3, required=false)
    public String getMoreOccursIndicator();
    	
    /**
     * Set the value of moreOccursIndicator.
	 * @param value the new value of moreOccursIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMoreOccursIndicator
     */
    public void setMoreOccursIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of NameSearchSearchReturn.
	 * @return the value of NameSearchSearchReturn
     */
    @MetaData (size=361, occurrenceCount=200, offset=4)
    public List<NameSearchSearchReturn> getNameSearchSearchReturn();
    
    /**
     * Create an new instance of NameSearchSearchReturnCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public NameSearchSearchReturn createNameSearchSearchReturn() throws BusinessObjectException;
    
    /**
	 * Remove an object from the NameSearchSearchReturn list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeNameSearchSearchReturn(NameSearchSearchReturn value) throws BusinessObjectException;
    
}
