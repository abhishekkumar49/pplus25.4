package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;

/* Modifications: ENH1323 */

public class Finra extends ResourceWrapper{
	
	private String stateCode;
	private String seriesCode;
	private Date finraEffDt;
	private String licenseNumber;
	private Date finraTermDt;
	private String finraTermReason;
	private String lastChangeOper;
	private Date lastChangeDte;
	private String userArea;
	
	public void setStateCode(String value) {
		this.stateCode = value;
	}

	public String getStateCode() {
		return this.stateCode;
	}
	
	public void setSeriesCode(String value) {
		this.seriesCode = value;
	}

	public String getSeriesCode() {
		return this.seriesCode;
	}
	
	public void setFinraEffDt(Date value) {
		this.finraEffDt = value;
	}

	public Date getFinraEffDt() {
		return this.finraEffDt;
	}
	
	public void setLicenseNumber(String value) {
		this.licenseNumber = value;
	}

	public String getLicenseNumber() {
		return this.licenseNumber;
	}
	
	public void setFinraTermDt(Date value) {
		this.finraTermDt = value;
	}

	public Date getFinraTermDt() {
		return this.finraTermDt;
	}
	
	public void setFinraTermReason(String value) {
		this.finraTermReason = value;
	}

	public String getFinraTermReason() {
		return this.finraTermReason;
	}
	
	public void setLastChangeOper(String value) {
		this.lastChangeOper = value;
	}

	public String getLastChangeOper() {
		return this.lastChangeOper;
	}

	public void setLastChangeDte(Date value) {
		this.lastChangeDte = value;
	}

	public Date getLastChangeDte() {
		return this.lastChangeDte;
	}

	public void setUserArea(String value) {
		this.userArea = value;
	}

	public String getUserArea() {
		return this.userArea;
	}
}
