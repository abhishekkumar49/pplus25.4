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
 * Interface for ProducerListAgtList object.
 */
public interface ProducerListAgtList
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
     * Get the value of agencyNumber.
     * @return the value of agencyNumber.
	 * @see #setAgencyNumber
     */
    @MetaData (size=6, scale=0, offset=3, required=false)
    public String getAgencyNumber();
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=9, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of name.
     * @return the value of name.
	 * @see #setName
     */
    @MetaData (size=105, scale=0, offset=19, required=false)
    public String getName();
    	
    /**
     * Set the value of name.
	 * @param value the new value of name.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getName
     */
    public void setName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentStatus.
     * @return the value of agentStatus.
	 * @see #setAgentStatus
     */
    @MetaData (size=1, scale=0, offset=124, required=false, avref="StatusCode")
    public String getAgentStatus();
    	
    /**
     * Set the value of agentStatus.
	 * @param value the new value of agentStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentStatus
     */
    public void setAgentStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyName.
     * @return the value of agencyName.
	 * @see #setAgencyName
     */
    @MetaData (size=80, scale=0, offset=125, required=false)
    public String getAgencyName();
    	
    /**
     * Set the value of agencyName.
	 * @param value the new value of agencyName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyName
     */
    public void setAgencyName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentUserArea1.
     * @return the value of agentUserArea1.
	 * @see #setAgentUserArea1
     */
    @MetaData (size=60, scale=0, offset=205, required=false)
    public String getAgentUserArea1();
    	
    /**
     * Set the value of agentUserArea1.
	 * @param value the new value of agentUserArea1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentUserArea1
     */
    public void setAgentUserArea1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentNpn.
     * @return the value of agentNpn.
	 * @see #setAgentNpn
     */
    @MetaData (size=10, scale=0, offset=265, required=false)
    public String getAgentNpn();
    	
    /**
     * Set the value of agentNpn.
	 * @param value the new value of agentNpn.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentNpn
     */
    public void setAgentNpn(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=275, required=false)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationDate.
     * @return the value of terminationDate.
	 * @see #setTerminationDate
     */
    @MetaData (size=8, scale=0, offset=283, required=false)
    public Date getTerminationDate();
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationReasonCode.
     * @return the value of terminationReasonCode.
	 * @see #setTerminationReasonCode
     */
    @MetaData (size=2, scale=0, offset=291, required=false, avref="TerminationReason")
    public String getTerminationReasonCode();
    	
    /**
     * Set the value of terminationReasonCode.
	 * @param value the new value of terminationReasonCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationReasonCode
     */
    public void setTerminationReasonCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentCrd.
     * @return the value of agentCrd.
	 * @see #setAgentCrd
     */
    @MetaData (size=9, scale=0, offset=293, required=false)
    public String getAgentCrd();
    	
    /**
     * Set the value of agentCrd.
	 * @param value the new value of agentCrd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentCrd
     */
    public void setAgentCrd(String value) throws BusinessObjectException;
}
