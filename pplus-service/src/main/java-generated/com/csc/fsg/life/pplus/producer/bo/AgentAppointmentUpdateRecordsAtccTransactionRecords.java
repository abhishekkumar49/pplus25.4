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
 * Interface for AgentAppointmentUpdateRecordsAtccTransactionRecords object.
 */
public interface AgentAppointmentUpdateRecordsAtccTransactionRecords
	extends UserContextAware  

{
    
    /**
     * Get the value of clientOrderNum.
     * @return the value of clientOrderNum.
	 * @see #setClientOrderNum
     */
    @MetaData (size=25, scale=0, offset=0, required=false)
    public String getClientOrderNum();
    	
    /**
     * Set the value of clientOrderNum.
	 * @param value the new value of clientOrderNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClientOrderNum
     */
    public void setClientOrderNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of orderNumber.
     * @return the value of orderNumber.
	 * @see #setOrderNumber
     */
    @MetaData (size=11, scale=0, offset=25, required=false)
    public String getOrderNumber();
    	
    /**
     * Set the value of orderNumber.
	 * @param value the new value of orderNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOrderNumber
     */
    public void setOrderNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of orderSequence.
     * @return the value of orderSequence.
	 * @see #setOrderSequence
     */
    @MetaData (size=15, scale=0, offset=36, required=false)
    public String getOrderSequence();
    	
    /**
     * Set the value of orderSequence.
	 * @param value the new value of orderSequence.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOrderSequence
     */
    public void setOrderSequence(String value) throws BusinessObjectException;
    
    /**
     * Get the value of orderStatus.
     * @return the value of orderStatus.
	 * @see #setOrderStatus
     */
    @MetaData (size=60, scale=0, offset=51, required=false)
    public String getOrderStatus();
    	
    /**
     * Set the value of orderStatus.
	 * @param value the new value of orderStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOrderStatus
     */
    public void setOrderStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of modifiedDate.
     * @return the value of modifiedDate.
	 * @see #setModifiedDate
     */
    @MetaData (size=22, scale=0, offset=111, required=false)
    public String getModifiedDate();
    	
    /**
     * Set the value of modifiedDate.
	 * @param value the new value of modifiedDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getModifiedDate
     */
    public void setModifiedDate(String value) throws BusinessObjectException;
    
    /**
     * Get the value of comment.
     * @return the value of comment.
	 * @see #setComment
     */
    @MetaData (size=4000, scale=0, offset=133, required=false)
    public String getComment();
    	
    /**
     * Set the value of comment.
	 * @param value the new value of comment.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getComment
     */
    public void setComment(String value) throws BusinessObjectException;
    
    /**
     * Get the value of itemNumber.
     * @return the value of itemNumber.
	 * @see #setItemNumber
     */
    @MetaData (size=15, scale=0, offset=4133, required=false)
    public Long getItemNumber();
    	
    /**
     * Set the value of itemNumber.
	 * @param value the new value of itemNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getItemNumber
     */
    public void setItemNumber(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of taxId.
     * @return the value of taxId.
	 * @see #setTaxId
     */
    @MetaData (size=11, scale=0, offset=4148, required=false)
    public String getTaxId();
    	
    /**
     * Set the value of taxId.
	 * @param value the new value of taxId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxId
     */
    public void setTaxId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of serviceInfo.
     * @return the value of serviceInfo.
	 * @see #setServiceInfo
     */
    @MetaData (size=60, scale=0, offset=4159, required=false)
    public String getServiceInfo();
    	
    /**
     * Set the value of serviceInfo.
	 * @param value the new value of serviceInfo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServiceInfo
     */
    public void setServiceInfo(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ftype.
     * @return the value of ftype.
	 * @see #setFtype
     */
    @MetaData (size=1, scale=0, offset=4219, required=false)
    public String getFtype();
    	
    /**
     * Set the value of ftype.
	 * @param value the new value of ftype.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFtype
     */
    public void setFtype(String value) throws BusinessObjectException;
    
    /**
     * Get the value of juris.
     * @return the value of juris.
	 * @see #setJuris
     */
    @MetaData (size=2, scale=0, offset=4220, required=false)
    public String getJuris();
    	
    /**
     * Set the value of juris.
	 * @param value the new value of juris.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getJuris
     */
    public void setJuris(String value) throws BusinessObjectException;
    
    /**
     * Get the value of jurisDesc.
     * @return the value of jurisDesc.
	 * @see #setJurisDesc
     */
    @MetaData (size=40, scale=0, offset=4222, required=false)
    public String getJurisDesc();
    	
    /**
     * Set the value of jurisDesc.
	 * @param value the new value of jurisDesc.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getJurisDesc
     */
    public void setJurisDesc(String value) throws BusinessObjectException;
    
    /**
     * Get the value of sponsoringCompany.
     * @return the value of sponsoringCompany.
	 * @see #setSponsoringCompany
     */
    @MetaData (size=50, scale=0, offset=4262, required=false)
    public String getSponsoringCompany();
    	
    /**
     * Set the value of sponsoringCompany.
	 * @param value the new value of sponsoringCompany.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSponsoringCompany
     */
    public void setSponsoringCompany(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statusInfo.
     * @return the value of statusInfo.
	 * @see #setStatusInfo
     */
    @MetaData (size=60, scale=0, offset=4312, required=false)
    public String getStatusInfo();
    	
    /**
     * Set the value of statusInfo.
	 * @param value the new value of statusInfo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatusInfo
     */
    public void setStatusInfo(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statusC.
     * @return the value of statusC.
	 * @see #setStatusC
     */
    @MetaData (size=2, scale=0, offset=4372, required=false)
    public String getStatusC();
    	
    /**
     * Set the value of statusC.
	 * @param value the new value of statusC.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatusC
     */
    public void setStatusC(String value) throws BusinessObjectException;
    
    /**
     * Get the value of modifiedDt.
     * @return the value of modifiedDt.
	 * @see #setModifiedDt
     */
    @MetaData (size=22, scale=0, offset=4374, required=false)
    public String getModifiedDt();
    	
    /**
     * Set the value of modifiedDt.
	 * @param value the new value of modifiedDt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getModifiedDt
     */
    public void setModifiedDt(String value) throws BusinessObjectException;
    
    /**
     * Get the value of itemComment.
     * @return the value of itemComment.
	 * @see #setItemComment
     */
    @MetaData (size=2000, scale=0, offset=4396, required=false)
    public String getItemComment();
    	
    /**
     * Set the value of itemComment.
	 * @param value the new value of itemComment.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getItemComment
     */
    public void setItemComment(String value) throws BusinessObjectException;
    
    /**
     * Get the value of description.
     * @return the value of description.
	 * @see #setDescription
     */
    @MetaData (size=200, scale=0, offset=6396, required=false)
    public String getDescription();
    	
    /**
     * Set the value of description.
	 * @param value the new value of description.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDescription
     */
    public void setDescription(String value) throws BusinessObjectException;
    
    /**
     * Get the value of niprCode.
     * @return the value of niprCode.
	 * @see #setNiprCode
     */
    @MetaData (size=5, scale=0, offset=6596, required=false)
    public Long getNiprCode();
    	
    /**
     * Set the value of niprCode.
	 * @param value the new value of niprCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNiprCode
     */
    public void setNiprCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=10, scale=0, offset=6601, required=false)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of reason.
     * @return the value of reason.
	 * @see #setReason
     */
    @MetaData (size=4000, scale=0, offset=6611, required=false)
    public String getReason();
    	
    /**
     * Set the value of reason.
	 * @param value the new value of reason.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReason
     */
    public void setReason(String value) throws BusinessObjectException;
    
    /**
     * Get the value of target.
     * @return the value of target.
	 * @see #setTarget
     */
    @MetaData (size=100, scale=0, offset=10611, required=false)
    public String getTarget();
    	
    /**
     * Set the value of target.
	 * @param value the new value of target.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTarget
     */
    public void setTarget(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addedDate.
     * @return the value of addedDate.
	 * @see #setAddedDate
     */
    @MetaData (size=30, scale=0, offset=10711, required=false)
    public String getAddedDate();
    	
    /**
     * Set the value of addedDate.
	 * @param value the new value of addedDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddedDate
     */
    public void setAddedDate(String value) throws BusinessObjectException;
    
    /**
     * Get the value of clientOrderNumber.
     * @return the value of clientOrderNumber.
	 * @see #setClientOrderNumber
     */
    @MetaData (size=11, scale=0, offset=10741, required=false)
    public Long getClientOrderNumber();
    	
    /**
     * Set the value of clientOrderNumber.
	 * @param value the new value of clientOrderNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClientOrderNumber
     */
    public void setClientOrderNumber(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of regedOrderNumber.
     * @return the value of regedOrderNumber.
	 * @see #setRegedOrderNumber
     */
    @MetaData (size=11, scale=0, offset=10752, required=false)
    public Long getRegedOrderNumber();
    	
    /**
     * Set the value of regedOrderNumber.
	 * @param value the new value of regedOrderNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRegedOrderNumber
     */
    public void setRegedOrderNumber(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of producer.
     * @return the value of producer.
	 * @see #setProducer
     */
    @MetaData (size=100, scale=0, offset=10763, required=false)
    public String getProducer();
    	
    /**
     * Set the value of producer.
	 * @param value the new value of producer.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducer
     */
    public void setProducer(String value) throws BusinessObjectException;
    
    /**
     * Get the value of filing.
     * @return the value of filing.
	 * @see #setFiling
     */
    @MetaData (size=15, scale=0, offset=10863, required=false)
    public String getFiling();
    	
    /**
     * Set the value of filing.
	 * @param value the new value of filing.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFiling
     */
    public void setFiling(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statusDescription.
     * @return the value of statusDescription.
	 * @see #setStatusDescription
     */
    @MetaData (size=500, scale=0, offset=10878, required=false)
    public String getStatusDescription();
    	
    /**
     * Set the value of statusDescription.
	 * @param value the new value of statusDescription.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatusDescription
     */
    public void setStatusDescription(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statusCode.
     * @return the value of statusCode.
	 * @see #setStatusCode
     */
    @MetaData (size=4, scale=0, offset=11378, required=false)
    public Long getStatusCode();
    	
    /**
     * Set the value of statusCode.
	 * @param value the new value of statusCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatusCode
     */
    public void setStatusCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of errorStatusDesc.
     * @return the value of errorStatusDesc.
	 * @see #setErrorStatusDesc
     */
    @MetaData (size=500, scale=0, offset=11382, required=false)
    public String getErrorStatusDesc();
    	
    /**
     * Set the value of errorStatusDesc.
	 * @param value the new value of errorStatusDesc.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrorStatusDesc
     */
    public void setErrorStatusDesc(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=11882, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errorInd.
     * @return the value of errorInd.
	 * @see #setErrorInd
     */
    @MetaData (size=1, scale=0, offset=11908, required=false)
    public String getErrorInd();
    	
    /**
     * Set the value of errorInd.
	 * @param value the new value of errorInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrorInd
     */
    public void setErrorInd(String value) throws BusinessObjectException;
}
