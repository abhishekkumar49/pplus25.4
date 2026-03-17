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
public interface TobnoModelExtension 
{
	/**
	 *  Get the value of companyCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobnoModel.companyCode")
	public String getCompanyCode();
	
	/**
	 *  Get the value of participation
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobnoModel.participation")
	public String getParticipation();
	
	/**
	 *  Get the value of payNameCode
	 */
    @MetaData (size=1, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobnoModel.payNameCode")
	public String getPayNameCode();
	
	/**
	 *  Get the value of regulation
	 */
    @MetaData (size=6, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobnoModel.regulation")
	public String getRegulation();
	
	/**
	 *  Get the value of stateCode
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobnoModel.stateCode")
	public String getStateCode();
	
	/**
	 *  Get the value of stateReciprocity1
	 */
    @MetaData (size=4, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobnoModel.stateReciprocity1")
	public String getStateReciprocity1();
	
	/**
	 *  Get the value of userArea
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobnoModel.userArea")
	public String getUserArea();
	
	/**
	 *  Get the value of windowsDays
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="CompensationBusinessRules", fullBoName="TobnoModel.windowsDays")
	public String getWindowsDays();
	
}