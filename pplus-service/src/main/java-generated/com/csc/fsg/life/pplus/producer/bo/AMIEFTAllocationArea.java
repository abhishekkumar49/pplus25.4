package com.csc.fsg.life.pplus.producer.bo;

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
 * Interface for AMIEFTAllocationArea object.
 */
public interface AMIEFTAllocationArea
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
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eftPriorityNumber.
     * @return the value of eftPriorityNumber.
	 * @see #setEftPriorityNumber
     */
    @MetaData (size=2, scale=0, offset=13, required=false)
    public Long getEftPriorityNumber();
    	
    /**
     * Set the value of eftPriorityNumber.
	 * @param value the new value of eftPriorityNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEftPriorityNumber
     */
    public void setEftPriorityNumber(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of allocationType.
     * @return the value of allocationType.
	 * @see #setAllocationType
     */
    @MetaData (size=1, scale=0, offset=15, required=false)
    public String getAllocationType();
    	
    /**
     * Set the value of allocationType.
	 * @param value the new value of allocationType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAllocationType
     */
    public void setAllocationType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of allocationAmount.
     * @return the value of allocationAmount.
	 * @see #setAllocationAmount
     */
    @MetaData (size=11, scale=2, offset=16, required=false)
    public Double getAllocationAmount();
    	
    /**
     * Set the value of allocationAmount.
	 * @param value the new value of allocationAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAllocationAmount
     */
    public void setAllocationAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of eftAccountType.
     * @return the value of eftAccountType.
	 * @see #setEftAccountType
     */
    @MetaData (size=1, scale=0, offset=22, required=false)
    public String getEftAccountType();
    	
    /**
     * Set the value of eftAccountType.
	 * @param value the new value of eftAccountType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEftAccountType
     */
    public void setEftAccountType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of transRouteNum.
     * @return the value of transRouteNum.
	 * @see #setTransRouteNum
     */
    @MetaData (size=9, scale=0, offset=23, required=false)
    public String getTransRouteNum();
    	
    /**
     * Set the value of transRouteNum.
	 * @param value the new value of transRouteNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTransRouteNum
     */
    public void setTransRouteNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of accountNum.
     * @return the value of accountNum.
	 * @see #setAccountNum
     */
    @MetaData (size=68, scale=0, offset=32, required=false)
    public String getAccountNum();
    	
    /**
     * Set the value of accountNum.
	 * @param value the new value of accountNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountNum
     */
    public void setAccountNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eftStatus.
     * @return the value of eftStatus.
	 * @see #setEftStatus
     */
    @MetaData (size=1, scale=0, offset=100, required=false)
    public String getEftStatus();
    	
    /**
     * Set the value of eftStatus.
	 * @param value the new value of eftStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEftStatus
     */
    public void setEftStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=101, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiAllocationTypeInd.
     * @return the value of amiAllocationTypeInd.
	 * @see #setAmiAllocationTypeInd
     */
    @MetaData (size=1, scale=0, offset=127, required=false)
    public String getAmiAllocationTypeInd();
    	
    /**
     * Set the value of amiAllocationTypeInd.
	 * @param value the new value of amiAllocationTypeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiAllocationTypeInd
     */
    public void setAmiAllocationTypeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiAllocationAmountInd.
     * @return the value of amiAllocationAmountInd.
	 * @see #setAmiAllocationAmountInd
     */
    @MetaData (size=1, scale=0, offset=128, required=false)
    public String getAmiAllocationAmountInd();
    	
    /**
     * Set the value of amiAllocationAmountInd.
	 * @param value the new value of amiAllocationAmountInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiAllocationAmountInd
     */
    public void setAmiAllocationAmountInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiEftAccountTypeInd.
     * @return the value of amiEftAccountTypeInd.
	 * @see #setAmiEftAccountTypeInd
     */
    @MetaData (size=1, scale=0, offset=129, required=false)
    public String getAmiEftAccountTypeInd();
    	
    /**
     * Set the value of amiEftAccountTypeInd.
	 * @param value the new value of amiEftAccountTypeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiEftAccountTypeInd
     */
    public void setAmiEftAccountTypeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiTransRouteNumInd.
     * @return the value of amiTransRouteNumInd.
	 * @see #setAmiTransRouteNumInd
     */
    @MetaData (size=1, scale=0, offset=130, required=false)
    public String getAmiTransRouteNumInd();
    	
    /**
     * Set the value of amiTransRouteNumInd.
	 * @param value the new value of amiTransRouteNumInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiTransRouteNumInd
     */
    public void setAmiTransRouteNumInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiAccountNumberInd.
     * @return the value of amiAccountNumberInd.
	 * @see #setAmiAccountNumberInd
     */
    @MetaData (size=1, scale=0, offset=131, required=false)
    public String getAmiAccountNumberInd();
    	
    /**
     * Set the value of amiAccountNumberInd.
	 * @param value the new value of amiAccountNumberInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiAccountNumberInd
     */
    public void setAmiAccountNumberInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiEftStatusInd.
     * @return the value of amiEftStatusInd.
	 * @see #setAmiEftStatusInd
     */
    @MetaData (size=1, scale=0, offset=132, required=false)
    public String getAmiEftStatusInd();
    	
    /**
     * Set the value of amiEftStatusInd.
	 * @param value the new value of amiEftStatusInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiEftStatusInd
     */
    public void setAmiEftStatusInd(String value) throws BusinessObjectException;
}
