package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.meta.MaskingMetadata.MaskOptionType;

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
public interface ProducerPaymentRecordsApayOccursData extends UserContextAware {
	
	/**
	 *  Set the value of policyNumber
	 */
	public void setPolicyNumber(String value);
	
	/**
	 *  Get the value of policyNumber
	 */
    @MetaData (size=11, required=false)
	public String getPolicyNumber();
	/**
	 *  Set the value of effectiveDate
	 */
	public void setEffectiveDate(Date value);
	
	/**
	 *  Get the value of effectiveDate
	 */
    @MetaData (size=8, required=false)
	public Date getEffectiveDate();
	/**
	 *  Set the value of processDate
	 */
	public void setProcessDate(Date value);
	
	/**
	 *  Get the value of processDate
	 */
    @MetaData (size=8, required=false)
	public Date getProcessDate();
	/**
	 *  Set the value of paymentSource
	 */
	public void setPaymentSource(String value);
	
	/**
	 *  Get the value of paymentSource
	 */
    @MetaData (size=11, required=false)
	public String getPaymentSource();
	/**
	 *  Set the value of writingAgentId
	 */
	public void setWritingAgentId(String value);
	
	/**
	 *  Get the value of writingAgentId
	 */
    @MetaData (size=11, required=false)
	public String getWritingAgentId();
	/**
	 *  Set the value of realAmountPaid
	 */
	public void setRealAmountPaid(Double value);
	
	/**
	 *  Get the value of realAmountPaid
	 */
    @MetaData (size=6, required=false)
	public Double getRealAmountPaid();
	/**
	 *  Set the value of writingAgentProf
	 */
	public void setWritingAgentProf(String value);
	
	/**
	 *  Get the value of writingAgentProf
	 */
    @MetaData (size=10, required=false)
	public String getWritingAgentProf();
	/**
	 *  Set the value of otherRealAmount
	 */
	public void setOtherRealAmount(Double value);
	
	/**
	 *  Get the value of otherRealAmount
	 */
    @MetaData (size=6, required=false)
	public Double getOtherRealAmount();
	/**
	 *  Set the value of agentNumberEarn
	 */
	public void setAgentNumberEarn(String value);
	
	/**
	 *  Get the value of agentNumberEarn
	 */
    @MetaData (size=13, required=false)
	public String getAgentNumberEarn();
	/**
	 *  Set the value of paymentAccount
	 */
	public void setPaymentAccount(String value);
	
	/**
	 *  Get the value of paymentAccount
	 */
    @MetaData (size=10, required=false)
	public String getPaymentAccount();
	/**
	 *  Set the value of DebitCreditCode
	 */
	public void setDebitCreditCode(String value);
	
	/**
	 *  Get the value of DebitCreditCode
	 */
    @MetaData (size=1, required=false)
	public String getDebitCreditCode();
	/**
	 *  Set the value of coverageSeqNo
	 */
	public void setCoverageSeqNo(String value);
	
	/**
	 *  Get the value of coverageSeqNo
	 */
    @MetaData (size=10, required=false)
	public String getCoverageSeqNo();
	/**
	 *  Set the value of paidAgentId
	 */
	public void setPaidAgentId(String value);
	
	/**
	 *  Get the value of paidAgentId
	 */
    @MetaData (size=10, required=false)
	public String getPaidAgentId();
	/**
	 *  Set the value of paidAgentLevel
	 */
	public void setPaidAgentLevel(String value);
	
	/**
	 *  Get the value of paidAgentLevel
	 */
    @MetaData (size=10, required=false)
	public String getPaidAgentLevel();
	/**
	 *  Set the value of origTrxCode
	 */
	public void setOrigTrxCode(String value);
	
	/**
	 *  Get the value of origTrxCode
	 */
    @MetaData (size=11, required=false)
	public String getOrigTrxCode();
	/**
	 *  Set the value of payDescription
	 */
	public void setPayDescription(String value);
	
	/**
	 *  Get the value of payDescription
	 */
    @MetaData (size=11, required=false)
	public String getPayDescription();
	/**
	 *  Set the value of advancePlanCode
	 */
	public void setAdvancePlanCode(String value);
	
	/**
	 *  Get the value of advancePlanCode
	 */
    @MetaData (size=11, required=false)
	public String getAdvancePlanCode();
	/**
	 *  Set the value of reversalCode
	 */
	public void setReversalCode(String value);
	
