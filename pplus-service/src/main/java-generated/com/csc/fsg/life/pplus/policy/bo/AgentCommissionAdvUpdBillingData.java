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
 * Interface for AgentCommissionAdvUpdBillingData object.
 */
public interface AgentCommissionAdvUpdBillingData
	extends UserContextAware  

{
    
    /**
     * Get the value of advUpdateBilling.
     * @return the value of advUpdateBilling.
	 * @see #setAdvUpdateBilling
     */
    @MetaData (size=1, scale=0, offset=0, required=false)
    public String getAdvUpdateBilling();
    	
    /**
     * Set the value of advUpdateBilling.
	 * @param value the new value of advUpdateBilling.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvUpdateBilling
     */
    public void setAdvUpdateBilling(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advHierLevel.
     * @return the value of advHierLevel.
	 * @see #setAdvHierLevel
     */
    @MetaData (size=2, scale=0, offset=1, required=false)
    public Long getAdvHierLevel();
    	
    /**
     * Set the value of advHierLevel.
	 * @param value the new value of advHierLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvHierLevel
     */
    public void setAdvHierLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of advAgentId.
     * @return the value of advAgentId.
	 * @see #setAdvAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getAdvAgentId();
    	
    /**
     * Set the value of advAgentId.
	 * @param value the new value of advAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvAgentId
     */
    public void setAdvAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advAgentProfile.
     * @return the value of advAgentProfile.
	 * @see #setAdvAgentProfile
     */
    @MetaData (size=3, scale=0, offset=13, required=false)
    public String getAdvAgentProfile();
    	
    /**
     * Set the value of advAgentProfile.
	 * @param value the new value of advAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvAgentProfile
     */
    public void setAdvAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advSuperiorAgentId.
     * @return the value of advSuperiorAgentId.
	 * @see #setAdvSuperiorAgentId
     */
    @MetaData (size=10, scale=0, offset=16, required=false)
    public String getAdvSuperiorAgentId();
    	
    /**
     * Set the value of advSuperiorAgentId.
	 * @param value the new value of advSuperiorAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvSuperiorAgentId
     */
    public void setAdvSuperiorAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advSuperiorAgentProfile.
     * @return the value of advSuperiorAgentProfile.
	 * @see #setAdvSuperiorAgentProfile
     */
    @MetaData (size=3, scale=0, offset=26, required=false)
    public String getAdvSuperiorAgentProfile();
    	
    /**
     * Set the value of advSuperiorAgentProfile.
	 * @param value the new value of advSuperiorAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvSuperiorAgentProfile
     */
    public void setAdvSuperiorAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advEffectiveDte.
     * @return the value of advEffectiveDte.
	 * @see #setAdvEffectiveDte
     */
    @MetaData (size=8, scale=0, offset=29, required=false)
    public Date getAdvEffectiveDte();
    	
    /**
     * Set the value of advEffectiveDte.
	 * @param value the new value of advEffectiveDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvEffectiveDte
     */
    public void setAdvEffectiveDte(Date value) throws BusinessObjectException;
}
