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
 * Interface for AgentCommission object.
 */
public interface AgentCommission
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
    @MetaData (size=3, scale=0, offset=13, required=true)
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of hindexEffectiveDate.
     * @return the value of hindexEffectiveDate.
	 * @see #setHindexEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=16, required=false)
    public Date getHindexEffectiveDate();
    	
    /**
     * Set the value of hindexEffectiveDate.
	 * @param value the new value of hindexEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHindexEffectiveDate
     */
    public void setHindexEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of superiorAgentId.
     * @return the value of superiorAgentId.
	 * @see #setSuperiorAgentId
     */
    @MetaData (size=10, scale=0, offset=24, required=false)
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
    @MetaData (size=3, scale=0, offset=34, required=false)
    public String getSuperiorAgentProfile();
    	
    /**
     * Set the value of superiorAgentProfile.
	 * @param value the new value of superiorAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSuperiorAgentProfile
     */
    public void setSuperiorAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=37, required=false)
    public String getLastChangeOperator();
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeDate.
     * @return the value of lastChangeDate.
	 * @see #setLastChangeDate
     */
    @MetaData (size=8, scale=0, offset=45, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of replaceInd.
     * @return the value of replaceInd.
	 * @see #setReplaceInd
     */
    @MetaData (size=1, scale=0, offset=53, required=false)
    public String getReplaceInd();
    	
    /**
     * Set the value of replaceInd.
	 * @param value the new value of replaceInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReplaceInd
     */
    public void setReplaceInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentCommissionAgentCommissionData.
     * @return the value of AgentCommissionAgentCommissionData.
	 * @see #setAgentCommissionAgentCommissionData
     */
    @MetaData (size=371, offset=54)
    public AgentCommissionAgentCommissionData getAgentCommissionAgentCommissionData();

    /**
	 * Sets the value of AgentCommissionAgentCommissionData.
	 * @param value the new value of AgentCommissionAgentCommissionData.
	 * @see #getAgentCommissionAgentCommissionData
	 */
    public void setAgentCommissionAgentCommissionData(AgentCommissionAgentCommissionData value);
    
    /**
     * Get the value of AgentCommissionPlanTableOverrideData.
	 * @return the value of AgentCommissionPlanTableOverrideData
     */
    @MetaData (size=16, occurrenceCount=20, offset=425)
    public List<AgentCommissionPlanTableOverrideData> getAgentCommissionPlanTableOverrideData();
    
    /**
     * Create an new instance of AgentCommissionPlanTableOverrideDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentCommissionPlanTableOverrideData createAgentCommissionPlanTableOverrideData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentCommissionPlanTableOverrideData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentCommissionPlanTableOverrideData(AgentCommissionPlanTableOverrideData value) throws BusinessObjectException;
    
    
    /**
     * Get the value of AgentCommissionReferentialAddressData.
	 * @return the value of AgentCommissionReferentialAddressData
     */
    @MetaData (size=19, occurrenceCount=99, offset=745)
    public List<AgentCommissionReferentialAddressData> getAgentCommissionReferentialAddressData();
    
    /**
     * Create an new instance of AgentCommissionReferentialAddressDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentCommissionReferentialAddressData createAgentCommissionReferentialAddressData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentCommissionReferentialAddressData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentCommissionReferentialAddressData(AgentCommissionReferentialAddressData value) throws BusinessObjectException;
    
    
    /**
     * Get the value of AgentCommissionFlexCompData.
	 * @return the value of AgentCommissionFlexCompData
     */
    @MetaData (size=13, occurrenceCount=99, offset=2626)
    public List<AgentCommissionFlexCompData> getAgentCommissionFlexCompData();
    
    /**
     * Create an new instance of AgentCommissionFlexCompDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentCommissionFlexCompData createAgentCommissionFlexCompData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentCommissionFlexCompData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentCommissionFlexCompData(AgentCommissionFlexCompData value) throws BusinessObjectException;
    
    
    /**
     * Get the value of payAtAcrLevel.
     * @return the value of payAtAcrLevel.
	 * @see #setPayAtAcrLevel
     */
    @MetaData (size=1, scale=0, offset=3913, required=false)
    public String getPayAtAcrLevel();
    	
    /**
     * Set the value of payAtAcrLevel.
	 * @param value the new value of payAtAcrLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayAtAcrLevel
     */
    public void setPayAtAcrLevel(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paymentMethod.
     * @return the value of paymentMethod.
	 * @see #setPaymentMethod
     */
    @MetaData (size=1, scale=0, offset=3914, required=false, avref="ACRPaymentMethod")
    public String getPaymentMethod();
    	
    /**
     * Set the value of paymentMethod.
	 * @param value the new value of paymentMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentMethod
     */
    public void setPaymentMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newTerminationDate.
     * @return the value of newTerminationDate.
	 * @see #setNewTerminationDate
     */
    @MetaData (size=8, scale=0, offset=3915, required=false)
    public Date getNewTerminationDate();
    	
    /**
     * Set the value of newTerminationDate.
	 * @param value the new value of newTerminationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewTerminationDate
     */
    public void setNewTerminationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of cascadingInd.
     * @return the value of cascadingInd.
	 * @see #setCascadingInd
     */
    @MetaData (size=1, scale=0, offset=3923, required=false)
    public String getCascadingInd();
    	
    /**
     * Set the value of cascadingInd.
	 * @param value the new value of cascadingInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCascadingInd
     */
    public void setCascadingInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advisorBillingSwitch.
     * @return the value of advisorBillingSwitch.
	 * @see #setAdvisorBillingSwitch
     */
    @MetaData (size=1, scale=0, offset=3924, required=false)
    public String getAdvisorBillingSwitch();
    	
    /**
     * Set the value of advisorBillingSwitch.
	 * @param value the new value of advisorBillingSwitch.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvisorBillingSwitch
     */
    public void setAdvisorBillingSwitch(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advUpdBillingCount.
     * @return the value of advUpdBillingCount.
	 * @see #setAdvUpdBillingCount
     */
    @MetaData (size=3, scale=0, offset=3925, required=false)
    public Long getAdvUpdBillingCount();
    	
    /**
     * Set the value of advUpdBillingCount.
	 * @param value the new value of advUpdBillingCount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvUpdBillingCount
     */
    public void setAdvUpdBillingCount(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentCommissionAdvUpdBillingData.
	 * @return the value of AgentCommissionAdvUpdBillingData
     */
    @MetaData (size=37, occurrenceCount=200, offset=3928)
    public List<AgentCommissionAdvUpdBillingData> getAgentCommissionAdvUpdBillingData();
    
    /**
     * Create an new instance of AgentCommissionAdvUpdBillingDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentCommissionAdvUpdBillingData createAgentCommissionAdvUpdBillingData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentCommissionAdvUpdBillingData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentCommissionAdvUpdBillingData(AgentCommissionAdvUpdBillingData value) throws BusinessObjectException;
    
    
    /**
     * Get the value of effectiveDteInd.
     * @return the value of effectiveDteInd.
	 * @see #setEffectiveDteInd
     */
    @MetaData (size=1, scale=0, offset=11328, required=false)
    public String getEffectiveDteInd();
    	
    /**
     * Set the value of effectiveDteInd.
	 * @param value the new value of effectiveDteInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDteInd
     */
    public void setEffectiveDteInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of hierarchyLevelInd.
     * @return the value of hierarchyLevelInd.
	 * @see #setHierarchyLevelInd
     */
    @MetaData (size=1, scale=0, offset=11329, required=false)
    public String getHierarchyLevelInd();
    	
    /**
     * Set the value of hierarchyLevelInd.
	 * @param value the new value of hierarchyLevelInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyLevelInd
     */
    public void setHierarchyLevelInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiContractTypeCodeInd.
     * @return the value of amiContractTypeCodeInd.
	 * @see #setAmiContractTypeCodeInd
     */
    @MetaData (size=1, scale=0, offset=11330, required=false)
    public String getAmiContractTypeCodeInd();
    	
    /**
     * Set the value of amiContractTypeCodeInd.
	 * @param value the new value of amiContractTypeCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiContractTypeCodeInd
     */
    public void setAmiContractTypeCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiAdvancePlanCodeInd.
     * @return the value of amiAdvancePlanCodeInd.
	 * @see #setAmiAdvancePlanCodeInd
     */
    @MetaData (size=1, scale=0, offset=11331, required=false)
    public String getAmiAdvancePlanCodeInd();
    	
    /**
     * Set the value of amiAdvancePlanCodeInd.
	 * @param value the new value of amiAdvancePlanCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiAdvancePlanCodeInd
     */
    public void setAmiAdvancePlanCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distTableInd.
     * @return the value of distTableInd.
	 * @see #setDistTableInd
     */
    @MetaData (size=1, scale=0, offset=11332, required=false)
    public String getDistTableInd();
    	
    /**
     * Set the value of distTableInd.
	 * @param value the new value of distTableInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistTableInd
     */
    public void setDistTableInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of supAgentIdInd.
     * @return the value of supAgentIdInd.
	 * @see #setSupAgentIdInd
     */
    @MetaData (size=1, scale=0, offset=11333, required=false)
    public String getSupAgentIdInd();
    	
    /**
     * Set the value of supAgentIdInd.
	 * @param value the new value of supAgentIdInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSupAgentIdInd
     */
    public void setSupAgentIdInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of supAgentProInd.
     * @return the value of supAgentProInd.
	 * @see #setSupAgentProInd
     */
    @MetaData (size=1, scale=0, offset=11334, required=false)
    public String getSupAgentProInd();
    	
    /**
     * Set the value of supAgentProInd.
	 * @param value the new value of supAgentProInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSupAgentProInd
     */
    public void setSupAgentProInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiReferralFeeInd.
     * @return the value of amiReferralFeeInd.
	 * @see #setAmiReferralFeeInd
     */
    @MetaData (size=1, scale=0, offset=11335, required=false)
    public String getAmiReferralFeeInd();
    	
    /**
     * Set the value of amiReferralFeeInd.
	 * @param value the new value of amiReferralFeeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiReferralFeeInd
     */
    public void setAmiReferralFeeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiExpenseAllowInd.
     * @return the value of amiExpenseAllowInd.
	 * @see #setAmiExpenseAllowInd
     */
    @MetaData (size=1, scale=0, offset=11336, required=false)
    public String getAmiExpenseAllowInd();
    	
    /**
     * Set the value of amiExpenseAllowInd.
	 * @param value the new value of amiExpenseAllowInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiExpenseAllowInd
     */
    public void setAmiExpenseAllowInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiServiceFeeInd.
     * @return the value of amiServiceFeeInd.
	 * @see #setAmiServiceFeeInd
     */
    @MetaData (size=1, scale=0, offset=11337, required=false)
    public String getAmiServiceFeeInd();
    	
    /**
     * Set the value of amiServiceFeeInd.
	 * @param value the new value of amiServiceFeeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiServiceFeeInd
     */
    public void setAmiServiceFeeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiNetCommissionInd.
     * @return the value of amiNetCommissionInd.
	 * @see #setAmiNetCommissionInd
     */
    @MetaData (size=1, scale=0, offset=11338, required=false)
    public String getAmiNetCommissionInd();
    	
    /**
     * Set the value of amiNetCommissionInd.
	 * @param value the new value of amiNetCommissionInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiNetCommissionInd
     */
    public void setAmiNetCommissionInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of netCommEligDteInd.
     * @return the value of netCommEligDteInd.
	 * @see #setNetCommEligDteInd
     */
    @MetaData (size=1, scale=0, offset=11339, required=false)
    public String getNetCommEligDteInd();
    	
    /**
     * Set the value of netCommEligDteInd.
	 * @param value the new value of netCommEligDteInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNetCommEligDteInd
     */
    public void setNetCommEligDteInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of legCodeIdInd.
     * @return the value of legCodeIdInd.
	 * @see #setLegCodeIdInd
     */
    @MetaData (size=1, scale=0, offset=11340, required=false)
    public String getLegCodeIdInd();
    	
    /**
     * Set the value of legCodeIdInd.
	 * @param value the new value of legCodeIdInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLegCodeIdInd
     */
    public void setLegCodeIdInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of regionNumberInd.
     * @return the value of regionNumberInd.
	 * @see #setRegionNumberInd
     */
    @MetaData (size=1, scale=0, offset=11341, required=false)
    public String getRegionNumberInd();
    	
    /**
     * Set the value of regionNumberInd.
	 * @param value the new value of regionNumberInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRegionNumberInd
     */
    public void setRegionNumberInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of genDownExtractInd.
     * @return the value of genDownExtractInd.
	 * @see #setGenDownExtractInd
     */
    @MetaData (size=1, scale=0, offset=11342, required=false)
    public String getGenDownExtractInd();
    	
    /**
     * Set the value of genDownExtractInd.
	 * @param value the new value of genDownExtractInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGenDownExtractInd
     */
    public void setGenDownExtractInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of servDateInd.
     * @return the value of servDateInd.
	 * @see #setServDateInd
     */
    @MetaData (size=1, scale=0, offset=11343, required=false)
    public String getServDateInd();
    	
    /**
     * Set the value of servDateInd.
	 * @param value the new value of servDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServDateInd
     */
    public void setServDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of accessEffDateInd.
     * @return the value of accessEffDateInd.
	 * @see #setAccessEffDateInd
     */
    @MetaData (size=1, scale=0, offset=11344, required=false)
    public String getAccessEffDateInd();
    	
    /**
     * Set the value of accessEffDateInd.
	 * @param value the new value of accessEffDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccessEffDateInd
     */
    public void setAccessEffDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of accessEndDateInd.
     * @return the value of accessEndDateInd.
	 * @see #setAccessEndDateInd
     */
    @MetaData (size=1, scale=0, offset=11345, required=false)
    public String getAccessEndDateInd();
    	
    /**
     * Set the value of accessEndDateInd.
	 * @param value the new value of accessEndDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccessEndDateInd
     */
    public void setAccessEndDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea1Ind.
     * @return the value of userArea1Ind.
	 * @see #setUserArea1Ind
     */
    @MetaData (size=1, scale=0, offset=11346, required=false)
    public String getUserArea1Ind();
    	
    /**
     * Set the value of userArea1Ind.
	 * @param value the new value of userArea1Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea1Ind
     */
    public void setUserArea1Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea2Ind.
     * @return the value of userArea2Ind.
	 * @see #setUserArea2Ind
     */
    @MetaData (size=1, scale=0, offset=11347, required=false)
    public String getUserArea2Ind();
    	
    /**
     * Set the value of userArea2Ind.
	 * @param value the new value of userArea2Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea2Ind
     */
    public void setUserArea2Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of houseAcctInd.
     * @return the value of houseAcctInd.
	 * @see #setHouseAcctInd
     */
    @MetaData (size=1, scale=0, offset=11348, required=false)
    public String getHouseAcctInd();
    	
    /**
     * Set the value of houseAcctInd.
	 * @param value the new value of houseAcctInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHouseAcctInd
     */
    public void setHouseAcctInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiFicaInd.
     * @return the value of amiFicaInd.
	 * @see #setAmiFicaInd
     */
    @MetaData (size=1, scale=0, offset=11349, required=false)
    public String getAmiFicaInd();
    	
    /**
     * Set the value of amiFicaInd.
	 * @param value the new value of amiFicaInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiFicaInd
     */
    public void setAmiFicaInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiPositionTypeInd.
     * @return the value of amiPositionTypeInd.
	 * @see #setAmiPositionTypeInd
     */
    @MetaData (size=1, scale=0, offset=11350, required=false)
    public String getAmiPositionTypeInd();
    	
    /**
     * Set the value of amiPositionTypeInd.
	 * @param value the new value of amiPositionTypeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiPositionTypeInd
     */
    public void setAmiPositionTypeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of brokerDealerNumInd.
     * @return the value of brokerDealerNumInd.
	 * @see #setBrokerDealerNumInd
     */
    @MetaData (size=1, scale=0, offset=11351, required=false)
    public String getBrokerDealerNumInd();
    	
    /**
     * Set the value of brokerDealerNumInd.
	 * @param value the new value of brokerDealerNumInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBrokerDealerNumInd
     */
    public void setBrokerDealerNumInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of bdBranchNumInd.
     * @return the value of bdBranchNumInd.
	 * @see #setBdBranchNumInd
     */
    @MetaData (size=1, scale=0, offset=11352, required=false)
    public String getBdBranchNumInd();
    	
    /**
     * Set the value of bdBranchNumInd.
	 * @param value the new value of bdBranchNumInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBdBranchNumInd
     */
    public void setBdBranchNumInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of otherBdCodeInd.
     * @return the value of otherBdCodeInd.
	 * @see #setOtherBdCodeInd
     */
    @MetaData (size=1, scale=0, offset=11353, required=false)
    public String getOtherBdCodeInd();
    	
    /**
     * Set the value of otherBdCodeInd.
	 * @param value the new value of otherBdCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOtherBdCodeInd
     */
    public void setOtherBdCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiOsjInd.
     * @return the value of amiOsjInd.
	 * @see #setAmiOsjInd
     */
    @MetaData (size=1, scale=0, offset=11354, required=false)
    public String getAmiOsjInd();
    	
    /**
     * Set the value of amiOsjInd.
	 * @param value the new value of amiOsjInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiOsjInd
     */
    public void setAmiOsjInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiSkipCalcInd.
     * @return the value of amiSkipCalcInd.
	 * @see #setAmiSkipCalcInd
     */
    @MetaData (size=1, scale=0, offset=11355, required=false)
    public String getAmiSkipCalcInd();
    	
    /**
     * Set the value of amiSkipCalcInd.
	 * @param value the new value of amiSkipCalcInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiSkipCalcInd
     */
    public void setAmiSkipCalcInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiReplaceInd.
     * @return the value of amiReplaceInd.
	 * @see #setAmiReplaceInd
     */
    @MetaData (size=1, scale=0, offset=11356, required=false)
    public String getAmiReplaceInd();
    	
    /**
     * Set the value of amiReplaceInd.
	 * @param value the new value of amiReplaceInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiReplaceInd
     */
    public void setAmiReplaceInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of termDateInd.
     * @return the value of termDateInd.
	 * @see #setTermDateInd
     */
    @MetaData (size=1, scale=0, offset=11357, required=false)
    public String getTermDateInd();
    	
    /**
     * Set the value of termDateInd.
	 * @param value the new value of termDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTermDateInd
     */
    public void setTermDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of termReasonInd.
     * @return the value of termReasonInd.
	 * @see #setTermReasonInd
     */
    @MetaData (size=1, scale=0, offset=11358, required=false)
    public String getTermReasonInd();
    	
    /**
     * Set the value of termReasonInd.
	 * @param value the new value of termReasonInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTermReasonInd
     */
    public void setTermReasonInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentTermStatusInd.
     * @return the value of agentTermStatusInd.
	 * @see #setAgentTermStatusInd
     */
    @MetaData (size=1, scale=0, offset=11359, required=false)
    public String getAgentTermStatusInd();
    	
    /**
     * Set the value of agentTermStatusInd.
	 * @param value the new value of agentTermStatusInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentTermStatusInd
     */
    public void setAgentTermStatusInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newTermDateInd.
     * @return the value of newTermDateInd.
	 * @see #setNewTermDateInd
     */
    @MetaData (size=1, scale=0, offset=11360, required=false)
    public String getNewTermDateInd();
    	
    /**
     * Set the value of newTermDateInd.
	 * @param value the new value of newTermDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewTermDateInd
     */
    public void setNewTermDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of reversionToInd.
     * @return the value of reversionToInd.
	 * @see #setReversionToInd
     */
    @MetaData (size=1, scale=0, offset=11361, required=false)
    public String getReversionToInd();
    	
    /**
     * Set the value of reversionToInd.
	 * @param value the new value of reversionToInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversionToInd
     */
    public void setReversionToInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revertLevelInd.
     * @return the value of revertLevelInd.
	 * @see #setRevertLevelInd
     */
    @MetaData (size=1, scale=0, offset=11362, required=false)
    public String getRevertLevelInd();
    	
    /**
     * Set the value of revertLevelInd.
	 * @param value the new value of revertLevelInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevertLevelInd
     */
    public void setRevertLevelInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revertAgtIdInd.
     * @return the value of revertAgtIdInd.
	 * @see #setRevertAgtIdInd
     */
    @MetaData (size=1, scale=0, offset=11363, required=false)
    public String getRevertAgtIdInd();
    	
    /**
     * Set the value of revertAgtIdInd.
	 * @param value the new value of revertAgtIdInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevertAgtIdInd
     */
    public void setRevertAgtIdInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revertAgtProfileInd.
     * @return the value of revertAgtProfileInd.
	 * @see #setRevertAgtProfileInd
     */
    @MetaData (size=1, scale=0, offset=11364, required=false)
    public String getRevertAgtProfileInd();
    	
    /**
     * Set the value of revertAgtProfileInd.
	 * @param value the new value of revertAgtProfileInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevertAgtProfileInd
     */
    public void setRevertAgtProfileInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payAtAcrLevelInd.
     * @return the value of payAtAcrLevelInd.
	 * @see #setPayAtAcrLevelInd
     */
    @MetaData (size=1, scale=0, offset=11365, required=false)
    public String getPayAtAcrLevelInd();
    	
    /**
     * Set the value of payAtAcrLevelInd.
	 * @param value the new value of payAtAcrLevelInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayAtAcrLevelInd
     */
    public void setPayAtAcrLevelInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paymentMethodInd.
     * @return the value of paymentMethodInd.
	 * @see #setPaymentMethodInd
     */
    @MetaData (size=1, scale=0, offset=11366, required=false)
    public String getPaymentMethodInd();
    	
    /**
     * Set the value of paymentMethodInd.
	 * @param value the new value of paymentMethodInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentMethodInd
     */
    public void setPaymentMethodInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiPayAtAcrLevelInd.
     * @return the value of amiPayAtAcrLevelInd.
	 * @see #setAmiPayAtAcrLevelInd
     */
    @MetaData (size=1, scale=0, offset=11367, required=false)
    public String getAmiPayAtAcrLevelInd();
    	
    /**
     * Set the value of amiPayAtAcrLevelInd.
	 * @param value the new value of amiPayAtAcrLevelInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiPayAtAcrLevelInd
     */
    public void setAmiPayAtAcrLevelInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiPaymentMethodInd.
     * @return the value of amiPaymentMethodInd.
	 * @see #setAmiPaymentMethodInd
     */
    @MetaData (size=1, scale=0, offset=11368, required=false)
    public String getAmiPaymentMethodInd();
    	
    /**
     * Set the value of amiPaymentMethodInd.
	 * @param value the new value of amiPaymentMethodInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiPaymentMethodInd
     */
    public void setAmiPaymentMethodInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of chdReferCompCodeInd.
     * @return the value of chdReferCompCodeInd.
	 * @see #setChdReferCompCodeInd
     */
    @MetaData (size=1, scale=0, offset=11369, required=false)
    public String getChdReferCompCodeInd();
    	
    /**
     * Set the value of chdReferCompCodeInd.
	 * @param value the new value of chdReferCompCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChdReferCompCodeInd
     */
    public void setChdReferCompCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of chdReferAddressIdInd.
     * @return the value of chdReferAddressIdInd.
	 * @see #setChdReferAddressIdInd
     */
    @MetaData (size=1, scale=0, offset=11370, required=false)
    public String getChdReferAddressIdInd();
    	
    /**
     * Set the value of chdReferAddressIdInd.
	 * @param value the new value of chdReferAddressIdInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChdReferAddressIdInd
     */
    public void setChdReferAddressIdInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of chdReferRecordTypeInd.
     * @return the value of chdReferRecordTypeInd.
	 * @see #setChdReferRecordTypeInd
     */
    @MetaData (size=1, scale=0, offset=11371, required=false)
    public String getChdReferRecordTypeInd();
    	
    /**
     * Set the value of chdReferRecordTypeInd.
	 * @param value the new value of chdReferRecordTypeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChdReferRecordTypeInd
     */
    public void setChdReferRecordTypeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of chdReferAddressTypeInd.
     * @return the value of chdReferAddressTypeInd.
	 * @see #setChdReferAddressTypeInd
     */
    @MetaData (size=1, scale=0, offset=11372, required=false)
    public String getChdReferAddressTypeInd();
    	
    /**
     * Set the value of chdReferAddressTypeInd.
	 * @param value the new value of chdReferAddressTypeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChdReferAddressTypeInd
     */
    public void setChdReferAddressTypeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of chdCommRateOverrideInd.
     * @return the value of chdCommRateOverrideInd.
	 * @see #setChdCommRateOverrideInd
     */
    @MetaData (size=1, scale=0, offset=11373, required=false)
    public String getChdCommRateOverrideInd();
    	
    /**
     * Set the value of chdCommRateOverrideInd.
	 * @param value the new value of chdCommRateOverrideInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChdCommRateOverrideInd
     */
    public void setChdCommRateOverrideInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of chdTblEntryOverrideInd.
     * @return the value of chdTblEntryOverrideInd.
	 * @see #setChdTblEntryOverrideInd
     */
    @MetaData (size=1, scale=0, offset=11374, required=false)
    public String getChdTblEntryOverrideInd();
    	
    /**
     * Set the value of chdTblEntryOverrideInd.
	 * @param value the new value of chdTblEntryOverrideInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChdTblEntryOverrideInd
     */
    public void setChdTblEntryOverrideInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of chdAmiOverrideInd.
     * @return the value of chdAmiOverrideInd.
	 * @see #setChdAmiOverrideInd
     */
    @MetaData (size=1, scale=0, offset=11375, required=false)
    public String getChdAmiOverrideInd();
    	
    /**
     * Set the value of chdAmiOverrideInd.
	 * @param value the new value of chdAmiOverrideInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChdAmiOverrideInd
     */
    public void setChdAmiOverrideInd(String value) throws BusinessObjectException;
}
