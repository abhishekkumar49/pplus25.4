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
 * Interface for CommissionHierarchyIndexCommHierIndex object.
 */
public interface CommissionHierarchyIndexCommHierIndex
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
     * Get the value of agentProfile.
     * @return the value of agentProfile.
	 * @see #setAgentProfile
     */
    @MetaData (size=3, scale=0, offset=13, required=false)
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=16, required=false)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of hierarchyDate.
     * @return the value of hierarchyDate.
	 * @see #setHierarchyDate
     */
    @MetaData (size=8, scale=0, offset=24, required=false)
    public Date getHierarchyDate();
    	
    /**
     * Set the value of hierarchyDate.
	 * @param value the new value of hierarchyDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyDate
     */
    public void setHierarchyDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of hierarchyLevel.
     * @return the value of hierarchyLevel.
	 * @see #setHierarchyLevel
     */
    @MetaData (size=2, scale=0, offset=32, required=false)
    public Long getHierarchyLevel();
    	
    /**
     * Set the value of hierarchyLevel.
	 * @param value the new value of hierarchyLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyLevel
     */
    public void setHierarchyLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of contractTypeCode.
     * @return the value of contractTypeCode.
	 * @see #setContractTypeCode
     */
    @MetaData (size=6, scale=0, offset=34, required=false)
    public String getContractTypeCode();
    	
    /**
     * Set the value of contractTypeCode.
	 * @param value the new value of contractTypeCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContractTypeCode
     */
    public void setContractTypeCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of producerName.
     * @return the value of producerName.
	 * @see #setProducerName
     */
    @MetaData (size=80, scale=0, offset=40, required=false)
    public String getProducerName();
    	
    /**
     * Set the value of producerName.
	 * @param value the new value of producerName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerName
     */
    public void setProducerName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationDate.
     * @return the value of terminationDate.
	 * @see #setTerminationDate
     */
    @MetaData (size=8, scale=0, offset=120, required=false)
    public Date getTerminationDate();
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of superiorAgentId.
     * @return the value of superiorAgentId.
	 * @see #setSuperiorAgentId
     */
    @MetaData (size=10, scale=0, offset=128, required=false)
    public String getSuperiorAgentId();
    	
    /**
     * Set the value of superiorAgentId.
	 * @param value the new value of superiorAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSuperiorAgentId
     */
    public void setSuperiorAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of superiorAgentProfile.
     * @return the value of superiorAgentProfile.
	 * @see #setSuperiorAgentProfile
     */
    @MetaData (size=3, scale=0, offset=138, required=false)
    public String getSuperiorAgentProfile();
    	
    /**
     * Set the value of superiorAgentProfile.
	 * @param value the new value of superiorAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSuperiorAgentProfile
     */
    public void setSuperiorAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of billingPermission.
     * @return the value of billingPermission.
	 * @see #setBillingPermission
     */
    @MetaData (size=1, scale=0, offset=141, required=false)
    public String getBillingPermission();
    	
    /**
     * Set the value of billingPermission.
	 * @param value the new value of billingPermission.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBillingPermission
     */
    public void setBillingPermission(String value) throws BusinessObjectException;
}
