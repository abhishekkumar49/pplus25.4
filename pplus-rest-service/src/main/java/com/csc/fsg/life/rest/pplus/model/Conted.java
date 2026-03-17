package com.csc.fsg.life.rest.pplus.model;

import java.sql.Timestamp;
import java.util.Date;

/* Modifications: ENH1323 */

public class Conted extends ResourceWrapper{

	private String mstrCompanyCode;
	private String mstrAgentId;
	private String state;
	private String productTraining;
	private Date effectiveDate;
	private Date expirationDate;
	private String numberOfHours;
	private String lastChangeOper;
	private Date lastChangeDte;
	private String userId;
	private Timestamp timeStamp;
	private Date registrationSubmitDate;
	private String registrationStatus;
	private Date courseCompletionDate;
	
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

	public void setState(String value) {
		this.state = value;
	}

	public String getState() {
		return this.state;
	}
	
	public void setProductTraining(String value) {
		this.productTraining = value;
	}

	public String getProductTraining() {
		return this.productTraining;
	}
	
	public void setEffectiveDate(Date value) {
		this.effectiveDate = value;
	}

	public Date getEffectiveDate() {
		return this.effectiveDate;
	}
	
	public void setExpirationDate(Date value) {
		this.expirationDate = value;
	}

	public Date getExpirationDate() {
		return this.expirationDate;
	}
	
	public void setNumberOfHours(String value) {
		this.numberOfHours = value;
	}

	public String getNumberOfHours() {
		return this.numberOfHours;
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
	
	public void setUserId(String value) {
		this.userId = value;
	}

	public String getUserId() {
		return this.userId;
	}
	
	public void setTimeStamp(Timestamp value) {
		this.timeStamp = value;
	}

	public Timestamp getTimeStamp() {
		return this.timeStamp;
	}
	
	public void setRegistrationSubmitDate(Date value) {
		this.registrationSubmitDate = value;
	}

	public Date getRegistrationSubmitDate() {
		return this.registrationSubmitDate;
	}
	
	public void setCourseCompletionDate(Date value) {
		this.courseCompletionDate = value;
	}

	public Date getCourseCompletionDate() {
		return this.courseCompletionDate;
	}
	
	public void setRegistrationStatus(String value) {
		this.registrationStatus = value;
	}

	public String getRegistrationStatus() {
		return this.registrationStatus;
	}
}
