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
import com.csc.fsg.life.pplus.arch.bo.ErrorEvent;
import com.csc.fsg.life.pplus.arch.bo.ErrorEventReverrIndexLine;
import com.csc.fsg.life.pplus.arch.bo.Rtrxs2TobroModel;



// business services
import com.csc.fsg.life.pplus.arch.service.ErrorEventsService;

/**
 * Basic backing bean for the ErrorEvents event.
 */
@SuppressWarnings("unused")
public class ErrorEventsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ErrorEvents";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** ErrorEvent Business Object. */
	protected ErrorEvent errorEvent;
	
	/** List supporting table for object Rtrxs2TobroModel. */
	protected List rtrxs2TobroModel = new ArrayList();

	/** Presentation only field for property fieldChangeVal. */
	protected boolean fieldChangeVal;

	
	/** Presentation only field for property enableNextBtn. */
	protected String enableNextBtn;

	
	/** Presentation only field for property enablePrevBtn. */
	protected String enablePrevBtn;

	
	/** Presentation only field for property searchType. */
	protected String searchType;

	
	/** Presentation only field for property typeOfDate. */
	protected String typeOfDate;

	
	/** Presentation only field for property searchCompanyCode. */
	protected String searchCompanyCode;

	
	/** Presentation only field for property errorCd. */
	protected String errorCd;

	
	/** Presentation only field for property accountId. */
	protected String accountId;

	
	/** Presentation only field for property numberOfDays. */
	protected Long numberOfDays;

	
	/** Presentation only field for property originatorCode. */
	protected String originatorCode;

	
	/** Presentation only field for property startDate. */
	protected Date startDate;

	
	/** Presentation only field for property producerId. */
	protected String producerId;

	
	/** Presentation only field for property endDate. */
	protected Date endDate;

	
	/** Presentation only field for property eventType. */
	protected String eventType;

	
	/** Presentation only field for property showPrimaryErrorsOnly. */
	protected boolean showPrimaryErrorsOnly;

	
	/** Presentation only field for property revDelIndicator. */
	protected boolean revDelIndicator;

	
	/** Presentation only field for property isValidationErrorInfoDialogVisible. */
	protected boolean isValidationErrorInfoDialogVisible;

	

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
		
		errorEvent = (ErrorEvent)initObject(errorEvent, ErrorEvent.class);

		
		// Presentation only default values
		searchType = SelectHelper.getDefaultValue(getUserContext(), "PendingEventsSearchOption");
		typeOfDate = SelectHelper.getDefaultValue(getUserContext(), "ErrorSearchDateType");
		searchCompanyCode = SelectHelper.getDefaultValue(getUserContext(), "Search_Company_Code");
		eventType = SelectHelper.getDefaultValue(getUserContext(), "ErrorEventCode");
		setInitialized(true);	
	}

	/**
	 * Gets the ErrorEventsService business service.
	 * @return The service.
	 */
	public ErrorEventsService getErrorEventsService() {
		return (ErrorEventsService)getService("errorEventsService");
	}

	/**
	 * Returns the ErrorEvent business object.
	 * @return the ErrorEvent business object.
	 * @see #setErrorEvent
	 */
	public ErrorEvent getErrorEvent() {
		return errorEvent;
	}
	
	/**
	 * Sets the ErrorEvent business object.
	 * @param errorEvent the new value for the ErrorEvent business object.
	 * @see #getErrorEvent
	 */
	public void setErrorEvent(ErrorEvent errorEvent) {
		this.errorEvent = errorEvent;
	}

	/**
	 * Returns the list of Rtrxs2TobroModel objects. 
	 * @return the list of Rtrxs2TobroModel objects. 
	 */
	public List getRtrxs2TobroModel() {
		return rtrxs2TobroModel;
	}

	/**
	 * Returns the FieldChangeVal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FieldChangeVal presentation only field.
	 * @see #setFieldChangeVal
	 */
	public boolean getFieldChangeVal()
	{
		return fieldChangeVal;
	}
		
	/**
	 * Sets the FieldChangeVal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FieldChangeVal presentation only field.
	 * @see #getFieldChangeVal
	 */
	public void setFieldChangeVal(boolean value) {
		fieldChangeVal = value;
	}

	/**
	 * Returns the EnableNextBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EnableNextBtn presentation only field.
	 * @see #setEnableNextBtn
	 */
	public String getEnableNextBtn()
	{
		return enableNextBtn;
	}
		
	/**
	 * Sets the EnableNextBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EnableNextBtn presentation only field.
	 * @see #getEnableNextBtn
	 */
	public void setEnableNextBtn(String value) {
		enableNextBtn = value;
	}

	/**
	 * Returns the EnablePrevBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EnablePrevBtn presentation only field.
	 * @see #setEnablePrevBtn
	 */
	public String getEnablePrevBtn()
	{
		return enablePrevBtn;
	}
		
	/**
	 * Sets the EnablePrevBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EnablePrevBtn presentation only field.
	 * @see #getEnablePrevBtn
	 */
	public void setEnablePrevBtn(String value) {
		enablePrevBtn = value;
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
	 * Returns the TypeOfDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TypeOfDate presentation only field.
	 * @see #setTypeOfDate
	 */
	public String getTypeOfDate()
	{
		return typeOfDate;
	}
		
	/**
	 * Sets the TypeOfDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TypeOfDate presentation only field.
	 * @see #getTypeOfDate
	 */
	public void setTypeOfDate(String value) {
		typeOfDate = value;
	}

	/**
	 * Returns the SearchCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchCompanyCode presentation only field.
	 * @see #setSearchCompanyCode
	 */
	public String getSearchCompanyCode()
	{
		return searchCompanyCode;
	}
		
	/**
	 * Sets the SearchCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchCompanyCode presentation only field.
	 * @see #getSearchCompanyCode
	 */
	public void setSearchCompanyCode(String value) {
		searchCompanyCode = value;
	}

	/**
	 * Returns the ErrorCd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ErrorCd presentation only field.
	 * @see #setErrorCd
	 */
	public String getErrorCd()
	{
		return errorCd;
	}
		
	/**
	 * Sets the ErrorCd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ErrorCd presentation only field.
	 * @see #getErrorCd
	 */
	public void setErrorCd(String value) {
		errorCd = value;
	}

	/**
	 * Returns the AccountId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountId presentation only field.
	 * @see #setAccountId
	 */
	public String getAccountId()
	{
		return accountId;
	}
		
	/**
	 * Sets the AccountId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountId presentation only field.
	 * @see #getAccountId
	 */
	public void setAccountId(String value) {
		accountId = value;
	}

	/**
	 * Returns the NumberOfDays presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NumberOfDays presentation only field.
	 * @see #setNumberOfDays
	 */
	public Long getNumberOfDays()
	{
		return numberOfDays;
	}
		
	/**
	 * Sets the NumberOfDays presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NumberOfDays presentation only field.
	 * @see #getNumberOfDays
	 */
	public void setNumberOfDays(Long value) {
		numberOfDays = value;
	}

	/**
	 * Returns the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OriginatorCode presentation only field.
	 * @see #setOriginatorCode
	 */
	public String getOriginatorCode()
	{
		return originatorCode;
	}
		
	/**
	 * Sets the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OriginatorCode presentation only field.
	 * @see #getOriginatorCode
	 */
	public void setOriginatorCode(String value) {
		originatorCode = value;
	}

	/**
	 * Returns the StartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartDate presentation only field.
	 * @see #setStartDate
	 */
	public Date getStartDate()
	{
		return startDate;
	}
		
	/**
	 * Sets the StartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartDate presentation only field.
	 * @see #getStartDate
	 */
	public void setStartDate(Date value) {
		startDate = value;
	}

	/**
	 * Returns the ProducerId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerId presentation only field.
	 * @see #setProducerId
	 */
	public String getProducerId()
	{
		return producerId;
	}
		
	/**
	 * Sets the ProducerId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerId presentation only field.
	 * @see #getProducerId
	 */
	public void setProducerId(String value) {
		producerId = value;
	}

	/**
	 * Returns the EndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EndDate presentation only field.
	 * @see #setEndDate
	 */
	public Date getEndDate()
	{
		return endDate;
	}
		
	/**
	 * Sets the EndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EndDate presentation only field.
	 * @see #getEndDate
	 */
	public void setEndDate(Date value) {
		endDate = value;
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
	 * Returns the ShowPrimaryErrorsOnly presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ShowPrimaryErrorsOnly presentation only field.
	 * @see #setShowPrimaryErrorsOnly
	 */
	public boolean getShowPrimaryErrorsOnly()
	{
		return showPrimaryErrorsOnly;
	}
		
	/**
	 * Sets the ShowPrimaryErrorsOnly presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ShowPrimaryErrorsOnly presentation only field.
	 * @see #getShowPrimaryErrorsOnly
	 */
	public void setShowPrimaryErrorsOnly(boolean value) {
		showPrimaryErrorsOnly = value;
	}

	/**
	 * Returns the RevDelIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RevDelIndicator presentation only field.
	 * @see #setRevDelIndicator
	 */
	public boolean getRevDelIndicator()
	{
		return revDelIndicator;
	}
		
	/**
	 * Sets the RevDelIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RevDelIndicator presentation only field.
	 * @see #getRevDelIndicator
	 */
	public void setRevDelIndicator(boolean value) {
		revDelIndicator = value;
	}

	/**
	 * Returns the IsValidationErrorInfoDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsValidationErrorInfoDialogVisible presentation only field.
	 * @see #setIsValidationErrorInfoDialogVisible
	 */
	public boolean getIsValidationErrorInfoDialogVisible()
	{
		return isValidationErrorInfoDialogVisible;
	}
		
	/**
	 * Sets the IsValidationErrorInfoDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsValidationErrorInfoDialogVisible presentation only field.
	 * @see #getIsValidationErrorInfoDialogVisible
	 */
	public void setIsValidationErrorInfoDialogVisible(boolean value) {
		isValidationErrorInfoDialogVisible = value;
	}



    /**
	 * Returns the JSF UI component for the ErrorEventReverrIndexLine table.
	 * @return the JSF UI component for the ErrorEventReverrIndexLine table.
	 */
	public CustomHtmlDataTable getErrorEventReverrIndexLineTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ErrorEventReverrIndexLine"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getErrorEventReverrIndexLineColumnClasses()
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
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for errorEventReverrIndexLine table.
	 */
	private String errorEventReverrIndexLineSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ErrorEventReverrIndexLine table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setErrorEventReverrIndexLineSelectedRows
	 */
		public String getErrorEventReverrIndexLineSelectedRows() {
		return errorEventReverrIndexLineSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void errorEventReverrIndexLineClearSelectedRows(ActionEvent e) {
		//errorEventReverrIndexLineSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ErrorEventReverrIndexLine table. 
	 * @param value the new selected rows.
	 * @see #getErrorEventReverrIndexLineSelectedRows
	 */
	public void setErrorEventReverrIndexLineSelectedRows(String value) {
		errorEventReverrIndexLineSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table errorEventReverrIndexLine.
	 * @return the selected object from table errorEventReverrIndexLine.
	 */
	protected ErrorEventReverrIndexLine getErrorEventReverrIndexLineSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getErrorEventReverrIndexLineSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ErrorEventReverrIndexLine) errorEventReverrIndexLineTableModel.get(Integer.parseInt(rowIndex));
	}

	private int errorEventReverrIndexLineDataScrollerPage = 1;
    
    public int getErrorEventReverrIndexLineDataScrollerPage() {
    	return errorEventReverrIndexLineDataScrollerPage;
    }
    
    public void setErrorEventReverrIndexLineDataScrollerPage(int page) {
    	this.errorEventReverrIndexLineDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void errorEventReverrIndexLineDataClearSelectedPage() {
    	errorEventReverrIndexLineDataScrollerPage = 1;
    }
    
    /**
     *	Set the ErrorEventReverrIndexLineDataScroller to the last page.
     */
    public void setErrorEventReverrIndexLineDataScrollerToLastPage()
    {
    	getErrorEventReverrIndexLineTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportErrorEventReverrIndexLineData()
	{
		return "";
	}



	
	/**
	 * Sorter for errorEventReverrIndexLine table.
	 */
	protected SortHelper errorEventReverrIndexLineSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ErrorEventReverrIndexLine table.
	 * @return the SortHelper object for the ErrorEventReverrIndexLine table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getErrorEventReverrIndexLineSorter() {
		return errorEventReverrIndexLineSorter;
	}
	
    /**
	 * Data model for errorEventReverrIndexLine table.
	 */
	protected List errorEventReverrIndexLineTableModel = null;

    /**
	 * Returns the data model for the errorEventReverrIndexLine table.
	 * @return the data model for the errorEventReverrIndexLine table.
	 */
	public List getErrorEventReverrIndexLineTableModel()
	{	
		List valuesBO = getErrorEvent().getErrorEventReverrIndexLine();

		// Build a new list so sorting doesn't affect business object.
		errorEventReverrIndexLineTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			errorEventReverrIndexLineTableModel.add(valuesBO.get(i));
		}

		// Sort list
		errorEventReverrIndexLineSorter.sort(errorEventReverrIndexLineTableModel);

		return errorEventReverrIndexLineTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the Rtrxs2TobroModel table.
	 * @return the JSF UI component for the Rtrxs2TobroModel table.
	 */
	public CustomHtmlDataTable getRtrxs2TobroModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:Rtrxs2TobroModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getRtrxs2TobroModelColumnClasses()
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
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int rtrxs2TobroModelDataScrollerPage = 1;
    
    public int getRtrxs2TobroModelDataScrollerPage() {
    	return rtrxs2TobroModelDataScrollerPage;
    }
    
    public void setRtrxs2TobroModelDataScrollerPage(int page) {
    	this.rtrxs2TobroModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void rtrxs2TobroModelDataClearSelectedPage() {
    	rtrxs2TobroModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the Rtrxs2TobroModelDataScroller to the last page.
     */
    public void setRtrxs2TobroModelDataScrollerToLastPage()
    {
    	getRtrxs2TobroModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportRtrxs2TobroModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for rtrxs2TobroModel table.
	 */
	protected SortHelper rtrxs2TobroModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Rtrxs2TobroModel table.
	 * @return the SortHelper object for the Rtrxs2TobroModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getRtrxs2TobroModelSorter() {
		return rtrxs2TobroModelSorter;
	}
	
    /**
	 * Data model for rtrxs2TobroModel table.
	 */
	protected List rtrxs2TobroModelTableModel = null;

    /**
	 * Returns the data model for the rtrxs2TobroModel table.
	 * @return the data model for the rtrxs2TobroModel table.
	 */
	public List getRtrxs2TobroModelTableModel()
	{	
		List valuesBO = getRtrxs2TobroModel();

		// Build a new list so sorting doesn't affect business object.
		rtrxs2TobroModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			rtrxs2TobroModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		rtrxs2TobroModelSorter.sort(rtrxs2TobroModelTableModel);

		return rtrxs2TobroModelTableModel;
	}
	

	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PendingEventsSearchOption");
	}
	/**
	 * Build list of choices for typeOfDate.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTypeOfDateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ErrorSearchDateType");
	}
	/**
	 * Build list of choices for searchCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Search_Company_Code");
	}
	/**
	 * Build list of choices for eventType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEventTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ErrorEventCode");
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