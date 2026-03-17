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

import com.csc.fsg.life.pplus.policy.bo.AgentCommissionAdvUpdBillingData;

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
 *  Copy Object class that represents copybook CXGDOCA1.
 */
public class AgentCommissionAdvUpdBillingDataCopyObject
    extends CopyObject 
    implements AgentCommissionAdvUpdBillingData 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentCommissionAdvUpdBillingDataCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentCommissionAdvUpdBillingDataCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[37];
        try {
            setAdvUpdateBilling("");
            setAdvHierLevel(new Long(0));
            setAdvAgentId("");
            setAdvAgentProfile("");
            setAdvSuperiorAgentId("");
            setAdvSuperiorAgentProfile("");
            setAdvEffectiveDte(null);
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
	 * Create a AgentCommissionAdvUpdBillingDataCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentCommissionAdvUpdBillingDataCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 37)
            throw new CopyObjectException("Invalid length for AgentCommissionAdvUpdBillingData copybook, length must be less than 37 but length is " + copybookData.length);
               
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
		return "CXGDOCA1";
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
    public boolean isAgentCommissionAdvUpdBillingDataPopulated()
        throws CopyObjectException
    {
        if (getAdvUpdateBilling().trim().length() != 0)
            return true;
        if (getAdvHierLevel().longValue() != 0)
            return true;
        if (getAdvAgentId().trim().length() != 0)
            return true;
        if (getAdvAgentProfile().trim().length() != 0)
            return true;
        if (getAdvSuperiorAgentId().trim().length() != 0)
            return true;
        if (getAdvSuperiorAgentProfile().trim().length() != 0)
            return true;
        if (getAdvEffectiveDte() != null)
            return true;
        return false;
    }
    
    /**
     * Get the value of advUpdateBilling.
	 * @return the value of advUpdateBilling.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvUpdateBilling
     */
    public String getAdvUpdateBilling()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(0, 1)).trim();
    }
    	
    /**
     * Set the value of advUpdateBilling.
	 * @param value the new value of advUpdateBilling.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvUpdateBilling
     */
    public void setAdvUpdateBilling(String value)
        throws CopyObjectException
    {
        validateString("advUpdateBilling", 1, value);
        replaceBytes(0, 1, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of advHierLevel.
	 * @return the value of advHierLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvHierLevel
     */
    public Long getAdvHierLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(1, 3)));
    }
    	
    /**
     * Set the value of advHierLevel.
	 * @param value the new value of advHierLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvHierLevel
     */
    public void setAdvHierLevel(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("advHierLevel", 2, 0, value);
        replaceBytes(1, 3, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of advAgentId.
	 * @return the value of advAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvAgentId
     */
    public String getAdvAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of advAgentId.
	 * @param value the new value of advAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvAgentId
     */
    public void setAdvAgentId(String value)
        throws CopyObjectException
    {
        validateString("advAgentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of advAgentProfile.
	 * @return the value of advAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvAgentProfile
     */
    public String getAdvAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(13, 16)).trim();
    }
    	
    /**
     * Set the value of advAgentProfile.
	 * @param value the new value of advAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvAgentProfile
     */
    public void setAdvAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("advAgentProfile", 3, value);
        replaceBytes(13, 16, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of advSuperiorAgentId.
	 * @return the value of advSuperiorAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvSuperiorAgentId
     */
    public String getAdvSuperiorAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(16, 26)).trim();
    }
    	
    /**
     * Set the value of advSuperiorAgentId.
	 * @param value the new value of advSuperiorAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvSuperiorAgentId
     */
    public void setAdvSuperiorAgentId(String value)
        throws CopyObjectException
    {
        validateString("advSuperiorAgentId", 10, value);
        replaceBytes(16, 26, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of advSuperiorAgentProfile.
	 * @return the value of advSuperiorAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvSuperiorAgentProfile
     */
    public String getAdvSuperiorAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(26, 29)).trim();
    }
    	
    /**
     * Set the value of advSuperiorAgentProfile.
	 * @param value the new value of advSuperiorAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvSuperiorAgentProfile
     */
    public void setAdvSuperiorAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("advSuperiorAgentProfile", 3, value);
        replaceBytes(26, 29, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of advEffectiveDte.
	 * @return the value of advEffectiveDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvEffectiveDte
     */
    public Date getAdvEffectiveDte()
    {
        return getDate(29, 37);
    }
    	
    /**
     * Set the value of advEffectiveDte.
	 * @param value the new value of advEffectiveDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvEffectiveDte
     */
    public void setAdvEffectiveDte(Date value)
        throws CopyObjectException
    {
        setDate("advEffectiveDte", 29, 37, value);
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
        addDetail(prefix, "AdvUpdateBilling", detailList);
        addDetail(prefix, "AdvHierLevel", detailList);
        addDetail(prefix, "AdvAgentId", detailList);
        addDetail(prefix, "AdvAgentProfile", detailList);
        addDetail(prefix, "AdvSuperiorAgentId", detailList);
        addDetail(prefix, "AdvSuperiorAgentProfile", detailList);
        addDetail(prefix, "AdvEffectiveDte", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("AdvUpdateBilling", getAdvUpdateBilling());
        builder.append("AdvHierLevel", getAdvHierLevel());
        builder.append("AdvAgentId", getAdvAgentId());
        builder.append("AdvAgentProfile", getAdvAgentProfile());
        builder.append("AdvSuperiorAgentId", getAdvSuperiorAgentId());
        builder.append("AdvSuperiorAgentProfile", getAdvSuperiorAgentProfile());
        builder.append("AdvEffectiveDte", getAdvEffectiveDte());
        return builder.toString();
	}
}
