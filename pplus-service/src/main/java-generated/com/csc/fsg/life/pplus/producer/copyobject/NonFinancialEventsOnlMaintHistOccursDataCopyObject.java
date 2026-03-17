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

import com.csc.fsg.life.pplus.producer.bo.NonFinancialEventsOnlMaintHistOccursData;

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
 *  Copy Object class that represents copybook CXGDOHST.
 */
public class NonFinancialEventsOnlMaintHistOccursDataCopyObject
    extends CopyObject 
    implements NonFinancialEventsOnlMaintHistOccursData 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default NonFinancialEventsOnlMaintHistOccursDataCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public NonFinancialEventsOnlMaintHistOccursDataCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[2235];
        try {
            setCompanyCode("");
            setPolicyNumber("");
            setAgentId("");
            setAgencyNumber("");
            setHistRecType("");
            setProcessedDte(null);
            setFieldLabel("");
            setOriginatorCode("");
            setStatCompanyCode("");
            setAgentProfile("");
            setHierarchyLevel(new Long(0));
            setStartDte(null);
            setEndDte(null);
            setProcessedTime(new Long(0));
            setEffectiveDte(null);
            setNoteType("");
            setContractTypeCode("");
            setPayeeName("");
            setCommunicationType("");
            setClearinghouseName("");
            setAchievementCode("");
            setSecondaryAccountNumber(new Long(0));
            setAddressType(new Long(0));
            setNameType(new Long(0));
            setDeductionType("");
            setStateCode("");
            setLicenseType("");
            setLloaCode("");
            setAppointmentType("");
            setAloaCode("");
            setCountyCode("");
            setProductTraining("");
            setProductLine("");
            setFinraSeriesCode(new Long(0));
            setGoalType("");
            setGoalLevel("");
            setCoveragePlanCode("");
            setEftPriorityNumber(new Long(0));
            setProductGrouping("");
            setDistributionTblId("");
            setAgentAccountId("");
            setRequestType("");
            setProducerGrpCode("");
            setLvl1AgentRoleCd("");
            setLvl1AgentId("");
            setLvl1AgentPro("");
            setMoreIndicator("");
            setOldData("");
            setNewData("");
            setTimeStamp("");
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
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a NonFinancialEventsOnlMaintHistOccursDataCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public NonFinancialEventsOnlMaintHistOccursDataCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 2235)
            throw new CopyObjectException("Invalid length for NonFinancialEventsOnlMaintHistOccursData copybook, length must be less than 2235 but length is " + copybookData.length);
               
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
		return "CXGDOHST";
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
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isNonFinancialEventsOnlMaintHistOccursDataPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getPolicyNumber().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getAgencyNumber().trim().length() != 0)
            return true;
        if (getHistRecType().trim().length() != 0)
            return true;
        if (getProcessedDte() != null)
            return true;
        if (getFieldLabel().trim().length() != 0)
            return true;
        if (getOriginatorCode().trim().length() != 0)
            return true;
        if (getStatCompanyCode().trim().length() != 0)
            return true;
        if (getAgentProfile().trim().length() != 0)
            return true;
        if (getHierarchyLevel().longValue() != 0)
            return true;
        if (getStartDte() != null)
            return true;
        if (getEndDte() != null)
            return true;
        if (getProcessedTime().longValue() != 0)
            return true;
        if (getEffectiveDte() != null)
            return true;
        if (getNoteType().trim().length() != 0)
            return true;
        if (getContractTypeCode().trim().length() != 0)
            return true;
        if (getPayeeName().trim().length() != 0)
            return true;
        if (getCommunicationType().trim().length() != 0)
            return true;
        if (getClearinghouseName().trim().length() != 0)
            return true;
        if (getAchievementCode().trim().length() != 0)
            return true;
        if (getSecondaryAccountNumber().longValue() != 0)
            return true;
        if (getAddressType().longValue() != 0)
            return true;
        if (getNameType().longValue() != 0)
            return true;
        if (getDeductionType().trim().length() != 0)
            return true;
        if (getStateCode().trim().length() != 0)
            return true;
        if (getLicenseType().trim().length() != 0)
            return true;
        if (getLloaCode().trim().length() != 0)
            return true;
        if (getAppointmentType().trim().length() != 0)
            return true;
        if (getAloaCode().trim().length() != 0)
            return true;
        if (getCountyCode().trim().length() != 0)
            return true;
        if (getProductTraining().trim().length() != 0)
            return true;
        if (getProductLine().trim().length() != 0)
            return true;
        if (getFinraSeriesCode().longValue() != 0)
            return true;
        if (getGoalType().trim().length() != 0)
            return true;
        if (getGoalLevel().trim().length() != 0)
            return true;
        if (getCoveragePlanCode().trim().length() != 0)
            return true;
        if (getEftPriorityNumber().longValue() != 0)
            return true;
        if (getProductGrouping().trim().length() != 0)
            return true;
        if (getDistributionTblId().trim().length() != 0)
            return true;
        if (getAgentAccountId().trim().length() != 0)
            return true;
        if (getRequestType().trim().length() != 0)
            return true;
        if (getProducerGrpCode().trim().length() != 0)
            return true;
        if (getLvl1AgentRoleCd().trim().length() != 0)
            return true;
        if (getLvl1AgentId().trim().length() != 0)
            return true;
        if (getLvl1AgentPro().trim().length() != 0)
            return true;
        if (getMoreIndicator().trim().length() != 0)
            return true;
        if (getOldData().trim().length() != 0)
            return true;
        if (getNewData().trim().length() != 0)
            return true;
        if (getTimeStamp().trim().length() != 0)
            return true;
        return false;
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
     * Get the value of policyNumber.
	 * @return the value of policyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyNumber
     */
    public String getPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(3, 18)).trim();
    }
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 15);
        validateString("policyNumber", 15, value);
        replaceBytes(3, 18, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(18, 28)).trim();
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
        replaceBytes(18, 28, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agencyNumber.
	 * @return the value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyNumber
     */
    public String getAgencyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(28, 34)).trim();
    }
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("agencyNumber", 6, value);
        replaceBytes(28, 34, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of histRecType.
	 * @return the value of histRecType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistRecType
     */
    public String getHistRecType()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(34, 39)).trim();
    }
    	
    /**
     * Set the value of histRecType.
	 * @param value the new value of histRecType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistRecType
     */
    public void setHistRecType(String value)
        throws CopyObjectException
    {
        validateString("histRecType", 5, value);
        replaceBytes(34, 39, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of processedDte.
	 * @return the value of processedDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProcessedDte
     */
    public Date getProcessedDte()
    {
        return getDate(39, 47);
    }
    	
    /**
     * Set the value of processedDte.
	 * @param value the new value of processedDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProcessedDte
     */
    public void setProcessedDte(Date value)
        throws CopyObjectException
    {
        setDate("processedDte", 39, 47, value);
    }
    
    /**
     * Get the value of fieldLabel.
	 * @return the value of fieldLabel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFieldLabel
     */
    public String getFieldLabel()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(47, 52)).trim();
    }
    	
    /**
     * Set the value of fieldLabel.
	 * @param value the new value of fieldLabel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFieldLabel
     */
    public void setFieldLabel(String value)
        throws CopyObjectException
    {
        validateString("fieldLabel", 5, value);
        replaceBytes(47, 52, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of originatorCode.
	 * @return the value of originatorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginatorCode
     */
    public String getOriginatorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(52, 60)).trim();
    }
    	
    /**
     * Set the value of originatorCode.
	 * @param value the new value of originatorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOriginatorCode
     */
    public void setOriginatorCode(String value)
        throws CopyObjectException
    {
        validateString("originatorCode", 8, value);
        replaceBytes(52, 60, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of statCompanyCode.
	 * @return the value of statCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatCompanyCode
     */
    public String getStatCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(60, 63)).trim();
    }
    	
    /**
     * Set the value of statCompanyCode.
	 * @param value the new value of statCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatCompanyCode
     */
    public void setStatCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("statCompanyCode", 3, value);
        replaceBytes(60, 63, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(63, 66)).trim();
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
        replaceBytes(63, 66, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of hierarchyLevel.
	 * @return the value of hierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHierarchyLevel
     */
    public Long getHierarchyLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(66, 68)));
    }
    	
    /**
     * Set the value of hierarchyLevel.
	 * @param value the new value of hierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHierarchyLevel
     */
    public void setHierarchyLevel(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("hierarchyLevel", 2, 0, value);
        replaceBytes(66, 68, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of startDte.
	 * @return the value of startDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStartDte
     */
    public Date getStartDte()
    {
        return getDate(68, 76);
    }
    	
    /**
     * Set the value of startDte.
	 * @param value the new value of startDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStartDte
     */
    public void setStartDte(Date value)
        throws CopyObjectException
    {
        setDate("startDte", 68, 76, value);
    }
    
    /**
     * Get the value of endDte.
	 * @return the value of endDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEndDte
     */
    public Date getEndDte()
    {
        return getDate(76, 84);
    }
    	
    /**
     * Set the value of endDte.
	 * @param value the new value of endDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEndDte
     */
    public void setEndDte(Date value)
        throws CopyObjectException
    {
        setDate("endDte", 76, 84, value);
    }
    
    /**
     * Get the value of processedTime.
	 * @return the value of processedTime.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProcessedTime
     */
    public Long getProcessedTime()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 8, 0, getBytes(84, 92)));
    }
    	
    /**
     * Set the value of processedTime.
	 * @param value the new value of processedTime.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProcessedTime
     */
    public void setProcessedTime(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("processedTime", 8, 0, value);
        replaceBytes(84, 92, convertToHost(Converter.NUMERIC, 8, 0, value.toString()));
    }
    
    /**
     * Get the value of effectiveDte.
	 * @return the value of effectiveDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDte
     */
    public Date getEffectiveDte()
    {
        return getDate(92, 100);
    }
    	
    /**
     * Set the value of effectiveDte.
	 * @param value the new value of effectiveDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEffectiveDte
     */
    public void setEffectiveDte(Date value)
        throws CopyObjectException
    {
        setDate("effectiveDte", 92, 100, value);
    }
    
    /**
     * Get the value of noteType.
	 * @return the value of noteType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNoteType
     */
    public String getNoteType()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(100, 104)).trim();
    }
    	
    /**
     * Set the value of noteType.
	 * @param value the new value of noteType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNoteType
     */
    public void setNoteType(String value)
        throws CopyObjectException
    {
        validateString("noteType", 4, value);
        replaceBytes(100, 104, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of contractTypeCode.
	 * @return the value of contractTypeCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContractTypeCode
     */
    public String getContractTypeCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(104, 110)).trim();
    }
    	
    /**
     * Set the value of contractTypeCode.
	 * @param value the new value of contractTypeCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContractTypeCode
     */
    public void setContractTypeCode(String value)
        throws CopyObjectException
    {
        validateString("contractTypeCode", 6, value);
        replaceBytes(104, 110, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of payeeName.
	 * @return the value of payeeName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayeeName
     */
    public String getPayeeName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(110, 190)).trim();
    }
    	
    /**
     * Set the value of payeeName.
	 * @param value the new value of payeeName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayeeName
     */
    public void setPayeeName(String value)
        throws CopyObjectException
    {
        validateString("payeeName", 80, value);
        replaceBytes(110, 190, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of communicationType.
	 * @return the value of communicationType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommunicationType
     */
    public String getCommunicationType()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(190, 192)).trim();
    }
    	
    /**
     * Set the value of communicationType.
	 * @param value the new value of communicationType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommunicationType
     */
    public void setCommunicationType(String value)
        throws CopyObjectException
    {
        validateString("communicationType", 2, value);
        replaceBytes(190, 192, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of clearinghouseName.
	 * @return the value of clearinghouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClearinghouseName
     */
    public String getClearinghouseName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(192, 222)).trim();
    }
    	
    /**
     * Set the value of clearinghouseName.
	 * @param value the new value of clearinghouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClearinghouseName
     */
    public void setClearinghouseName(String value)
        throws CopyObjectException
    {
        validateString("clearinghouseName", 30, value);
        replaceBytes(192, 222, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of achievementCode.
	 * @return the value of achievementCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAchievementCode
     */
    public String getAchievementCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(222, 224)).trim();
    }
    	
    /**
     * Set the value of achievementCode.
	 * @param value the new value of achievementCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAchievementCode
     */
    public void setAchievementCode(String value)
        throws CopyObjectException
    {
        validateString("achievementCode", 2, value);
        replaceBytes(222, 224, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of secondaryAccountNumber.
	 * @return the value of secondaryAccountNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSecondaryAccountNumber
     */
    public Long getSecondaryAccountNumber()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(224, 226)));
    }
    	
    /**
     * Set the value of secondaryAccountNumber.
	 * @param value the new value of secondaryAccountNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSecondaryAccountNumber
     */
    public void setSecondaryAccountNumber(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("secondaryAccountNumber", 2, 0, value);
        replaceBytes(224, 226, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of addressType.
	 * @return the value of addressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressType
     */
    public Long getAddressType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(226, 228)));
    }
    	
    /**
     * Set the value of addressType.
	 * @param value the new value of addressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressType
     */
    public void setAddressType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("addressType", 2, 0, value);
        replaceBytes(226, 228, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of nameType.
	 * @return the value of nameType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNameType
     */
    public Long getNameType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(228, 230)));
    }
    	
    /**
     * Set the value of nameType.
	 * @param value the new value of nameType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNameType
     */
    public void setNameType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("nameType", 2, 0, value);
        replaceBytes(228, 230, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of deductionType.
	 * @return the value of deductionType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeductionType
     */
    public String getDeductionType()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(230, 232)).trim();
    }
    	
    /**
     * Set the value of deductionType.
	 * @param value the new value of deductionType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeductionType
     */
    public void setDeductionType(String value)
        throws CopyObjectException
    {
        validateString("deductionType", 2, value);
        replaceBytes(230, 232, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(232, 235)).trim();
    }
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStateCode
     */
    public void setStateCode(String value)
        throws CopyObjectException
    {
        validateString("stateCode", 3, value);
        replaceBytes(232, 235, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of licenseType.
	 * @return the value of licenseType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseType
     */
    public String getLicenseType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(235, 236)).trim();
    }
    	
    /**
     * Set the value of licenseType.
	 * @param value the new value of licenseType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicenseType
     */
    public void setLicenseType(String value)
        throws CopyObjectException
    {
        validateString("licenseType", 1, value);
        replaceBytes(235, 236, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of lloaCode.
	 * @return the value of lloaCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLloaCode
     */
    public String getLloaCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(236, 239)).trim();
    }
    	
    /**
     * Set the value of lloaCode.
	 * @param value the new value of lloaCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLloaCode
     */
    public void setLloaCode(String value)
        throws CopyObjectException
    {
        validateString("lloaCode", 3, value);
        replaceBytes(236, 239, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of appointmentType.
	 * @return the value of appointmentType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAppointmentType
     */
    public String getAppointmentType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(239, 240)).trim();
    }
    	
    /**
     * Set the value of appointmentType.
	 * @param value the new value of appointmentType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAppointmentType
     */
    public void setAppointmentType(String value)
        throws CopyObjectException
    {
        validateString("appointmentType", 1, value);
        replaceBytes(239, 240, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of aloaCode.
	 * @return the value of aloaCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAloaCode
     */
    public String getAloaCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(240, 243)).trim();
    }
    	
    /**
     * Set the value of aloaCode.
	 * @param value the new value of aloaCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAloaCode
     */
    public void setAloaCode(String value)
        throws CopyObjectException
    {
        validateString("aloaCode", 3, value);
        replaceBytes(240, 243, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of countyCode.
	 * @return the value of countyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountyCode
     */
    public String getCountyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(243, 249)).trim();
    }
    	
    /**
     * Set the value of countyCode.
	 * @param value the new value of countyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountyCode
     */
    public void setCountyCode(String value)
        throws CopyObjectException
    {
        validateString("countyCode", 6, value);
        replaceBytes(243, 249, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of productTraining.
	 * @return the value of productTraining.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductTraining
     */
    public String getProductTraining()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(249, 255)).trim();
    }
    	
    /**
     * Set the value of productTraining.
	 * @param value the new value of productTraining.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductTraining
     */
    public void setProductTraining(String value)
        throws CopyObjectException
    {
        validateString("productTraining", 6, value);
        replaceBytes(249, 255, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of productLine.
	 * @return the value of productLine.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductLine
     */
    public String getProductLine()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(255, 257)).trim();
    }
    	
    /**
     * Set the value of productLine.
	 * @param value the new value of productLine.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductLine
     */
    public void setProductLine(String value)
        throws CopyObjectException
    {
        validateString("productLine", 2, value);
        replaceBytes(255, 257, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of finraSeriesCode.
	 * @return the value of finraSeriesCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFinraSeriesCode
     */
    public Long getFinraSeriesCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(257, 259)));
    }
    	
    /**
     * Set the value of finraSeriesCode.
	 * @param value the new value of finraSeriesCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFinraSeriesCode
     */
    public void setFinraSeriesCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("finraSeriesCode", 2, 0, value);
        replaceBytes(257, 259, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of goalType.
	 * @return the value of goalType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGoalType
     */
    public String getGoalType()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(259, 269)).trim();
    }
    	
    /**
     * Set the value of goalType.
	 * @param value the new value of goalType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGoalType
     */
    public void setGoalType(String value)
        throws CopyObjectException
    {
        validateString("goalType", 10, value);
        replaceBytes(259, 269, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of goalLevel.
	 * @return the value of goalLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGoalLevel
     */
    public String getGoalLevel()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(269, 271)).trim();
    }
    	
    /**
     * Set the value of goalLevel.
	 * @param value the new value of goalLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGoalLevel
     */
    public void setGoalLevel(String value)
        throws CopyObjectException
    {
        validateString("goalLevel", 2, value);
        replaceBytes(269, 271, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of coveragePlanCode.
	 * @return the value of coveragePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoveragePlanCode
     */
    public String getCoveragePlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(271, 277)).trim();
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
        replaceBytes(271, 277, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of eftPriorityNumber.
	 * @return the value of eftPriorityNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEftPriorityNumber
     */
    public Long getEftPriorityNumber()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(277, 279)));
    }
    	
    /**
     * Set the value of eftPriorityNumber.
	 * @param value the new value of eftPriorityNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEftPriorityNumber
     */
    public void setEftPriorityNumber(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("eftPriorityNumber", 2, 0, value);
        replaceBytes(277, 279, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of productGrouping.
	 * @return the value of productGrouping.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductGrouping
     */
    public String getProductGrouping()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(279, 281)).trim();
    }
    	
    /**
     * Set the value of productGrouping.
	 * @param value the new value of productGrouping.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductGrouping
     */
    public void setProductGrouping(String value)
        throws CopyObjectException
    {
        validateString("productGrouping", 2, value);
        replaceBytes(279, 281, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of distributionTblId.
	 * @return the value of distributionTblId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistributionTblId
     */
    public String getDistributionTblId()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(281, 284)).trim();
    }
    	
    /**
     * Set the value of distributionTblId.
	 * @param value the new value of distributionTblId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistributionTblId
     */
    public void setDistributionTblId(String value)
        throws CopyObjectException
    {
        validateString("distributionTblId", 3, value);
        replaceBytes(281, 284, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentAccountId.
	 * @return the value of agentAccountId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAccountId
     */
    public String getAgentAccountId()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(284, 290)).trim();
    }
    	
    /**
     * Set the value of agentAccountId.
	 * @param value the new value of agentAccountId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAccountId
     */
    public void setAgentAccountId(String value)
        throws CopyObjectException
    {
        validateString("agentAccountId", 6, value);
        replaceBytes(284, 290, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of requestType.
	 * @return the value of requestType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRequestType
     */
    public String getRequestType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(290, 291)).trim();
    }
    	
    /**
     * Set the value of requestType.
	 * @param value the new value of requestType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRequestType
     */
    public void setRequestType(String value)
        throws CopyObjectException
    {
        validateString("requestType", 1, value);
        replaceBytes(290, 291, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of producerGrpCode.
	 * @return the value of producerGrpCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerGrpCode
     */
    public String getProducerGrpCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(291, 293)).trim();
    }
    	
    /**
     * Set the value of producerGrpCode.
	 * @param value the new value of producerGrpCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProducerGrpCode
     */
    public void setProducerGrpCode(String value)
        throws CopyObjectException
    {
        validateString("producerGrpCode", 2, value);
        replaceBytes(291, 293, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of lvl1AgentRoleCd.
	 * @return the value of lvl1AgentRoleCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLvl1AgentRoleCd
     */
    public String getLvl1AgentRoleCd()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(293, 295)).trim();
    }
    	
    /**
     * Set the value of lvl1AgentRoleCd.
	 * @param value the new value of lvl1AgentRoleCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLvl1AgentRoleCd
     */
    public void setLvl1AgentRoleCd(String value)
        throws CopyObjectException
    {
        validateString("lvl1AgentRoleCd", 2, value);
        replaceBytes(293, 295, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of lvl1AgentId.
	 * @return the value of lvl1AgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLvl1AgentId
     */
    public String getLvl1AgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(295, 305)).trim();
    }
    	
    /**
     * Set the value of lvl1AgentId.
	 * @param value the new value of lvl1AgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLvl1AgentId
     */
    public void setLvl1AgentId(String value)
        throws CopyObjectException
    {
        validateString("lvl1AgentId", 10, value);
        replaceBytes(295, 305, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of lvl1AgentPro.
	 * @return the value of lvl1AgentPro.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLvl1AgentPro
     */
    public String getLvl1AgentPro()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(305, 308)).trim();
    }
    	
    /**
     * Set the value of lvl1AgentPro.
	 * @param value the new value of lvl1AgentPro.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLvl1AgentPro
     */
    public void setLvl1AgentPro(String value)
        throws CopyObjectException
    {
        validateString("lvl1AgentPro", 3, value);
        replaceBytes(305, 308, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of moreIndicator.
	 * @return the value of moreIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMoreIndicator
     */
    public String getMoreIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(308, 309)).trim();
    }
    	
    /**
     * Set the value of moreIndicator.
	 * @param value the new value of moreIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMoreIndicator
     */
    public void setMoreIndicator(String value)
        throws CopyObjectException
    {
        validateString("moreIndicator", 1, value);
        replaceBytes(308, 309, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of oldData.
	 * @return the value of oldData.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldData
     */
    public String getOldData()
    {
        return convertFromHost(Converter.ALPHANUM, 950, 0, getBytes(309, 1259)).trim();
    }
    	
    /**
     * Set the value of oldData.
	 * @param value the new value of oldData.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldData
     */
    public void setOldData(String value)
        throws CopyObjectException
    {
        validateString("oldData", 950, value);
        replaceBytes(309, 1259, convertToHost(Converter.ALPHANUM, 950, 0, value));
    }
    
    /**
     * Get the value of newData.
	 * @return the value of newData.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewData
     */
    public String getNewData()
    {
        return convertFromHost(Converter.ALPHANUM, 950, 0, getBytes(1259, 2209)).trim();
    }
    	
    /**
     * Set the value of newData.
	 * @param value the new value of newData.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewData
     */
    public void setNewData(String value)
        throws CopyObjectException
    {
        validateString("newData", 950, value);
        replaceBytes(1259, 2209, convertToHost(Converter.ALPHANUM, 950, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(2209, 2235)).trim();
    }
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value)
        throws CopyObjectException
    {
        validateString("timeStamp", 26, value);
        replaceBytes(2209, 2235, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();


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
        addDetail(prefix, "PolicyNumber", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgencyNumber", detailList);
        addDetail(prefix, "HistRecType", detailList);
        addDetail(prefix, "ProcessedDte", detailList);
        addDetail(prefix, "FieldLabel", detailList);
        addDetail(prefix, "OriginatorCode", detailList);
        addDetail(prefix, "StatCompanyCode", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "HierarchyLevel", detailList);
        addDetail(prefix, "StartDte", detailList);
        addDetail(prefix, "EndDte", detailList);
        addDetail(prefix, "ProcessedTime", detailList);
        addDetail(prefix, "EffectiveDte", detailList);
        addDetail(prefix, "NoteType", detailList);
        addDetail(prefix, "ContractTypeCode", detailList);
        addDetail(prefix, "PayeeName", detailList);
        addDetail(prefix, "CommunicationType", detailList);
        addDetail(prefix, "ClearinghouseName", detailList);
        addDetail(prefix, "AchievementCode", detailList);
        addDetail(prefix, "SecondaryAccountNumber", detailList);
        addDetail(prefix, "AddressType", detailList);
        addDetail(prefix, "NameType", detailList);
        addDetail(prefix, "DeductionType", detailList);
        addDetail(prefix, "StateCode", detailList);
        addDetail(prefix, "LicenseType", detailList);
        addDetail(prefix, "LloaCode", detailList);
        addDetail(prefix, "AppointmentType", detailList);
        addDetail(prefix, "AloaCode", detailList);
        addDetail(prefix, "CountyCode", detailList);
        addDetail(prefix, "ProductTraining", detailList);
        addDetail(prefix, "ProductLine", detailList);
        addDetail(prefix, "FinraSeriesCode", detailList);
        addDetail(prefix, "GoalType", detailList);
        addDetail(prefix, "GoalLevel", detailList);
        addDetail(prefix, "CoveragePlanCode", detailList);
        addDetail(prefix, "EftPriorityNumber", detailList);
        addDetail(prefix, "ProductGrouping", detailList);
        addDetail(prefix, "DistributionTblId", detailList);
        addDetail(prefix, "AgentAccountId", detailList);
        addDetail(prefix, "RequestType", detailList);
        addDetail(prefix, "ProducerGrpCode", detailList);
        addDetail(prefix, "Lvl1AgentRoleCd", detailList);
        addDetail(prefix, "Lvl1AgentId", detailList);
        addDetail(prefix, "Lvl1AgentPro", detailList);
        addDetail(prefix, "MoreIndicator", detailList);
        addDetail(prefix, "OldData", detailList);
        addDetail(prefix, "NewData", detailList);
        addDetail(prefix, "TimeStamp", detailList);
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
        builder.append("PolicyNumber", getPolicyNumber());
        builder.append("AgentId", getAgentId());
        builder.append("AgencyNumber", getAgencyNumber());
        builder.append("HistRecType", getHistRecType());
        builder.append("ProcessedDte", getProcessedDte());
        builder.append("FieldLabel", getFieldLabel());
        builder.append("OriginatorCode", getOriginatorCode());
        builder.append("StatCompanyCode", getStatCompanyCode());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("HierarchyLevel", getHierarchyLevel());
        builder.append("StartDte", getStartDte());
        builder.append("EndDte", getEndDte());
        builder.append("ProcessedTime", getProcessedTime());
        builder.append("EffectiveDte", getEffectiveDte());
        builder.append("NoteType", getNoteType());
        builder.append("ContractTypeCode", getContractTypeCode());
        builder.append("PayeeName", getPayeeName());
        builder.append("CommunicationType", getCommunicationType());
        builder.append("ClearinghouseName", getClearinghouseName());
        builder.append("AchievementCode", getAchievementCode());
        builder.append("SecondaryAccountNumber", getSecondaryAccountNumber());
        builder.append("AddressType", getAddressType());
        builder.append("NameType", getNameType());
        builder.append("DeductionType", getDeductionType());
        builder.append("StateCode", getStateCode());
        builder.append("LicenseType", getLicenseType());
        builder.append("LloaCode", getLloaCode());
        builder.append("AppointmentType", getAppointmentType());
        builder.append("AloaCode", getAloaCode());
        builder.append("CountyCode", getCountyCode());
        builder.append("ProductTraining", getProductTraining());
        builder.append("ProductLine", getProductLine());
        builder.append("FinraSeriesCode", getFinraSeriesCode());
        builder.append("GoalType", getGoalType());
        builder.append("GoalLevel", getGoalLevel());
        builder.append("CoveragePlanCode", getCoveragePlanCode());
        builder.append("EftPriorityNumber", getEftPriorityNumber());
        builder.append("ProductGrouping", getProductGrouping());
        builder.append("DistributionTblId", getDistributionTblId());
        builder.append("AgentAccountId", getAgentAccountId());
        builder.append("RequestType", getRequestType());
        builder.append("ProducerGrpCode", getProducerGrpCode());
        builder.append("Lvl1AgentRoleCd", getLvl1AgentRoleCd());
        builder.append("Lvl1AgentId", getLvl1AgentId());
        builder.append("Lvl1AgentPro", getLvl1AgentPro());
        builder.append("MoreIndicator", getMoreIndicator());
        builder.append("OldData", getOldData());
        builder.append("NewData", getNewData());
        builder.append("TimeStamp", getTimeStamp());
        return builder.toString();
	}
}
