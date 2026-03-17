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

import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalDeferredCommissionArea;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalSalaryAllowanceArea;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalMiscellaneousDeductions;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAchievementArea;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalBrokerDealerData;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalClientCentricData;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAllocationArea;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAgentPlan;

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
 *  Copy Object class that represents copybook CXGUOAP1.
 */
public class AgentPersonalCopyObject
    extends CopyObject 
    implements AgentPersonal 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
    
    /** Object to support AgentPersonalDeferredCommissionArea external group. */
    private AgentPersonalDeferredCommissionAreaCopyObject agentPersonalDeferredCommissionAreaCopyObject;
    
    /** Object to support AgentPersonalSalaryAllowanceArea external group. */
    private AgentPersonalSalaryAllowanceAreaCopyObject agentPersonalSalaryAllowanceAreaCopyObject;
  
    /** List to support AgentPersonalMiscellaneousDeductions occurs. */
    private List<AgentPersonalMiscellaneousDeductions> agentPersonalMiscellaneousDeductions;
  
    /** List to support AgentPersonalPayInformation occurs. */
    private List<AgentPersonalPayInformation> agentPersonalPayInformation;
  
    /** List to support AgentPersonalAchievementArea occurs. */
    private List<AgentPersonalAchievementArea> agentPersonalAchievementArea;
  
    /** List to support AgentPersonalBrokerDealerData occurs. */
    private List<AgentPersonalBrokerDealerData> agentPersonalBrokerDealerData;
  
    /** List to support AgentPersonalClientCentricData occurs. */
    private List<AgentPersonalClientCentricData> agentPersonalClientCentricData;
  
    /** List to support AgentPersonalAllocationArea occurs. */
    private List<AgentPersonalAllocationArea> agentPersonalAllocationArea;
  
    /** List to support AgentPersonalAgentPlan occurs. */
    private List<AgentPersonalAgentPlan> agentPersonalAgentPlan;

    /**
	 * Default AgentPersonalCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentPersonalCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[9249];
        try {
            setMasterAgentId("");
            setMasterCompanyCode("");
            setPersonalCompanyCode("");
            setPersonalAgentId("");
            setCompanyCode("");
            setAgentId("");
            setTemplateId("");
            setEffectiveDate(null);
            try {
            	setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
            } catch(Exception e) { 
                throw new CopyObjectException(e.getMessage()); 
            }
            setLastChangeOperator("");
            setLastChangeDate(null);
            setLastStatusChangeDate(null);
            setInactiveBeginDate(null);
            setInactiveEndDate(null);
            setAgentStatus("");
            setTaxNumber("");
            setTaxSuffix("");
            setPayeeInd("");
            setInactiveReasonCode("");
            setTerminationReasonCode("");
            setHoldCode("");
            setHoldEffectiveDate(null);
            setLastName("");
            setFirstName("");
            setNamePrefix("");
            setNameSuffix("");
            setMiddleName("");
            setCompName("");
            setAddressLine1("");
            setAddressLine2("");
            setAddressLine3("");
            setAddressLine4("");
            setAddressLine5("");
            setZipPostalCode("");
            setCountryCode("");
            setSexCode("");
            setBirthDate(null);
            setMprPayNameCode("");
            replaceBytes(478, 507, convertToHost(Converter.ALPHANUM, 29, 0, ""));
            setCorporateName("");
            setEmployeeInd("");
            setAgencyNumber("");
            setPrimDebitBalEffectDate(null);
            setAdvanceBalance(new Double(0.0));
            setAdvanceInterestRateCode("");
            setAdvanceInterestCalcDate(null);
            setPendingAdvanceBalance(new Double(0.0));
            setPendingAdvanceCredits(new Double(0.0));
            setMaximumAdvanceBalance(new Double(0.0));
            setProtectedCommissionLimit(new Double(0.0));
            setAccountBalance1(new Double(0.0));
            setSecDebitBalEffectDate1(null);
            setPayoffType1("");
            setPayoffRule1("");
            setPayoffDefinition1("");
            setPayoffAmtPct1(new Double(0.0));
            setFrequencyCode1("");
            setNextPayoffDate1(null);
            setLastInterestCalcDate1(null);
            setInterestRateCode1("");
            setAccountBalance2(new Double(0.0));
            setSecDebitBalEffectDate2(null);
            setPayoffType2("");
            setPayoffRule2("");
            setPayoffDefinition2("");
            setPayoffAmtPct2(new Double(0.0));
            setFrequencyCode2("");
            setNextPayoffDate2(null);
            setLastInterestCalcDate2(null);
            setInterestRateCode2("");
            agentPersonalDeferredCommissionAreaCopyObject = new AgentPersonalDeferredCommissionAreaCopyObject();
            replaceBytes(724, 756, agentPersonalDeferredCommissionAreaCopyObject.toBytes());
            agentPersonalSalaryAllowanceAreaCopyObject = new AgentPersonalSalaryAllowanceAreaCopyObject();
            replaceBytes(756, 790, agentPersonalSalaryAllowanceAreaCopyObject.toBytes());
            agentPersonalMiscellaneousDeductions = new FixedSizeArrayList<AgentPersonalMiscellaneousDeductions>(10);
            AgentPersonalMiscellaneousDeductionsCopyObject agentPersonalMiscellaneousDeductionsCopyObject = new AgentPersonalMiscellaneousDeductionsCopyObject();
            for (int i=0; i<10; i++) {
                int start = 790 + (i * 55);
                int end = start + 55;
                replaceBytes(start, end, agentPersonalMiscellaneousDeductionsCopyObject.toBytes());
            }
            setLastActivityDate(null);
            agentPersonalPayInformation = new FixedSizeArrayList<AgentPersonalPayInformation>(5);
            AgentPersonalPayInformationCopyObject agentPersonalPayInformationCopyObject = new AgentPersonalPayInformationCopyObject();
            for (int i=0; i<5; i++) {
                int start = 1348 + (i * 42);
                int end = start + 42;
                replaceBytes(start, end, agentPersonalPayInformationCopyObject.toBytes());
            }
            setTransitRoutingNumber("");
            setAccountNumber("");
            setPayNameCode("");
            setPayAddrCode("");
            agentPersonalAchievementArea = new FixedSizeArrayList<AgentPersonalAchievementArea>(15);
            AgentPersonalAchievementAreaCopyObject agentPersonalAchievementAreaCopyObject = new AgentPersonalAchievementAreaCopyObject();
            for (int i=0; i<15; i++) {
                int start = 1637 + (i * 10);
                int end = start + 10;
                replaceBytes(start, end, agentPersonalAchievementAreaCopyObject.toBytes());
            }
            setUserArea1("");
            setUserArea2("");
            setCorpTaxNumber("");
            setCorpTaxSuffix("");
            setPendPrimAcctAdjustments(new Double(0.0));
            setNetCommissionInd("");
            setNetCommEligibilityDate(null);
            setRetainedCommBalance(new Double(0.0));
            setMinCheckOverride(new Double(0.0));
            setMinCheckOverrideInd("");
            setNextFileCode(new Long(0));
            setRegionCode("");
            setSsnVerifyInd("");
            setTermAlert("");
            setAgentAprCount(new Long(0));
            setAgentType("");
            setOverCtrNumber("");
            agentPersonalBrokerDealerData = new FixedSizeArrayList<AgentPersonalBrokerDealerData>(10);
            AgentPersonalBrokerDealerDataCopyObject agentPersonalBrokerDealerDataCopyObject = new AgentPersonalBrokerDealerDataCopyObject();
            for (int i=0; i<10; i++) {
                int start = 1974 + (i * 66);
                int end = start + 66;
                replaceBytes(start, end, agentPersonalBrokerDealerDataCopyObject.toBytes());
            }
            agentPersonalClientCentricData = new FixedSizeArrayList<AgentPersonalClientCentricData>(50);
            AgentPersonalClientCentricDataCopyObject agentPersonalClientCentricDataCopyObject = new AgentPersonalClientCentricDataCopyObject();
            for (int i=0; i<50; i++) {
                int start = 2634 + (i * 52);
                int end = start + 52;
                replaceBytes(start, end, agentPersonalClientCentricDataCopyObject.toBytes());
            }
            setPrefProdEffDate(null);
            setPrefProdInd("");
            setTimeStamp("");
            setCrdNumber("");
            setNasdLastVerDate(null);
            setFieldLocation("");
            setTemplateInd("");
            setMaxPolAdvAmt(new Double(0.0));
            setDistributionTblTermInd("");
            setServiceDate(null);
            setEoPolicyNumber("");
            setEoEffectiveDate(null);
            setEoEndDate(null);
            setNationalProdNo("");
            setEftInd("");
            setMprNickName("");
            setMprSpouseName("");
            setMprPodEligibility("");
            setPodExclusion("");
            setPriorPodAmount(new Double(0.0));
            setPodOccurrences(new Long(0));
            agentPersonalAllocationArea = new FixedSizeArrayList<AgentPersonalAllocationArea>(10);
            AgentPersonalAllocationAreaCopyObject agentPersonalAllocationAreaCopyObject = new AgentPersonalAllocationAreaCopyObject();
            for (int i=0; i<10; i++) {
                int start = 5419 + (i * 88);
                int end = start + 88;
                replaceBytes(start, end, agentPersonalAllocationAreaCopyObject.toBytes());
            }
            setDebtMgmtGroupNum(new Long(0));
            setDebtMgmtGroupInd("");
            setLangPref("");
            setMinEftOverride(new Double(0.0));
            setMinEftOverrideInd("");
            setDoNotMail("");
            setAgentIdentifyNum("");
            setEntityId("");
            setSalesForceId("");
            setStatementInd("");
            setOriginalCompCode("");
            agentPersonalAgentPlan = new FixedSizeArrayList<AgentPersonalAgentPlan>(100);
            AgentPersonalAgentPlanCopyObject agentPersonalAgentPlanCopyObject = new AgentPersonalAgentPlanCopyObject();
            for (int i=0; i<100; i++) {
                int start = 6370 + (i * 28);
                int end = start + 28;
                replaceBytes(start, end, agentPersonalAgentPlanCopyObject.toBytes());
            }
            setTrxPendingInd("");
            setDeductionCtr(new Long(0));
            setAchievementCtr(new Long(0));
            setSecAcctCtr(new Long(0));
            setCltCentCtr(new Long(0));
            setEcommerceCtr(new Long(0));
            setPayInfoCtr(new Long(0));
            setAgentPlanRecCtr(new Long(0));
            setCascadingInd("");
            setAchieveCodeInd("");
            setAchieveDateInd("");
            setAchieveYearsInd("");
            setAgentStatusInd("");
            setTaxNumberInd("");
            setTaxSuffixInd("");
            setEffectiveDateInd("");
            setGenderCodeInd("");
            setPayNameCodeInd("");
            setProducerTypeInd("");
            setNpnNumberInd("");
            setBrkDealerIdInd("");
            setCrdNumInd("");
            setNamePrefixInd("");
            setFirstNameInd("");
            setMiddleNameInd("");
            setLastNameInd("");
            setNameSuffixInd("");
            setCorpNameInd("");
            setAgencyNumberInd("");
            setRegionCodeInd("");
            setBirthDateInd("");
            setAddressLine1Ind("");
            setAddressLine2Ind("");
            setAddressLine3Ind("");
            setAddressLine4Ind("");
            setCityCodeInd("");
            setStateCodeInd("");
            setZipPrefixInd("");
            setZipSuffixInd("");
            setCountryCodeInd("");
            setFrequencyCodeInd("");
            setPaymentMethodInd("");
            setStatementMethodInd("");
            setTransRouteNumInd("");
            setAccountNumInd("");
            setMaxAdvBalInd("");
            setAdvIntRateInd("");
            setNetCommIndInd("");
            setNetCommEligDateInd("");
            setProtCommLimitInd("");
            setMinCheckOrInd("");
            setHoldCodeInd("");
            setEmployeeIndInd("");
            setEoPolicyInd("");
            setEoStartDateInd("");
            setEoStopDateInd("");
            setUserArea1Ind("");
            setUserArea2Ind("");
            setInactiveBeginDateInd("");
            setInactiveEndDateInd("");
            setInactiveReasonCodeInd("");
            setTermDateInd("");
            setTermReasonCodeInd("");
            setPayAccountInd("");
            setNickNameInd("");
            setSpouseNameInd("");
            setPodEligibilityInd("");
            setPodExclusionInd("");
            setEftStatusInd("");
            setDebtMgmtGroupNumInd("");
            setExcludeFromDebtMgmtInd("");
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
            setAgentStatus(getDefaultString("agentStatus", AgentPersonal.class));
            setInactiveReasonCode(getDefaultString("inactiveReasonCode", AgentPersonal.class));
            setTerminationReasonCode(getDefaultString("terminationReasonCode", AgentPersonal.class));
            setHoldCode(getDefaultString("holdCode", AgentPersonal.class));
            setCountryCode(getDefaultString("countryCode", AgentPersonal.class));
            setSexCode(getDefaultString("sexCode", AgentPersonal.class));
            setMprPayNameCode(getDefaultString("mprPayNameCode", AgentPersonal.class));
            setAdvanceInterestRateCode(getDefaultString("advanceInterestRateCode", AgentPersonal.class));
            agentPersonalDeferredCommissionAreaCopyObject.init(userContext);
            replaceBytes(724, 756, agentPersonalDeferredCommissionAreaCopyObject.toBytes());
            agentPersonalSalaryAllowanceAreaCopyObject.init(userContext);
            replaceBytes(756, 790, agentPersonalSalaryAllowanceAreaCopyObject.toBytes());
            //bypass occurs group agentPersonalMiscellaneousDeductions
            //bypass occurs group agentPersonalPayInformation
            //bypass occurs group agentPersonalAchievementArea
            setRegionCode(getDefaultString("regionCode", AgentPersonal.class));
            setAgentType(getDefaultString("agentType", AgentPersonal.class));
            //bypass occurs group agentPersonalBrokerDealerData
            //bypass occurs group agentPersonalClientCentricData
            //bypass occurs group agentPersonalAllocationArea
            setLangPref(getDefaultString("langPref", AgentPersonal.class));
            setStatementInd(getDefaultString("statementInd", AgentPersonal.class));
            setOriginalCompCode(getDefaultString("originalCompCode", AgentPersonal.class));
            //bypass occurs group agentPersonalAgentPlan
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentPersonalCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentPersonalCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 9249)
            throw new CopyObjectException("Invalid length for AgentPersonal copybook, length must be less than 9249 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentPersonalDeferredCommissionAreaCopyObject = new AgentPersonalDeferredCommissionAreaCopyObject(userContext, getBytes(724, 756));
        agentPersonalSalaryAllowanceAreaCopyObject = new AgentPersonalSalaryAllowanceAreaCopyObject(userContext, getBytes(756, 790));
        agentPersonalMiscellaneousDeductions = new FixedSizeArrayList<AgentPersonalMiscellaneousDeductions>(10);
        for (int i=0; i<10; i++) {
            int start = 790 + (i * 55);
            int end = start + 55;
            AgentPersonalMiscellaneousDeductionsCopyObject agentPersonalMiscellaneousDeductionsCopyObject = new AgentPersonalMiscellaneousDeductionsCopyObject(userContext, getBytes(start, end));
            if (agentPersonalMiscellaneousDeductionsCopyObject.isAgentPersonalMiscellaneousDeductionsPopulated())
                agentPersonalMiscellaneousDeductions.add(agentPersonalMiscellaneousDeductionsCopyObject);
            else
                break;
        }
        agentPersonalPayInformation = new FixedSizeArrayList<AgentPersonalPayInformation>(5);
        for (int i=0; i<5; i++) {
            int start = 1348 + (i * 42);
            int end = start + 42;
            AgentPersonalPayInformationCopyObject agentPersonalPayInformationCopyObject = new AgentPersonalPayInformationCopyObject(userContext, getBytes(start, end));
            if (agentPersonalPayInformationCopyObject.isAgentPersonalPayInformationPopulated())
                agentPersonalPayInformation.add(agentPersonalPayInformationCopyObject);
            else
                break;
        }
        agentPersonalAchievementArea = new FixedSizeArrayList<AgentPersonalAchievementArea>(15);
        for (int i=0; i<15; i++) {
            int start = 1637 + (i * 10);
            int end = start + 10;
            AgentPersonalAchievementAreaCopyObject agentPersonalAchievementAreaCopyObject = new AgentPersonalAchievementAreaCopyObject(userContext, getBytes(start, end));
            if (agentPersonalAchievementAreaCopyObject.isAgentPersonalAchievementAreaPopulated())
                agentPersonalAchievementArea.add(agentPersonalAchievementAreaCopyObject);
            else
                break;
        }
        agentPersonalBrokerDealerData = new FixedSizeArrayList<AgentPersonalBrokerDealerData>(10);
        for (int i=0; i<10; i++) {
            int start = 1974 + (i * 66);
            int end = start + 66;
            AgentPersonalBrokerDealerDataCopyObject agentPersonalBrokerDealerDataCopyObject = new AgentPersonalBrokerDealerDataCopyObject(userContext, getBytes(start, end));
            if (agentPersonalBrokerDealerDataCopyObject.isAgentPersonalBrokerDealerDataPopulated())
                agentPersonalBrokerDealerData.add(agentPersonalBrokerDealerDataCopyObject);
            else
                break;
        }
        agentPersonalClientCentricData = new FixedSizeArrayList<AgentPersonalClientCentricData>(50);
        for (int i=0; i<50; i++) {
            int start = 2634 + (i * 52);
            int end = start + 52;
            AgentPersonalClientCentricDataCopyObject agentPersonalClientCentricDataCopyObject = new AgentPersonalClientCentricDataCopyObject(userContext, getBytes(start, end));
            if (agentPersonalClientCentricDataCopyObject.isAgentPersonalClientCentricDataPopulated())
                agentPersonalClientCentricData.add(agentPersonalClientCentricDataCopyObject);
            else
                break;
        }
        agentPersonalAllocationArea = new FixedSizeArrayList<AgentPersonalAllocationArea>(10);
        for (int i=0; i<10; i++) {
            int start = 5419 + (i * 88);
            int end = start + 88;
            AgentPersonalAllocationAreaCopyObject agentPersonalAllocationAreaCopyObject = new AgentPersonalAllocationAreaCopyObject(userContext, getBytes(start, end));
            if (agentPersonalAllocationAreaCopyObject.isAgentPersonalAllocationAreaPopulated())
                agentPersonalAllocationArea.add(agentPersonalAllocationAreaCopyObject);
            else
                break;
        }
        agentPersonalAgentPlan = new FixedSizeArrayList<AgentPersonalAgentPlan>(100);
        for (int i=0; i<100; i++) {
            int start = 6370 + (i * 28);
            int end = start + 28;
            AgentPersonalAgentPlanCopyObject agentPersonalAgentPlanCopyObject = new AgentPersonalAgentPlanCopyObject(userContext, getBytes(start, end));
            if (agentPersonalAgentPlanCopyObject.isAgentPersonalAgentPlanPopulated())
                agentPersonalAgentPlan.add(agentPersonalAgentPlanCopyObject);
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
		return "CXGUOAP1";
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
        replaceBytes(724, 756, agentPersonalDeferredCommissionAreaCopyObject.toBytes());
        replaceBytes(756, 790, agentPersonalSalaryAllowanceAreaCopyObject.toBytes());
        for (int i=0; i<agentPersonalMiscellaneousDeductions.size(); i++) {
            int start = 790 + (i * 55);
            int end = start + 55;
            replaceBytes(start, end, ((AgentPersonalMiscellaneousDeductionsCopyObject)agentPersonalMiscellaneousDeductions.get(i)).toBytes());
        }
        
        AgentPersonalMiscellaneousDeductionsCopyObject agentPersonalMiscellaneousDeductionsCopyObject = new AgentPersonalMiscellaneousDeductionsCopyObject();
        for (int i=agentPersonalMiscellaneousDeductions.size(); i<10; i++) {
            int start = 790 + (i * 55);
            int end = start + 55;
            replaceBytes(start, end, agentPersonalMiscellaneousDeductionsCopyObject.toBytes());
        }
        for (int i=0; i<agentPersonalPayInformation.size(); i++) {
            int start = 1348 + (i * 42);
            int end = start + 42;
            replaceBytes(start, end, ((AgentPersonalPayInformationCopyObject)agentPersonalPayInformation.get(i)).toBytes());
        }
        
        AgentPersonalPayInformationCopyObject agentPersonalPayInformationCopyObject = new AgentPersonalPayInformationCopyObject();
        for (int i=agentPersonalPayInformation.size(); i<5; i++) {
            int start = 1348 + (i * 42);
            int end = start + 42;
            replaceBytes(start, end, agentPersonalPayInformationCopyObject.toBytes());
        }
        for (int i=0; i<agentPersonalAchievementArea.size(); i++) {
            int start = 1637 + (i * 10);
            int end = start + 10;
            replaceBytes(start, end, ((AgentPersonalAchievementAreaCopyObject)agentPersonalAchievementArea.get(i)).toBytes());
        }
        
        AgentPersonalAchievementAreaCopyObject agentPersonalAchievementAreaCopyObject = new AgentPersonalAchievementAreaCopyObject();
        for (int i=agentPersonalAchievementArea.size(); i<15; i++) {
            int start = 1637 + (i * 10);
            int end = start + 10;
            replaceBytes(start, end, agentPersonalAchievementAreaCopyObject.toBytes());
        }
        for (int i=0; i<agentPersonalBrokerDealerData.size(); i++) {
            int start = 1974 + (i * 66);
            int end = start + 66;
            replaceBytes(start, end, ((AgentPersonalBrokerDealerDataCopyObject)agentPersonalBrokerDealerData.get(i)).toBytes());
        }
        
        AgentPersonalBrokerDealerDataCopyObject agentPersonalBrokerDealerDataCopyObject = new AgentPersonalBrokerDealerDataCopyObject();
        for (int i=agentPersonalBrokerDealerData.size(); i<10; i++) {
            int start = 1974 + (i * 66);
            int end = start + 66;
            replaceBytes(start, end, agentPersonalBrokerDealerDataCopyObject.toBytes());
        }
        for (int i=0; i<agentPersonalClientCentricData.size(); i++) {
            int start = 2634 + (i * 52);
            int end = start + 52;
            replaceBytes(start, end, ((AgentPersonalClientCentricDataCopyObject)agentPersonalClientCentricData.get(i)).toBytes());
        }
        
        AgentPersonalClientCentricDataCopyObject agentPersonalClientCentricDataCopyObject = new AgentPersonalClientCentricDataCopyObject();
        for (int i=agentPersonalClientCentricData.size(); i<50; i++) {
            int start = 2634 + (i * 52);
            int end = start + 52;
            replaceBytes(start, end, agentPersonalClientCentricDataCopyObject.toBytes());
        }
        for (int i=0; i<agentPersonalAllocationArea.size(); i++) {
            int start = 5419 + (i * 88);
            int end = start + 88;
            replaceBytes(start, end, ((AgentPersonalAllocationAreaCopyObject)agentPersonalAllocationArea.get(i)).toBytes());
        }
        
        AgentPersonalAllocationAreaCopyObject agentPersonalAllocationAreaCopyObject = new AgentPersonalAllocationAreaCopyObject();
        for (int i=agentPersonalAllocationArea.size(); i<10; i++) {
            int start = 5419 + (i * 88);
            int end = start + 88;
            replaceBytes(start, end, agentPersonalAllocationAreaCopyObject.toBytes());
        }
        for (int i=0; i<agentPersonalAgentPlan.size(); i++) {
            int start = 6370 + (i * 28);
            int end = start + 28;
            replaceBytes(start, end, ((AgentPersonalAgentPlanCopyObject)agentPersonalAgentPlan.get(i)).toBytes());
        }
        
        AgentPersonalAgentPlanCopyObject agentPersonalAgentPlanCopyObject = new AgentPersonalAgentPlanCopyObject();
        for (int i=agentPersonalAgentPlan.size(); i<100; i++) {
            int start = 6370 + (i * 28);
            int end = start + 28;
            replaceBytes(start, end, agentPersonalAgentPlanCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of masterAgentId.
	 * @return the value of masterAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMasterAgentId
     */
    public String getMasterAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(0, 10)).trim();
    }
    	
    /**
     * Set the value of masterAgentId.
	 * @param value the new value of masterAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMasterAgentId
     */
    public void setMasterAgentId(String value)
        throws CopyObjectException
    {
        validateString("masterAgentId", 10, value);
        replaceBytes(0, 10, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of masterCompanyCode.
	 * @return the value of masterCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMasterCompanyCode
     */
    public String getMasterCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(10, 13)).trim();
    }
    	
    /**
     * Set the value of masterCompanyCode.
	 * @param value the new value of masterCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMasterCompanyCode
     */
    public void setMasterCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("masterCompanyCode", 3, value);
        replaceBytes(10, 13, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of personalCompanyCode.
	 * @return the value of personalCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPersonalCompanyCode
     */
    public String getPersonalCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(13, 16)).trim();
    }
    	
    /**
     * Set the value of personalCompanyCode.
	 * @param value the new value of personalCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPersonalCompanyCode
     */
    public void setPersonalCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("personalCompanyCode", 3, value);
        replaceBytes(13, 16, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of personalAgentId.
	 * @return the value of personalAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPersonalAgentId
     */
    public String getPersonalAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(16, 26)).trim();
    }
    	
    /**
     * Set the value of personalAgentId.
	 * @param value the new value of personalAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPersonalAgentId
     */
    public void setPersonalAgentId(String value)
        throws CopyObjectException
    {
        validateString("personalAgentId", 10, value);
        replaceBytes(16, 26, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(26, 29)).trim();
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
        replaceBytes(26, 29, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(29, 39)).trim();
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
        replaceBytes(29, 39, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of templateId.
	 * @return the value of templateId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTemplateId
     */
    public String getTemplateId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(39, 49)).trim();
    }
    	
    /**
     * Set the value of templateId.
	 * @param value the new value of templateId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTemplateId
     */
    public void setTemplateId(String value)
        throws CopyObjectException
    {
        validateString("templateId", 10, value);
        replaceBytes(39, 49, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(49, 57);
    }
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("effectiveDate", 49, 57, value);
    }
    
    /**
     * Get the value of terminationDate.
	 * @return the value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationDate
     */
    public Date getTerminationDate()
    {
        return getDate(57, 65);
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
        setDate("terminationDate", 57, 65, value);
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(65, 73)).trim();
    }
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChangeOperator", 8, value);
        replaceBytes(65, 73, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(73, 81);
    }
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value)
        throws CopyObjectException
    {
        setDate("lastChangeDate", 73, 81, value);
    }
    
    /**
     * Get the value of lastStatusChangeDate.
	 * @return the value of lastStatusChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastStatusChangeDate
     */
    public Date getLastStatusChangeDate()
    {
        return getDate(81, 89);
    }
    	
    /**
     * Set the value of lastStatusChangeDate.
	 * @param value the new value of lastStatusChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastStatusChangeDate
     */
    public void setLastStatusChangeDate(Date value)
        throws CopyObjectException
    {
        setDate("lastStatusChangeDate", 81, 89, value);
    }
    
    /**
     * Get the value of inactiveBeginDate.
	 * @return the value of inactiveBeginDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInactiveBeginDate
     */
    public Date getInactiveBeginDate()
    {
        return getDate(89, 97);
    }
    	
    /**
     * Set the value of inactiveBeginDate.
	 * @param value the new value of inactiveBeginDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInactiveBeginDate
     */
    public void setInactiveBeginDate(Date value)
        throws CopyObjectException
    {
        setDate("inactiveBeginDate", 89, 97, value);
    }
    
    /**
     * Get the value of inactiveEndDate.
	 * @return the value of inactiveEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInactiveEndDate
     */
    public Date getInactiveEndDate()
    {
        return getDate(97, 105);
    }
    	
    /**
     * Set the value of inactiveEndDate.
	 * @param value the new value of inactiveEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInactiveEndDate
     */
    public void setInactiveEndDate(Date value)
        throws CopyObjectException
    {
        setDate("inactiveEndDate", 97, 105, value);
    }
    
    /**
     * Get the value of agentStatus.
	 * @return the value of agentStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentStatus
     */
    public String getAgentStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(105, 106)).trim();
    }
    	
    /**
     * Set the value of agentStatus.
	 * @param value the new value of agentStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentStatus
     */
    public void setAgentStatus(String value)
        throws CopyObjectException
    {
        validateString("agentStatus", 1, value);
        replaceBytes(105, 106, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of taxNumber.
	 * @return the value of taxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxNumber
     */
    public String getTaxNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(106, 121)).trim();
    }
    	
    /**
     * Set the value of taxNumber.
	 * @param value the new value of taxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxNumber
     */
    public void setTaxNumber(String value)
        throws CopyObjectException
    {
        validateString("taxNumber", 15, value);
        replaceBytes(106, 121, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of taxSuffix.
	 * @return the value of taxSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxSuffix
     */
    public String getTaxSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(121, 122)).trim();
    }
    	
    /**
     * Set the value of taxSuffix.
	 * @param value the new value of taxSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxSuffix
     */
    public void setTaxSuffix(String value)
        throws CopyObjectException
    {
        validateString("taxSuffix", 1, value);
        replaceBytes(121, 122, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payeeInd.
	 * @return the value of payeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayeeInd
     */
    public String getPayeeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(122, 123)).trim();
    }
    	
    /**
     * Set the value of payeeInd.
	 * @param value the new value of payeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayeeInd
     */
    public void setPayeeInd(String value)
        throws CopyObjectException
    {
        validateString("payeeInd", 1, value);
        replaceBytes(122, 123, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of inactiveReasonCode.
	 * @return the value of inactiveReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInactiveReasonCode
     */
    public String getInactiveReasonCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(123, 125)).trim();
    }
    	
    /**
     * Set the value of inactiveReasonCode.
	 * @param value the new value of inactiveReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInactiveReasonCode
     */
    public void setInactiveReasonCode(String value)
        throws CopyObjectException
    {
        validateString("inactiveReasonCode", 2, value);
        replaceBytes(123, 125, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of terminationReasonCode.
	 * @return the value of terminationReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationReasonCode
     */
    public String getTerminationReasonCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(125, 127)).trim();
    }
    	
    /**
     * Set the value of terminationReasonCode.
	 * @param value the new value of terminationReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminationReasonCode
     */
    public void setTerminationReasonCode(String value)
        throws CopyObjectException
    {
        validateString("terminationReasonCode", 2, value);
        replaceBytes(125, 127, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of holdCode.
	 * @return the value of holdCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHoldCode
     */
    public String getHoldCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(127, 128)).trim();
    }
    	
    /**
     * Set the value of holdCode.
	 * @param value the new value of holdCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHoldCode
     */
    public void setHoldCode(String value)
        throws CopyObjectException
    {
        validateString("holdCode", 1, value);
        replaceBytes(127, 128, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of holdEffectiveDate.
	 * @return the value of holdEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHoldEffectiveDate
     */
    public Date getHoldEffectiveDate()
    {
        return getDate(128, 136);
    }
    	
    /**
     * Set the value of holdEffectiveDate.
	 * @param value the new value of holdEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHoldEffectiveDate
     */
    public void setHoldEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("holdEffectiveDate", 128, 136, value);
    }
    
    /**
     * Get the value of lastName.
	 * @return the value of lastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastName
     */
    public String getLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(136, 171)).trim();
    }
    	
    /**
     * Set the value of lastName.
	 * @param value the new value of lastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastName
     */
    public void setLastName(String value)
        throws CopyObjectException
    {
        validateString("lastName", 35, value);
        replaceBytes(136, 171, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of firstName.
	 * @return the value of firstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFirstName
     */
    public String getFirstName()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(171, 196)).trim();
    }
    	
    /**
     * Set the value of firstName.
	 * @param value the new value of firstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFirstName
     */
    public void setFirstName(String value)
        throws CopyObjectException
    {
        validateString("firstName", 25, value);
        replaceBytes(171, 196, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of namePrefix.
	 * @return the value of namePrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNamePrefix
     */
    public String getNamePrefix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(196, 206)).trim();
    }
    	
    /**
     * Set the value of namePrefix.
	 * @param value the new value of namePrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNamePrefix
     */
    public void setNamePrefix(String value)
        throws CopyObjectException
    {
        validateString("namePrefix", 10, value);
        replaceBytes(196, 206, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of nameSuffix.
	 * @return the value of nameSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNameSuffix
     */
    public String getNameSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(206, 216)).trim();
    }
    	
    /**
     * Set the value of nameSuffix.
	 * @param value the new value of nameSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNameSuffix
     */
    public void setNameSuffix(String value)
        throws CopyObjectException
    {
        validateString("nameSuffix", 10, value);
        replaceBytes(206, 216, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of middleName.
	 * @return the value of middleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMiddleName
     */
    public String getMiddleName()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(216, 241)).trim();
    }
    	
    /**
     * Set the value of middleName.
	 * @param value the new value of middleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMiddleName
     */
    public void setMiddleName(String value)
        throws CopyObjectException
    {
        validateString("middleName", 25, value);
        replaceBytes(216, 241, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of compName.
	 * @return the value of compName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompName
     */
    public String getCompName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(241, 276)).trim();
    }
    	
    /**
     * Set the value of compName.
	 * @param value the new value of compName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompName
     */
    public void setCompName(String value)
        throws CopyObjectException
    {
        validateString("compName", 35, value);
        replaceBytes(241, 276, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine1.
	 * @return the value of addressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine1
     */
    public String getAddressLine1()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(276, 311)).trim();
    }
    	
    /**
     * Set the value of addressLine1.
	 * @param value the new value of addressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine1
     */
    public void setAddressLine1(String value)
        throws CopyObjectException
    {
        validateString("addressLine1", 35, value);
        replaceBytes(276, 311, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine2.
	 * @return the value of addressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine2
     */
    public String getAddressLine2()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(311, 346)).trim();
    }
    	
    /**
     * Set the value of addressLine2.
	 * @param value the new value of addressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine2
     */
    public void setAddressLine2(String value)
        throws CopyObjectException
    {
        validateString("addressLine2", 35, value);
        replaceBytes(311, 346, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine3.
	 * @return the value of addressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine3
     */
    public String getAddressLine3()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(346, 381)).trim();
    }
    	
    /**
     * Set the value of addressLine3.
	 * @param value the new value of addressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine3
     */
    public void setAddressLine3(String value)
        throws CopyObjectException
    {
        validateString("addressLine3", 35, value);
        replaceBytes(346, 381, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine4.
	 * @return the value of addressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine4
     */
    public String getAddressLine4()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(381, 416)).trim();
    }
    	
    /**
     * Set the value of addressLine4.
	 * @param value the new value of addressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine4
     */
    public void setAddressLine4(String value)
        throws CopyObjectException
    {
        validateString("addressLine4", 35, value);
        replaceBytes(381, 416, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine5.
	 * @return the value of addressLine5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine5
     */
    public String getAddressLine5()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(416, 451)).trim();
    }
    	
    /**
     * Set the value of addressLine5.
	 * @param value the new value of addressLine5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine5
     */
    public void setAddressLine5(String value)
        throws CopyObjectException
    {
        validateString("addressLine5", 35, value);
        replaceBytes(416, 451, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of cityCode.
	 * @return the value of cityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCityCode
     */
    public String getCityCode()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(416, 446)).trim();
    }
    	
    /**
     * Set the value of cityCode.
	 * @param value the new value of cityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCityCode
     */
    public void setCityCode(String value)
        throws CopyObjectException
    {
        validateString("cityCode", 30, value);
        replaceBytes(416, 446, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(446, 449)).trim();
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
        replaceBytes(446, 449, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of zipPostalCode.
	 * @return the value of zipPostalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipPostalCode
     */
    public String getZipPostalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(451, 466)).trim();
    }
    	
    /**
     * Set the value of zipPostalCode.
	 * @param value the new value of zipPostalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipPostalCode
     */
    public void setZipPostalCode(String value)
        throws CopyObjectException
    {
        validateString("zipPostalCode", 15, value);
        replaceBytes(451, 466, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of zipPrefix.
	 * @return the value of zipPrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipPrefix
     */
    public String getZipPrefix()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(451, 456)).trim();
    }
    	
    /**
     * Set the value of zipPrefix.
	 * @param value the new value of zipPrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipPrefix
     */
    public void setZipPrefix(String value)
        throws CopyObjectException
    {
        validateString("zipPrefix", 5, value);
        replaceBytes(451, 456, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of zipSuffix.
	 * @return the value of zipSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipSuffix
     */
    public String getZipSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(456, 460)).trim();
    }
    	
    /**
     * Set the value of zipSuffix.
	 * @param value the new value of zipSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipSuffix
     */
    public void setZipSuffix(String value)
        throws CopyObjectException
    {
        validateString("zipSuffix", 4, value);
        replaceBytes(456, 460, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of countryCode.
	 * @return the value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountryCode
     */
    public String getCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(466, 468)).trim();
    }
    	
    /**
     * Set the value of countryCode.
	 * @param value the new value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountryCode
     */
    public void setCountryCode(String value)
        throws CopyObjectException
    {
        validateString("countryCode", 2, value);
        replaceBytes(466, 468, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of sexCode.
	 * @return the value of sexCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSexCode
     */
    public String getSexCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(468, 469)).trim();
    }
    	
    /**
     * Set the value of sexCode.
	 * @param value the new value of sexCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSexCode
     */
    public void setSexCode(String value)
        throws CopyObjectException
    {
        validateString("sexCode", 1, value);
        replaceBytes(468, 469, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of birthDate.
	 * @return the value of birthDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBirthDate
     */
    public Date getBirthDate()
    {
        return getDate(469, 477);
    }
    	
    /**
     * Set the value of birthDate.
	 * @param value the new value of birthDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBirthDate
     */
    public void setBirthDate(Date value)
        throws CopyObjectException
    {
        setDate("birthDate", 469, 477, value);
    }
    
    /**
     * Get the value of mprPayNameCode.
	 * @return the value of mprPayNameCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMprPayNameCode
     */
    public String getMprPayNameCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(477, 478)).trim();
    }
    	
    /**
     * Set the value of mprPayNameCode.
	 * @param value the new value of mprPayNameCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMprPayNameCode
     */
    public void setMprPayNameCode(String value)
        throws CopyObjectException
    {
        validateString("mprPayNameCode", 1, value);
        replaceBytes(477, 478, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of corporateName.
	 * @return the value of corporateName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorporateName
     */
    public String getCorporateName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(507, 587)).trim();
    }
    	
    /**
     * Set the value of corporateName.
	 * @param value the new value of corporateName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorporateName
     */
    public void setCorporateName(String value)
        throws CopyObjectException
    {
        validateString("corporateName", 80, value);
        replaceBytes(507, 587, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of employeeInd.
	 * @return the value of employeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmployeeInd
     */
    public String getEmployeeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(587, 588)).trim();
    }
    	
    /**
     * Set the value of employeeInd.
	 * @param value the new value of employeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmployeeInd
     */
    public void setEmployeeInd(String value)
        throws CopyObjectException
    {
        validateString("employeeInd", 1, value);
        replaceBytes(587, 588, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agencyNumber.
	 * @return the value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyNumber
     */
    public String getAgencyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(588, 594)).trim();
    }
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("agencyNumber", 6, value);
        replaceBytes(588, 594, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of primDebitBalEffectDate.
	 * @return the value of primDebitBalEffectDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPrimDebitBalEffectDate
     */
    public Date getPrimDebitBalEffectDate()
    {
        return getDate(594, 602);
    }
    	
    /**
     * Set the value of primDebitBalEffectDate.
	 * @param value the new value of primDebitBalEffectDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPrimDebitBalEffectDate
     */
    public void setPrimDebitBalEffectDate(Date value)
        throws CopyObjectException
    {
        setDate("primDebitBalEffectDate", 594, 602, value);
    }
    
    /**
     * Get the value of advanceBalance.
	 * @return the value of advanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceBalance
     */
    public Double getAdvanceBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(602, 608)));
    }
    	
    /**
     * Set the value of advanceBalance.
	 * @param value the new value of advanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceBalance
     */
    public void setAdvanceBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("advanceBalance", 6, 2, value);
        replaceBytes(602, 608, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of advanceInterestRateCode.
	 * @return the value of advanceInterestRateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceInterestRateCode
     */
    public String getAdvanceInterestRateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(608, 610)).trim();
    }
    	
    /**
     * Set the value of advanceInterestRateCode.
	 * @param value the new value of advanceInterestRateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceInterestRateCode
     */
    public void setAdvanceInterestRateCode(String value)
        throws CopyObjectException
    {
        validateString("advanceInterestRateCode", 2, value);
        replaceBytes(608, 610, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of advanceInterestCalcDate.
	 * @return the value of advanceInterestCalcDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceInterestCalcDate
     */
    public Date getAdvanceInterestCalcDate()
    {
        return getDate(610, 618);
    }
    	
    /**
     * Set the value of advanceInterestCalcDate.
	 * @param value the new value of advanceInterestCalcDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceInterestCalcDate
     */
    public void setAdvanceInterestCalcDate(Date value)
        throws CopyObjectException
    {
        setDate("advanceInterestCalcDate", 610, 618, value);
    }
    
    /**
     * Get the value of pendingAdvanceBalance.
	 * @return the value of pendingAdvanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPendingAdvanceBalance
     */
    public Double getPendingAdvanceBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(618, 624)));
    }
    	
    /**
     * Set the value of pendingAdvanceBalance.
	 * @param value the new value of pendingAdvanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPendingAdvanceBalance
     */
    public void setPendingAdvanceBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("pendingAdvanceBalance", 6, 2, value);
        replaceBytes(618, 624, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of pendingAdvanceCredits.
	 * @return the value of pendingAdvanceCredits.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPendingAdvanceCredits
     */
    public Double getPendingAdvanceCredits()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(624, 630)));
    }
    	
    /**
     * Set the value of pendingAdvanceCredits.
	 * @param value the new value of pendingAdvanceCredits.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPendingAdvanceCredits
     */
    public void setPendingAdvanceCredits(Double value)
        throws CopyObjectException
    {
        validateDouble("pendingAdvanceCredits", 6, 2, value);
        replaceBytes(624, 630, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of maximumAdvanceBalance.
	 * @return the value of maximumAdvanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMaximumAdvanceBalance
     */
    public Double getMaximumAdvanceBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(630, 636)));
    }
    	
    /**
     * Set the value of maximumAdvanceBalance.
	 * @param value the new value of maximumAdvanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMaximumAdvanceBalance
     */
    public void setMaximumAdvanceBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("maximumAdvanceBalance", 6, 2, value);
        replaceBytes(630, 636, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of protectedCommissionLimit.
	 * @return the value of protectedCommissionLimit.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProtectedCommissionLimit
     */
    public Double getProtectedCommissionLimit()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(636, 642)));
    }
    	
    /**
     * Set the value of protectedCommissionLimit.
	 * @param value the new value of protectedCommissionLimit.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProtectedCommissionLimit
     */
    public void setProtectedCommissionLimit(Double value)
        throws CopyObjectException
    {
        validateDouble("protectedCommissionLimit", 6, 2, value);
        replaceBytes(636, 642, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of accountBalance1.
	 * @return the value of accountBalance1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountBalance1
     */
    public Double getAccountBalance1()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(642, 648)));
    }
    	
    /**
     * Set the value of accountBalance1.
	 * @param value the new value of accountBalance1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccountBalance1
     */
    public void setAccountBalance1(Double value)
        throws CopyObjectException
    {
        validateDouble("accountBalance1", 6, 2, value);
        replaceBytes(642, 648, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of secDebitBalEffectDate1.
	 * @return the value of secDebitBalEffectDate1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSecDebitBalEffectDate1
     */
    public Date getSecDebitBalEffectDate1()
    {
        return getDate(648, 656);
    }
    	
    /**
     * Set the value of secDebitBalEffectDate1.
	 * @param value the new value of secDebitBalEffectDate1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSecDebitBalEffectDate1
     */
    public void setSecDebitBalEffectDate1(Date value)
        throws CopyObjectException
    {
        setDate("secDebitBalEffectDate1", 648, 656, value);
    }
    
    /**
     * Get the value of payoffType1.
	 * @return the value of payoffType1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffType1
     */
    public String getPayoffType1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(656, 657)).trim();
    }
    	
    /**
     * Set the value of payoffType1.
	 * @param value the new value of payoffType1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffType1
     */
    public void setPayoffType1(String value)
        throws CopyObjectException
    {
        validateString("payoffType1", 1, value);
        replaceBytes(656, 657, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payoffRule1.
	 * @return the value of payoffRule1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffRule1
     */
    public String getPayoffRule1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(657, 658)).trim();
    }
    	
    /**
     * Set the value of payoffRule1.
	 * @param value the new value of payoffRule1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffRule1
     */
    public void setPayoffRule1(String value)
        throws CopyObjectException
    {
        validateString("payoffRule1", 1, value);
        replaceBytes(657, 658, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payoffDefinition1.
	 * @return the value of payoffDefinition1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffDefinition1
     */
    public String getPayoffDefinition1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(658, 659)).trim();
    }
    	
    /**
     * Set the value of payoffDefinition1.
	 * @param value the new value of payoffDefinition1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffDefinition1
     */
    public void setPayoffDefinition1(String value)
        throws CopyObjectException
    {
        validateString("payoffDefinition1", 1, value);
        replaceBytes(658, 659, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payoffAmtPct1.
	 * @return the value of payoffAmtPct1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffAmtPct1
     */
    public Double getPayoffAmtPct1()
    {
        return new Double(convertFromHost(Converter.SPACKED, 4, 2, getBytes(659, 663)));
    }
    	
    /**
     * Set the value of payoffAmtPct1.
	 * @param value the new value of payoffAmtPct1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffAmtPct1
     */
    public void setPayoffAmtPct1(Double value)
        throws CopyObjectException
    {
        validateDouble("payoffAmtPct1", 4, 2, value);
        replaceBytes(659, 663, convertToHost(Converter.SPACKED, 4, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of frequencyCode1.
	 * @return the value of frequencyCode1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFrequencyCode1
     */
    public String getFrequencyCode1()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(663, 665)).trim();
    }
    	
    /**
     * Set the value of frequencyCode1.
	 * @param value the new value of frequencyCode1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFrequencyCode1
     */
    public void setFrequencyCode1(String value)
        throws CopyObjectException
    {
        validateString("frequencyCode1", 2, value);
        replaceBytes(663, 665, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of nextPayoffDate1.
	 * @return the value of nextPayoffDate1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextPayoffDate1
     */
    public Date getNextPayoffDate1()
    {
        return getDate(665, 673);
    }
    	
    /**
     * Set the value of nextPayoffDate1.
	 * @param value the new value of nextPayoffDate1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextPayoffDate1
     */
    public void setNextPayoffDate1(Date value)
        throws CopyObjectException
    {
        setDate("nextPayoffDate1", 665, 673, value);
    }
    
    /**
     * Get the value of lastInterestCalcDate1.
	 * @return the value of lastInterestCalcDate1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastInterestCalcDate1
     */
    public Date getLastInterestCalcDate1()
    {
        return getDate(673, 681);
    }
    	
    /**
     * Set the value of lastInterestCalcDate1.
	 * @param value the new value of lastInterestCalcDate1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastInterestCalcDate1
     */
    public void setLastInterestCalcDate1(Date value)
        throws CopyObjectException
    {
        setDate("lastInterestCalcDate1", 673, 681, value);
    }
    
    /**
     * Get the value of interestRateCode1.
	 * @return the value of interestRateCode1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInterestRateCode1
     */
    public String getInterestRateCode1()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(681, 683)).trim();
    }
    	
    /**
     * Set the value of interestRateCode1.
	 * @param value the new value of interestRateCode1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInterestRateCode1
     */
    public void setInterestRateCode1(String value)
        throws CopyObjectException
    {
        validateString("interestRateCode1", 2, value);
        replaceBytes(681, 683, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of accountBalance2.
	 * @return the value of accountBalance2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountBalance2
     */
    public Double getAccountBalance2()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(683, 689)));
    }
    	
    /**
     * Set the value of accountBalance2.
	 * @param value the new value of accountBalance2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccountBalance2
     */
    public void setAccountBalance2(Double value)
        throws CopyObjectException
    {
        validateDouble("accountBalance2", 6, 2, value);
        replaceBytes(683, 689, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of secDebitBalEffectDate2.
	 * @return the value of secDebitBalEffectDate2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSecDebitBalEffectDate2
     */
    public Date getSecDebitBalEffectDate2()
    {
        return getDate(689, 697);
    }
    	
    /**
     * Set the value of secDebitBalEffectDate2.
	 * @param value the new value of secDebitBalEffectDate2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSecDebitBalEffectDate2
     */
    public void setSecDebitBalEffectDate2(Date value)
        throws CopyObjectException
    {
        setDate("secDebitBalEffectDate2", 689, 697, value);
    }
    
    /**
     * Get the value of payoffType2.
	 * @return the value of payoffType2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffType2
     */
    public String getPayoffType2()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(697, 698)).trim();
    }
    	
    /**
     * Set the value of payoffType2.
	 * @param value the new value of payoffType2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffType2
     */
    public void setPayoffType2(String value)
        throws CopyObjectException
    {
        validateString("payoffType2", 1, value);
        replaceBytes(697, 698, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payoffRule2.
	 * @return the value of payoffRule2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffRule2
     */
    public String getPayoffRule2()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(698, 699)).trim();
    }
    	
    /**
     * Set the value of payoffRule2.
	 * @param value the new value of payoffRule2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffRule2
     */
    public void setPayoffRule2(String value)
        throws CopyObjectException
    {
        validateString("payoffRule2", 1, value);
        replaceBytes(698, 699, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payoffDefinition2.
	 * @return the value of payoffDefinition2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffDefinition2
     */
    public String getPayoffDefinition2()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(699, 700)).trim();
    }
    	
    /**
     * Set the value of payoffDefinition2.
	 * @param value the new value of payoffDefinition2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffDefinition2
     */
    public void setPayoffDefinition2(String value)
        throws CopyObjectException
    {
        validateString("payoffDefinition2", 1, value);
        replaceBytes(699, 700, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payoffAmtPct2.
	 * @return the value of payoffAmtPct2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffAmtPct2
     */
    public Double getPayoffAmtPct2()
    {
        return new Double(convertFromHost(Converter.SPACKED, 4, 2, getBytes(700, 704)));
    }
    	
    /**
     * Set the value of payoffAmtPct2.
	 * @param value the new value of payoffAmtPct2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffAmtPct2
     */
    public void setPayoffAmtPct2(Double value)
        throws CopyObjectException
    {
        validateDouble("payoffAmtPct2", 4, 2, value);
        replaceBytes(700, 704, convertToHost(Converter.SPACKED, 4, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of frequencyCode2.
	 * @return the value of frequencyCode2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFrequencyCode2
     */
    public String getFrequencyCode2()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(704, 706)).trim();
    }
    	
    /**
     * Set the value of frequencyCode2.
	 * @param value the new value of frequencyCode2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFrequencyCode2
     */
    public void setFrequencyCode2(String value)
        throws CopyObjectException
    {
        validateString("frequencyCode2", 2, value);
        replaceBytes(704, 706, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of nextPayoffDate2.
	 * @return the value of nextPayoffDate2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextPayoffDate2
     */
    public Date getNextPayoffDate2()
    {
        return getDate(706, 714);
    }
    	
    /**
     * Set the value of nextPayoffDate2.
	 * @param value the new value of nextPayoffDate2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextPayoffDate2
     */
    public void setNextPayoffDate2(Date value)
        throws CopyObjectException
    {
        setDate("nextPayoffDate2", 706, 714, value);
    }
    
    /**
     * Get the value of lastInterestCalcDate2.
	 * @return the value of lastInterestCalcDate2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastInterestCalcDate2
     */
    public Date getLastInterestCalcDate2()
    {
        return getDate(714, 722);
    }
    	
    /**
     * Set the value of lastInterestCalcDate2.
	 * @param value the new value of lastInterestCalcDate2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastInterestCalcDate2
     */
    public void setLastInterestCalcDate2(Date value)
        throws CopyObjectException
    {
        setDate("lastInterestCalcDate2", 714, 722, value);
    }
    
    /**
     * Get the value of interestRateCode2.
	 * @return the value of interestRateCode2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInterestRateCode2
     */
    public String getInterestRateCode2()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(722, 724)).trim();
    }
    	
    /**
     * Set the value of interestRateCode2.
	 * @param value the new value of interestRateCode2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInterestRateCode2
     */
    public void setInterestRateCode2(String value)
        throws CopyObjectException
    {
        validateString("interestRateCode2", 2, value);
        replaceBytes(722, 724, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     *  Get Object to support AgentPersonalDeferredCommissionArea external group.
	 *  @return the Object to support AgentPersonalDeferredCommissionArea external group.
	 *  @see #setAgentPersonalDeferredCommissionArea
     */
    public AgentPersonalDeferredCommissionArea getAgentPersonalDeferredCommissionArea() {
        return agentPersonalDeferredCommissionAreaCopyObject;
    }
    
    /**
     *  Set Object to support AgentPersonalDeferredCommissionArea external group.
	 *  @param value The new value for the support object.
	 *  @see #getAgentPersonalDeferredCommissionArea
     */
    public void setAgentPersonalDeferredCommissionArea(AgentPersonalDeferredCommissionArea value) {
        agentPersonalDeferredCommissionAreaCopyObject = (AgentPersonalDeferredCommissionAreaCopyObject)value;
    }
    
    /**
     *  Get Object to support AgentPersonalSalaryAllowanceArea external group.
	 *  @return the Object to support AgentPersonalSalaryAllowanceArea external group.
	 *  @see #setAgentPersonalSalaryAllowanceArea
     */
    public AgentPersonalSalaryAllowanceArea getAgentPersonalSalaryAllowanceArea() {
        return agentPersonalSalaryAllowanceAreaCopyObject;
    }
    
    /**
     *  Set Object to support AgentPersonalSalaryAllowanceArea external group.
	 *  @param value The new value for the support object.
	 *  @see #getAgentPersonalSalaryAllowanceArea
     */
    public void setAgentPersonalSalaryAllowanceArea(AgentPersonalSalaryAllowanceArea value) {
        agentPersonalSalaryAllowanceAreaCopyObject = (AgentPersonalSalaryAllowanceAreaCopyObject)value;
    }
    
    /**
     * Get List supporting agentPersonalMiscellaneousDeductions occurs.
	 * @return the list supporting agentPersonalMiscellaneousDeductions occurs.
	 */
    public List<AgentPersonalMiscellaneousDeductions> getAgentPersonalMiscellaneousDeductions() {
        return agentPersonalMiscellaneousDeductions;
    }
    
    /**
     * Create an new instance of AgentPersonalMiscellaneousDeductionsCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentPersonalMiscellaneousDeductions createAgentPersonalMiscellaneousDeductions() 
        throws CopyObjectException
    {
        AgentPersonalMiscellaneousDeductionsCopyObject obj = new AgentPersonalMiscellaneousDeductionsCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentPersonalMiscellaneousDeductionsCopyObject from List supporting agentPersonalMiscellaneousDeductions occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentPersonalMiscellaneousDeductions(AgentPersonalMiscellaneousDeductions value) {
        return agentPersonalMiscellaneousDeductions.remove(value);
    }
    
    /**
     * Get the value of lastActivityDate.
	 * @return the value of lastActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastActivityDate
     */
    public Date getLastActivityDate()
    {
        return getDate(1340, 1348);
    }
    	
    /**
     * Set the value of lastActivityDate.
	 * @param value the new value of lastActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastActivityDate
     */
    public void setLastActivityDate(Date value)
        throws CopyObjectException
    {
        setDate("lastActivityDate", 1340, 1348, value);
    }
    
    /**
     * Get List supporting agentPersonalPayInformation occurs.
	 * @return the list supporting agentPersonalPayInformation occurs.
	 */
    public List<AgentPersonalPayInformation> getAgentPersonalPayInformation() {
        return agentPersonalPayInformation;
    }
    
    /**
     * Create an new instance of AgentPersonalPayInformationCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentPersonalPayInformation createAgentPersonalPayInformation() 
        throws CopyObjectException
    {
        AgentPersonalPayInformationCopyObject obj = new AgentPersonalPayInformationCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentPersonalPayInformationCopyObject from List supporting agentPersonalPayInformation occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentPersonalPayInformation(AgentPersonalPayInformation value) {
        return agentPersonalPayInformation.remove(value);
    }
    
    /**
     * Get the value of transitRoutingNumber.
	 * @return the value of transitRoutingNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTransitRoutingNumber
     */
    public String getTransitRoutingNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 9, 0, getBytes(1558, 1567)).trim();
    }
    	
    /**
     * Set the value of transitRoutingNumber.
	 * @param value the new value of transitRoutingNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTransitRoutingNumber
     */
    public void setTransitRoutingNumber(String value)
        throws CopyObjectException
    {
        validateString("transitRoutingNumber", 9, value);
        replaceBytes(1558, 1567, convertToHost(Converter.ALPHANUM, 9, 0, value));
    }
    
    /**
     * Get the value of accountNumber.
	 * @return the value of accountNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountNumber
     */
    public String getAccountNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 68, 0, getBytes(1567, 1635)).trim();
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
        validateString("accountNumber", 68, value);
        replaceBytes(1567, 1635, convertToHost(Converter.ALPHANUM, 68, 0, value));
    }
    
    /**
     * Get the value of payNameCode.
	 * @return the value of payNameCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayNameCode
     */
    public String getPayNameCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1635, 1636)).trim();
    }
    	
    /**
     * Set the value of payNameCode.
	 * @param value the new value of payNameCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayNameCode
     */
    public void setPayNameCode(String value)
        throws CopyObjectException
    {
        validateString("payNameCode", 1, value);
        replaceBytes(1635, 1636, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payAddrCode.
	 * @return the value of payAddrCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayAddrCode
     */
    public String getPayAddrCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1636, 1637)).trim();
    }
    	
    /**
     * Set the value of payAddrCode.
	 * @param value the new value of payAddrCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayAddrCode
     */
    public void setPayAddrCode(String value)
        throws CopyObjectException
    {
        validateString("payAddrCode", 1, value);
        replaceBytes(1636, 1637, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get List supporting agentPersonalAchievementArea occurs.
	 * @return the list supporting agentPersonalAchievementArea occurs.
	 */
    public List<AgentPersonalAchievementArea> getAgentPersonalAchievementArea() {
        return agentPersonalAchievementArea;
    }
    
    /**
     * Create an new instance of AgentPersonalAchievementAreaCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentPersonalAchievementArea createAgentPersonalAchievementArea() 
        throws CopyObjectException
    {
        AgentPersonalAchievementAreaCopyObject obj = new AgentPersonalAchievementAreaCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentPersonalAchievementAreaCopyObject from List supporting agentPersonalAchievementArea occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentPersonalAchievementArea(AgentPersonalAchievementArea value) {
        return agentPersonalAchievementArea.remove(value);
    }
    
    /**
     * Get the value of userArea1.
	 * @return the value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1
     */
    public String getUserArea1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(1787, 1847)).trim();
    }
    	
    /**
     * Set the value of userArea1.
	 * @param value the new value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea1
     */
    public void setUserArea1(String value)
        throws CopyObjectException
    {
        validateString("userArea1", 60, value);
        replaceBytes(1787, 1847, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of userArea2.
	 * @return the value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea2
     */
    public String getUserArea2()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(1847, 1907)).trim();
    }
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value)
        throws CopyObjectException
    {
        validateString("userArea2", 60, value);
        replaceBytes(1847, 1907, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of corpTaxNumber.
	 * @return the value of corpTaxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorpTaxNumber
     */
    public String getCorpTaxNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(1907, 1922)).trim();
    }
    	
    /**
     * Set the value of corpTaxNumber.
	 * @param value the new value of corpTaxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorpTaxNumber
     */
    public void setCorpTaxNumber(String value)
        throws CopyObjectException
    {
        validateString("corpTaxNumber", 15, value);
        replaceBytes(1907, 1922, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of corpTaxSuffix.
	 * @return the value of corpTaxSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorpTaxSuffix
     */
    public String getCorpTaxSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1922, 1923)).trim();
    }
    	
    /**
     * Set the value of corpTaxSuffix.
	 * @param value the new value of corpTaxSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorpTaxSuffix
     */
    public void setCorpTaxSuffix(String value)
        throws CopyObjectException
    {
        validateString("corpTaxSuffix", 1, value);
        replaceBytes(1922, 1923, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of pendPrimAcctAdjustments.
	 * @return the value of pendPrimAcctAdjustments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPendPrimAcctAdjustments
     */
    public Double getPendPrimAcctAdjustments()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(1923, 1929)));
    }
    	
    /**
     * Set the value of pendPrimAcctAdjustments.
	 * @param value the new value of pendPrimAcctAdjustments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPendPrimAcctAdjustments
     */
    public void setPendPrimAcctAdjustments(Double value)
        throws CopyObjectException
    {
        validateDouble("pendPrimAcctAdjustments", 6, 2, value);
        replaceBytes(1923, 1929, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of netCommissionInd.
	 * @return the value of netCommissionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNetCommissionInd
     */
    public String getNetCommissionInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1929, 1930)).trim();
    }
    	
    /**
     * Set the value of netCommissionInd.
	 * @param value the new value of netCommissionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNetCommissionInd
     */
    public void setNetCommissionInd(String value)
        throws CopyObjectException
    {
        validateString("netCommissionInd", 1, value);
        replaceBytes(1929, 1930, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of netCommEligibilityDate.
	 * @return the value of netCommEligibilityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNetCommEligibilityDate
     */
    public Date getNetCommEligibilityDate()
    {
        return getDate(1930, 1938);
    }
    	
    /**
     * Set the value of netCommEligibilityDate.
	 * @param value the new value of netCommEligibilityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNetCommEligibilityDate
     */
    public void setNetCommEligibilityDate(Date value)
        throws CopyObjectException
    {
        setDate("netCommEligibilityDate", 1930, 1938, value);
    }
    
    /**
     * Get the value of retainedCommBalance.
	 * @return the value of retainedCommBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRetainedCommBalance
     */
    public Double getRetainedCommBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(1938, 1944)));
    }
    	
    /**
     * Set the value of retainedCommBalance.
	 * @param value the new value of retainedCommBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRetainedCommBalance
     */
    public void setRetainedCommBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("retainedCommBalance", 6, 2, value);
        replaceBytes(1938, 1944, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of minCheckOverride.
	 * @return the value of minCheckOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMinCheckOverride
     */
    public Double getMinCheckOverride()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(1944, 1950)));
    }
    	
    /**
     * Set the value of minCheckOverride.
	 * @param value the new value of minCheckOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMinCheckOverride
     */
    public void setMinCheckOverride(Double value)
        throws CopyObjectException
    {
        validateDouble("minCheckOverride", 6, 2, value);
        replaceBytes(1944, 1950, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of minCheckOverrideInd.
	 * @return the value of minCheckOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMinCheckOverrideInd
     */
    public String getMinCheckOverrideInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1950, 1951)).trim();
    }
    	
    /**
     * Set the value of minCheckOverrideInd.
	 * @param value the new value of minCheckOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMinCheckOverrideInd
     */
    public void setMinCheckOverrideInd(String value)
        throws CopyObjectException
    {
        validateString("minCheckOverrideInd", 1, value);
        replaceBytes(1950, 1951, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nextFileCode.
	 * @return the value of nextFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextFileCode
     */
    public Long getNextFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 5, 0, getBytes(1951, 1956)));
    }
    	
    /**
     * Set the value of nextFileCode.
	 * @param value the new value of nextFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextFileCode
     */
    public void setNextFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("nextFileCode", 5, 0, value);
        replaceBytes(1951, 1956, convertToHost(Converter.SPACKED, 5, 0, value.toString()));
    }
    
    /**
     * Get the value of regionCode.
	 * @return the value of regionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRegionCode
     */
    public String getRegionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(1956, 1958)).trim();
    }
    	
    /**
     * Set the value of regionCode.
	 * @param value the new value of regionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRegionCode
     */
    public void setRegionCode(String value)
        throws CopyObjectException
    {
        validateString("regionCode", 2, value);
        replaceBytes(1956, 1958, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of ssnVerifyInd.
	 * @return the value of ssnVerifyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSsnVerifyInd
     */
    public String getSsnVerifyInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1958, 1959)).trim();
    }
    	
    /**
     * Set the value of ssnVerifyInd.
	 * @param value the new value of ssnVerifyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSsnVerifyInd
     */
    public void setSsnVerifyInd(String value)
        throws CopyObjectException
    {
        validateString("ssnVerifyInd", 1, value);
        replaceBytes(1958, 1959, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of termAlert.
	 * @return the value of termAlert.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTermAlert
     */
    public String getTermAlert()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1959, 1960)).trim();
    }
    	
    /**
     * Set the value of termAlert.
	 * @param value the new value of termAlert.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTermAlert
     */
    public void setTermAlert(String value)
        throws CopyObjectException
    {
        validateString("termAlert", 1, value);
        replaceBytes(1959, 1960, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agentAprCount.
	 * @return the value of agentAprCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAprCount
     */
    public Long getAgentAprCount()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(1960, 1963)));
    }
    	
    /**
     * Set the value of agentAprCount.
	 * @param value the new value of agentAprCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAprCount
     */
    public void setAgentAprCount(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("agentAprCount", 3, 0, value);
        replaceBytes(1960, 1963, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of agentType.
	 * @return the value of agentType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentType
     */
    public String getAgentType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1963, 1964)).trim();
    }
    	
    /**
     * Set the value of agentType.
	 * @param value the new value of agentType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentType
     */
    public void setAgentType(String value)
        throws CopyObjectException
    {
        validateString("agentType", 1, value);
        replaceBytes(1963, 1964, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of overCtrNumber.
	 * @return the value of overCtrNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverCtrNumber
     */
    public String getOverCtrNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1964, 1974)).trim();
    }
    	
    /**
     * Set the value of overCtrNumber.
	 * @param value the new value of overCtrNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOverCtrNumber
     */
    public void setOverCtrNumber(String value)
        throws CopyObjectException
    {
        validateString("overCtrNumber", 10, value);
        replaceBytes(1964, 1974, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get List supporting agentPersonalBrokerDealerData occurs.
	 * @return the list supporting agentPersonalBrokerDealerData occurs.
	 */
    public List<AgentPersonalBrokerDealerData> getAgentPersonalBrokerDealerData() {
        return agentPersonalBrokerDealerData;
    }
    
    /**
     * Create an new instance of AgentPersonalBrokerDealerDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentPersonalBrokerDealerData createAgentPersonalBrokerDealerData() 
        throws CopyObjectException
    {
        AgentPersonalBrokerDealerDataCopyObject obj = new AgentPersonalBrokerDealerDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentPersonalBrokerDealerDataCopyObject from List supporting agentPersonalBrokerDealerData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentPersonalBrokerDealerData(AgentPersonalBrokerDealerData value) {
        return agentPersonalBrokerDealerData.remove(value);
    }
    
    /**
     * Get List supporting agentPersonalClientCentricData occurs.
	 * @return the list supporting agentPersonalClientCentricData occurs.
	 */
    public List<AgentPersonalClientCentricData> getAgentPersonalClientCentricData() {
        return agentPersonalClientCentricData;
    }
    
    /**
     * Create an new instance of AgentPersonalClientCentricDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentPersonalClientCentricData createAgentPersonalClientCentricData() 
        throws CopyObjectException
    {
        AgentPersonalClientCentricDataCopyObject obj = new AgentPersonalClientCentricDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentPersonalClientCentricDataCopyObject from List supporting agentPersonalClientCentricData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentPersonalClientCentricData(AgentPersonalClientCentricData value) {
        return agentPersonalClientCentricData.remove(value);
    }
    
    /**
     * Get the value of prefProdEffDate.
	 * @return the value of prefProdEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPrefProdEffDate
     */
    public Date getPrefProdEffDate()
    {
        return getDate(5234, 5242);
    }
    	
    /**
     * Set the value of prefProdEffDate.
	 * @param value the new value of prefProdEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPrefProdEffDate
     */
    public void setPrefProdEffDate(Date value)
        throws CopyObjectException
    {
        setDate("prefProdEffDate", 5234, 5242, value);
    }
    
    /**
     * Get the value of prefProdInd.
	 * @return the value of prefProdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPrefProdInd
     */
    public String getPrefProdInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(5242, 5243)).trim();
    }
    	
    /**
     * Set the value of prefProdInd.
	 * @param value the new value of prefProdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPrefProdInd
     */
    public void setPrefProdInd(String value)
        throws CopyObjectException
    {
        validateString("prefProdInd", 1, value);
        replaceBytes(5242, 5243, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(5243, 5269)).trim();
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
        replaceBytes(5243, 5269, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of crdNumber.
	 * @return the value of crdNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCrdNumber
     */
    public String getCrdNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 9, 0, getBytes(5269, 5278)).trim();
    }
    	
    /**
     * Set the value of crdNumber.
	 * @param value the new value of crdNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCrdNumber
     */
    public void setCrdNumber(String value)
        throws CopyObjectException
    {
        validateString("crdNumber", 9, value);
        replaceBytes(5269, 5278, convertToHost(Converter.ALPHANUM, 9, 0, value));
    }
    
    /**
     * Get the value of nasdLastVerDate.
	 * @return the value of nasdLastVerDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNasdLastVerDate
     */
    public Date getNasdLastVerDate()
    {
        return getDate(5278, 5286);
    }
    	
    /**
     * Set the value of nasdLastVerDate.
	 * @param value the new value of nasdLastVerDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNasdLastVerDate
     */
    public void setNasdLastVerDate(Date value)
        throws CopyObjectException
    {
        setDate("nasdLastVerDate", 5278, 5286, value);
    }
    
    /**
     * Get the value of fieldLocation.
	 * @return the value of fieldLocation.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFieldLocation
     */
    public String getFieldLocation()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(5286, 5291)).trim();
    }
    	
    /**
     * Set the value of fieldLocation.
	 * @param value the new value of fieldLocation.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFieldLocation
     */
    public void setFieldLocation(String value)
        throws CopyObjectException
    {
        validateString("fieldLocation", 5, value);
        replaceBytes(5286, 5291, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of templateInd.
	 * @return the value of templateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTemplateInd
     */
    public String getTemplateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(5291, 5292)).trim();
    }
    	
    /**
     * Set the value of templateInd.
	 * @param value the new value of templateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTemplateInd
     */
    public void setTemplateInd(String value)
        throws CopyObjectException
    {
        validateString("templateInd", 1, value);
        replaceBytes(5291, 5292, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of maxPolAdvAmt.
	 * @return the value of maxPolAdvAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMaxPolAdvAmt
     */
    public Double getMaxPolAdvAmt()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(5292, 5298)));
    }
    	
    /**
     * Set the value of maxPolAdvAmt.
	 * @param value the new value of maxPolAdvAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMaxPolAdvAmt
     */
    public void setMaxPolAdvAmt(Double value)
        throws CopyObjectException
    {
        validateDouble("maxPolAdvAmt", 6, 2, value);
        replaceBytes(5292, 5298, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of distributionTblTermInd.
	 * @return the value of distributionTblTermInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistributionTblTermInd
     */
    public String getDistributionTblTermInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(5298, 5299)).trim();
    }
    	
    /**
     * Set the value of distributionTblTermInd.
	 * @param value the new value of distributionTblTermInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistributionTblTermInd
     */
    public void setDistributionTblTermInd(String value)
        throws CopyObjectException
    {
        validateString("distributionTblTermInd", 1, value);
        replaceBytes(5298, 5299, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of serviceDate.
	 * @return the value of serviceDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServiceDate
     */
    public Date getServiceDate()
    {
        return getDate(5299, 5307);
    }
    	
    /**
     * Set the value of serviceDate.
	 * @param value the new value of serviceDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServiceDate
     */
    public void setServiceDate(Date value)
        throws CopyObjectException
    {
        setDate("serviceDate", 5299, 5307, value);
    }
    
    /**
     * Get the value of eoPolicyNumber.
	 * @return the value of eoPolicyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEoPolicyNumber
     */
    public String getEoPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(5307, 5322)).trim();
    }
    	
    /**
     * Set the value of eoPolicyNumber.
	 * @param value the new value of eoPolicyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEoPolicyNumber
     */
    public void setEoPolicyNumber(String value)
        throws CopyObjectException
    {
        validateString("eoPolicyNumber", 15, value);
        replaceBytes(5307, 5322, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of eoEffectiveDate.
	 * @return the value of eoEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEoEffectiveDate
     */
    public Date getEoEffectiveDate()
    {
        return getDate(5322, 5330);
    }
    	
    /**
     * Set the value of eoEffectiveDate.
	 * @param value the new value of eoEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEoEffectiveDate
     */
    public void setEoEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("eoEffectiveDate", 5322, 5330, value);
    }
    
    /**
     * Get the value of eoEndDate.
	 * @return the value of eoEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEoEndDate
     */
    public Date getEoEndDate()
    {
        return getDate(5330, 5338);
    }
    	
    /**
     * Set the value of eoEndDate.
	 * @param value the new value of eoEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEoEndDate
     */
    public void setEoEndDate(Date value)
        throws CopyObjectException
    {
        setDate("eoEndDate", 5330, 5338, value);
    }
    
    /**
     * Get the value of nationalProdNo.
	 * @return the value of nationalProdNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNationalProdNo
     */
    public String getNationalProdNo()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(5338, 5348)).trim();
    }
    	
    /**
     * Set the value of nationalProdNo.
	 * @param value the new value of nationalProdNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNationalProdNo
     */
    public void setNationalProdNo(String value)
        throws CopyObjectException
    {
        validateString("nationalProdNo", 10, value);
        replaceBytes(5338, 5348, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of eftInd.
	 * @return the value of eftInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEftInd
     */
    public String getEftInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(5348, 5349)).trim();
    }
    	
    /**
     * Set the value of eftInd.
	 * @param value the new value of eftInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEftInd
     */
    public void setEftInd(String value)
        throws CopyObjectException
    {
        validateString("eftInd", 1, value);
        replaceBytes(5348, 5349, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of mprNickName.
	 * @return the value of mprNickName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMprNickName
     */
    public String getMprNickName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(5349, 5379)).trim();
    }
    	
    /**
     * Set the value of mprNickName.
	 * @param value the new value of mprNickName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMprNickName
     */
    public void setMprNickName(String value)
        throws CopyObjectException
    {
        validateString("mprNickName", 30, value);
        replaceBytes(5349, 5379, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of mprSpouseName.
	 * @return the value of mprSpouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMprSpouseName
     */
    public String getMprSpouseName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(5379, 5409)).trim();
    }
    	
    /**
     * Set the value of mprSpouseName.
	 * @param value the new value of mprSpouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMprSpouseName
     */
    public void setMprSpouseName(String value)
        throws CopyObjectException
    {
        validateString("mprSpouseName", 30, value);
        replaceBytes(5379, 5409, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of mprPodEligibility.
	 * @return the value of mprPodEligibility.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMprPodEligibility
     */
    public String getMprPodEligibility()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(5409, 5410)).trim();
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
        replaceBytes(5409, 5410, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of podExclusion.
	 * @return the value of podExclusion.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPodExclusion
     */
    public String getPodExclusion()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(5410, 5411)).trim();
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
        replaceBytes(5410, 5411, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of priorPodAmount.
	 * @return the value of priorPodAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPriorPodAmount
     */
    public Double getPriorPodAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(5411, 5417)));
    }
    	
    /**
     * Set the value of priorPodAmount.
	 * @param value the new value of priorPodAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPriorPodAmount
     */
    public void setPriorPodAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("priorPodAmount", 6, 2, value);
        replaceBytes(5411, 5417, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of podOccurrences.
	 * @return the value of podOccurrences.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPodOccurrences
     */
    public Long getPodOccurrences()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(5417, 5419)));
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
        replaceBytes(5417, 5419, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get List supporting agentPersonalAllocationArea occurs.
	 * @return the list supporting agentPersonalAllocationArea occurs.
	 */
    public List<AgentPersonalAllocationArea> getAgentPersonalAllocationArea() {
        return agentPersonalAllocationArea;
    }
    
    /**
     * Create an new instance of AgentPersonalAllocationAreaCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentPersonalAllocationArea createAgentPersonalAllocationArea() 
        throws CopyObjectException
    {
        AgentPersonalAllocationAreaCopyObject obj = new AgentPersonalAllocationAreaCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentPersonalAllocationAreaCopyObject from List supporting agentPersonalAllocationArea occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentPersonalAllocationArea(AgentPersonalAllocationArea value) {
        return agentPersonalAllocationArea.remove(value);
    }
    
    /**
     * Get the value of debtMgmtGroupNum.
	 * @return the value of debtMgmtGroupNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDebtMgmtGroupNum
     */
    public Long getDebtMgmtGroupNum()
    {
        return new Long(convertFromHost(Converter.SNUMERIC, 9, 0, getBytes(6299, 6308)));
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
            validateLong("debtMgmtGroupNum", 9, 0, value);
        replaceBytes(6299, 6308, convertToHost(Converter.SNUMERIC, 9, 0, value.toString()));
    }
    
    /**
     * Get the value of debtMgmtGroupInd.
	 * @return the value of debtMgmtGroupInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDebtMgmtGroupInd
     */
    public String getDebtMgmtGroupInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(6308, 6309)).trim();
    }
    	
    /**
     * Set the value of debtMgmtGroupInd.
	 * @param value the new value of debtMgmtGroupInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDebtMgmtGroupInd
     */
    public void setDebtMgmtGroupInd(String value)
        throws CopyObjectException
    {
        validateString("debtMgmtGroupInd", 1, value);
        replaceBytes(6308, 6309, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of langPref.
	 * @return the value of langPref.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLangPref
     */
    public String getLangPref()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(6309, 6310)).trim();
    }
    	
    /**
     * Set the value of langPref.
	 * @param value the new value of langPref.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLangPref
     */
    public void setLangPref(String value)
        throws CopyObjectException
    {
        validateString("langPref", 1, value);
        replaceBytes(6309, 6310, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of minEftOverride.
	 * @return the value of minEftOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMinEftOverride
     */
    public Double getMinEftOverride()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(6310, 6316)));
    }
    	
    /**
     * Set the value of minEftOverride.
	 * @param value the new value of minEftOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMinEftOverride
     */
    public void setMinEftOverride(Double value)
        throws CopyObjectException
    {
        validateDouble("minEftOverride", 6, 2, value);
        replaceBytes(6310, 6316, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of minEftOverrideInd.
	 * @return the value of minEftOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMinEftOverrideInd
     */
    public String getMinEftOverrideInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(6316, 6317)).trim();
    }
    	
    /**
     * Set the value of minEftOverrideInd.
	 * @param value the new value of minEftOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMinEftOverrideInd
     */
    public void setMinEftOverrideInd(String value)
        throws CopyObjectException
    {
        validateString("minEftOverrideInd", 1, value);
        replaceBytes(6316, 6317, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of doNotMail.
	 * @return the value of doNotMail.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDoNotMail
     */
    public String getDoNotMail()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(6317, 6318)).trim();
    }
    	
    /**
     * Set the value of doNotMail.
	 * @param value the new value of doNotMail.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDoNotMail
     */
    public void setDoNotMail(String value)
        throws CopyObjectException
    {
        validateString("doNotMail", 1, value);
        replaceBytes(6317, 6318, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agentIdentifyNum.
	 * @return the value of agentIdentifyNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentIdentifyNum
     */
    public String getAgentIdentifyNum()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(6318, 6333)).trim();
    }
    	
    /**
     * Set the value of agentIdentifyNum.
	 * @param value the new value of agentIdentifyNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentIdentifyNum
     */
    public void setAgentIdentifyNum(String value)
        throws CopyObjectException
    {
        validateString("agentIdentifyNum", 15, value);
        replaceBytes(6318, 6333, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of entityId.
	 * @return the value of entityId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEntityId
     */
    public String getEntityId()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(6333, 6348)).trim();
    }
    	
    /**
     * Set the value of entityId.
	 * @param value the new value of entityId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEntityId
     */
    public void setEntityId(String value)
        throws CopyObjectException
    {
        validateString("entityId", 15, value);
        replaceBytes(6333, 6348, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of salesForceId.
	 * @return the value of salesForceId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSalesForceId
     */
    public String getSalesForceId()
    {
        return convertFromHost(Converter.ALPHANUM, 18, 0, getBytes(6348, 6366)).trim();
    }
    	
    /**
     * Set the value of salesForceId.
	 * @param value the new value of salesForceId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSalesForceId
     */
    public void setSalesForceId(String value)
        throws CopyObjectException
    {
        validateString("salesForceId", 18, value);
        replaceBytes(6348, 6366, convertToHost(Converter.ALPHANUM, 18, 0, value));
    }
    
    /**
     * Get the value of statementInd.
	 * @return the value of statementInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatementInd
     */
    public String getStatementInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(6366, 6367)).trim();
    }
    	
    /**
     * Set the value of statementInd.
	 * @param value the new value of statementInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatementInd
     */
    public void setStatementInd(String value)
        throws CopyObjectException
    {
        validateString("statementInd", 1, value);
        replaceBytes(6366, 6367, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of originalCompCode.
	 * @return the value of originalCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginalCompCode
     */
    public String getOriginalCompCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(6367, 6370)).trim();
    }
    	
    /**
     * Set the value of originalCompCode.
	 * @param value the new value of originalCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOriginalCompCode
     */
    public void setOriginalCompCode(String value)
        throws CopyObjectException
    {
        validateString("originalCompCode", 3, value);
        replaceBytes(6367, 6370, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get List supporting agentPersonalAgentPlan occurs.
	 * @return the list supporting agentPersonalAgentPlan occurs.
	 */
    public List<AgentPersonalAgentPlan> getAgentPersonalAgentPlan() {
        return agentPersonalAgentPlan;
    }
    
    /**
     * Create an new instance of AgentPersonalAgentPlanCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentPersonalAgentPlan createAgentPersonalAgentPlan() 
        throws CopyObjectException
    {
        AgentPersonalAgentPlanCopyObject obj = new AgentPersonalAgentPlanCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentPersonalAgentPlanCopyObject from List supporting agentPersonalAgentPlan occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentPersonalAgentPlan(AgentPersonalAgentPlan value) {
        return agentPersonalAgentPlan.remove(value);
    }
    
    /**
     * Get the value of trxPendingInd.
	 * @return the value of trxPendingInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxPendingInd
     */
    public String getTrxPendingInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9170, 9171)).trim();
    }
    	
    /**
     * Set the value of trxPendingInd.
	 * @param value the new value of trxPendingInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrxPendingInd
     */
    public void setTrxPendingInd(String value)
        throws CopyObjectException
    {
        validateString("trxPendingInd", 1, value);
        replaceBytes(9170, 9171, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of deductionCtr.
	 * @return the value of deductionCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeductionCtr
     */
    public Long getDeductionCtr()
    {
        return new Long(convertFromHost(Converter.SNUMERIC, 2, 0, getBytes(9171, 9173)));
    }
    	
    /**
     * Set the value of deductionCtr.
	 * @param value the new value of deductionCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeductionCtr
     */
    public void setDeductionCtr(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("deductionCtr", 2, 0, value);
        replaceBytes(9171, 9173, convertToHost(Converter.SNUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of achievementCtr.
	 * @return the value of achievementCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAchievementCtr
     */
    public Long getAchievementCtr()
    {
        return new Long(convertFromHost(Converter.SNUMERIC, 2, 0, getBytes(9173, 9175)));
    }
    	
    /**
     * Set the value of achievementCtr.
	 * @param value the new value of achievementCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAchievementCtr
     */
    public void setAchievementCtr(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("achievementCtr", 2, 0, value);
        replaceBytes(9173, 9175, convertToHost(Converter.SNUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of secAcctCtr.
	 * @return the value of secAcctCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSecAcctCtr
     */
    public Long getSecAcctCtr()
    {
        return new Long(convertFromHost(Converter.SNUMERIC, 2, 0, getBytes(9175, 9177)));
    }
    	
    /**
     * Set the value of secAcctCtr.
	 * @param value the new value of secAcctCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSecAcctCtr
     */
    public void setSecAcctCtr(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("secAcctCtr", 2, 0, value);
        replaceBytes(9175, 9177, convertToHost(Converter.SNUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of cltCentCtr.
	 * @return the value of cltCentCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCltCentCtr
     */
    public Long getCltCentCtr()
    {
        return new Long(convertFromHost(Converter.SNUMERIC, 2, 0, getBytes(9177, 9179)));
    }
    	
    /**
     * Set the value of cltCentCtr.
	 * @param value the new value of cltCentCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCltCentCtr
     */
    public void setCltCentCtr(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("cltCentCtr", 2, 0, value);
        replaceBytes(9177, 9179, convertToHost(Converter.SNUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of ecommerceCtr.
	 * @return the value of ecommerceCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEcommerceCtr
     */
    public Long getEcommerceCtr()
    {
        return new Long(convertFromHost(Converter.SNUMERIC, 2, 0, getBytes(9179, 9181)));
    }
    	
    /**
     * Set the value of ecommerceCtr.
	 * @param value the new value of ecommerceCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEcommerceCtr
     */
    public void setEcommerceCtr(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("ecommerceCtr", 2, 0, value);
        replaceBytes(9179, 9181, convertToHost(Converter.SNUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of payInfoCtr.
	 * @return the value of payInfoCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayInfoCtr
     */
    public Long getPayInfoCtr()
    {
        return new Long(convertFromHost(Converter.SNUMERIC, 3, 0, getBytes(9181, 9184)));
    }
    	
    /**
     * Set the value of payInfoCtr.
	 * @param value the new value of payInfoCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayInfoCtr
     */
    public void setPayInfoCtr(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("payInfoCtr", 3, 0, value);
        replaceBytes(9181, 9184, convertToHost(Converter.SNUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of agentPlanRecCtr.
	 * @return the value of agentPlanRecCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentPlanRecCtr
     */
    public Long getAgentPlanRecCtr()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(9184, 9186)));
    }
    	
    /**
     * Set the value of agentPlanRecCtr.
	 * @param value the new value of agentPlanRecCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentPlanRecCtr
     */
    public void setAgentPlanRecCtr(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("agentPlanRecCtr", 2, 0, value);
        replaceBytes(9184, 9186, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of cascadingInd.
	 * @return the value of cascadingInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCascadingInd
     */
    public String getCascadingInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9186, 9187)).trim();
    }
    	
    /**
     * Set the value of cascadingInd.
	 * @param value the new value of cascadingInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCascadingInd
     */
    public void setCascadingInd(String value)
        throws CopyObjectException
    {
        validateString("cascadingInd", 1, value);
        replaceBytes(9186, 9187, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of achieveCodeInd.
	 * @return the value of achieveCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAchieveCodeInd
     */
    public String getAchieveCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9187, 9188)).trim();
    }
    	
    /**
     * Set the value of achieveCodeInd.
	 * @param value the new value of achieveCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAchieveCodeInd
     */
    public void setAchieveCodeInd(String value)
        throws CopyObjectException
    {
        validateString("achieveCodeInd", 1, value);
        replaceBytes(9187, 9188, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of achieveDateInd.
	 * @return the value of achieveDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAchieveDateInd
     */
    public String getAchieveDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9188, 9189)).trim();
    }
    	
    /**
     * Set the value of achieveDateInd.
	 * @param value the new value of achieveDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAchieveDateInd
     */
    public void setAchieveDateInd(String value)
        throws CopyObjectException
    {
        validateString("achieveDateInd", 1, value);
        replaceBytes(9188, 9189, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of achieveYearsInd.
	 * @return the value of achieveYearsInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAchieveYearsInd
     */
    public String getAchieveYearsInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9189, 9190)).trim();
    }
    	
    /**
     * Set the value of achieveYearsInd.
	 * @param value the new value of achieveYearsInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAchieveYearsInd
     */
    public void setAchieveYearsInd(String value)
        throws CopyObjectException
    {
        validateString("achieveYearsInd", 1, value);
        replaceBytes(9189, 9190, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agentStatusInd.
	 * @return the value of agentStatusInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentStatusInd
     */
    public String getAgentStatusInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9190, 9191)).trim();
    }
    	
    /**
     * Set the value of agentStatusInd.
	 * @param value the new value of agentStatusInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentStatusInd
     */
    public void setAgentStatusInd(String value)
        throws CopyObjectException
    {
        validateString("agentStatusInd", 1, value);
        replaceBytes(9190, 9191, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of taxNumberInd.
	 * @return the value of taxNumberInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxNumberInd
     */
    public String getTaxNumberInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9191, 9192)).trim();
    }
    	
    /**
     * Set the value of taxNumberInd.
	 * @param value the new value of taxNumberInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxNumberInd
     */
    public void setTaxNumberInd(String value)
        throws CopyObjectException
    {
        validateString("taxNumberInd", 1, value);
        replaceBytes(9191, 9192, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of taxSuffixInd.
	 * @return the value of taxSuffixInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxSuffixInd
     */
    public String getTaxSuffixInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9192, 9193)).trim();
    }
    	
    /**
     * Set the value of taxSuffixInd.
	 * @param value the new value of taxSuffixInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxSuffixInd
     */
    public void setTaxSuffixInd(String value)
        throws CopyObjectException
    {
        validateString("taxSuffixInd", 1, value);
        replaceBytes(9192, 9193, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of effectiveDateInd.
	 * @return the value of effectiveDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDateInd
     */
    public String getEffectiveDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9193, 9194)).trim();
    }
    	
    /**
     * Set the value of effectiveDateInd.
	 * @param value the new value of effectiveDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEffectiveDateInd
     */
    public void setEffectiveDateInd(String value)
        throws CopyObjectException
    {
        validateString("effectiveDateInd", 1, value);
        replaceBytes(9193, 9194, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of genderCodeInd.
	 * @return the value of genderCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGenderCodeInd
     */
    public String getGenderCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9194, 9195)).trim();
    }
    	
    /**
     * Set the value of genderCodeInd.
	 * @param value the new value of genderCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGenderCodeInd
     */
    public void setGenderCodeInd(String value)
        throws CopyObjectException
    {
        validateString("genderCodeInd", 1, value);
        replaceBytes(9194, 9195, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payNameCodeInd.
	 * @return the value of payNameCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayNameCodeInd
     */
    public String getPayNameCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9195, 9196)).trim();
    }
    	
    /**
     * Set the value of payNameCodeInd.
	 * @param value the new value of payNameCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayNameCodeInd
     */
    public void setPayNameCodeInd(String value)
        throws CopyObjectException
    {
        validateString("payNameCodeInd", 1, value);
        replaceBytes(9195, 9196, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of producerTypeInd.
	 * @return the value of producerTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerTypeInd
     */
    public String getProducerTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9196, 9197)).trim();
    }
    	
    /**
     * Set the value of producerTypeInd.
	 * @param value the new value of producerTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProducerTypeInd
     */
    public void setProducerTypeInd(String value)
        throws CopyObjectException
    {
        validateString("producerTypeInd", 1, value);
        replaceBytes(9196, 9197, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of npnNumberInd.
	 * @return the value of npnNumberInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNpnNumberInd
     */
    public String getNpnNumberInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9197, 9198)).trim();
    }
    	
    /**
     * Set the value of npnNumberInd.
	 * @param value the new value of npnNumberInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNpnNumberInd
     */
    public void setNpnNumberInd(String value)
        throws CopyObjectException
    {
        validateString("npnNumberInd", 1, value);
        replaceBytes(9197, 9198, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of brkDealerIdInd.
	 * @return the value of brkDealerIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBrkDealerIdInd
     */
    public String getBrkDealerIdInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9198, 9199)).trim();
    }
    	
    /**
     * Set the value of brkDealerIdInd.
	 * @param value the new value of brkDealerIdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBrkDealerIdInd
     */
    public void setBrkDealerIdInd(String value)
        throws CopyObjectException
    {
        validateString("brkDealerIdInd", 1, value);
        replaceBytes(9198, 9199, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of crdNumInd.
	 * @return the value of crdNumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCrdNumInd
     */
    public String getCrdNumInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9199, 9200)).trim();
    }
    	
    /**
     * Set the value of crdNumInd.
	 * @param value the new value of crdNumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCrdNumInd
     */
    public void setCrdNumInd(String value)
        throws CopyObjectException
    {
        validateString("crdNumInd", 1, value);
        replaceBytes(9199, 9200, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of namePrefixInd.
	 * @return the value of namePrefixInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNamePrefixInd
     */
    public String getNamePrefixInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9200, 9201)).trim();
    }
    	
    /**
     * Set the value of namePrefixInd.
	 * @param value the new value of namePrefixInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNamePrefixInd
     */
    public void setNamePrefixInd(String value)
        throws CopyObjectException
    {
        validateString("namePrefixInd", 1, value);
        replaceBytes(9200, 9201, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of firstNameInd.
	 * @return the value of firstNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFirstNameInd
     */
    public String getFirstNameInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9201, 9202)).trim();
    }
    	
    /**
     * Set the value of firstNameInd.
	 * @param value the new value of firstNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFirstNameInd
     */
    public void setFirstNameInd(String value)
        throws CopyObjectException
    {
        validateString("firstNameInd", 1, value);
        replaceBytes(9201, 9202, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of middleNameInd.
	 * @return the value of middleNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMiddleNameInd
     */
    public String getMiddleNameInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9202, 9203)).trim();
    }
    	
    /**
     * Set the value of middleNameInd.
	 * @param value the new value of middleNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMiddleNameInd
     */
    public void setMiddleNameInd(String value)
        throws CopyObjectException
    {
        validateString("middleNameInd", 1, value);
        replaceBytes(9202, 9203, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of lastNameInd.
	 * @return the value of lastNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastNameInd
     */
    public String getLastNameInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9203, 9204)).trim();
    }
    	
    /**
     * Set the value of lastNameInd.
	 * @param value the new value of lastNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastNameInd
     */
    public void setLastNameInd(String value)
        throws CopyObjectException
    {
        validateString("lastNameInd", 1, value);
        replaceBytes(9203, 9204, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nameSuffixInd.
	 * @return the value of nameSuffixInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNameSuffixInd
     */
    public String getNameSuffixInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9204, 9205)).trim();
    }
    	
    /**
     * Set the value of nameSuffixInd.
	 * @param value the new value of nameSuffixInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNameSuffixInd
     */
    public void setNameSuffixInd(String value)
        throws CopyObjectException
    {
        validateString("nameSuffixInd", 1, value);
        replaceBytes(9204, 9205, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of corpNameInd.
	 * @return the value of corpNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorpNameInd
     */
    public String getCorpNameInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9205, 9206)).trim();
    }
    	
    /**
     * Set the value of corpNameInd.
	 * @param value the new value of corpNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorpNameInd
     */
    public void setCorpNameInd(String value)
        throws CopyObjectException
    {
        validateString("corpNameInd", 1, value);
        replaceBytes(9205, 9206, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agencyNumberInd.
	 * @return the value of agencyNumberInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyNumberInd
     */
    public String getAgencyNumberInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9206, 9207)).trim();
    }
    	
    /**
     * Set the value of agencyNumberInd.
	 * @param value the new value of agencyNumberInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyNumberInd
     */
    public void setAgencyNumberInd(String value)
        throws CopyObjectException
    {
        validateString("agencyNumberInd", 1, value);
        replaceBytes(9206, 9207, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of regionCodeInd.
	 * @return the value of regionCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRegionCodeInd
     */
    public String getRegionCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9207, 9208)).trim();
    }
    	
    /**
     * Set the value of regionCodeInd.
	 * @param value the new value of regionCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRegionCodeInd
     */
    public void setRegionCodeInd(String value)
        throws CopyObjectException
    {
        validateString("regionCodeInd", 1, value);
        replaceBytes(9207, 9208, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of birthDateInd.
	 * @return the value of birthDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBirthDateInd
     */
    public String getBirthDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9208, 9209)).trim();
    }
    	
    /**
     * Set the value of birthDateInd.
	 * @param value the new value of birthDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBirthDateInd
     */
    public void setBirthDateInd(String value)
        throws CopyObjectException
    {
        validateString("birthDateInd", 1, value);
        replaceBytes(9208, 9209, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of addressLine1Ind.
	 * @return the value of addressLine1Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine1Ind
     */
    public String getAddressLine1Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9209, 9210)).trim();
    }
    	
    /**
     * Set the value of addressLine1Ind.
	 * @param value the new value of addressLine1Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine1Ind
     */
    public void setAddressLine1Ind(String value)
        throws CopyObjectException
    {
        validateString("addressLine1Ind", 1, value);
        replaceBytes(9209, 9210, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of addressLine2Ind.
	 * @return the value of addressLine2Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine2Ind
     */
    public String getAddressLine2Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9210, 9211)).trim();
    }
    	
    /**
     * Set the value of addressLine2Ind.
	 * @param value the new value of addressLine2Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine2Ind
     */
    public void setAddressLine2Ind(String value)
        throws CopyObjectException
    {
        validateString("addressLine2Ind", 1, value);
        replaceBytes(9210, 9211, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of addressLine3Ind.
	 * @return the value of addressLine3Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine3Ind
     */
    public String getAddressLine3Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9211, 9212)).trim();
    }
    	
    /**
     * Set the value of addressLine3Ind.
	 * @param value the new value of addressLine3Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine3Ind
     */
    public void setAddressLine3Ind(String value)
        throws CopyObjectException
    {
        validateString("addressLine3Ind", 1, value);
        replaceBytes(9211, 9212, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of addressLine4Ind.
	 * @return the value of addressLine4Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine4Ind
     */
    public String getAddressLine4Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9212, 9213)).trim();
    }
    	
    /**
     * Set the value of addressLine4Ind.
	 * @param value the new value of addressLine4Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine4Ind
     */
    public void setAddressLine4Ind(String value)
        throws CopyObjectException
    {
        validateString("addressLine4Ind", 1, value);
        replaceBytes(9212, 9213, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of cityCodeInd.
	 * @return the value of cityCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCityCodeInd
     */
    public String getCityCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9213, 9214)).trim();
    }
    	
    /**
     * Set the value of cityCodeInd.
	 * @param value the new value of cityCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCityCodeInd
     */
    public void setCityCodeInd(String value)
        throws CopyObjectException
    {
        validateString("cityCodeInd", 1, value);
        replaceBytes(9213, 9214, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of stateCodeInd.
	 * @return the value of stateCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCodeInd
     */
    public String getStateCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9214, 9215)).trim();
    }
    	
    /**
     * Set the value of stateCodeInd.
	 * @param value the new value of stateCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStateCodeInd
     */
    public void setStateCodeInd(String value)
        throws CopyObjectException
    {
        validateString("stateCodeInd", 1, value);
        replaceBytes(9214, 9215, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of zipPrefixInd.
	 * @return the value of zipPrefixInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipPrefixInd
     */
    public String getZipPrefixInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9215, 9216)).trim();
    }
    	
    /**
     * Set the value of zipPrefixInd.
	 * @param value the new value of zipPrefixInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipPrefixInd
     */
    public void setZipPrefixInd(String value)
        throws CopyObjectException
    {
        validateString("zipPrefixInd", 1, value);
        replaceBytes(9215, 9216, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of zipSuffixInd.
	 * @return the value of zipSuffixInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipSuffixInd
     */
    public String getZipSuffixInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9216, 9217)).trim();
    }
    	
    /**
     * Set the value of zipSuffixInd.
	 * @param value the new value of zipSuffixInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipSuffixInd
     */
    public void setZipSuffixInd(String value)
        throws CopyObjectException
    {
        validateString("zipSuffixInd", 1, value);
        replaceBytes(9216, 9217, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of countryCodeInd.
	 * @return the value of countryCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountryCodeInd
     */
    public String getCountryCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9217, 9218)).trim();
    }
    	
    /**
     * Set the value of countryCodeInd.
	 * @param value the new value of countryCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountryCodeInd
     */
    public void setCountryCodeInd(String value)
        throws CopyObjectException
    {
        validateString("countryCodeInd", 1, value);
        replaceBytes(9217, 9218, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of frequencyCodeInd.
	 * @return the value of frequencyCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFrequencyCodeInd
     */
    public String getFrequencyCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9218, 9219)).trim();
    }
    	
    /**
     * Set the value of frequencyCodeInd.
	 * @param value the new value of frequencyCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFrequencyCodeInd
     */
    public void setFrequencyCodeInd(String value)
        throws CopyObjectException
    {
        validateString("frequencyCodeInd", 1, value);
        replaceBytes(9218, 9219, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of paymentMethodInd.
	 * @return the value of paymentMethodInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaymentMethodInd
     */
    public String getPaymentMethodInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9219, 9220)).trim();
    }
    	
    /**
     * Set the value of paymentMethodInd.
	 * @param value the new value of paymentMethodInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaymentMethodInd
     */
    public void setPaymentMethodInd(String value)
        throws CopyObjectException
    {
        validateString("paymentMethodInd", 1, value);
        replaceBytes(9219, 9220, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of statementMethodInd.
	 * @return the value of statementMethodInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatementMethodInd
     */
    public String getStatementMethodInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9220, 9221)).trim();
    }
    	
    /**
     * Set the value of statementMethodInd.
	 * @param value the new value of statementMethodInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatementMethodInd
     */
    public void setStatementMethodInd(String value)
        throws CopyObjectException
    {
        validateString("statementMethodInd", 1, value);
        replaceBytes(9220, 9221, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of transRouteNumInd.
	 * @return the value of transRouteNumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTransRouteNumInd
     */
    public String getTransRouteNumInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9221, 9222)).trim();
    }
    	
    /**
     * Set the value of transRouteNumInd.
	 * @param value the new value of transRouteNumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTransRouteNumInd
     */
    public void setTransRouteNumInd(String value)
        throws CopyObjectException
    {
        validateString("transRouteNumInd", 1, value);
        replaceBytes(9221, 9222, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of accountNumInd.
	 * @return the value of accountNumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountNumInd
     */
    public String getAccountNumInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9222, 9223)).trim();
    }
    	
    /**
     * Set the value of accountNumInd.
	 * @param value the new value of accountNumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccountNumInd
     */
    public void setAccountNumInd(String value)
        throws CopyObjectException
    {
        validateString("accountNumInd", 1, value);
        replaceBytes(9222, 9223, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of maxAdvBalInd.
	 * @return the value of maxAdvBalInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMaxAdvBalInd
     */
    public String getMaxAdvBalInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9223, 9224)).trim();
    }
    	
    /**
     * Set the value of maxAdvBalInd.
	 * @param value the new value of maxAdvBalInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMaxAdvBalInd
     */
    public void setMaxAdvBalInd(String value)
        throws CopyObjectException
    {
        validateString("maxAdvBalInd", 1, value);
        replaceBytes(9223, 9224, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of advIntRateInd.
	 * @return the value of advIntRateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvIntRateInd
     */
    public String getAdvIntRateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9224, 9225)).trim();
    }
    	
    /**
     * Set the value of advIntRateInd.
	 * @param value the new value of advIntRateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvIntRateInd
     */
    public void setAdvIntRateInd(String value)
        throws CopyObjectException
    {
        validateString("advIntRateInd", 1, value);
        replaceBytes(9224, 9225, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of netCommIndInd.
	 * @return the value of netCommIndInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNetCommIndInd
     */
    public String getNetCommIndInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9225, 9226)).trim();
    }
    	
    /**
     * Set the value of netCommIndInd.
	 * @param value the new value of netCommIndInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNetCommIndInd
     */
    public void setNetCommIndInd(String value)
        throws CopyObjectException
    {
        validateString("netCommIndInd", 1, value);
        replaceBytes(9225, 9226, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of netCommEligDateInd.
	 * @return the value of netCommEligDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNetCommEligDateInd
     */
    public String getNetCommEligDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9226, 9227)).trim();
    }
    	
    /**
     * Set the value of netCommEligDateInd.
	 * @param value the new value of netCommEligDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNetCommEligDateInd
     */
    public void setNetCommEligDateInd(String value)
        throws CopyObjectException
    {
        validateString("netCommEligDateInd", 1, value);
        replaceBytes(9226, 9227, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of protCommLimitInd.
	 * @return the value of protCommLimitInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProtCommLimitInd
     */
    public String getProtCommLimitInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9227, 9228)).trim();
    }
    	
    /**
     * Set the value of protCommLimitInd.
	 * @param value the new value of protCommLimitInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProtCommLimitInd
     */
    public void setProtCommLimitInd(String value)
        throws CopyObjectException
    {
        validateString("protCommLimitInd", 1, value);
        replaceBytes(9227, 9228, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of minCheckOrInd.
	 * @return the value of minCheckOrInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMinCheckOrInd
     */
    public String getMinCheckOrInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9228, 9229)).trim();
    }
    	
    /**
     * Set the value of minCheckOrInd.
	 * @param value the new value of minCheckOrInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMinCheckOrInd
     */
    public void setMinCheckOrInd(String value)
        throws CopyObjectException
    {
        validateString("minCheckOrInd", 1, value);
        replaceBytes(9228, 9229, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of holdCodeInd.
	 * @return the value of holdCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHoldCodeInd
     */
    public String getHoldCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9229, 9230)).trim();
    }
    	
    /**
     * Set the value of holdCodeInd.
	 * @param value the new value of holdCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHoldCodeInd
     */
    public void setHoldCodeInd(String value)
        throws CopyObjectException
    {
        validateString("holdCodeInd", 1, value);
        replaceBytes(9229, 9230, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of employeeIndInd.
	 * @return the value of employeeIndInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmployeeIndInd
     */
    public String getEmployeeIndInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9230, 9231)).trim();
    }
    	
    /**
     * Set the value of employeeIndInd.
	 * @param value the new value of employeeIndInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmployeeIndInd
     */
    public void setEmployeeIndInd(String value)
        throws CopyObjectException
    {
        validateString("employeeIndInd", 1, value);
        replaceBytes(9230, 9231, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eoPolicyInd.
	 * @return the value of eoPolicyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEoPolicyInd
     */
    public String getEoPolicyInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9231, 9232)).trim();
    }
    	
    /**
     * Set the value of eoPolicyInd.
	 * @param value the new value of eoPolicyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEoPolicyInd
     */
    public void setEoPolicyInd(String value)
        throws CopyObjectException
    {
        validateString("eoPolicyInd", 1, value);
        replaceBytes(9231, 9232, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eoStartDateInd.
	 * @return the value of eoStartDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEoStartDateInd
     */
    public String getEoStartDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9232, 9233)).trim();
    }
    	
    /**
     * Set the value of eoStartDateInd.
	 * @param value the new value of eoStartDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEoStartDateInd
     */
    public void setEoStartDateInd(String value)
        throws CopyObjectException
    {
        validateString("eoStartDateInd", 1, value);
        replaceBytes(9232, 9233, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eoStopDateInd.
	 * @return the value of eoStopDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEoStopDateInd
     */
    public String getEoStopDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9233, 9234)).trim();
    }
    	
    /**
     * Set the value of eoStopDateInd.
	 * @param value the new value of eoStopDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEoStopDateInd
     */
    public void setEoStopDateInd(String value)
        throws CopyObjectException
    {
        validateString("eoStopDateInd", 1, value);
        replaceBytes(9233, 9234, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of userArea1Ind.
	 * @return the value of userArea1Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1Ind
     */
    public String getUserArea1Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9234, 9235)).trim();
    }
    	
    /**
     * Set the value of userArea1Ind.
	 * @param value the new value of userArea1Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea1Ind
     */
    public void setUserArea1Ind(String value)
        throws CopyObjectException
    {
        validateString("userArea1Ind", 1, value);
        replaceBytes(9234, 9235, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of userArea2Ind.
	 * @return the value of userArea2Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea2Ind
     */
    public String getUserArea2Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9235, 9236)).trim();
    }
    	
    /**
     * Set the value of userArea2Ind.
	 * @param value the new value of userArea2Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea2Ind
     */
    public void setUserArea2Ind(String value)
        throws CopyObjectException
    {
        validateString("userArea2Ind", 1, value);
        replaceBytes(9235, 9236, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of inactiveBeginDateInd.
	 * @return the value of inactiveBeginDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInactiveBeginDateInd
     */
    public String getInactiveBeginDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9236, 9237)).trim();
    }
    	
    /**
     * Set the value of inactiveBeginDateInd.
	 * @param value the new value of inactiveBeginDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInactiveBeginDateInd
     */
    public void setInactiveBeginDateInd(String value)
        throws CopyObjectException
    {
        validateString("inactiveBeginDateInd", 1, value);
        replaceBytes(9236, 9237, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of inactiveEndDateInd.
	 * @return the value of inactiveEndDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInactiveEndDateInd
     */
    public String getInactiveEndDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9237, 9238)).trim();
    }
    	
    /**
     * Set the value of inactiveEndDateInd.
	 * @param value the new value of inactiveEndDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInactiveEndDateInd
     */
    public void setInactiveEndDateInd(String value)
        throws CopyObjectException
    {
        validateString("inactiveEndDateInd", 1, value);
        replaceBytes(9237, 9238, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of inactiveReasonCodeInd.
	 * @return the value of inactiveReasonCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInactiveReasonCodeInd
     */
    public String getInactiveReasonCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9238, 9239)).trim();
    }
    	
    /**
     * Set the value of inactiveReasonCodeInd.
	 * @param value the new value of inactiveReasonCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInactiveReasonCodeInd
     */
    public void setInactiveReasonCodeInd(String value)
        throws CopyObjectException
    {
        validateString("inactiveReasonCodeInd", 1, value);
        replaceBytes(9238, 9239, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of termDateInd.
	 * @return the value of termDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTermDateInd
     */
    public String getTermDateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9239, 9240)).trim();
    }
    	
    /**
     * Set the value of termDateInd.
	 * @param value the new value of termDateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTermDateInd
     */
    public void setTermDateInd(String value)
        throws CopyObjectException
    {
        validateString("termDateInd", 1, value);
        replaceBytes(9239, 9240, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of termReasonCodeInd.
	 * @return the value of termReasonCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTermReasonCodeInd
     */
    public String getTermReasonCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9240, 9241)).trim();
    }
    	
    /**
     * Set the value of termReasonCodeInd.
	 * @param value the new value of termReasonCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTermReasonCodeInd
     */
    public void setTermReasonCodeInd(String value)
        throws CopyObjectException
    {
        validateString("termReasonCodeInd", 1, value);
        replaceBytes(9240, 9241, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payAccountInd.
	 * @return the value of payAccountInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayAccountInd
     */
    public String getPayAccountInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9241, 9242)).trim();
    }
    	
    /**
     * Set the value of payAccountInd.
	 * @param value the new value of payAccountInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayAccountInd
     */
    public void setPayAccountInd(String value)
        throws CopyObjectException
    {
        validateString("payAccountInd", 1, value);
        replaceBytes(9241, 9242, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nickNameInd.
	 * @return the value of nickNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNickNameInd
     */
    public String getNickNameInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9242, 9243)).trim();
    }
    	
    /**
     * Set the value of nickNameInd.
	 * @param value the new value of nickNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNickNameInd
     */
    public void setNickNameInd(String value)
        throws CopyObjectException
    {
        validateString("nickNameInd", 1, value);
        replaceBytes(9242, 9243, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of spouseNameInd.
	 * @return the value of spouseNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpouseNameInd
     */
    public String getSpouseNameInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9243, 9244)).trim();
    }
    	
    /**
     * Set the value of spouseNameInd.
	 * @param value the new value of spouseNameInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSpouseNameInd
     */
    public void setSpouseNameInd(String value)
        throws CopyObjectException
    {
        validateString("spouseNameInd", 1, value);
        replaceBytes(9243, 9244, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of podEligibilityInd.
	 * @return the value of podEligibilityInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPodEligibilityInd
     */
    public String getPodEligibilityInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9244, 9245)).trim();
    }
    	
    /**
     * Set the value of podEligibilityInd.
	 * @param value the new value of podEligibilityInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPodEligibilityInd
     */
    public void setPodEligibilityInd(String value)
        throws CopyObjectException
    {
        validateString("podEligibilityInd", 1, value);
        replaceBytes(9244, 9245, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of podExclusionInd.
	 * @return the value of podExclusionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPodExclusionInd
     */
    public String getPodExclusionInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9245, 9246)).trim();
    }
    	
    /**
     * Set the value of podExclusionInd.
	 * @param value the new value of podExclusionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPodExclusionInd
     */
    public void setPodExclusionInd(String value)
        throws CopyObjectException
    {
        validateString("podExclusionInd", 1, value);
        replaceBytes(9245, 9246, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eftStatusInd.
	 * @return the value of eftStatusInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEftStatusInd
     */
    public String getEftStatusInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9246, 9247)).trim();
    }
    	
    /**
     * Set the value of eftStatusInd.
	 * @param value the new value of eftStatusInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEftStatusInd
     */
    public void setEftStatusInd(String value)
        throws CopyObjectException
    {
        validateString("eftStatusInd", 1, value);
        replaceBytes(9246, 9247, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of debtMgmtGroupNumInd.
	 * @return the value of debtMgmtGroupNumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDebtMgmtGroupNumInd
     */
    public String getDebtMgmtGroupNumInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9247, 9248)).trim();
    }
    	
    /**
     * Set the value of debtMgmtGroupNumInd.
	 * @param value the new value of debtMgmtGroupNumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDebtMgmtGroupNumInd
     */
    public void setDebtMgmtGroupNumInd(String value)
        throws CopyObjectException
    {
        validateString("debtMgmtGroupNumInd", 1, value);
        replaceBytes(9247, 9248, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of excludeFromDebtMgmtInd.
	 * @return the value of excludeFromDebtMgmtInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExcludeFromDebtMgmtInd
     */
    public String getExcludeFromDebtMgmtInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(9248, 9249)).trim();
    }
    	
    /**
     * Set the value of excludeFromDebtMgmtInd.
	 * @param value the new value of excludeFromDebtMgmtInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getExcludeFromDebtMgmtInd
     */
    public void setExcludeFromDebtMgmtInd(String value)
        throws CopyObjectException
    {
        validateString("excludeFromDebtMgmtInd", 1, value);
        replaceBytes(9248, 9249, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("agentStatus", getAgentStatus(), e);
		validateField("inactiveReasonCode", getInactiveReasonCode(), e);
		validateField("terminationReasonCode", getTerminationReasonCode(), e);
		validateField("holdCode", getHoldCode(), e);
		validateField("stateCode", getStateCode(), e);
		validateField("countryCode", getCountryCode(), e);
		validateField("sexCode", getSexCode(), e);
		validateField("mprPayNameCode", getMprPayNameCode(), e);
		validateField("advanceInterestRateCode", getAdvanceInterestRateCode(), e);
        validate((CopyObject)getAgentPersonalDeferredCommissionArea(), e);
        validate((CopyObject)getAgentPersonalSalaryAllowanceArea(), e);
        validate(getAgentPersonalMiscellaneousDeductions(), e);
        validate(getAgentPersonalPayInformation(), e);
        validate(getAgentPersonalAchievementArea(), e);
		validateField("regionCode", getRegionCode(), e);
		validateField("agentType", getAgentType(), e);
        validate(getAgentPersonalBrokerDealerData(), e);
        validate(getAgentPersonalClientCentricData(), e);
        validate(getAgentPersonalAllocationArea(), e);
		validateField("langPref", getLangPref(), e);
		validateField("statementInd", getStatementInd(), e);
		validateField("originalCompCode", getOriginalCompCode(), e);
        validate(getAgentPersonalAgentPlan(), e);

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
        addDetail(prefix, "MasterAgentId", detailList);
        addDetail(prefix, "MasterCompanyCode", detailList);
        addDetail(prefix, "PersonalCompanyCode", detailList);
        addDetail(prefix, "PersonalAgentId", detailList);
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "TemplateId", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "TerminationDate", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "LastStatusChangeDate", detailList);
        addDetail(prefix, "InactiveBeginDate", detailList);
        addDetail(prefix, "InactiveEndDate", detailList);
        addDetail(prefix, "AgentStatus", detailList);
        addDetail(prefix, "TaxNumber", detailList);
        addDetail(prefix, "TaxSuffix", detailList);
        addDetail(prefix, "PayeeInd", detailList);
        addDetail(prefix, "InactiveReasonCode", detailList);
        addDetail(prefix, "TerminationReasonCode", detailList);
        addDetail(prefix, "HoldCode", detailList);
        addDetail(prefix, "HoldEffectiveDate", detailList);
        addDetail(prefix, "LastName", detailList);
        addDetail(prefix, "FirstName", detailList);
        addDetail(prefix, "NamePrefix", detailList);
        addDetail(prefix, "NameSuffix", detailList);
        addDetail(prefix, "MiddleName", detailList);
        addDetail(prefix, "CompName", detailList);
        addDetail(prefix, "AddressLine1", detailList);
        addDetail(prefix, "AddressLine2", detailList);
        addDetail(prefix, "AddressLine3", detailList);
        addDetail(prefix, "AddressLine4", detailList);
        addDetail(prefix, "AddressLine5", detailList);
        addDetail(prefix, "ZipPostalCode", detailList);
        addDetail(prefix, "CountryCode", detailList);
        addDetail(prefix, "SexCode", detailList);
        addDetail(prefix, "BirthDate", detailList);
        addDetail(prefix, "MprPayNameCode", detailList);
        addDetail(prefix, "CorporateName", detailList);
        addDetail(prefix, "EmployeeInd", detailList);
        addDetail(prefix, "AgencyNumber", detailList);
        addDetail(prefix, "PrimDebitBalEffectDate", detailList);
        addDetail(prefix, "AdvanceBalance", detailList);
        addDetail(prefix, "AdvanceInterestRateCode", detailList);
        addDetail(prefix, "AdvanceInterestCalcDate", detailList);
        addDetail(prefix, "PendingAdvanceBalance", detailList);
        addDetail(prefix, "PendingAdvanceCredits", detailList);
        addDetail(prefix, "MaximumAdvanceBalance", detailList);
        addDetail(prefix, "ProtectedCommissionLimit", detailList);
        addDetail(prefix, "AccountBalance1", detailList);
        addDetail(prefix, "SecDebitBalEffectDate1", detailList);
        addDetail(prefix, "PayoffType1", detailList);
        addDetail(prefix, "PayoffRule1", detailList);
        addDetail(prefix, "PayoffDefinition1", detailList);
        addDetail(prefix, "PayoffAmtPct1", detailList);
        addDetail(prefix, "FrequencyCode1", detailList);
        addDetail(prefix, "NextPayoffDate1", detailList);
        addDetail(prefix, "LastInterestCalcDate1", detailList);
        addDetail(prefix, "InterestRateCode1", detailList);
        addDetail(prefix, "AccountBalance2", detailList);
        addDetail(prefix, "SecDebitBalEffectDate2", detailList);
        addDetail(prefix, "PayoffType2", detailList);
        addDetail(prefix, "PayoffRule2", detailList);
        addDetail(prefix, "PayoffDefinition2", detailList);
        addDetail(prefix, "PayoffAmtPct2", detailList);
        addDetail(prefix, "FrequencyCode2", detailList);
        addDetail(prefix, "NextPayoffDate2", detailList);
        addDetail(prefix, "LastInterestCalcDate2", detailList);
        addDetail(prefix, "InterestRateCode2", detailList);
        if (getAgentPersonalDeferredCommissionArea() != null)
		    detailList.addAll(((CopyObject)getAgentPersonalDeferredCommissionArea()).toDetailList(prefix + "AgentPersonalDeferredCommissionArea."));
        if (getAgentPersonalSalaryAllowanceArea() != null)
		    detailList.addAll(((CopyObject)getAgentPersonalSalaryAllowanceArea()).toDetailList(prefix + "AgentPersonalSalaryAllowanceArea."));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentPersonalMiscellaneousDeductions", getAgentPersonalMiscellaneousDeductions()));
        addDetail(prefix, "LastActivityDate", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentPersonalPayInformation", getAgentPersonalPayInformation()));
        addDetail(prefix, "TransitRoutingNumber", detailList);
        addDetail(prefix, "AccountNumber", detailList);
        addDetail(prefix, "PayNameCode", detailList);
        addDetail(prefix, "PayAddrCode", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentPersonalAchievementArea", getAgentPersonalAchievementArea()));
        addDetail(prefix, "UserArea1", detailList);
        addDetail(prefix, "UserArea2", detailList);
        addDetail(prefix, "CorpTaxNumber", detailList);
        addDetail(prefix, "CorpTaxSuffix", detailList);
        addDetail(prefix, "PendPrimAcctAdjustments", detailList);
        addDetail(prefix, "NetCommissionInd", detailList);
        addDetail(prefix, "NetCommEligibilityDate", detailList);
        addDetail(prefix, "RetainedCommBalance", detailList);
        addDetail(prefix, "MinCheckOverride", detailList);
        addDetail(prefix, "MinCheckOverrideInd", detailList);
        addDetail(prefix, "NextFileCode", detailList);
        addDetail(prefix, "RegionCode", detailList);
        addDetail(prefix, "SsnVerifyInd", detailList);
        addDetail(prefix, "TermAlert", detailList);
        addDetail(prefix, "AgentAprCount", detailList);
        addDetail(prefix, "AgentType", detailList);
        addDetail(prefix, "OverCtrNumber", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentPersonalBrokerDealerData", getAgentPersonalBrokerDealerData()));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentPersonalClientCentricData", getAgentPersonalClientCentricData()));
        addDetail(prefix, "PrefProdEffDate", detailList);
        addDetail(prefix, "PrefProdInd", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "CrdNumber", detailList);
        addDetail(prefix, "NasdLastVerDate", detailList);
        addDetail(prefix, "FieldLocation", detailList);
        addDetail(prefix, "TemplateInd", detailList);
        addDetail(prefix, "MaxPolAdvAmt", detailList);
        addDetail(prefix, "DistributionTblTermInd", detailList);
        addDetail(prefix, "ServiceDate", detailList);
        addDetail(prefix, "EoPolicyNumber", detailList);
        addDetail(prefix, "EoEffectiveDate", detailList);
        addDetail(prefix, "EoEndDate", detailList);
        addDetail(prefix, "NationalProdNo", detailList);
        addDetail(prefix, "EftInd", detailList);
        addDetail(prefix, "MprNickName", detailList);
        addDetail(prefix, "MprSpouseName", detailList);
        addDetail(prefix, "MprPodEligibility", detailList);
        addDetail(prefix, "PodExclusion", detailList);
        addDetail(prefix, "PriorPodAmount", detailList);
        addDetail(prefix, "PodOccurrences", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentPersonalAllocationArea", getAgentPersonalAllocationArea()));
        addDetail(prefix, "DebtMgmtGroupNum", detailList);
        addDetail(prefix, "DebtMgmtGroupInd", detailList);
        addDetail(prefix, "LangPref", detailList);
        addDetail(prefix, "MinEftOverride", detailList);
        addDetail(prefix, "MinEftOverrideInd", detailList);
        addDetail(prefix, "DoNotMail", detailList);
        addDetail(prefix, "AgentIdentifyNum", detailList);
        addDetail(prefix, "EntityId", detailList);
        addDetail(prefix, "SalesForceId", detailList);
        addDetail(prefix, "StatementInd", detailList);
        addDetail(prefix, "OriginalCompCode", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentPersonalAgentPlan", getAgentPersonalAgentPlan()));
        addDetail(prefix, "TrxPendingInd", detailList);
        addDetail(prefix, "DeductionCtr", detailList);
        addDetail(prefix, "AchievementCtr", detailList);
        addDetail(prefix, "SecAcctCtr", detailList);
        addDetail(prefix, "CltCentCtr", detailList);
        addDetail(prefix, "EcommerceCtr", detailList);
        addDetail(prefix, "PayInfoCtr", detailList);
        addDetail(prefix, "AgentPlanRecCtr", detailList);
        addDetail(prefix, "CascadingInd", detailList);
        addDetail(prefix, "AchieveCodeInd", detailList);
        addDetail(prefix, "AchieveDateInd", detailList);
        addDetail(prefix, "AchieveYearsInd", detailList);
        addDetail(prefix, "AgentStatusInd", detailList);
        addDetail(prefix, "TaxNumberInd", detailList);
        addDetail(prefix, "TaxSuffixInd", detailList);
        addDetail(prefix, "EffectiveDateInd", detailList);
        addDetail(prefix, "GenderCodeInd", detailList);
        addDetail(prefix, "PayNameCodeInd", detailList);
        addDetail(prefix, "ProducerTypeInd", detailList);
        addDetail(prefix, "NpnNumberInd", detailList);
        addDetail(prefix, "BrkDealerIdInd", detailList);
        addDetail(prefix, "CrdNumInd", detailList);
        addDetail(prefix, "NamePrefixInd", detailList);
        addDetail(prefix, "FirstNameInd", detailList);
        addDetail(prefix, "MiddleNameInd", detailList);
        addDetail(prefix, "LastNameInd", detailList);
        addDetail(prefix, "NameSuffixInd", detailList);
        addDetail(prefix, "CorpNameInd", detailList);
        addDetail(prefix, "AgencyNumberInd", detailList);
        addDetail(prefix, "RegionCodeInd", detailList);
        addDetail(prefix, "BirthDateInd", detailList);
        addDetail(prefix, "AddressLine1Ind", detailList);
        addDetail(prefix, "AddressLine2Ind", detailList);
        addDetail(prefix, "AddressLine3Ind", detailList);
        addDetail(prefix, "AddressLine4Ind", detailList);
        addDetail(prefix, "CityCodeInd", detailList);
        addDetail(prefix, "StateCodeInd", detailList);
        addDetail(prefix, "ZipPrefixInd", detailList);
        addDetail(prefix, "ZipSuffixInd", detailList);
        addDetail(prefix, "CountryCodeInd", detailList);
        addDetail(prefix, "FrequencyCodeInd", detailList);
        addDetail(prefix, "PaymentMethodInd", detailList);
        addDetail(prefix, "StatementMethodInd", detailList);
        addDetail(prefix, "TransRouteNumInd", detailList);
        addDetail(prefix, "AccountNumInd", detailList);
        addDetail(prefix, "MaxAdvBalInd", detailList);
        addDetail(prefix, "AdvIntRateInd", detailList);
        addDetail(prefix, "NetCommIndInd", detailList);
        addDetail(prefix, "NetCommEligDateInd", detailList);
        addDetail(prefix, "ProtCommLimitInd", detailList);
        addDetail(prefix, "MinCheckOrInd", detailList);
        addDetail(prefix, "HoldCodeInd", detailList);
        addDetail(prefix, "EmployeeIndInd", detailList);
        addDetail(prefix, "EoPolicyInd", detailList);
        addDetail(prefix, "EoStartDateInd", detailList);
        addDetail(prefix, "EoStopDateInd", detailList);
        addDetail(prefix, "UserArea1Ind", detailList);
        addDetail(prefix, "UserArea2Ind", detailList);
        addDetail(prefix, "InactiveBeginDateInd", detailList);
        addDetail(prefix, "InactiveEndDateInd", detailList);
        addDetail(prefix, "InactiveReasonCodeInd", detailList);
        addDetail(prefix, "TermDateInd", detailList);
        addDetail(prefix, "TermReasonCodeInd", detailList);
        addDetail(prefix, "PayAccountInd", detailList);
        addDetail(prefix, "NickNameInd", detailList);
        addDetail(prefix, "SpouseNameInd", detailList);
        addDetail(prefix, "PodEligibilityInd", detailList);
        addDetail(prefix, "PodExclusionInd", detailList);
        addDetail(prefix, "EftStatusInd", detailList);
        addDetail(prefix, "DebtMgmtGroupNumInd", detailList);
        addDetail(prefix, "ExcludeFromDebtMgmtInd", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("MasterAgentId", getMasterAgentId());
        builder.append("MasterCompanyCode", getMasterCompanyCode());
        builder.append("PersonalCompanyCode", getPersonalCompanyCode());
        builder.append("PersonalAgentId", getPersonalAgentId());
        builder.append("CompanyCode", getCompanyCode());
        builder.append("AgentId", getAgentId());
        builder.append("TemplateId", getTemplateId());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("TerminationDate", getTerminationDate());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("LastStatusChangeDate", getLastStatusChangeDate());
        builder.append("InactiveBeginDate", getInactiveBeginDate());
        builder.append("InactiveEndDate", getInactiveEndDate());
        builder.append("AgentStatus", getAgentStatus());
        builder.append("TaxNumber", getTaxNumber());
        builder.append("TaxSuffix", getTaxSuffix());
        builder.append("PayeeInd", getPayeeInd());
        builder.append("InactiveReasonCode", getInactiveReasonCode());
        builder.append("TerminationReasonCode", getTerminationReasonCode());
        builder.append("HoldCode", getHoldCode());
        builder.append("HoldEffectiveDate", getHoldEffectiveDate());
        builder.append("LastName", getLastName());
        builder.append("FirstName", getFirstName());
        builder.append("NamePrefix", getNamePrefix());
        builder.append("NameSuffix", getNameSuffix());
        builder.append("MiddleName", getMiddleName());
        builder.append("CompName", getCompName());
        builder.append("AddressLine1", getAddressLine1());
        builder.append("AddressLine2", getAddressLine2());
        builder.append("AddressLine3", getAddressLine3());
        builder.append("AddressLine4", getAddressLine4());
        builder.append("AddressLine5", getAddressLine5());
        builder.append("CityCode", getCityCode());
        builder.append("StateCode", getStateCode());
        builder.append("ZipPostalCode", getZipPostalCode());
        builder.append("ZipPrefix", getZipPrefix());
        builder.append("ZipSuffix", getZipSuffix());
        builder.append("CountryCode", getCountryCode());
        builder.append("SexCode", getSexCode());
        builder.append("BirthDate", getBirthDate());
        builder.append("MprPayNameCode", getMprPayNameCode());
        builder.append("CorporateName", getCorporateName());
        builder.append("EmployeeInd", getEmployeeInd());
        builder.append("AgencyNumber", getAgencyNumber());
        builder.append("PrimDebitBalEffectDate", getPrimDebitBalEffectDate());
        builder.append("AdvanceBalance", getAdvanceBalance());
        builder.append("AdvanceInterestRateCode", getAdvanceInterestRateCode());
        builder.append("AdvanceInterestCalcDate", getAdvanceInterestCalcDate());
        builder.append("PendingAdvanceBalance", getPendingAdvanceBalance());
        builder.append("PendingAdvanceCredits", getPendingAdvanceCredits());
        builder.append("MaximumAdvanceBalance", getMaximumAdvanceBalance());
        builder.append("ProtectedCommissionLimit", getProtectedCommissionLimit());
        builder.append("AccountBalance1", getAccountBalance1());
        builder.append("SecDebitBalEffectDate1", getSecDebitBalEffectDate1());
        builder.append("PayoffType1", getPayoffType1());
        builder.append("PayoffRule1", getPayoffRule1());
        builder.append("PayoffDefinition1", getPayoffDefinition1());
        builder.append("PayoffAmtPct1", getPayoffAmtPct1());
        builder.append("FrequencyCode1", getFrequencyCode1());
        builder.append("NextPayoffDate1", getNextPayoffDate1());
        builder.append("LastInterestCalcDate1", getLastInterestCalcDate1());
        builder.append("InterestRateCode1", getInterestRateCode1());
        builder.append("AccountBalance2", getAccountBalance2());
        builder.append("SecDebitBalEffectDate2", getSecDebitBalEffectDate2());
        builder.append("PayoffType2", getPayoffType2());
        builder.append("PayoffRule2", getPayoffRule2());
        builder.append("PayoffDefinition2", getPayoffDefinition2());
        builder.append("PayoffAmtPct2", getPayoffAmtPct2());
        builder.append("FrequencyCode2", getFrequencyCode2());
        builder.append("NextPayoffDate2", getNextPayoffDate2());
        builder.append("LastInterestCalcDate2", getLastInterestCalcDate2());
        builder.append("InterestRateCode2", getInterestRateCode2());
        builder.append("AgentPersonalDeferredCommissionArea", getAgentPersonalDeferredCommissionArea());
        builder.append("AgentPersonalSalaryAllowanceArea", getAgentPersonalSalaryAllowanceArea());
        builder.append("AgentPersonalMiscellaneousDeductions", getAgentPersonalMiscellaneousDeductions());
        builder.append("LastActivityDate", getLastActivityDate());
        builder.append("AgentPersonalPayInformation", getAgentPersonalPayInformation());
        builder.append("TransitRoutingNumber", getTransitRoutingNumber());
        builder.append("AccountNumber", getAccountNumber());
        builder.append("PayNameCode", getPayNameCode());
        builder.append("PayAddrCode", getPayAddrCode());
        builder.append("AgentPersonalAchievementArea", getAgentPersonalAchievementArea());
        builder.append("UserArea1", getUserArea1());
        builder.append("UserArea2", getUserArea2());
        builder.append("CorpTaxNumber", getCorpTaxNumber());
        builder.append("CorpTaxSuffix", getCorpTaxSuffix());
        builder.append("PendPrimAcctAdjustments", getPendPrimAcctAdjustments());
        builder.append("NetCommissionInd", getNetCommissionInd());
        builder.append("NetCommEligibilityDate", getNetCommEligibilityDate());
        builder.append("RetainedCommBalance", getRetainedCommBalance());
        builder.append("MinCheckOverride", getMinCheckOverride());
        builder.append("MinCheckOverrideInd", getMinCheckOverrideInd());
        builder.append("NextFileCode", getNextFileCode());
        builder.append("RegionCode", getRegionCode());
        builder.append("SsnVerifyInd", getSsnVerifyInd());
        builder.append("TermAlert", getTermAlert());
        builder.append("AgentAprCount", getAgentAprCount());
        builder.append("AgentType", getAgentType());
        builder.append("OverCtrNumber", getOverCtrNumber());
        builder.append("AgentPersonalBrokerDealerData", getAgentPersonalBrokerDealerData());
        builder.append("AgentPersonalClientCentricData", getAgentPersonalClientCentricData());
        builder.append("PrefProdEffDate", getPrefProdEffDate());
        builder.append("PrefProdInd", getPrefProdInd());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("CrdNumber", getCrdNumber());
        builder.append("NasdLastVerDate", getNasdLastVerDate());
        builder.append("FieldLocation", getFieldLocation());
        builder.append("TemplateInd", getTemplateInd());
        builder.append("MaxPolAdvAmt", getMaxPolAdvAmt());
        builder.append("DistributionTblTermInd", getDistributionTblTermInd());
        builder.append("ServiceDate", getServiceDate());
        builder.append("EoPolicyNumber", getEoPolicyNumber());
        builder.append("EoEffectiveDate", getEoEffectiveDate());
        builder.append("EoEndDate", getEoEndDate());
        builder.append("NationalProdNo", getNationalProdNo());
        builder.append("EftInd", getEftInd());
        builder.append("MprNickName", getMprNickName());
        builder.append("MprSpouseName", getMprSpouseName());
        builder.append("MprPodEligibility", getMprPodEligibility());
        builder.append("PodExclusion", getPodExclusion());
        builder.append("PriorPodAmount", getPriorPodAmount());
        builder.append("PodOccurrences", getPodOccurrences());
        builder.append("AgentPersonalAllocationArea", getAgentPersonalAllocationArea());
        builder.append("DebtMgmtGroupNum", getDebtMgmtGroupNum());
        builder.append("DebtMgmtGroupInd", getDebtMgmtGroupInd());
        builder.append("LangPref", getLangPref());
        builder.append("MinEftOverride", getMinEftOverride());
        builder.append("MinEftOverrideInd", getMinEftOverrideInd());
        builder.append("DoNotMail", getDoNotMail());
        builder.append("AgentIdentifyNum", getAgentIdentifyNum());
        builder.append("EntityId", getEntityId());
        builder.append("SalesForceId", getSalesForceId());
        builder.append("StatementInd", getStatementInd());
        builder.append("OriginalCompCode", getOriginalCompCode());
        builder.append("AgentPersonalAgentPlan", getAgentPersonalAgentPlan());
        builder.append("TrxPendingInd", getTrxPendingInd());
        builder.append("DeductionCtr", getDeductionCtr());
        builder.append("AchievementCtr", getAchievementCtr());
        builder.append("SecAcctCtr", getSecAcctCtr());
        builder.append("CltCentCtr", getCltCentCtr());
        builder.append("EcommerceCtr", getEcommerceCtr());
        builder.append("PayInfoCtr", getPayInfoCtr());
        builder.append("AgentPlanRecCtr", getAgentPlanRecCtr());
        builder.append("CascadingInd", getCascadingInd());
        builder.append("AchieveCodeInd", getAchieveCodeInd());
        builder.append("AchieveDateInd", getAchieveDateInd());
        builder.append("AchieveYearsInd", getAchieveYearsInd());
        builder.append("AgentStatusInd", getAgentStatusInd());
        builder.append("TaxNumberInd", getTaxNumberInd());
        builder.append("TaxSuffixInd", getTaxSuffixInd());
        builder.append("EffectiveDateInd", getEffectiveDateInd());
        builder.append("GenderCodeInd", getGenderCodeInd());
        builder.append("PayNameCodeInd", getPayNameCodeInd());
        builder.append("ProducerTypeInd", getProducerTypeInd());
        builder.append("NpnNumberInd", getNpnNumberInd());
        builder.append("BrkDealerIdInd", getBrkDealerIdInd());
        builder.append("CrdNumInd", getCrdNumInd());
        builder.append("NamePrefixInd", getNamePrefixInd());
        builder.append("FirstNameInd", getFirstNameInd());
        builder.append("MiddleNameInd", getMiddleNameInd());
        builder.append("LastNameInd", getLastNameInd());
        builder.append("NameSuffixInd", getNameSuffixInd());
        builder.append("CorpNameInd", getCorpNameInd());
        builder.append("AgencyNumberInd", getAgencyNumberInd());
        builder.append("RegionCodeInd", getRegionCodeInd());
        builder.append("BirthDateInd", getBirthDateInd());
        builder.append("AddressLine1Ind", getAddressLine1Ind());
        builder.append("AddressLine2Ind", getAddressLine2Ind());
        builder.append("AddressLine3Ind", getAddressLine3Ind());
        builder.append("AddressLine4Ind", getAddressLine4Ind());
        builder.append("CityCodeInd", getCityCodeInd());
        builder.append("StateCodeInd", getStateCodeInd());
        builder.append("ZipPrefixInd", getZipPrefixInd());
        builder.append("ZipSuffixInd", getZipSuffixInd());
        builder.append("CountryCodeInd", getCountryCodeInd());
        builder.append("FrequencyCodeInd", getFrequencyCodeInd());
        builder.append("PaymentMethodInd", getPaymentMethodInd());
        builder.append("StatementMethodInd", getStatementMethodInd());
        builder.append("TransRouteNumInd", getTransRouteNumInd());
        builder.append("AccountNumInd", getAccountNumInd());
        builder.append("MaxAdvBalInd", getMaxAdvBalInd());
        builder.append("AdvIntRateInd", getAdvIntRateInd());
        builder.append("NetCommIndInd", getNetCommIndInd());
        builder.append("NetCommEligDateInd", getNetCommEligDateInd());
        builder.append("ProtCommLimitInd", getProtCommLimitInd());
        builder.append("MinCheckOrInd", getMinCheckOrInd());
        builder.append("HoldCodeInd", getHoldCodeInd());
        builder.append("EmployeeIndInd", getEmployeeIndInd());
        builder.append("EoPolicyInd", getEoPolicyInd());
        builder.append("EoStartDateInd", getEoStartDateInd());
        builder.append("EoStopDateInd", getEoStopDateInd());
        builder.append("UserArea1Ind", getUserArea1Ind());
        builder.append("UserArea2Ind", getUserArea2Ind());
        builder.append("InactiveBeginDateInd", getInactiveBeginDateInd());
        builder.append("InactiveEndDateInd", getInactiveEndDateInd());
        builder.append("InactiveReasonCodeInd", getInactiveReasonCodeInd());
        builder.append("TermDateInd", getTermDateInd());
        builder.append("TermReasonCodeInd", getTermReasonCodeInd());
        builder.append("PayAccountInd", getPayAccountInd());
        builder.append("NickNameInd", getNickNameInd());
        builder.append("SpouseNameInd", getSpouseNameInd());
        builder.append("PodEligibilityInd", getPodEligibilityInd());
        builder.append("PodExclusionInd", getPodExclusionInd());
        builder.append("EftStatusInd", getEftStatusInd());
        builder.append("DebtMgmtGroupNumInd", getDebtMgmtGroupNumInd());
        builder.append("ExcludeFromDebtMgmtInd", getExcludeFromDebtMgmtInd());
        return builder.toString();
	}
}
