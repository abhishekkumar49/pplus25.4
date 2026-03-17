package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1290 */

@Alias("APR_APRPF_CONTRACT_ACR_ADDR")
public class AprAprPfContractAcrAddrModelImpl extends BaseBusinessObject implements AprAprPfContractAcrAddrModel {
	
	private String companyCode;
	private String producerId;
	private String producerIdFrom;
	private String producerIdTo;
	private String lastName;
	private String firstName;
	private String middleName;
	private String corporateName;
	private String producerName;
	private String taxId;
	private Date effectiveDte;
	private Date effectiveDteTo;
	private Date effectiveDteFrom;
	private String agentStatus;
	private String producerType;
	private String officeId;
	private String profile;
	private String agreementLevel;
	private String contractType;
	private String stateCode;
	private String region;
	private String paymentMethod;
	private String status;
	private Long hierarchyLevel;
	private String templateId;
	private boolean producerSelected;
	
	public AprAprPfContractAcrAddrModelImpl(){
		
	}
	
	/**
	 * Creates this object and initializes all fields and sub-objects with
	 * default values. In addition, initializes the user context.
	 * 
	 * @param userContext
	 *            the user context.
	 * @throws BusinessObjectException
	 *             If there is an initialization problem.
	 **/
	 public void init(UserContext userContext) 
	     throws BusinessObjectException
	 {
	     if (isInitialized())
	     	return;
	     	
	     setUserContext(userContext);
	
			// Initialize all fields to their default values from AVM.
	}
	 
	 public AprAprPfContractAcrAddrModelImpl(AprAprPfContractAcrAddrModel model) {
		producerId = model.getProducerId();
		producerName = model.getProducerName();
		taxId = model.getTaxId();
		effectiveDte = model.getEffectiveDte();
		agentStatus = model.getAgentStatus();
		producerType = model.getProducerType();
		officeId = model.getOfficeId();
		profile = model.getProfile();
		agreementLevel = model.getAgreementLevel();
		contractType = model.getContractType();
		stateCode = model.getStateCode();
		region = model.getRegion();
		paymentMethod = model.getPaymentMethod();
		status = model.getStatus();
		hierarchyLevel = model.getHierarchyLevel();
		producerIdFrom = model.getProducerIdFrom();
		producerIdTo = model.getProducerIdTo();
		effectiveDteTo = model.getEffectiveDteTo();
	    effectiveDteFrom = model.getEffectiveDteFrom();
	}
	
	/**
	 * @return the companyCode
	 */
	public String getCompanyCode() {
		return this.companyCode;
	}
	
	/**
	 * @param companyCode the companyCode to set
	 */
	public void setCompanyCode(String value) {
		this.companyCode = value;
	}
	
	/**
	 * @return the producerId
	 */
	public String getProducerId() {
		return producerId;
	}
	
