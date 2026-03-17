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

import com.csc.fsg.life.pplus.producer.bo.PayOnDemandPodArea;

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
 *  Copy Object class that represents copybook CXGDOPOD.
 */
public class PayOnDemandPodAreaCopyObject
    extends CopyObject 
    implements PayOnDemandPodArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PayOnDemandPodAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PayOnDemandPodAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[191];
        try {
            setCompanyCode("");
            setAgentId("");
            setMstrAgentId("");
            setCurrentGrossComp(new Double(0.0));
            setOutstandingPodAmt(new Double(0.0));
            setMiscDeductionAmt(new Double(0.0));
            setDeferredComp(new Double(0.0));
            setDeficitAcctPayoff(new Double(0.0));
            setAdvanceInterestCharges(new Double(0.0));
            setSecondaryInterestCharges(new Double(0.0));
            setDeferredInterestCharges(new Double(0.0));
            setAssignmentsAmt(new Double(0.0));
            setPodPctAllowed(new Double(0.0));
            setMinimumPodAmt(new Double(0.0));
            setMaximumPodAmt(new Double(0.0));
            setNetPodAvail(new Double(0.0));
            setNumRequestAllowed(new Long(0));
            setTimeStamp("");
            setPendGrossComp(new Double(0.0));
            setNextPayDate(null);
            setFirstYearCommissions(new Double(0.0));
            setRenewalCommissions(new Double(0.0));
            setMiscCompensation(new Double(0.0));
            setSecondaryAcctOne(new Double(0.0));
            setSecondaryAcctTwo(new Double(0.0));
            setNonCommAmt(new Double(0.0));
            setPodOccurrences(new Long(0));
            setPaymentMethod("");
            setMprPodEligibility("");
            setPodExclusion("");
            setEftStatus("");
            setDebtAdjAmt(new Double(0.0));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }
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
        try {
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PayOnDemandPodAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PayOnDemandPodAreaCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 191)
            throw new CopyObjectException("Invalid length for PayOnDemandPodArea copybook, length must be less than 191 but length is " + copybookData.length);
               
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
		return "CXGDOPOD";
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
    public boolean isPayOnDemandPodAreaPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getMstrAgentId().trim().length() != 0)
            return true;
        if (getCurrentGrossComp().doubleValue() != 0.0)
            return true;
        if (getOutstandingPodAmt().doubleValue() != 0.0)
            return true;
        if (getMiscDeductionAmt().doubleValue() != 0.0)
            return true;
        if (getDeferredComp().doubleValue() != 0.0)
            return true;
        if (getDeficitAcctPayoff().doubleValue() != 0.0)
            return true;
        if (getAdvanceInterestCharges().doubleValue() != 0.0)
            return true;
        if (getSecondaryInterestCharges().doubleValue() != 0.0)
            return true;
        if (getDeferredInterestCharges().doubleValue() != 0.0)
            return true;
        if (getAssignmentsAmt().doubleValue() != 0.0)
            return true;
        if (getPodPctAllowed().doubleValue() != 0.0)
            return true;
        if (getMinimumPodAmt().doubleValue() != 0.0)
            return true;
        if (getMaximumPodAmt().doubleValue() != 0.0)
            return true;
        if (getNetPodAvail().doubleValue() != 0.0)
            return true;
        if (getNumRequestAllowed().longValue() != 0)
            return true;
        if (getTimeStamp().trim().length() != 0)
            return true;
        if (getPendGrossComp().doubleValue() != 0.0)
            return true;
        if (getNextPayDate() != null)
            return true;
        if (getFirstYearCommissions().doubleValue() != 0.0)
            return true;
        if (getRenewalCommissions().doubleValue() != 0.0)
            return true;
        if (getMiscCompensation().doubleValue() != 0.0)
            return true;
        if (getSecondaryAcctOne().doubleValue() != 0.0)
            return true;
        if (getSecondaryAcctTwo().doubleValue() != 0.0)
            return true;
        if (getNonCommAmt().doubleValue() != 0.0)
            return true;
        if (getPodOccurrences().longValue() != 0)
            return true;
        if (getPaymentMethod().trim().length() != 0)
            return true;
        if (getMprPodEligibility().trim().length() != 0)
            return true;
        if (getPodExclusion().trim().length() != 0)
            return true;
        if (getEftStatus().trim().length() != 0)
            return true;
        if (getDebtAdjAmt().doubleValue() != 0.0)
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
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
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
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of mstrAgentId.
	 * @return the value of mstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrAgentId
     */
    public String getMstrAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(13, 23)).trim();
    }
    	
    /**
     * Set the value of mstrAgentId.
	 * @param value the new value of mstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMstrAgentId
     */
    public void setMstrAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("mstrAgentId", 10, value);
        replaceBytes(13, 23, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of currentGrossComp.
	 * @return the value of currentGrossComp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCurrentGrossComp
     */
    public Double getCurrentGrossComp()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(23, 29)));
    }
    	
    /**
     * Set the value of currentGrossComp.
	 * @param value the new value of currentGrossComp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCurrentGrossComp
     */
    public void setCurrentGrossComp(Double value)
        throws CopyObjectException
    {
        validateDouble("currentGrossComp", 6, 2, value);
        replaceBytes(23, 29, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of outstandingPodAmt.
	 * @return the value of outstandingPodAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOutstandingPodAmt
     */
    public Double getOutstandingPodAmt()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(29, 35)));
    }
    	
    /**
     * Set the value of outstandingPodAmt.
	 * @param value the new value of outstandingPodAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOutstandingPodAmt
     */
    public void setOutstandingPodAmt(Double value)
        throws CopyObjectException
    {
        validateDouble("outstandingPodAmt", 6, 2, value);
        replaceBytes(29, 35, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of miscDeductionAmt.
	 * @return the value of miscDeductionAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMiscDeductionAmt
     */
    public Double getMiscDeductionAmt()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(35, 41)));
    }
    	
    /**
     * Set the value of miscDeductionAmt.
	 * @param value the new value of miscDeductionAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMiscDeductionAmt
     */
    public void setMiscDeductionAmt(Double value)
        throws CopyObjectException
    {
        validateDouble("miscDeductionAmt", 6, 2, value);
        replaceBytes(35, 41, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of deferredComp.
	 * @return the value of deferredComp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeferredComp
     */
    public Double getDeferredComp()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(41, 47)));
    }
    	
    /**
     * Set the value of deferredComp.
	 * @param value the new value of deferredComp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeferredComp
     */
    public void setDeferredComp(Double value)
        throws CopyObjectException
    {
        validateDouble("deferredComp", 6, 2, value);
        replaceBytes(41, 47, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of deficitAcctPayoff.
	 * @return the value of deficitAcctPayoff.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeficitAcctPayoff
     */
    public Double getDeficitAcctPayoff()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(47, 53)));
    }
    	
    /**
     * Set the value of deficitAcctPayoff.
	 * @param value the new value of deficitAcctPayoff.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeficitAcctPayoff
     */
    public void setDeficitAcctPayoff(Double value)
        throws CopyObjectException
    {
        validateDouble("deficitAcctPayoff", 6, 2, value);
        replaceBytes(47, 53, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of advanceInterestCharges.
	 * @return the value of advanceInterestCharges.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceInterestCharges
     */
    public Double getAdvanceInterestCharges()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(53, 59)));
    }
    	
    /**
     * Set the value of advanceInterestCharges.
	 * @param value the new value of advanceInterestCharges.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceInterestCharges
     */
    public void setAdvanceInterestCharges(Double value)
        throws CopyObjectException
    {
        validateDouble("advanceInterestCharges", 6, 2, value);
        replaceBytes(53, 59, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of secondaryInterestCharges.
	 * @return the value of secondaryInterestCharges.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSecondaryInterestCharges
     */
    public Double getSecondaryInterestCharges()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(59, 65)));
    }
    	
    /**
     * Set the value of secondaryInterestCharges.
	 * @param value the new value of secondaryInterestCharges.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSecondaryInterestCharges
     */
    public void setSecondaryInterestCharges(Double value)
        throws CopyObjectException
    {
        validateDouble("secondaryInterestCharges", 6, 2, value);
        replaceBytes(59, 65, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of deferredInterestCharges.
	 * @return the value of deferredInterestCharges.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeferredInterestCharges
     */
    public Double getDeferredInterestCharges()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(65, 71)));
    }
    	
    /**
     * Set the value of deferredInterestCharges.
	 * @param value the new value of deferredInterestCharges.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeferredInterestCharges
     */
    public void setDeferredInterestCharges(Double value)
        throws CopyObjectException
    {
        validateDouble("deferredInterestCharges", 6, 2, value);
        replaceBytes(65, 71, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of assignmentsAmt.
	 * @return the value of assignmentsAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAssignmentsAmt
     */
    public Double getAssignmentsAmt()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(71, 77)));
    }
    	
    /**
     * Set the value of assignmentsAmt.
	 * @param value the new value of assignmentsAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAssignmentsAmt
     */
    public void setAssignmentsAmt(Double value)
        throws CopyObjectException
    {
        validateDouble("assignmentsAmt", 6, 2, value);
        replaceBytes(71, 77, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of podPctAllowed.
	 * @return the value of podPctAllowed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPodPctAllowed
     */
    public Double getPodPctAllowed()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(77, 83)));
    }
    	
    /**
     * Set the value of podPctAllowed.
	 * @param value the new value of podPctAllowed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPodPctAllowed
     */
    public void setPodPctAllowed(Double value)
        throws CopyObjectException
    {
        validateDouble("podPctAllowed", 6, 2, value);
        replaceBytes(77, 83, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of minimumPodAmt.
	 * @return the value of minimumPodAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMinimumPodAmt
     */
    public Double getMinimumPodAmt()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(83, 89)));
    }
    	
    /**
     * Set the value of minimumPodAmt.
	 * @param value the new value of minimumPodAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMinimumPodAmt
     */
    public void setMinimumPodAmt(Double value)
        throws CopyObjectException
    {
        validateDouble("minimumPodAmt", 6, 2, value);
        replaceBytes(83, 89, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of maximumPodAmt.
	 * @return the value of maximumPodAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMaximumPodAmt
     */
    public Double getMaximumPodAmt()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(89, 95)));
    }
    	
    /**
     * Set the value of maximumPodAmt.
	 * @param value the new value of maximumPodAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMaximumPodAmt
     */
    public void setMaximumPodAmt(Double value)
        throws CopyObjectException
    {
        validateDouble("maximumPodAmt", 6, 2, value);
        replaceBytes(89, 95, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of netPodAvail.
	 * @return the value of netPodAvail.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNetPodAvail
     */
    public Double getNetPodAvail()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(95, 101)));
    }
    	
    /**
     * Set the value of netPodAvail.
	 * @param value the new value of netPodAvail.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNetPodAvail
     */
    public void setNetPodAvail(Double value)
        throws CopyObjectException
    {
        validateDouble("netPodAvail", 6, 2, value);
        replaceBytes(95, 101, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of numRequestAllowed.
	 * @return the value of numRequestAllowed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumRequestAllowed
     */
    public Long getNumRequestAllowed()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(101, 103)));
    }
    	
    /**
     * Set the value of numRequestAllowed.
	 * @param value the new value of numRequestAllowed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNumRequestAllowed
     */
    public void setNumRequestAllowed(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("numRequestAllowed", 2, 0, value);
        replaceBytes(101, 103, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(103, 129)).trim();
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
        replaceBytes(103, 129, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of pendGrossComp.
	 * @return the value of pendGrossComp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPendGrossComp
     */
    public Double getPendGrossComp()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(129, 135)));
    }
    	
    /**
     * Set the value of pendGrossComp.
	 * @param value the new value of pendGrossComp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPendGrossComp
     */
    public void setPendGrossComp(Double value)
        throws CopyObjectException
    {
        validateDouble("pendGrossComp", 6, 2, value);
        replaceBytes(129, 135, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of nextPayDate.
	 * @return the value of nextPayDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextPayDate
     */
    public Date getNextPayDate()
    {
        return getDate(135, 143);
    }
    	
    /**
     * Set the value of nextPayDate.
	 * @param value the new value of nextPayDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextPayDate
     */
    public void setNextPayDate(Date value)
        throws CopyObjectException
    {
        setDate("nextPayDate", 135, 143, value);
    }
    
    /**
     * Get the value of firstYearCommissions.
	 * @return the value of firstYearCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFirstYearCommissions
     */
    public Double getFirstYearCommissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(143, 149)));
    }
    	
    /**
     * Set the value of firstYearCommissions.
	 * @param value the new value of firstYearCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFirstYearCommissions
     */
    public void setFirstYearCommissions(Double value)
        throws CopyObjectException
    {
        validateDouble("firstYearCommissions", 6, 2, value);
        replaceBytes(143, 149, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of renewalCommissions.
	 * @return the value of renewalCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRenewalCommissions
     */
    public Double getRenewalCommissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(149, 155)));
    }
    	
    /**
     * Set the value of renewalCommissions.
	 * @param value the new value of renewalCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRenewalCommissions
     */
    public void setRenewalCommissions(Double value)
        throws CopyObjectException
    {
        validateDouble("renewalCommissions", 6, 2, value);
        replaceBytes(149, 155, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of miscCompensation.
	 * @return the value of miscCompensation.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMiscCompensation
     */
    public Double getMiscCompensation()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(155, 161)));
    }
    	
    /**
     * Set the value of miscCompensation.
	 * @param value the new value of miscCompensation.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMiscCompensation
     */
    public void setMiscCompensation(Double value)
        throws CopyObjectException
    {
        validateDouble("miscCompensation", 6, 2, value);
        replaceBytes(155, 161, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of secondaryAcctOne.
	 * @return the value of secondaryAcctOne.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSecondaryAcctOne
     */
    public Double getSecondaryAcctOne()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(161, 167)));
    }
    	
    /**
     * Set the value of secondaryAcctOne.
	 * @param value the new value of secondaryAcctOne.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSecondaryAcctOne
     */
    public void setSecondaryAcctOne(Double value)
        throws CopyObjectException
    {
        validateDouble("secondaryAcctOne", 6, 2, value);
        replaceBytes(161, 167, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of secondaryAcctTwo.
	 * @return the value of secondaryAcctTwo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSecondaryAcctTwo
     */
    public Double getSecondaryAcctTwo()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(167, 173)));
    }
    	
    /**
     * Set the value of secondaryAcctTwo.
	 * @param value the new value of secondaryAcctTwo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSecondaryAcctTwo
     */
    public void setSecondaryAcctTwo(Double value)
        throws CopyObjectException
    {
        validateDouble("secondaryAcctTwo", 6, 2, value);
        replaceBytes(167, 173, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of nonCommAmt.
	 * @return the value of nonCommAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNonCommAmt
     */
    public Double getNonCommAmt()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(173, 179)));
    }
    	
    /**
     * Set the value of nonCommAmt.
	 * @param value the new value of nonCommAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNonCommAmt
     */
    public void setNonCommAmt(Double value)
        throws CopyObjectException
    {
        validateDouble("nonCommAmt", 6, 2, value);
        replaceBytes(173, 179, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of podOccurrences.
	 * @return the value of podOccurrences.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPodOccurrences
     */
    public Long getPodOccurrences()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(179, 181)));
    }
    	
    /**
     * Set the value of podOccurrences.
	 * @param value the new value of podOccurrences.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPodOccurrences
     */
    public void setPodOccurrences(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("podOccurrences", 2, 0, value);
        replaceBytes(179, 181, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of paymentMethod.
	 * @return the value of paymentMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaymentMethod
     */
    public String getPaymentMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(181, 182)).trim();
    }
    	
    /**
     * Set the value of paymentMethod.
	 * @param value the new value of paymentMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaymentMethod
     */
    public void setPaymentMethod(String value)
        throws CopyObjectException
    {
        validateString("paymentMethod", 1, value);
        replaceBytes(181, 182, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of mprPodEligibility.
	 * @return the value of mprPodEligibility.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMprPodEligibility
     */
    public String getMprPodEligibility()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(182, 183)).trim();
    }
    	
    /**
     * Set the value of mprPodEligibility.
	 * @param value the new value of mprPodEligibility.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMprPodEligibility
     */
    public void setMprPodEligibility(String value)
        throws CopyObjectException
    {
        validateString("mprPodEligibility", 1, value);
        replaceBytes(182, 183, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of podExclusion.
	 * @return the value of podExclusion.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPodExclusion
     */
    public String getPodExclusion()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(183, 184)).trim();
    }
    	
    /**
     * Set the value of podExclusion.
	 * @param value the new value of podExclusion.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPodExclusion
     */
    public void setPodExclusion(String value)
        throws CopyObjectException
    {
        validateString("podExclusion", 1, value);
        replaceBytes(183, 184, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eftStatus.
	 * @return the value of eftStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEftStatus
     */
    public String getEftStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(184, 185)).trim();
    }
    	
    /**
     * Set the value of eftStatus.
	 * @param value the new value of eftStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEftStatus
     */
    public void setEftStatus(String value)
        throws CopyObjectException
    {
        validateString("eftStatus", 1, value);
        replaceBytes(184, 185, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of debtAdjAmt.
	 * @return the value of debtAdjAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDebtAdjAmt
     */
    public Double getDebtAdjAmt()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(185, 191)));
    }
    	
    /**
     * Set the value of debtAdjAmt.
	 * @param value the new value of debtAdjAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDebtAdjAmt
     */
    public void setDebtAdjAmt(Double value)
        throws CopyObjectException
    {
        validateDouble("debtAdjAmt", 6, 2, value);
        replaceBytes(185, 191, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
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
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "MstrAgentId", detailList);
        addDetail(prefix, "CurrentGrossComp", detailList);
        addDetail(prefix, "OutstandingPodAmt", detailList);
        addDetail(prefix, "MiscDeductionAmt", detailList);
        addDetail(prefix, "DeferredComp", detailList);
        addDetail(prefix, "DeficitAcctPayoff", detailList);
        addDetail(prefix, "AdvanceInterestCharges", detailList);
        addDetail(prefix, "SecondaryInterestCharges", detailList);
        addDetail(prefix, "DeferredInterestCharges", detailList);
        addDetail(prefix, "AssignmentsAmt", detailList);
        addDetail(prefix, "PodPctAllowed", detailList);
        addDetail(prefix, "MinimumPodAmt", detailList);
        addDetail(prefix, "MaximumPodAmt", detailList);
        addDetail(prefix, "NetPodAvail", detailList);
        addDetail(prefix, "NumRequestAllowed", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "PendGrossComp", detailList);
        addDetail(prefix, "NextPayDate", detailList);
        addDetail(prefix, "FirstYearCommissions", detailList);
        addDetail(prefix, "RenewalCommissions", detailList);
        addDetail(prefix, "MiscCompensation", detailList);
        addDetail(prefix, "SecondaryAcctOne", detailList);
        addDetail(prefix, "SecondaryAcctTwo", detailList);
        addDetail(prefix, "NonCommAmt", detailList);
        addDetail(prefix, "PodOccurrences", detailList);
        addDetail(prefix, "PaymentMethod", detailList);
        addDetail(prefix, "MprPodEligibility", detailList);
        addDetail(prefix, "PodExclusion", detailList);
        addDetail(prefix, "EftStatus", detailList);
        addDetail(prefix, "DebtAdjAmt", detailList);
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
        builder.append("AgentId", getAgentId());
        builder.append("MstrAgentId", getMstrAgentId());
        builder.append("CurrentGrossComp", getCurrentGrossComp());
        builder.append("OutstandingPodAmt", getOutstandingPodAmt());
        builder.append("MiscDeductionAmt", getMiscDeductionAmt());
        builder.append("DeferredComp", getDeferredComp());
        builder.append("DeficitAcctPayoff", getDeficitAcctPayoff());
        builder.append("AdvanceInterestCharges", getAdvanceInterestCharges());
        builder.append("SecondaryInterestCharges", getSecondaryInterestCharges());
        builder.append("DeferredInterestCharges", getDeferredInterestCharges());
        builder.append("AssignmentsAmt", getAssignmentsAmt());
        builder.append("PodPctAllowed", getPodPctAllowed());
        builder.append("MinimumPodAmt", getMinimumPodAmt());
        builder.append("MaximumPodAmt", getMaximumPodAmt());
        builder.append("NetPodAvail", getNetPodAvail());
        builder.append("NumRequestAllowed", getNumRequestAllowed());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("PendGrossComp", getPendGrossComp());
        builder.append("NextPayDate", getNextPayDate());
        builder.append("FirstYearCommissions", getFirstYearCommissions());
        builder.append("RenewalCommissions", getRenewalCommissions());
        builder.append("MiscCompensation", getMiscCompensation());
        builder.append("SecondaryAcctOne", getSecondaryAcctOne());
        builder.append("SecondaryAcctTwo", getSecondaryAcctTwo());
        builder.append("NonCommAmt", getNonCommAmt());
        builder.append("PodOccurrences", getPodOccurrences());
        builder.append("PaymentMethod", getPaymentMethod());
        builder.append("MprPodEligibility", getMprPodEligibility());
        builder.append("PodExclusion", getPodExclusion());
        builder.append("EftStatus", getEftStatus());
        builder.append("DebtAdjAmt", getDebtAdjAmt());
        return builder.toString();
	}
}
