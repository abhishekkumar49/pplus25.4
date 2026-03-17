package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1246, ENH1291 */

/**
 * Data transfer interface that represents data in the APPT, APPTLOA, MPR and
 * LICENSE tables.
 **/
public interface AppointmentApptLoaMprLicenseModel extends UserContextAware {
	
	/**
	 *	@return The value of the mstrCompanyCode property.
	 */
	@MetaData (size=3)	
	public String getMstrCompanyCode() ;
	
	/**
	 *	@param value New value for mstrCompanyCode property.
	 */
	public void setMstrCompanyCode(String value) ;
	
	/**
	 *	@return The value of the mstrAgentId property.
	 */
	@MetaData (size=10)	
	public String getMstrAgentId();
	
	/**
	 *	@param value New value for mstrCompanyCode property.
	 */
	public void setMstrAgentId(String value);
	
	/**
	 *	@return The value of the statCompanyCode property.
	 */
	@MetaData (size=2, required=false, avref="StatCompanyCode")
	public String getStatCompanyCode();
	
	/**
	 *	@param value New value for mstrCompanyCode property.
	 */
	public void setStatCompanyCode(String value);

	/**
	 *	@return The value of the stateCode property.
	 */
	@MetaData (size=2, required=false, avref="LicenseStateCode")
	public String getStateCode();

	/**
	 *	@param value New value for stateCode property.
	 */
	public void setStateCode(String value);

	/**
	 *	@return The value of the apptType property.
	 */
	@MetaData (size=2, required=false, avref="LicenseType")
	public String getApptType();

	/**
	 *	@param value New value for apptType property.
	 */
	public void setApptType(String value);

	/**
	 *	@return The value of the corporateAgentId property.
	 */
	@MetaData (size=10)	
	public String getCorporateAgentId();

	/**
	 *	@param value New value for corporateAgentId property.
	 */
	public void setCorporateAgentId(String value);

	/**
	 *	@return The value of the lastChgOperator property.
	 */
	@MetaData (size=8)	
	public String getLastChgOperator() ;

	/**
	 *	@param value New value for lastChgOperator property.
	 */
	public void setLastChgOperator(String value);

	/**
	 *	@return The value of the lastChangeDte property.
	 */
	public Date getLastChangeDte();

	/**
	 *	@param value New value for lastChangeDte property.
	 */
	public void setLastChangeDte(Date value);

	/**
	 *	@return The value of the userArea property.
	 */
	@MetaData (size=60)	
	public String getUserArea();

	/**
	 *	@param value New value for userArea property.
	 */
	public void setUserArea(String value);

	/**
	 *	@return The value of the timeStamp property.
	 */
	@MetaData (size=26)	
	public Timestamp getTimeStamp() ;

	/**
	 *	@param value New value for timeStamp property.
	 */
	public void setTimeStamp(Timestamp value);

	/**
	 *	@return The value of the loaCode property.
	 */
	@MetaData (size=2, required=false, avref="LobCode")
	public String getLoaCode();

	/**
	 *	@param value New value for loaCode property.
	 */
	public void setLoaCode(String value);

	/**
	 *	@return The value of the apptLoaTermDate property.
	 */
	public Date getApptLoaTermDate();

	/**
	 *	@param value New value for apptLoaTermDate property.
	 */
	public void setApptLoaTermDate(Date value);

	/**
	 *	@return The value of the apptLoaEffDate property.
	 */
	public Date getApptLoaEffDate();

	/**
	 *	@param value New value for apptLoaEffDate property.
	 */
	public void setApptLoaEffDate(Date value);

	/**
	 *	@return The value of the apptLoaStatus property.
	 */
	@MetaData (size=2, required=false, avref="LicenseStatus")
	public String getApptLoaStatus();

	/**
	 *	@param value New value for apptLoaStatus property.
	 */
	public void setApptLoaStatus(String value);

	/**
	 *	@return The value of the loaTermReason property.
	 */
	public String getLoaTermReason();

	/**
	 *	@param value New value for loaTermReason property.
	 */
	public void setLoaTermReason(String value);
	
