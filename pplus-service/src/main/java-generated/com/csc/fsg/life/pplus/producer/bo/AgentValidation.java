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
 * Interface for AgentValidation object.
 */
public interface AgentValidation
	extends UserContextAware  

{
    
    /**
     * Get the value of AgentValidationLinkInputArea.
     * @return the value of AgentValidationLinkInputArea.
	 * @see #setAgentValidationLinkInputArea
     */
    @MetaData (size=149, offset=0)
    public AgentValidationLinkInputArea getAgentValidationLinkInputArea();

    /**
	 * Sets the value of AgentValidationLinkInputArea.
	 * @param value the new value of AgentValidationLinkInputArea.
	 * @see #getAgentValidationLinkInputArea
	 */
    public void setAgentValidationLinkInputArea(AgentValidationLinkInputArea value);
    
    /**
     * Get the value of AgentValidationLinkOutputArea.
     * @return the value of AgentValidationLinkOutputArea.
	 * @see #setAgentValidationLinkOutputArea
     */
    @MetaData (size=5643, offset=149)
    public AgentValidationLinkOutputArea getAgentValidationLinkOutputArea();

    /**
	 * Sets the value of AgentValidationLinkOutputArea.
	 * @param value the new value of AgentValidationLinkOutputArea.
	 * @see #getAgentValidationLinkOutputArea
	 */
    public void setAgentValidationLinkOutputArea(AgentValidationLinkOutputArea value);
}
