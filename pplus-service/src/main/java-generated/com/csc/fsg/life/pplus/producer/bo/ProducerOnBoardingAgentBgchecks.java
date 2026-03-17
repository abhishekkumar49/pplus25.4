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
 * Interface for ProducerOnBoardingAgentBgchecks object.
 */
public interface ProducerOnBoardingAgentBgchecks
	extends UserContextAware  

{
    
    /**
     * Get the value of mstrCompanyCode.
     * @return the value of mstrCompanyCode.
	 * @see #setMstrCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getMstrCompanyCode();
    	
    /**
     * Set the value of mstrCompanyCode.
	 * @param value the new value of mstrCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMstrCompanyCode
     */
    public void setMstrCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mstrAgentId.
     * @return the value of mstrAgentId.
	 * @see #setMstrAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getMstrAgentId();
    	
    /**
     * Set the value of mstrAgentId.
	 * @param value the new value of mstrAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMstrAgentId
     */
    public void setMstrAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=13, required=false)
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
    @MetaData (size=10, scale=0, offset=16, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of requestType.
     * @return the value of requestType.
	 * @see #setRequestType
     */
    @MetaData (size=1, scale=0, offset=26, required=false, avref="RequestType")
    public String getRequestType();
    	
    /**
     * Set the value of requestType.
	 * @param value the new value of requestType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRequestType
     */
    public void setRequestType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of requestStatus.
     * @return the value of requestStatus.
	 * @see #setRequestStatus
     */
    @MetaData (size=1, scale=0, offset=27, required=false, avref="RequestStatus")
    public String getRequestStatus();
    	
    /**
     * Set the value of requestStatus.
	 * @param value the new value of requestStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRequestStatus
     */
    public void setRequestStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of requestDate.
     * @return the value of requestDate.
	 * @see #setRequestDate
     */
    @MetaData (size=8, scale=0, offset=28, required=false)
    public Date getRequestDate();
    	
    /**
     * Set the value of requestDate.
	 * @param value the new value of requestDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRequestDate
     */
    public void setRequestDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of requestCompltnDate.
     * @return the value of requestCompltnDate.
	 * @see #setRequestCompltnDate
     */
    @MetaData (size=8, scale=0, offset=36, required=false)
    public Date getRequestCompltnDate();
    	
    /**
     * Set the value of requestCompltnDate.
	 * @param value the new value of requestCompltnDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRequestCompltnDate
     */
    public void setRequestCompltnDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of results.
     * @return the value of results.
	 * @see #setResults
     */
    @MetaData (size=1, scale=0, offset=44, required=false, avref="Results")
    public String getResults();
    	
    /**
     * Set the value of results.
	 * @param value the new value of results.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getResults
     */
    public void setResults(String value) throws BusinessObjectException;
    
    /**
     * Get the value of vendor.
     * @return the value of vendor.
	 * @see #setVendor
     */
    @MetaData (size=1, scale=0, offset=45, required=false, avref="Vendors")
    public String getVendor();
    	
    /**
     * Set the value of vendor.
	 * @param value the new value of vendor.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getVendor
     */
    public void setVendor(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=46, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChgOperator.
     * @return the value of lastChgOperator.
	 * @see #setLastChgOperator
     */
    @MetaData (size=8, scale=0, offset=72, required=false)
    public String getLastChgOperator();
    	
    /**
     * Set the value of lastChgOperator.
	 * @param value the new value of lastChgOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChgOperator
     */
    public void setLastChgOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChgDte.
     * @return the value of lastChgDte.
	 * @see #setLastChgDte
     */
    @MetaData (size=8, scale=0, offset=80, required=false)
    public Date getLastChgDte();
    	
    /**
     * Set the value of lastChgDte.
	 * @param value the new value of lastChgDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChgDte
     */
    public void setLastChgDte(Date value) throws BusinessObjectException;
}
