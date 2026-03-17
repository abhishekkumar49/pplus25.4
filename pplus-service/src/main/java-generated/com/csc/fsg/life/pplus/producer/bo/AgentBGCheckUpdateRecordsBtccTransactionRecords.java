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
 * Interface for AgentBGCheckUpdateRecordsBtccTransactionRecords object.
 */
public interface AgentBGCheckUpdateRecordsBtccTransactionRecords
	extends UserContextAware  

{
    
    /**
     * Get the value of userName.
     * @return the value of userName.
	 * @see #setUserName
     */
    @MetaData (size=30, scale=0, offset=0, required=false)
    public String getUserName();
    	
    /**
     * Set the value of userName.
	 * @param value the new value of userName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserName
     */
    public void setUserName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userPwd.
     * @return the value of userPwd.
	 * @see #setUserPwd
     */
    @MetaData (size=30, scale=0, offset=30, required=false)
    public String getUserPwd();
    	
    /**
     * Set the value of userPwd.
	 * @param value the new value of userPwd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserPwd
     */
    public void setUserPwd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of requestId.
     * @return the value of requestId.
	 * @see #setRequestId
     */
    @MetaData (size=100, scale=0, offset=60, required=false)
    public String getRequestId();
    	
    /**
     * Set the value of requestId.
	 * @param value the new value of requestId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRequestId
     */
    public void setRequestId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of clientCaseId.
     * @return the value of clientCaseId.
	 * @see #setClientCaseId
     */
    @MetaData (size=10, scale=0, offset=160, required=false)
    public String getClientCaseId();
    	
    /**
     * Set the value of clientCaseId.
	 * @param value the new value of clientCaseId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClientCaseId
     */
    public void setClientCaseId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statusCd.
     * @return the value of statusCd.
	 * @see #setStatusCd
     */
    @MetaData (size=30, scale=0, offset=170, required=false)
    public String getStatusCd();
    	
    /**
     * Set the value of statusCd.
	 * @param value the new value of statusCd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatusCd
     */
    public void setStatusCd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of passReviewStCd.
     * @return the value of passReviewStCd.
	 * @see #setPassReviewStCd
     */
    @MetaData (size=15, scale=0, offset=200, required=false)
    public String getPassReviewStCd();
    	
    /**
     * Set the value of passReviewStCd.
	 * @param value the new value of passReviewStCd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPassReviewStCd
     */
    public void setPassReviewStCd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of redirectLink.
     * @return the value of redirectLink.
	 * @see #setRedirectLink
     */
    @MetaData (size=50, scale=0, offset=215, required=false)
    public String getRedirectLink();
    	
    /**
     * Set the value of redirectLink.
	 * @param value the new value of redirectLink.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRedirectLink
     */
    public void setRedirectLink(String value) throws BusinessObjectException;
    
    /**
     * Get the value of requestReceivedDt.
     * @return the value of requestReceivedDt.
	 * @see #setRequestReceivedDt
     */
    @MetaData (size=50, scale=0, offset=265, required=false)
    public String getRequestReceivedDt();
    	
    /**
     * Set the value of requestReceivedDt.
	 * @param value the new value of requestReceivedDt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRequestReceivedDt
     */
    public void setRequestReceivedDt(String value) throws BusinessObjectException;
    
    /**
     * Get the value of description.
     * @return the value of description.
	 * @see #setDescription
     */
    @MetaData (size=50, scale=0, offset=315, required=false)
    public String getDescription();
    	
    /**
     * Set the value of description.
	 * @param value the new value of description.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDescription
     */
    public void setDescription(String value) throws BusinessObjectException;
    
    /**
     * Get the value of urilink.
     * @return the value of urilink.
	 * @see #setUrilink
     */
    @MetaData (size=50, scale=0, offset=365, required=false)
    public String getUrilink();
    	
    /**
     * Set the value of urilink.
	 * @param value the new value of urilink.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUrilink
     */
    public void setUrilink(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=415, required=false)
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
    @MetaData (size=1, scale=0, offset=441, required=false)
    public String getErrorInd();
    	
    /**
     * Set the value of errorInd.
	 * @param value the new value of errorInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrorInd
     */
    public void setErrorInd(String value) throws BusinessObjectException;
}
