package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.biz.meta.MetaData;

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
public interface ProdHistDetail extends UserContextAware {
	
	/**
	 *  Set the value of prodHistDetail
	 */
	public void setProdHistDetail(List<ProdHistDetail> value);
	
	/**
	 *  Get the value of prodHistDetail
	 */
	public List<ProdHistDetail> getProdHistDetail();
	/**
	 *  Set the value of receiverId
	 */
	public void setReceiverId(String value);
	
	/**
	 *  Get the value of receiverId
	 */
    @MetaData (size=15, required=false)
	public String getReceiverId();
	/**
	 *  Set the value of statCompany
	 */
	public void setStatCompany(String value);
	
	/**
	 *  Get the value of statCompany
	 */
    @MetaData (size=3, required=false)
	public String getStatCompany();
	/**
	 *  Set the value of amountPaid
	 */
	public void setAmountPaid(Double value);
	
	/**
	 *  Get the value of amountPaid
	 */
    @MetaData (size=9, scale=2, required=false)
	public Double getAmountPaid();
	/**
	 *  Set the value of basicAmount
	 */
	public void setBasicAmount(Double value);
	
	/**
	 *  Get the value of basicAmount
	 */
    @MetaData (size=9, scale=2, required=false)
	public Double getBasicAmount();
	/**
	 *  Set the value of writingAgentId
	 */
	public void setWritingAgentId(String value);
	
	/**
	 *  Get the value of writingAgentId
	 */
    @MetaData (size=10, required=false)
	public String getWritingAgentId();
	/**
	 *  Set the value of writingAgentProfile
	 */
	public void setWritingAgentProfile(String value);
	
	/**
	 *  Get the value of writingAgentProfile
	 */
    @MetaData (size=3, required=false)
	public String getWritingAgentProfile();
	/**
	 *  Set the value of paidProducerProfile
	 */
	public void setPaidProducerProfile(String value);
	
	/**
	 *  Get the value of paidProducerProfile
	 */
    @MetaData (size=3, required=false)
	public String getPaidProducerProfile();
    
    /**
     *  Set the value of debitCreditCode
     */
	public void setDebitCreditCode(String value);
	
	/**
	 *  Get the value of debitCreditCode
 	 */
	@MetaData (size=1, required=false)
	public String getDebitCreditCode();
	
}