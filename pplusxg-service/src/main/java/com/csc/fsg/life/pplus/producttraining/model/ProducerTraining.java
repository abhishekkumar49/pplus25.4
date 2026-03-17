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
public class ProducerTraining {
	private String systemCode;
	private String recordType;
	private String sequenceNumber;
	private String subSequenceNumber;
	private String nsccControlNumber;
	private String courseProviderId;	
	private String courseType;
	private String courseTrainingMethod;
	private String courseNumber;
	private String courseTitle;
	private String courseCompletionDate;
	private String courseExpirationDate;
	private String state;
	private String courseCreditHours;
	private String certificationDate;
	private String certificationNumber;
	private String productTrainingCategory;
	private String productCusip1;
	private String productCusip2;
	private String productCusip3;
	private String productCusip4;
	private String productCusip5;
	private String productCusip6;
	private String productCusip7;
	private String productCusip8;
	private String productCusip9;
	private String productCusip10;
	private String carrierId;
	private String certificationState;		
   
	private List<ProducerParticipRejectCd> producerTrainingParticipantRejectCd;
    private List<ProducerNsccRejectCd> producerTrainingNsccRejectCd;
    
    ProducerTraining() {
    }
    
    /**
     * 
     * @param line
     */
	public ProducerTraining(String line) {
		if (line.length() < 300) 
			line = padTrailingFields(line);
			setSystemCode(line.substring(0, 1));
	    	setRecordType(line.substring(1, 3));
			setSequenceNumber(line.substring(3, 5));
			setSubSequenceNumber(line.substring(5, 7));
			setNsccControlNumber(line.substring(7, 27));

			setCourseProviderId(line.substring(27, 31));
			setCourseType(line.substring(31, 32));
			setCourseTrainingMethod(line.substring(32, 34));
			setCourseNumber(line.substring(34, 44));
			setCourseTitle(line.substring(44, 84));
			setCourseCompletionDate(line.substring(84, 92));
			setCourseExpirationDate(line.substring(92, 100));
			setState(line.substring(100, 102));
			setCourseCreditHours(line.substring(102, 104));
			setCertificationDate(line.substring(104, 112));
			setCertificationNumber(line.substring(112, 122));
			setProductTrainingCategory(line.substring(122, 123));
			setProductCusip1(line.substring(123, 132));
			setProductCusip2(line.substring(132, 141));
			setProductCusip3(line.substring(141, 150));
			setProductCusip4(line.substring(150, 159));
			setProductCusip5(line.substring(159, 168));
			setProductCusip6(line.substring(168, 177));
			setProductCusip7(line.substring(177, 186));
			setProductCusip8(line.substring(186, 195));
			setProductCusip9(line.substring(195, 204));
			setProductCusip10(line.substring(204, 213));
			setCarrierId(line.substring(213, 217));
			setCertificationState(line.substring(217, 219));

			setProducerTrainingParticipantRejectCd(new ArrayList<ProducerParticipRejectCd>());
			getProducerTrainingParticipantRejectCd().add(new ProducerParticipRejectCd(line.substring(276, 280)));
			getProducerTrainingParticipantRejectCd().add(new ProducerParticipRejectCd(line.substring(280, 284)));
			getProducerTrainingParticipantRejectCd().add(new ProducerParticipRejectCd(line.substring(284, 288)));
			setProducerTrainingNsccRejectCd(new ArrayList<ProducerNsccRejectCd>());
			getProducerTrainingNsccRejectCd().add(new ProducerNsccRejectCd(line.substring(288, 292)));
			getProducerTrainingNsccRejectCd().add(new ProducerNsccRejectCd(line.substring(292, 296)));
			getProducerTrainingNsccRejectCd().add(new ProducerNsccRejectCd(line.substring(296, 300)));
		}
	
	
	private String padTrailingFields(String line) {
		StringBuffer buff = new StringBuffer(line);
		for(int i = line.length(); i<300 ; i++)
			buff.append(" ");
		return buff.toString();
}

