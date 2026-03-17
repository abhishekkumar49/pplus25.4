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
public class ProducerEntityId {
	private String systemCode;
	private String recordType;
	private String sequenceNumber;
	private String subSequenceNumber;
	private String nsccControlNumber;
	private String producerTaxId;
	private String producerTaxIdQual;
	private String prodAdditionalId1;
	private String prodAdditionalIdQual1;
	private String prodAdditionalId2;
	private String prodAdditionalIdQual2;
	private String prodAdditionalId3;
	private String prodAdditionalIdQual3;
	private String prodAdditionalId4;
	private String prodAdditionalIdQual4;
	private String prodAdditionalId5;
	private String prodAdditionalIdQual5;
	
	private List<ProducerParticipRejectCd> producerEntityIdParticipRejectCd;
	private List<ProducerNsccRejectCd> producerEntityIdNsccRejectCd;
	
	ProducerEntityId() {
		
	}
	
	/**
	 * 
	 * @param line
	 */
	public ProducerEntityId(String line) {
		if (line.length() < 300) 
			line = padTrailingFields(line);
			setSystemCode(line.substring(0, 1));
			setRecordType(line.substring(1, 3));
			setSequenceNumber(line.substring(3, 5));
			setSubSequenceNumber(line.substring(5, 7));
			setNsccControlNumber(line.substring(7, 27));
			setProducerTaxId(line.substring(27, 36));
			setProducerTaxIdQual(line.substring(36, 38));
			setProdAdditionalId1(line.substring(38, 58));
			setProdAdditionalIdQual1(line.substring(58, 60));
			setProdAdditionalId2(line.substring(60, 80));
			setProdAdditionalIdQual2(line.substring(80, 82));
			setProdAdditionalId3(line.substring(82, 102));
			setProdAdditionalIdQual3(line.substring(102, 104));
			setProdAdditionalId4(line.substring(104, 124));
			setProdAdditionalIdQual4(line.substring(124, 126));
			setProdAdditionalId5(line.substring(126, 146));
			setProdAdditionalIdQual5(line.substring(146, 148));
			setProducerEntityIdParticipRejectCd(new ArrayList<ProducerParticipRejectCd>());
			getProducerEntityIdParticipRejectCd().add(new ProducerParticipRejectCd(line.substring(276, 280)));
			getProducerEntityIdParticipRejectCd().add(new ProducerParticipRejectCd(line.substring(280, 284)));
			getProducerEntityIdParticipRejectCd().add(new ProducerParticipRejectCd(line.substring(284, 288)));
			setProducerEntityIdNsccRejectCd(new ArrayList<ProducerNsccRejectCd>());
			getProducerEntityIdNsccRejectCd().add(new ProducerNsccRejectCd(line.substring(288, 292)));
			getProducerEntityIdNsccRejectCd().add(new ProducerNsccRejectCd(line.substring(292, 296)));
			getProducerEntityIdNsccRejectCd().add(new ProducerNsccRejectCd(line.substring(296, 300)));
		
	}
	
