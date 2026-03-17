package com.csc.fsg.life.pplus.arch.bo;

import java.io.*;
import java.util.*;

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
public class NonFinancialRecordListImpl extends BaseBusinessObject implements
		NonFinancialRecordList {

	protected String histRecType;
	protected String key1;
	protected String key2;
	protected String key3;
	protected String key4;
	protected String key5;
	protected String fieldLabel;
	protected Date processedDte;
	protected String agentId;
	protected String processedTime;
	protected String companyCode;
	protected String originatorCode;
	protected String oldData;
	protected String newData;
	protected String timeStamp;

	/**
	 * Set the value of histRecType
	 */
	public void setHistRecType(String value) {
		histRecType = value;
	}

	/**
	 * Get the value of histRecType
	 */
	public String getHistRecType() {
		return histRecType;
	}

	/**
	 * Set the value of key1
	 */
	public void setKey1(String value) {
		key1 = value;
	}

	/**
	 * Get the value of key1
	 */
	public String getKey1() {
		return key1;
	}

	/**
	 * Set the value of key2
	 */
	public void setKey2(String value) {
		key2 = value;
	}

	/**
	 * Get the value of key2
	 */
	public String getKey2() {
		return key2;
	}

	/**
	 * Set the value of key3
	 */
	public void setKey3(String value) {
		key3 = value;
	}

	/**
	 * Get the value of key3
	 */
	public String getKey3() {
		return key3;
	}

	/**
	 * Set the value of key4
	 */
	public void setKey4(String value) {
		key4 = value;
	}

	/**
	 * Get the value of key4
	 */
	public String getKey4() {
		return key4;
	}

	/**
	 * Set the value of key5
	 */
	public void setKey5(String value) {
		key5 = value;
	}

	/**
	 * Get the value of key5
	 */
	public String getKey5() {
		return key5;
	}

	/**
	 * Set the value of fieldLabel
	 */
	public void setFieldLabel(String value) {
		fieldLabel = value;
	}

	/**
	 * Get the value of fieldLabel
	 */
	public String getFieldLabel() {
		return fieldLabel;
	}

	/**
	 * Set the value of processedDte
	 */
	public void setProcessedDte(Date value) {
		processedDte = value;
	}

	/**
	 * Get the value of processedDte
	 */
	public Date getProcessedDte() {
		return processedDte;
	}

	/**
	 * Set the value of agentId
	 */
	public void setAgentId(String value) {
		agentId = value;
	}

	/**
	 * Get the value of agentId
	 */
	public String getAgentId() {
		return agentId;
	}

	/**
	 * @return the companyCode
	 */
	public String getCompanyCode() {
		return companyCode;
	}

	/**
	 * @param companyCode
	 *            the companyCode to set
	 */
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	/**
	 * @return the originatorCode
	 */
	public String getOriginatorCode() {
		return originatorCode;
	}

	/**
	 * @param originatorCode
	 *            the originatorCode to set
	 */
	public void setOriginatorCode(String originatorCode) {
		this.originatorCode = originatorCode;
	}

	/**
	 * @return the oldData
	 */
	public String getOldData() {
		return oldData;
	}

	/**
	 * @param oldData
	 *            the oldData to set
	 */
	public void setOldData(String oldData) {
		this.oldData = oldData;
	}

	/**
	 * @return the newData
	 */
	public String getNewData() {
		return newData;
	}

	/**
	 * @param newData
	 *            the newData to set
	 */
	public void setNewData(String newData) {
		this.newData = newData;
	}

	/**
	 * @return the timeStamp
	 */
	public String getTimeStamp() {
		return timeStamp;
	}

	/**
	 * @param timeStamp
	 *            the timeStamp to set
	 */
	public void setTimeStamp(String timeStamp) {
		this.timeStamp = timeStamp;
	}

	/**
	 * @return the processedTime
	 */
	public String getProcessedTime() {
		return processedTime;
	}

	/**
	 * @param processedTime
	 *            the processedTime to set
	 */
	public void setProcessedTime(String processedTime) {
		this.processedTime = processedTime;
	}
}