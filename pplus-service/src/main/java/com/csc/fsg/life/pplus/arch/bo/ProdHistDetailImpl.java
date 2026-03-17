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
public class ProdHistDetailImpl extends BaseBusinessObject implements ProdHistDetail {

	protected List<ProdHistDetail> prodHistDetail = new ArrayList<ProdHistDetail>();
	protected String receiverId;
	protected String statCompany;
	protected Double amountPaid;
	protected Double basicAmount;
	protected String writingAgentId;
	protected String writingAgentProfile;
	protected String paidProducerProfile;
	protected String debitCreditCode;

    /**
     *  Set the value of prodHistDetail
     */
	public void setProdHistDetail(List<ProdHistDetail> value)
	{
		prodHistDetail = value;
	}
	
	/**
     *  Get the value of prodHistDetail
     */
	public List<ProdHistDetail> getProdHistDetail()
	{
		return prodHistDetail;
	}
    /**
     *  Set the value of receiverId
     */
	public void setReceiverId(String value)
	{
		receiverId = value;
	}
	
	/**
	 *  Get the value of receiverId
 	 */
	public String getReceiverId()
	{
		return receiverId;
	}
    /**
     *  Set the value of statCompany
     */
	public void setStatCompany(String value)
	{
		statCompany = value;
	}
	
	/**
	 *  Get the value of statCompany
 	 */
	public String getStatCompany()
	{
		return statCompany;
	}
    /**
     *  Set the value of amountPaid
     */
	public void setAmountPaid(Double value)
	{
		amountPaid = value;
	}
	
	/**
	 *  Get the value of amountPaid
 	 */
	public Double getAmountPaid()
	{
		return amountPaid;
	}
    /**
     *  Set the value of basicAmount
     */
	public void setBasicAmount(Double value)
	{
		basicAmount = value;
	}
	
	/**
	 *  Get the value of basicAmount
 	 */
	public Double getBasicAmount()
	{
		return basicAmount;
	}
    /**
     *  Set the value of writingAgentId
     */
	public void setWritingAgentId(String value)
	{
		writingAgentId = value;
	}
	
	/**
	 *  Get the value of writingAgentId
 	 */
	public String getWritingAgentId()
	{
		return writingAgentId;
	}
    /**
     *  Set the value of writingAgentProfile
     */
	public void setWritingAgentProfile(String value)
	{
		writingAgentProfile = value;
	}
	
	/**
	 *  Get the value of writingAgentProfile
 	 */
	public String getWritingAgentProfile()
	{
		return writingAgentProfile;
	}
    /**
     *  Set the value of paidProducerProfile
     */
	public void setPaidProducerProfile(String value)
	{
		paidProducerProfile = value;
	}
	
	/**
	 *  Get the value of paidProducerProfile
 	 */
	public String getPaidProducerProfile()
	{
		return paidProducerProfile;
	}
	
	/**
     *  Set the value of debitCreditCode
     */
	public void setDebitCreditCode(String value)
	{
		debitCreditCode = value;
	}
	
	/**
	 *  Get the value of debitCreditCode
 	 */
	public String getDebitCreditCode()
	{
		return debitCreditCode;
	}

}