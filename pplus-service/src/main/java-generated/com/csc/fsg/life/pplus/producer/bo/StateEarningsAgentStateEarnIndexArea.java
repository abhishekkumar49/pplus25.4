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
 * Interface for StateEarningsAgentStateEarnIndexArea object.
 */
public interface StateEarningsAgentStateEarnIndexArea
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
     * Get the value of stateCode.
     * @return the value of stateCode.
	 * @see #setStateCode
     */
    @MetaData (size=3, scale=0, offset=13, required=false, avref="StateCode")
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of segmentId.
     * @return the value of segmentId.
	 * @see #setSegmentId
     */
    @MetaData (size=2, scale=0, offset=16, required=false)
    public String getSegmentId();
    	
    /**
     * Set the value of segmentId.
	 * @param value the new value of segmentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSegmentId
     */
    public void setSegmentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of periodEndDate.
     * @return the value of periodEndDate.
	 * @see #setPeriodEndDate
     */
    @MetaData (size=8, scale=0, offset=18, required=false)
    public Date getPeriodEndDate();
    	
    /**
     * Set the value of periodEndDate.
	 * @param value the new value of periodEndDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPeriodEndDate
     */
    public void setPeriodEndDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of periodEndDateR.
     * @return the value of periodEndDateR.
	 * @see #setPeriodEndDateR
     */
    @MetaData (size=8, scale=0, offset=18, required=false)
    public Date getPeriodEndDateR();
    	
    /**
     * Set the value of periodEndDateR.
	 * @param value the new value of periodEndDateR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPeriodEndDateR
     */
    public void setPeriodEndDateR(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of stEarningsAmount.
     * @return the value of stEarningsAmount.
	 * @see #setStEarningsAmount
     */
    @MetaData (size=11, scale=2, offset=26, required=false)
    public Double getStEarningsAmount();
    	
    /**
     * Set the value of stEarningsAmount.
	 * @param value the new value of stEarningsAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStEarningsAmount
     */
    public void setStEarningsAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of basisAmount.
     * @return the value of basisAmount.
	 * @see #setBasisAmount
     */
    @MetaData (size=11, scale=2, offset=32, required=false)
    public Double getBasisAmount();
    	
    /**
     * Set the value of basisAmount.
	 * @param value the new value of basisAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBasisAmount
     */
    public void setBasisAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of withholdingAmount.
     * @return the value of withholdingAmount.
	 * @see #setWithholdingAmount
     */
    @MetaData (size=11, scale=2, offset=38, required=false)
    public Double getWithholdingAmount();
    	
    /**
     * Set the value of withholdingAmount.
	 * @param value the new value of withholdingAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getWithholdingAmount
     */
    public void setWithholdingAmount(Double value) throws BusinessObjectException;
}
