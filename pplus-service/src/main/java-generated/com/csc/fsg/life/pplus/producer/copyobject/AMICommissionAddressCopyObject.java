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

import com.csc.fsg.life.pplus.producer.bo.AMICommissionAddress;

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
 *  Copy Object class that represents copybook CXGDOCMR.
 */
public class AMICommissionAddressCopyObject
    extends CopyObject 
    implements AMICommissionAddress 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AMICommissionAddressCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AMICommissionAddressCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[47];
        try {
            setCompanyCode("");
            setAgentId("");
            setAgentProfile("");
            try {
            	setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
            } catch(Exception e) { 
                throw new CopyObjectException(e.getMessage()); 
            }
            setAddressType(new Long(0));
            setReferCompCode("");
            setReferAddressId("");
            setReferRecordType(new Long(0));
            setReferAddressType(new Long(0));
            setAmiReferCompCodeInd("");
            setAmiReferAddressIdInd("");
            setAmiReferRecordTypeInd("");
            setAmiReferAddressTypeInd("");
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
	 * Create a AMICommissionAddressCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AMICommissionAddressCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 47)
            throw new CopyObjectException("Invalid length for AMICommissionAddress copybook, length must be less than 47 but length is " + copybookData.length);
               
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
		return "CXGDOCMR";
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
     * Get the value of terminationDate.
	 * @return the value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationDate
     */
    public Date getTerminationDate()
    {
        return getDate(16, 24);
    }
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value)
        throws CopyObjectException
    {
        setDate("terminationDate", 16, 24, value);
    }
    
    /**
     * Get the value of addressType.
	 * @return the value of addressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressType
     */
    public Long getAddressType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(24, 26)));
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
        replaceBytes(24, 26, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of addressTypeAlfa.
	 * @return the value of addressTypeAlfa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressTypeAlfa
     */
    public String getAddressTypeAlfa()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(24, 26)).trim();
    }
    	
    /**
     * Set the value of addressTypeAlfa.
	 * @param value the new value of addressTypeAlfa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressTypeAlfa
     */
    public void setAddressTypeAlfa(String value)
        throws CopyObjectException
    {
        validateString("addressTypeAlfa", 2, value);
        replaceBytes(24, 26, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of referCompCode.
	 * @return the value of referCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferCompCode
     */
    public String getReferCompCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(26, 29)).trim();
    }
    	
    /**
     * Set the value of referCompCode.
	 * @param value the new value of referCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferCompCode
     */
    public void setReferCompCode(String value)
        throws CopyObjectException
    {
        validateString("referCompCode", 3, value);
        replaceBytes(26, 29, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of referAddressId.
	 * @return the value of referAddressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferAddressId
     */
    public String getReferAddressId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(29, 39)).trim();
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
        replaceBytes(29, 39, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of refAddrSpace.
	 * @return the value of refAddrSpace.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefAddrSpace
     */
    public String getRefAddrSpace()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(29, 33)).trim();
    }
    	
    /**
     * Set the value of refAddrSpace.
	 * @param value the new value of refAddrSpace.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefAddrSpace
     */
    public void setRefAddrSpace(String value)
        throws CopyObjectException
    {
        validateString("refAddrSpace", 4, value);
        replaceBytes(29, 33, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of refAddrAgency.
	 * @return the value of refAddrAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefAddrAgency
     */
    public String getRefAddrAgency()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(33, 39)).trim();
    }
    	
    /**
     * Set the value of refAddrAgency.
	 * @param value the new value of refAddrAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefAddrAgency
     */
    public void setRefAddrAgency(String value)
        throws CopyObjectException
    {
        validateString("refAddrAgency", 6, value);
        replaceBytes(33, 39, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of referRecordType.
	 * @return the value of referRecordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferRecordType
     */
    public Long getReferRecordType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(39, 41)));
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
        replaceBytes(39, 41, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of referAddressType.
	 * @return the value of referAddressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferAddressType
     */
    public Long getReferAddressType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(41, 43)));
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
        replaceBytes(41, 43, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of amiReferCompCodeInd.
	 * @return the value of amiReferCompCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiReferCompCodeInd
     */
    public String getAmiReferCompCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(43, 44)).trim();
    }
    	
    /**
     * Set the value of amiReferCompCodeInd.
	 * @param value the new value of amiReferCompCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiReferCompCodeInd
     */
    public void setAmiReferCompCodeInd(String value)
        throws CopyObjectException
    {
        validateString("amiReferCompCodeInd", 1, value);
        replaceBytes(43, 44, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiReferAddressIdInd.
	 * @return the value of amiReferAddressIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiReferAddressIdInd
     */
    public String getAmiReferAddressIdInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(44, 45)).trim();
    }
    	
    /**
     * Set the value of amiReferAddressIdInd.
	 * @param value the new value of amiReferAddressIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiReferAddressIdInd
     */
    public void setAmiReferAddressIdInd(String value)
        throws CopyObjectException
    {
        validateString("amiReferAddressIdInd", 1, value);
        replaceBytes(44, 45, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiReferRecordTypeInd.
	 * @return the value of amiReferRecordTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiReferRecordTypeInd
     */
    public String getAmiReferRecordTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(45, 46)).trim();
    }
    	
    /**
     * Set the value of amiReferRecordTypeInd.
	 * @param value the new value of amiReferRecordTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiReferRecordTypeInd
     */
    public void setAmiReferRecordTypeInd(String value)
        throws CopyObjectException
    {
        validateString("amiReferRecordTypeInd", 1, value);
        replaceBytes(45, 46, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiReferAddressTypeInd.
	 * @return the value of amiReferAddressTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiReferAddressTypeInd
     */
    public String getAmiReferAddressTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(46, 47)).trim();
    }
    	
    /**
     * Set the value of amiReferAddressTypeInd.
	 * @param value the new value of amiReferAddressTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiReferAddressTypeInd
     */
    public void setAmiReferAddressTypeInd(String value)
        throws CopyObjectException
    {
        validateString("amiReferAddressTypeInd", 1, value);
        replaceBytes(46, 47, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "TerminationDate", detailList);
        addDetail(prefix, "AddressType", detailList);
        addDetail(prefix, "ReferCompCode", detailList);
        addDetail(prefix, "ReferAddressId", detailList);
        addDetail(prefix, "ReferRecordType", detailList);
        addDetail(prefix, "ReferAddressType", detailList);
        addDetail(prefix, "AmiReferCompCodeInd", detailList);
        addDetail(prefix, "AmiReferAddressIdInd", detailList);
        addDetail(prefix, "AmiReferRecordTypeInd", detailList);
        addDetail(prefix, "AmiReferAddressTypeInd", detailList);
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
        builder.append("TerminationDate", getTerminationDate());
        builder.append("AddressType", getAddressType());
        builder.append("AddressTypeAlfa", getAddressTypeAlfa());
        builder.append("ReferCompCode", getReferCompCode());
        builder.append("ReferAddressId", getReferAddressId());
        builder.append("RefAddrSpace", getRefAddrSpace());
        builder.append("RefAddrAgency", getRefAddrAgency());
        builder.append("ReferRecordType", getReferRecordType());
        builder.append("ReferAddressType", getReferAddressType());
        builder.append("AmiReferCompCodeInd", getAmiReferCompCodeInd());
        builder.append("AmiReferAddressIdInd", getAmiReferAddressIdInd());
        builder.append("AmiReferRecordTypeInd", getAmiReferRecordTypeInd());
        builder.append("AmiReferAddressTypeInd", getAmiReferAddressTypeInd());
        return builder.toString();
	}
}
