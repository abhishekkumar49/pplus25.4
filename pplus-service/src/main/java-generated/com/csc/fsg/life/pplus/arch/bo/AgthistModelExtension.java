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
public interface AgthistModelExtension 
{
	/**
	 *  Get the value of agentId
	 */
    @MetaData (size=10, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PolicyHistory", fullBoName="AgthistModel.agentId")
	public String getAgentId();
	
	/**
	 *  Get the value of paidAgentProfile
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PolicyHistory", fullBoName="AgthistModel.paidAgentProfile")
	public String getPaidAgentProfile();
	
	/**
	 *  Get the value of paidAgtRoleCd
	 */
    @MetaData (size=2, required=false, avref="RoleCode")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PolicyHistory", fullBoName="AgthistModel.paidAgtRoleCd")
	public String getPaidAgtRoleCd();
	
	/**
	 *  Get the value of transId
	 */
    @MetaData (size=4, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PolicyHistory", fullBoName="AgthistModel.transId")
	public String getTransId();
	
}