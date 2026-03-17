package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1331 */

public interface AcrPayModel extends UserContextAware {

	/**
	 * Sets a new value to the companyCode property.
	 * 
	 * @param value
	 *            New value for companyCode property.
	 * @see #getCompanyCode
	 */
	public void setCompanyCode(String value);

	/**
	 * Returns the current value of the companyCode property.
	 * 
	 * @return The value of the companyCode property.
	 * @see #setCompanyCode
	 */
	@MetaData(size = 3)
	public String getCompanyCode();

	/**
	 * Sets a new value to the agentId property.
	 * 
	 * @param value
	 *            New value for agentId property.
	 * @see #getAgentId
	 */
	public void setAgentId(String value);

	/**
	 * Returns the current value of the agentId property.
	 * 
	 * @return The value of the agentId property.
	 * @see #setAgentId
	 */
	@MetaData(size = 10)
	public String getAgentId();

	/**
	 * Sets a new value to the agentProfile property.
	 * 
	 * @param value
	 *            New value for agentProfile property.
	 * @see #getAgentProfile
	 */
	public void setAgentProfile(String value);

	/**
	 * Returns the current value of the agentProfile property.
	 * 
	 * @return The value of the agentProfile property.
	 * @see #setAgentProfile
	 */
	@MetaData(size = 3)
	public String getAgentProfile();

	/**
	 * Sets a new value to the payAtAcrLevel property.
	 * 
	 * @param value
	 *            New value for payAtAcrLevel property.
	 * @see #getPayAtAcrLevel
	 */
	public void setPayAtAcrLevel(String value);

	/**
	 * Returns the current value of the payAtAcrLevel property.
	 * 
	 * @return The value of the payAtAcrLevel property.
	 * @see #setPayAtAcrLevel
	 */
	@MetaData(size = 1)
	public String getPayAtAcrLevel();

	/**
	 * Sets a new value to the PaymentMethod property.
	 * 
	 * @param value
	 *            New value for PaymentMethod property.
	 * @see #getPaymentMethod
	 */
	public void setPaymentMethod(String value);

	/**
	 * Returns the current value of the PaymentMethod property.
	 * 
	 * @return The value of the PaymentMethod property.
	 * @see #setPaymentMethod
	 */
	@MetaData(size = 1)
	public String getPaymentMethod();

}
