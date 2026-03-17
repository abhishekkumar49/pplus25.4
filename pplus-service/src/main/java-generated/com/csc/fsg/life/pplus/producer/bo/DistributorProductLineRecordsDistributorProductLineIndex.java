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
 * Interface for DistributorProductLineRecordsDistributorProductLineIndex object.
 */
public interface DistributorProductLineRecordsDistributorProductLineIndex
	extends UserContextAware  

{
    
    /**
     * Get the value of distributorTaxId.
     * @return the value of distributorTaxId.
	 * @see #setDistributorTaxId
     */
    @MetaData (size=10, scale=0, offset=0, required=false)
    public String getDistributorTaxId();
    	
    /**
     * Set the value of distributorTaxId.
	 * @param value the new value of distributorTaxId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistributorTaxId
     */
    public void setDistributorTaxId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distributorName.
     * @return the value of distributorName.
	 * @see #setDistributorName
     */
    @MetaData (size=105, scale=0, offset=10, required=false)
    public String getDistributorName();
    	
    /**
     * Set the value of distributorName.
	 * @param value the new value of distributorName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistributorName
     */
    public void setDistributorName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distributorProductLine.
     * @return the value of distributorProductLine.
	 * @see #setDistributorProductLine
     */
    @MetaData (size=2, scale=0, offset=115, required=true, avref="ProductLine")
    public String getDistributorProductLine();
    	
    /**
     * Set the value of distributorProductLine.
	 * @param value the new value of distributorProductLine.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistributorProductLine
     */
    public void setDistributorProductLine(String value) throws BusinessObjectException;
}
