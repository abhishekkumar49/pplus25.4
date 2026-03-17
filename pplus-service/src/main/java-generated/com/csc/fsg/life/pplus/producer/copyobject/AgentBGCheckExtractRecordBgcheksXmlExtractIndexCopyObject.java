package com.csc.fsg.life.pplus.producer.copyobject;

import java.util.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.service.ServiceValidationException;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.convert.Converter;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.common.util.NumberHelper;
import com.csc.fsg.life.common.util.FixedSizeArrayList;
import com.csc.fsg.life.common.util.ToStringBuilder;

import com.csc.fsg.life.pplus.producer.bo.AgentBGCheckExtractRecordBgcheksXmlExtractIndex;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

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
 
/**
 *  Copy Object class that represents copybook CXGDOBCX.
 */
public class AgentBGCheckExtractRecordBgcheksXmlExtractIndexCopyObject
    extends CopyObject 
    implements AgentBGCheckExtractRecordBgcheksXmlExtractIndex 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentBGCheckExtractRecordBgcheksXmlExtractIndexCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentBGCheckExtractRecordBgcheksXmlExtractIndexCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[1221];
        setFormatVersion("");
        setUserName("");
        setUserPwd("");
        setRequestId("");
        setRequester("");
        setClientNum("");
        setClientPackage("");
        setDupOverrideCd("");
        setClientBillingCd("");
        setSubjectWantsCopyInd("");
        setReqComments("");
        setSubFirstName("");
        setSubMiddleName("");
        setSubLastName("");
        setSubAddress1("");
        setSubAddress2("");
        setSubCityName("");
        setSubStateCode("");
        setSubZipCode("");
        setSubCountryCode("");
        setSubPhoneNum("");
        setSsnTaxIdNum("");
        setBirthDt(null);
        setEmailAddress("");
        setEduSchoolName("");
        setEduSchoolCityNm("");
        setEduSchoolStateCd("");
        setEduSchoolCountryCd("");
        setEduSchoolPhoneNum("");
        setEduDegreeNm("");
        setEduMajorNm("");
        setEduAttendedFromDt("");
        setEduAttendedToDt("");
        setEduToPresentInd("");
        setEduGraduatedInd("");
        setEduComments("");
        setEmpEmployerNm("");
        setEmpJobTitle("");
        setEmpFromEmployedDt("");
        setEmpToEmployedDt("");
        setEmpCurrentEmpInd("");
        setEmpRsonForLeaving("");
        setEmpSalaryLevel("");
        setEmpContactFirstNm("");
        setEmpContactLastNm("");
        setEmpContactJobTitle("");
        setEmpContactPhoneNum("");
        setEmpContactEmpInd("");
        setEmpComments("");
        setEmpAddress1("");
        setEmpAddress2("");
        setEmpCityName("");
        setEmpStateCode("");
        setEmpZipCode("");
        setEmpCountryCode("");
        setMvrStateCd("");
        setMvrLicenseNum("");
        setMvrComments("");
        setDesDesignationNm("");
        setDesIssuingOrg("");
        setDesLicenseId("");
        setDesYearsAssociated("");
        setDesComments("");
        setLicLicenseName("");
        setLicIssuingOrg("");
        setLicLicenseId("");
        setLicEffectiveDate("");
        setLicExpirationDate("");
        setLicComments("");
        setRefFirstName("");
        setRefMiddleName("");
        setRefLastName("");
        setRefAddress1("");
        setRefAddress2("");
        setRefCityName("");
        setRefStateCode("");
        setRefZipCode("");
        setRefCountryCode("");
        setRefPhoneNum("");
        setRefEmailAddress("");
        setRefCompany("");
        setRefComments("");
        setCustomValues("");
        setCustomComments("");
    }
    
    /**
	 * Creates this object and initializes all fields and sub-objects 
	 * with default values.   In addition, initializes the user context.
	 * @param userContext the user context.
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public void init(UserContext userContext) 
        throws CopyObjectException
    {
        if (initialized)
        	return;
        	
        setUserContext(userContext);

        initialized = true;
    }

    /**
	 * Create a AgentBGCheckExtractRecordBgcheksXmlExtractIndexCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentBGCheckExtractRecordBgcheksXmlExtractIndexCopyObject(UserContext userContext, byte[] copybookData) 
        throws CopyObjectException
    {
        this();
    	init(userContext, copybookData);
    }
    
    /**
	 * Initialization method for this copy object.  This initializes the copy object 
	 * using the data contained in the given byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public void init(UserContext userContext, byte[] copybookData)
    	throws CopyObjectException
    {
        if (copybookData.length > 1221)
            throw new CopyObjectException("Invalid length for AgentBGCheckExtractRecordBgcheksXmlExtractIndex copybook, length must be less than 1221 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CXGDOBCX";
	}

	/**
	 * Returns a byte array that represents the copybook.  This byte array is
	 * already converted to the appropriate format (ASCII, EBCIDIC, etc.) 
	 * as defined by the converter.
	 * @return a byte array that represents the copybook. 
	 * @throws CopyObjectException If conversion fails.
	 */
    public byte[] toBytes()
        throws CopyObjectException
    {
        return bytes;
    }

    /**
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isAgentBGCheckExtractRecordBgcheksXmlExtractIndexPopulated()
        throws CopyObjectException
    {
        if (getFormatVersion().trim().length() != 0)
            return true;
        if (getUserName().trim().length() != 0)
            return true;
        if (getUserPwd().trim().length() != 0)
            return true;
        if (getRequestId().trim().length() != 0)
            return true;
        if (getRequester().trim().length() != 0)
            return true;
        if (getClientNum().trim().length() != 0)
            return true;
        if (getClientPackage().trim().length() != 0)
            return true;
        if (getDupOverrideCd().trim().length() != 0)
            return true;
        if (getClientBillingCd().trim().length() != 0)
            return true;
        if (getSubjectWantsCopyInd().trim().length() != 0)
            return true;
        if (getReqComments().trim().length() != 0)
            return true;
        if (getSubFirstName().trim().length() != 0)
            return true;
        if (getSubMiddleName().trim().length() != 0)
            return true;
        if (getSubLastName().trim().length() != 0)
            return true;
        if (getSubAddress1().trim().length() != 0)
            return true;
        if (getSubAddress2().trim().length() != 0)
            return true;
        if (getSubCityName().trim().length() != 0)
            return true;
        if (getSubStateCode().trim().length() != 0)
            return true;
        if (getSubZipCode().trim().length() != 0)
            return true;
        if (getSubCountryCode().trim().length() != 0)
            return true;
        if (getSubPhoneNum().trim().length() != 0)
            return true;
        if (getSsnTaxIdNum().trim().length() != 0)
            return true;
        if (getBirthDt() != null)
            return true;
        if (getEmailAddress().trim().length() != 0)
            return true;
        if (getEduSchoolName().trim().length() != 0)
            return true;
        if (getEduSchoolCityNm().trim().length() != 0)
            return true;
        if (getEduSchoolStateCd().trim().length() != 0)
            return true;
        if (getEduSchoolCountryCd().trim().length() != 0)
            return true;
        if (getEduSchoolPhoneNum().trim().length() != 0)
            return true;
        if (getEduDegreeNm().trim().length() != 0)
            return true;
        if (getEduMajorNm().trim().length() != 0)
            return true;
        if (getEduAttendedFromDt().trim().length() != 0)
            return true;
        if (getEduAttendedToDt().trim().length() != 0)
            return true;
        if (getEduToPresentInd().trim().length() != 0)
            return true;
        if (getEduGraduatedInd().trim().length() != 0)
            return true;
        if (getEduComments().trim().length() != 0)
            return true;
        if (getEmpEmployerNm().trim().length() != 0)
            return true;
        if (getEmpJobTitle().trim().length() != 0)
            return true;
        if (getEmpFromEmployedDt().trim().length() != 0)
            return true;
        if (getEmpToEmployedDt().trim().length() != 0)
            return true;
        if (getEmpCurrentEmpInd().trim().length() != 0)
            return true;
        if (getEmpRsonForLeaving().trim().length() != 0)
            return true;
        if (getEmpSalaryLevel().trim().length() != 0)
            return true;
        if (getEmpContactFirstNm().trim().length() != 0)
            return true;
        if (getEmpContactLastNm().trim().length() != 0)
            return true;
        if (getEmpContactJobTitle().trim().length() != 0)
            return true;
        if (getEmpContactPhoneNum().trim().length() != 0)
            return true;
        if (getEmpContactEmpInd().trim().length() != 0)
            return true;
        if (getEmpComments().trim().length() != 0)
            return true;
        if (getEmpAddress1().trim().length() != 0)
            return true;
        if (getEmpAddress2().trim().length() != 0)
            return true;
        if (getEmpCityName().trim().length() != 0)
            return true;
        if (getEmpStateCode().trim().length() != 0)
            return true;
        if (getEmpZipCode().trim().length() != 0)
            return true;
        if (getEmpCountryCode().trim().length() != 0)
            return true;
        if (getMvrStateCd().trim().length() != 0)
            return true;
        if (getMvrLicenseNum().trim().length() != 0)
            return true;
        if (getMvrComments().trim().length() != 0)
            return true;
        if (getDesDesignationNm().trim().length() != 0)
            return true;
        if (getDesIssuingOrg().trim().length() != 0)
            return true;
        if (getDesLicenseId().trim().length() != 0)
            return true;
        if (getDesYearsAssociated().trim().length() != 0)
            return true;
        if (getDesComments().trim().length() != 0)
            return true;
        if (getLicLicenseName().trim().length() != 0)
            return true;
        if (getLicIssuingOrg().trim().length() != 0)
            return true;
        if (getLicLicenseId().trim().length() != 0)
            return true;
        if (getLicEffectiveDate().trim().length() != 0)
            return true;
        if (getLicExpirationDate().trim().length() != 0)
            return true;
        if (getLicComments().trim().length() != 0)
            return true;
        if (getRefFirstName().trim().length() != 0)
            return true;
        if (getRefMiddleName().trim().length() != 0)
            return true;
        if (getRefLastName().trim().length() != 0)
            return true;
        if (getRefAddress1().trim().length() != 0)
            return true;
        if (getRefAddress2().trim().length() != 0)
            return true;
        if (getRefCityName().trim().length() != 0)
            return true;
        if (getRefStateCode().trim().length() != 0)
            return true;
        if (getRefZipCode().trim().length() != 0)
            return true;
        if (getRefCountryCode().trim().length() != 0)
            return true;
        if (getRefPhoneNum().trim().length() != 0)
            return true;
        if (getRefEmailAddress().trim().length() != 0)
            return true;
        if (getRefCompany().trim().length() != 0)
            return true;
        if (getRefComments().trim().length() != 0)
            return true;
        if (getCustomValues().trim().length() != 0)
            return true;
        if (getCustomComments().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of formatVersion.
	 * @return the value of formatVersion.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFormatVersion
     */
    public String getFormatVersion()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(0, 30)).trim();
    }
    	
    /**
     * Set the value of formatVersion.
	 * @param value the new value of formatVersion.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFormatVersion
     */
    public void setFormatVersion(String value)
        throws CopyObjectException
    {
        validateString("formatVersion", 30, value);
        replaceBytes(0, 30, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of userName.
	 * @return the value of userName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserName
     */
    public String getUserName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(30, 60)).trim();
    }
    	
    /**
     * Set the value of userName.
	 * @param value the new value of userName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserName
     */
    public void setUserName(String value)
        throws CopyObjectException
    {
        validateString("userName", 30, value);
        replaceBytes(30, 60, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of userPwd.
	 * @return the value of userPwd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserPwd
     */
    public String getUserPwd()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(60, 90)).trim();
    }
    	
    /**
     * Set the value of userPwd.
	 * @param value the new value of userPwd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserPwd
     */
    public void setUserPwd(String value)
        throws CopyObjectException
    {
        validateString("userPwd", 30, value);
        replaceBytes(60, 90, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of requestId.
	 * @return the value of requestId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRequestId
     */
    public String getRequestId()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(90, 190)).trim();
    }
    	
    /**
     * Set the value of requestId.
	 * @param value the new value of requestId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRequestId
     */
    public void setRequestId(String value)
        throws CopyObjectException
    {
        validateString("requestId", 100, value);
        replaceBytes(90, 190, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of requester.
	 * @return the value of requester.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRequester
     */
    public String getRequester()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(190, 290)).trim();
    }
    	
    /**
     * Set the value of requester.
	 * @param value the new value of requester.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRequester
     */
    public void setRequester(String value)
        throws CopyObjectException
    {
        validateString("requester", 100, value);
        replaceBytes(190, 290, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of clientNum.
	 * @return the value of clientNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClientNum
     */
    public String getClientNum()
    {
        return convertFromHost(Converter.ALPHANUM, 7, 0, getBytes(290, 297)).trim();
    }
    	
    /**
     * Set the value of clientNum.
	 * @param value the new value of clientNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClientNum
     */
    public void setClientNum(String value)
        throws CopyObjectException
    {
        validateString("clientNum", 7, value);
        replaceBytes(290, 297, convertToHost(Converter.ALPHANUM, 7, 0, value));
    }
    
    /**
     * Get the value of clientPackage.
	 * @return the value of clientPackage.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClientPackage
     */
    public String getClientPackage()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(297, 397)).trim();
    }
    	
    /**
     * Set the value of clientPackage.
	 * @param value the new value of clientPackage.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClientPackage
     */
    public void setClientPackage(String value)
        throws CopyObjectException
    {
        validateString("clientPackage", 100, value);
        replaceBytes(297, 397, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of dupOverrideCd.
	 * @return the value of dupOverrideCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDupOverrideCd
     */
    public String getDupOverrideCd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(397, 398)).trim();
    }
    	
    /**
     * Set the value of dupOverrideCd.
	 * @param value the new value of dupOverrideCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDupOverrideCd
     */
    public void setDupOverrideCd(String value)
        throws CopyObjectException
    {
        validateString("dupOverrideCd", 1, value);
        replaceBytes(397, 398, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of clientBillingCd.
	 * @return the value of clientBillingCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClientBillingCd
     */
    public String getClientBillingCd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(398, 399)).trim();
    }
    	
    /**
     * Set the value of clientBillingCd.
	 * @param value the new value of clientBillingCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClientBillingCd
     */
    public void setClientBillingCd(String value)
        throws CopyObjectException
    {
        validateString("clientBillingCd", 1, value);
        replaceBytes(398, 399, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of subjectWantsCopyInd.
	 * @return the value of subjectWantsCopyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSubjectWantsCopyInd
     */
    public String getSubjectWantsCopyInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(399, 400)).trim();
    }
    	
    /**
     * Set the value of subjectWantsCopyInd.
	 * @param value the new value of subjectWantsCopyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSubjectWantsCopyInd
     */
    public void setSubjectWantsCopyInd(String value)
        throws CopyObjectException
    {
        validateString("subjectWantsCopyInd", 1, value);
        replaceBytes(399, 400, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of reqComments.
	 * @return the value of reqComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReqComments
     */
    public String getReqComments()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(400, 401)).trim();
    }
    	
    /**
     * Set the value of reqComments.
	 * @param value the new value of reqComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReqComments
     */
    public void setReqComments(String value)
        throws CopyObjectException
    {
        validateString("reqComments", 1, value);
        replaceBytes(400, 401, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of subFirstName.
	 * @return the value of subFirstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSubFirstName
     */
    public String getSubFirstName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(401, 436)).trim();
    }
    	
    /**
     * Set the value of subFirstName.
	 * @param value the new value of subFirstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSubFirstName
     */
    public void setSubFirstName(String value)
        throws CopyObjectException
    {
        validateString("subFirstName", 35, value);
        replaceBytes(401, 436, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of subMiddleName.
	 * @return the value of subMiddleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSubMiddleName
     */
    public String getSubMiddleName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(436, 471)).trim();
    }
    	
    /**
     * Set the value of subMiddleName.
	 * @param value the new value of subMiddleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSubMiddleName
     */
    public void setSubMiddleName(String value)
        throws CopyObjectException
    {
        validateString("subMiddleName", 35, value);
        replaceBytes(436, 471, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of subLastName.
	 * @return the value of subLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSubLastName
     */
    public String getSubLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(471, 571)).trim();
    }
    	
    /**
     * Set the value of subLastName.
	 * @param value the new value of subLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSubLastName
     */
    public void setSubLastName(String value)
        throws CopyObjectException
    {
        validateString("subLastName", 100, value);
        replaceBytes(471, 571, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of subAddress1.
	 * @return the value of subAddress1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSubAddress1
     */
    public String getSubAddress1()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(571, 671)).trim();
    }
    	
    /**
     * Set the value of subAddress1.
	 * @param value the new value of subAddress1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSubAddress1
     */
    public void setSubAddress1(String value)
        throws CopyObjectException
    {
        validateString("subAddress1", 100, value);
        replaceBytes(571, 671, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of subAddress2.
	 * @return the value of subAddress2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSubAddress2
     */
    public String getSubAddress2()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(671, 771)).trim();
    }
    	
    /**
     * Set the value of subAddress2.
	 * @param value the new value of subAddress2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSubAddress2
     */
    public void setSubAddress2(String value)
        throws CopyObjectException
    {
        validateString("subAddress2", 100, value);
        replaceBytes(671, 771, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of subCityName.
	 * @return the value of subCityName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSubCityName
     */
    public String getSubCityName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(771, 806)).trim();
    }
    	
    /**
     * Set the value of subCityName.
	 * @param value the new value of subCityName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSubCityName
     */
    public void setSubCityName(String value)
        throws CopyObjectException
    {
        validateString("subCityName", 35, value);
        replaceBytes(771, 806, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of subStateCode.
	 * @return the value of subStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSubStateCode
     */
    public String getSubStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(806, 810)).trim();
    }
    	
    /**
     * Set the value of subStateCode.
	 * @param value the new value of subStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSubStateCode
     */
    public void setSubStateCode(String value)
        throws CopyObjectException
    {
        validateString("subStateCode", 4, value);
        replaceBytes(806, 810, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of subZipCode.
	 * @return the value of subZipCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSubZipCode
     */
    public String getSubZipCode()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(810, 820)).trim();
    }
    	
    /**
     * Set the value of subZipCode.
	 * @param value the new value of subZipCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSubZipCode
     */
    public void setSubZipCode(String value)
        throws CopyObjectException
    {
        validateString("subZipCode", 10, value);
        replaceBytes(810, 820, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of subCountryCode.
	 * @return the value of subCountryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSubCountryCode
     */
    public String getSubCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 200, 0, getBytes(820, 1020)).trim();
    }
    	
    /**
     * Set the value of subCountryCode.
	 * @param value the new value of subCountryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSubCountryCode
     */
    public void setSubCountryCode(String value)
        throws CopyObjectException
    {
        validateString("subCountryCode", 200, value);
        replaceBytes(820, 1020, convertToHost(Converter.ALPHANUM, 200, 0, value));
    }
    
    /**
     * Get the value of subPhoneNum.
	 * @return the value of subPhoneNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSubPhoneNum
     */
    public String getSubPhoneNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(1020, 1040)).trim();
    }
    	
    /**
     * Set the value of subPhoneNum.
	 * @param value the new value of subPhoneNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSubPhoneNum
     */
    public void setSubPhoneNum(String value)
        throws CopyObjectException
    {
        validateString("subPhoneNum", 20, value);
        replaceBytes(1020, 1040, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of ssnTaxIdNum.
	 * @return the value of ssnTaxIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSsnTaxIdNum
     */
    public String getSsnTaxIdNum()
    {
        return convertFromHost(Converter.ALPHANUM, 11, 0, getBytes(1040, 1051)).trim();
    }
    	
    /**
     * Set the value of ssnTaxIdNum.
	 * @param value the new value of ssnTaxIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSsnTaxIdNum
     */
    public void setSsnTaxIdNum(String value)
        throws CopyObjectException
    {
        validateString("ssnTaxIdNum", 11, value);
        replaceBytes(1040, 1051, convertToHost(Converter.ALPHANUM, 11, 0, value));
    }
    
    /**
     * Get the value of birthDt.
	 * @return the value of birthDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBirthDt
     */
    public Date getBirthDt()
    {
        Date date = null;
        String date10 = convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1051, 1061));
        if (date10.equals("0001/01/01"))
            return date;
            
        try {
            date = DateHelper.parseDate9s(date10, "yyyy/MM/dd");
        } catch(Exception e) {
            log.error(e);
        }
        return date;
    }
    	
    /**
     * Set the value of birthDt.
	 * @param value the new value of birthDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBirthDt
     */
    public void setBirthDt(Date value)
        throws CopyObjectException
    {
        String date10String = "0001/01/01";
        if (value != null) {
            validateDate("birthDt", 10, value);
            Calendar cal = Calendar.getInstance();
            cal.setTime(value);
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH) + 1;
            int day = cal.get(Calendar.DAY_OF_MONTH);
            String yearString = String.valueOf(year);
            if (year == 1)
                yearString = "000" + year;
            String monthString = String.valueOf(month);
            if (month < 10)
                monthString = "0" + month;
            String dayString = String.valueOf(day);
            if (day < 10)
                dayString = "0" + day;
            date10String = yearString + "/"
                        + monthString + "/"
                        + dayString;
        }
        replaceBytes(1051, 1061, convertToHost(Converter.ALPHANUM, 10, 0, date10String));
    }
    
    /**
     * Get the value of emailAddress.
	 * @return the value of emailAddress.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmailAddress
     */
    public String getEmailAddress()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(1061, 1161)).trim();
    }
    	
    /**
     * Set the value of emailAddress.
	 * @param value the new value of emailAddress.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmailAddress
     */
    public void setEmailAddress(String value)
        throws CopyObjectException
    {
        validateString("emailAddress", 100, value);
        replaceBytes(1061, 1161, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of eduSchoolName.
	 * @return the value of eduSchoolName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEduSchoolName
     */
    public String getEduSchoolName()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1161, 1162)).trim();
    }
    	
    /**
     * Set the value of eduSchoolName.
	 * @param value the new value of eduSchoolName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEduSchoolName
     */
    public void setEduSchoolName(String value)
        throws CopyObjectException
    {
        validateString("eduSchoolName", 1, value);
        replaceBytes(1161, 1162, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eduSchoolCityNm.
	 * @return the value of eduSchoolCityNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEduSchoolCityNm
     */
    public String getEduSchoolCityNm()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1162, 1163)).trim();
    }
    	
    /**
     * Set the value of eduSchoolCityNm.
	 * @param value the new value of eduSchoolCityNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEduSchoolCityNm
     */
    public void setEduSchoolCityNm(String value)
        throws CopyObjectException
    {
        validateString("eduSchoolCityNm", 1, value);
        replaceBytes(1162, 1163, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eduSchoolStateCd.
	 * @return the value of eduSchoolStateCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEduSchoolStateCd
     */
    public String getEduSchoolStateCd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1163, 1164)).trim();
    }
    	
    /**
     * Set the value of eduSchoolStateCd.
	 * @param value the new value of eduSchoolStateCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEduSchoolStateCd
     */
    public void setEduSchoolStateCd(String value)
        throws CopyObjectException
    {
        validateString("eduSchoolStateCd", 1, value);
        replaceBytes(1163, 1164, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eduSchoolCountryCd.
	 * @return the value of eduSchoolCountryCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEduSchoolCountryCd
     */
    public String getEduSchoolCountryCd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1164, 1165)).trim();
    }
    	
    /**
     * Set the value of eduSchoolCountryCd.
	 * @param value the new value of eduSchoolCountryCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEduSchoolCountryCd
     */
    public void setEduSchoolCountryCd(String value)
        throws CopyObjectException
    {
        validateString("eduSchoolCountryCd", 1, value);
        replaceBytes(1164, 1165, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eduSchoolPhoneNum.
	 * @return the value of eduSchoolPhoneNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEduSchoolPhoneNum
     */
    public String getEduSchoolPhoneNum()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1165, 1166)).trim();
    }
    	
    /**
     * Set the value of eduSchoolPhoneNum.
	 * @param value the new value of eduSchoolPhoneNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEduSchoolPhoneNum
     */
    public void setEduSchoolPhoneNum(String value)
        throws CopyObjectException
    {
        validateString("eduSchoolPhoneNum", 1, value);
        replaceBytes(1165, 1166, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eduDegreeNm.
	 * @return the value of eduDegreeNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEduDegreeNm
     */
    public String getEduDegreeNm()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1166, 1167)).trim();
    }
    	
    /**
     * Set the value of eduDegreeNm.
	 * @param value the new value of eduDegreeNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEduDegreeNm
     */
    public void setEduDegreeNm(String value)
        throws CopyObjectException
    {
        validateString("eduDegreeNm", 1, value);
        replaceBytes(1166, 1167, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eduMajorNm.
	 * @return the value of eduMajorNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEduMajorNm
     */
    public String getEduMajorNm()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1167, 1168)).trim();
    }
    	
    /**
     * Set the value of eduMajorNm.
	 * @param value the new value of eduMajorNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEduMajorNm
     */
    public void setEduMajorNm(String value)
        throws CopyObjectException
    {
        validateString("eduMajorNm", 1, value);
        replaceBytes(1167, 1168, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eduAttendedFromDt.
	 * @return the value of eduAttendedFromDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEduAttendedFromDt
     */
    public String getEduAttendedFromDt()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1168, 1169)).trim();
    }
    	
    /**
     * Set the value of eduAttendedFromDt.
	 * @param value the new value of eduAttendedFromDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEduAttendedFromDt
     */
    public void setEduAttendedFromDt(String value)
        throws CopyObjectException
    {
        validateString("eduAttendedFromDt", 1, value);
        replaceBytes(1168, 1169, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eduAttendedToDt.
	 * @return the value of eduAttendedToDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEduAttendedToDt
     */
    public String getEduAttendedToDt()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1169, 1170)).trim();
    }
    	
    /**
     * Set the value of eduAttendedToDt.
	 * @param value the new value of eduAttendedToDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEduAttendedToDt
     */
    public void setEduAttendedToDt(String value)
        throws CopyObjectException
    {
        validateString("eduAttendedToDt", 1, value);
        replaceBytes(1169, 1170, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eduToPresentInd.
	 * @return the value of eduToPresentInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEduToPresentInd
     */
    public String getEduToPresentInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1170, 1171)).trim();
    }
    	
    /**
     * Set the value of eduToPresentInd.
	 * @param value the new value of eduToPresentInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEduToPresentInd
     */
    public void setEduToPresentInd(String value)
        throws CopyObjectException
    {
        validateString("eduToPresentInd", 1, value);
        replaceBytes(1170, 1171, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eduGraduatedInd.
	 * @return the value of eduGraduatedInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEduGraduatedInd
     */
    public String getEduGraduatedInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1171, 1172)).trim();
    }
    	
    /**
     * Set the value of eduGraduatedInd.
	 * @param value the new value of eduGraduatedInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEduGraduatedInd
     */
    public void setEduGraduatedInd(String value)
        throws CopyObjectException
    {
        validateString("eduGraduatedInd", 1, value);
        replaceBytes(1171, 1172, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eduComments.
	 * @return the value of eduComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEduComments
     */
    public String getEduComments()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1172, 1173)).trim();
    }
    	
    /**
     * Set the value of eduComments.
	 * @param value the new value of eduComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEduComments
     */
    public void setEduComments(String value)
        throws CopyObjectException
    {
        validateString("eduComments", 1, value);
        replaceBytes(1172, 1173, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empEmployerNm.
	 * @return the value of empEmployerNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpEmployerNm
     */
    public String getEmpEmployerNm()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1173, 1174)).trim();
    }
    	
    /**
     * Set the value of empEmployerNm.
	 * @param value the new value of empEmployerNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpEmployerNm
     */
    public void setEmpEmployerNm(String value)
        throws CopyObjectException
    {
        validateString("empEmployerNm", 1, value);
        replaceBytes(1173, 1174, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empJobTitle.
	 * @return the value of empJobTitle.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpJobTitle
     */
    public String getEmpJobTitle()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1174, 1175)).trim();
    }
    	
    /**
     * Set the value of empJobTitle.
	 * @param value the new value of empJobTitle.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpJobTitle
     */
    public void setEmpJobTitle(String value)
        throws CopyObjectException
    {
        validateString("empJobTitle", 1, value);
        replaceBytes(1174, 1175, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empFromEmployedDt.
	 * @return the value of empFromEmployedDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpFromEmployedDt
     */
    public String getEmpFromEmployedDt()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1175, 1176)).trim();
    }
    	
    /**
     * Set the value of empFromEmployedDt.
	 * @param value the new value of empFromEmployedDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpFromEmployedDt
     */
    public void setEmpFromEmployedDt(String value)
        throws CopyObjectException
    {
        validateString("empFromEmployedDt", 1, value);
        replaceBytes(1175, 1176, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empToEmployedDt.
	 * @return the value of empToEmployedDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpToEmployedDt
     */
    public String getEmpToEmployedDt()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1176, 1177)).trim();
    }
    	
    /**
     * Set the value of empToEmployedDt.
	 * @param value the new value of empToEmployedDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpToEmployedDt
     */
    public void setEmpToEmployedDt(String value)
        throws CopyObjectException
    {
        validateString("empToEmployedDt", 1, value);
        replaceBytes(1176, 1177, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empCurrentEmpInd.
	 * @return the value of empCurrentEmpInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpCurrentEmpInd
     */
    public String getEmpCurrentEmpInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1177, 1178)).trim();
    }
    	
    /**
     * Set the value of empCurrentEmpInd.
	 * @param value the new value of empCurrentEmpInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpCurrentEmpInd
     */
    public void setEmpCurrentEmpInd(String value)
        throws CopyObjectException
    {
        validateString("empCurrentEmpInd", 1, value);
        replaceBytes(1177, 1178, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empRsonForLeaving.
	 * @return the value of empRsonForLeaving.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpRsonForLeaving
     */
    public String getEmpRsonForLeaving()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1178, 1179)).trim();
    }
    	
    /**
     * Set the value of empRsonForLeaving.
	 * @param value the new value of empRsonForLeaving.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpRsonForLeaving
     */
    public void setEmpRsonForLeaving(String value)
        throws CopyObjectException
    {
        validateString("empRsonForLeaving", 1, value);
        replaceBytes(1178, 1179, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empSalaryLevel.
	 * @return the value of empSalaryLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpSalaryLevel
     */
    public String getEmpSalaryLevel()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1179, 1180)).trim();
    }
    	
    /**
     * Set the value of empSalaryLevel.
	 * @param value the new value of empSalaryLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpSalaryLevel
     */
    public void setEmpSalaryLevel(String value)
        throws CopyObjectException
    {
        validateString("empSalaryLevel", 1, value);
        replaceBytes(1179, 1180, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empContactFirstNm.
	 * @return the value of empContactFirstNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpContactFirstNm
     */
    public String getEmpContactFirstNm()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1180, 1181)).trim();
    }
    	
    /**
     * Set the value of empContactFirstNm.
	 * @param value the new value of empContactFirstNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpContactFirstNm
     */
    public void setEmpContactFirstNm(String value)
        throws CopyObjectException
    {
        validateString("empContactFirstNm", 1, value);
        replaceBytes(1180, 1181, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empContactLastNm.
	 * @return the value of empContactLastNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpContactLastNm
     */
    public String getEmpContactLastNm()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1181, 1182)).trim();
    }
    	
    /**
     * Set the value of empContactLastNm.
	 * @param value the new value of empContactLastNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpContactLastNm
     */
    public void setEmpContactLastNm(String value)
        throws CopyObjectException
    {
        validateString("empContactLastNm", 1, value);
        replaceBytes(1181, 1182, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empContactJobTitle.
	 * @return the value of empContactJobTitle.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpContactJobTitle
     */
    public String getEmpContactJobTitle()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1182, 1183)).trim();
    }
    	
    /**
     * Set the value of empContactJobTitle.
	 * @param value the new value of empContactJobTitle.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpContactJobTitle
     */
    public void setEmpContactJobTitle(String value)
        throws CopyObjectException
    {
        validateString("empContactJobTitle", 1, value);
        replaceBytes(1182, 1183, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empContactPhoneNum.
	 * @return the value of empContactPhoneNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpContactPhoneNum
     */
    public String getEmpContactPhoneNum()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1183, 1184)).trim();
    }
    	
    /**
     * Set the value of empContactPhoneNum.
	 * @param value the new value of empContactPhoneNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpContactPhoneNum
     */
    public void setEmpContactPhoneNum(String value)
        throws CopyObjectException
    {
        validateString("empContactPhoneNum", 1, value);
        replaceBytes(1183, 1184, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empContactEmpInd.
	 * @return the value of empContactEmpInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpContactEmpInd
     */
    public String getEmpContactEmpInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1184, 1185)).trim();
    }
    	
    /**
     * Set the value of empContactEmpInd.
	 * @param value the new value of empContactEmpInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpContactEmpInd
     */
    public void setEmpContactEmpInd(String value)
        throws CopyObjectException
    {
        validateString("empContactEmpInd", 1, value);
        replaceBytes(1184, 1185, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empComments.
	 * @return the value of empComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpComments
     */
    public String getEmpComments()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1185, 1186)).trim();
    }
    	
    /**
     * Set the value of empComments.
	 * @param value the new value of empComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpComments
     */
    public void setEmpComments(String value)
        throws CopyObjectException
    {
        validateString("empComments", 1, value);
        replaceBytes(1185, 1186, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empAddress1.
	 * @return the value of empAddress1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpAddress1
     */
    public String getEmpAddress1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1186, 1187)).trim();
    }
    	
    /**
     * Set the value of empAddress1.
	 * @param value the new value of empAddress1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpAddress1
     */
    public void setEmpAddress1(String value)
        throws CopyObjectException
    {
        validateString("empAddress1", 1, value);
        replaceBytes(1186, 1187, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empAddress2.
	 * @return the value of empAddress2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpAddress2
     */
    public String getEmpAddress2()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1187, 1188)).trim();
    }
    	
    /**
     * Set the value of empAddress2.
	 * @param value the new value of empAddress2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpAddress2
     */
    public void setEmpAddress2(String value)
        throws CopyObjectException
    {
        validateString("empAddress2", 1, value);
        replaceBytes(1187, 1188, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empCityName.
	 * @return the value of empCityName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpCityName
     */
    public String getEmpCityName()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1188, 1189)).trim();
    }
    	
    /**
     * Set the value of empCityName.
	 * @param value the new value of empCityName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpCityName
     */
    public void setEmpCityName(String value)
        throws CopyObjectException
    {
        validateString("empCityName", 1, value);
        replaceBytes(1188, 1189, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empStateCode.
	 * @return the value of empStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpStateCode
     */
    public String getEmpStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1189, 1190)).trim();
    }
    	
    /**
     * Set the value of empStateCode.
	 * @param value the new value of empStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpStateCode
     */
    public void setEmpStateCode(String value)
        throws CopyObjectException
    {
        validateString("empStateCode", 1, value);
        replaceBytes(1189, 1190, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empZipCode.
	 * @return the value of empZipCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpZipCode
     */
    public String getEmpZipCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1190, 1191)).trim();
    }
    	
    /**
     * Set the value of empZipCode.
	 * @param value the new value of empZipCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpZipCode
     */
    public void setEmpZipCode(String value)
        throws CopyObjectException
    {
        validateString("empZipCode", 1, value);
        replaceBytes(1190, 1191, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of empCountryCode.
	 * @return the value of empCountryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmpCountryCode
     */
    public String getEmpCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1191, 1192)).trim();
    }
    	
    /**
     * Set the value of empCountryCode.
	 * @param value the new value of empCountryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmpCountryCode
     */
    public void setEmpCountryCode(String value)
        throws CopyObjectException
    {
        validateString("empCountryCode", 1, value);
        replaceBytes(1191, 1192, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of mvrStateCd.
	 * @return the value of mvrStateCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMvrStateCd
     */
    public String getMvrStateCd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1192, 1193)).trim();
    }
    	
    /**
     * Set the value of mvrStateCd.
	 * @param value the new value of mvrStateCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMvrStateCd
     */
    public void setMvrStateCd(String value)
        throws CopyObjectException
    {
        validateString("mvrStateCd", 1, value);
        replaceBytes(1192, 1193, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of mvrLicenseNum.
	 * @return the value of mvrLicenseNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMvrLicenseNum
     */
    public String getMvrLicenseNum()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1193, 1194)).trim();
    }
    	
    /**
     * Set the value of mvrLicenseNum.
	 * @param value the new value of mvrLicenseNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMvrLicenseNum
     */
    public void setMvrLicenseNum(String value)
        throws CopyObjectException
    {
        validateString("mvrLicenseNum", 1, value);
        replaceBytes(1193, 1194, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of mvrComments.
	 * @return the value of mvrComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMvrComments
     */
    public String getMvrComments()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1194, 1195)).trim();
    }
    	
    /**
     * Set the value of mvrComments.
	 * @param value the new value of mvrComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMvrComments
     */
    public void setMvrComments(String value)
        throws CopyObjectException
    {
        validateString("mvrComments", 1, value);
        replaceBytes(1194, 1195, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of desDesignationNm.
	 * @return the value of desDesignationNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDesDesignationNm
     */
    public String getDesDesignationNm()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1195, 1196)).trim();
    }
    	
    /**
     * Set the value of desDesignationNm.
	 * @param value the new value of desDesignationNm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDesDesignationNm
     */
    public void setDesDesignationNm(String value)
        throws CopyObjectException
    {
        validateString("desDesignationNm", 1, value);
        replaceBytes(1195, 1196, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of desIssuingOrg.
	 * @return the value of desIssuingOrg.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDesIssuingOrg
     */
    public String getDesIssuingOrg()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1196, 1197)).trim();
    }
    	
    /**
     * Set the value of desIssuingOrg.
	 * @param value the new value of desIssuingOrg.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDesIssuingOrg
     */
    public void setDesIssuingOrg(String value)
        throws CopyObjectException
    {
        validateString("desIssuingOrg", 1, value);
        replaceBytes(1196, 1197, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of desLicenseId.
	 * @return the value of desLicenseId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDesLicenseId
     */
    public String getDesLicenseId()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1197, 1198)).trim();
    }
    	
    /**
     * Set the value of desLicenseId.
	 * @param value the new value of desLicenseId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDesLicenseId
     */
    public void setDesLicenseId(String value)
        throws CopyObjectException
    {
        validateString("desLicenseId", 1, value);
        replaceBytes(1197, 1198, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of desYearsAssociated.
	 * @return the value of desYearsAssociated.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDesYearsAssociated
     */
    public String getDesYearsAssociated()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1198, 1199)).trim();
    }
    	
    /**
     * Set the value of desYearsAssociated.
	 * @param value the new value of desYearsAssociated.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDesYearsAssociated
     */
    public void setDesYearsAssociated(String value)
        throws CopyObjectException
    {
        validateString("desYearsAssociated", 1, value);
        replaceBytes(1198, 1199, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of desComments.
	 * @return the value of desComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDesComments
     */
    public String getDesComments()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1199, 1200)).trim();
    }
    	
    /**
     * Set the value of desComments.
	 * @param value the new value of desComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDesComments
     */
    public void setDesComments(String value)
        throws CopyObjectException
    {
        validateString("desComments", 1, value);
        replaceBytes(1199, 1200, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of licLicenseName.
	 * @return the value of licLicenseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicLicenseName
     */
    public String getLicLicenseName()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1200, 1201)).trim();
    }
    	
    /**
     * Set the value of licLicenseName.
	 * @param value the new value of licLicenseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicLicenseName
     */
    public void setLicLicenseName(String value)
        throws CopyObjectException
    {
        validateString("licLicenseName", 1, value);
        replaceBytes(1200, 1201, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of licIssuingOrg.
	 * @return the value of licIssuingOrg.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicIssuingOrg
     */
    public String getLicIssuingOrg()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1201, 1202)).trim();
    }
    	
    /**
     * Set the value of licIssuingOrg.
	 * @param value the new value of licIssuingOrg.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicIssuingOrg
     */
    public void setLicIssuingOrg(String value)
        throws CopyObjectException
    {
        validateString("licIssuingOrg", 1, value);
        replaceBytes(1201, 1202, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of licLicenseId.
	 * @return the value of licLicenseId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicLicenseId
     */
    public String getLicLicenseId()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1202, 1203)).trim();
    }
    	
    /**
     * Set the value of licLicenseId.
	 * @param value the new value of licLicenseId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicLicenseId
     */
    public void setLicLicenseId(String value)
        throws CopyObjectException
    {
        validateString("licLicenseId", 1, value);
        replaceBytes(1202, 1203, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of licEffectiveDate.
	 * @return the value of licEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicEffectiveDate
     */
    public String getLicEffectiveDate()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1203, 1204)).trim();
    }
    	
    /**
     * Set the value of licEffectiveDate.
	 * @param value the new value of licEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicEffectiveDate
     */
    public void setLicEffectiveDate(String value)
        throws CopyObjectException
    {
        validateString("licEffectiveDate", 1, value);
        replaceBytes(1203, 1204, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of licExpirationDate.
	 * @return the value of licExpirationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicExpirationDate
     */
    public String getLicExpirationDate()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1204, 1205)).trim();
    }
    	
    /**
     * Set the value of licExpirationDate.
	 * @param value the new value of licExpirationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicExpirationDate
     */
    public void setLicExpirationDate(String value)
        throws CopyObjectException
    {
        validateString("licExpirationDate", 1, value);
        replaceBytes(1204, 1205, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of licComments.
	 * @return the value of licComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicComments
     */
    public String getLicComments()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1205, 1206)).trim();
    }
    	
    /**
     * Set the value of licComments.
	 * @param value the new value of licComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicComments
     */
    public void setLicComments(String value)
        throws CopyObjectException
    {
        validateString("licComments", 1, value);
        replaceBytes(1205, 1206, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refFirstName.
	 * @return the value of refFirstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefFirstName
     */
    public String getRefFirstName()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1206, 1207)).trim();
    }
    	
    /**
     * Set the value of refFirstName.
	 * @param value the new value of refFirstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefFirstName
     */
    public void setRefFirstName(String value)
        throws CopyObjectException
    {
        validateString("refFirstName", 1, value);
        replaceBytes(1206, 1207, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refMiddleName.
	 * @return the value of refMiddleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefMiddleName
     */
    public String getRefMiddleName()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1207, 1208)).trim();
    }
    	
    /**
     * Set the value of refMiddleName.
	 * @param value the new value of refMiddleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefMiddleName
     */
    public void setRefMiddleName(String value)
        throws CopyObjectException
    {
        validateString("refMiddleName", 1, value);
        replaceBytes(1207, 1208, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refLastName.
	 * @return the value of refLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefLastName
     */
    public String getRefLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1208, 1209)).trim();
    }
    	
    /**
     * Set the value of refLastName.
	 * @param value the new value of refLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefLastName
     */
    public void setRefLastName(String value)
        throws CopyObjectException
    {
        validateString("refLastName", 1, value);
        replaceBytes(1208, 1209, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refAddress1.
	 * @return the value of refAddress1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefAddress1
     */
    public String getRefAddress1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1209, 1210)).trim();
    }
    	
    /**
     * Set the value of refAddress1.
	 * @param value the new value of refAddress1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefAddress1
     */
    public void setRefAddress1(String value)
        throws CopyObjectException
    {
        validateString("refAddress1", 1, value);
        replaceBytes(1209, 1210, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refAddress2.
	 * @return the value of refAddress2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefAddress2
     */
    public String getRefAddress2()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1210, 1211)).trim();
    }
    	
    /**
     * Set the value of refAddress2.
	 * @param value the new value of refAddress2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefAddress2
     */
    public void setRefAddress2(String value)
        throws CopyObjectException
    {
        validateString("refAddress2", 1, value);
        replaceBytes(1210, 1211, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refCityName.
	 * @return the value of refCityName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefCityName
     */
    public String getRefCityName()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1211, 1212)).trim();
    }
    	
    /**
     * Set the value of refCityName.
	 * @param value the new value of refCityName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefCityName
     */
    public void setRefCityName(String value)
        throws CopyObjectException
    {
        validateString("refCityName", 1, value);
        replaceBytes(1211, 1212, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refStateCode.
	 * @return the value of refStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefStateCode
     */
    public String getRefStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1212, 1213)).trim();
    }
    	
    /**
     * Set the value of refStateCode.
	 * @param value the new value of refStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefStateCode
     */
    public void setRefStateCode(String value)
        throws CopyObjectException
    {
        validateString("refStateCode", 1, value);
        replaceBytes(1212, 1213, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refZipCode.
	 * @return the value of refZipCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefZipCode
     */
    public String getRefZipCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1213, 1214)).trim();
    }
    	
    /**
     * Set the value of refZipCode.
	 * @param value the new value of refZipCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefZipCode
     */
    public void setRefZipCode(String value)
        throws CopyObjectException
    {
        validateString("refZipCode", 1, value);
        replaceBytes(1213, 1214, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refCountryCode.
	 * @return the value of refCountryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefCountryCode
     */
    public String getRefCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1214, 1215)).trim();
    }
    	
    /**
     * Set the value of refCountryCode.
	 * @param value the new value of refCountryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefCountryCode
     */
    public void setRefCountryCode(String value)
        throws CopyObjectException
    {
        validateString("refCountryCode", 1, value);
        replaceBytes(1214, 1215, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refPhoneNum.
	 * @return the value of refPhoneNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefPhoneNum
     */
    public String getRefPhoneNum()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1215, 1216)).trim();
    }
    	
    /**
     * Set the value of refPhoneNum.
	 * @param value the new value of refPhoneNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefPhoneNum
     */
    public void setRefPhoneNum(String value)
        throws CopyObjectException
    {
        validateString("refPhoneNum", 1, value);
        replaceBytes(1215, 1216, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refEmailAddress.
	 * @return the value of refEmailAddress.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefEmailAddress
     */
    public String getRefEmailAddress()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1216, 1217)).trim();
    }
    	
    /**
     * Set the value of refEmailAddress.
	 * @param value the new value of refEmailAddress.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefEmailAddress
     */
    public void setRefEmailAddress(String value)
        throws CopyObjectException
    {
        validateString("refEmailAddress", 1, value);
        replaceBytes(1216, 1217, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refCompany.
	 * @return the value of refCompany.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefCompany
     */
    public String getRefCompany()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1217, 1218)).trim();
    }
    	
    /**
     * Set the value of refCompany.
	 * @param value the new value of refCompany.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefCompany
     */
    public void setRefCompany(String value)
        throws CopyObjectException
    {
        validateString("refCompany", 1, value);
        replaceBytes(1217, 1218, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of refComments.
	 * @return the value of refComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefComments
     */
    public String getRefComments()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1218, 1219)).trim();
    }
    	
    /**
     * Set the value of refComments.
	 * @param value the new value of refComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefComments
     */
    public void setRefComments(String value)
        throws CopyObjectException
    {
        validateString("refComments", 1, value);
        replaceBytes(1218, 1219, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of customValues.
	 * @return the value of customValues.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCustomValues
     */
    public String getCustomValues()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1219, 1220)).trim();
    }
    	
    /**
     * Set the value of customValues.
	 * @param value the new value of customValues.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCustomValues
     */
    public void setCustomValues(String value)
        throws CopyObjectException
    {
        validateString("customValues", 1, value);
        replaceBytes(1219, 1220, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of customComments.
	 * @return the value of customComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCustomComments
     */
    public String getCustomComments()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1220, 1221)).trim();
    }
    	
    /**
     * Set the value of customComments.
	 * @param value the new value of customComments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCustomComments
     */
    public void setCustomComments(String value)
        throws CopyObjectException
    {
        validateString("customComments", 1, value);
        replaceBytes(1220, 1221, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();


		// If there were any invalid allowable values throw exception.
		if (e.hasMessages())
			throw e;
    }

    /**
	 * Returns a list of detail objects.  Each object in the list represents one field 
	 * in the copybook.
	 * @param prefix A string to prefix field names with.
	 * @return a list of detail objects.
	 */
    public List<HistoryDetailItem> toDetailList(String prefix)
    {
	    List<HistoryDetailItem> detailList = new ArrayList<HistoryDetailItem>();
        addDetail(prefix, "FormatVersion", detailList);
        addDetail(prefix, "UserName", detailList);
        addDetail(prefix, "UserPwd", detailList);
        addDetail(prefix, "RequestId", detailList);
        addDetail(prefix, "Requester", detailList);
        addDetail(prefix, "ClientNum", detailList);
        addDetail(prefix, "ClientPackage", detailList);
        addDetail(prefix, "DupOverrideCd", detailList);
        addDetail(prefix, "ClientBillingCd", detailList);
        addDetail(prefix, "SubjectWantsCopyInd", detailList);
        addDetail(prefix, "ReqComments", detailList);
        addDetail(prefix, "SubFirstName", detailList);
        addDetail(prefix, "SubMiddleName", detailList);
        addDetail(prefix, "SubLastName", detailList);
        addDetail(prefix, "SubAddress1", detailList);
        addDetail(prefix, "SubAddress2", detailList);
        addDetail(prefix, "SubCityName", detailList);
        addDetail(prefix, "SubStateCode", detailList);
        addDetail(prefix, "SubZipCode", detailList);
        addDetail(prefix, "SubCountryCode", detailList);
        addDetail(prefix, "SubPhoneNum", detailList);
        addDetail(prefix, "SsnTaxIdNum", detailList);
        addDetail(prefix, "BirthDt", detailList);
        addDetail(prefix, "EmailAddress", detailList);
        addDetail(prefix, "EduSchoolName", detailList);
        addDetail(prefix, "EduSchoolCityNm", detailList);
        addDetail(prefix, "EduSchoolStateCd", detailList);
        addDetail(prefix, "EduSchoolCountryCd", detailList);
        addDetail(prefix, "EduSchoolPhoneNum", detailList);
        addDetail(prefix, "EduDegreeNm", detailList);
        addDetail(prefix, "EduMajorNm", detailList);
        addDetail(prefix, "EduAttendedFromDt", detailList);
        addDetail(prefix, "EduAttendedToDt", detailList);
        addDetail(prefix, "EduToPresentInd", detailList);
        addDetail(prefix, "EduGraduatedInd", detailList);
        addDetail(prefix, "EduComments", detailList);
        addDetail(prefix, "EmpEmployerNm", detailList);
        addDetail(prefix, "EmpJobTitle", detailList);
        addDetail(prefix, "EmpFromEmployedDt", detailList);
        addDetail(prefix, "EmpToEmployedDt", detailList);
        addDetail(prefix, "EmpCurrentEmpInd", detailList);
        addDetail(prefix, "EmpRsonForLeaving", detailList);
        addDetail(prefix, "EmpSalaryLevel", detailList);
        addDetail(prefix, "EmpContactFirstNm", detailList);
        addDetail(prefix, "EmpContactLastNm", detailList);
        addDetail(prefix, "EmpContactJobTitle", detailList);
        addDetail(prefix, "EmpContactPhoneNum", detailList);
        addDetail(prefix, "EmpContactEmpInd", detailList);
        addDetail(prefix, "EmpComments", detailList);
        addDetail(prefix, "EmpAddress1", detailList);
        addDetail(prefix, "EmpAddress2", detailList);
        addDetail(prefix, "EmpCityName", detailList);
        addDetail(prefix, "EmpStateCode", detailList);
        addDetail(prefix, "EmpZipCode", detailList);
        addDetail(prefix, "EmpCountryCode", detailList);
        addDetail(prefix, "MvrStateCd", detailList);
        addDetail(prefix, "MvrLicenseNum", detailList);
        addDetail(prefix, "MvrComments", detailList);
        addDetail(prefix, "DesDesignationNm", detailList);
        addDetail(prefix, "DesIssuingOrg", detailList);
        addDetail(prefix, "DesLicenseId", detailList);
        addDetail(prefix, "DesYearsAssociated", detailList);
        addDetail(prefix, "DesComments", detailList);
        addDetail(prefix, "LicLicenseName", detailList);
        addDetail(prefix, "LicIssuingOrg", detailList);
        addDetail(prefix, "LicLicenseId", detailList);
        addDetail(prefix, "LicEffectiveDate", detailList);
        addDetail(prefix, "LicExpirationDate", detailList);
        addDetail(prefix, "LicComments", detailList);
        addDetail(prefix, "RefFirstName", detailList);
        addDetail(prefix, "RefMiddleName", detailList);
        addDetail(prefix, "RefLastName", detailList);
        addDetail(prefix, "RefAddress1", detailList);
        addDetail(prefix, "RefAddress2", detailList);
        addDetail(prefix, "RefCityName", detailList);
        addDetail(prefix, "RefStateCode", detailList);
        addDetail(prefix, "RefZipCode", detailList);
        addDetail(prefix, "RefCountryCode", detailList);
        addDetail(prefix, "RefPhoneNum", detailList);
        addDetail(prefix, "RefEmailAddress", detailList);
        addDetail(prefix, "RefCompany", detailList);
        addDetail(prefix, "RefComments", detailList);
        addDetail(prefix, "CustomValues", detailList);
        addDetail(prefix, "CustomComments", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("FormatVersion", getFormatVersion());
        builder.append("UserName", getUserName());
        builder.append("UserPwd", getUserPwd());
        builder.append("RequestId", getRequestId());
        builder.append("Requester", getRequester());
        builder.append("ClientNum", getClientNum());
        builder.append("ClientPackage", getClientPackage());
        builder.append("DupOverrideCd", getDupOverrideCd());
        builder.append("ClientBillingCd", getClientBillingCd());
        builder.append("SubjectWantsCopyInd", getSubjectWantsCopyInd());
        builder.append("ReqComments", getReqComments());
        builder.append("SubFirstName", getSubFirstName());
        builder.append("SubMiddleName", getSubMiddleName());
        builder.append("SubLastName", getSubLastName());
        builder.append("SubAddress1", getSubAddress1());
        builder.append("SubAddress2", getSubAddress2());
        builder.append("SubCityName", getSubCityName());
        builder.append("SubStateCode", getSubStateCode());
        builder.append("SubZipCode", getSubZipCode());
        builder.append("SubCountryCode", getSubCountryCode());
        builder.append("SubPhoneNum", getSubPhoneNum());
        builder.append("SsnTaxIdNum", getSsnTaxIdNum());
        builder.append("BirthDt", getBirthDt());
        builder.append("EmailAddress", getEmailAddress());
        builder.append("EduSchoolName", getEduSchoolName());
        builder.append("EduSchoolCityNm", getEduSchoolCityNm());
        builder.append("EduSchoolStateCd", getEduSchoolStateCd());
        builder.append("EduSchoolCountryCd", getEduSchoolCountryCd());
        builder.append("EduSchoolPhoneNum", getEduSchoolPhoneNum());
        builder.append("EduDegreeNm", getEduDegreeNm());
        builder.append("EduMajorNm", getEduMajorNm());
        builder.append("EduAttendedFromDt", getEduAttendedFromDt());
        builder.append("EduAttendedToDt", getEduAttendedToDt());
        builder.append("EduToPresentInd", getEduToPresentInd());
        builder.append("EduGraduatedInd", getEduGraduatedInd());
        builder.append("EduComments", getEduComments());
        builder.append("EmpEmployerNm", getEmpEmployerNm());
        builder.append("EmpJobTitle", getEmpJobTitle());
        builder.append("EmpFromEmployedDt", getEmpFromEmployedDt());
        builder.append("EmpToEmployedDt", getEmpToEmployedDt());
        builder.append("EmpCurrentEmpInd", getEmpCurrentEmpInd());
        builder.append("EmpRsonForLeaving", getEmpRsonForLeaving());
        builder.append("EmpSalaryLevel", getEmpSalaryLevel());
        builder.append("EmpContactFirstNm", getEmpContactFirstNm());
        builder.append("EmpContactLastNm", getEmpContactLastNm());
        builder.append("EmpContactJobTitle", getEmpContactJobTitle());
        builder.append("EmpContactPhoneNum", getEmpContactPhoneNum());
        builder.append("EmpContactEmpInd", getEmpContactEmpInd());
        builder.append("EmpComments", getEmpComments());
        builder.append("EmpAddress1", getEmpAddress1());
        builder.append("EmpAddress2", getEmpAddress2());
        builder.append("EmpCityName", getEmpCityName());
        builder.append("EmpStateCode", getEmpStateCode());
        builder.append("EmpZipCode", getEmpZipCode());
        builder.append("EmpCountryCode", getEmpCountryCode());
        builder.append("MvrStateCd", getMvrStateCd());
        builder.append("MvrLicenseNum", getMvrLicenseNum());
        builder.append("MvrComments", getMvrComments());
        builder.append("DesDesignationNm", getDesDesignationNm());
        builder.append("DesIssuingOrg", getDesIssuingOrg());
        builder.append("DesLicenseId", getDesLicenseId());
        builder.append("DesYearsAssociated", getDesYearsAssociated());
        builder.append("DesComments", getDesComments());
        builder.append("LicLicenseName", getLicLicenseName());
        builder.append("LicIssuingOrg", getLicIssuingOrg());
        builder.append("LicLicenseId", getLicLicenseId());
        builder.append("LicEffectiveDate", getLicEffectiveDate());
        builder.append("LicExpirationDate", getLicExpirationDate());
        builder.append("LicComments", getLicComments());
        builder.append("RefFirstName", getRefFirstName());
        builder.append("RefMiddleName", getRefMiddleName());
        builder.append("RefLastName", getRefLastName());
        builder.append("RefAddress1", getRefAddress1());
        builder.append("RefAddress2", getRefAddress2());
        builder.append("RefCityName", getRefCityName());
        builder.append("RefStateCode", getRefStateCode());
        builder.append("RefZipCode", getRefZipCode());
        builder.append("RefCountryCode", getRefCountryCode());
        builder.append("RefPhoneNum", getRefPhoneNum());
        builder.append("RefEmailAddress", getRefEmailAddress());
        builder.append("RefCompany", getRefCompany());
        builder.append("RefComments", getRefComments());
        builder.append("CustomValues", getCustomValues());
        builder.append("CustomComments", getCustomComments());
        return builder.toString();
	}
}
