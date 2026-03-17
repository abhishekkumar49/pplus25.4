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
public interface PolhierPcrCovcommPolhies1Pcrs3ModelExtension 
{
	/**
	 *  Get the value of agentId
	 */
    @MetaData (size=10, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.agentId")
	public String getAgentId();
	
	/**
	 *  Get the value of agentProfile
	 */
    @MetaData (size=3, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.agentProfile")
	public String getAgentProfile();
	
	/**
	 *  Get the value of commRate
	 */
    @MetaData (size=11, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.commRate")
	public String getCommRate();
	
	/**
	 *  Get the value of companyCode
	 */
    @MetaData (size=3, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.companyCode")
	public String getCompanyCode();
	
	/**
	 *  Get the value of contractTypeCode
	 */
    @MetaData (size=25, required=false, avref="ContractTypeCode")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.contractTypeCode")
	public String getContractTypeCode();
	
	/**
	 *  Get the value of defaultServicingAgent
	 */
    @MetaData (size=10, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.defaultServicingAgent")
	public String getDefaultServicingAgent();
	
	/**
	 *  Get the value of hierarchyLevel
	 */
    @MetaData (size=2, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.hierarchyLevel")
	public String getHierarchyLevel();
	
	/**
	 *  Get the value of issueState
	 */
    @MetaData (size=20, required=false, avref="StateCode")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.issueState")
	public String getIssueState();
	
	/**
	 *  Get the value of level1AgentId
	 */
    @MetaData (size=10, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.level1AgentId")
	public String getLevel1AgentId();
	
	/**
	 *  Get the value of level1AgentPro
	 */
    @MetaData (size=3, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.level1AgentPro")
	public String getLevel1AgentPro();
	
	/**
	 *  Get the value of lvl1AgentRoleCd
	 */
    @MetaData (size=2, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.lvl1AgentRoleCd")
	public String getLvl1AgentRoleCd();
	
	/**
	 *  Get the value of planCode
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.planCode")
	public String getPlanCode();
	
	/**
	 *  Get the value of policyNumber
	 */
    @MetaData (size=15, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.policyNumber")
	public String getPolicyNumber();
	
	/**
	 *  Get the value of policyStatus
	 */
    @MetaData (size=25, required=false, avref="PolicyStatus")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.policyStatus")
	public String getPolicyStatus();
	
	/**
	 *  Get the value of producerGrpCode
	 */
    @MetaData (size=2, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.producerGrpCode")
	public String getProducerGrpCode();
	
	/**
	 *  Get the value of productGrouping
	 */
    @MetaData (size=25, required=false, avref="PRODUCT_GROUPING")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.productGrouping")
	public String getProductGrouping();
	
	/**
	 *  Get the value of productLine
	 */
    @MetaData (size=25, required=false, avref="PRODUCT_LINE")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.productLine")
	public String getProductLine();
	
	/**
	 *  Get the value of residentState
	 */
    @MetaData (size=20, required=false, avref="StateCode")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.residentState")
	public String getResidentState();
	
	/**
	 *  Get the value of skipCalcInd
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.skipCalcInd")
	public String getSkipCalcInd();
	
	/**
	 *  Get the value of tblEntryOride
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.tblEntryOride")
	public String getTblEntryOride();
	
	/**
	 *  Get the value of validationInd
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerAccountList", fullBoName="PolhierPcrCovcommPolhies1Pcrs3Model.validationInd")
	public String getValidationInd();
	
}