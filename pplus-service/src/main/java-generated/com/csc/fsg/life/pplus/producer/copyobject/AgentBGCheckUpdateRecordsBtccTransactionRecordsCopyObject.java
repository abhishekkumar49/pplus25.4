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

import com.csc.fsg.life.pplus.producer.bo.AgentBGCheckUpdateRecordsBtccTransactionRecords;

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
 *  Copy Object class that represents copybook CXGDOBTC.
 */
public class AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject
    extends CopyObject 
    implements AgentBGCheckUpdateRecordsBtccTransactionRecords 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[442];
        setUserName("");
        setUserPwd("");
        setRequestId("");
        setClientCaseId("");
        setStatusCd("");
        setPassReviewStCd("");
        setRedirectLink("");
        setRequestReceivedDt("");
        setDescription("");
        setUrilink("");
        setTimeStamp("");
        setErrorInd("");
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

        initialized = true;
    }

    /**
	 * Create a AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentBGCheckUpdateRecordsBtccTransactionRecordsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 442)
            throw new CopyObjectException("Invalid length for AgentBGCheckUpdateRecordsBtccTransactionRecords copybook, length must be less than 442 but length is " + copybookData.length);
               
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
		return "CXGDOBTC";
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
    public boolean isAgentBGCheckUpdateRecordsBtccTransactionRecordsPopulated()
        throws CopyObjectException
    {
        if (getUserName().trim().length() != 0)
            return true;
        if (getUserPwd().trim().length() != 0)
            return true;
        if (getRequestId().trim().length() != 0)
            return true;
        if (getClientCaseId().trim().length() != 0)
            return true;
        if (getStatusCd().trim().length() != 0)
            return true;
        if (getPassReviewStCd().trim().length() != 0)
            return true;
        if (getRedirectLink().trim().length() != 0)
            return true;
        if (getRequestReceivedDt().trim().length() != 0)
            return true;
        if (getDescription().trim().length() != 0)
            return true;
        if (getUrilink().trim().length() != 0)
            return true;
        if (getTimeStamp().trim().length() != 0)
            return true;
        if (getErrorInd().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of userName.
	 * @return the value of userName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserName
     */
    public String getUserName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(0, 30)).trim();
    }
    	
    /**
     * Set the value of userName.
	 * @param value the new value of userName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserName
     */
    public void setUserName(String value)
        throws CopyObjectException
    {
        validateString("userName", 30, value);
        replaceBytes(0, 30, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of userPwd.
	 * @return the value of userPwd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserPwd
     */
    public String getUserPwd()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(30, 60)).trim();
    }
    	
    /**
     * Set the value of userPwd.
	 * @param value the new value of userPwd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserPwd
     */
    public void setUserPwd(String value)
        throws CopyObjectException
    {
        validateString("userPwd", 30, value);
        replaceBytes(30, 60, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of requestId.
	 * @return the value of requestId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRequestId
     */
    public String getRequestId()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(60, 160)).trim();
    }
    	
    /**
     * Set the value of requestId.
	 * @param value the new value of requestId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRequestId
     */
    public void setRequestId(String value)
        throws CopyObjectException
    {
        validateString("requestId", 100, value);
        replaceBytes(60, 160, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of clientCaseId.
	 * @return the value of clientCaseId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClientCaseId
     */
    public String getClientCaseId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(160, 170)).trim();
    }
    	
    /**
     * Set the value of clientCaseId.
	 * @param value the new value of clientCaseId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClientCaseId
     */
    public void setClientCaseId(String value)
        throws CopyObjectException
    {
        validateString("clientCaseId", 10, value);
        replaceBytes(160, 170, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of statusCd.
	 * @return the value of statusCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatusCd
     */
    public String getStatusCd()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(170, 200)).trim();
    }
    	
    /**
     * Set the value of statusCd.
	 * @param value the new value of statusCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatusCd
     */
    public void setStatusCd(String value)
        throws CopyObjectException
    {
        validateString("statusCd", 30, value);
        replaceBytes(170, 200, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of passReviewStCd.
	 * @return the value of passReviewStCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPassReviewStCd
     */
    public String getPassReviewStCd()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(200, 215)).trim();
    }
    	
    /**
     * Set the value of passReviewStCd.
	 * @param value the new value of passReviewStCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPassReviewStCd
     */
    public void setPassReviewStCd(String value)
        throws CopyObjectException
    {
        validateString("passReviewStCd", 15, value);
        replaceBytes(200, 215, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of redirectLink.
	 * @return the value of redirectLink.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRedirectLink
     */
    public String getRedirectLink()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(215, 265)).trim();
    }
    	
    /**
     * Set the value of redirectLink.
	 * @param value the new value of redirectLink.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRedirectLink
     */
    public void setRedirectLink(String value)
        throws CopyObjectException
    {
        validateString("redirectLink", 50, value);
        replaceBytes(215, 265, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
     * Get the value of requestReceivedDt.
	 * @return the value of requestReceivedDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRequestReceivedDt
     */
    public String getRequestReceivedDt()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(265, 315)).trim();
    }
    	
    /**
     * Set the value of requestReceivedDt.
	 * @param value the new value of requestReceivedDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRequestReceivedDt
     */
    public void setRequestReceivedDt(String value)
        throws CopyObjectException
    {
        validateString("requestReceivedDt", 50, value);
        replaceBytes(265, 315, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
     * Get the value of description.
	 * @return the value of description.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDescription
     */
    public String getDescription()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(315, 365)).trim();
    }
    	
    /**
     * Set the value of description.
	 * @param value the new value of description.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDescription
     */
    public void setDescription(String value)
        throws CopyObjectException
    {
        validateString("description", 50, value);
        replaceBytes(315, 365, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
     * Get the value of urilink.
	 * @return the value of urilink.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUrilink
     */
    public String getUrilink()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(365, 415)).trim();
    }
    	
    /**
     * Set the value of urilink.
	 * @param value the new value of urilink.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUrilink
     */
    public void setUrilink(String value)
        throws CopyObjectException
    {
        validateString("urilink", 50, value);
        replaceBytes(365, 415, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(415, 441)).trim();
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
        replaceBytes(415, 441, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of errorInd.
	 * @return the value of errorInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorInd
     */
    public String getErrorInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(441, 442)).trim();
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
        replaceBytes(441, 442, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "UserName", detailList);
        addDetail(prefix, "UserPwd", detailList);
        addDetail(prefix, "RequestId", detailList);
        addDetail(prefix, "ClientCaseId", detailList);
        addDetail(prefix, "StatusCd", detailList);
        addDetail(prefix, "PassReviewStCd", detailList);
        addDetail(prefix, "RedirectLink", detailList);
        addDetail(prefix, "RequestReceivedDt", detailList);
        addDetail(prefix, "Description", detailList);
        addDetail(prefix, "Urilink", detailList);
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
        builder.append("UserName", getUserName());
        builder.append("UserPwd", getUserPwd());
        builder.append("RequestId", getRequestId());
        builder.append("ClientCaseId", getClientCaseId());
        builder.append("StatusCd", getStatusCd());
        builder.append("PassReviewStCd", getPassReviewStCd());
        builder.append("RedirectLink", getRedirectLink());
        builder.append("RequestReceivedDt", getRequestReceivedDt());
        builder.append("Description", getDescription());
        builder.append("Urilink", getUrilink());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("ErrorInd", getErrorInd());
        return builder.toString();
	}
}
