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
 * Interface for ProducerAlternateNamesNameRecords object.
 */
public interface ProducerAlternateNamesNameRecords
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
     * Get the value of recordId.
     * @return the value of recordId.
	 * @see #setRecordId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getRecordId();
    	
    /**
     * Set the value of recordId.
	 * @param value the new value of recordId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRecordId
     */
    public void setRecordId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nameSpace.
     * @return the value of nameSpace.
	 * @see #setNameSpace
     */
    @MetaData (size=4, scale=0, offset=3, required=false)
    public String getNameSpace();
    	
    /**
     * Set the value of nameSpace.
	 * @param value the new value of nameSpace.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNameSpace
     */
    public void setNameSpace(String value) throws BusinessObjectException;
    
    /**
     * Get the value of testNameAgency.
     * @return the value of testNameAgency.
	 * @see #setTestNameAgency
     */
    @MetaData (size=6, scale=0, offset=7, required=false)
    public String getTestNameAgency();
    	
    /**
     * Set the value of testNameAgency.
	 * @param value the new value of testNameAgency.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTestNameAgency
     */
    public void setTestNameAgency(String value) throws BusinessObjectException;
    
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
     * Get the value of aprNameTypeR.
     * @return the value of aprNameTypeR.
	 * @see #setAprNameTypeR
     */
    @MetaData (size=2, scale=0, offset=15, required=false, avref="ProdNameType")
    public String getAprNameTypeR();
    	
    /**
     * Set the value of aprNameTypeR.
	 * @param value the new value of aprNameTypeR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAprNameTypeR
     */
    public void setAprNameTypeR(String value) throws BusinessObjectException;
    
    /**
     * Get the value of aprNameType.
     * @return the value of aprNameType.
	 * @see #setAprNameType
     */
    @MetaData (size=2, scale=0, offset=15, required=false)
    public Long getAprNameType();
    	
    /**
     * Set the value of aprNameType.
	 * @param value the new value of aprNameType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAprNameType
     */
    public void setAprNameType(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of indvCorpAgcyInd.
     * @return the value of indvCorpAgcyInd.
	 * @see #setIndvCorpAgcyInd
     */
    @MetaData (size=1, scale=0, offset=17, required=false)
    public String getIndvCorpAgcyInd();
    	
    /**
     * Set the value of indvCorpAgcyInd.
	 * @param value the new value of indvCorpAgcyInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIndvCorpAgcyInd
     */
    public void setIndvCorpAgcyInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of prefix.
     * @return the value of prefix.
	 * @see #setPrefix
     */
    @MetaData (size=10, scale=0, offset=18, required=false)
    public String getPrefix();
    	
    /**
     * Set the value of prefix.
	 * @param value the new value of prefix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPrefix
     */
    public void setPrefix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of firstName.
     * @return the value of firstName.
	 * @see #setFirstName
     */
    @MetaData (size=25, scale=0, offset=28, required=false)
    public String getFirstName();
    	
    /**
     * Set the value of firstName.
	 * @param value the new value of firstName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFirstName
     */
    public void setFirstName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of middleName.
     * @return the value of middleName.
	 * @see #setMiddleName
     */
    @MetaData (size=25, scale=0, offset=53, required=false)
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
    @MetaData (size=35, scale=0, offset=78, required=false)
    public String getLastName();
    	
    /**
     * Set the value of lastName.
	 * @param value the new value of lastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastName
     */
    public void setLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of suffix.
     * @return the value of suffix.
	 * @see #setSuffix
     */
    @MetaData (size=10, scale=0, offset=113, required=false)
    public String getSuffix();
    	
    /**
     * Set the value of suffix.
	 * @param value the new value of suffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSuffix
     */
    public void setSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of corporateName.
     * @return the value of corporateName.
	 * @see #setCorporateName
     */
    @MetaData (size=80, scale=0, offset=123, required=false)
    public String getCorporateName();
    	
    /**
     * Set the value of corporateName.
	 * @param value the new value of corporateName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorporateName
     */
    public void setCorporateName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyName.
     * @return the value of agencyName.
	 * @see #setAgencyName
     */
    @MetaData (size=80, scale=0, offset=203, required=false)
    public String getAgencyName();
    	
    /**
     * Set the value of agencyName.
	 * @param value the new value of agencyName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyName
     */
    public void setAgencyName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of formattedProducerName.
     * @return the value of formattedProducerName.
	 * @see #setFormattedProducerName
     */
    @MetaData (size=109, scale=0, offset=283, required=false)
    public String getFormattedProducerName();
    	
    /**
     * Set the value of formattedProducerName.
	 * @param value the new value of formattedProducerName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFormattedProducerName
     */
    public void setFormattedProducerName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChgOperator.
     * @return the value of lastChgOperator.
	 * @see #setLastChgOperator
     */
    @MetaData (size=8, scale=0, offset=392, required=false)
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
    @MetaData (size=8, scale=0, offset=400, required=false)
    public Date getLastChgDate();
    	
    /**
     * Set the value of lastChgDate.
	 * @param value the new value of lastChgDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChgDate
     */
    public void setLastChgDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=408, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiIndvCorpInd.
     * @return the value of amiIndvCorpInd.
	 * @see #setAmiIndvCorpInd
     */
    @MetaData (size=1, scale=0, offset=434, required=false)
    public String getAmiIndvCorpInd();
    	
    /**
     * Set the value of amiIndvCorpInd.
	 * @param value the new value of amiIndvCorpInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiIndvCorpInd
     */
    public void setAmiIndvCorpInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of prefixInd.
     * @return the value of prefixInd.
	 * @see #setPrefixInd
     */
    @MetaData (size=1, scale=0, offset=435, required=false)
    public String getPrefixInd();
    	
    /**
     * Set the value of prefixInd.
	 * @param value the new value of prefixInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPrefixInd
     */
    public void setPrefixInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of firstNameInd.
     * @return the value of firstNameInd.
	 * @see #setFirstNameInd
     */
    @MetaData (size=1, scale=0, offset=436, required=false)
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
    @MetaData (size=1, scale=0, offset=437, required=false)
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
    @MetaData (size=1, scale=0, offset=438, required=false)
    public String getLastNameInd();
    	
    /**
     * Set the value of lastNameInd.
	 * @param value the new value of lastNameInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastNameInd
     */
    public void setLastNameInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of suffixInd.
     * @return the value of suffixInd.
	 * @see #setSuffixInd
     */
    @MetaData (size=1, scale=0, offset=439, required=false)
    public String getSuffixInd();
    	
    /**
     * Set the value of suffixInd.
	 * @param value the new value of suffixInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSuffixInd
     */
    public void setSuffixInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of corporateNameInd.
     * @return the value of corporateNameInd.
	 * @see #setCorporateNameInd
     */
    @MetaData (size=1, scale=0, offset=440, required=false)
    public String getCorporateNameInd();
    	
    /**
     * Set the value of corporateNameInd.
	 * @param value the new value of corporateNameInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorporateNameInd
     */
    public void setCorporateNameInd(String value) throws BusinessObjectException;
}
