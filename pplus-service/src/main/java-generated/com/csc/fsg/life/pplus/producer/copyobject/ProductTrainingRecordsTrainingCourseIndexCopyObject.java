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

import com.csc.fsg.life.pplus.producer.bo.ProductTrainingRecordsTrainingCourseIndex;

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
public class ProductTrainingRecordsTrainingCourseIndexCopyObject
    extends CopyObject 
    implements ProductTrainingRecordsTrainingCourseIndex 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProductTrainingRecordsTrainingCourseIndexCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProductTrainingRecordsTrainingCourseIndexCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[50];
        try {
            setTrainingCourseStateCode("");
            setTrainingCourseProductLine("");
            setTrainingCourseType("");
            setTrainingCourseGroup("");
            setTrainingCourse1("");
            setTrainingCourseHours1(new Long(0));
            setTrainingCourse2("");
            setTrainingCourseHours2(new Long(0));
            setTrainingCourse3("");
            setTrainingCourseHours3(new Long(0));
            setTrainingCourse4("");
            setTrainingCourseHours4(new Long(0));
            setTrainingCourse5("");
            setTrainingCourseHours5(new Long(0));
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
            setTrainingCourseProductLine(getDefaultString("trainingCourseProductLine", ProductTrainingRecordsTrainingCourseIndex.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a ProductTrainingRecordsTrainingCourseIndexCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProductTrainingRecordsTrainingCourseIndexCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 50)
            throw new CopyObjectException("Invalid length for ProductTrainingRecordsTrainingCourseIndex copybook, length must be less than 50 but length is " + copybookData.length);
               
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
    public boolean isProductTrainingRecordsTrainingCourseIndexPopulated()
        throws CopyObjectException
    {
        if (getTrainingCourseStateCode().trim().length() != 0)
            return true;
        if (getTrainingCourseProductLine().trim().length() != 0)
            return true;
        if (getTrainingCourseType().trim().length() != 0)
            return true;
        if (getTrainingCourseGroup().trim().length() != 0)
            return true;
        if (getTrainingCourse1().trim().length() != 0)
            return true;
        if (getTrainingCourseHours1().longValue() != 0)
            return true;
        if (getTrainingCourse2().trim().length() != 0)
            return true;
        if (getTrainingCourseHours2().longValue() != 0)
            return true;
        if (getTrainingCourse3().trim().length() != 0)
            return true;
        if (getTrainingCourseHours3().longValue() != 0)
            return true;
        if (getTrainingCourse4().trim().length() != 0)
            return true;
        if (getTrainingCourseHours4().longValue() != 0)
            return true;
        if (getTrainingCourse5().trim().length() != 0)
            return true;
        if (getTrainingCourseHours5().longValue() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of trainingCourseStateCode.
	 * @return the value of trainingCourseStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrainingCourseStateCode
     */
    public String getTrainingCourseStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of trainingCourseStateCode.
	 * @param value the new value of trainingCourseStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrainingCourseStateCode
     */
    public void setTrainingCourseStateCode(String value)
        throws CopyObjectException
    {
        validateString("trainingCourseStateCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of trainingCourseProductLine.
	 * @return the value of trainingCourseProductLine.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrainingCourseProductLine
     */
    public String getTrainingCourseProductLine()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(3, 5)).trim();
    }
    	
    /**
     * Set the value of trainingCourseProductLine.
	 * @param value the new value of trainingCourseProductLine.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrainingCourseProductLine
     */
    public void setTrainingCourseProductLine(String value)
        throws CopyObjectException
    {
        validateString("trainingCourseProductLine", 2, value);
        replaceBytes(3, 5, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of trainingCourseType.
	 * @return the value of trainingCourseType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrainingCourseType
     */
    public String getTrainingCourseType()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(5, 7)).trim();
    }
    	
    /**
     * Set the value of trainingCourseType.
	 * @param value the new value of trainingCourseType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrainingCourseType
     */
    public void setTrainingCourseType(String value)
        throws CopyObjectException
    {
        validateString("trainingCourseType", 2, value);
        replaceBytes(5, 7, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of trainingCourseGroup.
	 * @return the value of trainingCourseGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrainingCourseGroup
     */
    public String getTrainingCourseGroup()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(7, 10)).trim();
    }
    	
    /**
     * Set the value of trainingCourseGroup.
	 * @param value the new value of trainingCourseGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrainingCourseGroup
     */
    public void setTrainingCourseGroup(String value)
        throws CopyObjectException
    {
        validateString("trainingCourseGroup", 3, value);
        replaceBytes(7, 10, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of trainingCourse1.
	 * @return the value of trainingCourse1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrainingCourse1
     */
    public String getTrainingCourse1()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(10, 16)).trim();
    }
    	
    /**
     * Set the value of trainingCourse1.
	 * @param value the new value of trainingCourse1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrainingCourse1
     */
    public void setTrainingCourse1(String value)
        throws CopyObjectException
    {
        validateString("trainingCourse1", 6, value);
        replaceBytes(10, 16, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of trainingCourseHours1.
	 * @return the value of trainingCourseHours1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrainingCourseHours1
     */
    public Long getTrainingCourseHours1()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(16, 18)));
    }
    	
    /**
     * Set the value of trainingCourseHours1.
	 * @param value the new value of trainingCourseHours1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrainingCourseHours1
     */
    public void setTrainingCourseHours1(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("trainingCourseHours1", 2, 0, value);
        replaceBytes(16, 18, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of trainingCourse2.
	 * @return the value of trainingCourse2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrainingCourse2
     */
    public String getTrainingCourse2()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(18, 24)).trim();
    }
    	
    /**
     * Set the value of trainingCourse2.
	 * @param value the new value of trainingCourse2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrainingCourse2
     */
    public void setTrainingCourse2(String value)
        throws CopyObjectException
    {
        validateString("trainingCourse2", 6, value);
        replaceBytes(18, 24, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of trainingCourseHours2.
	 * @return the value of trainingCourseHours2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrainingCourseHours2
     */
    public Long getTrainingCourseHours2()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(24, 26)));
    }
    	
    /**
     * Set the value of trainingCourseHours2.
	 * @param value the new value of trainingCourseHours2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrainingCourseHours2
     */
    public void setTrainingCourseHours2(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("trainingCourseHours2", 2, 0, value);
        replaceBytes(24, 26, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of trainingCourse3.
	 * @return the value of trainingCourse3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrainingCourse3
     */
    public String getTrainingCourse3()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(26, 32)).trim();
    }
    	
    /**
     * Set the value of trainingCourse3.
	 * @param value the new value of trainingCourse3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrainingCourse3
     */
    public void setTrainingCourse3(String value)
        throws CopyObjectException
    {
        validateString("trainingCourse3", 6, value);
        replaceBytes(26, 32, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of trainingCourseHours3.
	 * @return the value of trainingCourseHours3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrainingCourseHours3
     */
    public Long getTrainingCourseHours3()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(32, 34)));
    }
    	
    /**
     * Set the value of trainingCourseHours3.
	 * @param value the new value of trainingCourseHours3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrainingCourseHours3
     */
    public void setTrainingCourseHours3(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("trainingCourseHours3", 2, 0, value);
        replaceBytes(32, 34, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of trainingCourse4.
	 * @return the value of trainingCourse4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrainingCourse4
     */
    public String getTrainingCourse4()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(34, 40)).trim();
    }
    	
    /**
     * Set the value of trainingCourse4.
	 * @param value the new value of trainingCourse4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrainingCourse4
     */
    public void setTrainingCourse4(String value)
        throws CopyObjectException
    {
        validateString("trainingCourse4", 6, value);
        replaceBytes(34, 40, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of trainingCourseHours4.
	 * @return the value of trainingCourseHours4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrainingCourseHours4
     */
    public Long getTrainingCourseHours4()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(40, 42)));
    }
    	
    /**
     * Set the value of trainingCourseHours4.
	 * @param value the new value of trainingCourseHours4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrainingCourseHours4
     */
    public void setTrainingCourseHours4(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("trainingCourseHours4", 2, 0, value);
        replaceBytes(40, 42, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of trainingCourse5.
	 * @return the value of trainingCourse5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrainingCourse5
     */
    public String getTrainingCourse5()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(42, 48)).trim();
    }
    	
    /**
     * Set the value of trainingCourse5.
	 * @param value the new value of trainingCourse5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrainingCourse5
     */
    public void setTrainingCourse5(String value)
        throws CopyObjectException
    {
        validateString("trainingCourse5", 6, value);
        replaceBytes(42, 48, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of trainingCourseHours5.
	 * @return the value of trainingCourseHours5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrainingCourseHours5
     */
    public Long getTrainingCourseHours5()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(48, 50)));
    }
    	
    /**
     * Set the value of trainingCourseHours5.
	 * @param value the new value of trainingCourseHours5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrainingCourseHours5
     */
    public void setTrainingCourseHours5(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("trainingCourseHours5", 2, 0, value);
        replaceBytes(48, 50, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("trainingCourseProductLine", getTrainingCourseProductLine(), e);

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
        addDetail(prefix, "TrainingCourseStateCode", detailList);
        addDetail(prefix, "TrainingCourseProductLine", detailList);
        addDetail(prefix, "TrainingCourseType", detailList);
        addDetail(prefix, "TrainingCourseGroup", detailList);
        addDetail(prefix, "TrainingCourse1", detailList);
        addDetail(prefix, "TrainingCourseHours1", detailList);
        addDetail(prefix, "TrainingCourse2", detailList);
        addDetail(prefix, "TrainingCourseHours2", detailList);
        addDetail(prefix, "TrainingCourse3", detailList);
        addDetail(prefix, "TrainingCourseHours3", detailList);
        addDetail(prefix, "TrainingCourse4", detailList);
        addDetail(prefix, "TrainingCourseHours4", detailList);
        addDetail(prefix, "TrainingCourse5", detailList);
        addDetail(prefix, "TrainingCourseHours5", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("TrainingCourseStateCode", getTrainingCourseStateCode());
        builder.append("TrainingCourseProductLine", getTrainingCourseProductLine());
        builder.append("TrainingCourseType", getTrainingCourseType());
        builder.append("TrainingCourseGroup", getTrainingCourseGroup());
        builder.append("TrainingCourse1", getTrainingCourse1());
        builder.append("TrainingCourseHours1", getTrainingCourseHours1());
        builder.append("TrainingCourse2", getTrainingCourse2());
        builder.append("TrainingCourseHours2", getTrainingCourseHours2());
        builder.append("TrainingCourse3", getTrainingCourse3());
        builder.append("TrainingCourseHours3", getTrainingCourseHours3());
        builder.append("TrainingCourse4", getTrainingCourse4());
        builder.append("TrainingCourseHours4", getTrainingCourseHours4());
        builder.append("TrainingCourse5", getTrainingCourse5());
        builder.append("TrainingCourseHours5", getTrainingCourseHours5());
        return builder.toString();
	}
}
