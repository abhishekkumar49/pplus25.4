package com.csc.fsg.life.bw.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingMetadata.MaskOptionType;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.bw.tablemanagement.bo.*;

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
public interface TableAccessCriteria extends UserContextAware {
	
	/**
	 *  Set the value of tableAccessCriteria
	 */
	public void setTableAccessCriteria(List<TableAccessCriteria> value);
	
	/**
	 *  Get the value of tableAccessCriteria
	 */
	public List<TableAccessCriteria> getTableAccessCriteria();
	/**
	 *  Set the value of label
	 */
	public void setLabel(String value);
	
	/**
	 *  Get the value of label
	 */
    @MetaData (size=15, required=false)
	public String getLabel();
	/**
	 *  Set the value of type
	 */
	public void setType(String value);
	
	/**
	 *  Get the value of type
	 */
    @MetaData (size=20, required=false)
	public String getType();
}