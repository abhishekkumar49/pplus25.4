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
public interface VenextModelExtension 
{
	/**
	 *  Get the value of courseId
	 */
    @MetaData (size=6, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="VendorExtractRule", fullBoName="VenextModel.courseId")
	public String getCourseId();
	
	/**
	 *  Get the value of extractFrequency
	 */
    @MetaData (size=2, required=true, avref="ExtractFrequency")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="VendorExtractRule", fullBoName="VenextModel.extractFrequency")
	public String getExtractFrequency();
	
	/**
	 *  Get the value of extractType
	 */
    @MetaData (size=2, required=true, avref="ExtractType")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="VendorExtractRule", fullBoName="VenextModel.extractType")
	public String getExtractType();
	
	/**
	 *  Get the value of vendorCourseId
	 */
    @MetaData (size=6, required=true)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="VendorExtractRule", fullBoName="VenextModel.vendorCourseId")
	public String getVendorCourseId();
	
	/**
	 *  Get the value of vendorId
	 */
    @MetaData (size=2, required=true, avref="Vendor")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="VendorExtractRule", fullBoName="VenextModel.vendorId")
	public String getVendorId();
	
}