package com.csc.fsg.life.pplus.policy.copyobject;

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

import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionServicingAgentsInfo;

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
 *  Copy Object class that represents copybook CXGDOPCI.
 */
public class PolicyCommissionServicingAgentsInfoCopyObject
    extends CopyObject 
    implements PolicyCommissionServicingAgentsInfo 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PolicyCommissionServicingAgentsInfoCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyCommissionServicingAgentsInfoCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[30];
        setServicingAgentId("");
        setServicingAgentProfile("");
        setServProdEffDate(null);
        setServProdTermDate(null);
        setDefaultServProd("");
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
	 * Create a PolicyCommissionServicingAgentsInfoCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyCommissionServicingAgentsInfoCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 30)
            throw new CopyObjectException("Invalid length for PolicyCommissionServicingAgentsInfo copybook, length must be less than 30 but length is " + copybookData.length);
               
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
		return "CXGDOPCI";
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
    public boolean isPolicyCommissionServicingAgentsInfoPopulated()
        throws CopyObjectException
    {
        if (getServicingAgentId().trim().length() != 0)
            return true;
        if (getServicingAgentProfile().trim().length() != 0)
            return true;
        if (getServProdEffDate() != null)
            return true;
        if (getServProdTermDate() != null)
            return true;
        if (getDefaultServProd().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of servicingAgentId.
	 * @return the value of servicingAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgentId
     */
    public String getServicingAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(0, 10)).trim();
    }
    	
    /**
     * Set the value of servicingAgentId.
	 * @param value the new value of servicingAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServicingAgentId
     */
    public void setServicingAgentId(String value)
        throws CopyObjectException
    {
        validateString("servicingAgentId", 10, value);
        replaceBytes(0, 10, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of servicingAgentProfile.
	 * @return the value of servicingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgentProfile
     */
    public String getServicingAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(10, 13)).trim();
    }
    	
    /**
     * Set the value of servicingAgentProfile.
	 * @param value the new value of servicingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServicingAgentProfile
     */
    public void setServicingAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("servicingAgentProfile", 3, value);
        replaceBytes(10, 13, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of servProdEffDate.
	 * @return the value of servProdEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServProdEffDate
     */
    public Date getServProdEffDate()
    {
        return getDate(13, 21);
    }
    	
    /**
     * Set the value of servProdEffDate.
	 * @param value the new value of servProdEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServProdEffDate
     */
    public void setServProdEffDate(Date value)
        throws CopyObjectException
    {
        setDate("servProdEffDate", 13, 21, value);
    }
    
    /**
     * Get the value of servProdTermDate.
	 * @return the value of servProdTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServProdTermDate
     */
    public Date getServProdTermDate()
    {
        return getDate(21, 29);
    }
    	
    /**
     * Set the value of servProdTermDate.
	 * @param value the new value of servProdTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServProdTermDate
     */
    public void setServProdTermDate(Date value)
        throws CopyObjectException
    {
        setDate("servProdTermDate", 21, 29, value);
    }
    
    /**
     * Get the value of defaultServProd.
	 * @return the value of defaultServProd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDefaultServProd
     */
    public String getDefaultServProd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(29, 30)).trim();
    }
    	
    /**
     * Set the value of defaultServProd.
	 * @param value the new value of defaultServProd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDefaultServProd
     */
    public void setDefaultServProd(String value)
        throws CopyObjectException
    {
        validateString("defaultServProd", 1, value);
        replaceBytes(29, 30, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "ServicingAgentId", detailList);
        addDetail(prefix, "ServicingAgentProfile", detailList);
        addDetail(prefix, "ServProdEffDate", detailList);
        addDetail(prefix, "ServProdTermDate", detailList);
        addDetail(prefix, "DefaultServProd", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("ServicingAgentId", getServicingAgentId());
        builder.append("ServicingAgentProfile", getServicingAgentProfile());
        builder.append("ServProdEffDate", getServProdEffDate());
        builder.append("ServProdTermDate", getServProdTermDate());
        builder.append("DefaultServProd", getDefaultServProd());
        return builder.toString();
	}
}
