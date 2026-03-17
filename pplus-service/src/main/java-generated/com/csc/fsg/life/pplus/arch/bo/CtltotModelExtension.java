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
public interface CtltotModelExtension 
{
	/**
	 *  Get the value of lastChgOperator
	 */
    @MetaData (size=40, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ExternalTotals", fullBoName="CtltotModel.lastChgOperator")
	public String getLastChgOperator();
	
	/**
	 *  Get the value of processFileId
	 */
    @MetaData (size=40, required=false, avref="ProcessFile")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ExternalTotals", fullBoName="CtltotModel.processFileId")
	public String getProcessFileId();
	
	/**
	 *  Get the value of recordCount
	 */
    @MetaData (size=15, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ExternalTotals", fullBoName="CtltotModel.recordCount")
	public String getRecordCount();
	
}