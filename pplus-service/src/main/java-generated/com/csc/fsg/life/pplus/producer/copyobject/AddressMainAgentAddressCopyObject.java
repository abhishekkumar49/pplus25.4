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

import com.csc.fsg.life.pplus.producer.bo.AddressMainAgentAddress;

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
 *  Copy Object class that represents copybook CXGDOADM.
 */
public class AddressMainAgentAddressCopyObject
    extends CopyObject 
    implements AddressMainAgentAddress 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AddressMainAgentAddressCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AddressMainAgentAddressCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[314];
        try {
            setCompanyCode("");
            setAddressId("");
            setAgentProfile("");
            setRecordType(new Long(0));
            setAddressType(new Long(0));
            setPhysicalRefInd("");
            setCompName("");
            setAddressLine1("");
            setAddressLine2("");
            setAddressLine3("");
            setAddressLine4("");
            setCityCode("");
            setStateCode("");
            replaceBytes(229, 231, convertToHost(Converter.ALPHANUM, 2, 0, ""));
            setZipPrefix("");
            setZipSuffix("");
            replaceBytes(240, 246, convertToHost(Converter.ALPHANUM, 6, 0, ""));
            setCountryCode("");
            setDoNotMail("");
            setEffectiveDate(null);
            setLastChgOperator("");
            setLastChangeDate(null);
            setReferAddressId("");
            setReferRecordType(new Long(0));
            setReferAddressType(new Long(0));
            setTimeStamp("");
            setInvalidAddInd("");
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
	 * Create a AddressMainAgentAddressCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AddressMainAgentAddressCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 314)
            throw new CopyObjectException("Invalid length for AddressMainAgentAddress copybook, length must be less than 314 but length is " + copybookData.length);
               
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
		return "CXGDOADM";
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
    public boolean isAddressMainAgentAddressPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getAddressId().trim().length() != 0)
            return true;
        if (getAgentProfile().trim().length() != 0)
            return true;
        if (getRecordType().longValue() != 0)
            return true;
        if (getAddressType().longValue() != 0)
            return true;
        if (getPhysicalRefInd().trim().length() != 0)
            return true;
        if (getCompName().trim().length() != 0)
            return true;
        if (getAddressLine1().trim().length() != 0)
            return true;
        if (getAddressLine2().trim().length() != 0)
            return true;
        if (getAddressLine3().trim().length() != 0)
            return true;
        if (getAddressLine4().trim().length() != 0)
            return true;
        if (getCityCode().trim().length() != 0)
            return true;
        if (getStateCode().trim().length() != 0)
            return true;
        if (getZipPrefix().trim().length() != 0)
            return true;
        if (getZipSuffix().trim().length() != 0)
            return true;
        if (getCountryCode().trim().length() != 0)
            return true;
        if (getDoNotMail().trim().length() != 0)
            return true;
        if (getEffectiveDate() != null)
            return true;
        if (getLastChgOperator().trim().length() != 0)
            return true;
        if (getLastChangeDate() != null)
            return true;
        if (getReferAddressId().trim().length() != 0)
            return true;
        if (getReferRecordType().longValue() != 0)
            return true;
        if (getReferAddressType().longValue() != 0)
            return true;
        if (getTimeStamp().trim().length() != 0)
            return true;
        if (getInvalidAddInd().trim().length() != 0)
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
     * Get the value of addressId.
	 * @return the value of addressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressId
     */
    public String getAddressId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of addressId.
	 * @param value the new value of addressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressId
     */
    public void setAddressId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("addressId", 10, value);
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
     * Get the value of recordType.
	 * @return the value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecordType
     */
    public Long getRecordType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(16, 18)));
    }
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRecordType
     */
    public void setRecordType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("recordType", 2, 0, value);
        replaceBytes(16, 18, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of addressType.
	 * @return the value of addressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressType
     */
    public Long getAddressType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(18, 20)));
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
        replaceBytes(18, 20, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of addressTypeR.
	 * @return the value of addressTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressTypeR
     */
    public String getAddressTypeR()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(18, 20)).trim();
    }
    	
    /**
     * Set the value of addressTypeR.
	 * @param value the new value of addressTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressTypeR
     */
    public void setAddressTypeR(String value)
        throws CopyObjectException
    {
        validateString("addressTypeR", 2, value);
        replaceBytes(18, 20, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of physicalRefInd.
	 * @return the value of physicalRefInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPhysicalRefInd
     */
    public String getPhysicalRefInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(20, 21)).trim();
    }
    	
    /**
     * Set the value of physicalRefInd.
	 * @param value the new value of physicalRefInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPhysicalRefInd
     */
    public void setPhysicalRefInd(String value)
        throws CopyObjectException
    {
        validateString("physicalRefInd", 1, value);
        replaceBytes(20, 21, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of compName.
	 * @return the value of compName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompName
     */
    public String getCompName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(21, 56)).trim();
    }
    	
    /**
     * Set the value of compName.
	 * @param value the new value of compName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompName
     */
    public void setCompName(String value)
        throws CopyObjectException
    {
        validateString("compName", 35, value);
        replaceBytes(21, 56, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine1.
	 * @return the value of addressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine1
     */
    public String getAddressLine1()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(56, 91)).trim();
    }
    	
    /**
     * Set the value of addressLine1.
	 * @param value the new value of addressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine1
     */
    public void setAddressLine1(String value)
        throws CopyObjectException
    {
        validateString("addressLine1", 35, value);
        replaceBytes(56, 91, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine2.
	 * @return the value of addressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine2
     */
    public String getAddressLine2()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(91, 126)).trim();
    }
    	
    /**
     * Set the value of addressLine2.
	 * @param value the new value of addressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine2
     */
    public void setAddressLine2(String value)
        throws CopyObjectException
    {
        validateString("addressLine2", 35, value);
        replaceBytes(91, 126, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine3.
	 * @return the value of addressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine3
     */
    public String getAddressLine3()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(126, 161)).trim();
    }
    	
    /**
     * Set the value of addressLine3.
	 * @param value the new value of addressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine3
     */
    public void setAddressLine3(String value)
        throws CopyObjectException
    {
        validateString("addressLine3", 35, value);
        replaceBytes(126, 161, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine4.
	 * @return the value of addressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine4
     */
    public String getAddressLine4()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(161, 196)).trim();
    }
    	
    /**
     * Set the value of addressLine4.
	 * @param value the new value of addressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine4
     */
    public void setAddressLine4(String value)
        throws CopyObjectException
    {
        validateString("addressLine4", 35, value);
        replaceBytes(161, 196, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of cityCode.
	 * @return the value of cityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCityCode
     */
    public String getCityCode()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(196, 226)).trim();
    }
    	
    /**
     * Set the value of cityCode.
	 * @param value the new value of cityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCityCode
     */
    public void setCityCode(String value)
        throws CopyObjectException
    {
        validateString("cityCode", 30, value);
        replaceBytes(196, 226, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(226, 229)).trim();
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
        replaceBytes(226, 229, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of zipPrefix.
	 * @return the value of zipPrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipPrefix
     */
    public String getZipPrefix()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(231, 236)).trim();
    }
    	
    /**
     * Set the value of zipPrefix.
	 * @param value the new value of zipPrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipPrefix
     */
    public void setZipPrefix(String value)
        throws CopyObjectException
    {
        validateString("zipPrefix", 5, value);
        replaceBytes(231, 236, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of zipSuffix.
	 * @return the value of zipSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipSuffix
     */
    public String getZipSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(236, 240)).trim();
    }
    	
    /**
     * Set the value of zipSuffix.
	 * @param value the new value of zipSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipSuffix
     */
    public void setZipSuffix(String value)
        throws CopyObjectException
    {
        validateString("zipSuffix", 4, value);
        replaceBytes(236, 240, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of countryCode.
	 * @return the value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountryCode
     */
    public String getCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(246, 248)).trim();
    }
    	
    /**
     * Set the value of countryCode.
	 * @param value the new value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountryCode
     */
    public void setCountryCode(String value)
        throws CopyObjectException
    {
        validateString("countryCode", 2, value);
        replaceBytes(246, 248, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of doNotMail.
	 * @return the value of doNotMail.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDoNotMail
     */
    public String getDoNotMail()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(248, 249)).trim();
    }
    	
    /**
     * Set the value of doNotMail.
	 * @param value the new value of doNotMail.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDoNotMail
     */
    public void setDoNotMail(String value)
        throws CopyObjectException
    {
        validateString("doNotMail", 1, value);
        replaceBytes(248, 249, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(249, 257);
    }
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("effectiveDate", 249, 257, value);
    }
    
    /**
     * Get the value of lastChgOperator.
	 * @return the value of lastChgOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChgOperator
     */
    public String getLastChgOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(257, 265)).trim();
    }
    	
    /**
     * Set the value of lastChgOperator.
	 * @param value the new value of lastChgOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChgOperator
     */
    public void setLastChgOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChgOperator", 8, value);
        replaceBytes(257, 265, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(265, 273);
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
        setDate("lastChangeDate", 265, 273, value);
    }
    
    /**
     * Get the value of referAddressId.
	 * @return the value of referAddressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferAddressId
     */
    public String getReferAddressId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(273, 283)).trim();
    }
    	
    /**
     * Set the value of referAddressId.
	 * @param value the new value of referAddressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferAddressId
     */
    public void setReferAddressId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("referAddressId", 10, value);
        replaceBytes(273, 283, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of referRecordType.
	 * @return the value of referRecordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferRecordType
     */
    public Long getReferRecordType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(283, 285)));
    }
    	
    /**
     * Set the value of referRecordType.
	 * @param value the new value of referRecordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferRecordType
     */
    public void setReferRecordType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("referRecordType", 2, 0, value);
        replaceBytes(283, 285, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of referRecordTypeR.
	 * @return the value of referRecordTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferRecordTypeR
     */
    public String getReferRecordTypeR()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(283, 285)).trim();
    }
    	
    /**
     * Set the value of referRecordTypeR.
	 * @param value the new value of referRecordTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferRecordTypeR
     */
    public void setReferRecordTypeR(String value)
        throws CopyObjectException
    {
        validateString("referRecordTypeR", 2, value);
        replaceBytes(283, 285, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of referAddressType.
	 * @return the value of referAddressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferAddressType
     */
    public Long getReferAddressType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(285, 287)));
    }
    	
    /**
     * Set the value of referAddressType.
	 * @param value the new value of referAddressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferAddressType
     */
    public void setReferAddressType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("referAddressType", 2, 0, value);
        replaceBytes(285, 287, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of referAddressTypeR.
	 * @return the value of referAddressTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferAddressTypeR
     */
    public String getReferAddressTypeR()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(285, 287)).trim();
    }
    	
    /**
     * Set the value of referAddressTypeR.
	 * @param value the new value of referAddressTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferAddressTypeR
     */
    public void setReferAddressTypeR(String value)
        throws CopyObjectException
    {
        validateString("referAddressTypeR", 2, value);
        replaceBytes(285, 287, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(287, 313)).trim();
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
        replaceBytes(287, 313, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of invalidAddInd.
	 * @return the value of invalidAddInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInvalidAddInd
     */
    public String getInvalidAddInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(313, 314)).trim();
    }
    	
    /**
     * Set the value of invalidAddInd.
	 * @param value the new value of invalidAddInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInvalidAddInd
     */
    public void setInvalidAddInd(String value)
        throws CopyObjectException
    {
        validateString("invalidAddInd", 1, value);
        replaceBytes(313, 314, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("addressTypeR", getAddressTypeR(), e);
		validateField("referRecordTypeR", getReferRecordTypeR(), e);
		validateField("referAddressTypeR", getReferAddressTypeR(), e);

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
        addDetail(prefix, "AddressId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "RecordType", detailList);
        addDetail(prefix, "AddressType", detailList);
        addDetail(prefix, "PhysicalRefInd", detailList);
        addDetail(prefix, "CompName", detailList);
        addDetail(prefix, "AddressLine1", detailList);
        addDetail(prefix, "AddressLine2", detailList);
        addDetail(prefix, "AddressLine3", detailList);
        addDetail(prefix, "AddressLine4", detailList);
        addDetail(prefix, "CityCode", detailList);
        addDetail(prefix, "StateCode", detailList);
        addDetail(prefix, "ZipPrefix", detailList);
        addDetail(prefix, "ZipSuffix", detailList);
        addDetail(prefix, "CountryCode", detailList);
        addDetail(prefix, "DoNotMail", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "LastChgOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "ReferAddressId", detailList);
        addDetail(prefix, "ReferRecordType", detailList);
        addDetail(prefix, "ReferAddressType", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "InvalidAddInd", detailList);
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
        builder.append("AddressId", getAddressId());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("RecordType", getRecordType());
        builder.append("AddressType", getAddressType());
        builder.append("AddressTypeR", getAddressTypeR());
        builder.append("PhysicalRefInd", getPhysicalRefInd());
        builder.append("CompName", getCompName());
        builder.append("AddressLine1", getAddressLine1());
        builder.append("AddressLine2", getAddressLine2());
        builder.append("AddressLine3", getAddressLine3());
        builder.append("AddressLine4", getAddressLine4());
        builder.append("CityCode", getCityCode());
        builder.append("StateCode", getStateCode());
        builder.append("ZipPrefix", getZipPrefix());
        builder.append("ZipSuffix", getZipSuffix());
        builder.append("CountryCode", getCountryCode());
        builder.append("DoNotMail", getDoNotMail());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("LastChgOperator", getLastChgOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("ReferAddressId", getReferAddressId());
        builder.append("ReferRecordType", getReferRecordType());
        builder.append("ReferRecordTypeR", getReferRecordTypeR());
        builder.append("ReferAddressType", getReferAddressType());
        builder.append("ReferAddressTypeR", getReferAddressTypeR());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("InvalidAddInd", getInvalidAddInd());
        return builder.toString();
	}
}
