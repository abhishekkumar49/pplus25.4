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

import com.csc.fsg.life.pplus.producer.bo.AMICommissionOverride;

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
 *  Copy Object class that represents copybook CXGDOCMO.
 */
public class AMICommissionOverrideCopyObject
    extends CopyObject 
    implements AMICommissionOverride 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AMICommissionOverrideCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AMICommissionOverrideCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[43];
        try {
            setCompanyCode("");
            setAgentId("");
            setAgentProfile("");
            try {
            	setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
            } catch(Exception e) { 
                throw new CopyObjectException(e.getMessage()); 
            }
            setCoveragePlanCode("");
            setProductCode("");
            setCommissionRateOverride(new Double(0.0));
            setTableEntryOverride("");
            setOverrideIndicator("");
            setCommRateOverrideInd("");
            setTblEntryOverrideInd("");
            setAmiOverrideInd("");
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
	 * Create a AMICommissionOverrideCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AMICommissionOverrideCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 43)
            throw new CopyObjectException("Invalid length for AMICommissionOverride copybook, length must be less than 43 but length is " + copybookData.length);
               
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
		return "CXGDOCMO";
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
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(13, 16)).trim();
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
        replaceBytes(13, 16, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of terminationDate.
	 * @return the value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationDate
     */
    public Date getTerminationDate()
    {
        return getDate(16, 24);
    }
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value)
        throws CopyObjectException
    {
        setDate("terminationDate", 16, 24, value);
    }
    
    /**
     * Get the value of coveragePlanCode.
	 * @return the value of coveragePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoveragePlanCode
     */
    public String getCoveragePlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(24, 30)).trim();
    }
    	
    /**
     * Set the value of coveragePlanCode.
	 * @param value the new value of coveragePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoveragePlanCode
     */
    public void setCoveragePlanCode(String value)
        throws CopyObjectException
    {
        validateString("coveragePlanCode", 6, value);
        replaceBytes(24, 30, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of productCode.
	 * @return the value of productCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductCode
     */
    public String getProductCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(30, 32)).trim();
    }
    	
    /**
     * Set the value of productCode.
	 * @param value the new value of productCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductCode
     */
    public void setProductCode(String value)
        throws CopyObjectException
    {
        validateString("productCode", 2, value);
        replaceBytes(30, 32, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of commissionRateOverride.
	 * @return the value of commissionRateOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionRateOverride
     */
    public Double getCommissionRateOverride()
    {
        return new Double(convertFromHost(Converter.SPACKED, 4, 3, getBytes(32, 36)));
    }
    	
    /**
     * Set the value of commissionRateOverride.
	 * @param value the new value of commissionRateOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionRateOverride
     */
    public void setCommissionRateOverride(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionRateOverride", 4, 3, value);
        replaceBytes(32, 36, convertToHost(Converter.SPACKED, 4, 3, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of tableEntryOverride.
	 * @return the value of tableEntryOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTableEntryOverride
     */
    public String getTableEntryOverride()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(36, 39)).trim();
    }
    	
    /**
     * Set the value of tableEntryOverride.
	 * @param value the new value of tableEntryOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTableEntryOverride
     */
    public void setTableEntryOverride(String value)
        throws CopyObjectException
    {
        validateString("tableEntryOverride", 3, value);
        replaceBytes(36, 39, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of overrideIndicator.
	 * @return the value of overrideIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverrideIndicator
     */
    public String getOverrideIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(39, 40)).trim();
    }
    	
    /**
     * Set the value of overrideIndicator.
	 * @param value the new value of overrideIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOverrideIndicator
     */
    public void setOverrideIndicator(String value)
        throws CopyObjectException
    {
        validateString("overrideIndicator", 1, value);
        replaceBytes(39, 40, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commRateOverrideInd.
	 * @return the value of commRateOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommRateOverrideInd
     */
    public String getCommRateOverrideInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(40, 41)).trim();
    }
    	
    /**
     * Set the value of commRateOverrideInd.
	 * @param value the new value of commRateOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommRateOverrideInd
     */
    public void setCommRateOverrideInd(String value)
        throws CopyObjectException
    {
        validateString("commRateOverrideInd", 1, value);
        replaceBytes(40, 41, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of tblEntryOverrideInd.
	 * @return the value of tblEntryOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTblEntryOverrideInd
     */
    public String getTblEntryOverrideInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(41, 42)).trim();
    }
    	
    /**
     * Set the value of tblEntryOverrideInd.
	 * @param value the new value of tblEntryOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTblEntryOverrideInd
     */
    public void setTblEntryOverrideInd(String value)
        throws CopyObjectException
    {
        validateString("tblEntryOverrideInd", 1, value);
        replaceBytes(41, 42, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amiOverrideInd.
	 * @return the value of amiOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmiOverrideInd
     */
    public String getAmiOverrideInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(42, 43)).trim();
    }
    	
    /**
     * Set the value of amiOverrideInd.
	 * @param value the new value of amiOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmiOverrideInd
     */
    public void setAmiOverrideInd(String value)
        throws CopyObjectException
    {
        validateString("amiOverrideInd", 1, value);
        replaceBytes(42, 43, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "TerminationDate", detailList);
        addDetail(prefix, "CoveragePlanCode", detailList);
        addDetail(prefix, "ProductCode", detailList);
        addDetail(prefix, "CommissionRateOverride", detailList);
        addDetail(prefix, "TableEntryOverride", detailList);
        addDetail(prefix, "OverrideIndicator", detailList);
        addDetail(prefix, "CommRateOverrideInd", detailList);
        addDetail(prefix, "TblEntryOverrideInd", detailList);
        addDetail(prefix, "AmiOverrideInd", detailList);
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
        builder.append("AgentProfile", getAgentProfile());
        builder.append("TerminationDate", getTerminationDate());
        builder.append("CoveragePlanCode", getCoveragePlanCode());
        builder.append("ProductCode", getProductCode());
        builder.append("CommissionRateOverride", getCommissionRateOverride());
        builder.append("TableEntryOverride", getTableEntryOverride());
        builder.append("OverrideIndicator", getOverrideIndicator());
        builder.append("CommRateOverrideInd", getCommRateOverrideInd());
        builder.append("TblEntryOverrideInd", getTblEntryOverrideInd());
        builder.append("AmiOverrideInd", getAmiOverrideInd());
        return builder.toString();
	}
}
