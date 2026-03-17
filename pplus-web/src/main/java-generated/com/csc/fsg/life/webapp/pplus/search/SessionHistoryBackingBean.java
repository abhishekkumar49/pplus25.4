package com.csc.fsg.life.webapp.pplus.search;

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
import com.csc.fsg.life.pplus.arch.bo.ServiceHistoryItem;



// business services
import com.csc.fsg.life.pplus.arch.service.SessionHistoryService;

/**
 * Basic backing bean for the SessionHistory event.
 */
@SuppressWarnings("unused")
public class SessionHistoryBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "SessionHistory";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** List supporting table for object ServiceHistoryItem. */
	protected List serviceHistoryItem = new ArrayList();

	/** Presentation only field for property logSwitch. */
	protected String logSwitch;

	
	/** Presentation only field for property logFormat. */
	protected String logFormat;

	
	/** Presentation only field for property logDestination. */
	protected String logDestination;

	
	/** Presentation only field for property logDetail. */
	protected boolean logDetail;

	
	/** Presentation only field for property distWebLevelActive. */
	protected boolean distWebLevelActive;

	
	/** Presentation only field for property distServiceLevelActive. */
	protected boolean distServiceLevelActive;

	
	/** Presentation only field for property distMinimumElapsedTime. */
	protected Double distMinimumElapsedTime;

	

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
		logSwitch = SelectHelper.getDefaultValue(getUserContext(), "LogSwitch");
		logFormat = SelectHelper.getDefaultValue(getUserContext(), "LogFormat");
		logDestination = SelectHelper.getDefaultValue(getUserContext(), "LogDestination");
		setInitialized(true);	
	}

	/**
	 * Gets the SessionHistoryService business service.
	 * @return The service.
	 */
	public SessionHistoryService getSessionHistoryService() {
		return (SessionHistoryService)getService("sessionHistoryService");
	}

	/**
	 * Returns the list of ServiceHistoryItem objects. 
	 * @return the list of ServiceHistoryItem objects. 
	 */
	public List getServiceHistoryItem() {
		return serviceHistoryItem;
	}

	/**
	 * Returns the LogSwitch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogSwitch presentation only field.
	 * @see #setLogSwitch
	 */
	public String getLogSwitch()
	{
		return logSwitch;
	}
		
	/**
	 * Sets the LogSwitch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogSwitch presentation only field.
	 * @see #getLogSwitch
	 */
	public void setLogSwitch(String value) {
		logSwitch = value;
	}

	/**
	 * Returns the LogFormat presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogFormat presentation only field.
	 * @see #setLogFormat
	 */
	public String getLogFormat()
	{
		return logFormat;
	}
		
	/**
	 * Sets the LogFormat presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogFormat presentation only field.
	 * @see #getLogFormat
	 */
	public void setLogFormat(String value) {
		logFormat = value;
	}

	/**
	 * Returns the LogDestination presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogDestination presentation only field.
	 * @see #setLogDestination
	 */
	public String getLogDestination()
	{
		return logDestination;
	}
		
	/**
	 * Sets the LogDestination presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogDestination presentation only field.
	 * @see #getLogDestination
	 */
	public void setLogDestination(String value) {
		logDestination = value;
	}

	/**
	 * Returns the LogDetail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogDetail presentation only field.
	 * @see #setLogDetail
	 */
	public boolean getLogDetail()
	{
		return logDetail;
	}
		
	/**
	 * Sets the LogDetail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogDetail presentation only field.
	 * @see #getLogDetail
	 */
	public void setLogDetail(boolean value) {
		logDetail = value;
	}

	/**
	 * Returns the DistWebLevelActive presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DistWebLevelActive presentation only field.
	 * @see #setDistWebLevelActive
	 */
	public boolean getDistWebLevelActive()
	{
		return distWebLevelActive;
	}
		
	/**
	 * Sets the DistWebLevelActive presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DistWebLevelActive presentation only field.
	 * @see #getDistWebLevelActive
	 */
	public void setDistWebLevelActive(boolean value) {
		distWebLevelActive = value;
	}

	/**
	 * Returns the DistServiceLevelActive presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DistServiceLevelActive presentation only field.
	 * @see #setDistServiceLevelActive
	 */
	public boolean getDistServiceLevelActive()
	{
		return distServiceLevelActive;
	}
		
	/**
	 * Sets the DistServiceLevelActive presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DistServiceLevelActive presentation only field.
	 * @see #getDistServiceLevelActive
	 */
	public void setDistServiceLevelActive(boolean value) {
		distServiceLevelActive = value;
	}

	/**
	 * Returns the DistMinimumElapsedTime presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DistMinimumElapsedTime presentation only field.
	 * @see #setDistMinimumElapsedTime
	 */
	public Double getDistMinimumElapsedTime()
	{
		return distMinimumElapsedTime;
	}
		
	/**
	 * Sets the DistMinimumElapsedTime presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DistMinimumElapsedTime presentation only field.
	 * @see #getDistMinimumElapsedTime
	 */
	public void setDistMinimumElapsedTime(Double value) {
		distMinimumElapsedTime = value;
	}



    /**
	 * Returns the JSF UI component for the ServiceHistoryItem table.
	 * @return the JSF UI component for the ServiceHistoryItem table.
	 */
	public CustomHtmlDataTable getServiceHistoryItemTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ServiceHistoryItem"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getServiceHistoryItemColumnClasses()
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

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int serviceHistoryItemDataScrollerPage = 1;
    
    public int getServiceHistoryItemDataScrollerPage() {
    	return serviceHistoryItemDataScrollerPage;
    }
    
    public void setServiceHistoryItemDataScrollerPage(int page) {
    	this.serviceHistoryItemDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void serviceHistoryItemDataClearSelectedPage() {
    	serviceHistoryItemDataScrollerPage = 1;
    }
    
    /**
     *	Set the ServiceHistoryItemDataScroller to the last page.
     */
    public void setServiceHistoryItemDataScrollerToLastPage()
    {
    	getServiceHistoryItemTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportServiceHistoryItemData()
	{
		return "";
	}



	
	/**
	 * Sorter for serviceHistoryItem table.
	 */
	protected SortHelper serviceHistoryItemSorter = new SortHelper("eventTime", true);

    /**
	 * Returns the SortHelper object for the ServiceHistoryItem table.
	 * @return the SortHelper object for the ServiceHistoryItem table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getServiceHistoryItemSorter() {
		return serviceHistoryItemSorter;
	}
	
    /**
	 * Data model for serviceHistoryItem table.
	 */
	protected List serviceHistoryItemTableModel = null;

    /**
	 * Returns the data model for the serviceHistoryItem table.
	 * @return the data model for the serviceHistoryItem table.
	 */
	public List getServiceHistoryItemTableModel()
	{	
		List valuesBO = getServiceHistoryItem();

		// Build a new list so sorting doesn't affect business object.
		serviceHistoryItemTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			serviceHistoryItemTableModel.add(valuesBO.get(i));
		}

		// Sort list
		serviceHistoryItemSorter.sort(serviceHistoryItemTableModel);

		return serviceHistoryItemTableModel;
	}
	

	/**
	 * Build list of choices for logSwitch.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLogSwitchOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "LogSwitch");
	}
	/**
	 * Build list of choices for logFormat.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLogFormatOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "LogFormat");
	}
	/**
	 * Build list of choices for logDestination.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLogDestinationOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "LogDestination");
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