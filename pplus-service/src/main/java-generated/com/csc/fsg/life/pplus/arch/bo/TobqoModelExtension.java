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
public interface TobqoModelExtension 
{
	/**
	 *  Get the value of agentRoleCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobqoModel.agentRoleCode")
	public String getAgentRoleCode();
	
	/**
	 *  Get the value of companyCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobqoModel.companyCode")
	public String getCompanyCode();
	
	/**
	 *  Get the value of detailCompElemnt
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobqoModel.detailCompElemnt")
	public String getDetailCompElemnt();
	
	/**
	 *  Get the value of payCode
	 */
    @MetaData (size=4, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobqoModel.payCode")
	public String getPayCode();
	
	/**
	 *  Get the value of premiumCategory
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobqoModel.premiumCategory")
	public String getPremiumCategory();
	
	/**
	 *  Get the value of productCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobqoModel.productCode")
	public String getProductCode();
	
	/**
	 *  Get the value of trxType
	 */
    @MetaData (size=4, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobqoModel.trxType")
	public String getTrxType();
	
	/**
	 *  Get the value of userArea
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobqoModel.userArea")
	public String getUserArea();
	
}