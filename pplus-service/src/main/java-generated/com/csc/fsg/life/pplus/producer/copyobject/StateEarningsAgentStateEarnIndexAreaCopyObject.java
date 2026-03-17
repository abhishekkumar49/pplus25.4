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

import com.csc.fsg.life.pplus.producer.bo.StateEarningsAgentStateEarnIndexArea;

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
 *  Copy Object class that represents copybook CXGDOSTE.
 */
public class StateEarningsAgentStateEarnIndexAreaCopyObject
    extends CopyObject 
    implements StateEarningsAgentStateEarnIndexArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default StateEarningsAgentStateEarnIndexAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public StateEarningsAgentStateEarnIndexAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[44];
        try {
            setCompanyCode("");
            setAgentId("");
            setStateCode("");
            setSegmentId("");
            setPeriodEndDate(null);
            setPeriodEndDateR(null);
            setStEarningsAmount(new Double(0.0));
            setBasisAmount(new Double(0.0));
            setWithholdingAmount(new Double(0.0));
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
            setStateCode(getDefaultString("stateCode", StateEarningsAgentStateEarnIndexArea.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a StateEarningsAgentStateEarnIndexAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public StateEarningsAgentStateEarnIndexAreaCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 44)
            throw new CopyObjectException("Invalid length for StateEarningsAgentStateEarnIndexArea copybook, length must be less than 44 but length is " + copybookData.length);
               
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
		return "CXGDOSTE";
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
    public boolean isStateEarningsAgentStateEarnIndexAreaPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getStateCode().trim().length() != 0)
            return true;
        if (getSegmentId().trim().length() != 0)
            return true;
        if (getPeriodEndDate() != null)
            return true;
        if (getPeriodEndDateR() != null)
            return true;
        if (getStEarningsAmount().doubleValue() != 0.0)
            return true;
        if (getBasisAmount().doubleValue() != 0.0)
            return true;
        if (getWithholdingAmount().doubleValue() != 0.0)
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
     * Get the value of periodEndDateR.
	 * @return the value of periodEndDateR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPeriodEndDateR
     */
    public Date getPeriodEndDateR()
    {
        return getDate(18, 26);
    }
    	
    /**
     * Set the value of periodEndDateR.
	 * @param value the new value of periodEndDateR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPeriodEndDateR
     */
    public void setPeriodEndDateR(Date value)
        throws CopyObjectException
    {
        setDate("periodEndDateR", 18, 26, value);
    }
    
    /**
     * Get the value of stEarningsAmount.
	 * @return the value of stEarningsAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStEarningsAmount
     */
    public Double getStEarningsAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(26, 32)));
    }
    	
    /**
     * Set the value of stEarningsAmount.
	 * @param value the new value of stEarningsAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStEarningsAmount
     */
    public void setStEarningsAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("stEarningsAmount", 6, 2, value);
        replaceBytes(26, 32, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of basisAmount.
	 * @return the value of basisAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBasisAmount
     */
    public Double getBasisAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(32, 38)));
    }
    	
    /**
     * Set the value of basisAmount.
	 * @param value the new value of basisAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBasisAmount
     */
    public void setBasisAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("basisAmount", 6, 2, value);
        replaceBytes(32, 38, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of withholdingAmount.
	 * @return the value of withholdingAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWithholdingAmount
     */
    public Double getWithholdingAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(38, 44)));
    }
    	
    /**
     * Set the value of withholdingAmount.
	 * @param value the new value of withholdingAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWithholdingAmount
     */
    public void setWithholdingAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("withholdingAmount", 6, 2, value);
        replaceBytes(38, 44, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("stateCode", getStateCode(), e);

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
        addDetail(prefix, "SegmentId", detailList);
        addDetail(prefix, "PeriodEndDate", detailList);
        addDetail(prefix, "PeriodEndDateR", detailList);
        addDetail(prefix, "StEarningsAmount", detailList);
        addDetail(prefix, "BasisAmount", detailList);
        addDetail(prefix, "WithholdingAmount", detailList);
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
        builder.append("SegmentId", getSegmentId());
        builder.append("PeriodEndDate", getPeriodEndDate());
        builder.append("PeriodEndDateR", getPeriodEndDateR());
        builder.append("StEarningsAmount", getStEarningsAmount());
        builder.append("BasisAmount", getBasisAmount());
        builder.append("WithholdingAmount", getWithholdingAmount());
        return builder.toString();
	}
}
