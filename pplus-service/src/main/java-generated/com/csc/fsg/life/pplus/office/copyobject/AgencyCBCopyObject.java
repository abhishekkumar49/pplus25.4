package com.csc.fsg.life.pplus.office.copyobject;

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

import com.csc.fsg.life.pplus.office.bo.AgencyCB;
import com.csc.fsg.life.pplus.office.bo.AgencyCBClientCentricData;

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
 *  Copy Object class that represents copybook CIUAOAM1.
 */
public class AgencyCBCopyObject
    extends CopyObject 
    implements AgencyCB 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support AgencyCBClientCentricData occurs. */
    private List<AgencyCBClientCentricData> agencyCBClientCentricData;

    /**
	 * Default AgencyCBCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgencyCBCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[3133];
        try {
            setCompanyCode("");
            setAgencyNumber("");
            setFillerNines("");
            setEffectiveDate(null);
            try {
            	setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
            } catch(Exception e) { 
                throw new CopyObjectException(e.getMessage()); 
            }
            setLastChangeOperator("");
            setAgencyType("");
            setAgencyState("");
            setManagementAgent("");
            setAdvanceInterestRateCode("");
            setSecondaryInterestRateCode("");
            setAgencyName("");
            setAddressLine1("");
            setAddressLine2("");
            setAddressLine3("");
            setAddressLine4("");
            setAddressLine5("");
            setZipPostalCode("");
            setCountryCode("");
            setUserArea1("");
            setUserArea2("");
            setLastChangeDate(null);
            setAprCounter(new Long(0));
            setDartTranslate("");
            setDartEffectiveDate(null);
            setDartTerminDate(null);
            setAddressCounter(new Long(0));
            replaceBytes(486, 496, convertToHost(Converter.ALPHANUM, 10, 0, ""));
            setTimeStamp("");
            agencyCBClientCentricData = new FixedSizeArrayList<AgencyCBClientCentricData>(50);
            AgencyCBClientCentricDataCopyObject agencyCBClientCentricDataCopyObject = new AgencyCBClientCentricDataCopyObject();
            for (int i=0; i<50; i++) {
                int start = 522 + (i * 52);
                int end = start + 52;
                replaceBytes(start, end, agencyCBClientCentricDataCopyObject.toBytes());
            }
            setAgencyNameInd("");
            setAgencyTypeInd("");
            setEffectiveDateInd("");
            setTerminationDateInd("");
            setDartTranslateInd("");
            setDartEffectiveDateInd("");
            setDartTerminDateInd("");
            setManagementAgentInd("");
            setAdvanceInterestRateInd("");
            setSecondaryInterestRateInd("");
            setUserArea1Ind("");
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
            setAgencyType(getDefaultString("agencyType", AgencyCB.class));
            setAdvanceInterestRateCode(getDefaultString("advanceInterestRateCode", AgencyCB.class));
            setSecondaryInterestRateCode(getDefaultString("secondaryInterestRateCode", AgencyCB.class));
            setCountryCode(getDefaultString("countryCode", AgencyCB.class));
            //bypass occurs group agencyCBClientCentricData
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgencyCBCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgencyCBCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 3133)
            throw new CopyObjectException("Invalid length for AgencyCB copybook, length must be less than 3133 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agencyCBClientCentricData = new FixedSizeArrayList<AgencyCBClientCentricData>(50);
        for (int i=0; i<50; i++) {
            int start = 522 + (i * 52);
            int end = start + 52;
            AgencyCBClientCentricDataCopyObject agencyCBClientCentricDataCopyObject = new AgencyCBClientCentricDataCopyObject(userContext, getBytes(start, end));
            if (agencyCBClientCentricDataCopyObject.isAgencyCBClientCentricDataPopulated())
                agencyCBClientCentricData.add(agencyCBClientCentricDataCopyObject);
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
		return "CIUAOAM1";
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
        for (int i=0; i<agencyCBClientCentricData.size(); i++) {
            int start = 522 + (i * 52);
            int end = start + 52;
            replaceBytes(start, end, ((AgencyCBClientCentricDataCopyObject)agencyCBClientCentricData.get(i)).toBytes());
        }
        
        AgencyCBClientCentricDataCopyObject agencyCBClientCentricDataCopyObject = new AgencyCBClientCentricDataCopyObject();
        for (int i=agencyCBClientCentricData.size(); i<50; i++) {
            int start = 522 + (i * 52);
            int end = start + 52;
            replaceBytes(start, end, agencyCBClientCentricDataCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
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
        validateString("companyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agencyNumber.
	 * @return the value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyNumber
     */
    public String getAgencyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(3, 9)).trim();
    }
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("agencyNumber", 6, value);
        replaceBytes(3, 9, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of fillerNines.
	 * @return the value of fillerNines.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFillerNines
     */
    public String getFillerNines()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(9, 17)).trim();
    }
    	
    /**
     * Set the value of fillerNines.
	 * @param value the new value of fillerNines.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFillerNines
     */
    public void setFillerNines(String value)
        throws CopyObjectException
    {
        validateString("fillerNines", 8, value);
        replaceBytes(9, 17, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(17, 25);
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
        setDate("effectiveDate", 17, 25, value);
    }
    
    /**
     * Get the value of terminationDate.
	 * @return the value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationDate
     */
    public Date getTerminationDate()
    {
        return getDate(25, 33);
    }
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value)
        throws CopyObjectException
    {
        setDate("terminationDate", 25, 33, value);
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(33, 41)).trim();
    }
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChangeOperator", 8, value);
        replaceBytes(33, 41, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of agencyType.
	 * @return the value of agencyType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyType
     */
    public String getAgencyType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(41, 42)).trim();
    }
    	
    /**
     * Set the value of agencyType.
	 * @param value the new value of agencyType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyType
     */
    public void setAgencyType(String value)
        throws CopyObjectException
    {
        validateString("agencyType", 1, value);
        replaceBytes(41, 42, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agencyState.
	 * @return the value of agencyState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyState
     */
    public String getAgencyState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(42, 45)).trim();
    }
    	
    /**
     * Set the value of agencyState.
	 * @param value the new value of agencyState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyState
     */
    public void setAgencyState(String value)
        throws CopyObjectException
    {
        validateString("agencyState", 3, value);
        replaceBytes(42, 45, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of managementAgent.
	 * @return the value of managementAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setManagementAgent
     */
    public String getManagementAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(45, 55)).trim();
    }
    	
    /**
     * Set the value of managementAgent.
	 * @param value the new value of managementAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getManagementAgent
     */
    public void setManagementAgent(String value)
        throws CopyObjectException
    {
        validateString("managementAgent", 10, value);
        replaceBytes(45, 55, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of advanceInterestRateCode.
	 * @return the value of advanceInterestRateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceInterestRateCode
     */
    public String getAdvanceInterestRateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(55, 57)).trim();
    }
    	
    /**
     * Set the value of advanceInterestRateCode.
	 * @param value the new value of advanceInterestRateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceInterestRateCode
     */
    public void setAdvanceInterestRateCode(String value)
        throws CopyObjectException
    {
        validateString("advanceInterestRateCode", 2, value);
        replaceBytes(55, 57, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of secondaryInterestRateCode.
	 * @return the value of secondaryInterestRateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSecondaryInterestRateCode
     */
    public String getSecondaryInterestRateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(57, 59)).trim();
    }
    	
    /**
     * Set the value of secondaryInterestRateCode.
	 * @param value the new value of secondaryInterestRateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSecondaryInterestRateCode
     */
    public void setSecondaryInterestRateCode(String value)
        throws CopyObjectException
    {
        validateString("secondaryInterestRateCode", 2, value);
        replaceBytes(57, 59, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of agencyName.
	 * @return the value of agencyName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyName
     */
    public String getAgencyName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(59, 139)).trim();
    }
    	
    /**
     * Set the value of agencyName.
	 * @param value the new value of agencyName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyName
     */
    public void setAgencyName(String value)
        throws CopyObjectException
    {
        validateString("agencyName", 80, value);
        replaceBytes(59, 139, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of addressLine1.
	 * @return the value of addressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine1
     */
    public String getAddressLine1()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(139, 174)).trim();
    }
    	
    /**
     * Set the value of addressLine1.
	 * @param value the new value of addressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine1
     */
    public void setAddressLine1(String value)
        throws CopyObjectException
    {
        validateString("addressLine1", 35, value);
        replaceBytes(139, 174, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine2.
	 * @return the value of addressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine2
     */
    public String getAddressLine2()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(174, 209)).trim();
    }
    	
    /**
     * Set the value of addressLine2.
	 * @param value the new value of addressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine2
     */
    public void setAddressLine2(String value)
        throws CopyObjectException
    {
        validateString("addressLine2", 35, value);
        replaceBytes(174, 209, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine3.
	 * @return the value of addressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine3
     */
    public String getAddressLine3()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(209, 244)).trim();
    }
    	
    /**
     * Set the value of addressLine3.
	 * @param value the new value of addressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine3
     */
    public void setAddressLine3(String value)
        throws CopyObjectException
    {
        validateString("addressLine3", 35, value);
        replaceBytes(209, 244, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine4.
	 * @return the value of addressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine4
     */
    public String getAddressLine4()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(244, 279)).trim();
    }
    	
    /**
     * Set the value of addressLine4.
	 * @param value the new value of addressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine4
     */
    public void setAddressLine4(String value)
        throws CopyObjectException
    {
        validateString("addressLine4", 35, value);
        replaceBytes(244, 279, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine5.
	 * @return the value of addressLine5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine5
     */
    public String getAddressLine5()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(279, 314)).trim();
    }
    	
    /**
     * Set the value of addressLine5.
	 * @param value the new value of addressLine5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine5
     */
    public void setAddressLine5(String value)
        throws CopyObjectException
    {
        validateString("addressLine5", 35, value);
        replaceBytes(279, 314, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of cityCode.
	 * @return the value of cityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCityCode
     */
    public String getCityCode()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(279, 309)).trim();
    }
    	
    /**
     * Set the value of cityCode.
	 * @param value the new value of cityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCityCode
     */
    public void setCityCode(String value)
        throws CopyObjectException
    {
        validateString("cityCode", 30, value);
        replaceBytes(279, 309, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(309, 312)).trim();
    }
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStateCode
     */
    public void setStateCode(String value)
        throws CopyObjectException
    {
        validateString("stateCode", 3, value);
        replaceBytes(309, 312, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of zipPostalCode.
	 * @return the value of zipPostalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipPostalCode
     */
    public String getZipPostalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(314, 329)).trim();
    }
    	
    /**
     * Set the value of zipPostalCode.
	 * @param value the new value of zipPostalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipPostalCode
     */
    public void setZipPostalCode(String value)
        throws CopyObjectException
    {
        validateString("zipPostalCode", 15, value);
        replaceBytes(314, 329, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of zipPrefix.
	 * @return the value of zipPrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipPrefix
     */
    public String getZipPrefix()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(314, 319)).trim();
    }
    	
    /**
     * Set the value of zipPrefix.
	 * @param value the new value of zipPrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipPrefix
     */
    public void setZipPrefix(String value)
        throws CopyObjectException
    {
        validateString("zipPrefix", 5, value);
        replaceBytes(314, 319, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of zipSuffix.
	 * @return the value of zipSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipSuffix
     */
    public String getZipSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(319, 323)).trim();
    }
    	
    /**
     * Set the value of zipSuffix.
	 * @param value the new value of zipSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipSuffix
     */
    public void setZipSuffix(String value)
        throws CopyObjectException
    {
        validateString("zipSuffix", 4, value);
        replaceBytes(319, 323, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of countryCode.
	 * @return the value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountryCode
     */
    public String getCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(329, 331)).trim();
    }
    	
    /**
     * Set the value of countryCode.
	 * @param value the new value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountryCode
     */
    public void setCountryCode(String value)
        throws CopyObjectException
    {
        validateString("countryCode", 2, value);
        replaceBytes(329, 331, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of userArea1.
	 * @return the value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1
     */
    public String getUserArea1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(331, 391)).trim();
    }
    	
    /**
     * Set the value of userArea1.
	 * @param value the new value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea1
     */
    public void setUserArea1(String value)
        throws CopyObjectException
    {
        validateString("userArea1", 60, value);
        replaceBytes(331, 391, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of userArea2.
	 * @return the value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea2
     */
    public String getUserArea2()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(391, 451)).trim();
    }
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value)
        throws CopyObjectException
    {
        validateString("userArea2", 60, value);
        replaceBytes(391, 451, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(451, 459);
    }
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value)
        throws CopyObjectException
    {
        setDate("lastChangeDate", 451, 459, value);
    }
    
    /**
     * Get the value of aprCounter.
	 * @return the value of aprCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAprCounter
     */
    public Long getAprCounter()
    {
        return new Long(convertFromHost(Converter.SPACKED, 4, 0, getBytes(459, 463)));
    }
    	
    /**
     * Set the value of aprCounter.
	 * @param value the new value of aprCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAprCounter
     */
    public void setAprCounter(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("aprCounter", 4, 0, value);
        replaceBytes(459, 463, convertToHost(Converter.SPACKED, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of dartTranslate.
	 * @return the value of dartTranslate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDartTranslate
     */
    public String getDartTranslate()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(463, 468)).trim();
    }
    	
    /**
     * Set the value of dartTranslate.
	 * @param value the new value of dartTranslate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDartTranslate
     */
    public void setDartTranslate(String value)
        throws CopyObjectException
    {
        validateString("dartTranslate", 5, value);
        replaceBytes(463, 468, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of dartEffectiveDate.
	 * @return the value of dartEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDartEffectiveDate
     */
    public Date getDartEffectiveDate()
    {
        return getDate(468, 476);
    }
    	
    /**
     * Set the value of dartEffectiveDate.
	 * @param value the new value of dartEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDartEffectiveDate
     */
    public void setDartEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("dartEffectiveDate", 468, 476, value);
    }
    
    /**
     * Get the value of dartTerminDate.
	 * @return the value of dartTerminDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDartTerminDate
     */
    public Date getDartTerminDate()
    {
        return getDate(476, 484);
    }
    	
    /**
     * Set the value of dartTerminDate.
	 * @param value the new value of dartTerminDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDartTerminDate
     */
    public void setDartTerminDate(Date value)
        throws CopyObjectException
    {
        setDate("dartTerminDate", 476, 484, value);
    }
    
    /**
     * Get the value of addressCounter.
	 * @return the value of addressCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressCounter
     */
    public Long getAddressCounter()
    {
        return new Long(convertFromHost(Converter.SNUMERIC, 2, 0, getBytes(484, 486)));
    }
    	
    /**
     * Set the value of addressCounter.
	 * @param value the new value of addressCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressCounter
     */
    public void setAddressCounter(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("addressCounter", 2, 0, value);
        replaceBytes(484, 486, convertToHost(Converter.SNUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(496, 522)).trim();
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
        replaceBytes(496, 522, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get List supporting agencyCBClientCentricData occurs.
	 * @return the list supporting agencyCBClientCentricData occurs.
	 */
    public List<AgencyCBClientCentricData> getAgencyCBClientCentricData() {
        return agencyCBClientCentricData;
    }
    
    /**
     * Create an new instance of AgencyCBClientCentricDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgencyCBClientCentricData createAgencyCBClientCentricData() 
        throws CopyObjectException
    {
        AgencyCBClientCentricDataCopyObject obj = new AgencyCBClientCentricDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgencyCBClientCentricDataCopyObject from List supporting agencyCBClientCentricData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgencyCBClientCentricData(AgencyCBClientCentricData value) {
        return agencyCBClientCentricData.remove(value);
    }
    
    /**
     * Get the value of agencyNameInd.
	 * @return the value of agencyNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyNameInd
     */
    public String getAgencyNameInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3122, 3123)).trim();
    }
    	
    /**
     * Set the value of agencyNameInd.
	 * @param value the new value of agencyNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyNameInd
     */
    public void setAgencyNameInd(String value)
        throws CopyObjectException
    {
        validateString("agencyNameInd", 1, value);
        replaceBytes(3122, 3123, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agencyTypeInd.
	 * @return the value of agencyTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyTypeInd
     */
    public String getAgencyTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3123, 3124)).trim();
    }
    	
    /**
     * Set the value of agencyTypeInd.
	 * @param value the new value of agencyTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyTypeInd
     */
    public void setAgencyTypeInd(String value)
        throws CopyObjectException
    {
        validateString("agencyTypeInd", 1, value);
        replaceBytes(3123, 3124, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of effectiveDateInd.
	 * @return the value of effectiveDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDateInd
     */
    public String getEffectiveDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3124, 3125)).trim();
    }
    	
    /**
     * Set the value of effectiveDateInd.
	 * @param value the new value of effectiveDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEffectiveDateInd
     */
    public void setEffectiveDateInd(String value)
        throws CopyObjectException
    {
        validateString("effectiveDateInd", 1, value);
        replaceBytes(3124, 3125, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of terminationDateInd.
	 * @return the value of terminationDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationDateInd
     */
    public String getTerminationDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3125, 3126)).trim();
    }
    	
    /**
     * Set the value of terminationDateInd.
	 * @param value the new value of terminationDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminationDateInd
     */
    public void setTerminationDateInd(String value)
        throws CopyObjectException
    {
        validateString("terminationDateInd", 1, value);
        replaceBytes(3125, 3126, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of dartTranslateInd.
	 * @return the value of dartTranslateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDartTranslateInd
     */
    public String getDartTranslateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3126, 3127)).trim();
    }
    	
    /**
     * Set the value of dartTranslateInd.
	 * @param value the new value of dartTranslateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDartTranslateInd
     */
    public void setDartTranslateInd(String value)
        throws CopyObjectException
    {
        validateString("dartTranslateInd", 1, value);
        replaceBytes(3126, 3127, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of dartEffectiveDateInd.
	 * @return the value of dartEffectiveDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDartEffectiveDateInd
     */
    public String getDartEffectiveDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3127, 3128)).trim();
    }
    	
    /**
     * Set the value of dartEffectiveDateInd.
	 * @param value the new value of dartEffectiveDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDartEffectiveDateInd
     */
    public void setDartEffectiveDateInd(String value)
        throws CopyObjectException
    {
        validateString("dartEffectiveDateInd", 1, value);
        replaceBytes(3127, 3128, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of dartTerminDateInd.
	 * @return the value of dartTerminDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDartTerminDateInd
     */
    public String getDartTerminDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3128, 3129)).trim();
    }
    	
    /**
     * Set the value of dartTerminDateInd.
	 * @param value the new value of dartTerminDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDartTerminDateInd
     */
    public void setDartTerminDateInd(String value)
        throws CopyObjectException
    {
        validateString("dartTerminDateInd", 1, value);
        replaceBytes(3128, 3129, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of managementAgentInd.
	 * @return the value of managementAgentInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setManagementAgentInd
     */
    public String getManagementAgentInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3129, 3130)).trim();
    }
    	
    /**
     * Set the value of managementAgentInd.
	 * @param value the new value of managementAgentInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getManagementAgentInd
     */
    public void setManagementAgentInd(String value)
        throws CopyObjectException
    {
        validateString("managementAgentInd", 1, value);
        replaceBytes(3129, 3130, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of advanceInterestRateInd.
	 * @return the value of advanceInterestRateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceInterestRateInd
     */
    public String getAdvanceInterestRateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3130, 3131)).trim();
    }
    	
    /**
     * Set the value of advanceInterestRateInd.
	 * @param value the new value of advanceInterestRateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceInterestRateInd
     */
    public void setAdvanceInterestRateInd(String value)
        throws CopyObjectException
    {
        validateString("advanceInterestRateInd", 1, value);
        replaceBytes(3130, 3131, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of secondaryInterestRateInd.
	 * @return the value of secondaryInterestRateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSecondaryInterestRateInd
     */
    public String getSecondaryInterestRateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3131, 3132)).trim();
    }
    	
    /**
     * Set the value of secondaryInterestRateInd.
	 * @param value the new value of secondaryInterestRateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSecondaryInterestRateInd
     */
    public void setSecondaryInterestRateInd(String value)
        throws CopyObjectException
    {
        validateString("secondaryInterestRateInd", 1, value);
        replaceBytes(3131, 3132, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of userArea1Ind.
	 * @return the value of userArea1Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1Ind
     */
    public String getUserArea1Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3132, 3133)).trim();
    }
    	
    /**
     * Set the value of userArea1Ind.
	 * @param value the new value of userArea1Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea1Ind
     */
    public void setUserArea1Ind(String value)
        throws CopyObjectException
    {
        validateString("userArea1Ind", 1, value);
        replaceBytes(3132, 3133, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("agencyType", getAgencyType(), e);
		validateField("advanceInterestRateCode", getAdvanceInterestRateCode(), e);
		validateField("secondaryInterestRateCode", getSecondaryInterestRateCode(), e);
		validateField("stateCode", getStateCode(), e);
		validateField("countryCode", getCountryCode(), e);
        validate(getAgencyCBClientCentricData(), e);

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
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "AgencyNumber", detailList);
        addDetail(prefix, "FillerNines", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "TerminationDate", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "AgencyType", detailList);
        addDetail(prefix, "AgencyState", detailList);
        addDetail(prefix, "ManagementAgent", detailList);
        addDetail(prefix, "AdvanceInterestRateCode", detailList);
        addDetail(prefix, "SecondaryInterestRateCode", detailList);
        addDetail(prefix, "AgencyName", detailList);
        addDetail(prefix, "AddressLine1", detailList);
        addDetail(prefix, "AddressLine2", detailList);
        addDetail(prefix, "AddressLine3", detailList);
        addDetail(prefix, "AddressLine4", detailList);
        addDetail(prefix, "AddressLine5", detailList);
        addDetail(prefix, "ZipPostalCode", detailList);
        addDetail(prefix, "CountryCode", detailList);
        addDetail(prefix, "UserArea1", detailList);
        addDetail(prefix, "UserArea2", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "AprCounter", detailList);
        addDetail(prefix, "DartTranslate", detailList);
        addDetail(prefix, "DartEffectiveDate", detailList);
        addDetail(prefix, "DartTerminDate", detailList);
        addDetail(prefix, "AddressCounter", detailList);
        addDetail(prefix, "TimeStamp", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgencyCBClientCentricData", getAgencyCBClientCentricData()));
        addDetail(prefix, "AgencyNameInd", detailList);
        addDetail(prefix, "AgencyTypeInd", detailList);
        addDetail(prefix, "EffectiveDateInd", detailList);
        addDetail(prefix, "TerminationDateInd", detailList);
        addDetail(prefix, "DartTranslateInd", detailList);
        addDetail(prefix, "DartEffectiveDateInd", detailList);
        addDetail(prefix, "DartTerminDateInd", detailList);
        addDetail(prefix, "ManagementAgentInd", detailList);
        addDetail(prefix, "AdvanceInterestRateInd", detailList);
        addDetail(prefix, "SecondaryInterestRateInd", detailList);
        addDetail(prefix, "UserArea1Ind", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CompanyCode", getCompanyCode());
        builder.append("AgencyNumber", getAgencyNumber());
        builder.append("FillerNines", getFillerNines());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("TerminationDate", getTerminationDate());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("AgencyType", getAgencyType());
        builder.append("AgencyState", getAgencyState());
        builder.append("ManagementAgent", getManagementAgent());
        builder.append("AdvanceInterestRateCode", getAdvanceInterestRateCode());
        builder.append("SecondaryInterestRateCode", getSecondaryInterestRateCode());
        builder.append("AgencyName", getAgencyName());
        builder.append("AddressLine1", getAddressLine1());
        builder.append("AddressLine2", getAddressLine2());
        builder.append("AddressLine3", getAddressLine3());
        builder.append("AddressLine4", getAddressLine4());
        builder.append("AddressLine5", getAddressLine5());
        builder.append("CityCode", getCityCode());
        builder.append("StateCode", getStateCode());
        builder.append("ZipPostalCode", getZipPostalCode());
        builder.append("ZipPrefix", getZipPrefix());
        builder.append("ZipSuffix", getZipSuffix());
        builder.append("CountryCode", getCountryCode());
        builder.append("UserArea1", getUserArea1());
        builder.append("UserArea2", getUserArea2());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("AprCounter", getAprCounter());
        builder.append("DartTranslate", getDartTranslate());
        builder.append("DartEffectiveDate", getDartEffectiveDate());
        builder.append("DartTerminDate", getDartTerminDate());
        builder.append("AddressCounter", getAddressCounter());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("AgencyCBClientCentricData", getAgencyCBClientCentricData());
        builder.append("AgencyNameInd", getAgencyNameInd());
        builder.append("AgencyTypeInd", getAgencyTypeInd());
        builder.append("EffectiveDateInd", getEffectiveDateInd());
        builder.append("TerminationDateInd", getTerminationDateInd());
        builder.append("DartTranslateInd", getDartTranslateInd());
        builder.append("DartEffectiveDateInd", getDartEffectiveDateInd());
        builder.append("DartTerminDateInd", getDartTerminDateInd());
        builder.append("ManagementAgentInd", getManagementAgentInd());
        builder.append("AdvanceInterestRateInd", getAdvanceInterestRateInd());
        builder.append("SecondaryInterestRateInd", getSecondaryInterestRateInd());
        builder.append("UserArea1Ind", getUserArea1Ind());
        return builder.toString();
	}
}