	private String padTrailingFields(String line) {
		StringBuffer buff = new StringBuffer(line);
		for(int i = line.length(); i<300 ; i++)
			buff.append(" ");
		return buff.toString();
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
	 * @return the producerTaxId
	 */
	public String getProducerTaxId() {
		return producerTaxId;
	}
	/**
	 * @param producerTaxId the producerTaxId to set
	 */
	public void setProducerTaxId(String producerTaxId) {
		this.producerTaxId = producerTaxId;
	}
	/**
	 * @return the producerTaxIdQual
	 */
	public String getProducerTaxIdQual() {
		return producerTaxIdQual;
	}
	/**
	 * @param producerTaxIdQual the producerTaxIdQual to set
	 */
	public void setProducerTaxIdQual(String producerTaxIdQual) {
		this.producerTaxIdQual = producerTaxIdQual;
	}
	/**
	 * @return the prodAdditionalId1
	 */
	public String getProdAdditionalId1() {
		return prodAdditionalId1;
	}

	/**
	 * @param prodAdditionalId1 the prodAdditionalId1 to set
	 */
	public void setProdAdditionalId1(String prodAdditionalId1) {
		this.prodAdditionalId1 = prodAdditionalId1;
	}

	/**
	 * @return the prodAdditionalIdQual1
	 */
	public String getProdAdditionalIdQual1() {
		return prodAdditionalIdQual1;
	}

	/**
	 * @param prodAdditionalIdQual1 the prodAdditionalIdQual1 to set
	 */
	public void setProdAdditionalIdQual1(String prodAdditionalIdQual1) {
		this.prodAdditionalIdQual1 = prodAdditionalIdQual1;
	}

	/**
	 * @return the prodAdditionalId2
	 */
	public String getProdAdditionalId2() {
		return prodAdditionalId2;
	}

	/**
	 * @param prodAdditionalId2 the prodAdditionalId2 to set
	 */
	public void setProdAdditionalId2(String prodAdditionalId2) {
		this.prodAdditionalId2 = prodAdditionalId2;
	}

	/**
	 * @return the prodAdditionalIdQual2
	 */
	public String getProdAdditionalIdQual2() {
		return prodAdditionalIdQual2;
	}

	/**
	 * @param prodAdditionalIdQual2 the prodAdditionalIdQual2 to set
	 */
	public void setProdAdditionalIdQual2(String prodAdditionalIdQual2) {
		this.prodAdditionalIdQual2 = prodAdditionalIdQual2;
	}

	/**
	 * @return the prodAdditionalId3
	 */
	public String getProdAdditionalId3() {
		return prodAdditionalId3;
	}

	/**
	 * @param prodAdditionalId3 the prodAdditionalId3 to set
	 */
	public void setProdAdditionalId3(String prodAdditionalId3) {
		this.prodAdditionalId3 = prodAdditionalId3;
	}

	/**
	 * @return the prodAdditionalIdQual3
	 */
	public String getProdAdditionalIdQual3() {
		return prodAdditionalIdQual3;
	}

	/**
	 * @param prodAdditionalIdQual3 the prodAdditionalIdQual3 to set
	 */
	public void setProdAdditionalIdQual3(String prodAdditionalIdQual3) {
		this.prodAdditionalIdQual3 = prodAdditionalIdQual3;
	}

	/**
	 * @return the prodAdditionalId4
	 */
	public String getProdAdditionalId4() {
		return prodAdditionalId4;
	}

	/**
	 * @param prodAdditionalId4 the prodAdditionalId4 to set
	 */
	public void setProdAdditionalId4(String prodAdditionalId4) {
		this.prodAdditionalId4 = prodAdditionalId4;
	}

	/**
	 * @return the prodAdditionalIdQual4
	 */
	public String getProdAdditionalIdQual4() {
		return prodAdditionalIdQual4;
	}

	/**
	 * @param prodAdditionalIdQual4 the prodAdditionalIdQual4 to set
	 */
	public void setProdAdditionalIdQual4(String prodAdditionalIdQual4) {
		this.prodAdditionalIdQual4 = prodAdditionalIdQual4;
	}

	/**
	 * @return the prodAdditionalId5
	 */
	public String getProdAdditionalId5() {
		return prodAdditionalId5;
	}

	/**
	 * @param prodAdditionalId5 the prodAdditionalId5 to set
	 */
	public void setProdAdditionalId5(String prodAdditionalId5) {
		this.prodAdditionalId5 = prodAdditionalId5;
	}

	/**
	 * @return the prodAdditionalIdQual5
	 */
	public String getProdAdditionalIdQual5() {
		return prodAdditionalIdQual5;
	}

	/**
	 * @param prodAdditionalIdQual5 the prodAdditionalIdQual5 to set
	 */
	public void setProdAdditionalIdQual5(String prodAdditionalIdQual5) {
		this.prodAdditionalIdQual5 = prodAdditionalIdQual5;
	}

	/**
	 * @return the producerEntityIdParticipRejectCd
	 */
	public List<ProducerParticipRejectCd> getProducerEntityIdParticipRejectCd() {
		return producerEntityIdParticipRejectCd;
	}
	/**
	 * @param producerEntityIdParticipRejectCd the producerEntityIdParticipRejectCd to set
	 */
	public void setProducerEntityIdParticipRejectCd(
			List<ProducerParticipRejectCd> producerEntityIdParticipRejectCd) {
		this.producerEntityIdParticipRejectCd = producerEntityIdParticipRejectCd;
	}
	/**
	 * @return the producerEntityIdNsccRejectCd
	 */
	public List<ProducerNsccRejectCd> getProducerEntityIdNsccRejectCd() {
		return producerEntityIdNsccRejectCd;
	}
	/**
	 * @param producerEntityIdNsccRejectCd the producerEntityIdNsccRejectCd to set
	 */
	
	public void setProducerEntityIdNsccRejectCd(
			List<ProducerNsccRejectCd> producerEntityIdNsccRejectCd) {
		this.producerEntityIdNsccRejectCd = producerEntityIdNsccRejectCd;
	}
}
