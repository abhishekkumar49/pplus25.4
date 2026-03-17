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
 * Interface for MassTerminationRecord object.
 */
public interface MassTerminationRecord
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
     * Get the value of masterAgentId.
     * @return the value of masterAgentId.
	 * @see #setMasterAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getMasterAgentId();
    	
    /**
     * Set the value of masterAgentId.
	 * @param value the new value of masterAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMasterAgentId
     */
    public void setMasterAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of MassTerminationRecordAgentIdList.
	 * @return the value of MassTerminationRecordAgentIdList
     */
    @MetaData (size=13, occurrenceCount=50, offset=13)
    public List<MassTerminationRecordAgentIdList> getMassTerminationRecordAgentIdList();
    
    /**
     * Create an new instance of MassTerminationRecordAgentIdListCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public MassTerminationRecordAgentIdList createMassTerminationRecordAgentIdList() throws BusinessObjectException;
    
    /**
	 * Remove an object from the MassTerminationRecordAgentIdList list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeMassTerminationRecordAgentIdList(MassTerminationRecordAgentIdList value) throws BusinessObjectException;
    
    
    /**
     * Get the value of terminationAction.
     * @return the value of terminationAction.
	 * @see #setTerminationAction
     */
    @MetaData (size=1, scale=0, offset=663, required=true, avref="TerminationAction")
    public String getTerminationAction();
    	
    /**
     * Set the value of terminationAction.
	 * @param value the new value of terminationAction.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationAction
     */
    public void setTerminationAction(String value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationDate.
     * @return the value of terminationDate.
	 * @see #setTerminationDate
     */
    @MetaData (size=8, scale=0, offset=664, required=true)
    public Date getTerminationDate();
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationReason.
     * @return the value of terminationReason.
	 * @see #setTerminationReason
     */
    @MetaData (size=2, scale=0, offset=672, required=true, avref="TerminationReason")
    public String getTerminationReason();
    	
    /**
     * Set the value of terminationReason.
	 * @param value the new value of terminationReason.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationReason
     */
    public void setTerminationReason(String value) throws BusinessObjectException;
    
    /**
     * Get the value of terminateDownlineSw.
     * @return the value of terminateDownlineSw.
	 * @see #setTerminateDownlineSw
     */
    @MetaData (size=1, scale=0, offset=674, required=false)
    public String getTerminateDownlineSw();
    	
    /**
     * Set the value of terminateDownlineSw.
	 * @param value the new value of terminateDownlineSw.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminateDownlineSw
     */
    public void setTerminateDownlineSw(String value) throws BusinessObjectException;
    
    /**
     * Get the value of recoupSw.
     * @return the value of recoupSw.
	 * @see #setRecoupSw
     */
    @MetaData (size=1, scale=0, offset=675, required=false)
    public String getRecoupSw();
    	
    /**
     * Set the value of recoupSw.
	 * @param value the new value of recoupSw.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRecoupSw
     */
    public void setRecoupSw(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revertToInd.
     * @return the value of revertToInd.
	 * @see #setRevertToInd
     */
    @MetaData (size=1, scale=0, offset=676, required=false, avref="CompRevertTo")
    public String getRevertToInd();
    	
    /**
     * Set the value of revertToInd.
	 * @param value the new value of revertToInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevertToInd
     */
    public void setRevertToInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revertToAgentId.
     * @return the value of revertToAgentId.
	 * @see #setRevertToAgentId
     */
    @MetaData (size=10, scale=0, offset=677, required=false)
    public String getRevertToAgentId();
    	
    /**
     * Set the value of revertToAgentId.
	 * @param value the new value of revertToAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevertToAgentId
     */
    public void setRevertToAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revertToAgentProfile.
     * @return the value of revertToAgentProfile.
	 * @see #setRevertToAgentProfile
     */
    @MetaData (size=3, scale=0, offset=687, required=false)
    public String getRevertToAgentProfile();
    	
    /**
     * Set the value of revertToAgentProfile.
	 * @param value the new value of revertToAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevertToAgentProfile
     */
    public void setRevertToAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of reversionOverrideSw.
     * @return the value of reversionOverrideSw.
	 * @see #setReversionOverrideSw
     */
    @MetaData (size=1, scale=0, offset=690, required=false)
    public String getReversionOverrideSw();
    	
    /**
     * Set the value of reversionOverrideSw.
	 * @param value the new value of reversionOverrideSw.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversionOverrideSw
     */
    public void setReversionOverrideSw(String value) throws BusinessObjectException;
    
    /**
     * Get the value of massTermInd.
     * @return the value of massTermInd.
	 * @see #setMassTermInd
     */
    @MetaData (size=1, scale=0, offset=691, required=false)
    public String getMassTermInd();
    	
    /**
     * Set the value of massTermInd.
	 * @param value the new value of massTermInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMassTermInd
     */
    public void setMassTermInd(String value) throws BusinessObjectException;
}