	/**
	 *	@return The value of the lastChangeOper property.
	 */
	@MetaData (size=8)	
	public String getLastChangeOper();

	/**
	 *	@param value New value for lastChangeOper property.
	 */
	public void setLastChangeOper(String value);

	/**
	 *	@return The value of the loaLastChangeDte property.
	 */
	public Date getLoaLastChangeDte();

	/**
	 *	@param value New value for loaLastChangeDte property.
	 */
	public void setLoaLastChangeDte(Date value);
	
	/**
	 *	@return The value of the loaUserArea property.
	 */
	@MetaData (size=60)	
	public String getLoaUserArea();

	/**
	 *	@param value New value for loaUserArea property.
	 */
	public void setLoaUserArea(String value);

	/**
	 *	@return The value of the loaTimeStamp property.
	 */
	@MetaData (size=26)	
	public Timestamp getLoaTimeStamp();

	/**
	 *	@param value New value for loaTimeStamp property.
	 */
	public void setLoaTimeStamp(Timestamp value);
	
	/**
	 * @return the licenseNumber
	 */
	@MetaData (size=20)	
	public String getLicenseNumber();

	/**
	 * @param licenseNumber the licenseNumber to set
	 */
	public void setLicenseNumber(String licenseNumber);

	/**
	 * @return the licenseType
	 */
	@MetaData (size=2, required=false, avref="LicenseType")
	public String getLicenseType();

	/**
	 * @param licenseType the licenseType to set
	 */
	public void setLicenseType(String licenseType);

	/**
	 * @return the licExpirationDte
	 */
	public Date getLicExpirationDte();

	/**
	 * @param licExpirationDte the licExpirationDte to set
	 */
	public void setLicExpirationDte(Date licExpirationDte);

	/**
	 * @return the residentInd
	 */
	@MetaData (size=1)
	public String getResidentInd();

	/**
	 * @param residentInd the residentInd to set
	 */
	public void setResidentInd(String residentInd);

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
	 * @return the startApptLoaEffDate
	 */
	public Date getStartApptLoaEffDate();

	/**
	 * @param startApptLoaEffDate the startApptLoaEffDate to set
	 */
	public void setStartApptLoaEffDate(Date startApptLoaEffDate);

	/**
	 * @return the endApptLoaEffDate
	 */
	public Date getEndApptLoaEffDate();

	/**
	 * @param endApptLoaEffDate the endApptLoaEffDate to set
	 */
	public void setEndApptLoaEffDate(Date endApptLoaEffDate);

	/**
	 * @return the startApptLoaTermDate
	 */
	public Date getStartApptLoaTermDate();

	/**
	 * @param startApptLoaTermDate the startApptLoaTermDate to set
	 */
	public void setStartApptLoaTermDate(Date startApptLoaTermDate);

	/**
	 * @return the endApptLoaTermDate
	 */
	public Date getEndApptLoaTermDate();

	/**
	 * @param endApptLoaTermDate the endApptLoaTermDate to set
	 */
	public void setEndApptLoaTermDate(Date endApptLoaTermDate);
	
	/**
	 * @return the page
	 */
	public String getPage();

	/**
	 * @param page the page to set
	 */
	public void setPage(String page);

	public String getMstrCompanyCodePagingKey();

	public void setMstrCompanyCodePagingKey(String mstrCompanyCodePagingKey);

	public String getMstrAgentIdPagingKey();

	public void setMstrAgentIdPagingKey(String mstrAgentIdPagingKey);

	public String getStateCodePagingKey();

	public void setStateCodePagingKey(String stateCodePagingKey);

	public String getStatCompanyCodePagingKey();

	public void setStatCompanyCodePagingKey(String statCompanyCodePagingKey);

	public String getApptTypePagingKey() ;

	public void setApptTypePagingKey(String apptTypePagingKey);

	public String getLoaCodePagingKey();

	public void setLoaCodePagingKey(String loaCodePagingKey);
	
	public Date getApptLoaTermDatePagingKey();

	public void setApptLoaTermDatePagingKey(Date apptLoaTermDatePagingKey);
}
