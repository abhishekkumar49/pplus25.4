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
 * Interface for ProductTrainingValidationDtccTransactionRecords object.
 */
public interface ProductTrainingValidationDtccTransactionRecords
	extends UserContextAware  

{
    
    /**
     * Get the value of masterCompanyCode.
     * @return the value of masterCompanyCode.
	 * @see #setMasterCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getMasterCompanyCode();
    	
    /**
     * Set the value of masterCompanyCode.
	 * @param value the new value of masterCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMasterCompanyCode
     */
    public void setMasterCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of masterAgentId.
     * @return the value of masterAgentId.
	 * @see #setMasterAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getMasterAgentId();
    	
    /**
     * Set the value of masterAgentId.
	 * @param value the new value of masterAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMasterAgentId
     */
    public void setMasterAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateCode.
     * @return the value of stateCode.
	 * @see #setStateCode
     */
    @MetaData (size=3, scale=0, offset=13, required=false)
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productTraining.
     * @return the value of productTraining.
	 * @see #setProductTraining
     */
    @MetaData (size=6, scale=0, offset=16, required=false)
    public String getProductTraining();
    	
    /**
     * Set the value of productTraining.
	 * @param value the new value of productTraining.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductTraining
     */
    public void setProductTraining(String value) throws BusinessObjectException;
    
    /**
     * Get the value of courseHours.
     * @return the value of courseHours.
	 * @see #setCourseHours
     */
    @MetaData (size=3, scale=0, offset=22, required=false)
    public Long getCourseHours();
    	
    /**
     * Set the value of courseHours.
	 * @param value the new value of courseHours.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCourseHours
     */
    public void setCourseHours(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of ceuEffectiveDate.
     * @return the value of ceuEffectiveDate.
	 * @see #setCeuEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=25, required=false)
    public Date getCeuEffectiveDate();
    	
    /**
     * Set the value of ceuEffectiveDate.
	 * @param value the new value of ceuEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCeuEffectiveDate
     */
    public void setCeuEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of ceuExpirationDate.
     * @return the value of ceuExpirationDate.
	 * @see #setCeuExpirationDate
     */
    @MetaData (size=8, scale=0, offset=33, required=false)
    public Date getCeuExpirationDate();
    	
    /**
     * Set the value of ceuExpirationDate.
	 * @param value the new value of ceuExpirationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCeuExpirationDate
     */
    public void setCeuExpirationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=41, required=false)
    public String getLastChangeOperator();
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeDate.
     * @return the value of lastChangeDate.
	 * @see #setLastChangeDate
     */
    @MetaData (size=8, scale=0, offset=49, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=57, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errorInd.
     * @return the value of errorInd.
	 * @see #setErrorInd
     */
    @MetaData (size=1, scale=0, offset=83, required=false)
    public String getErrorInd();
    	
    /**
     * Set the value of errorInd.
	 * @param value the new value of errorInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrorInd
     */
    public void setErrorInd(String value) throws BusinessObjectException;
}
