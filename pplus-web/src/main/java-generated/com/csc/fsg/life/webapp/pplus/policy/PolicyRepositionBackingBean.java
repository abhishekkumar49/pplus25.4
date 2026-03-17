package com.csc.fsg.life.webapp.pplus.policy;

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
import com.csc.fsg.life.pplus.policy.bo.RepositionTrx;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyRepositionService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the PolicyReposition event.
 */
@SuppressWarnings("unused")
public class PolicyRepositionBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PolicyReposition";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** RepositionTrx Business Object. */
	protected RepositionTrx repositionTrx;
	
	/** Presentation only field for property archiveDate. */
	protected Date archiveDate;

	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property restrictionCode. */
	protected String restrictionCode;

	
	/** Presentation only field for property processAs. */
	protected String processAs;

	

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
		
		repositionTrx = (RepositionTrx)initObject(repositionTrx, RepositionTrx.class);

		
		// Presentation only default values
		restrictionCode = SelectHelper.getDefaultValue(getUserContext(), "RestrictionCode");
		processAs = SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction");
		setInitialized(true);	
	}

	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Pending Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Pending Events page. 
	 */
	@Override
	protected boolean isNavigationToPendingEventsSupported()
	{
		return true;
	}
	
	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Error Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Error Events page. 
	 */
	@Override
	protected boolean isNavigationToErrorEventsSupported()
	{
		return true;
	}
	
	/**
	 * Gets the PolicyRepositionService business service.
	 * @return The service.
	 */
	public PolicyRepositionService getPolicyRepositionService() {
		return (PolicyRepositionService)getService("policyRepositionService");
	}

	/**
	 * Returns the RepositionTrx business object.
	 * @return the RepositionTrx business object.
	 * @see #setRepositionTrx
	 */
	public RepositionTrx getRepositionTrx() {
		return repositionTrx;
	}
	
	/**
	 * Sets the RepositionTrx business object.
	 * @param repositionTrx the new value for the RepositionTrx business object.
	 * @see #getRepositionTrx
	 */
	public void setRepositionTrx(RepositionTrx repositionTrx) {
		this.repositionTrx = repositionTrx;
	}

	/**
	 * Returns the ArchiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ArchiveDate presentation only field.
	 * @see #setArchiveDate
	 */
	public Date getArchiveDate()
	{
		return archiveDate;
	}
		
	/**
	 * Sets the ArchiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ArchiveDate presentation only field.
	 * @see #getArchiveDate
	 */
	public void setArchiveDate(Date value) {
		archiveDate = value;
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
	 * Returns the RestrictionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RestrictionCode presentation only field.
	 * @see #setRestrictionCode
	 */
	public String getRestrictionCode()
	{
		return restrictionCode;
	}
		
	/**
	 * Sets the RestrictionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RestrictionCode presentation only field.
	 * @see #getRestrictionCode
	 */
	public void setRestrictionCode(String value) {
		restrictionCode = value;
	}

	/**
	 * Returns the ProcessAs presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessAs presentation only field.
	 * @see #setProcessAs
	 */
	public String getProcessAs()
	{
		return processAs;
	}
		
	/**
	 * Sets the ProcessAs presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessAs presentation only field.
	 * @see #getProcessAs
	 */
	public void setProcessAs(String value) {
		processAs = value;
	}


	/**
	 * Build list of choices for restrictionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRestrictionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RestrictionCode");
	}
	/**
	 * Build list of choices for processAs.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProcessAsOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RealTimeAction");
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
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String add() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getPolicyRepositionService().add(param, repositionTrx);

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
     * Callback that can be overridden to perform special
     * processing after a successful event.
     *
     * @exception BusinessException Thrown if a failure occurs 
     *            during processing. 
     */
    @Override
    protected void onSuccessfulEvent() 
        throws BusinessException
    {
        super.onSuccessfulEvent();

        PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
        PPlusNavigationHistory navigationHistory = sessionData.getNavigationHistory();

        if (navigationHistory.isReturnToPendingEventsApplicable())
		{
			PendingEventsCustomBackingBean pendingEventsBean = (PendingEventsCustomBackingBean) FacesUtils.getManagedBean("PendingEventsBackingBean");
			if (pendingEventsBean != null)
				pendingEventsBean.scheduleEventListRefresh();
		}

        if (navigationHistory.isReturnToErrorEventsApplicable())
		{
			ErrorEventsCustomBackingBean errorEventsBean = (ErrorEventsCustomBackingBean) FacesUtils.getManagedBean("ErrorEventsBackingBean");
			if (errorEventsBean != null)
				errorEventsBean.scheduleEventListRefresh();
		}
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