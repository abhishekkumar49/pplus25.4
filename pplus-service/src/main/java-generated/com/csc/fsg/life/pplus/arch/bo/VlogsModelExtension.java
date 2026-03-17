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
public interface VlogsModelExtension 
{
	/**
	 *  Get the value of logLabel
	 */
    @MetaData (size=15, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="MaintenanceEventLogItems.logLabel")
	public String getLogLabel();
	
	/**
	 *  Get the value of logSegAgencyId
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="VlogsModel.logSegAgencyId")
	public String getLogSegAgencyId();
	
	/**
	 *  Get the value of logSegAgentId
	 */
    @MetaData (size=10, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="VlogsModel.logSegAgentId")
	public String getLogSegAgentId();
	
	/**
	 *  Get the value of logSegAgentProfile
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="VlogsModel.logSegAgentProfile")
	public String getLogSegAgentProfile();
	
	/**
	 *  Get the value of logSegCompanyCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="VlogsModel.logSegCompanyCode")
	public String getLogSegCompanyCode();
	
	/**
	 *  Get the value of logSegContractType
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="VlogsModel.logSegContractType")
	public String getLogSegContractType();
	
	/**
	 *  Get the value of logSegErrorArea
	 */
    @MetaData (size=40, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="MaintenanceEventLogItems.logSegErrorArea")
	public String getLogSegErrorArea();
	
	/**
	 *  Get the value of logSegOriginatorCode
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="VlogsModel.logSegOriginatorCode")
	public String getLogSegOriginatorCode();
	
	/**
	 *  Get the value of logSegPolicyNumber
	 */
    @MetaData (size=15, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="VlogsModel.logSegPolicyNumber")
	public String getLogSegPolicyNumber();
	
	/**
	 *  Get the value of logSegStateCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="VlogsModel.logSegStateCode")
	public String getLogSegStateCode();
	
	/**
	 *  Get the value of logSegTaxId
	 */
    @MetaData (size=10, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="HostLogging", fullBoName="VlogsModel.logSegTaxId")
	public String getLogSegTaxId();
	
}