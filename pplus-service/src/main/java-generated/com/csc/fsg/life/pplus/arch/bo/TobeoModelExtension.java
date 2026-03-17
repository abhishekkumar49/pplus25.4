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
public interface TobeoModelExtension 
{
	/**
	 *  Get the value of abcValMethod
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObeRules.abcValMethod")
	public String getAbcValMethod();
	
	/**
	 *  Get the value of commOption
	 */
    @MetaData (size=4, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObeRules.commOption")
	public String getCommOption();
	
	/**
	 *  Get the value of companyCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObeRules.companyCode")
	public String getCompanyCode();
	
	/**
	 *  Get the value of covPlanCode
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObeRules.covPlanCode")
	public String getCovPlanCode();
	
	/**
	 *  Get the value of productCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObeRules.productCode")
	public String getProductCode();
	
	/**
	 *  Get the value of statCoCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObeRules.statCoCode")
	public String getStatCoCode();
	
	/**
	 *  Get the value of userArea
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobeoModel.userArea")
	public String getUserArea();
	
}