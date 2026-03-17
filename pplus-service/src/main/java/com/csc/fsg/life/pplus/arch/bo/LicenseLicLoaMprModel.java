package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1246, PPLUS-323, ENH1291 */

/**
 * Data transfer interface that represents data in the LICENSE, LICLOA and MPR
 * tables.
 **/
public interface LicenseLicLoaMprModel extends UserContextAware {
	
	/**
	 *  Sets a new value to the mstrCompanyCode property.  
	 *  @param value New value for mstrCompanyCode property.
	 */
	public void setMstrCompanyCode(String value);
	
	/**
	 *  @return The value of the mstrCompanyCode property.
	 */
	@MetaData (size=3)	
	public String getMstrCompanyCode();
	
	/**
	 *  Sets a new value to the mstrAgentId property.  
	 *  @param value New value for mstrAgentId property.
	 */
	public void setMstrAgentId(String value);
	
	/**
	 *  @return The value of the mstrAgentId property.
	 */
	@MetaData (size=10)	
	public String getMstrAgentId();
	
	/**
	 *  @param value New value for stateCode property.
	 */
	public void setStateCode(String value);
	
	/**
	 *  @return The value of the stateCode property.
	 */
    @MetaData (size=2, required=false, avref="LicenseStateCode")
	public String getStateCode();
	
	/**
	 *  @param value New value for licenseType property.
	 */
	public void setLicenseType(String value);
	
	/**
	 *  @return The value of the licenseType property.
	 */
	 @MetaData (size=2, required=false, avref="LicenseType")
	public String getLicenseType();
	
	/**
	 *  @param value New value for licenseNumber property.
	 */
	public void setLicenseNumber(String value);
	
	/**
	 *  @return The value of the licenseNumber property.
	 */
	@MetaData (size=20)	
	public String getLicenseNumber();
	
	/**
	 *  @param value New value for corporateAgentId property.
	 */
	public void setCorporateAgentId(String value);
	
	/**
	 *  @return The value of the corporateAgentId property.
	 */
	@MetaData (size=10)	
	public String getCorporateAgentId();
	
	/**
	 *  @param value New value for countryCode property.
	 */
	public void setCountryCode(String value);
	
	/**
	 *  @return The value of the countryCode property.
	 */
	@MetaData (size=2)	
	public String getCountryCode();
	
	/**
	 *  @param value New value for residentInd property.
	 */
	public void setResidentInd(String value);
	
	/**
	 *  @return The value of the residentInd property.
	 */
	@MetaData (size=1)	
	public String getResidentInd();
	
	/**
	 *  @param value New value for licExpirationDte property.
	 */
	public void setLicExpirationDte(Date value);
	
	/**
	 *  @return The value of the licExpirationDte property.
	 */
	public Date getLicExpirationDte();
	
	/**
	 *  @param value New value for lastChgOperator property.
	 */
	public void setLastChgOperator(String value);
	
	/**
	 *  @return The value of the lastChgOperator property.
	 */
	@MetaData (size=8)	
	public String getLastChgOperator();
	
	/**
	 *  @param value New value for lastChangeDte property.
	 */
	public void setLastChangeDte(Date value);
	
	/**
	 *  @return The value of the lastChangeDte property.
	 */
	public Date getLastChangeDte();
	
	/**
	 *  @param value New value for userArea property.
	 */
	public void setUserArea(String value);
	
	/**
	 *  @return The value of the userArea property.
	 */
	@MetaData (size=60)	
	public String getUserArea();
	
	/**
	 *  @param value New value for timeStamp property.
	 */
	public void setTimeStamp(Timestamp value);
	
	/**
	 *  @return The value of the timeStamp property.
	 */
	@MetaData (size=26)	
	public Timestamp getTimeStamp();
	
	/**
	 *  @param value New value for licLoaEffDt property.
	 */
	public void setLicLoaEffDt(Date value);
	
	/**
	 *  @return The value of the licLoaEffDt property.
	 */
	public Date getLicLoaEffDt();
	
	/**
	 *  @param value New value for licenseLoa property.
	 */
	public void setLicenseLoa(String value);
	
	/**
	 *  @return The value of the licenseLoa property.
	 */
    @MetaData (size=2, required=false, avref="LobCode")
	public String getLicenseLoa();
	
