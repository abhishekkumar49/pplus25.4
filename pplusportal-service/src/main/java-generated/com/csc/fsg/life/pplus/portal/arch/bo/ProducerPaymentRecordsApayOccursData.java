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
public interface ProducerPaymentRecordsApayOccursData extends UserContextAware {
	
	/**
	 *  Set the value of policyNumber
	 */
	public void setPolicyNumber(String value);
	
	/**
	 *  Get the value of policyNumber
	 */
    @MetaData (size=15, required=false)
	public String getPolicyNumber();
	/**
	 *  Set the value of processDate
	 */
	public void setProcessDate(Date value);
	
	/**
	 *  Get the value of processDate
	 */
    @MetaData (size=8, required=false)
	public Date getProcessDate();
	/**
	 *  Set the value of transId
	 */
	public void setTransId(String value);
	
	/**
	 *  Get the value of transId
	 */
    @MetaData (size=4, required=false, avref="ACORDCommType")
	public String getTransId();
	/**
	 *  Set the value of reversalCode
	 */
	public void setReversalCode(String value);
	
	/**
	 *  Get the value of reversalCode
	 */
    @MetaData (size=1, required=false, avref="ACORDCommTrnType")
	public String getReversalCode();
	/**
	 *  Set the value of contraPremiumInd
	 */
	public void setContraPremiumInd(String value);
	
	/**
	 *  Get the value of contraPremiumInd
	 */
    @MetaData (size=1, required=false, avref="ContraPremIndicator")
	public String getContraPremiumInd();
	/**
	 *  Set the value of payorID
	 */
	public void setPayorID(String value);
	
	/**
	 *  Get the value of payorID
	 */
    @MetaData (size=10, required=false)
	public String getPayorID();
	/**
	 *  Set the value of paidAgentNumber
	 */
	public void setPaidAgentNumber(String value);
	
	/**
	 *  Get the value of paidAgentNumber
	 */
    @MetaData (size=13, required=false)
	public String getPaidAgentNumber();
	/**
	 *  Set the value of paidAgentId
	 */
	public void setPaidAgentId(String value);
	
	/**
	 *  Get the value of paidAgentId
	 */
    @MetaData (size=10, required=false)
	public String getPaidAgentId();
	/**
	 *  Set the value of distributionSplit
	 */
	public void setDistributionSplit(String value);
	
	/**
	 *  Get the value of distributionSplit
	 */
    @MetaData (size=10, required=false)
	public String getDistributionSplit();
	/**
	 *  Set the value of realAmountPaid
	 */
	public void setRealAmountPaid(Double value);
	
	/**
	 *  Get the value of realAmountPaid
	 */
    @MetaData (size=10, required=false)
	public Double getRealAmountPaid();
	/**
	 *  Set the value of otherRealAmount
	 */
	public void setOtherRealAmount(Double value);
	
	/**
	 *  Get the value of otherRealAmount
	 */
    @MetaData (size=9, scale=2, required=false)
	public Double getOtherRealAmount();
	/**
	 *  Set the value of paymentAccount
	 */
	public void setPaymentAccount(String value);
	
	/**
	 *  Get the value of paymentAccount
	 */
    @MetaData (size=10, required=false, avref="PaymentAccount")
	public String getPaymentAccount();
	/**
	 *  Set the value of postingAmountSign
	 */
	public void setPostingAmountSign(String value);
	
	/**
	 *  Get the value of postingAmountSign
	 */
    @MetaData (size=1, required=false, avref="PortalPlusMinus")
	public String getPostingAmountSign();
	/**
	 *  Set the value of distribAgentId
	 */
	public void setDistribAgentId(String value);
	
	/**
	 *  Get the value of distribAgentId
	 */
    @MetaData (size=10, required=false)
	public String getDistribAgentId();
	/**
	 *  Set the value of heldIndicator
	 */
	public void setHeldIndicator(String value);
	
	/**
	 *  Get the value of heldIndicator
	 */
    @MetaData (size=1, required=false, avref="ACORDPaymentModePendPay")
	public String getHeldIndicator();
	/**
	 *  Set the value of effectiveDate
	 */
	public void setEffectiveDate(Date value);
	
	/**
	 *  Get the value of effectiveDate
	 */
    @MetaData (size=8, required=false)
	public Date getEffectiveDate();
}