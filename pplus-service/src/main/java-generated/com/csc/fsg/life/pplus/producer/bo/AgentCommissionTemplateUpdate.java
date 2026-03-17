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
 * Interface for AgentCommissionTemplateUpdate object.
 */
public interface AgentCommissionTemplateUpdate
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
     * Get the value of AgentCommissionTemplateUpdateAgentCommissionData.
     * @return the value of AgentCommissionTemplateUpdateAgentCommissionData.
	 * @see #setAgentCommissionTemplateUpdateAgentCommissionData
     */
    @MetaData (size=371, offset=54)
    public AgentCommissionTemplateUpdateAgentCommissionData getAgentCommissionTemplateUpdateAgentCommissionData();

    /**
	 * Sets the value of AgentCommissionTemplateUpdateAgentCommissionData.
	 * @param value the new value of AgentCommissionTemplateUpdateAgentCommissionData.
	 * @see #getAgentCommissionTemplateUpdateAgentCommissionData
	 */
    public void setAgentCommissionTemplateUpdateAgentCommissionData(AgentCommissionTemplateUpdateAgentCommissionData value);
    
    /**
     * Get the value of AgentCommissionTemplateUpdatePlanTableOverrideData.
	 * @return the value of AgentCommissionTemplateUpdatePlanTableOverrideData
     */
    @MetaData (size=16, occurrenceCount=20, offset=425)
    public List<AgentCommissionTemplateUpdatePlanTableOverrideData> getAgentCommissionTemplateUpdatePlanTableOverrideData();
    
    /**
     * Create an new instance of AgentCommissionTemplateUpdatePlanTableOverrideDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentCommissionTemplateUpdatePlanTableOverrideData createAgentCommissionTemplateUpdatePlanTableOverrideData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentCommissionTemplateUpdatePlanTableOverrideData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentCommissionTemplateUpdatePlanTableOverrideData(AgentCommissionTemplateUpdatePlanTableOverrideData value) throws BusinessObjectException;
    
    
    /**
     * Get the value of AgentCommissionTemplateUpdateReferentialAddressData.
	 * @return the value of AgentCommissionTemplateUpdateReferentialAddressData
     */
    @MetaData (size=19, occurrenceCount=99, offset=745)
    public List<AgentCommissionTemplateUpdateReferentialAddressData> getAgentCommissionTemplateUpdateReferentialAddressData();
    
    /**
     * Create an new instance of AgentCommissionTemplateUpdateReferentialAddressDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentCommissionTemplateUpdateReferentialAddressData createAgentCommissionTemplateUpdateReferentialAddressData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentCommissionTemplateUpdateReferentialAddressData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentCommissionTemplateUpdateReferentialAddressData(AgentCommissionTemplateUpdateReferentialAddressData value) throws BusinessObjectException;
    
    
    /**
     * Get the value of AgentCommissionTemplateUpdateFlexCompData.
	 * @return the value of AgentCommissionTemplateUpdateFlexCompData
     */
    @MetaData (size=13, occurrenceCount=99, offset=2626)
    public List<AgentCommissionTemplateUpdateFlexCompData> getAgentCommissionTemplateUpdateFlexCompData();
    
    /**
     * Create an new instance of AgentCommissionTemplateUpdateFlexCompDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentCommissionTemplateUpdateFlexCompData createAgentCommissionTemplateUpdateFlexCompData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentCommissionTemplateUpdateFlexCompData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentCommissionTemplateUpdateFlexCompData(AgentCommissionTemplateUpdateFlexCompData value) throws BusinessObjectException;
    
    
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
    @MetaData (size=1, scale=0, offset=3914, required=false)
    public String getPaymentMethod();
    	
    /**
     * Set the value of paymentMethod.
	 * @param value the new value of paymentMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentMethod
     */
    public void setPaymentMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cascadeInd.
     * @return the value of cascadeInd.
	 * @see #setCascadeInd
     */
    @MetaData (size=1, scale=0, offset=3915, required=false)
    public String getCascadeInd();
    	
    /**
     * Set the value of cascadeInd.
	 * @param value the new value of cascadeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCascadeInd
     */
    public void setCascadeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pitEffectiveDt.
     * @return the value of pitEffectiveDt.
	 * @see #setPitEffectiveDt
     */
    @MetaData (size=8, scale=0, offset=3916, required=false)
    public Date getPitEffectiveDt();
    	
    /**
     * Set the value of pitEffectiveDt.
	 * @param value the new value of pitEffectiveDt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPitEffectiveDt
     */
    public void setPitEffectiveDt(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of contractTypeCodeInd.
     * @return the value of contractTypeCodeInd.
	 * @see #setContractTypeCodeInd
     */
    @MetaData (size=1, scale=0, offset=3924, required=false)
    public String getContractTypeCodeInd();
    	
    /**
     * Set the value of contractTypeCodeInd.
	 * @param value the new value of contractTypeCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContractTypeCodeInd
     */
    public void setContractTypeCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advancePlanCodeInd.
     * @return the value of advancePlanCodeInd.
	 * @see #setAdvancePlanCodeInd
     */
    @MetaData (size=1, scale=0, offset=3925, required=false)
    public String getAdvancePlanCodeInd();
    	
    /**
     * Set the value of advancePlanCodeInd.
	 * @param value the new value of advancePlanCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvancePlanCodeInd
     */
    public void setAdvancePlanCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of templateSupIdInd.
     * @return the value of templateSupIdInd.
	 * @see #setTemplateSupIdInd
     */
    @MetaData (size=1, scale=0, offset=3926, required=false)
    public String getTemplateSupIdInd();
    	
    /**
     * Set the value of templateSupIdInd.
	 * @param value the new value of templateSupIdInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTemplateSupIdInd
     */
    public void setTemplateSupIdInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of templateSupProInd.
     * @return the value of templateSupProInd.
	 * @see #setTemplateSupProInd
     */
    @MetaData (size=1, scale=0, offset=3927, required=false)
    public String getTemplateSupProInd();
    	
    /**
     * Set the value of templateSupProInd.
	 * @param value the new value of templateSupProInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTemplateSupProInd
     */
    public void setTemplateSupProInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of skipCalcCascInd.
     * @return the value of skipCalcCascInd.
	 * @see #setSkipCalcCascInd
     */
    @MetaData (size=1, scale=0, offset=3928, required=false)
    public String getSkipCalcCascInd();
    	
    /**
     * Set the value of skipCalcCascInd.
	 * @param value the new value of skipCalcCascInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSkipCalcCascInd
     */
    public void setSkipCalcCascInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of referralFeeCascInd.
     * @return the value of referralFeeCascInd.
	 * @see #setReferralFeeCascInd
     */
    @MetaData (size=1, scale=0, offset=3929, required=false)
    public String getReferralFeeCascInd();
    	
    /**
     * Set the value of referralFeeCascInd.
	 * @param value the new value of referralFeeCascInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferralFeeCascInd
     */
    public void setReferralFeeCascInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of expenseAllowCascInd.
     * @return the value of expenseAllowCascInd.
	 * @see #setExpenseAllowCascInd
     */
    @MetaData (size=1, scale=0, offset=3930, required=false)
    public String getExpenseAllowCascInd();
    	
    /**
     * Set the value of expenseAllowCascInd.
	 * @param value the new value of expenseAllowCascInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getExpenseAllowCascInd
     */
    public void setExpenseAllowCascInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of serviceFeeCascInd.
     * @return the value of serviceFeeCascInd.
	 * @see #setServiceFeeCascInd
     */
    @MetaData (size=1, scale=0, offset=3931, required=false)
    public String getServiceFeeCascInd();
    	
    /**
     * Set the value of serviceFeeCascInd.
	 * @param value the new value of serviceFeeCascInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServiceFeeCascInd
     */
    public void setServiceFeeCascInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of netCommissionCascInd.
     * @return the value of netCommissionCascInd.
	 * @see #setNetCommissionCascInd
     */
    @MetaData (size=1, scale=0, offset=3932, required=false)
    public String getNetCommissionCascInd();
    	
    /**
     * Set the value of netCommissionCascInd.
	 * @param value the new value of netCommissionCascInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNetCommissionCascInd
     */
    public void setNetCommissionCascInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of netCommEligDteInd.
     * @return the value of netCommEligDteInd.
	 * @see #setNetCommEligDteInd
     */
    @MetaData (size=1, scale=0, offset=3933, required=false)
    public String getNetCommEligDteInd();
    	
    /**
     * Set the value of netCommEligDteInd.
	 * @param value the new value of netCommEligDteInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNetCommEligDteInd
     */
    public void setNetCommEligDteInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of waccInd.
     * @return the value of waccInd.
	 * @see #setWaccInd
     */
    @MetaData (size=1, scale=0, offset=3934, required=false)
    public String getWaccInd();
    	
    /**
     * Set the value of waccInd.
	 * @param value the new value of waccInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getWaccInd
     */
    public void setWaccInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of serviceDateInd.
     * @return the value of serviceDateInd.
	 * @see #setServiceDateInd
     */
    @MetaData (size=1, scale=0, offset=3935, required=false)
    public String getServiceDateInd();
    	
    /**
     * Set the value of serviceDateInd.
	 * @param value the new value of serviceDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServiceDateInd
     */
    public void setServiceDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of dartEffectiveDteInd.
     * @return the value of dartEffectiveDteInd.
	 * @see #setDartEffectiveDteInd
     */
    @MetaData (size=1, scale=0, offset=3936, required=false)
    public String getDartEffectiveDteInd();
    	
    /**
     * Set the value of dartEffectiveDteInd.
	 * @param value the new value of dartEffectiveDteInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDartEffectiveDteInd
     */
    public void setDartEffectiveDteInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of dartTerminDteInd.
     * @return the value of dartTerminDteInd.
	 * @see #setDartTerminDteInd
     */
    @MetaData (size=1, scale=0, offset=3937, required=false)
    public String getDartTerminDteInd();
    	
    /**
     * Set the value of dartTerminDteInd.
	 * @param value the new value of dartTerminDteInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDartTerminDteInd
     */
    public void setDartTerminDteInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of reversionCodeInd.
     * @return the value of reversionCodeInd.
	 * @see #setReversionCodeInd
     */
    @MetaData (size=1, scale=0, offset=3938, required=false)
    public String getReversionCodeInd();
    	
    /**
     * Set the value of reversionCodeInd.
	 * @param value the new value of reversionCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversionCodeInd
     */
    public void setReversionCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revertLevelInd.
     * @return the value of revertLevelInd.
	 * @see #setRevertLevelInd
     */
    @MetaData (size=1, scale=0, offset=3939, required=false)
    public String getRevertLevelInd();
    	
    /**
     * Set the value of revertLevelInd.
	 * @param value the new value of revertLevelInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevertLevelInd
     */
    public void setRevertLevelInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revertAgentIdInd.
     * @return the value of revertAgentIdInd.
	 * @see #setRevertAgentIdInd
     */
    @MetaData (size=1, scale=0, offset=3940, required=false)
    public String getRevertAgentIdInd();
    	
    /**
     * Set the value of revertAgentIdInd.
	 * @param value the new value of revertAgentIdInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevertAgentIdInd
     */
    public void setRevertAgentIdInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revertAgentProInd.
     * @return the value of revertAgentProInd.
	 * @see #setRevertAgentProInd
     */
    @MetaData (size=1, scale=0, offset=3941, required=false)
    public String getRevertAgentProInd();
    	
    /**
     * Set the value of revertAgentProInd.
	 * @param value the new value of revertAgentProInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevertAgentProInd
     */
    public void setRevertAgentProInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of positionTypeCascInd.
     * @return the value of positionTypeCascInd.
	 * @see #setPositionTypeCascInd
     */
    @MetaData (size=1, scale=0, offset=3942, required=false)
    public String getPositionTypeCascInd();
    	
    /**
     * Set the value of positionTypeCascInd.
	 * @param value the new value of positionTypeCascInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPositionTypeCascInd
     */
    public void setPositionTypeCascInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea1Ind.
     * @return the value of userArea1Ind.
	 * @see #setUserArea1Ind
     */
    @MetaData (size=1, scale=0, offset=3943, required=false)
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
    @MetaData (size=1, scale=0, offset=3944, required=false)
    public String getUserArea2Ind();
    	
    /**
     * Set the value of userArea2Ind.
	 * @param value the new value of userArea2Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea2Ind
     */
    public void setUserArea2Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of flexCompInd.
     * @return the value of flexCompInd.
	 * @see #setFlexCompInd
     */
    @MetaData (size=1, scale=0, offset=3945, required=false)
    public String getFlexCompInd();
    	
    /**
     * Set the value of flexCompInd.
	 * @param value the new value of flexCompInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFlexCompInd
     */
    public void setFlexCompInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentCommissionTemplateUpdateAgentData.
	 * @return the value of AgentCommissionTemplateUpdateAgentData
     */
    @MetaData (size=10, occurrenceCount=1000, offset=3946)
    public List<AgentCommissionTemplateUpdateAgentData> getAgentCommissionTemplateUpdateAgentData();
    
    /**
     * Create an new instance of AgentCommissionTemplateUpdateAgentDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentCommissionTemplateUpdateAgentData createAgentCommissionTemplateUpdateAgentData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentCommissionTemplateUpdateAgentData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentCommissionTemplateUpdateAgentData(AgentCommissionTemplateUpdateAgentData value) throws BusinessObjectException;
    
}
