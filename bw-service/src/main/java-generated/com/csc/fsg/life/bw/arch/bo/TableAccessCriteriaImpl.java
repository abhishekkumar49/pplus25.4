package com.csc.fsg.life.bw.arch.bo;

import java.io.*;
import java.util.*;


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
public class TableAccessCriteriaImpl extends BaseBusinessObject implements TableAccessCriteria {

	protected List<TableAccessCriteria> tableAccessCriteria = new ArrayList<TableAccessCriteria>();
	protected String label;
	protected String type;

    /**
     *  Set the value of tableAccessCriteria
     */
	public void setTableAccessCriteria(List<TableAccessCriteria> value)
	{
		tableAccessCriteria = value;
	}
	
	/**
     *  Get the value of tableAccessCriteria
     */
	public List<TableAccessCriteria> getTableAccessCriteria()
	{
		return tableAccessCriteria;
	}
    /**
     *  Set the value of label
     */
	public void setLabel(String value)
	{
		label = value;
	}
	
	/**
	 *  Get the value of label
 	 */
	public String getLabel()
	{
		return label;
	}
    /**
     *  Set the value of type
     */
	public void setType(String value)
	{
		type = value;
	}
	
	/**
	 *  Get the value of type
 	 */
	public String getType()
	{
		return type;
	}

}