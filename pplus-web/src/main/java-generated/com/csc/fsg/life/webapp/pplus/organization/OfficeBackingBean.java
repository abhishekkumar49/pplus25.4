package com.csc.fsg.life.webapp.pplus.organization;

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
import com.csc.fsg.life.pplus.office.bo.AgencyCB;
import com.csc.fsg.life.pplus.arch.bo.IdChange;



// business services
import com.csc.fsg.life.pplus.arch.service.OfficeService;

/**
 * Basic backing bean for the Office event.
 */
@SuppressWarnings("unused")
public class OfficeBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "Office";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** AgencyCB Business Object. */
	protected AgencyCB agencyCB;
	
	/** IdChange Business Object. */
	protected IdChange idChange;
	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property managerName. */
	protected String managerName;

	
	/** Presentation only field for property stateCode. */
	protected String stateCode;

	
	/** Presentation only field for property countryCode. */
	protected String countryCode;

	
	/** Presentation only field for property idChangeDisplay. */
	protected boolean idChangeDisplay;

	
	/** Presentation only field for property changeType. */
	protected String changeType;

	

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
		
		agencyCB = (AgencyCB)initObject(agencyCB, AgencyCB.class);
		idChange = (IdChange)initObject(idChange, IdChange.class);

		
		// Presentation only default values
		stateCode = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		countryCode = SelectHelper.getDefaultValue(getUserContext(), "CountryCode");
		setInitialized(true);	
	}

	/**
	 * Gets the OfficeService business service.
	 * @return The service.
	 */
	public OfficeService getOfficeService() {
		return (OfficeService)getService("officeService");
	}

	/**
	 * Returns the AgencyCB business object.
	 * @return the AgencyCB business object.
	 * @see #setAgencyCB
	 */
	public AgencyCB getAgencyCB() {
		return agencyCB;
	}
	
	/**
	 * Sets the AgencyCB business object.
	 * @param agencyCB the new value for the AgencyCB business object.
	 * @see #getAgencyCB
	 */
	public void setAgencyCB(AgencyCB agencyCB) {
		this.agencyCB = agencyCB;
	}

	/**
	 * Returns the IdChange business object.
	 * @return the IdChange business object.
	 * @see #setIdChange
	 */
	public IdChange getIdChange() {
		return idChange;
	}
	
	/**
	 * Sets the IdChange business object.
	 * @param idChange the new value for the IdChange business object.
	 * @see #getIdChange
	 */
	public void setIdChange(IdChange idChange) {
		this.idChange = idChange;
	}

	/**
	 * Returns the Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Operation presentation only field.
	 * @see #setOperation
	 */
	public String getOperation()
	{
		return operation;
	}
		
	/**
	 * Sets the Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Operation presentation only field.
	 * @see #getOperation
	 */
	public void setOperation(String value) {
		operation = value;
	}

	/**
	 * Returns the ManagerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ManagerName presentation only field.
	 * @see #setManagerName
	 */
	public String getManagerName()
	{
		return managerName;
	}
		
	/**
	 * Sets the ManagerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ManagerName presentation only field.
	 * @see #getManagerName
	 */
	public void setManagerName(String value) {
		managerName = value;
	}

	/**
	 * Returns the StateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StateCode presentation only field.
	 * @see #setStateCode
	 */
	public String getStateCode()
	{
		return stateCode;
	}
		
	/**
	 * Sets the StateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StateCode presentation only field.
	 * @see #getStateCode
	 */
	public void setStateCode(String value) {
		stateCode = value;
	}

	/**
	 * Returns the CountryCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CountryCode presentation only field.
	 * @see #setCountryCode
	 */
	public String getCountryCode()
	{
		return countryCode;
	}
		
	/**
	 * Sets the CountryCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CountryCode presentation only field.
	 * @see #getCountryCode
	 */
	public void setCountryCode(String value) {
		countryCode = value;
	}

	/**
	 * Returns the IdChangeDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IdChangeDisplay presentation only field.
	 * @see #setIdChangeDisplay
	 */
	public boolean getIdChangeDisplay()
	{
		return idChangeDisplay;
	}
		
	/**
	 * Sets the IdChangeDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IdChangeDisplay presentation only field.
	 * @see #getIdChangeDisplay
	 */
	public void setIdChangeDisplay(boolean value) {
		idChangeDisplay = value;
	}

	/**
	 * Returns the ChangeType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ChangeType presentation only field.
	 * @see #setChangeType
	 */
	public String getChangeType()
	{
		return changeType;
	}
		
	/**
	 * Sets the ChangeType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ChangeType presentation only field.
	 * @see #getChangeType
	 */
	public void setChangeType(String value) {
		changeType = value;
	}


	/**
	 * Build list of choices for agencyCBAgencyType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgencyCBAgencyTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgencyCB(), "agencyType", getAgencyCB().getAgencyType());
	}
	/**
	 * Build list of choices for agencyCBAdvanceInterestRateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgencyCBAdvanceInterestRateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgencyCB(), "advanceInterestRateCode", getAgencyCB().getAdvanceInterestRateCode());
	}
	/**
	 * Build list of choices for agencyCBSecondaryInterestRateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgencyCBSecondaryInterestRateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgencyCB(), "secondaryInterestRateCode", getAgencyCB().getSecondaryInterestRateCode());
	}
	/**
	 * Build list of choices for stateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	/**
	 * Build list of choices for countryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCountryCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CountryCode");
	}
	protected String componentsToRerender;
	
	/**
	 * @return Comma-delimited list of components to be rerendered on submitting
	 *         the modal dialog.
	 */
	public String getComponentsToRerender() {	
		if(componentsToRerender == null || componentsToRerender.trim().equals(""))
			return ":mainform";
		return componentsToRerender;
	}
	
	/**
	 * Set the Comma-delimited list of components to be rerendered on submitting
	 * the modal dialog.
	 */
	public void setComponentsToRerender(String value) {
		componentsToRerender = value;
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