package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingMetadata.MaskOptionType;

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
public interface MassTermIndex extends UserContextAware {
	
	/**
	 *  Set the value of massTermIndex
	 */
	public void setMassTermIndex(List<MassTermIndex> value);
	
	/**
	 *  Get the value of massTermIndex
	 */
	public List<MassTermIndex> getMassTermIndex();
	/**
	 *  Set the value of lastChangeOperator
	 */
	public void setLastChangeOperator(boolean value);
	
	/**
	 *  Get the value of lastChangeOperator
	 */
    @MetaData (size=1, required=false)
	public boolean getLastChangeOperator();
	/**
	 *  Set the value of company
	 */
	public void setCompany(String value);
	
	/**
	 *  Get the value of company
	 */
    @MetaData (size=10, required=false)
	public String getCompany();
	/**
	 *  Set the value of producerId
	 */
	public void setProducerId(String value);
	
	/**
	 *  Get the value of producerId
	 */
    @MetaData (size=10, required=false)
	public String getProducerId();
	/**
	 *  Set the value of status
	 */
	public void setStatus(String value);
	
	/**
	 *  Get the value of status
	 */
    @MetaData (size=10, required=false)
	public String getStatus();
	/**
	 *  Set the value of advanceBalance
	 */
	public void setAdvanceBalance(Double value);
	
	/**
	 *  Get the value of advanceBalance
	 */
    @MetaData (size=9, scale=2, required=false)
	public Double getAdvanceBalance();
}