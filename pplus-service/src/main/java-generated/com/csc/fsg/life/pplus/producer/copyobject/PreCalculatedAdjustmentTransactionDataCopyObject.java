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

import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustmentTransactionData;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustmentTransactionDataApproverArea;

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
 *  Copy Object class that represents copybook CIUAOCJG.
 */
public class PreCalculatedAdjustmentTransactionDataCopyObject
    extends CopyObject 
    implements PreCalculatedAdjustmentTransactionData 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support PreCalculatedAdjustmentTransactionDataApproverArea occurs. */
    private List<PreCalculatedAdjustmentTransactionDataApproverArea> preCalculatedAdjustmentTransactionDataApproverArea;

    /**
	 * Default PreCalculatedAdjustmentTransactionDataCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PreCalculatedAdjustmentTransactionDataCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[487];
        try {
            setPreCalculatedAmount(new Double(0.0));
            setDebitCreditCode("");
            setAcctgGenerationInd("");
            setAccountNumber("");
            setEarningsSourceR("");
            setBusinessCodeR("");
            setPaymentIndicator("");
            setCommissionType("");
            setPremiumAmount(new Double(0.0));
            setWritingAgentId("");
            setWritingAgentProfile("");
            setPaidAgentLevelR("");
            setInsuredName("");
            setPolicyNumber("");
            setPolicyDuration(new Long(0));
            setPlanCode("");
            setCommPercentSplit(new Double(0.0));
            setCommissionRate(new Double(0.0));
            setStatutoryCompanyCode("");
            setDescription("");
            setProductType("");
            setAgentAccountId("");
            setCompElementOrGroup("");
            setProductGroup("");
            setDistMemoCode("");
            setLegacyId("");
            setBatchControlNumber(new Long(0));
            setStatementIndicator("");
            setUpdateCheckAmtInd("");
            setBwPlanId("");
            setCajxBundleTimeStamp("");
            setReasonCode("");
            setStateCode("");
            replaceBytes(203, 327, convertToHost(Converter.ALPHANUM, 124, 0, ""));
            preCalculatedAdjustmentTransactionDataApproverArea = new FixedSizeArrayList<PreCalculatedAdjustmentTransactionDataApproverArea>(10);
            PreCalculatedAdjustmentTransactionDataApproverAreaCopyObject preCalculatedAdjustmentTransactionDataApproverAreaCopyObject = new PreCalculatedAdjustmentTransactionDataApproverAreaCopyObject();
            for (int i=0; i<10; i++) {
                int start = 327 + (i * 16);
                int end = start + 16;
                replaceBytes(start, end, preCalculatedAdjustmentTransactionDataApproverAreaCopyObject.toBytes());
            }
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
            setDebitCreditCode(getDefaultString("debitCreditCode", PreCalculatedAdjustmentTransactionData.class));
            setEarningsSourceR(getDefaultString("earningsSourceR", PreCalculatedAdjustmentTransactionData.class));
            setBusinessCodeR(getDefaultString("businessCodeR", PreCalculatedAdjustmentTransactionData.class));
            setCommissionType(getDefaultString("commissionType", PreCalculatedAdjustmentTransactionData.class));
            setStatutoryCompanyCode(getDefaultString("statutoryCompanyCode", PreCalculatedAdjustmentTransactionData.class));
            setCompElementOrGroup(getDefaultString("compElementOrGroup", PreCalculatedAdjustmentTransactionData.class));
            setProductGroup(getDefaultString("productGroup", PreCalculatedAdjustmentTransactionData.class));
            setDistMemoCode(getDefaultString("distMemoCode", PreCalculatedAdjustmentTransactionData.class));
            setBwPlanId(getDefaultString("bwPlanId", PreCalculatedAdjustmentTransactionData.class));
            setReasonCode(getDefaultString("reasonCode", PreCalculatedAdjustmentTransactionData.class));
            //bypass occurs group preCalculatedAdjustmentTransactionDataApproverArea
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PreCalculatedAdjustmentTransactionDataCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PreCalculatedAdjustmentTransactionDataCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 487)
            throw new CopyObjectException("Invalid length for PreCalculatedAdjustmentTransactionData copybook, length must be less than 487 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        preCalculatedAdjustmentTransactionDataApproverArea = new FixedSizeArrayList<PreCalculatedAdjustmentTransactionDataApproverArea>(10);
        for (int i=0; i<10; i++) {
            int start = 327 + (i * 16);
            int end = start + 16;
            PreCalculatedAdjustmentTransactionDataApproverAreaCopyObject preCalculatedAdjustmentTransactionDataApproverAreaCopyObject = new PreCalculatedAdjustmentTransactionDataApproverAreaCopyObject(userContext, getBytes(start, end));
            if (preCalculatedAdjustmentTransactionDataApproverAreaCopyObject.isPreCalculatedAdjustmentTransactionDataApproverAreaPopulated())
                preCalculatedAdjustmentTransactionDataApproverArea.add(preCalculatedAdjustmentTransactionDataApproverAreaCopyObject);
            else
                break;
        }
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CIUAOCJG";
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
        for (int i=0; i<preCalculatedAdjustmentTransactionDataApproverArea.size(); i++) {
            int start = 327 + (i * 16);
            int end = start + 16;
            replaceBytes(start, end, ((PreCalculatedAdjustmentTransactionDataApproverAreaCopyObject)preCalculatedAdjustmentTransactionDataApproverArea.get(i)).toBytes());
        }
        
        PreCalculatedAdjustmentTransactionDataApproverAreaCopyObject preCalculatedAdjustmentTransactionDataApproverAreaCopyObject = new PreCalculatedAdjustmentTransactionDataApproverAreaCopyObject();
        for (int i=preCalculatedAdjustmentTransactionDataApproverArea.size(); i<10; i++) {
            int start = 327 + (i * 16);
            int end = start + 16;
            replaceBytes(start, end, preCalculatedAdjustmentTransactionDataApproverAreaCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of preCalculatedAmount.
	 * @return the value of preCalculatedAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPreCalculatedAmount
     */
    public Double getPreCalculatedAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(0, 6)));
    }
    	
    /**
     * Set the value of preCalculatedAmount.
	 * @param value the new value of preCalculatedAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPreCalculatedAmount
     */
    public void setPreCalculatedAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("preCalculatedAmount", 6, 2, value);
        replaceBytes(0, 6, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of debitCreditCode.
	 * @return the value of debitCreditCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDebitCreditCode
     */
    public String getDebitCreditCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(6, 7)).trim();
    }
    	
    /**
     * Set the value of debitCreditCode.
	 * @param value the new value of debitCreditCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDebitCreditCode
     */
    public void setDebitCreditCode(String value)
        throws CopyObjectException
    {
        validateString("debitCreditCode", 1, value);
        replaceBytes(6, 7, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of acctgGenerationInd.
	 * @return the value of acctgGenerationInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAcctgGenerationInd
     */
    public String getAcctgGenerationInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(7, 8)).trim();
    }
    	
    /**
     * Set the value of acctgGenerationInd.
	 * @param value the new value of acctgGenerationInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAcctgGenerationInd
     */
    public void setAcctgGenerationInd(String value)
        throws CopyObjectException
    {
        validateString("acctgGenerationInd", 1, value);
        replaceBytes(7, 8, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of accountNumber.
	 * @return the value of accountNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountNumber
     */
    public String getAccountNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(8, 28)).trim();
    }
    	
    /**
     * Set the value of accountNumber.
	 * @param value the new value of accountNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccountNumber
     */
    public void setAccountNumber(String value)
        throws CopyObjectException
    {
        validateString("accountNumber", 20, value);
        replaceBytes(8, 28, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of earningsSourceR.
	 * @return the value of earningsSourceR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEarningsSourceR
     */
    public String getEarningsSourceR()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(28, 30)).trim();
    }
    	
    /**
     * Set the value of earningsSourceR.
	 * @param value the new value of earningsSourceR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEarningsSourceR
     */
    public void setEarningsSourceR(String value)
        throws CopyObjectException
    {
        validateString("earningsSourceR", 2, value);
        replaceBytes(28, 30, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of earningsSource.
	 * @return the value of earningsSource.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEarningsSource
     */
    public Long getEarningsSource()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(28, 30)));
    }
    	
    /**
     * Set the value of earningsSource.
	 * @param value the new value of earningsSource.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEarningsSource
     */
    public void setEarningsSource(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("earningsSource", 2, 0, value);
        replaceBytes(28, 30, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of businessCodeR.
	 * @return the value of businessCodeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBusinessCodeR
     */
    public String getBusinessCodeR()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(30, 32)).trim();
    }
    	
    /**
     * Set the value of businessCodeR.
	 * @param value the new value of businessCodeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBusinessCodeR
     */
    public void setBusinessCodeR(String value)
        throws CopyObjectException
    {
        validateString("businessCodeR", 2, value);
        replaceBytes(30, 32, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of businessCode.
	 * @return the value of businessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBusinessCode
     */
    public Long getBusinessCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(30, 32)));
    }
    	
    /**
     * Set the value of businessCode.
	 * @param value the new value of businessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBusinessCode
     */
    public void setBusinessCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("businessCode", 2, 0, value);
        replaceBytes(30, 32, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of paymentIndicator.
	 * @return the value of paymentIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaymentIndicator
     */
    public String getPaymentIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(32, 33)).trim();
    }
    	
    /**
     * Set the value of paymentIndicator.
	 * @param value the new value of paymentIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaymentIndicator
     */
    public void setPaymentIndicator(String value)
        throws CopyObjectException
    {
        validateString("paymentIndicator", 1, value);
        replaceBytes(32, 33, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionType.
	 * @return the value of commissionType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionType
     */
    public String getCommissionType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(33, 34)).trim();
    }
    	
    /**
     * Set the value of commissionType.
	 * @param value the new value of commissionType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionType
     */
    public void setCommissionType(String value)
        throws CopyObjectException
    {
        validateString("commissionType", 1, value);
        replaceBytes(33, 34, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of premiumAmount.
	 * @return the value of premiumAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumAmount
     */
    public Double getPremiumAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(34, 40)));
    }
    	
    /**
     * Set the value of premiumAmount.
	 * @param value the new value of premiumAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPremiumAmount
     */
    public void setPremiumAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("premiumAmount", 6, 2, value);
        replaceBytes(34, 40, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of writingAgentId.
	 * @return the value of writingAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWritingAgentId
     */
    public String getWritingAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(40, 50)).trim();
    }
    	
    /**
     * Set the value of writingAgentId.
	 * @param value the new value of writingAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWritingAgentId
     */
    public void setWritingAgentId(String value)
        throws CopyObjectException
    {
        validateString("writingAgentId", 10, value);
        replaceBytes(40, 50, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of writingAgentProfile.
	 * @return the value of writingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWritingAgentProfile
     */
    public String getWritingAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(50, 53)).trim();
    }
    	
    /**
     * Set the value of writingAgentProfile.
	 * @param value the new value of writingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWritingAgentProfile
     */
    public void setWritingAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("writingAgentProfile", 3, value);
        replaceBytes(50, 53, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of paidAgentLevelR.
	 * @return the value of paidAgentLevelR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaidAgentLevelR
     */
    public String getPaidAgentLevelR()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(53, 55)).trim();
    }
    	
    /**
     * Set the value of paidAgentLevelR.
	 * @param value the new value of paidAgentLevelR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaidAgentLevelR
     */
    public void setPaidAgentLevelR(String value)
        throws CopyObjectException
    {
        validateString("paidAgentLevelR", 2, value);
        replaceBytes(53, 55, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of paidAgentLevel.
	 * @return the value of paidAgentLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaidAgentLevel
     */
    public Long getPaidAgentLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(53, 55)));
    }
    	
    /**
     * Set the value of paidAgentLevel.
	 * @param value the new value of paidAgentLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaidAgentLevel
     */
    public void setPaidAgentLevel(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("paidAgentLevel", 2, 0, value);
        replaceBytes(53, 55, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of insuredName.
	 * @return the value of insuredName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredName
     */
    public String getInsuredName()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(55, 70)).trim();
    }
    	
    /**
     * Set the value of insuredName.
	 * @param value the new value of insuredName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsuredName
     */
    public void setInsuredName(String value)
        throws CopyObjectException
    {
        validateString("insuredName", 15, value);
        replaceBytes(55, 70, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of policyNumber.
	 * @return the value of policyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyNumber
     */
    public String getPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(70, 85)).trim();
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
        replaceBytes(70, 85, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of policyDuration.
	 * @return the value of policyDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyDuration
     */
    public Long getPolicyDuration()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(85, 87)));
    }
    	
    /**
     * Set the value of policyDuration.
	 * @param value the new value of policyDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyDuration
     */
    public void setPolicyDuration(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("policyDuration", 2, 0, value);
        replaceBytes(85, 87, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of planCode.
	 * @return the value of planCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanCode
     */
    public String getPlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(87, 93)).trim();
    }
    	
    /**
     * Set the value of planCode.
	 * @param value the new value of planCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanCode
     */
    public void setPlanCode(String value)
        throws CopyObjectException
    {
        validateString("planCode", 6, value);
        replaceBytes(87, 93, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of commPercentSplit.
	 * @return the value of commPercentSplit.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommPercentSplit
     */
    public Double getCommPercentSplit()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(93, 96)));
    }
    	
    /**
     * Set the value of commPercentSplit.
	 * @param value the new value of commPercentSplit.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommPercentSplit
     */
    public void setCommPercentSplit(Double value)
        throws CopyObjectException
    {
        validateDouble("commPercentSplit", 3, 2, value);
        replaceBytes(93, 96, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionRate.
	 * @return the value of commissionRate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionRate
     */
    public Double getCommissionRate()
    {
        return new Double(convertFromHost(Converter.SPACKED, 4, 3, getBytes(96, 100)));
    }
    	
    /**
     * Set the value of commissionRate.
	 * @param value the new value of commissionRate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionRate
     */
    public void setCommissionRate(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionRate", 4, 3, value);
        replaceBytes(96, 100, convertToHost(Converter.SPACKED, 4, 3, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionRate2.
	 * @return the value of commissionRate2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionRate2
     */
    public Double getCommissionRate2()
    {
        return new Double(convertFromHost(Converter.SPACKED, 4, 2, getBytes(96, 100)));
    }
    	
    /**
     * Set the value of commissionRate2.
	 * @param value the new value of commissionRate2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionRate2
     */
    public void setCommissionRate2(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionRate2", 4, 2, value);
        replaceBytes(96, 100, convertToHost(Converter.SPACKED, 4, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of statutoryCompanyCode.
	 * @return the value of statutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatutoryCompanyCode
     */
    public String getStatutoryCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(100, 103)).trim();
    }
    	
    /**
     * Set the value of statutoryCompanyCode.
	 * @param value the new value of statutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatutoryCompanyCode
     */
    public void setStatutoryCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("statutoryCompanyCode", 3, value);
        replaceBytes(100, 103, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of description.
	 * @return the value of description.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDescription
     */
    public String getDescription()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(103, 123)).trim();
    }
    	
    /**
     * Set the value of description.
	 * @param value the new value of description.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDescription
     */
    public void setDescription(String value)
        throws CopyObjectException
    {
        validateString("description", 20, value);
        replaceBytes(103, 123, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of productType.
	 * @return the value of productType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductType
     */
    public String getProductType()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(123, 133)).trim();
    }
    	
    /**
     * Set the value of productType.
	 * @param value the new value of productType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductType
     */
    public void setProductType(String value)
        throws CopyObjectException
    {
        validateString("productType", 10, value);
        replaceBytes(123, 133, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAccountId.
	 * @return the value of agentAccountId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAccountId
     */
    public String getAgentAccountId()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(133, 139)).trim();
    }
    	
    /**
     * Set the value of agentAccountId.
	 * @param value the new value of agentAccountId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAccountId
     */
    public void setAgentAccountId(String value)
        throws CopyObjectException
    {
        validateString("agentAccountId", 6, value);
        replaceBytes(133, 139, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of compElementOrGroup.
	 * @return the value of compElementOrGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompElementOrGroup
     */
    public String getCompElementOrGroup()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(139, 145)).trim();
    }
    	
    /**
     * Set the value of compElementOrGroup.
	 * @param value the new value of compElementOrGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompElementOrGroup
     */
    public void setCompElementOrGroup(String value)
        throws CopyObjectException
    {
        validateString("compElementOrGroup", 6, value);
        replaceBytes(139, 145, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of productGroup.
	 * @return the value of productGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductGroup
     */
    public String getProductGroup()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(145, 153)).trim();
    }
    	
    /**
     * Set the value of productGroup.
	 * @param value the new value of productGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductGroup
     */
    public void setProductGroup(String value)
        throws CopyObjectException
    {
        validateString("productGroup", 8, value);
        replaceBytes(145, 153, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of distMemoCode.
	 * @return the value of distMemoCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistMemoCode
     */
    public String getDistMemoCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(153, 155)).trim();
    }
    	
    /**
     * Set the value of distMemoCode.
	 * @param value the new value of distMemoCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistMemoCode
     */
    public void setDistMemoCode(String value)
        throws CopyObjectException
    {
        validateString("distMemoCode", 2, value);
        replaceBytes(153, 155, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of legacyId.
	 * @return the value of legacyId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLegacyId
     */
    public String getLegacyId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(155, 165)).trim();
    }
    	
    /**
     * Set the value of legacyId.
	 * @param value the new value of legacyId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLegacyId
     */
    public void setLegacyId(String value)
        throws CopyObjectException
    {
        validateString("legacyId", 10, value);
        replaceBytes(155, 165, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of batchControlNumber.
	 * @return the value of batchControlNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBatchControlNumber
     */
    public Long getBatchControlNumber()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 6, 0, getBytes(165, 171)));
    }
    	
    /**
     * Set the value of batchControlNumber.
	 * @param value the new value of batchControlNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBatchControlNumber
     */
    public void setBatchControlNumber(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("batchControlNumber", 6, 0, value);
        replaceBytes(165, 171, convertToHost(Converter.NUMERIC, 6, 0, value.toString()));
    }
    
    /**
     * Get the value of statementIndicator.
	 * @return the value of statementIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatementIndicator
     */
    public String getStatementIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(171, 172)).trim();
    }
    	
    /**
     * Set the value of statementIndicator.
	 * @param value the new value of statementIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatementIndicator
     */
    public void setStatementIndicator(String value)
        throws CopyObjectException
    {
        validateString("statementIndicator", 1, value);
        replaceBytes(171, 172, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of updateCheckAmtInd.
	 * @return the value of updateCheckAmtInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUpdateCheckAmtInd
     */
    public String getUpdateCheckAmtInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(172, 173)).trim();
    }
    	
    /**
     * Set the value of updateCheckAmtInd.
	 * @param value the new value of updateCheckAmtInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUpdateCheckAmtInd
     */
    public void setUpdateCheckAmtInd(String value)
        throws CopyObjectException
    {
        validateString("updateCheckAmtInd", 1, value);
        replaceBytes(172, 173, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of bwPlanId.
	 * @return the value of bwPlanId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBwPlanId
     */
    public String getBwPlanId()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(173, 181)).trim();
    }
    	
    /**
     * Set the value of bwPlanId.
	 * @param value the new value of bwPlanId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBwPlanId
     */
    public void setBwPlanId(String value)
        throws CopyObjectException
    {
        validateString("bwPlanId", 8, value);
        replaceBytes(173, 181, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of cajxBundleTimeStamp.
	 * @return the value of cajxBundleTimeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCajxBundleTimeStamp
     */
    public String getCajxBundleTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 17, 0, getBytes(181, 198)).trim();
    }
    	
    /**
     * Set the value of cajxBundleTimeStamp.
	 * @param value the new value of cajxBundleTimeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCajxBundleTimeStamp
     */
    public void setCajxBundleTimeStamp(String value)
        throws CopyObjectException
    {
        validateString("cajxBundleTimeStamp", 17, value);
        replaceBytes(181, 198, convertToHost(Converter.ALPHANUM, 17, 0, value));
    }
    
    /**
     * Get the value of reasonCode.
	 * @return the value of reasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReasonCode
     */
    public String getReasonCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(198, 200)).trim();
    }
    	
    /**
     * Set the value of reasonCode.
	 * @param value the new value of reasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReasonCode
     */
    public void setReasonCode(String value)
        throws CopyObjectException
    {
        validateString("reasonCode", 2, value);
        replaceBytes(198, 200, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(200, 203)).trim();
    }
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStateCode
     */
    public void setStateCode(String value)
        throws CopyObjectException
    {
        validateString("stateCode", 3, value);
        replaceBytes(200, 203, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get List supporting preCalculatedAdjustmentTransactionDataApproverArea occurs.
	 * @return the list supporting preCalculatedAdjustmentTransactionDataApproverArea occurs.
	 */
    public List<PreCalculatedAdjustmentTransactionDataApproverArea> getPreCalculatedAdjustmentTransactionDataApproverArea() {
        return preCalculatedAdjustmentTransactionDataApproverArea;
    }
    
    /**
     * Create an new instance of PreCalculatedAdjustmentTransactionDataApproverAreaCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PreCalculatedAdjustmentTransactionDataApproverArea createPreCalculatedAdjustmentTransactionDataApproverArea() 
        throws CopyObjectException
    {
        PreCalculatedAdjustmentTransactionDataApproverAreaCopyObject obj = new PreCalculatedAdjustmentTransactionDataApproverAreaCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PreCalculatedAdjustmentTransactionDataApproverAreaCopyObject from List supporting preCalculatedAdjustmentTransactionDataApproverArea occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePreCalculatedAdjustmentTransactionDataApproverArea(PreCalculatedAdjustmentTransactionDataApproverArea value) {
        return preCalculatedAdjustmentTransactionDataApproverArea.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("debitCreditCode", getDebitCreditCode(), e);
		validateField("earningsSourceR", getEarningsSourceR(), e);
		validateField("businessCodeR", getBusinessCodeR(), e);
		validateField("commissionType", getCommissionType(), e);
		validateField("statutoryCompanyCode", getStatutoryCompanyCode(), e);
		validateField("compElementOrGroup", getCompElementOrGroup(), e);
		validateField("productGroup", getProductGroup(), e);
		validateField("distMemoCode", getDistMemoCode(), e);
		validateField("bwPlanId", getBwPlanId(), e);
		validateField("reasonCode", getReasonCode(), e);
        validate(getPreCalculatedAdjustmentTransactionDataApproverArea(), e);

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
        addDetail(prefix, "PreCalculatedAmount", detailList);
        addDetail(prefix, "DebitCreditCode", detailList);
        addDetail(prefix, "AcctgGenerationInd", detailList);
        addDetail(prefix, "AccountNumber", detailList);
        addDetail(prefix, "EarningsSourceR", detailList);
        addDetail(prefix, "BusinessCodeR", detailList);
        addDetail(prefix, "PaymentIndicator", detailList);
        addDetail(prefix, "CommissionType", detailList);
        addDetail(prefix, "PremiumAmount", detailList);
        addDetail(prefix, "WritingAgentId", detailList);
        addDetail(prefix, "WritingAgentProfile", detailList);
        addDetail(prefix, "PaidAgentLevelR", detailList);
        addDetail(prefix, "InsuredName", detailList);
        addDetail(prefix, "PolicyNumber", detailList);
        addDetail(prefix, "PolicyDuration", detailList);
        addDetail(prefix, "PlanCode", detailList);
        addDetail(prefix, "CommPercentSplit", detailList);
        addDetail(prefix, "CommissionRate", detailList);
        addDetail(prefix, "StatutoryCompanyCode", detailList);
        addDetail(prefix, "Description", detailList);
        addDetail(prefix, "ProductType", detailList);
        addDetail(prefix, "AgentAccountId", detailList);
        addDetail(prefix, "CompElementOrGroup", detailList);
        addDetail(prefix, "ProductGroup", detailList);
        addDetail(prefix, "DistMemoCode", detailList);
        addDetail(prefix, "LegacyId", detailList);
        addDetail(prefix, "BatchControlNumber", detailList);
        addDetail(prefix, "StatementIndicator", detailList);
        addDetail(prefix, "UpdateCheckAmtInd", detailList);
        addDetail(prefix, "BwPlanId", detailList);
        addDetail(prefix, "CajxBundleTimeStamp", detailList);
        addDetail(prefix, "ReasonCode", detailList);
        addDetail(prefix, "StateCode", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PreCalculatedAdjustmentTransactionDataApproverArea", getPreCalculatedAdjustmentTransactionDataApproverArea()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("PreCalculatedAmount", getPreCalculatedAmount());
        builder.append("DebitCreditCode", getDebitCreditCode());
        builder.append("AcctgGenerationInd", getAcctgGenerationInd());
        builder.append("AccountNumber", getAccountNumber());
        builder.append("EarningsSourceR", getEarningsSourceR());
        builder.append("EarningsSource", getEarningsSource());
        builder.append("BusinessCodeR", getBusinessCodeR());
        builder.append("BusinessCode", getBusinessCode());
        builder.append("PaymentIndicator", getPaymentIndicator());
        builder.append("CommissionType", getCommissionType());
        builder.append("PremiumAmount", getPremiumAmount());
        builder.append("WritingAgentId", getWritingAgentId());
        builder.append("WritingAgentProfile", getWritingAgentProfile());
        builder.append("PaidAgentLevelR", getPaidAgentLevelR());
        builder.append("PaidAgentLevel", getPaidAgentLevel());
        builder.append("InsuredName", getInsuredName());
        builder.append("PolicyNumber", getPolicyNumber());
        builder.append("PolicyDuration", getPolicyDuration());
        builder.append("PlanCode", getPlanCode());
        builder.append("CommPercentSplit", getCommPercentSplit());
        builder.append("CommissionRate", getCommissionRate());
        builder.append("CommissionRate2", getCommissionRate2());
        builder.append("StatutoryCompanyCode", getStatutoryCompanyCode());
        builder.append("Description", getDescription());
        builder.append("ProductType", getProductType());
        builder.append("AgentAccountId", getAgentAccountId());
        builder.append("CompElementOrGroup", getCompElementOrGroup());
        builder.append("ProductGroup", getProductGroup());
        builder.append("DistMemoCode", getDistMemoCode());
        builder.append("LegacyId", getLegacyId());
        builder.append("BatchControlNumber", getBatchControlNumber());
        builder.append("StatementIndicator", getStatementIndicator());
        builder.append("UpdateCheckAmtInd", getUpdateCheckAmtInd());
        builder.append("BwPlanId", getBwPlanId());
        builder.append("CajxBundleTimeStamp", getCajxBundleTimeStamp());
        builder.append("ReasonCode", getReasonCode());
        builder.append("StateCode", getStateCode());
        builder.append("PreCalculatedAdjustmentTransactionDataApproverArea", getPreCalculatedAdjustmentTransactionDataApproverArea());
        return builder.toString();
	}
}
