/**
 * 
 */
package com.csc.fsg.life.pplus.producttraining.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * @author aprasad23
 *
 */
/* Modifications:T0258 */
@XmlRootElement
public class ProducerName {
	
	private String systemCode;
	private String recordType;
	private String sequenceNumber;
	private String subSequenceNumber;
	private String nsccControlNumber;
	private String producerNameType;
	private String producerLastName;
	private String producerFirstName;
	private String producerMiddleName;
	private String producerNamePrefix;
	private String producerNameSuffix;
	private String producerOrgName;
	
    private List<ProducerParticipRejectCd> producerNameParticipRejectCd;
    private List<ProducerNsccRejectCd> producerNameNsccRejectCd;
    
    ProducerName() {
		
	}
    
	/**
	 * 
	 * @param line
	 */
	public ProducerName(String line) {
		if (line.length() < 300) 
			line = padTrailingFields(line);
	    	setSystemCode(line.substring(0, 1));
	    	setRecordType(line.substring(1, 3));
			setSequenceNumber(line.substring(3, 5));
			setSubSequenceNumber(line.substring(5, 7));
			setNsccControlNumber(line.substring(7, 27));
			setProducerNameType(line.substring(27, 29));
			setProducerLastName(line.substring(29, 64));
			setProducerFirstName(line.substring(64, 88));
			setProducerMiddleName(line.substring(89, 113));
			setProducerNamePrefix(line.substring(114, 123));
			setProducerNameSuffix(line.substring(124, 133));
			setProducerOrgName(line.substring(134, 228));
			setProducerNameParticipRejectCd(new ArrayList<ProducerParticipRejectCd>());
			getProducerNameParticipRejectCd().add(new ProducerParticipRejectCd(line.substring(276, 280)));
			getProducerNameParticipRejectCd().add(new ProducerParticipRejectCd(line.substring(280, 284)));
			getProducerNameParticipRejectCd().add(new ProducerParticipRejectCd(line.substring(284, 288)));
			setProducerNameNsccRejectCd(new ArrayList<ProducerNsccRejectCd>());
			getProducerNameNsccRejectCd().add(new ProducerNsccRejectCd(line.substring(288, 292)));
			getProducerNameNsccRejectCd().add(new ProducerNsccRejectCd(line.substring(292, 296)));
			getProducerNameNsccRejectCd().add(new ProducerNsccRejectCd(line.substring(296, 300)));
    	
	}
	
	private String padTrailingFields(String line) {
		StringBuffer buff = new StringBuffer(line);
		for(int i = line.length(); i<300 ; i++)
			buff.append(" ");
		return buff.toString();
}
	
	/**
	 * @return the recordType
	 */
	public String getRecordType() {
		return recordType;
	}
	/**
	 * @param recordType the recordType to set
	 */
	public void setRecordType(String recordType) {
		this.recordType = recordType;
	}
	/**
	 * @return the sequenceNumber
	 */
	public String getSequenceNumber() {
		return sequenceNumber;
	}
	/**
	 * @param sequenceNumber the sequenceNumber to set
	 */
	public void setSequenceNumber(String sequenceNumber) {
		this.sequenceNumber = sequenceNumber;
	}
	/**
	 * @return the subSequenceNumber
	 */
	public String getSubSequenceNumber() {
		return subSequenceNumber;
	}
	/**
	 * @param subSequenceNumber the subSequenceNumber to set
	 */
	public void setSubSequenceNumber(String subSequenceNumber) {
		this.subSequenceNumber = subSequenceNumber;
	}
	/**
	 * @return the nsccControlNumber
	 */
	public String getNsccControlNumber() {
		return nsccControlNumber;
	}
	/**
	 * @param nsccControlNumber the nsccControlNumber to set
	 */
	public void setNsccControlNumber(String nsccControlNumber) {
		this.nsccControlNumber = nsccControlNumber;
	}
	/**
	 * @return the producerNameType
	 */
	public String getProducerNameType() {
		return producerNameType;
	}
	/**
	 * @param producerNameType the producerNameType to set
	 */
	public void setProducerNameType(String producerNameType) {
		this.producerNameType = producerNameType;
	}
	/**
	 * @return the producerLastName
	 */
	public String getProducerLastName() {
		return producerLastName;
	}
	/**
	 * @param producerLastName the producerLastName to set
	 */
	public void setProducerLastName(String producerLastName) {
		this.producerLastName = producerLastName;
	}
	/**
	 * @return the producerFirstName
	 */
	public String getProducerFirstName() {
		return producerFirstName;
	}
	/**
	 * @param producerFirstName the producerFirstName to set
	 */
	public void setProducerFirstName(String producerFirstName) {
		this.producerFirstName = producerFirstName;
	}
	/**
	 * @return the producerMiddleName
	 */
	public String getProducerMiddleName() {
		return producerMiddleName;
	}
	/**
	 * @param producerMiddleName the producerMiddleName to set
	 */
	public void setProducerMiddleName(String producerMiddleName) {
		this.producerMiddleName = producerMiddleName;
	}
	/**
	 * @return the producerNamePrefix
	 */
	public String getProducerNamePrefix() {
		return producerNamePrefix;
	}
	/**
	 * @param producerNamePrefix the producerNamePrefix to set
	 */
	public void setProducerNamePrefix(String producerNamePrefix) {
		this.producerNamePrefix = producerNamePrefix;
	}
	/**
	 * @return the producerNameSuffix
	 */
	public String getProducerNameSuffix() {
		return producerNameSuffix;
	}
	/**
	 * @param producerNameSuffix the producerNameSuffix to set
	 */
	public void setProducerNameSuffix(String producerNameSuffix) {
		this.producerNameSuffix = producerNameSuffix;
	}
	/**
	 * @return the producerOrgName
	 */
	public String getProducerOrgName() {
		return producerOrgName;
	}
	/**
	 * @param producerOrgName the producerOrgName to set
	 */
	public void setProducerOrgName(String producerOrgName) {
		this.producerOrgName = producerOrgName;
	}
	/**
	 * @return the systemCode
	 */
	public String getSystemCode() {
		return systemCode;
	}

	/**
	 * @param systemCode the systemCode to set
	 */
	public void setSystemCode(String systemCode) {
		this.systemCode = systemCode;
	}

	/**
	 * @return the producerNameParticipRejectCd
	 */
	public List<ProducerParticipRejectCd> getProducerNameParticipRejectCd() {
		return producerNameParticipRejectCd;
	}
	/**
	 * @param producerNameParticipRejectCd the producerNameParticipRejectCd to set
	 */
	public void setProducerNameParticipRejectCd(
			List<ProducerParticipRejectCd> producerNameParticipRejectCd) {
		this.producerNameParticipRejectCd = producerNameParticipRejectCd;
	}
	/**
	 * @return the producerNameNsccRejectCd
	 */
	public List<ProducerNsccRejectCd> getProducerNameNsccRejectCd() {
		return producerNameNsccRejectCd;
	}
	/**
	 * @param producerNameNsccRejectCd the producerNameNsccRejectCd to set
	 */
	public void setProducerNameNsccRejectCd(List<ProducerNsccRejectCd> producerNameNsccRejectCd) {
		this.producerNameNsccRejectCd = producerNameNsccRejectCd;
	}
	
}
