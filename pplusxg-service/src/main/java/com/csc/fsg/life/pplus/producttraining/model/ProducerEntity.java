/**
 * 
 */
package com.csc.fsg.life.pplus.producttraining.model;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.common.util.FixedSizeArrayList;

/**
 * @author aprasad23
 *
 */
/* Modifications:T0258 */
@XmlRootElement
public class ProducerEntity {
	private String systemCode;
	private String recordType;
	private String sequenceNumber;
	private String subSequenceNumber;
	private String nsccControlNumber;
	private String origNsccControlNumber;
	private String tranType;
	private String tranEffDate;
	private String tranStatus;
	private String tranReason;
	private String releasingFirmTaxId;
	private String releasingFirmName;
	private String producerType;
	private String producerRole;
	private String producerTitle;
	private String empInd;
	private String distribChannel;
	private String producerGender;
	private String producerDob;
	private String producerCitizenship;
	private String producerCountry;
	private String nsccSettleAmt;
	private String carrierReturnedSettle;
	private String distribCrdNum;
	private String prInd;
	
	private List<ProducerParticipRejectCd> ProducerEntityParticipRejectCd;
	private List<ProducerNsccRejectCd> ProducerEntityNsccRejectCd;
	
	ProducerEntity() {
		ProducerEntityParticipRejectCd = new FixedSizeArrayList<ProducerParticipRejectCd>(3);
		ProducerEntityNsccRejectCd = new FixedSizeArrayList<ProducerNsccRejectCd>(3);
	}
	
