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
 * Interface for DebtManagementGroupDebtManageGrpAgents object.
 */
public interface DebtManagementGroupDebtManageGrpAgents
	extends UserContextAware  

{
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=0, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldDebtMgmtGroupNum.
     * @return the value of oldDebtMgmtGroupNum.
	 * @see #setOldDebtMgmtGroupNum
     */
    @MetaData (size=9, scale=0, offset=10, required=false)
    public Long getOldDebtMgmtGroupNum();
    	
    /**
     * Set the value of oldDebtMgmtGroupNum.
	 * @param value the new value of oldDebtMgmtGroupNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldDebtMgmtGroupNum
     */
    public void setOldDebtMgmtGroupNum(Long value) throws BusinessObjectException;
}
