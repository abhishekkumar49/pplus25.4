package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the INFOHIST table.
**/
@Alias("INFOHIST")
public class InfohistModelImpl 
	extends BaseBusinessObject
	implements InfohistModel
{

	private Integer sequenceNumber;
	private String companyCode;
	private String statCompanyCd;
	private String policyNumber;
	private String producerGrpCode;
	private String writingAgentId;
	private String agentId;
	private String paidAgentProfile;
	private String writingAgentPro;
	private String writingAgtRlCd;
	private String reversalCode;
	private String commCategoryInd;
	private String reasonCodeInd;
	private String journalizationInd;
	private String reportToStmnt;
	private String adjEarningsInd;
	private String systemSourceCode;
	private String eraServiceFeeCd;
	private Integer policyDuration;
	private String debitCreditCode;
	private String bonusPlanId;
	private String origCompanyCode;
	private Date processDte;
	private Date effectiveDte;
	private Double basisAmount;
	private Double amountPaid;
	private String cajxBundleId;
	private String deleteCode;

	/**
	   Creates a new InfohistModelImpl object.
	**/
	public InfohistModelImpl()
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
	   Creates a new InfohistModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public InfohistModelImpl(InfohistModel model)
	{
		sequenceNumber = model.getSequenceNumber();
		companyCode = model.getCompanyCode();
		statCompanyCd = model.getStatCompanyCd();
		policyNumber = model.getPolicyNumber();
		producerGrpCode = model.getProducerGrpCode();
		writingAgentId = model.getWritingAgentId();
		agentId = model.getAgentId();
		paidAgentProfile = model.getPaidAgentProfile();
		writingAgentPro = model.getWritingAgentPro();
		writingAgtRlCd = model.getWritingAgtRlCd();
		reversalCode = model.getReversalCode();
		commCategoryInd = model.getCommCategoryInd();
		reasonCodeInd = model.getReasonCodeInd();
		journalizationInd = model.getJournalizationInd();
		reportToStmnt = model.getReportToStmnt();
		adjEarningsInd = model.getAdjEarningsInd();
		systemSourceCode = model.getSystemSourceCode();
		eraServiceFeeCd = model.getEraServiceFeeCd();
		policyDuration = model.getPolicyDuration();
		debitCreditCode = model.getDebitCreditCode();
		bonusPlanId = model.getBonusPlanId();
		origCompanyCode = model.getOrigCompanyCode();
		processDte = model.getProcessDte();
		effectiveDte = model.getEffectiveDte();
		basisAmount = model.getBasisAmount();
		amountPaid = model.getAmountPaid();
		cajxBundleId = model.getCajxBundleId();
		deleteCode = model.getDeleteCode();
	}

	/**
	 *  Sets a new value to the sequenceNumber property.
	 *	@param value New value for sequenceNumber property.
	 *  @see #getSequenceNumber
	 */
	public void setSequenceNumber(Integer value)
	{
		this.sequenceNumber = value;
	}

	/**
	 *  Returns the current value of the sequenceNumber property.
#renderdoc($columnData)
	 *	@return The value of the sequenceNumber property.
	 *  @see #setSequenceNumber
	 */
	public Integer getSequenceNumber()
	{
		return this.sequenceNumber;
	}	
	
	/**
	 *  Sets a new value to the companyCode property.
	 *	@param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		this.companyCode = value;
	}

	/**
	 *  Returns the current value of the companyCode property.
#renderdoc($columnData)
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}	
	
	/**
	 *  Sets a new value to the statCompanyCd property.
	 *	@param value New value for statCompanyCd property.
	 *  @see #getStatCompanyCd
	 */
	public void setStatCompanyCd(String value)
	{
		this.statCompanyCd = value;
	}

	/**
	 *  Returns the current value of the statCompanyCd property.
#renderdoc($columnData)
	 *	@return The value of the statCompanyCd property.
	 *  @see #setStatCompanyCd
	 */
	public String getStatCompanyCd()
	{
		return this.statCompanyCd;
	}	
	
	/**
	 *  Sets a new value to the policyNumber property.
	 *	@param value New value for policyNumber property.
	 *  @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value)
	{
		this.policyNumber = value;
	}

	/**
	 *  Returns the current value of the policyNumber property.
#renderdoc($columnData)
	 *	@return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	public String getPolicyNumber()
	{
		return this.policyNumber;
	}	
	
	/**
	 *  Sets a new value to the producerGrpCode property.
	 *	@param value New value for producerGrpCode property.
	 *  @see #getProducerGrpCode
	 */
	public void setProducerGrpCode(String value)
	{
		this.producerGrpCode = value;
	}

	/**
	 *  Returns the current value of the producerGrpCode property.
#renderdoc($columnData)
	 *	@return The value of the producerGrpCode property.
	 *  @see #setProducerGrpCode
	 */
	public String getProducerGrpCode()
	{
		return this.producerGrpCode;
	}	
	
	/**
	 *  Sets a new value to the writingAgentId property.
	 *	@param value New value for writingAgentId property.
	 *  @see #getWritingAgentId
	 */
	public void setWritingAgentId(String value)
	{
		this.writingAgentId = value;
	}

	/**
	 *  Returns the current value of the writingAgentId property.
#renderdoc($columnData)
	 *	@return The value of the writingAgentId property.
	 *  @see #setWritingAgentId
	 */
	public String getWritingAgentId()
	{
		return this.writingAgentId;
	}	
	
	/**
	 *  Sets a new value to the agentId property.
	 *	@param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value)
	{
		this.agentId = value;
	}

	/**
	 *  Returns the current value of the agentId property.
#renderdoc($columnData)
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId()
	{
		return this.agentId;
	}	
	
	/**
	 *  Sets a new value to the paidAgentProfile property.
	 *	@param value New value for paidAgentProfile property.
	 *  @see #getPaidAgentProfile
	 */
	public void setPaidAgentProfile(String value)
	{
		this.paidAgentProfile = value;
	}

	/**
	 *  Returns the current value of the paidAgentProfile property.
#renderdoc($columnData)
	 *	@return The value of the paidAgentProfile property.
	 *  @see #setPaidAgentProfile
	 */
	public String getPaidAgentProfile()
	{
		return this.paidAgentProfile;
	}	
	
	/**
	 *  Sets a new value to the writingAgentPro property.
	 *	@param value New value for writingAgentPro property.
	 *  @see #getWritingAgentPro
	 */
	public void setWritingAgentPro(String value)
	{
		this.writingAgentPro = value;
	}

	/**
	 *  Returns the current value of the writingAgentPro property.
#renderdoc($columnData)
	 *	@return The value of the writingAgentPro property.
	 *  @see #setWritingAgentPro
	 */
	public String getWritingAgentPro()
	{
		return this.writingAgentPro;
	}	
	
	/**
	 *  Sets a new value to the writingAgtRlCd property.
	 *	@param value New value for writingAgtRlCd property.
	 *  @see #getWritingAgtRlCd
	 */
	public void setWritingAgtRlCd(String value)
	{
		this.writingAgtRlCd = value;
	}

	/**
	 *  Returns the current value of the writingAgtRlCd property.
#renderdoc($columnData)
	 *	@return The value of the writingAgtRlCd property.
	 *  @see #setWritingAgtRlCd
	 */
	public String getWritingAgtRlCd()
	{
		return this.writingAgtRlCd;
	}	
	
	/**
	 *  Sets a new value to the reversalCode property.
	 *	@param value New value for reversalCode property.
	 *  @see #getReversalCode
	 */
	public void setReversalCode(String value)
	{
		this.reversalCode = value;
	}

	/**
	 *  Returns the current value of the reversalCode property.
#renderdoc($columnData)
	 *	@return The value of the reversalCode property.
	 *  @see #setReversalCode
	 */
	public String getReversalCode()
	{
		return this.reversalCode;
	}	
	
	/**
	 *  Sets a new value to the commCategoryInd property.
	 *	@param value New value for commCategoryInd property.
	 *  @see #getCommCategoryInd
	 */
	public void setCommCategoryInd(String value)
	{
		this.commCategoryInd = value;
	}

	/**
	 *  Returns the current value of the commCategoryInd property.
#renderdoc($columnData)
	 *	@return The value of the commCategoryInd property.
	 *  @see #setCommCategoryInd
	 */
	public String getCommCategoryInd()
	{
		return this.commCategoryInd;
	}	
	
	/**
	 *  Sets a new value to the reasonCodeInd property.
	 *	@param value New value for reasonCodeInd property.
	 *  @see #getReasonCodeInd
	 */
	public void setReasonCodeInd(String value)
	{
		this.reasonCodeInd = value;
	}

	/**
	 *  Returns the current value of the reasonCodeInd property.
#renderdoc($columnData)
	 *	@return The value of the reasonCodeInd property.
	 *  @see #setReasonCodeInd
	 */
	public String getReasonCodeInd()
	{
		return this.reasonCodeInd;
	}	
	
	/**
	 *  Sets a new value to the journalizationInd property.
	 *	@param value New value for journalizationInd property.
	 *  @see #getJournalizationInd
	 */
	public void setJournalizationInd(String value)
	{
		this.journalizationInd = value;
	}

	/**
	 *  Returns the current value of the journalizationInd property.
#renderdoc($columnData)
	 *	@return The value of the journalizationInd property.
	 *  @see #setJournalizationInd
	 */
	public String getJournalizationInd()
	{
		return this.journalizationInd;
	}	
	
	/**
	 *  Sets a new value to the reportToStmnt property.
	 *	@param value New value for reportToStmnt property.
	 *  @see #getReportToStmnt
	 */
	public void setReportToStmnt(String value)
	{
		this.reportToStmnt = value;
	}

	/**
	 *  Returns the current value of the reportToStmnt property.
#renderdoc($columnData)
	 *	@return The value of the reportToStmnt property.
	 *  @see #setReportToStmnt
	 */
	public String getReportToStmnt()
	{
		return this.reportToStmnt;
	}	
	
	/**
	 *  Sets a new value to the adjEarningsInd property.
	 *	@param value New value for adjEarningsInd property.
	 *  @see #getAdjEarningsInd
	 */
	public void setAdjEarningsInd(String value)
	{
		this.adjEarningsInd = value;
	}

	/**
	 *  Returns the current value of the adjEarningsInd property.
#renderdoc($columnData)
	 *	@return The value of the adjEarningsInd property.
	 *  @see #setAdjEarningsInd
	 */
	public String getAdjEarningsInd()
	{
		return this.adjEarningsInd;
	}	
	
	/**
	 *  Sets a new value to the systemSourceCode property.
	 *	@param value New value for systemSourceCode property.
	 *  @see #getSystemSourceCode
	 */
	public void setSystemSourceCode(String value)
	{
		this.systemSourceCode = value;
	}

	/**
	 *  Returns the current value of the systemSourceCode property.
#renderdoc($columnData)
	 *	@return The value of the systemSourceCode property.
	 *  @see #setSystemSourceCode
	 */
	public String getSystemSourceCode()
	{
		return this.systemSourceCode;
	}	
	
	/**
	 *  Sets a new value to the eraServiceFeeCd property.
	 *	@param value New value for eraServiceFeeCd property.
	 *  @see #getEraServiceFeeCd
	 */
	public void setEraServiceFeeCd(String value)
	{
		this.eraServiceFeeCd = value;
	}

	/**
	 *  Returns the current value of the eraServiceFeeCd property.
#renderdoc($columnData)
	 *	@return The value of the eraServiceFeeCd property.
	 *  @see #setEraServiceFeeCd
	 */
	public String getEraServiceFeeCd()
	{
		return this.eraServiceFeeCd;
	}	
	
	/**
	 *  Sets a new value to the policyDuration property.
	 *	@param value New value for policyDuration property.
	 *  @see #getPolicyDuration
	 */
	public void setPolicyDuration(Integer value)
	{
		this.policyDuration = value;
	}

	/**
	 *  Returns the current value of the policyDuration property.
#renderdoc($columnData)
	 *	@return The value of the policyDuration property.
	 *  @see #setPolicyDuration
	 */
	public Integer getPolicyDuration()
	{
		return this.policyDuration;
	}	
	
	/**
	 *  Sets a new value to the debitCreditCode property.
	 *	@param value New value for debitCreditCode property.
	 *  @see #getDebitCreditCode
	 */
	public void setDebitCreditCode(String value)
	{
		this.debitCreditCode = value;
	}

	/**
	 *  Returns the current value of the debitCreditCode property.
#renderdoc($columnData)
	 *	@return The value of the debitCreditCode property.
	 *  @see #setDebitCreditCode
	 */
	public String getDebitCreditCode()
	{
		return this.debitCreditCode;
	}	
	
	/**
	 *  Sets a new value to the bonusPlanId property.
	 *	@param value New value for bonusPlanId property.
	 *  @see #getBonusPlanId
	 */
	public void setBonusPlanId(String value)
	{
		this.bonusPlanId = value;
	}

	/**
	 *  Returns the current value of the bonusPlanId property.
#renderdoc($columnData)
	 *	@return The value of the bonusPlanId property.
	 *  @see #setBonusPlanId
	 */
	public String getBonusPlanId()
	{
		return this.bonusPlanId;
	}	
	
	/**
	 *  Sets a new value to the origCompanyCode property.
	 *	@param value New value for origCompanyCode property.
	 *  @see #getOrigCompanyCode
	 */
	public void setOrigCompanyCode(String value)
	{
		this.origCompanyCode = value;
	}

	/**
	 *  Returns the current value of the origCompanyCode property.
#renderdoc($columnData)
	 *	@return The value of the origCompanyCode property.
	 *  @see #setOrigCompanyCode
	 */
	public String getOrigCompanyCode()
	{
		return this.origCompanyCode;
	}	
	
	/**
	 *  Sets a new value to the processDte property.
	 *	@param value New value for processDte property.
	 *  @see #getProcessDte
	 */
	public void setProcessDte(Date value)
	{
		this.processDte = value;
	}

	/**
	 *  Returns the current value of the processDte property.
#renderdoc($columnData)
	 *	@return The value of the processDte property.
	 *  @see #setProcessDte
	 */
	public Date getProcessDte()
	{
		return this.processDte;
	}	
	
	/**
	 *  Sets a new value to the effectiveDte property.
	 *	@param value New value for effectiveDte property.
	 *  @see #getEffectiveDte
	 */
	public void setEffectiveDte(Date value)
	{
		this.effectiveDte = value;
	}

	/**
	 *  Returns the current value of the effectiveDte property.
#renderdoc($columnData)
	 *	@return The value of the effectiveDte property.
	 *  @see #setEffectiveDte
	 */
	public Date getEffectiveDte()
	{
		return this.effectiveDte;
	}	
	
	/**
	 *  Sets a new value to the basisAmount property.
	 *	@param value New value for basisAmount property.
	 *  @see #getBasisAmount
	 */
	public void setBasisAmount(Double value)
	{
		this.basisAmount = value;
	}

	/**
	 *  Returns the current value of the basisAmount property.
#renderdoc($columnData)
	 *	@return The value of the basisAmount property.
	 *  @see #setBasisAmount
	 */
	public Double getBasisAmount()
	{
		return this.basisAmount;
	}	
	
	/**
	 *  Sets a new value to the amountPaid property.
	 *	@param value New value for amountPaid property.
	 *  @see #getAmountPaid
	 */
	public void setAmountPaid(Double value)
	{
		this.amountPaid = value;
	}

	/**
	 *  Returns the current value of the amountPaid property.
#renderdoc($columnData)
	 *	@return The value of the amountPaid property.
	 *  @see #setAmountPaid
	 */
	public Double getAmountPaid()
	{
		return this.amountPaid;
	}	
	
	/**
	 *  Sets a new value to the cajxBundleId property.
	 *	@param value New value for cajxBundleId property.
	 *  @see #getCajxBundleId
	 */
	public void setCajxBundleId(String value)
	{
		this.cajxBundleId = value;
	}

	/**
	 *  Returns the current value of the cajxBundleId property.
#renderdoc($columnData)
	 *	@return The value of the cajxBundleId property.
	 *  @see #setCajxBundleId
	 */
	public String getCajxBundleId()
	{
		return this.cajxBundleId;
	}	
	
	/**
	 *  Sets a new value to the deleteCode property.
	 *	@param value New value for deleteCode property.
	 *  @see #getDeleteCode
	 */
	public void setDeleteCode(String value)
	{
		this.deleteCode = value;
	}

	/**
	 *  Returns the current value of the deleteCode property.
#renderdoc($columnData)
	 *	@return The value of the deleteCode property.
	 *  @see #setDeleteCode
	 */
	public String getDeleteCode()
	{
		return this.deleteCode;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\nsequenceNumber: ");
        buf.append(sequenceNumber);
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nstatCompanyCd: ");
        buf.append(statCompanyCd);
		buf.append("\npolicyNumber: ");
        buf.append(policyNumber);
		buf.append("\nproducerGrpCode: ");
        buf.append(producerGrpCode);
		buf.append("\nwritingAgentId: ");
        buf.append(writingAgentId);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\npaidAgentProfile: ");
        buf.append(paidAgentProfile);
		buf.append("\nwritingAgentPro: ");
        buf.append(writingAgentPro);
		buf.append("\nwritingAgtRlCd: ");
        buf.append(writingAgtRlCd);
		buf.append("\nreversalCode: ");
        buf.append(reversalCode);
		buf.append("\ncommCategoryInd: ");
        buf.append(commCategoryInd);
		buf.append("\nreasonCodeInd: ");
        buf.append(reasonCodeInd);
		buf.append("\njournalizationInd: ");
        buf.append(journalizationInd);
		buf.append("\nreportToStmnt: ");
        buf.append(reportToStmnt);
		buf.append("\nadjEarningsInd: ");
        buf.append(adjEarningsInd);
		buf.append("\nsystemSourceCode: ");
        buf.append(systemSourceCode);
		buf.append("\neraServiceFeeCd: ");
        buf.append(eraServiceFeeCd);
		buf.append("\npolicyDuration: ");
        buf.append(policyDuration);
		buf.append("\ndebitCreditCode: ");
        buf.append(debitCreditCode);
		buf.append("\nbonusPlanId: ");
        buf.append(bonusPlanId);
		buf.append("\norigCompanyCode: ");
        buf.append(origCompanyCode);
		buf.append("\nprocessDte: ");
        buf.append(processDte);
		buf.append("\neffectiveDte: ");
        buf.append(effectiveDte);
		buf.append("\nbasisAmount: ");
        buf.append(basisAmount);
		buf.append("\namountPaid: ");
        buf.append(amountPaid);
		buf.append("\ncajxBundleId: ");
        buf.append(cajxBundleId);
		buf.append("\ndeleteCode: ");
        buf.append(deleteCode);
        return buf.toString();
    }
}
