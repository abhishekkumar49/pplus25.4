package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingMetadata.MaskOptionType;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.pplus.producer.bo.*;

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
 * Copyright (c) 1994 - 2008 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
public interface MassTerminationRecord extends UserContextAware {
	
	/**
	 *  Set the value of massTermInd
	 */
	public void setMassTermInd(String value);
	
	/**
	 *  Get the value of massTermInd
	 */
    @MetaData (size=1, required=false)
	public String getMassTermInd();
	/**
	 *  Set the value of terminationAction
	 */
	public void setTerminationAction(String value);
	
	/**
	 *  Get the value of terminationAction
	 */
    @MetaData (size=1, required=true, avref="TerminationAction")
	public String getTerminationAction();
	/**
	 *  Set the value of terminationReason
	 */
	public void setTerminationReason(String value);
	
	/**
	 *  Get the value of terminationReason
	 */
    @MetaData (size=2, required=true, avref="TerminationReason")
	public String getTerminationReason();
	/**
	 *  Set the value of terminationDate
	 */
	public void setTerminationDate(Date value);
	
	/**
	 *  Get the value of terminationDate
	 */
    @MetaData (size=8, required=true)
	public Date getTerminationDate();
	/**
	 *  Set the value of revertToInd
	 */
	public void setRevertToInd(String value);
	
	/**
	 *  Get the value of revertToInd
	 */
    @MetaData (size=1, required=false, avref="CompRevertTo")
	public String getRevertToInd();
	/**
	 *  Set the value of revertToAgentId
	 */
	public void setRevertToAgentId(String value);
	
	/**
	 *  Get the value of revertToAgentId
	 */
    @MetaData (size=10, required=false)
	public String getRevertToAgentId();
	/**
	 *  Set the value of revertToAgentProfile
	 */
	public void setRevertToAgentProfile(String value);
	
	/**
	 *  Get the value of revertToAgentProfile
	 */
    @MetaData (size=3, required=false)
	public String getRevertToAgentProfile();
}