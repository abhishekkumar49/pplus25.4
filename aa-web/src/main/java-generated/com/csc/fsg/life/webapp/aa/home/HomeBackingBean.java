package com.csc.fsg.life.webapp.aa.home;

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
import com.csc.fsg.life.webapp.aa.common.*;

// business objects



// business services
import com.csc.fsg.life.aa.arch.service.HomeService;

/**
 * Basic backing bean for the Home event.
 */
@SuppressWarnings("unused")
public class HomeBackingBean 
    extends AaBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "Home";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "";
	
	/** Presentation only field for property export. */
	protected String export;

	
	/** Presentation only field for property policyNumber. */
	protected String policyNumber;

	
	/** Presentation only field for property producerIdProfile. */
	protected String producerIdProfile;

	
	/** Presentation only field for property profile. */
	protected String profile;

	
	/** Presentation only field for property transactionType. */
	protected String transactionType;

	
	/** Presentation only field for property cycleIdentifier. */
	protected String cycleIdentifier;

	
	/** Presentation only field for property planCode. */
	protected String planCode;

	
	/** Presentation only field for property exportMode. */
	protected String exportMode;

	
	/** Presentation only field for property cycleIdentifierForExport. */
	protected String cycleIdentifierForExport;

	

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
		

		
		// Presentation only default values
		transactionType = SelectHelper.getDefaultValue(getUserContext(), "AATransType");
		exportMode = SelectHelper.getDefaultValue(getUserContext(), "ExportFilesAAHomePage");
		setInitialized(true);	
	}

	/**
	 * Gets the HomeService business service.
	 * @return The service.
	 */
	public HomeService getHomeService() {
		return (HomeService)getService("homeService");
	}

	/**
	 * Returns the Export presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Export presentation only field.
	 * @see #setExport
	 */
	public String getExport()
	{
		return export;
	}
		
	/**
	 * Sets the Export presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Export presentation only field.
	 * @see #getExport
	 */
	public void setExport(String value) {
		export = value;
	}

	/**
	 * Returns the PolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyNumber presentation only field.
	 * @see #setPolicyNumber
	 */
	public String getPolicyNumber()
	{
		return policyNumber;
	}
		
	/**
	 * Sets the PolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyNumber presentation only field.
	 * @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value) {
		policyNumber = value;
	}

	/**
	 * Returns the ProducerIdProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerIdProfile presentation only field.
	 * @see #setProducerIdProfile
	 */
	public String getProducerIdProfile()
	{
		return producerIdProfile;
	}
		
	/**
	 * Sets the ProducerIdProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerIdProfile presentation only field.
	 * @see #getProducerIdProfile
	 */
	public void setProducerIdProfile(String value) {
		producerIdProfile = value;
	}

	/**
	 * Returns the Profile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Profile presentation only field.
	 * @see #setProfile
	 */
	public String getProfile()
	{
		return profile;
	}
		
	/**
	 * Sets the Profile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Profile presentation only field.
	 * @see #getProfile
	 */
	public void setProfile(String value) {
		profile = value;
	}

	/**
	 * Returns the TransactionType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransactionType presentation only field.
	 * @see #setTransactionType
	 */
	public String getTransactionType()
	{
		return transactionType;
	}
		
	/**
	 * Sets the TransactionType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransactionType presentation only field.
	 * @see #getTransactionType
	 */
	public void setTransactionType(String value) {
		transactionType = value;
	}

	/**
	 * Returns the CycleIdentifier presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CycleIdentifier presentation only field.
	 * @see #setCycleIdentifier
	 */
	public String getCycleIdentifier()
	{
		return cycleIdentifier;
	}
		
	/**
	 * Sets the CycleIdentifier presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CycleIdentifier presentation only field.
	 * @see #getCycleIdentifier
	 */
	public void setCycleIdentifier(String value) {
		cycleIdentifier = value;
	}

	/**
	 * Returns the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanCode presentation only field.
	 * @see #setPlanCode
	 */
	public String getPlanCode()
	{
		return planCode;
	}
		
	/**
	 * Sets the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanCode presentation only field.
	 * @see #getPlanCode
	 */
	public void setPlanCode(String value) {
		planCode = value;
	}

	/**
	 * Returns the ExportMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExportMode presentation only field.
	 * @see #setExportMode
	 */
	public String getExportMode()
	{
		return exportMode;
	}
		
	/**
	 * Sets the ExportMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExportMode presentation only field.
	 * @see #getExportMode
	 */
	public void setExportMode(String value) {
		exportMode = value;
	}

	/**
	 * Returns the CycleIdentifierForExport presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CycleIdentifierForExport presentation only field.
	 * @see #setCycleIdentifierForExport
	 */
	public String getCycleIdentifierForExport()
	{
		return cycleIdentifierForExport;
	}
		
	/**
	 * Sets the CycleIdentifierForExport presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CycleIdentifierForExport presentation only field.
	 * @see #getCycleIdentifierForExport
	 */
	public void setCycleIdentifierForExport(String value) {
		cycleIdentifierForExport = value;
	}


	/**
	 * Build list of choices for transactionType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTransactionTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AATransType");
	}
	/**
	 * Build list of choices for exportMode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getExportModeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ExportFilesAAHomePage");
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