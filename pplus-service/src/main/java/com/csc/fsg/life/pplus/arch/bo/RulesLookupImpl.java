package com.csc.fsg.life.pplus.arch.bo;

import java.io.*;
import java.util.*;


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
public class RulesLookupImpl extends BaseBusinessObject implements RulesLookup {

	protected String trxType;
	protected Date EffDate;
	protected String productCode;
	protected String planCode;
	protected String companyCode;
	protected String contractsType;
	protected String issueState;
	protected String commOption;
	protected String role;
	protected String issueAge;
	protected String sexCode;
	protected String levelInd;
	protected String coveragePlanCode;
	protected String statutoryCompanyCode;
	protected String premiumCategory;
	protected String advancePlanCode;
	protected String advTrx;
	protected String userArea;
	protected String duration;
	protected String payCode;
	protected String businessType;
	protected String numOfLives;
	protected String specialClassCode;
	protected String premClassCode;
	protected Double lookccpa;
	protected String fundNumber;
	protected boolean terminatedIndicator;
	protected String commRateVarCode;
	protected String termReason;
	protected String intpremiumIndicator;
	protected String durationOfService;
	protected String paynameType;
	protected String payType;
	protected String lobCode;
	protected boolean selectOverrideIndicator;
	protected String commRateIndicator;
	protected String commRateElement;
	protected String commRatePercent;
	protected boolean expenseAllownceIndicator;
	protected boolean referralfeeIndicator;
	protected String coverageQualifier;
	protected String productLine;
	protected String trainingType;
	protected String regulation;

    /**
     *  Set the value of trxType
     */
	public void setTrxType(String value)
	{
		trxType = value;
	}
	
	/**
	 *  Get the value of trxType
 	 */
	public String getTrxType()
	{
		return trxType;
	}
    /**
     *  Set the value of EffDate
     */
	public void setEffDate(Date value)
	{
		EffDate = value;
	}
	
	/**
	 *  Get the value of EffDate
 	 */
	public Date getEffDate()
	{
		return EffDate;
	}
    /**
     *  Set the value of productCode
     */
	public void setProductCode(String value)
	{
		productCode = value;
	}
	
	/**
	 *  Get the value of productCode
 	 */
	public String getProductCode()
	{
		return productCode;
	}
    /**
     *  Set the value of planCode
     */
	public void setPlanCode(String value)
	{
		planCode = value;
	}
	
	/**
	 *  Get the value of planCode
 	 */
	public String getPlanCode()
	{
		return planCode;
	}
    /**
     *  Set the value of companyCode
     */
	public void setCompanyCode(String value)
	{
		companyCode = value;
	}
	
	/**
	 *  Get the value of companyCode
 	 */
	public String getCompanyCode()
	{
		return companyCode;
	}
    /**
     *  Set the value of contractsType
     */
	public void setContractsType(String value)
	{
		contractsType = value;
	}
	
	/**
	 *  Get the value of contractsType
 	 */
	public String getContractsType()
	{
		return contractsType;
	}
    /**
     *  Set the value of issueState
     */
	public void setIssueState(String value)
	{
		issueState = value;
	}
	
	/**
	 *  Get the value of issueState
 	 */
	public String getIssueState()
	{
		return issueState;
	}
    /**
     *  Set the value of commOption
     */
	public void setCommOption(String value)
	{
		commOption = value;
	}
	
	/**
	 *  Get the value of commOption
 	 */
	public String getCommOption()
	{
		return commOption;
	}
    /**
     *  Set the value of role
     */
	public void setRole(String value)
	{
		role = value;
	}
	
	/**
	 *  Get the value of role
 	 */
	public String getRole()
	{
		return role;
	}
    /**
     *  Set the value of issueAge
     */
	public void setIssueAge(String value)
	{
		issueAge = value;
	}
	
	/**
	 *  Get the value of issueAge
 	 */
	public String getIssueAge()
	{
		return issueAge;
	}
    /**
     *  Set the value of sexCode
     */
	public void setSexCode(String value)
	{
		sexCode = value;
	}
	
	/**
	 *  Get the value of sexCode
 	 */
	public String getSexCode()
	{
		return sexCode;
	}
    /**
     *  Set the value of levelInd
     */
	public void setLevelInd(String value)
	{
		levelInd = value;
	}
	
