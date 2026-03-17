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
public interface TeamsModelExtension 
{
	/**
	 *  Get the value of teamID
	 */
    @MetaData (size=10, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="TeamID", fullBoName="TeamsModel.teamID")
	public String getTeamID();
	
	/**
	 *  Get the value of teamName
	 */
    @MetaData (size=35, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="TeamID", fullBoName="TeamsModel.teamName")
	public String getTeamName();
	
}