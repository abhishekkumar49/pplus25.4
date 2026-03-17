package com.csc.fsg.life.pplus.producer.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingMetadata.MaskOptionType;
import com.csc.fsg.life.context.UserContextAware;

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
 * Copyright (c) 1994 - 2014 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
 
/**
 * Interface for AgentBGCheckExtractRecordBgcheksXmlExtractIndex object.
 */
public interface AgentBGCheckExtractRecordBgcheksXmlExtractIndex
	extends UserContextAware  

{
    
    /**
     * Get the value of formatVersion.
     * @return the value of formatVersion.
	 * @see #setFormatVersion
     */
    @MetaData (size=30, scale=0, offset=0, required=false)
    public String getFormatVersion();
    	
    /**
     * Set the value of formatVersion.
	 * @param value the new value of formatVersion.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFormatVersion
     */
    public void setFormatVersion(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userName.
     * @return the value of userName.
	 * @see #setUserName
     */
    @MetaData (size=30, scale=0, offset=30, required=false)
    public String getUserName();
    	
    /**
     * Set the value of userName.
	 * @param value the new value of userName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserName
     */
    public void setUserName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userPwd.
     * @return the value of userPwd.
	 * @see #setUserPwd
     */
    @MetaData (size=30, scale=0, offset=60, required=false)
    public String getUserPwd();
    	
    /**
     * Set the value of userPwd.
	 * @param value the new value of userPwd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserPwd
     */
    public void setUserPwd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of requestId.
     * @return the value of requestId.
	 * @see #setRequestId
     */
    @MetaData (size=100, scale=0, offset=90, required=false)
    public String getRequestId();
    	
    /**
     * Set the value of requestId.
	 * @param value the new value of requestId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRequestId
     */
    public void setRequestId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of requester.
     * @return the value of requester.
	 * @see #setRequester
     */
    @MetaData (size=100, scale=0, offset=190, required=false)
    public String getRequester();
    	
    /**
     * Set the value of requester.
	 * @param value the new value of requester.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRequester
     */
    public void setRequester(String value) throws BusinessObjectException;
    
    /**
     * Get the value of clientNum.
     * @return the value of clientNum.
	 * @see #setClientNum
     */
    @MetaData (size=7, scale=0, offset=290, required=false)
    public String getClientNum();
    	
    /**
     * Set the value of clientNum.
	 * @param value the new value of clientNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClientNum
     */
    public void setClientNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of clientPackage.
     * @return the value of clientPackage.
	 * @see #setClientPackage
     */
    @MetaData (size=100, scale=0, offset=297, required=false)
    public String getClientPackage();
    	
    /**
     * Set the value of clientPackage.
	 * @param value the new value of clientPackage.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClientPackage
     */
    public void setClientPackage(String value) throws BusinessObjectException;
    
    /**
     * Get the value of dupOverrideCd.
     * @return the value of dupOverrideCd.
	 * @see #setDupOverrideCd
     */
    @MetaData (size=1, scale=0, offset=397, required=false)
    public String getDupOverrideCd();
    	
    /**
     * Set the value of dupOverrideCd.
	 * @param value the new value of dupOverrideCd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDupOverrideCd
     */
    public void setDupOverrideCd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of clientBillingCd.
     * @return the value of clientBillingCd.
	 * @see #setClientBillingCd
     */
    @MetaData (size=1, scale=0, offset=398, required=false)
    public String getClientBillingCd();
    	
    /**
     * Set the value of clientBillingCd.
	 * @param value the new value of clientBillingCd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClientBillingCd
     */
    public void setClientBillingCd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of subjectWantsCopyInd.
     * @return the value of subjectWantsCopyInd.
	 * @see #setSubjectWantsCopyInd
     */
    @MetaData (size=1, scale=0, offset=399, required=false)
    public String getSubjectWantsCopyInd();
    	
    /**
     * Set the value of subjectWantsCopyInd.
	 * @param value the new value of subjectWantsCopyInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSubjectWantsCopyInd
     */
    public void setSubjectWantsCopyInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of reqComments.
     * @return the value of reqComments.
	 * @see #setReqComments
     */
    @MetaData (size=1, scale=0, offset=400, required=false)
    public String getReqComments();
    	
    /**
     * Set the value of reqComments.
	 * @param value the new value of reqComments.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReqComments
     */
    public void setReqComments(String value) throws BusinessObjectException;
    
    /**
     * Get the value of subFirstName.
     * @return the value of subFirstName.
	 * @see #setSubFirstName
     */
    @MetaData (size=35, scale=0, offset=401, required=false)
    public String getSubFirstName();
    	
    /**
     * Set the value of subFirstName.
	 * @param value the new value of subFirstName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSubFirstName
     */
    public void setSubFirstName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of subMiddleName.
     * @return the value of subMiddleName.
	 * @see #setSubMiddleName
     */
    @MetaData (size=35, scale=0, offset=436, required=false)
    public String getSubMiddleName();
    	
    /**
     * Set the value of subMiddleName.
	 * @param value the new value of subMiddleName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSubMiddleName
     */
    public void setSubMiddleName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of subLastName.
     * @return the value of subLastName.
	 * @see #setSubLastName
     */
    @MetaData (size=100, scale=0, offset=471, required=false)
    public String getSubLastName();
    	
    /**
     * Set the value of subLastName.
	 * @param value the new value of subLastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSubLastName
     */
    public void setSubLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of subAddress1.
     * @return the value of subAddress1.
	 * @see #setSubAddress1
     */
    @MetaData (size=100, scale=0, offset=571, required=false)
    public String getSubAddress1();
    	
    /**
     * Set the value of subAddress1.
	 * @param value the new value of subAddress1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSubAddress1
     */
    public void setSubAddress1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of subAddress2.
     * @return the value of subAddress2.
	 * @see #setSubAddress2
     */
    @MetaData (size=100, scale=0, offset=671, required=false)
    public String getSubAddress2();
    	
    /**
     * Set the value of subAddress2.
	 * @param value the new value of subAddress2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSubAddress2
     */
    public void setSubAddress2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of subCityName.
     * @return the value of subCityName.
	 * @see #setSubCityName
     */
    @MetaData (size=35, scale=0, offset=771, required=false)
    public String getSubCityName();
    	
    /**
     * Set the value of subCityName.
	 * @param value the new value of subCityName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSubCityName
     */
    public void setSubCityName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of subStateCode.
     * @return the value of subStateCode.
	 * @see #setSubStateCode
     */
    @MetaData (size=4, scale=0, offset=806, required=false)
    public String getSubStateCode();
    	
    /**
     * Set the value of subStateCode.
	 * @param value the new value of subStateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSubStateCode
     */
    public void setSubStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of subZipCode.
     * @return the value of subZipCode.
	 * @see #setSubZipCode
     */
    @MetaData (size=10, scale=0, offset=810, required=false)
    public String getSubZipCode();
    	
    /**
     * Set the value of subZipCode.
	 * @param value the new value of subZipCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSubZipCode
     */
    public void setSubZipCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of subCountryCode.
     * @return the value of subCountryCode.
	 * @see #setSubCountryCode
     */
    @MetaData (size=200, scale=0, offset=820, required=false)
    public String getSubCountryCode();
    	
    /**
     * Set the value of subCountryCode.
	 * @param value the new value of subCountryCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSubCountryCode
     */
    public void setSubCountryCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of subPhoneNum.
     * @return the value of subPhoneNum.
	 * @see #setSubPhoneNum
     */
    @MetaData (size=20, scale=0, offset=1020, required=false)
    public String getSubPhoneNum();
    	
    /**
     * Set the value of subPhoneNum.
	 * @param value the new value of subPhoneNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSubPhoneNum
     */
    public void setSubPhoneNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ssnTaxIdNum.
     * @return the value of ssnTaxIdNum.
	 * @see #setSsnTaxIdNum
     */
    @MetaData (size=11, scale=0, offset=1040, required=false)
    public String getSsnTaxIdNum();
    	
    /**
     * Set the value of ssnTaxIdNum.
	 * @param value the new value of ssnTaxIdNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSsnTaxIdNum
     */
    public void setSsnTaxIdNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of birthDt.
     * @return the value of birthDt.
	 * @see #setBirthDt
     */
    @MetaData (size=10, scale=0, offset=1051, required=false)
    public Date getBirthDt();
    	
    /**
     * Set the value of birthDt.
	 * @param value the new value of birthDt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBirthDt
     */
    public void setBirthDt(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of emailAddress.
     * @return the value of emailAddress.
	 * @see #setEmailAddress
     */
    @MetaData (size=100, scale=0, offset=1061, required=false)
    public String getEmailAddress();
    	
    /**
     * Set the value of emailAddress.
	 * @param value the new value of emailAddress.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmailAddress
     */
    public void setEmailAddress(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eduSchoolName.
     * @return the value of eduSchoolName.
	 * @see #setEduSchoolName
     */
    @MetaData (size=1, scale=0, offset=1161, required=false)
    public String getEduSchoolName();
    	
    /**
     * Set the value of eduSchoolName.
	 * @param value the new value of eduSchoolName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEduSchoolName
     */
    public void setEduSchoolName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eduSchoolCityNm.
     * @return the value of eduSchoolCityNm.
	 * @see #setEduSchoolCityNm
     */
    @MetaData (size=1, scale=0, offset=1162, required=false)
    public String getEduSchoolCityNm();
    	
    /**
     * Set the value of eduSchoolCityNm.
	 * @param value the new value of eduSchoolCityNm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEduSchoolCityNm
     */
    public void setEduSchoolCityNm(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eduSchoolStateCd.
     * @return the value of eduSchoolStateCd.
	 * @see #setEduSchoolStateCd
     */
    @MetaData (size=1, scale=0, offset=1163, required=false)
    public String getEduSchoolStateCd();
    	
    /**
     * Set the value of eduSchoolStateCd.
	 * @param value the new value of eduSchoolStateCd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEduSchoolStateCd
     */
    public void setEduSchoolStateCd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eduSchoolCountryCd.
     * @return the value of eduSchoolCountryCd.
	 * @see #setEduSchoolCountryCd
     */
    @MetaData (size=1, scale=0, offset=1164, required=false)
    public String getEduSchoolCountryCd();
    	
    /**
     * Set the value of eduSchoolCountryCd.
	 * @param value the new value of eduSchoolCountryCd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEduSchoolCountryCd
     */
    public void setEduSchoolCountryCd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eduSchoolPhoneNum.
     * @return the value of eduSchoolPhoneNum.
	 * @see #setEduSchoolPhoneNum
     */
    @MetaData (size=1, scale=0, offset=1165, required=false)
    public String getEduSchoolPhoneNum();
    	
    /**
     * Set the value of eduSchoolPhoneNum.
	 * @param value the new value of eduSchoolPhoneNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEduSchoolPhoneNum
     */
    public void setEduSchoolPhoneNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eduDegreeNm.
     * @return the value of eduDegreeNm.
	 * @see #setEduDegreeNm
     */
    @MetaData (size=1, scale=0, offset=1166, required=false)
    public String getEduDegreeNm();
    	
    /**
     * Set the value of eduDegreeNm.
	 * @param value the new value of eduDegreeNm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEduDegreeNm
     */
    public void setEduDegreeNm(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eduMajorNm.
     * @return the value of eduMajorNm.
	 * @see #setEduMajorNm
     */
    @MetaData (size=1, scale=0, offset=1167, required=false)
    public String getEduMajorNm();
    	
    /**
     * Set the value of eduMajorNm.
	 * @param value the new value of eduMajorNm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEduMajorNm
     */
    public void setEduMajorNm(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eduAttendedFromDt.
     * @return the value of eduAttendedFromDt.
	 * @see #setEduAttendedFromDt
     */
    @MetaData (size=1, scale=0, offset=1168, required=false)
    public String getEduAttendedFromDt();
    	
    /**
     * Set the value of eduAttendedFromDt.
	 * @param value the new value of eduAttendedFromDt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEduAttendedFromDt
     */
    public void setEduAttendedFromDt(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eduAttendedToDt.
     * @return the value of eduAttendedToDt.
	 * @see #setEduAttendedToDt
     */
    @MetaData (size=1, scale=0, offset=1169, required=false)
    public String getEduAttendedToDt();
    	
    /**
     * Set the value of eduAttendedToDt.
	 * @param value the new value of eduAttendedToDt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEduAttendedToDt
     */
    public void setEduAttendedToDt(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eduToPresentInd.
     * @return the value of eduToPresentInd.
	 * @see #setEduToPresentInd
     */
    @MetaData (size=1, scale=0, offset=1170, required=false)
    public String getEduToPresentInd();
    	
    /**
     * Set the value of eduToPresentInd.
	 * @param value the new value of eduToPresentInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEduToPresentInd
     */
    public void setEduToPresentInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eduGraduatedInd.
     * @return the value of eduGraduatedInd.
	 * @see #setEduGraduatedInd
     */
    @MetaData (size=1, scale=0, offset=1171, required=false)
    public String getEduGraduatedInd();
    	
    /**
     * Set the value of eduGraduatedInd.
	 * @param value the new value of eduGraduatedInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEduGraduatedInd
     */
    public void setEduGraduatedInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eduComments.
     * @return the value of eduComments.
	 * @see #setEduComments
     */
    @MetaData (size=1, scale=0, offset=1172, required=false)
    public String getEduComments();
    	
    /**
     * Set the value of eduComments.
	 * @param value the new value of eduComments.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEduComments
     */
    public void setEduComments(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empEmployerNm.
     * @return the value of empEmployerNm.
	 * @see #setEmpEmployerNm
     */
    @MetaData (size=1, scale=0, offset=1173, required=false)
    public String getEmpEmployerNm();
    	
    /**
     * Set the value of empEmployerNm.
	 * @param value the new value of empEmployerNm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpEmployerNm
     */
    public void setEmpEmployerNm(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empJobTitle.
     * @return the value of empJobTitle.
	 * @see #setEmpJobTitle
     */
    @MetaData (size=1, scale=0, offset=1174, required=false)
    public String getEmpJobTitle();
    	
    /**
     * Set the value of empJobTitle.
	 * @param value the new value of empJobTitle.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpJobTitle
     */
    public void setEmpJobTitle(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empFromEmployedDt.
     * @return the value of empFromEmployedDt.
	 * @see #setEmpFromEmployedDt
     */
    @MetaData (size=1, scale=0, offset=1175, required=false)
    public String getEmpFromEmployedDt();
    	
    /**
     * Set the value of empFromEmployedDt.
	 * @param value the new value of empFromEmployedDt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpFromEmployedDt
     */
    public void setEmpFromEmployedDt(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empToEmployedDt.
     * @return the value of empToEmployedDt.
	 * @see #setEmpToEmployedDt
     */
    @MetaData (size=1, scale=0, offset=1176, required=false)
    public String getEmpToEmployedDt();
    	
    /**
     * Set the value of empToEmployedDt.
	 * @param value the new value of empToEmployedDt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpToEmployedDt
     */
    public void setEmpToEmployedDt(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empCurrentEmpInd.
     * @return the value of empCurrentEmpInd.
	 * @see #setEmpCurrentEmpInd
     */
    @MetaData (size=1, scale=0, offset=1177, required=false)
    public String getEmpCurrentEmpInd();
    	
    /**
     * Set the value of empCurrentEmpInd.
	 * @param value the new value of empCurrentEmpInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpCurrentEmpInd
     */
    public void setEmpCurrentEmpInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empRsonForLeaving.
     * @return the value of empRsonForLeaving.
	 * @see #setEmpRsonForLeaving
     */
    @MetaData (size=1, scale=0, offset=1178, required=false)
    public String getEmpRsonForLeaving();
    	
    /**
     * Set the value of empRsonForLeaving.
	 * @param value the new value of empRsonForLeaving.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpRsonForLeaving
     */
    public void setEmpRsonForLeaving(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empSalaryLevel.
     * @return the value of empSalaryLevel.
	 * @see #setEmpSalaryLevel
     */
    @MetaData (size=1, scale=0, offset=1179, required=false)
    public String getEmpSalaryLevel();
    	
    /**
     * Set the value of empSalaryLevel.
	 * @param value the new value of empSalaryLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpSalaryLevel
     */
    public void setEmpSalaryLevel(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empContactFirstNm.
     * @return the value of empContactFirstNm.
	 * @see #setEmpContactFirstNm
     */
    @MetaData (size=1, scale=0, offset=1180, required=false)
    public String getEmpContactFirstNm();
    	
    /**
     * Set the value of empContactFirstNm.
	 * @param value the new value of empContactFirstNm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpContactFirstNm
     */
    public void setEmpContactFirstNm(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empContactLastNm.
     * @return the value of empContactLastNm.
	 * @see #setEmpContactLastNm
     */
    @MetaData (size=1, scale=0, offset=1181, required=false)
    public String getEmpContactLastNm();
    	
    /**
     * Set the value of empContactLastNm.
	 * @param value the new value of empContactLastNm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpContactLastNm
     */
    public void setEmpContactLastNm(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empContactJobTitle.
     * @return the value of empContactJobTitle.
	 * @see #setEmpContactJobTitle
     */
    @MetaData (size=1, scale=0, offset=1182, required=false)
    public String getEmpContactJobTitle();
    	
    /**
     * Set the value of empContactJobTitle.
	 * @param value the new value of empContactJobTitle.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpContactJobTitle
     */
    public void setEmpContactJobTitle(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empContactPhoneNum.
     * @return the value of empContactPhoneNum.
	 * @see #setEmpContactPhoneNum
     */
    @MetaData (size=1, scale=0, offset=1183, required=false)
    public String getEmpContactPhoneNum();
    	
    /**
     * Set the value of empContactPhoneNum.
	 * @param value the new value of empContactPhoneNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpContactPhoneNum
     */
    public void setEmpContactPhoneNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empContactEmpInd.
     * @return the value of empContactEmpInd.
	 * @see #setEmpContactEmpInd
     */
    @MetaData (size=1, scale=0, offset=1184, required=false)
    public String getEmpContactEmpInd();
    	
    /**
     * Set the value of empContactEmpInd.
	 * @param value the new value of empContactEmpInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpContactEmpInd
     */
    public void setEmpContactEmpInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empComments.
     * @return the value of empComments.
	 * @see #setEmpComments
     */
    @MetaData (size=1, scale=0, offset=1185, required=false)
    public String getEmpComments();
    	
    /**
     * Set the value of empComments.
	 * @param value the new value of empComments.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpComments
     */
    public void setEmpComments(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empAddress1.
     * @return the value of empAddress1.
	 * @see #setEmpAddress1
     */
    @MetaData (size=1, scale=0, offset=1186, required=false)
    public String getEmpAddress1();
    	
    /**
     * Set the value of empAddress1.
	 * @param value the new value of empAddress1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpAddress1
     */
    public void setEmpAddress1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empAddress2.
     * @return the value of empAddress2.
	 * @see #setEmpAddress2
     */
    @MetaData (size=1, scale=0, offset=1187, required=false)
    public String getEmpAddress2();
    	
    /**
     * Set the value of empAddress2.
	 * @param value the new value of empAddress2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpAddress2
     */
    public void setEmpAddress2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empCityName.
     * @return the value of empCityName.
	 * @see #setEmpCityName
     */
    @MetaData (size=1, scale=0, offset=1188, required=false)
    public String getEmpCityName();
    	
    /**
     * Set the value of empCityName.
	 * @param value the new value of empCityName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpCityName
     */
    public void setEmpCityName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empStateCode.
     * @return the value of empStateCode.
	 * @see #setEmpStateCode
     */
    @MetaData (size=1, scale=0, offset=1189, required=false)
    public String getEmpStateCode();
    	
    /**
     * Set the value of empStateCode.
	 * @param value the new value of empStateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpStateCode
     */
    public void setEmpStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empZipCode.
     * @return the value of empZipCode.
	 * @see #setEmpZipCode
     */
    @MetaData (size=1, scale=0, offset=1190, required=false)
    public String getEmpZipCode();
    	
    /**
     * Set the value of empZipCode.
	 * @param value the new value of empZipCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpZipCode
     */
    public void setEmpZipCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of empCountryCode.
     * @return the value of empCountryCode.
	 * @see #setEmpCountryCode
     */
    @MetaData (size=1, scale=0, offset=1191, required=false)
    public String getEmpCountryCode();
    	
    /**
     * Set the value of empCountryCode.
	 * @param value the new value of empCountryCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmpCountryCode
     */
    public void setEmpCountryCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mvrStateCd.
     * @return the value of mvrStateCd.
	 * @see #setMvrStateCd
     */
    @MetaData (size=1, scale=0, offset=1192, required=false)
    public String getMvrStateCd();
    	
    /**
     * Set the value of mvrStateCd.
	 * @param value the new value of mvrStateCd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMvrStateCd
     */
    public void setMvrStateCd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mvrLicenseNum.
     * @return the value of mvrLicenseNum.
	 * @see #setMvrLicenseNum
     */
    @MetaData (size=1, scale=0, offset=1193, required=false)
    public String getMvrLicenseNum();
    	
    /**
     * Set the value of mvrLicenseNum.
	 * @param value the new value of mvrLicenseNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMvrLicenseNum
     */
    public void setMvrLicenseNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mvrComments.
     * @return the value of mvrComments.
	 * @see #setMvrComments
     */
    @MetaData (size=1, scale=0, offset=1194, required=false)
    public String getMvrComments();
    	
    /**
     * Set the value of mvrComments.
	 * @param value the new value of mvrComments.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMvrComments
     */
    public void setMvrComments(String value) throws BusinessObjectException;
    
    /**
     * Get the value of desDesignationNm.
     * @return the value of desDesignationNm.
	 * @see #setDesDesignationNm
     */
    @MetaData (size=1, scale=0, offset=1195, required=false)
    public String getDesDesignationNm();
    	
    /**
     * Set the value of desDesignationNm.
	 * @param value the new value of desDesignationNm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDesDesignationNm
     */
    public void setDesDesignationNm(String value) throws BusinessObjectException;
    
    /**
     * Get the value of desIssuingOrg.
     * @return the value of desIssuingOrg.
	 * @see #setDesIssuingOrg
     */
    @MetaData (size=1, scale=0, offset=1196, required=false)
    public String getDesIssuingOrg();
    	
    /**
     * Set the value of desIssuingOrg.
	 * @param value the new value of desIssuingOrg.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDesIssuingOrg
     */
    public void setDesIssuingOrg(String value) throws BusinessObjectException;
    
    /**
     * Get the value of desLicenseId.
     * @return the value of desLicenseId.
	 * @see #setDesLicenseId
     */
    @MetaData (size=1, scale=0, offset=1197, required=false)
    public String getDesLicenseId();
    	
    /**
     * Set the value of desLicenseId.
	 * @param value the new value of desLicenseId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDesLicenseId
     */
    public void setDesLicenseId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of desYearsAssociated.
     * @return the value of desYearsAssociated.
	 * @see #setDesYearsAssociated
     */
    @MetaData (size=1, scale=0, offset=1198, required=false)
    public String getDesYearsAssociated();
    	
    /**
     * Set the value of desYearsAssociated.
	 * @param value the new value of desYearsAssociated.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDesYearsAssociated
     */
    public void setDesYearsAssociated(String value) throws BusinessObjectException;
    
    /**
     * Get the value of desComments.
     * @return the value of desComments.
	 * @see #setDesComments
     */
    @MetaData (size=1, scale=0, offset=1199, required=false)
    public String getDesComments();
    	
    /**
     * Set the value of desComments.
	 * @param value the new value of desComments.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDesComments
     */
    public void setDesComments(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licLicenseName.
     * @return the value of licLicenseName.
	 * @see #setLicLicenseName
     */
    @MetaData (size=1, scale=0, offset=1200, required=false)
    public String getLicLicenseName();
    	
    /**
     * Set the value of licLicenseName.
	 * @param value the new value of licLicenseName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicLicenseName
     */
    public void setLicLicenseName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licIssuingOrg.
     * @return the value of licIssuingOrg.
	 * @see #setLicIssuingOrg
     */
    @MetaData (size=1, scale=0, offset=1201, required=false)
    public String getLicIssuingOrg();
    	
    /**
     * Set the value of licIssuingOrg.
	 * @param value the new value of licIssuingOrg.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicIssuingOrg
     */
    public void setLicIssuingOrg(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licLicenseId.
     * @return the value of licLicenseId.
	 * @see #setLicLicenseId
     */
    @MetaData (size=1, scale=0, offset=1202, required=false)
    public String getLicLicenseId();
    	
    /**
     * Set the value of licLicenseId.
	 * @param value the new value of licLicenseId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicLicenseId
     */
    public void setLicLicenseId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licEffectiveDate.
     * @return the value of licEffectiveDate.
	 * @see #setLicEffectiveDate
     */
    @MetaData (size=1, scale=0, offset=1203, required=false)
    public String getLicEffectiveDate();
    	
    /**
     * Set the value of licEffectiveDate.
	 * @param value the new value of licEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicEffectiveDate
     */
    public void setLicEffectiveDate(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licExpirationDate.
     * @return the value of licExpirationDate.
	 * @see #setLicExpirationDate
     */
    @MetaData (size=1, scale=0, offset=1204, required=false)
    public String getLicExpirationDate();
    	
    /**
     * Set the value of licExpirationDate.
	 * @param value the new value of licExpirationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicExpirationDate
     */
    public void setLicExpirationDate(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licComments.
     * @return the value of licComments.
	 * @see #setLicComments
     */
    @MetaData (size=1, scale=0, offset=1205, required=false)
    public String getLicComments();
    	
    /**
     * Set the value of licComments.
	 * @param value the new value of licComments.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicComments
     */
    public void setLicComments(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refFirstName.
     * @return the value of refFirstName.
	 * @see #setRefFirstName
     */
    @MetaData (size=1, scale=0, offset=1206, required=false)
    public String getRefFirstName();
    	
    /**
     * Set the value of refFirstName.
	 * @param value the new value of refFirstName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefFirstName
     */
    public void setRefFirstName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refMiddleName.
     * @return the value of refMiddleName.
	 * @see #setRefMiddleName
     */
    @MetaData (size=1, scale=0, offset=1207, required=false)
    public String getRefMiddleName();
    	
    /**
     * Set the value of refMiddleName.
	 * @param value the new value of refMiddleName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefMiddleName
     */
    public void setRefMiddleName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refLastName.
     * @return the value of refLastName.
	 * @see #setRefLastName
     */
    @MetaData (size=1, scale=0, offset=1208, required=false)
    public String getRefLastName();
    	
    /**
     * Set the value of refLastName.
	 * @param value the new value of refLastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefLastName
     */
    public void setRefLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refAddress1.
     * @return the value of refAddress1.
	 * @see #setRefAddress1
     */
    @MetaData (size=1, scale=0, offset=1209, required=false)
    public String getRefAddress1();
    	
    /**
     * Set the value of refAddress1.
	 * @param value the new value of refAddress1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefAddress1
     */
    public void setRefAddress1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refAddress2.
     * @return the value of refAddress2.
	 * @see #setRefAddress2
     */
    @MetaData (size=1, scale=0, offset=1210, required=false)
    public String getRefAddress2();
    	
    /**
     * Set the value of refAddress2.
	 * @param value the new value of refAddress2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefAddress2
     */
    public void setRefAddress2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refCityName.
     * @return the value of refCityName.
	 * @see #setRefCityName
     */
    @MetaData (size=1, scale=0, offset=1211, required=false)
    public String getRefCityName();
    	
    /**
     * Set the value of refCityName.
	 * @param value the new value of refCityName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefCityName
     */
    public void setRefCityName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refStateCode.
     * @return the value of refStateCode.
	 * @see #setRefStateCode
     */
    @MetaData (size=1, scale=0, offset=1212, required=false)
    public String getRefStateCode();
    	
    /**
     * Set the value of refStateCode.
	 * @param value the new value of refStateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefStateCode
     */
    public void setRefStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refZipCode.
     * @return the value of refZipCode.
	 * @see #setRefZipCode
     */
    @MetaData (size=1, scale=0, offset=1213, required=false)
    public String getRefZipCode();
    	
    /**
     * Set the value of refZipCode.
	 * @param value the new value of refZipCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefZipCode
     */
    public void setRefZipCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refCountryCode.
     * @return the value of refCountryCode.
	 * @see #setRefCountryCode
     */
    @MetaData (size=1, scale=0, offset=1214, required=false)
    public String getRefCountryCode();
    	
    /**
     * Set the value of refCountryCode.
	 * @param value the new value of refCountryCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefCountryCode
     */
    public void setRefCountryCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refPhoneNum.
     * @return the value of refPhoneNum.
	 * @see #setRefPhoneNum
     */
    @MetaData (size=1, scale=0, offset=1215, required=false)
    public String getRefPhoneNum();
    	
    /**
     * Set the value of refPhoneNum.
	 * @param value the new value of refPhoneNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefPhoneNum
     */
    public void setRefPhoneNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refEmailAddress.
     * @return the value of refEmailAddress.
	 * @see #setRefEmailAddress
     */
    @MetaData (size=1, scale=0, offset=1216, required=false)
    public String getRefEmailAddress();
    	
    /**
     * Set the value of refEmailAddress.
	 * @param value the new value of refEmailAddress.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefEmailAddress
     */
    public void setRefEmailAddress(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refCompany.
     * @return the value of refCompany.
	 * @see #setRefCompany
     */
    @MetaData (size=1, scale=0, offset=1217, required=false)
    public String getRefCompany();
    	
    /**
     * Set the value of refCompany.
	 * @param value the new value of refCompany.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefCompany
     */
    public void setRefCompany(String value) throws BusinessObjectException;
    
    /**
     * Get the value of refComments.
     * @return the value of refComments.
	 * @see #setRefComments
     */
    @MetaData (size=1, scale=0, offset=1218, required=false)
    public String getRefComments();
    	
    /**
     * Set the value of refComments.
	 * @param value the new value of refComments.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRefComments
     */
    public void setRefComments(String value) throws BusinessObjectException;
    
    /**
     * Get the value of customValues.
     * @return the value of customValues.
	 * @see #setCustomValues
     */
    @MetaData (size=1, scale=0, offset=1219, required=false)
    public String getCustomValues();
    	
    /**
     * Set the value of customValues.
	 * @param value the new value of customValues.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCustomValues
     */
    public void setCustomValues(String value) throws BusinessObjectException;
    
    /**
     * Get the value of customComments.
     * @return the value of customComments.
	 * @see #setCustomComments
     */
    @MetaData (size=1, scale=0, offset=1220, required=false)
    public String getCustomComments();
    	
    /**
     * Set the value of customComments.
	 * @param value the new value of customComments.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCustomComments
     */
    public void setCustomComments(String value) throws BusinessObjectException;
}
