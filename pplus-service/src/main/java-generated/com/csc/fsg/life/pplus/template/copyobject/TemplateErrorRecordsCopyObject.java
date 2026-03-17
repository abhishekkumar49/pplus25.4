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

import com.csc.fsg.life.pplus.template.bo.TemplateErrorRecords;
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
public class TemplateErrorRecordsCopyObject
    extends CopyObject 
    implements TemplateErrorRecords 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support TemplateErrorRecordsErrorDataArea occurs. */
    private List<TemplateErrorRecordsErrorDataArea> templateErrorRecordsErrorDataArea;

    /**
	 * Default TemplateErrorRecordsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public TemplateErrorRecordsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[29009];
        try {
            setErrorSevertyType("");
            setTotalCount(new Long(0));
            setTotalErrCount(new Long(0));
            templateErrorRecordsErrorDataArea = new FixedSizeArrayList<TemplateErrorRecordsErrorDataArea>(500);
            TemplateErrorRecordsErrorDataAreaCopyObject templateErrorRecordsErrorDataAreaCopyObject = new TemplateErrorRecordsErrorDataAreaCopyObject();
            for (int i=0; i<500; i++) {
                int start = 9 + (i * 58);
                int end = start + 58;
                replaceBytes(start, end, templateErrorRecordsErrorDataAreaCopyObject.toBytes());
            }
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
            //bypass occurs group templateErrorRecordsErrorDataArea
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a TemplateErrorRecordsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public TemplateErrorRecordsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 29009)
            throw new CopyObjectException("Invalid length for TemplateErrorRecords copybook, length must be less than 29009 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        templateErrorRecordsErrorDataArea = new FixedSizeArrayList<TemplateErrorRecordsErrorDataArea>(500);
        for (int i=0; i<500; i++) {
            int start = 9 + (i * 58);
            int end = start + 58;
            TemplateErrorRecordsErrorDataAreaCopyObject templateErrorRecordsErrorDataAreaCopyObject = new TemplateErrorRecordsErrorDataAreaCopyObject(userContext, getBytes(start, end));
            if (templateErrorRecordsErrorDataAreaCopyObject.isTemplateErrorRecordsErrorDataAreaPopulated())
                templateErrorRecordsErrorDataArea.add(templateErrorRecordsErrorDataAreaCopyObject);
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
        for (int i=0; i<templateErrorRecordsErrorDataArea.size(); i++) {
            int start = 9 + (i * 58);
            int end = start + 58;
            replaceBytes(start, end, ((TemplateErrorRecordsErrorDataAreaCopyObject)templateErrorRecordsErrorDataArea.get(i)).toBytes());
        }
        
        TemplateErrorRecordsErrorDataAreaCopyObject templateErrorRecordsErrorDataAreaCopyObject = new TemplateErrorRecordsErrorDataAreaCopyObject();
        for (int i=templateErrorRecordsErrorDataArea.size(); i<500; i++) {
            int start = 9 + (i * 58);
            int end = start + 58;
            replaceBytes(start, end, templateErrorRecordsErrorDataAreaCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of errorSevertyType.
	 * @return the value of errorSevertyType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorSevertyType
     */
    public String getErrorSevertyType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(0, 1)).trim();
    }
    	
    /**
     * Set the value of errorSevertyType.
	 * @param value the new value of errorSevertyType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrorSevertyType
     */
    public void setErrorSevertyType(String value)
        throws CopyObjectException
    {
        validateString("errorSevertyType", 1, value);
        replaceBytes(0, 1, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of totalCount.
	 * @return the value of totalCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTotalCount
     */
    public Long getTotalCount()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 4, 0, getBytes(1, 5)));
    }
    	
    /**
     * Set the value of totalCount.
	 * @param value the new value of totalCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTotalCount
     */
    public void setTotalCount(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("totalCount", 4, 0, value);
        replaceBytes(1, 5, convertToHost(Converter.NUMERIC, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of totalErrCount.
	 * @return the value of totalErrCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTotalErrCount
     */
    public Long getTotalErrCount()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 4, 0, getBytes(5, 9)));
    }
    	
    /**
     * Set the value of totalErrCount.
	 * @param value the new value of totalErrCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTotalErrCount
     */
    public void setTotalErrCount(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("totalErrCount", 4, 0, value);
        replaceBytes(5, 9, convertToHost(Converter.NUMERIC, 4, 0, value.toString()));
    }
    
    /**
     * Get List supporting templateErrorRecordsErrorDataArea occurs.
	 * @return the list supporting templateErrorRecordsErrorDataArea occurs.
	 */
    public List<TemplateErrorRecordsErrorDataArea> getTemplateErrorRecordsErrorDataArea() {
        return templateErrorRecordsErrorDataArea;
    }
    
    /**
     * Create an new instance of TemplateErrorRecordsErrorDataAreaCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public TemplateErrorRecordsErrorDataArea createTemplateErrorRecordsErrorDataArea() 
        throws CopyObjectException
    {
        TemplateErrorRecordsErrorDataAreaCopyObject obj = new TemplateErrorRecordsErrorDataAreaCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of TemplateErrorRecordsErrorDataAreaCopyObject from List supporting templateErrorRecordsErrorDataArea occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeTemplateErrorRecordsErrorDataArea(TemplateErrorRecordsErrorDataArea value) {
        return templateErrorRecordsErrorDataArea.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getTemplateErrorRecordsErrorDataArea(), e);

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
        addDetail(prefix, "ErrorSevertyType", detailList);
        addDetail(prefix, "TotalCount", detailList);
        addDetail(prefix, "TotalErrCount", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "TemplateErrorRecordsErrorDataArea", getTemplateErrorRecordsErrorDataArea()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("ErrorSevertyType", getErrorSevertyType());
        builder.append("TotalCount", getTotalCount());
        builder.append("TotalErrCount", getTotalErrCount());
        builder.append("TemplateErrorRecordsErrorDataArea", getTemplateErrorRecordsErrorDataArea());
        return builder.toString();
	}
}
