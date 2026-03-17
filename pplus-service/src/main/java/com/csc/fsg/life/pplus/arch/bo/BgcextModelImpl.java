package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1247, T0199 */

/**
   Data transfer class that represents data in the BGCEXT table.
**/
@Alias("BGCEXT")
public class BgcextModelImpl 
	extends BaseBusinessObject
	implements BgcextModel
{

	private String companyCode;
	private String agentId;
	private String mstrCompanyCode;
	private String mstrAgentId;
	private String requestType;
	private Timestamp timeStamp;
	private Integer identityNumber;

	/**
	   Creates a new BgcextModelImpl object.
	**/
	public BgcextModelImpl()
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

		// Initialize all fields to their default values from AVM.
	}

	/**
	   Creates a new BgcextModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public BgcextModelImpl(BgcextModel model)
	{
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		mstrCompanyCode = model.getMstrCompanyCode();
		mstrAgentId = model.getMstrAgentId();
		requestType = model.getRequestType();
		timeStamp = model.getTimeStamp();
		identityNumber = model.getIdentityNumber();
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
		#renderdoc($columnData)
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}	
	
	/**
	 *  Sets a new value to the agentId property.
	 *	@param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value)
	{
		this.agentId = value;
	}

	/**
	 *  Returns the current value of the agentId property.
		#renderdoc($columnData)
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId()
	{
		return this.agentId;
	}	
	
	/**
	 *  Sets a new value to the mstrCompanyCode property.
	 *	@param value New value for mstrCompanyCode property.
	 *  @see #getMstrCompanyCode
	 */
	public void setMstrCompanyCode(String value)
	{
		this.mstrCompanyCode = value;
	}

	/**
	 *  Returns the current value of the mstrCompanyCode property.
		#renderdoc($columnData)
	 *	@return The value of the mstrCompanyCode property.
	 *  @see #setMstrCompanyCode
	 */
	public String getMstrCompanyCode()
	{
		return this.mstrCompanyCode;
	}	
	
	/**
	 *  Sets a new value to the mstrAgentId property.
	 *	@param value New value for mstrAgentId property.
	 *  @see #getMstrAgentId
	 */
	public void setMstrAgentId(String value)
	{
		this.mstrAgentId = value;
	}

	/**
	 *  Returns the current value of the mstrAgentId property.
		#renderdoc($columnData)
	 *	@return The value of the mstrAgentId property.
	 *  @see #setMstrAgentId
	 */
	public String getMstrAgentId()
	{
		return this.mstrAgentId;
	}	
	
	/**
	 *  Sets a new value to the requestType property.
	 *	@param value New value for requestType property.
	 *  @see #getRequestType
	 */
	public void setRequestType(String value)
	{
		this.requestType = value;
	}

	/**
	 *  Returns the current value of the requestType property.
		#renderdoc($columnData)
	 *	@return The value of the requestType property.
	 *  @see #setRequestType
	 */
	public String getRequestType()
	{
		return this.requestType;
	}	
	
	/**
	 *  Sets a new value to the timeStamp property.
	 *	@param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value)
	{
		this.timeStamp = value;
	}

	/**
	 *  Returns the current value of the timeStamp property.
		#renderdoc($columnData)
	 *	@return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	public Timestamp getTimeStamp()
	{
		return this.timeStamp;
	}	
	
	/**
	 *  Sets a new value to the identityNumber property.
	 *	@param value New value for identityNumber property.
	 *  @see #getIdentityNumber
	 */
	public void setIdentityNumber(Integer value)
	{
		this.identityNumber = value;
	}

	/**
	 *  Returns the current value of the identityNumber property.
		#renderdoc($columnData)
	 *	@return The value of the identityNumber property.
	 *  @see #setIdentityNumber
	 */
	public Integer getIdentityNumber()
	{
		return this.identityNumber;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\nmstrCompanyCode: ");
        buf.append(mstrCompanyCode);
		buf.append("\nmstrAgentId: ");
        buf.append(mstrAgentId);
		buf.append("\nrequestType: ");
        buf.append(requestType);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
		buf.append("\nidentityNumber: ");
        buf.append(identityNumber);
        return buf.toString();
    }
}
