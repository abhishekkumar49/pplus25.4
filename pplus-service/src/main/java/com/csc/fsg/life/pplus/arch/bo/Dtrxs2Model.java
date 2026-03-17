package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1271 */

/**
   Data transfer interface that represents data in the DTRXS2 table.
**/
public interface Dtrxs2Model 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCd property.  
	 *  @param value New value for companyCd property.
	 *  @see #getCompanyCd
	 */
	public void setCompanyCd(String value);
	
	/**
	 *  Returns the current value of the companyCd property.
	 *  @return The value of the companyCd property.
	 *  @see #setCompanyCd
	 */
	@MetaData (size=3)	
	public String getCompanyCd();
	
	/**
	 *  Sets a new value to the policyNum property.  
	 *  @param value New value for policyNum property.
	 *  @see #getPolicyNum
	 */
	public void setPolicyNum(String value);
	
	/**
	 *  Returns the current value of the policyNum property.
	 *  @return The value of the policyNum property.
	 *  @see #setPolicyNum
	 */
	@MetaData (size=15)	
	public String getPolicyNum();
	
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
	 *  Sets a new value to the agentProfile property.  
	 *  @param value New value for agentProfile property.
	 *  @see #getAgentProfile
	 */
	public void setAgentProfile(String value);
	
	/**
	 *  Returns the current value of the agentProfile property.
	 *  @return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	@MetaData (size=3)	
	public String getAgentProfile();
	
	/**
	 *  Sets a new value to the trxCd property.  
	 *  @param value New value for trxCd property.
	 *  @see #getTrxCd
	 */
	public void setTrxCd(String value);
	
	/**
	 *  Returns the current value of the trxCd property.
	 *  @return The value of the trxCd property.
	 *  @see #setTrxCd
	 */
	@MetaData (size=4)	
	public String getTrxCd();
	
	/**
	 *  Sets a new value to the effDtR property.  
	 *  @param value New value for effDtR property.
	 *  @see #getEffDtR
	 */
	public void setEffDtR(Date value);
	
	/**
	 *  Returns the current value of the effDtR property.
	 *  @return The value of the effDtR property.
	 *  @see #setEffDtR
	 */
	@MetaData (size=10)	
	public Date getEffDtR();
	
	/**
	 *  Sets a new value to the dtProcessed property.  
	 *  @param value New value for dtProcessed property.
	 *  @see #getDtProcessed
	 */
	public void setDtProcessed(Integer value);
	
	/**
	 *  Returns the current value of the dtProcessed property.
	 *  @return The value of the dtProcessed property.
	 *  @see #setDtProcessed
	 */
	@MetaData (size=9)	
	public Integer getDtProcessed();
	
	/**
	 *  Sets a new value to the timeProcessed property.  
	 *  @param value New value for timeProcessed property.
	 *  @see #getTimeProcessed
	 */
	public void setTimeProcessed(Integer value);
	
	/**
	 *  Returns the current value of the timeProcessed property.
	 *  @return The value of the timeProcessed property.
	 *  @see #setTimeProcessed
	 */
	@MetaData (size=9)	
	public Integer getTimeProcessed();
	
	/**
	 *  Sets a new value to the groupProcessInd property.  
	 *  @param value New value for groupProcessInd property.
	 *  @see #getGroupProcessInd
	 */
	public void setGroupProcessInd(String value);
	
	/**
	 *  Returns the current value of the groupProcessInd property.
	 *  @return The value of the groupProcessInd property.
	 *  @see #setGroupProcessInd
	 */
	@MetaData (size=1)	
	public String getGroupProcessInd();
	
	/**
	 *  Sets a new value to the cpmPolicyNum property.  
	 *  @param value New value for cpmPolicyNum property.
	 *  @see #getCpmPolicyNum
	 */
	public void setCpmPolicyNum(String value);
	
	/**
	 *  Returns the current value of the cpmPolicyNum property.
	 *  @return The value of the cpmPolicyNum property.
	 *  @see #setCpmPolicyNum
	 */
	@MetaData (size=15)	
	public String getCpmPolicyNum();
	
	/**
	 *  Sets a new value to the sequenceId property.  
	 *  @param value New value for sequenceId property.
	 *  @see #getSequenceId
	 */
	public void setSequenceId(Long value);
	
	/**
	 *  Returns the current value of the sequenceId property.
	 *  @return The value of the sequenceId property.
	 *  @see #setSequenceId
	 */
	@MetaData (size=4)	
	public Long getSequenceId();
	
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
	@MetaData (size=4)	
	public Integer getSequenceNumber();
	
	/**
	 *  Sets a new value to the replaceHierInd property.  
	 *  @param value New value for replaceHierInd property.
	 *  @see #getReplaceHierInd
	 */
	public void setReplaceHierInd(String value);
	
	/**
	 *  Returns the current value of the replaceHierInd property.
	 *  @return The value of the replaceHierInd property.
	 *  @see #setReplaceHierInd
	 */
	@MetaData (size=1)	
	public String getReplaceHierInd();
	

}
