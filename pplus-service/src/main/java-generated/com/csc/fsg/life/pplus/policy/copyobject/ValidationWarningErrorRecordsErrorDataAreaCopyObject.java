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

import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecordsErrorDataArea;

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
 *  Copy Object class that represents copybook CXGDOERR.
 */
public class ValidationWarningErrorRecordsErrorDataAreaCopyObject
    extends CopyObject 
    implements ValidationWarningErrorRecordsErrorDataArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ValidationWarningErrorRecordsErrorDataAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ValidationWarningErrorRecordsErrorDataAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[117];
        try {
            setCompanyCode("");
            setPolicyNumber("");
            setProducerGroup("");
            setLevel1AgentRoleCd("");
            setLevel1AgentId("");
            setLevel1AgentProfile("");
            setAgentId("");
            setAgentProfile("");
            setHierarchyLevel(new Long(0));
            setStateCode("");
            setValidationDate(null);
            setLicenseLoa("");
            setApptLoa("");
            setCountyCode("");
            setFinraSeriesCode("");
            setProductTraining("");
            setErrorCode("");
            setErrorDescription("");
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
            setLevel1AgentRoleCd(getDefaultString("level1AgentRoleCd", ValidationWarningErrorRecordsErrorDataArea.class));
            setStateCode(getDefaultString("stateCode", ValidationWarningErrorRecordsErrorDataArea.class));
            setLicenseLoa(getDefaultString("licenseLoa", ValidationWarningErrorRecordsErrorDataArea.class));
            setApptLoa(getDefaultString("apptLoa", ValidationWarningErrorRecordsErrorDataArea.class));
            setCountyCode(getDefaultString("countyCode", ValidationWarningErrorRecordsErrorDataArea.class));
            setFinraSeriesCode(getDefaultString("finraSeriesCode", ValidationWarningErrorRecordsErrorDataArea.class));
            setProductTraining(getDefaultString("productTraining", ValidationWarningErrorRecordsErrorDataArea.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a ValidationWarningErrorRecordsErrorDataAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ValidationWarningErrorRecordsErrorDataAreaCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 117)
            throw new CopyObjectException("Invalid length for ValidationWarningErrorRecordsErrorDataArea copybook, length must be less than 117 but length is " + copybookData.length);
               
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
		return "CXGDOERR";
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
    public boolean isValidationWarningErrorRecordsErrorDataAreaPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getPolicyNumber().trim().length() != 0)
            return true;
        if (getProducerGroup().trim().length() != 0)
            return true;
        if (getLevel1AgentRoleCd().trim().length() != 0)
            return true;
        if (getLevel1AgentId().trim().length() != 0)
            return true;
        if (getLevel1AgentProfile().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getAgentProfile().trim().length() != 0)
            return true;
        if (getHierarchyLevel().longValue() != 0)
            return true;
        if (getStateCode().trim().length() != 0)
            return true;
        if (getValidationDate() != null)
            return true;
        if (getLicenseLoa().trim().length() != 0)
            return true;
        if (getApptLoa().trim().length() != 0)
            return true;
        if (getCountyCode().trim().length() != 0)
            return true;
        if (getFinraSeriesCode().trim().length() != 0)
            return true;
        if (getProductTraining().trim().length() != 0)
            return true;
        if (getErrorCode().trim().length() != 0)
            return true;
        if (getErrorDescription().trim().length() != 0)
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
     * Get the value of producerGroup.
	 * @return the value of producerGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerGroup
     */
    public String getProducerGroup()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(18, 20)).trim();
    }
    	
    /**
     * Set the value of producerGroup.
	 * @param value the new value of producerGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProducerGroup
     */
    public void setProducerGroup(String value)
        throws CopyObjectException
    {
        validateString("producerGroup", 2, value);
        replaceBytes(18, 20, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of level1AgentRoleCd.
	 * @return the value of level1AgentRoleCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentRoleCd
     */
    public String getLevel1AgentRoleCd()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(20, 22)).trim();
    }
    	
    /**
     * Set the value of level1AgentRoleCd.
	 * @param value the new value of level1AgentRoleCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1AgentRoleCd
     */
    public void setLevel1AgentRoleCd(String value)
        throws CopyObjectException
    {
        validateString("level1AgentRoleCd", 2, value);
        replaceBytes(20, 22, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of level1AgentId.
	 * @return the value of level1AgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentId
     */
    public String getLevel1AgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(22, 32)).trim();
    }
    	
    /**
     * Set the value of level1AgentId.
	 * @param value the new value of level1AgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1AgentId
     */
    public void setLevel1AgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("level1AgentId", 10, value);
        replaceBytes(22, 32, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of level1AgentProfile.
	 * @return the value of level1AgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentProfile
     */
    public String getLevel1AgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(32, 35)).trim();
    }
    	
    /**
     * Set the value of level1AgentProfile.
	 * @param value the new value of level1AgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1AgentProfile
     */
    public void setLevel1AgentProfile(String value)
        throws CopyObjectException
    {
        validateString("level1AgentProfile", 3, value);
        replaceBytes(32, 35, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(35, 45)).trim();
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
        replaceBytes(35, 45, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(45, 48)).trim();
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
        replaceBytes(45, 48, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of hierarchyLevel.
	 * @return the value of hierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHierarchyLevel
     */
    public Long getHierarchyLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(48, 50)));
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
        replaceBytes(48, 50, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(50, 53)).trim();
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
        replaceBytes(50, 53, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of validationDate.
	 * @return the value of validationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setValidationDate
     */
    public Date getValidationDate()
    {
        return getDate(53, 61);
    }
    	
    /**
     * Set the value of validationDate.
	 * @param value the new value of validationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getValidationDate
     */
    public void setValidationDate(Date value)
        throws CopyObjectException
    {
        setDate("validationDate", 53, 61, value);
    }
    
    /**
     * Get the value of licenseLoa.
	 * @return the value of licenseLoa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseLoa
     */
    public String getLicenseLoa()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(61, 64)).trim();
    }
    	
    /**
     * Set the value of licenseLoa.
	 * @param value the new value of licenseLoa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicenseLoa
     */
    public void setLicenseLoa(String value)
        throws CopyObjectException
    {
        validateString("licenseLoa", 3, value);
        replaceBytes(61, 64, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of apptLoa.
	 * @return the value of apptLoa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setApptLoa
     */
    public String getApptLoa()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(64, 67)).trim();
    }
    	
    /**
     * Set the value of apptLoa.
	 * @param value the new value of apptLoa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getApptLoa
     */
    public void setApptLoa(String value)
        throws CopyObjectException
    {
        validateString("apptLoa", 3, value);
        replaceBytes(64, 67, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of countyCode.
	 * @return the value of countyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountyCode
     */
    public String getCountyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(67, 73)).trim();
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
        replaceBytes(67, 73, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of finraSeriesCode.
	 * @return the value of finraSeriesCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFinraSeriesCode
     */
    public String getFinraSeriesCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(73, 75)).trim();
    }
    	
    /**
     * Set the value of finraSeriesCode.
	 * @param value the new value of finraSeriesCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFinraSeriesCode
     */
    public void setFinraSeriesCode(String value)
        throws CopyObjectException
    {
        validateString("finraSeriesCode", 2, value);
        replaceBytes(73, 75, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of productTraining.
	 * @return the value of productTraining.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductTraining
     */
    public String getProductTraining()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(75, 81)).trim();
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
        replaceBytes(75, 81, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of errorCode.
	 * @return the value of errorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorCode
     */
    public String getErrorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(81, 85)).trim();
    }
    	
    /**
     * Set the value of errorCode.
	 * @param value the new value of errorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrorCode
     */
    public void setErrorCode(String value)
        throws CopyObjectException
    {
        validateString("errorCode", 4, value);
        replaceBytes(81, 85, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of errorDescription.
	 * @return the value of errorDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorDescription
     */
    public String getErrorDescription()
    {
        return convertFromHost(Converter.ALPHANUM, 32, 0, getBytes(85, 117)).trim();
    }
    	
    /**
     * Set the value of errorDescription.
	 * @param value the new value of errorDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrorDescription
     */
    public void setErrorDescription(String value)
        throws CopyObjectException
    {
        validateString("errorDescription", 32, value);
        replaceBytes(85, 117, convertToHost(Converter.ALPHANUM, 32, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("level1AgentRoleCd", getLevel1AgentRoleCd(), e);
		validateField("stateCode", getStateCode(), e);
		validateField("licenseLoa", getLicenseLoa(), e);
		validateField("apptLoa", getApptLoa(), e);
		validateField("countyCode", getCountyCode(), e);
		validateField("finraSeriesCode", getFinraSeriesCode(), e);
		validateField("productTraining", getProductTraining(), e);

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
        addDetail(prefix, "ProducerGroup", detailList);
        addDetail(prefix, "Level1AgentRoleCd", detailList);
        addDetail(prefix, "Level1AgentId", detailList);
        addDetail(prefix, "Level1AgentProfile", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "HierarchyLevel", detailList);
        addDetail(prefix, "StateCode", detailList);
        addDetail(prefix, "ValidationDate", detailList);
        addDetail(prefix, "LicenseLoa", detailList);
        addDetail(prefix, "ApptLoa", detailList);
        addDetail(prefix, "CountyCode", detailList);
        addDetail(prefix, "FinraSeriesCode", detailList);
        addDetail(prefix, "ProductTraining", detailList);
        addDetail(prefix, "ErrorCode", detailList);
        addDetail(prefix, "ErrorDescription", detailList);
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
        builder.append("ProducerGroup", getProducerGroup());
        builder.append("Level1AgentRoleCd", getLevel1AgentRoleCd());
        builder.append("Level1AgentId", getLevel1AgentId());
        builder.append("Level1AgentProfile", getLevel1AgentProfile());
        builder.append("AgentId", getAgentId());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("HierarchyLevel", getHierarchyLevel());
        builder.append("StateCode", getStateCode());
        builder.append("ValidationDate", getValidationDate());
        builder.append("LicenseLoa", getLicenseLoa());
        builder.append("ApptLoa", getApptLoa());
        builder.append("CountyCode", getCountyCode());
        builder.append("FinraSeriesCode", getFinraSeriesCode());
        builder.append("ProductTraining", getProductTraining());
        builder.append("ErrorCode", getErrorCode());
        builder.append("ErrorDescription", getErrorDescription());
        return builder.toString();
	}
}
