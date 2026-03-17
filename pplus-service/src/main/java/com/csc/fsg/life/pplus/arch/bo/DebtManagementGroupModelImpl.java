package com.csc.fsg.life.pplus.arch.bo;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1148 */

@Alias("DEBT_MGMT_GROUP")
public class DebtManagementGroupModelImpl extends BaseBusinessObject implements DebtManagementGroupModel {

	private String companyCode;
	private String debtManagementGroup;
	private String debtManagementGroupName;
	

	/**
	 * Creates a new DebtManagementGroupModelImpl object.
	 **/
	public DebtManagementGroupModelImpl() {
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
	 * Creates a new DebtManagementGroupModelImpl object as a clone of the specified model.
	 * @param model
	 *            the model object to copy.
	 **/
	public DebtManagementGroupModelImpl(DebtManagementGroupModel model) {
		companyCode = model.getCompanyCode();
		debtManagementGroup = model.getDebtManagementGroup();
		debtManagementGroupName = model.getDebtManagementGroupName();
		
	}
	
	/**
	 *  Sets a new value to the companyCode property.
	 *	@param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		this.companyCode = value;
	}

	/**
	 *  Returns the current value of the companyCode property.
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}

	/**
	 * Sets a new value to the debtManagementGroup property.
	 * @param value
	 *            New value for debtManagementGroup property.
	 * @see #getDebtManagementGroup
	 */
	public void setDebtManagementGroup(String value) {
		this.debtManagementGroup = value;
	}

	/**
	 * Returns the current value of the debtManagementGroup property.
	 * @return The value of the debtManagementGroup property.
	 * @see #setDebtManagementGroup
	 */
	public String getDebtManagementGroup() {
		return this.debtManagementGroup;
	}
	
	/**
	 * Sets a new value to the debtManagementGroupName property.
	 * @param value
	 *            New value for debtManagementGroupName property.
	 * @see #getDebtManagementGroupName
	 */
	public void setDebtManagementGroupName(String value) {
		this.debtManagementGroupName = value;
	}

	/**
	 * Returns the current value of the debtManagementGroupName property.
	 * @return The value of the debtManagementGroupName property.
	 * @see #setDebtManagementGroupName
	 */
	public String getDebtManagementGroupName() {
		return this.debtManagementGroupName;
	}
	
	

	/**
	 * Dumps model class to a string.
	 **/
	public String toString() {
		StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
		buf.append(companyCode);
		buf.append("\ndebtManagementGroup: ");
		buf.append(debtManagementGroup);
		buf.append("\ndebtManagementGroupName: ");
		buf.append(debtManagementGroupName);
		return buf.toString();
	}

}
