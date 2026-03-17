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
public interface Acrs1ModelExtension 
{
	/**
	 *  Get the value of agentId
	 */
    @MetaData (size=10, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="RateOverrides.agentId")
	public String getAgentId();
	
	/**
	 *  Get the value of agentProfile
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="RateOverrides.agentProfile")
	public String getAgentProfile();
	
	/**
	 *  Get the value of companyCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="RateOverrides.companyCode")
	public String getCompanyCode();
	
	/**
	 *  Get the value of coveragePlanCode
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="RateOverrides.coveragePlanCode")
	public String getCoveragePlanCode();
	
	/**
	 *  Get the value of productCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="RateOverrides.productCode")
	public String getProductCode();
	
	/**
	 *  Get the value of tblEntOride
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="RateOverrides.tblEntOride")
	public String getTblEntOride();
	
}