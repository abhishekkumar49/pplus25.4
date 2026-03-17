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

import com.csc.fsg.life.pplus.producer.bo.DistributorProductLineRecords;
import com.csc.fsg.life.pplus.producer.bo.DistributorProductLineRecordsDistributorProductLineIndex;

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
 *  Copy Object class that represents copybook CXGDODPI.
 */
public class DistributorProductLineRecordsCopyObject
    extends CopyObject 
    implements DistributorProductLineRecords 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support DistributorProductLineRecordsDistributorProductLineIndex occurs. */
    private List<DistributorProductLineRecordsDistributorProductLineIndex> distributorProductLineRecordsDistributorProductLineIndex;

    /**
	 * Default DistributorProductLineRecordsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public DistributorProductLineRecordsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[585007];
        try {
            setNoDistributorsInd(false);
            setNoProductLinesInd(false);
            setHierarchyIssuesInd(false);
            setNumberOfOccurrences(new Long(0));
            distributorProductLineRecordsDistributorProductLineIndex = new FixedSizeArrayList<DistributorProductLineRecordsDistributorProductLineIndex>(5000);
            DistributorProductLineRecordsDistributorProductLineIndexCopyObject distributorProductLineRecordsDistributorProductLineIndexCopyObject = new DistributorProductLineRecordsDistributorProductLineIndexCopyObject();
            for (int i=0; i<5000; i++) {
                int start = 7 + (i * 117);
                int end = start + 117;
                replaceBytes(start, end, distributorProductLineRecordsDistributorProductLineIndexCopyObject.toBytes());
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
            //bypass occurs group distributorProductLineRecordsDistributorProductLineIndex
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a DistributorProductLineRecordsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public DistributorProductLineRecordsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 585007)
            throw new CopyObjectException("Invalid length for DistributorProductLineRecords copybook, length must be less than 585007 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        distributorProductLineRecordsDistributorProductLineIndex = new FixedSizeArrayList<DistributorProductLineRecordsDistributorProductLineIndex>(5000);
        for (int i=0; i<5000; i++) {
            int start = 7 + (i * 117);
            int end = start + 117;
            DistributorProductLineRecordsDistributorProductLineIndexCopyObject distributorProductLineRecordsDistributorProductLineIndexCopyObject = new DistributorProductLineRecordsDistributorProductLineIndexCopyObject(userContext, getBytes(start, end));
            if (distributorProductLineRecordsDistributorProductLineIndexCopyObject.isDistributorProductLineRecordsDistributorProductLineIndexPopulated())
                distributorProductLineRecordsDistributorProductLineIndex.add(distributorProductLineRecordsDistributorProductLineIndexCopyObject);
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
		return "CXGDODPI";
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
        for (int i=0; i<distributorProductLineRecordsDistributorProductLineIndex.size(); i++) {
            int start = 7 + (i * 117);
            int end = start + 117;
            replaceBytes(start, end, ((DistributorProductLineRecordsDistributorProductLineIndexCopyObject)distributorProductLineRecordsDistributorProductLineIndex.get(i)).toBytes());
        }
        
        DistributorProductLineRecordsDistributorProductLineIndexCopyObject distributorProductLineRecordsDistributorProductLineIndexCopyObject = new DistributorProductLineRecordsDistributorProductLineIndexCopyObject();
        for (int i=distributorProductLineRecordsDistributorProductLineIndex.size(); i<5000; i++) {
            int start = 7 + (i * 117);
            int end = start + 117;
            replaceBytes(start, end, distributorProductLineRecordsDistributorProductLineIndexCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of noDistributorsInd.
	 * @return the value of noDistributorsInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNoDistributorsInd
     */
    public boolean getNoDistributorsInd()
    {
        if (convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(0, 1)).equals("Y"))
            return true;
        return false;
    }
    	
    /**
     * Set the value of noDistributorsInd.
	 * @param value the new value of noDistributorsInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNoDistributorsInd
     */
    public void setNoDistributorsInd(boolean value)
        throws CopyObjectException
    {
        if (value)
            replaceBytes(0, 1, convertToHost(Converter.ALPHANUM, 1, 0, "Y"));
        else
            replaceBytes(0, 1, convertToHost(Converter.ALPHANUM, 1, 0, "N"));
    }
    
    /**
     * Get the value of noProductLinesInd.
	 * @return the value of noProductLinesInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNoProductLinesInd
     */
    public boolean getNoProductLinesInd()
    {
        if (convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1, 2)).equals("Y"))
            return true;
        return false;
    }
    	
    /**
     * Set the value of noProductLinesInd.
	 * @param value the new value of noProductLinesInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNoProductLinesInd
     */
    public void setNoProductLinesInd(boolean value)
        throws CopyObjectException
    {
        if (value)
            replaceBytes(1, 2, convertToHost(Converter.ALPHANUM, 1, 0, "Y"));
        else
            replaceBytes(1, 2, convertToHost(Converter.ALPHANUM, 1, 0, "N"));
    }
    
    /**
     * Get the value of hierarchyIssuesInd.
	 * @return the value of hierarchyIssuesInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHierarchyIssuesInd
     */
    public boolean getHierarchyIssuesInd()
    {
        if (convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2, 3)).equals("Y"))
            return true;
        return false;
    }
    	
    /**
     * Set the value of hierarchyIssuesInd.
	 * @param value the new value of hierarchyIssuesInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHierarchyIssuesInd
     */
    public void setHierarchyIssuesInd(boolean value)
        throws CopyObjectException
    {
        if (value)
            replaceBytes(2, 3, convertToHost(Converter.ALPHANUM, 1, 0, "Y"));
        else
            replaceBytes(2, 3, convertToHost(Converter.ALPHANUM, 1, 0, "N"));
    }
    
    /**
     * Get the value of numberOfOccurrences.
	 * @return the value of numberOfOccurrences.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumberOfOccurrences
     */
    public Long getNumberOfOccurrences()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 4, 0, getBytes(3, 7)));
    }
    	
    /**
     * Set the value of numberOfOccurrences.
	 * @param value the new value of numberOfOccurrences.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNumberOfOccurrences
     */
    public void setNumberOfOccurrences(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("numberOfOccurrences", 4, 0, value);
        replaceBytes(3, 7, convertToHost(Converter.NUMERIC, 4, 0, value.toString()));
    }
    
    /**
     * Get List supporting distributorProductLineRecordsDistributorProductLineIndex occurs.
	 * @return the list supporting distributorProductLineRecordsDistributorProductLineIndex occurs.
	 */
    public List<DistributorProductLineRecordsDistributorProductLineIndex> getDistributorProductLineRecordsDistributorProductLineIndex() {
        return distributorProductLineRecordsDistributorProductLineIndex;
    }
    
    /**
     * Create an new instance of DistributorProductLineRecordsDistributorProductLineIndexCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public DistributorProductLineRecordsDistributorProductLineIndex createDistributorProductLineRecordsDistributorProductLineIndex() 
        throws CopyObjectException
    {
        DistributorProductLineRecordsDistributorProductLineIndexCopyObject obj = new DistributorProductLineRecordsDistributorProductLineIndexCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of DistributorProductLineRecordsDistributorProductLineIndexCopyObject from List supporting distributorProductLineRecordsDistributorProductLineIndex occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeDistributorProductLineRecordsDistributorProductLineIndex(DistributorProductLineRecordsDistributorProductLineIndex value) {
        return distributorProductLineRecordsDistributorProductLineIndex.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getDistributorProductLineRecordsDistributorProductLineIndex(), e);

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
        addDetail(prefix, "NoDistributorsInd", detailList);
        addDetail(prefix, "NoProductLinesInd", detailList);
        addDetail(prefix, "HierarchyIssuesInd", detailList);
        addDetail(prefix, "NumberOfOccurrences", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "DistributorProductLineRecordsDistributorProductLineIndex", getDistributorProductLineRecordsDistributorProductLineIndex()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("NoDistributorsInd", getNoDistributorsInd());
        builder.append("NoProductLinesInd", getNoProductLinesInd());
        builder.append("HierarchyIssuesInd", getHierarchyIssuesInd());
        builder.append("NumberOfOccurrences", getNumberOfOccurrences());
        builder.append("DistributorProductLineRecordsDistributorProductLineIndex", getDistributorProductLineRecordsDistributorProductLineIndex());
        return builder.toString();
	}
}
