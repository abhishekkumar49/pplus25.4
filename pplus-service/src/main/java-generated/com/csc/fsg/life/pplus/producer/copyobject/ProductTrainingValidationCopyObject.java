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

import com.csc.fsg.life.pplus.producer.bo.ProductTrainingValidation;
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
public class ProductTrainingValidationCopyObject
    extends CopyObject 
    implements ProductTrainingValidation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support ProductTrainingValidationDtccTransactionRecords occurs. */
    private List<ProductTrainingValidationDtccTransactionRecords> productTrainingValidationDtccTransactionRecords;

    /**
	 * Default ProductTrainingValidationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProductTrainingValidationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[8319];
        setErrorCompanyCode("");
        productTrainingValidationDtccTransactionRecords = new FixedSizeArrayList<ProductTrainingValidationDtccTransactionRecords>(99);
        ProductTrainingValidationDtccTransactionRecordsCopyObject productTrainingValidationDtccTransactionRecordsCopyObject = new ProductTrainingValidationDtccTransactionRecordsCopyObject();
        for (int i=0; i<99; i++) {
            int start = 3 + (i * 84);
            int end = start + 84;
            replaceBytes(start, end, productTrainingValidationDtccTransactionRecordsCopyObject.toBytes());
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
        //bypass occurs group productTrainingValidationDtccTransactionRecords

        initialized = true;
    }

    /**
	 * Create a ProductTrainingValidationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProductTrainingValidationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 8319)
            throw new CopyObjectException("Invalid length for ProductTrainingValidation copybook, length must be less than 8319 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        productTrainingValidationDtccTransactionRecords = new FixedSizeArrayList<ProductTrainingValidationDtccTransactionRecords>(99);
        for (int i=0; i<99; i++) {
            int start = 3 + (i * 84);
            int end = start + 84;
            ProductTrainingValidationDtccTransactionRecordsCopyObject productTrainingValidationDtccTransactionRecordsCopyObject = new ProductTrainingValidationDtccTransactionRecordsCopyObject(userContext, getBytes(start, end));
            if (productTrainingValidationDtccTransactionRecordsCopyObject.isProductTrainingValidationDtccTransactionRecordsPopulated())
                productTrainingValidationDtccTransactionRecords.add(productTrainingValidationDtccTransactionRecordsCopyObject);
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
        for (int i=0; i<productTrainingValidationDtccTransactionRecords.size(); i++) {
            int start = 3 + (i * 84);
            int end = start + 84;
            replaceBytes(start, end, ((ProductTrainingValidationDtccTransactionRecordsCopyObject)productTrainingValidationDtccTransactionRecords.get(i)).toBytes());
        }
        
        ProductTrainingValidationDtccTransactionRecordsCopyObject productTrainingValidationDtccTransactionRecordsCopyObject = new ProductTrainingValidationDtccTransactionRecordsCopyObject();
        for (int i=productTrainingValidationDtccTransactionRecords.size(); i<99; i++) {
            int start = 3 + (i * 84);
            int end = start + 84;
            replaceBytes(start, end, productTrainingValidationDtccTransactionRecordsCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of errorCompanyCode.
	 * @return the value of errorCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorCompanyCode
     */
    public String getErrorCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of errorCompanyCode.
	 * @param value the new value of errorCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrorCompanyCode
     */
    public void setErrorCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("errorCompanyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get List supporting productTrainingValidationDtccTransactionRecords occurs.
	 * @return the list supporting productTrainingValidationDtccTransactionRecords occurs.
	 */
    public List<ProductTrainingValidationDtccTransactionRecords> getProductTrainingValidationDtccTransactionRecords() {
        return productTrainingValidationDtccTransactionRecords;
    }
    
    /**
     * Create an new instance of ProductTrainingValidationDtccTransactionRecordsCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public ProductTrainingValidationDtccTransactionRecords createProductTrainingValidationDtccTransactionRecords() 
        throws CopyObjectException
    {
        ProductTrainingValidationDtccTransactionRecordsCopyObject obj = new ProductTrainingValidationDtccTransactionRecordsCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of ProductTrainingValidationDtccTransactionRecordsCopyObject from List supporting productTrainingValidationDtccTransactionRecords occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeProductTrainingValidationDtccTransactionRecords(ProductTrainingValidationDtccTransactionRecords value) {
        return productTrainingValidationDtccTransactionRecords.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getProductTrainingValidationDtccTransactionRecords(), e);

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
        addDetail(prefix, "ErrorCompanyCode", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "ProductTrainingValidationDtccTransactionRecords", getProductTrainingValidationDtccTransactionRecords()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("ErrorCompanyCode", getErrorCompanyCode());
        builder.append("ProductTrainingValidationDtccTransactionRecords", getProductTrainingValidationDtccTransactionRecords());
        return builder.toString();
	}
}
