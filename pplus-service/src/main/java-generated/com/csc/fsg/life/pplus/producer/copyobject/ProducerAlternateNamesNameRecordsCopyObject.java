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

import com.csc.fsg.life.pplus.producer.bo.ProducerAlternateNamesNameRecords;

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
 *  Copy Object class that represents copybook CXGDONMX.
 */
public class ProducerAlternateNamesNameRecordsCopyObject
    extends CopyObject 
    implements ProducerAlternateNamesNameRecords 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProducerAlternateNamesNameRecordsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerAlternateNamesNameRecordsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[441];
        try {
            setCompanyCode("");
            setRecordId("");
            setRecordType(new Long(0));
            setAprNameTypeR("");
            setIndvCorpAgcyInd("");
            setPrefix("");
            setFirstName("");
            setMiddleName("");
            setLastName("");
            setSuffix("");
            setCorporateName("");
            setAgencyName("");
            setFormattedProducerName("");
            setLastChgOperator("");
            setLastChgDate(null);
            setTimeStamp("");
            setAmiIndvCorpInd("");
            setPrefixInd("");
            setFirstNameInd("");
            setMiddleNameInd("");
            setLastNameInd("");
            setSuffixInd("");
            setCorporateNameInd("");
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
            setAprNameTypeR(getDefaultString("aprNameTypeR", ProducerAlternateNamesNameRecords.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a ProducerAlternateNamesNameRecordsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerAlternateNamesNameRecordsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 441)
            throw new CopyObjectException("Invalid length for ProducerAlternateNamesNameRecords copybook, length must be less than 441 but length is " + copybookData.length);
               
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
		return "CXGDONMX";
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
    public boolean isProducerAlternateNamesNameRecordsPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getRecordId().trim().length() != 0)
            return true;
        if (getRecordType().longValue() != 0)
            return true;
        if (getAprNameTypeR().trim().length() != 0)
            return true;
        if (getIndvCorpAgcyInd().trim().length() != 0)
            return true;
        if (getPrefix().trim().length() != 0)
            return true;
        if (getFirstName().trim().length() != 0)
            return true;
        if (getMiddleName().trim().length() != 0)
            return true;
        if (getLastName().trim().length() != 0)
            return true;
        if (getSuffix().trim().length() != 0)
            return true;
        if (getCorporateName().trim().length() != 0)
            return true;
        if (getAgencyName().trim().length() != 0)
            return true;
        if (getFormattedProducerName().trim().length() != 0)
            return true;
        if (getLastChgOperator().trim().length() != 0)
            return true;
        if (getLastChgDate() != null)
            return true;
        if (getTimeStamp().trim().length() != 0)
            return true;
        if (getAmiIndvCorpInd().trim().length() != 0)
            return true;
        if (getPrefixInd().trim().length() != 0)
            return true;
        if (getFirstNameInd().trim().length() != 0)
            return true;
        if (getMiddleNameInd().trim().length() != 0)
            return true;
        if (getLastNameInd().trim().length() != 0)
            return true;
        if (getSuffixInd().trim().length() != 0)
            return true;
        if (getCorporateNameInd().trim().length() != 0)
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
     * Get the value of recordId.
	 * @return the value of recordId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecordId
     */
    public String getRecordId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of recordId.
	 * @param value the new value of recordId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRecordId
     */
    public void setRecordId(String value)
        throws CopyObjectException
    {
        validateString("recordId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of nameSpace.
	 * @return the value of nameSpace.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNameSpace
     */
    public String getNameSpace()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(3, 7)).trim();
    }
    	
    /**
     * Set the value of nameSpace.
	 * @param value the new value of nameSpace.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNameSpace
     */
    public void setNameSpace(String value)
        throws CopyObjectException
    {
        validateString("nameSpace", 4, value);
        replaceBytes(3, 7, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of testNameAgency.
	 * @return the value of testNameAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTestNameAgency
     */
    public String getTestNameAgency()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(7, 13)).trim();
    }
    	
    /**
     * Set the value of testNameAgency.
	 * @param value the new value of testNameAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTestNameAgency
     */
    public void setTestNameAgency(String value)
        throws CopyObjectException
    {
        validateString("testNameAgency", 6, value);
        replaceBytes(7, 13, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of recordType.
	 * @return the value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecordType
     */
    public Long getRecordType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(13, 15)));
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
        replaceBytes(13, 15, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of aprNameTypeR.
	 * @return the value of aprNameTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAprNameTypeR
     */
    public String getAprNameTypeR()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(15, 17)).trim();
    }
    	
    /**
     * Set the value of aprNameTypeR.
	 * @param value the new value of aprNameTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAprNameTypeR
     */
    public void setAprNameTypeR(String value)
        throws CopyObjectException
    {
        validateString("aprNameTypeR", 2, value);
        replaceBytes(15, 17, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of aprNameType.
	 * @return the value of aprNameType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAprNameType
     */
    public Long getAprNameType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(15, 17)));
    }
    	
    /**
     * Set the value of aprNameType.
	 * @param value the new value of aprNameType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAprNameType
     */
    public void setAprNameType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("aprNameType", 2, 0, value);
        replaceBytes(15, 17, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of indvCorpAgcyInd.
	 * @return the value of indvCorpAgcyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIndvCorpAgcyInd
     */
    public String getIndvCorpAgcyInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(17, 18)).trim();
    }
    	
    /**
     * Set the value of indvCorpAgcyInd.
	 * @param value the new value of indvCorpAgcyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getIndvCorpAgcyInd
     */
    public void setIndvCorpAgcyInd(String value)
        throws CopyObjectException
    {
        validateString("indvCorpAgcyInd", 1, value);
        replaceBytes(17, 18, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of prefix.
	 * @return the value of prefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPrefix
     */
    public String getPrefix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(18, 28)).trim();
    }
    	
    /**
     * Set the value of prefix.
	 * @param value the new value of prefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPrefix
     */
    public void setPrefix(String value)
        throws CopyObjectException
    {
        validateString("prefix", 10, value);
        replaceBytes(18, 28, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of firstName.
	 * @return the value of firstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFirstName
     */
    public String getFirstName()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(28, 53)).trim();
    }
    	
    /**
     * Set the value of firstName.
	 * @param value the new value of firstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFirstName
     */
    public void setFirstName(String value)
        throws CopyObjectException
    {
        validateString("firstName", 25, value);
        replaceBytes(28, 53, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of middleName.
	 * @return the value of middleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMiddleName
     */
    public String getMiddleName()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(53, 78)).trim();
    }
    	
    /**
     * Set the value of middleName.
	 * @param value the new value of middleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMiddleName
     */
    public void setMiddleName(String value)
        throws CopyObjectException
    {
        validateString("middleName", 25, value);
        replaceBytes(53, 78, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of lastName.
	 * @return the value of lastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastName
     */
    public String getLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(78, 113)).trim();
    }
    	
    /**
     * Set the value of lastName.
	 * @param value the new value of lastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastName
     */
    public void setLastName(String value)
        throws CopyObjectException
    {
        validateString("lastName", 35, value);
        replaceBytes(78, 113, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of suffix.
	 * @return the value of suffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSuffix
     */
    public String getSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(113, 123)).trim();
    }
    	
    /**
     * Set the value of suffix.
	 * @param value the new value of suffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSuffix
     */
    public void setSuffix(String value)
        throws CopyObjectException
    {
        validateString("suffix", 10, value);
        replaceBytes(113, 123, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of corporateName.
	 * @return the value of corporateName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorporateName
     */
    public String getCorporateName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(123, 203)).trim();
    }
    	
    /**
     * Set the value of corporateName.
	 * @param value the new value of corporateName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorporateName
     */
    public void setCorporateName(String value)
        throws CopyObjectException
    {
        validateString("corporateName", 80, value);
        replaceBytes(123, 203, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of agencyName.
	 * @return the value of agencyName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyName
     */
    public String getAgencyName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(203, 283)).trim();
    }
    	
    /**
     * Set the value of agencyName.
	 * @param value the new value of agencyName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyName
     */
    public void setAgencyName(String value)
        throws CopyObjectException
    {
        validateString("agencyName", 80, value);
        replaceBytes(203, 283, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of formattedProducerName.
	 * @return the value of formattedProducerName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFormattedProducerName
     */
    public String getFormattedProducerName()
    {
        return convertFromHost(Converter.ALPHANUM, 109, 0, getBytes(283, 392)).trim();
    }
    	
    /**
     * Set the value of formattedProducerName.
	 * @param value the new value of formattedProducerName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFormattedProducerName
     */
    public void setFormattedProducerName(String value)
        throws CopyObjectException
    {
        validateString("formattedProducerName", 109, value);
        replaceBytes(283, 392, convertToHost(Converter.ALPHANUM, 109, 0, value));
    }
    
    /**
     * Get the value of lastChgOperator.
	 * @return the value of lastChgOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChgOperator
     */
    public String getLastChgOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(392, 400)).trim();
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
        replaceBytes(392, 400, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChgDate.
	 * @return the value of lastChgDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChgDate
     */
    public Date getLastChgDate()
    {
        return getDate(400, 408);
    }
    	
    /**
     * Set the value of lastChgDate.
	 * @param value the new value of lastChgDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChgDate
     */
    public void setLastChgDate(Date value)
        throws CopyObjectException
    {
        setDate("lastChgDate", 400, 408, value);
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(408, 434)).trim();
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
        replaceBytes(408, 434, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of amiIndvCorpInd.
	 * @return the value of amiIndvCorpInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiIndvCorpInd
     */
    public String getAmiIndvCorpInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(434, 435)).trim();
    }
    	
    /**
     * Set the value of amiIndvCorpInd.
	 * @param value the new value of amiIndvCorpInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiIndvCorpInd
     */
    public void setAmiIndvCorpInd(String value)
        throws CopyObjectException
    {
        validateString("amiIndvCorpInd", 1, value);
        replaceBytes(434, 435, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of prefixInd.
	 * @return the value of prefixInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPrefixInd
     */
    public String getPrefixInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(435, 436)).trim();
    }
    	
    /**
     * Set the value of prefixInd.
	 * @param value the new value of prefixInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPrefixInd
     */
    public void setPrefixInd(String value)
        throws CopyObjectException
    {
        validateString("prefixInd", 1, value);
        replaceBytes(435, 436, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of firstNameInd.
	 * @return the value of firstNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFirstNameInd
     */
    public String getFirstNameInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(436, 437)).trim();
    }
    	
    /**
     * Set the value of firstNameInd.
	 * @param value the new value of firstNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFirstNameInd
     */
    public void setFirstNameInd(String value)
        throws CopyObjectException
    {
        validateString("firstNameInd", 1, value);
        replaceBytes(436, 437, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of middleNameInd.
	 * @return the value of middleNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMiddleNameInd
     */
    public String getMiddleNameInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(437, 438)).trim();
    }
    	
    /**
     * Set the value of middleNameInd.
	 * @param value the new value of middleNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMiddleNameInd
     */
    public void setMiddleNameInd(String value)
        throws CopyObjectException
    {
        validateString("middleNameInd", 1, value);
        replaceBytes(437, 438, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of lastNameInd.
	 * @return the value of lastNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastNameInd
     */
    public String getLastNameInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(438, 439)).trim();
    }
    	
    /**
     * Set the value of lastNameInd.
	 * @param value the new value of lastNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastNameInd
     */
    public void setLastNameInd(String value)
        throws CopyObjectException
    {
        validateString("lastNameInd", 1, value);
        replaceBytes(438, 439, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of suffixInd.
	 * @return the value of suffixInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSuffixInd
     */
    public String getSuffixInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(439, 440)).trim();
    }
    	
    /**
     * Set the value of suffixInd.
	 * @param value the new value of suffixInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSuffixInd
     */
    public void setSuffixInd(String value)
        throws CopyObjectException
    {
        validateString("suffixInd", 1, value);
        replaceBytes(439, 440, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of corporateNameInd.
	 * @return the value of corporateNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorporateNameInd
     */
    public String getCorporateNameInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(440, 441)).trim();
    }
    	
    /**
     * Set the value of corporateNameInd.
	 * @param value the new value of corporateNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorporateNameInd
     */
    public void setCorporateNameInd(String value)
        throws CopyObjectException
    {
        validateString("corporateNameInd", 1, value);
        replaceBytes(440, 441, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("aprNameTypeR", getAprNameTypeR(), e);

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
        addDetail(prefix, "RecordId", detailList);
        addDetail(prefix, "RecordType", detailList);
        addDetail(prefix, "AprNameTypeR", detailList);
        addDetail(prefix, "IndvCorpAgcyInd", detailList);
        addDetail(prefix, "Prefix", detailList);
        addDetail(prefix, "FirstName", detailList);
        addDetail(prefix, "MiddleName", detailList);
        addDetail(prefix, "LastName", detailList);
        addDetail(prefix, "Suffix", detailList);
        addDetail(prefix, "CorporateName", detailList);
        addDetail(prefix, "AgencyName", detailList);
        addDetail(prefix, "FormattedProducerName", detailList);
        addDetail(prefix, "LastChgOperator", detailList);
        addDetail(prefix, "LastChgDate", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "AmiIndvCorpInd", detailList);
        addDetail(prefix, "PrefixInd", detailList);
        addDetail(prefix, "FirstNameInd", detailList);
        addDetail(prefix, "MiddleNameInd", detailList);
        addDetail(prefix, "LastNameInd", detailList);
        addDetail(prefix, "SuffixInd", detailList);
        addDetail(prefix, "CorporateNameInd", detailList);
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
        builder.append("RecordId", getRecordId());
        builder.append("NameSpace", getNameSpace());
        builder.append("TestNameAgency", getTestNameAgency());
        builder.append("RecordType", getRecordType());
        builder.append("AprNameTypeR", getAprNameTypeR());
        builder.append("AprNameType", getAprNameType());
        builder.append("IndvCorpAgcyInd", getIndvCorpAgcyInd());
        builder.append("Prefix", getPrefix());
        builder.append("FirstName", getFirstName());
        builder.append("MiddleName", getMiddleName());
        builder.append("LastName", getLastName());
        builder.append("Suffix", getSuffix());
        builder.append("CorporateName", getCorporateName());
        builder.append("AgencyName", getAgencyName());
        builder.append("FormattedProducerName", getFormattedProducerName());
        builder.append("LastChgOperator", getLastChgOperator());
        builder.append("LastChgDate", getLastChgDate());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("AmiIndvCorpInd", getAmiIndvCorpInd());
        builder.append("PrefixInd", getPrefixInd());
        builder.append("FirstNameInd", getFirstNameInd());
        builder.append("MiddleNameInd", getMiddleNameInd());
        builder.append("LastNameInd", getLastNameInd());
        builder.append("SuffixInd", getSuffixInd());
        builder.append("CorporateNameInd", getCorporateNameInd());
        return builder.toString();
	}
}
