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

import com.csc.fsg.life.pplus.producer.bo.StateTaxExemptions;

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
 *  Copy Object class that represents copybook CIUAOSTX.
 */
public class StateTaxExemptionsCopyObject
    extends CopyObject 
    implements StateTaxExemptions 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default StateTaxExemptionsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public StateTaxExemptionsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[32];
        try {
            setCompanyCode("");
            setAgentId("");
            setStateCode("");
            setStateExemptIndicator("");
            setOverridePercent(new Double(0.0));
            setExemptionTermDate(null);
            setAmiStateExemptInd("");
            setAmiOverridePercentInd("");
            setAmiExemptionTermDateInd("");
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
	 * Create a StateTaxExemptionsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public StateTaxExemptionsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 32)
            throw new CopyObjectException("Invalid length for StateTaxExemptions copybook, length must be less than 32 but length is " + copybookData.length);
               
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
		return "CIUAOSTX";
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
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(13, 16)).trim();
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
        replaceBytes(13, 16, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of stateExemptIndicator.
	 * @return the value of stateExemptIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateExemptIndicator
     */
    public String getStateExemptIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(16, 17)).trim();
    }
    	
    /**
     * Set the value of stateExemptIndicator.
	 * @param value the new value of stateExemptIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStateExemptIndicator
     */
    public void setStateExemptIndicator(String value)
        throws CopyObjectException
    {
        validateString("stateExemptIndicator", 1, value);
        replaceBytes(16, 17, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of overridePercent.
	 * @return the value of overridePercent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverridePercent
     */
    public Double getOverridePercent()
    {
        return new Double(convertFromHost(Converter.SPACKED, 4, 4, getBytes(17, 21)));
    }
    	
    /**
     * Set the value of overridePercent.
	 * @param value the new value of overridePercent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOverridePercent
     */
    public void setOverridePercent(Double value)
        throws CopyObjectException
    {
        validateDouble("overridePercent", 4, 4, value);
        replaceBytes(17, 21, convertToHost(Converter.SPACKED, 4, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of exemptionTermDate.
	 * @return the value of exemptionTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExemptionTermDate
     */
    public Date getExemptionTermDate()
    {
        return getDate(21, 29);
    }
    	
    /**
     * Set the value of exemptionTermDate.
	 * @param value the new value of exemptionTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getExemptionTermDate
     */
    public void setExemptionTermDate(Date value)
        throws CopyObjectException
    {
        setDate("exemptionTermDate", 21, 29, value);
    }
    
    /**
     * Get the value of amiStateExemptInd.
	 * @return the value of amiStateExemptInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiStateExemptInd
     */
    public String getAmiStateExemptInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(29, 30)).trim();
    }
    	
    /**
     * Set the value of amiStateExemptInd.
	 * @param value the new value of amiStateExemptInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiStateExemptInd
     */
    public void setAmiStateExemptInd(String value)
        throws CopyObjectException
    {
        validateString("amiStateExemptInd", 1, value);
        replaceBytes(29, 30, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiOverridePercentInd.
	 * @return the value of amiOverridePercentInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiOverridePercentInd
     */
    public String getAmiOverridePercentInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(30, 31)).trim();
    }
    	
    /**
     * Set the value of amiOverridePercentInd.
	 * @param value the new value of amiOverridePercentInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiOverridePercentInd
     */
    public void setAmiOverridePercentInd(String value)
        throws CopyObjectException
    {
        validateString("amiOverridePercentInd", 1, value);
        replaceBytes(30, 31, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiExemptionTermDateInd.
	 * @return the value of amiExemptionTermDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiExemptionTermDateInd
     */
    public String getAmiExemptionTermDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(31, 32)).trim();
    }
    	
    /**
     * Set the value of amiExemptionTermDateInd.
	 * @param value the new value of amiExemptionTermDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiExemptionTermDateInd
     */
    public void setAmiExemptionTermDateInd(String value)
        throws CopyObjectException
    {
        validateString("amiExemptionTermDateInd", 1, value);
        replaceBytes(31, 32, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "StateCode", detailList);
        addDetail(prefix, "StateExemptIndicator", detailList);
        addDetail(prefix, "OverridePercent", detailList);
        addDetail(prefix, "ExemptionTermDate", detailList);
        addDetail(prefix, "AmiStateExemptInd", detailList);
        addDetail(prefix, "AmiOverridePercentInd", detailList);
        addDetail(prefix, "AmiExemptionTermDateInd", detailList);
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
        builder.append("StateCode", getStateCode());
        builder.append("StateExemptIndicator", getStateExemptIndicator());
        builder.append("OverridePercent", getOverridePercent());
        builder.append("ExemptionTermDate", getExemptionTermDate());
        builder.append("AmiStateExemptInd", getAmiStateExemptInd());
        builder.append("AmiOverridePercentInd", getAmiOverridePercentInd());
        builder.append("AmiExemptionTermDateInd", getAmiExemptionTermDateInd());
        return builder.toString();
	}
}
