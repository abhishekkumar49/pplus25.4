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
public interface Tob2oModelExtension 
{
	/**
	 *  Get the value of agentRoleCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob2Rules.agentRoleCode")
	public String getAgentRoleCode();
	
	/**
	 *  Get the value of baseCovPlanCd
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob2Rules.baseCovPlanCd")
	public String getBaseCovPlanCd();
	
	/**
	 *  Get the value of commCalcRule
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob2Rules.commCalcRule")
	public String getCommCalcRule();
	
	/**
	 *  Get the value of commOption
	 */
    @MetaData (size=4, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob2Rules.commOption")
	public String getCommOption();
	
	/**
	 *  Get the value of commRateTbl1
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob2Rules.commRateTbl1")
	public String getCommRateTbl1();
	
	/**
	 *  Get the value of commRateTbl2
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob2Rules.commRateTbl2")
	public String getCommRateTbl2();
	
	/**
	 *  Get the value of commRateTbl3
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob2Rules.commRateTbl3")
	public String getCommRateTbl3();
	
	/**
	 *  Get the value of companyCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob2Rules.companyCode")
	public String getCompanyCode();
	
	/**
	 *  Get the value of contractType
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob2Rules.contractType")
	public String getContractType();
	
	/**
	 *  Get the value of expAllowRule
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob2Rules.expAllowRule")
	public String getExpAllowRule();
	
	/**
	 *  Get the value of expAllowTbl
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob2Rules.expAllowTbl")
	public String getExpAllowTbl();
	
	/**
	 *  Get the value of issueState
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob2Rules.issueState")
	public String getIssueState();
	
	/**
	 *  Get the value of productCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob2Rules.productCode")
	public String getProductCode();
	
	/**
	 *  Get the value of referralFee
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob2Rules.referralFee")
	public String getReferralFee();
	
	/**
	 *  Get the value of riaAllowTbl
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="Ob2Rules.riaAllowTbl")
	public String getRiaAllowTbl();
	
	/**
	 *  Get the value of userArea
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="Tob2oModel.userArea")
	public String getUserArea();
	
}