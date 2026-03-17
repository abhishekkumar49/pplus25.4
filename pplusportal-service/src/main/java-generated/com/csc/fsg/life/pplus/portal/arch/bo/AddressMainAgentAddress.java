package com.csc.fsg.life.pplus.portal.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingMetadata.MaskOptionType;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.pplus.portal.producer.bo.*;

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
 * Copyright (c) 1994 - 2008 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
public interface AddressMainAgentAddress extends UserContextAware {
	
	/**
	 *  Set the value of addressTypeR
	 */
	public void setAddressTypeR(String value);
	
	/**
	 *  Get the value of addressTypeR
	 */
    @MetaData (size=2, required=false, avref="ACORDAddressType")
	public String getAddressTypeR();
	/**
	 *  Set the value of addressLine1
	 */
	public void setAddressLine1(String value);
	
	/**
	 *  Get the value of addressLine1
	 */
    @MetaData (size=20, required=false)
	public String getAddressLine1();
	/**
	 *  Set the value of cityCode
	 */
	public void setCityCode(String value);
	
	/**
	 *  Get the value of cityCode
	 */
    @MetaData (size=10, required=false)
	public String getCityCode();
	/**
	 *  Set the value of stateCode
	 */
	public void setStateCode(String value);
	
	/**
	 *  Get the value of stateCode
	 */
    @MetaData (size=10, required=false, avref="StateCode")
	public String getStateCode();
}