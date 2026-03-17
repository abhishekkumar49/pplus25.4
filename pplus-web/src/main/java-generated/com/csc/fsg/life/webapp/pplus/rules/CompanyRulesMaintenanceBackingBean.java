package com.csc.fsg.life.webapp.pplus.rules;

import java.util.*;
import java.text.DecimalFormat;
import jakarta.faces.component.*;
import jakarta.faces.component.html.*;
import jakarta.faces.event.*;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.model.*;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

// security
import com.csc.fsg.life.security.authorization.permissions.*;
import com.csc.fsg.life.security.authorization.resourceidentity.*;
import com.csc.fsg.life.webapp.security.authorization.AuthorizationLevel;

// utilities
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.csc.fsg.life.webapp.util.SortHelper;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.webapp.pplus.common.*;

// business objects
import com.csc.fsg.life.pplus.office.bo.CompanyRules;



// business services
import com.csc.fsg.life.pplus.arch.service.CompanyRulesMaintenanceService;

/**
 * Basic backing bean for the CompanyRulesMaintenance event.
 */
@SuppressWarnings("unused")
public class CompanyRulesMaintenanceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "CompanyRulesMaintenance";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** CompanyRules Business Object. */
	protected CompanyRules companyRules;
	
	/** Presentation only field for property statusMessage. */
	protected String statusMessage;

	
	/** Presentation only field for property timeStamp. */
	protected String timeStamp;

	
	/** Presentation only field for property historyDesiredInd. */
	protected boolean historyDesiredInd;

	
	/** Presentation only field for property retainedJournalIndicator. */
	protected boolean retainedJournalIndicator;

	
	/** Presentation only field for property allowAgrmntTermInd. */
	protected boolean allowAgrmntTermInd;

	
	/** Presentation only field for property cpdReapplyInd. */
	protected boolean cpdReapplyInd;

	
	/** Presentation only field for property eftRetGlNum. */
	protected String eftRetGlNum;

	
	/** Presentation only field for property concurrCode. */
	protected String concurrCode;

	

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();
		submitAuthority = checkAuthority();
		
		companyRules = (CompanyRules)initObject(companyRules, CompanyRules.class);

		
		// Presentation only default values
		concurrCode = SelectHelper.getDefaultValue(getUserContext(), "ConcurrencyCode");
		setInitialized(true);	
	}

	/**
	 * Gets the CompanyRulesMaintenanceService business service.
	 * @return The service.
	 */
	public CompanyRulesMaintenanceService getCompanyRulesMaintenanceService() {
		return (CompanyRulesMaintenanceService)getService("companyRulesMaintenanceService");
	}

	/**
	 * Returns the CompanyRules business object.
	 * @return the CompanyRules business object.
	 * @see #setCompanyRules
	 */
	public CompanyRules getCompanyRules() {
		return companyRules;
	}
	
	/**
	 * Sets the CompanyRules business object.
	 * @param companyRules the new value for the CompanyRules business object.
	 * @see #getCompanyRules
	 */
	public void setCompanyRules(CompanyRules companyRules) {
		this.companyRules = companyRules;
	}

	/**
	 * Returns the StatusMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatusMessage presentation only field.
	 * @see #setStatusMessage
	 */
	public String getStatusMessage()
	{
		return statusMessage;
	}
		
	/**
	 * Sets the StatusMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatusMessage presentation only field.
	 * @see #getStatusMessage
	 */
	public void setStatusMessage(String value) {
		statusMessage = value;
	}

	/**
	 * Returns the TimeStamp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TimeStamp presentation only field.
	 * @see #setTimeStamp
	 */
	public String getTimeStamp()
	{
		return timeStamp;
	}
		
	/**
	 * Sets the TimeStamp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TimeStamp presentation only field.
	 * @see #getTimeStamp
	 */
	public void setTimeStamp(String value) {
		timeStamp = value;
	}

	/**
	 * Returns the HistoryDesiredInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HistoryDesiredInd presentation only field.
	 * @see #setHistoryDesiredInd
	 */
	public boolean getHistoryDesiredInd()
	{
		return historyDesiredInd;
	}
		
	/**
	 * Sets the HistoryDesiredInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HistoryDesiredInd presentation only field.
	 * @see #getHistoryDesiredInd
	 */
	public void setHistoryDesiredInd(boolean value) {
		historyDesiredInd = value;
	}

	/**
	 * Returns the RetainedJournalIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RetainedJournalIndicator presentation only field.
	 * @see #setRetainedJournalIndicator
	 */
	public boolean getRetainedJournalIndicator()
	{
		return retainedJournalIndicator;
	}
		
	/**
	 * Sets the RetainedJournalIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RetainedJournalIndicator presentation only field.
	 * @see #getRetainedJournalIndicator
	 */
	public void setRetainedJournalIndicator(boolean value) {
		retainedJournalIndicator = value;
	}

	/**
	 * Returns the AllowAgrmntTermInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AllowAgrmntTermInd presentation only field.
	 * @see #setAllowAgrmntTermInd
	 */
	public boolean getAllowAgrmntTermInd()
	{
		return allowAgrmntTermInd;
	}
		
	/**
	 * Sets the AllowAgrmntTermInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AllowAgrmntTermInd presentation only field.
	 * @see #getAllowAgrmntTermInd
	 */
	public void setAllowAgrmntTermInd(boolean value) {
		allowAgrmntTermInd = value;
	}

	/**
	 * Returns the CpdReapplyInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CpdReapplyInd presentation only field.
	 * @see #setCpdReapplyInd
	 */
	public boolean getCpdReapplyInd()
	{
		return cpdReapplyInd;
	}
		
	/**
	 * Sets the CpdReapplyInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CpdReapplyInd presentation only field.
	 * @see #getCpdReapplyInd
	 */
	public void setCpdReapplyInd(boolean value) {
		cpdReapplyInd = value;
	}

	/**
	 * Returns the EftRetGlNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EftRetGlNum presentation only field.
	 * @see #setEftRetGlNum
	 */
	public String getEftRetGlNum()
	{
		return eftRetGlNum;
	}
		
	/**
	 * Sets the EftRetGlNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EftRetGlNum presentation only field.
	 * @see #getEftRetGlNum
	 */
	public void setEftRetGlNum(String value) {
		eftRetGlNum = value;
	}

	/**
	 * Returns the ConcurrCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ConcurrCode presentation only field.
	 * @see #setConcurrCode
	 */
	public String getConcurrCode()
	{
		return concurrCode;
	}
		
	/**
	 * Sets the ConcurrCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ConcurrCode presentation only field.
	 * @see #getConcurrCode
	 */
	public void setConcurrCode(String value) {
		concurrCode = value;
	}


	/**
	 * Build list of choices for companyRulesStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getCompanyRules(), "stateCode", getCompanyRules().getStateCode());
	}
	/**
	 * Build list of choices for companyRulesCountryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesCountryCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getCompanyRules(), "countryCode", getCompanyRules().getCountryCode());
	}
	/**
	 * Build list of choices for companyRulesAdvanceTaxableInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesAdvanceTaxableIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getCompanyRules(), "advanceTaxableInd", getCompanyRules().getAdvanceTaxableInd());
	}
	/**
	 * Build list of choices for companyRulesAgentDistribDateUsageCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesAgentDistribDateUsageCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getCompanyRules(), "agentDistribDateUsageCode", getCompanyRules().getAgentDistribDateUsageCode());
	}
	/**
	 * Build list of choices for companyRulesAgentVerifyDateUsageCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesAgentVerifyDateUsageCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getCompanyRules(), "agentVerifyDateUsageCode", getCompanyRules().getAgentVerifyDateUsageCode());
	}
	/**
	 * Build list of choices for companyRulesAcrCompRevInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesAcrCompRevIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getCompanyRules(), "acrCompRevInd", getCompanyRules().getAcrCompRevInd());
	}
	/**
	 * Build list of choices for companyRulesRecoupmentDateCalcIndicator.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesRecoupmentDateCalcIndicatorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getCompanyRules(), "recoupmentDateCalcIndicator", getCompanyRules().getRecoupmentDateCalcIndicator());
	}
	/**
	 * Build list of choices for companyRulesApptInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesApptIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getCompanyRules(), "apptInd", getCompanyRules().getApptInd());
	}
	/**
	 * Build list of choices for companyRulesConcurrCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesConcurrCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ConcurrencyCode");
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {	return !isSuccessful(); }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the delete button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isDeleteRendered() {	return !isSuccessful(); }
	
    

	/**
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String update() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getCompanyRulesMaintenanceService().update(param, companyRules);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
	 		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return "failure";
		} catch (Exception e) {
			log.error(e.getMessage());
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return "failure";
		}
 		
		return "success";
	}

    /**
	 * Returns Use Case ID used for security for this use case.
	 * @return Use Case ID used for security for this use case.
	 */
	@Override
	public String getUseCaseId() {
		return USE_CASE_ID;
	}

    /**
	 * Returns the business event type for this event.
	 * @return the business event type for this event.
	 */
	@Override
	public String getBusinessEventType() {
		return BUSINESS_EVENT_TYPE;
	}
	
}