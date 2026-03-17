package com.csc.fsg.life.rest.pplus.model;

import java.sql.Timestamp;
import java.util.Date;

/* Modifications: ENH1323 */

public class County extends ResourceWrapper {

	private String mstrCompanyCode;
	private String mstrAgentId;
	private String stateCode;
	private String statCompanyCode;
	private String apptType;
	private String countyCode;
	private Date countyTermDt;
	private Date countyEffDt;
	private String countyStatus;
	private String countyTermReason;
	private String lastChangeOper;
	private Date lastChangeDte;
	private String userArea;
	private Timestamp timeStamp;

	public void setMstrCompanyCode(String value) {
		this.mstrCompanyCode = value;
	}

	public String getMstrCompanyCode() {
		return this.mstrCompanyCode;
	}

	public void setMstrAgentId(String value) {
		this.mstrAgentId = value;
	}

	public String getMstrAgentId() {
		return this.mstrAgentId;
	}

	public void setStateCode(String value) {
		this.stateCode = value;
	}

	public String getStateCode() {
		return this.stateCode;
	}

	public void setStatCompanyCode(String value) {
		this.statCompanyCode = value;
	}

	public String getStatCompanyCode() {
		return this.statCompanyCode;
	}

	public void setApptType(String value) {
		this.apptType = value;
	}

	public String getApptType() {
		return this.apptType;
	}

	public void setCountyCode(String value) {
		this.countyCode = value;
	}

	public String getCountyCode() {
		return this.countyCode;
	}

	public void setCountyTermDt(Date value) {
		this.countyTermDt = value;
	}

	public Date getCountyTermDt() {
		return this.countyTermDt;
	}

	public void setCountyEffDt(Date value) {
		this.countyEffDt = value;
	}

	public Date getCountyEffDt() {
		return this.countyEffDt;
	}

	public void setCountyStatus(String value) {
		this.countyStatus = value;
	}

	public String getCountyStatus() {
		return this.countyStatus;
	}

	public void setCountyTermReason(String value) {
		this.countyTermReason = value;
	}

	public String getCountyTermReason() {
		return this.countyTermReason;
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

	public void setTimeStamp(Timestamp value) {
		this.timeStamp = value;
	}

	public Timestamp getTimeStamp() {
		return this.timeStamp;
	}

}