	/**
	 *  @param value New value for licLoaTermDt property.
	 */
	public void setLicLoaTermDt(Date value);
	
	/**
	 *  @return The value of the licLoaTermDt property.
	 */
	public Date getLicLoaTermDt();
	
	/**
	 *  @param value New value for lastChangeOper property.
	 */
	public void setLastChangeOper(String value);
	
	/**
	 *  @return The value of the lastChangeOper property.
	 */
	@MetaData (size=8)	
	public String getLastChangeOper();
	
	/**
	 *  @param value New value for lastChangeDte property.
	 */
	public void setLoaLastChangeDte(Date value);
	
	/**
	 *  @return The value of the lastChangeDte property.
	 */
	public Date getLoaLastChangeDte();
	
	/**
	 *  @param value New value for licenseLoaStatus property.
	 */
	public void setLicenseLoaStatus(String value);
	
	/**
	 *  @return The value of the licenseLoaStatus property.
	 */
	@MetaData (size=1, required=false, avref="LicenseStatus")
	public String getLicenseLoaStatus();
	
	/**
	 *  @param value New value for termLoaReason property.
	 */
	public void setTermLoaReason(String value);
	
	/**
	 *  @return The value of the termLoaReason property.
	 *  @see #setTermLoaReason
	 */
	@MetaData (size=2)	
	public String getTermLoaReason();
	
	/**
	 *  @param value New value for userArea property.
	 */
	public void setLoaUserArea(String value);
	
	/**
	 *  @return The value of the userArea property.
	 */
	@MetaData (size=60)	
	public String getLoaUserArea();
	
	/**
	 *  @param value New value for timeStamp property.
	 */
	public void setLoaTimeStamp(Timestamp value);
	
	/**
	 *  @return The value of the timeStamp property.
	 */
	@MetaData (size=26)	
	public Timestamp getLoaTimeStamp();
	
	/**
	 *	@return The value of the statCompanyCode property.
	 */
	public String getStatCompanyCode();

	/**
	 *	@param value New value for mstrCompanyCode property.
	 */
	public void setStatCompanyCode(String value);
	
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
	public void setCorporateName(String corporateName) ;
	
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
	 * @return the startLicLoaEffDt
	 */
	public Date getStartLicLoaEffDt();

	/**
	 * @param startLicLoaEffDt the startLicLoaEffDt to set
	 */
	public void setStartLicLoaEffDt(Date startLicLoaEffDt);

	/**
	 * @return the endLicLoaEffDt
	 */
	public Date getEndLicLoaEffDt();

	/**
	 * @param endLicLoaEffDt the endLicLoaEffDt to set
	 */
	public void setEndLicLoaEffDt(Date endLicLoaEffDt);
	
	/**
	 * @return the startLicExpirationDte
	 */
	public Date getStartLicExpirationDte();

	/**
	 * @param startLicExpirationDte the startLicExpirationDte to set
	 */
	public void setStartLicExpirationDte(Date startLicExpirationDte);

	/**
	 * @return the endLicExpirationDte
	 */
	public Date getEndLicExpirationDte();

	/**
	 * @param endLicExpirationDte the endLicExpirationDte to set
	 */
	public void setEndLicExpirationDte(Date endLicExpirationDte);

	/**
	 * @return the licRenewalDate
	 */
	public Date getLicRenewalDate();

	/**
	 * @param licRenewalDate the licRenewalDate to set
	 */
	public void setLicRenewalDate(Date licRenewalDate);
	
	/**
	 * @return the page
	 */
	public String getPage();

	/**
	 * @param page the page to set
	 */
	public void setPage(String page);
	

	@MetaData (size=10)
	public String getMstrAgentIdPagingKey() ;

	public void setMstrAgentIdPagingKey(String mstrAgentIdPagingKey) ;

	@MetaData (size=3, required=false)
	public String getStateCodePagingKey();

	public void setStateCodePagingKey(String stateCodePagingKey) ;

	public String getLicenseTypePagingKey();

	public void setLicenseTypePagingKey(String licenseTypePagingKey);

	public String getLicLoaPagingKey();

	public void setLicLoaPagingKey(String licLoaPagingKey);

	public Date getLicLoaTermDatePagingkey();

	public void setLicLoaTermDatePagingKey(Date licLoaDateTermPagingKey);
}
