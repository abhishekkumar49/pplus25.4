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
public interface AcrHindexModelExtension 
{
	/**
	 *  Get the value of advancePlanCode
	 */
    @MetaData (size=60, required=false, avref="advancePlanCode")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="AcrHindexModel.advancePlanCode")
	public String getAdvancePlanCode();
	
	/**
	 *  Get the value of agentProfile
	 */
    @MetaData (size=26, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="AcrHindexModel.agentProfile")
	public String getAgentProfile();
	
	/**
	 *  Get the value of contractTypeCode
	 */
    @MetaData (size=25, required=false, avref="ContractTypeCode")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PolicyServicingProducer", fullBoName="AcrHindexModel.contractTypeCode")
	public String getContractTypeCode();
	
	/**
	 *  Get the value of superiorAgentId
	 */
    @MetaData (size=10, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PolicyServicingProducer", fullBoName="AcrHindexModel.superiorAgentId")
	public String getSuperiorAgentId();
	
	/**
	 *  Get the value of superiorAgtPro
	 */
    @MetaData (size=26, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="PolicyServicingProducer", fullBoName="AcrHindexModel.superiorAgtPro")
	public String getSuperiorAgtPro();
	
	/**
	 *  Get the value of userArea1
	 */
    @MetaData (size=60, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="AgreementInquiryMaintenance", fullBoName="AcrHindexModel.userArea1")
	public String getUserArea1();
	
}