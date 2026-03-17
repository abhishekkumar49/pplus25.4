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
 * Interface for AMICommissionAddress object.
 */
public interface AMICommissionAddress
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
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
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
     * Get the value of terminationDate.
     * @return the value of terminationDate.
	 * @see #setTerminationDate
     */
    @MetaData (size=8, scale=0, offset=16, required=false)
    public Date getTerminationDate();
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of addressType.
     * @return the value of addressType.
	 * @see #setAddressType
     */
    @MetaData (size=2, scale=0, offset=24, required=false)
    public Long getAddressType();
    	
    /**
     * Set the value of addressType.
	 * @param value the new value of addressType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressType
     */
    public void setAddressType(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of addressTypeAlfa.
     * @return the value of addressTypeAlfa.
	 * @see #setAddressTypeAlfa
     */
    @MetaData (size=2, scale=0, offset=24, required=false)
    public String getAddressTypeAlfa();
    	
    /**
     * Set the value of addressTypeAlfa.
	 * @param value the new value of addressTypeAlfa.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressTypeAlfa
     */
    public void setAddressTypeAlfa(String value) throws BusinessObjectException;
    
    /**
     * Get the value of referCompCode.
     * @return the value of referCompCode.
	 * @see #setReferCompCode
     */
    @MetaData (size=3, scale=0, offset=26, required=false)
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
    @MetaData (size=10, scale=0, offset=29, required=false)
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
    @MetaData (size=4, scale=0, offset=29, required=false)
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
    @MetaData (size=6, scale=0, offset=33, required=false)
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
    @MetaData (size=2, scale=0, offset=39, required=false)
    public Long getReferRecordType();
    	
    /**
     * Set the value of referRecordType.
	 * @param value the new value of referRecordType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferRecordType
     */
    public void setReferRecordType(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of referAddressType.
     * @return the value of referAddressType.
	 * @see #setReferAddressType
     */
    @MetaData (size=2, scale=0, offset=41, required=false)
    public Long getReferAddressType();
    	
    /**
     * Set the value of referAddressType.
	 * @param value the new value of referAddressType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferAddressType
     */
    public void setReferAddressType(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of amiReferCompCodeInd.
     * @return the value of amiReferCompCodeInd.
	 * @see #setAmiReferCompCodeInd
     */
    @MetaData (size=1, scale=0, offset=43, required=false)
    public String getAmiReferCompCodeInd();
    	
    /**
     * Set the value of amiReferCompCodeInd.
	 * @param value the new value of amiReferCompCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiReferCompCodeInd
     */
    public void setAmiReferCompCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiReferAddressIdInd.
     * @return the value of amiReferAddressIdInd.
	 * @see #setAmiReferAddressIdInd
     */
    @MetaData (size=1, scale=0, offset=44, required=false)
    public String getAmiReferAddressIdInd();
    	
    /**
     * Set the value of amiReferAddressIdInd.
	 * @param value the new value of amiReferAddressIdInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiReferAddressIdInd
     */
    public void setAmiReferAddressIdInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiReferRecordTypeInd.
     * @return the value of amiReferRecordTypeInd.
	 * @see #setAmiReferRecordTypeInd
     */
    @MetaData (size=1, scale=0, offset=45, required=false)
    public String getAmiReferRecordTypeInd();
    	
    /**
     * Set the value of amiReferRecordTypeInd.
	 * @param value the new value of amiReferRecordTypeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiReferRecordTypeInd
     */
    public void setAmiReferRecordTypeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiReferAddressTypeInd.
     * @return the value of amiReferAddressTypeInd.
	 * @see #setAmiReferAddressTypeInd
     */
    @MetaData (size=1, scale=0, offset=46, required=false)
    public String getAmiReferAddressTypeInd();
    	
    /**
     * Set the value of amiReferAddressTypeInd.
	 * @param value the new value of amiReferAddressTypeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiReferAddressTypeInd
     */
    public void setAmiReferAddressTypeInd(String value) throws BusinessObjectException;
}
