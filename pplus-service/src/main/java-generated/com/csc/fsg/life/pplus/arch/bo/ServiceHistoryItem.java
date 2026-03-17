package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingMetadata.MaskOptionType;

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
public interface ServiceHistoryItem extends UserContextAware {
	
	/**
	 *  Set the value of serviceHistoryItem
	 */
	public void setServiceHistoryItem(List<ServiceHistoryItem> value);
	
	/**
	 *  Get the value of serviceHistoryItem
	 */
	public List<ServiceHistoryItem> getServiceHistoryItem();
	/**
	 *  Set the value of eventId
	 */
	public void setEventId(String value);
	
	/**
	 *  Get the value of eventId
	 */
    @MetaData (size=4, required=false)
	public String getEventId();
	/**
	 *  Set the value of eventName
	 */
	public void setEventName(String value);
	
	/**
	 *  Get the value of eventName
	 */
    @MetaData (size=30, required=false)
	public String getEventName();
	/**
	 *  Set the value of trxCode
	 */
	public void setTrxCode(String value);
	
	/**
	 *  Get the value of trxCode
	 */
    @MetaData (size=15, required=false)
	public String getTrxCode();
	/**
	 *  Set the value of realtimeInd
	 */
	public void setRealtimeInd(String value);
	
	/**
	 *  Get the value of realtimeInd
	 */
    @MetaData (size=1, required=false)
	public String getRealtimeInd();
	/**
	 *  Set the value of errorOverrideInd
	 */
	public void setErrorOverrideInd(String value);
	
	/**
	 *  Get the value of errorOverrideInd
	 */
    @MetaData (size=1, required=false)
	public String getErrorOverrideInd();
	/**
	 *  Set the value of messageKey
	 */
	public void setMessageKey(String value);
	
	/**
	 *  Get the value of messageKey
	 */
    @MetaData (size=10, required=false)
	public String getMessageKey();
	/**
	 *  Set the value of status
	 */
	public void setStatus(String value);
	
	/**
	 *  Get the value of status
	 */
    @MetaData (size=4, required=false)
	public String getStatus();
	/**
	 *  Set the value of eventTime
	 */
	public void setEventTime(String value);
	
	/**
	 *  Get the value of eventTime
	 */
    @MetaData (size=10, required=false)
	public String getEventTime();
	/**
	 *  Set the value of errors
	 */
	public void setErrors(String value);
	
	/**
	 *  Get the value of errors
	 */
    @MetaData (size=30, required=false)
	public String getErrors();
}