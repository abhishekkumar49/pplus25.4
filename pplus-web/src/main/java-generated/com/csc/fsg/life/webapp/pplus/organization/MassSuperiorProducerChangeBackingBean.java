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
import com.csc.fsg.life.pplus.office.bo.MassSupProdChange;
import com.csc.fsg.life.pplus.office.bo.MassSupProdChangeTransactionInformation;
import com.csc.fsg.life.pplus.office.bo.MassSupProdChangeHeaderInfo;



// business services
import com.csc.fsg.life.pplus.arch.service.MassSuperiorProducerChangeService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the MassSuperiorProducerChange event.
 */
@SuppressWarnings("unused")
public class MassSuperiorProducerChangeBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "MassSuperiorProducerChange";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** MassSupProdChange Business Object. */
	protected MassSupProdChange massSupProdChange;
	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property oldSuperiorName. */
	protected String oldSuperiorName;

	
	/** Presentation only field for property newSuperiorName. */
	protected String newSuperiorName;

	
	/** Presentation only field for property reversalCode. */
	protected boolean reversalCode;

	
	/** Presentation only field for property reversalName. */
	protected String reversalName;

	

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
		
		massSupProdChange = (MassSupProdChange)initObject(massSupProdChange, MassSupProdChange.class);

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
	 * Gets the MassSuperiorProducerChangeService business service.
	 * @return The service.
	 */
	public MassSuperiorProducerChangeService getMassSuperiorProducerChangeService() {
		return (MassSuperiorProducerChangeService)getService("massSuperiorProducerChangeService");
	}

	/**
	 * Returns the MassSupProdChange business object.
	 * @return the MassSupProdChange business object.
	 * @see #setMassSupProdChange
	 */
	public MassSupProdChange getMassSupProdChange() {
		return massSupProdChange;
	}
	
	/**
	 * Sets the MassSupProdChange business object.
	 * @param massSupProdChange the new value for the MassSupProdChange business object.
	 * @see #getMassSupProdChange
	 */
	public void setMassSupProdChange(MassSupProdChange massSupProdChange) {
		this.massSupProdChange = massSupProdChange;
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
	 * Returns the OldSuperiorName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OldSuperiorName presentation only field.
	 * @see #setOldSuperiorName
	 */
	public String getOldSuperiorName()
	{
		return oldSuperiorName;
	}
		
	/**
	 * Sets the OldSuperiorName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OldSuperiorName presentation only field.
	 * @see #getOldSuperiorName
	 */
	public void setOldSuperiorName(String value) {
		oldSuperiorName = value;
	}

	/**
	 * Returns the NewSuperiorName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewSuperiorName presentation only field.
	 * @see #setNewSuperiorName
	 */
	public String getNewSuperiorName()
	{
		return newSuperiorName;
	}
		
	/**
	 * Sets the NewSuperiorName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewSuperiorName presentation only field.
	 * @see #getNewSuperiorName
	 */
	public void setNewSuperiorName(String value) {
		newSuperiorName = value;
	}

	/**
	 * Returns the ReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReversalCode presentation only field.
	 * @see #setReversalCode
	 */
	public boolean getReversalCode()
	{
		return reversalCode;
	}
		
	/**
	 * Sets the ReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReversalCode presentation only field.
	 * @see #getReversalCode
	 */
	public void setReversalCode(boolean value) {
		reversalCode = value;
	}

	/**
	 * Returns the ReversalName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReversalName presentation only field.
	 * @see #setReversalName
	 */
	public String getReversalName()
	{
		return reversalName;
	}
		
	/**
	 * Sets the ReversalName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReversalName presentation only field.
	 * @see #getReversalName
	 */
	public void setReversalName(String value) {
		reversalName = value;
	}


	/**
	 * Build list of choices for massSupProdChangeMassSupProdChangeTransactionInformationReplacementInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMassSupProdChangeMassSupProdChangeTransactionInformationReplacementIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMassSupProdChange().getMassSupProdChangeTransactionInformation(), "replacementInd", getMassSupProdChange().getMassSupProdChangeTransactionInformation().getReplacementInd());
	}
	/**
	 * Build list of choices for massSupProdChangeMassSupProdChangeTransactionInformationContractType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMassSupProdChangeMassSupProdChangeTransactionInformationContractTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMassSupProdChange().getMassSupProdChangeTransactionInformation(), "contractType", getMassSupProdChange().getMassSupProdChangeTransactionInformation().getContractType());
	}
	/**
	 * Build list of choices for massSupProdChangeMassSupProdChangeTransactionInformationRegionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMassSupProdChangeMassSupProdChangeTransactionInformationRegionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMassSupProdChange().getMassSupProdChangeTransactionInformation(), "regionCode", getMassSupProdChange().getMassSupProdChangeTransactionInformation().getRegionCode());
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
 			
			getMassSuperiorProducerChangeService().add(param, massSupProdChange);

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
 			
			getMassSuperiorProducerChangeService().update(param, massSupProdChange);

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