	/**
	 * @return the producerTrainingParticipantRejectCd
	 */
	public List<ProducerParticipRejectCd> getProducerTrainingParticipantRejectCd() {
		return producerTrainingParticipantRejectCd;
	}
	/**
	 * @param producerTrainingParticipantRejectCd the producerTrainingParticipantRejectCd to set
	 */
	public void setProducerTrainingParticipantRejectCd(
			List<ProducerParticipRejectCd> producerTrainingParticipantRejectCd) {
		this.producerTrainingParticipantRejectCd = producerTrainingParticipantRejectCd;
	}
	/**
	 * @return the producerTrainingNsccRejectCd
	 */
	public List<ProducerNsccRejectCd> getProducerTrainingNsccRejectCd() {
		return producerTrainingNsccRejectCd;
	}
	/**
	 * @param producerTrainingNsccRejectCd the producerTrainingNsccRejectCd to set
	 */
	public void setProducerTrainingNsccRejectCd(
			List<ProducerNsccRejectCd> producerTrainingNsccRejectCd) {
		this.producerTrainingNsccRejectCd = producerTrainingNsccRejectCd;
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
	 * @return the courseProviderId
	 */
	public String getCourseProviderId() {
		return courseProviderId;
	}
	/**
	 * @param courseProviderId the courseProviderId to set
	 */
	public void setCourseProviderId(String courseProviderId) {
		this.courseProviderId = courseProviderId;
	}
	/**
	 * @return the courseType
	 */
	public String getCourseType() {
		return courseType;
	}
	/**
	 * @param courseType the courseType to set
	 */
	public void setCourseType(String courseType) {
		this.courseType = courseType;
	}
	/**
	 * @return the courseTrainingMethod
	 */
	public String getCourseTrainingMethod() {
		return courseTrainingMethod;
	}
	/**
	 * @param courseTrainingMethod the courseTrainingMethod to set
	 */
	public void setCourseTrainingMethod(String courseTrainingMethod) {
		this.courseTrainingMethod = courseTrainingMethod;
	}
	/**
	 * @return the courseNumber
	 */
	public String getCourseNumber() {
		return courseNumber;
	}
	/**
	 * @param courseNumber the courseNumber to set
	 */
	public void setCourseNumber(String courseNumber) {
		this.courseNumber = courseNumber;
	}
	/**
	 * @return the courseTitle
	 */
	public String getCourseTitle() {
		return courseTitle;
	}
	/**
	 * @param courseTitle the courseTitle to set
	 */
	public void setCourseTitle(String courseTitle) {
		this.courseTitle = courseTitle;
	}
	/**
	 * @return the courseCompletionDate
	 */
	public String getCourseCompletionDate() {
		return courseCompletionDate;
	}
	/**
	 * @param courseCompletionDate the courseCompletionDate to set
	 */
	public void setCourseCompletionDate(String courseCompletionDate) {
		this.courseCompletionDate = courseCompletionDate;
	}
	/**
	 * @return the courseExpirationDate
	 */
	public String getCourseExpirationDate() {
		return courseExpirationDate;
	}
	/**
	 * @param courseExpirationDate the courseExpirationDate to set
	 */
	public void setCourseExpirationDate(String courseExpirationDate) {
		this.courseExpirationDate = courseExpirationDate;
	}
	/**
	 * @return the state
	 */
	public String getState() {
		return state;
	}
	/**
	 * @param state the state to set
	 */
	public void setState(String state) {
		this.state = state;
	}
	/**
	 * @return the courseCreditHours
	 */
	public String getCourseCreditHours() {
		return courseCreditHours;
	}
	/**
	 * @param courseCreditHours the courseCreditHours to set
	 */
	public void setCourseCreditHours(String courseCreditHours) {
		this.courseCreditHours = courseCreditHours;
	}
	/**
	 * @return the certificationDate
	 */
	public String getCertificationDate() {
		return certificationDate;
	}
	/**
	 * @param certificationDate the certificationDate to set
	 */
	public void setCertificationDate(String certificationDate) {
		this.certificationDate = certificationDate;
	}
	/**
	 * @return the certificationNumber
	 */
	public String getCertificationNumber() {
		return certificationNumber;
	}
	/**
	 * @param certificationNumber the certificationNumber to set
	 */
	public void setCertificationNumber(String certificationNumber) {
		this.certificationNumber = certificationNumber;
	}
	/**
	 * @return the productTrainingCategory
	 */
	public String getProductTrainingCategory() {
		return productTrainingCategory;
	}
	/**
	 * @param productTrainingCategory the productTrainingCategory to set
	 */
	public void setProductTrainingCategory(String productTrainingCategory) {
		this.productTrainingCategory = productTrainingCategory;
	}
	/**
	 * @return the productCusip1
	 */
	public String getProductCusip1() {
		return productCusip1;
	}
	/**
	 * @param productCusip1 the productCusip1 to set
	 */
	public void setProductCusip1(String productCusip1) {
		this.productCusip1 = productCusip1;
	}
	/**
	 * @return the productCusip2
	 */
	public String getProductCusip2() {
		return productCusip2;
	}
	/**
	 * @param productCusip2 the productCusip2 to set
	 */
	public void setProductCusip2(String productCusip2) {
		this.productCusip2 = productCusip2;
	}
	/**
	 * @return the productCusip3
	 */
	public String getProductCusip3() {
		return productCusip3;
	}
	/**
	 * @param productCusip3 the productCusip3 to set
	 */
	public void setProductCusip3(String productCusip3) {
		this.productCusip3 = productCusip3;
	}
	/**
	 * @return the productCusip4
	 */
	public String getProductCusip4() {
		return productCusip4;
	}
	/**
	 * @param productCusip4 the productCusip4 to set
	 */
	public void setProductCusip4(String productCusip4) {
		this.productCusip4 = productCusip4;
	}
	/**
	 * @return the productCusip5
	 */
	public String getProductCusip5() {
		return productCusip5;
	}
	/**
	 * @param productCusip5 the productCusip5 to set
	 */
	public void setProductCusip5(String productCusip5) {
		this.productCusip5 = productCusip5;
	}
	/**
	 * @return the productCusip6
	 */
	public String getProductCusip6() {
		return productCusip6;
	}
	/**
	 * @param productCusip6 the productCusip6 to set
	 */
	public void setProductCusip6(String productCusip6) {
		this.productCusip6 = productCusip6;
	}
	/**
	 * @return the productCusip7
	 */
	public String getProductCusip7() {
		return productCusip7;
	}
	/**
	 * @param productCusip7 the productCusip7 to set
	 */
	public void setProductCusip7(String productCusip7) {
		this.productCusip7 = productCusip7;
	}
	/**
	 * @return the productCusip8
	 */
	public String getProductCusip8() {
		return productCusip8;
	}
	/**
	 * @param productCusip8 the productCusip8 to set
	 */
	public void setProductCusip8(String productCusip8) {
		this.productCusip8 = productCusip8;
	}
	/**
	 * @return the productCusip9
	 */
	public String getProductCusip9() {
		return productCusip9;
	}
	/**
	 * @param productCusip9 the productCusip9 to set
	 */
	public void setProductCusip9(String productCusip9) {
		this.productCusip9 = productCusip9;
	}
	/**
	 * @return the productCusip10
	 */
	public String getProductCusip10() {
		return productCusip10;
	}
	/**
	 * @param productCusip10 the productCusip10 to set
	 */
	public void setProductCusip10(String productCusip10) {
		this.productCusip10 = productCusip10;
	}
	/**
	 * @return the carrierId
	 */
	public String getCarrierId() {
		return carrierId;
	}
	/**
	 * @param carrierId the carrierId to set
	 */
	public void setCarrierId(String carrierId) {
		this.carrierId = carrierId;
	}
	/**
	 * @return the certificationState
	 */
	public String getCertificationState() {
		return certificationState;
	}
	/**
	 * @param certificationState the certificationState to set
	 */
	public void setCertificationState(String certificationState) {
		this.certificationState = certificationState;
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
  
}
