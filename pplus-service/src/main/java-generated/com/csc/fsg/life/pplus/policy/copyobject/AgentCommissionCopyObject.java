package com.csc.fsg.life.pplus.policy.copyobject;

import java.util.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.service.ServiceValidationException;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.convert.Converter;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.common.util.NumberHelper;
import com.csc.fsg.life.common.util.FixedSizeArrayList;
import com.csc.fsg.life.common.util.ToStringBuilder;

import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionAgentCommissionData;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionPlanTableOverrideData;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionReferentialAddressData;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionFlexCompData;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionAdvUpdBillingData;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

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
 * Copyright (c) 1994 - 2008 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
 
/**
 *  Copy Object class that represents copybook CXGDOCA1.
 */
public class AgentCommissionCopyObject
    extends CopyObject 
    implements AgentCommission 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
    
    /** Object to support AgentCommissionAgentCommissionData external group. */
    private AgentCommissionAgentCommissionDataCopyObject agentCommissionAgentCommissionDataCopyObject;
  
    /** List to support AgentCommissionPlanTableOverrideData occurs. */
    private List<AgentCommissionPlanTableOverrideData> agentCommissionPlanTableOverrideData;
  
    /** List to support AgentCommissionReferentialAddressData occurs. */
    private List<AgentCommissionReferentialAddressData> agentCommissionReferentialAddressData;
  
    /** List to support AgentCommissionFlexCompData occurs. */
    private List<AgentCommissionFlexCompData> agentCommissionFlexCompData;
  
    /** List to support AgentCommissionAdvUpdBillingData occurs. */
    private List<AgentCommissionAdvUpdBillingData> agentCommissionAdvUpdBillingData;

    /**
	 * Default AgentCommissionCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentCommissionCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[11376];
        try {
            setCompanyCode("");
            setAgentId("");
            setAgentProfile("");
            setHindexEffectiveDate(null);
            setSuperiorAgentId("");
            setSuperiorAgentProfile("");
            setLastChangeOperator("");
            setLastChangeDate(null);
            setReplaceInd("");
            agentCommissionAgentCommissionDataCopyObject = new AgentCommissionAgentCommissionDataCopyObject();
            replaceBytes(54, 425, agentCommissionAgentCommissionDataCopyObject.toBytes());
            agentCommissionPlanTableOverrideData = new FixedSizeArrayList<AgentCommissionPlanTableOverrideData>(20);
            AgentCommissionPlanTableOverrideDataCopyObject agentCommissionPlanTableOverrideDataCopyObject = new AgentCommissionPlanTableOverrideDataCopyObject();
            for (int i=0; i<20; i++) {
                int start = 425 + (i * 16);
                int end = start + 16;
                replaceBytes(start, end, agentCommissionPlanTableOverrideDataCopyObject.toBytes());
            }
            agentCommissionReferentialAddressData = new FixedSizeArrayList<AgentCommissionReferentialAddressData>(99);
            AgentCommissionReferentialAddressDataCopyObject agentCommissionReferentialAddressDataCopyObject = new AgentCommissionReferentialAddressDataCopyObject();
            for (int i=0; i<99; i++) {
                int start = 745 + (i * 19);
                int end = start + 19;
                replaceBytes(start, end, agentCommissionReferentialAddressDataCopyObject.toBytes());
            }
            agentCommissionFlexCompData = new FixedSizeArrayList<AgentCommissionFlexCompData>(99);
            AgentCommissionFlexCompDataCopyObject agentCommissionFlexCompDataCopyObject = new AgentCommissionFlexCompDataCopyObject();
            for (int i=0; i<99; i++) {
                int start = 2626 + (i * 13);
                int end = start + 13;
                replaceBytes(start, end, agentCommissionFlexCompDataCopyObject.toBytes());
            }
            setPayAtAcrLevel("");
            setPaymentMethod("");
            setNewTerminationDate(null);
            setCascadingInd("");
            setAdvisorBillingSwitch("");
            setAdvUpdBillingCount(new Long(0));
            agentCommissionAdvUpdBillingData = new FixedSizeArrayList<AgentCommissionAdvUpdBillingData>(200);
            AgentCommissionAdvUpdBillingDataCopyObject agentCommissionAdvUpdBillingDataCopyObject = new AgentCommissionAdvUpdBillingDataCopyObject();
            for (int i=0; i<200; i++) {
                int start = 3928 + (i * 37);
                int end = start + 37;
                replaceBytes(start, end, agentCommissionAdvUpdBillingDataCopyObject.toBytes());
            }
            setEffectiveDteInd("");
            setHierarchyLevelInd("");
            setAmiContractTypeCodeInd("");
            setAmiAdvancePlanCodeInd("");
            setDistTableInd("");
            setSupAgentIdInd("");
            setSupAgentProInd("");
            setAmiReferralFeeInd("");
            setAmiExpenseAllowInd("");
            setAmiServiceFeeInd("");
            setAmiNetCommissionInd("");
            setNetCommEligDteInd("");
            setLegCodeIdInd("");
            setRegionNumberInd("");
            setGenDownExtractInd("");
            setServDateInd("");
            setAccessEffDateInd("");
            setAccessEndDateInd("");
            setUserArea1Ind("");
            setUserArea2Ind("");
            setHouseAcctInd("");
            setAmiFicaInd("");
            setAmiPositionTypeInd("");
            setBrokerDealerNumInd("");
            setBdBranchNumInd("");
            setOtherBdCodeInd("");
            setAmiOsjInd("");
            setAmiSkipCalcInd("");
            setAmiReplaceInd("");
            setTermDateInd("");
            setTermReasonInd("");
            setAgentTermStatusInd("");
            setNewTermDateInd("");
            setReversionToInd("");
            setRevertLevelInd("");
            setRevertAgtIdInd("");
            setRevertAgtProfileInd("");
            setPayAtAcrLevelInd("");
            setPaymentMethodInd("");
            setAmiPayAtAcrLevelInd("");
            setAmiPaymentMethodInd("");
            setChdReferCompCodeInd("");
            setChdReferAddressIdInd("");
            setChdReferRecordTypeInd("");
            setChdReferAddressTypeInd("");
            setChdCommRateOverrideInd("");
            setChdTblEntryOverrideInd("");
            setChdAmiOverrideInd("");
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }
    }
    
    /**
	 * Creates this object and initializes all fields and sub-objects 
	 * with default values.   In addition, initializes the user context.
	 * @param userContext the user context.
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public void init(UserContext userContext) 
        throws CopyObjectException
    {
        if (initialized)
        	return;
        	
        setUserContext(userContext);
        try {
            agentCommissionAgentCommissionDataCopyObject.init(userContext);
            replaceBytes(54, 425, agentCommissionAgentCommissionDataCopyObject.toBytes());
            //bypass occurs group agentCommissionPlanTableOverrideData
            //bypass occurs group agentCommissionReferentialAddressData
            //bypass occurs group agentCommissionFlexCompData
            setPaymentMethod(getDefaultString("paymentMethod", AgentCommission.class));
            //bypass occurs group agentCommissionAdvUpdBillingData
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentCommissionCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentCommissionCopyObject(UserContext userContext, byte[] copybookData) 
        throws CopyObjectException
    {
        this();
    	init(userContext, copybookData);
    }
    
    /**
	 * Initialization method for this copy object.  This initializes the copy object 
	 * using the data contained in the given byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public void init(UserContext userContext, byte[] copybookData)
    	throws CopyObjectException
    {
        if (copybookData.length > 11376)
            throw new CopyObjectException("Invalid length for AgentCommission copybook, length must be less than 11376 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentCommissionAgentCommissionDataCopyObject = new AgentCommissionAgentCommissionDataCopyObject(userContext, getBytes(54, 425));
        agentCommissionPlanTableOverrideData = new FixedSizeArrayList<AgentCommissionPlanTableOverrideData>(20);
        for (int i=0; i<20; i++) {
            int start = 425 + (i * 16);
            int end = start + 16;
            AgentCommissionPlanTableOverrideDataCopyObject agentCommissionPlanTableOverrideDataCopyObject = new AgentCommissionPlanTableOverrideDataCopyObject(userContext, getBytes(start, end));
            if (agentCommissionPlanTableOverrideDataCopyObject.isAgentCommissionPlanTableOverrideDataPopulated())
                agentCommissionPlanTableOverrideData.add(agentCommissionPlanTableOverrideDataCopyObject);
            else
                break;
        }
        agentCommissionReferentialAddressData = new FixedSizeArrayList<AgentCommissionReferentialAddressData>(99);
        for (int i=0; i<99; i++) {
            int start = 745 + (i * 19);
            int end = start + 19;
            AgentCommissionReferentialAddressDataCopyObject agentCommissionReferentialAddressDataCopyObject = new AgentCommissionReferentialAddressDataCopyObject(userContext, getBytes(start, end));
            if (agentCommissionReferentialAddressDataCopyObject.isAgentCommissionReferentialAddressDataPopulated())
                agentCommissionReferentialAddressData.add(agentCommissionReferentialAddressDataCopyObject);
            else
                break;
        }
        agentCommissionFlexCompData = new FixedSizeArrayList<AgentCommissionFlexCompData>(99);
        for (int i=0; i<99; i++) {
            int start = 2626 + (i * 13);
            int end = start + 13;
            AgentCommissionFlexCompDataCopyObject agentCommissionFlexCompDataCopyObject = new AgentCommissionFlexCompDataCopyObject(userContext, getBytes(start, end));
            if (agentCommissionFlexCompDataCopyObject.isAgentCommissionFlexCompDataPopulated())
                agentCommissionFlexCompData.add(agentCommissionFlexCompDataCopyObject);
            else
                break;
        }
        agentCommissionAdvUpdBillingData = new FixedSizeArrayList<AgentCommissionAdvUpdBillingData>(200);
        for (int i=0; i<200; i++) {
            int start = 3928 + (i * 37);
            int end = start + 37;
            AgentCommissionAdvUpdBillingDataCopyObject agentCommissionAdvUpdBillingDataCopyObject = new AgentCommissionAdvUpdBillingDataCopyObject(userContext, getBytes(start, end));
            if (agentCommissionAdvUpdBillingDataCopyObject.isAgentCommissionAdvUpdBillingDataPopulated())
                agentCommissionAdvUpdBillingData.add(agentCommissionAdvUpdBillingDataCopyObject);
            else
                break;
        }
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CXGDOCA1";
	}

	/**
	 * Returns a byte array that represents the copybook.  This byte array is
	 * already converted to the appropriate format (ASCII, EBCIDIC, etc.) 
	 * as defined by the converter.
	 * @return a byte array that represents the copybook. 
	 * @throws CopyObjectException If conversion fails.
	 */
    public byte[] toBytes()
        throws CopyObjectException
    {
        replaceBytes(54, 425, agentCommissionAgentCommissionDataCopyObject.toBytes());
        for (int i=0; i<agentCommissionPlanTableOverrideData.size(); i++) {
            int start = 425 + (i * 16);
            int end = start + 16;
            replaceBytes(start, end, ((AgentCommissionPlanTableOverrideDataCopyObject)agentCommissionPlanTableOverrideData.get(i)).toBytes());
        }
        
        AgentCommissionPlanTableOverrideDataCopyObject agentCommissionPlanTableOverrideDataCopyObject = new AgentCommissionPlanTableOverrideDataCopyObject();
        for (int i=agentCommissionPlanTableOverrideData.size(); i<20; i++) {
            int start = 425 + (i * 16);
            int end = start + 16;
            replaceBytes(start, end, agentCommissionPlanTableOverrideDataCopyObject.toBytes());
        }
        for (int i=0; i<agentCommissionReferentialAddressData.size(); i++) {
            int start = 745 + (i * 19);
            int end = start + 19;
            replaceBytes(start, end, ((AgentCommissionReferentialAddressDataCopyObject)agentCommissionReferentialAddressData.get(i)).toBytes());
        }
        
        AgentCommissionReferentialAddressDataCopyObject agentCommissionReferentialAddressDataCopyObject = new AgentCommissionReferentialAddressDataCopyObject();
        for (int i=agentCommissionReferentialAddressData.size(); i<99; i++) {
            int start = 745 + (i * 19);
            int end = start + 19;
            replaceBytes(start, end, agentCommissionReferentialAddressDataCopyObject.toBytes());
        }
        for (int i=0; i<agentCommissionFlexCompData.size(); i++) {
            int start = 2626 + (i * 13);
            int end = start + 13;
            replaceBytes(start, end, ((AgentCommissionFlexCompDataCopyObject)agentCommissionFlexCompData.get(i)).toBytes());
        }
        
        AgentCommissionFlexCompDataCopyObject agentCommissionFlexCompDataCopyObject = new AgentCommissionFlexCompDataCopyObject();
        for (int i=agentCommissionFlexCompData.size(); i<99; i++) {
            int start = 2626 + (i * 13);
            int end = start + 13;
            replaceBytes(start, end, agentCommissionFlexCompDataCopyObject.toBytes());
        }
        for (int i=0; i<agentCommissionAdvUpdBillingData.size(); i++) {
            int start = 3928 + (i * 37);
            int end = start + 37;
            replaceBytes(start, end, ((AgentCommissionAdvUpdBillingDataCopyObject)agentCommissionAdvUpdBillingData.get(i)).toBytes());
        }
        
        AgentCommissionAdvUpdBillingDataCopyObject agentCommissionAdvUpdBillingDataCopyObject = new AgentCommissionAdvUpdBillingDataCopyObject();
        for (int i=agentCommissionAdvUpdBillingData.size(); i<200; i++) {
            int start = 3928 + (i * 37);
            int end = start + 37;
            replaceBytes(start, end, agentCommissionAdvUpdBillingDataCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("companyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId
     */
    public void setAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("agentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(13, 16)).trim();
    }
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("agentProfile", 3, value);
        replaceBytes(13, 16, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of hindexEffectiveDate.
	 * @return the value of hindexEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHindexEffectiveDate
     */
    public Date getHindexEffectiveDate()
    {
        return getDate(16, 24);
    }
    	
    /**
     * Set the value of hindexEffectiveDate.
	 * @param value the new value of hindexEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHindexEffectiveDate
     */
    public void setHindexEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("hindexEffectiveDate", 16, 24, value);
    }
    
    /**
     * Get the value of superiorAgentId.
	 * @return the value of superiorAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSuperiorAgentId
     */
    public String getSuperiorAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(24, 34)).trim();
    }
    	
    /**
     * Set the value of superiorAgentId.
	 * @param value the new value of superiorAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSuperiorAgentId
     */
    public void setSuperiorAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("superiorAgentId", 10, value);
        replaceBytes(24, 34, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of superiorAgentProfile.
	 * @return the value of superiorAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSuperiorAgentProfile
     */
    public String getSuperiorAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(34, 37)).trim();
    }
    	
    /**
     * Set the value of superiorAgentProfile.
	 * @param value the new value of superiorAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSuperiorAgentProfile
     */
    public void setSuperiorAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("superiorAgentProfile", 3, value);
        replaceBytes(34, 37, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(37, 45)).trim();
    }
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChangeOperator", 8, value);
        replaceBytes(37, 45, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(45, 53);
    }
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value)
        throws CopyObjectException
    {
        setDate("lastChangeDate", 45, 53, value);
    }
    
    /**
     * Get the value of replaceInd.
	 * @return the value of replaceInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReplaceInd
     */
    public String getReplaceInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(53, 54)).trim();
    }
    	
    /**
     * Set the value of replaceInd.
	 * @param value the new value of replaceInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReplaceInd
     */
    public void setReplaceInd(String value)
        throws CopyObjectException
    {
        validateString("replaceInd", 1, value);
        replaceBytes(53, 54, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     *  Get Object to support AgentCommissionAgentCommissionData external group.
	 *  @return the Object to support AgentCommissionAgentCommissionData external group.
	 *  @see #setAgentCommissionAgentCommissionData
     */
    public AgentCommissionAgentCommissionData getAgentCommissionAgentCommissionData() {
        return agentCommissionAgentCommissionDataCopyObject;
    }
    
    /**
     *  Set Object to support AgentCommissionAgentCommissionData external group.
	 *  @param value The new value for the support object.
	 *  @see #getAgentCommissionAgentCommissionData
     */
    public void setAgentCommissionAgentCommissionData(AgentCommissionAgentCommissionData value) {
        agentCommissionAgentCommissionDataCopyObject = (AgentCommissionAgentCommissionDataCopyObject)value;
    }
    
    /**
     * Get List supporting agentCommissionPlanTableOverrideData occurs.
	 * @return the list supporting agentCommissionPlanTableOverrideData occurs.
	 */
    public List<AgentCommissionPlanTableOverrideData> getAgentCommissionPlanTableOverrideData() {
        return agentCommissionPlanTableOverrideData;
    }
    
    /**
     * Create an new instance of AgentCommissionPlanTableOverrideDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentCommissionPlanTableOverrideData createAgentCommissionPlanTableOverrideData() 
        throws CopyObjectException
    {
        AgentCommissionPlanTableOverrideDataCopyObject obj = new AgentCommissionPlanTableOverrideDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentCommissionPlanTableOverrideDataCopyObject from List supporting agentCommissionPlanTableOverrideData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentCommissionPlanTableOverrideData(AgentCommissionPlanTableOverrideData value) {
        return agentCommissionPlanTableOverrideData.remove(value);
    }
    
    /**
     * Get List supporting agentCommissionReferentialAddressData occurs.
	 * @return the list supporting agentCommissionReferentialAddressData occurs.
	 */
    public List<AgentCommissionReferentialAddressData> getAgentCommissionReferentialAddressData() {
        return agentCommissionReferentialAddressData;
    }
    
    /**
     * Create an new instance of AgentCommissionReferentialAddressDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentCommissionReferentialAddressData createAgentCommissionReferentialAddressData() 
        throws CopyObjectException
    {
        AgentCommissionReferentialAddressDataCopyObject obj = new AgentCommissionReferentialAddressDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentCommissionReferentialAddressDataCopyObject from List supporting agentCommissionReferentialAddressData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentCommissionReferentialAddressData(AgentCommissionReferentialAddressData value) {
        return agentCommissionReferentialAddressData.remove(value);
    }
    
    /**
     * Get List supporting agentCommissionFlexCompData occurs.
	 * @return the list supporting agentCommissionFlexCompData occurs.
	 */
    public List<AgentCommissionFlexCompData> getAgentCommissionFlexCompData() {
        return agentCommissionFlexCompData;
    }
    
    /**
     * Create an new instance of AgentCommissionFlexCompDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentCommissionFlexCompData createAgentCommissionFlexCompData() 
        throws CopyObjectException
    {
        AgentCommissionFlexCompDataCopyObject obj = new AgentCommissionFlexCompDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentCommissionFlexCompDataCopyObject from List supporting agentCommissionFlexCompData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentCommissionFlexCompData(AgentCommissionFlexCompData value) {
        return agentCommissionFlexCompData.remove(value);
    }
    
    /**
     * Get the value of payAtAcrLevel.
	 * @return the value of payAtAcrLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayAtAcrLevel
     */
    public String getPayAtAcrLevel()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3913, 3914)).trim();
    }
    	
    /**
     * Set the value of payAtAcrLevel.
	 * @param value the new value of payAtAcrLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayAtAcrLevel
     */
    public void setPayAtAcrLevel(String value)
        throws CopyObjectException
    {
        validateString("payAtAcrLevel", 1, value);
        replaceBytes(3913, 3914, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of paymentMethod.
	 * @return the value of paymentMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaymentMethod
     */
    public String getPaymentMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3914, 3915)).trim();
    }
    	
    /**
     * Set the value of paymentMethod.
	 * @param value the new value of paymentMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaymentMethod
     */
    public void setPaymentMethod(String value)
        throws CopyObjectException
    {
        validateString("paymentMethod", 1, value);
        replaceBytes(3914, 3915, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of newTerminationDate.
	 * @return the value of newTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewTerminationDate
     */
    public Date getNewTerminationDate()
    {
        return getDate(3915, 3923);
    }
    	
    /**
     * Set the value of newTerminationDate.
	 * @param value the new value of newTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewTerminationDate
     */
    public void setNewTerminationDate(Date value)
        throws CopyObjectException
    {
        setDate("newTerminationDate", 3915, 3923, value);
    }
    
    /**
     * Get the value of cascadingInd.
	 * @return the value of cascadingInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCascadingInd
     */
    public String getCascadingInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3923, 3924)).trim();
    }
    	
    /**
     * Set the value of cascadingInd.
	 * @param value the new value of cascadingInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCascadingInd
     */
    public void setCascadingInd(String value)
        throws CopyObjectException
    {
        validateString("cascadingInd", 1, value);
        replaceBytes(3923, 3924, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of advisorBillingSwitch.
	 * @return the value of advisorBillingSwitch.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvisorBillingSwitch
     */
    public String getAdvisorBillingSwitch()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3924, 3925)).trim();
    }
    	
    /**
     * Set the value of advisorBillingSwitch.
	 * @param value the new value of advisorBillingSwitch.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvisorBillingSwitch
     */
    public void setAdvisorBillingSwitch(String value)
        throws CopyObjectException
    {
        validateString("advisorBillingSwitch", 1, value);
        replaceBytes(3924, 3925, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of advUpdBillingCount.
	 * @return the value of advUpdBillingCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvUpdBillingCount
     */
    public Long getAdvUpdBillingCount()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(3925, 3928)));
    }
    	
    /**
     * Set the value of advUpdBillingCount.
	 * @param value the new value of advUpdBillingCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvUpdBillingCount
     */
    public void setAdvUpdBillingCount(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("advUpdBillingCount", 3, 0, value);
        replaceBytes(3925, 3928, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get List supporting agentCommissionAdvUpdBillingData occurs.
	 * @return the list supporting agentCommissionAdvUpdBillingData occurs.
	 */
    public List<AgentCommissionAdvUpdBillingData> getAgentCommissionAdvUpdBillingData() {
        return agentCommissionAdvUpdBillingData;
    }
    
    /**
     * Create an new instance of AgentCommissionAdvUpdBillingDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentCommissionAdvUpdBillingData createAgentCommissionAdvUpdBillingData() 
        throws CopyObjectException
    {
        AgentCommissionAdvUpdBillingDataCopyObject obj = new AgentCommissionAdvUpdBillingDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentCommissionAdvUpdBillingDataCopyObject from List supporting agentCommissionAdvUpdBillingData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentCommissionAdvUpdBillingData(AgentCommissionAdvUpdBillingData value) {
        return agentCommissionAdvUpdBillingData.remove(value);
    }
    
    /**
     * Get the value of effectiveDteInd.
	 * @return the value of effectiveDteInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDteInd
     */
    public String getEffectiveDteInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11328, 11329)).trim();
    }
    	
    /**
     * Set the value of effectiveDteInd.
	 * @param value the new value of effectiveDteInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEffectiveDteInd
     */
    public void setEffectiveDteInd(String value)
        throws CopyObjectException
    {
        validateString("effectiveDteInd", 1, value);
        replaceBytes(11328, 11329, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of hierarchyLevelInd.
	 * @return the value of hierarchyLevelInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHierarchyLevelInd
     */
    public String getHierarchyLevelInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11329, 11330)).trim();
    }
    	
    /**
     * Set the value of hierarchyLevelInd.
	 * @param value the new value of hierarchyLevelInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHierarchyLevelInd
     */
    public void setHierarchyLevelInd(String value)
        throws CopyObjectException
    {
        validateString("hierarchyLevelInd", 1, value);
        replaceBytes(11329, 11330, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiContractTypeCodeInd.
	 * @return the value of amiContractTypeCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiContractTypeCodeInd
     */
    public String getAmiContractTypeCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11330, 11331)).trim();
    }
    	
    /**
     * Set the value of amiContractTypeCodeInd.
	 * @param value the new value of amiContractTypeCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiContractTypeCodeInd
     */
    public void setAmiContractTypeCodeInd(String value)
        throws CopyObjectException
    {
        validateString("amiContractTypeCodeInd", 1, value);
        replaceBytes(11330, 11331, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiAdvancePlanCodeInd.
	 * @return the value of amiAdvancePlanCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiAdvancePlanCodeInd
     */
    public String getAmiAdvancePlanCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11331, 11332)).trim();
    }
    	
    /**
     * Set the value of amiAdvancePlanCodeInd.
	 * @param value the new value of amiAdvancePlanCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiAdvancePlanCodeInd
     */
    public void setAmiAdvancePlanCodeInd(String value)
        throws CopyObjectException
    {
        validateString("amiAdvancePlanCodeInd", 1, value);
        replaceBytes(11331, 11332, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of distTableInd.
	 * @return the value of distTableInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistTableInd
     */
    public String getDistTableInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11332, 11333)).trim();
    }
    	
    /**
     * Set the value of distTableInd.
	 * @param value the new value of distTableInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistTableInd
     */
    public void setDistTableInd(String value)
        throws CopyObjectException
    {
        validateString("distTableInd", 1, value);
        replaceBytes(11332, 11333, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of supAgentIdInd.
	 * @return the value of supAgentIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSupAgentIdInd
     */
    public String getSupAgentIdInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11333, 11334)).trim();
    }
    	
    /**
     * Set the value of supAgentIdInd.
	 * @param value the new value of supAgentIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSupAgentIdInd
     */
    public void setSupAgentIdInd(String value)
        throws CopyObjectException
    {
        validateString("supAgentIdInd", 1, value);
        replaceBytes(11333, 11334, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of supAgentProInd.
	 * @return the value of supAgentProInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSupAgentProInd
     */
    public String getSupAgentProInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11334, 11335)).trim();
    }
    	
    /**
     * Set the value of supAgentProInd.
	 * @param value the new value of supAgentProInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSupAgentProInd
     */
    public void setSupAgentProInd(String value)
        throws CopyObjectException
    {
        validateString("supAgentProInd", 1, value);
        replaceBytes(11334, 11335, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiReferralFeeInd.
	 * @return the value of amiReferralFeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiReferralFeeInd
     */
    public String getAmiReferralFeeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11335, 11336)).trim();
    }
    	
    /**
     * Set the value of amiReferralFeeInd.
	 * @param value the new value of amiReferralFeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiReferralFeeInd
     */
    public void setAmiReferralFeeInd(String value)
        throws CopyObjectException
    {
        validateString("amiReferralFeeInd", 1, value);
        replaceBytes(11335, 11336, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiExpenseAllowInd.
	 * @return the value of amiExpenseAllowInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiExpenseAllowInd
     */
    public String getAmiExpenseAllowInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11336, 11337)).trim();
    }
    	
    /**
     * Set the value of amiExpenseAllowInd.
	 * @param value the new value of amiExpenseAllowInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiExpenseAllowInd
     */
    public void setAmiExpenseAllowInd(String value)
        throws CopyObjectException
    {
        validateString("amiExpenseAllowInd", 1, value);
        replaceBytes(11336, 11337, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiServiceFeeInd.
	 * @return the value of amiServiceFeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiServiceFeeInd
     */
    public String getAmiServiceFeeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11337, 11338)).trim();
    }
    	
    /**
     * Set the value of amiServiceFeeInd.
	 * @param value the new value of amiServiceFeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiServiceFeeInd
     */
    public void setAmiServiceFeeInd(String value)
        throws CopyObjectException
    {
        validateString("amiServiceFeeInd", 1, value);
        replaceBytes(11337, 11338, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiNetCommissionInd.
	 * @return the value of amiNetCommissionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiNetCommissionInd
     */
    public String getAmiNetCommissionInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11338, 11339)).trim();
    }
    	
    /**
     * Set the value of amiNetCommissionInd.
	 * @param value the new value of amiNetCommissionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiNetCommissionInd
     */
    public void setAmiNetCommissionInd(String value)
        throws CopyObjectException
    {
        validateString("amiNetCommissionInd", 1, value);
        replaceBytes(11338, 11339, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of netCommEligDteInd.
	 * @return the value of netCommEligDteInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNetCommEligDteInd
     */
    public String getNetCommEligDteInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11339, 11340)).trim();
    }
    	
    /**
     * Set the value of netCommEligDteInd.
	 * @param value the new value of netCommEligDteInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNetCommEligDteInd
     */
    public void setNetCommEligDteInd(String value)
        throws CopyObjectException
    {
        validateString("netCommEligDteInd", 1, value);
        replaceBytes(11339, 11340, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of legCodeIdInd.
	 * @return the value of legCodeIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLegCodeIdInd
     */
    public String getLegCodeIdInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11340, 11341)).trim();
    }
    	
    /**
     * Set the value of legCodeIdInd.
	 * @param value the new value of legCodeIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLegCodeIdInd
     */
    public void setLegCodeIdInd(String value)
        throws CopyObjectException
    {
        validateString("legCodeIdInd", 1, value);
        replaceBytes(11340, 11341, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of regionNumberInd.
	 * @return the value of regionNumberInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRegionNumberInd
     */
    public String getRegionNumberInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11341, 11342)).trim();
    }
    	
    /**
     * Set the value of regionNumberInd.
	 * @param value the new value of regionNumberInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRegionNumberInd
     */
    public void setRegionNumberInd(String value)
        throws CopyObjectException
    {
        validateString("regionNumberInd", 1, value);
        replaceBytes(11341, 11342, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of genDownExtractInd.
	 * @return the value of genDownExtractInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGenDownExtractInd
     */
    public String getGenDownExtractInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11342, 11343)).trim();
    }
    	
    /**
     * Set the value of genDownExtractInd.
	 * @param value the new value of genDownExtractInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGenDownExtractInd
     */
    public void setGenDownExtractInd(String value)
        throws CopyObjectException
    {
        validateString("genDownExtractInd", 1, value);
        replaceBytes(11342, 11343, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of servDateInd.
	 * @return the value of servDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServDateInd
     */
    public String getServDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11343, 11344)).trim();
    }
    	
    /**
     * Set the value of servDateInd.
	 * @param value the new value of servDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServDateInd
     */
    public void setServDateInd(String value)
        throws CopyObjectException
    {
        validateString("servDateInd", 1, value);
        replaceBytes(11343, 11344, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of accessEffDateInd.
	 * @return the value of accessEffDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccessEffDateInd
     */
    public String getAccessEffDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11344, 11345)).trim();
    }
    	
    /**
     * Set the value of accessEffDateInd.
	 * @param value the new value of accessEffDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccessEffDateInd
     */
    public void setAccessEffDateInd(String value)
        throws CopyObjectException
    {
        validateString("accessEffDateInd", 1, value);
        replaceBytes(11344, 11345, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of accessEndDateInd.
	 * @return the value of accessEndDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccessEndDateInd
     */
    public String getAccessEndDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11345, 11346)).trim();
    }
    	
    /**
     * Set the value of accessEndDateInd.
	 * @param value the new value of accessEndDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccessEndDateInd
     */
    public void setAccessEndDateInd(String value)
        throws CopyObjectException
    {
        validateString("accessEndDateInd", 1, value);
        replaceBytes(11345, 11346, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of userArea1Ind.
	 * @return the value of userArea1Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1Ind
     */
    public String getUserArea1Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11346, 11347)).trim();
    }
    	
    /**
     * Set the value of userArea1Ind.
	 * @param value the new value of userArea1Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea1Ind
     */
    public void setUserArea1Ind(String value)
        throws CopyObjectException
    {
        validateString("userArea1Ind", 1, value);
        replaceBytes(11346, 11347, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of userArea2Ind.
	 * @return the value of userArea2Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea2Ind
     */
    public String getUserArea2Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11347, 11348)).trim();
    }
    	
    /**
     * Set the value of userArea2Ind.
	 * @param value the new value of userArea2Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea2Ind
     */
    public void setUserArea2Ind(String value)
        throws CopyObjectException
    {
        validateString("userArea2Ind", 1, value);
        replaceBytes(11347, 11348, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of houseAcctInd.
	 * @return the value of houseAcctInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHouseAcctInd
     */
    public String getHouseAcctInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11348, 11349)).trim();
    }
    	
    /**
     * Set the value of houseAcctInd.
	 * @param value the new value of houseAcctInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHouseAcctInd
     */
    public void setHouseAcctInd(String value)
        throws CopyObjectException
    {
        validateString("houseAcctInd", 1, value);
        replaceBytes(11348, 11349, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiFicaInd.
	 * @return the value of amiFicaInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiFicaInd
     */
    public String getAmiFicaInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11349, 11350)).trim();
    }
    	
    /**
     * Set the value of amiFicaInd.
	 * @param value the new value of amiFicaInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiFicaInd
     */
    public void setAmiFicaInd(String value)
        throws CopyObjectException
    {
        validateString("amiFicaInd", 1, value);
        replaceBytes(11349, 11350, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiPositionTypeInd.
	 * @return the value of amiPositionTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiPositionTypeInd
     */
    public String getAmiPositionTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11350, 11351)).trim();
    }
    	
    /**
     * Set the value of amiPositionTypeInd.
	 * @param value the new value of amiPositionTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiPositionTypeInd
     */
    public void setAmiPositionTypeInd(String value)
        throws CopyObjectException
    {
        validateString("amiPositionTypeInd", 1, value);
        replaceBytes(11350, 11351, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of brokerDealerNumInd.
	 * @return the value of brokerDealerNumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBrokerDealerNumInd
     */
    public String getBrokerDealerNumInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11351, 11352)).trim();
    }
    	
    /**
     * Set the value of brokerDealerNumInd.
	 * @param value the new value of brokerDealerNumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBrokerDealerNumInd
     */
    public void setBrokerDealerNumInd(String value)
        throws CopyObjectException
    {
        validateString("brokerDealerNumInd", 1, value);
        replaceBytes(11351, 11352, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of bdBranchNumInd.
	 * @return the value of bdBranchNumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBdBranchNumInd
     */
    public String getBdBranchNumInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11352, 11353)).trim();
    }
    	
    /**
     * Set the value of bdBranchNumInd.
	 * @param value the new value of bdBranchNumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBdBranchNumInd
     */
    public void setBdBranchNumInd(String value)
        throws CopyObjectException
    {
        validateString("bdBranchNumInd", 1, value);
        replaceBytes(11352, 11353, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of otherBdCodeInd.
	 * @return the value of otherBdCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOtherBdCodeInd
     */
    public String getOtherBdCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11353, 11354)).trim();
    }
    	
    /**
     * Set the value of otherBdCodeInd.
	 * @param value the new value of otherBdCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOtherBdCodeInd
     */
    public void setOtherBdCodeInd(String value)
        throws CopyObjectException
    {
        validateString("otherBdCodeInd", 1, value);
        replaceBytes(11353, 11354, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiOsjInd.
	 * @return the value of amiOsjInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiOsjInd
     */
    public String getAmiOsjInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11354, 11355)).trim();
    }
    	
    /**
     * Set the value of amiOsjInd.
	 * @param value the new value of amiOsjInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiOsjInd
     */
    public void setAmiOsjInd(String value)
        throws CopyObjectException
    {
        validateString("amiOsjInd", 1, value);
        replaceBytes(11354, 11355, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiSkipCalcInd.
	 * @return the value of amiSkipCalcInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiSkipCalcInd
     */
    public String getAmiSkipCalcInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11355, 11356)).trim();
    }
    	
    /**
     * Set the value of amiSkipCalcInd.
	 * @param value the new value of amiSkipCalcInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiSkipCalcInd
     */
    public void setAmiSkipCalcInd(String value)
        throws CopyObjectException
    {
        validateString("amiSkipCalcInd", 1, value);
        replaceBytes(11355, 11356, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiReplaceInd.
	 * @return the value of amiReplaceInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiReplaceInd
     */
    public String getAmiReplaceInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11356, 11357)).trim();
    }
    	
    /**
     * Set the value of amiReplaceInd.
	 * @param value the new value of amiReplaceInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiReplaceInd
     */
    public void setAmiReplaceInd(String value)
        throws CopyObjectException
    {
        validateString("amiReplaceInd", 1, value);
        replaceBytes(11356, 11357, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of termDateInd.
	 * @return the value of termDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTermDateInd
     */
    public String getTermDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11357, 11358)).trim();
    }
    	
    /**
     * Set the value of termDateInd.
	 * @param value the new value of termDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTermDateInd
     */
    public void setTermDateInd(String value)
        throws CopyObjectException
    {
        validateString("termDateInd", 1, value);
        replaceBytes(11357, 11358, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of termReasonInd.
	 * @return the value of termReasonInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTermReasonInd
     */
    public String getTermReasonInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11358, 11359)).trim();
    }
    	
    /**
     * Set the value of termReasonInd.
	 * @param value the new value of termReasonInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTermReasonInd
     */
    public void setTermReasonInd(String value)
        throws CopyObjectException
    {
        validateString("termReasonInd", 1, value);
        replaceBytes(11358, 11359, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agentTermStatusInd.
	 * @return the value of agentTermStatusInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentTermStatusInd
     */
    public String getAgentTermStatusInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11359, 11360)).trim();
    }
    	
    /**
     * Set the value of agentTermStatusInd.
	 * @param value the new value of agentTermStatusInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentTermStatusInd
     */
    public void setAgentTermStatusInd(String value)
        throws CopyObjectException
    {
        validateString("agentTermStatusInd", 1, value);
        replaceBytes(11359, 11360, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of newTermDateInd.
	 * @return the value of newTermDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewTermDateInd
     */
    public String getNewTermDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11360, 11361)).trim();
    }
    	
    /**
     * Set the value of newTermDateInd.
	 * @param value the new value of newTermDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewTermDateInd
     */
    public void setNewTermDateInd(String value)
        throws CopyObjectException
    {
        validateString("newTermDateInd", 1, value);
        replaceBytes(11360, 11361, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of reversionToInd.
	 * @return the value of reversionToInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversionToInd
     */
    public String getReversionToInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11361, 11362)).trim();
    }
    	
    /**
     * Set the value of reversionToInd.
	 * @param value the new value of reversionToInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReversionToInd
     */
    public void setReversionToInd(String value)
        throws CopyObjectException
    {
        validateString("reversionToInd", 1, value);
        replaceBytes(11361, 11362, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of revertLevelInd.
	 * @return the value of revertLevelInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertLevelInd
     */
    public String getRevertLevelInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11362, 11363)).trim();
    }
    	
    /**
     * Set the value of revertLevelInd.
	 * @param value the new value of revertLevelInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevertLevelInd
     */
    public void setRevertLevelInd(String value)
        throws CopyObjectException
    {
        validateString("revertLevelInd", 1, value);
        replaceBytes(11362, 11363, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of revertAgtIdInd.
	 * @return the value of revertAgtIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertAgtIdInd
     */
    public String getRevertAgtIdInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11363, 11364)).trim();
    }
    	
    /**
     * Set the value of revertAgtIdInd.
	 * @param value the new value of revertAgtIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevertAgtIdInd
     */
    public void setRevertAgtIdInd(String value)
        throws CopyObjectException
    {
        validateString("revertAgtIdInd", 1, value);
        replaceBytes(11363, 11364, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of revertAgtProfileInd.
	 * @return the value of revertAgtProfileInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertAgtProfileInd
     */
    public String getRevertAgtProfileInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11364, 11365)).trim();
    }
    	
    /**
     * Set the value of revertAgtProfileInd.
	 * @param value the new value of revertAgtProfileInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevertAgtProfileInd
     */
    public void setRevertAgtProfileInd(String value)
        throws CopyObjectException
    {
        validateString("revertAgtProfileInd", 1, value);
        replaceBytes(11364, 11365, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payAtAcrLevelInd.
	 * @return the value of payAtAcrLevelInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayAtAcrLevelInd
     */
    public String getPayAtAcrLevelInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11365, 11366)).trim();
    }
    	
    /**
     * Set the value of payAtAcrLevelInd.
	 * @param value the new value of payAtAcrLevelInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayAtAcrLevelInd
     */
    public void setPayAtAcrLevelInd(String value)
        throws CopyObjectException
    {
        validateString("payAtAcrLevelInd", 1, value);
        replaceBytes(11365, 11366, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of paymentMethodInd.
	 * @return the value of paymentMethodInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaymentMethodInd
     */
    public String getPaymentMethodInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11366, 11367)).trim();
    }
    	
    /**
     * Set the value of paymentMethodInd.
	 * @param value the new value of paymentMethodInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaymentMethodInd
     */
    public void setPaymentMethodInd(String value)
        throws CopyObjectException
    {
        validateString("paymentMethodInd", 1, value);
        replaceBytes(11366, 11367, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiPayAtAcrLevelInd.
	 * @return the value of amiPayAtAcrLevelInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiPayAtAcrLevelInd
     */
    public String getAmiPayAtAcrLevelInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11367, 11368)).trim();
    }
    	
    /**
     * Set the value of amiPayAtAcrLevelInd.
	 * @param value the new value of amiPayAtAcrLevelInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiPayAtAcrLevelInd
     */
    public void setAmiPayAtAcrLevelInd(String value)
        throws CopyObjectException
    {
        validateString("amiPayAtAcrLevelInd", 1, value);
        replaceBytes(11367, 11368, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiPaymentMethodInd.
	 * @return the value of amiPaymentMethodInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiPaymentMethodInd
     */
    public String getAmiPaymentMethodInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11368, 11369)).trim();
    }
    	
    /**
     * Set the value of amiPaymentMethodInd.
	 * @param value the new value of amiPaymentMethodInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiPaymentMethodInd
     */
    public void setAmiPaymentMethodInd(String value)
        throws CopyObjectException
    {
        validateString("amiPaymentMethodInd", 1, value);
        replaceBytes(11368, 11369, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of chdReferCompCodeInd.
	 * @return the value of chdReferCompCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChdReferCompCodeInd
     */
    public String getChdReferCompCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11369, 11370)).trim();
    }
    	
    /**
     * Set the value of chdReferCompCodeInd.
	 * @param value the new value of chdReferCompCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChdReferCompCodeInd
     */
    public void setChdReferCompCodeInd(String value)
        throws CopyObjectException
    {
        validateString("chdReferCompCodeInd", 1, value);
        replaceBytes(11369, 11370, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of chdReferAddressIdInd.
	 * @return the value of chdReferAddressIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChdReferAddressIdInd
     */
    public String getChdReferAddressIdInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11370, 11371)).trim();
    }
    	
    /**
     * Set the value of chdReferAddressIdInd.
	 * @param value the new value of chdReferAddressIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChdReferAddressIdInd
     */
    public void setChdReferAddressIdInd(String value)
        throws CopyObjectException
    {
        validateString("chdReferAddressIdInd", 1, value);
        replaceBytes(11370, 11371, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of chdReferRecordTypeInd.
	 * @return the value of chdReferRecordTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChdReferRecordTypeInd
     */
    public String getChdReferRecordTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11371, 11372)).trim();
    }
    	
    /**
     * Set the value of chdReferRecordTypeInd.
	 * @param value the new value of chdReferRecordTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChdReferRecordTypeInd
     */
    public void setChdReferRecordTypeInd(String value)
        throws CopyObjectException
    {
        validateString("chdReferRecordTypeInd", 1, value);
        replaceBytes(11371, 11372, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of chdReferAddressTypeInd.
	 * @return the value of chdReferAddressTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChdReferAddressTypeInd
     */
    public String getChdReferAddressTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11372, 11373)).trim();
    }
    	
    /**
     * Set the value of chdReferAddressTypeInd.
	 * @param value the new value of chdReferAddressTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChdReferAddressTypeInd
     */
    public void setChdReferAddressTypeInd(String value)
        throws CopyObjectException
    {
        validateString("chdReferAddressTypeInd", 1, value);
        replaceBytes(11372, 11373, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of chdCommRateOverrideInd.
	 * @return the value of chdCommRateOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChdCommRateOverrideInd
     */
    public String getChdCommRateOverrideInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11373, 11374)).trim();
    }
    	
    /**
     * Set the value of chdCommRateOverrideInd.
	 * @param value the new value of chdCommRateOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChdCommRateOverrideInd
     */
    public void setChdCommRateOverrideInd(String value)
        throws CopyObjectException
    {
        validateString("chdCommRateOverrideInd", 1, value);
        replaceBytes(11373, 11374, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of chdTblEntryOverrideInd.
	 * @return the value of chdTblEntryOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChdTblEntryOverrideInd
     */
    public String getChdTblEntryOverrideInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11374, 11375)).trim();
    }
    	
    /**
     * Set the value of chdTblEntryOverrideInd.
	 * @param value the new value of chdTblEntryOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChdTblEntryOverrideInd
     */
    public void setChdTblEntryOverrideInd(String value)
        throws CopyObjectException
    {
        validateString("chdTblEntryOverrideInd", 1, value);
        replaceBytes(11374, 11375, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of chdAmiOverrideInd.
	 * @return the value of chdAmiOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChdAmiOverrideInd
     */
    public String getChdAmiOverrideInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11375, 11376)).trim();
    }
    	
    /**
     * Set the value of chdAmiOverrideInd.
	 * @param value the new value of chdAmiOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChdAmiOverrideInd
     */
    public void setChdAmiOverrideInd(String value)
        throws CopyObjectException
    {
        validateString("chdAmiOverrideInd", 1, value);
        replaceBytes(11375, 11376, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate((CopyObject)getAgentCommissionAgentCommissionData(), e);
        validate(getAgentCommissionPlanTableOverrideData(), e);
        validate(getAgentCommissionReferentialAddressData(), e);
        validate(getAgentCommissionFlexCompData(), e);
		validateField("paymentMethod", getPaymentMethod(), e);
        validate(getAgentCommissionAdvUpdBillingData(), e);

		// If there were any invalid allowable values throw exception.
		if (e.hasMessages())
			throw e;
    }

    /**
	 * Returns a list of detail objects.  Each object in the list represents one field 
	 * in the copybook.
	 * @param prefix A string to prefix field names with.
	 * @return a list of detail objects.
	 */
    public List<HistoryDetailItem> toDetailList(String prefix)
    {
	    List<HistoryDetailItem> detailList = new ArrayList<HistoryDetailItem>();
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "HindexEffectiveDate", detailList);
        addDetail(prefix, "SuperiorAgentId", detailList);
        addDetail(prefix, "SuperiorAgentProfile", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "ReplaceInd", detailList);
        if (getAgentCommissionAgentCommissionData() != null)
		    detailList.addAll(((CopyObject)getAgentCommissionAgentCommissionData()).toDetailList(prefix + "AgentCommissionAgentCommissionData."));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentCommissionPlanTableOverrideData", getAgentCommissionPlanTableOverrideData()));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentCommissionReferentialAddressData", getAgentCommissionReferentialAddressData()));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentCommissionFlexCompData", getAgentCommissionFlexCompData()));
        addDetail(prefix, "PayAtAcrLevel", detailList);
        addDetail(prefix, "PaymentMethod", detailList);
        addDetail(prefix, "NewTerminationDate", detailList);
        addDetail(prefix, "CascadingInd", detailList);
        addDetail(prefix, "AdvisorBillingSwitch", detailList);
        addDetail(prefix, "AdvUpdBillingCount", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentCommissionAdvUpdBillingData", getAgentCommissionAdvUpdBillingData()));
        addDetail(prefix, "EffectiveDteInd", detailList);
        addDetail(prefix, "HierarchyLevelInd", detailList);
        addDetail(prefix, "AmiContractTypeCodeInd", detailList);
        addDetail(prefix, "AmiAdvancePlanCodeInd", detailList);
        addDetail(prefix, "DistTableInd", detailList);
        addDetail(prefix, "SupAgentIdInd", detailList);
        addDetail(prefix, "SupAgentProInd", detailList);
        addDetail(prefix, "AmiReferralFeeInd", detailList);
        addDetail(prefix, "AmiExpenseAllowInd", detailList);
        addDetail(prefix, "AmiServiceFeeInd", detailList);
        addDetail(prefix, "AmiNetCommissionInd", detailList);
        addDetail(prefix, "NetCommEligDteInd", detailList);
        addDetail(prefix, "LegCodeIdInd", detailList);
        addDetail(prefix, "RegionNumberInd", detailList);
        addDetail(prefix, "GenDownExtractInd", detailList);
        addDetail(prefix, "ServDateInd", detailList);
        addDetail(prefix, "AccessEffDateInd", detailList);
        addDetail(prefix, "AccessEndDateInd", detailList);
        addDetail(prefix, "UserArea1Ind", detailList);
        addDetail(prefix, "UserArea2Ind", detailList);
        addDetail(prefix, "HouseAcctInd", detailList);
        addDetail(prefix, "AmiFicaInd", detailList);
        addDetail(prefix, "AmiPositionTypeInd", detailList);
        addDetail(prefix, "BrokerDealerNumInd", detailList);
        addDetail(prefix, "BdBranchNumInd", detailList);
        addDetail(prefix, "OtherBdCodeInd", detailList);
        addDetail(prefix, "AmiOsjInd", detailList);
        addDetail(prefix, "AmiSkipCalcInd", detailList);
        addDetail(prefix, "AmiReplaceInd", detailList);
        addDetail(prefix, "TermDateInd", detailList);
        addDetail(prefix, "TermReasonInd", detailList);
        addDetail(prefix, "AgentTermStatusInd", detailList);
        addDetail(prefix, "NewTermDateInd", detailList);
        addDetail(prefix, "ReversionToInd", detailList);
        addDetail(prefix, "RevertLevelInd", detailList);
        addDetail(prefix, "RevertAgtIdInd", detailList);
        addDetail(prefix, "RevertAgtProfileInd", detailList);
        addDetail(prefix, "PayAtAcrLevelInd", detailList);
        addDetail(prefix, "PaymentMethodInd", detailList);
        addDetail(prefix, "AmiPayAtAcrLevelInd", detailList);
        addDetail(prefix, "AmiPaymentMethodInd", detailList);
        addDetail(prefix, "ChdReferCompCodeInd", detailList);
        addDetail(prefix, "ChdReferAddressIdInd", detailList);
        addDetail(prefix, "ChdReferRecordTypeInd", detailList);
        addDetail(prefix, "ChdReferAddressTypeInd", detailList);
        addDetail(prefix, "ChdCommRateOverrideInd", detailList);
        addDetail(prefix, "ChdTblEntryOverrideInd", detailList);
        addDetail(prefix, "ChdAmiOverrideInd", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CompanyCode", getCompanyCode());
        builder.append("AgentId", getAgentId());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("HindexEffectiveDate", getHindexEffectiveDate());
        builder.append("SuperiorAgentId", getSuperiorAgentId());
        builder.append("SuperiorAgentProfile", getSuperiorAgentProfile());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("ReplaceInd", getReplaceInd());
        builder.append("AgentCommissionAgentCommissionData", getAgentCommissionAgentCommissionData());
        builder.append("AgentCommissionPlanTableOverrideData", getAgentCommissionPlanTableOverrideData());
        builder.append("AgentCommissionReferentialAddressData", getAgentCommissionReferentialAddressData());
        builder.append("AgentCommissionFlexCompData", getAgentCommissionFlexCompData());
        builder.append("PayAtAcrLevel", getPayAtAcrLevel());
        builder.append("PaymentMethod", getPaymentMethod());
        builder.append("NewTerminationDate", getNewTerminationDate());
        builder.append("CascadingInd", getCascadingInd());
        builder.append("AdvisorBillingSwitch", getAdvisorBillingSwitch());
        builder.append("AdvUpdBillingCount", getAdvUpdBillingCount());
        builder.append("AgentCommissionAdvUpdBillingData", getAgentCommissionAdvUpdBillingData());
        builder.append("EffectiveDteInd", getEffectiveDteInd());
        builder.append("HierarchyLevelInd", getHierarchyLevelInd());
        builder.append("AmiContractTypeCodeInd", getAmiContractTypeCodeInd());
        builder.append("AmiAdvancePlanCodeInd", getAmiAdvancePlanCodeInd());
        builder.append("DistTableInd", getDistTableInd());
        builder.append("SupAgentIdInd", getSupAgentIdInd());
        builder.append("SupAgentProInd", getSupAgentProInd());
        builder.append("AmiReferralFeeInd", getAmiReferralFeeInd());
        builder.append("AmiExpenseAllowInd", getAmiExpenseAllowInd());
        builder.append("AmiServiceFeeInd", getAmiServiceFeeInd());
        builder.append("AmiNetCommissionInd", getAmiNetCommissionInd());
        builder.append("NetCommEligDteInd", getNetCommEligDteInd());
        builder.append("LegCodeIdInd", getLegCodeIdInd());
        builder.append("RegionNumberInd", getRegionNumberInd());
        builder.append("GenDownExtractInd", getGenDownExtractInd());
        builder.append("ServDateInd", getServDateInd());
        builder.append("AccessEffDateInd", getAccessEffDateInd());
        builder.append("AccessEndDateInd", getAccessEndDateInd());
        builder.append("UserArea1Ind", getUserArea1Ind());
        builder.append("UserArea2Ind", getUserArea2Ind());
        builder.append("HouseAcctInd", getHouseAcctInd());
        builder.append("AmiFicaInd", getAmiFicaInd());
        builder.append("AmiPositionTypeInd", getAmiPositionTypeInd());
        builder.append("BrokerDealerNumInd", getBrokerDealerNumInd());
        builder.append("BdBranchNumInd", getBdBranchNumInd());
        builder.append("OtherBdCodeInd", getOtherBdCodeInd());
        builder.append("AmiOsjInd", getAmiOsjInd());
        builder.append("AmiSkipCalcInd", getAmiSkipCalcInd());
        builder.append("AmiReplaceInd", getAmiReplaceInd());
        builder.append("TermDateInd", getTermDateInd());
        builder.append("TermReasonInd", getTermReasonInd());
        builder.append("AgentTermStatusInd", getAgentTermStatusInd());
        builder.append("NewTermDateInd", getNewTermDateInd());
        builder.append("ReversionToInd", getReversionToInd());
        builder.append("RevertLevelInd", getRevertLevelInd());
        builder.append("RevertAgtIdInd", getRevertAgtIdInd());
        builder.append("RevertAgtProfileInd", getRevertAgtProfileInd());
        builder.append("PayAtAcrLevelInd", getPayAtAcrLevelInd());
        builder.append("PaymentMethodInd", getPaymentMethodInd());
        builder.append("AmiPayAtAcrLevelInd", getAmiPayAtAcrLevelInd());
        builder.append("AmiPaymentMethodInd", getAmiPaymentMethodInd());
        builder.append("ChdReferCompCodeInd", getChdReferCompCodeInd());
        builder.append("ChdReferAddressIdInd", getChdReferAddressIdInd());
        builder.append("ChdReferRecordTypeInd", getChdReferRecordTypeInd());
        builder.append("ChdReferAddressTypeInd", getChdReferAddressTypeInd());
        builder.append("ChdCommRateOverrideInd", getChdCommRateOverrideInd());
        builder.append("ChdTblEntryOverrideInd", getChdTblEntryOverrideInd());
        builder.append("ChdAmiOverrideInd", getChdAmiOverrideInd());
        return builder.toString();
	}
}
