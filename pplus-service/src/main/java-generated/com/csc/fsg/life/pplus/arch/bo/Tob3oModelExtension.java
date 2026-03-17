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
public interface Tob3oModelExtension 
{
	/**
	 *  Get the value of businessType
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob3Rules.businessType")
	public String getBusinessType();
	
	/**
	 *  Get the value of commRateCode
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob3Rules.commRateCode")
	public String getCommRateCode();
	
	/**
	 *  Get the value of commRteVarCdeA
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob3Rules.commRteVarCdeA")
	public String getCommRteVarCdeA();
	
	/**
	 *  Get the value of commRteVarCdeB
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob3Rules.commRteVarCdeB")
	public String getCommRteVarCdeB();
	
	/**
	 *  Get the value of commRteVarCdeC
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob3Rules.commRteVarCdeC")
	public String getCommRteVarCdeC();
	
	/**
	 *  Get the value of commRteVarCdes
	 */
    @MetaData (size=7, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob3Rules.commRteVarCdes")
	public String getCommRteVarCdes();
	
	/**
	 *  Get the value of companyCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob3Rules.companyCode")
	public String getCompanyCode();
	
	/**
	 *  Get the value of entryDef
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob3Rules.entryDef")
	public String getEntryDef();
	
	/**
	 *  Get the value of insuredSex
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob3Rules.insuredSex")
	public String getInsuredSex();
	
	/**
	 *  Get the value of legendCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob3Rules.legendCode")
	public String getLegendCode();
	
	/**
	 *  Get the value of premiumClassCode
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob3Rules.premiumClassCode")
	public String getPremiumClassCode();
	
	/**
	 *  Get the value of specialClassCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob3Rules.specialClassCode")
	public String getSpecialClassCode();
	
	/**
	 *  Get the value of statCompCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob3Rules.statCompCode")
	public String getStatCompCode();
	
	/**
	 *  Get the value of tableSubset
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob3Rules.tableSubset")
	public String getTableSubset();
	
	/**
	 *  Get the value of trxType
	 */
    @MetaData (size=4, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob3Rules.trxType")
	public String getTrxType();
	
	/**
	 *  Get the value of userArea
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="Tob3oModel.userArea")
	public String getUserArea();
	
}