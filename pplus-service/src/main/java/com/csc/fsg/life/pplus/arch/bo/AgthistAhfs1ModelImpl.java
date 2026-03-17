package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199, ENH1267, PPLUS-2425, ENH1294, ENH1291 */

/**
   Data transfer class that represents data in the AHFS1 table.
**/
@Alias("OneHistory")
public class AgthistAhfs1ModelImpl 
	extends BaseBusinessObject
	implements AgthistAhfs1Model
{
	private String companyCode;
	private String policyNumber;
	private String agentId;
	private String distribAgentId;
	private String distribAcctId;
	private String profile;
	private Date processDate;
	private Date effectiveDate;
	private Date effectiveDateBegin;
	private Date effectiveDateEnd;
	private Date processDateBegin;
	private Date processDateEnd;
	private Integer distribPercent;
	private Double realAmountPaid;
	private Double otherRealAmount;
	private String payEvent;
	private String payInd;
	private String contraPremiumInd;
	private String reversalCode;
	private String amountSign;
	private Integer policyFileCode;
	private Integer agentFileCode;	
	private String type;
	private Integer distribFileCode;
	private String isDistributionDriven;
	private String payorAgentId;
	private String bonusPlanId;
	private String paymentAccount;
	private String distributionInd;
	private Date releaseDte;
	private String page;
	private String companyCodePagingKey;
	private String policyNumberPagingKey;
	private Integer policyFileCodePagingKey;
	private String agentIdPagingKey;
	private Integer agentFileCodePagingKey;
	private String distributionAgentPagingKey;
	private Integer distributionAgentFileCodePagingKey;
	private String distributionAccountIdPagingKey;
	
	
	/**
	   Creates a new Ahfs1ModelImpl object.
	**/
	public AgthistAhfs1ModelImpl()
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
	   Creates a new Ahfs1ModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AgthistAhfs1ModelImpl(AgthistAhfs1Model model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		agentId = model.getAgentId();
		distribAgentId = model.getDistribAgentId();
		distribAcctId = model.getDistribAcctId();
		payInd = model.getPayInd();
		contraPremiumInd = model.getContraPremiumInd();
		reversalCode = model.getReversalCode();
		processDate = model.getProcessDate();
		profile = model.getProfile();
		effectiveDate = model.getEffectiveDate();
		distribPercent = model.getDistribPercent();
		realAmountPaid = model.getRealAmountPaid();
		otherRealAmount = model.getOtherRealAmount();
		payEvent = model.getPayEvent();
		amountSign = model.getAmountSign();
		agentFileCode = model.getAgentFileCode();
		policyFileCode = model.getPolicyFileCode();
		type = model.getType();
		distribFileCode  = model.getDistribFileCode();
		effectiveDateBegin = model.getEffectiveDateBegin();
		effectiveDateEnd = model.getEffectiveDateEnd();
		processDateBegin = model.getEffectiveDateBegin();
		processDateEnd = model.getEffectiveDateEnd();
		isDistributionDriven = model.getIsDistributionDriven();
		payorAgentId = model.getPayorAgentId();
		bonusPlanId=model.getBonusPlanId();
		paymentAccount = model.getPaymentAccount();
		distributionInd = model.getDistributionInd();
		releaseDte =  model.getReleaseDte();
		companyCodePagingKey=model.getCompanyCodePagingKey();
		policyNumberPagingKey=model.getPolicyNumberPagingKey();
		policyFileCodePagingKey=model.getPolicyFileCodePagingKey();
		agentIdPagingKey=model.getAgentIdPagingKey();
		agentFileCodePagingKey=model.getAgentFileCodePagingKey();
		distributionAgentPagingKey=model.getDistributionAgentPagingKey();
		distributionAgentFileCodePagingKey=model.getDistributionAgentFileCodePagingKey();
		distributionAccountIdPagingKey=model.getDistributionAccountIdPagingKey();
		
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
     *
     *
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
@MetaData (size=3)
	public String getCompanyCode()
	{
		return this.companyCode;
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
     *
     *
	 *	@return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
@MetaData (size=15)
	public String getPolicyNumber()
	{
		return this.policyNumber;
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
     *
     *
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
@MetaData (size=10)
	public String getAgentId()
	{
		return this.agentId;
	}	
	
	
	/**
	 *  Sets a new value to the distribAgentId property.
	 *	@param value New value for distribAgentId property.
	 *  @see #getDistribAgentId
	 */
	public void setDistribAgentId(String value)
	{
		this.distribAgentId = value;
	}

	/**
	 *  Returns the current value of the distribAgentId property.
     *
     *
	 *	@return The value of the distribAgentId property.
	 *  @see #setDistribAgentId
	 */
@MetaData (size=10)
	public String getDistribAgentId()
	{
		return this.distribAgentId;
	}	
	
	
	/**
	 *  Sets a new value to the distribAcctId property.
	 *	@param value New value for distribAcctId property.
	 *  @see #getDistribAcctId
	 */
	public void setDistribAcctId(String value)
	{
		this.distribAcctId = value;
	}

	/**
	 *  Returns the current value of the distribAcctId property.
     *
     *
	 *	@return The value of the distribAcctId property.
	 *  @see #setDistribAcctId
	 */
@MetaData (size=6)
	public String getDistribAcctId()
	{
		return this.distribAcctId;
	}	
	
	public void setProcessDate(Date value)
	{
		this.processDate = value;
	}


	public Date getProcessDate()
	{
		return this.processDate;
	}	
	
	/**
	 *  Sets a new value to the payInd property.
	 *	@param value New value for payInd property.
	 *  @see #getPayInd
	 */
	public void setPayInd(String value)
	{
		this.payInd = value;
	}

	/**
	 *  Returns the current value of the payInd property.
     *
     *
	 *	@return The value of the payInd property.
	 *  @see #setPayInd
	 */
@MetaData (size=1)
	public String getPayInd()
	{
		return this.payInd;
	}	
	
	/**
	 *  Sets a new value to the contraPremiumInd property.
	 *	@param value New value for contraPremiumInd property.
	 *  @see #getContraPremiumInd
	 */
	public void setContraPremiumInd(String value)
	{
		this.contraPremiumInd = value;
	}

	/**
	 *  Returns the current value of the contraPremiumInd property.
     *
     *
	 *	@return The value of the contraPremiumInd property.
	 *  @see #setContraPremiumInd
	 */
@MetaData (size=1)
	public String getContraPremiumInd()
	{
		return this.contraPremiumInd;
	}	
	
	/**
	 *  Returns the current value of the reversalCode property.
     *
     *
	 *	@return The value of the reversalCode property.
	 *  @see #setReversalCode
	 */
@MetaData (size=8)
	public String getReversalCode()
	{
		return this.reversalCode;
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
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
        buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\npolicyNumber: ");
        buf.append(policyNumber);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\ndistribAgentId: ");
        buf.append(distribAgentId);
		buf.append("\ndistribAcctId: ");
        buf.append(distribAcctId);
		buf.append("\npayInd: ");
        buf.append(payInd);
		buf.append("\ncontraPremiumInd: ");
        buf.append(contraPremiumInd);
        buf.append("\nreversalCode: ");
        buf.append(reversalCode);
        
        buf.append("\ntype: ");
        buf.append(type);
        buf.append("\nagentFileCode: ");
        buf.append(agentFileCode);
        buf.append("\npolicyFileCode: ");
        buf.append(policyFileCode);
        buf.append("\neffectiveDateBegin: ");
        buf.append(effectiveDateBegin);
        buf.append("\neffectiveDateEnd: ");
        buf.append(effectiveDateEnd);
        buf.append("\nprocessDateBegin: ");
        buf.append(processDateBegin);
        buf.append("\nprocessDateEnd: ");
        buf.append(processDateEnd);
        buf.append("\nprofile: ");
        buf.append(profile);
        buf.append("\nisDistributionDriven: ");
        buf.append(isDistributionDriven);
        buf.append("\npayorAgentId: ");
        buf.append(payorAgentId);
        buf.append("\nreleaseDte: ");
        buf.append(releaseDte);
        buf.append("\ndistributionInd: ");
        buf.append(distributionInd);
        buf.append("\ncompanyCodePagingKey: ");
        buf.append(companyCodePagingKey);
        buf.append("\npolicyNumberPagingKey: ");
        buf.append(policyNumberPagingKey);
        buf.append("\npolicyFileCodePagingKey: ");
        buf.append(policyFileCodePagingKey);
        buf.append("\nagentIdKeyPagingKey: ");
        buf.append(agentIdPagingKey);
        buf.append("\nagentFileCodePagingKey: ");
        buf.append(agentFileCodePagingKey);
        buf.append("\ndistributionAgentPagingKey: ");
        buf.append(distributionAgentPagingKey);
        buf.append("\ndistributionAgentFileCodePagingKey: ");
        buf.append(distributionAgentFileCodePagingKey);
        buf.append("\ndistributionAccountIdPagingKey: ");
        buf.append(distributionAccountIdPagingKey);
        return buf.toString();
    }

	public String getProfile() {
		return profile;
	}
@MetaData (size=3)
	public void setProfile(String profile) {
		this.profile = profile;
	}

	public Date getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}
	
	public Date getEffectiveDateBegin() {
		return effectiveDateBegin;
	}

	public void setEffectiveDateBegin(Date effectiveDateBegin) {
		this.effectiveDateBegin = effectiveDateBegin;
	}
	
	public Date getEffectiveDateEnd() {
		return effectiveDateEnd;
	}

	public void setEffectiveDateEnd(Date effectiveDateEnd) {
		this.effectiveDateEnd = effectiveDateEnd;
	}	
	
	public Date getProcessDateBegin() {
		return processDateBegin;
	}

	public void setProcessDateBegin(Date processDateBegin) {
		this.processDateBegin = processDateBegin;
	}
	
	public Date getProcessDateEnd() {
		return processDateEnd;
	}

	public void setProcessDateEnd(Date processDateEnd) {
		this.processDateEnd = processDateEnd;
	}	
		
@MetaData (size=5)
	public Integer getDistribPercent() {
		return distribPercent;
	}

	public void setDistribPercent(Integer distribPercent) {
		this.distribPercent = distribPercent;
	}

@MetaData (size=13, scale=2)
	public Double getRealAmountPaid() {
		return realAmountPaid;
	}

	public void setRealAmountPaid(Double amount) {
		this.realAmountPaid = amount;
	}

	@MetaData (size=13, scale=2)
	public Double getOtherRealAmount() {
		return otherRealAmount;
	}

	public void setOtherRealAmount(Double otherAmount) {
		this.otherRealAmount = otherAmount;
	}
@MetaData (size=4)
	public String getPayEvent() {
		return payEvent;
	}

	public void setPayEvent(String payEvent) {
		this.payEvent = payEvent;
	}
	
	@MetaData (size=1)
	public String getAmountSign() {
		return amountSign;
	}

	public void setAmountSign(String amountSign) {
		this.amountSign = amountSign;
	}	

	@MetaData (size=5)
	public Integer getPolicyFileCode() {
		return policyFileCode;
	}

	public void setPolicyFileCode(Integer policyFileCode) {
		this.policyFileCode = policyFileCode;
	}

	@MetaData (size=9)
	public Integer getAgentFileCode() {
		return agentFileCode;
	}

	public void setAgentFileCode(Integer agentFileCode) {
		this.agentFileCode = agentFileCode;
	}
	
	@MetaData (size=4)
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}	

	@MetaData (size=5)
	public Integer getDistribFileCode() {
		return distribFileCode;
	}

	public void setDistribFileCode(Integer distribFileCode) {
		this.distribFileCode = distribFileCode;
	}	
	
	public void setIsDistributionDriven(String value)
	{
		this.isDistributionDriven = value;
	}

	@MetaData (size=1)
	public String getIsDistributionDriven()
	{
		return this.isDistributionDriven;
	}
	
	public void setPayorAgentId(String value)
	{
		this.payorAgentId = value;
	}

	@MetaData (size=10)
	public String getPayorAgentId()
	{
		return this.payorAgentId;
	}

	public void setBonusPlanId(String value) {
		this.bonusPlanId=value;
		
	}	
	public String getBonusPlanId() {
		return this.bonusPlanId;
		
	}	
	
	/**
	 * Sets a new value to the paymentAccount property.
	 * 
	 * @param value
	 *            New value for paymentAccount property.
	 * @see #getPaymentAccount
	 */
	public void setPaymentAccount(String value) {
		this.paymentAccount = value;
	}

	/**
	 * Returns the current value of the paymentAccount property.
	 * #renderdoc($columnData)
	 * 
	 * @return The value of the paymentAccount property.
	 * @see #setPaymentAccount
	 */
	public String getPaymentAccount() {
		return this.paymentAccount;
	}
	
	/**
	 *  Sets a new value to the distributionInd property.
	 *	@param value New value for distributionInd property.
	 *  @see #getDistributionInd
	 */
	public void setDistributionInd(String value)
	{
		this.distributionInd = value;
	}

	/**
	 *  Returns the current value of the distributionInd property.
     *
     *
	 *	@return The value of the distributionInd property.
	 *  @see #setDistributionInd
	 */
@MetaData (size=1)
	public String getDistributionInd()
	{
		return this.distributionInd;
	}	

	public Date getReleaseDte() {
		return this.releaseDte;
	}
	
	public void setReleaseDte(Date value) {
		this.releaseDte = value;
	}
	
	/**
	 * @return the page
	 */
	public String getPage() {
		return page;
	}

	/**
	 * @param page the page to set
	 */
	public void setPage(String page) {
		this.page = page;
	}

	public String getCompanyCodePagingKey() {
		return companyCodePagingKey;
	}

	public void setCompanyCodePagingKey(String companyCodePagingKey) {
		this.companyCodePagingKey = companyCodePagingKey;
	}

	public String getPolicyNumberPagingKey() {
		return policyNumberPagingKey;
	}

	public void setPolicyNumberPagingKey(String policyNumberPagingKey) {
		this.policyNumberPagingKey = policyNumberPagingKey;
	}

	public Integer getPolicyFileCodePagingKey() {
		return policyFileCodePagingKey;
	}

	public void setPolicyFileCodePagingKey(Integer policyFileCodePagingKey) {
		this.policyFileCodePagingKey = policyFileCodePagingKey;
	}

	public String getAgentIdPagingKey() {
		return agentIdPagingKey;
	}

	public void setAgentIdPagingKey(String agentIdPagingKey) {
		this.agentIdPagingKey = agentIdPagingKey;
	}

	public Integer getAgentFileCodePagingKey() {
		return agentFileCodePagingKey;
	}

	public void setAgentFileCodePagingKey(Integer agentFileCodePagingKey) {
		this.agentFileCodePagingKey = agentFileCodePagingKey;
	}

	public String getDistributionAgentPagingKey() {
		return distributionAgentPagingKey;
	}

	public void setDistributionAgentPagingKey(String distributionAgentPagingKey) {
		this.distributionAgentPagingKey = distributionAgentPagingKey;
	}

	public Integer getDistributionAgentFileCodePagingKey() {
		return distributionAgentFileCodePagingKey;
	}

	public void setDistributionAgentFileCodePagingKey(Integer distributionAgentFileCodePagingKey) {
		this.distributionAgentFileCodePagingKey = distributionAgentFileCodePagingKey;
	}

	public String getDistributionAccountIdPagingKey() {
		return distributionAccountIdPagingKey;
	}

	public void setDistributionAccountIdPagingKey(String distributionAccountIdPagingKey) {
		this.distributionAccountIdPagingKey = distributionAccountIdPagingKey;
	}
	
}
