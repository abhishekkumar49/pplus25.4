package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1290 */

public interface AprAprPfContractAcrAddrModel extends UserContextAware {
	
	/**
	 *  Sets a new value to the companyCode property.  
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the companyCode property.
	 *  @return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	@MetaData (size=3)	
	public String getCompanyCode();
	
	/**
	 * @return the producerId
	 */
	@MetaData (size=10)
	public String getProducerId() ;
	
	/**
	 * @param producerId the producerId to set
	 */
	public void setProducerId(String producerId);
	
	/**
	 * @return the producerName
	 */
	public String getProducerName();
	
	/**
	 * @param producerName the producerName to set
	 */
	public void setProducerName(String producerName);
	
	/**
	 * @return the taxId
	 */
	@MetaData (size=10)
	public String getTaxId();
	
	/**
	 * @param taxId the taxId to set
	 */
	public void setTaxId(String taxId);
	
	/**
	 * @return the effectiveDte
	 */
	public Date getEffectiveDte();
	
	/**
	 * @param effectiveDte the effectiveDte to set
	 */
	public void setEffectiveDte(Date effectiveDte);
	
	/**
	 *  Sets a new value to the lastName property.  
	 *  @param value New value for lastName property.
	 *  @see #getLastName
	 */
	public void setLastName(String value);
	
	/**
	 *  Returns the current value of the lastName property.
	 *  @return The value of the lastName property.
	 *  @see #setLastName
	 */
	@MetaData (size=35)	
	public String getLastName();
	
	/**
	 *  Sets a new value to the firstName property.  
	 *  @param value New value for firstName property.
	 *  @see #getFirstName
	 */
	public void setFirstName(String value);
	
	/**
	 *  Returns the current value of the firstName property.
	 *  @return The value of the firstName property.
	 *  @see #setFirstName
	 */
	@MetaData (size=25)	
	public String getFirstName();
	
	/**
	 *  Sets a new value to the middleName property.  
	 *  @param value New value for middleName property.
	 *  @see #getMiddleName
	 */
	public void setMiddleName(String value);
	
	/**
	 *  Returns the current value of the middleName property.
	 *  @return The value of the middleName property.
	 *  @see #setMiddleName
	 */
	@MetaData (size=25)	
	public String getMiddleName();
	
	/**
	 *  Sets a new value to the corporateName property.  
	 *  @param value New value for corporateName property.
	 *  @see #getCorporateName
	 */
	public void setCorporateName(String value);
	
	/**
	 *  Returns the current value of the corporateName property.
	 *  @return The value of the corporateName property.
	 *  @see #setCorporateName
	 */
	@MetaData (size=80)	
	public String getCorporateName();
	
	/**
	 * @return the agentStatus
	 */
	@MetaData (size=1, avref="StatusCode") 
	public String getAgentStatus();
	
	/**
	 * @param agentStatus the agentStatus to set
	 */
	public void setAgentStatus(String agentStatus);
	
	/**
	 * @return the producerType
	 */
	@MetaData (size=1, avref="AgentType")
	public String getProducerType();
	
	/**
	 * @param producerType the producerType to set
	 */
	public void setProducerType(String producerType);
	
	/**
	 * @return the officeId
	 */
	@MetaData (size=6)
	public String getOfficeId();
	
	/**
	 * @param officeId the officeId to set
	 */
	public void setOfficeId(String officeId);
	
	/**
	 * @return the profile
	 */
	@MetaData (size=3)
	public String getProfile();
	
	/**
	 * @param profile the profile to set
	 */
	public void setProfile(String profile);
	
	/**
	 * @return the agreementLevel
	 */
	@MetaData (size=2)
	public String getAgreementLevel();
	
	/**
	 * @param agreementLevel the agreementLevel to set
	 */
	public void setAgreementLevel(String agreementLevel);
	
	/**
	 * @return the contractType
	 */
	@MetaData (size=6, avref="ContractTypeCode")
	public String getContractType();
	/**
	 * @param contractType the contractType to set
	 */
	public void setContractType(String contractType);
	
	/**
	 * @return the stateCode
	 */
	public String getStateCode();
	
	/**
	 * @param stateCode the stateCode to set
	 */
	@MetaData (size=5)
	public void setStateCode(String stateCode);

	/**
	 * @return the region
	 */
	public String getRegion();

	/**
	 * @param region the region to set
	 */
	@MetaData (size=15)
	public void setRegion(String region);
	
	/**
	 * @return the paymentMethod
	 */
	public String getPaymentMethod();
	
	/**
	 * @param paymentMethod the paymentMethod to set
	 */
	@MetaData (size=15)
	public void setPaymentMethod(String paymentMethod) ;
	
	/**
	 * @return the status
	 */
	public String getStatus();

	/**
	 * @param status the status to set
	 */
	@MetaData (size=5)
	public void setStatus(String status);

	/**
	 * @return the hierarchyLevel
	 */
	public Long getHierarchyLevel();

	/**
	 * @param long1 the hierarchyLevel to set
	 */
	@MetaData (size=5)
	public void setHierarchyLevel(Long long1);
	
	/**
	 * @return the producerIdFrom
	 */
	@MetaData (size=10)
	public String getProducerIdFrom() ;
	
	/**
	 * @param producerId the producerId to set
	 */
	public void setProducerIdFrom(String producerId);
	
	/**
	 * @return the producerIdTo
	 */
	@MetaData (size=10)
	public String getProducerIdTo() ;
	
	/**
	 * @param producerId the producerId to set
	 */
	public void setProducerIdTo(String producerId);
	
	/**
	 * @return the effectiveDteTo
	 */
	public Date getEffectiveDteTo();
	
	/**
	 * @param effectiveDte the effectiveDteTo to set
	 */
	public void setEffectiveDteTo(Date effectiveDte);
	
	/**
	 * @return the effectiveDteFrom
	 */
	public Date getEffectiveDteFrom();
	
	/**
	 * @param effectiveDte the effectiveDteFrom to set
	 */
	public void setEffectiveDteFrom(Date effectiveDte);
	
	/**
	 * @return the templateId
	 */
	@MetaData (size=10)
	public String getTemplateId();
	
	/**
	 * @param templateId the templateId to set
	 */
	public void setTemplateId(String templateId);
	
	@MetaData(size = 1)
	public boolean isProducerSelected();

	public void setProducerSelected(boolean isProducerSelected);
}
