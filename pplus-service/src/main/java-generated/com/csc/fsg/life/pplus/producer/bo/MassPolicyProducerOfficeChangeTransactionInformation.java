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
 * Interface for MassPolicyProducerOfficeChangeTransactionInformation object.
 */
public interface MassPolicyProducerOfficeChangeTransactionInformation
	extends UserContextAware  

{
    
    /**
     * Get the value of agentRoleCode.
     * @return the value of agentRoleCode.
	 * @see #setAgentRoleCode
     */
    @MetaData (size=2, scale=0, offset=0, required=false, avref="RoleCode")
    public String getAgentRoleCode();
    	
    /**
     * Set the value of agentRoleCode.
	 * @param value the new value of agentRoleCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentRoleCode
     */
    public void setAgentRoleCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=2, required=false)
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
    @MetaData (size=3, scale=0, offset=12, required=false)
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of servicingAgent.
     * @return the value of servicingAgent.
	 * @see #setServicingAgent
     */
    @MetaData (size=10, scale=0, offset=15, required=false)
    public String getServicingAgent();
    	
    /**
     * Set the value of servicingAgent.
	 * @param value the new value of servicingAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServicingAgent
     */
    public void setServicingAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of servicingAgentProfile.
     * @return the value of servicingAgentProfile.
	 * @see #setServicingAgentProfile
     */
    @MetaData (size=3, scale=0, offset=25, required=false)
    public String getServicingAgentProfile();
    	
    /**
     * Set the value of servicingAgentProfile.
	 * @param value the new value of servicingAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServicingAgentProfile
     */
    public void setServicingAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of servicingAgency.
     * @return the value of servicingAgency.
	 * @see #setServicingAgency
     */
    @MetaData (size=6, scale=0, offset=28, required=false)
    public String getServicingAgency();
    	
    /**
     * Set the value of servicingAgency.
	 * @param value the new value of servicingAgency.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServicingAgency
     */
    public void setServicingAgency(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyStatus.
     * @return the value of policyStatus.
	 * @see #setPolicyStatus
     */
    @MetaData (size=1, scale=0, offset=34, required=false, avref="ActTermPolicyCode")
    public String getPolicyStatus();
    	
    /**
     * Set the value of policyStatus.
	 * @param value the new value of policyStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyStatus
     */
    public void setPolicyStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productCode.
     * @return the value of productCode.
	 * @see #setProductCode
     */
    @MetaData (size=2, scale=0, offset=35, required=false, avref="ProductCode")
    public String getProductCode();
    	
    /**
     * Set the value of productCode.
	 * @param value the new value of productCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductCode
     */
    public void setProductCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coveragePlanCode.
     * @return the value of coveragePlanCode.
	 * @see #setCoveragePlanCode
     */
    @MetaData (size=6, scale=0, offset=37, required=false)
    public String getCoveragePlanCode();
    	
    /**
     * Set the value of coveragePlanCode.
	 * @param value the new value of coveragePlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoveragePlanCode
     */
    public void setCoveragePlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of issueState.
     * @return the value of issueState.
	 * @see #setIssueState
     */
    @MetaData (size=3, scale=0, offset=43, required=false, avref="StateCode")
    public String getIssueState();
    	
    /**
     * Set the value of issueState.
	 * @param value the new value of issueState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueState
     */
    public void setIssueState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of residentState.
     * @return the value of residentState.
	 * @see #setResidentState
     */
    @MetaData (size=3, scale=0, offset=46, required=false, avref="StateCode")
    public String getResidentState();
    	
    /**
     * Set the value of residentState.
	 * @param value the new value of residentState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getResidentState
     */
    public void setResidentState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionOptionCode.
     * @return the value of commissionOptionCode.
	 * @see #setCommissionOptionCode
     */
    @MetaData (size=4, scale=0, offset=49, required=false, avref="CommOptionCode")
    public String getCommissionOptionCode();
    	
    /**
     * Set the value of commissionOptionCode.
	 * @param value the new value of commissionOptionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionOptionCode
     */
    public void setCommissionOptionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyFromNumber.
     * @return the value of policyFromNumber.
	 * @see #setPolicyFromNumber
     */
    @MetaData (size=15, scale=0, offset=53, required=false)
    public String getPolicyFromNumber();
    	
    /**
     * Set the value of policyFromNumber.
	 * @param value the new value of policyFromNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyFromNumber
     */
    public void setPolicyFromNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyThruNumber.
     * @return the value of policyThruNumber.
	 * @see #setPolicyThruNumber
     */
    @MetaData (size=15, scale=0, offset=68, required=false)
    public String getPolicyThruNumber();
    	
    /**
     * Set the value of policyThruNumber.
	 * @param value the new value of policyThruNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyThruNumber
     */
    public void setPolicyThruNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyFromDate.
     * @return the value of policyFromDate.
	 * @see #setPolicyFromDate
     */
    @MetaData (size=8, scale=0, offset=83, required=false)
    public Date getPolicyFromDate();
    	
    /**
     * Set the value of policyFromDate.
	 * @param value the new value of policyFromDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyFromDate
     */
    public void setPolicyFromDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of policyThruDate.
     * @return the value of policyThruDate.
	 * @see #setPolicyThruDate
     */
    @MetaData (size=8, scale=0, offset=91, required=false)
    public Date getPolicyThruDate();
    	
    /**
     * Set the value of policyThruDate.
	 * @param value the new value of policyThruDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyThruDate
     */
    public void setPolicyThruDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of oldAgentId.
     * @return the value of oldAgentId.
	 * @see #setOldAgentId
     */
    @MetaData (size=10, scale=0, offset=99, required=false)
    public String getOldAgentId();
    	
    /**
     * Set the value of oldAgentId.
	 * @param value the new value of oldAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldAgentId
     */
    public void setOldAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldAgentProfile.
     * @return the value of oldAgentProfile.
	 * @see #setOldAgentProfile
     */
    @MetaData (size=3, scale=0, offset=109, required=false)
    public String getOldAgentProfile();
    	
    /**
     * Set the value of oldAgentProfile.
	 * @param value the new value of oldAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldAgentProfile
     */
    public void setOldAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newAgentId.
     * @return the value of newAgentId.
	 * @see #setNewAgentId
     */
    @MetaData (size=10, scale=0, offset=112, required=false)
    public String getNewAgentId();
    	
    /**
     * Set the value of newAgentId.
	 * @param value the new value of newAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewAgentId
     */
    public void setNewAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newAgentProfile.
     * @return the value of newAgentProfile.
	 * @see #setNewAgentProfile
     */
    @MetaData (size=3, scale=0, offset=122, required=false)
    public String getNewAgentProfile();
    	
    /**
     * Set the value of newAgentProfile.
	 * @param value the new value of newAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewAgentProfile
     */
    public void setNewAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldName.
     * @return the value of oldName.
	 * @see #setOldName
     */
    @MetaData (size=5, scale=0, offset=125, required=false)
    public String getOldName();
    	
    /**
     * Set the value of oldName.
	 * @param value the new value of oldName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldName
     */
    public void setOldName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newName.
     * @return the value of newName.
	 * @see #setNewName
     */
    @MetaData (size=5, scale=0, offset=130, required=false)
    public String getNewName();
    	
    /**
     * Set the value of newName.
	 * @param value the new value of newName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewName
     */
    public void setNewName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldHierarchyLevel.
     * @return the value of oldHierarchyLevel.
	 * @see #setOldHierarchyLevel
     */
    @MetaData (size=2, scale=0, offset=135, required=false)
    public String getOldHierarchyLevel();
    	
    /**
     * Set the value of oldHierarchyLevel.
	 * @param value the new value of oldHierarchyLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldHierarchyLevel
     */
    public void setOldHierarchyLevel(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newHierarchyLevel.
     * @return the value of newHierarchyLevel.
	 * @see #setNewHierarchyLevel
     */
    @MetaData (size=2, scale=0, offset=137, required=false)
    public String getNewHierarchyLevel();
    	
    /**
     * Set the value of newHierarchyLevel.
	 * @param value the new value of newHierarchyLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewHierarchyLevel
     */
    public void setNewHierarchyLevel(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldServicingAgent.
     * @return the value of oldServicingAgent.
	 * @see #setOldServicingAgent
     */
    @MetaData (size=10, scale=0, offset=139, required=false)
    public String getOldServicingAgent();
    	
    /**
     * Set the value of oldServicingAgent.
	 * @param value the new value of oldServicingAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldServicingAgent
     */
    public void setOldServicingAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldServicingAgentProfile.
     * @return the value of oldServicingAgentProfile.
	 * @see #setOldServicingAgentProfile
     */
    @MetaData (size=3, scale=0, offset=149, required=false)
    public String getOldServicingAgentProfile();
    	
    /**
     * Set the value of oldServicingAgentProfile.
	 * @param value the new value of oldServicingAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldServicingAgentProfile
     */
    public void setOldServicingAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newServicingAgent.
     * @return the value of newServicingAgent.
	 * @see #setNewServicingAgent
     */
    @MetaData (size=10, scale=0, offset=152, required=false)
    public String getNewServicingAgent();
    	
    /**
     * Set the value of newServicingAgent.
	 * @param value the new value of newServicingAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewServicingAgent
     */
    public void setNewServicingAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newServicingAgentProfile.
     * @return the value of newServicingAgentProfile.
	 * @see #setNewServicingAgentProfile
     */
    @MetaData (size=3, scale=0, offset=162, required=false)
    public String getNewServicingAgentProfile();
    	
    /**
     * Set the value of newServicingAgentProfile.
	 * @param value the new value of newServicingAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewServicingAgentProfile
     */
    public void setNewServicingAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldServicingAgency.
     * @return the value of oldServicingAgency.
	 * @see #setOldServicingAgency
     */
    @MetaData (size=6, scale=0, offset=165, required=false)
    public String getOldServicingAgency();
    	
    /**
     * Set the value of oldServicingAgency.
	 * @param value the new value of oldServicingAgency.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldServicingAgency
     */
    public void setOldServicingAgency(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newServicingAgency.
     * @return the value of newServicingAgency.
	 * @see #setNewServicingAgency
     */
    @MetaData (size=6, scale=0, offset=171, required=false)
    public String getNewServicingAgency();
    	
    /**
     * Set the value of newServicingAgency.
	 * @param value the new value of newServicingAgency.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewServicingAgency
     */
    public void setNewServicingAgency(String value) throws BusinessObjectException;
    
    /**
     * Get the value of replacementHierInd.
     * @return the value of replacementHierInd.
	 * @see #setReplacementHierInd
     */
    @MetaData (size=1, scale=0, offset=177, required=false)
    public String getReplacementHierInd();
    	
    /**
     * Set the value of replacementHierInd.
	 * @param value the new value of replacementHierInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReplacementHierInd
     */
    public void setReplacementHierInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of processDate.
     * @return the value of processDate.
	 * @see #setProcessDate
     */
    @MetaData (size=8, scale=0, offset=178, required=false)
    public Date getProcessDate();
    	
    /**
     * Set the value of processDate.
	 * @param value the new value of processDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProcessDate
     */
    public void setProcessDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of cpmCounter.
     * @return the value of cpmCounter.
	 * @see #setCpmCounter
     */
    @MetaData (size=4, scale=0, offset=186, required=false)
    public Long getCpmCounter();
    	
    /**
     * Set the value of cpmCounter.
	 * @param value the new value of cpmCounter.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCpmCounter
     */
    public void setCpmCounter(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of comment.
     * @return the value of comment.
	 * @see #setComment
     */
    @MetaData (size=50, scale=0, offset=190, required=false)
    public String getComment();
    	
    /**
     * Set the value of comment.
	 * @param value the new value of comment.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getComment
     */
    public void setComment(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policySelectionInd.
     * @return the value of policySelectionInd.
	 * @see #setPolicySelectionInd
     */
    @MetaData (size=1, scale=0, offset=240, required=false)
    public String getPolicySelectionInd();
    	
    /**
     * Set the value of policySelectionInd.
	 * @param value the new value of policySelectionInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicySelectionInd
     */
    public void setPolicySelectionInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of sequenceId.
     * @return the value of sequenceId.
	 * @see #setSequenceId
     */
    @MetaData (size=4, scale=0, offset=241, required=false)
    public Long getSequenceId();
    	
    /**
     * Set the value of sequenceId.
	 * @param value the new value of sequenceId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSequenceId
     */
    public void setSequenceId(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of oldTeamId.
     * @return the value of oldTeamId.
	 * @see #setOldTeamId
     */
    @MetaData (size=10, scale=0, offset=244, required=false)
    public String getOldTeamId();
    	
    /**
     * Set the value of oldTeamId.
	 * @param value the new value of oldTeamId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldTeamId
     */
    public void setOldTeamId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newTeamId.
     * @return the value of newTeamId.
	 * @see #setNewTeamId
     */
    @MetaData (size=10, scale=0, offset=254, required=false)
    public String getNewTeamId();
    	
    /**
     * Set the value of newTeamId.
	 * @param value the new value of newTeamId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewTeamId
     */
    public void setNewTeamId(String value) throws BusinessObjectException;
}
