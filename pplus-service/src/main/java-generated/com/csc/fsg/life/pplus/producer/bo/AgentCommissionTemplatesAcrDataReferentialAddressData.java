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
 * Interface for AgentCommissionTemplatesAcrDataReferentialAddressData object.
 */
public interface AgentCommissionTemplatesAcrDataReferentialAddressData
	extends UserContextAware  

{
    
    /**
     * Get the value of addressType.
     * @return the value of addressType.
	 * @see #setAddressType
     */
    @MetaData (size=2, scale=0, offset=0, required=false)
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
    @MetaData (size=2, scale=0, offset=0, required=false)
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
    @MetaData (size=3, scale=0, offset=2, required=false)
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
    @MetaData (size=10, scale=0, offset=5, required=false)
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
    @MetaData (size=4, scale=0, offset=5, required=false)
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
    @MetaData (size=6, scale=0, offset=9, required=false)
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
    @MetaData (size=2, scale=0, offset=15, required=false)
    public Long getReferRecordType();
    	
    /**
     * Set the value of referRecordType.
	 * @param value the new value of referRecordType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferRecordType
     */
    public void setReferRecordType(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of referRecordTypeAlfa.
     * @return the value of referRecordTypeAlfa.
	 * @see #setReferRecordTypeAlfa
     */
    @MetaData (size=2, scale=0, offset=15, required=false)
    public String getReferRecordTypeAlfa();
    	
    /**
     * Set the value of referRecordTypeAlfa.
	 * @param value the new value of referRecordTypeAlfa.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferRecordTypeAlfa
     */
    public void setReferRecordTypeAlfa(String value) throws BusinessObjectException;
    
    /**
     * Get the value of referAddressType.
     * @return the value of referAddressType.
	 * @see #setReferAddressType
     */
    @MetaData (size=2, scale=0, offset=17, required=false)
    public Long getReferAddressType();
    	
    /**
     * Set the value of referAddressType.
	 * @param value the new value of referAddressType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferAddressType
     */
    public void setReferAddressType(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of referAddressTypeAlfa.
     * @return the value of referAddressTypeAlfa.
	 * @see #setReferAddressTypeAlfa
     */
    @MetaData (size=2, scale=0, offset=17, required=false)
    public String getReferAddressTypeAlfa();
    	
    /**
     * Set the value of referAddressTypeAlfa.
	 * @param value the new value of referAddressTypeAlfa.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferAddressTypeAlfa
     */
    public void setReferAddressTypeAlfa(String value) throws BusinessObjectException;
}
