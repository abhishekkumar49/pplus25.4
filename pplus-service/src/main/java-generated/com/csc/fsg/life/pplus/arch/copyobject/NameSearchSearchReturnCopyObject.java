package com.csc.fsg.life.pplus.arch.copyobject;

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

import com.csc.fsg.life.pplus.arch.bo.NameSearchSearchReturn;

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
 *  Copy Object class that represents copybook CXGDONAM.
 */
public class NameSearchSearchReturnCopyObject
    extends CopyObject 
    implements NameSearchSearchReturn 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default NameSearchSearchReturnCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public NameSearchSearchReturnCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[361];
        try {
            setCorporateName("");
            setAgencyName("");
            setLastName("");
            setMiddleName("");
            setFirstName("");
            setNamePrefix("");
            setNameSuffix("");
            setAgentId("");
            setOfficeId("");
            setRecordType(new Long(0));
            setAprNameType("");
            setIndvCorpAgcyInd("");
            setCompanyCode("");
            setTaxNumber("");
            setTaxSuffix("");
            setCorpTaxNumber("");
            setCorpTaxSuffix("");
            setCity("");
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
            setAprNameType(getDefaultString("aprNameType", NameSearchSearchReturn.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a NameSearchSearchReturnCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public NameSearchSearchReturnCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 361)
            throw new CopyObjectException("Invalid length for NameSearchSearchReturn copybook, length must be less than 361 but length is " + copybookData.length);
               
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
		return "CXGDONAM";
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
    public boolean isNameSearchSearchReturnPopulated()
        throws CopyObjectException
    {
        if (getCorporateName().trim().length() != 0)
            return true;
        if (getAgencyName().trim().length() != 0)
            return true;
        if (getLastName().trim().length() != 0)
            return true;
        if (getMiddleName().trim().length() != 0)
            return true;
        if (getFirstName().trim().length() != 0)
            return true;
        if (getNamePrefix().trim().length() != 0)
            return true;
        if (getNameSuffix().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getOfficeId().trim().length() != 0)
            return true;
        if (getRecordType().longValue() != 0)
            return true;
        if (getAprNameType().trim().length() != 0)
            return true;
        if (getIndvCorpAgcyInd().trim().length() != 0)
            return true;
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getTaxNumber().trim().length() != 0)
            return true;
        if (getTaxSuffix().trim().length() != 0)
            return true;
        if (getCorpTaxNumber().trim().length() != 0)
            return true;
        if (getCorpTaxSuffix().trim().length() != 0)
            return true;
        if (getCity().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of corporateName.
	 * @return the value of corporateName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorporateName
     */
    public String getCorporateName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(0, 80)).trim();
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
        replaceBytes(0, 80, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of agencyName.
	 * @return the value of agencyName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyName
     */
    public String getAgencyName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(80, 160)).trim();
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
        replaceBytes(80, 160, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of lastName.
	 * @return the value of lastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastName
     */
    public String getLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(160, 195)).trim();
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
        replaceBytes(160, 195, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of middleName.
	 * @return the value of middleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMiddleName
     */
    public String getMiddleName()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(195, 220)).trim();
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
        replaceBytes(195, 220, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of firstName.
	 * @return the value of firstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFirstName
     */
    public String getFirstName()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(220, 245)).trim();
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
        replaceBytes(220, 245, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of namePrefix.
	 * @return the value of namePrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNamePrefix
     */
    public String getNamePrefix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(245, 255)).trim();
    }
    	
    /**
     * Set the value of namePrefix.
	 * @param value the new value of namePrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNamePrefix
     */
    public void setNamePrefix(String value)
        throws CopyObjectException
    {
        validateString("namePrefix", 10, value);
        replaceBytes(245, 255, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of nameSuffix.
	 * @return the value of nameSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNameSuffix
     */
    public String getNameSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(255, 265)).trim();
    }
    	
    /**
     * Set the value of nameSuffix.
	 * @param value the new value of nameSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNameSuffix
     */
    public void setNameSuffix(String value)
        throws CopyObjectException
    {
        validateString("nameSuffix", 10, value);
        replaceBytes(255, 265, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(265, 275)).trim();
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
        replaceBytes(265, 275, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of officeId.
	 * @return the value of officeId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOfficeId
     */
    public String getOfficeId()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(275, 281)).trim();
    }
    	
    /**
     * Set the value of officeId.
	 * @param value the new value of officeId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOfficeId
     */
    public void setOfficeId(String value)
        throws CopyObjectException
    {
        validateString("officeId", 6, value);
        replaceBytes(275, 281, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of recordType.
	 * @return the value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecordType
     */
    public Long getRecordType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(281, 283)));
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
        replaceBytes(281, 283, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of aprNameType.
	 * @return the value of aprNameType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAprNameType
     */
    public String getAprNameType()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(283, 285)).trim();
    }
    	
    /**
     * Set the value of aprNameType.
	 * @param value the new value of aprNameType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAprNameType
     */
    public void setAprNameType(String value)
        throws CopyObjectException
    {
        validateString("aprNameType", 2, value);
        replaceBytes(283, 285, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of indvCorpAgcyInd.
	 * @return the value of indvCorpAgcyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIndvCorpAgcyInd
     */
    public String getIndvCorpAgcyInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(285, 286)).trim();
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
        replaceBytes(285, 286, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(286, 289)).trim();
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
        replaceBytes(286, 289, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of taxNumber.
	 * @return the value of taxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxNumber
     */
    public String getTaxNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(289, 304)).trim();
    }
    	
    /**
     * Set the value of taxNumber.
	 * @param value the new value of taxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxNumber
     */
    public void setTaxNumber(String value)
        throws CopyObjectException
    {
        validateString("taxNumber", 15, value);
        replaceBytes(289, 304, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of taxSuffix.
	 * @return the value of taxSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxSuffix
     */
    public String getTaxSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(304, 305)).trim();
    }
    	
    /**
     * Set the value of taxSuffix.
	 * @param value the new value of taxSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxSuffix
     */
    public void setTaxSuffix(String value)
        throws CopyObjectException
    {
        validateString("taxSuffix", 1, value);
        replaceBytes(304, 305, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of corpTaxNumber.
	 * @return the value of corpTaxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorpTaxNumber
     */
    public String getCorpTaxNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(305, 320)).trim();
    }
    	
    /**
     * Set the value of corpTaxNumber.
	 * @param value the new value of corpTaxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorpTaxNumber
     */
    public void setCorpTaxNumber(String value)
        throws CopyObjectException
    {
        validateString("corpTaxNumber", 15, value);
        replaceBytes(305, 320, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of corpTaxSuffix.
	 * @return the value of corpTaxSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorpTaxSuffix
     */
    public String getCorpTaxSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(320, 321)).trim();
    }
    	
    /**
     * Set the value of corpTaxSuffix.
	 * @param value the new value of corpTaxSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorpTaxSuffix
     */
    public void setCorpTaxSuffix(String value)
        throws CopyObjectException
    {
        validateString("corpTaxSuffix", 1, value);
        replaceBytes(320, 321, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of city.
	 * @return the value of city.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCity
     */
    public String getCity()
    {
        return convertFromHost(Converter.ALPHANUM, 40, 0, getBytes(321, 361)).trim();
    }
    	
    /**
     * Set the value of city.
	 * @param value the new value of city.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCity
     */
    public void setCity(String value)
        throws CopyObjectException
    {
        validateString("city", 40, value);
        replaceBytes(321, 361, convertToHost(Converter.ALPHANUM, 40, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("aprNameType", getAprNameType(), e);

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
        addDetail(prefix, "CorporateName", detailList);
        addDetail(prefix, "AgencyName", detailList);
        addDetail(prefix, "LastName", detailList);
        addDetail(prefix, "MiddleName", detailList);
        addDetail(prefix, "FirstName", detailList);
        addDetail(prefix, "NamePrefix", detailList);
        addDetail(prefix, "NameSuffix", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "OfficeId", detailList);
        addDetail(prefix, "RecordType", detailList);
        addDetail(prefix, "AprNameType", detailList);
        addDetail(prefix, "IndvCorpAgcyInd", detailList);
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "TaxNumber", detailList);
        addDetail(prefix, "TaxSuffix", detailList);
        addDetail(prefix, "CorpTaxNumber", detailList);
        addDetail(prefix, "CorpTaxSuffix", detailList);
        addDetail(prefix, "City", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CorporateName", getCorporateName());
        builder.append("AgencyName", getAgencyName());
        builder.append("LastName", getLastName());
        builder.append("MiddleName", getMiddleName());
        builder.append("FirstName", getFirstName());
        builder.append("NamePrefix", getNamePrefix());
        builder.append("NameSuffix", getNameSuffix());
        builder.append("AgentId", getAgentId());
        builder.append("OfficeId", getOfficeId());
        builder.append("RecordType", getRecordType());
        builder.append("AprNameType", getAprNameType());
        builder.append("IndvCorpAgcyInd", getIndvCorpAgcyInd());
        builder.append("CompanyCode", getCompanyCode());
        builder.append("TaxNumber", getTaxNumber());
        builder.append("TaxSuffix", getTaxSuffix());
        builder.append("CorpTaxNumber", getCorpTaxNumber());
        builder.append("CorpTaxSuffix", getCorpTaxSuffix());
        builder.append("City", getCity());
        return builder.toString();
	}
}
