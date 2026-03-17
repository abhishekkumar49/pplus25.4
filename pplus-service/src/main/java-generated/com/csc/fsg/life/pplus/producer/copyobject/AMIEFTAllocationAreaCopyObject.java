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

import com.csc.fsg.life.pplus.producer.bo.AMIEFTAllocationArea;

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
 *  Copy Object class that represents copybook CXGUOEFT.
 */
public class AMIEFTAllocationAreaCopyObject
    extends CopyObject 
    implements AMIEFTAllocationArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AMIEFTAllocationAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AMIEFTAllocationAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[133];
        try {
            setCompanyCode("");
            setAgentId("");
            setEftPriorityNumber(new Long(0));
            setAllocationType("");
            setAllocationAmount(new Double(0.0));
            setEftAccountType("");
            setTransRouteNum("");
            setAccountNum("");
            setEftStatus("");
            setTimeStamp("");
            setAmiAllocationTypeInd("");
            setAmiAllocationAmountInd("");
            setAmiEftAccountTypeInd("");
            setAmiTransRouteNumInd("");
            setAmiAccountNumberInd("");
            setAmiEftStatusInd("");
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
	 * Create a AMIEFTAllocationAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AMIEFTAllocationAreaCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 133)
            throw new CopyObjectException("Invalid length for AMIEFTAllocationArea copybook, length must be less than 133 but length is " + copybookData.length);
               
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
		return "CXGUOEFT";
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
     * Get the value of eftPriorityNumber.
	 * @return the value of eftPriorityNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEftPriorityNumber
     */
    public Long getEftPriorityNumber()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(13, 15)));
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
        replaceBytes(13, 15, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of allocationType.
	 * @return the value of allocationType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAllocationType
     */
    public String getAllocationType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(15, 16)).trim();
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
        replaceBytes(15, 16, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of allocationAmount.
	 * @return the value of allocationAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAllocationAmount
     */
    public Double getAllocationAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(16, 22)));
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
        replaceBytes(16, 22, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of eftAccountType.
	 * @return the value of eftAccountType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEftAccountType
     */
    public String getEftAccountType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(22, 23)).trim();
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
        replaceBytes(22, 23, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of transRouteNum.
	 * @return the value of transRouteNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTransRouteNum
     */
    public String getTransRouteNum()
    {
        return convertFromHost(Converter.ALPHANUM, 9, 0, getBytes(23, 32)).trim();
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
        replaceBytes(23, 32, convertToHost(Converter.ALPHANUM, 9, 0, value));
    }
    
    /**
     * Get the value of accountNum.
	 * @return the value of accountNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountNum
     */
    public String getAccountNum()
    {
        return convertFromHost(Converter.ALPHANUM, 68, 0, getBytes(32, 100)).trim();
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
        replaceBytes(32, 100, convertToHost(Converter.ALPHANUM, 68, 0, value));
    }
    
    /**
     * Get the value of eftStatus.
	 * @return the value of eftStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEftStatus
     */
    public String getEftStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(100, 101)).trim();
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
        replaceBytes(100, 101, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(101, 127)).trim();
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
        replaceBytes(101, 127, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of amiAllocationTypeInd.
	 * @return the value of amiAllocationTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiAllocationTypeInd
     */
    public String getAmiAllocationTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(127, 128)).trim();
    }
    	
    /**
     * Set the value of amiAllocationTypeInd.
	 * @param value the new value of amiAllocationTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiAllocationTypeInd
     */
    public void setAmiAllocationTypeInd(String value)
        throws CopyObjectException
    {
        validateString("amiAllocationTypeInd", 1, value);
        replaceBytes(127, 128, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiAllocationAmountInd.
	 * @return the value of amiAllocationAmountInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiAllocationAmountInd
     */
    public String getAmiAllocationAmountInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(128, 129)).trim();
    }
    	
    /**
     * Set the value of amiAllocationAmountInd.
	 * @param value the new value of amiAllocationAmountInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiAllocationAmountInd
     */
    public void setAmiAllocationAmountInd(String value)
        throws CopyObjectException
    {
        validateString("amiAllocationAmountInd", 1, value);
        replaceBytes(128, 129, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiEftAccountTypeInd.
	 * @return the value of amiEftAccountTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiEftAccountTypeInd
     */
    public String getAmiEftAccountTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(129, 130)).trim();
    }
    	
    /**
     * Set the value of amiEftAccountTypeInd.
	 * @param value the new value of amiEftAccountTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiEftAccountTypeInd
     */
    public void setAmiEftAccountTypeInd(String value)
        throws CopyObjectException
    {
        validateString("amiEftAccountTypeInd", 1, value);
        replaceBytes(129, 130, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiTransRouteNumInd.
	 * @return the value of amiTransRouteNumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiTransRouteNumInd
     */
    public String getAmiTransRouteNumInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(130, 131)).trim();
    }
    	
    /**
     * Set the value of amiTransRouteNumInd.
	 * @param value the new value of amiTransRouteNumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiTransRouteNumInd
     */
    public void setAmiTransRouteNumInd(String value)
        throws CopyObjectException
    {
        validateString("amiTransRouteNumInd", 1, value);
        replaceBytes(130, 131, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiAccountNumberInd.
	 * @return the value of amiAccountNumberInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiAccountNumberInd
     */
    public String getAmiAccountNumberInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(131, 132)).trim();
    }
    	
    /**
     * Set the value of amiAccountNumberInd.
	 * @param value the new value of amiAccountNumberInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiAccountNumberInd
     */
    public void setAmiAccountNumberInd(String value)
        throws CopyObjectException
    {
        validateString("amiAccountNumberInd", 1, value);
        replaceBytes(131, 132, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiEftStatusInd.
	 * @return the value of amiEftStatusInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiEftStatusInd
     */
    public String getAmiEftStatusInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(132, 133)).trim();
    }
    	
    /**
     * Set the value of amiEftStatusInd.
	 * @param value the new value of amiEftStatusInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiEftStatusInd
     */
    public void setAmiEftStatusInd(String value)
        throws CopyObjectException
    {
        validateString("amiEftStatusInd", 1, value);
        replaceBytes(132, 133, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "EftPriorityNumber", detailList);
        addDetail(prefix, "AllocationType", detailList);
        addDetail(prefix, "AllocationAmount", detailList);
        addDetail(prefix, "EftAccountType", detailList);
        addDetail(prefix, "TransRouteNum", detailList);
        addDetail(prefix, "AccountNum", detailList);
        addDetail(prefix, "EftStatus", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "AmiAllocationTypeInd", detailList);
        addDetail(prefix, "AmiAllocationAmountInd", detailList);
        addDetail(prefix, "AmiEftAccountTypeInd", detailList);
        addDetail(prefix, "AmiTransRouteNumInd", detailList);
        addDetail(prefix, "AmiAccountNumberInd", detailList);
        addDetail(prefix, "AmiEftStatusInd", detailList);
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
        builder.append("EftPriorityNumber", getEftPriorityNumber());
        builder.append("AllocationType", getAllocationType());
        builder.append("AllocationAmount", getAllocationAmount());
        builder.append("EftAccountType", getEftAccountType());
        builder.append("TransRouteNum", getTransRouteNum());
        builder.append("AccountNum", getAccountNum());
        builder.append("EftStatus", getEftStatus());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("AmiAllocationTypeInd", getAmiAllocationTypeInd());
        builder.append("AmiAllocationAmountInd", getAmiAllocationAmountInd());
        builder.append("AmiEftAccountTypeInd", getAmiEftAccountTypeInd());
        builder.append("AmiTransRouteNumInd", getAmiTransRouteNumInd());
        builder.append("AmiAccountNumberInd", getAmiAccountNumberInd());
        builder.append("AmiEftStatusInd", getAmiEftStatusInd());
        return builder.toString();
	}
}
