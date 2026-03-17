package com.csc.fsg.life.pplus.arch.bo;

import java.io.*;
import java.util.*;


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
public class MassTerminationRecordImpl extends BaseBusinessObject implements MassTerminationRecord {

	protected String massTermInd;
	protected String terminationAction;
	protected String terminationReason;
	protected Date terminationDate;
	protected String revertToInd;
	protected String revertToAgentId;
	protected String revertToAgentProfile;

    /**
     *  Set the value of massTermInd
     */
	public void setMassTermInd(String value)
	{
		massTermInd = value;
	}
	
	/**
	 *  Get the value of massTermInd
 	 */
	public String getMassTermInd()
	{
		return massTermInd;
	}
    /**
     *  Set the value of terminationAction
     */
	public void setTerminationAction(String value)
	{
		terminationAction = value;
	}
	
	/**
	 *  Get the value of terminationAction
 	 */
	public String getTerminationAction()
	{
		return terminationAction;
	}
    /**
     *  Set the value of terminationReason
     */
	public void setTerminationReason(String value)
	{
		terminationReason = value;
	}
	
	/**
	 *  Get the value of terminationReason
 	 */
	public String getTerminationReason()
	{
		return terminationReason;
	}
    /**
     *  Set the value of terminationDate
     */
	public void setTerminationDate(Date value)
	{
		terminationDate = value;
	}
	
	/**
	 *  Get the value of terminationDate
 	 */
	public Date getTerminationDate()
	{
		return terminationDate;
	}
    /**
     *  Set the value of revertToInd
     */
	public void setRevertToInd(String value)
	{
		revertToInd = value;
	}
	
	/**
	 *  Get the value of revertToInd
 	 */
	public String getRevertToInd()
	{
		return revertToInd;
	}
    /**
     *  Set the value of revertToAgentId
     */
	public void setRevertToAgentId(String value)
	{
		revertToAgentId = value;
	}
	
	/**
	 *  Get the value of revertToAgentId
 	 */
	public String getRevertToAgentId()
	{
		return revertToAgentId;
	}
    /**
     *  Set the value of revertToAgentProfile
     */
	public void setRevertToAgentProfile(String value)
	{
		revertToAgentProfile = value;
	}
	
	/**
	 *  Get the value of revertToAgentProfile
 	 */
	public String getRevertToAgentProfile()
	{
		return revertToAgentProfile;
	}

}