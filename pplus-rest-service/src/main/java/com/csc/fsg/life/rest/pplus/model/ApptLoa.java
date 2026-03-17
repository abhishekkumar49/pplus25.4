package com.csc.fsg.life.rest.pplus.model;

import java.sql.Timestamp;
import java.util.Date;

/* Modifications: ENH1323 */

public class ApptLoa extends ResourceWrapper {

	private String mstrCompanyCode;
	private String mstrAgentId;
	private String stateCode;
	private String statCompanyCode;
	private String apptType;
	private String loaCode;
	private Date apptLoaTermDt;
	private Date apptLoaEffDt;
	private String apptLoaStatus;
	private String loaTermReason;
	private String lastChangeOper;
	private Date lastChangeDte;
	private String userArea;
	private Timestamp timeStamp;

	public String getMstrCompanyCode() {
		return mstrCompanyCode;
	}

	public void setMstrCompanyCode(String mstrCompanyCode) {
		this.mstrCompanyCode = mstrCompanyCode;
	}

	public String getMstrAgentId() {
		return mstrAgentId;
	}

	public void setMstrAgentId(String mstrAgentId) {
		this.mstrAgentId = mstrAgentId;
	}

	public String getStateCode() {
		return stateCode;
	}

	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	public String getStatCompanyCode() {
		return statCompanyCode;
	}

	public void setStatCompanyCode(String statCompanyCode) {
		this.statCompanyCode = statCompanyCode;
	}

	public String getApptType() {
		return apptType;
	}

	public void setApptType(String apptType) {
		this.apptType = apptType;
	}

	public String getLoaCode() {
		return loaCode;
	}

	public void setLoaCode(String loaCode) {
		this.loaCode = loaCode;
	}

	public Date getApptLoaTermDt() {
		return apptLoaTermDt;
	}

	public void setApptLoaTermDt(Date apptLoaTermDt) {
		this.apptLoaTermDt = apptLoaTermDt;
	}

	public Date getApptLoaEffDt() {
		return apptLoaEffDt;
	}

	public void setApptLoaEffDt(Date apptLoaEffDt) {
		this.apptLoaEffDt = apptLoaEffDt;
	}

	public String getApptLoaStatus() {
		return apptLoaStatus;
	}

	public void setApptLoaStatus(String apptLoaStatus) {
		this.apptLoaStatus = apptLoaStatus;
	}

	public String getLoaTermReason() {
		return loaTermReason;
	}

	public void setLoaTermReason(String loaTermReason) {
		this.loaTermReason = loaTermReason;
	}

	public String getLastChangeOper() {
		return lastChangeOper;
	}

	public void setLastChangeOper(String lastChangeOper) {
		this.lastChangeOper = lastChangeOper;
	}

	public Date getLastChangeDte() {
		return lastChangeDte;
	}

	public void setLastChangeDte(Date lastChangeDte) {
		this.lastChangeDte = lastChangeDte;
	}

	public String getUserArea() {
		return userArea;
	}

	public void setUserArea(String userArea) {
		this.userArea = userArea;
	}

	public Timestamp getTimeStamp() {
		return timeStamp;
	}

	public void setTimeStamp(Timestamp timeStamp) {
		this.timeStamp = timeStamp;
	}
}
