package com.csc.fsg.life.pplus.portal.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingMetadata.MaskOptionType;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.pplus.portal.producer.bo.*;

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
public interface NotepadMainNotepadArea extends UserContextAware {
	
	/**
	 *  Set the value of noteSeverity
	 */
	public void setNoteSeverity(String value);
	
	/**
	 *  Get the value of noteSeverity
	 */
    @MetaData (size=25, required=false, avref="Noteseverity")
	public String getNoteSeverity();
	/**
	 *  Set the value of noteType
	 */
	public void setNoteType(String value);
	
	/**
	 *  Get the value of noteType
	 */
    @MetaData (size=25, required=false, avref="Notetype")
	public String getNoteType();
	/**
	 *  Set the value of beginDate
	 */
	public void setBeginDate(Date value);
	
	/**
	 *  Get the value of beginDate
	 */
    @MetaData (size=10, required=false)
	public Date getBeginDate();
	/**
	 *  Set the value of endDate
	 */
	public void setEndDate(Date value);
	
	/**
	 *  Get the value of endDate
	 */
    @MetaData (size=19, required=false)
	public Date getEndDate();
	/**
	 *  Set the value of originalOperid
	 */
	public void setOriginalOperid(String value);
	
	/**
	 *  Get the value of originalOperid
	 */
    @MetaData (size=8, required=false)
	public String getOriginalOperid();
	/**
	 *  Set the value of changedOperid
	 */
	public void setChangedOperid(String value);
	
	/**
	 *  Get the value of changedOperid
	 */
    @MetaData (size=8, required=false)
	public String getChangedOperid();
	/**
	 *  Set the value of changedDate
	 */
	public void setChangedDate(Date value);
	
	/**
	 *  Get the value of changedDate
	 */
    @MetaData (size=10, required=false)
	public Date getChangedDate();
	/**
	 *  Set the value of textArea
	 */
	public void setTextArea(String value);
	
	/**
	 *  Get the value of textArea
	 */
    @MetaData (size=16, scale=78, required=false)
	public String getTextArea();
}