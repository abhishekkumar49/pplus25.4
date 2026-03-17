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

import com.csc.fsg.life.pplus.producer.bo.AgentTemplateUpdateAgentECommerceData;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateUpdateAgentECommerceDataBrokerDealerData;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateUpdateAgentECommerceDataClientCentricData;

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
 *  Copy Object class that represents copybook CXGDOAPC.
 */
public class AgentTemplateUpdateAgentECommerceDataCopyObject
    extends CopyObject 
    implements AgentTemplateUpdateAgentECommerceData 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support AgentTemplateUpdateAgentECommerceDataBrokerDealerData occurs. */
    private List<AgentTemplateUpdateAgentECommerceDataBrokerDealerData> agentTemplateUpdateAgentECommerceDataBrokerDealerData;
  
    /** List to support AgentTemplateUpdateAgentECommerceDataClientCentricData occurs. */
    private List<AgentTemplateUpdateAgentECommerceDataClientCentricData> agentTemplateUpdateAgentECommerceDataClientCentricData;

    /**
	 * Default AgentTemplateUpdateAgentECommerceDataCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentTemplateUpdateAgentECommerceDataCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[3260];
        agentTemplateUpdateAgentECommerceDataBrokerDealerData = new FixedSizeArrayList<AgentTemplateUpdateAgentECommerceDataBrokerDealerData>(10);
        AgentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject agentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject = new AgentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject();
        for (int i=0; i<10; i++) {
            int start = 0 + (i * 66);
            int end = start + 66;
            replaceBytes(start, end, agentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject.toBytes());
        }
        agentTemplateUpdateAgentECommerceDataClientCentricData = new FixedSizeArrayList<AgentTemplateUpdateAgentECommerceDataClientCentricData>(50);
        AgentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject agentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject = new AgentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject();
        for (int i=0; i<50; i++) {
            int start = 660 + (i * 52);
            int end = start + 52;
            replaceBytes(start, end, agentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject.toBytes());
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
        //bypass occurs group agentTemplateUpdateAgentECommerceDataBrokerDealerData
        //bypass occurs group agentTemplateUpdateAgentECommerceDataClientCentricData

        initialized = true;
    }

    /**
	 * Create a AgentTemplateUpdateAgentECommerceDataCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentTemplateUpdateAgentECommerceDataCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 3260)
            throw new CopyObjectException("Invalid length for AgentTemplateUpdateAgentECommerceData copybook, length must be less than 3260 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentTemplateUpdateAgentECommerceDataBrokerDealerData = new FixedSizeArrayList<AgentTemplateUpdateAgentECommerceDataBrokerDealerData>(10);
        for (int i=0; i<10; i++) {
            int start = 0 + (i * 66);
            int end = start + 66;
            AgentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject agentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject = new AgentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject(userContext, getBytes(start, end));
            if (agentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject.isAgentTemplateUpdateAgentECommerceDataBrokerDealerDataPopulated())
                agentTemplateUpdateAgentECommerceDataBrokerDealerData.add(agentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject);
            else
                break;
        }
        agentTemplateUpdateAgentECommerceDataClientCentricData = new FixedSizeArrayList<AgentTemplateUpdateAgentECommerceDataClientCentricData>(50);
        for (int i=0; i<50; i++) {
            int start = 660 + (i * 52);
            int end = start + 52;
            AgentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject agentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject = new AgentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject(userContext, getBytes(start, end));
            if (agentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject.isAgentTemplateUpdateAgentECommerceDataClientCentricDataPopulated())
                agentTemplateUpdateAgentECommerceDataClientCentricData.add(agentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject);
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
		return "CXGDOAPC";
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
        for (int i=0; i<agentTemplateUpdateAgentECommerceDataBrokerDealerData.size(); i++) {
            int start = 0 + (i * 66);
            int end = start + 66;
            replaceBytes(start, end, ((AgentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject)agentTemplateUpdateAgentECommerceDataBrokerDealerData.get(i)).toBytes());
        }
        
        AgentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject agentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject = new AgentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject();
        for (int i=agentTemplateUpdateAgentECommerceDataBrokerDealerData.size(); i<10; i++) {
            int start = 0 + (i * 66);
            int end = start + 66;
            replaceBytes(start, end, agentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject.toBytes());
        }
        for (int i=0; i<agentTemplateUpdateAgentECommerceDataClientCentricData.size(); i++) {
            int start = 660 + (i * 52);
            int end = start + 52;
            replaceBytes(start, end, ((AgentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject)agentTemplateUpdateAgentECommerceDataClientCentricData.get(i)).toBytes());
        }
        
        AgentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject agentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject = new AgentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject();
        for (int i=agentTemplateUpdateAgentECommerceDataClientCentricData.size(); i<50; i++) {
            int start = 660 + (i * 52);
            int end = start + 52;
            replaceBytes(start, end, agentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get List supporting agentTemplateUpdateAgentECommerceDataBrokerDealerData occurs.
	 * @return the list supporting agentTemplateUpdateAgentECommerceDataBrokerDealerData occurs.
	 */
    public List<AgentTemplateUpdateAgentECommerceDataBrokerDealerData> getAgentTemplateUpdateAgentECommerceDataBrokerDealerData() {
        return agentTemplateUpdateAgentECommerceDataBrokerDealerData;
    }
    
    /**
     * Create an new instance of AgentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentTemplateUpdateAgentECommerceDataBrokerDealerData createAgentTemplateUpdateAgentECommerceDataBrokerDealerData() 
        throws CopyObjectException
    {
        AgentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject obj = new AgentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentTemplateUpdateAgentECommerceDataBrokerDealerDataCopyObject from List supporting agentTemplateUpdateAgentECommerceDataBrokerDealerData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentTemplateUpdateAgentECommerceDataBrokerDealerData(AgentTemplateUpdateAgentECommerceDataBrokerDealerData value) {
        return agentTemplateUpdateAgentECommerceDataBrokerDealerData.remove(value);
    }
    
    /**
     * Get List supporting agentTemplateUpdateAgentECommerceDataClientCentricData occurs.
	 * @return the list supporting agentTemplateUpdateAgentECommerceDataClientCentricData occurs.
	 */
    public List<AgentTemplateUpdateAgentECommerceDataClientCentricData> getAgentTemplateUpdateAgentECommerceDataClientCentricData() {
        return agentTemplateUpdateAgentECommerceDataClientCentricData;
    }
    
    /**
     * Create an new instance of AgentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentTemplateUpdateAgentECommerceDataClientCentricData createAgentTemplateUpdateAgentECommerceDataClientCentricData() 
        throws CopyObjectException
    {
        AgentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject obj = new AgentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentTemplateUpdateAgentECommerceDataClientCentricDataCopyObject from List supporting agentTemplateUpdateAgentECommerceDataClientCentricData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentTemplateUpdateAgentECommerceDataClientCentricData(AgentTemplateUpdateAgentECommerceDataClientCentricData value) {
        return agentTemplateUpdateAgentECommerceDataClientCentricData.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getAgentTemplateUpdateAgentECommerceDataBrokerDealerData(), e);
        validate(getAgentTemplateUpdateAgentECommerceDataClientCentricData(), e);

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
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentTemplateUpdateAgentECommerceDataBrokerDealerData", getAgentTemplateUpdateAgentECommerceDataBrokerDealerData()));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentTemplateUpdateAgentECommerceDataClientCentricData", getAgentTemplateUpdateAgentECommerceDataClientCentricData()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("AgentTemplateUpdateAgentECommerceDataBrokerDealerData", getAgentTemplateUpdateAgentECommerceDataBrokerDealerData());
        builder.append("AgentTemplateUpdateAgentECommerceDataClientCentricData", getAgentTemplateUpdateAgentECommerceDataClientCentricData());
        return builder.toString();
	}
}
