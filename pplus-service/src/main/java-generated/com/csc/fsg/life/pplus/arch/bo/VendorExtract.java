package com.csc.fsg.life.pplus.arch.bo;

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
 * Interface for VendorExtract object.
 */
public interface VendorExtract
	extends UserContextAware  

{
    
    /**
     * Get the value of vendorId.
     * @return the value of vendorId.
	 * @see #setVendorId
     */
    @MetaData (size=2, scale=0, offset=0, required=false)
    public String getVendorId();
    	
    /**
     * Set the value of vendorId.
	 * @param value the new value of vendorId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getVendorId
     */
    public void setVendorId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of extractType.
     * @return the value of extractType.
	 * @see #setExtractType
     */
    @MetaData (size=2, scale=0, offset=2, required=false)
    public String getExtractType();
    	
    /**
     * Set the value of extractType.
	 * @param value the new value of extractType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getExtractType
     */
    public void setExtractType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of courseId.
     * @return the value of courseId.
	 * @see #setCourseId
     */
    @MetaData (size=6, scale=0, offset=4, required=false)
    public String getCourseId();
    	
    /**
     * Set the value of courseId.
	 * @param value the new value of courseId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCourseId
     */
    public void setCourseId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of vendorCourseId.
     * @return the value of vendorCourseId.
	 * @see #setVendorCourseId
     */
    @MetaData (size=50, scale=0, offset=10, required=false)
    public String getVendorCourseId();
    	
    /**
     * Set the value of vendorCourseId.
	 * @param value the new value of vendorCourseId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getVendorCourseId
     */
    public void setVendorCourseId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of extractFrequencyCode.
     * @return the value of extractFrequencyCode.
	 * @see #setExtractFrequencyCode
     */
    @MetaData (size=2, scale=0, offset=60, required=false)
    public String getExtractFrequencyCode();
    	
    /**
     * Set the value of extractFrequencyCode.
	 * @param value the new value of extractFrequencyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getExtractFrequencyCode
     */
    public void setExtractFrequencyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nextExtractDate.
     * @return the value of nextExtractDate.
	 * @see #setNextExtractDate
     */
    @MetaData (size=8, scale=0, offset=62, required=false)
    public Date getNextExtractDate();
    	
    /**
     * Set the value of nextExtractDate.
	 * @param value the new value of nextExtractDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextExtractDate
     */
    public void setNextExtractDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastExtractDate.
     * @return the value of lastExtractDate.
	 * @see #setLastExtractDate
     */
    @MetaData (size=8, scale=0, offset=70, required=false)
    public Date getLastExtractDate();
    	
    /**
     * Set the value of lastExtractDate.
	 * @param value the new value of lastExtractDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastExtractDate
     */
    public void setLastExtractDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChgOperator.
     * @return the value of lastChgOperator.
	 * @see #setLastChgOperator
     */
    @MetaData (size=8, scale=0, offset=78, required=false)
    public String getLastChgOperator();
    	
    /**
     * Set the value of lastChgOperator.
	 * @param value the new value of lastChgOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChgOperator
     */
    public void setLastChgOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChgDate.
     * @return the value of lastChgDate.
	 * @see #setLastChgDate
     */
    @MetaData (size=8, scale=0, offset=86, required=false)
    public Date getLastChgDate();
    	
    /**
     * Set the value of lastChgDate.
	 * @param value the new value of lastChgDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChgDate
     */
    public void setLastChgDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=94, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
}
