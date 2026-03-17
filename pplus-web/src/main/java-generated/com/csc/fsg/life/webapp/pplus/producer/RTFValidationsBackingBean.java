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
import com.csc.fsg.life.pplus.arch.bo.RtrxTempModel;




/**
 * Basic backing bean for the RTFValidations event.
 */
@SuppressWarnings("unused")
public class RTFValidationsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "RTFValidations";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object RtrxTempModel. */
	protected List rtrxTempModel = new ArrayList();

	/** Presentation only field for property searchType. */
	protected String searchType;

	
	/** Presentation only field for property criteriaDisabled. */
	protected boolean criteriaDisabled;

	
	/** Presentation only field for property isPurgeButtonEnabled. */
	protected boolean isPurgeButtonEnabled;

	
	/** Presentation only field for property searchCompanyCode. */
	protected String searchCompanyCode;

	
	/** Presentation only field for property errorCd. */
	protected String errorCd;

	
	/** Presentation only field for property accountId. */
	protected String accountId;

	
	/** Presentation only field for property eventType. */
	protected String eventType;

	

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
		searchType = SelectHelper.getDefaultValue(getUserContext(), "PendingEventsSearchOption");
		searchCompanyCode = SelectHelper.getDefaultValue(getUserContext(), "Search_Company_Code");
		eventType = SelectHelper.getDefaultValue(getUserContext(), "TrxCode");
		setInitialized(true);	
	}


	/**
	 * Returns the list of RtrxTempModel objects. 
	 * @return the list of RtrxTempModel objects. 
	 */
	public List getRtrxTempModel() {
		return rtrxTempModel;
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
	 * Returns the CriteriaDisabled presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CriteriaDisabled presentation only field.
	 * @see #setCriteriaDisabled
	 */
	public boolean getCriteriaDisabled()
	{
		return criteriaDisabled;
	}
		
	/**
	 * Sets the CriteriaDisabled presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CriteriaDisabled presentation only field.
	 * @see #getCriteriaDisabled
	 */
	public void setCriteriaDisabled(boolean value) {
		criteriaDisabled = value;
	}

	/**
	 * Returns the IsPurgeButtonEnabled presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsPurgeButtonEnabled presentation only field.
	 * @see #setIsPurgeButtonEnabled
	 */
	public boolean getIsPurgeButtonEnabled()
	{
		return isPurgeButtonEnabled;
	}
		
	/**
	 * Sets the IsPurgeButtonEnabled presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsPurgeButtonEnabled presentation only field.
	 * @see #getIsPurgeButtonEnabled
	 */
	public void setIsPurgeButtonEnabled(boolean value) {
		isPurgeButtonEnabled = value;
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
	 * Returns the JSF UI component for the RtrxTempModel table.
	 * @return the JSF UI component for the RtrxTempModel table.
	 */
	public CustomHtmlDataTable getRtrxTempModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:RtrxTempModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getRtrxTempModelColumnClasses()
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

	private int rtrxTempModelDataScrollerPage = 1;
    
    public int getRtrxTempModelDataScrollerPage() {
    	return rtrxTempModelDataScrollerPage;
    }
    
    public void setRtrxTempModelDataScrollerPage(int page) {
    	this.rtrxTempModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void rtrxTempModelDataClearSelectedPage() {
    	rtrxTempModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the RtrxTempModelDataScroller to the last page.
     */
    public void setRtrxTempModelDataScrollerToLastPage()
    {
    	getRtrxTempModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportRtrxTempModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for rtrxTempModel table.
	 */
	protected SortHelper rtrxTempModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the RtrxTempModel table.
	 * @return the SortHelper object for the RtrxTempModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getRtrxTempModelSorter() {
		return rtrxTempModelSorter;
	}
	
    /**
	 * Data model for rtrxTempModel table.
	 */
	protected List rtrxTempModelTableModel = null;

    /**
	 * Returns the data model for the rtrxTempModel table.
	 * @return the data model for the rtrxTempModel table.
	 */
	public List getRtrxTempModelTableModel()
	{	
		List valuesBO = getRtrxTempModel();

		// Build a new list so sorting doesn't affect business object.
		rtrxTempModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			rtrxTempModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		rtrxTempModelSorter.sort(rtrxTempModelTableModel);

		return rtrxTempModelTableModel;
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
		return SelectHelper.setUpSelectItem(getUserContext(), "TrxCode");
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