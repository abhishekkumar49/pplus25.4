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
 * Interface for AgentBGCheckUpdateRecords object.
 */
public interface AgentBGCheckUpdateRecords
	extends UserContextAware  

{
    
    /**
     * Get the value of errorCompanyCode.
     * @return the value of errorCompanyCode.
	 * @see #setErrorCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getErrorCompanyCode();
    	
    /**
     * Set the value of errorCompanyCode.
	 * @param value the new value of errorCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrorCompanyCode
     */
    public void setErrorCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentBGCheckUpdateRecordsBtccTransactionRecords.
	 * @return the value of AgentBGCheckUpdateRecordsBtccTransactionRecords
     */
    @MetaData (size=442, occurrenceCount=300, offset=3)
    public List<AgentBGCheckUpdateRecordsBtccTransactionRecords> getAgentBGCheckUpdateRecordsBtccTransactionRecords();
    
    /**
     * Create an new instance of AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentBGCheckUpdateRecordsBtccTransactionRecords createAgentBGCheckUpdateRecordsBtccTransactionRecords() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentBGCheckUpdateRecordsBtccTransactionRecords list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentBGCheckUpdateRecordsBtccTransactionRecords(AgentBGCheckUpdateRecordsBtccTransactionRecords value) throws BusinessObjectException;
    
}