	/**
	 *  Get the value of reversalCode
	 */
    @MetaData (size=1, required=false)
	public String getReversalCode();
	/**
	 *  Set the value of commPercentSpl
	 */
	public void setCommPercentSpl(String value);
	
	/**
	 *  Get the value of commPercentSpl
	 */
    @MetaData (size=6, required=false)
	public String getCommPercentSpl();
	/**
	 *  Set the value of covPlanCode
	 */
	public void setCovPlanCode(String value);
	
	/**
	 *  Get the value of covPlanCode
	 */
    @MetaData (size=11, required=false)
	public String getCovPlanCode();
	/**
	 *  Set the value of bonusPlanId
	 */
	public void setBonusPlanId(String value);
	
	/**
	 *  Get the value of bonusPlanId
	 */
    @MetaData (size=10, required=false)
	public String getBonusPlanId();
	/**
	 *  Set the value of pctPaid
	 */
	public void setPctPaid(String value);
	
	/**
	 *  Get the value of pctPaid
	 */
    @MetaData (size=10, required=false)
	public String getPctPaid();
	/**
	 *  Set the value of premiumAmount
	 */
	public void setPremiumAmount(Double value);
	
	/**
	 *  Get the value of premiumAmount
	 */
    @MetaData (size=11, required=false)
	public Double getPremiumAmount();
	/**
	 *  Set the value of basisAmount
	 */
	public void setBasisAmount(Double value);
	
	/**
	 *  Get the value of basisAmount
	 */
    @MetaData (size=6, required=false)
	public Double getBasisAmount();
	/**
	 *  Set the value of commRate
	 */
	public void setCommRate(String value);
	
	/**
	 *  Get the value of commRate
	 */
    @MetaData (size=10, required=false)
	public String getCommRate();
	/**
	 *  Set the value of entryDefCode
	 */
	public void setEntryDefCode(String value);
	
	/**
	 *  Get the value of entryDefCode
	 */
    @MetaData (size=10, required=false)
	public String getEntryDefCode();
	/**
	 *  Set the value of skipCalculationsInd
	 */
	public void setSkipCalculationsInd(String value);
	
	/**
	 *  Get the value of skipCalculationsInd
	 */
    @MetaData (size=1, required=false)
	public String getSkipCalculationsInd();
	/**
	 *  Set the value of duration
	 */
	public void setDuration(String value);
	
	/**
	 *  Get the value of duration
	 */
    @MetaData (size=10, required=false)
	public String getDuration();
	/**
	 *  Set the value of issueState
	 */
	public void setIssueState(String value);
	
	/**
	 *  Get the value of issueState
	 */
    @MetaData (size=11, required=false)
	public String getIssueState();
	/**
	 *  Set the value of paidAgentNumber
	 */
	public void setPaidAgentNumber(String value);
	
	/**
	 *  Get the value of paidAgentNumber
	 */
    @MetaData (size=6, required=false)
	public String getPaidAgentNumber();
	/**
	 *  Set the value of paySubordAgent
	 */
	public void setPaySubordAgent(String value);
	
	/**
	 *  Get the value of paySubordAgent
	 */
    @MetaData (size=10, required=false)
	public String getPaySubordAgent();
	/**
	 *  Set the value of checkDate
	 */
	public void setCheckDate(String value);
	
	/**
	 *  Get the value of checkDate
	 */
    @MetaData (size=1, required=false)
	public String getCheckDate();
	/**
	 *  Set the value of checkNumber
	 */
	public void setCheckNumber(String value);
	
	/**
	 *  Get the value of checkNumber
	 */
    @MetaData (size=11, required=false)
	public String getCheckNumber();
	/**
	 *  Set the value of tradePartIdNum
	 */
	public void setTradePartIdNum(String value);
	
	/**
	 *  Get the value of tradePartIdNum
	 */
    @MetaData (size=11, required=false)
	public String getTradePartIdNum();
	/**
	 *  Set the value of clearinghouseName
	 */
	public void setClearinghouseName(String value);
	
	/**
	 *  Get the value of clearinghouseName
	 */
    @MetaData (size=6, required=false)
	public String getClearinghouseName();
	/**
	 *  Set the value of tradePrtCtlNum
	 */
	public void setTradePrtCtlNum(String value);
	
