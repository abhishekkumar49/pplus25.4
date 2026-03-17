package com.csc.fsg.life.pplus.arch.bo;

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
 * Interface for NameSearchSearchReturn object.
 */
public interface NameSearchSearchReturn
	extends UserContextAware  

{
    
    /**
     * Get the value of corporateName.
     * @return the value of corporateName.
	 * @see #setCorporateName
     */
    @MetaData (size=80, scale=0, offset=0, required=false)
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
    @MetaData (size=80, scale=0, offset=80, required=false)
    public String getAgencyName();
    	
    /**
     * Set the value of agencyName.
	 * @param value the new value of agencyName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyName
     */
    public void setAgencyName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastName.
     * @return the value of lastName.
	 * @see #setLastName
     */
    @MetaData (size=35, scale=0, offset=160, required=false)
    public String getLastName();
    	
    /**
     * Set the value of lastName.
	 * @param value the new value of lastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastName
     */
    public void setLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of middleName.
     * @return the value of middleName.
	 * @see #setMiddleName
     */
    @MetaData (size=25, scale=0, offset=195, required=false)
    public String getMiddleName();
    	
    /**
     * Set the value of middleName.
	 * @param value the new value of middleName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMiddleName
     */
    public void setMiddleName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of firstName.
     * @return the value of firstName.
	 * @see #setFirstName
     */
    @MetaData (size=25, scale=0, offset=220, required=false)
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
    @MetaData (size=10, scale=0, offset=245, required=false)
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
    @MetaData (size=10, scale=0, offset=255, required=false)
    public String getNameSuffix();
    	
    /**
     * Set the value of nameSuffix.
	 * @param value the new value of nameSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNameSuffix
     */
    public void setNameSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=265, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of officeId.
     * @return the value of officeId.
	 * @see #setOfficeId
     */
    @MetaData (size=6, scale=0, offset=275, required=false)
    public String getOfficeId();
    	
    /**
     * Set the value of officeId.
	 * @param value the new value of officeId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOfficeId
     */
    public void setOfficeId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of recordType.
     * @return the value of recordType.
	 * @see #setRecordType
     */
    @MetaData (size=2, scale=0, offset=281, required=false)
    public Long getRecordType();
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRecordType
     */
    public void setRecordType(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of aprNameType.
     * @return the value of aprNameType.
	 * @see #setAprNameType
     */
    @MetaData (size=2, scale=0, offset=283, required=false, avref="ProdNameType")
    public String getAprNameType();
    	
    /**
     * Set the value of aprNameType.
	 * @param value the new value of aprNameType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAprNameType
     */
    public void setAprNameType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of indvCorpAgcyInd.
     * @return the value of indvCorpAgcyInd.
	 * @see #setIndvCorpAgcyInd
     */
    @MetaData (size=1, scale=0, offset=285, required=false)
    public String getIndvCorpAgcyInd();
    	
    /**
     * Set the value of indvCorpAgcyInd.
	 * @param value the new value of indvCorpAgcyInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIndvCorpAgcyInd
     */
    public void setIndvCorpAgcyInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=286, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of taxNumber.
     * @return the value of taxNumber.
	 * @see #setTaxNumber
     */
    @MetaData (size=15, scale=0, offset=289, required=false)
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
    @MetaData (size=1, scale=0, offset=304, required=false)
    public String getTaxSuffix();
    	
    /**
     * Set the value of taxSuffix.
	 * @param value the new value of taxSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxSuffix
     */
    public void setTaxSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of corpTaxNumber.
     * @return the value of corpTaxNumber.
	 * @see #setCorpTaxNumber
     */
    @MetaData (size=15, scale=0, offset=305, required=false)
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
    @MetaData (size=1, scale=0, offset=320, required=false)
    public String getCorpTaxSuffix();
    	
    /**
     * Set the value of corpTaxSuffix.
	 * @param value the new value of corpTaxSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorpTaxSuffix
     */
    public void setCorpTaxSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of city.
     * @return the value of city.
	 * @see #setCity
     */
    @MetaData (size=40, scale=0, offset=321, required=false)
    public String getCity();
    	
    /**
     * Set the value of city.
	 * @param value the new value of city.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCity
     */
    public void setCity(String value) throws BusinessObjectException;
}
