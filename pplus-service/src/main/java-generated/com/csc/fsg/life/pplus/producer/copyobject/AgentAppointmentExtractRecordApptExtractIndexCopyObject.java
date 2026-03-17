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

import com.csc.fsg.life.pplus.producer.bo.AgentAppointmentExtractRecordApptExtractIndex;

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
 *  Copy Object class that represents copybook CXGDOAPT.
 */
public class AgentAppointmentExtractRecordApptExtractIndexCopyObject
    extends CopyObject 
    implements AgentAppointmentExtractRecordApptExtractIndex 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentAppointmentExtractRecordApptExtractIndexCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentAppointmentExtractRecordApptExtractIndexCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[1950];
        setFilingState("");
        setProducerType("");
        setFilingType("");
        setLinesOfAuthority("");
        setClientOrderNum("");
        setUserId("");
        setFilingMode("");
        setFirstName("");
        setMiddleInitial("");
        setMiddleName("");
        setLastName("");
        setFirmName("");
        setTaxId("");
        setDateOfBirth(null);
        setNiprNoReq("");
        setDomicile("");
        setResidentStateXxxxYn("");
        setResidentStateText("");
        setBusinessAddressLine1("");
        setBusinessAddressLine2("");
        setBusinessCityCode("");
        setBusinessStateCode("");
        setBusinessZipPostalCode("");
        setBusinessPhone("");
        setCresidenceAddressLine1("");
        setCresidenceAddressLine2("");
        setCresidenceCityCode("");
        setCresidenceStateCode("");
        setCresidenceZipCode("");
        setCresidencePhone("");
        setMailAddressLine1("");
        setMailAddressLine2("");
        setMailCityCode("");
        setMailStateCode("");
        setMailZipCode("");
        setInsSponsoringCompany("");
        setInsNaicNum("");
        setInsFeinNumber("");
        setInsCityDomicile("");
        setInsStateDomicile("");
        setInsStreet1("");
        setInsStreet2("");
        setInsCityCode("");
        setInsStateCode("");
        setInsZipCode("");
        setInsPhone("");
        setInsLicNum("");
        setInsLicState("");
        setCompanyCodeState("");
        setCompanyCode("");
        setAuthSigFirstName("");
        setAuthSigLastName("");
        setAuthPersonTitle("");
        setAuthPersonStreet1("");
        setAuthPersonCity("");
        setAuthPersonState("");
        setAuthPersonZip("");
        setAuthPersonPhone("");
        setAuthSignerName("");
        setLicenseNumber("");
        setLicenseState("");
        setAgencyAppFirst("");
        setAgencyAppMid("");
        setAgencyAppLast("");
        setAgencyAppRes("");
        setAgencyAppSsn("");
        setAgencyAppLoa("");
        setCostCenter1("");
        setCostCenter2("");
        setLtpXx("");
        setLoaXx("");
        setDateEffective(null);
        setContactName("");
        setContactPhone("");
        setTermReason("");
        setTermReasonText("");
        setTermCauseYn("");
        setLtpTextXx("");
        setLoaTextXx("");
        setFormFeeNm("");
        setDoingBusinessAsHawaii("");
        setFloridaResCty("");
        setFloridaCountyCode("");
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
	 * Create a AgentAppointmentExtractRecordApptExtractIndexCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentAppointmentExtractRecordApptExtractIndexCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 1950)
            throw new CopyObjectException("Invalid length for AgentAppointmentExtractRecordApptExtractIndex copybook, length must be less than 1950 but length is " + copybookData.length);
               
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
		return "CXGDOAPT";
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
    public boolean isAgentAppointmentExtractRecordApptExtractIndexPopulated()
        throws CopyObjectException
    {
        if (getFilingState().trim().length() != 0)
            return true;
        if (getProducerType().trim().length() != 0)
            return true;
        if (getFilingType().trim().length() != 0)
            return true;
        if (getLinesOfAuthority().trim().length() != 0)
            return true;
        if (getClientOrderNum().trim().length() != 0)
            return true;
        if (getUserId().trim().length() != 0)
            return true;
        if (getFilingMode().trim().length() != 0)
            return true;
        if (getFirstName().trim().length() != 0)
            return true;
        if (getMiddleInitial().trim().length() != 0)
            return true;
        if (getMiddleName().trim().length() != 0)
            return true;
        if (getLastName().trim().length() != 0)
            return true;
        if (getFirmName().trim().length() != 0)
            return true;
        if (getTaxId().trim().length() != 0)
            return true;
        if (getDateOfBirth() != null)
            return true;
        if (getNiprNoReq().trim().length() != 0)
            return true;
        if (getDomicile().trim().length() != 0)
            return true;
        if (getResidentStateXxxxYn().trim().length() != 0)
            return true;
        if (getResidentStateText().trim().length() != 0)
            return true;
        if (getBusinessAddressLine1().trim().length() != 0)
            return true;
        if (getBusinessAddressLine2().trim().length() != 0)
            return true;
        if (getBusinessCityCode().trim().length() != 0)
            return true;
        if (getBusinessStateCode().trim().length() != 0)
            return true;
        if (getBusinessZipPostalCode().trim().length() != 0)
            return true;
        if (getBusinessPhone().trim().length() != 0)
            return true;
        if (getCresidenceAddressLine1().trim().length() != 0)
            return true;
        if (getCresidenceAddressLine2().trim().length() != 0)
            return true;
        if (getCresidenceCityCode().trim().length() != 0)
            return true;
        if (getCresidenceStateCode().trim().length() != 0)
            return true;
        if (getCresidenceZipCode().trim().length() != 0)
            return true;
        if (getCresidencePhone().trim().length() != 0)
            return true;
        if (getMailAddressLine1().trim().length() != 0)
            return true;
        if (getMailAddressLine2().trim().length() != 0)
            return true;
        if (getMailCityCode().trim().length() != 0)
            return true;
        if (getMailStateCode().trim().length() != 0)
            return true;
        if (getMailZipCode().trim().length() != 0)
            return true;
        if (getInsSponsoringCompany().trim().length() != 0)
            return true;
        if (getInsNaicNum().trim().length() != 0)
            return true;
        if (getInsFeinNumber().trim().length() != 0)
            return true;
        if (getInsCityDomicile().trim().length() != 0)
            return true;
        if (getInsStateDomicile().trim().length() != 0)
            return true;
        if (getInsStreet1().trim().length() != 0)
            return true;
        if (getInsStreet2().trim().length() != 0)
            return true;
        if (getInsCityCode().trim().length() != 0)
            return true;
        if (getInsStateCode().trim().length() != 0)
            return true;
        if (getInsZipCode().trim().length() != 0)
            return true;
        if (getInsPhone().trim().length() != 0)
            return true;
        if (getInsLicNum().trim().length() != 0)
            return true;
        if (getInsLicState().trim().length() != 0)
            return true;
        if (getCompanyCodeState().trim().length() != 0)
            return true;
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getAuthSigFirstName().trim().length() != 0)
            return true;
        if (getAuthSigLastName().trim().length() != 0)
            return true;
        if (getAuthPersonTitle().trim().length() != 0)
            return true;
        if (getAuthPersonStreet1().trim().length() != 0)
            return true;
        if (getAuthPersonCity().trim().length() != 0)
            return true;
        if (getAuthPersonState().trim().length() != 0)
            return true;
        if (getAuthPersonZip().trim().length() != 0)
            return true;
        if (getAuthPersonPhone().trim().length() != 0)
            return true;
        if (getAuthSignerName().trim().length() != 0)
            return true;
        if (getLicenseNumber().trim().length() != 0)
            return true;
        if (getLicenseState().trim().length() != 0)
            return true;
        if (getAgencyAppFirst().trim().length() != 0)
            return true;
        if (getAgencyAppMid().trim().length() != 0)
            return true;
        if (getAgencyAppLast().trim().length() != 0)
            return true;
        if (getAgencyAppRes().trim().length() != 0)
            return true;
        if (getAgencyAppSsn().trim().length() != 0)
            return true;
        if (getAgencyAppLoa().trim().length() != 0)
            return true;
        if (getCostCenter1().trim().length() != 0)
            return true;
        if (getCostCenter2().trim().length() != 0)
            return true;
        if (getLtpXx().trim().length() != 0)
            return true;
        if (getLoaXx().trim().length() != 0)
            return true;
        if (getDateEffective() != null)
            return true;
        if (getContactName().trim().length() != 0)
            return true;
        if (getContactPhone().trim().length() != 0)
            return true;
        if (getTermReason().trim().length() != 0)
            return true;
        if (getTermReasonText().trim().length() != 0)
            return true;
        if (getTermCauseYn().trim().length() != 0)
            return true;
        if (getLtpTextXx().trim().length() != 0)
            return true;
        if (getLoaTextXx().trim().length() != 0)
            return true;
        if (getFormFeeNm().trim().length() != 0)
            return true;
        if (getDoingBusinessAsHawaii().trim().length() != 0)
            return true;
        if (getFloridaResCty().trim().length() != 0)
            return true;
        if (getFloridaCountyCode().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of filingState.
	 * @return the value of filingState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFilingState
     */
    public String getFilingState()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(0, 2)).trim();
    }
    	
    /**
     * Set the value of filingState.
	 * @param value the new value of filingState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFilingState
     */
    public void setFilingState(String value)
        throws CopyObjectException
    {
        validateString("filingState", 2, value);
        replaceBytes(0, 2, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of producerType.
	 * @return the value of producerType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerType
     */
    public String getProducerType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2, 3)).trim();
    }
    	
    /**
     * Set the value of producerType.
	 * @param value the new value of producerType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProducerType
     */
    public void setProducerType(String value)
        throws CopyObjectException
    {
        validateString("producerType", 1, value);
        replaceBytes(2, 3, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of filingType.
	 * @return the value of filingType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFilingType
     */
    public String getFilingType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3, 4)).trim();
    }
    	
    /**
     * Set the value of filingType.
	 * @param value the new value of filingType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFilingType
     */
    public void setFilingType(String value)
        throws CopyObjectException
    {
        validateString("filingType", 1, value);
        replaceBytes(3, 4, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of linesOfAuthority.
	 * @return the value of linesOfAuthority.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLinesOfAuthority
     */
    public String getLinesOfAuthority()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(4, 5)).trim();
    }
    	
    /**
     * Set the value of linesOfAuthority.
	 * @param value the new value of linesOfAuthority.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLinesOfAuthority
     */
    public void setLinesOfAuthority(String value)
        throws CopyObjectException
    {
        validateString("linesOfAuthority", 1, value);
        replaceBytes(4, 5, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of clientOrderNum.
	 * @return the value of clientOrderNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClientOrderNum
     */
    public String getClientOrderNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(5, 25)).trim();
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
        validateString("clientOrderNum", 20, value);
        replaceBytes(5, 25, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of userId.
	 * @return the value of userId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserId
     */
    public String getUserId()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(25, 26)).trim();
    }
    	
    /**
     * Set the value of userId.
	 * @param value the new value of userId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserId
     */
    public void setUserId(String value)
        throws CopyObjectException
    {
        validateString("userId", 1, value);
        replaceBytes(25, 26, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of filingMode.
	 * @return the value of filingMode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFilingMode
     */
    public String getFilingMode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(26, 27)).trim();
    }
    	
    /**
     * Set the value of filingMode.
	 * @param value the new value of filingMode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFilingMode
     */
    public void setFilingMode(String value)
        throws CopyObjectException
    {
        validateString("filingMode", 1, value);
        replaceBytes(26, 27, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of firstName.
	 * @return the value of firstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFirstName
     */
    public String getFirstName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(27, 57)).trim();
    }
    	
    /**
     * Set the value of firstName.
	 * @param value the new value of firstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFirstName
     */
    public void setFirstName(String value)
        throws CopyObjectException
    {
        validateString("firstName", 30, value);
        replaceBytes(27, 57, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of middleInitial.
	 * @return the value of middleInitial.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMiddleInitial
     */
    public String getMiddleInitial()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(57, 58)).trim();
    }
    	
    /**
     * Set the value of middleInitial.
	 * @param value the new value of middleInitial.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMiddleInitial
     */
    public void setMiddleInitial(String value)
        throws CopyObjectException
    {
        validateString("middleInitial", 1, value);
        replaceBytes(57, 58, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of middleName.
	 * @return the value of middleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMiddleName
     */
    public String getMiddleName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(58, 88)).trim();
    }
    	
    /**
     * Set the value of middleName.
	 * @param value the new value of middleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMiddleName
     */
    public void setMiddleName(String value)
        throws CopyObjectException
    {
        validateString("middleName", 30, value);
        replaceBytes(58, 88, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of lastName.
	 * @return the value of lastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastName
     */
    public String getLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(88, 118)).trim();
    }
    	
    /**
     * Set the value of lastName.
	 * @param value the new value of lastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastName
     */
    public void setLastName(String value)
        throws CopyObjectException
    {
        validateString("lastName", 30, value);
        replaceBytes(88, 118, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of firmName.
	 * @return the value of firmName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFirmName
     */
    public String getFirmName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(118, 148)).trim();
    }
    	
    /**
     * Set the value of firmName.
	 * @param value the new value of firmName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFirmName
     */
    public void setFirmName(String value)
        throws CopyObjectException
    {
        validateString("firmName", 30, value);
        replaceBytes(118, 148, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of taxId.
	 * @return the value of taxId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxId
     */
    public String getTaxId()
    {
        return convertFromHost(Converter.ALPHANUM, 9, 0, getBytes(148, 157)).trim();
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
        validateString("taxId", 9, value);
        replaceBytes(148, 157, convertToHost(Converter.ALPHANUM, 9, 0, value));
    }
    
    /**
     * Get the value of dateOfBirth.
	 * @return the value of dateOfBirth.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDateOfBirth
     */
    public Date getDateOfBirth()
    {
        Date date = null;
        String date10 = convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(157, 167));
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
     * Set the value of dateOfBirth.
	 * @param value the new value of dateOfBirth.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDateOfBirth
     */
    public void setDateOfBirth(Date value)
        throws CopyObjectException
    {
        String date10String = "0001/01/01";
        if (value != null) {
            validateDate("dateOfBirth", 10, value);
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
        replaceBytes(157, 167, convertToHost(Converter.ALPHANUM, 10, 0, date10String));
    }
    
    /**
     * Get the value of niprNoReq.
	 * @return the value of niprNoReq.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNiprNoReq
     */
    public String getNiprNoReq()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(167, 175)).trim();
    }
    	
    /**
     * Set the value of niprNoReq.
	 * @param value the new value of niprNoReq.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNiprNoReq
     */
    public void setNiprNoReq(String value)
        throws CopyObjectException
    {
        validateString("niprNoReq", 8, value);
        replaceBytes(167, 175, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of domicile.
	 * @return the value of domicile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDomicile
     */
    public String getDomicile()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(175, 177)).trim();
    }
    	
    /**
     * Set the value of domicile.
	 * @param value the new value of domicile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDomicile
     */
    public void setDomicile(String value)
        throws CopyObjectException
    {
        validateString("domicile", 2, value);
        replaceBytes(175, 177, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of residentStateXxxxYn.
	 * @return the value of residentStateXxxxYn.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setResidentStateXxxxYn
     */
    public String getResidentStateXxxxYn()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(177, 178)).trim();
    }
    	
    /**
     * Set the value of residentStateXxxxYn.
	 * @param value the new value of residentStateXxxxYn.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getResidentStateXxxxYn
     */
    public void setResidentStateXxxxYn(String value)
        throws CopyObjectException
    {
        validateString("residentStateXxxxYn", 1, value);
        replaceBytes(177, 178, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of residentStateText.
	 * @return the value of residentStateText.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setResidentStateText
     */
    public String getResidentStateText()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(178, 180)).trim();
    }
    	
    /**
     * Set the value of residentStateText.
	 * @param value the new value of residentStateText.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getResidentStateText
     */
    public void setResidentStateText(String value)
        throws CopyObjectException
    {
        validateString("residentStateText", 2, value);
        replaceBytes(178, 180, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of businessAddressLine1.
	 * @return the value of businessAddressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBusinessAddressLine1
     */
    public String getBusinessAddressLine1()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(180, 210)).trim();
    }
    	
    /**
     * Set the value of businessAddressLine1.
	 * @param value the new value of businessAddressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBusinessAddressLine1
     */
    public void setBusinessAddressLine1(String value)
        throws CopyObjectException
    {
        validateString("businessAddressLine1", 30, value);
        replaceBytes(180, 210, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of businessAddressLine2.
	 * @return the value of businessAddressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBusinessAddressLine2
     */
    public String getBusinessAddressLine2()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(210, 240)).trim();
    }
    	
    /**
     * Set the value of businessAddressLine2.
	 * @param value the new value of businessAddressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBusinessAddressLine2
     */
    public void setBusinessAddressLine2(String value)
        throws CopyObjectException
    {
        validateString("businessAddressLine2", 30, value);
        replaceBytes(210, 240, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of businessCityCode.
	 * @return the value of businessCityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBusinessCityCode
     */
    public String getBusinessCityCode()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(240, 270)).trim();
    }
    	
    /**
     * Set the value of businessCityCode.
	 * @param value the new value of businessCityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBusinessCityCode
     */
    public void setBusinessCityCode(String value)
        throws CopyObjectException
    {
        validateString("businessCityCode", 30, value);
        replaceBytes(240, 270, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of businessStateCode.
	 * @return the value of businessStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBusinessStateCode
     */
    public String getBusinessStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(270, 272)).trim();
    }
    	
    /**
     * Set the value of businessStateCode.
	 * @param value the new value of businessStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBusinessStateCode
     */
    public void setBusinessStateCode(String value)
        throws CopyObjectException
    {
        validateString("businessStateCode", 2, value);
        replaceBytes(270, 272, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of businessZipPostalCode.
	 * @return the value of businessZipPostalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBusinessZipPostalCode
     */
    public String getBusinessZipPostalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(272, 282)).trim();
    }
    	
    /**
     * Set the value of businessZipPostalCode.
	 * @param value the new value of businessZipPostalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBusinessZipPostalCode
     */
    public void setBusinessZipPostalCode(String value)
        throws CopyObjectException
    {
        validateString("businessZipPostalCode", 10, value);
        replaceBytes(272, 282, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of businessPhone.
	 * @return the value of businessPhone.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBusinessPhone
     */
    public String getBusinessPhone()
    {
        return convertFromHost(Converter.ALPHANUM, 12, 0, getBytes(282, 294)).trim();
    }
    	
    /**
     * Set the value of businessPhone.
	 * @param value the new value of businessPhone.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBusinessPhone
     */
    public void setBusinessPhone(String value)
        throws CopyObjectException
    {
        validateString("businessPhone", 12, value);
        replaceBytes(282, 294, convertToHost(Converter.ALPHANUM, 12, 0, value));
    }
    
    /**
     * Get the value of cresidenceAddressLine1.
	 * @return the value of cresidenceAddressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCresidenceAddressLine1
     */
    public String getCresidenceAddressLine1()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(294, 324)).trim();
    }
    	
    /**
     * Set the value of cresidenceAddressLine1.
	 * @param value the new value of cresidenceAddressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCresidenceAddressLine1
     */
    public void setCresidenceAddressLine1(String value)
        throws CopyObjectException
    {
        validateString("cresidenceAddressLine1", 30, value);
        replaceBytes(294, 324, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of cresidenceAddressLine2.
	 * @return the value of cresidenceAddressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCresidenceAddressLine2
     */
    public String getCresidenceAddressLine2()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(324, 354)).trim();
    }
    	
    /**
     * Set the value of cresidenceAddressLine2.
	 * @param value the new value of cresidenceAddressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCresidenceAddressLine2
     */
    public void setCresidenceAddressLine2(String value)
        throws CopyObjectException
    {
        validateString("cresidenceAddressLine2", 30, value);
        replaceBytes(324, 354, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of cresidenceCityCode.
	 * @return the value of cresidenceCityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCresidenceCityCode
     */
    public String getCresidenceCityCode()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(354, 384)).trim();
    }
    	
    /**
     * Set the value of cresidenceCityCode.
	 * @param value the new value of cresidenceCityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCresidenceCityCode
     */
    public void setCresidenceCityCode(String value)
        throws CopyObjectException
    {
        validateString("cresidenceCityCode", 30, value);
        replaceBytes(354, 384, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of cresidenceStateCode.
	 * @return the value of cresidenceStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCresidenceStateCode
     */
    public String getCresidenceStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(384, 386)).trim();
    }
    	
    /**
     * Set the value of cresidenceStateCode.
	 * @param value the new value of cresidenceStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCresidenceStateCode
     */
    public void setCresidenceStateCode(String value)
        throws CopyObjectException
    {
        validateString("cresidenceStateCode", 2, value);
        replaceBytes(384, 386, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of cresidenceZipCode.
	 * @return the value of cresidenceZipCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCresidenceZipCode
     */
    public String getCresidenceZipCode()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(386, 396)).trim();
    }
    	
    /**
     * Set the value of cresidenceZipCode.
	 * @param value the new value of cresidenceZipCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCresidenceZipCode
     */
    public void setCresidenceZipCode(String value)
        throws CopyObjectException
    {
        validateString("cresidenceZipCode", 10, value);
        replaceBytes(386, 396, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of cresidencePhone.
	 * @return the value of cresidencePhone.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCresidencePhone
     */
    public String getCresidencePhone()
    {
        return convertFromHost(Converter.ALPHANUM, 12, 0, getBytes(396, 408)).trim();
    }
    	
    /**
     * Set the value of cresidencePhone.
	 * @param value the new value of cresidencePhone.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCresidencePhone
     */
    public void setCresidencePhone(String value)
        throws CopyObjectException
    {
        validateString("cresidencePhone", 12, value);
        replaceBytes(396, 408, convertToHost(Converter.ALPHANUM, 12, 0, value));
    }
    
    /**
     * Get the value of mailAddressLine1.
	 * @return the value of mailAddressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMailAddressLine1
     */
    public String getMailAddressLine1()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(408, 438)).trim();
    }
    	
    /**
     * Set the value of mailAddressLine1.
	 * @param value the new value of mailAddressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMailAddressLine1
     */
    public void setMailAddressLine1(String value)
        throws CopyObjectException
    {
        validateString("mailAddressLine1", 30, value);
        replaceBytes(408, 438, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of mailAddressLine2.
	 * @return the value of mailAddressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMailAddressLine2
     */
    public String getMailAddressLine2()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(438, 468)).trim();
    }
    	
    /**
     * Set the value of mailAddressLine2.
	 * @param value the new value of mailAddressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMailAddressLine2
     */
    public void setMailAddressLine2(String value)
        throws CopyObjectException
    {
        validateString("mailAddressLine2", 30, value);
        replaceBytes(438, 468, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of mailCityCode.
	 * @return the value of mailCityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMailCityCode
     */
    public String getMailCityCode()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(468, 498)).trim();
    }
    	
    /**
     * Set the value of mailCityCode.
	 * @param value the new value of mailCityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMailCityCode
     */
    public void setMailCityCode(String value)
        throws CopyObjectException
    {
        validateString("mailCityCode", 30, value);
        replaceBytes(468, 498, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of mailStateCode.
	 * @return the value of mailStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMailStateCode
     */
    public String getMailStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(498, 500)).trim();
    }
    	
    /**
     * Set the value of mailStateCode.
	 * @param value the new value of mailStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMailStateCode
     */
    public void setMailStateCode(String value)
        throws CopyObjectException
    {
        validateString("mailStateCode", 2, value);
        replaceBytes(498, 500, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of mailZipCode.
	 * @return the value of mailZipCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMailZipCode
     */
    public String getMailZipCode()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(500, 510)).trim();
    }
    	
    /**
     * Set the value of mailZipCode.
	 * @param value the new value of mailZipCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMailZipCode
     */
    public void setMailZipCode(String value)
        throws CopyObjectException
    {
        validateString("mailZipCode", 10, value);
        replaceBytes(500, 510, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of insSponsoringCompany.
	 * @return the value of insSponsoringCompany.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsSponsoringCompany
     */
    public String getInsSponsoringCompany()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(510, 560)).trim();
    }
    	
    /**
     * Set the value of insSponsoringCompany.
	 * @param value the new value of insSponsoringCompany.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsSponsoringCompany
     */
    public void setInsSponsoringCompany(String value)
        throws CopyObjectException
    {
        validateString("insSponsoringCompany", 50, value);
        replaceBytes(510, 560, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
     * Get the value of insNaicNum.
	 * @return the value of insNaicNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsNaicNum
     */
    public String getInsNaicNum()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(560, 565)).trim();
    }
    	
    /**
     * Set the value of insNaicNum.
	 * @param value the new value of insNaicNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsNaicNum
     */
    public void setInsNaicNum(String value)
        throws CopyObjectException
    {
        validateString("insNaicNum", 5, value);
        replaceBytes(560, 565, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of insFeinNumber.
	 * @return the value of insFeinNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsFeinNumber
     */
    public String getInsFeinNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 9, 0, getBytes(565, 574)).trim();
    }
    	
    /**
     * Set the value of insFeinNumber.
	 * @param value the new value of insFeinNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsFeinNumber
     */
    public void setInsFeinNumber(String value)
        throws CopyObjectException
    {
        validateString("insFeinNumber", 9, value);
        replaceBytes(565, 574, convertToHost(Converter.ALPHANUM, 9, 0, value));
    }
    
    /**
     * Get the value of insCityDomicile.
	 * @return the value of insCityDomicile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsCityDomicile
     */
    public String getInsCityDomicile()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(574, 594)).trim();
    }
    	
    /**
     * Set the value of insCityDomicile.
	 * @param value the new value of insCityDomicile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsCityDomicile
     */
    public void setInsCityDomicile(String value)
        throws CopyObjectException
    {
        validateString("insCityDomicile", 20, value);
        replaceBytes(574, 594, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of insStateDomicile.
	 * @return the value of insStateDomicile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsStateDomicile
     */
    public String getInsStateDomicile()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(594, 596)).trim();
    }
    	
    /**
     * Set the value of insStateDomicile.
	 * @param value the new value of insStateDomicile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsStateDomicile
     */
    public void setInsStateDomicile(String value)
        throws CopyObjectException
    {
        validateString("insStateDomicile", 2, value);
        replaceBytes(594, 596, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of insStreet1.
	 * @return the value of insStreet1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsStreet1
     */
    public String getInsStreet1()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(596, 626)).trim();
    }
    	
    /**
     * Set the value of insStreet1.
	 * @param value the new value of insStreet1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsStreet1
     */
    public void setInsStreet1(String value)
        throws CopyObjectException
    {
        validateString("insStreet1", 30, value);
        replaceBytes(596, 626, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of insStreet2.
	 * @return the value of insStreet2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsStreet2
     */
    public String getInsStreet2()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(626, 656)).trim();
    }
    	
    /**
     * Set the value of insStreet2.
	 * @param value the new value of insStreet2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsStreet2
     */
    public void setInsStreet2(String value)
        throws CopyObjectException
    {
        validateString("insStreet2", 30, value);
        replaceBytes(626, 656, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of insCityCode.
	 * @return the value of insCityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsCityCode
     */
    public String getInsCityCode()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(656, 686)).trim();
    }
    	
    /**
     * Set the value of insCityCode.
	 * @param value the new value of insCityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsCityCode
     */
    public void setInsCityCode(String value)
        throws CopyObjectException
    {
        validateString("insCityCode", 30, value);
        replaceBytes(656, 686, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of insStateCode.
	 * @return the value of insStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsStateCode
     */
    public String getInsStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(686, 688)).trim();
    }
    	
    /**
     * Set the value of insStateCode.
	 * @param value the new value of insStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsStateCode
     */
    public void setInsStateCode(String value)
        throws CopyObjectException
    {
        validateString("insStateCode", 2, value);
        replaceBytes(686, 688, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of insZipCode.
	 * @return the value of insZipCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsZipCode
     */
    public String getInsZipCode()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(688, 698)).trim();
    }
    	
    /**
     * Set the value of insZipCode.
	 * @param value the new value of insZipCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsZipCode
     */
    public void setInsZipCode(String value)
        throws CopyObjectException
    {
        validateString("insZipCode", 10, value);
        replaceBytes(688, 698, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of insPhone.
	 * @return the value of insPhone.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsPhone
     */
    public String getInsPhone()
    {
        return convertFromHost(Converter.ALPHANUM, 12, 0, getBytes(698, 710)).trim();
    }
    	
    /**
     * Set the value of insPhone.
	 * @param value the new value of insPhone.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsPhone
     */
    public void setInsPhone(String value)
        throws CopyObjectException
    {
        validateString("insPhone", 12, value);
        replaceBytes(698, 710, convertToHost(Converter.ALPHANUM, 12, 0, value));
    }
    
    /**
     * Get the value of insLicNum.
	 * @return the value of insLicNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsLicNum
     */
    public String getInsLicNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(710, 730)).trim();
    }
    	
    /**
     * Set the value of insLicNum.
	 * @param value the new value of insLicNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsLicNum
     */
    public void setInsLicNum(String value)
        throws CopyObjectException
    {
        validateString("insLicNum", 20, value);
        replaceBytes(710, 730, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of insLicState.
	 * @return the value of insLicState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsLicState
     */
    public String getInsLicState()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(730, 731)).trim();
    }
    	
    /**
     * Set the value of insLicState.
	 * @param value the new value of insLicState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsLicState
     */
    public void setInsLicState(String value)
        throws CopyObjectException
    {
        validateString("insLicState", 1, value);
        replaceBytes(730, 731, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of companyCodeState.
	 * @return the value of companyCodeState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCodeState
     */
    public String getCompanyCodeState()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(731, 733)).trim();
    }
    	
    /**
     * Set the value of companyCodeState.
	 * @param value the new value of companyCodeState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompanyCodeState
     */
    public void setCompanyCodeState(String value)
        throws CopyObjectException
    {
        validateString("companyCodeState", 2, value);
        replaceBytes(731, 733, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(733, 753)).trim();
    }
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("companyCode", 20, value);
        replaceBytes(733, 753, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of authSigFirstName.
	 * @return the value of authSigFirstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAuthSigFirstName
     */
    public String getAuthSigFirstName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(753, 783)).trim();
    }
    	
    /**
     * Set the value of authSigFirstName.
	 * @param value the new value of authSigFirstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAuthSigFirstName
     */
    public void setAuthSigFirstName(String value)
        throws CopyObjectException
    {
        validateString("authSigFirstName", 30, value);
        replaceBytes(753, 783, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of authSigLastName.
	 * @return the value of authSigLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAuthSigLastName
     */
    public String getAuthSigLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(783, 813)).trim();
    }
    	
    /**
     * Set the value of authSigLastName.
	 * @param value the new value of authSigLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAuthSigLastName
     */
    public void setAuthSigLastName(String value)
        throws CopyObjectException
    {
        validateString("authSigLastName", 30, value);
        replaceBytes(783, 813, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of authPersonTitle.
	 * @return the value of authPersonTitle.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAuthPersonTitle
     */
    public String getAuthPersonTitle()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(813, 838)).trim();
    }
    	
    /**
     * Set the value of authPersonTitle.
	 * @param value the new value of authPersonTitle.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAuthPersonTitle
     */
    public void setAuthPersonTitle(String value)
        throws CopyObjectException
    {
        validateString("authPersonTitle", 25, value);
        replaceBytes(813, 838, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of authPersonStreet1.
	 * @return the value of authPersonStreet1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAuthPersonStreet1
     */
    public String getAuthPersonStreet1()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(838, 868)).trim();
    }
    	
    /**
     * Set the value of authPersonStreet1.
	 * @param value the new value of authPersonStreet1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAuthPersonStreet1
     */
    public void setAuthPersonStreet1(String value)
        throws CopyObjectException
    {
        validateString("authPersonStreet1", 30, value);
        replaceBytes(838, 868, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of authPersonCity.
	 * @return the value of authPersonCity.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAuthPersonCity
     */
    public String getAuthPersonCity()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(868, 898)).trim();
    }
    	
    /**
     * Set the value of authPersonCity.
	 * @param value the new value of authPersonCity.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAuthPersonCity
     */
    public void setAuthPersonCity(String value)
        throws CopyObjectException
    {
        validateString("authPersonCity", 30, value);
        replaceBytes(868, 898, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of authPersonState.
	 * @return the value of authPersonState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAuthPersonState
     */
    public String getAuthPersonState()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(898, 900)).trim();
    }
    	
    /**
     * Set the value of authPersonState.
	 * @param value the new value of authPersonState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAuthPersonState
     */
    public void setAuthPersonState(String value)
        throws CopyObjectException
    {
        validateString("authPersonState", 2, value);
        replaceBytes(898, 900, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of authPersonZip.
	 * @return the value of authPersonZip.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAuthPersonZip
     */
    public String getAuthPersonZip()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(900, 910)).trim();
    }
    	
    /**
     * Set the value of authPersonZip.
	 * @param value the new value of authPersonZip.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAuthPersonZip
     */
    public void setAuthPersonZip(String value)
        throws CopyObjectException
    {
        validateString("authPersonZip", 10, value);
        replaceBytes(900, 910, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of authPersonPhone.
	 * @return the value of authPersonPhone.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAuthPersonPhone
     */
    public String getAuthPersonPhone()
    {
        return convertFromHost(Converter.ALPHANUM, 12, 0, getBytes(910, 922)).trim();
    }
    	
    /**
     * Set the value of authPersonPhone.
	 * @param value the new value of authPersonPhone.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAuthPersonPhone
     */
    public void setAuthPersonPhone(String value)
        throws CopyObjectException
    {
        validateString("authPersonPhone", 12, value);
        replaceBytes(910, 922, convertToHost(Converter.ALPHANUM, 12, 0, value));
    }
    
    /**
     * Get the value of authSignerName.
	 * @return the value of authSignerName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAuthSignerName
     */
    public String getAuthSignerName()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(922, 1022)).trim();
    }
    	
    /**
     * Set the value of authSignerName.
	 * @param value the new value of authSignerName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAuthSignerName
     */
    public void setAuthSignerName(String value)
        throws CopyObjectException
    {
        validateString("authSignerName", 100, value);
        replaceBytes(922, 1022, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of licenseNumber.
	 * @return the value of licenseNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseNumber
     */
    public String getLicenseNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(1022, 1042)).trim();
    }
    	
    /**
     * Set the value of licenseNumber.
	 * @param value the new value of licenseNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicenseNumber
     */
    public void setLicenseNumber(String value)
        throws CopyObjectException
    {
        validateString("licenseNumber", 20, value);
        replaceBytes(1022, 1042, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of licenseState.
	 * @return the value of licenseState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseState
     */
    public String getLicenseState()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(1042, 1044)).trim();
    }
    	
    /**
     * Set the value of licenseState.
	 * @param value the new value of licenseState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicenseState
     */
    public void setLicenseState(String value)
        throws CopyObjectException
    {
        validateString("licenseState", 2, value);
        replaceBytes(1042, 1044, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of agencyAppFirst.
	 * @return the value of agencyAppFirst.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyAppFirst
     */
    public String getAgencyAppFirst()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(1044, 1074)).trim();
    }
    	
    /**
     * Set the value of agencyAppFirst.
	 * @param value the new value of agencyAppFirst.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyAppFirst
     */
    public void setAgencyAppFirst(String value)
        throws CopyObjectException
    {
        validateString("agencyAppFirst", 30, value);
        replaceBytes(1044, 1074, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of agencyAppMid.
	 * @return the value of agencyAppMid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyAppMid
     */
    public String getAgencyAppMid()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(1074, 1104)).trim();
    }
    	
    /**
     * Set the value of agencyAppMid.
	 * @param value the new value of agencyAppMid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyAppMid
     */
    public void setAgencyAppMid(String value)
        throws CopyObjectException
    {
        validateString("agencyAppMid", 30, value);
        replaceBytes(1074, 1104, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of agencyAppLast.
	 * @return the value of agencyAppLast.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyAppLast
     */
    public String getAgencyAppLast()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(1104, 1134)).trim();
    }
    	
    /**
     * Set the value of agencyAppLast.
	 * @param value the new value of agencyAppLast.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyAppLast
     */
    public void setAgencyAppLast(String value)
        throws CopyObjectException
    {
        validateString("agencyAppLast", 30, value);
        replaceBytes(1104, 1134, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of agencyAppRes.
	 * @return the value of agencyAppRes.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyAppRes
     */
    public String getAgencyAppRes()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(1134, 1136)).trim();
    }
    	
    /**
     * Set the value of agencyAppRes.
	 * @param value the new value of agencyAppRes.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyAppRes
     */
    public void setAgencyAppRes(String value)
        throws CopyObjectException
    {
        validateString("agencyAppRes", 2, value);
        replaceBytes(1134, 1136, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of agencyAppSsn.
	 * @return the value of agencyAppSsn.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyAppSsn
     */
    public String getAgencyAppSsn()
    {
        return convertFromHost(Converter.ALPHANUM, 9, 0, getBytes(1136, 1145)).trim();
    }
    	
    /**
     * Set the value of agencyAppSsn.
	 * @param value the new value of agencyAppSsn.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyAppSsn
     */
    public void setAgencyAppSsn(String value)
        throws CopyObjectException
    {
        validateString("agencyAppSsn", 9, value);
        replaceBytes(1136, 1145, convertToHost(Converter.ALPHANUM, 9, 0, value));
    }
    
    /**
     * Get the value of agencyAppLoa.
	 * @return the value of agencyAppLoa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyAppLoa
     */
    public String getAgencyAppLoa()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(1145, 1175)).trim();
    }
    	
    /**
     * Set the value of agencyAppLoa.
	 * @param value the new value of agencyAppLoa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyAppLoa
     */
    public void setAgencyAppLoa(String value)
        throws CopyObjectException
    {
        validateString("agencyAppLoa", 30, value);
        replaceBytes(1145, 1175, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of costCenter1.
	 * @return the value of costCenter1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCostCenter1
     */
    public String getCostCenter1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1175, 1176)).trim();
    }
    	
    /**
     * Set the value of costCenter1.
	 * @param value the new value of costCenter1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCostCenter1
     */
    public void setCostCenter1(String value)
        throws CopyObjectException
    {
        validateString("costCenter1", 1, value);
        replaceBytes(1175, 1176, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of costCenter2.
	 * @return the value of costCenter2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCostCenter2
     */
    public String getCostCenter2()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1176, 1177)).trim();
    }
    	
    /**
     * Set the value of costCenter2.
	 * @param value the new value of costCenter2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCostCenter2
     */
    public void setCostCenter2(String value)
        throws CopyObjectException
    {
        validateString("costCenter2", 1, value);
        replaceBytes(1176, 1177, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of ltpXx.
	 * @return the value of ltpXx.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLtpXx
     */
    public String getLtpXx()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(1177, 1227)).trim();
    }
    	
    /**
     * Set the value of ltpXx.
	 * @param value the new value of ltpXx.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLtpXx
     */
    public void setLtpXx(String value)
        throws CopyObjectException
    {
        validateString("ltpXx", 50, value);
        replaceBytes(1177, 1227, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
     * Get the value of loaXx.
	 * @return the value of loaXx.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLoaXx
     */
    public String getLoaXx()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(1227, 1262)).trim();
    }
    	
    /**
     * Set the value of loaXx.
	 * @param value the new value of loaXx.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLoaXx
     */
    public void setLoaXx(String value)
        throws CopyObjectException
    {
        validateString("loaXx", 35, value);
        replaceBytes(1227, 1262, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of dateEffective.
	 * @return the value of dateEffective.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDateEffective
     */
    public Date getDateEffective()
    {
        Date date = null;
        String date10 = convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1262, 1272));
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
     * Set the value of dateEffective.
	 * @param value the new value of dateEffective.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDateEffective
     */
    public void setDateEffective(Date value)
        throws CopyObjectException
    {
        String date10String = "0001/01/01";
        if (value != null) {
            validateDate("dateEffective", 10, value);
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
        replaceBytes(1262, 1272, convertToHost(Converter.ALPHANUM, 10, 0, date10String));
    }
    
    /**
     * Get the value of contactName.
	 * @return the value of contactName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContactName
     */
    public String getContactName()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(1272, 1372)).trim();
    }
    	
    /**
     * Set the value of contactName.
	 * @param value the new value of contactName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContactName
     */
    public void setContactName(String value)
        throws CopyObjectException
    {
        validateString("contactName", 100, value);
        replaceBytes(1272, 1372, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of contactPhone.
	 * @return the value of contactPhone.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContactPhone
     */
    public String getContactPhone()
    {
        return convertFromHost(Converter.ALPHANUM, 16, 0, getBytes(1372, 1388)).trim();
    }
    	
    /**
     * Set the value of contactPhone.
	 * @param value the new value of contactPhone.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContactPhone
     */
    public void setContactPhone(String value)
        throws CopyObjectException
    {
        validateString("contactPhone", 16, value);
        replaceBytes(1372, 1388, convertToHost(Converter.ALPHANUM, 16, 0, value));
    }
    
    /**
     * Get the value of termReason.
	 * @return the value of termReason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTermReason
     */
    public String getTermReason()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(1388, 1423)).trim();
    }
    	
    /**
     * Set the value of termReason.
	 * @param value the new value of termReason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTermReason
     */
    public void setTermReason(String value)
        throws CopyObjectException
    {
        validateString("termReason", 35, value);
        replaceBytes(1388, 1423, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of termReasonText.
	 * @return the value of termReasonText.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTermReasonText
     */
    public String getTermReasonText()
    {
        return convertFromHost(Converter.ALPHANUM, 500, 0, getBytes(1423, 1923)).trim();
    }
    	
    /**
     * Set the value of termReasonText.
	 * @param value the new value of termReasonText.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTermReasonText
     */
    public void setTermReasonText(String value)
        throws CopyObjectException
    {
        validateString("termReasonText", 500, value);
        replaceBytes(1423, 1923, convertToHost(Converter.ALPHANUM, 500, 0, value));
    }
    
    /**
     * Get the value of termCauseYn.
	 * @return the value of termCauseYn.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTermCauseYn
     */
    public String getTermCauseYn()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1923, 1924)).trim();
    }
    	
    /**
     * Set the value of termCauseYn.
	 * @param value the new value of termCauseYn.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTermCauseYn
     */
    public void setTermCauseYn(String value)
        throws CopyObjectException
    {
        validateString("termCauseYn", 1, value);
        replaceBytes(1923, 1924, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of ltpTextXx.
	 * @return the value of ltpTextXx.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLtpTextXx
     */
    public String getLtpTextXx()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1924, 1934)).trim();
    }
    	
    /**
     * Set the value of ltpTextXx.
	 * @param value the new value of ltpTextXx.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLtpTextXx
     */
    public void setLtpTextXx(String value)
        throws CopyObjectException
    {
        validateString("ltpTextXx", 10, value);
        replaceBytes(1924, 1934, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of loaTextXx.
	 * @return the value of loaTextXx.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLoaTextXx
     */
    public String getLoaTextXx()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1934, 1944)).trim();
    }
    	
    /**
     * Set the value of loaTextXx.
	 * @param value the new value of loaTextXx.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLoaTextXx
     */
    public void setLoaTextXx(String value)
        throws CopyObjectException
    {
        validateString("loaTextXx", 10, value);
        replaceBytes(1934, 1944, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of formFeeNm.
	 * @return the value of formFeeNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFormFeeNm
     */
    public String getFormFeeNm()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1944, 1945)).trim();
    }
    	
    /**
     * Set the value of formFeeNm.
	 * @param value the new value of formFeeNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFormFeeNm
     */
    public void setFormFeeNm(String value)
        throws CopyObjectException
    {
        validateString("formFeeNm", 1, value);
        replaceBytes(1944, 1945, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of doingBusinessAsHawaii.
	 * @return the value of doingBusinessAsHawaii.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDoingBusinessAsHawaii
     */
    public String getDoingBusinessAsHawaii()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1945, 1946)).trim();
    }
    	
    /**
     * Set the value of doingBusinessAsHawaii.
	 * @param value the new value of doingBusinessAsHawaii.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDoingBusinessAsHawaii
     */
    public void setDoingBusinessAsHawaii(String value)
        throws CopyObjectException
    {
        validateString("doingBusinessAsHawaii", 1, value);
        replaceBytes(1945, 1946, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of floridaResCty.
	 * @return the value of floridaResCty.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFloridaResCty
     */
    public String getFloridaResCty()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(1946, 1948)).trim();
    }
    	
    /**
     * Set the value of floridaResCty.
	 * @param value the new value of floridaResCty.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFloridaResCty
     */
    public void setFloridaResCty(String value)
        throws CopyObjectException
    {
        validateString("floridaResCty", 2, value);
        replaceBytes(1946, 1948, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of floridaCountyCode.
	 * @return the value of floridaCountyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFloridaCountyCode
     */
    public String getFloridaCountyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(1948, 1950)).trim();
    }
    	
    /**
     * Set the value of floridaCountyCode.
	 * @param value the new value of floridaCountyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFloridaCountyCode
     */
    public void setFloridaCountyCode(String value)
        throws CopyObjectException
    {
        validateString("floridaCountyCode", 2, value);
        replaceBytes(1948, 1950, convertToHost(Converter.ALPHANUM, 2, 0, value));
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
        addDetail(prefix, "FilingState", detailList);
        addDetail(prefix, "ProducerType", detailList);
        addDetail(prefix, "FilingType", detailList);
        addDetail(prefix, "LinesOfAuthority", detailList);
        addDetail(prefix, "ClientOrderNum", detailList);
        addDetail(prefix, "UserId", detailList);
        addDetail(prefix, "FilingMode", detailList);
        addDetail(prefix, "FirstName", detailList);
        addDetail(prefix, "MiddleInitial", detailList);
        addDetail(prefix, "MiddleName", detailList);
        addDetail(prefix, "LastName", detailList);
        addDetail(prefix, "FirmName", detailList);
        addDetail(prefix, "TaxId", detailList);
        addDetail(prefix, "DateOfBirth", detailList);
        addDetail(prefix, "NiprNoReq", detailList);
        addDetail(prefix, "Domicile", detailList);
        addDetail(prefix, "ResidentStateXxxxYn", detailList);
        addDetail(prefix, "ResidentStateText", detailList);
        addDetail(prefix, "BusinessAddressLine1", detailList);
        addDetail(prefix, "BusinessAddressLine2", detailList);
        addDetail(prefix, "BusinessCityCode", detailList);
        addDetail(prefix, "BusinessStateCode", detailList);
        addDetail(prefix, "BusinessZipPostalCode", detailList);
        addDetail(prefix, "BusinessPhone", detailList);
        addDetail(prefix, "CresidenceAddressLine1", detailList);
        addDetail(prefix, "CresidenceAddressLine2", detailList);
        addDetail(prefix, "CresidenceCityCode", detailList);
        addDetail(prefix, "CresidenceStateCode", detailList);
        addDetail(prefix, "CresidenceZipCode", detailList);
        addDetail(prefix, "CresidencePhone", detailList);
        addDetail(prefix, "MailAddressLine1", detailList);
        addDetail(prefix, "MailAddressLine2", detailList);
        addDetail(prefix, "MailCityCode", detailList);
        addDetail(prefix, "MailStateCode", detailList);
        addDetail(prefix, "MailZipCode", detailList);
        addDetail(prefix, "InsSponsoringCompany", detailList);
        addDetail(prefix, "InsNaicNum", detailList);
        addDetail(prefix, "InsFeinNumber", detailList);
        addDetail(prefix, "InsCityDomicile", detailList);
        addDetail(prefix, "InsStateDomicile", detailList);
        addDetail(prefix, "InsStreet1", detailList);
        addDetail(prefix, "InsStreet2", detailList);
        addDetail(prefix, "InsCityCode", detailList);
        addDetail(prefix, "InsStateCode", detailList);
        addDetail(prefix, "InsZipCode", detailList);
        addDetail(prefix, "InsPhone", detailList);
        addDetail(prefix, "InsLicNum", detailList);
        addDetail(prefix, "InsLicState", detailList);
        addDetail(prefix, "CompanyCodeState", detailList);
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "AuthSigFirstName", detailList);
        addDetail(prefix, "AuthSigLastName", detailList);
        addDetail(prefix, "AuthPersonTitle", detailList);
        addDetail(prefix, "AuthPersonStreet1", detailList);
        addDetail(prefix, "AuthPersonCity", detailList);
        addDetail(prefix, "AuthPersonState", detailList);
        addDetail(prefix, "AuthPersonZip", detailList);
        addDetail(prefix, "AuthPersonPhone", detailList);
        addDetail(prefix, "AuthSignerName", detailList);
        addDetail(prefix, "LicenseNumber", detailList);
        addDetail(prefix, "LicenseState", detailList);
        addDetail(prefix, "AgencyAppFirst", detailList);
        addDetail(prefix, "AgencyAppMid", detailList);
        addDetail(prefix, "AgencyAppLast", detailList);
        addDetail(prefix, "AgencyAppRes", detailList);
        addDetail(prefix, "AgencyAppSsn", detailList);
        addDetail(prefix, "AgencyAppLoa", detailList);
        addDetail(prefix, "CostCenter1", detailList);
        addDetail(prefix, "CostCenter2", detailList);
        addDetail(prefix, "LtpXx", detailList);
        addDetail(prefix, "LoaXx", detailList);
        addDetail(prefix, "DateEffective", detailList);
        addDetail(prefix, "ContactName", detailList);
        addDetail(prefix, "ContactPhone", detailList);
        addDetail(prefix, "TermReason", detailList);
        addDetail(prefix, "TermReasonText", detailList);
        addDetail(prefix, "TermCauseYn", detailList);
        addDetail(prefix, "LtpTextXx", detailList);
        addDetail(prefix, "LoaTextXx", detailList);
        addDetail(prefix, "FormFeeNm", detailList);
        addDetail(prefix, "DoingBusinessAsHawaii", detailList);
        addDetail(prefix, "FloridaResCty", detailList);
        addDetail(prefix, "FloridaCountyCode", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("FilingState", getFilingState());
        builder.append("ProducerType", getProducerType());
        builder.append("FilingType", getFilingType());
        builder.append("LinesOfAuthority", getLinesOfAuthority());
        builder.append("ClientOrderNum", getClientOrderNum());
        builder.append("UserId", getUserId());
        builder.append("FilingMode", getFilingMode());
        builder.append("FirstName", getFirstName());
        builder.append("MiddleInitial", getMiddleInitial());
        builder.append("MiddleName", getMiddleName());
        builder.append("LastName", getLastName());
        builder.append("FirmName", getFirmName());
        builder.append("TaxId", getTaxId());
        builder.append("DateOfBirth", getDateOfBirth());
        builder.append("NiprNoReq", getNiprNoReq());
        builder.append("Domicile", getDomicile());
        builder.append("ResidentStateXxxxYn", getResidentStateXxxxYn());
        builder.append("ResidentStateText", getResidentStateText());
        builder.append("BusinessAddressLine1", getBusinessAddressLine1());
        builder.append("BusinessAddressLine2", getBusinessAddressLine2());
        builder.append("BusinessCityCode", getBusinessCityCode());
        builder.append("BusinessStateCode", getBusinessStateCode());
        builder.append("BusinessZipPostalCode", getBusinessZipPostalCode());
        builder.append("BusinessPhone", getBusinessPhone());
        builder.append("CresidenceAddressLine1", getCresidenceAddressLine1());
        builder.append("CresidenceAddressLine2", getCresidenceAddressLine2());
        builder.append("CresidenceCityCode", getCresidenceCityCode());
        builder.append("CresidenceStateCode", getCresidenceStateCode());
        builder.append("CresidenceZipCode", getCresidenceZipCode());
        builder.append("CresidencePhone", getCresidencePhone());
        builder.append("MailAddressLine1", getMailAddressLine1());
        builder.append("MailAddressLine2", getMailAddressLine2());
        builder.append("MailCityCode", getMailCityCode());
        builder.append("MailStateCode", getMailStateCode());
        builder.append("MailZipCode", getMailZipCode());
        builder.append("InsSponsoringCompany", getInsSponsoringCompany());
        builder.append("InsNaicNum", getInsNaicNum());
        builder.append("InsFeinNumber", getInsFeinNumber());
        builder.append("InsCityDomicile", getInsCityDomicile());
        builder.append("InsStateDomicile", getInsStateDomicile());
        builder.append("InsStreet1", getInsStreet1());
        builder.append("InsStreet2", getInsStreet2());
        builder.append("InsCityCode", getInsCityCode());
        builder.append("InsStateCode", getInsStateCode());
        builder.append("InsZipCode", getInsZipCode());
        builder.append("InsPhone", getInsPhone());
        builder.append("InsLicNum", getInsLicNum());
        builder.append("InsLicState", getInsLicState());
        builder.append("CompanyCodeState", getCompanyCodeState());
        builder.append("CompanyCode", getCompanyCode());
        builder.append("AuthSigFirstName", getAuthSigFirstName());
        builder.append("AuthSigLastName", getAuthSigLastName());
        builder.append("AuthPersonTitle", getAuthPersonTitle());
        builder.append("AuthPersonStreet1", getAuthPersonStreet1());
        builder.append("AuthPersonCity", getAuthPersonCity());
        builder.append("AuthPersonState", getAuthPersonState());
        builder.append("AuthPersonZip", getAuthPersonZip());
        builder.append("AuthPersonPhone", getAuthPersonPhone());
        builder.append("AuthSignerName", getAuthSignerName());
        builder.append("LicenseNumber", getLicenseNumber());
        builder.append("LicenseState", getLicenseState());
        builder.append("AgencyAppFirst", getAgencyAppFirst());
        builder.append("AgencyAppMid", getAgencyAppMid());
        builder.append("AgencyAppLast", getAgencyAppLast());
        builder.append("AgencyAppRes", getAgencyAppRes());
        builder.append("AgencyAppSsn", getAgencyAppSsn());
        builder.append("AgencyAppLoa", getAgencyAppLoa());
        builder.append("CostCenter1", getCostCenter1());
        builder.append("CostCenter2", getCostCenter2());
        builder.append("LtpXx", getLtpXx());
        builder.append("LoaXx", getLoaXx());
        builder.append("DateEffective", getDateEffective());
        builder.append("ContactName", getContactName());
        builder.append("ContactPhone", getContactPhone());
        builder.append("TermReason", getTermReason());
        builder.append("TermReasonText", getTermReasonText());
        builder.append("TermCauseYn", getTermCauseYn());
        builder.append("LtpTextXx", getLtpTextXx());
        builder.append("LoaTextXx", getLoaTextXx());
        builder.append("FormFeeNm", getFormFeeNm());
        builder.append("DoingBusinessAsHawaii", getDoingBusinessAsHawaii());
        builder.append("FloridaResCty", getFloridaResCty());
        builder.append("FloridaCountyCode", getFloridaCountyCode());
        return builder.toString();
	}
}
