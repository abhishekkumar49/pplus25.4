package com.csc.fsg.life.pplus.arch.bo;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1331 */
/**
 * Data transfer class that represents data in the ACRPAY table.
 **/
@Alias("ACRPAY")
public class AcrPayModelImpl extends BaseBusinessObject implements AcrPayModel {

	private String companyCode;
	private String agentId;
	private String agentProfile;
	private String payAtAcrLevel;
	private String paymentMethod;

	/**
	 * Creates a new AcrPayModelImpl object.
	 **/
	public AcrPayModelImpl() {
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
	public void init(UserContext userContext) throws BusinessObjectException {
		if (isInitialized())
			return;

		setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	 * Creates a new AcrModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *            the model object to copy.
	 **/
	public AcrPayModelImpl(AcrPayModel model) {
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		payAtAcrLevel = model.getPayAtAcrLevel();
		paymentMethod = model.getPaymentMethod();
	}

	/**
	 * Sets a new value to the companyCode property.
	 * 
	 * @param value
	 *            New value for companyCode property.
	 * @see #getCompanyCode
	 */
	public void setCompanyCode(String value) {
		this.companyCode = value;
	}

	/**
	 * Returns the current value of the companyCode property.
	 * #renderdoc(pcolumnName: COMPANY_CODE columnType: CHAR precision: 3 scale:
	 * 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
	 * modelColumnName: companyCode modelColumnType: String modelColumnSize: 3
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the companyCode property.
	 * @see #setCompanyCode
	 */
	public String getCompanyCode() {
		return this.companyCode;
	}

	/**
	 * Sets a new value to the agentId property.
	 * 
	 * @param value
	 *            New value for agentId property.
	 * @see #getAgentId
	 */
	public void setAgentId(String value) {
		this.agentId = value;
	}

	/**
	 * Returns the current value of the agentId property.
	 * #renderdoc(pcolumnName: AGENT_ID columnType: CHAR precision: 10 scale: 0
	 * isPrimaryKey: true isNullable: false isAutoIncremented: false
	 * modelColumnName: agentId modelColumnType: String modelColumnSize: 10
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the agentId property.
	 * @see #setAgentId
	 */
	public String getAgentId() {
		return this.agentId;
	}

	/**
	 * Sets a new value to the agentProfile property.
	 * 
	 * @param value
	 *            New value for agentProfile property.
	 * @see #getAgentProfile
	 */
	public void setAgentProfile(String value) {
		this.agentProfile = value;
	}

	/**
	 * Returns the current value of the agentProfile property.
	 * #renderdoc(pcolumnName: AGENT_PROFILE columnType: CHAR precision: 3
	 * scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
	 * modelColumnName: agentProfile modelColumnType: String modelColumnSize: 3
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the agentProfile property.
	 * @see #setAgentProfile
	 */
	public String getAgentProfile() {
		return this.agentProfile;
	}

	public void setPayAtAcrLevel(String value) {
		this.payAtAcrLevel = value;
	}

	public String getPayAtAcrLevel() {
		return this.payAtAcrLevel;
	}

	/**
	 * Sets a new value to the paymentMethod property.
	 * 
	 * @param value
	 *            New value for paymentMethod property.
	 * @see #getPaymentMethod
	 */
	public void setPaymentMethod(String value) {
		this.paymentMethod = value;
	}

	/**
	 * Returns the current value of the paymentMethod property.
	 * #renderdoc(pcolumnName: PAYMENT_METHOD columnType: CHAR precision: 1
	 * scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: paymentMethod modelColumnType: String modelColumnSize: 1
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the paymentMethod property.
	 * @see #setPaymentMethod
	 */
	public String getPaymentMethod() {
		return this.paymentMethod;
	}

	/**
	 * Dumps model class to a string.
	 **/
	public String toString() {
		StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
		buf.append(companyCode);
		buf.append("\nagentId: ");
		buf.append(agentId);
		buf.append("\nagentProfile: ");
		buf.append(agentProfile);
		buf.append("\npayAtAcrLevel: ");
		buf.append(payAtAcrLevel);
		buf.append("\npaymentMethod: ");
		buf.append(paymentMethod);
		return buf.toString();
	}
}
