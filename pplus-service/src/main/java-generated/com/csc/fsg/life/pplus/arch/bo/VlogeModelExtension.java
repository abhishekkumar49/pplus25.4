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
public interface VlogeModelExtension 
{
	/**
	 *  Get the value of logExtrAgentId
	 */
    @MetaData (size=10, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="ExtractLogItems.logExtrAgentId")
	public String getLogExtrAgentId();
	
	/**
	 *  Get the value of logExtrCompanyCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="ExtractLogItems.logExtrCompanyCode")
	public String getLogExtrCompanyCode();
	
	/**
	 *  Get the value of logExtrOriginatorCode
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="ExtractLogItems.logExtrOriginatorCode")
	public String getLogExtrOriginatorCode();
	
	/**
	 *  Get the value of logExtrPayTrxCode
	 */
    @MetaData (size=4, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="ExtractLogItems.logExtrPayTrxCode")
	public String getLogExtrPayTrxCode();
	
	/**
	 *  Get the value of logExtrPolicyNumber
	 */
    @MetaData (size=15, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="ExtractLogItems.logExtrPolicyNumber")
	public String getLogExtrPolicyNumber();
	
	/**
	 *  Get the value of logExtrProductCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="ExtractLogItems.logExtrProductCode")
	public String getLogExtrProductCode();
	
	/**
	 *  Get the value of logExtrTrxCode
	 */
    @MetaData (size=4, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="ExtractLogItems.logExtrTrxCode")
	public String getLogExtrTrxCode();
	
	/**
	 *  Get the value of logTaskId
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="ExtractLogItems.logTaskId")
	public String getLogTaskId();
	
}