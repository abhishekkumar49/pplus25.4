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
 * Interface for AgentCommissionTemplatesAcrDataFlexCompData object.
 */
public interface AgentCommissionTemplatesAcrDataFlexCompData
	extends UserContextAware  

{
    
    /**
     * Get the value of productGrouping.
     * @return the value of productGrouping.
	 * @see #setProductGrouping
     */
    @MetaData (size=2, scale=0, offset=0, required=false)
    public String getProductGrouping();
    	
    /**
     * Set the value of productGrouping.
	 * @param value the new value of productGrouping.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductGrouping
     */
    public void setProductGrouping(String value) throws BusinessObjectException;
    
    /**
     * Get the value of flexCompSchemaType.
     * @return the value of flexCompSchemaType.
	 * @see #setFlexCompSchemaType
     */
    @MetaData (size=2, scale=0, offset=2, required=false)
    public String getFlexCompSchemaType();
    	
    /**
     * Set the value of flexCompSchemaType.
	 * @param value the new value of flexCompSchemaType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFlexCompSchemaType
     */
    public void setFlexCompSchemaType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of flexCompSchemaId.
     * @return the value of flexCompSchemaId.
	 * @see #setFlexCompSchemaId
     */
    @MetaData (size=9, scale=0, offset=4, required=false)
    public Long getFlexCompSchemaId();
    	
    /**
     * Set the value of flexCompSchemaId.
	 * @param value the new value of flexCompSchemaId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFlexCompSchemaId
     */
    public void setFlexCompSchemaId(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of flexCompSchemaIdAlfa.
     * @return the value of flexCompSchemaIdAlfa.
	 * @see #setFlexCompSchemaIdAlfa
     */
    @MetaData (size=9, scale=0, offset=4, required=false)
    public String getFlexCompSchemaIdAlfa();
    	
    /**
     * Set the value of flexCompSchemaIdAlfa.
	 * @param value the new value of flexCompSchemaIdAlfa.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFlexCompSchemaIdAlfa
     */
    public void setFlexCompSchemaIdAlfa(String value) throws BusinessObjectException;
}
