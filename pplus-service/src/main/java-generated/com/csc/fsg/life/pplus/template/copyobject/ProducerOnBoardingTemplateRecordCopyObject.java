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

import com.csc.fsg.life.pplus.template.bo.ProducerOnBoardingTemplateRecord;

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
 *  Copy Object class that represents copybook CIUAOBGT.
 */
public class ProducerOnBoardingTemplateRecordCopyObject
    extends CopyObject 
    implements ProducerOnBoardingTemplateRecord 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProducerOnBoardingTemplateRecordCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerOnBoardingTemplateRecordCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[99];
        setMstrCompanyCode("");
        setMstrAgentId("");
        setCompanyCode("");
        setAgentId("");
        setRequestType("");
        setRequestStatus("");
        setResults("");
        setBgcSubmitDate(null);
        setBgcCompletionDate(null);
        setVendor("");
        setTimeStamp("");
        setLastChgOperator("");
        setLastChgDate(null);
        setTemplateInd("");
        setTemplate("");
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
        setRequestType(getDefaultString("requestType", ProducerOnBoardingTemplateRecord.class));
        setRequestStatus(getDefaultString("requestStatus", ProducerOnBoardingTemplateRecord.class));
        setResults(getDefaultString("results", ProducerOnBoardingTemplateRecord.class));
        setVendor(getDefaultString("vendor", ProducerOnBoardingTemplateRecord.class));

        initialized = true;
    }

    /**
	 * Create a ProducerOnBoardingTemplateRecordCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerOnBoardingTemplateRecordCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 99)
            throw new CopyObjectException("Invalid length for ProducerOnBoardingTemplateRecord copybook, length must be less than 99 but length is " + copybookData.length);
               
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
		return "CIUAOBGT";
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
     * Get the value of mstrCompanyCode.
	 * @return the value of mstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrCompanyCode
     */
    public String getMstrCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of mstrCompanyCode.
	 * @param value the new value of mstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMstrCompanyCode
     */
    public void setMstrCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("mstrCompanyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of mstrAgentId.
	 * @return the value of mstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrAgentId
     */
    public String getMstrAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of mstrAgentId.
	 * @param value the new value of mstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMstrAgentId
     */
    public void setMstrAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("mstrAgentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(13, 16)).trim();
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
        replaceBytes(13, 16, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(16, 26)).trim();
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
        replaceBytes(16, 26, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of requestType.
	 * @return the value of requestType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRequestType
     */
    public String getRequestType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(26, 27)).trim();
    }
    	
    /**
     * Set the value of requestType.
	 * @param value the new value of requestType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRequestType
     */
    public void setRequestType(String value)
        throws CopyObjectException
    {
        validateString("requestType", 1, value);
        replaceBytes(26, 27, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of requestStatus.
	 * @return the value of requestStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRequestStatus
     */
    public String getRequestStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(27, 28)).trim();
    }
    	
    /**
     * Set the value of requestStatus.
	 * @param value the new value of requestStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRequestStatus
     */
    public void setRequestStatus(String value)
        throws CopyObjectException
    {
        validateString("requestStatus", 1, value);
        replaceBytes(27, 28, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of results.
	 * @return the value of results.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setResults
     */
    public String getResults()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(28, 29)).trim();
    }
    	
    /**
     * Set the value of results.
	 * @param value the new value of results.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getResults
     */
    public void setResults(String value)
        throws CopyObjectException
    {
        validateString("results", 1, value);
        replaceBytes(28, 29, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of bgcSubmitDate.
	 * @return the value of bgcSubmitDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBgcSubmitDate
     */
    public Date getBgcSubmitDate()
    {
        return getDate(29, 37);
    }
    	
    /**
     * Set the value of bgcSubmitDate.
	 * @param value the new value of bgcSubmitDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBgcSubmitDate
     */
    public void setBgcSubmitDate(Date value)
        throws CopyObjectException
    {
        setDate("bgcSubmitDate", 29, 37, value);
    }
    
    /**
     * Get the value of bgcCompletionDate.
	 * @return the value of bgcCompletionDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBgcCompletionDate
     */
    public Date getBgcCompletionDate()
    {
        return getDate(37, 45);
    }
    	
    /**
     * Set the value of bgcCompletionDate.
	 * @param value the new value of bgcCompletionDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBgcCompletionDate
     */
    public void setBgcCompletionDate(Date value)
        throws CopyObjectException
    {
        setDate("bgcCompletionDate", 37, 45, value);
    }
    
    /**
     * Get the value of vendor.
	 * @return the value of vendor.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setVendor
     */
    public String getVendor()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(45, 46)).trim();
    }
    	
    /**
     * Set the value of vendor.
	 * @param value the new value of vendor.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getVendor
     */
    public void setVendor(String value)
        throws CopyObjectException
    {
        validateString("vendor", 1, value);
        replaceBytes(45, 46, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(46, 72)).trim();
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
        replaceBytes(46, 72, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of lastChgOperator.
	 * @return the value of lastChgOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChgOperator
     */
    public String getLastChgOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(72, 80)).trim();
    }
    	
    /**
     * Set the value of lastChgOperator.
	 * @param value the new value of lastChgOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChgOperator
     */
    public void setLastChgOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChgOperator", 8, value);
        replaceBytes(72, 80, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChgDate.
	 * @return the value of lastChgDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChgDate
     */
    public Date getLastChgDate()
    {
        return getDate(80, 88);
    }
    	
    /**
     * Set the value of lastChgDate.
	 * @param value the new value of lastChgDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChgDate
     */
    public void setLastChgDate(Date value)
        throws CopyObjectException
    {
        setDate("lastChgDate", 80, 88, value);
    }
    
    /**
     * Get the value of templateInd.
	 * @return the value of templateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTemplateInd
     */
    public String getTemplateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(88, 89)).trim();
    }
    	
    /**
     * Set the value of templateInd.
	 * @param value the new value of templateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTemplateInd
     */
    public void setTemplateInd(String value)
        throws CopyObjectException
    {
        validateString("templateInd", 1, value);
        replaceBytes(88, 89, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of template.
	 * @return the value of template.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTemplate
     */
    public String getTemplate()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(89, 99)).trim();
    }
    	
    /**
     * Set the value of template.
	 * @param value the new value of template.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTemplate
     */
    public void setTemplate(String value)
        throws CopyObjectException
    {
        validateString("template", 10, value);
        replaceBytes(89, 99, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("requestType", getRequestType(), e);
		validateField("requestStatus", getRequestStatus(), e);
		validateField("results", getResults(), e);
		validateField("vendor", getVendor(), e);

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
        addDetail(prefix, "MstrCompanyCode", detailList);
        addDetail(prefix, "MstrAgentId", detailList);
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "RequestType", detailList);
        addDetail(prefix, "RequestStatus", detailList);
        addDetail(prefix, "Results", detailList);
        addDetail(prefix, "BgcSubmitDate", detailList);
        addDetail(prefix, "BgcCompletionDate", detailList);
        addDetail(prefix, "Vendor", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "LastChgOperator", detailList);
        addDetail(prefix, "LastChgDate", detailList);
        addDetail(prefix, "TemplateInd", detailList);
        addDetail(prefix, "Template", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("MstrCompanyCode", getMstrCompanyCode());
        builder.append("MstrAgentId", getMstrAgentId());
        builder.append("CompanyCode", getCompanyCode());
        builder.append("AgentId", getAgentId());
        builder.append("RequestType", getRequestType());
        builder.append("RequestStatus", getRequestStatus());
        builder.append("Results", getResults());
        builder.append("BgcSubmitDate", getBgcSubmitDate());
        builder.append("BgcCompletionDate", getBgcCompletionDate());
        builder.append("Vendor", getVendor());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("LastChgOperator", getLastChgOperator());
        builder.append("LastChgDate", getLastChgDate());
        builder.append("TemplateInd", getTemplateInd());
        builder.append("Template", getTemplate());
        return builder.toString();
	}
}
