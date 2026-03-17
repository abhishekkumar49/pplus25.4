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
 * Interface for AddressMainAgentAddress object.
 */
public interface AddressMainAgentAddress
	extends UserContextAware  

{
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressId.
     * @return the value of addressId.
	 * @see #setAddressId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getAddressId();
    	
    /**
     * Set the value of addressId.
	 * @param value the new value of addressId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressId
     */
    public void setAddressId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile.
     * @return the value of agentProfile.
	 * @see #setAgentProfile
     */
    @MetaData (size=3, scale=0, offset=13, required=false)
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of recordType.
     * @return the value of recordType.
	 * @see #setRecordType
     */
    @MetaData (size=2, scale=0, offset=16, required=false)
    public Long getRecordType();
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRecordType
     */
    public void setRecordType(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of addressType.
     * @return the value of addressType.
	 * @see #setAddressType
     */
    @MetaData (size=2, scale=0, offset=18, required=false)
    public Long getAddressType();
    	
    /**
     * Set the value of addressType.
	 * @param value the new value of addressType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressType
     */
    public void setAddressType(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of addressTypeR.
     * @return the value of addressTypeR.
	 * @see #setAddressTypeR
     */
    @MetaData (size=2, scale=0, offset=18, required=false, avref="AddressType")
    public String getAddressTypeR();
    	
    /**
     * Set the value of addressTypeR.
	 * @param value the new value of addressTypeR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressTypeR
     */
    public void setAddressTypeR(String value) throws BusinessObjectException;
    
    /**
     * Get the value of physicalRefInd.
     * @return the value of physicalRefInd.
	 * @see #setPhysicalRefInd
     */
    @MetaData (size=1, scale=0, offset=20, required=false)
    public String getPhysicalRefInd();
    	
    /**
     * Set the value of physicalRefInd.
	 * @param value the new value of physicalRefInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPhysicalRefInd
     */
    public void setPhysicalRefInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of compName.
     * @return the value of compName.
	 * @see #setCompName
     */
    @MetaData (size=35, scale=0, offset=21, required=false)
    public String getCompName();
    	
    /**
     * Set the value of compName.
	 * @param value the new value of compName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompName
     */
    public void setCompName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine1.
     * @return the value of addressLine1.
	 * @see #setAddressLine1
     */
    @MetaData (size=35, scale=0, offset=56, required=false)
    public String getAddressLine1();
    	
    /**
     * Set the value of addressLine1.
	 * @param value the new value of addressLine1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine1
     */
    public void setAddressLine1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine2.
     * @return the value of addressLine2.
	 * @see #setAddressLine2
     */
    @MetaData (size=35, scale=0, offset=91, required=false)
    public String getAddressLine2();
    	
    /**
     * Set the value of addressLine2.
	 * @param value the new value of addressLine2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine2
     */
    public void setAddressLine2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine3.
     * @return the value of addressLine3.
	 * @see #setAddressLine3
     */
    @MetaData (size=35, scale=0, offset=126, required=false)
    public String getAddressLine3();
    	
    /**
     * Set the value of addressLine3.
	 * @param value the new value of addressLine3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine3
     */
    public void setAddressLine3(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine4.
     * @return the value of addressLine4.
	 * @see #setAddressLine4
     */
    @MetaData (size=35, scale=0, offset=161, required=false)
    public String getAddressLine4();
    	
    /**
     * Set the value of addressLine4.
	 * @param value the new value of addressLine4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine4
     */
    public void setAddressLine4(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cityCode.
     * @return the value of cityCode.
	 * @see #setCityCode
     */
    @MetaData (size=30, scale=0, offset=196, required=false)
    public String getCityCode();
    	
    /**
     * Set the value of cityCode.
	 * @param value the new value of cityCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCityCode
     */
    public void setCityCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateCode.
     * @return the value of stateCode.
	 * @see #setStateCode
     */
    @MetaData (size=3, scale=0, offset=226, required=false)
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipPrefix.
     * @return the value of zipPrefix.
	 * @see #setZipPrefix
     */
    @MetaData (size=5, scale=0, offset=231, required=false)
    public String getZipPrefix();
    	
    /**
     * Set the value of zipPrefix.
	 * @param value the new value of zipPrefix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipPrefix
     */
    public void setZipPrefix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipSuffix.
     * @return the value of zipSuffix.
	 * @see #setZipSuffix
     */
    @MetaData (size=4, scale=0, offset=236, required=false)
    public String getZipSuffix();
    	
    /**
     * Set the value of zipSuffix.
	 * @param value the new value of zipSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipSuffix
     */
    public void setZipSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countryCode.
     * @return the value of countryCode.
	 * @see #setCountryCode
     */
    @MetaData (size=2, scale=0, offset=246, required=false)
    public String getCountryCode();
    	
    /**
     * Set the value of countryCode.
	 * @param value the new value of countryCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountryCode
     */
    public void setCountryCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of doNotMail.
     * @return the value of doNotMail.
	 * @see #setDoNotMail
     */
    @MetaData (size=1, scale=0, offset=248, required=false)
    public String getDoNotMail();
    	
    /**
     * Set the value of doNotMail.
	 * @param value the new value of doNotMail.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDoNotMail
     */
    public void setDoNotMail(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=249, required=false)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChgOperator.
     * @return the value of lastChgOperator.
	 * @see #setLastChgOperator
     */
    @MetaData (size=8, scale=0, offset=257, required=false)
    public String getLastChgOperator();
    	
    /**
     * Set the value of lastChgOperator.
	 * @param value the new value of lastChgOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChgOperator
     */
    public void setLastChgOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeDate.
     * @return the value of lastChangeDate.
	 * @see #setLastChangeDate
     */
    @MetaData (size=8, scale=0, offset=265, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of referAddressId.
     * @return the value of referAddressId.
	 * @see #setReferAddressId
     */
    @MetaData (size=10, scale=0, offset=273, required=false)
    public String getReferAddressId();
    	
    /**
     * Set the value of referAddressId.
	 * @param value the new value of referAddressId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferAddressId
     */
    public void setReferAddressId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of referRecordType.
     * @return the value of referRecordType.
	 * @see #setReferRecordType
     */
    @MetaData (size=2, scale=0, offset=283, required=false)
    public Long getReferRecordType();
    	
    /**
     * Set the value of referRecordType.
	 * @param value the new value of referRecordType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferRecordType
     */
    public void setReferRecordType(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of referRecordTypeR.
     * @return the value of referRecordTypeR.
	 * @see #setReferRecordTypeR
     */
    @MetaData (size=2, scale=0, offset=283, required=false, avref="AddressRecordType")
    public String getReferRecordTypeR();
    	
    /**
     * Set the value of referRecordTypeR.
	 * @param value the new value of referRecordTypeR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferRecordTypeR
     */
    public void setReferRecordTypeR(String value) throws BusinessObjectException;
    
    /**
     * Get the value of referAddressType.
     * @return the value of referAddressType.
	 * @see #setReferAddressType
     */
    @MetaData (size=2, scale=0, offset=285, required=false)
    public Long getReferAddressType();
    	
    /**
     * Set the value of referAddressType.
	 * @param value the new value of referAddressType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferAddressType
     */
    public void setReferAddressType(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of referAddressTypeR.
     * @return the value of referAddressTypeR.
	 * @see #setReferAddressTypeR
     */
    @MetaData (size=2, scale=0, offset=285, required=false, avref="AddressType")
    public String getReferAddressTypeR();
    	
    /**
     * Set the value of referAddressTypeR.
	 * @param value the new value of referAddressTypeR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferAddressTypeR
     */
    public void setReferAddressTypeR(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=287, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of invalidAddInd.
     * @return the value of invalidAddInd.
	 * @see #setInvalidAddInd
     */
    @MetaData (size=1, scale=0, offset=313, required=false)
    public String getInvalidAddInd();
    	
    /**
     * Set the value of invalidAddInd.
	 * @param value the new value of invalidAddInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInvalidAddInd
     */
    public void setInvalidAddInd(String value) throws BusinessObjectException;
}
