package com.csc.fsg.life.pplus.producer.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingMetadata.MaskOptionType;
import com.csc.fsg.life.context.UserContextAware;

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
 * Copyright (c) 1994 - 2014 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
 
/**
 * Interface for ProductTrainingRecords object.
 */
public interface ProductTrainingRecords
	extends UserContextAware  

{
    
    /**
     * Get the value of noRequirementsInd.
     * @return the value of noRequirementsInd.
	 * @see #setNoRequirementsInd
     */
    @MetaData (size=1, scale=0, offset=0, required=false)
    public boolean getNoRequirementsInd();
    	
    /**
     * Set the value of noRequirementsInd.
	 * @param value the new value of noRequirementsInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNoRequirementsInd
     */
    public void setNoRequirementsInd(boolean value) throws BusinessObjectException;
    
    /**
     * Get the value of noCoursesInd.
     * @return the value of noCoursesInd.
	 * @see #setNoCoursesInd
     */
    @MetaData (size=1, scale=0, offset=1, required=false)
    public boolean getNoCoursesInd();
    	
    /**
     * Set the value of noCoursesInd.
	 * @param value the new value of noCoursesInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNoCoursesInd
     */
    public void setNoCoursesInd(boolean value) throws BusinessObjectException;
    
    /**
     * Get the value of stateRegulatoryDfltValsInd.
     * @return the value of stateRegulatoryDfltValsInd.
	 * @see #setStateRegulatoryDfltValsInd
     */
    @MetaData (size=1, scale=0, offset=2, required=false)
    public String getStateRegulatoryDfltValsInd();
    	
    /**
     * Set the value of stateRegulatoryDfltValsInd.
	 * @param value the new value of stateRegulatoryDfltValsInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateRegulatoryDfltValsInd
     */
    public void setStateRegulatoryDfltValsInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coursePointersDfltValsInd.
     * @return the value of coursePointersDfltValsInd.
	 * @see #setCoursePointersDfltValsInd
     */
    @MetaData (size=1, scale=0, offset=3, required=false)
    public String getCoursePointersDfltValsInd();
    	
    /**
     * Set the value of coursePointersDfltValsInd.
	 * @param value the new value of coursePointersDfltValsInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoursePointersDfltValsInd
     */
    public void setCoursePointersDfltValsInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateContEdsDfltValsInd.
     * @return the value of stateContEdsDfltValsInd.
	 * @see #setStateContEdsDfltValsInd
     */
    @MetaData (size=1, scale=0, offset=4, required=false)
    public String getStateContEdsDfltValsInd();
    	
    /**
     * Set the value of stateContEdsDfltValsInd.
	 * @param value the new value of stateContEdsDfltValsInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateContEdsDfltValsInd
     */
    public void setStateContEdsDfltValsInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of reciprocityStatesArea.
     * @return the value of reciprocityStatesArea.
	 * @see #setReciprocityStatesArea
     */
    @MetaData (size=240, scale=0, offset=5, required=false)
    public String getReciprocityStatesArea();
    	
    /**
     * Set the value of reciprocityStatesArea.
	 * @param value the new value of reciprocityStatesArea.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReciprocityStatesArea
     */
    public void setReciprocityStatesArea(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ProductTrainingRecordsReciprocityStates.
	 * @return the value of ProductTrainingRecordsReciprocityStates
     */
    @MetaData (size=4, occurrenceCount=60, offset=5)
    public List<ProductTrainingRecordsReciprocityStates> getProductTrainingRecordsReciprocityStates();
    
    /**
     * Create an new instance of ProductTrainingRecordsReciprocityStatesCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public ProductTrainingRecordsReciprocityStates createProductTrainingRecordsReciprocityStates() throws BusinessObjectException;
    
    /**
	 * Remove an object from the ProductTrainingRecordsReciprocityStates list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeProductTrainingRecordsReciprocityStates(ProductTrainingRecordsReciprocityStates value) throws BusinessObjectException;
    
    
    /**
     * Get the value of numberOfOccurrencesTcIdx.
     * @return the value of numberOfOccurrencesTcIdx.
	 * @see #setNumberOfOccurrencesTcIdx
     */
    @MetaData (size=4, scale=0, offset=245, required=false)
    public Long getNumberOfOccurrencesTcIdx();
    	
    /**
     * Set the value of numberOfOccurrencesTcIdx.
	 * @param value the new value of numberOfOccurrencesTcIdx.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumberOfOccurrencesTcIdx
     */
    public void setNumberOfOccurrencesTcIdx(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of ProductTrainingRecordsTrainingCourseIndex.
	 * @return the value of ProductTrainingRecordsTrainingCourseIndex
     */
    @MetaData (size=50, occurrenceCount=7000, offset=249)
    public List<ProductTrainingRecordsTrainingCourseIndex> getProductTrainingRecordsTrainingCourseIndex();
    
    /**
     * Create an new instance of ProductTrainingRecordsTrainingCourseIndexCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public ProductTrainingRecordsTrainingCourseIndex createProductTrainingRecordsTrainingCourseIndex() throws BusinessObjectException;
    
    /**
	 * Remove an object from the ProductTrainingRecordsTrainingCourseIndex list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeProductTrainingRecordsTrainingCourseIndex(ProductTrainingRecordsTrainingCourseIndex value) throws BusinessObjectException;
    
    
    /**
     * Get the value of numberOfOccurrencesCtedIdx.
     * @return the value of numberOfOccurrencesCtedIdx.
	 * @see #setNumberOfOccurrencesCtedIdx
     */
    @MetaData (size=4, scale=0, offset=350249, required=false)
    public Long getNumberOfOccurrencesCtedIdx();
    	
    /**
     * Set the value of numberOfOccurrencesCtedIdx.
	 * @param value the new value of numberOfOccurrencesCtedIdx.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumberOfOccurrencesCtedIdx
     */
    public void setNumberOfOccurrencesCtedIdx(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of ProductTrainingRecordsContinuingEducationIndex.
	 * @return the value of ProductTrainingRecordsContinuingEducationIndex
     */
    @MetaData (size=28, occurrenceCount=7000, offset=350253)
    public List<ProductTrainingRecordsContinuingEducationIndex> getProductTrainingRecordsContinuingEducationIndex();
    
    /**
     * Create an new instance of ProductTrainingRecordsContinuingEducationIndexCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public ProductTrainingRecordsContinuingEducationIndex createProductTrainingRecordsContinuingEducationIndex() throws BusinessObjectException;
    
    /**
	 * Remove an object from the ProductTrainingRecordsContinuingEducationIndex list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeProductTrainingRecordsContinuingEducationIndex(ProductTrainingRecordsContinuingEducationIndex value) throws BusinessObjectException;
    
}
