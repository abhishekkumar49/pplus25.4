package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: PPLUS-2504 */

/**
   Data transfer interface that represents data in the TOBHO table.
**/
public interface TobhoModel 
	extends UserContextAware{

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
	 *  Sets a new value to the statCompanyCode property.  
	 *  @param value New value for statCompanyCode property.
	 *  @see #getStatCompanyCode
	 */
	public void setStatCompanyCode(String value);
	
	/**
	 *  Returns the current value of the statCompanyCode property.
	 *  @return The value of the statCompanyCode property.
	 *  @see #setStatCompanyCode
	 */
	@MetaData (size=3)	
	public String getStatCompanyCode();
	
	/**
	 *  Sets a new value to the issueState property.  
	 *  @param value New value for issueState property.
	 *  @see #getIssueState
	 */
	public void setIssueState(String value);
	
	/**
	 *  Returns the current value of the issueState property.
	 *  @return The value of the issueState property.
	 *  @see #setIssueState
	 */
	@MetaData (size=3)	
	public String getIssueState();
	
	/**
	 *  Sets a new value to the variationCode1 property.  
	 *  @param value New value for variationCode1 property.
	 *  @see #getVariationCode1
	 */
	public void setVariationCode1(String value);
	
	/**
	 *  Returns the current value of the variationCode1 property.
	 *  @return The value of the variationCode1 property.
	 *  @see #setVariationCode1
	 */
	@MetaData (size=1)	
	public String getVariationCode1();
	
	/**
	 *  Sets a new value to the variationCode2 property.  
	 *  @param value New value for variationCode2 property.
	 *  @see #getVariationCode2
	 */
	public void setVariationCode2(String value);
	
	/**
	 *  Returns the current value of the variationCode2 property.
	 *  @return The value of the variationCode2 property.
	 *  @see #setVariationCode2
	 */
	@MetaData (size=1)	
	public String getVariationCode2();
	
	/**
	 *  Sets a new value to the planCode property.  
	 *  @param value New value for planCode property.
	 *  @see #getPlanCode
	 */
	public void setPlanCode(String value);
	
	/**
	 *  Returns the current value of the planCode property.
	 *  @return The value of the planCode property.
	 *  @see #setPlanCode
	 */
	@MetaData (size=6)	
	public String getPlanCode();
	
	/**
	 *  Sets a new value to the businessEvent property.  
	 *  @param value New value for businessEvent property.
	 *  @see #getBusinessEvent
	 */
	public void setBusinessEvent(String value);
	
	/**
	 *  Returns the current value of the businessEvent property.
	 *  @return The value of the businessEvent property.
	 *  @see #setBusinessEvent
	 */
	@MetaData (size=4)	
	public String getBusinessEvent();
	
	/**
	 *  Sets a new value to the initialPaidInd property.  
	 *  @param value New value for initialPaidInd property.
	 *  @see #getInitialPaidInd
	 */
	public void setInitialPaidInd(String value);
	
	/**
	 *  Returns the current value of the initialPaidInd property.
	 *  @return The value of the initialPaidInd property.
	 *  @see #setInitialPaidInd
	 */
	@MetaData (size=1)	
	public String getInitialPaidInd();
	
	/**
	 *  Sets a new value to the hierLevel property.  
	 *  @param string New value for hierLevel property.
	 *  @see #getHierLevel
	 */
	public void setHierLevel(String string);
	
	/**
	 *  Returns the current value of the hierLevel property.
	 *  @return The value of the hierLevel property.
	 *  @see #setHierLevel
	 */
	@MetaData (size=4)	
	public String getHierLevel();
	
	/**
	 *  Sets a new value to the roleCode property.  
	 *  @param value New value for roleCode property.
	 *  @see #getRoleCode
	 */
	public void setRoleCode(String value);
	
	/**
	 *  Returns the current value of the roleCode property.
	 *  @return The value of the roleCode property.
	 *  @see #setRoleCode
	 */
	@MetaData (size=2)	
	public String getRoleCode();
	
	/**
	 *  Sets a new value to the payNameType property.  
	 *  @param value New value for payNameType property.
	 *  @see #getPayNameType
	 */
	public void setPayNameType(String value);
	
	/**
	 *  Returns the current value of the payNameType property.
	 *  @return The value of the payNameType property.
	 *  @see #setPayNameType
	 */
	@MetaData (size=1)	
	public String getPayNameType();
	
	/**
	 *  Sets a new value to the effectiveDate property.  
	 *  @param value New value for effectiveDate property.
	 *  @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value);
	
	/**
	 *  Returns the current value of the effectiveDate property.
	 *  @return The value of the effectiveDate property.
	 *  @see #setEffectiveDate
	 */
	public Date getEffectiveDate();
	
	/**
	 *  Sets a new value to the issueStateVr property.  
	 *  @param value New value for issueStateVr property.
	 *  @see #getIssueStateVr
	 */
	public void setIssueStateVr(String value);
	
	/**
	 *  Returns the current value of the issueStateVr property.
	 *  @return The value of the issueStateVr property.
	 *  @see #setIssueStateVr
	 */
	@MetaData (size=1)	
	public String getIssueStateVr();
	
	/**
	 *  Sets a new value to the residentStateVr property.  
	 *  @param value New value for residentStateVr property.
	 *  @see #getResidentStateVr
	 */
	public void setResidentStateVr(String value);
	
	/**
	 *  Returns the current value of the residentStateVr property.
	 *  @return The value of the residentStateVr property.
	 *  @see #setResidentStateVr
	 */
	@MetaData (size=1)	
	public String getResidentStateVr();
	
	/**
	 *  Sets a new value to the appSignStateVr property.  
	 *  @param value New value for appSignStateVr property.
	 *  @see #getAppSignStateVr
	 */
	public void setAppSignStateVr(String value);
	
	/**
	 *  Returns the current value of the appSignStateVr property.
	 *  @return The value of the appSignStateVr property.
	 *  @see #setAppSignStateVr
	 */
	@MetaData (size=1)	
	public String getAppSignStateVr();
	
	/**
	 *  Sets a new value to the polDelStateVr property.  
	 *  @param value New value for polDelStateVr property.
	 *  @see #getPolDelStateVr
	 */
	public void setPolDelStateVr(String value);
	
	/**
	 *  Returns the current value of the polDelStateVr property.
	 *  @return The value of the polDelStateVr property.
	 *  @see #setPolDelStateVr
	 */
	@MetaData (size=1)	
	public String getPolDelStateVr();
	
	/**
	 *  Sets a new value to the rsdntCountyVr property.  
	 *  @param value New value for rsdntCountyVr property.
	 *  @see #getRsdntCountyVr
	 */
	public void setRsdntCountyVr(String value);
	
	/**
	 *  Returns the current value of the rsdntCountyVr property.
	 *  @return The value of the rsdntCountyVr property.
	 *  @see #setRsdntCountyVr
	 */
	@MetaData (size=1)	
	public String getRsdntCountyVr();
	
	/**
	 *  Sets a new value to the nonRsdntCtyVr property.  
	 *  @param value New value for nonRsdntCtyVr property.
	 *  @see #getNonRsdntCtyVr
	 */
	public void setNonRsdntCtyVr(String value);
	
	/**
	 *  Returns the current value of the nonRsdntCtyVr property.
	 *  @return The value of the nonRsdntCtyVr property.
	 *  @see #setNonRsdntCtyVr
	 */
	@MetaData (size=1)	
	public String getNonRsdntCtyVr();
	
	/**
	 *  Sets a new value to the trainingVr property.  
	 *  @param value New value for trainingVr property.
	 *  @see #getTrainingVr
	 */
	public void setTrainingVr(String value);
	
	/**
	 *  Returns the current value of the trainingVr property.
	 *  @return The value of the trainingVr property.
	 *  @see #setTrainingVr
	 */
	@MetaData (size=1)	
	public String getTrainingVr();
	
	/**
	 *  Sets a new value to the finraVr property.  
	 *  @param value New value for finraVr property.
	 *  @see #getFinraVr
	 */
	public void setFinraVr(String value);
	
	/**
	 *  Returns the current value of the finraVr property.
	 *  @return The value of the finraVr property.
	 *  @see #setFinraVr
	 */
	@MetaData (size=1)	
	public String getFinraVr();
	
	/**
	 *  Sets a new value to the amlVr property.  
	 *  @param value New value for amlVr property.
	 *  @see #getAmlVr
	 */
	public void setAmlVr(String value);
	
	/**
	 *  Returns the current value of the amlVr property.
	 *  @return The value of the amlVr property.
	 *  @see #setAmlVr
	 */
	@MetaData (size=1)	
	public String getAmlVr();
	
	/**
	 *  Sets a new value to the genProdTrngVr property.  
	 *  @param value New value for genProdTrngVr property.
	 *  @see #getGenProdTrngVr
	 */
	public void setGenProdTrngVr(String value);
	
	/**
	 *  Returns the current value of the genProdTrngVr property.
	 *  @return The value of the genProdTrngVr property.
	 *  @see #setGenProdTrngVr
	 */
	@MetaData (size=1)	
	public String getGenProdTrngVr();
	
	/**
	 *  Sets a new value to the nationalRegLic property.  
	 *  @param value New value for nationalRegLic property.
	 *  @see #getNationalRegLic
	 */
	public void setNationalRegLic(String value);
	
	/**
	 *  Returns the current value of the nationalRegLic property.
	 *  @return The value of the nationalRegLic property.
	 *  @see #setNationalRegLic
	 */
	@MetaData (size=6)	
	public String getNationalRegLic();
	
	/**
	 *  Sets a new value to the nationalRegGpt property.  
	 *  @param value New value for nationalRegGpt property.
	 *  @see #getNationalRegGpt
	 */
	public void setNationalRegGpt(String value);
	
	/**
	 *  Returns the current value of the nationalRegGpt property.
	 *  @return The value of the nationalRegGpt property.
	 *  @see #setNationalRegGpt
	 */
	@MetaData (size=6)	
	public String getNationalRegGpt();

}
