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

import com.csc.fsg.life.pplus.producer.bo.ProducerDistFinancialMaintenanceRecord;
import com.csc.fsg.life.pplus.producer.bo.ProducerDistFinancialMaintenanceRecordBasicRecordBefore;
import com.csc.fsg.life.pplus.producer.bo.ProducerDistFinancialMaintenanceRecordBasicRecordAfter;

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
 *  Copy Object class that represents copybook CXGDOHSU.
 */
public class ProducerDistFinancialMaintenanceRecordCopyObject
    extends CopyObject 
    implements ProducerDistFinancialMaintenanceRecord 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
    
    /** Object to support ProducerDistFinancialMaintenanceRecordBasicRecordBefore external group. */
    private ProducerDistFinancialMaintenanceRecordBasicRecordBeforeCopyObject producerDistFinancialMaintenanceRecordBasicRecordBeforeCopyObject;
    
    /** Object to support ProducerDistFinancialMaintenanceRecordBasicRecordAfter external group. */
    private ProducerDistFinancialMaintenanceRecordBasicRecordAfterCopyObject producerDistFinancialMaintenanceRecordBasicRecordAfterCopyObject;

    /**
	 * Default ProducerDistFinancialMaintenanceRecordCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerDistFinancialMaintenanceRecordCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[39001];
        setRecordInd("");
        producerDistFinancialMaintenanceRecordBasicRecordBeforeCopyObject = new ProducerDistFinancialMaintenanceRecordBasicRecordBeforeCopyObject();
        replaceBytes(1, 19501, producerDistFinancialMaintenanceRecordBasicRecordBeforeCopyObject.toBytes());
        producerDistFinancialMaintenanceRecordBasicRecordAfterCopyObject = new ProducerDistFinancialMaintenanceRecordBasicRecordAfterCopyObject();
        replaceBytes(19501, 39001, producerDistFinancialMaintenanceRecordBasicRecordAfterCopyObject.toBytes());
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
        producerDistFinancialMaintenanceRecordBasicRecordBeforeCopyObject.init(userContext);
        replaceBytes(1, 19501, producerDistFinancialMaintenanceRecordBasicRecordBeforeCopyObject.toBytes());
        producerDistFinancialMaintenanceRecordBasicRecordAfterCopyObject.init(userContext);
        replaceBytes(19501, 39001, producerDistFinancialMaintenanceRecordBasicRecordAfterCopyObject.toBytes());

        initialized = true;
    }

    /**
	 * Create a ProducerDistFinancialMaintenanceRecordCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerDistFinancialMaintenanceRecordCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 39001)
            throw new CopyObjectException("Invalid length for ProducerDistFinancialMaintenanceRecord copybook, length must be less than 39001 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        producerDistFinancialMaintenanceRecordBasicRecordBeforeCopyObject = new ProducerDistFinancialMaintenanceRecordBasicRecordBeforeCopyObject(userContext, getBytes(1, 19501));
        producerDistFinancialMaintenanceRecordBasicRecordAfterCopyObject = new ProducerDistFinancialMaintenanceRecordBasicRecordAfterCopyObject(userContext, getBytes(19501, 39001));
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CXGDOHSU";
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
        replaceBytes(1, 19501, producerDistFinancialMaintenanceRecordBasicRecordBeforeCopyObject.toBytes());
        replaceBytes(19501, 39001, producerDistFinancialMaintenanceRecordBasicRecordAfterCopyObject.toBytes());
        return bytes;
    }
    
    /**
     * Get the value of recordInd.
	 * @return the value of recordInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecordInd
     */
    public String getRecordInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(0, 1)).trim();
    }
    	
    /**
     * Set the value of recordInd.
	 * @param value the new value of recordInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRecordInd
     */
    public void setRecordInd(String value)
        throws CopyObjectException
    {
        validateString("recordInd", 1, value);
        replaceBytes(0, 1, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     *  Get Object to support ProducerDistFinancialMaintenanceRecordBasicRecordBefore external group.
	 *  @return the Object to support ProducerDistFinancialMaintenanceRecordBasicRecordBefore external group.
	 *  @see #setProducerDistFinancialMaintenanceRecordBasicRecordBefore
     */
    public ProducerDistFinancialMaintenanceRecordBasicRecordBefore getProducerDistFinancialMaintenanceRecordBasicRecordBefore() {
        return producerDistFinancialMaintenanceRecordBasicRecordBeforeCopyObject;
    }
    
    /**
     *  Set Object to support ProducerDistFinancialMaintenanceRecordBasicRecordBefore external group.
	 *  @param value The new value for the support object.
	 *  @see #getProducerDistFinancialMaintenanceRecordBasicRecordBefore
     */
    public void setProducerDistFinancialMaintenanceRecordBasicRecordBefore(ProducerDistFinancialMaintenanceRecordBasicRecordBefore value) {
        producerDistFinancialMaintenanceRecordBasicRecordBeforeCopyObject = (ProducerDistFinancialMaintenanceRecordBasicRecordBeforeCopyObject)value;
    }
    
    /**
     *  Get Object to support ProducerDistFinancialMaintenanceRecordBasicRecordAfter external group.
	 *  @return the Object to support ProducerDistFinancialMaintenanceRecordBasicRecordAfter external group.
	 *  @see #setProducerDistFinancialMaintenanceRecordBasicRecordAfter
     */
    public ProducerDistFinancialMaintenanceRecordBasicRecordAfter getProducerDistFinancialMaintenanceRecordBasicRecordAfter() {
        return producerDistFinancialMaintenanceRecordBasicRecordAfterCopyObject;
    }
    
    /**
     *  Set Object to support ProducerDistFinancialMaintenanceRecordBasicRecordAfter external group.
	 *  @param value The new value for the support object.
	 *  @see #getProducerDistFinancialMaintenanceRecordBasicRecordAfter
     */
    public void setProducerDistFinancialMaintenanceRecordBasicRecordAfter(ProducerDistFinancialMaintenanceRecordBasicRecordAfter value) {
        producerDistFinancialMaintenanceRecordBasicRecordAfterCopyObject = (ProducerDistFinancialMaintenanceRecordBasicRecordAfterCopyObject)value;
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate((CopyObject)getProducerDistFinancialMaintenanceRecordBasicRecordBefore(), e);
        validate((CopyObject)getProducerDistFinancialMaintenanceRecordBasicRecordAfter(), e);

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
        addDetail(prefix, "RecordInd", detailList);
        if (getProducerDistFinancialMaintenanceRecordBasicRecordBefore() != null)
		    detailList.addAll(((CopyObject)getProducerDistFinancialMaintenanceRecordBasicRecordBefore()).toDetailList(prefix + "ProducerDistFinancialMaintenanceRecordBasicRecordBefore."));
        if (getProducerDistFinancialMaintenanceRecordBasicRecordAfter() != null)
		    detailList.addAll(((CopyObject)getProducerDistFinancialMaintenanceRecordBasicRecordAfter()).toDetailList(prefix + "ProducerDistFinancialMaintenanceRecordBasicRecordAfter."));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("RecordInd", getRecordInd());
        builder.append("ProducerDistFinancialMaintenanceRecordBasicRecordBefore", getProducerDistFinancialMaintenanceRecordBasicRecordBefore());
        builder.append("ProducerDistFinancialMaintenanceRecordBasicRecordAfter", getProducerDistFinancialMaintenanceRecordBasicRecordAfter());
        return builder.toString();
	}
}
