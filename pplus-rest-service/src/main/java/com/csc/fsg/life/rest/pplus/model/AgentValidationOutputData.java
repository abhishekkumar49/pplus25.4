package com.csc.fsg.life.rest.pplus.model;

import java.util.Date;

/* Modifications: ENH1299 */

public class AgentValidationOutputData {
	private String errorCode; 
	private String companyCode;
	private String event;
	private String producerGroup;
	private String level1RoleCode;
	private String level1ProducerId;
	private String level1Profile;
	private String producerId;
	private String profile; 
	private Long level;
	private String errorMessage;
	private String state;
	private Date validationDate;
	private String licLoa;
	private String apptLoa;
	private String countyCode;
	private String finraSeriesCode;
	private String productTraining;
	
	public String getErrorCode() {
		return errorCode;
	}
	
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	
	public String getCompanyCode() {
		return companyCode;
	}
	
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	
	public String getEvent() {
		return event;
	}
	
	public void setEvent(String event) {
		this.event = event;
	}
	
	public String getProducerGroup() {
		return producerGroup;
	}
	
	public void setProducerGroup(String producerGroup) {
		this.producerGroup = producerGroup;
	}
	
	public String getLevel1RoleCode() {
		return level1RoleCode;
	}
	
	public void setLevel1RoleCode(String level1RoleCode) {
		this.level1RoleCode = level1RoleCode;
	}
	
	public String getLevel1ProducerId() {
		return level1ProducerId;
	}
	
	public void setLevel1ProducerId(String level1ProducerId) {
		this.level1ProducerId = level1ProducerId;
	}
	
	public String getLevel1Profile() {
		return level1Profile;
	}
	
	public void setLevel1Profile(String level1Profile) {
		this.level1Profile = level1Profile;
	}
	
	public String getProducerId() {
		return producerId;
	}
	
	public void setProducerId(String producerId) {
		this.producerId = producerId;
	}
	
	public String getProfile() {
		return profile;
	}
	
	public void setProfile(String profile) {
		this.profile = profile;
	}
	
	public Long getLevel() {
		return level;
	}
	
	public void setLevel(Long long1) {
		this.level = long1;
	}
	
	public String getErrorMessage() {
		return errorMessage;
	}
	
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	
	public String getState() {
		return state;
	}
	
	public void setState(String state) {
		this.state = state;
	}
	
	public Date getValidationDate() {
		return validationDate;
	}
	
	public void setValidationDate(Date date) {
		this.validationDate = date;
	}
	
	public String getLicLoa() {
		return licLoa;
	}
	
	public void setLicLoa(String licLoa) {
		this.licLoa = licLoa;
	}
	
	public String getApptLoa() {
		return apptLoa;
	}
	
	public void setApptLoa(String apptLoa) {
		this.apptLoa = apptLoa;
	}
	
	public String getCountyCode() {
		return countyCode;
	}
	
	public void setCountyCode(String countyCode) {
		this.countyCode = countyCode;
	}
	
	public String getFinraSeriesCode() {
		return finraSeriesCode;
	}
	
	public void setFinraSeriesCode(String finraSeriesCode) {
		this.finraSeriesCode = finraSeriesCode;
	}
	
	public String getProductTraining() {
		return productTraining;
	}
	
	public void setProductTraining(String productTraining) {
		this.productTraining = productTraining;
	}
}
