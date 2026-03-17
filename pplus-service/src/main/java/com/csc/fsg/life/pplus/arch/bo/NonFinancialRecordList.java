package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.biz.meta.MetaData;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.pplus.arch.bo.*;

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
public interface NonFinancialRecordList extends UserContextAware {

	/**
	 * Set the value of histRecType
	 */
	public void setHistRecType(String value);

	/**
	 * Get the value of histRecType
	 */
	@MetaData(size = 8, required = false, avref="HistoryType")
	public String getHistRecType();

	/**
	 * Set the value of key1
	 */
	public void setKey1(String value);

	/**
	 * Get the value of key1
	 */
	@MetaData(size = 8, required = false)
	public String getKey1();

	/**
	 * Set the value of key2
	 */
	public void setKey2(String value);

	/**
	 * Get the value of key2
	 */
	@MetaData(size = 8, required = false)
	public String getKey2();

	/**
	 * Set the value of key3
	 */
	public void setKey3(String value);

	/**
	 * Get the value of key3
	 */
	@MetaData(size = 8, required = false)
	public String getKey3();

	/**
	 * Set the value of key4
	 */
	public void setKey4(String value);

	/**
	 * Get the value of key4
	 */
	@MetaData(size = 8, required = false)
	public String getKey4();

	/**
	 * Set the value of key5
	 */
	public void setKey5(String value);

	/**
	 * Get the value of key5
	 */
	@MetaData(size = 8, required = false)
	public String getKey5();

	/**
	 * Set the value of fieldLabel
	 */
	public void setFieldLabel(String value);

	/**
	 * Get the value of fieldLabel
	 */
	@MetaData(size = 8, required = false, avref = "avmFieldName")
	public String getFieldLabel();

	/**
	 * Set the value of processedDte
	 */
	public void setProcessedDte(Date value);

	/**
	 * Get the value of processedDte
	 */
	@MetaData(size = 8, required = false)
	public Date getProcessedDte();

	/**
	 * Set the value of agentId
	 */
	public void setAgentId(String value);

	/**
	 * Get the value of agentId
	 */
	@MetaData(size = 8, required = false)
	public String getAgentId();

	/**
	 * Get the value of processedTime.
	 * 
	 * @return the value of processedTime.
	 * @see #setProcessedTime
	 */

	@MetaData(size = 8, required = false)
	public String getProcessedTime();

	/**
	 * Set the value of processedTime.
	 * 
	 * @param value
	 *            the new value of processedTime.
	 * @throws BusinessObjectException
	 *             If there is a problem setting the value.
	 * @see #getProcessedTime
	 */
	public void setProcessedTime(String value) throws BusinessObjectException;

	/**
	 * Get the value of companyCode.
	 * 
	 * @return the value of companyCode.
	 * @see #setCompanyCode
	 */
	@MetaData(size = 3, required = false)
	public String getCompanyCode();

	/**
	 * Set the value of companyCode.
	 * 
	 * @param value
	 *            the new value of companyCode.
	 * @throws BusinessObjectException
	 *             If there is a problem setting the value.
	 * @see #getCompanyCode
	 */
	public void setCompanyCode(String value) throws BusinessObjectException;

	/**
	 * Get the value of originatorCode.
	 * 
	 * @return the value of originatorCode.
	 * @see #setOriginatorCode
	 */
	@MetaData(size = 8, required = false)
	public String getOriginatorCode();

	/**
	 * Set the value of originatorCode.
	 * 
	 * @param value
	 *            the new value of originatorCode.
	 * @throws BusinessObjectException
	 *             If there is a problem setting the value.
	 * @see #getOriginatorCode
	 */
	public void setOriginatorCode(String value) throws BusinessObjectException;

	/**
	 * Get the value of oldData.
	 * 
	 * @return the value of oldData.
	 * @see #setOldData
	 */
	@MetaData(size = 950, required = false)
	public String getOldData();

	/**
	 * Set the value of oldData.
	 * 
	 * @param value
	 *            the new value of oldData.
	 * @throws BusinessObjectException
	 *             If there is a problem setting the value.
	 * @see #getOldData
	 */
	public void setOldData(String value) throws BusinessObjectException;

	/**
	 * Get the value of newData.
	 * 
	 * @return the value of newData.
	 * @see #setNewData
	 */
	@MetaData(size = 950, required = false)
	public String getNewData();

	/**
	 * Set the value of newData.
	 * 
	 * @param value
	 *            the new value of newData.
	 * @throws BusinessObjectException
	 *             If there is a problem setting the value.
	 * @see #getNewData
	 */
	public void setNewData(String value) throws BusinessObjectException;

	/**
	 * Get the value of timeStamp.
	 * 
	 * @return the value of timeStamp.
	 * @see #setTimeStamp
	 */
	@MetaData(size = 26, required = false)
	public String getTimeStamp();

	/**
	 * Set the value of timeStamp.
	 * 
	 * @param value
	 *            the new value of timeStamp.
	 * @throws BusinessObjectException
	 *             If there is a problem setting the value.
	 * @see #getTimeStamp
	 */
	public void setTimeStamp(String value) throws BusinessObjectException;
}