package com.csc.fsg.life.pplus.producer.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingMetadata.MaskOptionType;
import com.csc.fsg.life.pplus.arch.bo.PPlusTransaction;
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
 * Interface for AgentPersonal object.
 */
public interface AgentPersonal
	extends UserContextAware, PPlusTransaction   

{
    
    /**
     * Get the value of masterAgentId.
     * @return the value of masterAgentId.
	 * @see #setMasterAgentId
     */
    @MetaData (size=10, scale=0, offset=0, required=false)
    public String getMasterAgentId();
    	
    /**
     * Set the value of masterAgentId.
	 * @param value the new value of masterAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMasterAgentId
     */
    public void setMasterAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of masterCompanyCode.
     * @return the value of masterCompanyCode.
	 * @see #setMasterCompanyCode
     */
    @MetaData (size=3, scale=0, offset=10, required=false)
    public String getMasterCompanyCode();
    	
    /**
     * Set the value of masterCompanyCode.
	 * @param value the new value of masterCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMasterCompanyCode
     */
    public void setMasterCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of personalCompanyCode.
     * @return the value of personalCompanyCode.
	 * @see #setPersonalCompanyCode
     */
    @MetaData (size=3, scale=0, offset=13, required=false)
    public String getPersonalCompanyCode();
    	
    /**
     * Set the value of personalCompanyCode.
	 * @param value the new value of personalCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPersonalCompanyCode
     */
    public void setPersonalCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of personalAgentId.
     * @return the value of personalAgentId.
	 * @see #setPersonalAgentId
     */
    @MetaData (size=10, scale=0, offset=16, required=false)
    public String getPersonalAgentId();
    	
    /**
     * Set the value of personalAgentId.
	 * @param value the new value of personalAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPersonalAgentId
     */
    public void setPersonalAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=26, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=29, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of templateId.
     * @return the value of templateId.
	 * @see #setTemplateId
     */
    @MetaData (size=10, scale=0, offset=39, required=false)
    public String getTemplateId();
    	
    /**
     * Set the value of templateId.
	 * @param value the new value of templateId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTemplateId
     */
    public void setTemplateId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=49, required=true)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationDate.
     * @return the value of terminationDate.
	 * @see #setTerminationDate
     */
    @MetaData (size=8, scale=0, offset=57, required=false)
    public Date getTerminationDate();
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=65, required=false)
    public String getLastChangeOperator();
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeDate.
     * @return the value of lastChangeDate.
	 * @see #setLastChangeDate
     */
    @MetaData (size=8, scale=0, offset=73, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastStatusChangeDate.
     * @return the value of lastStatusChangeDate.
	 * @see #setLastStatusChangeDate
     */
    @MetaData (size=8, scale=0, offset=81, required=false)
    public Date getLastStatusChangeDate();
    	
    /**
     * Set the value of lastStatusChangeDate.
	 * @param value the new value of lastStatusChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastStatusChangeDate
     */
    public void setLastStatusChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of inactiveBeginDate.
     * @return the value of inactiveBeginDate.
	 * @see #setInactiveBeginDate
     */
    @MetaData (size=8, scale=0, offset=89, required=false)
    public Date getInactiveBeginDate();
    	
    /**
     * Set the value of inactiveBeginDate.
	 * @param value the new value of inactiveBeginDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInactiveBeginDate
     */
    public void setInactiveBeginDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of inactiveEndDate.
     * @return the value of inactiveEndDate.
	 * @see #setInactiveEndDate
     */
    @MetaData (size=8, scale=0, offset=97, required=false)
    public Date getInactiveEndDate();
    	
    /**
     * Set the value of inactiveEndDate.
	 * @param value the new value of inactiveEndDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInactiveEndDate
     */
    public void setInactiveEndDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of agentStatus.
     * @return the value of agentStatus.
	 * @see #setAgentStatus
     */
    @MetaData (size=1, scale=0, offset=105, required=true, avref="StatusCode")
    public String getAgentStatus();
    	
    /**
     * Set the value of agentStatus.
	 * @param value the new value of agentStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentStatus
     */
    public void setAgentStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of taxNumber.
     * @return the value of taxNumber.
	 * @see #setTaxNumber
     */
    @MetaData (size=15, scale=0, offset=106, required=false)
    public String getTaxNumber();
    	
    /**
     * Set the value of taxNumber.
	 * @param value the new value of taxNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxNumber
     */
    public void setTaxNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of taxSuffix.
     * @return the value of taxSuffix.
	 * @see #setTaxSuffix
     */
    @MetaData (size=1, scale=0, offset=121, required=false)
    public String getTaxSuffix();
    	
    /**
     * Set the value of taxSuffix.
	 * @param value the new value of taxSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxSuffix
     */
    public void setTaxSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payeeInd.
     * @return the value of payeeInd.
	 * @see #setPayeeInd
     */
    @MetaData (size=1, scale=0, offset=122, required=false)
    public String getPayeeInd();
    	
    /**
     * Set the value of payeeInd.
	 * @param value the new value of payeeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayeeInd
     */
    public void setPayeeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of inactiveReasonCode.
     * @return the value of inactiveReasonCode.
	 * @see #setInactiveReasonCode
     */
    @MetaData (size=2, scale=0, offset=123, required=false, avref="InactiveReasonCode")
    public String getInactiveReasonCode();
    	
    /**
     * Set the value of inactiveReasonCode.
	 * @param value the new value of inactiveReasonCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInactiveReasonCode
     */
    public void setInactiveReasonCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationReasonCode.
     * @return the value of terminationReasonCode.
	 * @see #setTerminationReasonCode
     */
    @MetaData (size=2, scale=0, offset=125, required=false, avref="TerminationReason")
    public String getTerminationReasonCode();
    	
    /**
     * Set the value of terminationReasonCode.
	 * @param value the new value of terminationReasonCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationReasonCode
     */
    public void setTerminationReasonCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of holdCode.
     * @return the value of holdCode.
	 * @see #setHoldCode
     */
    @MetaData (size=1, scale=0, offset=127, required=false, avref="HoldCode")
    public String getHoldCode();
    	
    /**
     * Set the value of holdCode.
	 * @param value the new value of holdCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHoldCode
     */
    public void setHoldCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of holdEffectiveDate.
     * @return the value of holdEffectiveDate.
	 * @see #setHoldEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=128, required=false)
    public Date getHoldEffectiveDate();
    	
    /**
     * Set the value of holdEffectiveDate.
	 * @param value the new value of holdEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHoldEffectiveDate
     */
    public void setHoldEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastName.
     * @return the value of lastName.
	 * @see #setLastName
     */
    @MetaData (size=35, scale=0, offset=136, required=false)
    public String getLastName();
    	
    /**
     * Set the value of lastName.
	 * @param value the new value of lastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastName
     */
    public void setLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of firstName.
     * @return the value of firstName.
	 * @see #setFirstName
     */
    @MetaData (size=25, scale=0, offset=171, required=false)
    public String getFirstName();
    	
    /**
     * Set the value of firstName.
	 * @param value the new value of firstName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFirstName
     */
    public void setFirstName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of namePrefix.
     * @return the value of namePrefix.
	 * @see #setNamePrefix
     */
    @MetaData (size=10, scale=0, offset=196, required=false)
    public String getNamePrefix();
    	
    /**
     * Set the value of namePrefix.
	 * @param value the new value of namePrefix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNamePrefix
     */
    public void setNamePrefix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nameSuffix.
     * @return the value of nameSuffix.
	 * @see #setNameSuffix
     */
    @MetaData (size=10, scale=0, offset=206, required=false)
    public String getNameSuffix();
    	
    /**
     * Set the value of nameSuffix.
	 * @param value the new value of nameSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNameSuffix
     */
    public void setNameSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of middleName.
     * @return the value of middleName.
	 * @see #setMiddleName
     */
    @MetaData (size=25, scale=0, offset=216, required=false)
    public String getMiddleName();
    	
    /**
     * Set the value of middleName.
	 * @param value the new value of middleName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMiddleName
     */
    public void setMiddleName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of compName.
     * @return the value of compName.
	 * @see #setCompName
     */
    @MetaData (size=35, scale=0, offset=241, required=false)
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
    @MetaData (size=35, scale=0, offset=276, required=true)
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
    @MetaData (size=35, scale=0, offset=311, required=false)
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
    @MetaData (size=35, scale=0, offset=346, required=false)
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
    @MetaData (size=35, scale=0, offset=381, required=false)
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
    @MetaData (size=35, scale=0, offset=416, required=false)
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
    @MetaData (size=30, scale=0, offset=416, required=true)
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
    @MetaData (size=3, scale=0, offset=446, required=true, avref="StateCode")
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
    @MetaData (size=15, scale=0, offset=451, required=false)
    public String getZipPostalCode();
    	
    /**
     * Set the value of zipPostalCode.
	 * @param value the new value of zipPostalCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipPostalCode
     */
    public void setZipPostalCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipPrefix.
     * @return the value of zipPrefix.
	 * @see #setZipPrefix
     */
    @MetaData (size=5, scale=0, offset=451, required=false)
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
    @MetaData (size=4, scale=0, offset=456, required=false)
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
    @MetaData (size=2, scale=0, offset=466, required=true, avref="CountryCode")
    public String getCountryCode();
    	
    /**
     * Set the value of countryCode.
	 * @param value the new value of countryCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountryCode
     */
    public void setCountryCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of sexCode.
     * @return the value of sexCode.
	 * @see #setSexCode
     */
    @MetaData (size=1, scale=0, offset=468, required=true, avref="SexCode")
    public String getSexCode();
    	
    /**
     * Set the value of sexCode.
	 * @param value the new value of sexCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSexCode
     */
    public void setSexCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of birthDate.
     * @return the value of birthDate.
	 * @see #setBirthDate
     */
    @MetaData (size=8, scale=0, offset=469, required=false)
    public Date getBirthDate();
    	
    /**
     * Set the value of birthDate.
	 * @param value the new value of birthDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBirthDate
     */
    public void setBirthDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of mprPayNameCode.
     * @return the value of mprPayNameCode.
	 * @see #setMprPayNameCode
     */
    @MetaData (size=1, scale=0, offset=477, required=true, avref="PayNameCodeField")
    public String getMprPayNameCode();
    	
    /**
     * Set the value of mprPayNameCode.
	 * @param value the new value of mprPayNameCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMprPayNameCode
     */
    public void setMprPayNameCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of corporateName.
     * @return the value of corporateName.
	 * @see #setCorporateName
     */
    @MetaData (size=80, scale=0, offset=507, required=false)
    public String getCorporateName();
    	
    /**
     * Set the value of corporateName.
	 * @param value the new value of corporateName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorporateName
     */
    public void setCorporateName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of employeeInd.
     * @return the value of employeeInd.
	 * @see #setEmployeeInd
     */
    @MetaData (size=1, scale=0, offset=587, required=false)
    public String getEmployeeInd();
    	
    /**
     * Set the value of employeeInd.
	 * @param value the new value of employeeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmployeeInd
     */
    public void setEmployeeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyNumber.
     * @return the value of agencyNumber.
	 * @see #setAgencyNumber
     */
    @MetaData (size=6, scale=0, offset=588, required=true)
    public String getAgencyNumber();
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of primDebitBalEffectDate.
     * @return the value of primDebitBalEffectDate.
	 * @see #setPrimDebitBalEffectDate
     */
    @MetaData (size=8, scale=0, offset=594, required=false)
    public Date getPrimDebitBalEffectDate();
    	
    /**
     * Set the value of primDebitBalEffectDate.
	 * @param value the new value of primDebitBalEffectDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPrimDebitBalEffectDate
     */
    public void setPrimDebitBalEffectDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceBalance.
     * @return the value of advanceBalance.
	 * @see #setAdvanceBalance
     */
    @MetaData (size=11, scale=2, offset=602, required=false)
    public Double getAdvanceBalance();
    	
    /**
     * Set the value of advanceBalance.
	 * @param value the new value of advanceBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceBalance
     */
    public void setAdvanceBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceInterestRateCode.
     * @return the value of advanceInterestRateCode.
	 * @see #setAdvanceInterestRateCode
     */
    @MetaData (size=2, scale=0, offset=608, required=false, avref="InterestRateCode")
    public String getAdvanceInterestRateCode();
    	
    /**
     * Set the value of advanceInterestRateCode.
	 * @param value the new value of advanceInterestRateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceInterestRateCode
     */
    public void setAdvanceInterestRateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceInterestCalcDate.
     * @return the value of advanceInterestCalcDate.
	 * @see #setAdvanceInterestCalcDate
     */
    @MetaData (size=8, scale=0, offset=610, required=false)
    public Date getAdvanceInterestCalcDate();
    	
    /**
     * Set the value of advanceInterestCalcDate.
	 * @param value the new value of advanceInterestCalcDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceInterestCalcDate
     */
    public void setAdvanceInterestCalcDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of pendingAdvanceBalance.
     * @return the value of pendingAdvanceBalance.
	 * @see #setPendingAdvanceBalance
     */
    @MetaData (size=11, scale=2, offset=618, required=false)
    public Double getPendingAdvanceBalance();
    	
    /**
     * Set the value of pendingAdvanceBalance.
	 * @param value the new value of pendingAdvanceBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPendingAdvanceBalance
     */
    public void setPendingAdvanceBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of pendingAdvanceCredits.
     * @return the value of pendingAdvanceCredits.
	 * @see #setPendingAdvanceCredits
     */
    @MetaData (size=11, scale=2, offset=624, required=false)
    public Double getPendingAdvanceCredits();
    	
    /**
     * Set the value of pendingAdvanceCredits.
	 * @param value the new value of pendingAdvanceCredits.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPendingAdvanceCredits
     */
    public void setPendingAdvanceCredits(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of maximumAdvanceBalance.
     * @return the value of maximumAdvanceBalance.
	 * @see #setMaximumAdvanceBalance
     */
    @MetaData (size=11, scale=2, offset=630, required=false)
    public Double getMaximumAdvanceBalance();
    	
    /**
     * Set the value of maximumAdvanceBalance.
	 * @param value the new value of maximumAdvanceBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMaximumAdvanceBalance
     */
    public void setMaximumAdvanceBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of protectedCommissionLimit.
     * @return the value of protectedCommissionLimit.
	 * @see #setProtectedCommissionLimit
     */
    @MetaData (size=11, scale=2, offset=636, required=false)
    public Double getProtectedCommissionLimit();
    	
    /**
     * Set the value of protectedCommissionLimit.
	 * @param value the new value of protectedCommissionLimit.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProtectedCommissionLimit
     */
    public void setProtectedCommissionLimit(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of accountBalance1.
     * @return the value of accountBalance1.
	 * @see #setAccountBalance1
     */
    @MetaData (size=11, scale=2, offset=642, required=false)
    public Double getAccountBalance1();
    	
    /**
     * Set the value of accountBalance1.
	 * @param value the new value of accountBalance1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountBalance1
     */
    public void setAccountBalance1(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of secDebitBalEffectDate1.
     * @return the value of secDebitBalEffectDate1.
	 * @see #setSecDebitBalEffectDate1
     */
    @MetaData (size=8, scale=0, offset=648, required=false)
    public Date getSecDebitBalEffectDate1();
    	
    /**
     * Set the value of secDebitBalEffectDate1.
	 * @param value the new value of secDebitBalEffectDate1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSecDebitBalEffectDate1
     */
    public void setSecDebitBalEffectDate1(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffType1.
     * @return the value of payoffType1.
	 * @see #setPayoffType1
     */
    @MetaData (size=1, scale=0, offset=656, required=false)
    public String getPayoffType1();
    	
    /**
     * Set the value of payoffType1.
	 * @param value the new value of payoffType1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffType1
     */
    public void setPayoffType1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffRule1.
     * @return the value of payoffRule1.
	 * @see #setPayoffRule1
     */
    @MetaData (size=1, scale=0, offset=657, required=false)
    public String getPayoffRule1();
    	
    /**
     * Set the value of payoffRule1.
	 * @param value the new value of payoffRule1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffRule1
     */
    public void setPayoffRule1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffDefinition1.
     * @return the value of payoffDefinition1.
	 * @see #setPayoffDefinition1
     */
    @MetaData (size=1, scale=0, offset=658, required=false)
    public String getPayoffDefinition1();
    	
    /**
     * Set the value of payoffDefinition1.
	 * @param value the new value of payoffDefinition1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffDefinition1
     */
    public void setPayoffDefinition1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffAmtPct1.
     * @return the value of payoffAmtPct1.
	 * @see #setPayoffAmtPct1
     */
    @MetaData (size=7, scale=2, offset=659, required=false)
    public Double getPayoffAmtPct1();
    	
    /**
     * Set the value of payoffAmtPct1.
	 * @param value the new value of payoffAmtPct1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffAmtPct1
     */
    public void setPayoffAmtPct1(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of frequencyCode1.
     * @return the value of frequencyCode1.
	 * @see #setFrequencyCode1
     */
    @MetaData (size=2, scale=0, offset=663, required=false)
    public String getFrequencyCode1();
    	
    /**
     * Set the value of frequencyCode1.
	 * @param value the new value of frequencyCode1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFrequencyCode1
     */
    public void setFrequencyCode1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nextPayoffDate1.
     * @return the value of nextPayoffDate1.
	 * @see #setNextPayoffDate1
     */
    @MetaData (size=8, scale=0, offset=665, required=false)
    public Date getNextPayoffDate1();
    	
    /**
     * Set the value of nextPayoffDate1.
	 * @param value the new value of nextPayoffDate1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextPayoffDate1
     */
    public void setNextPayoffDate1(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastInterestCalcDate1.
     * @return the value of lastInterestCalcDate1.
	 * @see #setLastInterestCalcDate1
     */
    @MetaData (size=8, scale=0, offset=673, required=false)
    public Date getLastInterestCalcDate1();
    	
    /**
     * Set the value of lastInterestCalcDate1.
	 * @param value the new value of lastInterestCalcDate1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastInterestCalcDate1
     */
    public void setLastInterestCalcDate1(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of interestRateCode1.
     * @return the value of interestRateCode1.
	 * @see #setInterestRateCode1
     */
    @MetaData (size=2, scale=0, offset=681, required=false)
    public String getInterestRateCode1();
    	
    /**
     * Set the value of interestRateCode1.
	 * @param value the new value of interestRateCode1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInterestRateCode1
     */
    public void setInterestRateCode1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of accountBalance2.
     * @return the value of accountBalance2.
	 * @see #setAccountBalance2
     */
    @MetaData (size=11, scale=2, offset=683, required=false)
    public Double getAccountBalance2();
    	
    /**
     * Set the value of accountBalance2.
	 * @param value the new value of accountBalance2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountBalance2
     */
    public void setAccountBalance2(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of secDebitBalEffectDate2.
     * @return the value of secDebitBalEffectDate2.
	 * @see #setSecDebitBalEffectDate2
     */
    @MetaData (size=8, scale=0, offset=689, required=false)
    public Date getSecDebitBalEffectDate2();
    	
    /**
     * Set the value of secDebitBalEffectDate2.
	 * @param value the new value of secDebitBalEffectDate2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSecDebitBalEffectDate2
     */
    public void setSecDebitBalEffectDate2(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffType2.
     * @return the value of payoffType2.
	 * @see #setPayoffType2
     */
    @MetaData (size=1, scale=0, offset=697, required=false)
    public String getPayoffType2();
    	
    /**
     * Set the value of payoffType2.
	 * @param value the new value of payoffType2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffType2
     */
    public void setPayoffType2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffRule2.
     * @return the value of payoffRule2.
	 * @see #setPayoffRule2
     */
    @MetaData (size=1, scale=0, offset=698, required=false)
    public String getPayoffRule2();
    	
    /**
     * Set the value of payoffRule2.
	 * @param value the new value of payoffRule2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffRule2
     */
    public void setPayoffRule2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffDefinition2.
     * @return the value of payoffDefinition2.
	 * @see #setPayoffDefinition2
     */
    @MetaData (size=1, scale=0, offset=699, required=false)
    public String getPayoffDefinition2();
    	
    /**
     * Set the value of payoffDefinition2.
	 * @param value the new value of payoffDefinition2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffDefinition2
     */
    public void setPayoffDefinition2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffAmtPct2.
     * @return the value of payoffAmtPct2.
	 * @see #setPayoffAmtPct2
     */
    @MetaData (size=7, scale=2, offset=700, required=false)
    public Double getPayoffAmtPct2();
    	
    /**
     * Set the value of payoffAmtPct2.
	 * @param value the new value of payoffAmtPct2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffAmtPct2
     */
    public void setPayoffAmtPct2(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of frequencyCode2.
     * @return the value of frequencyCode2.
	 * @see #setFrequencyCode2
     */
    @MetaData (size=2, scale=0, offset=704, required=false)
    public String getFrequencyCode2();
    	
    /**
     * Set the value of frequencyCode2.
	 * @param value the new value of frequencyCode2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFrequencyCode2
     */
    public void setFrequencyCode2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nextPayoffDate2.
     * @return the value of nextPayoffDate2.
	 * @see #setNextPayoffDate2
     */
    @MetaData (size=8, scale=0, offset=706, required=false)
    public Date getNextPayoffDate2();
    	
    /**
     * Set the value of nextPayoffDate2.
	 * @param value the new value of nextPayoffDate2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextPayoffDate2
     */
    public void setNextPayoffDate2(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastInterestCalcDate2.
     * @return the value of lastInterestCalcDate2.
	 * @see #setLastInterestCalcDate2
     */
    @MetaData (size=8, scale=0, offset=714, required=false)
    public Date getLastInterestCalcDate2();
    	
    /**
     * Set the value of lastInterestCalcDate2.
	 * @param value the new value of lastInterestCalcDate2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastInterestCalcDate2
     */
    public void setLastInterestCalcDate2(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of interestRateCode2.
     * @return the value of interestRateCode2.
	 * @see #setInterestRateCode2
     */
    @MetaData (size=2, scale=0, offset=722, required=false)
    public String getInterestRateCode2();
    	
    /**
     * Set the value of interestRateCode2.
	 * @param value the new value of interestRateCode2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInterestRateCode2
     */
    public void setInterestRateCode2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentPersonalDeferredCommissionArea.
     * @return the value of AgentPersonalDeferredCommissionArea.
	 * @see #setAgentPersonalDeferredCommissionArea
     */
    @MetaData (size=32, offset=724)
    public AgentPersonalDeferredCommissionArea getAgentPersonalDeferredCommissionArea();

    /**
	 * Sets the value of AgentPersonalDeferredCommissionArea.
	 * @param value the new value of AgentPersonalDeferredCommissionArea.
	 * @see #getAgentPersonalDeferredCommissionArea
	 */
    public void setAgentPersonalDeferredCommissionArea(AgentPersonalDeferredCommissionArea value);
    
    /**
     * Get the value of AgentPersonalSalaryAllowanceArea.
     * @return the value of AgentPersonalSalaryAllowanceArea.
	 * @see #setAgentPersonalSalaryAllowanceArea
     */
    @MetaData (size=34, offset=756)
    public AgentPersonalSalaryAllowanceArea getAgentPersonalSalaryAllowanceArea();

    /**
	 * Sets the value of AgentPersonalSalaryAllowanceArea.
	 * @param value the new value of AgentPersonalSalaryAllowanceArea.
	 * @see #getAgentPersonalSalaryAllowanceArea
	 */
    public void setAgentPersonalSalaryAllowanceArea(AgentPersonalSalaryAllowanceArea value);
    
    /**
     * Get the value of AgentPersonalMiscellaneousDeductions.
	 * @return the value of AgentPersonalMiscellaneousDeductions
     */
    @MetaData (size=55, occurrenceCount=10, offset=790)
    public List<AgentPersonalMiscellaneousDeductions> getAgentPersonalMiscellaneousDeductions();
    
    /**
     * Create an new instance of AgentPersonalMiscellaneousDeductionsCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentPersonalMiscellaneousDeductions createAgentPersonalMiscellaneousDeductions() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentPersonalMiscellaneousDeductions list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentPersonalMiscellaneousDeductions(AgentPersonalMiscellaneousDeductions value) throws BusinessObjectException;
    
    
    /**
     * Get the value of lastActivityDate.
     * @return the value of lastActivityDate.
	 * @see #setLastActivityDate
     */
    @MetaData (size=8, scale=0, offset=1340, required=false)
    public Date getLastActivityDate();
    	
    /**
     * Set the value of lastActivityDate.
	 * @param value the new value of lastActivityDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastActivityDate
     */
    public void setLastActivityDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentPersonalPayInformation.
	 * @return the value of AgentPersonalPayInformation
     */
    @MetaData (size=42, occurrenceCount=5, offset=1348)
    public List<AgentPersonalPayInformation> getAgentPersonalPayInformation();
    
    /**
     * Create an new instance of AgentPersonalPayInformationCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentPersonalPayInformation createAgentPersonalPayInformation() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentPersonalPayInformation list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentPersonalPayInformation(AgentPersonalPayInformation value) throws BusinessObjectException;
    
    
    /**
     * Get the value of transitRoutingNumber.
     * @return the value of transitRoutingNumber.
	 * @see #setTransitRoutingNumber
     */
    @MetaData (size=9, scale=0, offset=1558, required=false)
    public String getTransitRoutingNumber();
    	
    /**
     * Set the value of transitRoutingNumber.
	 * @param value the new value of transitRoutingNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTransitRoutingNumber
     */
    public void setTransitRoutingNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of accountNumber.
     * @return the value of accountNumber.
	 * @see #setAccountNumber
     */
    @MetaData (size=68, scale=0, offset=1567, required=false)
    public String getAccountNumber();
    	
    /**
     * Set the value of accountNumber.
	 * @param value the new value of accountNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountNumber
     */
    public void setAccountNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payNameCode.
     * @return the value of payNameCode.
	 * @see #setPayNameCode
     */
    @MetaData (size=1, scale=0, offset=1635, required=false)
    public String getPayNameCode();
    	
    /**
     * Set the value of payNameCode.
	 * @param value the new value of payNameCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayNameCode
     */
    public void setPayNameCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payAddrCode.
     * @return the value of payAddrCode.
	 * @see #setPayAddrCode
     */
    @MetaData (size=1, scale=0, offset=1636, required=false)
    public String getPayAddrCode();
    	
    /**
     * Set the value of payAddrCode.
	 * @param value the new value of payAddrCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayAddrCode
     */
    public void setPayAddrCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentPersonalAchievementArea.
	 * @return the value of AgentPersonalAchievementArea
     */
    @MetaData (size=10, occurrenceCount=15, offset=1637)
    public List<AgentPersonalAchievementArea> getAgentPersonalAchievementArea();
    
    /**
     * Create an new instance of AgentPersonalAchievementAreaCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentPersonalAchievementArea createAgentPersonalAchievementArea() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentPersonalAchievementArea list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentPersonalAchievementArea(AgentPersonalAchievementArea value) throws BusinessObjectException;
    
    
    /**
     * Get the value of userArea1.
     * @return the value of userArea1.
	 * @see #setUserArea1
     */
    @MetaData (size=60, scale=0, offset=1787, required=false)
    public String getUserArea1();
    	
    /**
     * Set the value of userArea1.
	 * @param value the new value of userArea1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea1
     */
    public void setUserArea1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea2.
     * @return the value of userArea2.
	 * @see #setUserArea2
     */
    @MetaData (size=60, scale=0, offset=1847, required=false)
    public String getUserArea2();
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of corpTaxNumber.
     * @return the value of corpTaxNumber.
	 * @see #setCorpTaxNumber
     */
    @MetaData (size=15, scale=0, offset=1907, required=false)
    public String getCorpTaxNumber();
    	
    /**
     * Set the value of corpTaxNumber.
	 * @param value the new value of corpTaxNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorpTaxNumber
     */
    public void setCorpTaxNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of corpTaxSuffix.
     * @return the value of corpTaxSuffix.
	 * @see #setCorpTaxSuffix
     */
    @MetaData (size=1, scale=0, offset=1922, required=false)
    public String getCorpTaxSuffix();
    	
    /**
     * Set the value of corpTaxSuffix.
	 * @param value the new value of corpTaxSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorpTaxSuffix
     */
    public void setCorpTaxSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pendPrimAcctAdjustments.
     * @return the value of pendPrimAcctAdjustments.
	 * @see #setPendPrimAcctAdjustments
     */
    @MetaData (size=11, scale=2, offset=1923, required=false)
    public Double getPendPrimAcctAdjustments();
    	
    /**
     * Set the value of pendPrimAcctAdjustments.
	 * @param value the new value of pendPrimAcctAdjustments.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPendPrimAcctAdjustments
     */
    public void setPendPrimAcctAdjustments(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of netCommissionInd.
     * @return the value of netCommissionInd.
	 * @see #setNetCommissionInd
     */
    @MetaData (size=1, scale=0, offset=1929, required=false)
    public String getNetCommissionInd();
    	
    /**
     * Set the value of netCommissionInd.
	 * @param value the new value of netCommissionInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNetCommissionInd
     */
    public void setNetCommissionInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of netCommEligibilityDate.
     * @return the value of netCommEligibilityDate.
	 * @see #setNetCommEligibilityDate
     */
    @MetaData (size=8, scale=0, offset=1930, required=false)
    public Date getNetCommEligibilityDate();
    	
    /**
     * Set the value of netCommEligibilityDate.
	 * @param value the new value of netCommEligibilityDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNetCommEligibilityDate
     */
    public void setNetCommEligibilityDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of retainedCommBalance.
     * @return the value of retainedCommBalance.
	 * @see #setRetainedCommBalance
     */
    @MetaData (size=11, scale=2, offset=1938, required=false)
    public Double getRetainedCommBalance();
    	
    /**
     * Set the value of retainedCommBalance.
	 * @param value the new value of retainedCommBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRetainedCommBalance
     */
    public void setRetainedCommBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of minCheckOverride.
     * @return the value of minCheckOverride.
	 * @see #setMinCheckOverride
     */
    @MetaData (size=11, scale=2, offset=1944, required=false)
    public Double getMinCheckOverride();
    	
    /**
     * Set the value of minCheckOverride.
	 * @param value the new value of minCheckOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMinCheckOverride
     */
    public void setMinCheckOverride(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of minCheckOverrideInd.
     * @return the value of minCheckOverrideInd.
	 * @see #setMinCheckOverrideInd
     */
    @MetaData (size=1, scale=0, offset=1950, required=false)
    public String getMinCheckOverrideInd();
    	
    /**
     * Set the value of minCheckOverrideInd.
	 * @param value the new value of minCheckOverrideInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMinCheckOverrideInd
     */
    public void setMinCheckOverrideInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nextFileCode.
     * @return the value of nextFileCode.
	 * @see #setNextFileCode
     */
    @MetaData (size=9, scale=0, offset=1951, required=false)
    public Long getNextFileCode();
    	
    /**
     * Set the value of nextFileCode.
	 * @param value the new value of nextFileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextFileCode
     */
    public void setNextFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of regionCode.
     * @return the value of regionCode.
	 * @see #setRegionCode
     */
    @MetaData (size=2, scale=0, offset=1956, required=true, avref="RegionCode")
    public String getRegionCode();
    	
    /**
     * Set the value of regionCode.
	 * @param value the new value of regionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRegionCode
     */
    public void setRegionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ssnVerifyInd.
     * @return the value of ssnVerifyInd.
	 * @see #setSsnVerifyInd
     */
    @MetaData (size=1, scale=0, offset=1958, required=false)
    public String getSsnVerifyInd();
    	
    /**
     * Set the value of ssnVerifyInd.
	 * @param value the new value of ssnVerifyInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSsnVerifyInd
     */
    public void setSsnVerifyInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of termAlert.
     * @return the value of termAlert.
	 * @see #setTermAlert
     */
    @MetaData (size=1, scale=0, offset=1959, required=false)
    public String getTermAlert();
    	
    /**
     * Set the value of termAlert.
	 * @param value the new value of termAlert.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTermAlert
     */
    public void setTermAlert(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAprCount.
     * @return the value of agentAprCount.
	 * @see #setAgentAprCount
     */
    @MetaData (size=5, scale=0, offset=1960, required=false)
    public Long getAgentAprCount();
    	
    /**
     * Set the value of agentAprCount.
	 * @param value the new value of agentAprCount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAprCount
     */
    public void setAgentAprCount(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of agentType.
     * @return the value of agentType.
	 * @see #setAgentType
     */
    @MetaData (size=1, scale=0, offset=1963, required=true, avref="AgentType")
    public String getAgentType();
    	
    /**
     * Set the value of agentType.
	 * @param value the new value of agentType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentType
     */
    public void setAgentType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of overCtrNumber.
     * @return the value of overCtrNumber.
	 * @see #setOverCtrNumber
     */
    @MetaData (size=10, scale=0, offset=1964, required=false)
    public String getOverCtrNumber();
    	
    /**
     * Set the value of overCtrNumber.
	 * @param value the new value of overCtrNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOverCtrNumber
     */
    public void setOverCtrNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentPersonalBrokerDealerData.
	 * @return the value of AgentPersonalBrokerDealerData
     */
    @MetaData (size=66, occurrenceCount=10, offset=1974)
    public List<AgentPersonalBrokerDealerData> getAgentPersonalBrokerDealerData();
    
    /**
     * Create an new instance of AgentPersonalBrokerDealerDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentPersonalBrokerDealerData createAgentPersonalBrokerDealerData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentPersonalBrokerDealerData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentPersonalBrokerDealerData(AgentPersonalBrokerDealerData value) throws BusinessObjectException;
    
    
    /**
     * Get the value of AgentPersonalClientCentricData.
	 * @return the value of AgentPersonalClientCentricData
     */
    @MetaData (size=52, occurrenceCount=50, offset=2634)
    public List<AgentPersonalClientCentricData> getAgentPersonalClientCentricData();
    
    /**
     * Create an new instance of AgentPersonalClientCentricDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentPersonalClientCentricData createAgentPersonalClientCentricData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentPersonalClientCentricData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentPersonalClientCentricData(AgentPersonalClientCentricData value) throws BusinessObjectException;
    
    
    /**
     * Get the value of prefProdEffDate.
     * @return the value of prefProdEffDate.
	 * @see #setPrefProdEffDate
     */
    @MetaData (size=8, scale=0, offset=5234, required=false)
    public Date getPrefProdEffDate();
    	
    /**
     * Set the value of prefProdEffDate.
	 * @param value the new value of prefProdEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPrefProdEffDate
     */
    public void setPrefProdEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of prefProdInd.
     * @return the value of prefProdInd.
	 * @see #setPrefProdInd
     */
    @MetaData (size=1, scale=0, offset=5242, required=false)
    public String getPrefProdInd();
    	
    /**
     * Set the value of prefProdInd.
	 * @param value the new value of prefProdInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPrefProdInd
     */
    public void setPrefProdInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=5243, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of crdNumber.
     * @return the value of crdNumber.
	 * @see #setCrdNumber
     */
    @MetaData (size=9, scale=0, offset=5269, required=false)
    public String getCrdNumber();
    	
    /**
     * Set the value of crdNumber.
	 * @param value the new value of crdNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCrdNumber
     */
    public void setCrdNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nasdLastVerDate.
     * @return the value of nasdLastVerDate.
	 * @see #setNasdLastVerDate
     */
    @MetaData (size=8, scale=0, offset=5278, required=false)
    public Date getNasdLastVerDate();
    	
    /**
     * Set the value of nasdLastVerDate.
	 * @param value the new value of nasdLastVerDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNasdLastVerDate
     */
    public void setNasdLastVerDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of fieldLocation.
     * @return the value of fieldLocation.
	 * @see #setFieldLocation
     */
    @MetaData (size=5, scale=0, offset=5286, required=false)
    public String getFieldLocation();
    	
    /**
     * Set the value of fieldLocation.
	 * @param value the new value of fieldLocation.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFieldLocation
     */
    public void setFieldLocation(String value) throws BusinessObjectException;
    
    /**
     * Get the value of templateInd.
     * @return the value of templateInd.
	 * @see #setTemplateInd
     */
    @MetaData (size=1, scale=0, offset=5291, required=false)
    public String getTemplateInd();
    	
    /**
     * Set the value of templateInd.
	 * @param value the new value of templateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTemplateInd
     */
    public void setTemplateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of maxPolAdvAmt.
     * @return the value of maxPolAdvAmt.
	 * @see #setMaxPolAdvAmt
     */
    @MetaData (size=11, scale=2, offset=5292, required=false)
    public Double getMaxPolAdvAmt();
    	
    /**
     * Set the value of maxPolAdvAmt.
	 * @param value the new value of maxPolAdvAmt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMaxPolAdvAmt
     */
    public void setMaxPolAdvAmt(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of distributionTblTermInd.
     * @return the value of distributionTblTermInd.
	 * @see #setDistributionTblTermInd
     */
    @MetaData (size=1, scale=0, offset=5298, required=false)
    public String getDistributionTblTermInd();
    	
    /**
     * Set the value of distributionTblTermInd.
	 * @param value the new value of distributionTblTermInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistributionTblTermInd
     */
    public void setDistributionTblTermInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of serviceDate.
     * @return the value of serviceDate.
	 * @see #setServiceDate
     */
    @MetaData (size=8, scale=0, offset=5299, required=false)
    public Date getServiceDate();
    	
    /**
     * Set the value of serviceDate.
	 * @param value the new value of serviceDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServiceDate
     */
    public void setServiceDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of eoPolicyNumber.
     * @return the value of eoPolicyNumber.
	 * @see #setEoPolicyNumber
     */
    @MetaData (size=15, scale=0, offset=5307, required=false)
    public String getEoPolicyNumber();
    	
    /**
     * Set the value of eoPolicyNumber.
	 * @param value the new value of eoPolicyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEoPolicyNumber
     */
    public void setEoPolicyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eoEffectiveDate.
     * @return the value of eoEffectiveDate.
	 * @see #setEoEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=5322, required=false)
    public Date getEoEffectiveDate();
    	
    /**
     * Set the value of eoEffectiveDate.
	 * @param value the new value of eoEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEoEffectiveDate
     */
    public void setEoEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of eoEndDate.
     * @return the value of eoEndDate.
	 * @see #setEoEndDate
     */
    @MetaData (size=8, scale=0, offset=5330, required=false)
    public Date getEoEndDate();
    	
    /**
     * Set the value of eoEndDate.
	 * @param value the new value of eoEndDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEoEndDate
     */
    public void setEoEndDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of nationalProdNo.
     * @return the value of nationalProdNo.
	 * @see #setNationalProdNo
     */
    @MetaData (size=10, scale=0, offset=5338, required=false)
    public String getNationalProdNo();
    	
    /**
     * Set the value of nationalProdNo.
	 * @param value the new value of nationalProdNo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNationalProdNo
     */
    public void setNationalProdNo(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eftInd.
     * @return the value of eftInd.
	 * @see #setEftInd
     */
    @MetaData (size=1, scale=0, offset=5348, required=false)
    public String getEftInd();
    	
    /**
     * Set the value of eftInd.
	 * @param value the new value of eftInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEftInd
     */
    public void setEftInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mprNickName.
     * @return the value of mprNickName.
	 * @see #setMprNickName
     */
    @MetaData (size=30, scale=0, offset=5349, required=false)
    public String getMprNickName();
    	
    /**
     * Set the value of mprNickName.
	 * @param value the new value of mprNickName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMprNickName
     */
    public void setMprNickName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mprSpouseName.
     * @return the value of mprSpouseName.
	 * @see #setMprSpouseName
     */
    @MetaData (size=30, scale=0, offset=5379, required=false)
    public String getMprSpouseName();
    	
    /**
     * Set the value of mprSpouseName.
	 * @param value the new value of mprSpouseName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMprSpouseName
     */
    public void setMprSpouseName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mprPodEligibility.
     * @return the value of mprPodEligibility.
	 * @see #setMprPodEligibility
     */
    @MetaData (size=1, scale=0, offset=5409, required=false)
    public String getMprPodEligibility();
    	
    /**
     * Set the value of mprPodEligibility.
	 * @param value the new value of mprPodEligibility.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMprPodEligibility
     */
    public void setMprPodEligibility(String value) throws BusinessObjectException;
    
    /**
     * Get the value of podExclusion.
     * @return the value of podExclusion.
	 * @see #setPodExclusion
     */
    @MetaData (size=1, scale=0, offset=5410, required=false)
    public String getPodExclusion();
    	
    /**
     * Set the value of podExclusion.
	 * @param value the new value of podExclusion.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPodExclusion
     */
    public void setPodExclusion(String value) throws BusinessObjectException;
    
    /**
     * Get the value of priorPodAmount.
     * @return the value of priorPodAmount.
	 * @see #setPriorPodAmount
     */
    @MetaData (size=11, scale=2, offset=5411, required=false)
    public Double getPriorPodAmount();
    	
    /**
     * Set the value of priorPodAmount.
	 * @param value the new value of priorPodAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPriorPodAmount
     */
    public void setPriorPodAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of podOccurrences.
     * @return the value of podOccurrences.
	 * @see #setPodOccurrences
     */
    @MetaData (size=2, scale=0, offset=5417, required=false)
    public Long getPodOccurrences();
    	
    /**
     * Set the value of podOccurrences.
	 * @param value the new value of podOccurrences.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPodOccurrences
     */
    public void setPodOccurrences(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentPersonalAllocationArea.
	 * @return the value of AgentPersonalAllocationArea
     */
    @MetaData (size=88, occurrenceCount=10, offset=5419)
    public List<AgentPersonalAllocationArea> getAgentPersonalAllocationArea();
    
    /**
     * Create an new instance of AgentPersonalAllocationAreaCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentPersonalAllocationArea createAgentPersonalAllocationArea() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentPersonalAllocationArea list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentPersonalAllocationArea(AgentPersonalAllocationArea value) throws BusinessObjectException;
    
    
    /**
     * Get the value of debtMgmtGroupNum.
     * @return the value of debtMgmtGroupNum.
	 * @see #setDebtMgmtGroupNum
     */
    @MetaData (size=9, scale=0, offset=6299, required=false)
    public Long getDebtMgmtGroupNum();
    	
    /**
     * Set the value of debtMgmtGroupNum.
	 * @param value the new value of debtMgmtGroupNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDebtMgmtGroupNum
     */
    public void setDebtMgmtGroupNum(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of debtMgmtGroupInd.
     * @return the value of debtMgmtGroupInd.
	 * @see #setDebtMgmtGroupInd
     */
    @MetaData (size=1, scale=0, offset=6308, required=false)
    public String getDebtMgmtGroupInd();
    	
    /**
     * Set the value of debtMgmtGroupInd.
	 * @param value the new value of debtMgmtGroupInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDebtMgmtGroupInd
     */
    public void setDebtMgmtGroupInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of langPref.
     * @return the value of langPref.
	 * @see #setLangPref
     */
    @MetaData (size=1, scale=0, offset=6309, required=false, avref="LanguagePreference")
    public String getLangPref();
    	
    /**
     * Set the value of langPref.
	 * @param value the new value of langPref.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLangPref
     */
    public void setLangPref(String value) throws BusinessObjectException;
    
    /**
     * Get the value of minEftOverride.
     * @return the value of minEftOverride.
	 * @see #setMinEftOverride
     */
    @MetaData (size=11, scale=2, offset=6310, required=false)
    public Double getMinEftOverride();
    	
    /**
     * Set the value of minEftOverride.
	 * @param value the new value of minEftOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMinEftOverride
     */
    public void setMinEftOverride(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of minEftOverrideInd.
     * @return the value of minEftOverrideInd.
	 * @see #setMinEftOverrideInd
     */
    @MetaData (size=1, scale=0, offset=6316, required=false)
    public String getMinEftOverrideInd();
    	
    /**
     * Set the value of minEftOverrideInd.
	 * @param value the new value of minEftOverrideInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMinEftOverrideInd
     */
    public void setMinEftOverrideInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of doNotMail.
     * @return the value of doNotMail.
	 * @see #setDoNotMail
     */
    @MetaData (size=1, scale=0, offset=6317, required=false)
    public String getDoNotMail();
    	
    /**
     * Set the value of doNotMail.
	 * @param value the new value of doNotMail.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDoNotMail
     */
    public void setDoNotMail(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentIdentifyNum.
     * @return the value of agentIdentifyNum.
	 * @see #setAgentIdentifyNum
     */
    @MetaData (size=15, scale=0, offset=6318, required=false)
    public String getAgentIdentifyNum();
    	
    /**
     * Set the value of agentIdentifyNum.
	 * @param value the new value of agentIdentifyNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentIdentifyNum
     */
    public void setAgentIdentifyNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of entityId.
     * @return the value of entityId.
	 * @see #setEntityId
     */
    @MetaData (size=15, scale=0, offset=6333, required=false)
    public String getEntityId();
    	
    /**
     * Set the value of entityId.
	 * @param value the new value of entityId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEntityId
     */
    public void setEntityId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of salesForceId.
     * @return the value of salesForceId.
	 * @see #setSalesForceId
     */
    @MetaData (size=18, scale=0, offset=6348, required=false)
    public String getSalesForceId();
    	
    /**
     * Set the value of salesForceId.
	 * @param value the new value of salesForceId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSalesForceId
     */
    public void setSalesForceId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statementInd.
     * @return the value of statementInd.
	 * @see #setStatementInd
     */
    @MetaData (size=1, scale=0, offset=6366, required=false, avref="StatementIndicator")
    public String getStatementInd();
    	
    /**
     * Set the value of statementInd.
	 * @param value the new value of statementInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatementInd
     */
    public void setStatementInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of originalCompCode.
     * @return the value of originalCompCode.
	 * @see #setOriginalCompCode
     */
    @MetaData (size=3, scale=0, offset=6367, required=false, avref="OriginalCompCode")
    public String getOriginalCompCode();
    	
    /**
     * Set the value of originalCompCode.
	 * @param value the new value of originalCompCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOriginalCompCode
     */
    public void setOriginalCompCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentPersonalAgentPlan.
	 * @return the value of AgentPersonalAgentPlan
     */
    @MetaData (size=28, occurrenceCount=100, offset=6370)
    public List<AgentPersonalAgentPlan> getAgentPersonalAgentPlan();
    
    /**
     * Create an new instance of AgentPersonalAgentPlanCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentPersonalAgentPlan createAgentPersonalAgentPlan() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentPersonalAgentPlan list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentPersonalAgentPlan(AgentPersonalAgentPlan value) throws BusinessObjectException;
    
    
    /**
     * Get the value of trxPendingInd.
     * @return the value of trxPendingInd.
	 * @see #setTrxPendingInd
     */
    @MetaData (size=1, scale=0, offset=9170, required=false)
    public String getTrxPendingInd();
    	
    /**
     * Set the value of trxPendingInd.
	 * @param value the new value of trxPendingInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrxPendingInd
     */
    public void setTrxPendingInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of deductionCtr.
     * @return the value of deductionCtr.
	 * @see #setDeductionCtr
     */
    @MetaData (size=2, scale=0, offset=9171, required=false)
    public Long getDeductionCtr();
    	
    /**
     * Set the value of deductionCtr.
	 * @param value the new value of deductionCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeductionCtr
     */
    public void setDeductionCtr(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of achievementCtr.
     * @return the value of achievementCtr.
	 * @see #setAchievementCtr
     */
    @MetaData (size=2, scale=0, offset=9173, required=false)
    public Long getAchievementCtr();
    	
    /**
     * Set the value of achievementCtr.
	 * @param value the new value of achievementCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAchievementCtr
     */
    public void setAchievementCtr(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of secAcctCtr.
     * @return the value of secAcctCtr.
	 * @see #setSecAcctCtr
     */
    @MetaData (size=2, scale=0, offset=9175, required=false)
    public Long getSecAcctCtr();
    	
    /**
     * Set the value of secAcctCtr.
	 * @param value the new value of secAcctCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSecAcctCtr
     */
    public void setSecAcctCtr(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of cltCentCtr.
     * @return the value of cltCentCtr.
	 * @see #setCltCentCtr
     */
    @MetaData (size=2, scale=0, offset=9177, required=false)
    public Long getCltCentCtr();
    	
    /**
     * Set the value of cltCentCtr.
	 * @param value the new value of cltCentCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCltCentCtr
     */
    public void setCltCentCtr(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of ecommerceCtr.
     * @return the value of ecommerceCtr.
	 * @see #setEcommerceCtr
     */
    @MetaData (size=2, scale=0, offset=9179, required=false)
    public Long getEcommerceCtr();
    	
    /**
     * Set the value of ecommerceCtr.
	 * @param value the new value of ecommerceCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEcommerceCtr
     */
    public void setEcommerceCtr(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of payInfoCtr.
     * @return the value of payInfoCtr.
	 * @see #setPayInfoCtr
     */
    @MetaData (size=3, scale=0, offset=9181, required=false)
    public Long getPayInfoCtr();
    	
    /**
     * Set the value of payInfoCtr.
	 * @param value the new value of payInfoCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayInfoCtr
     */
    public void setPayInfoCtr(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of agentPlanRecCtr.
     * @return the value of agentPlanRecCtr.
	 * @see #setAgentPlanRecCtr
     */
    @MetaData (size=2, scale=0, offset=9184, required=false)
    public Long getAgentPlanRecCtr();
    	
    /**
     * Set the value of agentPlanRecCtr.
	 * @param value the new value of agentPlanRecCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentPlanRecCtr
     */
    public void setAgentPlanRecCtr(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of cascadingInd.
     * @return the value of cascadingInd.
	 * @see #setCascadingInd
     */
    @MetaData (size=1, scale=0, offset=9186, required=false)
    public String getCascadingInd();
    	
    /**
     * Set the value of cascadingInd.
	 * @param value the new value of cascadingInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCascadingInd
     */
    public void setCascadingInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of achieveCodeInd.
     * @return the value of achieveCodeInd.
	 * @see #setAchieveCodeInd
     */
    @MetaData (size=1, scale=0, offset=9187, required=false)
    public String getAchieveCodeInd();
    	
    /**
     * Set the value of achieveCodeInd.
	 * @param value the new value of achieveCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAchieveCodeInd
     */
    public void setAchieveCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of achieveDateInd.
     * @return the value of achieveDateInd.
	 * @see #setAchieveDateInd
     */
    @MetaData (size=1, scale=0, offset=9188, required=false)
    public String getAchieveDateInd();
    	
    /**
     * Set the value of achieveDateInd.
	 * @param value the new value of achieveDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAchieveDateInd
     */
    public void setAchieveDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of achieveYearsInd.
     * @return the value of achieveYearsInd.
	 * @see #setAchieveYearsInd
     */
    @MetaData (size=1, scale=0, offset=9189, required=false)
    public String getAchieveYearsInd();
    	
    /**
     * Set the value of achieveYearsInd.
	 * @param value the new value of achieveYearsInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAchieveYearsInd
     */
    public void setAchieveYearsInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentStatusInd.
     * @return the value of agentStatusInd.
	 * @see #setAgentStatusInd
     */
    @MetaData (size=1, scale=0, offset=9190, required=false)
    public String getAgentStatusInd();
    	
    /**
     * Set the value of agentStatusInd.
	 * @param value the new value of agentStatusInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentStatusInd
     */
    public void setAgentStatusInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of taxNumberInd.
     * @return the value of taxNumberInd.
	 * @see #setTaxNumberInd
     */
    @MetaData (size=1, scale=0, offset=9191, required=false)
    public String getTaxNumberInd();
    	
    /**
     * Set the value of taxNumberInd.
	 * @param value the new value of taxNumberInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxNumberInd
     */
    public void setTaxNumberInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of taxSuffixInd.
     * @return the value of taxSuffixInd.
	 * @see #setTaxSuffixInd
     */
    @MetaData (size=1, scale=0, offset=9192, required=false)
    public String getTaxSuffixInd();
    	
    /**
     * Set the value of taxSuffixInd.
	 * @param value the new value of taxSuffixInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxSuffixInd
     */
    public void setTaxSuffixInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDateInd.
     * @return the value of effectiveDateInd.
	 * @see #setEffectiveDateInd
     */
    @MetaData (size=1, scale=0, offset=9193, required=false)
    public String getEffectiveDateInd();
    	
    /**
     * Set the value of effectiveDateInd.
	 * @param value the new value of effectiveDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDateInd
     */
    public void setEffectiveDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of genderCodeInd.
     * @return the value of genderCodeInd.
	 * @see #setGenderCodeInd
     */
    @MetaData (size=1, scale=0, offset=9194, required=false)
    public String getGenderCodeInd();
    	
    /**
     * Set the value of genderCodeInd.
	 * @param value the new value of genderCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGenderCodeInd
     */
    public void setGenderCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payNameCodeInd.
     * @return the value of payNameCodeInd.
	 * @see #setPayNameCodeInd
     */
    @MetaData (size=1, scale=0, offset=9195, required=false)
    public String getPayNameCodeInd();
    	
    /**
     * Set the value of payNameCodeInd.
	 * @param value the new value of payNameCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayNameCodeInd
     */
    public void setPayNameCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of producerTypeInd.
     * @return the value of producerTypeInd.
	 * @see #setProducerTypeInd
     */
    @MetaData (size=1, scale=0, offset=9196, required=false)
    public String getProducerTypeInd();
    	
    /**
     * Set the value of producerTypeInd.
	 * @param value the new value of producerTypeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerTypeInd
     */
    public void setProducerTypeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of npnNumberInd.
     * @return the value of npnNumberInd.
	 * @see #setNpnNumberInd
     */
    @MetaData (size=1, scale=0, offset=9197, required=false)
    public String getNpnNumberInd();
    	
    /**
     * Set the value of npnNumberInd.
	 * @param value the new value of npnNumberInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNpnNumberInd
     */
    public void setNpnNumberInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of brkDealerIdInd.
     * @return the value of brkDealerIdInd.
	 * @see #setBrkDealerIdInd
     */
    @MetaData (size=1, scale=0, offset=9198, required=false)
    public String getBrkDealerIdInd();
    	
    /**
     * Set the value of brkDealerIdInd.
	 * @param value the new value of brkDealerIdInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBrkDealerIdInd
     */
    public void setBrkDealerIdInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of crdNumInd.
     * @return the value of crdNumInd.
	 * @see #setCrdNumInd
     */
    @MetaData (size=1, scale=0, offset=9199, required=false)
    public String getCrdNumInd();
    	
    /**
     * Set the value of crdNumInd.
	 * @param value the new value of crdNumInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCrdNumInd
     */
    public void setCrdNumInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of namePrefixInd.
     * @return the value of namePrefixInd.
	 * @see #setNamePrefixInd
     */
    @MetaData (size=1, scale=0, offset=9200, required=false)
    public String getNamePrefixInd();
    	
    /**
     * Set the value of namePrefixInd.
	 * @param value the new value of namePrefixInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNamePrefixInd
     */
    public void setNamePrefixInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of firstNameInd.
     * @return the value of firstNameInd.
	 * @see #setFirstNameInd
     */
    @MetaData (size=1, scale=0, offset=9201, required=false)
    public String getFirstNameInd();
    	
    /**
     * Set the value of firstNameInd.
	 * @param value the new value of firstNameInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFirstNameInd
     */
    public void setFirstNameInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of middleNameInd.
     * @return the value of middleNameInd.
	 * @see #setMiddleNameInd
     */
    @MetaData (size=1, scale=0, offset=9202, required=false)
    public String getMiddleNameInd();
    	
    /**
     * Set the value of middleNameInd.
	 * @param value the new value of middleNameInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMiddleNameInd
     */
    public void setMiddleNameInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastNameInd.
     * @return the value of lastNameInd.
	 * @see #setLastNameInd
     */
    @MetaData (size=1, scale=0, offset=9203, required=false)
    public String getLastNameInd();
    	
    /**
     * Set the value of lastNameInd.
	 * @param value the new value of lastNameInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastNameInd
     */
    public void setLastNameInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nameSuffixInd.
     * @return the value of nameSuffixInd.
	 * @see #setNameSuffixInd
     */
    @MetaData (size=1, scale=0, offset=9204, required=false)
    public String getNameSuffixInd();
    	
    /**
     * Set the value of nameSuffixInd.
	 * @param value the new value of nameSuffixInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNameSuffixInd
     */
    public void setNameSuffixInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of corpNameInd.
     * @return the value of corpNameInd.
	 * @see #setCorpNameInd
     */
    @MetaData (size=1, scale=0, offset=9205, required=false)
    public String getCorpNameInd();
    	
    /**
     * Set the value of corpNameInd.
	 * @param value the new value of corpNameInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorpNameInd
     */
    public void setCorpNameInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyNumberInd.
     * @return the value of agencyNumberInd.
	 * @see #setAgencyNumberInd
     */
    @MetaData (size=1, scale=0, offset=9206, required=false)
    public String getAgencyNumberInd();
    	
    /**
     * Set the value of agencyNumberInd.
	 * @param value the new value of agencyNumberInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyNumberInd
     */
    public void setAgencyNumberInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of regionCodeInd.
     * @return the value of regionCodeInd.
	 * @see #setRegionCodeInd
     */
    @MetaData (size=1, scale=0, offset=9207, required=false)
    public String getRegionCodeInd();
    	
    /**
     * Set the value of regionCodeInd.
	 * @param value the new value of regionCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRegionCodeInd
     */
    public void setRegionCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of birthDateInd.
     * @return the value of birthDateInd.
	 * @see #setBirthDateInd
     */
    @MetaData (size=1, scale=0, offset=9208, required=false)
    public String getBirthDateInd();
    	
    /**
     * Set the value of birthDateInd.
	 * @param value the new value of birthDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBirthDateInd
     */
    public void setBirthDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine1Ind.
     * @return the value of addressLine1Ind.
	 * @see #setAddressLine1Ind
     */
    @MetaData (size=1, scale=0, offset=9209, required=false)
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
    @MetaData (size=1, scale=0, offset=9210, required=false)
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
    @MetaData (size=1, scale=0, offset=9211, required=false)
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
    @MetaData (size=1, scale=0, offset=9212, required=false)
    public String getAddressLine4Ind();
    	
    /**
     * Set the value of addressLine4Ind.
	 * @param value the new value of addressLine4Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine4Ind
     */
    public void setAddressLine4Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cityCodeInd.
     * @return the value of cityCodeInd.
	 * @see #setCityCodeInd
     */
    @MetaData (size=1, scale=0, offset=9213, required=false)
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
    @MetaData (size=1, scale=0, offset=9214, required=false)
    public String getStateCodeInd();
    	
    /**
     * Set the value of stateCodeInd.
	 * @param value the new value of stateCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCodeInd
     */
    public void setStateCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipPrefixInd.
     * @return the value of zipPrefixInd.
	 * @see #setZipPrefixInd
     */
    @MetaData (size=1, scale=0, offset=9215, required=false)
    public String getZipPrefixInd();
    	
    /**
     * Set the value of zipPrefixInd.
	 * @param value the new value of zipPrefixInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipPrefixInd
     */
    public void setZipPrefixInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipSuffixInd.
     * @return the value of zipSuffixInd.
	 * @see #setZipSuffixInd
     */
    @MetaData (size=1, scale=0, offset=9216, required=false)
    public String getZipSuffixInd();
    	
    /**
     * Set the value of zipSuffixInd.
	 * @param value the new value of zipSuffixInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipSuffixInd
     */
    public void setZipSuffixInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countryCodeInd.
     * @return the value of countryCodeInd.
	 * @see #setCountryCodeInd
     */
    @MetaData (size=1, scale=0, offset=9217, required=false)
    public String getCountryCodeInd();
    	
    /**
     * Set the value of countryCodeInd.
	 * @param value the new value of countryCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountryCodeInd
     */
    public void setCountryCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of frequencyCodeInd.
     * @return the value of frequencyCodeInd.
	 * @see #setFrequencyCodeInd
     */
    @MetaData (size=1, scale=0, offset=9218, required=false)
    public String getFrequencyCodeInd();
    	
    /**
     * Set the value of frequencyCodeInd.
	 * @param value the new value of frequencyCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFrequencyCodeInd
     */
    public void setFrequencyCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paymentMethodInd.
     * @return the value of paymentMethodInd.
	 * @see #setPaymentMethodInd
     */
    @MetaData (size=1, scale=0, offset=9219, required=false)
    public String getPaymentMethodInd();
    	
    /**
     * Set the value of paymentMethodInd.
	 * @param value the new value of paymentMethodInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentMethodInd
     */
    public void setPaymentMethodInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statementMethodInd.
     * @return the value of statementMethodInd.
	 * @see #setStatementMethodInd
     */
    @MetaData (size=1, scale=0, offset=9220, required=false)
    public String getStatementMethodInd();
    	
    /**
     * Set the value of statementMethodInd.
	 * @param value the new value of statementMethodInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatementMethodInd
     */
    public void setStatementMethodInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of transRouteNumInd.
     * @return the value of transRouteNumInd.
	 * @see #setTransRouteNumInd
     */
    @MetaData (size=1, scale=0, offset=9221, required=false)
    public String getTransRouteNumInd();
    	
    /**
     * Set the value of transRouteNumInd.
	 * @param value the new value of transRouteNumInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTransRouteNumInd
     */
    public void setTransRouteNumInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of accountNumInd.
     * @return the value of accountNumInd.
	 * @see #setAccountNumInd
     */
    @MetaData (size=1, scale=0, offset=9222, required=false)
    public String getAccountNumInd();
    	
    /**
     * Set the value of accountNumInd.
	 * @param value the new value of accountNumInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountNumInd
     */
    public void setAccountNumInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of maxAdvBalInd.
     * @return the value of maxAdvBalInd.
	 * @see #setMaxAdvBalInd
     */
    @MetaData (size=1, scale=0, offset=9223, required=false)
    public String getMaxAdvBalInd();
    	
    /**
     * Set the value of maxAdvBalInd.
	 * @param value the new value of maxAdvBalInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMaxAdvBalInd
     */
    public void setMaxAdvBalInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advIntRateInd.
     * @return the value of advIntRateInd.
	 * @see #setAdvIntRateInd
     */
    @MetaData (size=1, scale=0, offset=9224, required=false)
    public String getAdvIntRateInd();
    	
    /**
     * Set the value of advIntRateInd.
	 * @param value the new value of advIntRateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvIntRateInd
     */
    public void setAdvIntRateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of netCommIndInd.
     * @return the value of netCommIndInd.
	 * @see #setNetCommIndInd
     */
    @MetaData (size=1, scale=0, offset=9225, required=false)
    public String getNetCommIndInd();
    	
    /**
     * Set the value of netCommIndInd.
	 * @param value the new value of netCommIndInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNetCommIndInd
     */
    public void setNetCommIndInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of netCommEligDateInd.
     * @return the value of netCommEligDateInd.
	 * @see #setNetCommEligDateInd
     */
    @MetaData (size=1, scale=0, offset=9226, required=false)
    public String getNetCommEligDateInd();
    	
    /**
     * Set the value of netCommEligDateInd.
	 * @param value the new value of netCommEligDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNetCommEligDateInd
     */
    public void setNetCommEligDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of protCommLimitInd.
     * @return the value of protCommLimitInd.
	 * @see #setProtCommLimitInd
     */
    @MetaData (size=1, scale=0, offset=9227, required=false)
    public String getProtCommLimitInd();
    	
    /**
     * Set the value of protCommLimitInd.
	 * @param value the new value of protCommLimitInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProtCommLimitInd
     */
    public void setProtCommLimitInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of minCheckOrInd.
     * @return the value of minCheckOrInd.
	 * @see #setMinCheckOrInd
     */
    @MetaData (size=1, scale=0, offset=9228, required=false)
    public String getMinCheckOrInd();
    	
    /**
     * Set the value of minCheckOrInd.
	 * @param value the new value of minCheckOrInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMinCheckOrInd
     */
    public void setMinCheckOrInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of holdCodeInd.
     * @return the value of holdCodeInd.
	 * @see #setHoldCodeInd
     */
    @MetaData (size=1, scale=0, offset=9229, required=false)
    public String getHoldCodeInd();
    	
    /**
     * Set the value of holdCodeInd.
	 * @param value the new value of holdCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHoldCodeInd
     */
    public void setHoldCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of employeeIndInd.
     * @return the value of employeeIndInd.
	 * @see #setEmployeeIndInd
     */
    @MetaData (size=1, scale=0, offset=9230, required=false)
    public String getEmployeeIndInd();
    	
    /**
     * Set the value of employeeIndInd.
	 * @param value the new value of employeeIndInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmployeeIndInd
     */
    public void setEmployeeIndInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eoPolicyInd.
     * @return the value of eoPolicyInd.
	 * @see #setEoPolicyInd
     */
    @MetaData (size=1, scale=0, offset=9231, required=false)
    public String getEoPolicyInd();
    	
    /**
     * Set the value of eoPolicyInd.
	 * @param value the new value of eoPolicyInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEoPolicyInd
     */
    public void setEoPolicyInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eoStartDateInd.
     * @return the value of eoStartDateInd.
	 * @see #setEoStartDateInd
     */
    @MetaData (size=1, scale=0, offset=9232, required=false)
    public String getEoStartDateInd();
    	
    /**
     * Set the value of eoStartDateInd.
	 * @param value the new value of eoStartDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEoStartDateInd
     */
    public void setEoStartDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eoStopDateInd.
     * @return the value of eoStopDateInd.
	 * @see #setEoStopDateInd
     */
    @MetaData (size=1, scale=0, offset=9233, required=false)
    public String getEoStopDateInd();
    	
    /**
     * Set the value of eoStopDateInd.
	 * @param value the new value of eoStopDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEoStopDateInd
     */
    public void setEoStopDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea1Ind.
     * @return the value of userArea1Ind.
	 * @see #setUserArea1Ind
     */
    @MetaData (size=1, scale=0, offset=9234, required=false)
    public String getUserArea1Ind();
    	
    /**
     * Set the value of userArea1Ind.
	 * @param value the new value of userArea1Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea1Ind
     */
    public void setUserArea1Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea2Ind.
     * @return the value of userArea2Ind.
	 * @see #setUserArea2Ind
     */
    @MetaData (size=1, scale=0, offset=9235, required=false)
    public String getUserArea2Ind();
    	
    /**
     * Set the value of userArea2Ind.
	 * @param value the new value of userArea2Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea2Ind
     */
    public void setUserArea2Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of inactiveBeginDateInd.
     * @return the value of inactiveBeginDateInd.
	 * @see #setInactiveBeginDateInd
     */
    @MetaData (size=1, scale=0, offset=9236, required=false)
    public String getInactiveBeginDateInd();
    	
    /**
     * Set the value of inactiveBeginDateInd.
	 * @param value the new value of inactiveBeginDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInactiveBeginDateInd
     */
    public void setInactiveBeginDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of inactiveEndDateInd.
     * @return the value of inactiveEndDateInd.
	 * @see #setInactiveEndDateInd
     */
    @MetaData (size=1, scale=0, offset=9237, required=false)
    public String getInactiveEndDateInd();
    	
    /**
     * Set the value of inactiveEndDateInd.
	 * @param value the new value of inactiveEndDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInactiveEndDateInd
     */
    public void setInactiveEndDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of inactiveReasonCodeInd.
     * @return the value of inactiveReasonCodeInd.
	 * @see #setInactiveReasonCodeInd
     */
    @MetaData (size=1, scale=0, offset=9238, required=false)
    public String getInactiveReasonCodeInd();
    	
    /**
     * Set the value of inactiveReasonCodeInd.
	 * @param value the new value of inactiveReasonCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInactiveReasonCodeInd
     */
    public void setInactiveReasonCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of termDateInd.
     * @return the value of termDateInd.
	 * @see #setTermDateInd
     */
    @MetaData (size=1, scale=0, offset=9239, required=false)
    public String getTermDateInd();
    	
    /**
     * Set the value of termDateInd.
	 * @param value the new value of termDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTermDateInd
     */
    public void setTermDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of termReasonCodeInd.
     * @return the value of termReasonCodeInd.
	 * @see #setTermReasonCodeInd
     */
    @MetaData (size=1, scale=0, offset=9240, required=false)
    public String getTermReasonCodeInd();
    	
    /**
     * Set the value of termReasonCodeInd.
	 * @param value the new value of termReasonCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTermReasonCodeInd
     */
    public void setTermReasonCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payAccountInd.
     * @return the value of payAccountInd.
	 * @see #setPayAccountInd
     */
    @MetaData (size=1, scale=0, offset=9241, required=false)
    public String getPayAccountInd();
    	
    /**
     * Set the value of payAccountInd.
	 * @param value the new value of payAccountInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayAccountInd
     */
    public void setPayAccountInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nickNameInd.
     * @return the value of nickNameInd.
	 * @see #setNickNameInd
     */
    @MetaData (size=1, scale=0, offset=9242, required=false)
    public String getNickNameInd();
    	
    /**
     * Set the value of nickNameInd.
	 * @param value the new value of nickNameInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNickNameInd
     */
    public void setNickNameInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of spouseNameInd.
     * @return the value of spouseNameInd.
	 * @see #setSpouseNameInd
     */
    @MetaData (size=1, scale=0, offset=9243, required=false)
    public String getSpouseNameInd();
    	
    /**
     * Set the value of spouseNameInd.
	 * @param value the new value of spouseNameInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSpouseNameInd
     */
    public void setSpouseNameInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of podEligibilityInd.
     * @return the value of podEligibilityInd.
	 * @see #setPodEligibilityInd
     */
    @MetaData (size=1, scale=0, offset=9244, required=false)
    public String getPodEligibilityInd();
    	
    /**
     * Set the value of podEligibilityInd.
	 * @param value the new value of podEligibilityInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPodEligibilityInd
     */
    public void setPodEligibilityInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of podExclusionInd.
     * @return the value of podExclusionInd.
	 * @see #setPodExclusionInd
     */
    @MetaData (size=1, scale=0, offset=9245, required=false)
    public String getPodExclusionInd();
    	
    /**
     * Set the value of podExclusionInd.
	 * @param value the new value of podExclusionInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPodExclusionInd
     */
    public void setPodExclusionInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eftStatusInd.
     * @return the value of eftStatusInd.
	 * @see #setEftStatusInd
     */
    @MetaData (size=1, scale=0, offset=9246, required=false)
    public String getEftStatusInd();
    	
    /**
     * Set the value of eftStatusInd.
	 * @param value the new value of eftStatusInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEftStatusInd
     */
    public void setEftStatusInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of debtMgmtGroupNumInd.
     * @return the value of debtMgmtGroupNumInd.
	 * @see #setDebtMgmtGroupNumInd
     */
    @MetaData (size=1, scale=0, offset=9247, required=false)
    public String getDebtMgmtGroupNumInd();
    	
    /**
     * Set the value of debtMgmtGroupNumInd.
	 * @param value the new value of debtMgmtGroupNumInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDebtMgmtGroupNumInd
     */
    public void setDebtMgmtGroupNumInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of excludeFromDebtMgmtInd.
     * @return the value of excludeFromDebtMgmtInd.
	 * @see #setExcludeFromDebtMgmtInd
     */
    @MetaData (size=1, scale=0, offset=9248, required=false)
    public String getExcludeFromDebtMgmtInd();
    	
    /**
     * Set the value of excludeFromDebtMgmtInd.
	 * @param value the new value of excludeFromDebtMgmtInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getExcludeFromDebtMgmtInd
     */
    public void setExcludeFromDebtMgmtInd(String value) throws BusinessObjectException;
}
