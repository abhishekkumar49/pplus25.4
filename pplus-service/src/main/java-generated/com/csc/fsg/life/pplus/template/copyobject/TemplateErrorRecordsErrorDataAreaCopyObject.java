package com.csc.fsg.life.pplus.template.copyobject;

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

import com.csc.fsg.life.pplus.template.bo.TemplateErrorRecordsErrorDataArea;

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
 *  Copy Object class that represents copybook CIUAOER1.
 */
public class TemplateErrorRecordsErrorDataAreaCopyObject
    extends CopyObject 
    implements TemplateErrorRecordsErrorDataArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default TemplateErrorRecordsErrorDataAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public TemplateErrorRecordsErrorDataAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[58];
        setCompanyCode("");
        setAgentId("");
        setContractType("");
        setAgentProf("");
        setErrorCode("");
        setErrorDescription("");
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
	 * Create a TemplateErrorRecordsErrorDataAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public TemplateErrorRecordsErrorDataAreaCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 58)
            throw new CopyObjectException("Invalid length for TemplateErrorRecordsErrorDataArea copybook, length must be less than 58 but length is " + copybookData.length);
               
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
		return "CIUAOER1";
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
    public boolean isTemplateErrorRecordsErrorDataAreaPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getContractType().trim().length() != 0)
            return true;
        if (getAgentProf().trim().length() != 0)
            return true;
        if (getErrorCode().trim().length() != 0)
            return true;
        if (getErrorDescription().trim().length() != 0)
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
     * Get the value of contractType.
	 * @return the value of contractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContractType
     */
    public String getContractType()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(13, 19)).trim();
    }
    	
    /**
     * Set the value of contractType.
	 * @param value the new value of contractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContractType
     */
    public void setContractType(String value)
        throws CopyObjectException
    {
        validateString("contractType", 6, value);
        replaceBytes(13, 19, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of agentProf.
	 * @return the value of agentProf.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProf
     */
    public String getAgentProf()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(19, 22)).trim();
    }
    	
    /**
     * Set the value of agentProf.
	 * @param value the new value of agentProf.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProf
     */
    public void setAgentProf(String value)
        throws CopyObjectException
    {
        validateString("agentProf", 3, value);
        replaceBytes(19, 22, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of errorCode.
	 * @return the value of errorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorCode
     */
    public String getErrorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(22, 26)).trim();
    }
    	
    /**
     * Set the value of errorCode.
	 * @param value the new value of errorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrorCode
     */
    public void setErrorCode(String value)
        throws CopyObjectException
    {
        validateString("errorCode", 4, value);
        replaceBytes(22, 26, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of errorDescription.
	 * @return the value of errorDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorDescription
     */
    public String getErrorDescription()
    {
        return convertFromHost(Converter.ALPHANUM, 32, 0, getBytes(26, 58)).trim();
    }
    	
    /**
     * Set the value of errorDescription.
	 * @param value the new value of errorDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrorDescription
     */
    public void setErrorDescription(String value)
        throws CopyObjectException
    {
        validateString("errorDescription", 32, value);
        replaceBytes(26, 58, convertToHost(Converter.ALPHANUM, 32, 0, value));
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
        addDetail(prefix, "ContractType", detailList);
        addDetail(prefix, "AgentProf", detailList);
        addDetail(prefix, "ErrorCode", detailList);
        addDetail(prefix, "ErrorDescription", detailList);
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
        builder.append("ContractType", getContractType());
        builder.append("AgentProf", getAgentProf());
        builder.append("ErrorCode", getErrorCode());
        builder.append("ErrorDescription", getErrorDescription());
        return builder.toString();
	}
}
