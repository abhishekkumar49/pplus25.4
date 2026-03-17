package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1146B */
/**
   Data transfer interface that represents data in the PPRS1 table.
**/
public interface Pprs1Model extends UserContextAware{

	/**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
	@MetaData (size=3)
	public String getCompanyCode();
	
	/**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @see #getCompanyCode
     */
	public void setCompanyCode(String companyCode);
	
	/**
     * Get the value of policyNumber.
     * @return the value of policyNumber.
	 * @see #setPolicyNumber
     */
	@MetaData (size=15)
	public String getPolicyNumber();
	
	/**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @see #getPolicyNumber
     */
	public void setPolicyNumber(String policyNumber);
	
	/**
     * Get the value of producerGrpCode.
     * @return the value of producerGrpCode.
	 * @see #setProducerGrpCode
     */
	@MetaData (size=2)
	public String getProducerGrpCode();
	
	/**
     * Set the value of producerGrpCode.
	 * @param value the new value of producerGrpCode.
	 * @see #getProducerGrpCode
     */
	public void setProducerGrpCode(String producerGrpCode);
	
	/**
     * Get the value of level1AgentId.
     * @return the value of level1AgentId.
	 * @see #setLevel1AgentId
     */
	@MetaData (size=10)
	public String getLevel1AgentId();
	
	/**
     * Set the value of level1AgentId.
	 * @param value the new value of level1AgentId.
	 * @see #getLevel1AgentId
     */
	public void setLevel1AgentId(String level1AgentId);
	
	/**
     * Get the value of level1AgtPro.
     * @return the value of level1AgtPro.
	 * @see #setLevel1AgtPro
     */
	@MetaData (size=3)
	public String getLevel1AgtPro();
	
	/**
     * Set the value of level1AgtPro.
	 * @param value the new value of level1AgtPro.
	 * @see #getLevel1AgtPro
     */
	public void setLevel1AgtPro(String level1AgtPro);
	
	/**
     * Get the value of flexCompSchemaType.
     * @return the value of flexCompSchemaType.
	 * @see #setFlexCompSchemaType
     */
	@MetaData (size=2)
	public String getFlexCompSchemaType();
	
	/**
     * Set the value of flexCompSchemaType.
	 * @param value the new value of flexCompSchemaType.
	 * @see #getFlexCompSchemaType
     */
	public void setFlexCompSchemaType(String flexCompSchemaType);
	
	/**
     * Get the value of flexCompSchemaId.
     * @return the value of flexCompSchemaId.
	 * @see #setFlexCompSchemaId
     */
	@MetaData (size=4)
	public String getFlexCompSchemaId();
	
	/**
     * Set the value of flexCompSchemaId.
	 * @param value the new value of flexCompSchemaId.
	 * @see #getFlexCompSchemaId
     */
	public void setFlexCompSchemaId(String flexCompSchemaId);
	
	
	
	
	
}
