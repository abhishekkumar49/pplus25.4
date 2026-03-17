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
public interface ContractModelExtension 
{
	/**
	 *  Get the value of abcQualifier
	 */
    @MetaData (size=8, required=false, avref="AbcQualifier")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ContractsMaintenance", fullBoName="ContractModel.abcQualifier")
	public String getAbcQualifier();
	
	/**
	 *  Get the value of contractType
	 */
    @MetaData (size=25, required=false, avref="ContractTypeCode")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ContractsMaintenance", fullBoName="ContractModel.contractType")
	public String getContractType();
	
	/**
	 *  Get the value of statusCode
	 */
    @MetaData (size=10, required=false, avref="ContractStatusCode")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ContractsMaintenance", fullBoName="ContractModel.statusCode")
	public String getStatusCode();
	
}