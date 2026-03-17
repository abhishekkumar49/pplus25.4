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
public interface TobhoModelExtension 
{
	/**
	 *  Get the value of amlVr
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.amlVr")
	public String getAmlVr();
	
	/**
	 *  Get the value of appSignStateVr
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.appSignStateVr")
	public String getAppSignStateVr();
	
	/**
	 *  Get the value of businessEvent
	 */
    @MetaData (size=4, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.businessEvent")
	public String getBusinessEvent();
	
	/**
	 *  Get the value of companyCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.companyCode")
	public String getCompanyCode();
	
	/**
	 *  Get the value of finraVr
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.finraVr")
	public String getFinraVr();
	
	/**
	 *  Get the value of genProdTrngVr
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.genProdTrngVr")
	public String getGenProdTrngVr();
	
	/**
	 *  Get the value of initialPaidInd
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.initialPaidInd")
	public String getInitialPaidInd();
	
	/**
	 *  Get the value of issueState
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.issueState")
	public String getIssueState();
	
	/**
	 *  Get the value of issueStateVr
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.issueStateVr")
	public String getIssueStateVr();
	
	/**
	 *  Get the value of nationalRegGpt
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.nationalRegGpt")
	public String getNationalRegGpt();
	
	/**
	 *  Get the value of nationalRegLic
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.nationalRegLic")
	public String getNationalRegLic();
	
	/**
	 *  Get the value of nonRsdntCtyVr
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.nonRsdntCtyVr")
	public String getNonRsdntCtyVr();
	
	/**
	 *  Get the value of payNameType
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.payNameType")
	public String getPayNameType();
	
	/**
	 *  Get the value of planCode
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.planCode")
	public String getPlanCode();
	
	/**
	 *  Get the value of polDelStateVr
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.polDelStateVr")
	public String getPolDelStateVr();
	
	/**
	 *  Get the value of productCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.productCode")
	public String getProductCode();
	
	/**
	 *  Get the value of residentStateVr
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.residentStateVr")
	public String getResidentStateVr();
	
	/**
	 *  Get the value of roleCode
	 */
    @MetaData (size=2, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.roleCode")
	public String getRoleCode();
	
	/**
	 *  Get the value of rsdntCountyVr
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.rsdntCountyVr")
	public String getRsdntCountyVr();
	
	/**
	 *  Get the value of statCompanyCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.statCompanyCode")
	public String getStatCompanyCode();
	
	/**
	 *  Get the value of trainingVr
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobhoModel.trainingVr")
	public String getTrainingVr();
	
}