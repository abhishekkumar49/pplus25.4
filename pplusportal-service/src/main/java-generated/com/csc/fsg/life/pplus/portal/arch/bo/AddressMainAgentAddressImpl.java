package com.csc.fsg.life.pplus.portal.arch.bo;

import java.io.*;
import java.util.*;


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
public class AddressMainAgentAddressImpl extends BaseBusinessObject implements AddressMainAgentAddress {

	protected String addressTypeR;
	protected String addressLine1;
	protected String cityCode;
	protected String stateCode;

    /**
     *  Set the value of addressTypeR
     */
	public void setAddressTypeR(String value)
	{
		addressTypeR = value;
	}
	
	/**
	 *  Get the value of addressTypeR
 	 */
	public String getAddressTypeR()
	{
		return addressTypeR;
	}
    /**
     *  Set the value of addressLine1
     */
	public void setAddressLine1(String value)
	{
		addressLine1 = value;
	}
	
	/**
	 *  Get the value of addressLine1
 	 */
	public String getAddressLine1()
	{
		return addressLine1;
	}
    /**
     *  Set the value of cityCode
     */
	public void setCityCode(String value)
	{
		cityCode = value;
	}
	
	/**
	 *  Get the value of cityCode
 	 */
	public String getCityCode()
	{
		return cityCode;
	}
    /**
     *  Set the value of stateCode
     */
	public void setStateCode(String value)
	{
		stateCode = value;
	}
	
	/**
	 *  Get the value of stateCode
 	 */
	public String getStateCode()
	{
		return stateCode;
	}

}