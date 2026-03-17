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

import com.csc.fsg.life.pplus.producer.bo.MiscellaneousEarningsAccumEarnOccProfBusinessLevelAccumus;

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
 *  Copy Object class that represents copybook CXGDOAEX.
 */
public class MiscellaneousEarningsAccumEarnOccProfBusinessLevelAccumusCopyObject
    extends CopyObject 
    implements MiscellaneousEarningsAccumEarnOccProfBusinessLevelAccumus 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default MiscellaneousEarningsAccumEarnOccProfBusinessLevelAccumusCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public MiscellaneousEarningsAccumEarnOccProfBusinessLevelAccumusCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[119];
        try {
            setAgentProfile("");
            setProfBusinessCode(new Long(0));
            setProfLevel1FirstYear(new Double(0.0));
            setProfOverwriteFirstYear(new Double(0.0));
            setProfLevel1Renewals(new Double(0.0));
            setProfOverwriteRenewals(new Double(0.0));
            setProfTotalAdvances(new Double(0.0));
            setProfAdvanceOffsetByEarn(new Double(0.0));
            setProfAdvanceOffsetByRecou(new Double(0.0));
            setProfAdvanceBalance(new Double(0.0));
            setProfL1AssetBasedComm(new Double(0.0));
            setProfOveAssetBasedComm(new Double(0.0));
            setProfRetCommBalance(new Double(0.0));
            setProfLevel1CostOfInsu(new Double(0.0));
            setProfOverCostOfInsurance(new Double(0.0));
            setProfLevel1ServiceFees(new Double(0.0));
            setProfOverServiceFees(new Double(0.0));
            setProfLevel1ExpAllowances(new Double(0.0));
            setProfOverExpAllowances(new Double(0.0));
            setProfLevel1Ria(new Double(0.0));
            setProfOverwriteRia(new Double(0.0));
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
	 * Create a MiscellaneousEarningsAccumEarnOccProfBusinessLevelAccumusCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public MiscellaneousEarningsAccumEarnOccProfBusinessLevelAccumusCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 119)
            throw new CopyObjectException("Invalid length for MiscellaneousEarningsAccumEarnOccProfBusinessLevelAccumus copybook, length must be less than 119 but length is " + copybookData.length);
               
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
		return "CXGDOAEX";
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
    public boolean isMiscellaneousEarningsAccumEarnOccProfBusinessLevelAccumusPopulated()
        throws CopyObjectException
    {
        if (getAgentProfile().trim().length() != 0)
            return true;
        if (getProfBusinessCode().longValue() != 0)
            return true;
        if (getProfLevel1FirstYear().doubleValue() != 0.0)
            return true;
        if (getProfOverwriteFirstYear().doubleValue() != 0.0)
            return true;
        if (getProfLevel1Renewals().doubleValue() != 0.0)
            return true;
        if (getProfOverwriteRenewals().doubleValue() != 0.0)
            return true;
        if (getProfTotalAdvances().doubleValue() != 0.0)
            return true;
        if (getProfAdvanceOffsetByEarn().doubleValue() != 0.0)
            return true;
        if (getProfAdvanceOffsetByRecou().doubleValue() != 0.0)
            return true;
        if (getProfAdvanceBalance().doubleValue() != 0.0)
            return true;
        if (getProfL1AssetBasedComm().doubleValue() != 0.0)
            return true;
        if (getProfOveAssetBasedComm().doubleValue() != 0.0)
            return true;
        if (getProfRetCommBalance().doubleValue() != 0.0)
            return true;
        if (getProfLevel1CostOfInsu().doubleValue() != 0.0)
            return true;
        if (getProfOverCostOfInsurance().doubleValue() != 0.0)
            return true;
        if (getProfLevel1ServiceFees().doubleValue() != 0.0)
            return true;
        if (getProfOverServiceFees().doubleValue() != 0.0)
            return true;
        if (getProfLevel1ExpAllowances().doubleValue() != 0.0)
            return true;
        if (getProfOverExpAllowances().doubleValue() != 0.0)
            return true;
        if (getProfLevel1Ria().doubleValue() != 0.0)
            return true;
        if (getProfOverwriteRia().doubleValue() != 0.0)
            return true;
        return false;
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("agentProfile", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of profBusinessCode.
	 * @return the value of profBusinessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfBusinessCode
     */
    public Long getProfBusinessCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(3, 5)));
    }
    	
    /**
     * Set the value of profBusinessCode.
	 * @param value the new value of profBusinessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfBusinessCode
     */
    public void setProfBusinessCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("profBusinessCode", 2, 0, value);
        replaceBytes(3, 5, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of profLevel1FirstYear.
	 * @return the value of profLevel1FirstYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfLevel1FirstYear
     */
    public Double getProfLevel1FirstYear()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(5, 11)));
    }
    	
    /**
     * Set the value of profLevel1FirstYear.
	 * @param value the new value of profLevel1FirstYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfLevel1FirstYear
     */
    public void setProfLevel1FirstYear(Double value)
        throws CopyObjectException
    {
        validateDouble("profLevel1FirstYear", 6, 2, value);
        replaceBytes(5, 11, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profOverwriteFirstYear.
	 * @return the value of profOverwriteFirstYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfOverwriteFirstYear
     */
    public Double getProfOverwriteFirstYear()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(11, 17)));
    }
    	
    /**
     * Set the value of profOverwriteFirstYear.
	 * @param value the new value of profOverwriteFirstYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfOverwriteFirstYear
     */
    public void setProfOverwriteFirstYear(Double value)
        throws CopyObjectException
    {
        validateDouble("profOverwriteFirstYear", 6, 2, value);
        replaceBytes(11, 17, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profLevel1Renewals.
	 * @return the value of profLevel1Renewals.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfLevel1Renewals
     */
    public Double getProfLevel1Renewals()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(17, 23)));
    }
    	
    /**
     * Set the value of profLevel1Renewals.
	 * @param value the new value of profLevel1Renewals.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfLevel1Renewals
     */
    public void setProfLevel1Renewals(Double value)
        throws CopyObjectException
    {
        validateDouble("profLevel1Renewals", 6, 2, value);
        replaceBytes(17, 23, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profOverwriteRenewals.
	 * @return the value of profOverwriteRenewals.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfOverwriteRenewals
     */
    public Double getProfOverwriteRenewals()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(23, 29)));
    }
    	
    /**
     * Set the value of profOverwriteRenewals.
	 * @param value the new value of profOverwriteRenewals.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfOverwriteRenewals
     */
    public void setProfOverwriteRenewals(Double value)
        throws CopyObjectException
    {
        validateDouble("profOverwriteRenewals", 6, 2, value);
        replaceBytes(23, 29, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profTotalAdvances.
	 * @return the value of profTotalAdvances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfTotalAdvances
     */
    public Double getProfTotalAdvances()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(29, 35)));
    }
    	
    /**
     * Set the value of profTotalAdvances.
	 * @param value the new value of profTotalAdvances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfTotalAdvances
     */
    public void setProfTotalAdvances(Double value)
        throws CopyObjectException
    {
        validateDouble("profTotalAdvances", 6, 2, value);
        replaceBytes(29, 35, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profAdvanceOffsetByEarn.
	 * @return the value of profAdvanceOffsetByEarn.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfAdvanceOffsetByEarn
     */
    public Double getProfAdvanceOffsetByEarn()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(35, 41)));
    }
    	
    /**
     * Set the value of profAdvanceOffsetByEarn.
	 * @param value the new value of profAdvanceOffsetByEarn.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfAdvanceOffsetByEarn
     */
    public void setProfAdvanceOffsetByEarn(Double value)
        throws CopyObjectException
    {
        validateDouble("profAdvanceOffsetByEarn", 6, 2, value);
        replaceBytes(35, 41, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profAdvanceOffsetByRecou.
	 * @return the value of profAdvanceOffsetByRecou.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfAdvanceOffsetByRecou
     */
    public Double getProfAdvanceOffsetByRecou()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(41, 47)));
    }
    	
    /**
     * Set the value of profAdvanceOffsetByRecou.
	 * @param value the new value of profAdvanceOffsetByRecou.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfAdvanceOffsetByRecou
     */
    public void setProfAdvanceOffsetByRecou(Double value)
        throws CopyObjectException
    {
        validateDouble("profAdvanceOffsetByRecou", 6, 2, value);
        replaceBytes(41, 47, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profAdvanceBalance.
	 * @return the value of profAdvanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfAdvanceBalance
     */
    public Double getProfAdvanceBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(47, 53)));
    }
    	
    /**
     * Set the value of profAdvanceBalance.
	 * @param value the new value of profAdvanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfAdvanceBalance
     */
    public void setProfAdvanceBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("profAdvanceBalance", 6, 2, value);
        replaceBytes(47, 53, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profL1AssetBasedComm.
	 * @return the value of profL1AssetBasedComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfL1AssetBasedComm
     */
    public Double getProfL1AssetBasedComm()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(53, 59)));
    }
    	
    /**
     * Set the value of profL1AssetBasedComm.
	 * @param value the new value of profL1AssetBasedComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfL1AssetBasedComm
     */
    public void setProfL1AssetBasedComm(Double value)
        throws CopyObjectException
    {
        validateDouble("profL1AssetBasedComm", 6, 2, value);
        replaceBytes(53, 59, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profOveAssetBasedComm.
	 * @return the value of profOveAssetBasedComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfOveAssetBasedComm
     */
    public Double getProfOveAssetBasedComm()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(59, 65)));
    }
    	
    /**
     * Set the value of profOveAssetBasedComm.
	 * @param value the new value of profOveAssetBasedComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfOveAssetBasedComm
     */
    public void setProfOveAssetBasedComm(Double value)
        throws CopyObjectException
    {
        validateDouble("profOveAssetBasedComm", 6, 2, value);
        replaceBytes(59, 65, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profRetCommBalance.
	 * @return the value of profRetCommBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfRetCommBalance
     */
    public Double getProfRetCommBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(65, 71)));
    }
    	
    /**
     * Set the value of profRetCommBalance.
	 * @param value the new value of profRetCommBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfRetCommBalance
     */
    public void setProfRetCommBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("profRetCommBalance", 6, 2, value);
        replaceBytes(65, 71, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profLevel1CostOfInsu.
	 * @return the value of profLevel1CostOfInsu.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfLevel1CostOfInsu
     */
    public Double getProfLevel1CostOfInsu()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(71, 77)));
    }
    	
    /**
     * Set the value of profLevel1CostOfInsu.
	 * @param value the new value of profLevel1CostOfInsu.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfLevel1CostOfInsu
     */
    public void setProfLevel1CostOfInsu(Double value)
        throws CopyObjectException
    {
        validateDouble("profLevel1CostOfInsu", 6, 2, value);
        replaceBytes(71, 77, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profOverCostOfInsurance.
	 * @return the value of profOverCostOfInsurance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfOverCostOfInsurance
     */
    public Double getProfOverCostOfInsurance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(77, 83)));
    }
    	
    /**
     * Set the value of profOverCostOfInsurance.
	 * @param value the new value of profOverCostOfInsurance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfOverCostOfInsurance
     */
    public void setProfOverCostOfInsurance(Double value)
        throws CopyObjectException
    {
        validateDouble("profOverCostOfInsurance", 6, 2, value);
        replaceBytes(77, 83, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profLevel1ServiceFees.
	 * @return the value of profLevel1ServiceFees.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfLevel1ServiceFees
     */
    public Double getProfLevel1ServiceFees()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(83, 89)));
    }
    	
    /**
     * Set the value of profLevel1ServiceFees.
	 * @param value the new value of profLevel1ServiceFees.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfLevel1ServiceFees
     */
    public void setProfLevel1ServiceFees(Double value)
        throws CopyObjectException
    {
        validateDouble("profLevel1ServiceFees", 6, 2, value);
        replaceBytes(83, 89, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profOverServiceFees.
	 * @return the value of profOverServiceFees.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfOverServiceFees
     */
    public Double getProfOverServiceFees()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(89, 95)));
    }
    	
    /**
     * Set the value of profOverServiceFees.
	 * @param value the new value of profOverServiceFees.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfOverServiceFees
     */
    public void setProfOverServiceFees(Double value)
        throws CopyObjectException
    {
        validateDouble("profOverServiceFees", 6, 2, value);
        replaceBytes(89, 95, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profLevel1ExpAllowances.
	 * @return the value of profLevel1ExpAllowances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfLevel1ExpAllowances
     */
    public Double getProfLevel1ExpAllowances()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(95, 101)));
    }
    	
    /**
     * Set the value of profLevel1ExpAllowances.
	 * @param value the new value of profLevel1ExpAllowances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfLevel1ExpAllowances
     */
    public void setProfLevel1ExpAllowances(Double value)
        throws CopyObjectException
    {
        validateDouble("profLevel1ExpAllowances", 6, 2, value);
        replaceBytes(95, 101, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profOverExpAllowances.
	 * @return the value of profOverExpAllowances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfOverExpAllowances
     */
    public Double getProfOverExpAllowances()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(101, 107)));
    }
    	
    /**
     * Set the value of profOverExpAllowances.
	 * @param value the new value of profOverExpAllowances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfOverExpAllowances
     */
    public void setProfOverExpAllowances(Double value)
        throws CopyObjectException
    {
        validateDouble("profOverExpAllowances", 6, 2, value);
        replaceBytes(101, 107, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profLevel1Ria.
	 * @return the value of profLevel1Ria.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfLevel1Ria
     */
    public Double getProfLevel1Ria()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(107, 113)));
    }
    	
    /**
     * Set the value of profLevel1Ria.
	 * @param value the new value of profLevel1Ria.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfLevel1Ria
     */
    public void setProfLevel1Ria(Double value)
        throws CopyObjectException
    {
        validateDouble("profLevel1Ria", 6, 2, value);
        replaceBytes(107, 113, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profOverwriteRia.
	 * @return the value of profOverwriteRia.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfOverwriteRia
     */
    public Double getProfOverwriteRia()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(113, 119)));
    }
    	
    /**
     * Set the value of profOverwriteRia.
	 * @param value the new value of profOverwriteRia.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfOverwriteRia
     */
    public void setProfOverwriteRia(Double value)
        throws CopyObjectException
    {
        validateDouble("profOverwriteRia", 6, 2, value);
        replaceBytes(113, 119, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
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
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "ProfBusinessCode", detailList);
        addDetail(prefix, "ProfLevel1FirstYear", detailList);
        addDetail(prefix, "ProfOverwriteFirstYear", detailList);
        addDetail(prefix, "ProfLevel1Renewals", detailList);
        addDetail(prefix, "ProfOverwriteRenewals", detailList);
        addDetail(prefix, "ProfTotalAdvances", detailList);
        addDetail(prefix, "ProfAdvanceOffsetByEarn", detailList);
        addDetail(prefix, "ProfAdvanceOffsetByRecou", detailList);
        addDetail(prefix, "ProfAdvanceBalance", detailList);
        addDetail(prefix, "ProfL1AssetBasedComm", detailList);
        addDetail(prefix, "ProfOveAssetBasedComm", detailList);
        addDetail(prefix, "ProfRetCommBalance", detailList);
        addDetail(prefix, "ProfLevel1CostOfInsu", detailList);
        addDetail(prefix, "ProfOverCostOfInsurance", detailList);
        addDetail(prefix, "ProfLevel1ServiceFees", detailList);
        addDetail(prefix, "ProfOverServiceFees", detailList);
        addDetail(prefix, "ProfLevel1ExpAllowances", detailList);
        addDetail(prefix, "ProfOverExpAllowances", detailList);
        addDetail(prefix, "ProfLevel1Ria", detailList);
        addDetail(prefix, "ProfOverwriteRia", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("AgentProfile", getAgentProfile());
        builder.append("ProfBusinessCode", getProfBusinessCode());
        builder.append("ProfLevel1FirstYear", getProfLevel1FirstYear());
        builder.append("ProfOverwriteFirstYear", getProfOverwriteFirstYear());
        builder.append("ProfLevel1Renewals", getProfLevel1Renewals());
        builder.append("ProfOverwriteRenewals", getProfOverwriteRenewals());
        builder.append("ProfTotalAdvances", getProfTotalAdvances());
        builder.append("ProfAdvanceOffsetByEarn", getProfAdvanceOffsetByEarn());
        builder.append("ProfAdvanceOffsetByRecou", getProfAdvanceOffsetByRecou());
        builder.append("ProfAdvanceBalance", getProfAdvanceBalance());
        builder.append("ProfL1AssetBasedComm", getProfL1AssetBasedComm());
        builder.append("ProfOveAssetBasedComm", getProfOveAssetBasedComm());
        builder.append("ProfRetCommBalance", getProfRetCommBalance());
        builder.append("ProfLevel1CostOfInsu", getProfLevel1CostOfInsu());
        builder.append("ProfOverCostOfInsurance", getProfOverCostOfInsurance());
        builder.append("ProfLevel1ServiceFees", getProfLevel1ServiceFees());
        builder.append("ProfOverServiceFees", getProfOverServiceFees());
        builder.append("ProfLevel1ExpAllowances", getProfLevel1ExpAllowances());
        builder.append("ProfOverExpAllowances", getProfOverExpAllowances());
        builder.append("ProfLevel1Ria", getProfLevel1Ria());
        builder.append("ProfOverwriteRia", getProfOverwriteRia());
        return builder.toString();
	}
}
