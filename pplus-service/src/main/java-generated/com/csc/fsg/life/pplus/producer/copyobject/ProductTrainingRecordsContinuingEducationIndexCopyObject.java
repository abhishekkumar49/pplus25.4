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

import com.csc.fsg.life.pplus.producer.bo.ProductTrainingRecordsContinuingEducationIndex;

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
 *  Copy Object class that represents copybook CXGDODTG.
 */
public class ProductTrainingRecordsContinuingEducationIndexCopyObject
    extends CopyObject 
    implements ProductTrainingRecordsContinuingEducationIndex 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProductTrainingRecordsContinuingEducationIndexCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProductTrainingRecordsContinuingEducationIndexCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[28];
        try {
            setContinuingEducationState("");
            setContinuingEducationCourse("");
            setContinuingEducationEffDate(null);
            setContinuingEducationExpDate(null);
            setContinuingEducationHours(new Long(0));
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
	 * Create a ProductTrainingRecordsContinuingEducationIndexCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProductTrainingRecordsContinuingEducationIndexCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 28)
            throw new CopyObjectException("Invalid length for ProductTrainingRecordsContinuingEducationIndex copybook, length must be less than 28 but length is " + copybookData.length);
               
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
		return "CXGDODTG";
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
    public boolean isProductTrainingRecordsContinuingEducationIndexPopulated()
        throws CopyObjectException
    {
        if (getContinuingEducationState().trim().length() != 0)
            return true;
        if (getContinuingEducationCourse().trim().length() != 0)
            return true;
        if (getContinuingEducationEffDate() != null)
            return true;
        if (getContinuingEducationExpDate() != null)
            return true;
        if (getContinuingEducationHours().longValue() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of continuingEducationState.
	 * @return the value of continuingEducationState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContinuingEducationState
     */
    public String getContinuingEducationState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of continuingEducationState.
	 * @param value the new value of continuingEducationState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContinuingEducationState
     */
    public void setContinuingEducationState(String value)
        throws CopyObjectException
    {
        validateString("continuingEducationState", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of continuingEducationCourse.
	 * @return the value of continuingEducationCourse.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContinuingEducationCourse
     */
    public String getContinuingEducationCourse()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(3, 9)).trim();
    }
    	
    /**
     * Set the value of continuingEducationCourse.
	 * @param value the new value of continuingEducationCourse.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContinuingEducationCourse
     */
    public void setContinuingEducationCourse(String value)
        throws CopyObjectException
    {
        validateString("continuingEducationCourse", 6, value);
        replaceBytes(3, 9, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of continuingEducationEffDate.
	 * @return the value of continuingEducationEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContinuingEducationEffDate
     */
    public Date getContinuingEducationEffDate()
    {
        return getDate(9, 17);
    }
    	
    /**
     * Set the value of continuingEducationEffDate.
	 * @param value the new value of continuingEducationEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContinuingEducationEffDate
     */
    public void setContinuingEducationEffDate(Date value)
        throws CopyObjectException
    {
        setDate("continuingEducationEffDate", 9, 17, value);
    }
    
    /**
     * Get the value of continuingEducationExpDate.
	 * @return the value of continuingEducationExpDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContinuingEducationExpDate
     */
    public Date getContinuingEducationExpDate()
    {
        return getDate(17, 25);
    }
    	
    /**
     * Set the value of continuingEducationExpDate.
	 * @param value the new value of continuingEducationExpDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContinuingEducationExpDate
     */
    public void setContinuingEducationExpDate(Date value)
        throws CopyObjectException
    {
        setDate("continuingEducationExpDate", 17, 25, value);
    }
    
    /**
     * Get the value of continuingEducationHours.
	 * @return the value of continuingEducationHours.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContinuingEducationHours
     */
    public Long getContinuingEducationHours()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(25, 28)));
    }
    	
    /**
     * Set the value of continuingEducationHours.
	 * @param value the new value of continuingEducationHours.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContinuingEducationHours
     */
    public void setContinuingEducationHours(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("continuingEducationHours", 3, 0, value);
        replaceBytes(25, 28, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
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
        addDetail(prefix, "ContinuingEducationState", detailList);
        addDetail(prefix, "ContinuingEducationCourse", detailList);
        addDetail(prefix, "ContinuingEducationEffDate", detailList);
        addDetail(prefix, "ContinuingEducationExpDate", detailList);
        addDetail(prefix, "ContinuingEducationHours", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("ContinuingEducationState", getContinuingEducationState());
        builder.append("ContinuingEducationCourse", getContinuingEducationCourse());
        builder.append("ContinuingEducationEffDate", getContinuingEducationEffDate());
        builder.append("ContinuingEducationExpDate", getContinuingEducationExpDate());
        builder.append("ContinuingEducationHours", getContinuingEducationHours());
        return builder.toString();
	}
}
