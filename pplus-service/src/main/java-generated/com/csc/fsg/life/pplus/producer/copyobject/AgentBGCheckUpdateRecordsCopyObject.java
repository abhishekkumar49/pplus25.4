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

import com.csc.fsg.life.pplus.producer.bo.AgentBGCheckUpdateRecords;
import com.csc.fsg.life.pplus.producer.bo.AgentBGCheckUpdateRecordsBtccTransactionRecords;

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
 *  Copy Object class that represents copybook CXGDOBTC.
 */
public class AgentBGCheckUpdateRecordsCopyObject
    extends CopyObject 
    implements AgentBGCheckUpdateRecords 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support AgentBGCheckUpdateRecordsBtccTransactionRecords occurs. */
    private List<AgentBGCheckUpdateRecordsBtccTransactionRecords> agentBGCheckUpdateRecordsBtccTransactionRecords;

    /**
	 * Default AgentBGCheckUpdateRecordsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentBGCheckUpdateRecordsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[132603];
        setErrorCompanyCode("");
        agentBGCheckUpdateRecordsBtccTransactionRecords = new FixedSizeArrayList<AgentBGCheckUpdateRecordsBtccTransactionRecords>(300);
        AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject agentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject = new AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject();
        for (int i=0; i<300; i++) {
            int start = 3 + (i * 442);
            int end = start + 442;
            replaceBytes(start, end, agentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject.toBytes());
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
        //bypass occurs group agentBGCheckUpdateRecordsBtccTransactionRecords

        initialized = true;
    }

    /**
	 * Create a AgentBGCheckUpdateRecordsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentBGCheckUpdateRecordsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 132603)
            throw new CopyObjectException("Invalid length for AgentBGCheckUpdateRecords copybook, length must be less than 132603 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentBGCheckUpdateRecordsBtccTransactionRecords = new FixedSizeArrayList<AgentBGCheckUpdateRecordsBtccTransactionRecords>(300);
        for (int i=0; i<300; i++) {
            int start = 3 + (i * 442);
            int end = start + 442;
            AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject agentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject = new AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject(userContext, getBytes(start, end));
            if (agentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject.isAgentBGCheckUpdateRecordsBtccTransactionRecordsPopulated())
                agentBGCheckUpdateRecordsBtccTransactionRecords.add(agentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject);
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
		return "CXGDOBTC";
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
        for (int i=0; i<agentBGCheckUpdateRecordsBtccTransactionRecords.size(); i++) {
            int start = 3 + (i * 442);
            int end = start + 442;
            replaceBytes(start, end, ((AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject)agentBGCheckUpdateRecordsBtccTransactionRecords.get(i)).toBytes());
        }
        
        AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject agentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject = new AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject();
        for (int i=agentBGCheckUpdateRecordsBtccTransactionRecords.size(); i<300; i++) {
            int start = 3 + (i * 442);
            int end = start + 442;
            replaceBytes(start, end, agentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject.toBytes());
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
     * Get List supporting agentBGCheckUpdateRecordsBtccTransactionRecords occurs.
	 * @return the list supporting agentBGCheckUpdateRecordsBtccTransactionRecords occurs.
	 */
    public List<AgentBGCheckUpdateRecordsBtccTransactionRecords> getAgentBGCheckUpdateRecordsBtccTransactionRecords() {
        return agentBGCheckUpdateRecordsBtccTransactionRecords;
    }
    
    /**
     * Create an new instance of AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentBGCheckUpdateRecordsBtccTransactionRecords createAgentBGCheckUpdateRecordsBtccTransactionRecords() 
        throws CopyObjectException
    {
        AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject obj = new AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject from List supporting agentBGCheckUpdateRecordsBtccTransactionRecords occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentBGCheckUpdateRecordsBtccTransactionRecords(AgentBGCheckUpdateRecordsBtccTransactionRecords value) {
        return agentBGCheckUpdateRecordsBtccTransactionRecords.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getAgentBGCheckUpdateRecordsBtccTransactionRecords(), e);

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
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentBGCheckUpdateRecordsBtccTransactionRecords", getAgentBGCheckUpdateRecordsBtccTransactionRecords()));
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
        builder.append("AgentBGCheckUpdateRecordsBtccTransactionRecords", getAgentBGCheckUpdateRecordsBtccTransactionRecords());
        return builder.toString();
	}
}
