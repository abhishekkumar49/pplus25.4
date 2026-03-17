package com.csc.fsg.life.pplus.producer.copyobject;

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

import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplateUpdate;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplateUpdateAgentCommissionData;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplateUpdatePlanTableOverrideData;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplateUpdateReferentialAddressData;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplateUpdateFlexCompData;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplateUpdateAgentData;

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
 *  Copy Object class that represents copybook CXGDOACC.
 */
public class AgentCommissionTemplateUpdateCopyObject
    extends CopyObject 
    implements AgentCommissionTemplateUpdate 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
    
    /** Object to support AgentCommissionTemplateUpdateAgentCommissionData external group. */
    private AgentCommissionTemplateUpdateAgentCommissionDataCopyObject agentCommissionTemplateUpdateAgentCommissionDataCopyObject;
  
    /** List to support AgentCommissionTemplateUpdatePlanTableOverrideData occurs. */
    private List<AgentCommissionTemplateUpdatePlanTableOverrideData> agentCommissionTemplateUpdatePlanTableOverrideData;
  
    /** List to support AgentCommissionTemplateUpdateReferentialAddressData occurs. */
    private List<AgentCommissionTemplateUpdateReferentialAddressData> agentCommissionTemplateUpdateReferentialAddressData;
  
    /** List to support AgentCommissionTemplateUpdateFlexCompData occurs. */
    private List<AgentCommissionTemplateUpdateFlexCompData> agentCommissionTemplateUpdateFlexCompData;
  
    /** List to support AgentCommissionTemplateUpdateAgentData occurs. */
    private List<AgentCommissionTemplateUpdateAgentData> agentCommissionTemplateUpdateAgentData;

    /**
	 * Default AgentCommissionTemplateUpdateCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentCommissionTemplateUpdateCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[13946];
        setCompanyCode("");
        setAgentId("");
        setAgentProfile("");
        setHindexEffectiveDate(null);
        setSuperiorAgentId("");
        setSuperiorAgentProfile("");
        setLastChangeOperator("");
        setLastChangeDate(null);
        setReplaceInd("");
        agentCommissionTemplateUpdateAgentCommissionDataCopyObject = new AgentCommissionTemplateUpdateAgentCommissionDataCopyObject();
        replaceBytes(54, 425, agentCommissionTemplateUpdateAgentCommissionDataCopyObject.toBytes());
        agentCommissionTemplateUpdatePlanTableOverrideData = new FixedSizeArrayList<AgentCommissionTemplateUpdatePlanTableOverrideData>(20);
        AgentCommissionTemplateUpdatePlanTableOverrideDataCopyObject agentCommissionTemplateUpdatePlanTableOverrideDataCopyObject = new AgentCommissionTemplateUpdatePlanTableOverrideDataCopyObject();
        for (int i=0; i<20; i++) {
            int start = 425 + (i * 16);
            int end = start + 16;
            replaceBytes(start, end, agentCommissionTemplateUpdatePlanTableOverrideDataCopyObject.toBytes());
        }
        agentCommissionTemplateUpdateReferentialAddressData = new FixedSizeArrayList<AgentCommissionTemplateUpdateReferentialAddressData>(99);
        AgentCommissionTemplateUpdateReferentialAddressDataCopyObject agentCommissionTemplateUpdateReferentialAddressDataCopyObject = new AgentCommissionTemplateUpdateReferentialAddressDataCopyObject();
        for (int i=0; i<99; i++) {
            int start = 745 + (i * 19);
            int end = start + 19;
            replaceBytes(start, end, agentCommissionTemplateUpdateReferentialAddressDataCopyObject.toBytes());
        }
        agentCommissionTemplateUpdateFlexCompData = new FixedSizeArrayList<AgentCommissionTemplateUpdateFlexCompData>(99);
        AgentCommissionTemplateUpdateFlexCompDataCopyObject agentCommissionTemplateUpdateFlexCompDataCopyObject = new AgentCommissionTemplateUpdateFlexCompDataCopyObject();
        for (int i=0; i<99; i++) {
            int start = 2626 + (i * 13);
            int end = start + 13;
            replaceBytes(start, end, agentCommissionTemplateUpdateFlexCompDataCopyObject.toBytes());
        }
        setPayAtAcrLevel("");
        setPaymentMethod("");
        setCascadeInd("");
        setPitEffectiveDt(null);
        setContractTypeCodeInd("");
        setAdvancePlanCodeInd("");
        setTemplateSupIdInd("");
        setTemplateSupProInd("");
        setSkipCalcCascInd("");
        setReferralFeeCascInd("");
        setExpenseAllowCascInd("");
        setServiceFeeCascInd("");
        setNetCommissionCascInd("");
        setNetCommEligDteInd("");
        setWaccInd("");
        setServiceDateInd("");
        setDartEffectiveDteInd("");
        setDartTerminDteInd("");
        setReversionCodeInd("");
        setRevertLevelInd("");
        setRevertAgentIdInd("");
        setRevertAgentProInd("");
        setPositionTypeCascInd("");
        setUserArea1Ind("");
        setUserArea2Ind("");
        setFlexCompInd("");
        agentCommissionTemplateUpdateAgentData = new FixedSizeArrayList<AgentCommissionTemplateUpdateAgentData>(1000);
        AgentCommissionTemplateUpdateAgentDataCopyObject agentCommissionTemplateUpdateAgentDataCopyObject = new AgentCommissionTemplateUpdateAgentDataCopyObject();
        for (int i=0; i<1000; i++) {
            int start = 3946 + (i * 10);
            int end = start + 10;
            replaceBytes(start, end, agentCommissionTemplateUpdateAgentDataCopyObject.toBytes());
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
        agentCommissionTemplateUpdateAgentCommissionDataCopyObject.init(userContext);
        replaceBytes(54, 425, agentCommissionTemplateUpdateAgentCommissionDataCopyObject.toBytes());
        //bypass occurs group agentCommissionTemplateUpdatePlanTableOverrideData
        //bypass occurs group agentCommissionTemplateUpdateReferentialAddressData
        //bypass occurs group agentCommissionTemplateUpdateFlexCompData
        //bypass occurs group agentCommissionTemplateUpdateAgentData

        initialized = true;
    }

    /**
	 * Create a AgentCommissionTemplateUpdateCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentCommissionTemplateUpdateCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 13946)
            throw new CopyObjectException("Invalid length for AgentCommissionTemplateUpdate copybook, length must be less than 13946 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentCommissionTemplateUpdateAgentCommissionDataCopyObject = new AgentCommissionTemplateUpdateAgentCommissionDataCopyObject(userContext, getBytes(54, 425));
        agentCommissionTemplateUpdatePlanTableOverrideData = new FixedSizeArrayList<AgentCommissionTemplateUpdatePlanTableOverrideData>(20);
        for (int i=0; i<20; i++) {
            int start = 425 + (i * 16);
            int end = start + 16;
            AgentCommissionTemplateUpdatePlanTableOverrideDataCopyObject agentCommissionTemplateUpdatePlanTableOverrideDataCopyObject = new AgentCommissionTemplateUpdatePlanTableOverrideDataCopyObject(userContext, getBytes(start, end));
            if (agentCommissionTemplateUpdatePlanTableOverrideDataCopyObject.isAgentCommissionTemplateUpdatePlanTableOverrideDataPopulated())
                agentCommissionTemplateUpdatePlanTableOverrideData.add(agentCommissionTemplateUpdatePlanTableOverrideDataCopyObject);
            else
                break;
        }
        agentCommissionTemplateUpdateReferentialAddressData = new FixedSizeArrayList<AgentCommissionTemplateUpdateReferentialAddressData>(99);
        for (int i=0; i<99; i++) {
            int start = 745 + (i * 19);
            int end = start + 19;
            AgentCommissionTemplateUpdateReferentialAddressDataCopyObject agentCommissionTemplateUpdateReferentialAddressDataCopyObject = new AgentCommissionTemplateUpdateReferentialAddressDataCopyObject(userContext, getBytes(start, end));
            if (agentCommissionTemplateUpdateReferentialAddressDataCopyObject.isAgentCommissionTemplateUpdateReferentialAddressDataPopulated())
                agentCommissionTemplateUpdateReferentialAddressData.add(agentCommissionTemplateUpdateReferentialAddressDataCopyObject);
            else
                break;
        }
        agentCommissionTemplateUpdateFlexCompData = new FixedSizeArrayList<AgentCommissionTemplateUpdateFlexCompData>(99);
        for (int i=0; i<99; i++) {
            int start = 2626 + (i * 13);
            int end = start + 13;
            AgentCommissionTemplateUpdateFlexCompDataCopyObject agentCommissionTemplateUpdateFlexCompDataCopyObject = new AgentCommissionTemplateUpdateFlexCompDataCopyObject(userContext, getBytes(start, end));
            if (agentCommissionTemplateUpdateFlexCompDataCopyObject.isAgentCommissionTemplateUpdateFlexCompDataPopulated())
                agentCommissionTemplateUpdateFlexCompData.add(agentCommissionTemplateUpdateFlexCompDataCopyObject);
            else
                break;
        }
        agentCommissionTemplateUpdateAgentData = new FixedSizeArrayList<AgentCommissionTemplateUpdateAgentData>(1000);
        for (int i=0; i<1000; i++) {
            int start = 3946 + (i * 10);
            int end = start + 10;
            AgentCommissionTemplateUpdateAgentDataCopyObject agentCommissionTemplateUpdateAgentDataCopyObject = new AgentCommissionTemplateUpdateAgentDataCopyObject(userContext, getBytes(start, end));
            if (agentCommissionTemplateUpdateAgentDataCopyObject.isAgentCommissionTemplateUpdateAgentDataPopulated())
                agentCommissionTemplateUpdateAgentData.add(agentCommissionTemplateUpdateAgentDataCopyObject);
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
		return "CXGDOACC";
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
        replaceBytes(54, 425, agentCommissionTemplateUpdateAgentCommissionDataCopyObject.toBytes());
        for (int i=0; i<agentCommissionTemplateUpdatePlanTableOverrideData.size(); i++) {
            int start = 425 + (i * 16);
            int end = start + 16;
            replaceBytes(start, end, ((AgentCommissionTemplateUpdatePlanTableOverrideDataCopyObject)agentCommissionTemplateUpdatePlanTableOverrideData.get(i)).toBytes());
        }
        
        AgentCommissionTemplateUpdatePlanTableOverrideDataCopyObject agentCommissionTemplateUpdatePlanTableOverrideDataCopyObject = new AgentCommissionTemplateUpdatePlanTableOverrideDataCopyObject();
        for (int i=agentCommissionTemplateUpdatePlanTableOverrideData.size(); i<20; i++) {
            int start = 425 + (i * 16);
            int end = start + 16;
            replaceBytes(start, end, agentCommissionTemplateUpdatePlanTableOverrideDataCopyObject.toBytes());
        }
        for (int i=0; i<agentCommissionTemplateUpdateReferentialAddressData.size(); i++) {
            int start = 745 + (i * 19);
            int end = start + 19;
            replaceBytes(start, end, ((AgentCommissionTemplateUpdateReferentialAddressDataCopyObject)agentCommissionTemplateUpdateReferentialAddressData.get(i)).toBytes());
        }
        
        AgentCommissionTemplateUpdateReferentialAddressDataCopyObject agentCommissionTemplateUpdateReferentialAddressDataCopyObject = new AgentCommissionTemplateUpdateReferentialAddressDataCopyObject();
        for (int i=agentCommissionTemplateUpdateReferentialAddressData.size(); i<99; i++) {
            int start = 745 + (i * 19);
            int end = start + 19;
            replaceBytes(start, end, agentCommissionTemplateUpdateReferentialAddressDataCopyObject.toBytes());
        }
        for (int i=0; i<agentCommissionTemplateUpdateFlexCompData.size(); i++) {
            int start = 2626 + (i * 13);
            int end = start + 13;
            replaceBytes(start, end, ((AgentCommissionTemplateUpdateFlexCompDataCopyObject)agentCommissionTemplateUpdateFlexCompData.get(i)).toBytes());
        }
        
        AgentCommissionTemplateUpdateFlexCompDataCopyObject agentCommissionTemplateUpdateFlexCompDataCopyObject = new AgentCommissionTemplateUpdateFlexCompDataCopyObject();
        for (int i=agentCommissionTemplateUpdateFlexCompData.size(); i<99; i++) {
            int start = 2626 + (i * 13);
            int end = start + 13;
            replaceBytes(start, end, agentCommissionTemplateUpdateFlexCompDataCopyObject.toBytes());
        }
        for (int i=0; i<agentCommissionTemplateUpdateAgentData.size(); i++) {
            int start = 3946 + (i * 10);
            int end = start + 10;
            replaceBytes(start, end, ((AgentCommissionTemplateUpdateAgentDataCopyObject)agentCommissionTemplateUpdateAgentData.get(i)).toBytes());
        }
        
        AgentCommissionTemplateUpdateAgentDataCopyObject agentCommissionTemplateUpdateAgentDataCopyObject = new AgentCommissionTemplateUpdateAgentDataCopyObject();
        for (int i=agentCommissionTemplateUpdateAgentData.size(); i<1000; i++) {
            int start = 3946 + (i * 10);
            int end = start + 10;
            replaceBytes(start, end, agentCommissionTemplateUpdateAgentDataCopyObject.toBytes());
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
     *  Get Object to support AgentCommissionTemplateUpdateAgentCommissionData external group.
	 *  @return the Object to support AgentCommissionTemplateUpdateAgentCommissionData external group.
	 *  @see #setAgentCommissionTemplateUpdateAgentCommissionData
     */
    public AgentCommissionTemplateUpdateAgentCommissionData getAgentCommissionTemplateUpdateAgentCommissionData() {
        return agentCommissionTemplateUpdateAgentCommissionDataCopyObject;
    }
    
    /**
     *  Set Object to support AgentCommissionTemplateUpdateAgentCommissionData external group.
	 *  @param value The new value for the support object.
	 *  @see #getAgentCommissionTemplateUpdateAgentCommissionData
     */
    public void setAgentCommissionTemplateUpdateAgentCommissionData(AgentCommissionTemplateUpdateAgentCommissionData value) {
        agentCommissionTemplateUpdateAgentCommissionDataCopyObject = (AgentCommissionTemplateUpdateAgentCommissionDataCopyObject)value;
    }
    
    /**
     * Get List supporting agentCommissionTemplateUpdatePlanTableOverrideData occurs.
	 * @return the list supporting agentCommissionTemplateUpdatePlanTableOverrideData occurs.
	 */
    public List<AgentCommissionTemplateUpdatePlanTableOverrideData> getAgentCommissionTemplateUpdatePlanTableOverrideData() {
        return agentCommissionTemplateUpdatePlanTableOverrideData;
    }
    
    /**
     * Create an new instance of AgentCommissionTemplateUpdatePlanTableOverrideDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentCommissionTemplateUpdatePlanTableOverrideData createAgentCommissionTemplateUpdatePlanTableOverrideData() 
        throws CopyObjectException
    {
        AgentCommissionTemplateUpdatePlanTableOverrideDataCopyObject obj = new AgentCommissionTemplateUpdatePlanTableOverrideDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentCommissionTemplateUpdatePlanTableOverrideDataCopyObject from List supporting agentCommissionTemplateUpdatePlanTableOverrideData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentCommissionTemplateUpdatePlanTableOverrideData(AgentCommissionTemplateUpdatePlanTableOverrideData value) {
        return agentCommissionTemplateUpdatePlanTableOverrideData.remove(value);
    }
    
    /**
     * Get List supporting agentCommissionTemplateUpdateReferentialAddressData occurs.
	 * @return the list supporting agentCommissionTemplateUpdateReferentialAddressData occurs.
	 */
    public List<AgentCommissionTemplateUpdateReferentialAddressData> getAgentCommissionTemplateUpdateReferentialAddressData() {
        return agentCommissionTemplateUpdateReferentialAddressData;
    }
    
    /**
     * Create an new instance of AgentCommissionTemplateUpdateReferentialAddressDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentCommissionTemplateUpdateReferentialAddressData createAgentCommissionTemplateUpdateReferentialAddressData() 
        throws CopyObjectException
    {
        AgentCommissionTemplateUpdateReferentialAddressDataCopyObject obj = new AgentCommissionTemplateUpdateReferentialAddressDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentCommissionTemplateUpdateReferentialAddressDataCopyObject from List supporting agentCommissionTemplateUpdateReferentialAddressData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentCommissionTemplateUpdateReferentialAddressData(AgentCommissionTemplateUpdateReferentialAddressData value) {
        return agentCommissionTemplateUpdateReferentialAddressData.remove(value);
    }
    
    /**
     * Get List supporting agentCommissionTemplateUpdateFlexCompData occurs.
	 * @return the list supporting agentCommissionTemplateUpdateFlexCompData occurs.
	 */
    public List<AgentCommissionTemplateUpdateFlexCompData> getAgentCommissionTemplateUpdateFlexCompData() {
        return agentCommissionTemplateUpdateFlexCompData;
    }
    
    /**
     * Create an new instance of AgentCommissionTemplateUpdateFlexCompDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentCommissionTemplateUpdateFlexCompData createAgentCommissionTemplateUpdateFlexCompData() 
        throws CopyObjectException
    {
        AgentCommissionTemplateUpdateFlexCompDataCopyObject obj = new AgentCommissionTemplateUpdateFlexCompDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentCommissionTemplateUpdateFlexCompDataCopyObject from List supporting agentCommissionTemplateUpdateFlexCompData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentCommissionTemplateUpdateFlexCompData(AgentCommissionTemplateUpdateFlexCompData value) {
        return agentCommissionTemplateUpdateFlexCompData.remove(value);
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
     * Get the value of cascadeInd.
	 * @return the value of cascadeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCascadeInd
     */
    public String getCascadeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3915, 3916)).trim();
    }
    	
    /**
     * Set the value of cascadeInd.
	 * @param value the new value of cascadeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCascadeInd
     */
    public void setCascadeInd(String value)
        throws CopyObjectException
    {
        validateString("cascadeInd", 1, value);
        replaceBytes(3915, 3916, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of pitEffectiveDt.
	 * @return the value of pitEffectiveDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPitEffectiveDt
     */
    public Date getPitEffectiveDt()
    {
        return getDate(3916, 3924);
    }
    	
    /**
     * Set the value of pitEffectiveDt.
	 * @param value the new value of pitEffectiveDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPitEffectiveDt
     */
    public void setPitEffectiveDt(Date value)
        throws CopyObjectException
    {
        setDate("pitEffectiveDt", 3916, 3924, value);
    }
    
    /**
     * Get the value of contractTypeCodeInd.
	 * @return the value of contractTypeCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContractTypeCodeInd
     */
    public String getContractTypeCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3924, 3925)).trim();
    }
    	
    /**
     * Set the value of contractTypeCodeInd.
	 * @param value the new value of contractTypeCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContractTypeCodeInd
     */
    public void setContractTypeCodeInd(String value)
        throws CopyObjectException
    {
        validateString("contractTypeCodeInd", 1, value);
        replaceBytes(3924, 3925, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of advancePlanCodeInd.
	 * @return the value of advancePlanCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvancePlanCodeInd
     */
    public String getAdvancePlanCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3925, 3926)).trim();
    }
    	
    /**
     * Set the value of advancePlanCodeInd.
	 * @param value the new value of advancePlanCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvancePlanCodeInd
     */
    public void setAdvancePlanCodeInd(String value)
        throws CopyObjectException
    {
        validateString("advancePlanCodeInd", 1, value);
        replaceBytes(3925, 3926, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of templateSupIdInd.
	 * @return the value of templateSupIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTemplateSupIdInd
     */
    public String getTemplateSupIdInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3926, 3927)).trim();
    }
    	
    /**
     * Set the value of templateSupIdInd.
	 * @param value the new value of templateSupIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTemplateSupIdInd
     */
    public void setTemplateSupIdInd(String value)
        throws CopyObjectException
    {
        validateString("templateSupIdInd", 1, value);
        replaceBytes(3926, 3927, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of templateSupProInd.
	 * @return the value of templateSupProInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTemplateSupProInd
     */
    public String getTemplateSupProInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3927, 3928)).trim();
    }
    	
    /**
     * Set the value of templateSupProInd.
	 * @param value the new value of templateSupProInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTemplateSupProInd
     */
    public void setTemplateSupProInd(String value)
        throws CopyObjectException
    {
        validateString("templateSupProInd", 1, value);
        replaceBytes(3927, 3928, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of skipCalcCascInd.
	 * @return the value of skipCalcCascInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSkipCalcCascInd
     */
    public String getSkipCalcCascInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3928, 3929)).trim();
    }
    	
    /**
     * Set the value of skipCalcCascInd.
	 * @param value the new value of skipCalcCascInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSkipCalcCascInd
     */
    public void setSkipCalcCascInd(String value)
        throws CopyObjectException
    {
        validateString("skipCalcCascInd", 1, value);
        replaceBytes(3928, 3929, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of referralFeeCascInd.
	 * @return the value of referralFeeCascInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferralFeeCascInd
     */
    public String getReferralFeeCascInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3929, 3930)).trim();
    }
    	
    /**
     * Set the value of referralFeeCascInd.
	 * @param value the new value of referralFeeCascInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferralFeeCascInd
     */
    public void setReferralFeeCascInd(String value)
        throws CopyObjectException
    {
        validateString("referralFeeCascInd", 1, value);
        replaceBytes(3929, 3930, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of expenseAllowCascInd.
	 * @return the value of expenseAllowCascInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExpenseAllowCascInd
     */
    public String getExpenseAllowCascInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3930, 3931)).trim();
    }
    	
    /**
     * Set the value of expenseAllowCascInd.
	 * @param value the new value of expenseAllowCascInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getExpenseAllowCascInd
     */
    public void setExpenseAllowCascInd(String value)
        throws CopyObjectException
    {
        validateString("expenseAllowCascInd", 1, value);
        replaceBytes(3930, 3931, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of serviceFeeCascInd.
	 * @return the value of serviceFeeCascInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServiceFeeCascInd
     */
    public String getServiceFeeCascInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3931, 3932)).trim();
    }
    	
    /**
     * Set the value of serviceFeeCascInd.
	 * @param value the new value of serviceFeeCascInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServiceFeeCascInd
     */
    public void setServiceFeeCascInd(String value)
        throws CopyObjectException
    {
        validateString("serviceFeeCascInd", 1, value);
        replaceBytes(3931, 3932, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of netCommissionCascInd.
	 * @return the value of netCommissionCascInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNetCommissionCascInd
     */
    public String getNetCommissionCascInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3932, 3933)).trim();
    }
    	
    /**
     * Set the value of netCommissionCascInd.
	 * @param value the new value of netCommissionCascInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNetCommissionCascInd
     */
    public void setNetCommissionCascInd(String value)
        throws CopyObjectException
    {
        validateString("netCommissionCascInd", 1, value);
        replaceBytes(3932, 3933, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of netCommEligDteInd.
	 * @return the value of netCommEligDteInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNetCommEligDteInd
     */
    public String getNetCommEligDteInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3933, 3934)).trim();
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
        replaceBytes(3933, 3934, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of waccInd.
	 * @return the value of waccInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWaccInd
     */
    public String getWaccInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3934, 3935)).trim();
    }
    	
    /**
     * Set the value of waccInd.
	 * @param value the new value of waccInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWaccInd
     */
    public void setWaccInd(String value)
        throws CopyObjectException
    {
        validateString("waccInd", 1, value);
        replaceBytes(3934, 3935, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of serviceDateInd.
	 * @return the value of serviceDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServiceDateInd
     */
    public String getServiceDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3935, 3936)).trim();
    }
    	
    /**
     * Set the value of serviceDateInd.
	 * @param value the new value of serviceDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServiceDateInd
     */
    public void setServiceDateInd(String value)
        throws CopyObjectException
    {
        validateString("serviceDateInd", 1, value);
        replaceBytes(3935, 3936, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of dartEffectiveDteInd.
	 * @return the value of dartEffectiveDteInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDartEffectiveDteInd
     */
    public String getDartEffectiveDteInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3936, 3937)).trim();
    }
    	
    /**
     * Set the value of dartEffectiveDteInd.
	 * @param value the new value of dartEffectiveDteInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDartEffectiveDteInd
     */
    public void setDartEffectiveDteInd(String value)
        throws CopyObjectException
    {
        validateString("dartEffectiveDteInd", 1, value);
        replaceBytes(3936, 3937, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of dartTerminDteInd.
	 * @return the value of dartTerminDteInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDartTerminDteInd
     */
    public String getDartTerminDteInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3937, 3938)).trim();
    }
    	
    /**
     * Set the value of dartTerminDteInd.
	 * @param value the new value of dartTerminDteInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDartTerminDteInd
     */
    public void setDartTerminDteInd(String value)
        throws CopyObjectException
    {
        validateString("dartTerminDteInd", 1, value);
        replaceBytes(3937, 3938, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of reversionCodeInd.
	 * @return the value of reversionCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversionCodeInd
     */
    public String getReversionCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3938, 3939)).trim();
    }
    	
    /**
     * Set the value of reversionCodeInd.
	 * @param value the new value of reversionCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReversionCodeInd
     */
    public void setReversionCodeInd(String value)
        throws CopyObjectException
    {
        validateString("reversionCodeInd", 1, value);
        replaceBytes(3938, 3939, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of revertLevelInd.
	 * @return the value of revertLevelInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertLevelInd
     */
    public String getRevertLevelInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3939, 3940)).trim();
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
        replaceBytes(3939, 3940, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of revertAgentIdInd.
	 * @return the value of revertAgentIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertAgentIdInd
     */
    public String getRevertAgentIdInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3940, 3941)).trim();
    }
    	
    /**
     * Set the value of revertAgentIdInd.
	 * @param value the new value of revertAgentIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevertAgentIdInd
     */
    public void setRevertAgentIdInd(String value)
        throws CopyObjectException
    {
        validateString("revertAgentIdInd", 1, value);
        replaceBytes(3940, 3941, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of revertAgentProInd.
	 * @return the value of revertAgentProInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertAgentProInd
     */
    public String getRevertAgentProInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3941, 3942)).trim();
    }
    	
    /**
     * Set the value of revertAgentProInd.
	 * @param value the new value of revertAgentProInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevertAgentProInd
     */
    public void setRevertAgentProInd(String value)
        throws CopyObjectException
    {
        validateString("revertAgentProInd", 1, value);
        replaceBytes(3941, 3942, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of positionTypeCascInd.
	 * @return the value of positionTypeCascInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPositionTypeCascInd
     */
    public String getPositionTypeCascInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3942, 3943)).trim();
    }
    	
    /**
     * Set the value of positionTypeCascInd.
	 * @param value the new value of positionTypeCascInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPositionTypeCascInd
     */
    public void setPositionTypeCascInd(String value)
        throws CopyObjectException
    {
        validateString("positionTypeCascInd", 1, value);
        replaceBytes(3942, 3943, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of userArea1Ind.
	 * @return the value of userArea1Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1Ind
     */
    public String getUserArea1Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3943, 3944)).trim();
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
        replaceBytes(3943, 3944, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of userArea2Ind.
	 * @return the value of userArea2Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea2Ind
     */
    public String getUserArea2Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3944, 3945)).trim();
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
        replaceBytes(3944, 3945, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of flexCompInd.
	 * @return the value of flexCompInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFlexCompInd
     */
    public String getFlexCompInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3945, 3946)).trim();
    }
    	
    /**
     * Set the value of flexCompInd.
	 * @param value the new value of flexCompInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFlexCompInd
     */
    public void setFlexCompInd(String value)
        throws CopyObjectException
    {
        validateString("flexCompInd", 1, value);
        replaceBytes(3945, 3946, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get List supporting agentCommissionTemplateUpdateAgentData occurs.
	 * @return the list supporting agentCommissionTemplateUpdateAgentData occurs.
	 */
    public List<AgentCommissionTemplateUpdateAgentData> getAgentCommissionTemplateUpdateAgentData() {
        return agentCommissionTemplateUpdateAgentData;
    }
    
    /**
     * Create an new instance of AgentCommissionTemplateUpdateAgentDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentCommissionTemplateUpdateAgentData createAgentCommissionTemplateUpdateAgentData() 
        throws CopyObjectException
    {
        AgentCommissionTemplateUpdateAgentDataCopyObject obj = new AgentCommissionTemplateUpdateAgentDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentCommissionTemplateUpdateAgentDataCopyObject from List supporting agentCommissionTemplateUpdateAgentData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentCommissionTemplateUpdateAgentData(AgentCommissionTemplateUpdateAgentData value) {
        return agentCommissionTemplateUpdateAgentData.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate((CopyObject)getAgentCommissionTemplateUpdateAgentCommissionData(), e);
        validate(getAgentCommissionTemplateUpdatePlanTableOverrideData(), e);
        validate(getAgentCommissionTemplateUpdateReferentialAddressData(), e);
        validate(getAgentCommissionTemplateUpdateFlexCompData(), e);
        validate(getAgentCommissionTemplateUpdateAgentData(), e);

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
        if (getAgentCommissionTemplateUpdateAgentCommissionData() != null)
		    detailList.addAll(((CopyObject)getAgentCommissionTemplateUpdateAgentCommissionData()).toDetailList(prefix + "AgentCommissionTemplateUpdateAgentCommissionData."));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentCommissionTemplateUpdatePlanTableOverrideData", getAgentCommissionTemplateUpdatePlanTableOverrideData()));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentCommissionTemplateUpdateReferentialAddressData", getAgentCommissionTemplateUpdateReferentialAddressData()));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentCommissionTemplateUpdateFlexCompData", getAgentCommissionTemplateUpdateFlexCompData()));
        addDetail(prefix, "PayAtAcrLevel", detailList);
        addDetail(prefix, "PaymentMethod", detailList);
        addDetail(prefix, "CascadeInd", detailList);
        addDetail(prefix, "PitEffectiveDt", detailList);
        addDetail(prefix, "ContractTypeCodeInd", detailList);
        addDetail(prefix, "AdvancePlanCodeInd", detailList);
        addDetail(prefix, "TemplateSupIdInd", detailList);
        addDetail(prefix, "TemplateSupProInd", detailList);
        addDetail(prefix, "SkipCalcCascInd", detailList);
        addDetail(prefix, "ReferralFeeCascInd", detailList);
        addDetail(prefix, "ExpenseAllowCascInd", detailList);
        addDetail(prefix, "ServiceFeeCascInd", detailList);
        addDetail(prefix, "NetCommissionCascInd", detailList);
        addDetail(prefix, "NetCommEligDteInd", detailList);
        addDetail(prefix, "WaccInd", detailList);
        addDetail(prefix, "ServiceDateInd", detailList);
        addDetail(prefix, "DartEffectiveDteInd", detailList);
        addDetail(prefix, "DartTerminDteInd", detailList);
        addDetail(prefix, "ReversionCodeInd", detailList);
        addDetail(prefix, "RevertLevelInd", detailList);
        addDetail(prefix, "RevertAgentIdInd", detailList);
        addDetail(prefix, "RevertAgentProInd", detailList);
        addDetail(prefix, "PositionTypeCascInd", detailList);
        addDetail(prefix, "UserArea1Ind", detailList);
        addDetail(prefix, "UserArea2Ind", detailList);
        addDetail(prefix, "FlexCompInd", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentCommissionTemplateUpdateAgentData", getAgentCommissionTemplateUpdateAgentData()));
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
        builder.append("AgentCommissionTemplateUpdateAgentCommissionData", getAgentCommissionTemplateUpdateAgentCommissionData());
        builder.append("AgentCommissionTemplateUpdatePlanTableOverrideData", getAgentCommissionTemplateUpdatePlanTableOverrideData());
        builder.append("AgentCommissionTemplateUpdateReferentialAddressData", getAgentCommissionTemplateUpdateReferentialAddressData());
        builder.append("AgentCommissionTemplateUpdateFlexCompData", getAgentCommissionTemplateUpdateFlexCompData());
        builder.append("PayAtAcrLevel", getPayAtAcrLevel());
        builder.append("PaymentMethod", getPaymentMethod());
        builder.append("CascadeInd", getCascadeInd());
        builder.append("PitEffectiveDt", getPitEffectiveDt());
        builder.append("ContractTypeCodeInd", getContractTypeCodeInd());
        builder.append("AdvancePlanCodeInd", getAdvancePlanCodeInd());
        builder.append("TemplateSupIdInd", getTemplateSupIdInd());
        builder.append("TemplateSupProInd", getTemplateSupProInd());
        builder.append("SkipCalcCascInd", getSkipCalcCascInd());
        builder.append("ReferralFeeCascInd", getReferralFeeCascInd());
        builder.append("ExpenseAllowCascInd", getExpenseAllowCascInd());
        builder.append("ServiceFeeCascInd", getServiceFeeCascInd());
        builder.append("NetCommissionCascInd", getNetCommissionCascInd());
        builder.append("NetCommEligDteInd", getNetCommEligDteInd());
        builder.append("WaccInd", getWaccInd());
        builder.append("ServiceDateInd", getServiceDateInd());
        builder.append("DartEffectiveDteInd", getDartEffectiveDteInd());
        builder.append("DartTerminDteInd", getDartTerminDteInd());
        builder.append("ReversionCodeInd", getReversionCodeInd());
        builder.append("RevertLevelInd", getRevertLevelInd());
        builder.append("RevertAgentIdInd", getRevertAgentIdInd());
        builder.append("RevertAgentProInd", getRevertAgentProInd());
        builder.append("PositionTypeCascInd", getPositionTypeCascInd());
        builder.append("UserArea1Ind", getUserArea1Ind());
        builder.append("UserArea2Ind", getUserArea2Ind());
        builder.append("FlexCompInd", getFlexCompInd());
        builder.append("AgentCommissionTemplateUpdateAgentData", getAgentCommissionTemplateUpdateAgentData());
        return builder.toString();
	}
}
