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
 * Interface for AgentCommissionTemplate object.
 */
public interface AgentCommissionTemplate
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
     * Get the value of AgentCommissionTemplateAgentCommissionData.
     * @return the value of AgentCommissionTemplateAgentCommissionData.
	 * @see #setAgentCommissionTemplateAgentCommissionData
     */
    @MetaData (size=371, offset=54)
    public AgentCommissionTemplateAgentCommissionData getAgentCommissionTemplateAgentCommissionData();

    /**
	 * Sets the value of AgentCommissionTemplateAgentCommissionData.
	 * @param value the new value of AgentCommissionTemplateAgentCommissionData.
	 * @see #getAgentCommissionTemplateAgentCommissionData
	 */
    public void setAgentCommissionTemplateAgentCommissionData(AgentCommissionTemplateAgentCommissionData value);
    
    /**
     * Get the value of AgentCommissionTemplatePlanTableOverrideData.
	 * @return the value of AgentCommissionTemplatePlanTableOverrideData
     */
    @MetaData (size=16, occurrenceCount=20, offset=425)
    public List<AgentCommissionTemplatePlanTableOverrideData> getAgentCommissionTemplatePlanTableOverrideData();
    
    /**
     * Create an new instance of AgentCommissionTemplatePlanTableOverrideDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentCommissionTemplatePlanTableOverrideData createAgentCommissionTemplatePlanTableOverrideData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentCommissionTemplatePlanTableOverrideData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentCommissionTemplatePlanTableOverrideData(AgentCommissionTemplatePlanTableOverrideData value) throws BusinessObjectException;
    
    
    /**
     * Get the value of AgentCommissionTemplateReferentialAddressData.
	 * @return the value of AgentCommissionTemplateReferentialAddressData
     */
    @MetaData (size=19, occurrenceCount=99, offset=745)
    public List<AgentCommissionTemplateReferentialAddressData> getAgentCommissionTemplateReferentialAddressData();
    
    /**
     * Create an new instance of AgentCommissionTemplateReferentialAddressDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentCommissionTemplateReferentialAddressData createAgentCommissionTemplateReferentialAddressData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentCommissionTemplateReferentialAddressData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentCommissionTemplateReferentialAddressData(AgentCommissionTemplateReferentialAddressData value) throws BusinessObjectException;
    
    
    /**
     * Get the value of AgentCommissionTemplateFlexCompData.
	 * @return the value of AgentCommissionTemplateFlexCompData
     */
    @MetaData (size=13, occurrenceCount=99, offset=2626)
    public List<AgentCommissionTemplateFlexCompData> getAgentCommissionTemplateFlexCompData();
    
    /**
     * Create an new instance of AgentCommissionTemplateFlexCompDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentCommissionTemplateFlexCompData createAgentCommissionTemplateFlexCompData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentCommissionTemplateFlexCompData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentCommissionTemplateFlexCompData(AgentCommissionTemplateFlexCompData value) throws BusinessObjectException;
    
    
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
}
