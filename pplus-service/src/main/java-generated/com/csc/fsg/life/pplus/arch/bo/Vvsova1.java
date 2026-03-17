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
 * Interface for Vvsova1 object.
 */
public interface Vvsova1
	extends UserContextAware  

{
    
    /**
     * Get the value of inputCompanyCode.
     * @return the value of inputCompanyCode.
	 * @see #setInputCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getInputCompanyCode();
    	
    /**
     * Set the value of inputCompanyCode.
	 * @param value the new value of inputCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInputCompanyCode
     */
    public void setInputCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of inputAgentId.
     * @return the value of inputAgentId.
	 * @see #setInputAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getInputAgentId();
    	
    /**
     * Set the value of inputAgentId.
	 * @param value the new value of inputAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInputAgentId
     */
    public void setInputAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of inputTableId.
     * @return the value of inputTableId.
	 * @see #setInputTableId
     */
    @MetaData (size=3, scale=0, offset=13, required=false)
    public String getInputTableId();
    	
    /**
     * Set the value of inputTableId.
	 * @param value the new value of inputTableId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInputTableId
     */
    public void setInputTableId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of inputTerminationDate.
     * @return the value of inputTerminationDate.
	 * @see #setInputTerminationDate
     */
    @MetaData (size=10, scale=0, offset=16, required=false)
    public Date getInputTerminationDate();
    	
    /**
     * Set the value of inputTerminationDate.
	 * @param value the new value of inputTerminationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInputTerminationDate
     */
    public void setInputTerminationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of returnValidationStatusInd.
     * @return the value of returnValidationStatusInd.
	 * @see #setReturnValidationStatusInd
     */
    @MetaData (size=1, scale=0, offset=26, required=false)
    public String getReturnValidationStatusInd();
    	
    /**
     * Set the value of returnValidationStatusInd.
	 * @param value the new value of returnValidationStatusInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReturnValidationStatusInd
     */
    public void setReturnValidationStatusInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of returnAuthRequiredInd.
     * @return the value of returnAuthRequiredInd.
	 * @see #setReturnAuthRequiredInd
     */
    @MetaData (size=1, scale=0, offset=27, required=false)
    public String getReturnAuthRequiredInd();
    	
    /**
     * Set the value of returnAuthRequiredInd.
	 * @param value the new value of returnAuthRequiredInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReturnAuthRequiredInd
     */
    public void setReturnAuthRequiredInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of Vvsova1ReturnErrorEntries.
	 * @return the value of Vvsova1ReturnErrorEntries
     */
    @MetaData (size=79, occurrenceCount=200, offset=28)
    public List<Vvsova1ReturnErrorEntries> getVvsova1ReturnErrorEntries();
    
    /**
     * Create an new instance of Vvsova1ReturnErrorEntriesCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public Vvsova1ReturnErrorEntries createVvsova1ReturnErrorEntries() throws BusinessObjectException;
    
    /**
	 * Remove an object from the Vvsova1ReturnErrorEntries list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeVvsova1ReturnErrorEntries(Vvsova1ReturnErrorEntries value) throws BusinessObjectException;
    
}
