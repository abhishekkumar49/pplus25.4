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
public interface PolhierModelExtension 
{
	/**
	 *  Get the value of agentId
	 */
    @MetaData (size=10, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationAccumulators", fullBoName="PolhierModel.agentId")
	public String getAgentId();
	
	/**
	 *  Get the value of agentProfile
	 */
    @MetaData (size=3, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationAccumulators", fullBoName="PolhierModel.agentProfile")
	public String getAgentProfile();
	
	/**
	 *  Get the value of hierarchyLevel
	 */
    @MetaData (size=2, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationAccumulators", fullBoName="PolhierModel.hierarchyLevel")
	public String getHierarchyLevel();
	
	/**
	 *  Get the value of lvl1AgentRoleCd
	 */
    @MetaData (size=2, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationAccumulators", fullBoName="PolhierModel.lvl1AgentRoleCd")
	public String getLvl1AgentRoleCd();
	
	/**
	 *  Get the value of producerGrpCode
	 */
    @MetaData (size=2, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationAccumulators", fullBoName="PolhierModel.producerGrpCode")
	public String getProducerGrpCode();
	
}