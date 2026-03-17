package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.Contact;

/* Modifications: ENH1332 */

public class ProducerContactResponse extends PPlusBaseResponse {
	
	private String companyCode;
	private String producerID;
	private List<Contact> contacts;
	
	/**
	 * @return the companyCode
	 */
	public String getCompanyCode() {
		return companyCode;
	}

	/**
	 * @param companyCode the companyCode to set
	 */
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	/**
	 * @return the producerID
	 */
	public String getProducerID() {
		return producerID;
	}

	/**
	 * @param producerId the producerId to set
	 */
	public void setProducerID(String producerId) {
		this.producerID = producerId;
	}

	/**
	 * @return the contacts
	 */
	public List<Contact> getContacts() {
		return contacts;
	}

	/**
	 * @param contacts the contacts to set
	 */
	public void setContacts(List<Contact> contacts) {
		this.contacts = contacts;
	}

}