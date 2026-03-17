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

import com.csc.fsg.life.pplus.producer.bo.ProductTrainingValidationDtccTransactionRecords;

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
 *  Copy Object class that represents copybook CXGDODTC.
 */
public class ProductTrainingValidationDtccTransactionRecordsCopyObject
    extends CopyObject 
    implements ProductTrainingValidationDtccTransactionRecords 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProductTrainingValidationDtccTransactionRecordsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProductTrainingValidationDtccTransactionRecordsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[84];
        try {
            setMasterCompanyCode("");
            setMasterAgentId("");
            setStateCode("");
            setProductTraining("");
            setCourseHours(new Long(0));
            setCeuEffectiveDate(null);
            setCeuExpirationDate(null);
            setLastChangeOperator("");
            setLastChangeDate(null);
            setTimeStamp("");
            setErrorInd("");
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
	 * Create a ProductTrainingValidationDtccTransactionRecordsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProductTrainingValidationDtccTransactionRecordsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 84)
            throw new CopyObjectException("Invalid length for ProductTrainingValidationDtccTransactionRecords copybook, length must be less than 84 but length is " + copybookData.length);
               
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
		return "CXGDODTC";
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
    public boolean isProductTrainingValidationDtccTransactionRecordsPopulated()
        throws CopyObjectException
    {
        if (getMasterCompanyCode().trim().length() != 0)
            return true;
        if (getMasterAgentId().trim().length() != 0)
            return true;
        if (getStateCode().trim().length() != 0)
            return true;
        if (getProductTraining().trim().length() != 0)
            return true;
        if (getCourseHours().longValue() != 0)
            return true;
        if (getCeuEffectiveDate() != null)
            return true;
        if (getCeuExpirationDate() != null)
            return true;
        if (getLastChangeOperator().trim().length() != 0)
            return true;
        if (getLastChangeDate() != null)
            return true;
        if (getTimeStamp().trim().length() != 0)
            return true;
        if (getErrorInd().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of masterCompanyCode.
	 * @return the value of masterCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMasterCompanyCode
     */
    public String getMasterCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of masterCompanyCode.
	 * @param value the new value of masterCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMasterCompanyCode
     */
    public void setMasterCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("masterCompanyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of masterAgentId.
	 * @return the value of masterAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMasterAgentId
     */
    public String getMasterAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of masterAgentId.
	 * @param value the new value of masterAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMasterAgentId
     */
    public void setMasterAgentId(String value)
        throws CopyObjectException
    {
        validateString("masterAgentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(13, 16)).trim();
    }
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStateCode
     */
    public void setStateCode(String value)
        throws CopyObjectException
    {
        validateString("stateCode", 3, value);
        replaceBytes(13, 16, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of productTraining.
	 * @return the value of productTraining.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductTraining
     */
    public String getProductTraining()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(16, 22)).trim();
    }
    	
    /**
     * Set the value of productTraining.
	 * @param value the new value of productTraining.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductTraining
     */
    public void setProductTraining(String value)
        throws CopyObjectException
    {
        validateString("productTraining", 6, value);
        replaceBytes(16, 22, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of courseHours.
	 * @return the value of courseHours.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCourseHours
     */
    public Long getCourseHours()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(22, 25)));
    }
    	
    /**
     * Set the value of courseHours.
	 * @param value the new value of courseHours.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCourseHours
     */
    public void setCourseHours(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("courseHours", 3, 0, value);
        replaceBytes(22, 25, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of ceuEffectiveDate.
	 * @return the value of ceuEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCeuEffectiveDate
     */
    public Date getCeuEffectiveDate()
    {
        return getDate(25, 33);
    }
    	
    /**
     * Set the value of ceuEffectiveDate.
	 * @param value the new value of ceuEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCeuEffectiveDate
     */
    public void setCeuEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("ceuEffectiveDate", 25, 33, value);
    }
    
    /**
     * Get the value of ceuExpirationDate.
	 * @return the value of ceuExpirationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCeuExpirationDate
     */
    public Date getCeuExpirationDate()
    {
        return getDate(33, 41);
    }
    	
    /**
     * Set the value of ceuExpirationDate.
	 * @param value the new value of ceuExpirationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCeuExpirationDate
     */
    public void setCeuExpirationDate(Date value)
        throws CopyObjectException
    {
        setDate("ceuExpirationDate", 33, 41, value);
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(41, 49)).trim();
    }
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChangeOperator", 8, value);
        replaceBytes(41, 49, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(49, 57);
    }
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value)
        throws CopyObjectException
    {
        setDate("lastChangeDate", 49, 57, value);
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(57, 83)).trim();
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
        replaceBytes(57, 83, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of errorInd.
	 * @return the value of errorInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorInd
     */
    public String getErrorInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(83, 84)).trim();
    }
    	
    /**
     * Set the value of errorInd.
	 * @param value the new value of errorInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrorInd
     */
    public void setErrorInd(String value)
        throws CopyObjectException
    {
        validateString("errorInd", 1, value);
        replaceBytes(83, 84, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "MasterCompanyCode", detailList);
        addDetail(prefix, "MasterAgentId", detailList);
        addDetail(prefix, "StateCode", detailList);
        addDetail(prefix, "ProductTraining", detailList);
        addDetail(prefix, "CourseHours", detailList);
        addDetail(prefix, "CeuEffectiveDate", detailList);
        addDetail(prefix, "CeuExpirationDate", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "ErrorInd", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("MasterCompanyCode", getMasterCompanyCode());
        builder.append("MasterAgentId", getMasterAgentId());
        builder.append("StateCode", getStateCode());
        builder.append("ProductTraining", getProductTraining());
        builder.append("CourseHours", getCourseHours());
        builder.append("CeuEffectiveDate", getCeuEffectiveDate());
        builder.append("CeuExpirationDate", getCeuExpirationDate());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("ErrorInd", getErrorInd());
        return builder.toString();
	}
}
