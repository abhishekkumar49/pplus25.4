package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1148 */

/**
   Data transfer interface that represents data in the DEBT_MGMT_GROUP table.
 **/
public interface DebtManagementGroupModel 
extends UserContextAware{
	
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
	 *  Sets a new value to the DebtManagementGroup property.  
	 *  @param value New value for DebtManagementGroup property.
	 *  @see #getDebtManagementGroup
	 */
	public void setDebtManagementGroup(String value);

	/**
	 *  Returns the current value of the DebtManagementGroup property.
	 *  @return The value of the DebtManagementGroup property.
	 *  @see #setDebtManagementGroup
	 */
	@MetaData (size=4)	
	public String getDebtManagementGroup();
	
	/**
	 *  Sets a new value to the DebtManagementGroupName property.  
	 *  @param value New value for DebtManagementGroupName property.
	 *  @see #getDebtManagementGroup
	 */
	public void setDebtManagementGroupName(String value);

	/**
	 *  Returns the current value of the DebtManagementGroupName property.
	 *  @return The value of the DebtManagementGroupName property.
	 *  @see #setDebtManagementGroupName
	 */
	@MetaData (size=105)	
	public String getDebtManagementGroupName();
}
