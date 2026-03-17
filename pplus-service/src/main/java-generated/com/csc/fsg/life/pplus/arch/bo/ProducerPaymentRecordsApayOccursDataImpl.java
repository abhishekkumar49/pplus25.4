package com.csc.fsg.life.pplus.arch.bo;

import java.io.*;
import java.util.*;


import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.pplus.producer.bo.*;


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
public class ProducerPaymentRecordsApayOccursDataImpl extends BaseBusinessObject implements ProducerPaymentRecordsApayOccursData {

	protected String policyNumber;
	protected Date effectiveDate;
	protected Date processDate;
	protected String paymentSource;
	protected String writingAgentId;
	protected Double realAmountPaid;
	protected String writingAgentProf;
	protected Double otherRealAmount;
	protected String agentNumberEarn;
	protected String paymentAccount;
	protected String DebitCreditCode;
	protected String coverageSeqNo;
	protected String paidAgentId;
	protected String paidAgentLevel;
	protected String origTrxCode;
	protected String payDescription;
	protected String advancePlanCode;
	protected String reversalCode;
	protected String commPercentSpl;
	protected String covPlanCode;
	protected String bonusPlanId;
	protected String pctPaid;
	protected Double premiumAmount;
	protected Double basisAmount;
	protected String commRate;
	protected String entryDefCode;
	protected String skipCalculationsInd;
	protected String duration;
	protected String issueState;
	protected String paidAgentNumber;
	protected String paySubordAgent;
	protected String checkDate;
	protected String checkNumber;
	protected String tradePartIdNum;
	protected String clearinghouseName;
	protected String tradePrtCtlNum;
	protected String clearCtlNum;
	protected String applCtlNum;
	protected String admnPostNumber;
	protected String regionNumber;
	protected String contractType;
	protected String vestingPercent;
	protected String numberOfLives;
	protected String earningsDirectionInd;
	protected String distribAcctId;
	protected Double flexCompPctSplit;
	protected String withholdingState1;
	protected String withholdingState2;
	protected String withholdingState3;
	protected String withholdingState4;
	protected String withholdingState5;
	protected String cbrcCode;
	protected String teamId;

    /**
     *  Set the value of policyNumber
     */
	public void setPolicyNumber(String value)
	{
		policyNumber = value;
	}
	
	/**
	 *  Get the value of policyNumber
 	 */
	public String getPolicyNumber()
	{
		return policyNumber;
	}
    /**
     *  Set the value of effectiveDate
     */
	public void setEffectiveDate(Date value)
	{
		effectiveDate = value;
	}
	
	/**
	 *  Get the value of effectiveDate
 	 */
	public Date getEffectiveDate()
	{
		return effectiveDate;
	}
    /**
     *  Set the value of processDate
     */
	public void setProcessDate(Date value)
	{
		processDate = value;
	}
	
	/**
	 *  Get the value of processDate
 	 */
	public Date getProcessDate()
	{
		return processDate;
	}
    /**
     *  Set the value of paymentSource
     */
	public void setPaymentSource(String value)
	{
		paymentSource = value;
	}
	
	/**
	 *  Get the value of paymentSource
 	 */
	public String getPaymentSource()
	{
		return paymentSource;
	}
    /**
     *  Set the value of writingAgentId
     */
	public void setWritingAgentId(String value)
	{
		writingAgentId = value;
	}
	
	/**
	 *  Get the value of writingAgentId
 	 */
	public String getWritingAgentId()
	{
		return writingAgentId;
	}
    /**
     *  Set the value of realAmountPaid
     */
	public void setRealAmountPaid(Double value)
	{
		realAmountPaid = value;
	}
	
	/**
	 *  Get the value of realAmountPaid
 	 */
	public Double getRealAmountPaid()
	{
		return realAmountPaid;
	}
    /**
     *  Set the value of writingAgentProf
     */
	public void setWritingAgentProf(String value)
	{
		writingAgentProf = value;
	}
	
