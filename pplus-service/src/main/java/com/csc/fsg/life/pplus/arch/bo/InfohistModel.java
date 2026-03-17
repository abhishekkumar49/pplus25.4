package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the INFOHIST table.
**/
public interface InfohistModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the sequenceNumber property.  
	 *  @param value New value for sequenceNumber property.
	 *  @see #getSequenceNumber
	 */
	public void setSequenceNumber(Integer value);
	
	/**
	 *  Returns the current value of the sequenceNumber property.
	 *  @return The value of the sequenceNumber property.
	 *  @see #setSequenceNumber
	 */
	@MetaData (size=11)	
	public Integer getSequenceNumber();
	
	/**
	 *  Sets a new value to the companyCode property.  
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the companyCode property.
	 *  @return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	@MetaData (size=3)	
	public String getCompanyCode();
	
	/**
	 *  Sets a new value to the statCompanyCd property.  
	 *  @param value New value for statCompanyCd property.
	 *  @see #getStatCompanyCd
	 */
	public void setStatCompanyCd(String value);
	
	/**
	 *  Returns the current value of the statCompanyCd property.
	 *  @return The value of the statCompanyCd property.
	 *  @see #setStatCompanyCd
	 */
	@MetaData (size=3)	
	public String getStatCompanyCd();
	
	/**
	 *  Sets a new value to the policyNumber property.  
	 *  @param value New value for policyNumber property.
	 *  @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value);
	
	/**
	 *  Returns the current value of the policyNumber property.
	 *  @return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	@MetaData (size=15)	
	public String getPolicyNumber();
	
	/**
	 *  Sets a new value to the producerGrpCode property.  
	 *  @param value New value for producerGrpCode property.
	 *  @see #getProducerGrpCode
	 */
	public void setProducerGrpCode(String value);
	
	/**
	 *  Returns the current value of the producerGrpCode property.
	 *  @return The value of the producerGrpCode property.
	 *  @see #setProducerGrpCode
	 */
	@MetaData (size=2)	
	public String getProducerGrpCode();
	
	/**
	 *  Sets a new value to the writingAgentId property.  
	 *  @param value New value for writingAgentId property.
	 *  @see #getWritingAgentId
	 */
	public void setWritingAgentId(String value);
	
	/**
	 *  Returns the current value of the writingAgentId property.
	 *  @return The value of the writingAgentId property.
	 *  @see #setWritingAgentId
	 */
	@MetaData (size=10)	
	public String getWritingAgentId();
	
	/**
	 *  Sets a new value to the agentId property.  
	 *  @param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value);
	
	/**
	 *  Returns the current value of the agentId property.
	 *  @return The value of the agentId property.
	 *  @see #setAgentId
	 */
	@MetaData (size=10)	
	public String getAgentId();
	
	/**
	 *  Sets a new value to the paidAgentProfile property.  
	 *  @param value New value for paidAgentProfile property.
	 *  @see #getPaidAgentProfile
	 */
	public void setPaidAgentProfile(String value);
	
	/**
	 *  Returns the current value of the paidAgentProfile property.
	 *  @return The value of the paidAgentProfile property.
	 *  @see #setPaidAgentProfile
	 */
	@MetaData (size=3)	
	public String getPaidAgentProfile();
	
	/**
	 *  Sets a new value to the writingAgentPro property.  
	 *  @param value New value for writingAgentPro property.
	 *  @see #getWritingAgentPro
	 */
	public void setWritingAgentPro(String value);
	
	/**
	 *  Returns the current value of the writingAgentPro property.
	 *  @return The value of the writingAgentPro property.
	 *  @see #setWritingAgentPro
	 */
	@MetaData (size=3)	
	public String getWritingAgentPro();
	
	/**
	 *  Sets a new value to the writingAgtRlCd property.  
	 *  @param value New value for writingAgtRlCd property.
	 *  @see #getWritingAgtRlCd
	 */
	public void setWritingAgtRlCd(String value);
	
	/**
	 *  Returns the current value of the writingAgtRlCd property.
	 *  @return The value of the writingAgtRlCd property.
	 *  @see #setWritingAgtRlCd
	 */
	@MetaData (size=2)	
	public String getWritingAgtRlCd();
	
	/**
	 *  Sets a new value to the reversalCode property.  
	 *  @param value New value for reversalCode property.
	 *  @see #getReversalCode
	 */
	public void setReversalCode(String value);
	
	/**
	 *  Returns the current value of the reversalCode property.
	 *  @return The value of the reversalCode property.
	 *  @see #setReversalCode
	 */
	@MetaData (size=1)	
	public String getReversalCode();
	
	/**
	 *  Sets a new value to the commCategoryInd property.  
	 *  @param value New value for commCategoryInd property.
	 *  @see #getCommCategoryInd
	 */
	public void setCommCategoryInd(String value);
	
	/**
	 *  Returns the current value of the commCategoryInd property.
	 *  @return The value of the commCategoryInd property.
	 *  @see #setCommCategoryInd
	 */
	@MetaData (size=1)	
	public String getCommCategoryInd();
	
	/**
	 *  Sets a new value to the reasonCodeInd property.  
	 *  @param value New value for reasonCodeInd property.
	 *  @see #getReasonCodeInd
	 */
	public void setReasonCodeInd(String value);
	
	/**
	 *  Returns the current value of the reasonCodeInd property.
	 *  @return The value of the reasonCodeInd property.
	 *  @see #setReasonCodeInd
	 */
	@MetaData (size=2)	
	public String getReasonCodeInd();
	
	/**
	 *  Sets a new value to the journalizationInd property.  
	 *  @param value New value for journalizationInd property.
	 *  @see #getJournalizationInd
	 */
	public void setJournalizationInd(String value);
	
	/**
	 *  Returns the current value of the journalizationInd property.
	 *  @return The value of the journalizationInd property.
	 *  @see #setJournalizationInd
	 */
	@MetaData (size=1)	
	public String getJournalizationInd();
	
	/**
	 *  Sets a new value to the reportToStmnt property.  
	 *  @param value New value for reportToStmnt property.
	 *  @see #getReportToStmnt
	 */
	public void setReportToStmnt(String value);
	
	/**
	 *  Returns the current value of the reportToStmnt property.
	 *  @return The value of the reportToStmnt property.
	 *  @see #setReportToStmnt
	 */
	@MetaData (size=1)	
	public String getReportToStmnt();
	
	/**
	 *  Sets a new value to the adjEarningsInd property.  
	 *  @param value New value for adjEarningsInd property.
	 *  @see #getAdjEarningsInd
	 */
	public void setAdjEarningsInd(String value);
	
	/**
	 *  Returns the current value of the adjEarningsInd property.
	 *  @return The value of the adjEarningsInd property.
	 *  @see #setAdjEarningsInd
	 */
	@MetaData (size=1)	
	public String getAdjEarningsInd();
	
	/**
	 *  Sets a new value to the systemSourceCode property.  
	 *  @param value New value for systemSourceCode property.
	 *  @see #getSystemSourceCode
	 */
	public void setSystemSourceCode(String value);
	
	/**
	 *  Returns the current value of the systemSourceCode property.
	 *  @return The value of the systemSourceCode property.
	 *  @see #setSystemSourceCode
	 */
	@MetaData (size=2)	
	public String getSystemSourceCode();
	
	/**
	 *  Sets a new value to the eraServiceFeeCd property.  
	 *  @param value New value for eraServiceFeeCd property.
	 *  @see #getEraServiceFeeCd
	 */
	public void setEraServiceFeeCd(String value);
	
	/**
	 *  Returns the current value of the eraServiceFeeCd property.
	 *  @return The value of the eraServiceFeeCd property.
	 *  @see #setEraServiceFeeCd
	 */
	@MetaData (size=1)	
	public String getEraServiceFeeCd();
	
	/**
	 *  Sets a new value to the policyDuration property.  
	 *  @param value New value for policyDuration property.
	 *  @see #getPolicyDuration
	 */
	public void setPolicyDuration(Integer value);
	
	/**
	 *  Returns the current value of the policyDuration property.
	 *  @return The value of the policyDuration property.
	 *  @see #setPolicyDuration
	 */
	@MetaData (size=4)	
	public Integer getPolicyDuration();
	
	/**
	 *  Sets a new value to the debitCreditCode property.  
	 *  @param value New value for debitCreditCode property.
	 *  @see #getDebitCreditCode
	 */
	public void setDebitCreditCode(String value);
	
	/**
	 *  Returns the current value of the debitCreditCode property.
	 *  @return The value of the debitCreditCode property.
	 *  @see #setDebitCreditCode
	 */
	@MetaData (size=1)	
	public String getDebitCreditCode();
	
	/**
	 *  Sets a new value to the bonusPlanId property.  
	 *  @param value New value for bonusPlanId property.
	 *  @see #getBonusPlanId
	 */
	public void setBonusPlanId(String value);
	
	/**
	 *  Returns the current value of the bonusPlanId property.
	 *  @return The value of the bonusPlanId property.
	 *  @see #setBonusPlanId
	 */
	@MetaData (size=8)	
	public String getBonusPlanId();
	
	/**
	 *  Sets a new value to the origCompanyCode property.  
	 *  @param value New value for origCompanyCode property.
	 *  @see #getOrigCompanyCode
	 */
	public void setOrigCompanyCode(String value);
	
	/**
	 *  Returns the current value of the origCompanyCode property.
	 *  @return The value of the origCompanyCode property.
	 *  @see #setOrigCompanyCode
	 */
	@MetaData (size=3)	
	public String getOrigCompanyCode();
	
	/**
	 *  Sets a new value to the processDte property.  
	 *  @param value New value for processDte property.
	 *  @see #getProcessDte
	 */
	public void setProcessDte(Date value);
	
	/**
	 *  Returns the current value of the processDte property.
	 *  @return The value of the processDte property.
	 *  @see #setProcessDte
	 */
	public Date getProcessDte();
	
	/**
	 *  Sets a new value to the effectiveDte property.  
	 *  @param value New value for effectiveDte property.
	 *  @see #getEffectiveDte
	 */
	public void setEffectiveDte(Date value);
	
	/**
	 *  Returns the current value of the effectiveDte property.
	 *  @return The value of the effectiveDte property.
	 *  @see #setEffectiveDte
	 */
	public Date getEffectiveDte();
	
	/**
	 *  Sets a new value to the basisAmount property.  
	 *  @param value New value for basisAmount property.
	 *  @see #getBasisAmount
	 */
	public void setBasisAmount(Double value);
	
	/**
	 *  Returns the current value of the basisAmount property.
	 *  @return The value of the basisAmount property.
	 *  @see #setBasisAmount
	 */
	@MetaData (size=13, scale=2)
	public Double getBasisAmount();
	
	/**
	 *  Sets a new value to the amountPaid property.  
	 *  @param value New value for amountPaid property.
	 *  @see #getAmountPaid
	 */
	public void setAmountPaid(Double value);
	
	/**
	 *  Returns the current value of the amountPaid property.
	 *  @return The value of the amountPaid property.
	 *  @see #setAmountPaid
	 */
	@MetaData (size=13, scale=2)
	public Double getAmountPaid();
	
	/**
	 *  Sets a new value to the cajxBundleId property.  
	 *  @param value New value for cajxBundleId property.
	 *  @see #getCajxBundleId
	 */
	public void setCajxBundleId(String value);
	
	/**
	 *  Returns the current value of the cajxBundleId property.
	 *  @return The value of the cajxBundleId property.
	 *  @see #setCajxBundleId
	 */
	@MetaData (size=17)	
	public String getCajxBundleId();
	
	/**
	 *  Sets a new value to the deleteCode property.  
	 *  @param value New value for deleteCode property.
	 *  @see #getDeleteCode
	 */
	public void setDeleteCode(String value);
	
	/**
	 *  Returns the current value of the deleteCode property.
	 *  @return The value of the deleteCode property.
	 *  @see #setDeleteCode
	 */
	@MetaData (size=1)	
	public String getDeleteCode();
	

}
