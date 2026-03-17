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



// business services
import com.csc.fsg.life.pplus.arch.service.OfficeAddService;

/**
 * Basic backing bean for the OfficeAdd event.
 */
@SuppressWarnings("unused")
public class OfficeAddBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "OfficeAdd";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "ADD";
	
	/** AgencyCB Business Object. */
	protected AgencyCB agencyCB;
	
	/** Presentation only field for property managerName. */
	protected String managerName;

	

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

		setInitialized(true);	
	}

	/**
	 * Gets the OfficeAddService business service.
	 * @return The service.
	 */
	public OfficeAddService getOfficeAddService() {
		return (OfficeAddService)getService("officeAddService");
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
	 * Build list of choices for agencyCBStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgencyCBStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgencyCB(), "stateCode", getAgencyCB().getStateCode());
	}
	/**
	 * Build list of choices for agencyCBCountryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgencyCBCountryCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgencyCB(), "countryCode", getAgencyCB().getCountryCode());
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