	/**
	 *  Get the value of levelInd
 	 */
	public String getLevelInd()
	{
		return levelInd;
	}
    /**
     *  Set the value of coveragePlanCode
     */
	public void setCoveragePlanCode(String value)
	{
		coveragePlanCode = value;
	}
	
	/**
	 *  Get the value of coveragePlanCode
 	 */
	public String getCoveragePlanCode()
	{
		return coveragePlanCode;
	}
    /**
     *  Set the value of statutoryCompanyCode
     */
	public void setStatutoryCompanyCode(String value)
	{
		statutoryCompanyCode = value;
	}
	
	/**
	 *  Get the value of statutoryCompanyCode
 	 */
	public String getStatutoryCompanyCode()
	{
		return statutoryCompanyCode;
	}
    /**
     *  Set the value of premiumCategory
     */
	public void setPremiumCategory(String value)
	{
		premiumCategory = value;
	}
	
	/**
	 *  Get the value of premiumCategory
 	 */
	public String getPremiumCategory()
	{
		return premiumCategory;
	}
    /**
     *  Set the value of advancePlanCode
     */
	public void setAdvancePlanCode(String value)
	{
		advancePlanCode = value;
	}
	
	/**
	 *  Get the value of advancePlanCode
 	 */
	public String getAdvancePlanCode()
	{
		return advancePlanCode;
	}
    /**
     *  Set the value of advTrx
     */
	public void setAdvTrx(String value)
	{
		advTrx = value;
	}
	
	/**
	 *  Get the value of advTrx
 	 */
	public String getAdvTrx()
	{
		return advTrx;
	}
    /**
     *  Set the value of userArea
     */
	public void setUserArea(String value)
	{
		userArea = value;
	}
	
	/**
	 *  Get the value of userArea
 	 */
	public String getUserArea()
	{
		return userArea;
	}
    /**
     *  Set the value of duration
     */
	public void setDuration(String value)
	{
		duration = value;
	}
	
	/**
	 *  Get the value of duration
 	 */
	public String getDuration()
	{
		return duration;
	}
    /**
     *  Set the value of payCode
     */
	public void setPayCode(String value)
	{
		payCode = value;
	}
	
	/**
	 *  Get the value of payCode
 	 */
	public String getPayCode()
	{
		return payCode;
	}
    /**
     *  Set the value of businessType
     */
	public void setBusinessType(String value)
	{
		businessType = value;
	}
	
	/**
	 *  Get the value of businessType
 	 */
	public String getBusinessType()
	{
		return businessType;
	}
    /**
     *  Set the value of numOfLives
     */
	public void setNumOfLives(String value)
	{
		numOfLives = value;
	}
	
	/**
	 *  Get the value of numOfLives
 	 */
	public String getNumOfLives()
	{
		return numOfLives;
	}
    /**
     *  Set the value of specialClassCode
     */
	public void setSpecialClassCode(String value)
	{
		specialClassCode = value;
	}
	
	/**
	 *  Get the value of specialClassCode
 	 */
	public String getSpecialClassCode()
	{
		return specialClassCode;
	}
    /**
     *  Set the value of premClassCode
     */
	public void setPremClassCode(String value)
	{
		premClassCode = value;
	}
	
	/**
	 *  Get the value of premClassCode
 	 */
	public String getPremClassCode()
	{
		return premClassCode;
	}
    /**
     *  Set the value of lookccpa
     */
	public void setLookccpa(Double value)
	{
		lookccpa = value;
	}
	
	/**
	 *  Get the value of lookccpa
 	 */
	public Double getLookccpa()
	{
		return lookccpa;
	}
    /**
     *  Set the value of fundNumber
     */
	public void setFundNumber(String value)
	{
		fundNumber = value;
	}
	
	/**
	 *  Get the value of fundNumber
 	 */
	public String getFundNumber()
	{
		return fundNumber;
	}
    /**
     *  Set the value of terminatedIndicator
     */
	public void setTerminatedIndicator(boolean value)
	{
		terminatedIndicator = value;
	}
	
	/**
	 *  Get the value of terminatedIndicator
 	 */
	public boolean getTerminatedIndicator()
	{
		return terminatedIndicator;
	}
    /**
     *  Set the value of commRateVarCode
     */
	public void setCommRateVarCode(String value)
	{
		commRateVarCode = value;
	}
	
	/**
	 *  Get the value of commRateVarCode
 	 */
	public String getCommRateVarCode()
	{
		return commRateVarCode;
	}
    /**
     *  Set the value of termReason
     */
	public void setTermReason(String value)
	{
		termReason = value;
	}
	
