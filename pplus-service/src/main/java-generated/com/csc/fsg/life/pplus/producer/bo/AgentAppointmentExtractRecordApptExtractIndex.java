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
 * Interface for AgentAppointmentExtractRecordApptExtractIndex object.
 */
public interface AgentAppointmentExtractRecordApptExtractIndex
	extends UserContextAware  

{
    
    /**
     * Get the value of filingState.
     * @return the value of filingState.
	 * @see #setFilingState
     */
    @MetaData (size=2, scale=0, offset=0, required=false)
    public String getFilingState();
    	
    /**
     * Set the value of filingState.
	 * @param value the new value of filingState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFilingState
     */
    public void setFilingState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of producerType.
     * @return the value of producerType.
	 * @see #setProducerType
     */
    @MetaData (size=1, scale=0, offset=2, required=false)
    public String getProducerType();
    	
    /**
     * Set the value of producerType.
	 * @param value the new value of producerType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerType
     */
    public void setProducerType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of filingType.
     * @return the value of filingType.
	 * @see #setFilingType
     */
    @MetaData (size=1, scale=0, offset=3, required=false)
    public String getFilingType();
    	
    /**
     * Set the value of filingType.
	 * @param value the new value of filingType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFilingType
     */
    public void setFilingType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of linesOfAuthority.
     * @return the value of linesOfAuthority.
	 * @see #setLinesOfAuthority
     */
    @MetaData (size=1, scale=0, offset=4, required=false)
    public String getLinesOfAuthority();
    	
    /**
     * Set the value of linesOfAuthority.
	 * @param value the new value of linesOfAuthority.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLinesOfAuthority
     */
    public void setLinesOfAuthority(String value) throws BusinessObjectException;
    
    /**
     * Get the value of clientOrderNum.
     * @return the value of clientOrderNum.
	 * @see #setClientOrderNum
     */
    @MetaData (size=20, scale=0, offset=5, required=false)
    public String getClientOrderNum();
    	
    /**
     * Set the value of clientOrderNum.
	 * @param value the new value of clientOrderNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClientOrderNum
     */
    public void setClientOrderNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userId.
     * @return the value of userId.
	 * @see #setUserId
     */
    @MetaData (size=1, scale=0, offset=25, required=false)
    public String getUserId();
    	
    /**
     * Set the value of userId.
	 * @param value the new value of userId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserId
     */
    public void setUserId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of filingMode.
     * @return the value of filingMode.
	 * @see #setFilingMode
     */
    @MetaData (size=1, scale=0, offset=26, required=false)
    public String getFilingMode();
    	
    /**
     * Set the value of filingMode.
	 * @param value the new value of filingMode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFilingMode
     */
    public void setFilingMode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of firstName.
     * @return the value of firstName.
	 * @see #setFirstName
     */
    @MetaData (size=30, scale=0, offset=27, required=false)
    public String getFirstName();
    	
    /**
     * Set the value of firstName.
	 * @param value the new value of firstName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFirstName
     */
    public void setFirstName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of middleInitial.
     * @return the value of middleInitial.
	 * @see #setMiddleInitial
     */
    @MetaData (size=1, scale=0, offset=57, required=false)
    public String getMiddleInitial();
    	
    /**
     * Set the value of middleInitial.
	 * @param value the new value of middleInitial.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMiddleInitial
     */
    public void setMiddleInitial(String value) throws BusinessObjectException;
    
    /**
     * Get the value of middleName.
     * @return the value of middleName.
	 * @see #setMiddleName
     */
    @MetaData (size=30, scale=0, offset=58, required=false)
    public String getMiddleName();
    	
    /**
     * Set the value of middleName.
	 * @param value the new value of middleName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMiddleName
     */
    public void setMiddleName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastName.
     * @return the value of lastName.
	 * @see #setLastName
     */
    @MetaData (size=30, scale=0, offset=88, required=false)
    public String getLastName();
    	
    /**
     * Set the value of lastName.
	 * @param value the new value of lastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastName
     */
    public void setLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of firmName.
     * @return the value of firmName.
	 * @see #setFirmName
     */
    @MetaData (size=30, scale=0, offset=118, required=false)
    public String getFirmName();
    	
    /**
     * Set the value of firmName.
	 * @param value the new value of firmName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFirmName
     */
    public void setFirmName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of taxId.
     * @return the value of taxId.
	 * @see #setTaxId
     */
    @MetaData (size=9, scale=0, offset=148, required=false)
    public String getTaxId();
    	
    /**
     * Set the value of taxId.
	 * @param value the new value of taxId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxId
     */
    public void setTaxId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of dateOfBirth.
     * @return the value of dateOfBirth.
	 * @see #setDateOfBirth
     */
    @MetaData (size=10, scale=0, offset=157, required=false)
    public Date getDateOfBirth();
    	
    /**
     * Set the value of dateOfBirth.
	 * @param value the new value of dateOfBirth.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDateOfBirth
     */
    public void setDateOfBirth(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of niprNoReq.
     * @return the value of niprNoReq.
	 * @see #setNiprNoReq
     */
    @MetaData (size=8, scale=0, offset=167, required=false)
    public String getNiprNoReq();
    	
    /**
     * Set the value of niprNoReq.
	 * @param value the new value of niprNoReq.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNiprNoReq
     */
    public void setNiprNoReq(String value) throws BusinessObjectException;
    
    /**
     * Get the value of domicile.
     * @return the value of domicile.
	 * @see #setDomicile
     */
    @MetaData (size=2, scale=0, offset=175, required=false)
    public String getDomicile();
    	
    /**
     * Set the value of domicile.
	 * @param value the new value of domicile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDomicile
     */
    public void setDomicile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of residentStateXxxxYn.
     * @return the value of residentStateXxxxYn.
	 * @see #setResidentStateXxxxYn
     */
    @MetaData (size=1, scale=0, offset=177, required=false)
    public String getResidentStateXxxxYn();
    	
    /**
     * Set the value of residentStateXxxxYn.
	 * @param value the new value of residentStateXxxxYn.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getResidentStateXxxxYn
     */
    public void setResidentStateXxxxYn(String value) throws BusinessObjectException;
    
    /**
     * Get the value of residentStateText.
     * @return the value of residentStateText.
	 * @see #setResidentStateText
     */
    @MetaData (size=2, scale=0, offset=178, required=false)
    public String getResidentStateText();
    	
    /**
     * Set the value of residentStateText.
	 * @param value the new value of residentStateText.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getResidentStateText
     */
    public void setResidentStateText(String value) throws BusinessObjectException;
    
    /**
     * Get the value of businessAddressLine1.
     * @return the value of businessAddressLine1.
	 * @see #setBusinessAddressLine1
     */
    @MetaData (size=30, scale=0, offset=180, required=false)
    public String getBusinessAddressLine1();
    	
    /**
     * Set the value of businessAddressLine1.
	 * @param value the new value of businessAddressLine1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBusinessAddressLine1
     */
    public void setBusinessAddressLine1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of businessAddressLine2.
     * @return the value of businessAddressLine2.
	 * @see #setBusinessAddressLine2
     */
    @MetaData (size=30, scale=0, offset=210, required=false)
    public String getBusinessAddressLine2();
    	
    /**
     * Set the value of businessAddressLine2.
	 * @param value the new value of businessAddressLine2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBusinessAddressLine2
     */
    public void setBusinessAddressLine2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of businessCityCode.
     * @return the value of businessCityCode.
	 * @see #setBusinessCityCode
     */
    @MetaData (size=30, scale=0, offset=240, required=false)
    public String getBusinessCityCode();
    	
    /**
     * Set the value of businessCityCode.
	 * @param value the new value of businessCityCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBusinessCityCode
     */
    public void setBusinessCityCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of businessStateCode.
     * @return the value of businessStateCode.
	 * @see #setBusinessStateCode
     */
    @MetaData (size=2, scale=0, offset=270, required=false)
    public String getBusinessStateCode();
    	
    /**
     * Set the value of businessStateCode.
	 * @param value the new value of businessStateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBusinessStateCode
     */
    public void setBusinessStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of businessZipPostalCode.
     * @return the value of businessZipPostalCode.
	 * @see #setBusinessZipPostalCode
     */
    @MetaData (size=10, scale=0, offset=272, required=false)
    public String getBusinessZipPostalCode();
    	
    /**
     * Set the value of businessZipPostalCode.
	 * @param value the new value of businessZipPostalCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBusinessZipPostalCode
     */
    public void setBusinessZipPostalCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of businessPhone.
     * @return the value of businessPhone.
	 * @see #setBusinessPhone
     */
    @MetaData (size=12, scale=0, offset=282, required=false)
    public String getBusinessPhone();
    	
    /**
     * Set the value of businessPhone.
	 * @param value the new value of businessPhone.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBusinessPhone
     */
    public void setBusinessPhone(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cresidenceAddressLine1.
     * @return the value of cresidenceAddressLine1.
	 * @see #setCresidenceAddressLine1
     */
    @MetaData (size=30, scale=0, offset=294, required=false)
    public String getCresidenceAddressLine1();
    	
    /**
     * Set the value of cresidenceAddressLine1.
	 * @param value the new value of cresidenceAddressLine1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCresidenceAddressLine1
     */
    public void setCresidenceAddressLine1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cresidenceAddressLine2.
     * @return the value of cresidenceAddressLine2.
	 * @see #setCresidenceAddressLine2
     */
    @MetaData (size=30, scale=0, offset=324, required=false)
    public String getCresidenceAddressLine2();
    	
    /**
     * Set the value of cresidenceAddressLine2.
	 * @param value the new value of cresidenceAddressLine2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCresidenceAddressLine2
     */
    public void setCresidenceAddressLine2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cresidenceCityCode.
     * @return the value of cresidenceCityCode.
	 * @see #setCresidenceCityCode
     */
    @MetaData (size=30, scale=0, offset=354, required=false)
    public String getCresidenceCityCode();
    	
    /**
     * Set the value of cresidenceCityCode.
	 * @param value the new value of cresidenceCityCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCresidenceCityCode
     */
    public void setCresidenceCityCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cresidenceStateCode.
     * @return the value of cresidenceStateCode.
	 * @see #setCresidenceStateCode
     */
    @MetaData (size=2, scale=0, offset=384, required=false)
    public String getCresidenceStateCode();
    	
    /**
     * Set the value of cresidenceStateCode.
	 * @param value the new value of cresidenceStateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCresidenceStateCode
     */
    public void setCresidenceStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cresidenceZipCode.
     * @return the value of cresidenceZipCode.
	 * @see #setCresidenceZipCode
     */
    @MetaData (size=10, scale=0, offset=386, required=false)
    public String getCresidenceZipCode();
    	
    /**
     * Set the value of cresidenceZipCode.
	 * @param value the new value of cresidenceZipCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCresidenceZipCode
     */
    public void setCresidenceZipCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cresidencePhone.
     * @return the value of cresidencePhone.
	 * @see #setCresidencePhone
     */
    @MetaData (size=12, scale=0, offset=396, required=false)
    public String getCresidencePhone();
    	
    /**
     * Set the value of cresidencePhone.
	 * @param value the new value of cresidencePhone.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCresidencePhone
     */
    public void setCresidencePhone(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mailAddressLine1.
     * @return the value of mailAddressLine1.
	 * @see #setMailAddressLine1
     */
    @MetaData (size=30, scale=0, offset=408, required=false)
    public String getMailAddressLine1();
    	
    /**
     * Set the value of mailAddressLine1.
	 * @param value the new value of mailAddressLine1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMailAddressLine1
     */
    public void setMailAddressLine1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mailAddressLine2.
     * @return the value of mailAddressLine2.
	 * @see #setMailAddressLine2
     */
    @MetaData (size=30, scale=0, offset=438, required=false)
    public String getMailAddressLine2();
    	
    /**
     * Set the value of mailAddressLine2.
	 * @param value the new value of mailAddressLine2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMailAddressLine2
     */
    public void setMailAddressLine2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mailCityCode.
     * @return the value of mailCityCode.
	 * @see #setMailCityCode
     */
    @MetaData (size=30, scale=0, offset=468, required=false)
    public String getMailCityCode();
    	
    /**
     * Set the value of mailCityCode.
	 * @param value the new value of mailCityCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMailCityCode
     */
    public void setMailCityCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mailStateCode.
     * @return the value of mailStateCode.
	 * @see #setMailStateCode
     */
    @MetaData (size=2, scale=0, offset=498, required=false)
    public String getMailStateCode();
    	
    /**
     * Set the value of mailStateCode.
	 * @param value the new value of mailStateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMailStateCode
     */
    public void setMailStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mailZipCode.
     * @return the value of mailZipCode.
	 * @see #setMailZipCode
     */
    @MetaData (size=10, scale=0, offset=500, required=false)
    public String getMailZipCode();
    	
    /**
     * Set the value of mailZipCode.
	 * @param value the new value of mailZipCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMailZipCode
     */
    public void setMailZipCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insSponsoringCompany.
     * @return the value of insSponsoringCompany.
	 * @see #setInsSponsoringCompany
     */
    @MetaData (size=50, scale=0, offset=510, required=false)
    public String getInsSponsoringCompany();
    	
    /**
     * Set the value of insSponsoringCompany.
	 * @param value the new value of insSponsoringCompany.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsSponsoringCompany
     */
    public void setInsSponsoringCompany(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insNaicNum.
     * @return the value of insNaicNum.
	 * @see #setInsNaicNum
     */
    @MetaData (size=5, scale=0, offset=560, required=false)
    public String getInsNaicNum();
    	
    /**
     * Set the value of insNaicNum.
	 * @param value the new value of insNaicNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsNaicNum
     */
    public void setInsNaicNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insFeinNumber.
     * @return the value of insFeinNumber.
	 * @see #setInsFeinNumber
     */
    @MetaData (size=9, scale=0, offset=565, required=false)
    public String getInsFeinNumber();
    	
    /**
     * Set the value of insFeinNumber.
	 * @param value the new value of insFeinNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsFeinNumber
     */
    public void setInsFeinNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insCityDomicile.
     * @return the value of insCityDomicile.
	 * @see #setInsCityDomicile
     */
    @MetaData (size=20, scale=0, offset=574, required=false)
    public String getInsCityDomicile();
    	
    /**
     * Set the value of insCityDomicile.
	 * @param value the new value of insCityDomicile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsCityDomicile
     */
    public void setInsCityDomicile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insStateDomicile.
     * @return the value of insStateDomicile.
	 * @see #setInsStateDomicile
     */
    @MetaData (size=2, scale=0, offset=594, required=false)
    public String getInsStateDomicile();
    	
    /**
     * Set the value of insStateDomicile.
	 * @param value the new value of insStateDomicile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsStateDomicile
     */
    public void setInsStateDomicile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insStreet1.
     * @return the value of insStreet1.
	 * @see #setInsStreet1
     */
    @MetaData (size=30, scale=0, offset=596, required=false)
    public String getInsStreet1();
    	
    /**
     * Set the value of insStreet1.
	 * @param value the new value of insStreet1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsStreet1
     */
    public void setInsStreet1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insStreet2.
     * @return the value of insStreet2.
	 * @see #setInsStreet2
     */
    @MetaData (size=30, scale=0, offset=626, required=false)
    public String getInsStreet2();
    	
    /**
     * Set the value of insStreet2.
	 * @param value the new value of insStreet2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsStreet2
     */
    public void setInsStreet2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insCityCode.
     * @return the value of insCityCode.
	 * @see #setInsCityCode
     */
    @MetaData (size=30, scale=0, offset=656, required=false)
    public String getInsCityCode();
    	
    /**
     * Set the value of insCityCode.
	 * @param value the new value of insCityCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsCityCode
     */
    public void setInsCityCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insStateCode.
     * @return the value of insStateCode.
	 * @see #setInsStateCode
     */
    @MetaData (size=2, scale=0, offset=686, required=false)
    public String getInsStateCode();
    	
    /**
     * Set the value of insStateCode.
	 * @param value the new value of insStateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsStateCode
     */
    public void setInsStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insZipCode.
     * @return the value of insZipCode.
	 * @see #setInsZipCode
     */
    @MetaData (size=10, scale=0, offset=688, required=false)
    public String getInsZipCode();
    	
    /**
     * Set the value of insZipCode.
	 * @param value the new value of insZipCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsZipCode
     */
    public void setInsZipCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insPhone.
     * @return the value of insPhone.
	 * @see #setInsPhone
     */
    @MetaData (size=12, scale=0, offset=698, required=false)
    public String getInsPhone();
    	
    /**
     * Set the value of insPhone.
	 * @param value the new value of insPhone.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsPhone
     */
    public void setInsPhone(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insLicNum.
     * @return the value of insLicNum.
	 * @see #setInsLicNum
     */
    @MetaData (size=20, scale=0, offset=710, required=false)
    public String getInsLicNum();
    	
    /**
     * Set the value of insLicNum.
	 * @param value the new value of insLicNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsLicNum
     */
    public void setInsLicNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insLicState.
     * @return the value of insLicState.
	 * @see #setInsLicState
     */
    @MetaData (size=1, scale=0, offset=730, required=false)
    public String getInsLicState();
    	
    /**
     * Set the value of insLicState.
	 * @param value the new value of insLicState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsLicState
     */
    public void setInsLicState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of companyCodeState.
     * @return the value of companyCodeState.
	 * @see #setCompanyCodeState
     */
    @MetaData (size=2, scale=0, offset=731, required=false)
    public String getCompanyCodeState();
    	
    /**
     * Set the value of companyCodeState.
	 * @param value the new value of companyCodeState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCodeState
     */
    public void setCompanyCodeState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=20, scale=0, offset=733, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of authSigFirstName.
     * @return the value of authSigFirstName.
	 * @see #setAuthSigFirstName
     */
    @MetaData (size=30, scale=0, offset=753, required=false)
    public String getAuthSigFirstName();
    	
    /**
     * Set the value of authSigFirstName.
	 * @param value the new value of authSigFirstName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAuthSigFirstName
     */
    public void setAuthSigFirstName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of authSigLastName.
     * @return the value of authSigLastName.
	 * @see #setAuthSigLastName
     */
    @MetaData (size=30, scale=0, offset=783, required=false)
    public String getAuthSigLastName();
    	
    /**
     * Set the value of authSigLastName.
	 * @param value the new value of authSigLastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAuthSigLastName
     */
    public void setAuthSigLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of authPersonTitle.
     * @return the value of authPersonTitle.
	 * @see #setAuthPersonTitle
     */
    @MetaData (size=25, scale=0, offset=813, required=false)
    public String getAuthPersonTitle();
    	
    /**
     * Set the value of authPersonTitle.
	 * @param value the new value of authPersonTitle.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAuthPersonTitle
     */
    public void setAuthPersonTitle(String value) throws BusinessObjectException;
    
    /**
     * Get the value of authPersonStreet1.
     * @return the value of authPersonStreet1.
	 * @see #setAuthPersonStreet1
     */
    @MetaData (size=30, scale=0, offset=838, required=false)
    public String getAuthPersonStreet1();
    	
    /**
     * Set the value of authPersonStreet1.
	 * @param value the new value of authPersonStreet1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAuthPersonStreet1
     */
    public void setAuthPersonStreet1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of authPersonCity.
     * @return the value of authPersonCity.
	 * @see #setAuthPersonCity
     */
    @MetaData (size=30, scale=0, offset=868, required=false)
    public String getAuthPersonCity();
    	
    /**
     * Set the value of authPersonCity.
	 * @param value the new value of authPersonCity.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAuthPersonCity
     */
    public void setAuthPersonCity(String value) throws BusinessObjectException;
    
    /**
     * Get the value of authPersonState.
     * @return the value of authPersonState.
	 * @see #setAuthPersonState
     */
    @MetaData (size=2, scale=0, offset=898, required=false)
    public String getAuthPersonState();
    	
    /**
     * Set the value of authPersonState.
	 * @param value the new value of authPersonState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAuthPersonState
     */
    public void setAuthPersonState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of authPersonZip.
     * @return the value of authPersonZip.
	 * @see #setAuthPersonZip
     */
    @MetaData (size=10, scale=0, offset=900, required=false)
    public String getAuthPersonZip();
    	
    /**
     * Set the value of authPersonZip.
	 * @param value the new value of authPersonZip.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAuthPersonZip
     */
    public void setAuthPersonZip(String value) throws BusinessObjectException;
    
    /**
     * Get the value of authPersonPhone.
     * @return the value of authPersonPhone.
	 * @see #setAuthPersonPhone
     */
    @MetaData (size=12, scale=0, offset=910, required=false)
    public String getAuthPersonPhone();
    	
    /**
     * Set the value of authPersonPhone.
	 * @param value the new value of authPersonPhone.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAuthPersonPhone
     */
    public void setAuthPersonPhone(String value) throws BusinessObjectException;
    
    /**
     * Get the value of authSignerName.
     * @return the value of authSignerName.
	 * @see #setAuthSignerName
     */
    @MetaData (size=100, scale=0, offset=922, required=false)
    public String getAuthSignerName();
    	
    /**
     * Set the value of authSignerName.
	 * @param value the new value of authSignerName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAuthSignerName
     */
    public void setAuthSignerName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseNumber.
     * @return the value of licenseNumber.
	 * @see #setLicenseNumber
     */
    @MetaData (size=20, scale=0, offset=1022, required=false)
    public String getLicenseNumber();
    	
    /**
     * Set the value of licenseNumber.
	 * @param value the new value of licenseNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseNumber
     */
    public void setLicenseNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseState.
     * @return the value of licenseState.
	 * @see #setLicenseState
     */
    @MetaData (size=2, scale=0, offset=1042, required=false)
    public String getLicenseState();
    	
    /**
     * Set the value of licenseState.
	 * @param value the new value of licenseState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseState
     */
    public void setLicenseState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyAppFirst.
     * @return the value of agencyAppFirst.
	 * @see #setAgencyAppFirst
     */
    @MetaData (size=30, scale=0, offset=1044, required=false)
    public String getAgencyAppFirst();
    	
    /**
     * Set the value of agencyAppFirst.
	 * @param value the new value of agencyAppFirst.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyAppFirst
     */
    public void setAgencyAppFirst(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyAppMid.
     * @return the value of agencyAppMid.
	 * @see #setAgencyAppMid
     */
    @MetaData (size=30, scale=0, offset=1074, required=false)
    public String getAgencyAppMid();
    	
    /**
     * Set the value of agencyAppMid.
	 * @param value the new value of agencyAppMid.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyAppMid
     */
    public void setAgencyAppMid(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyAppLast.
     * @return the value of agencyAppLast.
	 * @see #setAgencyAppLast
     */
    @MetaData (size=30, scale=0, offset=1104, required=false)
    public String getAgencyAppLast();
    	
    /**
     * Set the value of agencyAppLast.
	 * @param value the new value of agencyAppLast.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyAppLast
     */
    public void setAgencyAppLast(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyAppRes.
     * @return the value of agencyAppRes.
	 * @see #setAgencyAppRes
     */
    @MetaData (size=2, scale=0, offset=1134, required=false)
    public String getAgencyAppRes();
    	
    /**
     * Set the value of agencyAppRes.
	 * @param value the new value of agencyAppRes.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyAppRes
     */
    public void setAgencyAppRes(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyAppSsn.
     * @return the value of agencyAppSsn.
	 * @see #setAgencyAppSsn
     */
    @MetaData (size=9, scale=0, offset=1136, required=false)
    public String getAgencyAppSsn();
    	
    /**
     * Set the value of agencyAppSsn.
	 * @param value the new value of agencyAppSsn.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyAppSsn
     */
    public void setAgencyAppSsn(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyAppLoa.
     * @return the value of agencyAppLoa.
	 * @see #setAgencyAppLoa
     */
    @MetaData (size=30, scale=0, offset=1145, required=false)
    public String getAgencyAppLoa();
    	
    /**
     * Set the value of agencyAppLoa.
	 * @param value the new value of agencyAppLoa.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyAppLoa
     */
    public void setAgencyAppLoa(String value) throws BusinessObjectException;
    
    /**
     * Get the value of costCenter1.
     * @return the value of costCenter1.
	 * @see #setCostCenter1
     */
    @MetaData (size=1, scale=0, offset=1175, required=false)
    public String getCostCenter1();
    	
    /**
     * Set the value of costCenter1.
	 * @param value the new value of costCenter1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCostCenter1
     */
    public void setCostCenter1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of costCenter2.
     * @return the value of costCenter2.
	 * @see #setCostCenter2
     */
    @MetaData (size=1, scale=0, offset=1176, required=false)
    public String getCostCenter2();
    	
    /**
     * Set the value of costCenter2.
	 * @param value the new value of costCenter2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCostCenter2
     */
    public void setCostCenter2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ltpXx.
     * @return the value of ltpXx.
	 * @see #setLtpXx
     */
    @MetaData (size=50, scale=0, offset=1177, required=false)
    public String getLtpXx();
    	
    /**
     * Set the value of ltpXx.
	 * @param value the new value of ltpXx.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLtpXx
     */
    public void setLtpXx(String value) throws BusinessObjectException;
    
    /**
     * Get the value of loaXx.
     * @return the value of loaXx.
	 * @see #setLoaXx
     */
    @MetaData (size=35, scale=0, offset=1227, required=false)
    public String getLoaXx();
    	
    /**
     * Set the value of loaXx.
	 * @param value the new value of loaXx.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLoaXx
     */
    public void setLoaXx(String value) throws BusinessObjectException;
    
    /**
     * Get the value of dateEffective.
     * @return the value of dateEffective.
	 * @see #setDateEffective
     */
    @MetaData (size=10, scale=0, offset=1262, required=false)
    public Date getDateEffective();
    	
    /**
     * Set the value of dateEffective.
	 * @param value the new value of dateEffective.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDateEffective
     */
    public void setDateEffective(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of contactName.
     * @return the value of contactName.
	 * @see #setContactName
     */
    @MetaData (size=100, scale=0, offset=1272, required=false)
    public String getContactName();
    	
    /**
     * Set the value of contactName.
	 * @param value the new value of contactName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContactName
     */
    public void setContactName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of contactPhone.
     * @return the value of contactPhone.
	 * @see #setContactPhone
     */
    @MetaData (size=16, scale=0, offset=1372, required=false)
    public String getContactPhone();
    	
    /**
     * Set the value of contactPhone.
	 * @param value the new value of contactPhone.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContactPhone
     */
    public void setContactPhone(String value) throws BusinessObjectException;
    
    /**
     * Get the value of termReason.
     * @return the value of termReason.
	 * @see #setTermReason
     */
    @MetaData (size=35, scale=0, offset=1388, required=false)
    public String getTermReason();
    	
    /**
     * Set the value of termReason.
	 * @param value the new value of termReason.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTermReason
     */
    public void setTermReason(String value) throws BusinessObjectException;
    
    /**
     * Get the value of termReasonText.
     * @return the value of termReasonText.
	 * @see #setTermReasonText
     */
    @MetaData (size=500, scale=0, offset=1423, required=false)
    public String getTermReasonText();
    	
    /**
     * Set the value of termReasonText.
	 * @param value the new value of termReasonText.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTermReasonText
     */
    public void setTermReasonText(String value) throws BusinessObjectException;
    
    /**
     * Get the value of termCauseYn.
     * @return the value of termCauseYn.
	 * @see #setTermCauseYn
     */
    @MetaData (size=1, scale=0, offset=1923, required=false)
    public String getTermCauseYn();
    	
    /**
     * Set the value of termCauseYn.
	 * @param value the new value of termCauseYn.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTermCauseYn
     */
    public void setTermCauseYn(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ltpTextXx.
     * @return the value of ltpTextXx.
	 * @see #setLtpTextXx
     */
    @MetaData (size=10, scale=0, offset=1924, required=false)
    public String getLtpTextXx();
    	
    /**
     * Set the value of ltpTextXx.
	 * @param value the new value of ltpTextXx.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLtpTextXx
     */
    public void setLtpTextXx(String value) throws BusinessObjectException;
    
    /**
     * Get the value of loaTextXx.
     * @return the value of loaTextXx.
	 * @see #setLoaTextXx
     */
    @MetaData (size=10, scale=0, offset=1934, required=false)
    public String getLoaTextXx();
    	
    /**
     * Set the value of loaTextXx.
	 * @param value the new value of loaTextXx.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLoaTextXx
     */
    public void setLoaTextXx(String value) throws BusinessObjectException;
    
    /**
     * Get the value of formFeeNm.
     * @return the value of formFeeNm.
	 * @see #setFormFeeNm
     */
    @MetaData (size=1, scale=0, offset=1944, required=false)
    public String getFormFeeNm();
    	
    /**
     * Set the value of formFeeNm.
	 * @param value the new value of formFeeNm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFormFeeNm
     */
    public void setFormFeeNm(String value) throws BusinessObjectException;
    
    /**
     * Get the value of doingBusinessAsHawaii.
     * @return the value of doingBusinessAsHawaii.
	 * @see #setDoingBusinessAsHawaii
     */
    @MetaData (size=1, scale=0, offset=1945, required=false)
    public String getDoingBusinessAsHawaii();
    	
    /**
     * Set the value of doingBusinessAsHawaii.
	 * @param value the new value of doingBusinessAsHawaii.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDoingBusinessAsHawaii
     */
    public void setDoingBusinessAsHawaii(String value) throws BusinessObjectException;
    
    /**
     * Get the value of floridaResCty.
     * @return the value of floridaResCty.
	 * @see #setFloridaResCty
     */
    @MetaData (size=2, scale=0, offset=1946, required=false)
    public String getFloridaResCty();
    	
    /**
     * Set the value of floridaResCty.
	 * @param value the new value of floridaResCty.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFloridaResCty
     */
    public void setFloridaResCty(String value) throws BusinessObjectException;
    
    /**
     * Get the value of floridaCountyCode.
     * @return the value of floridaCountyCode.
	 * @see #setFloridaCountyCode
     */
    @MetaData (size=2, scale=0, offset=1948, required=false)
    public String getFloridaCountyCode();
    	
    /**
     * Set the value of floridaCountyCode.
	 * @param value the new value of floridaCountyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFloridaCountyCode
     */
    public void setFloridaCountyCode(String value) throws BusinessObjectException;
}
