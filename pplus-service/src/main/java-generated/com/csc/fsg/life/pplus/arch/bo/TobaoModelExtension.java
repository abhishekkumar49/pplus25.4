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
public interface TobaoModelExtension 
{
	/**
	 *  Get the value of ageDef
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.ageDef")
	public String getAgeDef();
	
	/**
	 *  Get the value of bandingDef
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.bandingDef")
	public String getBandingDef();
	
	/**
	 *  Get the value of bandingMethod
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.bandingMethod")
	public String getBandingMethod();
	
	/**
	 *  Get the value of basePlanCode
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.basePlanCode")
	public String getBasePlanCode();
	
	/**
	 *  Get the value of chrbkBasis
	 */
    @MetaData (size=4, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.chrbkBasis")
	public String getChrbkBasis();
	
	/**
	 *  Get the value of chrbkCntrl
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.chrbkCntrl")
	public String getChrbkCntrl();
	
	/**
	 *  Get the value of chrbkDurDef
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.chrbkDurDef")
	public String getChrbkDurDef();
	
	/**
	 *  Get the value of chrbkInd
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.chrbkInd")
	public String getChrbkInd();
	
	/**
	 *  Get the value of commRateDurDef
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.commRateDurDef")
	public String getCommRateDurDef();
	
	/**
	 *  Get the value of companyCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.companyCode")
	public String getCompanyCode();
	
	/**
	 *  Get the value of coverageInd
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.coverageInd")
	public String getCoverageInd();
	
	/**
	 *  Get the value of cusip
	 */
    @MetaData (size=9, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.cusip")
	public String getCusip();
	
	/**
	 *  Get the value of highWaterInd
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.highWaterInd")
	public String getHighWaterInd();
	
	/**
	 *  Get the value of premiumInd
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.premiumInd")
	public String getPremiumInd();
	
	/**
	 *  Get the value of productCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.productCode")
	public String getProductCode();
	
	/**
	 *  Get the value of productLine
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.productLine")
	public String getProductLine();
	
	/**
	 *  Get the value of productTypeCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.productTypeCode")
	public String getProductTypeCode();
	
	/**
	 *  Get the value of riaInd
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.riaInd")
	public String getRiaInd();
	
	/**
	 *  Get the value of tableSubset
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="ObaRules.tableSubset")
	public String getTableSubset();
	
	/**
	 *  Get the value of userArea
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobaoModel.userArea")
	public String getUserArea();
	
}