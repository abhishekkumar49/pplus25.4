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
 * Interface for AgentPersonalAllocationArea object.
 */
public interface AgentPersonalAllocationArea
	extends UserContextAware  

{
    
    /**
     * Get the value of eftPriorityNumber.
     * @return the value of eftPriorityNumber.
	 * @see #setEftPriorityNumber
     */
    @MetaData (size=2, scale=0, offset=0, required=false)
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
    @MetaData (size=1, scale=0, offset=2, required=false, avref="PayeeDefinitionCode")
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
    @MetaData (size=11, scale=2, offset=3, required=false)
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
    @MetaData (size=1, scale=0, offset=9, required=false, avref="EFT_ACCOUNT_TYPE")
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
    @MetaData (size=9, scale=0, offset=10, required=false)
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
    @MetaData (size=68, scale=0, offset=19, required=false)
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
    @MetaData (size=1, scale=0, offset=87, required=false, avref="EFT_STATUS")
    public String getEftStatus();
    	
    /**
     * Set the value of eftStatus.
	 * @param value the new value of eftStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEftStatus
     */
    public void setEftStatus(String value) throws BusinessObjectException;
}
