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
 * Interface for AddressDetailUpdate object.
 */
public interface AddressDetailUpdate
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
     * Get the value of addrSpace.
     * @return the value of addrSpace.
	 * @see #setAddrSpace
     */
    @MetaData (size=4, scale=0, offset=3, required=false)
    public String getAddrSpace();
    	
    /**
     * Set the value of addrSpace.
	 * @param value the new value of addrSpace.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddrSpace
     */
    public void setAddrSpace(String value) throws BusinessObjectException;
    
    /**
     * Get the value of testAddrAgency.
     * @return the value of testAddrAgency.
	 * @see #setTestAddrAgency
     */
    @MetaData (size=6, scale=0, offset=7, required=false)
    public String getTestAddrAgency();
    	
    /**
     * Set the value of testAddrAgency.
	 * @param value the new value of testAddrAgency.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTestAddrAgency
     */
    public void setTestAddrAgency(String value) throws BusinessObjectException;
    
    /**
     * Get the value of recordType.
     * @return the value of recordType.
	 * @see #setRecordType
     */
    @MetaData (size=2, scale=0, offset=13, required=false)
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
    @MetaData (size=2, scale=0, offset=15, required=false)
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
    @MetaData (size=2, scale=0, offset=15, required=false)
    public String getAddressTypeR();
    	
    /**
     * Set the value of addressTypeR.
	 * @param value the new value of addressTypeR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressTypeR
     */
    public void setAddressTypeR(String value) throws BusinessObjectException;
    
    /**
     * Get the value of compName.
     * @return the value of compName.
	 * @see #setCompName
     */
    @MetaData (size=35, scale=0, offset=17, required=false)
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
    @MetaData (size=35, scale=0, offset=52, required=false)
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
    @MetaData (size=35, scale=0, offset=87, required=false)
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
    @MetaData (size=35, scale=0, offset=122, required=false)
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
    @MetaData (size=35, scale=0, offset=157, required=false)
    public String getAddressLine4();
    	
    /**
     * Set the value of addressLine4.
	 * @param value the new value of addressLine4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine4
     */
    public void setAddressLine4(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine5.
     * @return the value of addressLine5.
	 * @see #setAddressLine5
     */
    @MetaData (size=35, scale=0, offset=192, required=false)
    public String getAddressLine5();
    	
    /**
     * Set the value of addressLine5.
	 * @param value the new value of addressLine5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine5
     */
    public void setAddressLine5(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cityCode.
     * @return the value of cityCode.
	 * @see #setCityCode
     */
    @MetaData (size=30, scale=0, offset=192, required=false)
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
    @MetaData (size=3, scale=0, offset=222, required=false)
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipPostalCode.
     * @return the value of zipPostalCode.
	 * @see #setZipPostalCode
     */
    @MetaData (size=15, scale=0, offset=227, required=false)
    public String getZipPostalCode();
    	
    /**
     * Set the value of zipPostalCode.
	 * @param value the new value of zipPostalCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipPostalCode
     */
    public void setZipPostalCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipCodeSegment1.
     * @return the value of zipCodeSegment1.
	 * @see #setZipCodeSegment1
     */
    @MetaData (size=2, scale=0, offset=227, required=false)
    public String getZipCodeSegment1();
    	
    /**
     * Set the value of zipCodeSegment1.
	 * @param value the new value of zipCodeSegment1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipCodeSegment1
     */
    public void setZipCodeSegment1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipCodeSegment2.
     * @return the value of zipCodeSegment2.
	 * @see #setZipCodeSegment2
     */
    @MetaData (size=7, scale=0, offset=229, required=false)
    public String getZipCodeSegment2();
    	
    /**
     * Set the value of zipCodeSegment2.
	 * @param value the new value of zipCodeSegment2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipCodeSegment2
     */
    public void setZipCodeSegment2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipCodeSegment3.
     * @return the value of zipCodeSegment3.
	 * @see #setZipCodeSegment3
     */
    @MetaData (size=6, scale=0, offset=236, required=false)
    public String getZipCodeSegment3();
    	
    /**
     * Set the value of zipCodeSegment3.
	 * @param value the new value of zipCodeSegment3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipCodeSegment3
     */
    public void setZipCodeSegment3(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countryCode.
     * @return the value of countryCode.
	 * @see #setCountryCode
     */
    @MetaData (size=2, scale=0, offset=242, required=false)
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
    @MetaData (size=1, scale=0, offset=244, required=false)
    public String getDoNotMail();
    	
    /**
     * Set the value of doNotMail.
	 * @param value the new value of doNotMail.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDoNotMail
     */
    public void setDoNotMail(String value) throws BusinessObjectException;
    
    /**
     * Get the value of physicalRefer.
     * @return the value of physicalRefer.
	 * @see #setPhysicalRefer
     */
    @MetaData (size=1, scale=0, offset=245, required=false)
    public String getPhysicalRefer();
    	
    /**
     * Set the value of physicalRefer.
	 * @param value the new value of physicalRefer.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPhysicalRefer
     */
    public void setPhysicalRefer(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=246, required=false)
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
    @MetaData (size=8, scale=0, offset=254, required=false)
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
    @MetaData (size=8, scale=0, offset=262, required=false)
    public Date getLastChgDate();
    	
    /**
     * Set the value of lastChgDate.
	 * @param value the new value of lastChgDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChgDate
     */
    public void setLastChgDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of referCompCode.
     * @return the value of referCompCode.
	 * @see #setReferCompCode
     */
    @MetaData (size=3, scale=0, offset=270, required=false)
    public String getReferCompCode();
    	
    /**
     * Set the value of referCompCode.
	 * @param value the new value of referCompCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferCompCode
     */
    public void setReferCompCode(String value) throws BusinessObjectException;
    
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
     * Get the value of refAddrSpace.
     * @return the value of refAddrSpace.
	 * @see #setRefAddrSpace
     */
    @MetaData (size=4, scale=0, offset=273, required=false)
    public String getRefAddrSpace();
    	
    /**
     * Set the value of refAddrSpace.
	 * @param value the new value of refAddrSpace.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefAddrSpace
     */
    public void setRefAddrSpace(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refAddrAgency.
     * @return the value of refAddrAgency.
	 * @see #setRefAddrAgency
     */
    @MetaData (size=6, scale=0, offset=277, required=false)
    public String getRefAddrAgency();
    	
    /**
     * Set the value of refAddrAgency.
	 * @param value the new value of refAddrAgency.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefAddrAgency
     */
    public void setRefAddrAgency(String value) throws BusinessObjectException;
    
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
    @MetaData (size=2, scale=0, offset=283, required=false)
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
    @MetaData (size=2, scale=0, offset=285, required=false)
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
    
    /**
     * Get the value of physicalReferInd.
     * @return the value of physicalReferInd.
	 * @see #setPhysicalReferInd
     */
    @MetaData (size=1, scale=0, offset=314, required=false)
    public String getPhysicalReferInd();
    	
    /**
     * Set the value of physicalReferInd.
	 * @param value the new value of physicalReferInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPhysicalReferInd
     */
    public void setPhysicalReferInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiAddressLine1Ind.
     * @return the value of amiAddressLine1Ind.
	 * @see #setAmiAddressLine1Ind
     */
    @MetaData (size=1, scale=0, offset=315, required=false)
    public String getAmiAddressLine1Ind();
    	
    /**
     * Set the value of amiAddressLine1Ind.
	 * @param value the new value of amiAddressLine1Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiAddressLine1Ind
     */
    public void setAmiAddressLine1Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiAddressLine2Ind.
     * @return the value of amiAddressLine2Ind.
	 * @see #setAmiAddressLine2Ind
     */
    @MetaData (size=1, scale=0, offset=316, required=false)
    public String getAmiAddressLine2Ind();
    	
    /**
     * Set the value of amiAddressLine2Ind.
	 * @param value the new value of amiAddressLine2Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiAddressLine2Ind
     */
    public void setAmiAddressLine2Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiAddressLine3Ind.
     * @return the value of amiAddressLine3Ind.
	 * @see #setAmiAddressLine3Ind
     */
    @MetaData (size=1, scale=0, offset=317, required=false)
    public String getAmiAddressLine3Ind();
    	
    /**
     * Set the value of amiAddressLine3Ind.
	 * @param value the new value of amiAddressLine3Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiAddressLine3Ind
     */
    public void setAmiAddressLine3Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiAddressLine4Ind.
     * @return the value of amiAddressLine4Ind.
	 * @see #setAmiAddressLine4Ind
     */
    @MetaData (size=1, scale=0, offset=318, required=false)
    public String getAmiAddressLine4Ind();
    	
    /**
     * Set the value of amiAddressLine4Ind.
	 * @param value the new value of amiAddressLine4Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiAddressLine4Ind
     */
    public void setAmiAddressLine4Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cityInd.
     * @return the value of cityInd.
	 * @see #setCityInd
     */
    @MetaData (size=1, scale=0, offset=319, required=false)
    public String getCityInd();
    	
    /**
     * Set the value of cityInd.
	 * @param value the new value of cityInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCityInd
     */
    public void setCityInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateInd.
     * @return the value of stateInd.
	 * @see #setStateInd
     */
    @MetaData (size=1, scale=0, offset=320, required=false)
    public String getStateInd();
    	
    /**
     * Set the value of stateInd.
	 * @param value the new value of stateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateInd
     */
    public void setStateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipCodeInd.
     * @return the value of zipCodeInd.
	 * @see #setZipCodeInd
     */
    @MetaData (size=1, scale=0, offset=321, required=false)
    public String getZipCodeInd();
    	
    /**
     * Set the value of zipCodeInd.
	 * @param value the new value of zipCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipCodeInd
     */
    public void setZipCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countryInd.
     * @return the value of countryInd.
	 * @see #setCountryInd
     */
    @MetaData (size=1, scale=0, offset=322, required=false)
    public String getCountryInd();
    	
    /**
     * Set the value of countryInd.
	 * @param value the new value of countryInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountryInd
     */
    public void setCountryInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refAddressIdInd.
     * @return the value of refAddressIdInd.
	 * @see #setRefAddressIdInd
     */
    @MetaData (size=1, scale=0, offset=323, required=false)
    public String getRefAddressIdInd();
    	
    /**
     * Set the value of refAddressIdInd.
	 * @param value the new value of refAddressIdInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefAddressIdInd
     */
    public void setRefAddressIdInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refRecordTypeInd.
     * @return the value of refRecordTypeInd.
	 * @see #setRefRecordTypeInd
     */
    @MetaData (size=1, scale=0, offset=324, required=false)
    public String getRefRecordTypeInd();
    	
    /**
     * Set the value of refRecordTypeInd.
	 * @param value the new value of refRecordTypeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefRecordTypeInd
     */
    public void setRefRecordTypeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refAddressTypeInd.
     * @return the value of refAddressTypeInd.
	 * @see #setRefAddressTypeInd
     */
    @MetaData (size=1, scale=0, offset=325, required=false)
    public String getRefAddressTypeInd();
    	
    /**
     * Set the value of refAddressTypeInd.
	 * @param value the new value of refAddressTypeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefAddressTypeInd
     */
    public void setRefAddressTypeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of invalidAmiAddInd.
     * @return the value of invalidAmiAddInd.
	 * @see #setInvalidAmiAddInd
     */
    @MetaData (size=1, scale=0, offset=326, required=false)
    public String getInvalidAmiAddInd();
    	
    /**
     * Set the value of invalidAmiAddInd.
	 * @param value the new value of invalidAmiAddInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInvalidAmiAddInd
     */
    public void setInvalidAmiAddInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cmpNameInd.
     * @return the value of cmpNameInd.
	 * @see #setCmpNameInd
     */
    @MetaData (size=1, scale=0, offset=327, required=false)
    public String getCmpNameInd();
    	
    /**
     * Set the value of cmpNameInd.
	 * @param value the new value of cmpNameInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCmpNameInd
     */
    public void setCmpNameInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cascadeInd.
     * @return the value of cascadeInd.
	 * @see #setCascadeInd
     */
    @MetaData (size=1, scale=0, offset=328, required=false)
    public String getCascadeInd();
    	
    /**
     * Set the value of cascadeInd.
	 * @param value the new value of cascadeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCascadeInd
     */
    public void setCascadeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of compNameInd.
     * @return the value of compNameInd.
	 * @see #setCompNameInd
     */
    @MetaData (size=1, scale=0, offset=329, required=false)
    public String getCompNameInd();
    	
    /**
     * Set the value of compNameInd.
	 * @param value the new value of compNameInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompNameInd
     */
    public void setCompNameInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine1Ind.
     * @return the value of addressLine1Ind.
	 * @see #setAddressLine1Ind
     */
    @MetaData (size=1, scale=0, offset=330, required=false)
    public String getAddressLine1Ind();
    	
    /**
     * Set the value of addressLine1Ind.
	 * @param value the new value of addressLine1Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine1Ind
     */
    public void setAddressLine1Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine2Ind.
     * @return the value of addressLine2Ind.
	 * @see #setAddressLine2Ind
     */
    @MetaData (size=1, scale=0, offset=331, required=false)
    public String getAddressLine2Ind();
    	
    /**
     * Set the value of addressLine2Ind.
	 * @param value the new value of addressLine2Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine2Ind
     */
    public void setAddressLine2Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine3Ind.
     * @return the value of addressLine3Ind.
	 * @see #setAddressLine3Ind
     */
    @MetaData (size=1, scale=0, offset=332, required=false)
    public String getAddressLine3Ind();
    	
    /**
     * Set the value of addressLine3Ind.
	 * @param value the new value of addressLine3Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine3Ind
     */
    public void setAddressLine3Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine4Ind.
     * @return the value of addressLine4Ind.
	 * @see #setAddressLine4Ind
     */
    @MetaData (size=1, scale=0, offset=333, required=false)
    public String getAddressLine4Ind();
    	
    /**
     * Set the value of addressLine4Ind.
	 * @param value the new value of addressLine4Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine4Ind
     */
    public void setAddressLine4Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipPostalCodeInd.
     * @return the value of zipPostalCodeInd.
	 * @see #setZipPostalCodeInd
     */
    @MetaData (size=1, scale=0, offset=334, required=false)
    public String getZipPostalCodeInd();
    	
    /**
     * Set the value of zipPostalCodeInd.
	 * @param value the new value of zipPostalCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipPostalCodeInd
     */
    public void setZipPostalCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cityCodeInd.
     * @return the value of cityCodeInd.
	 * @see #setCityCodeInd
     */
    @MetaData (size=1, scale=0, offset=335, required=false)
    public String getCityCodeInd();
    	
    /**
     * Set the value of cityCodeInd.
	 * @param value the new value of cityCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCityCodeInd
     */
    public void setCityCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateCodeInd.
     * @return the value of stateCodeInd.
	 * @see #setStateCodeInd
     */
    @MetaData (size=1, scale=0, offset=336, required=false)
    public String getStateCodeInd();
    	
    /**
     * Set the value of stateCodeInd.
	 * @param value the new value of stateCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCodeInd
     */
    public void setStateCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of doNotMailInd.
     * @return the value of doNotMailInd.
	 * @see #setDoNotMailInd
     */
    @MetaData (size=1, scale=0, offset=337, required=false)
    public String getDoNotMailInd();
    	
    /**
     * Set the value of doNotMailInd.
	 * @param value the new value of doNotMailInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDoNotMailInd
     */
    public void setDoNotMailInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of AddressDetailUpdateAgentData.
	 * @return the value of AddressDetailUpdateAgentData
     */
    @MetaData (size=10, occurrenceCount=1000, offset=338)
    public List<AddressDetailUpdateAgentData> getAddressDetailUpdateAgentData();
    
    /**
     * Create an new instance of AddressDetailUpdateAgentDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AddressDetailUpdateAgentData createAddressDetailUpdateAgentData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AddressDetailUpdateAgentData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAddressDetailUpdateAgentData(AddressDetailUpdateAgentData value) throws BusinessObjectException;
    
}
