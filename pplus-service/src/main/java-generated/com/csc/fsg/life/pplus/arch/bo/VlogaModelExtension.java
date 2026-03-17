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
public interface VlogaModelExtension 
{
	/**
	 *  Get the value of logLabel
	 */
    @MetaData (size=15, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="TrxLogItems.logLabel")
	public String getLogLabel();
	
	/**
	 *  Get the value of logTrxAgentId
	 */
    @MetaData (size=10, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="TrxLogItems.logTrxAgentId")
	public String getLogTrxAgentId();
	
	/**
	 *  Get the value of logTrxCode
	 */
    @MetaData (size=4, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="TrxLogItems.logTrxCode")
	public String getLogTrxCode();
	
	/**
	 *  Get the value of logTrxCompanyCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="TrxLogItems.logTrxCompanyCode")
	public String getLogTrxCompanyCode();
	
	/**
	 *  Get the value of logTrxErrorArea
	 */
    @MetaData (size=40, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="TrxLogItems.logTrxErrorArea")
	public String getLogTrxErrorArea();
	
	/**
	 *  Get the value of logTrxOriginatorCode
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="TrxLogItems.logTrxOriginatorCode")
	public String getLogTrxOriginatorCode();
	
	/**
	 *  Get the value of logTrxPolicyNumber
	 */
    @MetaData (size=15, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="TrxLogItems.logTrxPolicyNumber")
	public String getLogTrxPolicyNumber();
	
	/**
	 *  Get the value of logTrxProductCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="TrxLogItems.logTrxProductCode")
	public String getLogTrxProductCode();
	
	/**
	 *  Get the value of logTrxReversalCode
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="TrxLogItems.logTrxReversalCode")
	public String getLogTrxReversalCode();
	
}