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

import com.csc.fsg.life.pplus.producer.bo.MassPolicyProducerOfficeChangeTransactionInformation;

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
 *  Copy Object class that represents copybook CXGUODT2.
 */
public class MassPolicyProducerOfficeChangeTransactionInformationCopyObject
    extends CopyObject 
    implements MassPolicyProducerOfficeChangeTransactionInformation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default MassPolicyProducerOfficeChangeTransactionInformationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public MassPolicyProducerOfficeChangeTransactionInformationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[283];
        try {
            setAgentRoleCode("");
            setAgentId("");
            setAgentProfile("");
            setServicingAgent("");
            setServicingAgentProfile("");
            setServicingAgency("");
            setPolicyStatus("");
            setProductCode("");
            setCoveragePlanCode("");
            setIssueState("");
            setResidentState("");
            setCommissionOptionCode("");
            setPolicyFromNumber("");
            setPolicyThruNumber("");
            setPolicyFromDate(null);
            setPolicyThruDate(null);
            setOldAgentId("");
            setOldAgentProfile("");
            setNewAgentId("");
            setNewAgentProfile("");
            setOldName("");
            setNewName("");
            setOldHierarchyLevel("");
            setNewHierarchyLevel("");
            setOldServicingAgent("");
            setOldServicingAgentProfile("");
            setNewServicingAgent("");
            setNewServicingAgentProfile("");
            setOldServicingAgency("");
            setNewServicingAgency("");
            setReplacementHierInd("");
            setProcessDate(null);
            setCpmCounter(new Long(0));
            setComment("");
            setPolicySelectionInd("");
            setSequenceId(new Long(0));
            setOldTeamId("");
            setNewTeamId("");
            replaceBytes(264, 283, convertToHost(Converter.ALPHANUM, 19, 0, ""));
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
            setAgentRoleCode(getDefaultString("agentRoleCode", MassPolicyProducerOfficeChangeTransactionInformation.class));
            setPolicyStatus(getDefaultString("policyStatus", MassPolicyProducerOfficeChangeTransactionInformation.class));
            setProductCode(getDefaultString("productCode", MassPolicyProducerOfficeChangeTransactionInformation.class));
            setIssueState(getDefaultString("issueState", MassPolicyProducerOfficeChangeTransactionInformation.class));
            setResidentState(getDefaultString("residentState", MassPolicyProducerOfficeChangeTransactionInformation.class));
            setCommissionOptionCode(getDefaultString("commissionOptionCode", MassPolicyProducerOfficeChangeTransactionInformation.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a MassPolicyProducerOfficeChangeTransactionInformationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public MassPolicyProducerOfficeChangeTransactionInformationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 283)
            throw new CopyObjectException("Invalid length for MassPolicyProducerOfficeChangeTransactionInformation copybook, length must be less than 283 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CXGUODT2";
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
        return bytes;
    }
    
    /**
     * Get the value of agentRoleCode.
	 * @return the value of agentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentRoleCode
     */
    public String getAgentRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(0, 2)).trim();
    }
    	
    /**
     * Set the value of agentRoleCode.
	 * @param value the new value of agentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentRoleCode
     */
    public void setAgentRoleCode(String value)
        throws CopyObjectException
    {
        validateString("agentRoleCode", 2, value);
        replaceBytes(0, 2, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(2, 12)).trim();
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
        replaceBytes(2, 12, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(12, 15)).trim();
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
        replaceBytes(12, 15, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of servicingAgent.
	 * @return the value of servicingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgent
     */
    public String getServicingAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(15, 25)).trim();
    }
    	
    /**
     * Set the value of servicingAgent.
	 * @param value the new value of servicingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServicingAgent
     */
    public void setServicingAgent(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("servicingAgent", 10, value);
        replaceBytes(15, 25, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of servicingAgentProfile.
	 * @return the value of servicingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgentProfile
     */
    public String getServicingAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(25, 28)).trim();
    }
    	
    /**
     * Set the value of servicingAgentProfile.
	 * @param value the new value of servicingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServicingAgentProfile
     */
    public void setServicingAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("servicingAgentProfile", 3, value);
        replaceBytes(25, 28, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of servicingAgency.
	 * @return the value of servicingAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgency
     */
    public String getServicingAgency()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(28, 34)).trim();
    }
    	
    /**
     * Set the value of servicingAgency.
	 * @param value the new value of servicingAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServicingAgency
     */
    public void setServicingAgency(String value)
        throws CopyObjectException
    {
        validateString("servicingAgency", 6, value);
        replaceBytes(28, 34, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of policyStatus.
	 * @return the value of policyStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyStatus
     */
    public String getPolicyStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(34, 35)).trim();
    }
    	
    /**
     * Set the value of policyStatus.
	 * @param value the new value of policyStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyStatus
     */
    public void setPolicyStatus(String value)
        throws CopyObjectException
    {
        validateString("policyStatus", 1, value);
        replaceBytes(34, 35, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of productCode.
	 * @return the value of productCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductCode
     */
    public String getProductCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(35, 37)).trim();
    }
    	
    /**
     * Set the value of productCode.
	 * @param value the new value of productCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductCode
     */
    public void setProductCode(String value)
        throws CopyObjectException
    {
        validateString("productCode", 2, value);
        replaceBytes(35, 37, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of coveragePlanCode.
	 * @return the value of coveragePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoveragePlanCode
     */
    public String getCoveragePlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(37, 43)).trim();
    }
    	
    /**
     * Set the value of coveragePlanCode.
	 * @param value the new value of coveragePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoveragePlanCode
     */
    public void setCoveragePlanCode(String value)
        throws CopyObjectException
    {
        validateString("coveragePlanCode", 6, value);
        replaceBytes(37, 43, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of issueState.
	 * @return the value of issueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueState
     */
    public String getIssueState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(43, 46)).trim();
    }
    	
    /**
     * Set the value of issueState.
	 * @param value the new value of issueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getIssueState
     */
    public void setIssueState(String value)
        throws CopyObjectException
    {
        validateString("issueState", 3, value);
        replaceBytes(43, 46, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of residentState.
	 * @return the value of residentState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setResidentState
     */
    public String getResidentState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(46, 49)).trim();
    }
    	
    /**
     * Set the value of residentState.
	 * @param value the new value of residentState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getResidentState
     */
    public void setResidentState(String value)
        throws CopyObjectException
    {
        validateString("residentState", 3, value);
        replaceBytes(46, 49, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of commissionOptionCode.
	 * @return the value of commissionOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionOptionCode
     */
    public String getCommissionOptionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(49, 53)).trim();
    }
    	
    /**
     * Set the value of commissionOptionCode.
	 * @param value the new value of commissionOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionOptionCode
     */
    public void setCommissionOptionCode(String value)
        throws CopyObjectException
    {
        validateString("commissionOptionCode", 4, value);
        replaceBytes(49, 53, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of policyFromNumber.
	 * @return the value of policyFromNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyFromNumber
     */
    public String getPolicyFromNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(53, 68)).trim();
    }
    	
    /**
     * Set the value of policyFromNumber.
	 * @param value the new value of policyFromNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyFromNumber
     */
    public void setPolicyFromNumber(String value)
        throws CopyObjectException
    {
        validateString("policyFromNumber", 15, value);
        replaceBytes(53, 68, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of policyThruNumber.
	 * @return the value of policyThruNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyThruNumber
     */
    public String getPolicyThruNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(68, 83)).trim();
    }
    	
    /**
     * Set the value of policyThruNumber.
	 * @param value the new value of policyThruNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyThruNumber
     */
    public void setPolicyThruNumber(String value)
        throws CopyObjectException
    {
        validateString("policyThruNumber", 15, value);
        replaceBytes(68, 83, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of policyFromDate.
	 * @return the value of policyFromDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyFromDate
     */
    public Date getPolicyFromDate()
    {
        return getDate(83, 91);
    }
    	
    /**
     * Set the value of policyFromDate.
	 * @param value the new value of policyFromDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyFromDate
     */
    public void setPolicyFromDate(Date value)
        throws CopyObjectException
    {
        setDate("policyFromDate", 83, 91, value);
    }
    
    /**
     * Get the value of policyThruDate.
	 * @return the value of policyThruDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyThruDate
     */
    public Date getPolicyThruDate()
    {
        return getDate(91, 99);
    }
    	
    /**
     * Set the value of policyThruDate.
	 * @param value the new value of policyThruDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyThruDate
     */
    public void setPolicyThruDate(Date value)
        throws CopyObjectException
    {
        setDate("policyThruDate", 91, 99, value);
    }
    
    /**
     * Get the value of oldAgentId.
	 * @return the value of oldAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentId
     */
    public String getOldAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(99, 109)).trim();
    }
    	
    /**
     * Set the value of oldAgentId.
	 * @param value the new value of oldAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentId
     */
    public void setOldAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("oldAgentId", 10, value);
        replaceBytes(99, 109, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of oldAgentProfile.
	 * @return the value of oldAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentProfile
     */
    public String getOldAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(109, 112)).trim();
    }
    	
    /**
     * Set the value of oldAgentProfile.
	 * @param value the new value of oldAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentProfile
     */
    public void setOldAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("oldAgentProfile", 3, value);
        replaceBytes(109, 112, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of newAgentId.
	 * @return the value of newAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentId
     */
    public String getNewAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(112, 122)).trim();
    }
    	
    /**
     * Set the value of newAgentId.
	 * @param value the new value of newAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentId
     */
    public void setNewAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("newAgentId", 10, value);
        replaceBytes(112, 122, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of newAgentProfile.
	 * @return the value of newAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentProfile
     */
    public String getNewAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(122, 125)).trim();
    }
    	
    /**
     * Set the value of newAgentProfile.
	 * @param value the new value of newAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentProfile
     */
    public void setNewAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("newAgentProfile", 3, value);
        replaceBytes(122, 125, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldName.
	 * @return the value of oldName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldName
     */
    public String getOldName()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(125, 130)).trim();
    }
    	
    /**
     * Set the value of oldName.
	 * @param value the new value of oldName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldName
     */
    public void setOldName(String value)
        throws CopyObjectException
    {
        validateString("oldName", 5, value);
        replaceBytes(125, 130, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of newName.
	 * @return the value of newName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewName
     */
    public String getNewName()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(130, 135)).trim();
    }
    	
    /**
     * Set the value of newName.
	 * @param value the new value of newName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewName
     */
    public void setNewName(String value)
        throws CopyObjectException
    {
        validateString("newName", 5, value);
        replaceBytes(130, 135, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of oldHierarchyLevel.
	 * @return the value of oldHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldHierarchyLevel
     */
    public String getOldHierarchyLevel()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(135, 137)).trim();
    }
    	
    /**
     * Set the value of oldHierarchyLevel.
	 * @param value the new value of oldHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldHierarchyLevel
     */
    public void setOldHierarchyLevel(String value)
        throws CopyObjectException
    {
        validateString("oldHierarchyLevel", 2, value);
        replaceBytes(135, 137, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of newHierarchyLevel.
	 * @return the value of newHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewHierarchyLevel
     */
    public String getNewHierarchyLevel()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(137, 139)).trim();
    }
    	
    /**
     * Set the value of newHierarchyLevel.
	 * @param value the new value of newHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewHierarchyLevel
     */
    public void setNewHierarchyLevel(String value)
        throws CopyObjectException
    {
        validateString("newHierarchyLevel", 2, value);
        replaceBytes(137, 139, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of oldServicingAgent.
	 * @return the value of oldServicingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldServicingAgent
     */
    public String getOldServicingAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(139, 149)).trim();
    }
    	
    /**
     * Set the value of oldServicingAgent.
	 * @param value the new value of oldServicingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldServicingAgent
     */
    public void setOldServicingAgent(String value)
        throws CopyObjectException
    {
        validateString("oldServicingAgent", 10, value);
        replaceBytes(139, 149, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of oldServicingAgentProfile.
	 * @return the value of oldServicingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldServicingAgentProfile
     */
    public String getOldServicingAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(149, 152)).trim();
    }
    	
    /**
     * Set the value of oldServicingAgentProfile.
	 * @param value the new value of oldServicingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldServicingAgentProfile
     */
    public void setOldServicingAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("oldServicingAgentProfile", 3, value);
        replaceBytes(149, 152, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of newServicingAgent.
	 * @return the value of newServicingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewServicingAgent
     */
    public String getNewServicingAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(152, 162)).trim();
    }
    	
    /**
     * Set the value of newServicingAgent.
	 * @param value the new value of newServicingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewServicingAgent
     */
    public void setNewServicingAgent(String value)
        throws CopyObjectException
    {
        validateString("newServicingAgent", 10, value);
        replaceBytes(152, 162, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of newServicingAgentProfile.
	 * @return the value of newServicingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewServicingAgentProfile
     */
    public String getNewServicingAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(162, 165)).trim();
    }
    	
    /**
     * Set the value of newServicingAgentProfile.
	 * @param value the new value of newServicingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewServicingAgentProfile
     */
    public void setNewServicingAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("newServicingAgentProfile", 3, value);
        replaceBytes(162, 165, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldServicingAgency.
	 * @return the value of oldServicingAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldServicingAgency
     */
    public String getOldServicingAgency()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(165, 171)).trim();
    }
    	
    /**
     * Set the value of oldServicingAgency.
	 * @param value the new value of oldServicingAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldServicingAgency
     */
    public void setOldServicingAgency(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("oldServicingAgency", 6, value);
        replaceBytes(165, 171, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of newServicingAgency.
	 * @return the value of newServicingAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewServicingAgency
     */
    public String getNewServicingAgency()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(171, 177)).trim();
    }
    	
    /**
     * Set the value of newServicingAgency.
	 * @param value the new value of newServicingAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewServicingAgency
     */
    public void setNewServicingAgency(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("newServicingAgency", 6, value);
        replaceBytes(171, 177, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of replacementHierInd.
	 * @return the value of replacementHierInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReplacementHierInd
     */
    public String getReplacementHierInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(177, 178)).trim();
    }
    	
    /**
     * Set the value of replacementHierInd.
	 * @param value the new value of replacementHierInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReplacementHierInd
     */
    public void setReplacementHierInd(String value)
        throws CopyObjectException
    {
        validateString("replacementHierInd", 1, value);
        replaceBytes(177, 178, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of processDate.
	 * @return the value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProcessDate
     */
    public Date getProcessDate()
    {
        return getDate(178, 186);
    }
    	
    /**
     * Set the value of processDate.
	 * @param value the new value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProcessDate
     */
    public void setProcessDate(Date value)
        throws CopyObjectException
    {
        setDate("processDate", 178, 186, value);
    }
    
    /**
     * Get the value of cpmCounter.
	 * @return the value of cpmCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCpmCounter
     */
    public Long getCpmCounter()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 4, 0, getBytes(186, 190)));
    }
    	
    /**
     * Set the value of cpmCounter.
	 * @param value the new value of cpmCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCpmCounter
     */
    public void setCpmCounter(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("cpmCounter", 4, 0, value);
        replaceBytes(186, 190, convertToHost(Converter.NUMERIC, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of comment.
	 * @return the value of comment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setComment
     */
    public String getComment()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(190, 240)).trim();
    }
    	
    /**
     * Set the value of comment.
	 * @param value the new value of comment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getComment
     */
    public void setComment(String value)
        throws CopyObjectException
    {
        validateString("comment", 50, value);
        replaceBytes(190, 240, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
     * Get the value of policySelectionInd.
	 * @return the value of policySelectionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicySelectionInd
     */
    public String getPolicySelectionInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(240, 241)).trim();
    }
    	
    /**
     * Set the value of policySelectionInd.
	 * @param value the new value of policySelectionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicySelectionInd
     */
    public void setPolicySelectionInd(String value)
        throws CopyObjectException
    {
        validateString("policySelectionInd", 1, value);
        replaceBytes(240, 241, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of sequenceId.
	 * @return the value of sequenceId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSequenceId
     */
    public Long getSequenceId()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(241, 244)));
    }
    	
    /**
     * Set the value of sequenceId.
	 * @param value the new value of sequenceId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSequenceId
     */
    public void setSequenceId(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("sequenceId", 3, 0, value);
        replaceBytes(241, 244, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of oldTeamId.
	 * @return the value of oldTeamId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldTeamId
     */
    public String getOldTeamId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(244, 254)).trim();
    }
    	
    /**
     * Set the value of oldTeamId.
	 * @param value the new value of oldTeamId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldTeamId
     */
    public void setOldTeamId(String value)
        throws CopyObjectException
    {
        validateString("oldTeamId", 10, value);
        replaceBytes(244, 254, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of newTeamId.
	 * @return the value of newTeamId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewTeamId
     */
    public String getNewTeamId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(254, 264)).trim();
    }
    	
    /**
     * Set the value of newTeamId.
	 * @param value the new value of newTeamId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewTeamId
     */
    public void setNewTeamId(String value)
        throws CopyObjectException
    {
        validateString("newTeamId", 10, value);
        replaceBytes(254, 264, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("agentRoleCode", getAgentRoleCode(), e);
		validateField("policyStatus", getPolicyStatus(), e);
		validateField("productCode", getProductCode(), e);
		validateField("issueState", getIssueState(), e);
		validateField("residentState", getResidentState(), e);
		validateField("commissionOptionCode", getCommissionOptionCode(), e);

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
        addDetail(prefix, "AgentRoleCode", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "ServicingAgent", detailList);
        addDetail(prefix, "ServicingAgentProfile", detailList);
        addDetail(prefix, "ServicingAgency", detailList);
        addDetail(prefix, "PolicyStatus", detailList);
        addDetail(prefix, "ProductCode", detailList);
        addDetail(prefix, "CoveragePlanCode", detailList);
        addDetail(prefix, "IssueState", detailList);
        addDetail(prefix, "ResidentState", detailList);
        addDetail(prefix, "CommissionOptionCode", detailList);
        addDetail(prefix, "PolicyFromNumber", detailList);
        addDetail(prefix, "PolicyThruNumber", detailList);
        addDetail(prefix, "PolicyFromDate", detailList);
        addDetail(prefix, "PolicyThruDate", detailList);
        addDetail(prefix, "OldAgentId", detailList);
        addDetail(prefix, "OldAgentProfile", detailList);
        addDetail(prefix, "NewAgentId", detailList);
        addDetail(prefix, "NewAgentProfile", detailList);
        addDetail(prefix, "OldName", detailList);
        addDetail(prefix, "NewName", detailList);
        addDetail(prefix, "OldHierarchyLevel", detailList);
        addDetail(prefix, "NewHierarchyLevel", detailList);
        addDetail(prefix, "OldServicingAgent", detailList);
        addDetail(prefix, "OldServicingAgentProfile", detailList);
        addDetail(prefix, "NewServicingAgent", detailList);
        addDetail(prefix, "NewServicingAgentProfile", detailList);
        addDetail(prefix, "OldServicingAgency", detailList);
        addDetail(prefix, "NewServicingAgency", detailList);
        addDetail(prefix, "ReplacementHierInd", detailList);
        addDetail(prefix, "ProcessDate", detailList);
        addDetail(prefix, "CpmCounter", detailList);
        addDetail(prefix, "Comment", detailList);
        addDetail(prefix, "PolicySelectionInd", detailList);
        addDetail(prefix, "SequenceId", detailList);
        addDetail(prefix, "OldTeamId", detailList);
        addDetail(prefix, "NewTeamId", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("AgentRoleCode", getAgentRoleCode());
        builder.append("AgentId", getAgentId());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("ServicingAgent", getServicingAgent());
        builder.append("ServicingAgentProfile", getServicingAgentProfile());
        builder.append("ServicingAgency", getServicingAgency());
        builder.append("PolicyStatus", getPolicyStatus());
        builder.append("ProductCode", getProductCode());
        builder.append("CoveragePlanCode", getCoveragePlanCode());
        builder.append("IssueState", getIssueState());
        builder.append("ResidentState", getResidentState());
        builder.append("CommissionOptionCode", getCommissionOptionCode());
        builder.append("PolicyFromNumber", getPolicyFromNumber());
        builder.append("PolicyThruNumber", getPolicyThruNumber());
        builder.append("PolicyFromDate", getPolicyFromDate());
        builder.append("PolicyThruDate", getPolicyThruDate());
        builder.append("OldAgentId", getOldAgentId());
        builder.append("OldAgentProfile", getOldAgentProfile());
        builder.append("NewAgentId", getNewAgentId());
        builder.append("NewAgentProfile", getNewAgentProfile());
        builder.append("OldName", getOldName());
        builder.append("NewName", getNewName());
        builder.append("OldHierarchyLevel", getOldHierarchyLevel());
        builder.append("NewHierarchyLevel", getNewHierarchyLevel());
        builder.append("OldServicingAgent", getOldServicingAgent());
        builder.append("OldServicingAgentProfile", getOldServicingAgentProfile());
        builder.append("NewServicingAgent", getNewServicingAgent());
        builder.append("NewServicingAgentProfile", getNewServicingAgentProfile());
        builder.append("OldServicingAgency", getOldServicingAgency());
        builder.append("NewServicingAgency", getNewServicingAgency());
        builder.append("ReplacementHierInd", getReplacementHierInd());
        builder.append("ProcessDate", getProcessDate());
        builder.append("CpmCounter", getCpmCounter());
        builder.append("Comment", getComment());
        builder.append("PolicySelectionInd", getPolicySelectionInd());
        builder.append("SequenceId", getSequenceId());
        builder.append("OldTeamId", getOldTeamId());
        builder.append("NewTeamId", getNewTeamId());
        return builder.toString();
	}
}