	/**
	 *  Get the value of tradePrtCtlNum
	 */
    @MetaData (size=10, required=false)
	public String getTradePrtCtlNum();
	/**
	 *  Set the value of clearCtlNum
	 */
	public void setClearCtlNum(String value);
	
	/**
	 *  Get the value of clearCtlNum
	 */
    @MetaData (size=10, required=false)
	public String getClearCtlNum();
	/**
	 *  Set the value of applCtlNum
	 */
	public void setApplCtlNum(String value);
	
	/**
	 *  Get the value of applCtlNum
	 */
    @MetaData (size=11, required=false)
	public String getApplCtlNum();
	/**
	 *  Set the value of admnPostNumber
	 */
	public void setAdmnPostNumber(String value);
	
	/**
	 *  Get the value of admnPostNumber
	 */
    @MetaData (size=10, required=false)
	public String getAdmnPostNumber();
	/**
	 *  Set the value of regionNumber
	 */
	public void setRegionNumber(String value);
	
	/**
	 *  Get the value of regionNumber
	 */
    @MetaData (size=10, required=false)
	public String getRegionNumber();
	/**
	 *  Set the value of contractType
	 */
	public void setContractType(String value);
	
	/**
	 *  Get the value of contractType
	 */
    @MetaData (size=11, required=false)
	public String getContractType();
	/**
	 *  Set the value of vestingPercent
	 */
	public void setVestingPercent(String value);
	
	/**
	 *  Get the value of vestingPercent
	 */
    @MetaData (size=10, required=false)
	public String getVestingPercent();
	/**
	 *  Set the value of numberOfLives
	 */
	public void setNumberOfLives(String value);
	
	/**
	 *  Get the value of numberOfLives
	 */
    @MetaData (size=1, required=false)
	public String getNumberOfLives();
	/**
	 *  Set the value of earningsDirectionInd
	 */
	public void setEarningsDirectionInd(String value);
	
	/**
	 *  Get the value of earningsDirectionInd
	 */
    @MetaData (size=1, required=false)
	public String getEarningsDirectionInd();
	/**
	 *  Set the value of distribAcctId
	 */
	public void setDistribAcctId(String value);
	
	/**
	 *  Get the value of distribAcctId
	 */
    @MetaData (size=1, required=false)
	public String getDistribAcctId();
	/**
	 *  Set the value of flexCompPctSplit
	 */
	public void setFlexCompPctSplit(Double value);
	
	/**
	 *  Get the value of flexCompPctSplit
	 */
    @MetaData (size=7, scale=4, required=false)
	public Double getFlexCompPctSplit();
	/**
	 *  Set the value of withholdingState1
	 */
	public void setWithholdingState1(String value);
	
	/**
	 *  Get the value of withholdingState1
	 */
    @MetaData (size=3, required=false)
	public String getWithholdingState1();
	/**
	 *  Set the value of withholdingState2
	 */
	public void setWithholdingState2(String value);
	
	/**
	 *  Get the value of withholdingState2
	 */
    @MetaData (size=3, required=false)
	public String getWithholdingState2();
	/**
	 *  Set the value of withholdingState3
	 */
	public void setWithholdingState3(String value);
	
	/**
	 *  Get the value of withholdingState3
	 */
    @MetaData (size=3, required=false)
	public String getWithholdingState3();
	/**
	 *  Set the value of withholdingState4
	 */
	public void setWithholdingState4(String value);
	
	/**
	 *  Get the value of withholdingState4
	 */
    @MetaData (size=3, required=false)
	public String getWithholdingState4();
	/**
	 *  Set the value of withholdingState5
	 */
	public void setWithholdingState5(String value);
	
	/**
	 *  Get the value of withholdingState5
	 */
    @MetaData (size=3, required=false)
	public String getWithholdingState5();
	/**
	 *  Set the value of cbrcCode
	 */
	public void setCbrcCode(String value);
	
	/**
	 *  Get the value of cbrcCode
	 */
    @MetaData (size=3, required=false)
	public String getCbrcCode();
	/**
	 *  Set the value of teamId
	 */
	public void setTeamId(String value);
	
	/**
	 *  Get the value of teamId
	 */
    @MetaData (size=10, required=false)
	public String getTeamId();
}