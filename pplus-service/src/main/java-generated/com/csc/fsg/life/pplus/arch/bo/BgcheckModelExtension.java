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
public interface BgcheckModelExtension 
{
	/**
	 *  Get the value of requestStatus
	 */
    @MetaData (size=6, required=false, avref="RequestStatus")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerOnBoardingTemplate", fullBoName="BgcheckModel.requestStatus")
	public String getRequestStatus();
	
	/**
	 *  Get the value of requestType
	 */
    @MetaData (size=3, required=false, avref="RequestType")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerOnBoardingTemplate", fullBoName="BgcheckModel.requestType")
	public String getRequestType();
	
	/**
	 *  Get the value of results
	 */
    @MetaData (size=6, required=false, avref="Results")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerOnBoardingTemplate", fullBoName="BgcheckModel.results")
	public String getResults();
	
	/**
	 *  Get the value of vendor
	 */
    @MetaData (size=6, required=false, avref="Vendors")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerOnBoardingTemplate", fullBoName="BgcheckModel.vendor")
	public String getVendor();
	
}