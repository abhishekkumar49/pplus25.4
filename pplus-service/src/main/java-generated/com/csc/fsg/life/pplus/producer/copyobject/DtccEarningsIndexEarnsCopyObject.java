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

import com.csc.fsg.life.pplus.producer.bo.DtccEarningsIndexEarns;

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
 *  Copy Object class that represents copybook CXGDOAEP.
 */
public class DtccEarningsIndexEarnsCopyObject
    extends CopyObject 
    implements DtccEarningsIndexEarns 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default DtccEarningsIndexEarnsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public DtccEarningsIndexEarnsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[52];
        try {
            setCompanyCode("");
            setAgentId("");
            setAgentProfile("");
            setSegmentId("");
            setPeriodEndDate(null);
            setBusinessCode(new Long(0));
            setLevel1FirstYear(new Double(0.0));
            setOverwriteFirstYear(new Double(0.0));
            setLevel1Renewals(new Double(0.0));
            setOverwriteRenewals(new Double(0.0));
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
	 * Create a DtccEarningsIndexEarnsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public DtccEarningsIndexEarnsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 52)
            throw new CopyObjectException("Invalid length for DtccEarningsIndexEarns copybook, length must be less than 52 but length is " + copybookData.length);
               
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
		return "CXGDOAEP";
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
    public boolean isDtccEarningsIndexEarnsPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getAgentProfile().trim().length() != 0)
            return true;
        if (getSegmentId().trim().length() != 0)
            return true;
        if (getPeriodEndDate() != null)
            return true;
        if (getBusinessCode().longValue() != 0)
            return true;
        if (getLevel1FirstYear().doubleValue() != 0.0)
            return true;
        if (getOverwriteFirstYear().doubleValue() != 0.0)
            return true;
        if (getLevel1Renewals().doubleValue() != 0.0)
            return true;
        if (getOverwriteRenewals().doubleValue() != 0.0)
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
     * Get the value of segmentId.
	 * @return the value of segmentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSegmentId
     */
    public String getSegmentId()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(16, 18)).trim();
    }
    	
    /**
     * Set the value of segmentId.
	 * @param value the new value of segmentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSegmentId
     */
    public void setSegmentId(String value)
        throws CopyObjectException
    {
        validateString("segmentId", 2, value);
        replaceBytes(16, 18, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of periodEndDate.
	 * @return the value of periodEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPeriodEndDate
     */
    public Date getPeriodEndDate()
    {
        return getDate(18, 26);
    }
    	
    /**
     * Set the value of periodEndDate.
	 * @param value the new value of periodEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPeriodEndDate
     */
    public void setPeriodEndDate(Date value)
        throws CopyObjectException
    {
        setDate("periodEndDate", 18, 26, value);
    }
    
    /**
     * Get the value of businessCode.
	 * @return the value of businessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBusinessCode
     */
    public Long getBusinessCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(26, 28)));
    }
    	
    /**
     * Set the value of businessCode.
	 * @param value the new value of businessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBusinessCode
     */
    public void setBusinessCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("businessCode", 2, 0, value);
        replaceBytes(26, 28, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of level1FirstYear.
	 * @return the value of level1FirstYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1FirstYear
     */
    public Double getLevel1FirstYear()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(28, 34)));
    }
    	
    /**
     * Set the value of level1FirstYear.
	 * @param value the new value of level1FirstYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1FirstYear
     */
    public void setLevel1FirstYear(Double value)
        throws CopyObjectException
    {
        validateDouble("level1FirstYear", 6, 2, value);
        replaceBytes(28, 34, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of overwriteFirstYear.
	 * @return the value of overwriteFirstYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverwriteFirstYear
     */
    public Double getOverwriteFirstYear()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(34, 40)));
    }
    	
    /**
     * Set the value of overwriteFirstYear.
	 * @param value the new value of overwriteFirstYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOverwriteFirstYear
     */
    public void setOverwriteFirstYear(Double value)
        throws CopyObjectException
    {
        validateDouble("overwriteFirstYear", 6, 2, value);
        replaceBytes(34, 40, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of level1Renewals.
	 * @return the value of level1Renewals.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1Renewals
     */
    public Double getLevel1Renewals()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(40, 46)));
    }
    	
    /**
     * Set the value of level1Renewals.
	 * @param value the new value of level1Renewals.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1Renewals
     */
    public void setLevel1Renewals(Double value)
        throws CopyObjectException
    {
        validateDouble("level1Renewals", 6, 2, value);
        replaceBytes(40, 46, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of overwriteRenewals.
	 * @return the value of overwriteRenewals.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverwriteRenewals
     */
    public Double getOverwriteRenewals()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(46, 52)));
    }
    	
    /**
     * Set the value of overwriteRenewals.
	 * @param value the new value of overwriteRenewals.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOverwriteRenewals
     */
    public void setOverwriteRenewals(Double value)
        throws CopyObjectException
    {
        validateDouble("overwriteRenewals", 6, 2, value);
        replaceBytes(46, 52, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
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
        addDetail(prefix, "SegmentId", detailList);
        addDetail(prefix, "PeriodEndDate", detailList);
        addDetail(prefix, "BusinessCode", detailList);
        addDetail(prefix, "Level1FirstYear", detailList);
        addDetail(prefix, "OverwriteFirstYear", detailList);
        addDetail(prefix, "Level1Renewals", detailList);
        addDetail(prefix, "OverwriteRenewals", detailList);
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
        builder.append("SegmentId", getSegmentId());
        builder.append("PeriodEndDate", getPeriodEndDate());
        builder.append("BusinessCode", getBusinessCode());
        builder.append("Level1FirstYear", getLevel1FirstYear());
        builder.append("OverwriteFirstYear", getOverwriteFirstYear());
        builder.append("Level1Renewals", getLevel1Renewals());
        builder.append("OverwriteRenewals", getOverwriteRenewals());
        return builder.toString();
	}
}