	/**
	 * @param producerId the producerId to set
	 */
	public void setProducerId(String producerId) {
		this.producerId = producerId;
	}
	
	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return this.lastName;
	}
	
	/**
	 * @param lastName the lastName to set
	 */
	public void setLastName(String value) {
		this.lastName = value;
	}
	
	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return this.firstName;
	}
	
	/**
	 * @param firstName the firstName to set
	 */
	public void setFirstName(String value) {
		this.firstName = value;
	}
	
	/**
	 * @return the middleName
	 */
	public String getMiddleName() {
		return this.middleName;
	}
	
	/**
	 * @param middleName the middleName to set
	 */
	public void setMiddleName(String value) {
		this.middleName = value;
	}
	
	/**
	 * @return the corporateName
	 */
	public String getCorporateName() {
		return this.corporateName;
	}
	
	/**
	 * @param corporateName the corporateName to set
	 */
	public void setCorporateName(String value) {
		this.corporateName = value;
	}
	
	/**
	 * @return the producerName
	 */
	public String getProducerName() {
		if (this.getCorporateName() != null && this.corporateName.trim().length() > 0)
			return this.getCorporateName();
		else 
			return this.lastName + " " + this.firstName + " " + this.middleName;
	}
	
	/**
	 * @param producerName the producerName to set
	 */
	public void setProducerName(String producerName) {
		this.producerName = producerName;
	}
	
	/**
	 * @return the taxId
	 */
	public String getTaxId() {
		return taxId;
	}
	
	/**
	 * @param taxId the taxId to set
	 */
	public void setTaxId(String taxId) {
		this.taxId = taxId;
	}
	
	/**
	 * @return the effectiveDte
	 */
	public Date getEffectiveDte() {
		return effectiveDte;
	}
	
	/**
	 * @param effectiveDte the effectiveDte to set
	 */
	public void setEffectiveDte(Date effectiveDte) {
		this.effectiveDte = effectiveDte;
	}
	
	/**
	 * @return the agentStatus
	 */
	public String getAgentStatus() {
		return agentStatus;
	}
	
	/**
	 * @param agentStatus the agentStatus to set
	 */
	public void setAgentStatus(String agentStatus) {
		this.agentStatus = agentStatus;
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
	 * @return the officeId
	 */
	public String getOfficeId() {
		return officeId;
	}
	
	/**
	 * @param officeId the officeId to set
	 */
	public void setOfficeId(String officeId) {
		this.officeId = officeId;
	}
	
	/**
	 * @return the profile
	 */
	public String getProfile() {
		return profile;
	}
	
	/**
	 * @param profile the profile to set
	 */
	public void setProfile(String profile) {
		this.profile = profile;
	}
	
	/**
	 * @return the agreementLevel
	 */
	public String getAgreementLevel() {
		return agreementLevel;
	}
	
	/**
	 * @param agreementLevel the agreementLevel to set
	 */
	public void setAgreementLevel(String agreementLevel) {
		this.agreementLevel = agreementLevel;
	}
	
	/**
	 * @return the contractType
	 */
	public String getContractType() {
		return contractType;
	}
	
	/**
	 * @param contractType the contractType to set
	 */
	public void setContractType(String contractType) {
		this.contractType = contractType;
	}
	
	/**
	 * @return the stateCode
	 */
	public String getStateCode() {
		return stateCode;
	}
	
	/**
	 * @param stateCode the stateCode to set
	 */
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	/**
	 * @return the region
	 */
	public String getRegion() {
		return region;
	}

	/**
	 * @param region the region to set
	 */
	public void setRegion(String region) {
		this.region = region;
	}

	/**
	 * @return the paymentMethod
	 */
	public String getPaymentMethod() {
		return paymentMethod;
	}

	/**
	 * @param paymentMethod the paymentMethod to set
	 */
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	/**
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * @param status the status to set
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * @return the producerIdFrom
	 */
	public String getProducerIdFrom() {
		return producerIdFrom;
	}

	/**
	 * @param producerIdFrom the producerIdFrom to set
	 */
	public void setProducerIdFrom(String producerIdFrom) {
		this.producerIdFrom = producerIdFrom;
	}

	/**
	 * @return the producerIdTo
	 */
	public String getProducerIdTo() {
		return producerIdTo;
	}

	/**
	 * @param producerIdTo the producerIdTo to set
	 */
	public void setProducerIdTo(String producerIdTo) {
		this.producerIdTo = producerIdTo;
	}
	/**
	 * @return the effectiveDteTo
	 */
	public Date getEffectiveDteTo() {
		return effectiveDteTo;
	}
	/**
	 * @param effectiveDteTo the effectiveDteTo to set
	 */
	public void setEffectiveDteTo(Date effectiveDteTo) {
		this.effectiveDteTo = effectiveDteTo;
	}
	/**
	 * @return the effectiveDteFrom
	 */
	public Date getEffectiveDteFrom() {
		return effectiveDteFrom;
	}
	/**
	 * @param effectiveDteFrom the effectiveDteFrom to set
	 */
	public void setEffectiveDteFrom(Date effectiveDteFrom) {
		this.effectiveDteFrom = effectiveDteFrom;
	}

	/**
	 * @return the templateId
	 */
	@Override
	public String getTemplateId() {
		return templateId;
	}

	/**
	 * @param templateId the templateId to set
	 */
	@Override
	public void setTemplateId(String templateId) {
		this.templateId = templateId;
		
	}

	@Override
	public void setHierarchyLevel(Long long1) {
		this.hierarchyLevel = long1;
	}

	@Override
	public Long getHierarchyLevel() {
		return hierarchyLevel;
	}
	
	public boolean isProducerSelected() {
		return producerSelected;
	}

	public void setProducerSelected(boolean producerSelected) {
		this.producerSelected = producerSelected;
	}
}
