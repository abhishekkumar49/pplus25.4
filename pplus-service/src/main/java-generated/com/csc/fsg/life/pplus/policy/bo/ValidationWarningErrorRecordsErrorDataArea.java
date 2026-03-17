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
 * Interface for ValidationWarningErrorRecordsErrorDataArea object.
 */
public interface ValidationWarningErrorRecordsErrorDataArea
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
     * Get the value of producerGroup.
     * @return the value of producerGroup.
	 * @see #setProducerGroup
     */
    @MetaData (size=2, scale=0, offset=18, required=false)
    public String getProducerGroup();
    	
    /**
     * Set the value of producerGroup.
	 * @param value the new value of producerGroup.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerGroup
     */
    public void setProducerGroup(String value) throws BusinessObjectException;
    
    /**
     * Get the value of level1AgentRoleCd.
     * @return the value of level1AgentRoleCd.
	 * @see #setLevel1AgentRoleCd
     */
    @MetaData (size=2, scale=0, offset=20, required=false, avref="RoleCode")
    public String getLevel1AgentRoleCd();
    	
    /**
     * Set the value of level1AgentRoleCd.
	 * @param value the new value of level1AgentRoleCd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1AgentRoleCd
     */
    public void setLevel1AgentRoleCd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of level1AgentId.
     * @return the value of level1AgentId.
	 * @see #setLevel1AgentId
     */
    @MetaData (size=10, scale=0, offset=22, required=false)
    public String getLevel1AgentId();
    	
    /**
     * Set the value of level1AgentId.
	 * @param value the new value of level1AgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1AgentId
     */
    public void setLevel1AgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of level1AgentProfile.
     * @return the value of level1AgentProfile.
	 * @see #setLevel1AgentProfile
     */
    @MetaData (size=3, scale=0, offset=32, required=false)
    public String getLevel1AgentProfile();
    	
    /**
     * Set the value of level1AgentProfile.
	 * @param value the new value of level1AgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1AgentProfile
     */
    public void setLevel1AgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=35, required=false)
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
    @MetaData (size=3, scale=0, offset=45, required=false)
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of hierarchyLevel.
     * @return the value of hierarchyLevel.
	 * @see #setHierarchyLevel
     */
    @MetaData (size=2, scale=0, offset=48, required=false)
    public Long getHierarchyLevel();
    	
    /**
     * Set the value of hierarchyLevel.
	 * @param value the new value of hierarchyLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyLevel
     */
    public void setHierarchyLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of stateCode.
     * @return the value of stateCode.
	 * @see #setStateCode
     */
    @MetaData (size=3, scale=0, offset=50, required=false, avref="LicenseStateCode")
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of validationDate.
     * @return the value of validationDate.
	 * @see #setValidationDate
     */
    @MetaData (size=8, scale=0, offset=53, required=false)
    public Date getValidationDate();
    	
    /**
     * Set the value of validationDate.
	 * @param value the new value of validationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getValidationDate
     */
    public void setValidationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseLoa.
     * @return the value of licenseLoa.
	 * @see #setLicenseLoa
     */
    @MetaData (size=3, scale=0, offset=61, required=false, avref="LobCode")
    public String getLicenseLoa();
    	
    /**
     * Set the value of licenseLoa.
	 * @param value the new value of licenseLoa.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseLoa
     */
    public void setLicenseLoa(String value) throws BusinessObjectException;
    
    /**
     * Get the value of apptLoa.
     * @return the value of apptLoa.
	 * @see #setApptLoa
     */
    @MetaData (size=3, scale=0, offset=64, required=false, avref="LobCode")
    public String getApptLoa();
    	
    /**
     * Set the value of apptLoa.
	 * @param value the new value of apptLoa.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getApptLoa
     */
    public void setApptLoa(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countyCode.
     * @return the value of countyCode.
	 * @see #setCountyCode
     */
    @MetaData (size=6, scale=0, offset=67, required=false, avref="IssueCounty")
    public String getCountyCode();
    	
    /**
     * Set the value of countyCode.
	 * @param value the new value of countyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountyCode
     */
    public void setCountyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of finraSeriesCode.
     * @return the value of finraSeriesCode.
	 * @see #setFinraSeriesCode
     */
    @MetaData (size=2, scale=0, offset=73, required=false, avref="FINRASeriesCode")
    public String getFinraSeriesCode();
    	
    /**
     * Set the value of finraSeriesCode.
	 * @param value the new value of finraSeriesCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFinraSeriesCode
     */
    public void setFinraSeriesCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productTraining.
     * @return the value of productTraining.
	 * @see #setProductTraining
     */
    @MetaData (size=6, scale=0, offset=75, required=false, avref="ProductTraining")
    public String getProductTraining();
    	
    /**
     * Set the value of productTraining.
	 * @param value the new value of productTraining.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductTraining
     */
    public void setProductTraining(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errorCode.
     * @return the value of errorCode.
	 * @see #setErrorCode
     */
    @MetaData (size=4, scale=0, offset=81, required=false)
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
    @MetaData (size=32, scale=0, offset=85, required=false)
    public String getErrorDescription();
    	
    /**
     * Set the value of errorDescription.
	 * @param value the new value of errorDescription.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrorDescription
     */
    public void setErrorDescription(String value) throws BusinessObjectException;
}
