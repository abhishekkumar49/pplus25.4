package com.csc.fsg.life.pplus.policy.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingMetadata.MaskOptionType;
import com.csc.fsg.life.context.UserContextAware;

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
 * Copyright (c) 1994 - 2014 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
 
/**
 * Interface for RestoreArchiveRecords object.
 */
public interface RestoreArchiveRecords
	extends UserContextAware  

{
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyNumber.
     * @return the value of policyNumber.
	 * @see #setPolicyNumber
     */
    @MetaData (size=15, scale=0, offset=3, required=false)
    public String getPolicyNumber();
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of restoredPolicyHistoryCnt.
     * @return the value of restoredPolicyHistoryCnt.
	 * @see #setRestoredPolicyHistoryCnt
     */
    @MetaData (size=11, scale=0, offset=18, required=false)
    public Long getRestoredPolicyHistoryCnt();
    	
    /**
     * Set the value of restoredPolicyHistoryCnt.
	 * @param value the new value of restoredPolicyHistoryCnt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRestoredPolicyHistoryCnt
     */
    public void setRestoredPolicyHistoryCnt(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of restoredAgentHistoryCnt.
     * @return the value of restoredAgentHistoryCnt.
	 * @see #setRestoredAgentHistoryCnt
     */
    @MetaData (size=11, scale=0, offset=24, required=false)
    public Long getRestoredAgentHistoryCnt();
    	
    /**
     * Set the value of restoredAgentHistoryCnt.
	 * @param value the new value of restoredAgentHistoryCnt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRestoredAgentHistoryCnt
     */
    public void setRestoredAgentHistoryCnt(Long value) throws BusinessObjectException;
}
