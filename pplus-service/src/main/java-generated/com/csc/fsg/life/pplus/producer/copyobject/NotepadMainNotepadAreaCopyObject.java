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

import com.csc.fsg.life.pplus.producer.bo.NotepadMainNotepadArea;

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
 *  Copy Object class that represents copybook CXGDONPI.
 */
public class NotepadMainNotepadAreaCopyObject
    extends CopyObject 
    implements NotepadMainNotepadArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default NotepadMainNotepadAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public NotepadMainNotepadAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[19188];
        setCompanyCode("");
        setPolicyNumber("");
        setAgencyNumber("");
        setAgentId("");
        setDistTableId("");
        setNoteType("");
        setOriginalOperid("");
        setOriginalDate(null);
        setChangedOperid("");
        setChangedDate(null);
        setBeginDate(null);
        setEndDate(null);
        setNoteOrigination("");
        setNoteResolution("");
        setNoteSeverity("");
        setTextArea("");
        setTimeStamp("");
        replaceBytes(19167, 19184, convertToHost(Converter.ALPHANUM, 17, 0, ""));
        setAmiBeginDateInd("");
        setAmiEndDateInd("");
        setAmiNoteSeverityInd("");
        setAmiNotepadDataInd("");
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
        setNoteType(getDefaultString("noteType", NotepadMainNotepadArea.class));
        setNoteSeverity(getDefaultString("noteSeverity", NotepadMainNotepadArea.class));

        initialized = true;
    }

    /**
	 * Create a NotepadMainNotepadAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public NotepadMainNotepadAreaCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 19188)
            throw new CopyObjectException("Invalid length for NotepadMainNotepadArea copybook, length must be less than 19188 but length is " + copybookData.length);
               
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
		return "CXGDONPI";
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
    public boolean isNotepadMainNotepadAreaPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getPolicyNumber().trim().length() != 0)
            return true;
        if (getAgencyNumber().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getDistTableId().trim().length() != 0)
            return true;
        if (getNoteType().trim().length() != 0)
            return true;
        if (getOriginalOperid().trim().length() != 0)
            return true;
        if (getOriginalDate() != null)
            return true;
        if (getChangedOperid().trim().length() != 0)
            return true;
        if (getChangedDate() != null)
            return true;
        if (getBeginDate() != null)
            return true;
        if (getEndDate() != null)
            return true;
        if (getNoteOrigination().trim().length() != 0)
            return true;
        if (getNoteResolution().trim().length() != 0)
            return true;
        if (getNoteSeverity().trim().length() != 0)
            return true;
        if (getTextArea().trim().length() != 0)
            return true;
        if (getTimeStamp().trim().length() != 0)
            return true;
        if (getAmiBeginDateInd().trim().length() != 0)
            return true;
        if (getAmiEndDateInd().trim().length() != 0)
            return true;
        if (getAmiNoteSeverityInd().trim().length() != 0)
            return true;
        if (getAmiNotepadDataInd().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("companyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of policyNumber.
	 * @return the value of policyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyNumber
     */
    public String getPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(3, 18)).trim();
    }
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 15);
        validateString("policyNumber", 15, value);
        replaceBytes(3, 18, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of agencyNumber.
	 * @return the value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyNumber
     */
    public String getAgencyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(18, 24)).trim();
    }
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("agencyNumber", 6, value);
        replaceBytes(18, 24, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(24, 34)).trim();
    }
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId
     */
    public void setAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("agentId", 10, value);
        replaceBytes(24, 34, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of distTableId.
	 * @return the value of distTableId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistTableId
     */
    public String getDistTableId()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(34, 37)).trim();
    }
    	
    /**
     * Set the value of distTableId.
	 * @param value the new value of distTableId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistTableId
     */
    public void setDistTableId(String value)
        throws CopyObjectException
    {
        validateString("distTableId", 3, value);
        replaceBytes(34, 37, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of noteType.
	 * @return the value of noteType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNoteType
     */
    public String getNoteType()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(37, 41)).trim();
    }
    	
    /**
     * Set the value of noteType.
	 * @param value the new value of noteType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNoteType
     */
    public void setNoteType(String value)
        throws CopyObjectException
    {
        validateString("noteType", 4, value);
        replaceBytes(37, 41, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of originalOperid.
	 * @return the value of originalOperid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginalOperid
     */
    public String getOriginalOperid()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(41, 49)).trim();
    }
    	
    /**
     * Set the value of originalOperid.
	 * @param value the new value of originalOperid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOriginalOperid
     */
    public void setOriginalOperid(String value)
        throws CopyObjectException
    {
        validateString("originalOperid", 8, value);
        replaceBytes(41, 49, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of originalDate.
	 * @return the value of originalDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginalDate
     */
    public Date getOriginalDate()
    {
        return getDate(49, 57);
    }
    	
    /**
     * Set the value of originalDate.
	 * @param value the new value of originalDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOriginalDate
     */
    public void setOriginalDate(Date value)
        throws CopyObjectException
    {
        setDate("originalDate", 49, 57, value);
    }
    
    /**
     * Get the value of changedOperid.
	 * @return the value of changedOperid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChangedOperid
     */
    public String getChangedOperid()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(57, 65)).trim();
    }
    	
    /**
     * Set the value of changedOperid.
	 * @param value the new value of changedOperid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChangedOperid
     */
    public void setChangedOperid(String value)
        throws CopyObjectException
    {
        validateString("changedOperid", 8, value);
        replaceBytes(57, 65, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of changedDate.
	 * @return the value of changedDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChangedDate
     */
    public Date getChangedDate()
    {
        return getDate(65, 73);
    }
    	
    /**
     * Set the value of changedDate.
	 * @param value the new value of changedDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChangedDate
     */
    public void setChangedDate(Date value)
        throws CopyObjectException
    {
        setDate("changedDate", 65, 73, value);
    }
    
    /**
     * Get the value of beginDate.
	 * @return the value of beginDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBeginDate
     */
    public Date getBeginDate()
    {
        return getDate(73, 81);
    }
    	
    /**
     * Set the value of beginDate.
	 * @param value the new value of beginDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBeginDate
     */
    public void setBeginDate(Date value)
        throws CopyObjectException
    {
        setDate("beginDate", 73, 81, value);
    }
    
    /**
     * Get the value of endDate.
	 * @return the value of endDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEndDate
     */
    public Date getEndDate()
    {
        return getDate(81, 89);
    }
    	
    /**
     * Set the value of endDate.
	 * @param value the new value of endDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEndDate
     */
    public void setEndDate(Date value)
        throws CopyObjectException
    {
        setDate("endDate", 81, 89, value);
    }
    
    /**
     * Get the value of noteOrigination.
	 * @return the value of noteOrigination.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNoteOrigination
     */
    public String getNoteOrigination()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(89, 90)).trim();
    }
    	
    /**
     * Set the value of noteOrigination.
	 * @param value the new value of noteOrigination.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNoteOrigination
     */
    public void setNoteOrigination(String value)
        throws CopyObjectException
    {
        validateString("noteOrigination", 1, value);
        replaceBytes(89, 90, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of noteResolution.
	 * @return the value of noteResolution.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNoteResolution
     */
    public String getNoteResolution()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(90, 140)).trim();
    }
    	
    /**
     * Set the value of noteResolution.
	 * @param value the new value of noteResolution.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNoteResolution
     */
    public void setNoteResolution(String value)
        throws CopyObjectException
    {
        validateString("noteResolution", 50, value);
        replaceBytes(90, 140, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
     * Get the value of noteSeverity.
	 * @return the value of noteSeverity.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNoteSeverity
     */
    public String getNoteSeverity()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(140, 141)).trim();
    }
    	
    /**
     * Set the value of noteSeverity.
	 * @param value the new value of noteSeverity.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNoteSeverity
     */
    public void setNoteSeverity(String value)
        throws CopyObjectException
    {
        validateString("noteSeverity", 1, value);
        replaceBytes(140, 141, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of textArea.
	 * @return the value of textArea.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTextArea
     */
    public String getTextArea()
    {
        return convertFromHost(Converter.ALPHANUM, 19000, 0, getBytes(141, 19141)).trim();
    }
    	
    /**
     * Set the value of textArea.
	 * @param value the new value of textArea.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTextArea
     */
    public void setTextArea(String value)
        throws CopyObjectException
    {
        validateString("textArea", 19000, value);
        replaceBytes(141, 19141, convertToHost(Converter.ALPHANUM, 19000, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(19141, 19167)).trim();
    }
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value)
        throws CopyObjectException
    {
        validateString("timeStamp", 26, value);
        replaceBytes(19141, 19167, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of amiBeginDateInd.
	 * @return the value of amiBeginDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiBeginDateInd
     */
    public String getAmiBeginDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(19184, 19185)).trim();
    }
    	
    /**
     * Set the value of amiBeginDateInd.
	 * @param value the new value of amiBeginDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiBeginDateInd
     */
    public void setAmiBeginDateInd(String value)
        throws CopyObjectException
    {
        validateString("amiBeginDateInd", 1, value);
        replaceBytes(19184, 19185, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiEndDateInd.
	 * @return the value of amiEndDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiEndDateInd
     */
    public String getAmiEndDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(19185, 19186)).trim();
    }
    	
    /**
     * Set the value of amiEndDateInd.
	 * @param value the new value of amiEndDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiEndDateInd
     */
    public void setAmiEndDateInd(String value)
        throws CopyObjectException
    {
        validateString("amiEndDateInd", 1, value);
        replaceBytes(19185, 19186, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiNoteSeverityInd.
	 * @return the value of amiNoteSeverityInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiNoteSeverityInd
     */
    public String getAmiNoteSeverityInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(19186, 19187)).trim();
    }
    	
    /**
     * Set the value of amiNoteSeverityInd.
	 * @param value the new value of amiNoteSeverityInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiNoteSeverityInd
     */
    public void setAmiNoteSeverityInd(String value)
        throws CopyObjectException
    {
        validateString("amiNoteSeverityInd", 1, value);
        replaceBytes(19186, 19187, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiNotepadDataInd.
	 * @return the value of amiNotepadDataInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiNotepadDataInd
     */
    public String getAmiNotepadDataInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(19187, 19188)).trim();
    }
    	
    /**
     * Set the value of amiNotepadDataInd.
	 * @param value the new value of amiNotepadDataInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiNotepadDataInd
     */
    public void setAmiNotepadDataInd(String value)
        throws CopyObjectException
    {
        validateString("amiNotepadDataInd", 1, value);
        replaceBytes(19187, 19188, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("noteType", getNoteType(), e);
		validateField("noteSeverity", getNoteSeverity(), e);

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
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "PolicyNumber", detailList);
        addDetail(prefix, "AgencyNumber", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "DistTableId", detailList);
        addDetail(prefix, "NoteType", detailList);
        addDetail(prefix, "OriginalOperid", detailList);
        addDetail(prefix, "OriginalDate", detailList);
        addDetail(prefix, "ChangedOperid", detailList);
        addDetail(prefix, "ChangedDate", detailList);
        addDetail(prefix, "BeginDate", detailList);
        addDetail(prefix, "EndDate", detailList);
        addDetail(prefix, "NoteOrigination", detailList);
        addDetail(prefix, "NoteResolution", detailList);
        addDetail(prefix, "NoteSeverity", detailList);
        addDetail(prefix, "TextArea", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "AmiBeginDateInd", detailList);
        addDetail(prefix, "AmiEndDateInd", detailList);
        addDetail(prefix, "AmiNoteSeverityInd", detailList);
        addDetail(prefix, "AmiNotepadDataInd", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CompanyCode", getCompanyCode());
        builder.append("PolicyNumber", getPolicyNumber());
        builder.append("AgencyNumber", getAgencyNumber());
        builder.append("AgentId", getAgentId());
        builder.append("DistTableId", getDistTableId());
        builder.append("NoteType", getNoteType());
        builder.append("OriginalOperid", getOriginalOperid());
        builder.append("OriginalDate", getOriginalDate());
        builder.append("ChangedOperid", getChangedOperid());
        builder.append("ChangedDate", getChangedDate());
        builder.append("BeginDate", getBeginDate());
        builder.append("EndDate", getEndDate());
        builder.append("NoteOrigination", getNoteOrigination());
        builder.append("NoteResolution", getNoteResolution());
        builder.append("NoteSeverity", getNoteSeverity());
        builder.append("TextArea", getTextArea());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("AmiBeginDateInd", getAmiBeginDateInd());
        builder.append("AmiEndDateInd", getAmiEndDateInd());
        builder.append("AmiNoteSeverityInd", getAmiNoteSeverityInd());
        builder.append("AmiNotepadDataInd", getAmiNotepadDataInd());
        return builder.toString();
	}
}
