package com.csc.fsg.life.pplus.producer.copyobject;

import java.util.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.service.ServiceValidationException;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.convert.Converter;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.common.util.NumberHelper;
import com.csc.fsg.life.common.util.FixedSizeArrayList;
import com.csc.fsg.life.common.util.ToStringBuilder;

import com.csc.fsg.life.pplus.producer.bo.AgentAppointmentUpdateRecords;
import com.csc.fsg.life.pplus.producer.bo.AgentAppointmentUpdateRecordsAtccTransactionRecords;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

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
 * Copyright (c) 1994 - 2008 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
 
/**
 *  Copy Object class that represents copybook CXGDOATC.
 */
public class AgentAppointmentUpdateRecordsCopyObject
    extends CopyObject 
    implements AgentAppointmentUpdateRecords 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support AgentAppointmentUpdateRecordsAtccTransactionRecords occurs. */
    private List<AgentAppointmentUpdateRecordsAtccTransactionRecords> agentAppointmentUpdateRecordsAtccTransactionRecords;

    /**
	 * Default AgentAppointmentUpdateRecordsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentAppointmentUpdateRecordsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[798060];
        try {
            setErrorCompanyCode("");
            setAccountId(new Long(0));
            setUserId("");
            setNumberOfRecords(new Long(0));
            setAccount("");
            setRunDate("");
            setBatchNumber(new Long(0));
            setNumberOfOrders(new Long(0));
            setComplete(new Long(0));
            setIncomplete(new Long(0));
            setRejected(new Long(0));
            agentAppointmentUpdateRecordsAtccTransactionRecords = new FixedSizeArrayList<AgentAppointmentUpdateRecordsAtccTransactionRecords>(67);
            AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject agentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject = new AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject();
            for (int i=0; i<67; i++) {
                int start = 157 + (i * 11909);
                int end = start + 11909;
                replaceBytes(start, end, agentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject.toBytes());
            }
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }
    }
    
    /**
	 * Creates this object and initializes all fields and sub-objects 
	 * with default values.   In addition, initializes the user context.
	 * @param userContext the user context.
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public void init(UserContext userContext) 
        throws CopyObjectException
    {
        if (initialized)
        	return;
        	
        setUserContext(userContext);
        try {
            //bypass occurs group agentAppointmentUpdateRecordsAtccTransactionRecords
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentAppointmentUpdateRecordsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentAppointmentUpdateRecordsCopyObject(UserContext userContext, byte[] copybookData) 
        throws CopyObjectException
    {
        this();
    	init(userContext, copybookData);
    }
    
    /**
	 * Initialization method for this copy object.  This initializes the copy object 
	 * using the data contained in the given byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public void init(UserContext userContext, byte[] copybookData)
    	throws CopyObjectException
    {
        if (copybookData.length > 798060)
            throw new CopyObjectException("Invalid length for AgentAppointmentUpdateRecords copybook, length must be less than 798060 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentAppointmentUpdateRecordsAtccTransactionRecords = new FixedSizeArrayList<AgentAppointmentUpdateRecordsAtccTransactionRecords>(67);
        for (int i=0; i<67; i++) {
            int start = 157 + (i * 11909);
            int end = start + 11909;
            AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject agentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject = new AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject(userContext, getBytes(start, end));
            if (agentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject.isAgentAppointmentUpdateRecordsAtccTransactionRecordsPopulated())
                agentAppointmentUpdateRecordsAtccTransactionRecords.add(agentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject);
            else
                break;
        }
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CXGDOATC";
	}

	/**
	 * Returns a byte array that represents the copybook.  This byte array is
	 * already converted to the appropriate format (ASCII, EBCIDIC, etc.) 
	 * as defined by the converter.
	 * @return a byte array that represents the copybook. 
	 * @throws CopyObjectException If conversion fails.
	 */
    public byte[] toBytes()
        throws CopyObjectException
    {
        for (int i=0; i<agentAppointmentUpdateRecordsAtccTransactionRecords.size(); i++) {
            int start = 157 + (i * 11909);
            int end = start + 11909;
            replaceBytes(start, end, ((AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject)agentAppointmentUpdateRecordsAtccTransactionRecords.get(i)).toBytes());
        }
        
        AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject agentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject = new AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject();
        for (int i=agentAppointmentUpdateRecordsAtccTransactionRecords.size(); i<67; i++) {
            int start = 157 + (i * 11909);
            int end = start + 11909;
            replaceBytes(start, end, agentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of errorCompanyCode.
	 * @return the value of errorCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorCompanyCode
     */
    public String getErrorCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of errorCompanyCode.
	 * @param value the new value of errorCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrorCompanyCode
     */
    public void setErrorCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("errorCompanyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of accountId.
	 * @return the value of accountId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountId
     */
    public Long getAccountId()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 11, 0, getBytes(3, 14)));
    }
    	
    /**
     * Set the value of accountId.
	 * @param value the new value of accountId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccountId
     */
    public void setAccountId(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("accountId", 11, 0, value);
        replaceBytes(3, 14, convertToHost(Converter.NUMERIC, 11, 0, value.toString()));
    }
    
    /**
     * Get the value of userId.
	 * @return the value of userId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserId
     */
    public String getUserId()
    {
        return convertFromHost(Converter.ALPHANUM, 12, 0, getBytes(14, 26)).trim();
    }
    	
    /**
     * Set the value of userId.
	 * @param value the new value of userId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserId
     */
    public void setUserId(String value)
        throws CopyObjectException
    {
        validateString("userId", 12, value);
        replaceBytes(14, 26, convertToHost(Converter.ALPHANUM, 12, 0, value));
    }
    
    /**
     * Get the value of numberOfRecords.
	 * @return the value of numberOfRecords.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumberOfRecords
     */
    public Long getNumberOfRecords()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 5, 0, getBytes(26, 31)));
    }
    	
    /**
     * Set the value of numberOfRecords.
	 * @param value the new value of numberOfRecords.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNumberOfRecords
     */
    public void setNumberOfRecords(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("numberOfRecords", 5, 0, value);
        replaceBytes(26, 31, convertToHost(Converter.NUMERIC, 5, 0, value.toString()));
    }
    
    /**
     * Get the value of account.
	 * @return the value of account.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccount
     */
    public String getAccount()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(31, 81)).trim();
    }
    	
    /**
     * Set the value of account.
	 * @param value the new value of account.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccount
     */
    public void setAccount(String value)
        throws CopyObjectException
    {
        validateString("account", 50, value);
        replaceBytes(31, 81, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
     * Get the value of runDate.
	 * @return the value of runDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRunDate
     */
    public String getRunDate()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(81, 131)).trim();
    }
    	
    /**
     * Set the value of runDate.
	 * @param value the new value of runDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRunDate
     */
    public void setRunDate(String value)
        throws CopyObjectException
    {
        validateString("runDate", 50, value);
        replaceBytes(81, 131, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
     * Get the value of batchNumber.
	 * @return the value of batchNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBatchNumber
     */
    public Long getBatchNumber()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 6, 0, getBytes(131, 137)));
    }
    	
    /**
     * Set the value of batchNumber.
	 * @param value the new value of batchNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBatchNumber
     */
    public void setBatchNumber(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("batchNumber", 6, 0, value);
        replaceBytes(131, 137, convertToHost(Converter.NUMERIC, 6, 0, value.toString()));
    }
    
    /**
     * Get the value of numberOfOrders.
	 * @return the value of numberOfOrders.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumberOfOrders
     */
    public Long getNumberOfOrders()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 5, 0, getBytes(137, 142)));
    }
    	
    /**
     * Set the value of numberOfOrders.
	 * @param value the new value of numberOfOrders.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNumberOfOrders
     */
    public void setNumberOfOrders(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("numberOfOrders", 5, 0, value);
        replaceBytes(137, 142, convertToHost(Converter.NUMERIC, 5, 0, value.toString()));
    }
    
    /**
     * Get the value of complete.
	 * @return the value of complete.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setComplete
     */
    public Long getComplete()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 5, 0, getBytes(142, 147)));
    }
    	
    /**
     * Set the value of complete.
	 * @param value the new value of complete.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getComplete
     */
    public void setComplete(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("complete", 5, 0, value);
        replaceBytes(142, 147, convertToHost(Converter.NUMERIC, 5, 0, value.toString()));
    }
    
    /**
     * Get the value of incomplete.
	 * @return the value of incomplete.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIncomplete
     */
    public Long getIncomplete()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 5, 0, getBytes(147, 152)));
    }
    	
    /**
     * Set the value of incomplete.
	 * @param value the new value of incomplete.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getIncomplete
     */
    public void setIncomplete(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("incomplete", 5, 0, value);
        replaceBytes(147, 152, convertToHost(Converter.NUMERIC, 5, 0, value.toString()));
    }
    
    /**
     * Get the value of rejected.
	 * @return the value of rejected.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRejected
     */
    public Long getRejected()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 5, 0, getBytes(152, 157)));
    }
    	
    /**
     * Set the value of rejected.
	 * @param value the new value of rejected.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRejected
     */
    public void setRejected(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("rejected", 5, 0, value);
        replaceBytes(152, 157, convertToHost(Converter.NUMERIC, 5, 0, value.toString()));
    }
    
    /**
     * Get List supporting agentAppointmentUpdateRecordsAtccTransactionRecords occurs.
	 * @return the list supporting agentAppointmentUpdateRecordsAtccTransactionRecords occurs.
	 */
    public List<AgentAppointmentUpdateRecordsAtccTransactionRecords> getAgentAppointmentUpdateRecordsAtccTransactionRecords() {
        return agentAppointmentUpdateRecordsAtccTransactionRecords;
    }
    
    /**
     * Create an new instance of AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentAppointmentUpdateRecordsAtccTransactionRecords createAgentAppointmentUpdateRecordsAtccTransactionRecords() 
        throws CopyObjectException
    {
        AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject obj = new AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject from List supporting agentAppointmentUpdateRecordsAtccTransactionRecords occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentAppointmentUpdateRecordsAtccTransactionRecords(AgentAppointmentUpdateRecordsAtccTransactionRecords value) {
        return agentAppointmentUpdateRecordsAtccTransactionRecords.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getAgentAppointmentUpdateRecordsAtccTransactionRecords(), e);

		// If there were any invalid allowable values throw exception.
		if (e.hasMessages())
			throw e;
    }

    /**
	 * Returns a list of detail objects.  Each object in the list represents one field 
	 * in the copybook.
	 * @param prefix A string to prefix field names with.
	 * @return a list of detail objects.
	 */
    public List<HistoryDetailItem> toDetailList(String prefix)
    {
	    List<HistoryDetailItem> detailList = new ArrayList<HistoryDetailItem>();
        addDetail(prefix, "ErrorCompanyCode", detailList);
        addDetail(prefix, "AccountId", detailList);
        addDetail(prefix, "UserId", detailList);
        addDetail(prefix, "NumberOfRecords", detailList);
        addDetail(prefix, "Account", detailList);
        addDetail(prefix, "RunDate", detailList);
        addDetail(prefix, "BatchNumber", detailList);
        addDetail(prefix, "NumberOfOrders", detailList);
        addDetail(prefix, "Complete", detailList);
        addDetail(prefix, "Incomplete", detailList);
        addDetail(prefix, "Rejected", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentAppointmentUpdateRecordsAtccTransactionRecords", getAgentAppointmentUpdateRecordsAtccTransactionRecords()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("ErrorCompanyCode", getErrorCompanyCode());
        builder.append("AccountId", getAccountId());
        builder.append("UserId", getUserId());
        builder.append("NumberOfRecords", getNumberOfRecords());
        builder.append("Account", getAccount());
        builder.append("RunDate", getRunDate());
        builder.append("BatchNumber", getBatchNumber());
        builder.append("NumberOfOrders", getNumberOfOrders());
        builder.append("Complete", getComplete());
        builder.append("Incomplete", getIncomplete());
        builder.append("Rejected", getRejected());
        builder.append("AgentAppointmentUpdateRecordsAtccTransactionRecords", getAgentAppointmentUpdateRecordsAtccTransactionRecords());
        return builder.toString();
	}
}
