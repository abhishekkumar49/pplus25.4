package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1405 */

public class OfficeIdChangeInput {

	private String oldOfficeId;
	private String newOfficeId;
	private String companyCode;
	
	public String getOldOfficeId() {
		return oldOfficeId;
	}
	public void setOldOfficeId(String oldOfficeId) {
		this.oldOfficeId = oldOfficeId;
	}
	public String getNewOfficeId() {
		return newOfficeId;
	}
	public void setNewOfficeId(String newOfficeId) {
		this.newOfficeId = newOfficeId;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	

}
