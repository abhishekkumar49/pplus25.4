package com.csc.fsg.life.pplus.arch.bo;

import java.io.*;
import java.util.*;


import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.pplus.arch.bo.*;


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
public class MassTermIndexImpl extends BaseBusinessObject implements MassTermIndex {

	protected List<MassTermIndex> massTermIndex = new ArrayList<MassTermIndex>();
	protected boolean lastChangeOperator;
	protected String company;
	protected String producerId;
	protected String status;
	protected Double advanceBalance;

    /**
     *  Set the value of massTermIndex
     */
	public void setMassTermIndex(List<MassTermIndex> value)
	{
		massTermIndex = value;
	}
	
	/**
     *  Get the value of massTermIndex
     */
	public List<MassTermIndex> getMassTermIndex()
	{
		return massTermIndex;
	}
    /**
     *  Set the value of lastChangeOperator
     */
	public void setLastChangeOperator(boolean value)
	{
		lastChangeOperator = value;
	}
	
	/**
	 *  Get the value of lastChangeOperator
 	 */
	public boolean getLastChangeOperator()
	{
		return lastChangeOperator;
	}
    /**
     *  Set the value of company
     */
	public void setCompany(String value)
	{
		company = value;
	}
	
	/**
	 *  Get the value of company
 	 */
	public String getCompany()
	{
		return company;
	}
    /**
     *  Set the value of producerId
     */
	public void setProducerId(String value)
	{
		producerId = value;
	}
	
	/**
	 *  Get the value of producerId
 	 */
	public String getProducerId()
	{
		return producerId;
	}
    /**
     *  Set the value of status
     */
	public void setStatus(String value)
	{
		status = value;
	}
	
	/**
	 *  Get the value of status
 	 */
	public String getStatus()
	{
		return status;
	}
    /**
     *  Set the value of advanceBalance
     */
	public void setAdvanceBalance(Double value)
	{
		advanceBalance = value;
	}
	
	/**
	 *  Get the value of advanceBalance
 	 */
	public Double getAdvanceBalance()
	{
		return advanceBalance;
	}

}