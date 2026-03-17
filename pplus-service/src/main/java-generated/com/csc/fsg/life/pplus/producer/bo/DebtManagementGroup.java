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
 * Interface for DebtManagementGroup object.
 */
public interface DebtManagementGroup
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
     * Get the value of debtMgmtGroupNum.
     * @return the value of debtMgmtGroupNum.
	 * @see #setDebtMgmtGroupNum
     */
    @MetaData (size=9, scale=0, offset=3, required=false)
    public Long getDebtMgmtGroupNum();
    	
    /**
     * Set the value of debtMgmtGroupNum.
	 * @param value the new value of debtMgmtGroupNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDebtMgmtGroupNum
     */
    public void setDebtMgmtGroupNum(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of debtMgmtGroupName.
     * @return the value of debtMgmtGroupName.
	 * @see #setDebtMgmtGroupName
     */
    @MetaData (size=105, scale=0, offset=7, required=false)
    public String getDebtMgmtGroupName();
    	
    /**
     * Set the value of debtMgmtGroupName.
	 * @param value the new value of debtMgmtGroupName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDebtMgmtGroupName
     */
    public void setDebtMgmtGroupName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of balanceAmount.
     * @return the value of balanceAmount.
	 * @see #setBalanceAmount
     */
    @MetaData (size=11, scale=2, offset=112, required=false)
    public Double getBalanceAmount();
    	
    /**
     * Set the value of balanceAmount.
	 * @param value the new value of balanceAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBalanceAmount
     */
    public void setBalanceAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of payCtr.
     * @return the value of payCtr.
	 * @see #setPayCtr
     */
    @MetaData (size=9, scale=0, offset=118, required=false)
    public Long getPayCtr();
    	
    /**
     * Set the value of payCtr.
	 * @param value the new value of payCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayCtr
     */
    public void setPayCtr(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of completionInd.
     * @return the value of completionInd.
	 * @see #setCompletionInd
     */
    @MetaData (size=1, scale=0, offset=123, required=false)
    public String getCompletionInd();
    	
    /**
     * Set the value of completionInd.
	 * @param value the new value of completionInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompletionInd
     */
    public void setCompletionInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=124, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of DebtManagementGroupDebtManageGrpAgents.
	 * @return the value of DebtManagementGroupDebtManageGrpAgents
     */
    @MetaData (size=14, occurrenceCount=100, offset=150)
    public List<DebtManagementGroupDebtManageGrpAgents> getDebtManagementGroupDebtManageGrpAgents();
    
    /**
     * Create an new instance of DebtManagementGroupDebtManageGrpAgentsCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public DebtManagementGroupDebtManageGrpAgents createDebtManagementGroupDebtManageGrpAgents() throws BusinessObjectException;
    
    /**
	 * Remove an object from the DebtManagementGroupDebtManageGrpAgents list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeDebtManagementGroupDebtManageGrpAgents(DebtManagementGroupDebtManageGrpAgents value) throws BusinessObjectException;
    
}
