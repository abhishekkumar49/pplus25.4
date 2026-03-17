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
 * Interface for AMICommissionOverride object.
 */
public interface AMICommissionOverride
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
     * Get the value of agentProfile.
     * @return the value of agentProfile.
	 * @see #setAgentProfile
     */
    @MetaData (size=3, scale=0, offset=13, required=false)
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationDate.
     * @return the value of terminationDate.
	 * @see #setTerminationDate
     */
    @MetaData (size=8, scale=0, offset=16, required=false)
    public Date getTerminationDate();
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of coveragePlanCode.
     * @return the value of coveragePlanCode.
	 * @see #setCoveragePlanCode
     */
    @MetaData (size=6, scale=0, offset=24, required=false)
    public String getCoveragePlanCode();
    	
    /**
     * Set the value of coveragePlanCode.
	 * @param value the new value of coveragePlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoveragePlanCode
     */
    public void setCoveragePlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productCode.
     * @return the value of productCode.
	 * @see #setProductCode
     */
    @MetaData (size=2, scale=0, offset=30, required=false)
    public String getProductCode();
    	
    /**
     * Set the value of productCode.
	 * @param value the new value of productCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductCode
     */
    public void setProductCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionRateOverride.
     * @return the value of commissionRateOverride.
	 * @see #setCommissionRateOverride
     */
    @MetaData (size=6, scale=3, offset=32, required=false)
    public Double getCommissionRateOverride();
    	
    /**
     * Set the value of commissionRateOverride.
	 * @param value the new value of commissionRateOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionRateOverride
     */
    public void setCommissionRateOverride(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of tableEntryOverride.
     * @return the value of tableEntryOverride.
	 * @see #setTableEntryOverride
     */
    @MetaData (size=3, scale=0, offset=36, required=false)
    public String getTableEntryOverride();
    	
    /**
     * Set the value of tableEntryOverride.
	 * @param value the new value of tableEntryOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTableEntryOverride
     */
    public void setTableEntryOverride(String value) throws BusinessObjectException;
    
    /**
     * Get the value of overrideIndicator.
     * @return the value of overrideIndicator.
	 * @see #setOverrideIndicator
     */
    @MetaData (size=1, scale=0, offset=39, required=false)
    public String getOverrideIndicator();
    	
    /**
     * Set the value of overrideIndicator.
	 * @param value the new value of overrideIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOverrideIndicator
     */
    public void setOverrideIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commRateOverrideInd.
     * @return the value of commRateOverrideInd.
	 * @see #setCommRateOverrideInd
     */
    @MetaData (size=1, scale=0, offset=40, required=false)
    public String getCommRateOverrideInd();
    	
    /**
     * Set the value of commRateOverrideInd.
	 * @param value the new value of commRateOverrideInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommRateOverrideInd
     */
    public void setCommRateOverrideInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of tblEntryOverrideInd.
     * @return the value of tblEntryOverrideInd.
	 * @see #setTblEntryOverrideInd
     */
    @MetaData (size=1, scale=0, offset=41, required=false)
    public String getTblEntryOverrideInd();
    	
    /**
     * Set the value of tblEntryOverrideInd.
	 * @param value the new value of tblEntryOverrideInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTblEntryOverrideInd
     */
    public void setTblEntryOverrideInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amiOverrideInd.
     * @return the value of amiOverrideInd.
	 * @see #setAmiOverrideInd
     */
    @MetaData (size=1, scale=0, offset=42, required=false)
    public String getAmiOverrideInd();
    	
    /**
     * Set the value of amiOverrideInd.
	 * @param value the new value of amiOverrideInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmiOverrideInd
     */
    public void setAmiOverrideInd(String value) throws BusinessObjectException;
}
