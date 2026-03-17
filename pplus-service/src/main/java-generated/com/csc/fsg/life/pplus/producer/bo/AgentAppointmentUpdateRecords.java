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
 * Interface for AgentAppointmentUpdateRecords object.
 */
public interface AgentAppointmentUpdateRecords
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
     * Get the value of accountId.
     * @return the value of accountId.
	 * @see #setAccountId
     */
    @MetaData (size=11, scale=0, offset=3, required=false)
    public Long getAccountId();
    	
    /**
     * Set the value of accountId.
	 * @param value the new value of accountId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountId
     */
    public void setAccountId(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of userId.
     * @return the value of userId.
	 * @see #setUserId
     */
    @MetaData (size=12, scale=0, offset=14, required=false)
    public String getUserId();
    	
    /**
     * Set the value of userId.
	 * @param value the new value of userId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserId
     */
    public void setUserId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of numberOfRecords.
     * @return the value of numberOfRecords.
	 * @see #setNumberOfRecords
     */
    @MetaData (size=5, scale=0, offset=26, required=false)
    public Long getNumberOfRecords();
    	
    /**
     * Set the value of numberOfRecords.
	 * @param value the new value of numberOfRecords.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumberOfRecords
     */
    public void setNumberOfRecords(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of account.
     * @return the value of account.
	 * @see #setAccount
     */
    @MetaData (size=50, scale=0, offset=31, required=false)
    public String getAccount();
    	
    /**
     * Set the value of account.
	 * @param value the new value of account.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccount
     */
    public void setAccount(String value) throws BusinessObjectException;
    
    /**
     * Get the value of runDate.
     * @return the value of runDate.
	 * @see #setRunDate
     */
    @MetaData (size=50, scale=0, offset=81, required=false)
    public String getRunDate();
    	
    /**
     * Set the value of runDate.
	 * @param value the new value of runDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRunDate
     */
    public void setRunDate(String value) throws BusinessObjectException;
    
    /**
     * Get the value of batchNumber.
     * @return the value of batchNumber.
	 * @see #setBatchNumber
     */
    @MetaData (size=6, scale=0, offset=131, required=false)
    public Long getBatchNumber();
    	
    /**
     * Set the value of batchNumber.
	 * @param value the new value of batchNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBatchNumber
     */
    public void setBatchNumber(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of numberOfOrders.
     * @return the value of numberOfOrders.
	 * @see #setNumberOfOrders
     */
    @MetaData (size=5, scale=0, offset=137, required=false)
    public Long getNumberOfOrders();
    	
    /**
     * Set the value of numberOfOrders.
	 * @param value the new value of numberOfOrders.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumberOfOrders
     */
    public void setNumberOfOrders(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of complete.
     * @return the value of complete.
	 * @see #setComplete
     */
    @MetaData (size=5, scale=0, offset=142, required=false)
    public Long getComplete();
    	
    /**
     * Set the value of complete.
	 * @param value the new value of complete.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getComplete
     */
    public void setComplete(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of incomplete.
     * @return the value of incomplete.
	 * @see #setIncomplete
     */
    @MetaData (size=5, scale=0, offset=147, required=false)
    public Long getIncomplete();
    	
    /**
     * Set the value of incomplete.
	 * @param value the new value of incomplete.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIncomplete
     */
    public void setIncomplete(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of rejected.
     * @return the value of rejected.
	 * @see #setRejected
     */
    @MetaData (size=5, scale=0, offset=152, required=false)
    public Long getRejected();
    	
    /**
     * Set the value of rejected.
	 * @param value the new value of rejected.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRejected
     */
    public void setRejected(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentAppointmentUpdateRecordsAtccTransactionRecords.
	 * @return the value of AgentAppointmentUpdateRecordsAtccTransactionRecords
     */
    @MetaData (size=11909, occurrenceCount=67, offset=157)
    public List<AgentAppointmentUpdateRecordsAtccTransactionRecords> getAgentAppointmentUpdateRecordsAtccTransactionRecords();
    
    /**
     * Create an new instance of AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentAppointmentUpdateRecordsAtccTransactionRecords createAgentAppointmentUpdateRecordsAtccTransactionRecords() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentAppointmentUpdateRecordsAtccTransactionRecords list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentAppointmentUpdateRecordsAtccTransactionRecords(AgentAppointmentUpdateRecordsAtccTransactionRecords value) throws BusinessObjectException;
    
}
