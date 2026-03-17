package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/**
 *  Modification ENH1249
 */

public interface AppointmentLoaModel extends UserContextAware {
	
	/**
	 *  Returns the current value of the mstrCompanyCode property.
		#renderdoc($columnData)
	 *	@return The value of the mstrCompanyCode property.
	 *  @see #setMstrCompanyCode
	 */
	public String getMstrCompanyCode() ;
	/**
	 *  Sets a new value to the mstrCompanyCode property.
	 *	@param value New value for mstrCompanyCode property.
	 *  @see #getMstrCompanyCode
	 */
	public void setMstrCompanyCode(String value) ;
	
	/**
	 *  Returns the current value of the mstrAgentId property.
		#renderdoc($columnData)
	 *	@return The value of the mstrAgentId property.
	 *  @see #setMstrAgentId
	 */
	public String getMstrAgentId();
	
	/**
	 *  Sets a new value to the mstrCompanyCode property.
	 *	@param value New value for mstrCompanyCode property.
	 *  @see #getMstrCompanyCode
	 */
	public void setMstrAgentId(String value);
	

	
	/**
	 *  Returns the current value of the statCompanyCode property.
		#renderdoc($columnData)
	 *	@return The value of the statCompanyCode property.
	 *  @see #setStatCompanyCode
	 */
	public String getStatCompanyCode();
	

	/**
	 *  Sets a new value to the mstrCompanyCode property.
	 *	@param value New value for mstrCompanyCode property.
	 *  @see #getMstrCompanyCode
	 */
	public void setStatCompanyCode(String value);
	

	/**
	 *  Returns the current value of the stateCode property.
		#renderdoc($columnData)
	 *	@return The value of the stateCode property.
	 *  @see #setStateCode
	 */
	public String getStateCode();

	/**
	 *  Sets a new value to the stateCode property.
	 *	@param value New value for stateCode property.
	 *  @see #getStateCode
	 */
	public void setStateCode(String value);

	/**
	 *  Returns the current value of the apptType property.
		#renderdoc($columnData)
	 *	@return The value of the apptType property.
	 *  @see #setApptType
	 */
	public String getApptType();

	/**
	 *  Sets a new value to the apptType property.
	 *	@param value New value for apptType property.
	 *  @see #getApptType
	 */
	public void setApptType(String value);

	/**
	 *  Returns the current value of the corporateAgentId property.
		#renderdoc($columnData)
	 *	@return The value of the corporateAgentId property.
	 *  @see #setCorporateAgentId
	 */
	public String getCorporateAgentId();

	/**
	 *  Sets a new value to the corporateAgentId property.
	 *	@param value New value for corporateAgentId property.
	 *  @see #getCorporateAgentId
	 */
	public void setCorporateAgentId(String value);

	/**
	 *  Returns the current value of the lastChgOperator property.
		#renderdoc($columnData)
	 *	@return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	public String getLastChgOperator() ;

	/**
	 *  Sets a new value to the lastChgOperator property.
	 *	@param value New value for lastChgOperator property.
	 *  @see #lastChgOperator
	 */
	public void setLastChgOperator(String value);

	/**
	 *  Returns the current value of the lastChangeDte property.
		#renderdoc($columnData)
	 *	@return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte();

	/**
	 *  Sets a new value to the lastChangeDte property.
	 *	@param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value);

	/**
	 *  Returns the current value of the userArea property.
		#renderdoc($columnData)
	 *	@return The value of the userArea property.
	 *  @see #setUserArea
	 */
	public String getUserArea();

	/**
	 *  Sets a new value to the userArea property.
	 *	@param value New value for userArea property.
	 *  @see #getUserArea
	 */
	public void setUserArea(String value);

	/**
	 *  Returns the current value of the timeStamp property.
		#renderdoc($columnData)
	 *	@return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	public Timestamp getTimeStamp() ;

	/**
	 *  Sets a new value to the timeStamp property.
	 *	@param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value);

	/**
	 *  Returns the current value of the loaCode property.
		#renderdoc($columnData)
	 *	@return The value of the loaCode property.
	 *  @see #setlLoaCode
	 */
	public String getLoaCode();

	/**
	 *  Sets a new value to the loaCode property.
	 *	@param value New value for loaCode property.
	 *  @see #getLoaCode
	 */
	public void setLoaCode(String value);

	/**
	 *  Returns the current value of the apptLoaTermDate property.
		#renderdoc($columnData)
	 *	@return The value of the apptLoaTermDate property.
	 *  @see #setApptLoaTermDate
	 */
	public Date getApptLoaTermDate();

	/**
	 *  Sets a new value to the apptLoaTermDate property.
	 *	@param value New value for apptLoaTermDate property.
	 *  @see #getApptLoaTermDate
	 */
	public void setApptLoaTermDate(Date value);

	/**
	 *  Returns the current value of the apptLoaEffDate property.
		#renderdoc($columnData)
	 *	@return The value of the apptLoaEffDate property.
	 *  @see #setApptLoaEffDate
	 */
	public Date getApptLoaEffDate();

