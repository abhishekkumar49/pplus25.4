package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.*;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingKey.MaskedFieldType;

import com.csc.fsg.life.biz.bo.*;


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
 * Copyright (c) 1994 - 2023 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
@SuppressWarnings("unused")
public interface AppointmentApptLoaMprLicenseModelExtension 
{
	/**
	 *  Get the value of agentName
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerCredentials", fullBoName="AppointmentApptLoaMprLicenseModel.agentName")
	public String getAgentName();
	
	/**
	 *  Get the value of apptLoaStatus
	 */
    @MetaData (size=2, required=false, avref="LicenseStatus")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerCredentials", fullBoName="AppointmentApptLoaMprLicenseModel.apptLoaStatus")
	public String getApptLoaStatus();
	
	/**
	 *  Get the value of apptType
	 */
    @MetaData (size=2, required=false, avref="LicenseType")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerCredentials", fullBoName="AppointmentApptLoaMprLicenseModel.apptType")
	public String getApptType();
	
	/**
	 *  Get the value of loaCode
	 */
    @MetaData (size=2, required=false, avref="LobCode")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerCredentials", fullBoName="AppointmentApptLoaMprLicenseModel.loaCode")
	public String getLoaCode();
	
	/**
	 *  Get the value of mstrAgentId
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerCredentials", fullBoName="AppointmentApptLoaMprLicenseModel.mstrAgentId")
	public String getMstrAgentId();
	
	/**
	 *  Get the value of nationalProdNo
	 */
    @MetaData (size=3, required=false)
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerCredentials", fullBoName="AppointmentApptLoaMprLicenseModel.nationalProdNo")
	public String getNationalProdNo();
	
	/**
	 *  Get the value of stateCode
	 */
    @MetaData (size=3, required=false, avref="StateCode")
	@MaskingKey(fieldType=MaskedFieldType.PAGE, pageId="ProducerCredentials", fullBoName="AppointmentApptLoaMprLicenseModel.stateCode")
	public String getStateCode();
	
}