	/**
	 *  Get the value of writingAgentProf
 	 */
	public String getWritingAgentProf()
	{
		return writingAgentProf;
	}
    /**
     *  Set the value of otherRealAmount
     */
	public void setOtherRealAmount(Double value)
	{
		otherRealAmount = value;
	}
	
	/**
	 *  Get the value of otherRealAmount
 	 */
	public Double getOtherRealAmount()
	{
		return otherRealAmount;
	}
    /**
     *  Set the value of agentNumberEarn
     */
	public void setAgentNumberEarn(String value)
	{
		agentNumberEarn = value;
	}
	
	/**
	 *  Get the value of agentNumberEarn
 	 */
	public String getAgentNumberEarn()
	{
		return agentNumberEarn;
	}
    /**
     *  Set the value of paymentAccount
     */
	public void setPaymentAccount(String value)
	{
		paymentAccount = value;
	}
	
	/**
	 *  Get the value of paymentAccount
 	 */
	public String getPaymentAccount()
	{
		return paymentAccount;
	}
    /**
     *  Set the value of DebitCreditCode
     */
	public void setDebitCreditCode(String value)
	{
		DebitCreditCode = value;
	}
	
	/**
	 *  Get the value of DebitCreditCode
 	 */
	public String getDebitCreditCode()
	{
		return DebitCreditCode;
	}
    /**
     *  Set the value of coverageSeqNo
     */
	public void setCoverageSeqNo(String value)
	{
		coverageSeqNo = value;
	}
	
	/**
	 *  Get the value of coverageSeqNo
 	 */
	public String getCoverageSeqNo()
	{
		return coverageSeqNo;
	}
    /**
     *  Set the value of paidAgentId
     */
	public void setPaidAgentId(String value)
	{
		paidAgentId = value;
	}
	
	/**
	 *  Get the value of paidAgentId
 	 */
	public String getPaidAgentId()
	{
		return paidAgentId;
	}
    /**
     *  Set the value of paidAgentLevel
     */
	public void setPaidAgentLevel(String value)
	{
		paidAgentLevel = value;
	}
	
	/**
	 *  Get the value of paidAgentLevel
 	 */
	public String getPaidAgentLevel()
	{
		return paidAgentLevel;
	}
    /**
     *  Set the value of origTrxCode
     */
	public void setOrigTrxCode(String value)
	{
		origTrxCode = value;
	}
	
	/**
	 *  Get the value of origTrxCode
 	 */
	public String getOrigTrxCode()
	{
		return origTrxCode;
	}
    /**
     *  Set the value of payDescription
     */
	public void setPayDescription(String value)
	{
		payDescription = value;
	}
	
