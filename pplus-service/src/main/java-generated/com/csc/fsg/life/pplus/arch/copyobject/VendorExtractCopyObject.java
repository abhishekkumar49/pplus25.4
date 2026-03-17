package com.csc.fsg.life.pplus.arch.copyobject;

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

import com.csc.fsg.life.pplus.arch.bo.VendorExtract;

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
 *  Copy Object class that represents copybook CIUAOVXT.
 */
public class VendorExtractCopyObject
    extends CopyObject 
    implements VendorExtract 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default VendorExtractCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public VendorExtractCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[120];
        setVendorId("");
        setExtractType("");
        setCourseId("");
        setVendorCourseId("");
        setExtractFrequencyCode("");
        setNextExtractDate(null);
        setLastExtractDate(null);
        setLastChgOperator("");
        setLastChgDate(null);
        setTimeStamp("");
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
	 * Create a VendorExtractCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public VendorExtractCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 120)
            throw new CopyObjectException("Invalid length for VendorExtract copybook, length must be less than 120 but length is " + copybookData.length);
               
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
		return "CIUAOVXT";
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
     * Get the value of vendorId.
	 * @return the value of vendorId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setVendorId
     */
    public String getVendorId()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(0, 2)).trim();
    }
    	
    /**
     * Set the value of vendorId.
	 * @param value the new value of vendorId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getVendorId
     */
    public void setVendorId(String value)
        throws CopyObjectException
    {
        validateString("vendorId", 2, value);
        replaceBytes(0, 2, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of extractType.
	 * @return the value of extractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExtractType
     */
    public String getExtractType()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(2, 4)).trim();
    }
    	
    /**
     * Set the value of extractType.
	 * @param value the new value of extractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getExtractType
     */
    public void setExtractType(String value)
        throws CopyObjectException
    {
        validateString("extractType", 2, value);
        replaceBytes(2, 4, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of courseId.
	 * @return the value of courseId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCourseId
     */
    public String getCourseId()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(4, 10)).trim();
    }
    	
    /**
     * Set the value of courseId.
	 * @param value the new value of courseId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCourseId
     */
    public void setCourseId(String value)
        throws CopyObjectException
    {
        validateString("courseId", 6, value);
        replaceBytes(4, 10, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of vendorCourseId.
	 * @return the value of vendorCourseId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setVendorCourseId
     */
    public String getVendorCourseId()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(10, 60)).trim();
    }
    	
    /**
     * Set the value of vendorCourseId.
	 * @param value the new value of vendorCourseId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getVendorCourseId
     */
    public void setVendorCourseId(String value)
        throws CopyObjectException
    {
        validateString("vendorCourseId", 50, value);
        replaceBytes(10, 60, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
     * Get the value of extractFrequencyCode.
	 * @return the value of extractFrequencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExtractFrequencyCode
     */
    public String getExtractFrequencyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(60, 62)).trim();
    }
    	
    /**
     * Set the value of extractFrequencyCode.
	 * @param value the new value of extractFrequencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getExtractFrequencyCode
     */
    public void setExtractFrequencyCode(String value)
        throws CopyObjectException
    {
        validateString("extractFrequencyCode", 2, value);
        replaceBytes(60, 62, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of nextExtractDate.
	 * @return the value of nextExtractDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextExtractDate
     */
    public Date getNextExtractDate()
    {
        return getDate(62, 70);
    }
    	
    /**
     * Set the value of nextExtractDate.
	 * @param value the new value of nextExtractDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextExtractDate
     */
    public void setNextExtractDate(Date value)
        throws CopyObjectException
    {
        setDate("nextExtractDate", 62, 70, value);
    }
    
    /**
     * Get the value of lastExtractDate.
	 * @return the value of lastExtractDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastExtractDate
     */
    public Date getLastExtractDate()
    {
        return getDate(70, 78);
    }
    	
    /**
     * Set the value of lastExtractDate.
	 * @param value the new value of lastExtractDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastExtractDate
     */
    public void setLastExtractDate(Date value)
        throws CopyObjectException
    {
        setDate("lastExtractDate", 70, 78, value);
    }
    
    /**
     * Get the value of lastChgOperator.
	 * @return the value of lastChgOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChgOperator
     */
    public String getLastChgOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(78, 86)).trim();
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
        replaceBytes(78, 86, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChgDate.
	 * @return the value of lastChgDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChgDate
     */
    public Date getLastChgDate()
    {
        return getDate(86, 94);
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
        setDate("lastChgDate", 86, 94, value);
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(94, 120)).trim();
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
        replaceBytes(94, 120, convertToHost(Converter.ALPHANUM, 26, 0, value));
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
        addDetail(prefix, "VendorId", detailList);
        addDetail(prefix, "ExtractType", detailList);
        addDetail(prefix, "CourseId", detailList);
        addDetail(prefix, "VendorCourseId", detailList);
        addDetail(prefix, "ExtractFrequencyCode", detailList);
        addDetail(prefix, "NextExtractDate", detailList);
        addDetail(prefix, "LastExtractDate", detailList);
        addDetail(prefix, "LastChgOperator", detailList);
        addDetail(prefix, "LastChgDate", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("VendorId", getVendorId());
        builder.append("ExtractType", getExtractType());
        builder.append("CourseId", getCourseId());
        builder.append("VendorCourseId", getVendorCourseId());
        builder.append("ExtractFrequencyCode", getExtractFrequencyCode());
        builder.append("NextExtractDate", getNextExtractDate());
        builder.append("LastExtractDate", getLastExtractDate());
        builder.append("LastChgOperator", getLastChgOperator());
        builder.append("LastChgDate", getLastChgDate());
        builder.append("TimeStamp", getTimeStamp());
        return builder.toString();
	}
}
