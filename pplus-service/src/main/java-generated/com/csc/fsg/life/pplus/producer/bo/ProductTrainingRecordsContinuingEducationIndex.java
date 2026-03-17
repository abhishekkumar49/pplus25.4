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
 * Interface for ProductTrainingRecordsContinuingEducationIndex object.
 */
public interface ProductTrainingRecordsContinuingEducationIndex
	extends UserContextAware  

{
    
    /**
     * Get the value of continuingEducationState.
     * @return the value of continuingEducationState.
	 * @see #setContinuingEducationState
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getContinuingEducationState();
    	
    /**
     * Set the value of continuingEducationState.
	 * @param value the new value of continuingEducationState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContinuingEducationState
     */
    public void setContinuingEducationState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of continuingEducationCourse.
     * @return the value of continuingEducationCourse.
	 * @see #setContinuingEducationCourse
     */
    @MetaData (size=6, scale=0, offset=3, required=false)
    public String getContinuingEducationCourse();
    	
    /**
     * Set the value of continuingEducationCourse.
	 * @param value the new value of continuingEducationCourse.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContinuingEducationCourse
     */
    public void setContinuingEducationCourse(String value) throws BusinessObjectException;
    
    /**
     * Get the value of continuingEducationEffDate.
     * @return the value of continuingEducationEffDate.
	 * @see #setContinuingEducationEffDate
     */
    @MetaData (size=8, scale=0, offset=9, required=false)
    public Date getContinuingEducationEffDate();
    	
    /**
     * Set the value of continuingEducationEffDate.
	 * @param value the new value of continuingEducationEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContinuingEducationEffDate
     */
    public void setContinuingEducationEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of continuingEducationExpDate.
     * @return the value of continuingEducationExpDate.
	 * @see #setContinuingEducationExpDate
     */
    @MetaData (size=8, scale=0, offset=17, required=false)
    public Date getContinuingEducationExpDate();
    	
    /**
     * Set the value of continuingEducationExpDate.
	 * @param value the new value of continuingEducationExpDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContinuingEducationExpDate
     */
    public void setContinuingEducationExpDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of continuingEducationHours.
     * @return the value of continuingEducationHours.
	 * @see #setContinuingEducationHours
     */
    @MetaData (size=3, scale=0, offset=25, required=false)
    public Long getContinuingEducationHours();
    	
    /**
     * Set the value of continuingEducationHours.
	 * @param value the new value of continuingEducationHours.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContinuingEducationHours
     */
    public void setContinuingEducationHours(Long value) throws BusinessObjectException;
}
