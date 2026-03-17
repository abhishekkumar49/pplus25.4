package com.csc.fsg.life.pplus.arch.bo;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1267 */

/**
   Data transfer class that represents data in the PCRS3 table.
**/
@Alias("PCRS3")
public class Pcrs3ModelImpl extends BaseBusinessObject implements Pcrs3Model {

	private String companyCode;
	private String policyNumber;
	private String servAgentId;
	private String servAgentProfile;

	/**
	   Creates a new Pcrs3ModelImpl object.
	**/
	public Pcrs3ModelImpl()
	{
	}

	/**
	   Creates this object and initializes all fields
	   and sub-objects with default values.   In addition, initializes 
	   the user context.
	   @param userContext the user context.
	   @throws BusinessObjectException If there is an initialization problem.
	**/
    public void init(UserContext userContext) 
        throws BusinessObjectException
    {
        if (isInitialized())
        	return;
        	
        setUserContext(userContext);
	}

	/**
	   Creates a new Pcrs3ModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Pcrs3ModelImpl(Pcrs3Model model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		servAgentId = model.getServAgentId();
		servAgentProfile = model.getServAgentProfile();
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
	 *  Sets a new value to the policyNumber property.
	 *	@param value New value for policyNumber property.
	 *  @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value)
	{
		this.policyNumber = value;
	}

	/**
	 *  Returns the current value of the policyNumber property.
	 *	@return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	public String getPolicyNumber()
	{
		return this.policyNumber;
	}	
	
	/**
	 *  Sets a new value to the servAgentId property.  
	 *  @param value New value for servAgentId property.
	 *  @see #getServAgentId
	 */
	public void setServAgentId(String value)
	{
		this.servAgentId = value;
	}
	
	/**
	 *  Returns the current value of the servAgentId property.
	 *  @return The value of the servAgentId property.
	 *  @see #setServAgentId
	 */
	public String getServAgentId()
	{
		return this.servAgentId;
	}
	
	/**
	 *  Sets a new value to the servAgentProfile property.  
	 *  @param value New value for servAgentProfile property.
	 *  @see #getServAgentProfile
	 */
	public void setServAgentProfile(String value)
	{
		this.servAgentProfile = value;
	}
	
	/**
	 *  Returns the current value of the servAgentProfile property.
	 *  @return The value of the servAgentProfile property.
	 *  @see #setServAgentProfile
	 */
	public String getServAgentProfile()
	{
		return this.servAgentProfile;
	}
	
	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\npolicyNumber: ");
        buf.append(policyNumber);
        buf.append("\nservAgentId: ");
        buf.append(servAgentId);
        buf.append("\nservAgentProfile: ");
        buf.append(servAgentProfile);
        return buf.toString();
    }
}
