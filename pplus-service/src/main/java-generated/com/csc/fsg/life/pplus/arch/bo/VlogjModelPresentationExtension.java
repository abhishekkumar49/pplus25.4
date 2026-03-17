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
public interface VlogjModelPresentationExtension 
{
	/**
	 *  Get the value of logBegTimestampDisplay
	 */
    @MetaData (size=26, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PerformanceLog", fullBoName="ActivitySegment.logBegTimestampDisplay")
	public String getLogBegTimestampDisplay();
	
	/**
	 *  Get the value of logDeclaringClassDisplay
	 */
    @MetaData (size=100, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PerformanceLog", fullBoName="ActivitySegment.logDeclaringClassDisplay")
	public String getLogDeclaringClassDisplay();
	
	/**
	 *  Get the value of logEnclosingClassDisplay
	 */
    @MetaData (size=100, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PerformanceLog", fullBoName="ActivitySegment.logEnclosingClassDisplay")
	public String getLogEnclosingClassDisplay();
	
	/**
	 *  Get the value of logJavaMethod
	 */
    @MetaData (size=100, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PerformanceLog", fullBoName="ActivitySegment.logJavaMethod")
	public String getLogJavaMethod();
	
	/**
	 *  Get the value of logSegmentType
	 */
    @MetaData (size=2, required=false, avref="PerformanceSegmentType")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PerformanceLog", fullBoName="ActivitySegment.logSegmentType")
	public String getLogSegmentType();
	
}