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
import com.csc.fsg.life.pplus.arch.bo.MassTermIndex;
import com.csc.fsg.life.pplus.producer.bo.MassTerminationRecord;



// business services
import com.csc.fsg.life.pplus.arch.service.MassProducerTerminationService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the MassProducerTermination event.
 */
@SuppressWarnings("unused")
public class MassProducerTerminationBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "MassProducerTermination";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** MassTerminationRecord Business Object. */
	protected MassTerminationRecord massTerminationRecord;
	
	/** List supporting table for object MassTermIndex. */
	protected List massTermIndex = new ArrayList();

	/** Presentation only field for property downlineStatus. */
	protected String downlineStatus;

	
	/** Presentation only field for property recoupStatus. */
	protected String recoupStatus;

	
	/** Presentation only field for property reversionStatus. */
	protected String reversionStatus;

	
	/** Presentation only field for property isPrintEntireHierarchy. */
	protected String isPrintEntireHierarchy;

	
	/** Presentation only field for property apptInd. */
	protected String apptInd;

	
	/** Presentation only field for property searchType. */
	protected String searchType;

	
	/** Presentation only field for property masterAgentId. */
	protected String masterAgentId;

	
	/** Presentation only field for property agentId. */
	protected String agentId;

	
	/** Presentation only field for property terminateDownlineSw. */
	protected boolean terminateDownlineSw;

	
	/** Presentation only field for property recoupSw. */
	protected boolean recoupSw;

	
	/** Presentation only field for property reversionOverrideSw. */
	protected boolean reversionOverrideSw;

	
	/** Presentation only field for property selectAll. */
	protected boolean selectAll;

	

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
		
		massTerminationRecord = (MassTerminationRecord)initObject(massTerminationRecord, MassTerminationRecord.class);

		
		// Presentation only default values
		searchType = SelectHelper.getDefaultValue(getUserContext(), "CommRateIndicator");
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
	 * Gets the MassProducerTerminationService business service.
	 * @return The service.
	 */
	public MassProducerTerminationService getMassProducerTerminationService() {
		return (MassProducerTerminationService)getService("massProducerTerminationService");
	}

	/**
	 * Returns the MassTerminationRecord business object.
	 * @return the MassTerminationRecord business object.
	 * @see #setMassTerminationRecord
	 */
	public MassTerminationRecord getMassTerminationRecord() {
		return massTerminationRecord;
	}
	
	/**
	 * Sets the MassTerminationRecord business object.
	 * @param massTerminationRecord the new value for the MassTerminationRecord business object.
	 * @see #getMassTerminationRecord
	 */
	public void setMassTerminationRecord(MassTerminationRecord massTerminationRecord) {
		this.massTerminationRecord = massTerminationRecord;
	}

	/**
	 * Returns the list of MassTermIndex objects. 
	 * @return the list of MassTermIndex objects. 
	 */
	public List getMassTermIndex() {
		return massTermIndex;
	}

	/**
	 * Returns the DownlineStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DownlineStatus presentation only field.
	 * @see #setDownlineStatus
	 */
	public String getDownlineStatus()
	{
		return downlineStatus;
	}
		
	/**
	 * Sets the DownlineStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DownlineStatus presentation only field.
	 * @see #getDownlineStatus
	 */
	public void setDownlineStatus(String value) {
		downlineStatus = value;
	}

	/**
	 * Returns the RecoupStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RecoupStatus presentation only field.
	 * @see #setRecoupStatus
	 */
	public String getRecoupStatus()
	{
		return recoupStatus;
	}
		
	/**
	 * Sets the RecoupStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RecoupStatus presentation only field.
	 * @see #getRecoupStatus
	 */
	public void setRecoupStatus(String value) {
		recoupStatus = value;
	}

	/**
	 * Returns the ReversionStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReversionStatus presentation only field.
	 * @see #setReversionStatus
	 */
	public String getReversionStatus()
	{
		return reversionStatus;
	}
		
	/**
	 * Sets the ReversionStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReversionStatus presentation only field.
	 * @see #getReversionStatus
	 */
	public void setReversionStatus(String value) {
		reversionStatus = value;
	}

	/**
	 * Returns the IsPrintEntireHierarchy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsPrintEntireHierarchy presentation only field.
	 * @see #setIsPrintEntireHierarchy
	 */
	public String getIsPrintEntireHierarchy()
	{
		return isPrintEntireHierarchy;
	}
		
	/**
	 * Sets the IsPrintEntireHierarchy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsPrintEntireHierarchy presentation only field.
	 * @see #getIsPrintEntireHierarchy
	 */
	public void setIsPrintEntireHierarchy(String value) {
		isPrintEntireHierarchy = value;
	}

	/**
	 * Returns the ApptInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ApptInd presentation only field.
	 * @see #setApptInd
	 */
	public String getApptInd()
	{
		return apptInd;
	}
		
	/**
	 * Sets the ApptInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ApptInd presentation only field.
	 * @see #getApptInd
	 */
	public void setApptInd(String value) {
		apptInd = value;
	}

	/**
	 * Returns the SearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchType presentation only field.
	 * @see #setSearchType
	 */
	public String getSearchType()
	{
		return searchType;
	}
		
	/**
	 * Sets the SearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchType presentation only field.
	 * @see #getSearchType
	 */
	public void setSearchType(String value) {
		searchType = value;
	}

	/**
	 * Returns the MasterAgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MasterAgentId presentation only field.
	 * @see #setMasterAgentId
	 */
	public String getMasterAgentId()
	{
		return masterAgentId;
	}
		
	/**
	 * Sets the MasterAgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MasterAgentId presentation only field.
	 * @see #getMasterAgentId
	 */
	public void setMasterAgentId(String value) {
		masterAgentId = value;
	}

	/**
	 * Returns the AgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentId presentation only field.
	 * @see #setAgentId
	 */
	public String getAgentId()
	{
		return agentId;
	}
		
	/**
	 * Sets the AgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentId presentation only field.
	 * @see #getAgentId
	 */
	public void setAgentId(String value) {
		agentId = value;
	}

	/**
	 * Returns the TerminateDownlineSw presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TerminateDownlineSw presentation only field.
	 * @see #setTerminateDownlineSw
	 */
	public boolean getTerminateDownlineSw()
	{
		return terminateDownlineSw;
	}
		
	/**
	 * Sets the TerminateDownlineSw presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TerminateDownlineSw presentation only field.
	 * @see #getTerminateDownlineSw
	 */
	public void setTerminateDownlineSw(boolean value) {
		terminateDownlineSw = value;
	}

	/**
	 * Returns the RecoupSw presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RecoupSw presentation only field.
	 * @see #setRecoupSw
	 */
	public boolean getRecoupSw()
	{
		return recoupSw;
	}
		
	/**
	 * Sets the RecoupSw presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RecoupSw presentation only field.
	 * @see #getRecoupSw
	 */
	public void setRecoupSw(boolean value) {
		recoupSw = value;
	}

	/**
	 * Returns the ReversionOverrideSw presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReversionOverrideSw presentation only field.
	 * @see #setReversionOverrideSw
	 */
	public boolean getReversionOverrideSw()
	{
		return reversionOverrideSw;
	}
		
	/**
	 * Sets the ReversionOverrideSw presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReversionOverrideSw presentation only field.
	 * @see #getReversionOverrideSw
	 */
	public void setReversionOverrideSw(boolean value) {
		reversionOverrideSw = value;
	}

	/**
	 * Returns the SelectAll presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectAll presentation only field.
	 * @see #setSelectAll
	 */
	public boolean getSelectAll()
	{
		return selectAll;
	}
		
	/**
	 * Sets the SelectAll presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectAll presentation only field.
	 * @see #getSelectAll
	 */
	public void setSelectAll(boolean value) {
		selectAll = value;
	}



    /**
	 * Returns the JSF UI component for the MassTermIndex table.
	 * @return the JSF UI component for the MassTermIndex table.
	 */
	public CustomHtmlDataTable getMassTermIndexTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:MassTermIndex"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getMassTermIndexColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int massTermIndexDataScrollerPage = 1;
    
    public int getMassTermIndexDataScrollerPage() {
    	return massTermIndexDataScrollerPage;
    }
    
    public void setMassTermIndexDataScrollerPage(int page) {
    	this.massTermIndexDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void massTermIndexDataClearSelectedPage() {
    	massTermIndexDataScrollerPage = 1;
    }
    
    /**
     *	Set the MassTermIndexDataScroller to the last page.
     */
    public void setMassTermIndexDataScrollerToLastPage()
    {
    	getMassTermIndexTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportMassTermIndexData()
	{
		return "";
	}



	
	/**
	 * Sorter for massTermIndex table.
	 */
	protected SortHelper massTermIndexSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the MassTermIndex table.
	 * @return the SortHelper object for the MassTermIndex table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getMassTermIndexSorter() {
		return massTermIndexSorter;
	}
	
    /**
	 * Data model for massTermIndex table.
	 */
	protected List massTermIndexTableModel = null;

    /**
	 * Returns the data model for the massTermIndex table.
	 * @return the data model for the massTermIndex table.
	 */
	public List getMassTermIndexTableModel()
	{	
		List valuesBO = getMassTermIndex();

		// Build a new list so sorting doesn't affect business object.
		massTermIndexTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			massTermIndexTableModel.add(valuesBO.get(i));
		}

		// Sort list
		massTermIndexSorter.sort(massTermIndexTableModel);

		return massTermIndexTableModel;
	}
	

	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CommRateIndicator");
	}
	/**
	 * Build list of choices for massTerminationRecordTerminationAction.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMassTerminationRecordTerminationActionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMassTerminationRecord(), "terminationAction", getMassTerminationRecord().getTerminationAction());
	}
	/**
	 * Build list of choices for massTerminationRecordTerminationReason.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMassTerminationRecordTerminationReasonOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMassTerminationRecord(), "terminationReason", getMassTerminationRecord().getTerminationReason());
	}
	/**
	 * Build list of choices for massTerminationRecordRevertToInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMassTerminationRecordRevertToIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMassTerminationRecord(), "revertToInd", getMassTerminationRecord().getRevertToInd());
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
 			
			getMassProducerTerminationService().add(param, massTerminationRecord);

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
 			
			getMassProducerTerminationService().update(param, massTerminationRecord);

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