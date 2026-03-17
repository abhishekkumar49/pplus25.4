package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.*;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingKey.MaskedFieldType;

import com.csc.fsg.life.biz.bo.*;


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
 * Copyright (c) 1994 - 2023 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
@SuppressWarnings("unused")
public interface PerformanceActivityModelPresentationExtension 
{
	/**
	 *  Get the value of activityId
	 */
    @MetaData (size=20, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PerformanceLog", fullBoName="ActivityList.activityId")
	public String getActivityId();
	
	/**
	 *  Get the value of beginTimestampDisplay
	 */
    @MetaData (size=26, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PerformanceLog", fullBoName="ActivityList.beginTimestampDisplay")
	public String getBeginTimestampDisplay();
	
	/**
	 *  Get the value of location
	 */
    @MetaData (size=100, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PerformanceLog", fullBoName="ActivityList.location")
	public String getLocation();
	
	/**
	 *  Get the value of userId
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PerformanceLog", fullBoName="ActivityList.userId")
	public String getUserId();
	
}