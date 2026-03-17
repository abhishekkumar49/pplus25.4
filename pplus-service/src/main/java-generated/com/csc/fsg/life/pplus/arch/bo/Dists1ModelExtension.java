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
public interface Dists1ModelExtension 
{
	/**
	 *  Get the value of compElemntOrGrp
	 */
    @MetaData (size=6, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="TemplateDistributionIndex", fullBoName="Dists1Model.compElemntOrGrp")
	public String getCompElemntOrGrp();
	
	/**
	 *  Get the value of compElemntOrGrpDisplayValue
	 */
    @MetaData (size=30, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerDistributionTableIndex", fullBoName="Dists1Model.compElemntOrGrpDisplayValue")
	public String getCompElemntOrGrpDisplayValue();
	
	/**
	 *  Get the value of credtPyeeAgtId
	 */
    @MetaData (size=10, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerDistributionTableIndex", fullBoName="Dists1Model.credtPyeeAgtId")
	public String getCredtPyeeAgtId();
	
	/**
	 *  Get the value of percentSplit
	 */
    @MetaData (size=3, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="TemplateDistributionIndex", fullBoName="Dists1Model.percentSplit")
	public String getPercentSplit();
	
	/**
	 *  Get the value of productOrGroup
	 */
    @MetaData (size=8, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="TemplateDistributionIndex", fullBoName="Dists1Model.productOrGroup")
	public String getProductOrGroup();
	
	/**
	 *  Get the value of productOrGroupDisplayValue
	 */
    @MetaData (size=30, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerDistributionTableIndex", fullBoName="Dists1Model.productOrGroupDisplayValue")
	public String getProductOrGroupDisplayValue();
	
}