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
 * Interface for NotepadMainNotepadArea object.
 */
public interface NotepadMainNotepadArea
	extends UserContextAware  

{
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyNumber.
     * @return the value of policyNumber.
	 * @see #setPolicyNumber
     */
    @MetaData (size=15, scale=0, offset=3, required=false)
    public String getPolicyNumber();
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyNumber.
     * @return the value of agencyNumber.
	 * @see #setAgencyNumber
     */
    @MetaData (size=6, scale=0, offset=18, required=false)
    public String getAgencyNumber();
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=24, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distTableId.
     * @return the value of distTableId.
	 * @see #setDistTableId
     */
    @MetaData (size=3, scale=0, offset=34, required=false)
    public String getDistTableId();
    	
    /**
     * Set the value of distTableId.
	 * @param value the new value of distTableId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistTableId
     */
    public void setDistTableId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of noteType.
     * @return the value of noteType.
	 * @see #setNoteType
     */
    @MetaData (size=4, scale=0, offset=37, required=false, avref="Notetype")
    public String getNoteType();
    	
    /**
     * Set the value of noteType.
	 * @param value the new value of noteType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNoteType
     */
    public void setNoteType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of originalOperid.
     * @return the value of originalOperid.
	 * @see #setOriginalOperid
     */
    @MetaData (size=8, scale=0, offset=41, required=false)
    public String getOriginalOperid();
    	
    /**
     * Set the value of originalOperid.
	 * @param value the new value of originalOperid.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOriginalOperid
     */
    public void setOriginalOperid(String value) throws BusinessObjectException;
    
    /**
     * Get the value of originalDate.
     * @return the value of originalDate.
	 * @see #setOriginalDate
     */
    @MetaData (size=8, scale=0, offset=49, required=false)
    public Date getOriginalDate();
    	
    /**
     * Set the value of originalDate.
	 * @param value the new value of originalDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOriginalDate
     */
    public void setOriginalDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of changedOperid.
     * @return the value of changedOperid.
	 * @see #setChangedOperid
     */
    @MetaData (size=8, scale=0, offset=57, required=false)
    public String getChangedOperid();
    	
    /**
     * Set the value of changedOperid.
	 * @param value the new value of changedOperid.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChangedOperid
     */
    public void setChangedOperid(String value) throws BusinessObjectException;
    
    /**
     * Get the value of changedDate.
     * @return the value of changedDate.
	 * @see #setChangedDate
     */
    @MetaData (size=8, scale=0, offset=65, required=false)
    public Date getChangedDate();
    	
    /**
     * Set the value of changedDate.
	 * @param value the new value of changedDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChangedDate
     */
    public void setChangedDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of beginDate.
     * @return the value of beginDate.
	 * @see #setBeginDate
     */
    @MetaData (size=8, scale=0, offset=73, required=false)
    public Date getBeginDate();
    	
    /**
     * Set the value of beginDate.
	 * @param value the new value of beginDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBeginDate
     */
    public void setBeginDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of endDate.
     * @return the value of endDate.
	 * @see #setEndDate
     */
    @MetaData (size=8, scale=0, offset=81, required=false)
    public Date getEndDate();
    	
    /**
     * Set the value of endDate.
	 * @param value the new value of endDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEndDate
     */
    public void setEndDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of noteOrigination.
     * @return the value of noteOrigination.
	 * @see #setNoteOrigination
     */
    @MetaData (size=1, scale=0, offset=89, required=false)
    public String getNoteOrigination();
    	
    /**
     * Set the value of noteOrigination.
	 * @param value the new value of noteOrigination.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNoteOrigination
     */
    public void setNoteOrigination(String value) throws BusinessObjectException;
    
    /**
     * Get the value of noteResolution.
     * @return the value of noteResolution.
	 * @see #setNoteResolution
     */
    @MetaData (size=50, scale=0, offset=90, required=false)
    public String getNoteResolution();
    	
    /**
     * Set the value of noteResolution.
	 * @param value the new value of noteResolution.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNoteResolution
     */
    public void setNoteResolution(String value) throws BusinessObjectException;
    
    /**
     * Get the value of noteSeverity.
     * @return the value of noteSeverity.
	 * @see #setNoteSeverity
     */
    @MetaData (size=1, scale=0, offset=140, required=false, avref="Noteseverity")
    public String getNoteSeverity();
    	
    /**
     * Set the value of noteSeverity.
	 * @param value the new value of noteSeverity.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNoteSeverity
     */
    public void setNoteSeverity(String value) throws BusinessObjectException;
    
    /**
     * Get the value of textArea.
     * @return the value of textArea.
	 * @see #setTextArea
     */
    @MetaData (size=19000, scale=0, offset=141, required=false)
    public String getTextArea();
    	
    /**
     * Set the value of textArea.
	 * @param value the new value of textArea.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTextArea
     */
    public void setTextArea(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=19141, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiBeginDateInd.
     * @return the value of amiBeginDateInd.
	 * @see #setAmiBeginDateInd
     */
    @MetaData (size=1, scale=0, offset=19184, required=false)
    public String getAmiBeginDateInd();
    	
    /**
     * Set the value of amiBeginDateInd.
	 * @param value the new value of amiBeginDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiBeginDateInd
     */
    public void setAmiBeginDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiEndDateInd.
     * @return the value of amiEndDateInd.
	 * @see #setAmiEndDateInd
     */
    @MetaData (size=1, scale=0, offset=19185, required=false)
    public String getAmiEndDateInd();
    	
    /**
     * Set the value of amiEndDateInd.
	 * @param value the new value of amiEndDateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiEndDateInd
     */
    public void setAmiEndDateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiNoteSeverityInd.
     * @return the value of amiNoteSeverityInd.
	 * @see #setAmiNoteSeverityInd
     */
    @MetaData (size=1, scale=0, offset=19186, required=false)
    public String getAmiNoteSeverityInd();
    	
    /**
     * Set the value of amiNoteSeverityInd.
	 * @param value the new value of amiNoteSeverityInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiNoteSeverityInd
     */
    public void setAmiNoteSeverityInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiNotepadDataInd.
     * @return the value of amiNotepadDataInd.
	 * @see #setAmiNotepadDataInd
     */
    @MetaData (size=1, scale=0, offset=19187, required=false)
    public String getAmiNotepadDataInd();
    	
    /**
     * Set the value of amiNotepadDataInd.
	 * @param value the new value of amiNotepadDataInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiNotepadDataInd
     */
    public void setAmiNotepadDataInd(String value) throws BusinessObjectException;
}
