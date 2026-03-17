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

import com.csc.fsg.life.pplus.producer.bo.AgreementFlexCompData;
import com.csc.fsg.life.pplus.producer.bo.AgreementFlexCompDataFlexCompData;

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
 *  Copy Object class that represents copybook CXGDOCMF.
 */
public class AgreementFlexCompDataCopyObject
    extends CopyObject 
    implements AgreementFlexCompData 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support AgreementFlexCompDataFlexCompData occurs. */
    private List<AgreementFlexCompDataFlexCompData> agreementFlexCompDataFlexCompData;

    /**
	 * Default AgreementFlexCompDataCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgreementFlexCompDataCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[1311];
        setCompanyCode("");
        setAgentId("");
        setAgentProfile("");
        try {
        	setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
        } catch(Exception e) { 
            throw new CopyObjectException(e.getMessage()); 
        }
        agreementFlexCompDataFlexCompData = new FixedSizeArrayList<AgreementFlexCompDataFlexCompData>(99);
        AgreementFlexCompDataFlexCompDataCopyObject agreementFlexCompDataFlexCompDataCopyObject = new AgreementFlexCompDataFlexCompDataCopyObject();
        for (int i=0; i<99; i++) {
            int start = 24 + (i * 13);
            int end = start + 13;
            replaceBytes(start, end, agreementFlexCompDataFlexCompDataCopyObject.toBytes());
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
        //bypass occurs group agreementFlexCompDataFlexCompData

        initialized = true;
    }

    /**
	 * Create a AgreementFlexCompDataCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgreementFlexCompDataCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 1311)
            throw new CopyObjectException("Invalid length for AgreementFlexCompData copybook, length must be less than 1311 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agreementFlexCompDataFlexCompData = new FixedSizeArrayList<AgreementFlexCompDataFlexCompData>(99);
        for (int i=0; i<99; i++) {
            int start = 24 + (i * 13);
            int end = start + 13;
            AgreementFlexCompDataFlexCompDataCopyObject agreementFlexCompDataFlexCompDataCopyObject = new AgreementFlexCompDataFlexCompDataCopyObject(userContext, getBytes(start, end));
            if (agreementFlexCompDataFlexCompDataCopyObject.isAgreementFlexCompDataFlexCompDataPopulated())
                agreementFlexCompDataFlexCompData.add(agreementFlexCompDataFlexCompDataCopyObject);
            else
                break;
        }
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CXGDOCMF";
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
        for (int i=0; i<agreementFlexCompDataFlexCompData.size(); i++) {
            int start = 24 + (i * 13);
            int end = start + 13;
            replaceBytes(start, end, ((AgreementFlexCompDataFlexCompDataCopyObject)agreementFlexCompDataFlexCompData.get(i)).toBytes());
        }
        
        AgreementFlexCompDataFlexCompDataCopyObject agreementFlexCompDataFlexCompDataCopyObject = new AgreementFlexCompDataFlexCompDataCopyObject();
        for (int i=agreementFlexCompDataFlexCompData.size(); i<99; i++) {
            int start = 24 + (i * 13);
            int end = start + 13;
            replaceBytes(start, end, agreementFlexCompDataFlexCompDataCopyObject.toBytes());
        }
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
     * Get the value of terminationDate.
	 * @return the value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationDate
     */
    public Date getTerminationDate()
    {
        return getDate(16, 24);
    }
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value)
        throws CopyObjectException
    {
        setDate("terminationDate", 16, 24, value);
    }
    
    /**
     * Get List supporting agreementFlexCompDataFlexCompData occurs.
	 * @return the list supporting agreementFlexCompDataFlexCompData occurs.
	 */
    public List<AgreementFlexCompDataFlexCompData> getAgreementFlexCompDataFlexCompData() {
        return agreementFlexCompDataFlexCompData;
    }
    
    /**
     * Create an new instance of AgreementFlexCompDataFlexCompDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgreementFlexCompDataFlexCompData createAgreementFlexCompDataFlexCompData() 
        throws CopyObjectException
    {
        AgreementFlexCompDataFlexCompDataCopyObject obj = new AgreementFlexCompDataFlexCompDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgreementFlexCompDataFlexCompDataCopyObject from List supporting agreementFlexCompDataFlexCompData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgreementFlexCompDataFlexCompData(AgreementFlexCompDataFlexCompData value) {
        return agreementFlexCompDataFlexCompData.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getAgreementFlexCompDataFlexCompData(), e);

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
        addDetail(prefix, "TerminationDate", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgreementFlexCompDataFlexCompData", getAgreementFlexCompDataFlexCompData()));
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
        builder.append("TerminationDate", getTerminationDate());
        builder.append("AgreementFlexCompDataFlexCompData", getAgreementFlexCompDataFlexCompData());
        return builder.toString();
	}
}
