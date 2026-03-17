package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1247 */
/**
   Data transfer interface that represents data in the BGCHECK table.
**/
public interface BgcheckModel extends UserContextAware {

	/**
     * Get the value of mstrCompanyCode.
     * @return the value of mstrCompanyCode.
	 * @see #setMstrCompanyCode
     */
	@MetaData (size=3)
    public String getMstrCompanyCode();
    	
    /**
     * Set the value of mstrCompanyCode.
	 * @param value the new value of mstrCompanyCode.
	 * @see #getMstrCompanyCode
     */
    public void setMstrCompanyCode(String value);
    
    /**
     * Get the value of mstrAgentId.
     * @return the value of mstrAgentId.
	 * @see #setMstrAgentId
     */
    @MetaData (size=10)
    public String getMstrAgentId();
    	
    /**
     * Set the value of mstrAgentId.
	 * @param value the new value of mstrAgentId.
	 * @see #getMstrAgentId
     */
    public void setMstrAgentId(String value);
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value);
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @see #getAgentId
     */
    public void setAgentId(String value);
    
    /**
     * Get the value of requestType.
     * @return the value of requestType.
	 * @see #setRequestType
     */
    @MetaData (size=1, avref="RequestType")
    public String getRequestType();
    	
    /**
     * Set the value of requestType.
	 * @param value the new value of requestType.
	 * @see #getRequestType
     */
    public void setRequestType(String value);
    
    /**
     * Get the value of requestStatus.
     * @return the value of requestStatus.
	 * @see #setRequestStatus
     */
    @MetaData (size=1, avref="RequestStatus")
    public String getRequestStatus();
    	
    /**
     * Set the value of requestStatus.
	 * @param value the new value of requestStatus.
	 * @see #getRequestStatus
     */
    public void setRequestStatus(String value);
    
    /**
     * Get the value of submitDate.
     * @return the value of submitDate.
	 * @see #setSubmitDate
     */
    @MetaData (size=10)
    public Date getSubmitDate();
    	
    /**
     * Set the value of submitDate.
	 * @param value the new value of submitDate.
	 * @see #getSubmitDate
     */
    public void setSubmitDate(Date value);
    
    /**
     * Get the value of completionDate.
     * @return the value of completionDate.
	 * @see #setCompletionDate
     */
    @MetaData (size=10)
    public Date getCompletionDate();
    	
    /**
     * Set the value of completionDate.
	 * @param value the new value of completionDate.
	 * @see #getCompletionDate
     */
    public void setCompletionDate(Date value);
    
    /**
     * Get the value of results.
     * @return the value of results.
	 * @see #setResults
     */
    @MetaData (size=1, avref="Results")
    public String getResults();
    	
    /**
     * Set the value of results.
	 * @param value the new value of results.
	 * @see #getResults
     */
    public void setResults(String value);
    
    /**
     * Get the value of vendor.
     * @return the value of vendor.
	 * @see #setVendor
     */
    @MetaData (size=1, avref="Vendors")
    public String getVendor();
    	
    /**
     * Set the value of vendor.
	 * @param value the new value of vendor.
	 * @see #getVendor
     */
    public void setVendor(String value);
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=46, required=false)
    public Timestamp getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(Timestamp value);
    
    /**
     * Get the value of lastChgOperator.
     * @return the value of lastChgOperator.
	 * @see #setLastChgOperator
     */
    @MetaData (size=8)
    public String getLastChgOperator();
    	
    /**
     * Set the value of lastChgOperator.
	 * @param value the new value of lastChgOperator.
	 * @see #getLastChgOperator
     */
    public void setLastChgOperator(String value);
    
    /**
     * Get the value of lastChgDte.
     * @return the value of lastChgDte.
	 * @see #setLastChgDte
     */
    @MetaData (size=10)
    public Date getLastChgDte();
    	
    /**
     * Set the value of lastChgDte.
	 * @param value the new value of lastChgDte.
	 * @see #getLastChgDte
     */
    public void setLastChgDte(Date value);
    
    /**
     * Get the value of templateInd.
     * @return the value of templateInd.
	 * @see #setTemplateInd
     */
    @MetaData (size=1)
    public String getTemplateInd();
    	
    /**
     * Set the value of templateInd.
	 * @param value the new value of templateInd.
	 * @see #getTemplateInd
     */
    public void setTemplateInd(String value);
    
    /**
     * Get the value of templateId.
     * @return the value of templateId.
	 * @see #setTemplateId
     */
    @MetaData (size=10)
    public String getTemplateId();
    	
    /**
     * Set the value of templateId.
	 * @param value the new value of templateId.
	 * @see #getTemplateId
     */
    public void setTemplateId(String value);
    
    /**
     * Get the value of identityNumber.
     * @return the value of identityNumber.
	 * @see #setIdentityNumber
     */
    public String getIdentityNumber();
    	
    /**
     * Set the value of identityNumber.
	 * @param value the new value of identityNumber.
	 * @see #getIdentityNumber
     */
    public void setIdentityNumber(String value);
}