	/**
	 * 
	 * @param line
	 */
	public ProducerEntity(String line)  {
		if (line.length() < 300) 
			line = padTrailingFields(line);
		
			setSystemCode(line.substring(0,1));
			setRecordType(line.substring(1, 3));
			setSequenceNumber(line.substring(3, 5));
			setSubSequenceNumber(line.substring(5, 7));
			setNsccControlNumber(line.substring(7, 27));
			setOrigNsccControlNumber(line.substring(27, 47));
			setTranType(line.substring(47, 49));
			setTranEffDate(line.substring(49, 57));
			setTranStatus(line.substring(57, 59));
			setTranReason(line.substring(59, 61));
			setReleasingFirmTaxId(line.substring(61, 70));
			setReleasingFirmName(line.substring(70, 105));
			setProducerType(line.substring(105, 106));
			setProducerRole(line.substring(106, 108));
			setProducerTitle(line.substring(108, 128));
			setEmpInd(line.substring(128, 129));
			setDistribChannel(line.substring(129, 131));
			setProducerGender(line.substring(131, 132));
			setProducerDob(line.substring(132, 140));
			setProducerCitizenship(line.substring(140, 141));
			setProducerCountry(line.substring(141, 143));
			setNsccSettleAmt(line.substring(143, 159));
			setCarrierReturnedSettle(line.substring(159, 175));
			setDistribCrdNum(line.substring(175, 185));
			setPrInd(line.substring(185, 186));
			setProducerEntityParticipRejectCd(new ArrayList<ProducerParticipRejectCd>());
			getProducerEntityParticipRejectCd().add(new ProducerParticipRejectCd(line.substring(276, 280)));
			getProducerEntityParticipRejectCd().add(new ProducerParticipRejectCd(line.substring(280, 284)));
			getProducerEntityParticipRejectCd().add(new ProducerParticipRejectCd(line.substring(284, 288)));
			setProducerEntityNsccRejectCd(new ArrayList<ProducerNsccRejectCd>());
			getProducerEntityNsccRejectCd().add(new ProducerNsccRejectCd(line.substring(288, 292)));
			getProducerEntityNsccRejectCd().add(new ProducerNsccRejectCd(line.substring(292, 296)));
			getProducerEntityNsccRejectCd().add(new ProducerNsccRejectCd(line.substring(296, 300)));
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
	@MetaData(size = 1)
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
	 * @return the origNsccControlNumber
	 */
	public String getOrigNsccControlNumber() {
		return origNsccControlNumber;
	}
	
	/**
	 * @param origNsccControlNumber the origNsccControlNumber to set
	 */
	public void setOrigNsccControlNumber(String origNsccControlNumber) {
		this.origNsccControlNumber = origNsccControlNumber;
	}
	
	/**
	 * @return the tranType
	 */
	public String getTranType() {
		return tranType;
	}
	
	/**
	 * @param tranType the tranType to set
	 */
	public void setTranType(String tranType) {
		this.tranType = tranType;
	}
	
	/**
	 * @return the tranEffDate
	 */
	public String getTranEffDate() {
		return tranEffDate;
	}
	
	/**
	 * @param tranEffDate the tranEffDate to set
	 */
	public void setTranEffDate(String tranEffDate) {
		this.tranEffDate = tranEffDate;
	}
	
	/**
	 * @return the tranStatus
	 */
	public String getTranStatus() {
		return tranStatus;
	}
	
	/**
	 * @param tranStatus the tranStatus to set
	 */
	public void setTranStatus(String tranStatus) {
		this.tranStatus = tranStatus;
	}
	
	/**
	 * @return the tranReason
	 */
	public String getTranReason() {
		return tranReason;
	}
	
	/**
	 * @param tranReason the tranReason to set
	 */
	public void setTranReason(String tranReason) {
		this.tranReason = tranReason;
	}
	
	/**
	 * @return the releasingFirmTaxId
	 */
	public String getReleasingFirmTaxId() {
		return releasingFirmTaxId;
	}

	/**
	 * @param releasingFirmTaxId the releasingFirmTaxId to set
	 */
	public void setReleasingFirmTaxId(String releasingFirmTaxId) {
		this.releasingFirmTaxId = releasingFirmTaxId;
	}

	
	
	/**
	 * @return the releasingFirmName
	 */
	public String getReleasingFirmName() {
		return releasingFirmName;
	}
	
	/**
	 * @param releasingFirmName the releasingFirmName to set
	 */
	public void setReleasingFirmName(String releasingFirmName) {
		this.releasingFirmName = releasingFirmName;
	}
	
	/**
	 * @return the producerType
	 */
	public String getProducerType() {
		return producerType;
	}
	
	/**
	 * @param producerType the producerType to set
	 */
	public void setProducerType(String producerType) {
		this.producerType = producerType;
	}
	
	/**
	 * @return the producerRole
	 */
	public String getProducerRole() {
		return producerRole;
	}
	
	/**
	 * @param producerRole the producerRole to set
	 */
	public void setProducerRole(String producerRole) {
		this.producerRole = producerRole;
	}
	
	/**
	 * @return the producerTitle
	 */
	public String getProducerTitle() {
		return producerTitle;
	}
	
	/**
	 * @param producerTitle the producerTitle to set
	 */
	public void setProducerTitle(String producerTitle) {
		this.producerTitle = producerTitle;
	}
	
	/**
	 * @return the empInd
	 */
	public String getEmpInd() {
		return empInd;
	}
	
	/**
	 * @param empInd the empInd to set
	 */
	public void setEmpInd(String empInd) {
		this.empInd = empInd;
	}
	
	/**
	 * @return the distribChannel
	 */
	public String getDistribChannel() {
		return distribChannel;
	}
	
	/**
	 * @param distribChannel the distribChannel to set
	 */
	public void setDistribChannel(String distribChannel) {
		this.distribChannel = distribChannel;
	}
	
	/**
	 * @return the producerGender
	 */
	public String getProducerGender() {
		return producerGender;
	}
	
	/**
	 * @param producerGender the producerGender to set
	 */
	public void setProducerGender(String producerGender) {
		this.producerGender = producerGender;
	}
	
	/**
	 * @return the producerDob
	 */
	public String getProducerDob() {
		return producerDob;
	}
	
	/**
	 * @param producerDob the producerDob to set
	 */
	public void setProducerDob(String producerDob) {
		this.producerDob = producerDob;
	}
	
	/**
	 * @return the producerCitizenship
	 */
	public String getProducerCitizenship() {
		return producerCitizenship;
	}
	
	/**
	 * @param producerCitizenship the producerCitizenship to set
	 */
	public void setProducerCitizenship(String producerCitizenship) {
		this.producerCitizenship = producerCitizenship;
	}
	
	/**
	 * @return the producerCountry
	 */
	public String getProducerCountry() {
		return producerCountry;
	}
	
	/**
	 * @param producerCountry the producerCountry to set
	 */
	public void setProducerCountry(String producerCountry) {
		this.producerCountry = producerCountry;
	}
	
	/**
	 * @return the nsccSettleAmt
	 */
	public String getNsccSettleAmt() {
		return nsccSettleAmt;
	}
	
	/**
	 * @param nsccSettleAmt the nsccSettleAmt to set
	 */
	public void setNsccSettleAmt(String nsccSettleAmt) {
		this.nsccSettleAmt = nsccSettleAmt;
	}
	
	/**
	 * @return the carrierReturnedSettle
	 */
	public String getCarrierReturnedSettle() {
		return carrierReturnedSettle;
	}
	
	/**
	 * @param carrierReturnedSettle the carrierReturnedSettle to set
	 */
	public void setCarrierReturnedSettle(String carrierReturnedSettle) {
		this.carrierReturnedSettle = carrierReturnedSettle;
	}
	
	/**
	 * @return the distribCrdNum
	 */
	public String getDistribCrdNum() {
		return distribCrdNum;
	}
	
	/**
	 * @param distribCrdNum the distribCrdNum to set
	 */
	public void setDistribCrdNum(String distribCrdNum) {
		this.distribCrdNum = distribCrdNum;
	}
	
	/**
	 * @return the prInd
	 */
	public String getPrInd() {
		return prInd;
	}
	
	/**
	 * @param prInd the prInd to set
	 */
	public void setPrInd(String prInd) {
		this.prInd = prInd;
	}
	
	/**
	 * @return the producerEntityParticipRejectCd
	 */
	public List<ProducerParticipRejectCd> getProducerEntityParticipRejectCd() {
		return ProducerEntityParticipRejectCd;
	}
	
	/**
	 * @param producerEntityParticipRejectCd the producerEntityParticipRejectCd to set
	 */
	public void setProducerEntityParticipRejectCd(
			List<ProducerParticipRejectCd> producerEntityParticipRejectCd) {
		ProducerEntityParticipRejectCd = producerEntityParticipRejectCd;
	}
	
	/**
	 * @return the producerEntityNsccRejectCd
	 */
	public List<ProducerNsccRejectCd> getProducerEntityNsccRejectCd() {
		return ProducerEntityNsccRejectCd;
	}
	
	/**
	 * @param producerEntityNsccRejectCd the producerEntityNsccRejectCd to set
	 */
	public void setProducerEntityNsccRejectCd(
			List<ProducerNsccRejectCd> producerEntityNsccRejectCd) {
		ProducerEntityNsccRejectCd = producerEntityNsccRejectCd;
	}
	
	
	
}
