package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.biz.meta.MetaData;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.pplus.arch.bo.*;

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
public interface RulesLookup extends UserContextAware {
	
	/**
	 *  Set the value of trxType
	 */
	public void setTrxType(String value);
	
	/**
	 *  Get the value of trxType
	 */
    @MetaData (size=4, required=true)
	public String getTrxType();
	/**
	 *  Set the value of EffDate
	 */
	public void setEffDate(Date value);
	
	/**
	 *  Get the value of EffDate
	 */
    @MetaData (size=4, required=true)
	public Date getEffDate();
	/**
	 *  Set the value of productCode
	 */
	public void setProductCode(String value);
	
	/**
	 *  Get the value of productCode
	 */
    @MetaData (size=2, required=true, avref="ProductCode")
	public String getProductCode();
	/**
	 *  Set the value of planCode
	 */
	public void setPlanCode(String value);
	
	/**
	 *  Get the value of planCode
	 */
    @MetaData (size=6, required=true)
	public String getPlanCode();
	/**
	 *  Set the value of companyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Get the value of companyCode
	 */
    @MetaData (size=3, required=false)
	public String getCompanyCode();
	/**
	 *  Set the value of contractsType
	 */
	public void setContractsType(String value);
	
	/**
	 *  Get the value of contractsType
	 */
    @MetaData (size=6, required=false)
	public String getContractsType();
	/**
	 *  Set the value of issueState
	 */
	public void setIssueState(String value);
	
	/**
	 *  Get the value of issueState
	 */
    @MetaData (size=3, required=false, avref="STATE_CODE")
	public String getIssueState();
	/**
	 *  Set the value of commOption
	 */
	public void setCommOption(String value);
	
	/**
	 *  Get the value of commOption
	 */
    @MetaData (size=4, required=false, avref="CommOptionCode")
	public String getCommOption();
	/**
	 *  Set the value of role
	 */
	public void setRole(String value);
	
	/**
	 *  Get the value of role
	 */
    @MetaData (size=2, required=false, avref="RoleCode")
	public String getRole();
	/**
	 *  Set the value of issueAge
	 */
	public void setIssueAge(String value);
	
	/**
	 *  Get the value of issueAge
	 */
    @MetaData (size=3, required=false)
	public String getIssueAge();
	/**
	 *  Set the value of sexCode
	 */
	public void setSexCode(String value);
	
	/**
	 *  Get the value of sexCode
	 */
    @MetaData (size=1, required=false, avref="SexCode")
	public String getSexCode();
	/**
	 *  Set the value of levelInd
	 */
	public void setLevelInd(String value);
	
	/**
	 *  Get the value of levelInd
	 */
    @MetaData (size=2, required=false)
	public String getLevelInd();
	/**
	 *  Set the value of coveragePlanCode
	 */
	public void setCoveragePlanCode(String value);
	
	/**
	 *  Get the value of coveragePlanCode
	 */
    @MetaData (size=6, required=false)
	public String getCoveragePlanCode();
	/**
	 *  Set the value of statutoryCompanyCode
	 */
	public void setStatutoryCompanyCode(String value);
	
	/**
	 *  Get the value of statutoryCompanyCode
	 */
    @MetaData (size=3, required=false, avref="STATUTORY_COMPANY")
	public String getStatutoryCompanyCode();
	/**
	 *  Set the value of premiumCategory
	 */
	public void setPremiumCategory(String value);
	
	/**
	 *  Get the value of premiumCategory
	 */
    @MetaData (size=1, required=false, avref="premiumCategory")
	public String getPremiumCategory();
	/**
	 *  Set the value of advancePlanCode
	 */
	public void setAdvancePlanCode(String value);
	
	/**
	 *  Get the value of advancePlanCode
	 */
    @MetaData (size=6, required=false, avref="advancePlanCode")
	public String getAdvancePlanCode();
	/**
	 *  Set the value of advTrx
	 */
	public void setAdvTrx(String value);
	
	/**
	 *  Get the value of advTrx
	 */
    @MetaData (size=4, required=false, avref="ADV_GEN_TRX")
	public String getAdvTrx();
	/**
	 *  Set the value of userArea
	 */
	public void setUserArea(String value);
	
	/**
	 *  Get the value of userArea
	 */
    @MetaData (size=8, required=false)
	public String getUserArea();
	/**
	 *  Set the value of duration
	 */
	public void setDuration(String value);
	
	/**
	 *  Get the value of duration
	 */
    @MetaData (size=2, required=false)
	public String getDuration();
	/**
	 *  Set the value of payCode
	 */
	public void setPayCode(String value);
	
	/**
	 *  Get the value of payCode
	 */
    @MetaData (size=4, required=false, avref="PAY_TYPE")
	public String getPayCode();
	/**
	 *  Set the value of businessType
	 */
	public void setBusinessType(String value);
	
	/**
	 *  Get the value of businessType
	 */
    @MetaData (size=1, required=false, avref="BUSINESS_TYPE")
	public String getBusinessType();
	/**
	 *  Set the value of numOfLives
	 */
	public void setNumOfLives(String value);
	
	/**
	 *  Get the value of numOfLives
	 */
    @MetaData (size=1, required=false)
	public String getNumOfLives();
	/**
	 *  Set the value of specialClassCode
	 */
	public void setSpecialClassCode(String value);
	
