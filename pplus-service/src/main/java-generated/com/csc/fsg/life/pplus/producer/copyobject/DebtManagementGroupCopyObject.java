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

import com.csc.fsg.life.pplus.producer.bo.DebtManagementGroup;
import com.csc.fsg.life.pplus.producer.bo.DebtManagementGroupDebtManageGrpAgents;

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
 *  Copy Object class that represents copybook CXGDODMG.
 */
public class DebtManagementGroupCopyObject
    extends CopyObject 
    implements DebtManagementGroup 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support DebtManagementGroupDebtManageGrpAgents occurs. */
    private List<DebtManagementGroupDebtManageGrpAgents> debtManagementGroupDebtManageGrpAgents;

    /**
	 * Default DebtManagementGroupCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public DebtManagementGroupCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[1550];
        try {
            setCompanyCode("");
            setDebtMgmtGroupNum(new Long(0));
            setDebtMgmtGroupName("");
            setBalanceAmount(new Double(0.0));
            setPayCtr(new Long(0));
            setCompletionInd("");
            setTimeStamp("");
            debtManagementGroupDebtManageGrpAgents = new FixedSizeArrayList<DebtManagementGroupDebtManageGrpAgents>(100);
            DebtManagementGroupDebtManageGrpAgentsCopyObject debtManagementGroupDebtManageGrpAgentsCopyObject = new DebtManagementGroupDebtManageGrpAgentsCopyObject();
            for (int i=0; i<100; i++) {
                int start = 150 + (i * 14);
                int end = start + 14;
                replaceBytes(start, end, debtManagementGroupDebtManageGrpAgentsCopyObject.toBytes());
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
            //bypass occurs group debtManagementGroupDebtManageGrpAgents
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a DebtManagementGroupCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public DebtManagementGroupCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 1550)
            throw new CopyObjectException("Invalid length for DebtManagementGroup copybook, length must be less than 1550 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        debtManagementGroupDebtManageGrpAgents = new FixedSizeArrayList<DebtManagementGroupDebtManageGrpAgents>(100);
        for (int i=0; i<100; i++) {
            int start = 150 + (i * 14);
            int end = start + 14;
            DebtManagementGroupDebtManageGrpAgentsCopyObject debtManagementGroupDebtManageGrpAgentsCopyObject = new DebtManagementGroupDebtManageGrpAgentsCopyObject(userContext, getBytes(start, end));
            if (debtManagementGroupDebtManageGrpAgentsCopyObject.isDebtManagementGroupDebtManageGrpAgentsPopulated())
                debtManagementGroupDebtManageGrpAgents.add(debtManagementGroupDebtManageGrpAgentsCopyObject);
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
		return "CXGDODMG";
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
        for (int i=0; i<debtManagementGroupDebtManageGrpAgents.size(); i++) {
            int start = 150 + (i * 14);
            int end = start + 14;
            replaceBytes(start, end, ((DebtManagementGroupDebtManageGrpAgentsCopyObject)debtManagementGroupDebtManageGrpAgents.get(i)).toBytes());
        }
        
        DebtManagementGroupDebtManageGrpAgentsCopyObject debtManagementGroupDebtManageGrpAgentsCopyObject = new DebtManagementGroupDebtManageGrpAgentsCopyObject();
        for (int i=debtManagementGroupDebtManageGrpAgents.size(); i<100; i++) {
            int start = 150 + (i * 14);
            int end = start + 14;
            replaceBytes(start, end, debtManagementGroupDebtManageGrpAgentsCopyObject.toBytes());
        }
        return bytes;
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
     * Get the value of debtMgmtGroupNum.
	 * @return the value of debtMgmtGroupNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDebtMgmtGroupNum
     */
    public Long getDebtMgmtGroupNum()
    {
        return new Long(convertFromHost(Converter.SBINARY, 4, 0, getBytes(3, 7)));
    }
    	
    /**
     * Set the value of debtMgmtGroupNum.
	 * @param value the new value of debtMgmtGroupNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDebtMgmtGroupNum
     */
    public void setDebtMgmtGroupNum(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("debtMgmtGroupNum", 4, 0, value);
        replaceBytes(3, 7, convertToHost(Converter.SBINARY, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of debtMgmtGroupName.
	 * @return the value of debtMgmtGroupName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDebtMgmtGroupName
     */
    public String getDebtMgmtGroupName()
    {
        return convertFromHost(Converter.ALPHANUM, 105, 0, getBytes(7, 112)).trim();
    }
    	
    /**
     * Set the value of debtMgmtGroupName.
	 * @param value the new value of debtMgmtGroupName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDebtMgmtGroupName
     */
    public void setDebtMgmtGroupName(String value)
        throws CopyObjectException
    {
        validateString("debtMgmtGroupName", 105, value);
        replaceBytes(7, 112, convertToHost(Converter.ALPHANUM, 105, 0, value));
    }
    
    /**
     * Get the value of balanceAmount.
	 * @return the value of balanceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBalanceAmount
     */
    public Double getBalanceAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(112, 118)));
    }
    	
    /**
     * Set the value of balanceAmount.
	 * @param value the new value of balanceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBalanceAmount
     */
    public void setBalanceAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("balanceAmount", 6, 2, value);
        replaceBytes(112, 118, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of payCtr.
	 * @return the value of payCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayCtr
     */
    public Long getPayCtr()
    {
        return new Long(convertFromHost(Converter.SPACKED, 5, 0, getBytes(118, 123)));
    }
    	
    /**
     * Set the value of payCtr.
	 * @param value the new value of payCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayCtr
     */
    public void setPayCtr(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("payCtr", 5, 0, value);
        replaceBytes(118, 123, convertToHost(Converter.SPACKED, 5, 0, value.toString()));
    }
    
    /**
     * Get the value of completionInd.
	 * @return the value of completionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompletionInd
     */
    public String getCompletionInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(123, 124)).trim();
    }
    	
    /**
     * Set the value of completionInd.
	 * @param value the new value of completionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompletionInd
     */
    public void setCompletionInd(String value)
        throws CopyObjectException
    {
        validateString("completionInd", 1, value);
        replaceBytes(123, 124, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(124, 150)).trim();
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
        replaceBytes(124, 150, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get List supporting debtManagementGroupDebtManageGrpAgents occurs.
	 * @return the list supporting debtManagementGroupDebtManageGrpAgents occurs.
	 */
    public List<DebtManagementGroupDebtManageGrpAgents> getDebtManagementGroupDebtManageGrpAgents() {
        return debtManagementGroupDebtManageGrpAgents;
    }
    
    /**
     * Create an new instance of DebtManagementGroupDebtManageGrpAgentsCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public DebtManagementGroupDebtManageGrpAgents createDebtManagementGroupDebtManageGrpAgents() 
        throws CopyObjectException
    {
        DebtManagementGroupDebtManageGrpAgentsCopyObject obj = new DebtManagementGroupDebtManageGrpAgentsCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of DebtManagementGroupDebtManageGrpAgentsCopyObject from List supporting debtManagementGroupDebtManageGrpAgents occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeDebtManagementGroupDebtManageGrpAgents(DebtManagementGroupDebtManageGrpAgents value) {
        return debtManagementGroupDebtManageGrpAgents.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getDebtManagementGroupDebtManageGrpAgents(), e);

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
        addDetail(prefix, "DebtMgmtGroupNum", detailList);
        addDetail(prefix, "DebtMgmtGroupName", detailList);
        addDetail(prefix, "BalanceAmount", detailList);
        addDetail(prefix, "PayCtr", detailList);
        addDetail(prefix, "CompletionInd", detailList);
        addDetail(prefix, "TimeStamp", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "DebtManagementGroupDebtManageGrpAgents", getDebtManagementGroupDebtManageGrpAgents()));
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
        builder.append("DebtMgmtGroupNum", getDebtMgmtGroupNum());
        builder.append("DebtMgmtGroupName", getDebtMgmtGroupName());
        builder.append("BalanceAmount", getBalanceAmount());
        builder.append("PayCtr", getPayCtr());
        builder.append("CompletionInd", getCompletionInd());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("DebtManagementGroupDebtManageGrpAgents", getDebtManagementGroupDebtManageGrpAgents());
        return builder.toString();
	}
}
