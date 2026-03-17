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
public class NotepadImpl extends BaseBusinessObject implements Notepad {

	protected String noteType;
	protected String noteSeverity;
	protected Date beginDate;
	protected Date endDate;
	protected String changedOperid;
	protected Date changedDate;
	protected String noteResolution;

    /**
     *  Set the value of noteType
     */
	public void setNoteType(String value)
	{
		noteType = value;
	}
	
	/**
	 *  Get the value of noteType
 	 */
	public String getNoteType()
	{
		return noteType;
	}
    /**
     *  Set the value of noteSeverity
     */
	public void setNoteSeverity(String value)
	{
		noteSeverity = value;
	}
	
	/**
	 *  Get the value of noteSeverity
 	 */
	public String getNoteSeverity()
	{
		return noteSeverity;
	}
    /**
     *  Set the value of beginDate
     */
	public void setBeginDate(Date value)
	{
		beginDate = value;
	}
	
	/**
	 *  Get the value of beginDate
 	 */
	public Date getBeginDate()
	{
		return beginDate;
	}
    /**
     *  Set the value of endDate
     */
	public void setEndDate(Date value)
	{
		endDate = value;
	}
	
	/**
	 *  Get the value of endDate
 	 */
	public Date getEndDate()
	{
		return endDate;
	}
    /**
     *  Set the value of changedOperid
     */
	public void setChangedOperid(String value)
	{
		changedOperid = value;
	}
	
	/**
	 *  Get the value of changedOperid
 	 */
	public String getChangedOperid()
	{
		return changedOperid;
	}
    /**
     *  Set the value of changedDate
     */
	public void setChangedDate(Date value)
	{
		changedDate = value;
	}
	
	/**
	 *  Get the value of changedDate
 	 */
	public Date getChangedDate()
	{
		return changedDate;
	}
    /**
     *  Set the value of noteResolution
     */
	public void setNoteResolution(String value)
	{
		noteResolution = value;
	}
	
	/**
	 *  Get the value of noteResolution
 	 */
	public String getNoteResolution()
	{
		return noteResolution;
	}

}