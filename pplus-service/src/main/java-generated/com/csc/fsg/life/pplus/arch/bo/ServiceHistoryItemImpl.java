package com.csc.fsg.life.pplus.arch.bo;

import java.io.*;
import java.util.*;


import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.pplus.arch.bo.*;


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
public class ServiceHistoryItemImpl extends BaseBusinessObject implements ServiceHistoryItem {

	protected List<ServiceHistoryItem> serviceHistoryItem = new ArrayList<ServiceHistoryItem>();
	protected String eventId;
	protected String eventName;
	protected String trxCode;
	protected String realtimeInd;
	protected String errorOverrideInd;
	protected String messageKey;
	protected String status;
	protected String eventTime;
	protected String errors;

    /**
     *  Set the value of serviceHistoryItem
     */
	public void setServiceHistoryItem(List<ServiceHistoryItem> value)
	{
		serviceHistoryItem = value;
	}
	
	/**
     *  Get the value of serviceHistoryItem
     */
	public List<ServiceHistoryItem> getServiceHistoryItem()
	{
		return serviceHistoryItem;
	}
    /**
     *  Set the value of eventId
     */
	public void setEventId(String value)
	{
		eventId = value;
	}
	
	/**
	 *  Get the value of eventId
 	 */
	public String getEventId()
	{
		return eventId;
	}
    /**
     *  Set the value of eventName
     */
	public void setEventName(String value)
	{
		eventName = value;
	}
	
	/**
	 *  Get the value of eventName
 	 */
	public String getEventName()
	{
		return eventName;
	}
    /**
     *  Set the value of trxCode
     */
	public void setTrxCode(String value)
	{
		trxCode = value;
	}
	
	/**
	 *  Get the value of trxCode
 	 */
	public String getTrxCode()
	{
		return trxCode;
	}
    /**
     *  Set the value of realtimeInd
     */
	public void setRealtimeInd(String value)
	{
		realtimeInd = value;
	}
	
	/**
	 *  Get the value of realtimeInd
 	 */
	public String getRealtimeInd()
	{
		return realtimeInd;
	}
    /**
     *  Set the value of errorOverrideInd
     */
	public void setErrorOverrideInd(String value)
	{
		errorOverrideInd = value;
	}
	
	/**
	 *  Get the value of errorOverrideInd
 	 */
	public String getErrorOverrideInd()
	{
		return errorOverrideInd;
	}
    /**
     *  Set the value of messageKey
     */
	public void setMessageKey(String value)
	{
		messageKey = value;
	}
	
	/**
	 *  Get the value of messageKey
 	 */
	public String getMessageKey()
	{
		return messageKey;
	}
    /**
     *  Set the value of status
     */
	public void setStatus(String value)
	{
		status = value;
	}
	
	/**
	 *  Get the value of status
 	 */
	public String getStatus()
	{
		return status;
	}
    /**
     *  Set the value of eventTime
     */
	public void setEventTime(String value)
	{
		eventTime = value;
	}
	
	/**
	 *  Get the value of eventTime
 	 */
	public String getEventTime()
	{
		return eventTime;
	}
    /**
     *  Set the value of errors
     */
	public void setErrors(String value)
	{
		errors = value;
	}
	
	/**
	 *  Get the value of errors
 	 */
	public String getErrors()
	{
		return errors;
	}

}