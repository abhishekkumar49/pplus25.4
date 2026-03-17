package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.Note;

/* Modifications: ENH1332 */

public class ProducerNoteResponse extends PPlusBaseResponse {
	
	private String companyCode;
	private String producerID;
	private List<Note> notes;
	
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
	 * @return the notes
	 */
	public List<Note> getNotes() {
		return notes;
	}

	/**
	 * @param notes the notes to set
	 */
	public void setNotes(List<Note> notes) {
		this.notes = notes;
	}

}
