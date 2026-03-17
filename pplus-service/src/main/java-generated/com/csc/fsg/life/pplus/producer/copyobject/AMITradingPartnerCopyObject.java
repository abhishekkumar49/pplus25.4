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

import com.csc.fsg.life.pplus.producer.bo.AMITradingPartner;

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
 *  Copy Object class that represents copybook CXGUOBDD.
 */
public class AMITradingPartnerCopyObject
    extends CopyObject 
    implements AMITradingPartner 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AMITradingPartnerCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AMITradingPartnerCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[108];
        setCompanyCode("");
        setAgentId("");
        setClearinghouseName("");
        setTradePartnerIdNum("");
        setStartDate(null);
        setEendDate(null);
        setTimeStamp("");
        setAmiTradingPtnrIdInd("");
        setAmiTradingPtnrStartInd("");
        setAmiEndDateInd("");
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

        initialized = true;
    }

    /**
	 * Create a AMITradingPartnerCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AMITradingPartnerCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 108)
            throw new CopyObjectException("Invalid length for AMITradingPartner copybook, length must be less than 108 but length is " + copybookData.length);
               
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
		return "CXGUOBDD";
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
     * Get the value of clearinghouseName.
	 * @return the value of clearinghouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClearinghouseName
     */
    public String getClearinghouseName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(13, 43)).trim();
    }
    	
    /**
     * Set the value of clearinghouseName.
	 * @param value the new value of clearinghouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClearinghouseName
     */
    public void setClearinghouseName(String value)
        throws CopyObjectException
    {
        validateString("clearinghouseName", 30, value);
        replaceBytes(13, 43, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of tradePartnerIdNum.
	 * @return the value of tradePartnerIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTradePartnerIdNum
     */
    public String getTradePartnerIdNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(43, 63)).trim();
    }
    	
    /**
     * Set the value of tradePartnerIdNum.
	 * @param value the new value of tradePartnerIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTradePartnerIdNum
     */
    public void setTradePartnerIdNum(String value)
        throws CopyObjectException
    {
        validateString("tradePartnerIdNum", 20, value);
        replaceBytes(43, 63, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of startDate.
	 * @return the value of startDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStartDate
     */
    public Date getStartDate()
    {
        return getDate(63, 71);
    }
    	
    /**
     * Set the value of startDate.
	 * @param value the new value of startDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStartDate
     */
    public void setStartDate(Date value)
        throws CopyObjectException
    {
        setDate("startDate", 63, 71, value);
    }
    
    /**
     * Get the value of eendDate.
	 * @return the value of eendDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEendDate
     */
    public Date getEendDate()
    {
        return getDate(71, 79);
    }
    	
    /**
     * Set the value of eendDate.
	 * @param value the new value of eendDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEendDate
     */
    public void setEendDate(Date value)
        throws CopyObjectException
    {
        setDate("eendDate", 71, 79, value);
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(79, 105)).trim();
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
        replaceBytes(79, 105, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of amiTradingPtnrIdInd.
	 * @return the value of amiTradingPtnrIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiTradingPtnrIdInd
     */
    public String getAmiTradingPtnrIdInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(105, 106)).trim();
    }
    	
    /**
     * Set the value of amiTradingPtnrIdInd.
	 * @param value the new value of amiTradingPtnrIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiTradingPtnrIdInd
     */
    public void setAmiTradingPtnrIdInd(String value)
        throws CopyObjectException
    {
        validateString("amiTradingPtnrIdInd", 1, value);
        replaceBytes(105, 106, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiTradingPtnrStartInd.
	 * @return the value of amiTradingPtnrStartInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiTradingPtnrStartInd
     */
    public String getAmiTradingPtnrStartInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(106, 107)).trim();
    }
    	
    /**
     * Set the value of amiTradingPtnrStartInd.
	 * @param value the new value of amiTradingPtnrStartInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiTradingPtnrStartInd
     */
    public void setAmiTradingPtnrStartInd(String value)
        throws CopyObjectException
    {
        validateString("amiTradingPtnrStartInd", 1, value);
        replaceBytes(106, 107, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiEndDateInd.
	 * @return the value of amiEndDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiEndDateInd
     */
    public String getAmiEndDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(107, 108)).trim();
    }
    	
    /**
     * Set the value of amiEndDateInd.
	 * @param value the new value of amiEndDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiEndDateInd
     */
    public void setAmiEndDateInd(String value)
        throws CopyObjectException
    {
        validateString("amiEndDateInd", 1, value);
        replaceBytes(107, 108, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "ClearinghouseName", detailList);
        addDetail(prefix, "TradePartnerIdNum", detailList);
        addDetail(prefix, "StartDate", detailList);
        addDetail(prefix, "EendDate", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "AmiTradingPtnrIdInd", detailList);
        addDetail(prefix, "AmiTradingPtnrStartInd", detailList);
        addDetail(prefix, "AmiEndDateInd", detailList);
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
        builder.append("ClearinghouseName", getClearinghouseName());
        builder.append("TradePartnerIdNum", getTradePartnerIdNum());
        builder.append("StartDate", getStartDate());
        builder.append("EendDate", getEendDate());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("AmiTradingPtnrIdInd", getAmiTradingPtnrIdInd());
        builder.append("AmiTradingPtnrStartInd", getAmiTradingPtnrStartInd());
        builder.append("AmiEndDateInd", getAmiEndDateInd());
        return builder.toString();
	}
}
