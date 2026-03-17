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
 * Interface for NonFinancialEventsOnlMaintHistOccursData object.
 */
public interface NonFinancialEventsOnlMaintHistOccursData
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
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=18, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyNumber.
     * @return the value of agencyNumber.
	 * @see #setAgencyNumber
     */
    @MetaData (size=6, scale=0, offset=28, required=false)
    public String getAgencyNumber();
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of histRecType.
     * @return the value of histRecType.
	 * @see #setHistRecType
     */
    @MetaData (size=5, scale=0, offset=34, required=false)
    public String getHistRecType();
    	
    /**
     * Set the value of histRecType.
	 * @param value the new value of histRecType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistRecType
     */
    public void setHistRecType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of processedDte.
     * @return the value of processedDte.
	 * @see #setProcessedDte
     */
    @MetaData (size=8, scale=0, offset=39, required=false)
    public Date getProcessedDte();
    	
    /**
     * Set the value of processedDte.
	 * @param value the new value of processedDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProcessedDte
     */
    public void setProcessedDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of fieldLabel.
     * @return the value of fieldLabel.
	 * @see #setFieldLabel
     */
    @MetaData (size=5, scale=0, offset=47, required=false)
    public String getFieldLabel();
    	
    /**
     * Set the value of fieldLabel.
	 * @param value the new value of fieldLabel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFieldLabel
     */
    public void setFieldLabel(String value) throws BusinessObjectException;
    
    /**
     * Get the value of originatorCode.
     * @return the value of originatorCode.
	 * @see #setOriginatorCode
     */
    @MetaData (size=8, scale=0, offset=52, required=false)
    public String getOriginatorCode();
    	
    /**
     * Set the value of originatorCode.
	 * @param value the new value of originatorCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOriginatorCode
     */
    public void setOriginatorCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statCompanyCode.
     * @return the value of statCompanyCode.
	 * @see #setStatCompanyCode
     */
    @MetaData (size=3, scale=0, offset=60, required=false)
    public String getStatCompanyCode();
    	
    /**
     * Set the value of statCompanyCode.
	 * @param value the new value of statCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatCompanyCode
     */
    public void setStatCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile.
     * @return the value of agentProfile.
	 * @see #setAgentProfile
     */
    @MetaData (size=3, scale=0, offset=63, required=false)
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
    @MetaData (size=2, scale=0, offset=66, required=false)
    public Long getHierarchyLevel();
    	
    /**
     * Set the value of hierarchyLevel.
	 * @param value the new value of hierarchyLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyLevel
     */
    public void setHierarchyLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of startDte.
     * @return the value of startDte.
	 * @see #setStartDte
     */
    @MetaData (size=8, scale=0, offset=68, required=false)
    public Date getStartDte();
    	
    /**
     * Set the value of startDte.
	 * @param value the new value of startDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStartDte
     */
    public void setStartDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of endDte.
     * @return the value of endDte.
	 * @see #setEndDte
     */
    @MetaData (size=8, scale=0, offset=76, required=false)
    public Date getEndDte();
    	
    /**
     * Set the value of endDte.
	 * @param value the new value of endDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEndDte
     */
    public void setEndDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of processedTime.
     * @return the value of processedTime.
	 * @see #setProcessedTime
     */
    @MetaData (size=8, scale=0, offset=84, required=false)
    public Long getProcessedTime();
    	
    /**
     * Set the value of processedTime.
	 * @param value the new value of processedTime.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProcessedTime
     */
    public void setProcessedTime(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDte.
     * @return the value of effectiveDte.
	 * @see #setEffectiveDte
     */
    @MetaData (size=8, scale=0, offset=92, required=false)
    public Date getEffectiveDte();
    	
    /**
     * Set the value of effectiveDte.
	 * @param value the new value of effectiveDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDte
     */
    public void setEffectiveDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of noteType.
     * @return the value of noteType.
	 * @see #setNoteType
     */
    @MetaData (size=4, scale=0, offset=100, required=false)
    public String getNoteType();
    	
    /**
     * Set the value of noteType.
	 * @param value the new value of noteType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNoteType
     */
    public void setNoteType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of contractTypeCode.
     * @return the value of contractTypeCode.
	 * @see #setContractTypeCode
     */
    @MetaData (size=6, scale=0, offset=104, required=false)
    public String getContractTypeCode();
    	
    /**
     * Set the value of contractTypeCode.
	 * @param value the new value of contractTypeCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContractTypeCode
     */
    public void setContractTypeCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payeeName.
     * @return the value of payeeName.
	 * @see #setPayeeName
     */
    @MetaData (size=80, scale=0, offset=110, required=false)
    public String getPayeeName();
    	
    /**
     * Set the value of payeeName.
	 * @param value the new value of payeeName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayeeName
     */
    public void setPayeeName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of communicationType.
     * @return the value of communicationType.
	 * @see #setCommunicationType
     */
    @MetaData (size=2, scale=0, offset=190, required=false)
    public String getCommunicationType();
    	
    /**
     * Set the value of communicationType.
	 * @param value the new value of communicationType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommunicationType
     */
    public void setCommunicationType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of clearinghouseName.
     * @return the value of clearinghouseName.
	 * @see #setClearinghouseName
     */
    @MetaData (size=30, scale=0, offset=192, required=false)
    public String getClearinghouseName();
    	
    /**
     * Set the value of clearinghouseName.
	 * @param value the new value of clearinghouseName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClearinghouseName
     */
    public void setClearinghouseName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of achievementCode.
     * @return the value of achievementCode.
	 * @see #setAchievementCode
     */
    @MetaData (size=2, scale=0, offset=222, required=false)
    public String getAchievementCode();
    	
    /**
     * Set the value of achievementCode.
	 * @param value the new value of achievementCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAchievementCode
     */
    public void setAchievementCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of secondaryAccountNumber.
     * @return the value of secondaryAccountNumber.
	 * @see #setSecondaryAccountNumber
     */
    @MetaData (size=2, scale=0, offset=224, required=false)
    public Long getSecondaryAccountNumber();
    	
    /**
     * Set the value of secondaryAccountNumber.
	 * @param value the new value of secondaryAccountNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSecondaryAccountNumber
     */
    public void setSecondaryAccountNumber(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of addressType.
     * @return the value of addressType.
	 * @see #setAddressType
     */
    @MetaData (size=2, scale=0, offset=226, required=false)
    public Long getAddressType();
    	
    /**
     * Set the value of addressType.
	 * @param value the new value of addressType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressType
     */
    public void setAddressType(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of nameType.
     * @return the value of nameType.
	 * @see #setNameType
     */
    @MetaData (size=2, scale=0, offset=228, required=false)
    public Long getNameType();
    	
    /**
     * Set the value of nameType.
	 * @param value the new value of nameType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNameType
     */
    public void setNameType(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of deductionType.
     * @return the value of deductionType.
	 * @see #setDeductionType
     */
    @MetaData (size=2, scale=0, offset=230, required=false)
    public String getDeductionType();
    	
    /**
     * Set the value of deductionType.
	 * @param value the new value of deductionType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeductionType
     */
    public void setDeductionType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateCode.
     * @return the value of stateCode.
	 * @see #setStateCode
     */
    @MetaData (size=3, scale=0, offset=232, required=false)
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseType.
     * @return the value of licenseType.
	 * @see #setLicenseType
     */
    @MetaData (size=1, scale=0, offset=235, required=false)
    public String getLicenseType();
    	
    /**
     * Set the value of licenseType.
	 * @param value the new value of licenseType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseType
     */
    public void setLicenseType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lloaCode.
     * @return the value of lloaCode.
	 * @see #setLloaCode
     */
    @MetaData (size=3, scale=0, offset=236, required=false)
    public String getLloaCode();
    	
    /**
     * Set the value of lloaCode.
	 * @param value the new value of lloaCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLloaCode
     */
    public void setLloaCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of appointmentType.
     * @return the value of appointmentType.
	 * @see #setAppointmentType
     */
    @MetaData (size=1, scale=0, offset=239, required=false)
    public String getAppointmentType();
    	
    /**
     * Set the value of appointmentType.
	 * @param value the new value of appointmentType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAppointmentType
     */
    public void setAppointmentType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of aloaCode.
     * @return the value of aloaCode.
	 * @see #setAloaCode
     */
    @MetaData (size=3, scale=0, offset=240, required=false)
    public String getAloaCode();
    	
    /**
     * Set the value of aloaCode.
	 * @param value the new value of aloaCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAloaCode
     */
    public void setAloaCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countyCode.
     * @return the value of countyCode.
	 * @see #setCountyCode
     */
    @MetaData (size=6, scale=0, offset=243, required=false)
    public String getCountyCode();
    	
    /**
     * Set the value of countyCode.
	 * @param value the new value of countyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountyCode
     */
    public void setCountyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productTraining.
     * @return the value of productTraining.
	 * @see #setProductTraining
     */
    @MetaData (size=6, scale=0, offset=249, required=false)
    public String getProductTraining();
    	
    /**
     * Set the value of productTraining.
	 * @param value the new value of productTraining.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductTraining
     */
    public void setProductTraining(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productLine.
     * @return the value of productLine.
	 * @see #setProductLine
     */
    @MetaData (size=2, scale=0, offset=255, required=false)
    public String getProductLine();
    	
    /**
     * Set the value of productLine.
	 * @param value the new value of productLine.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductLine
     */
    public void setProductLine(String value) throws BusinessObjectException;
    
    /**
     * Get the value of finraSeriesCode.
     * @return the value of finraSeriesCode.
	 * @see #setFinraSeriesCode
     */
    @MetaData (size=2, scale=0, offset=257, required=false)
    public Long getFinraSeriesCode();
    	
    /**
     * Set the value of finraSeriesCode.
	 * @param value the new value of finraSeriesCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFinraSeriesCode
     */
    public void setFinraSeriesCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of goalType.
     * @return the value of goalType.
	 * @see #setGoalType
     */
    @MetaData (size=10, scale=0, offset=259, required=false)
    public String getGoalType();
    	
    /**
     * Set the value of goalType.
	 * @param value the new value of goalType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGoalType
     */
    public void setGoalType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of goalLevel.
     * @return the value of goalLevel.
	 * @see #setGoalLevel
     */
    @MetaData (size=2, scale=0, offset=269, required=false)
    public String getGoalLevel();
    	
    /**
     * Set the value of goalLevel.
	 * @param value the new value of goalLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGoalLevel
     */
    public void setGoalLevel(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coveragePlanCode.
     * @return the value of coveragePlanCode.
	 * @see #setCoveragePlanCode
     */
    @MetaData (size=6, scale=0, offset=271, required=false)
    public String getCoveragePlanCode();
    	
    /**
     * Set the value of coveragePlanCode.
	 * @param value the new value of coveragePlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoveragePlanCode
     */
    public void setCoveragePlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eftPriorityNumber.
     * @return the value of eftPriorityNumber.
	 * @see #setEftPriorityNumber
     */
    @MetaData (size=2, scale=0, offset=277, required=false)
    public Long getEftPriorityNumber();
    	
    /**
     * Set the value of eftPriorityNumber.
	 * @param value the new value of eftPriorityNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEftPriorityNumber
     */
    public void setEftPriorityNumber(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of productGrouping.
     * @return the value of productGrouping.
	 * @see #setProductGrouping
     */
    @MetaData (size=2, scale=0, offset=279, required=false)
    public String getProductGrouping();
    	
    /**
     * Set the value of productGrouping.
	 * @param value the new value of productGrouping.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductGrouping
     */
    public void setProductGrouping(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distributionTblId.
     * @return the value of distributionTblId.
	 * @see #setDistributionTblId
     */
    @MetaData (size=3, scale=0, offset=281, required=false)
    public String getDistributionTblId();
    	
    /**
     * Set the value of distributionTblId.
	 * @param value the new value of distributionTblId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistributionTblId
     */
    public void setDistributionTblId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAccountId.
     * @return the value of agentAccountId.
	 * @see #setAgentAccountId
     */
    @MetaData (size=6, scale=0, offset=284, required=false)
    public String getAgentAccountId();
    	
    /**
     * Set the value of agentAccountId.
	 * @param value the new value of agentAccountId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAccountId
     */
    public void setAgentAccountId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of requestType.
     * @return the value of requestType.
	 * @see #setRequestType
     */
    @MetaData (size=1, scale=0, offset=290, required=false)
    public String getRequestType();
    	
    /**
     * Set the value of requestType.
	 * @param value the new value of requestType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRequestType
     */
    public void setRequestType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of producerGrpCode.
     * @return the value of producerGrpCode.
	 * @see #setProducerGrpCode
     */
    @MetaData (size=2, scale=0, offset=291, required=false)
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
    @MetaData (size=2, scale=0, offset=293, required=false)
    public String getLvl1AgentRoleCd();
    	
    /**
     * Set the value of lvl1AgentRoleCd.
	 * @param value the new value of lvl1AgentRoleCd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLvl1AgentRoleCd
     */
    public void setLvl1AgentRoleCd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lvl1AgentId.
     * @return the value of lvl1AgentId.
	 * @see #setLvl1AgentId
     */
    @MetaData (size=10, scale=0, offset=295, required=false)
    public String getLvl1AgentId();
    	
    /**
     * Set the value of lvl1AgentId.
	 * @param value the new value of lvl1AgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLvl1AgentId
     */
    public void setLvl1AgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lvl1AgentPro.
     * @return the value of lvl1AgentPro.
	 * @see #setLvl1AgentPro
     */
    @MetaData (size=3, scale=0, offset=305, required=false)
    public String getLvl1AgentPro();
    	
    /**
     * Set the value of lvl1AgentPro.
	 * @param value the new value of lvl1AgentPro.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLvl1AgentPro
     */
    public void setLvl1AgentPro(String value) throws BusinessObjectException;
    
    /**
     * Get the value of moreIndicator.
     * @return the value of moreIndicator.
	 * @see #setMoreIndicator
     */
    @MetaData (size=1, scale=0, offset=308, required=false)
    public String getMoreIndicator();
    	
    /**
     * Set the value of moreIndicator.
	 * @param value the new value of moreIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMoreIndicator
     */
    public void setMoreIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldData.
     * @return the value of oldData.
	 * @see #setOldData
     */
    @MetaData (size=950, scale=0, offset=309, required=false)
    public String getOldData();
    	
    /**
     * Set the value of oldData.
	 * @param value the new value of oldData.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldData
     */
    public void setOldData(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newData.
     * @return the value of newData.
	 * @see #setNewData
     */
    @MetaData (size=950, scale=0, offset=1259, required=false)
    public String getNewData();
    	
    /**
     * Set the value of newData.
	 * @param value the new value of newData.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewData
     */
    public void setNewData(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=2209, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
}
