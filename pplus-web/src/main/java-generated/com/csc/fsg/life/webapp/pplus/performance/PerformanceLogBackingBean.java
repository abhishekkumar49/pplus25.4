package com.csc.fsg.life.webapp.pplus.performance;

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




/**
 * Basic backing bean for the PerformanceLog event.
 */
@SuppressWarnings("unused")
public class PerformanceLogBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PerformanceLog";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object ActivityList. */
	protected List activityList = new ArrayList();

	/** List supporting table for object ActivitySegment. */
	protected List activitySegment = new ArrayList();

	/** Presentation only field for property filterBeginDate. */
	protected Date filterBeginDate;

	
	/** Presentation only field for property logUserId. */
	protected String logUserId;

	
	/** Presentation only field for property logHostIp. */
	protected String logHostIp;

	
	/** Presentation only field for property logActivityId. */
	protected String logActivityId;

	
	/** Presentation only field for property logIpPort. */
	protected Long logIpPort;

	
	/** Presentation only field for property logLocation. */
	protected String logLocation;

	
	/** Presentation only field for property filterSegmentType. */
	protected String filterSegmentType;

	
	/** Presentation only field for property jdbcSegmentActivityId. */
	protected String jdbcSegmentActivityId;

	
	/** Presentation only field for property jdbcSegmentSequenceNo. */
	protected Long jdbcSegmentSequenceNo;

	
	/** Presentation only field for property jdbcSegmentSqlQuery. */
	protected String jdbcSegmentSqlQuery;

	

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
		filterSegmentType = SelectHelper.getDefaultValue(getUserContext(), "PerformanceSegmentType");
		setInitialized(true);	
	}


	/**
	 * Returns the list of ActivityList objects. 
	 * @return the list of ActivityList objects. 
	 */
	public List getActivityList() {
		return activityList;
	}

	/**
	 * Returns the list of ActivitySegment objects. 
	 * @return the list of ActivitySegment objects. 
	 */
	public List getActivitySegment() {
		return activitySegment;
	}

	/**
	 * Returns the FilterBeginDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FilterBeginDate presentation only field.
	 * @see #setFilterBeginDate
	 */
	public Date getFilterBeginDate()
	{
		return filterBeginDate;
	}
		
	/**
	 * Sets the FilterBeginDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FilterBeginDate presentation only field.
	 * @see #getFilterBeginDate
	 */
	public void setFilterBeginDate(Date value) {
		filterBeginDate = value;
	}

	/**
	 * Returns the LogUserId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogUserId presentation only field.
	 * @see #setLogUserId
	 */
	public String getLogUserId()
	{
		return logUserId;
	}
		
	/**
	 * Sets the LogUserId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogUserId presentation only field.
	 * @see #getLogUserId
	 */
	public void setLogUserId(String value) {
		logUserId = value;
	}

	/**
	 * Returns the LogHostIp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogHostIp presentation only field.
	 * @see #setLogHostIp
	 */
	public String getLogHostIp()
	{
		return logHostIp;
	}
		
	/**
	 * Sets the LogHostIp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogHostIp presentation only field.
	 * @see #getLogHostIp
	 */
	public void setLogHostIp(String value) {
		logHostIp = value;
	}

	/**
	 * Returns the LogActivityId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogActivityId presentation only field.
	 * @see #setLogActivityId
	 */
	public String getLogActivityId()
	{
		return logActivityId;
	}
		
	/**
	 * Sets the LogActivityId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogActivityId presentation only field.
	 * @see #getLogActivityId
	 */
	public void setLogActivityId(String value) {
		logActivityId = value;
	}

	/**
	 * Returns the LogIpPort presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogIpPort presentation only field.
	 * @see #setLogIpPort
	 */
	public Long getLogIpPort()
	{
		return logIpPort;
	}
		
	/**
	 * Sets the LogIpPort presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogIpPort presentation only field.
	 * @see #getLogIpPort
	 */
	public void setLogIpPort(Long value) {
		logIpPort = value;
	}

	/**
	 * Returns the LogLocation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogLocation presentation only field.
	 * @see #setLogLocation
	 */
	public String getLogLocation()
	{
		return logLocation;
	}
		
	/**
	 * Sets the LogLocation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogLocation presentation only field.
	 * @see #getLogLocation
	 */
	public void setLogLocation(String value) {
		logLocation = value;
	}

	/**
	 * Returns the FilterSegmentType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FilterSegmentType presentation only field.
	 * @see #setFilterSegmentType
	 */
	public String getFilterSegmentType()
	{
		return filterSegmentType;
	}
		
	/**
	 * Sets the FilterSegmentType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FilterSegmentType presentation only field.
	 * @see #getFilterSegmentType
	 */
	public void setFilterSegmentType(String value) {
		filterSegmentType = value;
	}

	/**
	 * Returns the JdbcSegmentActivityId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the JdbcSegmentActivityId presentation only field.
	 * @see #setJdbcSegmentActivityId
	 */
	public String getJdbcSegmentActivityId()
	{
		return jdbcSegmentActivityId;
	}
		
	/**
	 * Sets the JdbcSegmentActivityId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the JdbcSegmentActivityId presentation only field.
	 * @see #getJdbcSegmentActivityId
	 */
	public void setJdbcSegmentActivityId(String value) {
		jdbcSegmentActivityId = value;
	}

	/**
	 * Returns the JdbcSegmentSequenceNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the JdbcSegmentSequenceNo presentation only field.
	 * @see #setJdbcSegmentSequenceNo
	 */
	public Long getJdbcSegmentSequenceNo()
	{
		return jdbcSegmentSequenceNo;
	}
		
	/**
	 * Sets the JdbcSegmentSequenceNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the JdbcSegmentSequenceNo presentation only field.
	 * @see #getJdbcSegmentSequenceNo
	 */
	public void setJdbcSegmentSequenceNo(Long value) {
		jdbcSegmentSequenceNo = value;
	}

	/**
	 * Returns the JdbcSegmentSqlQuery presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the JdbcSegmentSqlQuery presentation only field.
	 * @see #setJdbcSegmentSqlQuery
	 */
	public String getJdbcSegmentSqlQuery()
	{
		return jdbcSegmentSqlQuery;
	}
		
	/**
	 * Sets the JdbcSegmentSqlQuery presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the JdbcSegmentSqlQuery presentation only field.
	 * @see #getJdbcSegmentSqlQuery
	 */
	public void setJdbcSegmentSqlQuery(String value) {
		jdbcSegmentSqlQuery = value;
	}



    /**
	 * Returns the JSF UI component for the ActivityList table.
	 * @return the JSF UI component for the ActivityList table.
	 */
	public CustomHtmlDataTable getActivityListTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ActivityList"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getActivityListColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for activityList table.
	 */
	private String activityListSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ActivityList table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setActivityListSelectedRows
	 */
		public String getActivityListSelectedRows() {
		return activityListSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void activityListClearSelectedRows(ActionEvent e) {
		//activityListSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ActivityList table. 
	 * @param value the new selected rows.
	 * @see #getActivityListSelectedRows
	 */
	public void setActivityListSelectedRows(String value) {
		activityListSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table activityList.
	 * @return the selected object from table activityList.
	 */
	protected PerformanceActivityModelPresentation getActivityListSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getActivityListSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PerformanceActivityModelPresentation) activityListTableModel.get(Integer.parseInt(rowIndex));
	}

	private int activityListDataScrollerPage = 1;
    
    public int getActivityListDataScrollerPage() {
    	return activityListDataScrollerPage;
    }
    
    public void setActivityListDataScrollerPage(int page) {
    	this.activityListDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void activityListDataClearSelectedPage() {
    	activityListDataScrollerPage = 1;
    }
    
    /**
     *	Set the ActivityListDataScroller to the last page.
     */
    public void setActivityListDataScrollerToLastPage()
    {
    	getActivityListTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportActivityListData()
	{
		return "";
	}



	
	/**
	 * Sorter for activityList table.
	 */
	protected SortHelper activityListSorter = new SortHelper("beginTimestampDisplay", true);

    /**
	 * Returns the SortHelper object for the ActivityList table.
	 * @return the SortHelper object for the ActivityList table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getActivityListSorter() {
		return activityListSorter;
	}
	
    /**
	 * Data model for activityList table.
	 */
	protected List activityListTableModel = null;

    /**
	 * Returns the data model for the activityList table.
	 * @return the data model for the activityList table.
	 */
	public List getActivityListTableModel()
	{	
		List valuesBO = getActivityList();

		// Build a new list so sorting doesn't affect business object.
		activityListTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			activityListTableModel.add(valuesBO.get(i));
		}

		// Sort list
		activityListSorter.sort(activityListTableModel);

		return activityListTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the ActivitySegment table.
	 * @return the JSF UI component for the ActivitySegment table.
	 */
	public CustomHtmlDataTable getActivitySegmentTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ActivitySegment"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getActivitySegmentColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-right,");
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

	/**
	 * Selected rows for activitySegment table.
	 */
	private String activitySegmentSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ActivitySegment table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setActivitySegmentSelectedRows
	 */
		public String getActivitySegmentSelectedRows() {
		return activitySegmentSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void activitySegmentClearSelectedRows(ActionEvent e) {
		//activitySegmentSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ActivitySegment table. 
	 * @param value the new selected rows.
	 * @see #getActivitySegmentSelectedRows
	 */
	public void setActivitySegmentSelectedRows(String value) {
		activitySegmentSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table activitySegment.
	 * @return the selected object from table activitySegment.
	 */
	protected VlogjModelPresentation getActivitySegmentSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getActivitySegmentSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (VlogjModelPresentation) activitySegmentTableModel.get(Integer.parseInt(rowIndex));
	}

	private int activitySegmentDataScrollerPage = 1;
    
    public int getActivitySegmentDataScrollerPage() {
    	return activitySegmentDataScrollerPage;
    }
    
    public void setActivitySegmentDataScrollerPage(int page) {
    	this.activitySegmentDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void activitySegmentDataClearSelectedPage() {
    	activitySegmentDataScrollerPage = 1;
    }
    
    /**
     *	Set the ActivitySegmentDataScroller to the last page.
     */
    public void setActivitySegmentDataScrollerToLastPage()
    {
    	getActivitySegmentTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportActivitySegmentData()
	{
		return "";
	}



	
	/**
	 * Sorter for activitySegment table.
	 */
	protected SortHelper activitySegmentSorter = new SortHelper("logSequenceNo", true);

    /**
	 * Returns the SortHelper object for the ActivitySegment table.
	 * @return the SortHelper object for the ActivitySegment table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getActivitySegmentSorter() {
		return activitySegmentSorter;
	}
	
    /**
	 * Data model for activitySegment table.
	 */
	protected List activitySegmentTableModel = null;

    /**
	 * Returns the data model for the activitySegment table.
	 * @return the data model for the activitySegment table.
	 */
	public List getActivitySegmentTableModel()
	{	
		List valuesBO = getActivitySegment();

		// Build a new list so sorting doesn't affect business object.
		activitySegmentTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			activitySegmentTableModel.add(valuesBO.get(i));
		}

		// Sort list
		activitySegmentSorter.sort(activitySegmentTableModel);

		return activitySegmentTableModel;
	}
	

	/**
	 * Build list of choices for filterSegmentType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFilterSegmentTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PerformanceSegmentType");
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