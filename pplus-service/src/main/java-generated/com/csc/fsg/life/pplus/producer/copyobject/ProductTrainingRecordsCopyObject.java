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

import com.csc.fsg.life.pplus.producer.bo.ProductTrainingRecords;
import com.csc.fsg.life.pplus.producer.bo.ProductTrainingRecordsReciprocityStates;
import com.csc.fsg.life.pplus.producer.bo.ProductTrainingRecordsTrainingCourseIndex;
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
public class ProductTrainingRecordsCopyObject
    extends CopyObject 
    implements ProductTrainingRecords 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support ProductTrainingRecordsReciprocityStates occurs. */
    private List<ProductTrainingRecordsReciprocityStates> productTrainingRecordsReciprocityStates;
  
    /** List to support ProductTrainingRecordsTrainingCourseIndex occurs. */
    private List<ProductTrainingRecordsTrainingCourseIndex> productTrainingRecordsTrainingCourseIndex;
  
    /** List to support ProductTrainingRecordsContinuingEducationIndex occurs. */
    private List<ProductTrainingRecordsContinuingEducationIndex> productTrainingRecordsContinuingEducationIndex;

    /**
	 * Default ProductTrainingRecordsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProductTrainingRecordsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[546253];
        try {
            setNoRequirementsInd(false);
            setNoCoursesInd(false);
            setStateRegulatoryDfltValsInd("");
            setCoursePointersDfltValsInd("");
            setStateContEdsDfltValsInd("");
            setReciprocityStatesArea("");
            productTrainingRecordsReciprocityStates = new FixedSizeArrayList<ProductTrainingRecordsReciprocityStates>(60);
            ProductTrainingRecordsReciprocityStatesCopyObject productTrainingRecordsReciprocityStatesCopyObject = new ProductTrainingRecordsReciprocityStatesCopyObject();
            for (int i=0; i<60; i++) {
                int start = 5 + (i * 4);
                int end = start + 4;
                replaceBytes(start, end, productTrainingRecordsReciprocityStatesCopyObject.toBytes());
            }
            setNumberOfOccurrencesTcIdx(new Long(0));
            productTrainingRecordsTrainingCourseIndex = new FixedSizeArrayList<ProductTrainingRecordsTrainingCourseIndex>(7000);
            ProductTrainingRecordsTrainingCourseIndexCopyObject productTrainingRecordsTrainingCourseIndexCopyObject = new ProductTrainingRecordsTrainingCourseIndexCopyObject();
            for (int i=0; i<7000; i++) {
                int start = 249 + (i * 50);
                int end = start + 50;
                replaceBytes(start, end, productTrainingRecordsTrainingCourseIndexCopyObject.toBytes());
            }
            setNumberOfOccurrencesCtedIdx(new Long(0));
            productTrainingRecordsContinuingEducationIndex = new FixedSizeArrayList<ProductTrainingRecordsContinuingEducationIndex>(7000);
            ProductTrainingRecordsContinuingEducationIndexCopyObject productTrainingRecordsContinuingEducationIndexCopyObject = new ProductTrainingRecordsContinuingEducationIndexCopyObject();
            for (int i=0; i<7000; i++) {
                int start = 350253 + (i * 28);
                int end = start + 28;
                replaceBytes(start, end, productTrainingRecordsContinuingEducationIndexCopyObject.toBytes());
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
            //bypass occurs group productTrainingRecordsReciprocityStates
            //bypass occurs group productTrainingRecordsTrainingCourseIndex
            //bypass occurs group productTrainingRecordsContinuingEducationIndex
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a ProductTrainingRecordsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProductTrainingRecordsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 546253)
            throw new CopyObjectException("Invalid length for ProductTrainingRecords copybook, length must be less than 546253 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        productTrainingRecordsReciprocityStates = new FixedSizeArrayList<ProductTrainingRecordsReciprocityStates>(60);
        for (int i=0; i<60; i++) {
            int start = 5 + (i * 4);
            int end = start + 4;
            ProductTrainingRecordsReciprocityStatesCopyObject productTrainingRecordsReciprocityStatesCopyObject = new ProductTrainingRecordsReciprocityStatesCopyObject(userContext, getBytes(start, end));
            if (productTrainingRecordsReciprocityStatesCopyObject.isProductTrainingRecordsReciprocityStatesPopulated())
                productTrainingRecordsReciprocityStates.add(productTrainingRecordsReciprocityStatesCopyObject);
            else
                break;
        }
        productTrainingRecordsTrainingCourseIndex = new FixedSizeArrayList<ProductTrainingRecordsTrainingCourseIndex>(7000);
        for (int i=0; i<7000; i++) {
            int start = 249 + (i * 50);
            int end = start + 50;
            ProductTrainingRecordsTrainingCourseIndexCopyObject productTrainingRecordsTrainingCourseIndexCopyObject = new ProductTrainingRecordsTrainingCourseIndexCopyObject(userContext, getBytes(start, end));
            if (productTrainingRecordsTrainingCourseIndexCopyObject.isProductTrainingRecordsTrainingCourseIndexPopulated())
                productTrainingRecordsTrainingCourseIndex.add(productTrainingRecordsTrainingCourseIndexCopyObject);
            else
                break;
        }
        productTrainingRecordsContinuingEducationIndex = new FixedSizeArrayList<ProductTrainingRecordsContinuingEducationIndex>(7000);
        for (int i=0; i<7000; i++) {
            int start = 350253 + (i * 28);
            int end = start + 28;
            ProductTrainingRecordsContinuingEducationIndexCopyObject productTrainingRecordsContinuingEducationIndexCopyObject = new ProductTrainingRecordsContinuingEducationIndexCopyObject(userContext, getBytes(start, end));
            if (productTrainingRecordsContinuingEducationIndexCopyObject.isProductTrainingRecordsContinuingEducationIndexPopulated())
                productTrainingRecordsContinuingEducationIndex.add(productTrainingRecordsContinuingEducationIndexCopyObject);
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
        for (int i=0; i<productTrainingRecordsReciprocityStates.size(); i++) {
            int start = 5 + (i * 4);
            int end = start + 4;
            replaceBytes(start, end, ((ProductTrainingRecordsReciprocityStatesCopyObject)productTrainingRecordsReciprocityStates.get(i)).toBytes());
        }
        
        ProductTrainingRecordsReciprocityStatesCopyObject productTrainingRecordsReciprocityStatesCopyObject = new ProductTrainingRecordsReciprocityStatesCopyObject();
        for (int i=productTrainingRecordsReciprocityStates.size(); i<60; i++) {
            int start = 5 + (i * 4);
            int end = start + 4;
            replaceBytes(start, end, productTrainingRecordsReciprocityStatesCopyObject.toBytes());
        }
        for (int i=0; i<productTrainingRecordsTrainingCourseIndex.size(); i++) {
            int start = 249 + (i * 50);
            int end = start + 50;
            replaceBytes(start, end, ((ProductTrainingRecordsTrainingCourseIndexCopyObject)productTrainingRecordsTrainingCourseIndex.get(i)).toBytes());
        }
        
        ProductTrainingRecordsTrainingCourseIndexCopyObject productTrainingRecordsTrainingCourseIndexCopyObject = new ProductTrainingRecordsTrainingCourseIndexCopyObject();
        for (int i=productTrainingRecordsTrainingCourseIndex.size(); i<7000; i++) {
            int start = 249 + (i * 50);
            int end = start + 50;
            replaceBytes(start, end, productTrainingRecordsTrainingCourseIndexCopyObject.toBytes());
        }
        for (int i=0; i<productTrainingRecordsContinuingEducationIndex.size(); i++) {
            int start = 350253 + (i * 28);
            int end = start + 28;
            replaceBytes(start, end, ((ProductTrainingRecordsContinuingEducationIndexCopyObject)productTrainingRecordsContinuingEducationIndex.get(i)).toBytes());
        }
        
        ProductTrainingRecordsContinuingEducationIndexCopyObject productTrainingRecordsContinuingEducationIndexCopyObject = new ProductTrainingRecordsContinuingEducationIndexCopyObject();
        for (int i=productTrainingRecordsContinuingEducationIndex.size(); i<7000; i++) {
            int start = 350253 + (i * 28);
            int end = start + 28;
            replaceBytes(start, end, productTrainingRecordsContinuingEducationIndexCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of noRequirementsInd.
	 * @return the value of noRequirementsInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNoRequirementsInd
     */
    public boolean getNoRequirementsInd()
    {
        if (convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(0, 1)).equals("Y"))
            return true;
        return false;
    }
    	
    /**
     * Set the value of noRequirementsInd.
	 * @param value the new value of noRequirementsInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNoRequirementsInd
     */
    public void setNoRequirementsInd(boolean value)
        throws CopyObjectException
    {
        if (value)
            replaceBytes(0, 1, convertToHost(Converter.ALPHANUM, 1, 0, "Y"));
        else
            replaceBytes(0, 1, convertToHost(Converter.ALPHANUM, 1, 0, "N"));
    }
    
    /**
     * Get the value of noCoursesInd.
	 * @return the value of noCoursesInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNoCoursesInd
     */
    public boolean getNoCoursesInd()
    {
        if (convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1, 2)).equals("Y"))
            return true;
        return false;
    }
    	
    /**
     * Set the value of noCoursesInd.
	 * @param value the new value of noCoursesInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNoCoursesInd
     */
    public void setNoCoursesInd(boolean value)
        throws CopyObjectException
    {
        if (value)
            replaceBytes(1, 2, convertToHost(Converter.ALPHANUM, 1, 0, "Y"));
        else
            replaceBytes(1, 2, convertToHost(Converter.ALPHANUM, 1, 0, "N"));
    }
    
    /**
     * Get the value of stateRegulatoryDfltValsInd.
	 * @return the value of stateRegulatoryDfltValsInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateRegulatoryDfltValsInd
     */
    public String getStateRegulatoryDfltValsInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2, 3)).trim();
    }
    	
    /**
     * Set the value of stateRegulatoryDfltValsInd.
	 * @param value the new value of stateRegulatoryDfltValsInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStateRegulatoryDfltValsInd
     */
    public void setStateRegulatoryDfltValsInd(String value)
        throws CopyObjectException
    {
        validateString("stateRegulatoryDfltValsInd", 1, value);
        replaceBytes(2, 3, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of coursePointersDfltValsInd.
	 * @return the value of coursePointersDfltValsInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoursePointersDfltValsInd
     */
    public String getCoursePointersDfltValsInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3, 4)).trim();
    }
    	
    /**
     * Set the value of coursePointersDfltValsInd.
	 * @param value the new value of coursePointersDfltValsInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoursePointersDfltValsInd
     */
    public void setCoursePointersDfltValsInd(String value)
        throws CopyObjectException
    {
        validateString("coursePointersDfltValsInd", 1, value);
        replaceBytes(3, 4, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of stateContEdsDfltValsInd.
	 * @return the value of stateContEdsDfltValsInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateContEdsDfltValsInd
     */
    public String getStateContEdsDfltValsInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(4, 5)).trim();
    }
    	
    /**
     * Set the value of stateContEdsDfltValsInd.
	 * @param value the new value of stateContEdsDfltValsInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStateContEdsDfltValsInd
     */
    public void setStateContEdsDfltValsInd(String value)
        throws CopyObjectException
    {
        validateString("stateContEdsDfltValsInd", 1, value);
        replaceBytes(4, 5, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of reciprocityStatesArea.
	 * @return the value of reciprocityStatesArea.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReciprocityStatesArea
     */
    public String getReciprocityStatesArea()
    {
        return convertFromHost(Converter.ALPHANUM, 240, 0, getBytes(5, 245)).trim();
    }
    	
    /**
     * Set the value of reciprocityStatesArea.
	 * @param value the new value of reciprocityStatesArea.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReciprocityStatesArea
     */
    public void setReciprocityStatesArea(String value)
        throws CopyObjectException
    {
        validateString("reciprocityStatesArea", 240, value);
        replaceBytes(5, 245, convertToHost(Converter.ALPHANUM, 240, 0, value));
    }
    
    /**
     * Get List supporting productTrainingRecordsReciprocityStates occurs.
	 * @return the list supporting productTrainingRecordsReciprocityStates occurs.
	 */
    public List<ProductTrainingRecordsReciprocityStates> getProductTrainingRecordsReciprocityStates() {
        return productTrainingRecordsReciprocityStates;
    }
    
    /**
     * Create an new instance of ProductTrainingRecordsReciprocityStatesCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public ProductTrainingRecordsReciprocityStates createProductTrainingRecordsReciprocityStates() 
        throws CopyObjectException
    {
        ProductTrainingRecordsReciprocityStatesCopyObject obj = new ProductTrainingRecordsReciprocityStatesCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of ProductTrainingRecordsReciprocityStatesCopyObject from List supporting productTrainingRecordsReciprocityStates occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeProductTrainingRecordsReciprocityStates(ProductTrainingRecordsReciprocityStates value) {
        return productTrainingRecordsReciprocityStates.remove(value);
    }
    
    /**
     * Get the value of numberOfOccurrencesTcIdx.
	 * @return the value of numberOfOccurrencesTcIdx.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumberOfOccurrencesTcIdx
     */
    public Long getNumberOfOccurrencesTcIdx()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 4, 0, getBytes(245, 249)));
    }
    	
    /**
     * Set the value of numberOfOccurrencesTcIdx.
	 * @param value the new value of numberOfOccurrencesTcIdx.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNumberOfOccurrencesTcIdx
     */
    public void setNumberOfOccurrencesTcIdx(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("numberOfOccurrencesTcIdx", 4, 0, value);
        replaceBytes(245, 249, convertToHost(Converter.NUMERIC, 4, 0, value.toString()));
    }
    
    /**
     * Get List supporting productTrainingRecordsTrainingCourseIndex occurs.
	 * @return the list supporting productTrainingRecordsTrainingCourseIndex occurs.
	 */
    public List<ProductTrainingRecordsTrainingCourseIndex> getProductTrainingRecordsTrainingCourseIndex() {
        return productTrainingRecordsTrainingCourseIndex;
    }
    
    /**
     * Create an new instance of ProductTrainingRecordsTrainingCourseIndexCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public ProductTrainingRecordsTrainingCourseIndex createProductTrainingRecordsTrainingCourseIndex() 
        throws CopyObjectException
    {
        ProductTrainingRecordsTrainingCourseIndexCopyObject obj = new ProductTrainingRecordsTrainingCourseIndexCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of ProductTrainingRecordsTrainingCourseIndexCopyObject from List supporting productTrainingRecordsTrainingCourseIndex occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeProductTrainingRecordsTrainingCourseIndex(ProductTrainingRecordsTrainingCourseIndex value) {
        return productTrainingRecordsTrainingCourseIndex.remove(value);
    }
    
    /**
     * Get the value of numberOfOccurrencesCtedIdx.
	 * @return the value of numberOfOccurrencesCtedIdx.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumberOfOccurrencesCtedIdx
     */
    public Long getNumberOfOccurrencesCtedIdx()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 4, 0, getBytes(350249, 350253)));
    }
    	
    /**
     * Set the value of numberOfOccurrencesCtedIdx.
	 * @param value the new value of numberOfOccurrencesCtedIdx.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNumberOfOccurrencesCtedIdx
     */
    public void setNumberOfOccurrencesCtedIdx(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("numberOfOccurrencesCtedIdx", 4, 0, value);
        replaceBytes(350249, 350253, convertToHost(Converter.NUMERIC, 4, 0, value.toString()));
    }
    
    /**
     * Get List supporting productTrainingRecordsContinuingEducationIndex occurs.
	 * @return the list supporting productTrainingRecordsContinuingEducationIndex occurs.
	 */
    public List<ProductTrainingRecordsContinuingEducationIndex> getProductTrainingRecordsContinuingEducationIndex() {
        return productTrainingRecordsContinuingEducationIndex;
    }
    
    /**
     * Create an new instance of ProductTrainingRecordsContinuingEducationIndexCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public ProductTrainingRecordsContinuingEducationIndex createProductTrainingRecordsContinuingEducationIndex() 
        throws CopyObjectException
    {
        ProductTrainingRecordsContinuingEducationIndexCopyObject obj = new ProductTrainingRecordsContinuingEducationIndexCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of ProductTrainingRecordsContinuingEducationIndexCopyObject from List supporting productTrainingRecordsContinuingEducationIndex occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeProductTrainingRecordsContinuingEducationIndex(ProductTrainingRecordsContinuingEducationIndex value) {
        return productTrainingRecordsContinuingEducationIndex.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getProductTrainingRecordsReciprocityStates(), e);
        validate(getProductTrainingRecordsTrainingCourseIndex(), e);
        validate(getProductTrainingRecordsContinuingEducationIndex(), e);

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
        addDetail(prefix, "NoRequirementsInd", detailList);
        addDetail(prefix, "NoCoursesInd", detailList);
        addDetail(prefix, "StateRegulatoryDfltValsInd", detailList);
        addDetail(prefix, "CoursePointersDfltValsInd", detailList);
        addDetail(prefix, "StateContEdsDfltValsInd", detailList);
        addDetail(prefix, "ReciprocityStatesArea", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "ProductTrainingRecordsReciprocityStates", getProductTrainingRecordsReciprocityStates()));
        addDetail(prefix, "NumberOfOccurrencesTcIdx", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "ProductTrainingRecordsTrainingCourseIndex", getProductTrainingRecordsTrainingCourseIndex()));
        addDetail(prefix, "NumberOfOccurrencesCtedIdx", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "ProductTrainingRecordsContinuingEducationIndex", getProductTrainingRecordsContinuingEducationIndex()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("NoRequirementsInd", getNoRequirementsInd());
        builder.append("NoCoursesInd", getNoCoursesInd());
        builder.append("StateRegulatoryDfltValsInd", getStateRegulatoryDfltValsInd());
        builder.append("CoursePointersDfltValsInd", getCoursePointersDfltValsInd());
        builder.append("StateContEdsDfltValsInd", getStateContEdsDfltValsInd());
        builder.append("ReciprocityStatesArea", getReciprocityStatesArea());
        builder.append("ProductTrainingRecordsReciprocityStates", getProductTrainingRecordsReciprocityStates());
        builder.append("NumberOfOccurrencesTcIdx", getNumberOfOccurrencesTcIdx());
        builder.append("ProductTrainingRecordsTrainingCourseIndex", getProductTrainingRecordsTrainingCourseIndex());
        builder.append("NumberOfOccurrencesCtedIdx", getNumberOfOccurrencesCtedIdx());
        builder.append("ProductTrainingRecordsContinuingEducationIndex", getProductTrainingRecordsContinuingEducationIndex());
        return builder.toString();
	}
}
