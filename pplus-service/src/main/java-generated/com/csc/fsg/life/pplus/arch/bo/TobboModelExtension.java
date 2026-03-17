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
public interface TobboModelExtension 
{
	/**
	 *  Get the value of basePlanCode
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.basePlanCode")
	public String getBasePlanCode();
	
	/**
	 *  Get the value of companyCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.companyCode")
	public String getCompanyCode();
	
	/**
	 *  Get the value of coveragePlanCd
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.coveragePlanCd")
	public String getCoveragePlanCd();
	
	/**
	 *  Get the value of flatExAccumInd
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.flatExAccumInd")
	public String getFlatExAccumInd();
	
	/**
	 *  Get the value of flatExAmtLimI
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.flatExAmtLimI")
	public String getFlatExAmtLimI();
	
	/**
	 *  Get the value of flatExCommCode
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.flatExCommCode")
	public String getFlatExCommCode();
	
	/**
	 *  Get the value of flatExDurLimI
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.flatExDurLimI")
	public String getFlatExDurLimI();
	
	/**
	 *  Get the value of ratFctrAmtInd
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.ratFctrAmtInd")
	public String getRatFctrAmtInd();
	
	/**
	 *  Get the value of ratFctrAmtLimI
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.ratFctrAmtLimI")
	public String getRatFctrAmtLimI();
	
	/**
	 *  Get the value of ratFctrCommCode
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.ratFctrCommCode")
	public String getRatFctrCommCode();
	
	/**
	 *  Get the value of ratFctrDurLimI
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.ratFctrDurLimI")
	public String getRatFctrDurLimI();
	
	/**
	 *  Get the value of spClsCommCode
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.spClsCommCode")
	public String getSpClsCommCode();
	
	/**
	 *  Get the value of spClsLimitInd
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.spClsLimitInd")
	public String getSpClsLimitInd();
	
	/**
	 *  Get the value of tableSubset
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.tableSubset")
	public String getTableSubset();
	
	/**
	 *  Get the value of userArea
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.userArea")
	public String getUserArea();
	
	/**
	 *  Get the value of variationCode1
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.variationCode1")
	public String getVariationCode1();
	
	/**
	 *  Get the value of variationCode2
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobboModel.variationCode2")
	public String getVariationCode2();
	
}