package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

/* Modifications: ENH1246, PPLUS-323, T0199, ENH1220P, ENH1291 */

/**
 * Data transfer class that represents data in the LICENSE, LICLOA and MPR
 * tables.
**/
@Alias("LICENCE_LICLOA_MPR")
public class LicenseLicLoaMprModelImpl extends BaseBusinessObject
		implements LicenseLicLoaMprModelExtension, LicenseLicLoaMprModel {

	private String mstrCompanyCode;
	private String mstrAgentId;
	private String stateCode;
	private String licenseType;
	private String licenseNumber;
	private String corporateAgentId;
	private String countryCode;
	private String residentInd;
	private Date licExpirationDte;
	private String lastChgOperator;
	private Date lastChangeDte;
	private String userArea;
	private Timestamp timeStamp;
	private Date licLoaEffDt;
	private String licenseLoa;
	private Date licLoaTermDt;
	private String lastChangeOper;
	private Date loaLastChangeDte;
	private String licenseLoaStatus;
	private String termLoaReason;
	private String loaUserArea;
	private Timestamp loaTimeStamp;
	
	private String agentName;
	private String nationalProdNo;
	private String firstName;
	private String lastName;
	private String corporateName;
	private String sexCode;
	private String payNameCode;
	private String statCompanyCode;
	private Date startLicLoaEffDt;
	private Date endLicLoaEffDt;
	private Date startLicExpirationDte;
	private Date endLicExpirationDte;
	private Date licRenewalDate;
	private String page;
	private String mstrAgentIdPagingKey;
	private String stateCodePagingKey;
	private String licenseTypePagingKey;
	private String licLoaPagingKey;
	private Date licLoaTermDatePagingKey;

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
	 * @return the countryCode
	 */
	public String getCountryCode() {
		return countryCode;
	}

	/**
	 * @param countryCode the countryCode to set
	 */
	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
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
	 * @return the licLoaEffDt
	 */
	public Date getLicLoaEffDt() {
		return licLoaEffDt;
	}

	/**
	 * @param licLoaEffDt the licLoaEffDt to set
	 */
	public void setLicLoaEffDt(Date licLoaEffDt) {
		this.licLoaEffDt = licLoaEffDt;
	}

	/**
	 * @return the licenseLoa
	 */
	public String getLicenseLoa() {
		return licenseLoa;
	}

	/**
	 * @param licenseLoa the licenseLoa to set
	 */
	public void setLicenseLoa(String licenseLoa) {
		this.licenseLoa = licenseLoa;
	}

	/**
	 * @return the licLoaTermDt
	 */
	public Date getLicLoaTermDt() {
		return licLoaTermDt;
	}

	/**
	 * @param licLoaTermDt the licLoaTermDt to set
	 */
	public void setLicLoaTermDt(Date licLoaTermDt) {
		this.licLoaTermDt = licLoaTermDt;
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
	 * @return the licenseLoaStatus
	 */
	public String getLicenseLoaStatus() {
		return licenseLoaStatus;
	}

	/**
	 * @param licenseLoaStatus the licenseLoaStatus to set
	 */
	public void setLicenseLoaStatus(String licenseLoaStatus) {
		this.licenseLoaStatus = licenseLoaStatus;
	}

	/**
	 * @return the termLoaReason
	 */
	public String getTermLoaReason() {
		return termLoaReason;
	}

	/**
	 * @param termLoaReason the termLoaReason to set
	 */
	public void setTermLoaReason(String termLoaReason) {
		this.termLoaReason = termLoaReason;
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
	 * @return the startLicLoaEffDt
	 */
	public Date getStartLicLoaEffDt() {
		return startLicLoaEffDt;
	}

	/**
	 * @param startLicLoaEffDt the startLicLoaEffDt to set
	 */
	public void setStartLicLoaEffDt(Date startLicLoaEffDt) {
		this.startLicLoaEffDt = startLicLoaEffDt;
	}

	/**
	 * @return the endLicLoaEffDt
	 */
	public Date getEndLicLoaEffDt() {
		return endLicLoaEffDt;
	}

	/**
	 * @param endLicLoaEffDt the endLicLoaEffDt to set
	 */
	public void setEndLicLoaEffDt(Date endLicLoaEffDt) {
		this.endLicLoaEffDt = endLicLoaEffDt;
	}
	
	/**
	 * @return the startLicExpirationDte
	 */
	public Date getStartLicExpirationDte() {
		return startLicExpirationDte;
	}

	/**
	 * @param startLicExpirationDte the startLicExpirationDte to set
	 */
	public void setStartLicExpirationDte(Date startLicExpirationDte) {
		this.startLicExpirationDte = startLicExpirationDte;
	}

	/**
	 * @return the endLicExpirationDte
	 */
	public Date getEndLicExpirationDte() {
		return endLicExpirationDte;
	}

	/**
	 * @param endLicExpirationDte the endLicExpirationDte to set
	 */
	public void setEndLicExpirationDte(Date endLicExpirationDte) {
		this.endLicExpirationDte = endLicExpirationDte;
	}

	/**
	 * @return the licRenewalDate
	 */
	public Date getLicRenewalDate() {
		return licRenewalDate;
	}

	/**
	 * @param licRenewalDate the licRenewalDate to set
	 */
	public void setLicRenewalDate(Date licRenewalDate) {
		this.licRenewalDate = licRenewalDate;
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

	public String getLicenseTypePagingKey() {
		return licenseTypePagingKey;
	}

	public void setLicenseTypePagingKey(String licenseTypePagingKey) {
		this.licenseTypePagingKey = licenseTypePagingKey;
	}

	public String getLicLoaPagingKey() {
		return licLoaPagingKey;
	}

	public void setLicLoaPagingKey(String licLoaPagingKey) {
		this.licLoaPagingKey = licLoaPagingKey;
	}

	public Date getLicLoaTermDatePagingkey() {
		return licLoaTermDatePagingKey;
	}

	public void setLicLoaTermDatePagingKey(Date licLoaTermDatePagingKey) {
		this.licLoaTermDatePagingKey = licLoaTermDatePagingKey;
	}

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\nmstrCompanyCode: ");
        buf.append(mstrCompanyCode);
		buf.append("\nmstrAgentId: ");
        buf.append(mstrAgentId);
		buf.append("\nstateCode: ");
        buf.append(stateCode);
		buf.append("\nlicenseType: ");
        buf.append(licenseType);
		buf.append("\nlicenseNumber: ");
        buf.append(licenseNumber);
		buf.append("\ncorporateAgentId: ");
        buf.append(corporateAgentId);
		buf.append("\ncountryCode: ");
        buf.append(countryCode);
		buf.append("\nresidentInd: ");
        buf.append(residentInd);
		buf.append("\nlicExpirationDte: ");
        buf.append(licExpirationDte);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\nuserArea: ");
        buf.append(userArea);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        buf.append("\nlicLoaEffDt: ");
        buf.append(licLoaEffDt);
		buf.append("\nlicenseLoa: ");
        buf.append(licenseLoa);
		buf.append("\nlicLoaTermDt: ");
        buf.append(licLoaTermDt);
		buf.append("\nlastChangeOper: ");
        buf.append(lastChangeOper);
		buf.append("\nloaLastChangeDte: ");
        buf.append(loaLastChangeDte);
		buf.append("\nlicenseLoaStatus: ");
        buf.append(licenseLoaStatus);
		buf.append("\ntermLoaReason: ");
        buf.append(termLoaReason);
		buf.append("\nloaUserArea: ");
        buf.append(loaUserArea);
		buf.append("\nloaTimeStamp: ");
        buf.append(loaTimeStamp);
        buf.append("\nlastName: ");
        buf.append(lastName);
		buf.append("\nfirstName: ");
        buf.append(firstName);
		buf.append("\nsexCode: ");
        buf.append(sexCode);
		buf.append("\ncorporateName: ");
        buf.append(corporateName);
		buf.append("\nnationalProdNo: ");
        buf.append(nationalProdNo);
        buf.append("\npayNameCode: ");
        buf.append(payNameCode);
        buf.append("\npage: ");
        buf.append(page);
        buf.append("\nmstrAgentIdPagingKey: ");
        buf.append(mstrAgentIdPagingKey);
        buf.append("\nstateCodePagingKey: ");
        buf.append(stateCodePagingKey);
        buf.append("\nlicenseTypePagingKey: ");
        buf.append(licenseTypePagingKey);
        buf.append("\nlicLoaPagingKey: ");
        buf.append(licLoaPagingKey);
        buf.append("\nlicLoaTermDatePagingKey: ");
        buf.append(licLoaTermDatePagingKey);
        return buf.toString();
    }

}
