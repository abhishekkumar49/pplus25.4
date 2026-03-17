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
import com.csc.fsg.life.pplus.policy.bo.PaymentTransaction;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecords;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecordsErrorDataArea;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyDepositsService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the PolicyDeposits event.
 */
@SuppressWarnings("unused")
public class PolicyDepositsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PolicyDeposits";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** PaymentTransaction Business Object. */
	protected PaymentTransaction paymentTransaction;
	
	/** ValidationWarningErrorRecords Business Object. */
	protected ValidationWarningErrorRecords validationWarningErrorRecords;
	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property requestedFromHistory. */
	protected String requestedFromHistory;

	
	/** Presentation only field for property archiveDate. */
	protected Date archiveDate;

	
	/** Presentation only field for property validationErrorsProcessAction. */
	protected String validationErrorsProcessAction;

	
	/** Presentation only field for property eventType. */
	protected String eventType;

	
	/** Presentation only field for property processAs. */
	protected String processAs;

	
	/** Presentation only field for property warningMsg. */
	protected String warningMsg;

	
	/** Presentation only field for property isValidationErrorsWarningMessageDialogVisible. */
	protected boolean isValidationErrorsWarningMessageDialogVisible;

	
	/** Presentation only field for property realTimewarningMsg. */
	protected String realTimewarningMsg;

	
	/** Presentation only field for property isRealtimeValidationErrorsWarningMessageDialogVisible. */
	protected boolean isRealtimeValidationErrorsWarningMessageDialogVisible;

	
	/** Presentation only field for property realTimeErrwarningMsg. */
	protected String realTimeErrwarningMsg;

	
	/** Presentation only field for property isRealtimeValidationWarningMessageDialogVisible. */
	protected boolean isRealtimeValidationWarningMessageDialogVisible;

	
	/** Presentation only field for property validationErrorsSelectedAction. */
	protected String validationErrorsSelectedAction;

	
	/** Presentation only field for property errorMessage. */
	protected String errorMessage;

	
	/** Presentation only field for property isValidationErrorsMessageDialogVisible. */
	protected boolean isValidationErrorsMessageDialogVisible;

	
	/** Presentation only field for property isValidationWarningErrorRecordsDialogVisible. */
	protected boolean isValidationWarningErrorRecordsDialogVisible;

	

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
		
		paymentTransaction = (PaymentTransaction)initObject(paymentTransaction, PaymentTransaction.class);
		validationWarningErrorRecords = (ValidationWarningErrorRecords)initObject(validationWarningErrorRecords, ValidationWarningErrorRecords.class);

		
		// Presentation only default values
		eventType = SelectHelper.getDefaultValue(getUserContext(), "AccountDepositEventType");
		processAs = SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction");
		validationErrorsSelectedAction = SelectHelper.getDefaultValue(getUserContext(), "ValidationProcessAction");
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
	 * Gets the PolicyDepositsService business service.
	 * @return The service.
	 */
	public PolicyDepositsService getPolicyDepositsService() {
		return (PolicyDepositsService)getService("policyDepositsService");
	}

	/**
	 * Returns the PaymentTransaction business object.
	 * @return the PaymentTransaction business object.
	 * @see #setPaymentTransaction
	 */
	public PaymentTransaction getPaymentTransaction() {
		return paymentTransaction;
	}
	
	/**
	 * Sets the PaymentTransaction business object.
	 * @param paymentTransaction the new value for the PaymentTransaction business object.
	 * @see #getPaymentTransaction
	 */
	public void setPaymentTransaction(PaymentTransaction paymentTransaction) {
		this.paymentTransaction = paymentTransaction;
	}

	/**
	 * Returns the ValidationWarningErrorRecords business object.
	 * @return the ValidationWarningErrorRecords business object.
	 * @see #setValidationWarningErrorRecords
	 */
	public ValidationWarningErrorRecords getValidationWarningErrorRecords() {
		return validationWarningErrorRecords;
	}
	
	/**
	 * Sets the ValidationWarningErrorRecords business object.
	 * @param validationWarningErrorRecords the new value for the ValidationWarningErrorRecords business object.
	 * @see #getValidationWarningErrorRecords
	 */
	public void setValidationWarningErrorRecords(ValidationWarningErrorRecords validationWarningErrorRecords) {
		this.validationWarningErrorRecords = validationWarningErrorRecords;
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
	 * Returns the RequestedFromHistory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RequestedFromHistory presentation only field.
	 * @see #setRequestedFromHistory
	 */
	public String getRequestedFromHistory()
	{
		return requestedFromHistory;
	}
		
	/**
	 * Sets the RequestedFromHistory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RequestedFromHistory presentation only field.
	 * @see #getRequestedFromHistory
	 */
	public void setRequestedFromHistory(String value) {
		requestedFromHistory = value;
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
	 * Returns the ValidationErrorsProcessAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ValidationErrorsProcessAction presentation only field.
	 * @see #setValidationErrorsProcessAction
	 */
	public String getValidationErrorsProcessAction()
	{
		return validationErrorsProcessAction;
	}
		
	/**
	 * Sets the ValidationErrorsProcessAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ValidationErrorsProcessAction presentation only field.
	 * @see #getValidationErrorsProcessAction
	 */
	public void setValidationErrorsProcessAction(String value) {
		validationErrorsProcessAction = value;
	}

	/**
	 * Returns the EventType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EventType presentation only field.
	 * @see #setEventType
	 */
	public String getEventType()
	{
		return eventType;
	}
		
	/**
	 * Sets the EventType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EventType presentation only field.
	 * @see #getEventType
	 */
	public void setEventType(String value) {
		eventType = value;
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
	 * Returns the WarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WarningMsg presentation only field.
	 * @see #setWarningMsg
	 */
	public String getWarningMsg()
	{
		return warningMsg;
	}
		
	/**
	 * Sets the WarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WarningMsg presentation only field.
	 * @see #getWarningMsg
	 */
	public void setWarningMsg(String value) {
		warningMsg = value;
	}

	/**
	 * Returns the IsValidationErrorsWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsValidationErrorsWarningMessageDialogVisible presentation only field.
	 * @see #setIsValidationErrorsWarningMessageDialogVisible
	 */
	public boolean getIsValidationErrorsWarningMessageDialogVisible()
	{
		return isValidationErrorsWarningMessageDialogVisible;
	}
		
	/**
	 * Sets the IsValidationErrorsWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsValidationErrorsWarningMessageDialogVisible presentation only field.
	 * @see #getIsValidationErrorsWarningMessageDialogVisible
	 */
	public void setIsValidationErrorsWarningMessageDialogVisible(boolean value) {
		isValidationErrorsWarningMessageDialogVisible = value;
	}

	/**
	 * Returns the RealTimewarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RealTimewarningMsg presentation only field.
	 * @see #setRealTimewarningMsg
	 */
	public String getRealTimewarningMsg()
	{
		return realTimewarningMsg;
	}
		
	/**
	 * Sets the RealTimewarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RealTimewarningMsg presentation only field.
	 * @see #getRealTimewarningMsg
	 */
	public void setRealTimewarningMsg(String value) {
		realTimewarningMsg = value;
	}

	/**
	 * Returns the IsRealtimeValidationErrorsWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsRealtimeValidationErrorsWarningMessageDialogVisible presentation only field.
	 * @see #setIsRealtimeValidationErrorsWarningMessageDialogVisible
	 */
	public boolean getIsRealtimeValidationErrorsWarningMessageDialogVisible()
	{
		return isRealtimeValidationErrorsWarningMessageDialogVisible;
	}
		
	/**
	 * Sets the IsRealtimeValidationErrorsWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsRealtimeValidationErrorsWarningMessageDialogVisible presentation only field.
	 * @see #getIsRealtimeValidationErrorsWarningMessageDialogVisible
	 */
	public void setIsRealtimeValidationErrorsWarningMessageDialogVisible(boolean value) {
		isRealtimeValidationErrorsWarningMessageDialogVisible = value;
	}

	/**
	 * Returns the RealTimeErrwarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RealTimeErrwarningMsg presentation only field.
	 * @see #setRealTimeErrwarningMsg
	 */
	public String getRealTimeErrwarningMsg()
	{
		return realTimeErrwarningMsg;
	}
		
	/**
	 * Sets the RealTimeErrwarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RealTimeErrwarningMsg presentation only field.
	 * @see #getRealTimeErrwarningMsg
	 */
	public void setRealTimeErrwarningMsg(String value) {
		realTimeErrwarningMsg = value;
	}

	/**
	 * Returns the IsRealtimeValidationWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsRealtimeValidationWarningMessageDialogVisible presentation only field.
	 * @see #setIsRealtimeValidationWarningMessageDialogVisible
	 */
	public boolean getIsRealtimeValidationWarningMessageDialogVisible()
	{
		return isRealtimeValidationWarningMessageDialogVisible;
	}
		
	/**
	 * Sets the IsRealtimeValidationWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsRealtimeValidationWarningMessageDialogVisible presentation only field.
	 * @see #getIsRealtimeValidationWarningMessageDialogVisible
	 */
	public void setIsRealtimeValidationWarningMessageDialogVisible(boolean value) {
		isRealtimeValidationWarningMessageDialogVisible = value;
	}

	/**
	 * Returns the ValidationErrorsSelectedAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ValidationErrorsSelectedAction presentation only field.
	 * @see #setValidationErrorsSelectedAction
	 */
	public String getValidationErrorsSelectedAction()
	{
		return validationErrorsSelectedAction;
	}
		
	/**
	 * Sets the ValidationErrorsSelectedAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ValidationErrorsSelectedAction presentation only field.
	 * @see #getValidationErrorsSelectedAction
	 */
	public void setValidationErrorsSelectedAction(String value) {
		validationErrorsSelectedAction = value;
	}

	/**
	 * Returns the ErrorMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ErrorMessage presentation only field.
	 * @see #setErrorMessage
	 */
	public String getErrorMessage()
	{
		return errorMessage;
	}
		
	/**
	 * Sets the ErrorMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ErrorMessage presentation only field.
	 * @see #getErrorMessage
	 */
	public void setErrorMessage(String value) {
		errorMessage = value;
	}

	/**
	 * Returns the IsValidationErrorsMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsValidationErrorsMessageDialogVisible presentation only field.
	 * @see #setIsValidationErrorsMessageDialogVisible
	 */
	public boolean getIsValidationErrorsMessageDialogVisible()
	{
		return isValidationErrorsMessageDialogVisible;
	}
		
	/**
	 * Sets the IsValidationErrorsMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsValidationErrorsMessageDialogVisible presentation only field.
	 * @see #getIsValidationErrorsMessageDialogVisible
	 */
	public void setIsValidationErrorsMessageDialogVisible(boolean value) {
		isValidationErrorsMessageDialogVisible = value;
	}

	/**
	 * Returns the IsValidationWarningErrorRecordsDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsValidationWarningErrorRecordsDialogVisible presentation only field.
	 * @see #setIsValidationWarningErrorRecordsDialogVisible
	 */
	public boolean getIsValidationWarningErrorRecordsDialogVisible()
	{
		return isValidationWarningErrorRecordsDialogVisible;
	}
		
	/**
	 * Sets the IsValidationWarningErrorRecordsDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsValidationWarningErrorRecordsDialogVisible presentation only field.
	 * @see #getIsValidationWarningErrorRecordsDialogVisible
	 */
	public void setIsValidationWarningErrorRecordsDialogVisible(boolean value) {
		isValidationWarningErrorRecordsDialogVisible = value;
	}



    /**
	 * Returns the JSF UI component for the ValidationWarningErrorRecordsErrorDataArea table.
	 * @return the JSF UI component for the ValidationWarningErrorRecordsErrorDataArea table.
	 */
	public CustomHtmlDataTable getValidationWarningErrorRecordsErrorDataAreaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ValidationWarningErrorRecordsErrorDataArea"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getValidationWarningErrorRecordsErrorDataAreaColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int validationWarningErrorRecordsErrorDataAreaDataScrollerPage = 1;
    
    public int getValidationWarningErrorRecordsErrorDataAreaDataScrollerPage() {
    	return validationWarningErrorRecordsErrorDataAreaDataScrollerPage;
    }
    
    public void setValidationWarningErrorRecordsErrorDataAreaDataScrollerPage(int page) {
    	this.validationWarningErrorRecordsErrorDataAreaDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void validationWarningErrorRecordsErrorDataAreaDataClearSelectedPage() {
    	validationWarningErrorRecordsErrorDataAreaDataScrollerPage = 1;
    }
    
    /**
     *	Set the ValidationWarningErrorRecordsErrorDataAreaDataScroller to the last page.
     */
    public void setValidationWarningErrorRecordsErrorDataAreaDataScrollerToLastPage()
    {
    	getValidationWarningErrorRecordsErrorDataAreaTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportValidationWarningErrorRecordsErrorDataAreaData()
	{
		return "";
	}



	
	/**
	 * Sorter for validationWarningErrorRecordsErrorDataArea table.
	 */
	protected SortHelper validationWarningErrorRecordsErrorDataAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ValidationWarningErrorRecordsErrorDataArea table.
	 * @return the SortHelper object for the ValidationWarningErrorRecordsErrorDataArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getValidationWarningErrorRecordsErrorDataAreaSorter() {
		return validationWarningErrorRecordsErrorDataAreaSorter;
	}
	
    /**
	 * Data model for validationWarningErrorRecordsErrorDataArea table.
	 */
	protected List validationWarningErrorRecordsErrorDataAreaTableModel = null;

    /**
	 * Returns the data model for the validationWarningErrorRecordsErrorDataArea table.
	 * @return the data model for the validationWarningErrorRecordsErrorDataArea table.
	 */
	public List getValidationWarningErrorRecordsErrorDataAreaTableModel()
	{	
		List valuesBO = getValidationWarningErrorRecords().getValidationWarningErrorRecordsErrorDataArea();

		// Build a new list so sorting doesn't affect business object.
		validationWarningErrorRecordsErrorDataAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			validationWarningErrorRecordsErrorDataAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		validationWarningErrorRecordsErrorDataAreaSorter.sort(validationWarningErrorRecordsErrorDataAreaTableModel);

		return validationWarningErrorRecordsErrorDataAreaTableModel;
	}
	

	/**
	 * Build list of choices for paymentTransactionCoverageSequenceNo.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPaymentTransactionCoverageSequenceNoOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPaymentTransaction(), "coverageSequenceNo", getPaymentTransaction().getCoverageSequenceNo());
	}
	/**
	 * Build list of choices for eventType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEventTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AccountDepositEventType");
	}
	/**
	 * Build list of choices for paymentTransactionPremiumCategory.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPaymentTransactionPremiumCategoryOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPaymentTransaction(), "premiumCategory", getPaymentTransaction().getPremiumCategory());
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
	 * Build list of choices for validationErrorsSelectedAction.
	 * @return the list of choices.
	 */
	public List<SelectItem> getValidationErrorsSelectedActionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ValidationProcessAction");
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