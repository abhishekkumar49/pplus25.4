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

import com.csc.fsg.life.pplus.producer.bo.MassPolicyProducerOfficeChangeAgentMassChgPolicyData;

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
 *  Copy Object class that represents copybook CXGUODT2.
 */
public class MassPolicyProducerOfficeChangeAgentMassChgPolicyDataCopyObject
    extends CopyObject 
    implements MassPolicyProducerOfficeChangeAgentMassChgPolicyData 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default MassPolicyProducerOfficeChangeAgentMassChgPolicyDataCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public MassPolicyProducerOfficeChangeAgentMassChgPolicyDataCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[56];
        setCpmPolicyNum("");
        setProducerGrpCode("");
        setLvl1AgentRoleCd("");
        setLevel1AgentId("");
        setLevel1AgentPro("");
        setTerminationDte(null);
        setHierarchyLevel("");
        setAgentId("");
        setAgentProfile("");
        setRepHierInd("");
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

        initialized = true;
    }

    /**
	 * Create a MassPolicyProducerOfficeChangeAgentMassChgPolicyDataCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public MassPolicyProducerOfficeChangeAgentMassChgPolicyDataCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 56)
            throw new CopyObjectException("Invalid length for MassPolicyProducerOfficeChangeAgentMassChgPolicyData copybook, length must be less than 56 but length is " + copybookData.length);
               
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
		return "CXGUODT2";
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
    public boolean isMassPolicyProducerOfficeChangeAgentMassChgPolicyDataPopulated()
        throws CopyObjectException
    {
        if (getCpmPolicyNum().trim().length() != 0)
            return true;
        if (getProducerGrpCode().trim().length() != 0)
            return true;
        if (getLvl1AgentRoleCd().trim().length() != 0)
            return true;
        if (getLevel1AgentId().trim().length() != 0)
            return true;
        if (getLevel1AgentPro().trim().length() != 0)
            return true;
        if (getTerminationDte() != null)
            return true;
        if (getHierarchyLevel().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getAgentProfile().trim().length() != 0)
            return true;
        if (getRepHierInd().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of cpmPolicyNum.
	 * @return the value of cpmPolicyNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCpmPolicyNum
     */
    public String getCpmPolicyNum()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(0, 15)).trim();
    }
    	
    /**
     * Set the value of cpmPolicyNum.
	 * @param value the new value of cpmPolicyNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCpmPolicyNum
     */
    public void setCpmPolicyNum(String value)
        throws CopyObjectException
    {
        validateString("cpmPolicyNum", 15, value);
        replaceBytes(0, 15, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of producerGrpCode.
	 * @return the value of producerGrpCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerGrpCode
     */
    public String getProducerGrpCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(15, 17)).trim();
    }
    	
    /**
     * Set the value of producerGrpCode.
	 * @param value the new value of producerGrpCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProducerGrpCode
     */
    public void setProducerGrpCode(String value)
        throws CopyObjectException
    {
        validateString("producerGrpCode", 2, value);
        replaceBytes(15, 17, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of lvl1AgentRoleCd.
	 * @return the value of lvl1AgentRoleCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLvl1AgentRoleCd
     */
    public String getLvl1AgentRoleCd()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(17, 19)).trim();
    }
    	
    /**
     * Set the value of lvl1AgentRoleCd.
	 * @param value the new value of lvl1AgentRoleCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLvl1AgentRoleCd
     */
    public void setLvl1AgentRoleCd(String value)
        throws CopyObjectException
    {
        validateString("lvl1AgentRoleCd", 2, value);
        replaceBytes(17, 19, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of level1AgentId.
	 * @return the value of level1AgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentId
     */
    public String getLevel1AgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(19, 29)).trim();
    }
    	
    /**
     * Set the value of level1AgentId.
	 * @param value the new value of level1AgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1AgentId
     */
    public void setLevel1AgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("level1AgentId", 10, value);
        replaceBytes(19, 29, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of level1AgentPro.
	 * @return the value of level1AgentPro.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentPro
     */
    public String getLevel1AgentPro()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(29, 32)).trim();
    }
    	
    /**
     * Set the value of level1AgentPro.
	 * @param value the new value of level1AgentPro.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1AgentPro
     */
    public void setLevel1AgentPro(String value)
        throws CopyObjectException
    {
        validateString("level1AgentPro", 3, value);
        replaceBytes(29, 32, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of terminationDte.
	 * @return the value of terminationDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationDte
     */
    public Date getTerminationDte()
    {
        return getDate(32, 40);
    }
    	
    /**
     * Set the value of terminationDte.
	 * @param value the new value of terminationDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminationDte
     */
    public void setTerminationDte(Date value)
        throws CopyObjectException
    {
        setDate("terminationDte", 32, 40, value);
    }
    
    /**
     * Get the value of hierarchyLevel.
	 * @return the value of hierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHierarchyLevel
     */
    public String getHierarchyLevel()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(40, 42)).trim();
    }
    	
    /**
     * Set the value of hierarchyLevel.
	 * @param value the new value of hierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHierarchyLevel
     */
    public void setHierarchyLevel(String value)
        throws CopyObjectException
    {
        validateString("hierarchyLevel", 2, value);
        replaceBytes(40, 42, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(42, 52)).trim();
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
        replaceBytes(42, 52, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(52, 55)).trim();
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
        replaceBytes(52, 55, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of repHierInd.
	 * @return the value of repHierInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRepHierInd
     */
    public String getRepHierInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(55, 56)).trim();
    }
    	
    /**
     * Set the value of repHierInd.
	 * @param value the new value of repHierInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRepHierInd
     */
    public void setRepHierInd(String value)
        throws CopyObjectException
    {
        validateString("repHierInd", 1, value);
        replaceBytes(55, 56, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "CpmPolicyNum", detailList);
        addDetail(prefix, "ProducerGrpCode", detailList);
        addDetail(prefix, "Lvl1AgentRoleCd", detailList);
        addDetail(prefix, "Level1AgentId", detailList);
        addDetail(prefix, "Level1AgentPro", detailList);
        addDetail(prefix, "TerminationDte", detailList);
        addDetail(prefix, "HierarchyLevel", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "RepHierInd", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CpmPolicyNum", getCpmPolicyNum());
        builder.append("ProducerGrpCode", getProducerGrpCode());
        builder.append("Lvl1AgentRoleCd", getLvl1AgentRoleCd());
        builder.append("Level1AgentId", getLevel1AgentId());
        builder.append("Level1AgentPro", getLevel1AgentPro());
        builder.append("TerminationDte", getTerminationDte());
        builder.append("HierarchyLevel", getHierarchyLevel());
        builder.append("AgentId", getAgentId());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("RepHierInd", getRepHierInd());
        return builder.toString();
	}
}