	/**
	 *  Get the value of payDescription
 	 */
	public String getPayDescription()
	{
		return payDescription;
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
     *  Set the value of reversalCode
     */
	public void setReversalCode(String value)
	{
		reversalCode = value;
	}
	
	/**
	 *  Get the value of reversalCode
 	 */
	public String getReversalCode()
	{
		return reversalCode;
	}
    /**
     *  Set the value of commPercentSpl
     */
	public void setCommPercentSpl(String value)
	{
		commPercentSpl = value;
	}
	
	/**
	 *  Get the value of commPercentSpl
 	 */
	public String getCommPercentSpl()
	{
		return commPercentSpl;
	}
    /**
     *  Set the value of covPlanCode
     */
	public void setCovPlanCode(String value)
	{
		covPlanCode = value;
	}
	
	/**
	 *  Get the value of covPlanCode
 	 */
	public String getCovPlanCode()
	{
		return covPlanCode;
	}
    /**
     *  Set the value of bonusPlanId
     */
	public void setBonusPlanId(String value)
	{
		bonusPlanId = value;
	}
	
	/**
	 *  Get the value of bonusPlanId
 	 */
	public String getBonusPlanId()
	{
		return bonusPlanId;
	}
    /**
     *  Set the value of pctPaid
     */
	public void setPctPaid(String value)
	{
		pctPaid = value;
	}
	
	/**
	 *  Get the value of pctPaid
 	 */
	public String getPctPaid()
	{
		return pctPaid;
	}
    /**
     *  Set the value of premiumAmount
     */
	public void setPremiumAmount(Double value)
	{
		premiumAmount = value;
	}
	
	/**
	 *  Get the value of premiumAmount
 	 */
	public Double getPremiumAmount()
	{
		return premiumAmount;
	}
    /**
     *  Set the value of basisAmount
     */
	public void setBasisAmount(Double value)
	{
		basisAmount = value;
	}
	
	/**
	 *  Get the value of basisAmount
 	 */
	public Double getBasisAmount()
	{
		return basisAmount;
	}
    /**
     *  Set the value of commRate
     */
	public void setCommRate(String value)
	{
		commRate = value;
	}
	
	/**
	 *  Get the value of commRate
 	 */
	public String getCommRate()
	{
		return commRate;
	}
    /**
     *  Set the value of entryDefCode
     */
	public void setEntryDefCode(String value)
	{
		entryDefCode = value;
	}
	
	/**
	 *  Get the value of entryDefCode
 	 */
	public String getEntryDefCode()
	{
		return entryDefCode;
	}
    /**
     *  Set the value of skipCalculationsInd
     */
	public void setSkipCalculationsInd(String value)
	{
		skipCalculationsInd = value;
	}
	
	/**
	 *  Get the value of skipCalculationsInd
 	 */
	public String getSkipCalculationsInd()
	{
		return skipCalculationsInd;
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
     *  Set the value of paidAgentNumber
     */
	public void setPaidAgentNumber(String value)
	{
		paidAgentNumber = value;
	}
	
	/**
	 *  Get the value of paidAgentNumber
 	 */
	public String getPaidAgentNumber()
	{
		return paidAgentNumber;
	}
    /**
     *  Set the value of paySubordAgent
     */
	public void setPaySubordAgent(String value)
	{
		paySubordAgent = value;
	}
	
	/**
	 *  Get the value of paySubordAgent
 	 */
	public String getPaySubordAgent()
	{
		return paySubordAgent;
	}
    /**
     *  Set the value of checkDate
     */
	public void setCheckDate(String value)
	{
		checkDate = value;
	}
	
	/**
	 *  Get the value of checkDate
 	 */
	public String getCheckDate()
	{
		return checkDate;
	}
    /**
     *  Set the value of checkNumber
     */
	public void setCheckNumber(String value)
	{
		checkNumber = value;
	}
	
	/**
	 *  Get the value of checkNumber
 	 */
	public String getCheckNumber()
	{
		return checkNumber;
	}
    /**
     *  Set the value of tradePartIdNum
     */
	public void setTradePartIdNum(String value)
	{
		tradePartIdNum = value;
	}
	
	/**
	 *  Get the value of tradePartIdNum
 	 */
	public String getTradePartIdNum()
	{
		return tradePartIdNum;
	}
    /**
     *  Set the value of clearinghouseName
     */
	public void setClearinghouseName(String value)
	{
		clearinghouseName = value;
	}
	
	/**
	 *  Get the value of clearinghouseName
 	 */
	public String getClearinghouseName()
	{
		return clearinghouseName;
	}
    /**
     *  Set the value of tradePrtCtlNum
     */
	public void setTradePrtCtlNum(String value)
	{
		tradePrtCtlNum = value;
	}
	
	/**
	 *  Get the value of tradePrtCtlNum
 	 */
	public String getTradePrtCtlNum()
	{
		return tradePrtCtlNum;
	}
    /**
     *  Set the value of clearCtlNum
     */
	public void setClearCtlNum(String value)
	{
		clearCtlNum = value;
	}
	
	/**
	 *  Get the value of clearCtlNum
 	 */
	public String getClearCtlNum()
	{
		return clearCtlNum;
	}
    /**
     *  Set the value of applCtlNum
     */
	public void setApplCtlNum(String value)
	{
		applCtlNum = value;
	}
	
	/**
	 *  Get the value of applCtlNum
 	 */
	public String getApplCtlNum()
	{
		return applCtlNum;
	}
    /**
     *  Set the value of admnPostNumber
     */
	public void setAdmnPostNumber(String value)
	{
		admnPostNumber = value;
	}
	
	/**
	 *  Get the value of admnPostNumber
 	 */
	public String getAdmnPostNumber()
	{
		return admnPostNumber;
	}
    /**
     *  Set the value of regionNumber
     */
	public void setRegionNumber(String value)
	{
		regionNumber = value;
	}
	
	/**
	 *  Get the value of regionNumber
 	 */
	public String getRegionNumber()
	{
		return regionNumber;
	}
    /**
     *  Set the value of contractType
     */
	public void setContractType(String value)
	{
		contractType = value;
	}
	
	/**
	 *  Get the value of contractType
 	 */
	public String getContractType()
	{
		return contractType;
	}
    /**
     *  Set the value of vestingPercent
     */
	public void setVestingPercent(String value)
	{
		vestingPercent = value;
	}
	
	/**
	 *  Get the value of vestingPercent
 	 */
	public String getVestingPercent()
	{
		return vestingPercent;
	}
    /**
     *  Set the value of numberOfLives
     */
	public void setNumberOfLives(String value)
	{
		numberOfLives = value;
	}
	
	/**
	 *  Get the value of numberOfLives
 	 */
	public String getNumberOfLives()
	{
		return numberOfLives;
	}
    /**
     *  Set the value of earningsDirectionInd
     */
	public void setEarningsDirectionInd(String value)
	{
		earningsDirectionInd = value;
	}
	
	/**
	 *  Get the value of earningsDirectionInd
 	 */
	public String getEarningsDirectionInd()
	{
		return earningsDirectionInd;
	}
    /**
     *  Set the value of distribAcctId
     */
	public void setDistribAcctId(String value)
	{
		distribAcctId = value;
	}
	
	/**
	 *  Get the value of distribAcctId
 	 */
	public String getDistribAcctId()
	{
		return distribAcctId;
	}
    /**
     *  Set the value of flexCompPctSplit
     */
	public void setFlexCompPctSplit(Double value)
	{
		flexCompPctSplit = value;
	}
	
	/**
	 *  Get the value of flexCompPctSplit
 	 */
	public Double getFlexCompPctSplit()
	{
		return flexCompPctSplit;
	}
    /**
     *  Set the value of withholdingState1
     */
	public void setWithholdingState1(String value)
	{
		withholdingState1 = value;
	}
	
	/**
	 *  Get the value of withholdingState1
 	 */
	public String getWithholdingState1()
	{
		return withholdingState1;
	}
    /**
     *  Set the value of withholdingState2
     */
	public void setWithholdingState2(String value)
	{
		withholdingState2 = value;
	}
	
	/**
	 *  Get the value of withholdingState2
 	 */
	public String getWithholdingState2()
	{
		return withholdingState2;
	}
    /**
     *  Set the value of withholdingState3
     */
	public void setWithholdingState3(String value)
	{
		withholdingState3 = value;
	}
	
	/**
	 *  Get the value of withholdingState3
 	 */
	public String getWithholdingState3()
	{
		return withholdingState3;
	}
    /**
     *  Set the value of withholdingState4
     */
	public void setWithholdingState4(String value)
	{
		withholdingState4 = value;
	}
	
	/**
	 *  Get the value of withholdingState4
 	 */
	public String getWithholdingState4()
	{
		return withholdingState4;
	}
    /**
     *  Set the value of withholdingState5
     */
	public void setWithholdingState5(String value)
	{
		withholdingState5 = value;
	}
	
	/**
	 *  Get the value of withholdingState5
 	 */
	public String getWithholdingState5()
	{
		return withholdingState5;
	}
    /**
     *  Set the value of cbrcCode
     */
	public void setCbrcCode(String value)
	{
		cbrcCode = value;
	}
	
	/**
	 *  Get the value of cbrcCode
 	 */
	public String getCbrcCode()
	{
		return cbrcCode;
	}
    /**
     *  Set the value of teamId
     */
	public void setTeamId(String value)
	{
		teamId = value;
	}
	
	/**
	 *  Get the value of teamId
 	 */
	public String getTeamId()
	{
		return teamId;
	}

}