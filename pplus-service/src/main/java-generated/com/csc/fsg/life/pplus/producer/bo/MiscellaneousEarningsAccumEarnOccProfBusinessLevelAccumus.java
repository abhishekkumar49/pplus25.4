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
 * Interface for MiscellaneousEarningsAccumEarnOccProfBusinessLevelAccumus object.
 */
public interface MiscellaneousEarningsAccumEarnOccProfBusinessLevelAccumus
	extends UserContextAware  

{
    
    /**
     * Get the value of agentProfile.
     * @return the value of agentProfile.
	 * @see #setAgentProfile
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of profBusinessCode.
     * @return the value of profBusinessCode.
	 * @see #setProfBusinessCode
     */
    @MetaData (size=2, scale=0, offset=3, required=false)
    public Long getProfBusinessCode();
    	
    /**
     * Set the value of profBusinessCode.
	 * @param value the new value of profBusinessCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfBusinessCode
     */
    public void setProfBusinessCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of profLevel1FirstYear.
     * @return the value of profLevel1FirstYear.
	 * @see #setProfLevel1FirstYear
     */
    @MetaData (size=11, scale=2, offset=5, required=false)
    public Double getProfLevel1FirstYear();
    	
    /**
     * Set the value of profLevel1FirstYear.
	 * @param value the new value of profLevel1FirstYear.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfLevel1FirstYear
     */
    public void setProfLevel1FirstYear(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profOverwriteFirstYear.
     * @return the value of profOverwriteFirstYear.
	 * @see #setProfOverwriteFirstYear
     */
    @MetaData (size=11, scale=2, offset=11, required=false)
    public Double getProfOverwriteFirstYear();
    	
    /**
     * Set the value of profOverwriteFirstYear.
	 * @param value the new value of profOverwriteFirstYear.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfOverwriteFirstYear
     */
    public void setProfOverwriteFirstYear(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profLevel1Renewals.
     * @return the value of profLevel1Renewals.
	 * @see #setProfLevel1Renewals
     */
    @MetaData (size=11, scale=2, offset=17, required=false)
    public Double getProfLevel1Renewals();
    	
    /**
     * Set the value of profLevel1Renewals.
	 * @param value the new value of profLevel1Renewals.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfLevel1Renewals
     */
    public void setProfLevel1Renewals(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profOverwriteRenewals.
     * @return the value of profOverwriteRenewals.
	 * @see #setProfOverwriteRenewals
     */
    @MetaData (size=11, scale=2, offset=23, required=false)
    public Double getProfOverwriteRenewals();
    	
    /**
     * Set the value of profOverwriteRenewals.
	 * @param value the new value of profOverwriteRenewals.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfOverwriteRenewals
     */
    public void setProfOverwriteRenewals(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profTotalAdvances.
     * @return the value of profTotalAdvances.
	 * @see #setProfTotalAdvances
     */
    @MetaData (size=11, scale=2, offset=29, required=false)
    public Double getProfTotalAdvances();
    	
    /**
     * Set the value of profTotalAdvances.
	 * @param value the new value of profTotalAdvances.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfTotalAdvances
     */
    public void setProfTotalAdvances(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profAdvanceOffsetByEarn.
     * @return the value of profAdvanceOffsetByEarn.
	 * @see #setProfAdvanceOffsetByEarn
     */
    @MetaData (size=11, scale=2, offset=35, required=false)
    public Double getProfAdvanceOffsetByEarn();
    	
    /**
     * Set the value of profAdvanceOffsetByEarn.
	 * @param value the new value of profAdvanceOffsetByEarn.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfAdvanceOffsetByEarn
     */
    public void setProfAdvanceOffsetByEarn(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profAdvanceOffsetByRecou.
     * @return the value of profAdvanceOffsetByRecou.
	 * @see #setProfAdvanceOffsetByRecou
     */
    @MetaData (size=11, scale=2, offset=41, required=false)
    public Double getProfAdvanceOffsetByRecou();
    	
    /**
     * Set the value of profAdvanceOffsetByRecou.
	 * @param value the new value of profAdvanceOffsetByRecou.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfAdvanceOffsetByRecou
     */
    public void setProfAdvanceOffsetByRecou(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profAdvanceBalance.
     * @return the value of profAdvanceBalance.
	 * @see #setProfAdvanceBalance
     */
    @MetaData (size=11, scale=2, offset=47, required=false)
    public Double getProfAdvanceBalance();
    	
    /**
     * Set the value of profAdvanceBalance.
	 * @param value the new value of profAdvanceBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfAdvanceBalance
     */
    public void setProfAdvanceBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profL1AssetBasedComm.
     * @return the value of profL1AssetBasedComm.
	 * @see #setProfL1AssetBasedComm
     */
    @MetaData (size=11, scale=2, offset=53, required=false)
    public Double getProfL1AssetBasedComm();
    	
    /**
     * Set the value of profL1AssetBasedComm.
	 * @param value the new value of profL1AssetBasedComm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfL1AssetBasedComm
     */
    public void setProfL1AssetBasedComm(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profOveAssetBasedComm.
     * @return the value of profOveAssetBasedComm.
	 * @see #setProfOveAssetBasedComm
     */
    @MetaData (size=11, scale=2, offset=59, required=false)
    public Double getProfOveAssetBasedComm();
    	
    /**
     * Set the value of profOveAssetBasedComm.
	 * @param value the new value of profOveAssetBasedComm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfOveAssetBasedComm
     */
    public void setProfOveAssetBasedComm(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profRetCommBalance.
     * @return the value of profRetCommBalance.
	 * @see #setProfRetCommBalance
     */
    @MetaData (size=11, scale=2, offset=65, required=false)
    public Double getProfRetCommBalance();
    	
    /**
     * Set the value of profRetCommBalance.
	 * @param value the new value of profRetCommBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfRetCommBalance
     */
    public void setProfRetCommBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profLevel1CostOfInsu.
     * @return the value of profLevel1CostOfInsu.
	 * @see #setProfLevel1CostOfInsu
     */
    @MetaData (size=11, scale=2, offset=71, required=false)
    public Double getProfLevel1CostOfInsu();
    	
    /**
     * Set the value of profLevel1CostOfInsu.
	 * @param value the new value of profLevel1CostOfInsu.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfLevel1CostOfInsu
     */
    public void setProfLevel1CostOfInsu(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profOverCostOfInsurance.
     * @return the value of profOverCostOfInsurance.
	 * @see #setProfOverCostOfInsurance
     */
    @MetaData (size=11, scale=2, offset=77, required=false)
    public Double getProfOverCostOfInsurance();
    	
    /**
     * Set the value of profOverCostOfInsurance.
	 * @param value the new value of profOverCostOfInsurance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfOverCostOfInsurance
     */
    public void setProfOverCostOfInsurance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profLevel1ServiceFees.
     * @return the value of profLevel1ServiceFees.
	 * @see #setProfLevel1ServiceFees
     */
    @MetaData (size=11, scale=2, offset=83, required=false)
    public Double getProfLevel1ServiceFees();
    	
    /**
     * Set the value of profLevel1ServiceFees.
	 * @param value the new value of profLevel1ServiceFees.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfLevel1ServiceFees
     */
    public void setProfLevel1ServiceFees(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profOverServiceFees.
     * @return the value of profOverServiceFees.
	 * @see #setProfOverServiceFees
     */
    @MetaData (size=11, scale=2, offset=89, required=false)
    public Double getProfOverServiceFees();
    	
    /**
     * Set the value of profOverServiceFees.
	 * @param value the new value of profOverServiceFees.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfOverServiceFees
     */
    public void setProfOverServiceFees(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profLevel1ExpAllowances.
     * @return the value of profLevel1ExpAllowances.
	 * @see #setProfLevel1ExpAllowances
     */
    @MetaData (size=11, scale=2, offset=95, required=false)
    public Double getProfLevel1ExpAllowances();
    	
    /**
     * Set the value of profLevel1ExpAllowances.
	 * @param value the new value of profLevel1ExpAllowances.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfLevel1ExpAllowances
     */
    public void setProfLevel1ExpAllowances(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profOverExpAllowances.
     * @return the value of profOverExpAllowances.
	 * @see #setProfOverExpAllowances
     */
    @MetaData (size=11, scale=2, offset=101, required=false)
    public Double getProfOverExpAllowances();
    	
    /**
     * Set the value of profOverExpAllowances.
	 * @param value the new value of profOverExpAllowances.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfOverExpAllowances
     */
    public void setProfOverExpAllowances(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profLevel1Ria.
     * @return the value of profLevel1Ria.
	 * @see #setProfLevel1Ria
     */
    @MetaData (size=11, scale=2, offset=107, required=false)
    public Double getProfLevel1Ria();
    	
    /**
     * Set the value of profLevel1Ria.
	 * @param value the new value of profLevel1Ria.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfLevel1Ria
     */
    public void setProfLevel1Ria(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profOverwriteRia.
     * @return the value of profOverwriteRia.
	 * @see #setProfOverwriteRia
     */
    @MetaData (size=11, scale=2, offset=113, required=false)
    public Double getProfOverwriteRia();
    	
    /**
     * Set the value of profOverwriteRia.
	 * @param value the new value of profOverwriteRia.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfOverwriteRia
     */
    public void setProfOverwriteRia(Double value) throws BusinessObjectException;
}
