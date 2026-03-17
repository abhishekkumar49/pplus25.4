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

import com.csc.fsg.life.pplus.producer.bo.AMICommissionOption;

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
 *  Copy Object class that represents copybook CXGDOPLN.
 */
public class AMICommissionOptionCopyObject
    extends CopyObject 
    implements AMICommissionOption 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AMICommissionOptionCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AMICommissionOptionCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[47];
        setCompanyCode("");
        setAgentId("");
        setPlanCode("");
        setLastChangeOperator("");
        setLastChangeDate(null);
        setCommOptionInd1("");
        setCommOptionInd2("");
        setCommOptionInd3("");
        setCommOptionInd4("");
        setCommOptionInd5("");
        setCommOptionInd6("");
        setAmiCommOptionInd1("");
        setAmiCommOptionInd2("");
        setAmiCommOptionInd3("");
        setAmiCommOptionInd4("");
        setAmiCommOptionInd5("");
        setAmiCommOptionInd6("");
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
	 * Create a AMICommissionOptionCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AMICommissionOptionCopyObject(UserContext userContext, byte[] copybookData) 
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
            throw new CopyObjectException("Invalid length for AMICommissionOption copybook, length must be less than 47 but length is " + copybookData.length);
               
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
		return "CXGDOPLN";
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
     * Get the value of planCode.
	 * @return the value of planCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanCode
     */
    public String getPlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(13, 19)).trim();
    }
    	
    /**
     * Set the value of planCode.
	 * @param value the new value of planCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanCode
     */
    public void setPlanCode(String value)
        throws CopyObjectException
    {
        validateString("planCode", 6, value);
        replaceBytes(13, 19, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(19, 27)).trim();
    }
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChangeOperator", 8, value);
        replaceBytes(19, 27, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(27, 35);
    }
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value)
        throws CopyObjectException
    {
        setDate("lastChangeDate", 27, 35, value);
    }
    
    /**
     * Get the value of commOptionInd1.
	 * @return the value of commOptionInd1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommOptionInd1
     */
    public String getCommOptionInd1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(35, 36)).trim();
    }
    	
    /**
     * Set the value of commOptionInd1.
	 * @param value the new value of commOptionInd1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommOptionInd1
     */
    public void setCommOptionInd1(String value)
        throws CopyObjectException
    {
        validateString("commOptionInd1", 1, value);
        replaceBytes(35, 36, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commOptionInd2.
	 * @return the value of commOptionInd2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommOptionInd2
     */
    public String getCommOptionInd2()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(36, 37)).trim();
    }
    	
    /**
     * Set the value of commOptionInd2.
	 * @param value the new value of commOptionInd2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommOptionInd2
     */
    public void setCommOptionInd2(String value)
        throws CopyObjectException
    {
        validateString("commOptionInd2", 1, value);
        replaceBytes(36, 37, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commOptionInd3.
	 * @return the value of commOptionInd3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommOptionInd3
     */
    public String getCommOptionInd3()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(37, 38)).trim();
    }
    	
    /**
     * Set the value of commOptionInd3.
	 * @param value the new value of commOptionInd3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommOptionInd3
     */
    public void setCommOptionInd3(String value)
        throws CopyObjectException
    {
        validateString("commOptionInd3", 1, value);
        replaceBytes(37, 38, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commOptionInd4.
	 * @return the value of commOptionInd4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommOptionInd4
     */
    public String getCommOptionInd4()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(38, 39)).trim();
    }
    	
    /**
     * Set the value of commOptionInd4.
	 * @param value the new value of commOptionInd4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommOptionInd4
     */
    public void setCommOptionInd4(String value)
        throws CopyObjectException
    {
        validateString("commOptionInd4", 1, value);
        replaceBytes(38, 39, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commOptionInd5.
	 * @return the value of commOptionInd5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommOptionInd5
     */
    public String getCommOptionInd5()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(39, 40)).trim();
    }
    	
    /**
     * Set the value of commOptionInd5.
	 * @param value the new value of commOptionInd5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommOptionInd5
     */
    public void setCommOptionInd5(String value)
        throws CopyObjectException
    {
        validateString("commOptionInd5", 1, value);
        replaceBytes(39, 40, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commOptionInd6.
	 * @return the value of commOptionInd6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommOptionInd6
     */
    public String getCommOptionInd6()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(40, 41)).trim();
    }
    	
    /**
     * Set the value of commOptionInd6.
	 * @param value the new value of commOptionInd6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommOptionInd6
     */
    public void setCommOptionInd6(String value)
        throws CopyObjectException
    {
        validateString("commOptionInd6", 1, value);
        replaceBytes(40, 41, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiCommOptionInd1.
	 * @return the value of amiCommOptionInd1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiCommOptionInd1
     */
    public String getAmiCommOptionInd1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(41, 42)).trim();
    }
    	
    /**
     * Set the value of amiCommOptionInd1.
	 * @param value the new value of amiCommOptionInd1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiCommOptionInd1
     */
    public void setAmiCommOptionInd1(String value)
        throws CopyObjectException
    {
        validateString("amiCommOptionInd1", 1, value);
        replaceBytes(41, 42, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiCommOptionInd2.
	 * @return the value of amiCommOptionInd2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiCommOptionInd2
     */
    public String getAmiCommOptionInd2()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(42, 43)).trim();
    }
    	
    /**
     * Set the value of amiCommOptionInd2.
	 * @param value the new value of amiCommOptionInd2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiCommOptionInd2
     */
    public void setAmiCommOptionInd2(String value)
        throws CopyObjectException
    {
        validateString("amiCommOptionInd2", 1, value);
        replaceBytes(42, 43, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiCommOptionInd3.
	 * @return the value of amiCommOptionInd3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiCommOptionInd3
     */
    public String getAmiCommOptionInd3()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(43, 44)).trim();
    }
    	
    /**
     * Set the value of amiCommOptionInd3.
	 * @param value the new value of amiCommOptionInd3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiCommOptionInd3
     */
    public void setAmiCommOptionInd3(String value)
        throws CopyObjectException
    {
        validateString("amiCommOptionInd3", 1, value);
        replaceBytes(43, 44, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiCommOptionInd4.
	 * @return the value of amiCommOptionInd4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiCommOptionInd4
     */
    public String getAmiCommOptionInd4()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(44, 45)).trim();
    }
    	
    /**
     * Set the value of amiCommOptionInd4.
	 * @param value the new value of amiCommOptionInd4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiCommOptionInd4
     */
    public void setAmiCommOptionInd4(String value)
        throws CopyObjectException
    {
        validateString("amiCommOptionInd4", 1, value);
        replaceBytes(44, 45, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiCommOptionInd5.
	 * @return the value of amiCommOptionInd5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiCommOptionInd5
     */
    public String getAmiCommOptionInd5()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(45, 46)).trim();
    }
    	
    /**
     * Set the value of amiCommOptionInd5.
	 * @param value the new value of amiCommOptionInd5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiCommOptionInd5
     */
    public void setAmiCommOptionInd5(String value)
        throws CopyObjectException
    {
        validateString("amiCommOptionInd5", 1, value);
        replaceBytes(45, 46, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiCommOptionInd6.
	 * @return the value of amiCommOptionInd6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiCommOptionInd6
     */
    public String getAmiCommOptionInd6()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(46, 47)).trim();
    }
    	
    /**
     * Set the value of amiCommOptionInd6.
	 * @param value the new value of amiCommOptionInd6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiCommOptionInd6
     */
    public void setAmiCommOptionInd6(String value)
        throws CopyObjectException
    {
        validateString("amiCommOptionInd6", 1, value);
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
        addDetail(prefix, "PlanCode", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "CommOptionInd1", detailList);
        addDetail(prefix, "CommOptionInd2", detailList);
        addDetail(prefix, "CommOptionInd3", detailList);
        addDetail(prefix, "CommOptionInd4", detailList);
        addDetail(prefix, "CommOptionInd5", detailList);
        addDetail(prefix, "CommOptionInd6", detailList);
        addDetail(prefix, "AmiCommOptionInd1", detailList);
        addDetail(prefix, "AmiCommOptionInd2", detailList);
        addDetail(prefix, "AmiCommOptionInd3", detailList);
        addDetail(prefix, "AmiCommOptionInd4", detailList);
        addDetail(prefix, "AmiCommOptionInd5", detailList);
        addDetail(prefix, "AmiCommOptionInd6", detailList);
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
        builder.append("PlanCode", getPlanCode());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("CommOptionInd1", getCommOptionInd1());
        builder.append("CommOptionInd2", getCommOptionInd2());
        builder.append("CommOptionInd3", getCommOptionInd3());
        builder.append("CommOptionInd4", getCommOptionInd4());
        builder.append("CommOptionInd5", getCommOptionInd5());
        builder.append("CommOptionInd6", getCommOptionInd6());
        builder.append("AmiCommOptionInd1", getAmiCommOptionInd1());
        builder.append("AmiCommOptionInd2", getAmiCommOptionInd2());
        builder.append("AmiCommOptionInd3", getAmiCommOptionInd3());
        builder.append("AmiCommOptionInd4", getAmiCommOptionInd4());
        builder.append("AmiCommOptionInd5", getAmiCommOptionInd5());
        builder.append("AmiCommOptionInd6", getAmiCommOptionInd6());
        return builder.toString();
	}
}
