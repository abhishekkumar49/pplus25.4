package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1280 */

/**
   Data transfer class that represents data in the AGT_STATE_TAX_EXEMPT table.
**/
@Alias("AGT_STATE_TAX_EXEMPT")
public class StateTaxExemptionsModelImpl 
	extends BaseBusinessObject
	implements StateTaxExemptionsModel
{
	private String companyCode;
	private String agentId;
	private String stateCode;
	private String stateExempt;
	private String overridePercent;
	private Date exemptionTerminationDate;

	/**
	   Creates a new StateTaxExemptionsModelImpl object.
	**/
	public StateTaxExemptionsModelImpl()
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
	   Creates a new CkptthldModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public StateTaxExemptionsModelImpl(StateTaxExemptionsModel model)
	{
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		stateCode = model.getStateCode();
		stateExempt = model.getStateExempt();
		overridePercent = model.getOverridePercent();
		exemptionTerminationDate = model.getExemptionTerminationDate();
	}
	
	@Override
	public void setCompanyCode(String value) {
		this.companyCode = value;
		
	}

	@Override
	public String getCompanyCode() {
		return this.companyCode;
	}

	@Override
	public void setAgentId(String value) {
		this.agentId = value;
		
	}

	@Override
	public String getAgentId() {
		return this.agentId;
	}

	/**
	 *  Sets a new value to the checkpointId property.
	 *	@param value New value for checkpointId property.
	 *  @see #getCheckpointId
	 */
	public void setStateCode(String value)
	{
		this.stateCode = value;
	}

	/**
	 *  Returns the current value of the checkpointId property.
    #renderdoc($columnData)
	 *	@return The value of the checkpointId property.
	 *  @see #setCheckpointId
	 */
	public String getStateCode()
	{
		return this.stateCode;
	}	
	
	/**
	 *  Sets a new value to the lastChgOperator property.
	 *	@param value New value for lastChgOperator property.
	 *  @see #getLastChgOperator
	 */
	public void setStateExempt(String value)
	{
		this.stateExempt = value;
	}

	/**
	 *  Returns the current value of the lastChgOperator property.
#renderdoc($columnData)
	 *	@return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	public String getStateExempt()
	{
		return this.stateExempt;
	}	
	
	/**
	 *  Sets a new value to the lastChangeDte property.
	 *	@param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setOverridePercent(String value)
	{
		this.overridePercent = value;
	}

	/**
	 *  Returns the current value of the lastChangeDte property.
#renderdoc($columnData)
	 *	@return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public String getOverridePercent()
	{
		return this.overridePercent;
	}
	
	/**
	 *  Sets a new value to the lastChangeDte property.
	 *	@param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setExemptionTerminationDate(Date value)
	{
		this.exemptionTerminationDate = value;
	}

	/**
	 *  Returns the current value of the lastChangeDte property.
#renderdoc($columnData)
	 *	@return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getExemptionTerminationDate()
	{
		return this.exemptionTerminationDate;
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
		buf.append("\nstateCode: ");
        buf.append(stateCode);
		buf.append("\nstateExempt: ");
        buf.append(stateExempt);
		buf.append("\noverridePercent: ");
        buf.append(overridePercent);
        buf.append("\nexemptionTerminationDate: ");
        buf.append(exemptionTerminationDate);
        return buf.toString();
    }

}
