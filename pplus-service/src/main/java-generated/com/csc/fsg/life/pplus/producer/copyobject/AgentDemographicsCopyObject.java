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

import com.csc.fsg.life.pplus.producer.bo.AgentDemographics;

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
 *  Copy Object class that represents copybook CXGDODEM.
 */
public class AgentDemographicsCopyObject
    extends CopyObject 
    implements AgentDemographics 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentDemographicsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentDemographicsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[831];
        try {
            setWsCompanyCode("");
            setWsAgentId("");
            setWsFirstName("");
            setWsLastName("");
            setWsMiddleName("");
            setWsNamePrefix("");
            setWsNameSuffix("");
            setWsCorporateName("");
            setWsSexCode("");
            setWsAddressType(new Long(0));
            setWsReferAddressId("");
            setWsCompName("");
            setWsAddressLine1("");
            setWsAddressLine2("");
            setWsAddressLine3("");
            setWsAddressLine4("");
            setWsAddressLine5("");
            setWsZipPostalCode("");
            setWsCountryCode("");
            setWsEffectiveDate(null);
            setWsAgentStatus("");
            setWsPhoneType("");
            setWsPhoneNumber("");
            setWsEmailAddress("");
            setWsRoleCode("");
            setWsAgencyNumber("");
            setWsAgencyName("");
            setWsAgcyAddressLine1("");
            setWsAgcyAddressLine2("");
            setWsAgcyAddressLine3("");
            setWsAgcyAddressLine4("");
            setWsAgcyAddressLine5("");
            setWsAgcyZipPostalCode("");
            setWsAgcyCountryCode("");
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
	 * Create a AgentDemographicsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentDemographicsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 831)
            throw new CopyObjectException("Invalid length for AgentDemographics copybook, length must be less than 831 but length is " + copybookData.length);
               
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
		return "CXGDODEM";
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
     * Get the value of wsCompanyCode.
	 * @return the value of wsCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsCompanyCode
     */
    public String getWsCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of wsCompanyCode.
	 * @param value the new value of wsCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsCompanyCode
     */
    public void setWsCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("wsCompanyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of wsAgentId.
	 * @return the value of wsAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAgentId
     */
    public String getWsAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of wsAgentId.
	 * @param value the new value of wsAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAgentId
     */
    public void setWsAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("wsAgentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of wsFirstName.
	 * @return the value of wsFirstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsFirstName
     */
    public String getWsFirstName()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(13, 38)).trim();
    }
    	
    /**
     * Set the value of wsFirstName.
	 * @param value the new value of wsFirstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsFirstName
     */
    public void setWsFirstName(String value)
        throws CopyObjectException
    {
        validateString("wsFirstName", 25, value);
        replaceBytes(13, 38, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of wsLastName.
	 * @return the value of wsLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsLastName
     */
    public String getWsLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(38, 73)).trim();
    }
    	
    /**
     * Set the value of wsLastName.
	 * @param value the new value of wsLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsLastName
     */
    public void setWsLastName(String value)
        throws CopyObjectException
    {
        validateString("wsLastName", 35, value);
        replaceBytes(38, 73, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of wsMiddleName.
	 * @return the value of wsMiddleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsMiddleName
     */
    public String getWsMiddleName()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(73, 98)).trim();
    }
    	
    /**
     * Set the value of wsMiddleName.
	 * @param value the new value of wsMiddleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsMiddleName
     */
    public void setWsMiddleName(String value)
        throws CopyObjectException
    {
        validateString("wsMiddleName", 25, value);
        replaceBytes(73, 98, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of wsNamePrefix.
	 * @return the value of wsNamePrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsNamePrefix
     */
    public String getWsNamePrefix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(98, 108)).trim();
    }
    	
    /**
     * Set the value of wsNamePrefix.
	 * @param value the new value of wsNamePrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsNamePrefix
     */
    public void setWsNamePrefix(String value)
        throws CopyObjectException
    {
        validateString("wsNamePrefix", 10, value);
        replaceBytes(98, 108, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of wsNameSuffix.
	 * @return the value of wsNameSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsNameSuffix
     */
    public String getWsNameSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(108, 118)).trim();
    }
    	
    /**
     * Set the value of wsNameSuffix.
	 * @param value the new value of wsNameSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsNameSuffix
     */
    public void setWsNameSuffix(String value)
        throws CopyObjectException
    {
        validateString("wsNameSuffix", 10, value);
        replaceBytes(108, 118, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of wsCorporateName.
	 * @return the value of wsCorporateName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsCorporateName
     */
    public String getWsCorporateName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(118, 198)).trim();
    }
    	
    /**
     * Set the value of wsCorporateName.
	 * @param value the new value of wsCorporateName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsCorporateName
     */
    public void setWsCorporateName(String value)
        throws CopyObjectException
    {
        validateString("wsCorporateName", 80, value);
        replaceBytes(118, 198, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of wsSexCode.
	 * @return the value of wsSexCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsSexCode
     */
    public String getWsSexCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(198, 199)).trim();
    }
    	
    /**
     * Set the value of wsSexCode.
	 * @param value the new value of wsSexCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsSexCode
     */
    public void setWsSexCode(String value)
        throws CopyObjectException
    {
        validateString("wsSexCode", 1, value);
        replaceBytes(198, 199, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of wsAddressType.
	 * @return the value of wsAddressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAddressType
     */
    public Long getWsAddressType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 4, 0, getBytes(199, 203)));
    }
    	
    /**
     * Set the value of wsAddressType.
	 * @param value the new value of wsAddressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAddressType
     */
    public void setWsAddressType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("wsAddressType", 4, 0, value);
        replaceBytes(199, 203, convertToHost(Converter.NUMERIC, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of wsReferAddressId.
	 * @return the value of wsReferAddressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsReferAddressId
     */
    public String getWsReferAddressId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(203, 213)).trim();
    }
    	
    /**
     * Set the value of wsReferAddressId.
	 * @param value the new value of wsReferAddressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsReferAddressId
     */
    public void setWsReferAddressId(String value)
        throws CopyObjectException
    {
        validateString("wsReferAddressId", 10, value);
        replaceBytes(203, 213, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of wsCompName.
	 * @return the value of wsCompName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsCompName
     */
    public String getWsCompName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(213, 248)).trim();
    }
    	
    /**
     * Set the value of wsCompName.
	 * @param value the new value of wsCompName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsCompName
     */
    public void setWsCompName(String value)
        throws CopyObjectException
    {
        validateString("wsCompName", 35, value);
        replaceBytes(213, 248, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of wsAddressLine1.
	 * @return the value of wsAddressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAddressLine1
     */
    public String getWsAddressLine1()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(248, 283)).trim();
    }
    	
    /**
     * Set the value of wsAddressLine1.
	 * @param value the new value of wsAddressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAddressLine1
     */
    public void setWsAddressLine1(String value)
        throws CopyObjectException
    {
        validateString("wsAddressLine1", 35, value);
        replaceBytes(248, 283, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of wsAddressLine2.
	 * @return the value of wsAddressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAddressLine2
     */
    public String getWsAddressLine2()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(283, 318)).trim();
    }
    	
    /**
     * Set the value of wsAddressLine2.
	 * @param value the new value of wsAddressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAddressLine2
     */
    public void setWsAddressLine2(String value)
        throws CopyObjectException
    {
        validateString("wsAddressLine2", 35, value);
        replaceBytes(283, 318, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of wsAddressLine3.
	 * @return the value of wsAddressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAddressLine3
     */
    public String getWsAddressLine3()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(318, 353)).trim();
    }
    	
    /**
     * Set the value of wsAddressLine3.
	 * @param value the new value of wsAddressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAddressLine3
     */
    public void setWsAddressLine3(String value)
        throws CopyObjectException
    {
        validateString("wsAddressLine3", 35, value);
        replaceBytes(318, 353, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of wsAddressLine4.
	 * @return the value of wsAddressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAddressLine4
     */
    public String getWsAddressLine4()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(353, 388)).trim();
    }
    	
    /**
     * Set the value of wsAddressLine4.
	 * @param value the new value of wsAddressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAddressLine4
     */
    public void setWsAddressLine4(String value)
        throws CopyObjectException
    {
        validateString("wsAddressLine4", 35, value);
        replaceBytes(353, 388, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of wsAddressLine5.
	 * @return the value of wsAddressLine5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAddressLine5
     */
    public String getWsAddressLine5()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(388, 423)).trim();
    }
    	
    /**
     * Set the value of wsAddressLine5.
	 * @param value the new value of wsAddressLine5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAddressLine5
     */
    public void setWsAddressLine5(String value)
        throws CopyObjectException
    {
        validateString("wsAddressLine5", 35, value);
        replaceBytes(388, 423, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of wsCityAddress.
	 * @return the value of wsCityAddress.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsCityAddress
     */
    public String getWsCityAddress()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(388, 418)).trim();
    }
    	
    /**
     * Set the value of wsCityAddress.
	 * @param value the new value of wsCityAddress.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsCityAddress
     */
    public void setWsCityAddress(String value)
        throws CopyObjectException
    {
        validateString("wsCityAddress", 30, value);
        replaceBytes(388, 418, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of wsStateAddress.
	 * @return the value of wsStateAddress.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsStateAddress
     */
    public String getWsStateAddress()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(418, 423)).trim();
    }
    	
    /**
     * Set the value of wsStateAddress.
	 * @param value the new value of wsStateAddress.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsStateAddress
     */
    public void setWsStateAddress(String value)
        throws CopyObjectException
    {
        validateString("wsStateAddress", 5, value);
        replaceBytes(418, 423, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of wsZipPostalCode.
	 * @return the value of wsZipPostalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsZipPostalCode
     */
    public String getWsZipPostalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(423, 438)).trim();
    }
    	
    /**
     * Set the value of wsZipPostalCode.
	 * @param value the new value of wsZipPostalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsZipPostalCode
     */
    public void setWsZipPostalCode(String value)
        throws CopyObjectException
    {
        validateString("wsZipPostalCode", 15, value);
        replaceBytes(423, 438, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of wsCountryCode.
	 * @return the value of wsCountryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsCountryCode
     */
    public String getWsCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(438, 440)).trim();
    }
    	
    /**
     * Set the value of wsCountryCode.
	 * @param value the new value of wsCountryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsCountryCode
     */
    public void setWsCountryCode(String value)
        throws CopyObjectException
    {
        validateString("wsCountryCode", 2, value);
        replaceBytes(438, 440, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of wsEffectiveDate.
	 * @return the value of wsEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsEffectiveDate
     */
    public Date getWsEffectiveDate()
    {
        return getDate(440, 448);
    }
    	
    /**
     * Set the value of wsEffectiveDate.
	 * @param value the new value of wsEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsEffectiveDate
     */
    public void setWsEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("wsEffectiveDate", 440, 448, value);
    }
    
    /**
     * Get the value of wsAgentStatus.
	 * @return the value of wsAgentStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAgentStatus
     */
    public String getWsAgentStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(448, 449)).trim();
    }
    	
    /**
     * Set the value of wsAgentStatus.
	 * @param value the new value of wsAgentStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAgentStatus
     */
    public void setWsAgentStatus(String value)
        throws CopyObjectException
    {
        validateString("wsAgentStatus", 1, value);
        replaceBytes(448, 449, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of wsPhoneType.
	 * @return the value of wsPhoneType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsPhoneType
     */
    public String getWsPhoneType()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(449, 451)).trim();
    }
    	
    /**
     * Set the value of wsPhoneType.
	 * @param value the new value of wsPhoneType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsPhoneType
     */
    public void setWsPhoneType(String value)
        throws CopyObjectException
    {
        validateString("wsPhoneType", 2, value);
        replaceBytes(449, 451, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of wsPhoneNumber.
	 * @return the value of wsPhoneNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsPhoneNumber
     */
    public String getWsPhoneNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(451, 501)).trim();
    }
    	
    /**
     * Set the value of wsPhoneNumber.
	 * @param value the new value of wsPhoneNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsPhoneNumber
     */
    public void setWsPhoneNumber(String value)
        throws CopyObjectException
    {
        validateString("wsPhoneNumber", 50, value);
        replaceBytes(451, 501, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
     * Get the value of wsEmailAddress.
	 * @return the value of wsEmailAddress.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsEmailAddress
     */
    public String getWsEmailAddress()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(501, 551)).trim();
    }
    	
    /**
     * Set the value of wsEmailAddress.
	 * @param value the new value of wsEmailAddress.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsEmailAddress
     */
    public void setWsEmailAddress(String value)
        throws CopyObjectException
    {
        validateString("wsEmailAddress", 50, value);
        replaceBytes(501, 551, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
     * Get the value of wsRoleCode.
	 * @return the value of wsRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsRoleCode
     */
    public String getWsRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(551, 553)).trim();
    }
    	
    /**
     * Set the value of wsRoleCode.
	 * @param value the new value of wsRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsRoleCode
     */
    public void setWsRoleCode(String value)
        throws CopyObjectException
    {
        validateString("wsRoleCode", 2, value);
        replaceBytes(551, 553, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of wsAgencyNumber.
	 * @return the value of wsAgencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAgencyNumber
     */
    public String getWsAgencyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(553, 559)).trim();
    }
    	
    /**
     * Set the value of wsAgencyNumber.
	 * @param value the new value of wsAgencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAgencyNumber
     */
    public void setWsAgencyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("wsAgencyNumber", 6, value);
        replaceBytes(553, 559, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of wsAgencyName.
	 * @return the value of wsAgencyName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAgencyName
     */
    public String getWsAgencyName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(559, 639)).trim();
    }
    	
    /**
     * Set the value of wsAgencyName.
	 * @param value the new value of wsAgencyName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAgencyName
     */
    public void setWsAgencyName(String value)
        throws CopyObjectException
    {
        validateString("wsAgencyName", 80, value);
        replaceBytes(559, 639, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of wsAgcyAddressLine1.
	 * @return the value of wsAgcyAddressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAgcyAddressLine1
     */
    public String getWsAgcyAddressLine1()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(639, 674)).trim();
    }
    	
    /**
     * Set the value of wsAgcyAddressLine1.
	 * @param value the new value of wsAgcyAddressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAgcyAddressLine1
     */
    public void setWsAgcyAddressLine1(String value)
        throws CopyObjectException
    {
        validateString("wsAgcyAddressLine1", 35, value);
        replaceBytes(639, 674, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of wsAgcyAddressLine2.
	 * @return the value of wsAgcyAddressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAgcyAddressLine2
     */
    public String getWsAgcyAddressLine2()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(674, 709)).trim();
    }
    	
    /**
     * Set the value of wsAgcyAddressLine2.
	 * @param value the new value of wsAgcyAddressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAgcyAddressLine2
     */
    public void setWsAgcyAddressLine2(String value)
        throws CopyObjectException
    {
        validateString("wsAgcyAddressLine2", 35, value);
        replaceBytes(674, 709, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of wsAgcyAddressLine3.
	 * @return the value of wsAgcyAddressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAgcyAddressLine3
     */
    public String getWsAgcyAddressLine3()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(709, 744)).trim();
    }
    	
    /**
     * Set the value of wsAgcyAddressLine3.
	 * @param value the new value of wsAgcyAddressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAgcyAddressLine3
     */
    public void setWsAgcyAddressLine3(String value)
        throws CopyObjectException
    {
        validateString("wsAgcyAddressLine3", 35, value);
        replaceBytes(709, 744, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of wsAgcyAddressLine4.
	 * @return the value of wsAgcyAddressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAgcyAddressLine4
     */
    public String getWsAgcyAddressLine4()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(744, 779)).trim();
    }
    	
    /**
     * Set the value of wsAgcyAddressLine4.
	 * @param value the new value of wsAgcyAddressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAgcyAddressLine4
     */
    public void setWsAgcyAddressLine4(String value)
        throws CopyObjectException
    {
        validateString("wsAgcyAddressLine4", 35, value);
        replaceBytes(744, 779, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of wsAgcyAddressLine5.
	 * @return the value of wsAgcyAddressLine5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAgcyAddressLine5
     */
    public String getWsAgcyAddressLine5()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(779, 814)).trim();
    }
    	
    /**
     * Set the value of wsAgcyAddressLine5.
	 * @param value the new value of wsAgcyAddressLine5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAgcyAddressLine5
     */
    public void setWsAgcyAddressLine5(String value)
        throws CopyObjectException
    {
        validateString("wsAgcyAddressLine5", 35, value);
        replaceBytes(779, 814, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of wsAgcyCityCode.
	 * @return the value of wsAgcyCityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAgcyCityCode
     */
    public String getWsAgcyCityCode()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(779, 809)).trim();
    }
    	
    /**
     * Set the value of wsAgcyCityCode.
	 * @param value the new value of wsAgcyCityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAgcyCityCode
     */
    public void setWsAgcyCityCode(String value)
        throws CopyObjectException
    {
        validateString("wsAgcyCityCode", 30, value);
        replaceBytes(779, 809, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of wsAgcyStateCode.
	 * @return the value of wsAgcyStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAgcyStateCode
     */
    public String getWsAgcyStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(809, 812)).trim();
    }
    	
    /**
     * Set the value of wsAgcyStateCode.
	 * @param value the new value of wsAgcyStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAgcyStateCode
     */
    public void setWsAgcyStateCode(String value)
        throws CopyObjectException
    {
        validateString("wsAgcyStateCode", 3, value);
        replaceBytes(809, 812, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of wsAgcyZipPostalCode.
	 * @return the value of wsAgcyZipPostalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAgcyZipPostalCode
     */
    public String getWsAgcyZipPostalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(814, 829)).trim();
    }
    	
    /**
     * Set the value of wsAgcyZipPostalCode.
	 * @param value the new value of wsAgcyZipPostalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAgcyZipPostalCode
     */
    public void setWsAgcyZipPostalCode(String value)
        throws CopyObjectException
    {
        validateString("wsAgcyZipPostalCode", 15, value);
        replaceBytes(814, 829, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of wsAgcyCountryCode.
	 * @return the value of wsAgcyCountryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWsAgcyCountryCode
     */
    public String getWsAgcyCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(829, 831)).trim();
    }
    	
    /**
     * Set the value of wsAgcyCountryCode.
	 * @param value the new value of wsAgcyCountryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWsAgcyCountryCode
     */
    public void setWsAgcyCountryCode(String value)
        throws CopyObjectException
    {
        validateString("wsAgcyCountryCode", 2, value);
        replaceBytes(829, 831, convertToHost(Converter.ALPHANUM, 2, 0, value));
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
        addDetail(prefix, "WsCompanyCode", detailList);
        addDetail(prefix, "WsAgentId", detailList);
        addDetail(prefix, "WsFirstName", detailList);
        addDetail(prefix, "WsLastName", detailList);
        addDetail(prefix, "WsMiddleName", detailList);
        addDetail(prefix, "WsNamePrefix", detailList);
        addDetail(prefix, "WsNameSuffix", detailList);
        addDetail(prefix, "WsCorporateName", detailList);
        addDetail(prefix, "WsSexCode", detailList);
        addDetail(prefix, "WsAddressType", detailList);
        addDetail(prefix, "WsReferAddressId", detailList);
        addDetail(prefix, "WsCompName", detailList);
        addDetail(prefix, "WsAddressLine1", detailList);
        addDetail(prefix, "WsAddressLine2", detailList);
        addDetail(prefix, "WsAddressLine3", detailList);
        addDetail(prefix, "WsAddressLine4", detailList);
        addDetail(prefix, "WsAddressLine5", detailList);
        addDetail(prefix, "WsZipPostalCode", detailList);
        addDetail(prefix, "WsCountryCode", detailList);
        addDetail(prefix, "WsEffectiveDate", detailList);
        addDetail(prefix, "WsAgentStatus", detailList);
        addDetail(prefix, "WsPhoneType", detailList);
        addDetail(prefix, "WsPhoneNumber", detailList);
        addDetail(prefix, "WsEmailAddress", detailList);
        addDetail(prefix, "WsRoleCode", detailList);
        addDetail(prefix, "WsAgencyNumber", detailList);
        addDetail(prefix, "WsAgencyName", detailList);
        addDetail(prefix, "WsAgcyAddressLine1", detailList);
        addDetail(prefix, "WsAgcyAddressLine2", detailList);
        addDetail(prefix, "WsAgcyAddressLine3", detailList);
        addDetail(prefix, "WsAgcyAddressLine4", detailList);
        addDetail(prefix, "WsAgcyAddressLine5", detailList);
        addDetail(prefix, "WsAgcyZipPostalCode", detailList);
        addDetail(prefix, "WsAgcyCountryCode", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("WsCompanyCode", getWsCompanyCode());
        builder.append("WsAgentId", getWsAgentId());
        builder.append("WsFirstName", getWsFirstName());
        builder.append("WsLastName", getWsLastName());
        builder.append("WsMiddleName", getWsMiddleName());
        builder.append("WsNamePrefix", getWsNamePrefix());
        builder.append("WsNameSuffix", getWsNameSuffix());
        builder.append("WsCorporateName", getWsCorporateName());
        builder.append("WsSexCode", getWsSexCode());
        builder.append("WsAddressType", getWsAddressType());
        builder.append("WsReferAddressId", getWsReferAddressId());
        builder.append("WsCompName", getWsCompName());
        builder.append("WsAddressLine1", getWsAddressLine1());
        builder.append("WsAddressLine2", getWsAddressLine2());
        builder.append("WsAddressLine3", getWsAddressLine3());
        builder.append("WsAddressLine4", getWsAddressLine4());
        builder.append("WsAddressLine5", getWsAddressLine5());
        builder.append("WsCityAddress", getWsCityAddress());
        builder.append("WsStateAddress", getWsStateAddress());
        builder.append("WsZipPostalCode", getWsZipPostalCode());
        builder.append("WsCountryCode", getWsCountryCode());
        builder.append("WsEffectiveDate", getWsEffectiveDate());
        builder.append("WsAgentStatus", getWsAgentStatus());
        builder.append("WsPhoneType", getWsPhoneType());
        builder.append("WsPhoneNumber", getWsPhoneNumber());
        builder.append("WsEmailAddress", getWsEmailAddress());
        builder.append("WsRoleCode", getWsRoleCode());
        builder.append("WsAgencyNumber", getWsAgencyNumber());
        builder.append("WsAgencyName", getWsAgencyName());
        builder.append("WsAgcyAddressLine1", getWsAgcyAddressLine1());
        builder.append("WsAgcyAddressLine2", getWsAgcyAddressLine2());
        builder.append("WsAgcyAddressLine3", getWsAgcyAddressLine3());
        builder.append("WsAgcyAddressLine4", getWsAgcyAddressLine4());
        builder.append("WsAgcyAddressLine5", getWsAgcyAddressLine5());
        builder.append("WsAgcyCityCode", getWsAgcyCityCode());
        builder.append("WsAgcyStateCode", getWsAgcyStateCode());
        builder.append("WsAgcyZipPostalCode", getWsAgcyZipPostalCode());
        builder.append("WsAgcyCountryCode", getWsAgcyCountryCode());
        return builder.toString();
	}
}
