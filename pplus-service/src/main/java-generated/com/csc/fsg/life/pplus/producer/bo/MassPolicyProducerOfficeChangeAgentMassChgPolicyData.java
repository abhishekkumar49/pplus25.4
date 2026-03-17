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
 * Interface for MassPolicyProducerOfficeChangeAgentMassChgPolicyData object.
 */
public interface MassPolicyProducerOfficeChangeAgentMassChgPolicyData
	extends UserContextAware  

{
    
    /**
     * Get the value of cpmPolicyNum.
     * @return the value of cpmPolicyNum.
	 * @see #setCpmPolicyNum
     */
    @MetaData (size=15, scale=0, offset=0, required=false)
    public String getCpmPolicyNum();
    	
    /**
     * Set the value of cpmPolicyNum.
	 * @param value the new value of cpmPolicyNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCpmPolicyNum
     */
    public void setCpmPolicyNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of producerGrpCode.
     * @return the value of producerGrpCode.
	 * @see #setProducerGrpCode
     */
    @MetaData (size=2, scale=0, offset=15, required=false)
    public String getProducerGrpCode();
    	
    /**
     * Set the value of producerGrpCode.
	 * @param value the new value of producerGrpCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerGrpCode
     */
    public void setProducerGrpCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lvl1AgentRoleCd.
     * @return the value of lvl1AgentRoleCd.
	 * @see #setLvl1AgentRoleCd
     */
    @MetaData (size=2, scale=0, offset=17, required=false)
    public String getLvl1AgentRoleCd();
    	
    /**
     * Set the value of lvl1AgentRoleCd.
	 * @param value the new value of lvl1AgentRoleCd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLvl1AgentRoleCd
     */
    public void setLvl1AgentRoleCd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of level1AgentId.
     * @return the value of level1AgentId.
	 * @see #setLevel1AgentId
     */
    @MetaData (size=10, scale=0, offset=19, required=false)
    public String getLevel1AgentId();
    	
    /**
     * Set the value of level1AgentId.
	 * @param value the new value of level1AgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1AgentId
     */
    public void setLevel1AgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of level1AgentPro.
     * @return the value of level1AgentPro.
	 * @see #setLevel1AgentPro
     */
    @MetaData (size=3, scale=0, offset=29, required=false)
    public String getLevel1AgentPro();
    	
    /**
     * Set the value of level1AgentPro.
	 * @param value the new value of level1AgentPro.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1AgentPro
     */
    public void setLevel1AgentPro(String value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationDte.
     * @return the value of terminationDte.
	 * @see #setTerminationDte
     */
    @MetaData (size=8, scale=0, offset=32, required=false)
    public Date getTerminationDte();
    	
    /**
     * Set the value of terminationDte.
	 * @param value the new value of terminationDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationDte
     */
    public void setTerminationDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of hierarchyLevel.
     * @return the value of hierarchyLevel.
	 * @see #setHierarchyLevel
     */
    @MetaData (size=2, scale=0, offset=40, required=false)
    public String getHierarchyLevel();
    	
    /**
     * Set the value of hierarchyLevel.
	 * @param value the new value of hierarchyLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyLevel
     */
    public void setHierarchyLevel(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=42, required=false)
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
    @MetaData (size=3, scale=0, offset=52, required=false)
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of repHierInd.
     * @return the value of repHierInd.
	 * @see #setRepHierInd
     */
    @MetaData (size=1, scale=0, offset=55, required=false)
    public String getRepHierInd();
    	
    /**
     * Set the value of repHierInd.
	 * @param value the new value of repHierInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRepHierInd
     */
    public void setRepHierInd(String value) throws BusinessObjectException;
}
