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
public class ProducerPaymentRecordsApayOccursDataImpl extends BaseBusinessObject implements ProducerPaymentRecordsApayOccursData {

	protected String policyNumber;
	protected Date processDate;
	protected String transId;
	protected String reversalCode;
	protected String contraPremiumInd;
	protected String payorID;
	protected String paidAgentNumber;
	protected String paidAgentId;
	protected String distributionSplit;
	protected Double realAmountPaid;
	protected Double otherRealAmount;
	protected String paymentAccount;
	protected String postingAmountSign;
	protected String distribAgentId;
	protected String heldIndicator;
	protected Date effectiveDate;

    /**
     *  Set the value of policyNumber
     */
	public void setPolicyNumber(String value)
	{
		policyNumber = value;
	}
	
	/**
	 *  Get the value of policyNumber
 	 */
	public String getPolicyNumber()
	{
		return policyNumber;
	}
    /**
     *  Set the value of processDate
     */
	public void setProcessDate(Date value)
	{
		processDate = value;
	}
	
	/**
	 *  Get the value of processDate
 	 */
	public Date getProcessDate()
	{
		return processDate;
	}
    /**
     *  Set the value of transId
     */
	public void setTransId(String value)
	{
		transId = value;
	}
	
	/**
	 *  Get the value of transId
 	 */
	public String getTransId()
	{
		return transId;
	}
    /**
     *  Set the value of reversalCode
     */
	public void setReversalCode(String value)
	{
		reversalCode = value;
	}
	
	/**
	 *  Get the value of reversalCode
 	 */
	public String getReversalCode()
	{
		return reversalCode;
	}
    /**
     *  Set the value of contraPremiumInd
     */
	public void setContraPremiumInd(String value)
	{
		contraPremiumInd = value;
	}
	
	/**
	 *  Get the value of contraPremiumInd
 	 */
	public String getContraPremiumInd()
	{
		return contraPremiumInd;
	}
    /**
     *  Set the value of payorID
     */
	public void setPayorID(String value)
	{
		payorID = value;
	}
	
	/**
	 *  Get the value of payorID
 	 */
	public String getPayorID()
	{
		return payorID;
	}
    /**
     *  Set the value of paidAgentNumber
     */
	public void setPaidAgentNumber(String value)
	{
		paidAgentNumber = value;
	}
	
	/**
	 *  Get the value of paidAgentNumber
 	 */
	public String getPaidAgentNumber()
	{
		return paidAgentNumber;
	}
    /**
     *  Set the value of paidAgentId
     */
	public void setPaidAgentId(String value)
	{
		paidAgentId = value;
	}
	
	/**
	 *  Get the value of paidAgentId
 	 */
	public String getPaidAgentId()
	{
		return paidAgentId;
	}
    /**
     *  Set the value of distributionSplit
     */
	public void setDistributionSplit(String value)
	{
		distributionSplit = value;
	}
	
	/**
	 *  Get the value of distributionSplit
 	 */
	public String getDistributionSplit()
	{
		return distributionSplit;
	}
    /**
     *  Set the value of realAmountPaid
     */
	public void setRealAmountPaid(Double value)
	{
		realAmountPaid = value;
	}
	
	/**
	 *  Get the value of realAmountPaid
 	 */
	public Double getRealAmountPaid()
	{
		return realAmountPaid;
	}
    /**
     *  Set the value of otherRealAmount
     */
	public void setOtherRealAmount(Double value)
	{
		otherRealAmount = value;
	}
	
	/**
	 *  Get the value of otherRealAmount
 	 */
	public Double getOtherRealAmount()
	{
		return otherRealAmount;
	}
    /**
     *  Set the value of paymentAccount
     */
	public void setPaymentAccount(String value)
	{
		paymentAccount = value;
	}
	
	/**
	 *  Get the value of paymentAccount
 	 */
	public String getPaymentAccount()
	{
		return paymentAccount;
	}
    /**
     *  Set the value of postingAmountSign
     */
	public void setPostingAmountSign(String value)
	{
		postingAmountSign = value;
	}
	
	/**
	 *  Get the value of postingAmountSign
 	 */
	public String getPostingAmountSign()
	{
		return postingAmountSign;
	}
    /**
     *  Set the value of distribAgentId
     */
	public void setDistribAgentId(String value)
	{
		distribAgentId = value;
	}
	
	/**
	 *  Get the value of distribAgentId
 	 */
	public String getDistribAgentId()
	{
		return distribAgentId;
	}
    /**
     *  Set the value of heldIndicator
     */
	public void setHeldIndicator(String value)
	{
		heldIndicator = value;
	}
	
	/**
	 *  Get the value of heldIndicator
 	 */
	public String getHeldIndicator()
	{
		return heldIndicator;
	}
    /**
     *  Set the value of effectiveDate
     */
	public void setEffectiveDate(Date value)
	{
		effectiveDate = value;
	}
	
	/**
	 *  Get the value of effectiveDate
 	 */
	public Date getEffectiveDate()
	{
		return effectiveDate;
	}

}