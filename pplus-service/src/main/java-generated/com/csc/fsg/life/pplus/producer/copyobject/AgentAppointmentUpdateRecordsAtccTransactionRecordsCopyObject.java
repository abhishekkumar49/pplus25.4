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

import com.csc.fsg.life.pplus.producer.bo.AgentAppointmentUpdateRecordsAtccTransactionRecords;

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
 *  Copy Object class that represents copybook CXGDOATC.
 */
public class AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject
    extends CopyObject 
    implements AgentAppointmentUpdateRecordsAtccTransactionRecords 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[11909];
        try {
            setClientOrderNum("");
            setOrderNumber("");
            setOrderSequence("");
            setOrderStatus("");
            setModifiedDate("");
            setComment("");
            setItemNumber(new Long(0));
            setTaxId("");
            setServiceInfo("");
            setFtype("");
            setJuris("");
            setJurisDesc("");
            setSponsoringCompany("");
            setStatusInfo("");
            setStatusC("");
            setModifiedDt("");
            setItemComment("");
            setDescription("");
            setNiprCode(new Long(0));
            setEffectiveDate(null);
            setReason("");
            setTarget("");
            setAddedDate("");
            setClientOrderNumber(new Long(0));
            setRegedOrderNumber(new Long(0));
            setProducer("");
            setFiling("");
            setStatusDescription("");
            setStatusCode(new Long(0));
            setErrorStatusDesc("");
            setTimeStamp("");
            setErrorInd("");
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
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentAppointmentUpdateRecordsAtccTransactionRecordsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 11909)
            throw new CopyObjectException("Invalid length for AgentAppointmentUpdateRecordsAtccTransactionRecords copybook, length must be less than 11909 but length is " + copybookData.length);
               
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
		return "CXGDOATC";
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
    public boolean isAgentAppointmentUpdateRecordsAtccTransactionRecordsPopulated()
        throws CopyObjectException
    {
        if (getClientOrderNum().trim().length() != 0)
            return true;
        if (getOrderNumber().trim().length() != 0)
            return true;
        if (getOrderSequence().trim().length() != 0)
            return true;
        if (getOrderStatus().trim().length() != 0)
            return true;
        if (getModifiedDate().trim().length() != 0)
            return true;
        if (getComment().trim().length() != 0)
            return true;
        if (getItemNumber().longValue() != 0)
            return true;
        if (getTaxId().trim().length() != 0)
            return true;
        if (getServiceInfo().trim().length() != 0)
            return true;
        if (getFtype().trim().length() != 0)
            return true;
        if (getJuris().trim().length() != 0)
            return true;
        if (getJurisDesc().trim().length() != 0)
            return true;
        if (getSponsoringCompany().trim().length() != 0)
            return true;
        if (getStatusInfo().trim().length() != 0)
            return true;
        if (getStatusC().trim().length() != 0)
            return true;
        if (getModifiedDt().trim().length() != 0)
            return true;
        if (getItemComment().trim().length() != 0)
            return true;
        if (getDescription().trim().length() != 0)
            return true;
        if (getNiprCode().longValue() != 0)
            return true;
        if (getEffectiveDate() != null)
            return true;
        if (getReason().trim().length() != 0)
            return true;
        if (getTarget().trim().length() != 0)
            return true;
        if (getAddedDate().trim().length() != 0)
            return true;
        if (getClientOrderNumber().longValue() != 0)
            return true;
        if (getRegedOrderNumber().longValue() != 0)
            return true;
        if (getProducer().trim().length() != 0)
            return true;
        if (getFiling().trim().length() != 0)
            return true;
        if (getStatusDescription().trim().length() != 0)
            return true;
        if (getStatusCode().longValue() != 0)
            return true;
        if (getErrorStatusDesc().trim().length() != 0)
            return true;
        if (getTimeStamp().trim().length() != 0)
            return true;
        if (getErrorInd().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of clientOrderNum.
	 * @return the value of clientOrderNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClientOrderNum
     */
    public String getClientOrderNum()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(0, 25)).trim();
    }
    	
    /**
     * Set the value of clientOrderNum.
	 * @param value the new value of clientOrderNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClientOrderNum
     */
    public void setClientOrderNum(String value)
        throws CopyObjectException
    {
        validateString("clientOrderNum", 25, value);
        replaceBytes(0, 25, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of orderNumber.
	 * @return the value of orderNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOrderNumber
     */
    public String getOrderNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 11, 0, getBytes(25, 36)).trim();
    }
    	
    /**
     * Set the value of orderNumber.
	 * @param value the new value of orderNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOrderNumber
     */
    public void setOrderNumber(String value)
        throws CopyObjectException
    {
        validateString("orderNumber", 11, value);
        replaceBytes(25, 36, convertToHost(Converter.ALPHANUM, 11, 0, value));
    }
    
    /**
     * Get the value of orderSequence.
	 * @return the value of orderSequence.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOrderSequence
     */
    public String getOrderSequence()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(36, 51)).trim();
    }
    	
    /**
     * Set the value of orderSequence.
	 * @param value the new value of orderSequence.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOrderSequence
     */
    public void setOrderSequence(String value)
        throws CopyObjectException
    {
        validateString("orderSequence", 15, value);
        replaceBytes(36, 51, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of orderStatus.
	 * @return the value of orderStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOrderStatus
     */
    public String getOrderStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(51, 111)).trim();
    }
    	
    /**
     * Set the value of orderStatus.
	 * @param value the new value of orderStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOrderStatus
     */
    public void setOrderStatus(String value)
        throws CopyObjectException
    {
        validateString("orderStatus", 60, value);
        replaceBytes(51, 111, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of modifiedDate.
	 * @return the value of modifiedDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setModifiedDate
     */
    public String getModifiedDate()
    {
        return convertFromHost(Converter.ALPHANUM, 22, 0, getBytes(111, 133)).trim();
    }
    	
    /**
     * Set the value of modifiedDate.
	 * @param value the new value of modifiedDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getModifiedDate
     */
    public void setModifiedDate(String value)
        throws CopyObjectException
    {
        validateString("modifiedDate", 22, value);
        replaceBytes(111, 133, convertToHost(Converter.ALPHANUM, 22, 0, value));
    }
    
    /**
     * Get the value of comment.
	 * @return the value of comment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setComment
     */
    public String getComment()
    {
        return convertFromHost(Converter.ALPHANUM, 4000, 0, getBytes(133, 4133)).trim();
    }
    	
    /**
     * Set the value of comment.
	 * @param value the new value of comment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getComment
     */
    public void setComment(String value)
        throws CopyObjectException
    {
        validateString("comment", 4000, value);
        replaceBytes(133, 4133, convertToHost(Converter.ALPHANUM, 4000, 0, value));
    }
    
    /**
     * Get the value of itemNumber.
	 * @return the value of itemNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setItemNumber
     */
    public Long getItemNumber()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 15, 0, getBytes(4133, 4148)));
    }
    	
    /**
     * Set the value of itemNumber.
	 * @param value the new value of itemNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getItemNumber
     */
    public void setItemNumber(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("itemNumber", 15, 0, value);
        replaceBytes(4133, 4148, convertToHost(Converter.NUMERIC, 15, 0, value.toString()));
    }
    
    /**
     * Get the value of taxId.
	 * @return the value of taxId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxId
     */
    public String getTaxId()
    {
        return convertFromHost(Converter.ALPHANUM, 11, 0, getBytes(4148, 4159)).trim();
    }
    	
    /**
     * Set the value of taxId.
	 * @param value the new value of taxId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxId
     */
    public void setTaxId(String value)
        throws CopyObjectException
    {
        validateString("taxId", 11, value);
        replaceBytes(4148, 4159, convertToHost(Converter.ALPHANUM, 11, 0, value));
    }
    
    /**
     * Get the value of serviceInfo.
	 * @return the value of serviceInfo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServiceInfo
     */
    public String getServiceInfo()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(4159, 4219)).trim();
    }
    	
    /**
     * Set the value of serviceInfo.
	 * @param value the new value of serviceInfo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServiceInfo
     */
    public void setServiceInfo(String value)
        throws CopyObjectException
    {
        validateString("serviceInfo", 60, value);
        replaceBytes(4159, 4219, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of ftype.
	 * @return the value of ftype.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFtype
     */
    public String getFtype()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(4219, 4220)).trim();
    }
    	
    /**
     * Set the value of ftype.
	 * @param value the new value of ftype.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFtype
     */
    public void setFtype(String value)
        throws CopyObjectException
    {
        validateString("ftype", 1, value);
        replaceBytes(4219, 4220, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of juris.
	 * @return the value of juris.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setJuris
     */
    public String getJuris()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(4220, 4222)).trim();
    }
    	
    /**
     * Set the value of juris.
	 * @param value the new value of juris.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getJuris
     */
    public void setJuris(String value)
        throws CopyObjectException
    {
        validateString("juris", 2, value);
        replaceBytes(4220, 4222, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of jurisDesc.
	 * @return the value of jurisDesc.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setJurisDesc
     */
    public String getJurisDesc()
    {
        return convertFromHost(Converter.ALPHANUM, 40, 0, getBytes(4222, 4262)).trim();
    }
    	
    /**
     * Set the value of jurisDesc.
	 * @param value the new value of jurisDesc.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getJurisDesc
     */
    public void setJurisDesc(String value)
        throws CopyObjectException
    {
        validateString("jurisDesc", 40, value);
        replaceBytes(4222, 4262, convertToHost(Converter.ALPHANUM, 40, 0, value));
    }
    
    /**
     * Get the value of sponsoringCompany.
	 * @return the value of sponsoringCompany.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSponsoringCompany
     */
    public String getSponsoringCompany()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(4262, 4312)).trim();
    }
    	
    /**
     * Set the value of sponsoringCompany.
	 * @param value the new value of sponsoringCompany.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSponsoringCompany
     */
    public void setSponsoringCompany(String value)
        throws CopyObjectException
    {
        validateString("sponsoringCompany", 50, value);
        replaceBytes(4262, 4312, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
     * Get the value of statusInfo.
	 * @return the value of statusInfo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatusInfo
     */
    public String getStatusInfo()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(4312, 4372)).trim();
    }
    	
    /**
     * Set the value of statusInfo.
	 * @param value the new value of statusInfo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatusInfo
     */
    public void setStatusInfo(String value)
        throws CopyObjectException
    {
        validateString("statusInfo", 60, value);
        replaceBytes(4312, 4372, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of statusC.
	 * @return the value of statusC.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatusC
     */
    public String getStatusC()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(4372, 4374)).trim();
    }
    	
    /**
     * Set the value of statusC.
	 * @param value the new value of statusC.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatusC
     */
    public void setStatusC(String value)
        throws CopyObjectException
    {
        validateString("statusC", 2, value);
        replaceBytes(4372, 4374, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of modifiedDt.
	 * @return the value of modifiedDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setModifiedDt
     */
    public String getModifiedDt()
    {
        return convertFromHost(Converter.ALPHANUM, 22, 0, getBytes(4374, 4396)).trim();
    }
    	
    /**
     * Set the value of modifiedDt.
	 * @param value the new value of modifiedDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getModifiedDt
     */
    public void setModifiedDt(String value)
        throws CopyObjectException
    {
        validateString("modifiedDt", 22, value);
        replaceBytes(4374, 4396, convertToHost(Converter.ALPHANUM, 22, 0, value));
    }
    
    /**
     * Get the value of itemComment.
	 * @return the value of itemComment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setItemComment
     */
    public String getItemComment()
    {
        return convertFromHost(Converter.ALPHANUM, 2000, 0, getBytes(4396, 6396)).trim();
    }
    	
    /**
     * Set the value of itemComment.
	 * @param value the new value of itemComment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getItemComment
     */
    public void setItemComment(String value)
        throws CopyObjectException
    {
        validateString("itemComment", 2000, value);
        replaceBytes(4396, 6396, convertToHost(Converter.ALPHANUM, 2000, 0, value));
    }
    
    /**
     * Get the value of description.
	 * @return the value of description.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDescription
     */
    public String getDescription()
    {
        return convertFromHost(Converter.ALPHANUM, 200, 0, getBytes(6396, 6596)).trim();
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
        validateString("description", 200, value);
        replaceBytes(6396, 6596, convertToHost(Converter.ALPHANUM, 200, 0, value));
    }
    
    /**
     * Get the value of niprCode.
	 * @return the value of niprCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNiprCode
     */
    public Long getNiprCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 5, 0, getBytes(6596, 6601)));
    }
    	
    /**
     * Set the value of niprCode.
	 * @param value the new value of niprCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNiprCode
     */
    public void setNiprCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("niprCode", 5, 0, value);
        replaceBytes(6596, 6601, convertToHost(Converter.NUMERIC, 5, 0, value.toString()));
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        Date date = null;
        String date10 = convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(6601, 6611));
        if (date10.equals("0001/01/01"))
            return date;
            
        try {
            date = DateHelper.parseDate9s(date10, "yyyy/MM/dd");
        } catch(Exception e) {
            log.error(e);
        }
        return date;
    }
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value)
        throws CopyObjectException
    {
        String date10String = "0001/01/01";
        if (value != null) {
            validateDate("effectiveDate", 10, value);
            Calendar cal = Calendar.getInstance();
            cal.setTime(value);
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH) + 1;
            int day = cal.get(Calendar.DAY_OF_MONTH);
            String yearString = String.valueOf(year);
            if (year == 1)
                yearString = "000" + year;
            String monthString = String.valueOf(month);
            if (month < 10)
                monthString = "0" + month;
            String dayString = String.valueOf(day);
            if (day < 10)
                dayString = "0" + day;
            date10String = yearString + "/"
                        + monthString + "/"
                        + dayString;
        }
        replaceBytes(6601, 6611, convertToHost(Converter.ALPHANUM, 10, 0, date10String));
    }
    
    /**
     * Get the value of reason.
	 * @return the value of reason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReason
     */
    public String getReason()
    {
        return convertFromHost(Converter.ALPHANUM, 4000, 0, getBytes(6611, 10611)).trim();
    }
    	
    /**
     * Set the value of reason.
	 * @param value the new value of reason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReason
     */
    public void setReason(String value)
        throws CopyObjectException
    {
        validateString("reason", 4000, value);
        replaceBytes(6611, 10611, convertToHost(Converter.ALPHANUM, 4000, 0, value));
    }
    
    /**
     * Get the value of target.
	 * @return the value of target.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTarget
     */
    public String getTarget()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(10611, 10711)).trim();
    }
    	
    /**
     * Set the value of target.
	 * @param value the new value of target.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTarget
     */
    public void setTarget(String value)
        throws CopyObjectException
    {
        validateString("target", 100, value);
        replaceBytes(10611, 10711, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of addedDate.
	 * @return the value of addedDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddedDate
     */
    public String getAddedDate()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(10711, 10741)).trim();
    }
    	
    /**
     * Set the value of addedDate.
	 * @param value the new value of addedDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddedDate
     */
    public void setAddedDate(String value)
        throws CopyObjectException
    {
        validateString("addedDate", 30, value);
        replaceBytes(10711, 10741, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of clientOrderNumber.
	 * @return the value of clientOrderNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClientOrderNumber
     */
    public Long getClientOrderNumber()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 11, 0, getBytes(10741, 10752)));
    }
    	
    /**
     * Set the value of clientOrderNumber.
	 * @param value the new value of clientOrderNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClientOrderNumber
     */
    public void setClientOrderNumber(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("clientOrderNumber", 11, 0, value);
        replaceBytes(10741, 10752, convertToHost(Converter.NUMERIC, 11, 0, value.toString()));
    }
    
    /**
     * Get the value of regedOrderNumber.
	 * @return the value of regedOrderNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRegedOrderNumber
     */
    public Long getRegedOrderNumber()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 11, 0, getBytes(10752, 10763)));
    }
    	
    /**
     * Set the value of regedOrderNumber.
	 * @param value the new value of regedOrderNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRegedOrderNumber
     */
    public void setRegedOrderNumber(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("regedOrderNumber", 11, 0, value);
        replaceBytes(10752, 10763, convertToHost(Converter.NUMERIC, 11, 0, value.toString()));
    }
    
    /**
     * Get the value of producer.
	 * @return the value of producer.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducer
     */
    public String getProducer()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(10763, 10863)).trim();
    }
    	
    /**
     * Set the value of producer.
	 * @param value the new value of producer.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProducer
     */
    public void setProducer(String value)
        throws CopyObjectException
    {
        validateString("producer", 100, value);
        replaceBytes(10763, 10863, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of filing.
	 * @return the value of filing.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFiling
     */
    public String getFiling()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(10863, 10878)).trim();
    }
    	
    /**
     * Set the value of filing.
	 * @param value the new value of filing.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFiling
     */
    public void setFiling(String value)
        throws CopyObjectException
    {
        validateString("filing", 15, value);
        replaceBytes(10863, 10878, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of statusDescription.
	 * @return the value of statusDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatusDescription
     */
    public String getStatusDescription()
    {
        return convertFromHost(Converter.ALPHANUM, 500, 0, getBytes(10878, 11378)).trim();
    }
    	
    /**
     * Set the value of statusDescription.
	 * @param value the new value of statusDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatusDescription
     */
    public void setStatusDescription(String value)
        throws CopyObjectException
    {
        validateString("statusDescription", 500, value);
        replaceBytes(10878, 11378, convertToHost(Converter.ALPHANUM, 500, 0, value));
    }
    
    /**
     * Get the value of statusCode.
	 * @return the value of statusCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatusCode
     */
    public Long getStatusCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 4, 0, getBytes(11378, 11382)));
    }
    	
    /**
     * Set the value of statusCode.
	 * @param value the new value of statusCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatusCode
     */
    public void setStatusCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("statusCode", 4, 0, value);
        replaceBytes(11378, 11382, convertToHost(Converter.NUMERIC, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of errorStatusDesc.
	 * @return the value of errorStatusDesc.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorStatusDesc
     */
    public String getErrorStatusDesc()
    {
        return convertFromHost(Converter.ALPHANUM, 500, 0, getBytes(11382, 11882)).trim();
    }
    	
    /**
     * Set the value of errorStatusDesc.
	 * @param value the new value of errorStatusDesc.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrorStatusDesc
     */
    public void setErrorStatusDesc(String value)
        throws CopyObjectException
    {
        validateString("errorStatusDesc", 500, value);
        replaceBytes(11382, 11882, convertToHost(Converter.ALPHANUM, 500, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(11882, 11908)).trim();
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
        replaceBytes(11882, 11908, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of errorInd.
	 * @return the value of errorInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorInd
     */
    public String getErrorInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11908, 11909)).trim();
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
        replaceBytes(11908, 11909, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "ClientOrderNum", detailList);
        addDetail(prefix, "OrderNumber", detailList);
        addDetail(prefix, "OrderSequence", detailList);
        addDetail(prefix, "OrderStatus", detailList);
        addDetail(prefix, "ModifiedDate", detailList);
        addDetail(prefix, "Comment", detailList);
        addDetail(prefix, "ItemNumber", detailList);
        addDetail(prefix, "TaxId", detailList);
        addDetail(prefix, "ServiceInfo", detailList);
        addDetail(prefix, "Ftype", detailList);
        addDetail(prefix, "Juris", detailList);
        addDetail(prefix, "JurisDesc", detailList);
        addDetail(prefix, "SponsoringCompany", detailList);
        addDetail(prefix, "StatusInfo", detailList);
        addDetail(prefix, "StatusC", detailList);
        addDetail(prefix, "ModifiedDt", detailList);
        addDetail(prefix, "ItemComment", detailList);
        addDetail(prefix, "Description", detailList);
        addDetail(prefix, "NiprCode", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "Reason", detailList);
        addDetail(prefix, "Target", detailList);
        addDetail(prefix, "AddedDate", detailList);
        addDetail(prefix, "ClientOrderNumber", detailList);
        addDetail(prefix, "RegedOrderNumber", detailList);
        addDetail(prefix, "Producer", detailList);
        addDetail(prefix, "Filing", detailList);
        addDetail(prefix, "StatusDescription", detailList);
        addDetail(prefix, "StatusCode", detailList);
        addDetail(prefix, "ErrorStatusDesc", detailList);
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
        builder.append("ClientOrderNum", getClientOrderNum());
        builder.append("OrderNumber", getOrderNumber());
        builder.append("OrderSequence", getOrderSequence());
        builder.append("OrderStatus", getOrderStatus());
        builder.append("ModifiedDate", getModifiedDate());
        builder.append("Comment", getComment());
        builder.append("ItemNumber", getItemNumber());
        builder.append("TaxId", getTaxId());
        builder.append("ServiceInfo", getServiceInfo());
        builder.append("Ftype", getFtype());
        builder.append("Juris", getJuris());
        builder.append("JurisDesc", getJurisDesc());
        builder.append("SponsoringCompany", getSponsoringCompany());
        builder.append("StatusInfo", getStatusInfo());
        builder.append("StatusC", getStatusC());
        builder.append("ModifiedDt", getModifiedDt());
        builder.append("ItemComment", getItemComment());
        builder.append("Description", getDescription());
        builder.append("NiprCode", getNiprCode());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("Reason", getReason());
        builder.append("Target", getTarget());
        builder.append("AddedDate", getAddedDate());
        builder.append("ClientOrderNumber", getClientOrderNumber());
        builder.append("RegedOrderNumber", getRegedOrderNumber());
        builder.append("Producer", getProducer());
        builder.append("Filing", getFiling());
        builder.append("StatusDescription", getStatusDescription());
        builder.append("StatusCode", getStatusCode());
        builder.append("ErrorStatusDesc", getErrorStatusDesc());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("ErrorInd", getErrorInd());
        return builder.toString();
	}
}
