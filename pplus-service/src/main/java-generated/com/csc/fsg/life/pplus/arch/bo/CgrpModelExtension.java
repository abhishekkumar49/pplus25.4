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
public interface CgrpModelExtension 
{
	/**
	 *  Get the value of compEleShrtDesc
	 */
    @MetaData (size=6, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationElementTableIndex", fullBoName="CgrpModel.compEleShrtDesc")
	public String getCompEleShrtDesc();
	
	/**
	 *  Get the value of compElement
	 */
    @MetaData (size=6, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationElementTableIndex", fullBoName="CgrpModel.compElement")
	public String getCompElement();
	
	/**
	 *  Get the value of compElementDesc
	 */
    @MetaData (size=30, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationElementTableIndex", fullBoName="CgrpModel.compElementDesc")
	public String getCompElementDesc();
	
	/**
	 *  Get the value of companyCode
	 */
    @MetaData (size=3, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationElementTableIndex", fullBoName="CgrpModel.companyCode")
	public String getCompanyCode();
	
}