package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199, ENH1267, ENH0784/**
   Data transfer class that represents data in the Prodfa and Compfa table.
**/
@Alias("Prodfacompfa")
public class ProdfacompfaModelImpl
	extends BaseBusinessObject
	implements ProdfacompfaModel
{
	private String agentAccountId ;
	private String accountDescription;
	private String accountAbbrDescription;
	private String statusCode;
	private String companyCode;
	private String producerID;
	private String templateIndicator;
	private Double previousAccountBalance;
	private Double pendingAccountBalance;
	private Double currentAccountBalance;
	private Date lastProcessDate;
	private Date nextProcessDate;
	private String processFreqCode;
	private String distTableId;
	private String credtAgtAcctId;
	private String credtPyeeAgtId;
	
	/**
	   Creates a new ProdfacompfaModelImpl object.
	**/
	public ProdfacompfaModelImpl()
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
	   Creates a new ProdfacompfaModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public ProdfacompfaModelImpl(ProdfacompfaModel model)
	{
		 agentAccountId = model.getAgentAccountId();
		 accountDescription = model.getAccountDescription();
		 accountAbbrDescription = model.getAccountAbbrDescription();
		 statusCode = model.getStatusCode();
		 companyCode= model.getCompanyCode();
		 producerID = model.getProducerID();
		 templateIndicator = model.getTemplateIndicator();
		 previousAccountBalance = model.getPreviousAccountBalance();
		 pendingAccountBalance = model.getPendingAccountBalance();
		 currentAccountBalance = model.getCurrentAccountBalance();
		 lastProcessDate = model.getLastProcessDate();
		 nextProcessDate = model.getNextProcessDate();
		 processFreqCode = model.getProcessFreqCode();
		 distTableId = model.getDistTableId();
		 credtAgtAcctId = model.getCredtAgtAcctId();
		 credtPyeeAgtId=model.getCredtPyeeAgtId();
	}
	
	/**
	 *  Sets a new value to the agentAccountId property.
	 *  @param value New value for agentAccountId property.
	 *  @see #getAgentAccountId
	 */
	public void setAgentAccountId(String value)
	{
		this.agentAccountId = value ;
	}
	/**
	 *  Returns the current value of the agentAccountId property.
     *
     *
	 *  @return The value of the agentAccountId property.
	 *  @see #setAgentAccountId
	 */
	@MetaData (size=6)
	public String getAgentAccountId()
	{
		return this.agentAccountId ;
	}
	/**
	 *  Sets a new value to the accountDescription property.
	 *  @param value New value for accountDescription property.
	 *  @see #getAccountDescription
	 */
	public void setAccountDescription(String value)
	{
		this.accountDescription = value ;
	}
	/**
	 *  Returns the current value of the accountDescription property.
     *
     *
	 *  @return The value of the accountDescription property.
	 *  @see #setAccountDescription
	 */
	@MetaData (size=30)
	public String getAccountDescription()
	{
		return this.accountDescription ;
	}
	/**
	 *  Sets a new value to the accountAbbrDescription property.
	 *  @param value New value for accountAbbrDescription property.
	 *  @see #getAccountAbbrDescription
	 */
	public void setAccountAbbrDescription(String value)
	{
		this.accountAbbrDescription = value ;
	}
	/**
	 *  Returns the current value of the accountAbbrDescription property.
     *
     *
	 *  @return The value of the accountAbbrDescription property.
	 *  @see #setAccountAbbrDescription
	 */
@MetaData (size=6)
	public String getAccountAbbrDescription()
	{
		return this.accountAbbrDescription ;
	}
	/**
	 *  Sets a new value to the statusCode property.
	 *  @param value New value for statusCode property.
	 *  @see #getStatusCode
	 */
	public void setStatusCode(String value)
	{
		this.statusCode = value ;
	}
	/**
	 *  Returns the current value of the statusCode property.
     *
     *
	 *  @return The value of the statusCode property.
	 *  @see #setStatusCode
	 */
@MetaData (size=1)
	public String getStatusCode()
	{
		return this.statusCode ;
	}
	/**
	 *  Sets a new value to the companyCode property.
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		this.companyCode = value ;
	}
	/**
	 *  Returns the current value of the companyCode property.
     *
     *
	 *  @return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
@MetaData (size=3)
	public String getCompanyCode()
	{
		return this.companyCode ;
	}
	/**
	 *  Sets a new value to the ProducerID property.
	 *  @param value New value for ProducerID property.
	 *  @see #getProducerID
	 */
	public void setProducerID(String value)
	{
		this.producerID = value ;
	}
	/**
	 *  Returns the current value of the ProducerID property.
     *
     *
	 *  @return The value of the ProducerID property.
	 *  @see #setProducerID
	 */
@MetaData (size=15)
	public String getProducerID()
	{
		return this.producerID ;
	}
	
	/**
	 *  Sets a new value to the templateIndicator property.
	 *  @param value New value for templateIndicator property.
	 *  @see #getTemplateIndicator
	 */
	
	public void setTemplateIndicator(String value)
	{
		this.templateIndicator = value ;
	}
	/**
	 *  Returns the current value of the templateIndicator property.
     *
     *
	 *  @return The value of the templateIndicator property.
	 *  @see #setTemplateIndicator
	 */
	@MetaData (size=15)
	public String getTemplateIndicator()
	
	{
		return this.templateIndicator ;
	}
	/**
	 *  Returns the current value of the previousAccountBalance property.
     *
     *
	 *  @return The value of the previousAccountBalance property.
	 *  @see #getPreviousAccountBalance
	 */
	public void setpreviousAccountBalance(Double value)
	
	{
		this.previousAccountBalance = value ;
	}
	/**
	 *  Returns the current value of the previousAccountBalance property.
     *
     *
	 *  @return The value of the previousAccountBalance property.
	 *  @see #setPreviousAccountBalance
	 */
	@MetaData (size=15)
	public Double getPreviousAccountBalance()

	{
		return this.previousAccountBalance ;
	}
	/**
	 *  Returns the current value of the pendingAccountBalance property.
     *
     *
	 *  @return The value of the pendingAccountBalance property.
	 *  @see #getPendingAccountBalance
	 */
	public void setPendingAccountBalance(Double value)
	{
		this.pendingAccountBalance = value ;
	}
	/**
	 *  Returns the current value of the pendingAccountBalance property.
     *
     *
	 *  @return The value of the pendingAccountBalance property.
	 *  @see #setPendingAccountBalance
	 */
@MetaData (size=15)
	public Double getPendingAccountBalance()
	{
		return this.pendingAccountBalance ;
	}
/**
 *  Returns the current value of the currentAccountBalance property.
 *
 *
 *  @return The value of the currentAccountBalance property.
 *  @see #getCurrentAccountBalance
 */
	public void setCurrentAccountBalance(Double value)
	{
		this.currentAccountBalance =  value;
	}
	/**
	 *  Returns the current value of the currentAccountBalance property.
     *
     *
	 *  @return The value of the currentAccountBalance property.
	 *  @see #setCurrentAccountBalance
	 */
@MetaData (size=15)
	public Double getCurrentAccountBalance()
	{
		return this.currentAccountBalance ;
	}

	/**
	 *  Sets a new value to the lastProcessDate property.
	 *	@param value New value for lastProcessDate property.
	 *  @see #getLastProcessDate
	 */
	public void setLastProcessDate(Date value)
	{
		this.lastProcessDate = value;
	}

	/**
	 *  Returns the current value of the lastProcessDate property.
	#renderdoc($columnData)
	 *	@return The value of the lastProcessDate property.
	 *  @see #setLastProcessDate
	 */
	public Date getLastProcessDate()
	{
		return this.lastProcessDate;
	}
	
	/**
	 *  Sets a new value to the nextProcessDate property.
	 *	@param value New value for nextProcessDate property.
	 *  @see #getNextProcessDate
	 */
	public void setNextProcessDate(Date value)
	{
		this.nextProcessDate = value;
	}

	/**
	 *  Returns the current value of the nextProcessDate property.
	#renderdoc($columnData)
	 *	@return The value of the nextProcessDate property.
	 *  @see #setNextProcessDate
	 */
	public Date getNextProcessDate()
	{
		return this.nextProcessDate;
	}	
	
	/**
	 *  Sets a new value to the processFreqCode property.
	 *	@param value New value for processFreqCode property.
	 *  @see #getProcessFreqCode
	 */
	public void setProcessFreqCode(String value)
	{
		this.processFreqCode = value;
	}

	/**
	 *  Returns the current value of the processFreqCode property.
#renderdoc($columnData)
	 *	@return The value of the processFreqCode property.
	 *  @see #setProcessFreqCode
	 */
	public String getProcessFreqCode()
	{
		return this.processFreqCode;
	}	
	
	/**
	 *  Sets a new value to the acctBalCurr property.
	 *	@param value New value for acctBalCurr property.
	 *  @see #getAcctBalCurr
	 */
	
	/**
	 *  Sets a new value to the distTableId property.
	 *	@param value New value for distTableId property.
	 *  @see #getDistTableId
	 */
	public void setDistTableId(String value)
	{
		this.distTableId = value;
	}

	/**
	 *  Returns the current value of the distTableId property.
#renderdoc(pcolumnName: DIST_TABLE_ID columnType: CHAR precision: 3 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: distTableId modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distTableId property.
	 *  @see #setDistTableId
	 */
	public String getDistTableId()
	{
		return this.distTableId;
	}	
	
	
	/**
	 *  Returns the current value of the credtAgtAcctId property.
#renderdoc(pcolumnName: CREDT_AGT_ACCT_ID columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: credtAgtAcctId modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the credtAgtAcctId property.
	 *  @see #setCredtAgtAcctId
	 */
	public String getCredtAgtAcctId()
	{
		return this.credtAgtAcctId;
	}	
	
	/**
	 *  Sets a new value to the credtAgtAcctId property.
	 *	@param value New value for credtAgtAcctId property.
	 *  @see #getCredtAgtAcctId
	 */
	public void setCredtAgtAcctId(String value)
	{
		this.credtAgtAcctId = value;
	}

	/**
	 *  Returns the current value of the credtPyeeAgtId property.
#renderdoc(pcolumnName: CREDT_PYEE_AGT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: credtPyeeAgtId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the credtPyeeAgtId property.
	 *  @see #setCredtPyeeAgtId
	 */
	public String getCredtPyeeAgtId()
	{
		return this.credtPyeeAgtId;
	}	
	
	/**
	 *  Sets a new value to the credtPyeeAgtId property.
	 *	@param value New value for credtPyeeAgtId property.
	 *  @see #getCredtPyeeAgtId
	 */
	public void setCredtPyeeAgtId(String value)
	{
		this.credtPyeeAgtId = value;
	}

}

