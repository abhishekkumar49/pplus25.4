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
public interface ParticipantNumberModelExtension 
{
	/**
	 *  Get the value of extractType
	 */
    @MetaData (size=25, required=true, avref="CompExtractType")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ParticipantNumber", fullBoName="ParticipantNumberModel.extractType")
	public String getExtractType();
	
	/**
	 *  Get the value of partNumber
	 */
    @MetaData (size=10, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ParticipantNumber", fullBoName="ParticipantNumberModel.partNumber")
	public String getPartNumber();
	
	/**
	 *  Get the value of statCompanycode
	 */
    @MetaData (size=20, required=true, avref="StatCompanyCode")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ParticipantNumber", fullBoName="ParticipantNumberModel.statCompanycode")
	public String getStatCompanycode();
	
}