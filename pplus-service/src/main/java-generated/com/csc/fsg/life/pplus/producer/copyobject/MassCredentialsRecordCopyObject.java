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

import com.csc.fsg.life.pplus.producer.bo.MassCredentialsRecord;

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
 *  Copy Object class that represents copybook CXGMOMCR.
 */
public class MassCredentialsRecordCopyObject
    extends CopyObject 
    implements MassCredentialsRecord 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default MassCredentialsRecordCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public MassCredentialsRecordCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[265];
        setTaxNumber("");
        setOldCompanyCode("");
        setOldAgentId("");
        setNewCompanyCode("");
        setNewAgentId("");
        setEffDate(null);
        setAgencyNum("");
        setRegionCode("");
        setAddressLine1("");
        setAddressLine2("");
        setAddressLine3("");
        setAddressLine4("");
        setAddressLine5("");
        setZipPostalCode("");
        setCountryCode("");
        setTerminateOldAg("");
        setRevertTo("");
        setRevAgentId("");
        setRevAgentProf("");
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
	 * Create a MassCredentialsRecordCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public MassCredentialsRecordCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 265)
            throw new CopyObjectException("Invalid length for MassCredentialsRecord copybook, length must be less than 265 but length is " + copybookData.length);
               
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
		return "CXGMOMCR";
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
     * Get the value of taxNumber.
	 * @return the value of taxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxNumber
     */
    public String getTaxNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(0, 15)).trim();
    }
    	
    /**
     * Set the value of taxNumber.
	 * @param value the new value of taxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxNumber
     */
    public void setTaxNumber(String value)
        throws CopyObjectException
    {
        validateString("taxNumber", 15, value);
        replaceBytes(0, 15, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of oldCompanyCode.
	 * @return the value of oldCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldCompanyCode
     */
    public String getOldCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(15, 18)).trim();
    }
    	
    /**
     * Set the value of oldCompanyCode.
	 * @param value the new value of oldCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldCompanyCode
     */
    public void setOldCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("oldCompanyCode", 3, value);
        replaceBytes(15, 18, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldAgentId.
	 * @return the value of oldAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentId
     */
    public String getOldAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(18, 28)).trim();
    }
    	
    /**
     * Set the value of oldAgentId.
	 * @param value the new value of oldAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentId
     */
    public void setOldAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("oldAgentId", 10, value);
        replaceBytes(18, 28, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of newCompanyCode.
	 * @return the value of newCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewCompanyCode
     */
    public String getNewCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(28, 31)).trim();
    }
    	
    /**
     * Set the value of newCompanyCode.
	 * @param value the new value of newCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewCompanyCode
     */
    public void setNewCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("newCompanyCode", 3, value);
        replaceBytes(28, 31, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of newAgentId.
	 * @return the value of newAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentId
     */
    public String getNewAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(31, 41)).trim();
    }
    	
    /**
     * Set the value of newAgentId.
	 * @param value the new value of newAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentId
     */
    public void setNewAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("newAgentId", 10, value);
        replaceBytes(31, 41, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of effDate.
	 * @return the value of effDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffDate
     */
    public Date getEffDate()
    {
        return getDate(41, 49);
    }
    	
    /**
     * Set the value of effDate.
	 * @param value the new value of effDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEffDate
     */
    public void setEffDate(Date value)
        throws CopyObjectException
    {
        setDate("effDate", 41, 49, value);
    }
    
    /**
     * Get the value of agencyNum.
	 * @return the value of agencyNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyNum
     */
    public String getAgencyNum()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(49, 55)).trim();
    }
    	
    /**
     * Set the value of agencyNum.
	 * @param value the new value of agencyNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyNum
     */
    public void setAgencyNum(String value)
        throws CopyObjectException
    {
        validateString("agencyNum", 6, value);
        replaceBytes(49, 55, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of regionCode.
	 * @return the value of regionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRegionCode
     */
    public String getRegionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(55, 57)).trim();
    }
    	
    /**
     * Set the value of regionCode.
	 * @param value the new value of regionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRegionCode
     */
    public void setRegionCode(String value)
        throws CopyObjectException
    {
        validateString("regionCode", 2, value);
        replaceBytes(55, 57, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of addressLine1.
	 * @return the value of addressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine1
     */
    public String getAddressLine1()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(57, 92)).trim();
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
        replaceBytes(57, 92, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine2.
	 * @return the value of addressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine2
     */
    public String getAddressLine2()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(92, 127)).trim();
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
        replaceBytes(92, 127, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine3.
	 * @return the value of addressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine3
     */
    public String getAddressLine3()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(127, 162)).trim();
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
        replaceBytes(127, 162, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine4.
	 * @return the value of addressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine4
     */
    public String getAddressLine4()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(162, 197)).trim();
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
        replaceBytes(162, 197, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine5.
	 * @return the value of addressLine5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine5
     */
    public String getAddressLine5()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(197, 232)).trim();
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
        replaceBytes(197, 232, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of cityCode.
	 * @return the value of cityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCityCode
     */
    public String getCityCode()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(197, 227)).trim();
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
        replaceBytes(197, 227, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(227, 230)).trim();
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
        replaceBytes(227, 230, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of zipPostalCode.
	 * @return the value of zipPostalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipPostalCode
     */
    public String getZipPostalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(232, 247)).trim();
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
        replaceBytes(232, 247, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of zipPrefix.
	 * @return the value of zipPrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipPrefix
     */
    public String getZipPrefix()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(232, 237)).trim();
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
        replaceBytes(232, 237, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of zipSuffix.
	 * @return the value of zipSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipSuffix
     */
    public String getZipSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(237, 241)).trim();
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
        replaceBytes(237, 241, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of countryCode.
	 * @return the value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountryCode
     */
    public String getCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(247, 249)).trim();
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
        replaceBytes(247, 249, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of terminateOldAg.
	 * @return the value of terminateOldAg.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminateOldAg
     */
    public String getTerminateOldAg()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(249, 250)).trim();
    }
    	
    /**
     * Set the value of terminateOldAg.
	 * @param value the new value of terminateOldAg.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminateOldAg
     */
    public void setTerminateOldAg(String value)
        throws CopyObjectException
    {
        validateString("terminateOldAg", 1, value);
        replaceBytes(249, 250, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of revertTo.
	 * @return the value of revertTo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertTo
     */
    public String getRevertTo()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(250, 252)).trim();
    }
    	
    /**
     * Set the value of revertTo.
	 * @param value the new value of revertTo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevertTo
     */
    public void setRevertTo(String value)
        throws CopyObjectException
    {
        validateString("revertTo", 2, value);
        replaceBytes(250, 252, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of revAgentId.
	 * @return the value of revAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevAgentId
     */
    public String getRevAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(252, 262)).trim();
    }
    	
    /**
     * Set the value of revAgentId.
	 * @param value the new value of revAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevAgentId
     */
    public void setRevAgentId(String value)
        throws CopyObjectException
    {
        validateString("revAgentId", 10, value);
        replaceBytes(252, 262, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of revAgentProf.
	 * @return the value of revAgentProf.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevAgentProf
     */
    public String getRevAgentProf()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(262, 265)).trim();
    }
    	
    /**
     * Set the value of revAgentProf.
	 * @param value the new value of revAgentProf.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevAgentProf
     */
    public void setRevAgentProf(String value)
        throws CopyObjectException
    {
        validateString("revAgentProf", 3, value);
        replaceBytes(262, 265, convertToHost(Converter.ALPHANUM, 3, 0, value));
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
        addDetail(prefix, "TaxNumber", detailList);
        addDetail(prefix, "OldCompanyCode", detailList);
        addDetail(prefix, "OldAgentId", detailList);
        addDetail(prefix, "NewCompanyCode", detailList);
        addDetail(prefix, "NewAgentId", detailList);
        addDetail(prefix, "EffDate", detailList);
        addDetail(prefix, "AgencyNum", detailList);
        addDetail(prefix, "RegionCode", detailList);
        addDetail(prefix, "AddressLine1", detailList);
        addDetail(prefix, "AddressLine2", detailList);
        addDetail(prefix, "AddressLine3", detailList);
        addDetail(prefix, "AddressLine4", detailList);
        addDetail(prefix, "AddressLine5", detailList);
        addDetail(prefix, "ZipPostalCode", detailList);
        addDetail(prefix, "CountryCode", detailList);
        addDetail(prefix, "TerminateOldAg", detailList);
        addDetail(prefix, "RevertTo", detailList);
        addDetail(prefix, "RevAgentId", detailList);
        addDetail(prefix, "RevAgentProf", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("TaxNumber", getTaxNumber());
        builder.append("OldCompanyCode", getOldCompanyCode());
        builder.append("OldAgentId", getOldAgentId());
        builder.append("NewCompanyCode", getNewCompanyCode());
        builder.append("NewAgentId", getNewAgentId());
        builder.append("EffDate", getEffDate());
        builder.append("AgencyNum", getAgencyNum());
        builder.append("RegionCode", getRegionCode());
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
        builder.append("TerminateOldAg", getTerminateOldAg());
        builder.append("RevertTo", getRevertTo());
        builder.append("RevAgentId", getRevAgentId());
        builder.append("RevAgentProf", getRevAgentProf());
        return builder.toString();
	}
}
