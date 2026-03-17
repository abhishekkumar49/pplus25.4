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
public class AddressMainImpl extends BaseBusinessObject implements AddressMain {

	protected List<AddressMainAgentAddress> addressMainAgentAddress = new ArrayList<AddressMainAgentAddress>();

    /**
     *  Set the value of addressMainAgentAddress
     */
	public void setAddressMainAgentAddress(List<AddressMainAgentAddress> value)
	{
		addressMainAgentAddress = value;
	}
	
	/**
     *  Get the value of addressMainAgentAddress
     */
	public List<AddressMainAgentAddress> getAddressMainAgentAddress()
	{
		return addressMainAgentAddress;
	}

}