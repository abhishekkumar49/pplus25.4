package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1267 */

/**
   Data transfer interface that represents data in the PCRS3 table.
**/
public interface Pcrs3Model 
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
	 *  Sets a new value to the policyNumber property.  
	 *  @param value New value for policyNumber property.
	 *  @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value);
	
	/**
	 *  Returns the current value of the policyNumber property.
	 *  @return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	@MetaData (size=15)	
	public String getPolicyNumber();
	
	/**
	 *  Sets a new value to the servAgentId property.  
	 *  @param value New value for servAgentId property.
	 *  @see #getServAgentId
	 */
	public void setServAgentId(String value);
	
	/**
	 *  Returns the current value of the servAgentId property.
	 *  @return The value of the servAgentId property.
	 *  @see #setServAgentId
	 */
	@MetaData (size=10)	
	public String getServAgentId();
	
	/**
	 *  Sets a new value to the servAgentProfile property.  
	 *  @param value New value for servAgentProfile property.
	 *  @see #getServAgentProfile
	 */
	public void setServAgentProfile(String value);
	
	/**
	 *  Returns the current value of the servAgentProfile property.
	 *  @return The value of the servAgentProfile property.
	 *  @see #setServAgentProfile
	 */
	@MetaData (size=3)	
	public String getServAgentProfile();

}
