package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1246, T0199, ENH1220P, ENH1291 */

/**
 * Data transfer class that represents data in the APPT, APPTLOA, MPR and
 * LICENSE tables.
 **/

@Alias("APPT_APPTLOA_MPR_LICENSE")
public class AppointmentApptLoaMprLicenseModelImpl extends BaseBusinessObject
		implements AppointmentApptLoaMprLicenseModelExtension, AppointmentApptLoaMprLicenseModel {

	private String mstrCompanyCode;
	private String mstrAgentId;
	private String statCompanyCode;
	private String stateCode;
	private String apptType;
	private String corporateAgentId;
	private String lastChgOperator;
	private Date lastChangeDte;
	private String userArea;
	private Timestamp timeStamp;
	private String loaCode;
	private Date apptLoaTermDate;
	private Date apptLoaEffDate;
	private String apptLoaStatus;
	private String loaTermReason;
	private String lastChangeOper;
	private Date loaLastChangeDte;
	private String loaUserArea;
	private Timestamp loaTimeStamp;
	
	private String licenseNumber;
	private String licenseType;
	private Date licExpirationDte;
	private String residentInd;
	
	private String agentName;
	private String nationalProdNo;
	private String firstName;
	private String lastName;
	private String corporateName;
	private String sexCode;
	private String payNameCode;
	
	private Date startApptLoaEffDate;
	private Date endApptLoaEffDate;
	private Date startApptLoaTermDate;
	private Date endApptLoaTermDate;
	private String page;
	private String mstrCompanyCodePagingKey;
	private String mstrAgentIdPagingKey;
	private String stateCodePagingKey;
	private String statCompanyCodePagingKey;
	private String apptTypePagingKey;
	private String loaCodePagingKey;
	private Date apptLoaTermDatePagingKey;
	
	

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
	   Creates a new AppointmentApptLoaAprMprLicenseModelImpl object.
	**/
	public AppointmentApptLoaMprLicenseModelImpl() {

	}

	/**
	   Creates a new LicenseModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AppointmentApptLoaMprLicenseModelImpl(AppointmentApptLoaMprLicenseModelImpl model)
	{
		mstrCompanyCode = model.getMstrCompanyCode();
		mstrAgentId = model.getMstrAgentId();
		stateCode = model.getStateCode();
		apptType = model.getApptType();
		statCompanyCode=model.getStatCompanyCode();
		corporateAgentId = model.getCorporateAgentId();
		
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		userArea = model.getUserArea();
		timeStamp = model.getTimeStamp();
		
		apptLoaEffDate = model.getApptLoaEffDate();
		loaCode = model.getLoaCode();
		apptLoaTermDate = model.getApptLoaTermDate();
		lastChangeOper = model.getLastChangeOper();
		lastChangeDte = model.getLoaLastChangeDte();
		apptLoaStatus = model.getApptLoaStatus();
		loaTermReason = model.getLoaTermReason();
		userArea = model.getLoaUserArea();
		timeStamp = model.getLoaTimeStamp();
		firstName = model.getFirstName();
		lastName = model.getLastName();
		corporateName = model.getCorporateName();	
		sexCode = model.getSexCode();
		payNameCode = model.getPayNameCode();
		nationalProdNo = model.getNationalProdNo();
		licenseNumber = model.getLicenseNumber();
		mstrCompanyCodePagingKey=model.getMstrCompanyCodePagingKey();
		mstrAgentIdPagingKey=model.getMstrAgentIdPagingKey();
		stateCodePagingKey=model.getStateCodePagingKey();
		statCompanyCodePagingKey=model.getStatCompanyCodePagingKey();
		apptTypePagingKey=model.getApptTypePagingKey();
		loaCodePagingKey=model.getLoaCodePagingKey();
		apptLoaTermDatePagingKey=model.getApptLoaTermDatePagingKey();
	}

	/**
	 * @return the mstrCompanyCode
	 */
	public String getMstrCompanyCode() {
		return mstrCompanyCode;
	}

	/**
	 * @param mstrCompanyCode the mstrCompanyCode to set
	 */
	public void setMstrCompanyCode(String mstrCompanyCode) {
		this.mstrCompanyCode = mstrCompanyCode;
	}

	/**
	 * @return the mstrAgentId
	 */
	public String getMstrAgentId() {
		return mstrAgentId;
	}

	/**
	 * @param mstrAgentId the mstrAgentId to set
	 */
	public void setMstrAgentId(String mstrAgentId) {
		this.mstrAgentId = mstrAgentId;
	}

	/**
	 * @return the statCompanyCode
	 */
	public String getStatCompanyCode() {
		return statCompanyCode;
	}

	/**
	 * @param statCompanyCode the statCompanyCode to set
	 */
	public void setStatCompanyCode(String statCompanyCode) {
		this.statCompanyCode = statCompanyCode;
	}

	/**
	 * @return the stateCode
	 */
	public String getStateCode() {
		return stateCode;
	}

	/**
	 * @param stateCode the stateCode to set
	 */
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	/**
	 * @return the apptType
	 */
	public String getApptType() {
		return apptType;
	}

	/**
	 * @param apptType the apptType to set
	 */
	public void setApptType(String apptType) {
		this.apptType = apptType;
	}

	/**
	 * @return the corporateAgentId
	 */
	public String getCorporateAgentId() {
		return corporateAgentId;
	}

	/**
	 * @param corporateAgentId the corporateAgentId to set
	 */
	public void setCorporateAgentId(String corporateAgentId) {
		this.corporateAgentId = corporateAgentId;
	}

	/**
	 * @return the lastChgOperator
	 */
	public String getLastChgOperator() {
		return lastChgOperator;
	}

	/**
	 * @param lastChgOperator the lastChgOperator to set
	 */
	public void setLastChgOperator(String lastChgOperator) {
		this.lastChgOperator = lastChgOperator;
	}

	/**
	 * @return the lastChangeDte
	 */
	public Date getLastChangeDte() {
		return lastChangeDte;
	}

	/**
	 * @param lastChangeDte the lastChangeDte to set
	 */
	public void setLastChangeDte(Date lastChangeDte) {
		this.lastChangeDte = lastChangeDte;
	}

	/**
	 * @return the userArea
	 */
	public String getUserArea() {
		return userArea;
	}

	/**
	 * @param userArea the userArea to set
	 */
	public void setUserArea(String userArea) {
		this.userArea = userArea;
	}

	/**
	 * @return the timeStamp
	 */
	public Timestamp getTimeStamp() {
		return timeStamp;
	}

	/**
	 * @param timeStamp the timeStamp to set
	 */
	public void setTimeStamp(Timestamp timeStamp) {
		this.timeStamp = timeStamp;
	}

	/**
	 * @return the loaCode
	 */
	public String getLoaCode() {
		return loaCode;
	}

	/**
	 * @param loaCode the loaCode to set
	 */
	public void setLoaCode(String loaCode) {
		this.loaCode = loaCode;
	}

	/**
	 * @return the apptLoaTermDate
	 */
	public Date getApptLoaTermDate() {
		return apptLoaTermDate;
	}

	/**
	 * @param apptLoaTermDate the apptLoaTermDate to set
	 */
	public void setApptLoaTermDate(Date apptLoaTermDate) {
		this.apptLoaTermDate = apptLoaTermDate;
	}

	/**
	 * @return the apptLoaEffDate
	 */
	public Date getApptLoaEffDate() {
		return apptLoaEffDate;
	}

	/**
	 * @param apptLoaEffDate the apptLoaEffDate to set
	 */
	public void setApptLoaEffDate(Date apptLoaEffDate) {
		this.apptLoaEffDate = apptLoaEffDate;
	}

	/**
	 * @return the apptLoaStatus
	 */
	public String getApptLoaStatus() {
		return apptLoaStatus;
	}

	/**
	 * @param apptLoaStatus the apptLoaStatus to set
	 */
	public void setApptLoaStatus(String apptLoaStatus) {
		this.apptLoaStatus = apptLoaStatus;
	}

	/**
	 * @return the loaTermReason
	 */
	public String getLoaTermReason() {
		return loaTermReason;
	}

	/**
	 * @param loaTermReason the loaTermReason to set
	 */
	public void setLoaTermReason(String loaTermReason) {
		this.loaTermReason = loaTermReason;
	}

	/**
	 * @return the lastChangeOper
	 */
	public String getLastChangeOper() {
		return lastChangeOper;
	}

	/**
	 * @param lastChangeOper the lastChangeOper to set
	 */
	public void setLastChangeOper(String lastChangeOper) {
		this.lastChangeOper = lastChangeOper;
	}

	/**
	 * @return the loaLastChangeDte
	 */
	public Date getLoaLastChangeDte() {
		return loaLastChangeDte;
	}

	/**
	 * @param loaLastChangeDte the loaLastChangeDte to set
	 */
	public void setLoaLastChangeDte(Date loaLastChangeDte) {
		this.loaLastChangeDte = loaLastChangeDte;
	}

	/**
	 * @return the loaUserArea
	 */
	public String getLoaUserArea() {
		return loaUserArea;
	}

	/**
	 * @param loaUserArea the loaUserArea to set
	 */
	public void setLoaUserArea(String loaUserArea) {
		this.loaUserArea = loaUserArea;
	}

	/**
	 * @return the loaTimeStamp
	 */
	public Timestamp getLoaTimeStamp() {
		return loaTimeStamp;
	}

	/**
	 * @param loaTimeStamp the loaTimeStamp to set
	 */
	public void setLoaTimeStamp(Timestamp loaTimeStamp) {
		this.loaTimeStamp = loaTimeStamp;
	}

	/**
	 * @return the licenseNumber
	 */
	public String getLicenseNumber() {
		return licenseNumber;
	}

	/**
	 * @param licenseNumber the licenseNumber to set
	 */
	public void setLicenseNumber(String licenseNumber) {
		this.licenseNumber = licenseNumber;
	}

	/**
	 * @return the licenseType
	 */
	public String getLicenseType() {
		return licenseType;
	}

	/**
	 * @param licenseType the licenseType to set
	 */
	public void setLicenseType(String licenseType) {
		this.licenseType = licenseType;
	}

	/**
	 * @return the licExpirationDte
	 */
	public Date getLicExpirationDte() {
		return licExpirationDte;
	}

	/**
	 * @param licExpirationDte the licExpirationDte to set
	 */
	public void setLicExpirationDte(Date licExpirationDte) {
		this.licExpirationDte = licExpirationDte;
	}

	/**
	 * @return the residentInd
	 */
	public String getResidentInd() {
		return residentInd;
	}

	/**
	 * @param residentInd the residentInd to set
	 */
	public void setResidentInd(String residentInd) {
		this.residentInd = residentInd;
	}

	/**
	 * @return the agentName
	 */
	public String getAgentName() {
		return agentName;
	}

	/**
	 * @param agentName the agentName to set
	 */
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	/**
	 * @return the nationalProdNo
	 */
	public String getNationalProdNo() {
		return nationalProdNo;
	}

	/**
	 * @param nationalProdNo the nationalProdNo to set
	 */
	public void setNationalProdNo(String nationalProdNo) {
		this.nationalProdNo = nationalProdNo;
	}

	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @param firstName the firstName to set
	 */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @param lastName the lastName to set
	 */
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	/**
	 * @return the corporateName
	 */
	public String getCorporateName() {
		return corporateName;
	}

	/**
	 * @param corporateName the corporateName to set
	 */
	public void setCorporateName(String corporateName) {
		this.corporateName = corporateName;
	}

	/**
	 * @return the sexCode
	 */
	public String getSexCode() {
		return sexCode;
	}
	
	/**
	 * @return the payNameCode
	 */
	public String getPayNameCode() {
		return payNameCode;
	}

	/**
	 * @param payNameCode the payNameCode to set
	 */
	public void setPayNameCode(String payNameCode) {
		this.payNameCode = payNameCode;
	}

	/**
	 * @param sexCode the sexCode to set
	 */
	public void setSexCode(String sexCode) {
		this.sexCode = sexCode;
	}

	/**
	 * @return the startApptLoaEffDate
	 */
	public Date getStartApptLoaEffDate() {
		return startApptLoaEffDate;
	}

	/**
	 * @param startApptLoaEffDate the startApptLoaEffDate to set
	 */
	public void setStartApptLoaEffDate(Date startApptLoaEffDate) {
		this.startApptLoaEffDate = startApptLoaEffDate;
	}

	/**
	 * @return the endApptLoaEffDate
	 */
	public Date getEndApptLoaEffDate() {
		return endApptLoaEffDate;
	}

	/**
	 * @param endApptLoaEffDate the endApptLoaEffDate to set
	 */
	public void setEndApptLoaEffDate(Date endApptLoaEffDate) {
		this.endApptLoaEffDate = endApptLoaEffDate;
	}

	/**
	 * @return the startApptLoaTermDate
	 */
	public Date getStartApptLoaTermDate() {
		return startApptLoaTermDate;
	}

	/**
	 * @param startApptLoaTermDate the startApptLoaTermDate to set
	 */
	public void setStartApptLoaTermDate(Date startApptLoaTermDate) {
		this.startApptLoaTermDate = startApptLoaTermDate;
	}

	/**
	 * @return the endApptLoaTermDate
	 */
	public Date getEndApptLoaTermDate() {
		return endApptLoaTermDate;
	}

	/**
	 * @param endApptLoaTermDate the endApptLoaTermDate to set
	 */
	public void setEndApptLoaTermDate(Date endApptLoaTermDate) {
		this.endApptLoaTermDate = endApptLoaTermDate;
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

	public String getMstrCompanyCodePagingKey() {
		return mstrCompanyCodePagingKey;
	}

	public void setMstrCompanyCodePagingKey(String mstrCompanyCodePagingKey) {
		this.mstrCompanyCodePagingKey = mstrCompanyCodePagingKey;
	}

	public String getMstrAgentIdPagingKey() {
		return mstrAgentIdPagingKey;
	}

	public void setMstrAgentIdPagingKey(String mstrAgentIdPagingKey) {
		this.mstrAgentIdPagingKey = mstrAgentIdPagingKey;
	}

	public String getStateCodePagingKey() {
		return stateCodePagingKey;
	}

	public void setStateCodePagingKey(String stateCodePagingKey) {
		this.stateCodePagingKey = stateCodePagingKey;
	}

	public String getStatCompanyCodePagingKey() {
		return statCompanyCodePagingKey;
	}

	public void setStatCompanyCodePagingKey(String statCompanyCodePagingKey) {
		this.statCompanyCodePagingKey = statCompanyCodePagingKey;
	}

	public String getApptTypePagingKey() {
		return apptTypePagingKey;
	}

	public void setApptTypePagingKey(String apptTypePagingKey) {
		this.apptTypePagingKey = apptTypePagingKey;
	}

	public String getLoaCodePagingKey() {
		return loaCodePagingKey;
	}

	public void setLoaCodePagingKey(String loaCodePagingKey) {
		this.loaCodePagingKey = loaCodePagingKey;
	}
	
	public Date getApptLoaTermDatePagingKey() {
		return apptLoaTermDatePagingKey;
	}

	public void setApptLoaTermDatePagingKey(Date apptLoaTermDatePagingKey) {
		this.apptLoaTermDatePagingKey = apptLoaTermDatePagingKey;
	}
	
}
