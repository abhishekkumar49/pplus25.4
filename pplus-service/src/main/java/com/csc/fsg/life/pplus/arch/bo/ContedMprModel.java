package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1246, PPLUS-2337, ENH1291 */

/**
 * Data transfer interface that represents data in the CONTED and MPR tables.
 **/
public interface ContedMprModel 
	extends UserContextAware{
	
	/**
	 * @return the mstrCompanyCode
	 */
	@MetaData (size=3)
	public String getMstrCompanyCode();

	/**
	 * @param mstrCompanyCode the mstrCompanyCode to set
	 */
	public void setMstrCompanyCode(String mstrCompanyCode);

	/**
	 * @return the mstrAgentId
	 */
	@MetaData (size=10)
	public String getMstrAgentId();

	/**
	 * @param mstrAgentId the mstrAgentId to set
	 */
	public void setMstrAgentId(String mstrAgentId);
	
	/**
	 * @return the stateCode
	 */
	@MetaData (size=3, required=false, avref="StateCode")
	public String getStateCode();

	/**
	 * @param stateCode the stateCode to set
	 */
	public void setStateCode(String stateCode);

	/**
	 * @return the productTraining
	 */
	@MetaData (size=6, required=false, avref="ProductTraining")
	public String getProductTraining();

	/**
	 * @param productTraining the productTraining to set
	 */
	public void setProductTraining(String productTraining);

	/**
	 * @return the ceuEffectiveDt
	 */
	public Date getCeuEffectiveDt();

	/**
	 * @param ceuEffectiveDt the ceuEffectiveDt to set
	 */
	public void setCeuEffectiveDt(Date ceuEffectiveDt);

	/**
	 * @return the ceuExpirationDt
	 */
	public Date getCeuExpirationDt();

	/**
	 * @param ceuExpirationDt the ceuExpirationDt to set
	 */
	public void setCeuExpirationDt(Date ceuExpirationDt);

	/**
	 * @return the courseHours
	 */
	public Integer getCourseHours();

	/**
	 * @param courseHours the courseHours to set
	 */
	@MetaData (size=5)
	public void setCourseHours(Integer courseHours);

	/**
	 * @return the lastChangeOper
	 */
	@MetaData (size=8)
	public String getLastChangeOper();

	/**
	 * @param lastChangeOper the lastChangeOper to set
	 */
	public void setLastChangeOper(String lastChangeOper);

	/**
	 * @return the lastChangeDte
	 */
	public Date getLastChangeDte();

	/**
	 * @param lastChangeDte the lastChangeDte to set
	 */
	public void setLastChangeDte(Date lastChangeDte);

	/**
	 * @return the userArea
	 */
	@MetaData (size=60)
	public String getUserArea();

	/**
	 * @param userArea the userArea to set
	 */
	public void setUserArea(String userArea);

	/**
	 * @return the timeStamp
	 */
	@MetaData (size=26)
	public Timestamp getTimeStamp();

	/**
	 * @param timeStamp the timeStamp to set
	 */
	public void setTimeStamp(Timestamp timeStamp);

	/**
	 * @return the agentName
	 */
	@MetaData (size=65)
	public String getAgentName();

	/**
	 * @param agentName the agentName to set
	 */
	public void setAgentName(String agentName);

	/**
	 * @return the nationalProdNo
	 */
	@MetaData (size=10)
	public String getNationalProdNo();

	/**
	 * @param nationalProdNo the nationalProdNo to set
	 */
	public void setNationalProdNo(String nationalProdNo);

	/**
	 * @return the firstName
	 */
	@MetaData (size=25)
	public String getFirstName();

	/**
	 * @param firstName the firstName to set
	 */
	public void setFirstName(String firstName);

	/**
	 * @return the lastName
	 */
	@MetaData (size=35)
	public String getLastName();

	/**
	 * @param lastName the lastName to set
	 */
	public void setLastName(String lastName);
	
	/**
	 * @return the corporateName
	 */
	@MetaData (size=80)
	public String getCorporateName();

	/**
	 * @param corporateName the corporateName to set
	 */
	public void setCorporateName(String corporateName);

	/**
	 * @return the sexCode
	 */
	@MetaData (size=1)
	public String getSexCode();

	/**
	 * @param sexCode the sexCode to set
	 */
	public void setSexCode(String sexCode);
	
	/**
	 * @return the payNameCode
	 */
	@MetaData (size=1)
	public String getPayNameCode();

	/**
	 * @param payNameCode the payNameCode to set
	 */
	public void setPayNameCode(String payNameCode);

	/**
	 * @return the startCeuExpirationDt
	 */
	public Date getStartCeuExpirationDt();

	/**
	 * @param startCeuExpirationDt the startCeuExpirationDt to set
	 */
	public void setStartCeuExpirationDt(Date startDate);

	/**
	 * @return the endCeuExpirationDt
	 */
	public Date getEndCeuExpirationDt();

	/**
	 * @param endCeuExpirationDt the endCeuExpirationDt to set
	 */
	public void setEndCeuExpirationDt(Date endCeuExpirationDt);

	/**
	 * @return the startCeuEffectiveDt
	 */
	public Date getStartCeuEffectiveDt();
	
	/**
	 * @param startCeuEffectiveDt the startCeuEffectiveDt to set
	 */
	public void setStartCeuEffectiveDt(Date startCeuEffectiveDt);

	/**
	 * @return the endCeuEffectiveDt
	 */
	public Date getEndCeuEffectiveDt();

	/**
	 * @param endEffDate the endEffDate to set
	 */
	public void setEndCeuEffectiveDt(Date endCeuEffectiveDt);
	
	/**
	 * @return the regSubmitDate
	 */
	public Date getRegSubmitDate();

	/**
	 * @param regSubmitDate the regSubmitDate to set
	 */
	public void setRegSubmitDate(Date regSubmitDate);
	
	/**
	 * @return the registrationStatus
	 */
	@MetaData (required=false, avref="RegistrationStatus")
	public String getRegistrationStatus();

	/**
	 * @param registrationStatus the registrationStatus to set
	 */
	public void setRegistrationStatus(String registrationStatus);

	/**
	 * @return the courCompDate
	 */
	public Date getCourCompDate();

	/**
	 * @param courCompDate the courCompDate to set
	 */
	public void setCourCompDate(Date courCompDate);
	
	/**
	 * @return the page
	 */
	public String getPage();

	/**
	 * @param page the page to set
	 */
	public void setPage(String page);
	
	/**
	 * @return the mstrAgentId
	 */
	@MetaData (size=10)
	public String getMstrAgentIdPagingKey();

	/**
	 * @param mstrAgentId the mstrAgentId to set
	 */
	public void setMstrAgentIdPagingKey(String mstrAgentId);
	
	/**
	 * @return the stateCode
	 */
	@MetaData (size=3, required=false)
	public String getStateCodePagingKey();

	/**
	 * @param stateCode the stateCode to set
	 */
	public void setStateCodePagingKey(String stateCode);

	/**
	 * @return the productTraining
	 */
	@MetaData (size=6, required=false)
	public String getProductTrainingPagingKey();

	/**
	 * @param productTraining the productTraining to set
	 */
	public void setProductTrainingPagingKey(String productTraining);

	/**
	 * @return the ceuEffectiveDt
	 */
	public Date getCeuEffectiveDtPagingKey();

	/**
	 * @param ceuEffectiveDt the ceuEffectiveDt to set
	 */
	public void setCeuEffectiveDtPagingKey(Date ceuEffectiveDt);


}
