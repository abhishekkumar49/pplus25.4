package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1332 */

public class Contact extends ResourceWrapper {

	private String contactType;
	private String contactInfo;
	
	/**
	 * @return the contactType
	 */
	public String getContactType() {
		return contactType;
	}
	/**
	 * @param contactType the contactType to set
	 */
	public void setContactType(String contactType) {
		this.contactType = contactType;
	}
	/**
	 * @return the contactInfo
	 */
	public String getContactInfo() {
		return contactInfo;
	}
	/**
	 * @param contactNumber the contactInfo to set
	 */
	public void setContactInfo(String contactInfo) {
		this.contactInfo = contactInfo;
	}
	
}