package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1323 */

public class LicenseLoaInput {

	protected String loaCode;
	protected String terminationDate;
	protected String licenseStatus;
	protected String LoaTermReason;
	protected String loaUserArea;
	protected String licenseEffectiveDate;
	
	
	public String getLoaCode() {
		return loaCode;
	}
	public void setLoaCode(String loaCode) {
		this.loaCode = loaCode;
	}
	
	public String getTerminationDate() {
		return terminationDate;
	}
	
	public void setTerminationDate(String terminationDate) {
		this.terminationDate = terminationDate;
	}
	public String getLicenseStatus() {
		return licenseStatus;
	}
	public void setLicenseStatus(String licenseStatus) {
		this.licenseStatus = licenseStatus;
	}
	public String getLoaTermReason() {
		return LoaTermReason;
	}
	public void setLoaTermReason(String loaTermReason) {
		LoaTermReason = loaTermReason;
	}
	public String getLoaUserArea() {
		return loaUserArea;
	}
	public void setLoaUserArea(String loaUserArea) {
		this.loaUserArea = loaUserArea;
	}
	public String getLicenseEffectiveDate() {
		return licenseEffectiveDate;
	}
	public void setLicenseEffectiveDate(String licenseEffectiveDate) {
		this.licenseEffectiveDate = licenseEffectiveDate;
	}
	
	
}
