package com.csc.fsg.life.pplus.policy.bo;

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
 * Interface for PolicyCommissionServicingAgentsInfo object.
 */
public interface PolicyCommissionServicingAgentsInfo
	extends UserContextAware  

{
    
    /**
     * Get the value of servicingAgentId.
     * @return the value of servicingAgentId.
	 * @see #setServicingAgentId
     */
    @MetaData (size=10, scale=0, offset=0, required=false)
    public String getServicingAgentId();
    	
    /**
     * Set the value of servicingAgentId.
	 * @param value the new value of servicingAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServicingAgentId
     */
    public void setServicingAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of servicingAgentProfile.
     * @return the value of servicingAgentProfile.
	 * @see #setServicingAgentProfile
     */
    @MetaData (size=3, scale=0, offset=10, required=false)
    public String getServicingAgentProfile();
    	
    /**
     * Set the value of servicingAgentProfile.
	 * @param value the new value of servicingAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServicingAgentProfile
     */
    public void setServicingAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of servProdEffDate.
     * @return the value of servProdEffDate.
	 * @see #setServProdEffDate
     */
    @MetaData (size=8, scale=0, offset=13, required=false)
    public Date getServProdEffDate();
    	
    /**
     * Set the value of servProdEffDate.
	 * @param value the new value of servProdEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServProdEffDate
     */
    public void setServProdEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of servProdTermDate.
     * @return the value of servProdTermDate.
	 * @see #setServProdTermDate
     */
    @MetaData (size=8, scale=0, offset=21, required=false)
    public Date getServProdTermDate();
    	
    /**
     * Set the value of servProdTermDate.
	 * @param value the new value of servProdTermDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServProdTermDate
     */
    public void setServProdTermDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of defaultServProd.
     * @return the value of defaultServProd.
	 * @see #setDefaultServProd
     */
    @MetaData (size=1, scale=0, offset=29, required=false)
    public String getDefaultServProd();
    	
    /**
     * Set the value of defaultServProd.
	 * @param value the new value of defaultServProd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDefaultServProd
     */
    public void setDefaultServProd(String value) throws BusinessObjectException;
}
