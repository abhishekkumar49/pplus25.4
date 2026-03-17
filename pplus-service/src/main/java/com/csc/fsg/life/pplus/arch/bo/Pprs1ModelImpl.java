package com.csc.fsg.life.pplus.arch.bo;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1146B, T0199 */

/**
	Data transfer class that represents data in the PPRS1 table.
**/
@Alias("PPRS1")
public class Pprs1ModelImpl extends BaseBusinessObject implements Pprs1Model {

	private String companyCode;
	private String policyNumber;
	private String producerGrpCode;
	private String level1AgentId;
	private String level1AgtPro;
	private String flexCompSchemaType;
	private String flexCompSchemaId;
	
	/**
	   Creates a new Pprs1ModelImpl object.
	**/
	public Pprs1ModelImpl() {
		
	}
	
	/**
	   Creates this object and initializes all fields
	   and sub-objects with default values.   In addition, initializes 
	   the user context.
	   @param userContext the user context.
	   @throws BusinessObjectException If there is an initialization problem.
	**/
	public void init(UserContext userContext) 
			throws BusinessObjectException{
		if (isInitialized())
			return;
  	
		setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}
	
	
	
	/**
	   Creates a new Pprs1ModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Pprs1ModelImpl(Pprs1Model model) {
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		producerGrpCode = model.getProducerGrpCode();
		level1AgentId = model.getLevel1AgentId();
		level1AgtPro = model.getLevel1AgtPro();
		flexCompSchemaType = model.getFlexCompSchemaType();
		flexCompSchemaId = model.getFlexCompSchemaId();
	}

	/**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
	public String getCompanyCode() {
		return companyCode;
	}
	
	/**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @see #getCompanyCode
     */
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	
	/**
     * Get the value of policyNumber.
     * @return the value of policyNumber.
	 * @see #setPolicyNumber
     */
	public String getPolicyNumber() {
		return policyNumber;
	}
	
	/**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @see #getPolicyNumber
     */
	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}
	
	/**
     * Get the value of producerGrpCode.
     * @return the value of producerGrpCode.
	 * @see #setProducerGrpCode
     */
	public String getProducerGrpCode() {
		return producerGrpCode;
	}
	
	/**
     * Set the value of producerGrpCode.
	 * @param value the new value of producerGrpCode.
	 * @see #getProducerGrpCode
     */
	public void setProducerGrpCode(String producerGrpCode) {
		this.producerGrpCode = producerGrpCode;
	}

	/**
     * Get the value of level1AgentId.
     * @return the value of level1AgentId.
	 * @see #setLevel1AgentId
     */
	public String getLevel1AgentId() {
		return level1AgentId;
	}

	/**
     * Set the value of level1AgentId.
	 * @param value the new value of level1AgentId.
	 * @see #getLevel1AgentId
     */
	public void setLevel1AgentId(String level1AgentId) {
		this.level1AgentId = level1AgentId;
	}

	/**
     * Get the value of level1AgtPro.
     * @return the value of level1AgtPro.
	 * @see #setLevel1AgtPro
     */
	public String getLevel1AgtPro() {
		return level1AgtPro;
	}

	/**
     * Set the value of level1AgtPro.
	 * @param value the new value of level1AgtPro.
	 * @see #getLevel1AgtPro
     */
	public void setLevel1AgtPro(String level1AgtPro) {
		this.level1AgtPro = level1AgtPro;
	}

	/**
     * Get the value of flexCompSchemaType.
     * @return the value of flexCompSchemaType.
	 * @see #setFlexCompSchemaType
     */
	public String getFlexCompSchemaType() {
		return flexCompSchemaType;
	}

	/**
     * Set the value of flexCompSchemaType.
	 * @param value the new value of flexCompSchemaType.
	 * @see #getFlexCompSchemaType
     */
	public void setFlexCompSchemaType(String flexCompSchemaType) {
		this.flexCompSchemaType = flexCompSchemaType;
	}

	/**
     * Get the value of flexCompSchemaId.
     * @return the value of flexCompSchemaId.
	 * @see #setFlexCompSchemaId
     */
	public String getFlexCompSchemaId() {
		return flexCompSchemaId;
	}

	/**
     * Set the value of flexCompSchemaId.
	 * @param value the new value of flexCompSchemaId.
	 * @see #getFlexCompSchemaId
     */
	public void setFlexCompSchemaId(String flexCompSchemaId) {
		this.flexCompSchemaId = flexCompSchemaId;
	}
	
	/**
	   Dumps model class to a string.
	 **/
	public String toString() {
		StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
		buf.append(companyCode);
		buf.append("\npolicyNumber: ");
		buf.append(policyNumber);
		buf.append("\nproducerGrpCode: ");
		buf.append(producerGrpCode);
		buf.append("\nlevel1AgentId: ");
		buf.append(level1AgentId);
		buf.append("\nlevel1AgtPro: ");
		buf.append(level1AgtPro);
		buf.append("\nflexCompSchemaType: ");
		buf.append(flexCompSchemaType);
		buf.append("\nflexCompSchemaId: ");
		buf.append(flexCompSchemaId);
		return buf.toString();
	}
	
}
