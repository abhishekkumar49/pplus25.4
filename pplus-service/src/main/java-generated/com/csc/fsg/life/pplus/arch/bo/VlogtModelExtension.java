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
public interface VlogtModelExtension 
{
	/**
	 *  Get the value of logItaxCompanyCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="BusinessRuleLogItems.logItaxCompanyCode")
	public String getLogItaxCompanyCode();
	
	/**
	 *  Get the value of logItaxFundNumber
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="BusinessRuleLogItems.logItaxFundNumber")
	public String getLogItaxFundNumber();
	
	/**
	 *  Get the value of logItaxIssueState
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="BusinessRuleLogItems.logItaxIssueState")
	public String getLogItaxIssueState();
	
	/**
	 *  Get the value of logItaxLob
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="BusinessRuleLogItems.logItaxLob")
	public String getLogItaxLob();
	
	/**
	 *  Get the value of logItaxPlanCode
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="BusinessRuleLogItems.logItaxPlanCode")
	public String getLogItaxPlanCode();
	
	/**
	 *  Get the value of logItaxProductCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="BusinessRuleLogItems.logItaxProductCode")
	public String getLogItaxProductCode();
	
	/**
	 *  Get the value of logItaxReturnStatus
	 */
    @MetaData (size=4, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="VlogtModel.logItaxReturnStatus")
	public String getLogItaxReturnStatus();
	
	/**
	 *  Get the value of logItaxTableId
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="BusinessRuleLogItems.logItaxTableId")
	public String getLogItaxTableId();
	
	/**
	 *  Get the value of logTaskId
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="BusinessRuleLogItems.logTaskId")
	public String getLogTaskId();
	
}