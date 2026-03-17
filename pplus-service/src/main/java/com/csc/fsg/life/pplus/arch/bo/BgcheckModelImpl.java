package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1247, T0199 */

@Alias("BGCHECK")
public class BgcheckModelImpl 
		extends BaseBusinessObject
		implements BgcheckModel{

	private String companyCode;
	private String agentId;
	private String mstrCompanyCode;
	private String mstrAgentId;
	private String requestType;
	private String requestStatus;
	private Date submitDate;
	private Date completionDate;
	private String results;
	private String vendor;
	private String lastChgOperator;
	private Date lastChgDte;
	private String templateInd;
	private String templateId;
	private Timestamp timeStamp;
	private String identityNumber;
	
	/**
	   Creates a new BgcheckModelImpl object.
	**/
	public BgcheckModelImpl()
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
	   Creates a new BgcheckModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public BgcheckModelImpl(BgcheckModel model)
	{
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		mstrCompanyCode = model.getMstrCompanyCode();
		mstrAgentId = model.getMstrAgentId();
		requestType = model.getRequestType();
		requestStatus = model.getRequestStatus();
		submitDate = model.getSubmitDate();
		completionDate = model.getCompletionDate();
		results = model.getResults();
		vendor = model.getVendor();
		lastChgOperator = model.getLastChgOperator();
		lastChgDte = model.getLastChgDte();
		templateInd = model.getTemplateInd();
		templateId = model.getTemplateId();
		timeStamp = model.getTimeStamp();
		identityNumber = model.getIdentityNumber();
	}
	
	/**
     * Get the value of mstrCompanyCode.
     * @return the value of mstrCompanyCode.
	 * @see #setMstrCompanyCode
     */
    public String getMstrCompanyCode(){
    	return this.mstrCompanyCode;
    }
    	
    /**
     * Set the value of mstrCompanyCode.
	 * @param value the new value of mstrCompanyCode.
	 * @see #getMstrCompanyCode
     */
    public void setMstrCompanyCode(String value){
    	this.mstrCompanyCode = value;
    }
    
    /**
     * Get the value of mstrAgentId.
     * @return the value of mstrAgentId.
	 * @see #setMstrAgentId
     */
    public String getMstrAgentId(){
    	return this.mstrAgentId;
    }
    	
    /**
     * Set the value of mstrAgentId.
	 * @param value the new value of mstrAgentId.
	 * @see #getMstrAgentId
     */
    public void setMstrAgentId(String value){
    	this.mstrAgentId = value;
    }
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    public String getCompanyCode(){
    	return this.companyCode;
    }
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value){
    	this.companyCode = value;
    }
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    public String getAgentId(){
    	return this.agentId;
    }
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @see #getAgentId
     */
    public void setAgentId(String value){
    	this.agentId = value;
    }
    
    /**
     * Get the value of requestType.
     * @return the value of requestType.
	 * @see #setRequestType
     */
    public String getRequestType(){
    	return this.requestType;
    }
    	
    /**
     * Set the value of requestType.
	 * @param value the new value of requestType.
	 * @see #getRequestType
     */
    public void setRequestType(String value){
    	this.requestType = value;
    }
    
    /**
     * Get the value of requestStatus.
     * @return the value of requestStatus.
	 * @see #setRequestStatus
     */
    public String getRequestStatus(){
    	return this.requestStatus;
    }
    	
    /**
     * Set the value of requestStatus.
	 * @param value the new value of requestStatus.
	 * @see #getRequestStatus
     */
    public void setRequestStatus(String value){
    	this.requestStatus = value;
    }
    
    /**
     * Get the value of submitDate.
     * @return the value of submitDate.
	 * @see #setSubmitDate
     */
    public Date getSubmitDate(){
    	return this.submitDate;
    }
    	
    /**
     * Set the value of submitDate.
	 * @param value the new value of submitDate.
	 * @see #getSubmitDate
     */
    public void setSubmitDate(Date value){
    	this.submitDate = value;
    }
    
    /**
     * Get the value of completionDate.
     * @return the value of completionDate.
	 * @see #setCompletionDate
     */
    public Date getCompletionDate(){
    	return this.completionDate;
    }
    	
    /**
     * Set the value of completionDate.
	 * @param value the new value of completionDate.
	 * @see #getCompletionDate
     */
    public void setCompletionDate(Date value){
    	this.completionDate = value;
    }
    
    /**
     * Get the value of results.
     * @return the value of results.
	 * @see #setResults
     */
    public String getResults(){
    	return this.results;
    }
    	
    /**
     * Set the value of results.
	 * @param value the new value of results.
	 * @see #getResults
     */
    public void setResults(String value){
    	this.results = value;
    }
    
    /**
     * Get the value of vendor.
     * @return the value of vendor.
	 * @see #setVendor
     */
    public String getVendor(){
    	return this.vendor;
    }
    	
    /**
     * Set the value of vendor.
	 * @param value the new value of vendor.
	 * @see #getVendor
     */
    public void setVendor(String value){
    	this.vendor = value;
    }
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    public Timestamp getTimeStamp(){
    	return this.timeStamp;
    }
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(Timestamp value){
    	this.timeStamp  = value;
    }
    
    /**
     * Get the value of lastChgOperator.
     * @return the value of lastChgOperator.
	 * @see #setLastChgOperator
     */
    public String getLastChgOperator(){
    	return this.lastChgOperator;
    }
    	
    /**
     * Set the value of lastChgOperator.
	 * @param value the new value of lastChgOperator.
	 * @see #getLastChgOperator
     */
    public void setLastChgOperator(String value){
    	this.lastChgOperator = value;
    }
    
    /**
     * Get the value of lastChgDte.
     * @return the value of lastChgDte.
	 * @see #setLastChgDte
     */
    public Date getLastChgDte(){
    	return this.lastChgDte;
    }
    	
    /**
     * Set the value of lastChgDte.
	 * @param value the new value of lastChgDte.
	 * @see #getLastChgDte
     */
    public void setLastChgDte(Date value){
    	this.lastChgDte = value;
    }
    
    /**
     * Get the value of templateInd.
     * @return the value of templateInd.
	 * @see #setTemplateInd
     */
    public String getTemplateInd(){
    	return this.templateInd;
    }
    	
    /**
     * Set the value of templateInd.
	 * @param value the new value of templateInd.
	 * @see #getTemplateInd
     */
    public void setTemplateInd(String value){
    	this.templateInd = value;
    }
    
    /**
     * Get the value of templateId.
     * @return the value of templateId.
	 * @see #setTemplateId
     */
    public String getTemplateId(){
    	return this.templateId;
    }
    	
    /**
     * Set the value of templateId.
	 * @param value the new value of templateId.
	 * @see #getTemplateId
     */
    public void setTemplateId(String value){
    	this.templateId = value;
    }
    
    /**
     * Get the value of identityNumber.
     * @return the value of identityNumber.
	 * @see #setIdentityNumber
     */
    public String getIdentityNumber(){
    	return this.identityNumber;
    }
    	
    /**
     * Set the value of identityNumber.
	 * @param value the new value of identityNumber.
	 * @see #getIdentityNumber
     */
    public void setIdentityNumber(String value){
    	this.identityNumber = value;
    }
    
    /**
	   Dumps model class to a string.
     **/
    public String toString()
    {
     StringBuffer buf = new StringBuffer();
     	buf.append("\nmstrCompanyCode: ");
     buf.append(mstrCompanyCode);
		buf.append("\nmstrAgentId: ");
     buf.append(mstrAgentId);
		buf.append("\ncompanyCode: ");
     buf.append(companyCode);
		buf.append("\nagentId: ");
     buf.append(agentId);
		buf.append("\nrequestType: ");
     buf.append(requestType);
		buf.append("\nrequestStatus: ");
     buf.append(requestStatus);
		buf.append("\nsubmitDate: ");
     buf.append(submitDate);
		buf.append("\ncompletionDate: ");
     buf.append(completionDate);
     	buf.append("\nresults: ");
     buf.append(results);
     	buf.append("\nvendor: ");
     buf.append(vendor);
     	buf.append("\ntimeStamp: ");
     buf.append(timeStamp);
     	buf.append("\nlastChgOperator: ");
     buf.append(lastChgOperator);
     	buf.append("\nlastChgDte: ");
     buf.append(lastChgDte);
     	buf.append("\ntemplateInd: ");
     buf.append(templateInd);
     	buf.append("\ntemplateId: ");
     buf.append(templateId);
     	buf.append("\nidentityNumber: ");
     buf.append(identityNumber);
     return buf.toString();
    }
    
}