	/**
	 *  Sets a new value to the apptLoaEffDate property.
	 *	@param value New value for apptLoaEffDate property.
	 *  @see #getApptLoaEffDate
	 */
	public void setApptLoaEffDate(Date value);

	/**
	 *  Returns the current value of the apptLoaStatus property.
		#renderdoc($columnData)
	 *	@return The value of the apptLoaStatus property.
	 *  @see #setApptLoaStatus
	 */
	public String getApptLoaStatus();

	/**
	 *  Sets a new value to the apptLoaStatus property.
	 *	@param value New value for apptLoaStatus property.
	 *  @see #getApptLoaStatus
	 */
	public void setApptLoaStatus(String value);

	/**
	 *  Returns the current value of the loaTermReason property.
		#renderdoc($columnData)
	 *	@return The value of the loaTermReason property.
	 *  @see #setLoaTermReason
	 */
	public String getLoaTermReason();

	/**
	 *  Sets a new value to the loaTermReason property.
	 *	@param value New value for loaTermReason property.
	 *  @see #getLoaTermReason
	 */
	public void setLoaTermReason(String value);

	/**
	 *  Returns the current value of the lastChangeOper property.
		#renderdoc($columnData)
	 *	@return The value of the lastChangeOper property.
	 *  @see #setLastChangeOper
	 */
	public String getLastChangeOper();

	/**
	 *  Sets a new value to the lastChangeOper property.
	 *	@param value New value for lastChangeOper property.
	 *  @see #getLastChangeOper
	 */
	public void setLastChangeOper(String value);

	/**
	 *  Returns the current value of the loaLastChangeDte property.
		#renderdoc($columnData)
	 *	@return The value of the loaLastChangeDte property.
	 *  @see #setLoaLastChangeDte
	 */
	public Date getLoaLastChangeDte();

	/**
	 *  Sets a new value to the loaLastChangeDte property.
	 *	@param value New value for loaLastChangeDte property.
	 *  @see #getLoaLastChangeDte
	 */
	public void setLoaLastChangeDte(Date value);
	/**
	 *  Returns the current value of the loaUserArea property.
		#renderdoc($columnData)
	 *	@return The value of the loaUserArea property.
	 *  @see #setLoaUserArea
	 */
	public String getLoaUserArea();

	/**
	 *  Sets a new value to the loaUserArea property.
	 *	@param value New value for loaUserArea property.
	 *  @see #getLoaUserArea
	 */
	public void setLoaUserArea(String value);

	/**
	 *  Returns the current value of the loaTimeStamp property.
		#renderdoc($columnData)
	 *	@return The value of the loaTimeStamp property.
	 *  @see #setLoaTimeStamp
	 */
	public Timestamp getLoaTimeStamp();

	/**
	 *  Sets a new value to the loaTimeStamp property.
	 *	@param value New value for loaTimeStamp property.
	 *  @see #getLoaTimeStamp
	 */
	public void setLoaTimeStamp(Timestamp value);

	/**
	 *  Returns the current value of the apptSubmitDate property.
		#renderdoc($columnData)
	 *	@return The value of the apptSubmitDate property.
	 *  @see #setApptSubmitDate
	 */
	public Date getApptSubmitDate();
	
	/**
	 *  Sets a new value to the apptSubmitDate property.
	 *	@param value New value for apptSubmitDate property.
	 *  @see #getApptSubmitDate
	 */
	public void setApptSubmitDate(Date value);
	
	/**
	 *  Returns the current value of the apptCompDate property.
		#renderdoc($columnData)
	 *	@return The value of the apptCompDate property.
	 *  @see #setApptCompDate
	 */
	public Date getApptCompDate();
	
	/**
	 *  Sets a new value to the apptCompDate property.
	 *	@param value New value for apptCompDate property.
	 *  @see #getApptCompDate
	 */
	public void setApptCompDate(Date value);
	
	/**
	 *  Returns the current value of the apptRequestStatus property.
		#renderdoc($columnData)
	 *	@return The value of the apptRequestStatus property.
	 *  @see #setApptRequestStatus
	 */
	public String getApptRequestStatus();

	/**
	 *  Sets a new value to the apptRequestStatus property.
	 *	@param value New value for apptRequestStatus property.
	 *  @see #getApptRequestStatus
	 */
	public void setApptRequestStatus(String value);

	/**
	 *  Returns the current value of the licenseNumber property.
		#renderdoc($columnData)
	 *	@return The value of the licenseNumber property.
	 *  @see #setLicenseNumber
	 */
	public String getLicenseNumber();

	/**
	 *  Sets a new value to the licenseNumber property.
	 *	@param value New value for licenseNumber property.
	 *  @see #getLicenseNumber
	 */
	public void setLicenseNumber(String licenseNumber);
	
	/**
	 *  Returns the current value of the companyCode property.
		#renderdoc($columnData)
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode();

	/**
	 *  Sets a new value to the companyCode property.
	 *	@param value New value for CompanyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String companyCode);
	
	/**
	 *  Returns the current value of the agentId property.
		#renderdoc($columnData)
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId();

	/**
	 *  Sets a new value to the agentId property.
	 *	@param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String agentId);
}
