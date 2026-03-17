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

import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatesAcrDataReferentialAddressData;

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
 *  Copy Object class that represents copybook CXGDOTL1.
 */
public class AgentCommissionTemplatesAcrDataReferentialAddressDataCopyObject
    extends CopyObject 
    implements AgentCommissionTemplatesAcrDataReferentialAddressData 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentCommissionTemplatesAcrDataReferentialAddressDataCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentCommissionTemplatesAcrDataReferentialAddressDataCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[19];
        try {
            setAddressType(new Long(0));
            setReferCompCode("");
            setReferAddressId("");
            setReferRecordType(new Long(0));
            setReferAddressType(new Long(0));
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
	 * Create a AgentCommissionTemplatesAcrDataReferentialAddressDataCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentCommissionTemplatesAcrDataReferentialAddressDataCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 19)
            throw new CopyObjectException("Invalid length for AgentCommissionTemplatesAcrDataReferentialAddressData copybook, length must be less than 19 but length is " + copybookData.length);
               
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
		return "CXGDOTL1";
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
    public boolean isAgentCommissionTemplatesAcrDataReferentialAddressDataPopulated()
        throws CopyObjectException
    {
        if (getAddressType().longValue() != 0)
            return true;
        if (getReferCompCode().trim().length() != 0)
            return true;
        if (getReferAddressId().trim().length() != 0)
            return true;
        if (getReferRecordType().longValue() != 0)
            return true;
        if (getReferAddressType().longValue() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of addressType.
	 * @return the value of addressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressType
     */
    public Long getAddressType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(0, 2)));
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
        replaceBytes(0, 2, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of addressTypeAlfa.
	 * @return the value of addressTypeAlfa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressTypeAlfa
     */
    public String getAddressTypeAlfa()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(0, 2)).trim();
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
        replaceBytes(0, 2, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of referCompCode.
	 * @return the value of referCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferCompCode
     */
    public String getReferCompCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(2, 5)).trim();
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
        replaceBytes(2, 5, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of referAddressId.
	 * @return the value of referAddressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferAddressId
     */
    public String getReferAddressId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(5, 15)).trim();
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
        replaceBytes(5, 15, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of refAddrSpace.
	 * @return the value of refAddrSpace.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefAddrSpace
     */
    public String getRefAddrSpace()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(5, 9)).trim();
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
        replaceBytes(5, 9, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of refAddrAgency.
	 * @return the value of refAddrAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefAddrAgency
     */
    public String getRefAddrAgency()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(9, 15)).trim();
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
        replaceBytes(9, 15, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of referRecordType.
	 * @return the value of referRecordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferRecordType
     */
    public Long getReferRecordType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(15, 17)));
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
        replaceBytes(15, 17, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of referRecordTypeAlfa.
	 * @return the value of referRecordTypeAlfa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferRecordTypeAlfa
     */
    public String getReferRecordTypeAlfa()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(15, 17)).trim();
    }
    	
    /**
     * Set the value of referRecordTypeAlfa.
	 * @param value the new value of referRecordTypeAlfa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferRecordTypeAlfa
     */
    public void setReferRecordTypeAlfa(String value)
        throws CopyObjectException
    {
        validateString("referRecordTypeAlfa", 2, value);
        replaceBytes(15, 17, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of referAddressType.
	 * @return the value of referAddressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferAddressType
     */
    public Long getReferAddressType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(17, 19)));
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
        replaceBytes(17, 19, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of referAddressTypeAlfa.
	 * @return the value of referAddressTypeAlfa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferAddressTypeAlfa
     */
    public String getReferAddressTypeAlfa()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(17, 19)).trim();
    }
    	
    /**
     * Set the value of referAddressTypeAlfa.
	 * @param value the new value of referAddressTypeAlfa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferAddressTypeAlfa
     */
    public void setReferAddressTypeAlfa(String value)
        throws CopyObjectException
    {
        validateString("referAddressTypeAlfa", 2, value);
        replaceBytes(17, 19, convertToHost(Converter.ALPHANUM, 2, 0, value));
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
        addDetail(prefix, "AddressType", detailList);
        addDetail(prefix, "ReferCompCode", detailList);
        addDetail(prefix, "ReferAddressId", detailList);
        addDetail(prefix, "ReferRecordType", detailList);
        addDetail(prefix, "ReferAddressType", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("AddressType", getAddressType());
        builder.append("AddressTypeAlfa", getAddressTypeAlfa());
        builder.append("ReferCompCode", getReferCompCode());
        builder.append("ReferAddressId", getReferAddressId());
        builder.append("RefAddrSpace", getRefAddrSpace());
        builder.append("RefAddrAgency", getRefAddrAgency());
        builder.append("ReferRecordType", getReferRecordType());
        builder.append("ReferRecordTypeAlfa", getReferRecordTypeAlfa());
        builder.append("ReferAddressType", getReferAddressType());
        builder.append("ReferAddressTypeAlfa", getReferAddressTypeAlfa());
        return builder.toString();
	}
}
