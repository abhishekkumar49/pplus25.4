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
public interface Tob4oModelExtension 
{
	/**
	 *  Get the value of advPlanCode
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.advPlanCode")
	public String getAdvPlanCode();
	
	/**
	 *  Get the value of advanceBasis
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.advanceBasis")
	public String getAdvanceBasis();
	
	/**
	 *  Get the value of agentRoleCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.agentRoleCode")
	public String getAgentRoleCode();
	
	/**
	 *  Get the value of asEarnedInd
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.asEarnedInd")
	public String getAsEarnedInd();
	
	/**
	 *  Get the value of billOptCd1
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.billOptCd1")
	public String getBillOptCd1();
	
	/**
	 *  Get the value of billOptCd2
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.billOptCd2")
	public String getBillOptCd2();
	
	/**
	 *  Get the value of billOptCd3
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.billOptCd3")
	public String getBillOptCd3();
	
	/**
	 *  Get the value of billOptCd4
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.billOptCd4")
	public String getBillOptCd4();
	
	/**
	 *  Get the value of billOptCd5
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.billOptCd5")
	public String getBillOptCd5();
	
	/**
	 *  Get the value of billOptCd6
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.billOptCd6")
	public String getBillOptCd6();
	
	/**
	 *  Get the value of companyCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.companyCode")
	public String getCompanyCode();
	
	/**
	 *  Get the value of covPlanCode
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.covPlanCode")
	public String getCovPlanCode();
	
	/**
	 *  Get the value of pctMonUseCode
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.pctMonUseCode")
	public String getPctMonUseCode();
	
	/**
	 *  Get the value of producerType
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.producerType")
	public String getProducerType();
	
	/**
	 *  Get the value of productCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.productCode")
	public String getProductCode();
	
	/**
	 *  Get the value of skipAdvCalc
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="Tob4oModel.skipAdvCalc")
	public String getSkipAdvCalc();
	
	/**
	 *  Get the value of trxType
	 */
    @MetaData (size=4, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob4Rules.trxType")
	public String getTrxType();
	
	/**
	 *  Get the value of userArea
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="Tob4oModel.userArea")
	public String getUserArea();
	
}