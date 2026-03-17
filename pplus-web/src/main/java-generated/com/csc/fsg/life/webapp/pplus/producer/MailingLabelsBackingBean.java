package com.csc.fsg.life.webapp.pplus.producer;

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
import com.csc.fsg.life.pplus.producer.bo.MailingLabelRequestAdd;



// business services
import com.csc.fsg.life.pplus.arch.service.MailingLabelsService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the MailingLabels event.
 */
@SuppressWarnings("unused")
public class MailingLabelsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "MailingLabels";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "ADD";
	
	/** MailingLabelRequestAdd Business Object. */
	protected MailingLabelRequestAdd mailingLabelRequestAdd;
	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property distributionOptionDisplay. */
	protected String distributionOptionDisplay;

	
	/** Presentation only field for property setPrintOption. */
	protected boolean setPrintOption;

	
	/** Presentation only field for property addressOption. */
	protected boolean addressOption;

	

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
		
		mailingLabelRequestAdd = (MailingLabelRequestAdd)initObject(mailingLabelRequestAdd, MailingLabelRequestAdd.class);

		
		// Presentation only default values
		distributionOptionDisplay = SelectHelper.getDefaultValue(getUserContext(), "DistributionOptionDisplay");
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
	 * Gets the MailingLabelsService business service.
	 * @return The service.
	 */
	public MailingLabelsService getMailingLabelsService() {
		return (MailingLabelsService)getService("mailingLabelsService");
	}

	/**
	 * Returns the MailingLabelRequestAdd business object.
	 * @return the MailingLabelRequestAdd business object.
	 * @see #setMailingLabelRequestAdd
	 */
	public MailingLabelRequestAdd getMailingLabelRequestAdd() {
		return mailingLabelRequestAdd;
	}
	
	/**
	 * Sets the MailingLabelRequestAdd business object.
	 * @param mailingLabelRequestAdd the new value for the MailingLabelRequestAdd business object.
	 * @see #getMailingLabelRequestAdd
	 */
	public void setMailingLabelRequestAdd(MailingLabelRequestAdd mailingLabelRequestAdd) {
		this.mailingLabelRequestAdd = mailingLabelRequestAdd;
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
	 * Returns the DistributionOptionDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DistributionOptionDisplay presentation only field.
	 * @see #setDistributionOptionDisplay
	 */
	public String getDistributionOptionDisplay()
	{
		return distributionOptionDisplay;
	}
		
	/**
	 * Sets the DistributionOptionDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DistributionOptionDisplay presentation only field.
	 * @see #getDistributionOptionDisplay
	 */
	public void setDistributionOptionDisplay(String value) {
		distributionOptionDisplay = value;
	}

	/**
	 * Returns the SetPrintOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SetPrintOption presentation only field.
	 * @see #setSetPrintOption
	 */
	public boolean getSetPrintOption()
	{
		return setPrintOption;
	}
		
	/**
	 * Sets the SetPrintOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SetPrintOption presentation only field.
	 * @see #getSetPrintOption
	 */
	public void setSetPrintOption(boolean value) {
		setPrintOption = value;
	}

	/**
	 * Returns the AddressOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressOption presentation only field.
	 * @see #setAddressOption
	 */
	public boolean getAddressOption()
	{
		return addressOption;
	}
		
	/**
	 * Sets the AddressOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressOption presentation only field.
	 * @see #getAddressOption
	 */
	public void setAddressOption(boolean value) {
		addressOption = value;
	}


	/**
	 * Build list of choices for distributionOptionDisplay.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDistributionOptionDisplayOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "DistributionOptionDisplay");
	}
	/**
	 * Build list of choices for mailingLabelRequestAddAgentAgencyStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMailingLabelRequestAddAgentAgencyStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMailingLabelRequestAdd(), "agentAgencyStatus", getMailingLabelRequestAdd().getAgentAgencyStatus());
	}
	/**
	 * Build list of choices for mailingLabelRequestAddStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMailingLabelRequestAddStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMailingLabelRequestAdd(), "stateCode", getMailingLabelRequestAdd().getStateCode());
	}
	/**
	 * Build list of choices for mailingLabelRequestAddAchievementCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMailingLabelRequestAddAchievementCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMailingLabelRequestAdd(), "achievementCode", getMailingLabelRequestAdd().getAchievementCode());
	}
	/**
	 * Build list of choices for mailingLabelRequestAddOrderOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMailingLabelRequestAddOrderOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMailingLabelRequestAdd(), "orderOption", getMailingLabelRequestAdd().getOrderOption());
	}
	/**
	 * Build list of choices for mailingLabelRequestAddNbrOfLabels.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMailingLabelRequestAddNbrOfLabelsOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMailingLabelRequestAdd(), "nbrOfLabels", getMailingLabelRequestAdd().getNbrOfLabels());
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
 			
			getMailingLabelsService().add(param, mailingLabelRequestAdd);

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
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String update() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getMailingLabelsService().update(param, mailingLabelRequestAdd);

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
	 * Invoke the business service to perform the delete.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String delete() {
		
		// delegate to business service for delete processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getMailingLabelsService().delete(param, mailingLabelRequestAdd);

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