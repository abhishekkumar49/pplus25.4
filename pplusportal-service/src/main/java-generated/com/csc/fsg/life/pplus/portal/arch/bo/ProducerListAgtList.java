package com.csc.fsg.life.pplus.portal.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingMetadata.MaskOptionType;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.pplus.portal.arch.bo.*;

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
public interface ProducerListAgtList extends UserContextAware {
	
	/**
	 *  Set the value of companyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Get the value of companyCode
	 */
    @MetaData (size=2, required=false)
	public String getCompanyCode();
	/**
	 *  Set the value of agentId
	 */
	public void setAgentId(String value);
	
	/**
	 *  Get the value of agentId
	 */
    @MetaData (size=5, required=false)
	public String getAgentId();
	/**
	 *  Set the value of specialConsiderations
	 */
	public void setSpecialConsiderations(String value);
	
	/**
	 *  Get the value of specialConsiderations
	 */
    @MetaData (size=60, required=false)
	public String getSpecialConsiderations();
	/**
	 *  Set the value of agencyNumber
	 */
	public void setAgencyNumber(String value);
	
	/**
	 *  Get the value of agencyNumber
	 */
    @MetaData (size=2, required=false)
	public String getAgencyNumber();
	/**
	 *  Set the value of agentStatus
	 */
	public void setAgentStatus(String value);
	
	/**
	 *  Get the value of agentStatus
	 */
    @MetaData (size=10, required=false, avref="ProducerStatus")
	public String getAgentStatus();
	/**
	 *  Set the value of agentName
	 */
	public void setAgentName(String value);
	
	/**
	 *  Get the value of agentName
	 */
    @MetaData (size=80, required=false)
	public String getAgentName();
	/**
	 *  Set the value of agentNPN
	 */
	public void setAgentNPN(String value);
	
	/**
	 *  Get the value of agentNPN
	 */
    @MetaData (size=10, required=false)
	public String getAgentNPN();
}