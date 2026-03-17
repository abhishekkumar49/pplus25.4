package com.csc.fsg.life.pplus.office.bo;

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
 * Interface for AgencyCB object.
 */
public interface AgencyCB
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
     * Get the value of agencyNumber.
     * @return the value of agencyNumber.
	 * @see #setAgencyNumber
     */
    @MetaData (size=6, scale=0, offset=3, required=true)
    public String getAgencyNumber();
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of fillerNines.
     * @return the value of fillerNines.
	 * @see #setFillerNines
     */
    @MetaData (size=8, scale=0, offset=9, required=false)
    public String getFillerNines();
    	
    /**
     * Set the value of fillerNines.
	 * @param value the new value of fillerNines.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFillerNines
     */
    public void setFillerNines(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=17, required=true)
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
    @MetaData (size=8, scale=0, offset=25, required=false)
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
    @MetaData (size=8, scale=0, offset=33, required=false)
    public String getLastChangeOperator();
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyType.
     * @return the value of agencyType.
	 * @see #setAgencyType
     */
    @MetaData (size=1, scale=0, offset=41, required=true, avref="AgencyType")
    public String getAgencyType();
    	
    /**
     * Set the value of agencyType.
	 * @param value the new value of agencyType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyType
     */
    public void setAgencyType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyState.
     * @return the value of agencyState.
	 * @see #setAgencyState
     */
    @MetaData (size=3, scale=0, offset=42, required=false)
    public String getAgencyState();
    	
    /**
     * Set the value of agencyState.
	 * @param value the new value of agencyState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyState
     */
    public void setAgencyState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of managementAgent.
     * @return the value of managementAgent.
	 * @see #setManagementAgent
     */
    @MetaData (size=10, scale=0, offset=45, required=false)
    public String getManagementAgent();
    	
    /**
     * Set the value of managementAgent.
	 * @param value the new value of managementAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getManagementAgent
     */
    public void setManagementAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceInterestRateCode.
     * @return the value of advanceInterestRateCode.
	 * @see #setAdvanceInterestRateCode
     */
    @MetaData (size=2, scale=0, offset=55, required=false, avref="InterestRateCode")
    public String getAdvanceInterestRateCode();
    	
    /**
     * Set the value of advanceInterestRateCode.
	 * @param value the new value of advanceInterestRateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceInterestRateCode
     */
    public void setAdvanceInterestRateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of secondaryInterestRateCode.
     * @return the value of secondaryInterestRateCode.
	 * @see #setSecondaryInterestRateCode
     */
    @MetaData (size=2, scale=0, offset=57, required=false, avref="InterestRateCode")
    public String getSecondaryInterestRateCode();
    	
    /**
     * Set the value of secondaryInterestRateCode.
	 * @param value the new value of secondaryInterestRateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSecondaryInterestRateCode
     */
    public void setSecondaryInterestRateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyName.
     * @return the value of agencyName.
	 * @see #setAgencyName
     */
    @MetaData (size=80, scale=0, offset=59, required=true)
    public String getAgencyName();
    	
    /**
     * Set the value of agencyName.
	 * @param value the new value of agencyName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyName
     */
    public void setAgencyName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine1.
     * @return the value of addressLine1.
	 * @see #setAddressLine1
     */
    @MetaData (size=35, scale=0, offset=139, required=true)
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
    @MetaData (size=35, scale=0, offset=174, required=false)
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
    @MetaData (size=35, scale=0, offset=209, required=false)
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
    @MetaData (size=35, scale=0, offset=244, required=false)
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
    @MetaData (size=35, scale=0, offset=279, required=false)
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
    @MetaData (size=30, scale=0, offset=279, required=true)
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
    @MetaData (size=3, scale=0, offset=309, required=true, avref="StateCode")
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
    @MetaData (size=15, scale=0, offset=314, required=false)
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
    @MetaData (size=5, scale=0, offset=314, required=false)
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
    @MetaData (size=4, scale=0, offset=319, required=false)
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
    @MetaData (size=2, scale=0, offset=329, required=false, avref="CountryCode")
    public String getCountryCode();
    	
    /**
     * Set the value of countryCode.
	 * @param value the new value of countryCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountryCode
     */
    public void setCountryCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea1.
     * @return the value of userArea1.
	 * @see #setUserArea1
     */
    @MetaData (size=60, scale=0, offset=331, required=false)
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
    @MetaData (size=60, scale=0, offset=391, required=false)
    public String getUserArea2();
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeDate.
     * @return the value of lastChangeDate.
	 * @see #setLastChangeDate
     */
    @MetaData (size=8, scale=0, offset=451, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of aprCounter.
     * @return the value of aprCounter.
	 * @see #setAprCounter
     */
    @MetaData (size=7, scale=0, offset=459, required=false)
    public Long getAprCounter();
    	
    /**
     * Set the value of aprCounter.
	 * @param value the new value of aprCounter.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAprCounter
     */
    public void setAprCounter(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of dartTranslate.
     * @return the value of dartTranslate.
	 * @see #setDartTranslate
     */
    @MetaData (size=5, scale=0, offset=463, required=false)
    public String getDartTranslate();
    	
    /**
     * Set the value of dartTranslate.
	 * @param value the new value of dartTranslate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDartTranslate
     */
    public void setDartTranslate(String value) throws BusinessObjectException;
    
    /**
     * Get the value of dartEffectiveDate.
     * @return the value of dartEffectiveDate.
	 * @see #setDartEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=468, required=false)
    public Date getDartEffectiveDate();
    	
    /**
     * Set the value of dartEffectiveDate.
	 * @param value the new value of dartEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDartEffectiveDate
     */
    public void setDartEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of dartTerminDate.
     * @return the value of dartTerminDate.
	 * @see #setDartTerminDate
     */
    @MetaData (size=8, scale=0, offset=476, required=false)
    public Date getDartTerminDate();
    	
    /**
     * Set the value of dartTerminDate.
	 * @param value the new value of dartTerminDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDartTerminDate
     */
    public void setDartTerminDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of addressCounter.
     * @return the value of addressCounter.
	 * @see #setAddressCounter
     */
    @MetaData (size=2, scale=0, offset=484, required=false)
    public Long getAddressCounter();
    	
    /**
     * Set the value of addressCounter.
	 * @param value the new value of addressCounter.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressCounter
     */
    public void setAddressCounter(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=496, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of AgencyCBClientCentricData.
	 * @return the value of AgencyCBClientCentricData
     */
    @MetaData (size=52, occurrenceCount=50, offset=522)
    public List<AgencyCBClientCentricData> getAgencyCBClientCentricData();
    
    /**
     * Create an new instance of AgencyCBClientCentricDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgencyCBClientCentricData createAgencyCBClientCentricData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgencyCBClientCentricData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgencyCBClientCentricData(AgencyCBClientCentricData value) throws BusinessObjectException;
    
    
    /**
     * Get the value of agencyNameInd.
     * @return the value of agencyNameInd.
	 * @see #setAgencyNameInd
     */
    @MetaData (size=1, scale=0, offset=3122, required=false)
    public String getAgencyNameInd();
    	
    /**
     * Set the value of agencyNameInd.
	 * @param value the new value of agencyNameInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyNameInd
     */
    public void setAgencyNameInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyTypeInd.
     * @return the value of agencyTypeInd.
	 * @see #setAgencyTypeInd
     */
    @MetaData (size=1, scale=0, offset=3123, required=false)
    public String getAgencyTypeInd();
    	
    /**
     * Set the value of agencyTypeInd.
	 * @param value the new value of agencyTypeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyTypeInd
     */
    public void setAgencyTypeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDateInd.
     * @return the value of effectiveDateInd.
	 * @see #setEffectiveDateInd
     */
    @MetaData (size=1, scale=0, offset=3124, required=false)
    public String getEffectiveDateInd();
    	
    /**
     * Set the value of effectiveDateInd.
	 * @param value the new value of effectiveDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDateInd
     */
    public void setEffectiveDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationDateInd.
     * @return the value of terminationDateInd.
	 * @see #setTerminationDateInd
     */
    @MetaData (size=1, scale=0, offset=3125, required=false)
    public String getTerminationDateInd();
    	
    /**
     * Set the value of terminationDateInd.
	 * @param value the new value of terminationDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationDateInd
     */
    public void setTerminationDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of dartTranslateInd.
     * @return the value of dartTranslateInd.
	 * @see #setDartTranslateInd
     */
    @MetaData (size=1, scale=0, offset=3126, required=false)
    public String getDartTranslateInd();
    	
    /**
     * Set the value of dartTranslateInd.
	 * @param value the new value of dartTranslateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDartTranslateInd
     */
    public void setDartTranslateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of dartEffectiveDateInd.
     * @return the value of dartEffectiveDateInd.
	 * @see #setDartEffectiveDateInd
     */
    @MetaData (size=1, scale=0, offset=3127, required=false)
    public String getDartEffectiveDateInd();
    	
    /**
     * Set the value of dartEffectiveDateInd.
	 * @param value the new value of dartEffectiveDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDartEffectiveDateInd
     */
    public void setDartEffectiveDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of dartTerminDateInd.
     * @return the value of dartTerminDateInd.
	 * @see #setDartTerminDateInd
     */
    @MetaData (size=1, scale=0, offset=3128, required=false)
    public String getDartTerminDateInd();
    	
    /**
     * Set the value of dartTerminDateInd.
	 * @param value the new value of dartTerminDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDartTerminDateInd
     */
    public void setDartTerminDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of managementAgentInd.
     * @return the value of managementAgentInd.
	 * @see #setManagementAgentInd
     */
    @MetaData (size=1, scale=0, offset=3129, required=false)
    public String getManagementAgentInd();
    	
    /**
     * Set the value of managementAgentInd.
	 * @param value the new value of managementAgentInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getManagementAgentInd
     */
    public void setManagementAgentInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceInterestRateInd.
     * @return the value of advanceInterestRateInd.
	 * @see #setAdvanceInterestRateInd
     */
    @MetaData (size=1, scale=0, offset=3130, required=false)
    public String getAdvanceInterestRateInd();
    	
    /**
     * Set the value of advanceInterestRateInd.
	 * @param value the new value of advanceInterestRateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceInterestRateInd
     */
    public void setAdvanceInterestRateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of secondaryInterestRateInd.
     * @return the value of secondaryInterestRateInd.
	 * @see #setSecondaryInterestRateInd
     */
    @MetaData (size=1, scale=0, offset=3131, required=false)
    public String getSecondaryInterestRateInd();
    	
    /**
     * Set the value of secondaryInterestRateInd.
	 * @param value the new value of secondaryInterestRateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSecondaryInterestRateInd
     */
    public void setSecondaryInterestRateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea1Ind.
     * @return the value of userArea1Ind.
	 * @see #setUserArea1Ind
     */
    @MetaData (size=1, scale=0, offset=3132, required=false)
    public String getUserArea1Ind();
    	
    /**
     * Set the value of userArea1Ind.
	 * @param value the new value of userArea1Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea1Ind
     */
    public void setUserArea1Ind(String value) throws BusinessObjectException;
}