	/**
	 *  Get the value of specialClassCode
	 */
    @MetaData (size=2, required=false)
	public String getSpecialClassCode();
	/**
	 *  Set the value of premClassCode
	 */
	public void setPremClassCode(String value);
	
	/**
	 *  Get the value of premClassCode
	 */
    @MetaData (size=1, required=false, avref="PREMIUM_CLASS_CODE")
	public String getPremClassCode();
	/**
	 *  Set the value of lookccpa
	 */
	public void setLookccpa(Double value);
	
	/**
	 *  Get the value of lookccpa
	 */
    @MetaData (size=11, required=false)
	public Double getLookccpa();
	/**
	 *  Set the value of fundNumber
	 */
	public void setFundNumber(String value);
	
	/**
	 *  Get the value of fundNumber
	 */
    @MetaData (size=3, required=false)
	public String getFundNumber();
	/**
	 *  Set the value of terminatedIndicator
	 */
	public void setTerminatedIndicator(boolean value);
	
	/**
	 *  Get the value of terminatedIndicator
	 */
    @MetaData (size=1, required=false)
	public boolean getTerminatedIndicator();
	/**
	 *  Set the value of commRateVarCode
	 */
	public void setCommRateVarCode(String value);
	
	/**
	 *  Get the value of commRateVarCode
	 */
    @MetaData (size=7, required=false)
	public String getCommRateVarCode();
	/**
	 *  Set the value of termReason
	 */
	public void setTermReason(String value);
	
	/**
	 *  Get the value of termReason
	 */
    @MetaData (size=2, required=false, avref="TerminationReason")
	public String getTermReason();
	/**
	 *  Set the value of intpremiumIndicator
	 */
	public void setIntpremiumIndicator(String value);
	
	/**
	 *  Get the value of intpremiumIndicator
	 */
    @MetaData (size=1, required=false, avref="YesNoInd")
	public String getIntpremiumIndicator();
	/**
	 *  Set the value of durationOfService
	 */
	public void setDurationOfService(String value);
	
	/**
	 *  Get the value of durationOfService
	 */
    @MetaData (size=2, required=false)
	public String getDurationOfService();
	/**
	 *  Set the value of paynameType
	 */
	public void setPaynameType(String value);
	
	/**
	 *  Get the value of paynameType
	 */
    @MetaData (size=1, required=false,avref="PAY_NAME_TYPE")
	public String getPaynameType();
	/**
	 *  Set the value of payType
	 */
	public void setPayType(String value);
	
	/**
	 *  Get the value of payType
	 */
    @MetaData (size=4, required=false,avref="PAY_TYPE")
	public String getPayType();
	/**
	 *  Set the value of lobCode
	 */
	public void setLobCode(String value);
	
	/**
	 *  Get the value of lobCode
	 */
    @MetaData (size=3, required=false, avref="LobCode")
	public String getLobCode();
	/**
	 *  Set the value of selectOverrideIndicator
	 */
	public void setSelectOverrideIndicator(boolean value);
	
	/**
	 *  Get the value of selectOverrideIndicator
	 */
    @MetaData (size=1, required=false)
	public boolean getSelectOverrideIndicator();
	/**
	 *  Set the value of commRateIndicator
	 */
	public void setCommRateIndicator(String value);
	
	/**
	 *  Get the value of commRateIndicator
	 */
    @MetaData (size=1, required=false, avref="CommRateIndicator")
	public String getCommRateIndicator();
	/**
	 *  Set the value of commRateElement
	 */
	public void setCommRateElement(String value);
	
	/**
	 *  Get the value of commRateElement
	 */
    @MetaData (size=3, required=false)
	public String getCommRateElement();
	/**
	 *  Set the value of commRatePercent
	 */
	public void setCommRatePercent(String value);
	
	/**
	 *  Get the value of commRatePercent
	 */
    @MetaData (size=3, required=false)
	public String getCommRatePercent();
	/**
	 *  Set the value of expenseAllownceIndicator
	 */
	public void setExpenseAllownceIndicator(boolean value);
	
	/**
	 *  Get the value of expenseAllownceIndicator
	 */
    @MetaData (size=1, required=false)
	public boolean getExpenseAllownceIndicator();
	/**
	 *  Set the value of referralfeeIndicator
	 */
	public void setReferralfeeIndicator(boolean value);
	
	/**
	 *  Get the value of referralfeeIndicator
	 */
    @MetaData (size=1, required=false)
	public boolean getReferralfeeIndicator();
    
    /**
	 *  Set the value of coverageQualifier
	 */
	public void setCoverageQualifier(String value);
	
	/**
	 *  Get the value of coverageQualifier
	 */
    @MetaData (size=2, required=false)
	public String getCoverageQualifier();
    
	/**
	 *  Get the value of productLine
	 */
    @MetaData (size=2, required=false)
	public String getProductLine();

    /**
	 *  Get the value of trainingType
	 */
    @MetaData (size=2, required=false)
    public String getTrainingType();

    /**
	 *  Get the value of regulation
	 */
    @MetaData (size=6, required=false)
	public String getRegulation();
    
}