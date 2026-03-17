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
 * Interface for ProductTrainingRecordsTrainingCourseIndex object.
 */
public interface ProductTrainingRecordsTrainingCourseIndex
	extends UserContextAware  

{
    
    /**
     * Get the value of trainingCourseStateCode.
     * @return the value of trainingCourseStateCode.
	 * @see #setTrainingCourseStateCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getTrainingCourseStateCode();
    	
    /**
     * Set the value of trainingCourseStateCode.
	 * @param value the new value of trainingCourseStateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrainingCourseStateCode
     */
    public void setTrainingCourseStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trainingCourseProductLine.
     * @return the value of trainingCourseProductLine.
	 * @see #setTrainingCourseProductLine
     */
    @MetaData (size=2, scale=0, offset=3, required=false, avref="ProductLine")
    public String getTrainingCourseProductLine();
    	
    /**
     * Set the value of trainingCourseProductLine.
	 * @param value the new value of trainingCourseProductLine.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrainingCourseProductLine
     */
    public void setTrainingCourseProductLine(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trainingCourseType.
     * @return the value of trainingCourseType.
	 * @see #setTrainingCourseType
     */
    @MetaData (size=2, scale=0, offset=5, required=false)
    public String getTrainingCourseType();
    	
    /**
     * Set the value of trainingCourseType.
	 * @param value the new value of trainingCourseType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrainingCourseType
     */
    public void setTrainingCourseType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trainingCourseGroup.
     * @return the value of trainingCourseGroup.
	 * @see #setTrainingCourseGroup
     */
    @MetaData (size=3, scale=0, offset=7, required=false)
    public String getTrainingCourseGroup();
    	
    /**
     * Set the value of trainingCourseGroup.
	 * @param value the new value of trainingCourseGroup.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrainingCourseGroup
     */
    public void setTrainingCourseGroup(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trainingCourse1.
     * @return the value of trainingCourse1.
	 * @see #setTrainingCourse1
     */
    @MetaData (size=6, scale=0, offset=10, required=false)
    public String getTrainingCourse1();
    	
    /**
     * Set the value of trainingCourse1.
	 * @param value the new value of trainingCourse1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrainingCourse1
     */
    public void setTrainingCourse1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trainingCourseHours1.
     * @return the value of trainingCourseHours1.
	 * @see #setTrainingCourseHours1
     */
    @MetaData (size=3, scale=0, offset=16, required=false)
    public Long getTrainingCourseHours1();
    	
    /**
     * Set the value of trainingCourseHours1.
	 * @param value the new value of trainingCourseHours1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrainingCourseHours1
     */
    public void setTrainingCourseHours1(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of trainingCourse2.
     * @return the value of trainingCourse2.
	 * @see #setTrainingCourse2
     */
    @MetaData (size=6, scale=0, offset=18, required=false)
    public String getTrainingCourse2();
    	
    /**
     * Set the value of trainingCourse2.
	 * @param value the new value of trainingCourse2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrainingCourse2
     */
    public void setTrainingCourse2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trainingCourseHours2.
     * @return the value of trainingCourseHours2.
	 * @see #setTrainingCourseHours2
     */
    @MetaData (size=3, scale=0, offset=24, required=false)
    public Long getTrainingCourseHours2();
    	
    /**
     * Set the value of trainingCourseHours2.
	 * @param value the new value of trainingCourseHours2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrainingCourseHours2
     */
    public void setTrainingCourseHours2(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of trainingCourse3.
     * @return the value of trainingCourse3.
	 * @see #setTrainingCourse3
     */
    @MetaData (size=6, scale=0, offset=26, required=false)
    public String getTrainingCourse3();
    	
    /**
     * Set the value of trainingCourse3.
	 * @param value the new value of trainingCourse3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrainingCourse3
     */
    public void setTrainingCourse3(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trainingCourseHours3.
     * @return the value of trainingCourseHours3.
	 * @see #setTrainingCourseHours3
     */
    @MetaData (size=3, scale=0, offset=32, required=false)
    public Long getTrainingCourseHours3();
    	
    /**
     * Set the value of trainingCourseHours3.
	 * @param value the new value of trainingCourseHours3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrainingCourseHours3
     */
    public void setTrainingCourseHours3(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of trainingCourse4.
     * @return the value of trainingCourse4.
	 * @see #setTrainingCourse4
     */
    @MetaData (size=6, scale=0, offset=34, required=false)
    public String getTrainingCourse4();
    	
    /**
     * Set the value of trainingCourse4.
	 * @param value the new value of trainingCourse4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrainingCourse4
     */
    public void setTrainingCourse4(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trainingCourseHours4.
     * @return the value of trainingCourseHours4.
	 * @see #setTrainingCourseHours4
     */
    @MetaData (size=3, scale=0, offset=40, required=false)
    public Long getTrainingCourseHours4();
    	
    /**
     * Set the value of trainingCourseHours4.
	 * @param value the new value of trainingCourseHours4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrainingCourseHours4
     */
    public void setTrainingCourseHours4(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of trainingCourse5.
     * @return the value of trainingCourse5.
	 * @see #setTrainingCourse5
     */
    @MetaData (size=6, scale=0, offset=42, required=false)
    public String getTrainingCourse5();
    	
    /**
     * Set the value of trainingCourse5.
	 * @param value the new value of trainingCourse5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrainingCourse5
     */
    public void setTrainingCourse5(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trainingCourseHours5.
     * @return the value of trainingCourseHours5.
	 * @see #setTrainingCourseHours5
     */
    @MetaData (size=3, scale=0, offset=48, required=false)
    public Long getTrainingCourseHours5();
    	
    /**
     * Set the value of trainingCourseHours5.
	 * @param value the new value of trainingCourseHours5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrainingCourseHours5
     */
    public void setTrainingCourseHours5(Long value) throws BusinessObjectException;
}
