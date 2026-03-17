package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1271 */

/**
   Data transfer class that represents data in the DTRXS2 table.
**/
@Alias("DTRXS2")
public class Dtrxs2ModelImpl 
	extends BaseBusinessObject
	implements Dtrxs2Model
{

	private String companyCd;
	private String policyNum;
	private String agentId;
	private String agentProfile;
	private String trxCd;
	private Date effDtR;
	private Integer dtProcessed;
	private Integer timeProcessed;
	private String groupProcessInd;
	private String cpmPolicyNum;
	private String replaceHierInd;
	private Long sequenceId;
	private Integer sequenceNumber;

	/**
	   Creates a new Dtrxs2ModelImpl object.
	**/
	public Dtrxs2ModelImpl()
	{
	}

	/**
	   Creates this object and initializes all fields
	   and sub-objects with default values.   In addition, initializes 
	   the user context.
	   @param userContext the user context.
	   @throws BusinessObjectException If there is an initialization problem.
	**/
    public void init(UserContext userContext) 
        throws BusinessObjectException
    {
        if (isInitialized())
        	return;
        	
        setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	   Creates a new Dtrxs2ModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Dtrxs2ModelImpl(Dtrxs2Model model)
	{
		companyCd = model.getCompanyCd();
		policyNum = model.getPolicyNum();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		trxCd = model.getTrxCd();
		effDtR = model.getEffDtR();
		dtProcessed = model.getDtProcessed();
		timeProcessed = model.getTimeProcessed();
		groupProcessInd = model.getGroupProcessInd();
		
	}
	
	/**
	 * @return the companyCd
	 */
	public String getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd the companyCd to set
	 */
	public void setCompanyCd(String companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return the policyNum
	 */
	public String getPolicyNum() {
		return policyNum;
	}

	/**
	 * @param policyNum the policyNum to set
	 */
	public void setPolicyNum(String policyNum) {
		this.policyNum = policyNum;
	}

	/**
	 * @return the agentId
	 */
	public String getAgentId() {
		return agentId;
	}

	/**
	 * @param agentId the agentId to set
	 */
	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	/**
	 * @return the agentProfile
	 */
	public String getAgentProfile() {
		return agentProfile;
	}

	/**
	 * @param agentProfile the agentProfile to set
	 */
	public void setAgentProfile(String agentProfile) {
		this.agentProfile = agentProfile;
	}

	/**
	 * @return the trxCd
	 */
	public String getTrxCd() {
		return trxCd;
	}

	/**
	 * @param trxCd the trxCd to set
	 */
	public void setTrxCd(String trxCd) {
		this.trxCd = trxCd;
	}

	/**
	 * @return the effDtR
	 */
	public Date getEffDtR() {
		return effDtR;
	}

	/**
	 * @param effDtR the effDtR to set
	 */
	public void setEffDtR(Date effDtR) {
		this.effDtR = effDtR;
	}

	/**
	 * @return the dtProcessed
	 */
	public Integer getDtProcessed() {
		return dtProcessed;
	}

	/**
	 * @param dtProcessed the dtProcessed to set
	 */
	public void setDtProcessed(Integer dtProcessed) {
		this.dtProcessed = dtProcessed;
	}

	/**
	 * @return the timeProcessed
	 */
	public Integer getTimeProcessed() {
		return timeProcessed;
	}

	/**
	 * @param timeProcessed the timeProcessed to set
	 */
	public void setTimeProcessed(Integer timeProcessed) {
		this.timeProcessed = timeProcessed;
	}

	/**
	 * @return the groupProcessInd
	 */
	public String getGroupProcessInd() {
		return groupProcessInd;
	}

	/**
	 * @param groupProcessInd the groupProcessInd to set
	 */
	public void setGroupProcessInd(String groupProcessInd) {
		this.groupProcessInd = groupProcessInd;
	}

	/**
	 * @return the cpmPolicyNum
	 */
	public String getCpmPolicyNum() {
		return cpmPolicyNum;
	}

	/**
	 * @param cpmPolicyNum the cpmPolicyNum to set
	 */
	public void setCpmPolicyNum(String cpmPolicyNum) {
		this.cpmPolicyNum = cpmPolicyNum;
	}

	/**
	 * @return the replaceHierInd
	 */
	public String getReplaceHierInd() {
		return replaceHierInd;
	}

	/**
	 * @param replaceHierInd the replaceHierInd to set
	 */
	public void setReplaceHierInd(String replaceHierInd) {
		this.replaceHierInd = replaceHierInd;
	}

	/**
	 * @return the sequenceId
	 */
	public Long getSequenceId() {
		return sequenceId;
	}

	/**
	 * @param sequenceId the sequenceId to set
	 */
	public void setSequenceId(Long sequenceId) {
		this.sequenceId = sequenceId;
	}

	/**
	 * @return the sequenceNumber
	 */
	public Integer getSequenceNumber() {
		return sequenceNumber;
	}

	/**
	 * @param sequenceNumber the sequenceNumber to set
	 */
	public void setSequenceNumber(Integer sequenceNumber) {
		this.sequenceNumber = sequenceNumber;
	}

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCd: ");
        buf.append(companyCd);
		buf.append("\npolicyNum: ");
        buf.append(policyNum);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\nagentProfile: ");
        buf.append(agentProfile);
		buf.append("\ntrxCd: ");
        buf.append(trxCd);
		buf.append("\neffDtR: ");
        buf.append(effDtR);
		buf.append("\ndtProcessed: ");
        buf.append(dtProcessed);
		buf.append("\ntimeProcessed: ");
        buf.append(timeProcessed);
		buf.append("\ngroupProcessInd: ");
        buf.append(groupProcessInd);
        buf.append("\ncpmPolicyNum: ");
        buf.append(cpmPolicyNum);
        buf.append("\nreplaceHierInd: ");
        buf.append(replaceHierInd);
        buf.append("\nsequenceId: ");
        buf.append(sequenceId);
        buf.append("\nsequenceNumber: ");
        buf.append(sequenceNumber);
       
        return buf.toString();
    }
}
