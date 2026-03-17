package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;

/* Modifications: ENH1371*/

public class AgreementMiscellaneousInfo{

	private String brokerDealerNum;
	private String otherBdCode;
	private String bdBranchNum;
	private String osjInd;
	private String translNumber;
	private String regionNumber;
	private String waccIndicator;
	private String houseAccount;
	private String ficaInd;
	private String positionType;
	private String dartEffectiveDate;
	private String dartTerminDate;
	private String roleType;
	
	public String getBrokerDealerNum() {
		return brokerDealerNum;
	}
	public void setBrokerDealerNum(String brokerDealerNum) {
		this.brokerDealerNum = brokerDealerNum;
	}
	public String getOtherBdCode() {
		return otherBdCode;
	}
	public void setOtherBdCode(String otherBdCode) {
		this.otherBdCode = otherBdCode;
	}
	public String getBdBranchNum() {
		return bdBranchNum;
	}
	public void setBdBranchNum(String bdBranchNum) {
		this.bdBranchNum = bdBranchNum;
	}
	public String getOsjInd() {
		return osjInd;
	}
	public void setOsjInd(String osjInd) {
		this.osjInd = osjInd;
	}
	public String getTranslNumber() {
		return translNumber;
	}
	public void setTranslNumber(String translNumber) {
		this.translNumber = translNumber;
	}
	public String getRegionNumber() {
		return regionNumber;
	}
	public void setRegionNumber(String regionNumber) {
		this.regionNumber = regionNumber;
	}
	public String getWaccIndicator() {
		return waccIndicator;
	}
	public void setWaccIndicator(String waccIndicator) {
		this.waccIndicator = waccIndicator;
	}
	public String getHouseAccount() {
		return houseAccount;
	}
	public void setHouseAccount(String houseAccount) {
		this.houseAccount = houseAccount;
	}
	
	public String getFicaInd() {
		return ficaInd;
	}
	public void setFicaInd(String ficaInd) {
		this.ficaInd = ficaInd;
	}
	
	public String getPositionType() {
		return positionType;
	}
	public void setPositionType(String positionType) {
		this.positionType = positionType;
	}
	
	public String getDartEffectiveDate() {
		return dartEffectiveDate;
	}
	public void setDartEffectiveDate(String dartEffectiveDate) {
		this.dartEffectiveDate = dartEffectiveDate;
	}
	public String getDartTerminDate() {
		return dartTerminDate;
	}
	public void setDartTerminDate(String dartTerminDate) {
		this.dartTerminDate = dartTerminDate;
	}
	public String getRoleType() {
		return roleType;
	}
	public void setRoleType(String roleType) {
		this.roleType = roleType;
	}
}
