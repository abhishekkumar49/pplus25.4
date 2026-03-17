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
 * Interface for StateTaxExemptions object.
 */
public interface StateTaxExemptions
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
    @MetaData (size=3, scale=0, offset=13, required=false)
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateExemptIndicator.
     * @return the value of stateExemptIndicator.
	 * @see #setStateExemptIndicator
     */
    @MetaData (size=1, scale=0, offset=16, required=false)
    public String getStateExemptIndicator();
    	
    /**
     * Set the value of stateExemptIndicator.
	 * @param value the new value of stateExemptIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateExemptIndicator
     */
    public void setStateExemptIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of overridePercent.
     * @return the value of overridePercent.
	 * @see #setOverridePercent
     */
    @MetaData (size=7, scale=4, offset=17, required=false)
    public Double getOverridePercent();
    	
    /**
     * Set the value of overridePercent.
	 * @param value the new value of overridePercent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOverridePercent
     */
    public void setOverridePercent(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of exemptionTermDate.
     * @return the value of exemptionTermDate.
	 * @see #setExemptionTermDate
     */
    @MetaData (size=8, scale=0, offset=21, required=false)
    public Date getExemptionTermDate();
    	
    /**
     * Set the value of exemptionTermDate.
	 * @param value the new value of exemptionTermDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getExemptionTermDate
     */
    public void setExemptionTermDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of amiStateExemptInd.
     * @return the value of amiStateExemptInd.
	 * @see #setAmiStateExemptInd
     */
    @MetaData (size=1, scale=0, offset=29, required=false)
    public String getAmiStateExemptInd();
    	
    /**
     * Set the value of amiStateExemptInd.
	 * @param value the new value of amiStateExemptInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiStateExemptInd
     */
    public void setAmiStateExemptInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiOverridePercentInd.
     * @return the value of amiOverridePercentInd.
	 * @see #setAmiOverridePercentInd
     */
    @MetaData (size=1, scale=0, offset=30, required=false)
    public String getAmiOverridePercentInd();
    	
    /**
     * Set the value of amiOverridePercentInd.
	 * @param value the new value of amiOverridePercentInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiOverridePercentInd
     */
    public void setAmiOverridePercentInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiExemptionTermDateInd.
     * @return the value of amiExemptionTermDateInd.
	 * @see #setAmiExemptionTermDateInd
     */
    @MetaData (size=1, scale=0, offset=31, required=false)
    public String getAmiExemptionTermDateInd();
    	
    /**
     * Set the value of amiExemptionTermDateInd.
	 * @param value the new value of amiExemptionTermDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiExemptionTermDateInd
     */
    public void setAmiExemptionTermDateInd(String value) throws BusinessObjectException;
}
