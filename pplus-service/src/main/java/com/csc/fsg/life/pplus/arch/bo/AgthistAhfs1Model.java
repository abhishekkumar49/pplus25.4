package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1267, PPLUS-2425, ENH1294, ENH1291 */
/**'
   Data transfer interface that represents data in the AHFS1 table.
**/
public interface AgthistAhfs1Model 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCode property.  
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the companyCode property.
     *
     *
	 *  @return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	@MetaData (size=3)
	public String getCompanyCode();
	
	/**
	 *  Sets a new value to the policyNumber property.  
	 *  @param value New value for policyNumber property.
	 *  @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value);
	
	/**
	 *  Returns the current value of the policyNumber property.
     *
     *
	 *  @return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	@MetaData (size=15)
	public String getPolicyNumber();

	/**
	 *  Sets a new value to the agentId property.  
	 *  @param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value);
	
	/**
	 *  Returns the current value of the agentId property.
     *
     *
	 *  @return The value of the agentId property.
	 *  @see #setAgentId
	 */
	@MetaData (size=10)
	public String getAgentId();
	
	
	/**
	 *  Sets a new value to the distribAgentId property.  
	 *  @param value New value for distribAgentId property.
	 *  @see #getDistribAgentId
	 */
	public void setDistribAgentId(String value);
	
	/**
	 *  Returns the current value of the distribAgentId property.
     *
     *
	 *  @return The value of the distribAgentId property.
	 *  @see #setDistribAgentId
	 */
	@MetaData (size=10)
	public String getDistribAgentId();
	
	/**
	 *  Sets a new value to the distribAcctId property.  
	 *  @param value New value for distribAcctId property.
	 *  @see #getDistribAcctId
	 */
	public void setDistribAcctId(String value);
	
	/**
	 *  Returns the current value of the distribAcctId property.
     *
     *
	 *  @return The value of the distribAcctId property.
	 *  @see #setDistribAcctId
	 */
	@MetaData (size=6)
	public String getDistribAcctId();
	
	public void setProcessDate(Date value);
	
	public Date getProcessDate();
	
	public void setRealAmountPaid(Double value);
	
	@MetaData (size=13, scale=2)
	public Double getRealAmountPaid();
	
	public void setOtherRealAmount(Double value);
	
	@MetaData (size=13, scale=2)
	public Double getOtherRealAmount();
	
	public void setDistribPercent(Integer value);
	
	@MetaData (size=5)
	public Integer getDistribPercent();
	
	public void setProfile(String value);
	
	@MetaData (size=3)
	public String getProfile();
	
	
	/**
	 *  Sets a new value to the payInd property.  
	 *  @param value New value for payInd property.
	 *  @see #getPayInd
	 */
	public void setPayInd(String value);
	
	/**
	 *  Returns the current value of the payInd property.
     *
     *
	 *  @return The value of the payInd property.
	 *  @see #setPayInd
	 */
	@MetaData (size=1)
	public String getPayInd();
	
	/**
	 *  Sets a new value to the contraPremiumInd property.  
	 *  @param value New value for contraPremiumInd property.
	 *  @see #getContraPremiumInd
	 */
	public void setContraPremiumInd(String value);
	
	/**
	 *  Returns the current value of the contraPremiumInd property.
     *
     *
	 *  @return The value of the contraPremiumInd property.
	 *  @see #setContraPremiumInd
	 */
	@MetaData (size=1)
	public String getContraPremiumInd();
	

	
	
	/**
	 *  Returns the current value of the reversalCode property.
     *
     *
	 *	@return The value of the reversalCode property.
	 *  @see #setReversalCode
	 */
	@MetaData (size=8)
	public String getReversalCode();
		
	
	/**
	 *  Sets a new value to the reversalCode property.
	 *	@param value New value for reversalCode property.
	 *  @see #getReversalCode
	 */
	public void setReversalCode(String value);
	
	public Date getEffectiveDate();
	
	public void setEffectiveDate(Date value);
	
	public Date getEffectiveDateBegin();
	
	public void setEffectiveDateBegin(Date value);
	
	public Date getEffectiveDateEnd();
	
	public void setEffectiveDateEnd(Date value);
		
	public Date getProcessDateBegin();
	
	public void setProcessDateBegin(Date value);
	
	public Date getProcessDateEnd();
	
	public void setProcessDateEnd(Date value);
	
	@MetaData (size=4)
	public String getPayEvent();
	
	public void setPayEvent(String value);
	
	@MetaData (size=1)
	public String getAmountSign();
	
	public void setAmountSign(String value);
	
	@MetaData (size=5)
	public Integer getDistribFileCode();
	
	public void setDistribFileCode(Integer value);
		
	public void setPolicyFileCode(Integer value);
	
	@MetaData (size=5)
	public Integer getPolicyFileCode();

	public void setAgentFileCode(Integer value);
	
	@MetaData (size=9)
	public Integer getAgentFileCode();
	
	public void setType(String value);
	
	@MetaData (size=4)
	public String getType();
	
	@MetaData (size=1)
	public String getIsDistributionDriven();
	
	public void setIsDistributionDriven(String value);
	
	public void setPayorAgentId(String value);
	
	@MetaData (size=10)
	public String getPayorAgentId();

	public String getBonusPlanId();
	public void setBonusPlanId(String Value);
	
	/**
	 *  Sets a new value to the paymentAccount property.  
	 *  @param value New value for paymentAccount property.
	 *  @see #getPaymentAccount
	 */
	public void setPaymentAccount(String value);
	
	/**
	 *  Returns the current value of the paymentAccount property.
	 *  @return The value of the paymentAccount property.
	 *  @see #setPaymentAccount
	 */
	@MetaData (size=2, avref="PaymentAccount")	
	public String getPaymentAccount();
	
	/**
	 *  Sets a new value to the distributionInd property.  
	 *  @param value New value for distributionInd property.
	 *  @see #getDistributionInd
	 */
	public void setDistributionInd(String value);
	
	/**
	 *  Returns the current value of the distributionInd property.
     *
     *
	 *  @return The value of the distributionInd property.
	 *  @see #setDistributionInd
	 */
	@MetaData (size=1)
	public String getDistributionInd();
	
	public void setReleaseDte(Date value);
	
	public Date getReleaseDte();
	
	/**
	 * @return the page
	 */
	public String getPage();

	/**
	 * @param page the page to set
	 */
	public void setPage(String page);
	
	public String getCompanyCodePagingKey();

	public void setCompanyCodePagingKey(String companyCodePagingKey) ;

	public String getPolicyNumberPagingKey();

	public void setPolicyNumberPagingKey(String policyNumberPagingKey);

	public Integer getPolicyFileCodePagingKey();

	public void setPolicyFileCodePagingKey(Integer policyFileCodePagingKey);

	public String getAgentIdPagingKey();

	public void setAgentIdPagingKey(String agentIdKeyPagingKey);

	public Integer getAgentFileCodePagingKey();

	public void setAgentFileCodePagingKey(Integer agentFileCodePagingKey);

	public String getDistributionAgentPagingKey() ;

	public void setDistributionAgentPagingKey(String distributionAgentPagingKey);

	public Integer getDistributionAgentFileCodePagingKey() ;

	public void setDistributionAgentFileCodePagingKey(Integer distributionAgentFileCodePagingKey) ;

	public String getDistributionAccountIdPagingKey();

	public void setDistributionAccountIdPagingKey(String distributionAccountIdPagingKey);
	
}
