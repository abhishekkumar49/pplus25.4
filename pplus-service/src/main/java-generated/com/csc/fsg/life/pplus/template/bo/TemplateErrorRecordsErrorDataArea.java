package com.csc.fsg.life.pplus.template.bo;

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
 * Interface for TemplateErrorRecordsErrorDataArea object.
 */
public interface TemplateErrorRecordsErrorDataArea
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
     * Get the value of contractType.
     * @return the value of contractType.
	 * @see #setContractType
     */
    @MetaData (size=6, scale=0, offset=13, required=false)
    public String getContractType();
    	
    /**
     * Set the value of contractType.
	 * @param value the new value of contractType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContractType
     */
    public void setContractType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProf.
     * @return the value of agentProf.
	 * @see #setAgentProf
     */
    @MetaData (size=3, scale=0, offset=19, required=false)
    public String getAgentProf();
    	
    /**
     * Set the value of agentProf.
	 * @param value the new value of agentProf.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProf
     */
    public void setAgentProf(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errorCode.
     * @return the value of errorCode.
	 * @see #setErrorCode
     */
    @MetaData (size=4, scale=0, offset=22, required=false)
    public String getErrorCode();
    	
    /**
     * Set the value of errorCode.
	 * @param value the new value of errorCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrorCode
     */
    public void setErrorCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errorDescription.
     * @return the value of errorDescription.
	 * @see #setErrorDescription
     */
    @MetaData (size=32, scale=0, offset=26, required=false)
    public String getErrorDescription();
    	
    /**
     * Set the value of errorDescription.
	 * @param value the new value of errorDescription.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrorDescription
     */
    public void setErrorDescription(String value) throws BusinessObjectException;
}
