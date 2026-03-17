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

import com.csc.fsg.life.pplus.producer.bo.AddressDetailUpdate;
import com.csc.fsg.life.pplus.producer.bo.AddressDetailUpdateAgentData;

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
 *  Copy Object class that represents copybook CXGDOADR.
 */
public class AddressDetailUpdateCopyObject
    extends CopyObject 
    implements AddressDetailUpdate 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support AddressDetailUpdateAgentData occurs. */
    private List<AddressDetailUpdateAgentData> addressDetailUpdateAgentData;

    /**
	 * Default AddressDetailUpdateCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AddressDetailUpdateCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[10338];
        try {
            setCompanyCode("");
            setAddressId("");
            setRecordType(new Long(0));
            setAddressType(new Long(0));
            setCompName("");
            setAddressLine1("");
            setAddressLine2("");
            setAddressLine3("");
            setAddressLine4("");
            setAddressLine5("");
            setZipPostalCode("");
            setCountryCode("");
            setDoNotMail("");
            setPhysicalRefer("");
            setEffectiveDate(null);
            setLastChgOperator("");
            setLastChgDate(null);
            setReferCompCode("");
            setReferAddressId("");
            setReferRecordType(new Long(0));
            setReferAddressType(new Long(0));
            setTimeStamp("");
            setInvalidAddInd("");
            setPhysicalReferInd("");
            setAmiAddressLine1Ind("");
            setAmiAddressLine2Ind("");
            setAmiAddressLine3Ind("");
            setAmiAddressLine4Ind("");
            setCityInd("");
            setStateInd("");
            setZipCodeInd("");
            setCountryInd("");
            setRefAddressIdInd("");
            setRefRecordTypeInd("");
            setRefAddressTypeInd("");
            setInvalidAmiAddInd("");
            setCmpNameInd("");
            setCascadeInd("");
            setCompNameInd("");
            setAddressLine1Ind("");
            setAddressLine2Ind("");
            setAddressLine3Ind("");
            setAddressLine4Ind("");
            setZipPostalCodeInd("");
            setCityCodeInd("");
            setStateCodeInd("");
            setDoNotMailInd("");
            addressDetailUpdateAgentData = new FixedSizeArrayList<AddressDetailUpdateAgentData>(1000);
            AddressDetailUpdateAgentDataCopyObject addressDetailUpdateAgentDataCopyObject = new AddressDetailUpdateAgentDataCopyObject();
            for (int i=0; i<1000; i++) {
                int start = 338 + (i * 10);
                int end = start + 10;
                replaceBytes(start, end, addressDetailUpdateAgentDataCopyObject.toBytes());
            }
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
            //bypass occurs group addressDetailUpdateAgentData
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AddressDetailUpdateCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AddressDetailUpdateCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 10338)
            throw new CopyObjectException("Invalid length for AddressDetailUpdate copybook, length must be less than 10338 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        addressDetailUpdateAgentData = new FixedSizeArrayList<AddressDetailUpdateAgentData>(1000);
        for (int i=0; i<1000; i++) {
            int start = 338 + (i * 10);
            int end = start + 10;
            AddressDetailUpdateAgentDataCopyObject addressDetailUpdateAgentDataCopyObject = new AddressDetailUpdateAgentDataCopyObject(userContext, getBytes(start, end));
            if (addressDetailUpdateAgentDataCopyObject.isAddressDetailUpdateAgentDataPopulated())
                addressDetailUpdateAgentData.add(addressDetailUpdateAgentDataCopyObject);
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
		return "CXGDOADR";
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
        for (int i=0; i<addressDetailUpdateAgentData.size(); i++) {
            int start = 338 + (i * 10);
            int end = start + 10;
            replaceBytes(start, end, ((AddressDetailUpdateAgentDataCopyObject)addressDetailUpdateAgentData.get(i)).toBytes());
        }
        
        AddressDetailUpdateAgentDataCopyObject addressDetailUpdateAgentDataCopyObject = new AddressDetailUpdateAgentDataCopyObject();
        for (int i=addressDetailUpdateAgentData.size(); i<1000; i++) {
            int start = 338 + (i * 10);
            int end = start + 10;
            replaceBytes(start, end, addressDetailUpdateAgentDataCopyObject.toBytes());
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
     * Get the value of addressId.
	 * @return the value of addressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressId
     */
    public String getAddressId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of addressId.
	 * @param value the new value of addressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressId
     */
    public void setAddressId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("addressId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of addrSpace.
	 * @return the value of addrSpace.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddrSpace
     */
    public String getAddrSpace()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(3, 7)).trim();
    }
    	
    /**
     * Set the value of addrSpace.
	 * @param value the new value of addrSpace.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddrSpace
     */
    public void setAddrSpace(String value)
        throws CopyObjectException
    {
        validateString("addrSpace", 4, value);
        replaceBytes(3, 7, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of testAddrAgency.
	 * @return the value of testAddrAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTestAddrAgency
     */
    public String getTestAddrAgency()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(7, 13)).trim();
    }
    	
    /**
     * Set the value of testAddrAgency.
	 * @param value the new value of testAddrAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTestAddrAgency
     */
    public void setTestAddrAgency(String value)
        throws CopyObjectException
    {
        validateString("testAddrAgency", 6, value);
        replaceBytes(7, 13, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of recordType.
	 * @return the value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecordType
     */
    public Long getRecordType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(13, 15)));
    }
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRecordType
     */
    public void setRecordType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("recordType", 2, 0, value);
        replaceBytes(13, 15, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of addressType.
	 * @return the value of addressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressType
     */
    public Long getAddressType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(15, 17)));
    }
    	
    /**
     * Set the value of addressType.
	 * @param value the new value of addressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressType
     */
    public void setAddressType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("addressType", 2, 0, value);
        replaceBytes(15, 17, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of addressTypeR.
	 * @return the value of addressTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressTypeR
     */
    public String getAddressTypeR()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(15, 17)).trim();
    }
    	
    /**
     * Set the value of addressTypeR.
	 * @param value the new value of addressTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressTypeR
     */
    public void setAddressTypeR(String value)
        throws CopyObjectException
    {
        validateString("addressTypeR", 2, value);
        replaceBytes(15, 17, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of compName.
	 * @return the value of compName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompName
     */
    public String getCompName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(17, 52)).trim();
    }
    	
    /**
     * Set the value of compName.
	 * @param value the new value of compName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompName
     */
    public void setCompName(String value)
        throws CopyObjectException
    {
        validateString("compName", 35, value);
        replaceBytes(17, 52, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine1.
	 * @return the value of addressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine1
     */
    public String getAddressLine1()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(52, 87)).trim();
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
        replaceBytes(52, 87, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine2.
	 * @return the value of addressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine2
     */
    public String getAddressLine2()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(87, 122)).trim();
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
        replaceBytes(87, 122, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine3.
	 * @return the value of addressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine3
     */
    public String getAddressLine3()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(122, 157)).trim();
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
        replaceBytes(122, 157, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine4.
	 * @return the value of addressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine4
     */
    public String getAddressLine4()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(157, 192)).trim();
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
        replaceBytes(157, 192, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine5.
	 * @return the value of addressLine5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine5
     */
    public String getAddressLine5()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(192, 227)).trim();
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
        replaceBytes(192, 227, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of cityCode.
	 * @return the value of cityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCityCode
     */
    public String getCityCode()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(192, 222)).trim();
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
        replaceBytes(192, 222, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(222, 225)).trim();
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
        replaceBytes(222, 225, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of zipPostalCode.
	 * @return the value of zipPostalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipPostalCode
     */
    public String getZipPostalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(227, 242)).trim();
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
        replaceBytes(227, 242, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of zipCodeSegment1.
	 * @return the value of zipCodeSegment1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipCodeSegment1
     */
    public String getZipCodeSegment1()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(227, 229)).trim();
    }
    	
    /**
     * Set the value of zipCodeSegment1.
	 * @param value the new value of zipCodeSegment1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipCodeSegment1
     */
    public void setZipCodeSegment1(String value)
        throws CopyObjectException
    {
        validateString("zipCodeSegment1", 2, value);
        replaceBytes(227, 229, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of zipCodeSegment2.
	 * @return the value of zipCodeSegment2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipCodeSegment2
     */
    public String getZipCodeSegment2()
    {
        return convertFromHost(Converter.ALPHANUM, 7, 0, getBytes(229, 236)).trim();
    }
    	
    /**
     * Set the value of zipCodeSegment2.
	 * @param value the new value of zipCodeSegment2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipCodeSegment2
     */
    public void setZipCodeSegment2(String value)
        throws CopyObjectException
    {
        validateString("zipCodeSegment2", 7, value);
        replaceBytes(229, 236, convertToHost(Converter.ALPHANUM, 7, 0, value));
    }
    
    /**
     * Get the value of zipCodeSegment3.
	 * @return the value of zipCodeSegment3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipCodeSegment3
     */
    public String getZipCodeSegment3()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(236, 242)).trim();
    }
    	
    /**
     * Set the value of zipCodeSegment3.
	 * @param value the new value of zipCodeSegment3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipCodeSegment3
     */
    public void setZipCodeSegment3(String value)
        throws CopyObjectException
    {
        validateString("zipCodeSegment3", 6, value);
        replaceBytes(236, 242, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of countryCode.
	 * @return the value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountryCode
     */
    public String getCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(242, 244)).trim();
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
        replaceBytes(242, 244, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of doNotMail.
	 * @return the value of doNotMail.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDoNotMail
     */
    public String getDoNotMail()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(244, 245)).trim();
    }
    	
    /**
     * Set the value of doNotMail.
	 * @param value the new value of doNotMail.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDoNotMail
     */
    public void setDoNotMail(String value)
        throws CopyObjectException
    {
        validateString("doNotMail", 1, value);
        replaceBytes(244, 245, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of physicalRefer.
	 * @return the value of physicalRefer.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPhysicalRefer
     */
    public String getPhysicalRefer()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(245, 246)).trim();
    }
    	
    /**
     * Set the value of physicalRefer.
	 * @param value the new value of physicalRefer.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPhysicalRefer
     */
    public void setPhysicalRefer(String value)
        throws CopyObjectException
    {
        validateString("physicalRefer", 1, value);
        replaceBytes(245, 246, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(246, 254);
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
        setDate("effectiveDate", 246, 254, value);
    }
    
    /**
     * Get the value of lastChgOperator.
	 * @return the value of lastChgOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChgOperator
     */
    public String getLastChgOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(254, 262)).trim();
    }
    	
    /**
     * Set the value of lastChgOperator.
	 * @param value the new value of lastChgOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChgOperator
     */
    public void setLastChgOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChgOperator", 8, value);
        replaceBytes(254, 262, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChgDate.
	 * @return the value of lastChgDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChgDate
     */
    public Date getLastChgDate()
    {
        return getDate(262, 270);
    }
    	
    /**
     * Set the value of lastChgDate.
	 * @param value the new value of lastChgDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChgDate
     */
    public void setLastChgDate(Date value)
        throws CopyObjectException
    {
        setDate("lastChgDate", 262, 270, value);
    }
    
    /**
     * Get the value of referCompCode.
	 * @return the value of referCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferCompCode
     */
    public String getReferCompCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(270, 273)).trim();
    }
    	
    /**
     * Set the value of referCompCode.
	 * @param value the new value of referCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferCompCode
     */
    public void setReferCompCode(String value)
        throws CopyObjectException
    {
        validateString("referCompCode", 3, value);
        replaceBytes(270, 273, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of referAddressId.
	 * @return the value of referAddressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferAddressId
     */
    public String getReferAddressId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(273, 283)).trim();
    }
    	
    /**
     * Set the value of referAddressId.
	 * @param value the new value of referAddressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferAddressId
     */
    public void setReferAddressId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("referAddressId", 10, value);
        replaceBytes(273, 283, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of refAddrSpace.
	 * @return the value of refAddrSpace.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefAddrSpace
     */
    public String getRefAddrSpace()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(273, 277)).trim();
    }
    	
    /**
     * Set the value of refAddrSpace.
	 * @param value the new value of refAddrSpace.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefAddrSpace
     */
    public void setRefAddrSpace(String value)
        throws CopyObjectException
    {
        validateString("refAddrSpace", 4, value);
        replaceBytes(273, 277, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of refAddrAgency.
	 * @return the value of refAddrAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefAddrAgency
     */
    public String getRefAddrAgency()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(277, 283)).trim();
    }
    	
    /**
     * Set the value of refAddrAgency.
	 * @param value the new value of refAddrAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefAddrAgency
     */
    public void setRefAddrAgency(String value)
        throws CopyObjectException
    {
        validateString("refAddrAgency", 6, value);
        replaceBytes(277, 283, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of referRecordType.
	 * @return the value of referRecordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferRecordType
     */
    public Long getReferRecordType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(283, 285)));
    }
    	
    /**
     * Set the value of referRecordType.
	 * @param value the new value of referRecordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferRecordType
     */
    public void setReferRecordType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("referRecordType", 2, 0, value);
        replaceBytes(283, 285, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of referRecordTypeR.
	 * @return the value of referRecordTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferRecordTypeR
     */
    public String getReferRecordTypeR()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(283, 285)).trim();
    }
    	
    /**
     * Set the value of referRecordTypeR.
	 * @param value the new value of referRecordTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferRecordTypeR
     */
    public void setReferRecordTypeR(String value)
        throws CopyObjectException
    {
        validateString("referRecordTypeR", 2, value);
        replaceBytes(283, 285, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of referAddressType.
	 * @return the value of referAddressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferAddressType
     */
    public Long getReferAddressType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(285, 287)));
    }
    	
    /**
     * Set the value of referAddressType.
	 * @param value the new value of referAddressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferAddressType
     */
    public void setReferAddressType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("referAddressType", 2, 0, value);
        replaceBytes(285, 287, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of referAddressTypeR.
	 * @return the value of referAddressTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferAddressTypeR
     */
    public String getReferAddressTypeR()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(285, 287)).trim();
    }
    	
    /**
     * Set the value of referAddressTypeR.
	 * @param value the new value of referAddressTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferAddressTypeR
     */
    public void setReferAddressTypeR(String value)
        throws CopyObjectException
    {
        validateString("referAddressTypeR", 2, value);
        replaceBytes(285, 287, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(287, 313)).trim();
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
        replaceBytes(287, 313, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of invalidAddInd.
	 * @return the value of invalidAddInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInvalidAddInd
     */
    public String getInvalidAddInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(313, 314)).trim();
    }
    	
    /**
     * Set the value of invalidAddInd.
	 * @param value the new value of invalidAddInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInvalidAddInd
     */
    public void setInvalidAddInd(String value)
        throws CopyObjectException
    {
        validateString("invalidAddInd", 1, value);
        replaceBytes(313, 314, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of physicalReferInd.
	 * @return the value of physicalReferInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPhysicalReferInd
     */
    public String getPhysicalReferInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(314, 315)).trim();
    }
    	
    /**
     * Set the value of physicalReferInd.
	 * @param value the new value of physicalReferInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPhysicalReferInd
     */
    public void setPhysicalReferInd(String value)
        throws CopyObjectException
    {
        validateString("physicalReferInd", 1, value);
        replaceBytes(314, 315, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiAddressLine1Ind.
	 * @return the value of amiAddressLine1Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiAddressLine1Ind
     */
    public String getAmiAddressLine1Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(315, 316)).trim();
    }
    	
    /**
     * Set the value of amiAddressLine1Ind.
	 * @param value the new value of amiAddressLine1Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiAddressLine1Ind
     */
    public void setAmiAddressLine1Ind(String value)
        throws CopyObjectException
    {
        validateString("amiAddressLine1Ind", 1, value);
        replaceBytes(315, 316, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiAddressLine2Ind.
	 * @return the value of amiAddressLine2Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiAddressLine2Ind
     */
    public String getAmiAddressLine2Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(316, 317)).trim();
    }
    	
    /**
     * Set the value of amiAddressLine2Ind.
	 * @param value the new value of amiAddressLine2Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiAddressLine2Ind
     */
    public void setAmiAddressLine2Ind(String value)
        throws CopyObjectException
    {
        validateString("amiAddressLine2Ind", 1, value);
        replaceBytes(316, 317, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiAddressLine3Ind.
	 * @return the value of amiAddressLine3Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiAddressLine3Ind
     */
    public String getAmiAddressLine3Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(317, 318)).trim();
    }
    	
    /**
     * Set the value of amiAddressLine3Ind.
	 * @param value the new value of amiAddressLine3Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiAddressLine3Ind
     */
    public void setAmiAddressLine3Ind(String value)
        throws CopyObjectException
    {
        validateString("amiAddressLine3Ind", 1, value);
        replaceBytes(317, 318, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiAddressLine4Ind.
	 * @return the value of amiAddressLine4Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiAddressLine4Ind
     */
    public String getAmiAddressLine4Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(318, 319)).trim();
    }
    	
    /**
     * Set the value of amiAddressLine4Ind.
	 * @param value the new value of amiAddressLine4Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiAddressLine4Ind
     */
    public void setAmiAddressLine4Ind(String value)
        throws CopyObjectException
    {
        validateString("amiAddressLine4Ind", 1, value);
        replaceBytes(318, 319, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of cityInd.
	 * @return the value of cityInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCityInd
     */
    public String getCityInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(319, 320)).trim();
    }
    	
    /**
     * Set the value of cityInd.
	 * @param value the new value of cityInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCityInd
     */
    public void setCityInd(String value)
        throws CopyObjectException
    {
        validateString("cityInd", 1, value);
        replaceBytes(319, 320, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of stateInd.
	 * @return the value of stateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateInd
     */
    public String getStateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(320, 321)).trim();
    }
    	
    /**
     * Set the value of stateInd.
	 * @param value the new value of stateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStateInd
     */
    public void setStateInd(String value)
        throws CopyObjectException
    {
        validateString("stateInd", 1, value);
        replaceBytes(320, 321, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of zipCodeInd.
	 * @return the value of zipCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipCodeInd
     */
    public String getZipCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(321, 322)).trim();
    }
    	
    /**
     * Set the value of zipCodeInd.
	 * @param value the new value of zipCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipCodeInd
     */
    public void setZipCodeInd(String value)
        throws CopyObjectException
    {
        validateString("zipCodeInd", 1, value);
        replaceBytes(321, 322, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of countryInd.
	 * @return the value of countryInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountryInd
     */
    public String getCountryInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(322, 323)).trim();
    }
    	
    /**
     * Set the value of countryInd.
	 * @param value the new value of countryInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountryInd
     */
    public void setCountryInd(String value)
        throws CopyObjectException
    {
        validateString("countryInd", 1, value);
        replaceBytes(322, 323, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refAddressIdInd.
	 * @return the value of refAddressIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefAddressIdInd
     */
    public String getRefAddressIdInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(323, 324)).trim();
    }
    	
    /**
     * Set the value of refAddressIdInd.
	 * @param value the new value of refAddressIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefAddressIdInd
     */
    public void setRefAddressIdInd(String value)
        throws CopyObjectException
    {
        validateString("refAddressIdInd", 1, value);
        replaceBytes(323, 324, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refRecordTypeInd.
	 * @return the value of refRecordTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefRecordTypeInd
     */
    public String getRefRecordTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(324, 325)).trim();
    }
    	
    /**
     * Set the value of refRecordTypeInd.
	 * @param value the new value of refRecordTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefRecordTypeInd
     */
    public void setRefRecordTypeInd(String value)
        throws CopyObjectException
    {
        validateString("refRecordTypeInd", 1, value);
        replaceBytes(324, 325, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refAddressTypeInd.
	 * @return the value of refAddressTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefAddressTypeInd
     */
    public String getRefAddressTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(325, 326)).trim();
    }
    	
    /**
     * Set the value of refAddressTypeInd.
	 * @param value the new value of refAddressTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefAddressTypeInd
     */
    public void setRefAddressTypeInd(String value)
        throws CopyObjectException
    {
        validateString("refAddressTypeInd", 1, value);
        replaceBytes(325, 326, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of invalidAmiAddInd.
	 * @return the value of invalidAmiAddInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInvalidAmiAddInd
     */
    public String getInvalidAmiAddInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(326, 327)).trim();
    }
    	
    /**
     * Set the value of invalidAmiAddInd.
	 * @param value the new value of invalidAmiAddInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInvalidAmiAddInd
     */
    public void setInvalidAmiAddInd(String value)
        throws CopyObjectException
    {
        validateString("invalidAmiAddInd", 1, value);
        replaceBytes(326, 327, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of cmpNameInd.
	 * @return the value of cmpNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCmpNameInd
     */
    public String getCmpNameInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(327, 328)).trim();
    }
    	
    /**
     * Set the value of cmpNameInd.
	 * @param value the new value of cmpNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCmpNameInd
     */
    public void setCmpNameInd(String value)
        throws CopyObjectException
    {
        validateString("cmpNameInd", 1, value);
        replaceBytes(327, 328, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of cascadeInd.
	 * @return the value of cascadeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCascadeInd
     */
    public String getCascadeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(328, 329)).trim();
    }
    	
    /**
     * Set the value of cascadeInd.
	 * @param value the new value of cascadeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCascadeInd
     */
    public void setCascadeInd(String value)
        throws CopyObjectException
    {
        validateString("cascadeInd", 1, value);
        replaceBytes(328, 329, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of compNameInd.
	 * @return the value of compNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompNameInd
     */
    public String getCompNameInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(329, 330)).trim();
    }
    	
    /**
     * Set the value of compNameInd.
	 * @param value the new value of compNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompNameInd
     */
    public void setCompNameInd(String value)
        throws CopyObjectException
    {
        validateString("compNameInd", 1, value);
        replaceBytes(329, 330, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of addressLine1Ind.
	 * @return the value of addressLine1Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine1Ind
     */
    public String getAddressLine1Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(330, 331)).trim();
    }
    	
    /**
     * Set the value of addressLine1Ind.
	 * @param value the new value of addressLine1Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine1Ind
     */
    public void setAddressLine1Ind(String value)
        throws CopyObjectException
    {
        validateString("addressLine1Ind", 1, value);
        replaceBytes(330, 331, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of addressLine2Ind.
	 * @return the value of addressLine2Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine2Ind
     */
    public String getAddressLine2Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(331, 332)).trim();
    }
    	
    /**
     * Set the value of addressLine2Ind.
	 * @param value the new value of addressLine2Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine2Ind
     */
    public void setAddressLine2Ind(String value)
        throws CopyObjectException
    {
        validateString("addressLine2Ind", 1, value);
        replaceBytes(331, 332, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of addressLine3Ind.
	 * @return the value of addressLine3Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine3Ind
     */
    public String getAddressLine3Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(332, 333)).trim();
    }
    	
    /**
     * Set the value of addressLine3Ind.
	 * @param value the new value of addressLine3Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine3Ind
     */
    public void setAddressLine3Ind(String value)
        throws CopyObjectException
    {
        validateString("addressLine3Ind", 1, value);
        replaceBytes(332, 333, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of addressLine4Ind.
	 * @return the value of addressLine4Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine4Ind
     */
    public String getAddressLine4Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(333, 334)).trim();
    }
    	
    /**
     * Set the value of addressLine4Ind.
	 * @param value the new value of addressLine4Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine4Ind
     */
    public void setAddressLine4Ind(String value)
        throws CopyObjectException
    {
        validateString("addressLine4Ind", 1, value);
        replaceBytes(333, 334, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of zipPostalCodeInd.
	 * @return the value of zipPostalCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipPostalCodeInd
     */
    public String getZipPostalCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(334, 335)).trim();
    }
    	
    /**
     * Set the value of zipPostalCodeInd.
	 * @param value the new value of zipPostalCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipPostalCodeInd
     */
    public void setZipPostalCodeInd(String value)
        throws CopyObjectException
    {
        validateString("zipPostalCodeInd", 1, value);
        replaceBytes(334, 335, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of cityCodeInd.
	 * @return the value of cityCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCityCodeInd
     */
    public String getCityCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(335, 336)).trim();
    }
    	
    /**
     * Set the value of cityCodeInd.
	 * @param value the new value of cityCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCityCodeInd
     */
    public void setCityCodeInd(String value)
        throws CopyObjectException
    {
        validateString("cityCodeInd", 1, value);
        replaceBytes(335, 336, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of stateCodeInd.
	 * @return the value of stateCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCodeInd
     */
    public String getStateCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(336, 337)).trim();
    }
    	
    /**
     * Set the value of stateCodeInd.
	 * @param value the new value of stateCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStateCodeInd
     */
    public void setStateCodeInd(String value)
        throws CopyObjectException
    {
        validateString("stateCodeInd", 1, value);
        replaceBytes(336, 337, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of doNotMailInd.
	 * @return the value of doNotMailInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDoNotMailInd
     */
    public String getDoNotMailInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(337, 338)).trim();
    }
    	
    /**
     * Set the value of doNotMailInd.
	 * @param value the new value of doNotMailInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDoNotMailInd
     */
    public void setDoNotMailInd(String value)
        throws CopyObjectException
    {
        validateString("doNotMailInd", 1, value);
        replaceBytes(337, 338, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get List supporting addressDetailUpdateAgentData occurs.
	 * @return the list supporting addressDetailUpdateAgentData occurs.
	 */
    public List<AddressDetailUpdateAgentData> getAddressDetailUpdateAgentData() {
        return addressDetailUpdateAgentData;
    }
    
    /**
     * Create an new instance of AddressDetailUpdateAgentDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AddressDetailUpdateAgentData createAddressDetailUpdateAgentData() 
        throws CopyObjectException
    {
        AddressDetailUpdateAgentDataCopyObject obj = new AddressDetailUpdateAgentDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AddressDetailUpdateAgentDataCopyObject from List supporting addressDetailUpdateAgentData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAddressDetailUpdateAgentData(AddressDetailUpdateAgentData value) {
        return addressDetailUpdateAgentData.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getAddressDetailUpdateAgentData(), e);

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
        addDetail(prefix, "AddressId", detailList);
        addDetail(prefix, "RecordType", detailList);
        addDetail(prefix, "AddressType", detailList);
        addDetail(prefix, "CompName", detailList);
        addDetail(prefix, "AddressLine1", detailList);
        addDetail(prefix, "AddressLine2", detailList);
        addDetail(prefix, "AddressLine3", detailList);
        addDetail(prefix, "AddressLine4", detailList);
        addDetail(prefix, "AddressLine5", detailList);
        addDetail(prefix, "ZipPostalCode", detailList);
        addDetail(prefix, "CountryCode", detailList);
        addDetail(prefix, "DoNotMail", detailList);
        addDetail(prefix, "PhysicalRefer", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "LastChgOperator", detailList);
        addDetail(prefix, "LastChgDate", detailList);
        addDetail(prefix, "ReferCompCode", detailList);
        addDetail(prefix, "ReferAddressId", detailList);
        addDetail(prefix, "ReferRecordType", detailList);
        addDetail(prefix, "ReferAddressType", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "InvalidAddInd", detailList);
        addDetail(prefix, "PhysicalReferInd", detailList);
        addDetail(prefix, "AmiAddressLine1Ind", detailList);
        addDetail(prefix, "AmiAddressLine2Ind", detailList);
        addDetail(prefix, "AmiAddressLine3Ind", detailList);
        addDetail(prefix, "AmiAddressLine4Ind", detailList);
        addDetail(prefix, "CityInd", detailList);
        addDetail(prefix, "StateInd", detailList);
        addDetail(prefix, "ZipCodeInd", detailList);
        addDetail(prefix, "CountryInd", detailList);
        addDetail(prefix, "RefAddressIdInd", detailList);
        addDetail(prefix, "RefRecordTypeInd", detailList);
        addDetail(prefix, "RefAddressTypeInd", detailList);
        addDetail(prefix, "InvalidAmiAddInd", detailList);
        addDetail(prefix, "CmpNameInd", detailList);
        addDetail(prefix, "CascadeInd", detailList);
        addDetail(prefix, "CompNameInd", detailList);
        addDetail(prefix, "AddressLine1Ind", detailList);
        addDetail(prefix, "AddressLine2Ind", detailList);
        addDetail(prefix, "AddressLine3Ind", detailList);
        addDetail(prefix, "AddressLine4Ind", detailList);
        addDetail(prefix, "ZipPostalCodeInd", detailList);
        addDetail(prefix, "CityCodeInd", detailList);
        addDetail(prefix, "StateCodeInd", detailList);
        addDetail(prefix, "DoNotMailInd", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AddressDetailUpdateAgentData", getAddressDetailUpdateAgentData()));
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
        builder.append("AddressId", getAddressId());
        builder.append("AddrSpace", getAddrSpace());
        builder.append("TestAddrAgency", getTestAddrAgency());
        builder.append("RecordType", getRecordType());
        builder.append("AddressType", getAddressType());
        builder.append("AddressTypeR", getAddressTypeR());
        builder.append("CompName", getCompName());
        builder.append("AddressLine1", getAddressLine1());
        builder.append("AddressLine2", getAddressLine2());
        builder.append("AddressLine3", getAddressLine3());
        builder.append("AddressLine4", getAddressLine4());
        builder.append("AddressLine5", getAddressLine5());
        builder.append("CityCode", getCityCode());
        builder.append("StateCode", getStateCode());
        builder.append("ZipPostalCode", getZipPostalCode());
        builder.append("ZipCodeSegment1", getZipCodeSegment1());
        builder.append("ZipCodeSegment2", getZipCodeSegment2());
        builder.append("ZipCodeSegment3", getZipCodeSegment3());
        builder.append("CountryCode", getCountryCode());
        builder.append("DoNotMail", getDoNotMail());
        builder.append("PhysicalRefer", getPhysicalRefer());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("LastChgOperator", getLastChgOperator());
        builder.append("LastChgDate", getLastChgDate());
        builder.append("ReferCompCode", getReferCompCode());
        builder.append("ReferAddressId", getReferAddressId());
        builder.append("RefAddrSpace", getRefAddrSpace());
        builder.append("RefAddrAgency", getRefAddrAgency());
        builder.append("ReferRecordType", getReferRecordType());
        builder.append("ReferRecordTypeR", getReferRecordTypeR());
        builder.append("ReferAddressType", getReferAddressType());
        builder.append("ReferAddressTypeR", getReferAddressTypeR());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("InvalidAddInd", getInvalidAddInd());
        builder.append("PhysicalReferInd", getPhysicalReferInd());
        builder.append("AmiAddressLine1Ind", getAmiAddressLine1Ind());
        builder.append("AmiAddressLine2Ind", getAmiAddressLine2Ind());
        builder.append("AmiAddressLine3Ind", getAmiAddressLine3Ind());
        builder.append("AmiAddressLine4Ind", getAmiAddressLine4Ind());
        builder.append("CityInd", getCityInd());
        builder.append("StateInd", getStateInd());
        builder.append("ZipCodeInd", getZipCodeInd());
        builder.append("CountryInd", getCountryInd());
        builder.append("RefAddressIdInd", getRefAddressIdInd());
        builder.append("RefRecordTypeInd", getRefRecordTypeInd());
        builder.append("RefAddressTypeInd", getRefAddressTypeInd());
        builder.append("InvalidAmiAddInd", getInvalidAmiAddInd());
        builder.append("CmpNameInd", getCmpNameInd());
        builder.append("CascadeInd", getCascadeInd());
        builder.append("CompNameInd", getCompNameInd());
        builder.append("AddressLine1Ind", getAddressLine1Ind());
        builder.append("AddressLine2Ind", getAddressLine2Ind());
        builder.append("AddressLine3Ind", getAddressLine3Ind());
        builder.append("AddressLine4Ind", getAddressLine4Ind());
        builder.append("ZipPostalCodeInd", getZipPostalCodeInd());
        builder.append("CityCodeInd", getCityCodeInd());
        builder.append("StateCodeInd", getStateCodeInd());
        builder.append("DoNotMailInd", getDoNotMailInd());
        builder.append("AddressDetailUpdateAgentData", getAddressDetailUpdateAgentData());
        return builder.toString();
	}
}
