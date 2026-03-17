package com.csc.fsg.life.pplus.portal.arch.bo;

import java.io.*;
import java.util.*;


import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.pplus.portal.arch.bo.*;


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
public class PolicySuggestionsImpl extends BaseBusinessObject implements PolicySuggestions {

	protected List<PolicySuggestions> policySuggestions = new ArrayList<PolicySuggestions>();
	protected String value;
	protected String label;

    /**
     *  Set the value of policySuggestions
     */
	public void setPolicySuggestions(List<PolicySuggestions> value)
	{
		policySuggestions = value;
	}
	
	/**
     *  Get the value of policySuggestions
     */
	public List<PolicySuggestions> getPolicySuggestions()
	{
		return policySuggestions;
	}
    /**
     *  Set the value of value
     */
	public void setValue(String value)
	{
		value = value;
	}
	
	/**
	 *  Get the value of value
 	 */
	public String getValue()
	{
		return value;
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

}