	/**
	 *  Get the value of termReason
 	 */
	public String getTermReason()
	{
		return termReason;
	}
    /**
     *  Set the value of intpremiumIndicator
     */
	public void setIntpremiumIndicator(String value)
	{
		intpremiumIndicator = value;
	}
	
	/**
	 *  Get the value of intpremiumIndicator
 	 */
	public String getIntpremiumIndicator()
	{
		return intpremiumIndicator;
	}
    /**
     *  Set the value of durationOfService
     */
	public void setDurationOfService(String value)
	{
		durationOfService = value;
	}
	
	/**
	 *  Get the value of durationOfService
 	 */
	public String getDurationOfService()
	{
		return durationOfService;
	}
    /**
     *  Set the value of paynameType
     */
	public void setPaynameType(String value)
	{
		paynameType = value;
	}
	
	/**
	 *  Get the value of paynameType
 	 */
	public String getPaynameType()
	{
		return paynameType;
	}
    /**
     *  Set the value of payType
     */
	public void setPayType(String value)
	{
		payType = value;
	}
	
	/**
	 *  Get the value of payType
 	 */
	public String getPayType()
	{
		return payType;
	}
    /**
     *  Set the value of lobCode
     */
	public void setLobCode(String value)
	{
		lobCode = value;
	}
	
	/**
	 *  Get the value of lobCode
 	 */
	public String getLobCode()
	{
		return lobCode;
	}
    /**
     *  Set the value of selectOverrideIndicator
     */
	public void setSelectOverrideIndicator(boolean value)
	{
		selectOverrideIndicator = value;
	}
	
	/**
	 *  Get the value of selectOverrideIndicator
 	 */
	public boolean getSelectOverrideIndicator()
	{
		return selectOverrideIndicator;
	}
    /**
     *  Set the value of commRateIndicator
     */
	public void setCommRateIndicator(String value)
	{
		commRateIndicator = value;
	}
	
	/**
	 *  Get the value of commRateIndicator
 	 */
	public String getCommRateIndicator()
	{
		return commRateIndicator;
	}
    /**
     *  Set the value of commRateElement
     */
	public void setCommRateElement(String value)
	{
		commRateElement = value;
	}
	
	/**
	 *  Get the value of commRateElement
 	 */
	public String getCommRateElement()
	{
		return commRateElement;
	}
    /**
     *  Set the value of commRatePercent
     */
	public void setCommRatePercent(String value)
	{
		commRatePercent = value;
	}
	
	/**
	 *  Get the value of commRatePercent
 	 */
	public String getCommRatePercent()
	{
		return commRatePercent;
	}
    /**
     *  Set the value of expenseAllownceIndicator
     */
	public void setExpenseAllownceIndicator(boolean value)
	{
		expenseAllownceIndicator = value;
	}
	
	/**
	 *  Get the value of expenseAllownceIndicator
 	 */
	public boolean getExpenseAllownceIndicator()
	{
		return expenseAllownceIndicator;
	}
    /**
     *  Set the value of referralfeeIndicator
     */
	public void setReferralfeeIndicator(boolean value)
	{
		referralfeeIndicator = value;
	}
	
	/**
	 *  Get the value of referralfeeIndicator
 	 */
	public boolean getReferralfeeIndicator()
	{
		return referralfeeIndicator;
	}
	
	 /**
     *  Set the value of coverageQualifier
     */
	public void setCoverageQualifier(String value)
	{
		coverageQualifier = value;
	}
	
	/**
	 *  Get the value of coverageQualifier
 	 */
	public String getCoverageQualifier()
	{
		return coverageQualifier;
	}

	/**
	 * @return the productLine
	 */
	public String getProductLine() {
		return productLine;
	}

	/**
	 * @param productLine the productLine to set
	 */
	public void setProductLine(String productLine) {
		this.productLine = productLine;
	}

	/**
	 * @return the trainingType
	 */
	public String getTrainingType() {
		return trainingType;
	}

	/**
	 * @param trainingType the trainingType to set
	 */
	public void setTrainingType(String trainingType) {
		this.trainingType = trainingType;
	}

	/**
	 * @return the regulation
	 */
	public String getRegulation() {
		return regulation;
	}

	/**
	 * @param regulation the regulation to set
	 */
	public void setRegulation(String regulation) {
		this.regulation = regulation;
	}

}