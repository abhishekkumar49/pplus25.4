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

import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAllocationArea;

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
 *  Copy Object class that represents copybook CXGUOAP1.
 */
public class AgentPersonalAllocationAreaCopyObject
    extends CopyObject 
    implements AgentPersonalAllocationArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentPersonalAllocationAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentPersonalAllocationAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[88];
        try {
            setEftPriorityNumber(new Long(0));
            setAllocationType("");
            setAllocationAmount(new Double(0.0));
            setEftAccountType("");
            setTransRouteNum("");
            setAccountNum("");
            setEftStatus("");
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
            setAllocationType(getDefaultString("allocationType", AgentPersonalAllocationArea.class));
            setEftAccountType(getDefaultString("eftAccountType", AgentPersonalAllocationArea.class));
            setEftStatus(getDefaultString("eftStatus", AgentPersonalAllocationArea.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentPersonalAllocationAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentPersonalAllocationAreaCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 88)
            throw new CopyObjectException("Invalid length for AgentPersonalAllocationArea copybook, length must be less than 88 but length is " + copybookData.length);
               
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
		return "CXGUOAP1";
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
    public boolean isAgentPersonalAllocationAreaPopulated()
        throws CopyObjectException
    {
        if (getEftPriorityNumber().longValue() != 0)
            return true;
        if (getAllocationType().trim().length() != 0)
            return true;
        if (getAllocationAmount().doubleValue() != 0.0)
            return true;
        if (getEftAccountType().trim().length() != 0)
            return true;
        if (getTransRouteNum().trim().length() != 0)
            return true;
        if (getAccountNum().trim().length() != 0)
            return true;
        if (getEftStatus().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of eftPriorityNumber.
	 * @return the value of eftPriorityNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEftPriorityNumber
     */
    public Long getEftPriorityNumber()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(0, 2)));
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
        replaceBytes(0, 2, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of allocationType.
	 * @return the value of allocationType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAllocationType
     */
    public String getAllocationType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2, 3)).trim();
    }
    	
    /**
     * Set the value of allocationType.
	 * @param value the new value of allocationType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAllocationType
     */
    public void setAllocationType(String value)
        throws CopyObjectException
    {
        validateString("allocationType", 1, value);
        replaceBytes(2, 3, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of allocationAmount.
	 * @return the value of allocationAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAllocationAmount
     */
    public Double getAllocationAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(3, 9)));
    }
    	
    /**
     * Set the value of allocationAmount.
	 * @param value the new value of allocationAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAllocationAmount
     */
    public void setAllocationAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("allocationAmount", 6, 2, value);
        replaceBytes(3, 9, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of eftAccountType.
	 * @return the value of eftAccountType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEftAccountType
     */
    public String getEftAccountType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9, 10)).trim();
    }
    	
    /**
     * Set the value of eftAccountType.
	 * @param value the new value of eftAccountType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEftAccountType
     */
    public void setEftAccountType(String value)
        throws CopyObjectException
    {
        validateString("eftAccountType", 1, value);
        replaceBytes(9, 10, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of transRouteNum.
	 * @return the value of transRouteNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTransRouteNum
     */
    public String getTransRouteNum()
    {
        return convertFromHost(Converter.ALPHANUM, 9, 0, getBytes(10, 19)).trim();
    }
    	
    /**
     * Set the value of transRouteNum.
	 * @param value the new value of transRouteNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTransRouteNum
     */
    public void setTransRouteNum(String value)
        throws CopyObjectException
    {
        validateString("transRouteNum", 9, value);
        replaceBytes(10, 19, convertToHost(Converter.ALPHANUM, 9, 0, value));
    }
    
    /**
     * Get the value of accountNum.
	 * @return the value of accountNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountNum
     */
    public String getAccountNum()
    {
        return convertFromHost(Converter.ALPHANUM, 68, 0, getBytes(19, 87)).trim();
    }
    	
    /**
     * Set the value of accountNum.
	 * @param value the new value of accountNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccountNum
     */
    public void setAccountNum(String value)
        throws CopyObjectException
    {
        validateString("accountNum", 68, value);
        replaceBytes(19, 87, convertToHost(Converter.ALPHANUM, 68, 0, value));
    }
    
    /**
     * Get the value of eftStatus.
	 * @return the value of eftStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEftStatus
     */
    public String getEftStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(87, 88)).trim();
    }
    	
    /**
     * Set the value of eftStatus.
	 * @param value the new value of eftStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEftStatus
     */
    public void setEftStatus(String value)
        throws CopyObjectException
    {
        validateString("eftStatus", 1, value);
        replaceBytes(87, 88, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("allocationType", getAllocationType(), e);
		validateField("eftAccountType", getEftAccountType(), e);
		validateField("eftStatus", getEftStatus(), e);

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
        addDetail(prefix, "EftPriorityNumber", detailList);
        addDetail(prefix, "AllocationType", detailList);
        addDetail(prefix, "AllocationAmount", detailList);
        addDetail(prefix, "EftAccountType", detailList);
        addDetail(prefix, "TransRouteNum", detailList);
        addDetail(prefix, "AccountNum", detailList);
        addDetail(prefix, "EftStatus", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("EftPriorityNumber", getEftPriorityNumber());
        builder.append("AllocationType", getAllocationType());
        builder.append("AllocationAmount", getAllocationAmount());
        builder.append("EftAccountType", getEftAccountType());
        builder.append("TransRouteNum", getTransRouteNum());
        builder.append("AccountNum", getAccountNum());
        builder.append("EftStatus", getEftStatus());
        return builder.toString();
	}
}
