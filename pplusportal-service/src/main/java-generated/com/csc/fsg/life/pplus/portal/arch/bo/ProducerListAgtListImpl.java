package com.csc.fsg.life.pplus.portal.arch.bo;

import java.io.*;
import java.util.*;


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
public class ProducerListAgtListImpl extends BaseBusinessObject implements ProducerListAgtList {

	protected String companyCode;
	protected String agentId;
	protected String specialConsiderations;
	protected String agencyNumber;
	protected String agentStatus;
	protected String agentName;
	protected String agentNPN;

    /**
     *  Set the value of companyCode
     */
	public void setCompanyCode(String value)
	{
		companyCode = value;
	}
	
	/**
	 *  Get the value of companyCode
 	 */
	public String getCompanyCode()
	{
		return companyCode;
	}
    /**
     *  Set the value of agentId
     */
	public void setAgentId(String value)
	{
		agentId = value;
	}
	
	/**
	 *  Get the value of agentId
 	 */
	public String getAgentId()
	{
		return agentId;
	}
    /**
     *  Set the value of specialConsiderations
     */
	public void setSpecialConsiderations(String value)
	{
		specialConsiderations = value;
	}
	
	/**
	 *  Get the value of specialConsiderations
 	 */
	public String getSpecialConsiderations()
	{
		return specialConsiderations;
	}
    /**
     *  Set the value of agencyNumber
     */
	public void setAgencyNumber(String value)
	{
		agencyNumber = value;
	}
	
	/**
	 *  Get the value of agencyNumber
 	 */
	public String getAgencyNumber()
	{
		return agencyNumber;
	}
    /**
     *  Set the value of agentStatus
     */
	public void setAgentStatus(String value)
	{
		agentStatus = value;
	}
	
	/**
	 *  Get the value of agentStatus
 	 */
	public String getAgentStatus()
	{
		return agentStatus;
	}
    /**
     *  Set the value of agentName
     */
	public void setAgentName(String value)
	{
		agentName = value;
	}
	
	/**
	 *  Get the value of agentName
 	 */
	public String getAgentName()
	{
		return agentName;
	}
    /**
     *  Set the value of agentNPN
     */
	public void setAgentNPN(String value)
	{
		agentNPN = value;
	}
	
	/**
	 *  Get the value of agentNPN
 	 */
	public String getAgentNPN()
	{
		return agentNPN;
	}

}