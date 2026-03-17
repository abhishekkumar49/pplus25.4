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
 * Interface for PayOnDemandPodArea object.
 */
public interface PayOnDemandPodArea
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
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mstrAgentId.
     * @return the value of mstrAgentId.
	 * @see #setMstrAgentId
     */
    @MetaData (size=10, scale=0, offset=13, required=false)
    public String getMstrAgentId();
    	
    /**
     * Set the value of mstrAgentId.
	 * @param value the new value of mstrAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMstrAgentId
     */
    public void setMstrAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of currentGrossComp.
     * @return the value of currentGrossComp.
	 * @see #setCurrentGrossComp
     */
    @MetaData (size=11, scale=2, offset=23, required=false)
    public Double getCurrentGrossComp();
    	
    /**
     * Set the value of currentGrossComp.
	 * @param value the new value of currentGrossComp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCurrentGrossComp
     */
    public void setCurrentGrossComp(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of outstandingPodAmt.
     * @return the value of outstandingPodAmt.
	 * @see #setOutstandingPodAmt
     */
    @MetaData (size=11, scale=2, offset=29, required=false)
    public Double getOutstandingPodAmt();
    	
    /**
     * Set the value of outstandingPodAmt.
	 * @param value the new value of outstandingPodAmt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOutstandingPodAmt
     */
    public void setOutstandingPodAmt(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of miscDeductionAmt.
     * @return the value of miscDeductionAmt.
	 * @see #setMiscDeductionAmt
     */
    @MetaData (size=11, scale=2, offset=35, required=false)
    public Double getMiscDeductionAmt();
    	
    /**
     * Set the value of miscDeductionAmt.
	 * @param value the new value of miscDeductionAmt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMiscDeductionAmt
     */
    public void setMiscDeductionAmt(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of deferredComp.
     * @return the value of deferredComp.
	 * @see #setDeferredComp
     */
    @MetaData (size=11, scale=2, offset=41, required=false)
    public Double getDeferredComp();
    	
    /**
     * Set the value of deferredComp.
	 * @param value the new value of deferredComp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeferredComp
     */
    public void setDeferredComp(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of deficitAcctPayoff.
     * @return the value of deficitAcctPayoff.
	 * @see #setDeficitAcctPayoff
     */
    @MetaData (size=11, scale=2, offset=47, required=false)
    public Double getDeficitAcctPayoff();
    	
    /**
     * Set the value of deficitAcctPayoff.
	 * @param value the new value of deficitAcctPayoff.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeficitAcctPayoff
     */
    public void setDeficitAcctPayoff(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceInterestCharges.
     * @return the value of advanceInterestCharges.
	 * @see #setAdvanceInterestCharges
     */
    @MetaData (size=11, scale=2, offset=53, required=false)
    public Double getAdvanceInterestCharges();
    	
    /**
     * Set the value of advanceInterestCharges.
	 * @param value the new value of advanceInterestCharges.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceInterestCharges
     */
    public void setAdvanceInterestCharges(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of secondaryInterestCharges.
     * @return the value of secondaryInterestCharges.
	 * @see #setSecondaryInterestCharges
     */
    @MetaData (size=11, scale=2, offset=59, required=false)
    public Double getSecondaryInterestCharges();
    	
    /**
     * Set the value of secondaryInterestCharges.
	 * @param value the new value of secondaryInterestCharges.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSecondaryInterestCharges
     */
    public void setSecondaryInterestCharges(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of deferredInterestCharges.
     * @return the value of deferredInterestCharges.
	 * @see #setDeferredInterestCharges
     */
    @MetaData (size=11, scale=2, offset=65, required=false)
    public Double getDeferredInterestCharges();
    	
    /**
     * Set the value of deferredInterestCharges.
	 * @param value the new value of deferredInterestCharges.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeferredInterestCharges
     */
    public void setDeferredInterestCharges(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of assignmentsAmt.
     * @return the value of assignmentsAmt.
	 * @see #setAssignmentsAmt
     */
    @MetaData (size=11, scale=2, offset=71, required=false)
    public Double getAssignmentsAmt();
    	
    /**
     * Set the value of assignmentsAmt.
	 * @param value the new value of assignmentsAmt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAssignmentsAmt
     */
    public void setAssignmentsAmt(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of podPctAllowed.
     * @return the value of podPctAllowed.
	 * @see #setPodPctAllowed
     */
    @MetaData (size=11, scale=2, offset=77, required=false)
    public Double getPodPctAllowed();
    	
    /**
     * Set the value of podPctAllowed.
	 * @param value the new value of podPctAllowed.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPodPctAllowed
     */
    public void setPodPctAllowed(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of minimumPodAmt.
     * @return the value of minimumPodAmt.
	 * @see #setMinimumPodAmt
     */
    @MetaData (size=11, scale=2, offset=83, required=false)
    public Double getMinimumPodAmt();
    	
    /**
     * Set the value of minimumPodAmt.
	 * @param value the new value of minimumPodAmt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMinimumPodAmt
     */
    public void setMinimumPodAmt(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of maximumPodAmt.
     * @return the value of maximumPodAmt.
	 * @see #setMaximumPodAmt
     */
    @MetaData (size=11, scale=2, offset=89, required=false)
    public Double getMaximumPodAmt();
    	
    /**
     * Set the value of maximumPodAmt.
	 * @param value the new value of maximumPodAmt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMaximumPodAmt
     */
    public void setMaximumPodAmt(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of netPodAvail.
     * @return the value of netPodAvail.
	 * @see #setNetPodAvail
     */
    @MetaData (size=11, scale=2, offset=95, required=false)
    public Double getNetPodAvail();
    	
    /**
     * Set the value of netPodAvail.
	 * @param value the new value of netPodAvail.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNetPodAvail
     */
    public void setNetPodAvail(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of numRequestAllowed.
     * @return the value of numRequestAllowed.
	 * @see #setNumRequestAllowed
     */
    @MetaData (size=2, scale=0, offset=101, required=false)
    public Long getNumRequestAllowed();
    	
    /**
     * Set the value of numRequestAllowed.
	 * @param value the new value of numRequestAllowed.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumRequestAllowed
     */
    public void setNumRequestAllowed(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=103, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pendGrossComp.
     * @return the value of pendGrossComp.
	 * @see #setPendGrossComp
     */
    @MetaData (size=11, scale=2, offset=129, required=false)
    public Double getPendGrossComp();
    	
    /**
     * Set the value of pendGrossComp.
	 * @param value the new value of pendGrossComp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPendGrossComp
     */
    public void setPendGrossComp(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of nextPayDate.
     * @return the value of nextPayDate.
	 * @see #setNextPayDate
     */
    @MetaData (size=8, scale=0, offset=135, required=false)
    public Date getNextPayDate();
    	
    /**
     * Set the value of nextPayDate.
	 * @param value the new value of nextPayDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextPayDate
     */
    public void setNextPayDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of firstYearCommissions.
     * @return the value of firstYearCommissions.
	 * @see #setFirstYearCommissions
     */
    @MetaData (size=11, scale=2, offset=143, required=false)
    public Double getFirstYearCommissions();
    	
    /**
     * Set the value of firstYearCommissions.
	 * @param value the new value of firstYearCommissions.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFirstYearCommissions
     */
    public void setFirstYearCommissions(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of renewalCommissions.
     * @return the value of renewalCommissions.
	 * @see #setRenewalCommissions
     */
    @MetaData (size=11, scale=2, offset=149, required=false)
    public Double getRenewalCommissions();
    	
    /**
     * Set the value of renewalCommissions.
	 * @param value the new value of renewalCommissions.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRenewalCommissions
     */
    public void setRenewalCommissions(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of miscCompensation.
     * @return the value of miscCompensation.
	 * @see #setMiscCompensation
     */
    @MetaData (size=11, scale=2, offset=155, required=false)
    public Double getMiscCompensation();
    	
    /**
     * Set the value of miscCompensation.
	 * @param value the new value of miscCompensation.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMiscCompensation
     */
    public void setMiscCompensation(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of secondaryAcctOne.
     * @return the value of secondaryAcctOne.
	 * @see #setSecondaryAcctOne
     */
    @MetaData (size=11, scale=2, offset=161, required=false)
    public Double getSecondaryAcctOne();
    	
    /**
     * Set the value of secondaryAcctOne.
	 * @param value the new value of secondaryAcctOne.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSecondaryAcctOne
     */
    public void setSecondaryAcctOne(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of secondaryAcctTwo.
     * @return the value of secondaryAcctTwo.
	 * @see #setSecondaryAcctTwo
     */
    @MetaData (size=11, scale=2, offset=167, required=false)
    public Double getSecondaryAcctTwo();
    	
    /**
     * Set the value of secondaryAcctTwo.
	 * @param value the new value of secondaryAcctTwo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSecondaryAcctTwo
     */
    public void setSecondaryAcctTwo(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of nonCommAmt.
     * @return the value of nonCommAmt.
	 * @see #setNonCommAmt
     */
    @MetaData (size=11, scale=2, offset=173, required=false)
    public Double getNonCommAmt();
    	
    /**
     * Set the value of nonCommAmt.
	 * @param value the new value of nonCommAmt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNonCommAmt
     */
    public void setNonCommAmt(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of podOccurrences.
     * @return the value of podOccurrences.
	 * @see #setPodOccurrences
     */
    @MetaData (size=2, scale=0, offset=179, required=false)
    public Long getPodOccurrences();
    	
    /**
     * Set the value of podOccurrences.
	 * @param value the new value of podOccurrences.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPodOccurrences
     */
    public void setPodOccurrences(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of paymentMethod.
     * @return the value of paymentMethod.
	 * @see #setPaymentMethod
     */
    @MetaData (size=1, scale=0, offset=181, required=false)
    public String getPaymentMethod();
    	
    /**
     * Set the value of paymentMethod.
	 * @param value the new value of paymentMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentMethod
     */
    public void setPaymentMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mprPodEligibility.
     * @return the value of mprPodEligibility.
	 * @see #setMprPodEligibility
     */
    @MetaData (size=1, scale=0, offset=182, required=false)
    public String getMprPodEligibility();
    	
    /**
     * Set the value of mprPodEligibility.
	 * @param value the new value of mprPodEligibility.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMprPodEligibility
     */
    public void setMprPodEligibility(String value) throws BusinessObjectException;
    
    /**
     * Get the value of podExclusion.
     * @return the value of podExclusion.
	 * @see #setPodExclusion
     */
    @MetaData (size=1, scale=0, offset=183, required=false)
    public String getPodExclusion();
    	
    /**
     * Set the value of podExclusion.
	 * @param value the new value of podExclusion.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPodExclusion
     */
    public void setPodExclusion(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eftStatus.
     * @return the value of eftStatus.
	 * @see #setEftStatus
     */
    @MetaData (size=1, scale=0, offset=184, required=false)
    public String getEftStatus();
    	
    /**
     * Set the value of eftStatus.
	 * @param value the new value of eftStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEftStatus
     */
    public void setEftStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of debtAdjAmt.
     * @return the value of debtAdjAmt.
	 * @see #setDebtAdjAmt
     */
    @MetaData (size=11, scale=2, offset=185, required=false)
    public Double getDebtAdjAmt();
    	
    /**
     * Set the value of debtAdjAmt.
	 * @param value the new value of debtAdjAmt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDebtAdjAmt
     */
    public void setDebtAdjAmt(Double value) throws BusinessObjectException;
}
