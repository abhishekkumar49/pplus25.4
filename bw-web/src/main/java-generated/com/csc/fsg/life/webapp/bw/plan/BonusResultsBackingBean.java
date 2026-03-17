package com.csc.fsg.life.webapp.bw.plan;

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
import com.csc.fsg.life.webapp.bw.common.*;

// business objects
import com.csc.fsg.life.bw.plan.bo.PlanResults;
import com.csc.fsg.life.bw.plan.bo.PlanResult;
import com.csc.fsg.life.bw.plan.bo.TimePeriod;
import com.csc.fsg.life.bw.plan.bo.Note;




/**
 * Basic backing bean for the BonusResults event.
 */
@SuppressWarnings("unused")
public class BonusResultsBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "BonusResults";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** PlanResults Business Object. */
	protected PlanResults planResults;
	
	/** Presentation only field for property PlanProdMode. */
	protected String PlanProdMode;

	
	/** Presentation only field for property effectiveDate. */
	protected Date effectiveDate;

	
	/** Presentation only field for property nextDateRange. */
	protected String nextDateRange;

	
	/** Presentation only field for property agentID. */
	protected String agentID;

	
	/** Presentation only field for property agentLastName. */
	protected String agentLastName;

	
	/** Presentation only field for property agentFirstName. */
	protected String agentFirstName;

	
	/** Presentation only field for property lastChangedBy. */
	protected String lastChangedBy;

	
	/** Presentation only field for property lastChangedDate. */
	protected String lastChangedDate;

	
	/** Presentation only field for property lastChangedTime. */
	protected String lastChangedTime;

	
	/** Presentation only field for property originalAmount. */
	protected Double originalAmount;

	
	/** Presentation only field for property notepadData. */
	protected String notepadData;

	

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
		
		planResults = (PlanResults)initObject(planResults, PlanResults.class);

		setInitialized(true);	
	}


	/**
	 * Returns the PlanResults business object.
	 * @return the PlanResults business object.
	 * @see #setPlanResults
	 */
	public PlanResults getPlanResults() {
		return planResults;
	}
	
	/**
	 * Sets the PlanResults business object.
	 * @param planResults the new value for the PlanResults business object.
	 * @see #getPlanResults
	 */
	public void setPlanResults(PlanResults planResults) {
		this.planResults = planResults;
	}

	/**
	 * Returns the PlanProdMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanProdMode presentation only field.
	 * @see #setPlanProdMode
	 */
	public String getPlanProdMode()
	{
		return PlanProdMode;
	}
		
	/**
	 * Sets the PlanProdMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanProdMode presentation only field.
	 * @see #getPlanProdMode
	 */
	public void setPlanProdMode(String value) {
		PlanProdMode = value;
	}

	/**
	 * Returns the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffectiveDate presentation only field.
	 * @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return effectiveDate;
	}
		
	/**
	 * Sets the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffectiveDate presentation only field.
	 * @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value) {
		effectiveDate = value;
	}

	/**
	 * Returns the NextDateRange presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NextDateRange presentation only field.
	 * @see #setNextDateRange
	 */
	public String getNextDateRange()
	{
		return nextDateRange;
	}
		
	/**
	 * Sets the NextDateRange presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NextDateRange presentation only field.
	 * @see #getNextDateRange
	 */
	public void setNextDateRange(String value) {
		nextDateRange = value;
	}

	/**
	 * Returns the AgentID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentID presentation only field.
	 * @see #setAgentID
	 */
	public String getAgentID()
	{
		return agentID;
	}
		
	/**
	 * Sets the AgentID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentID presentation only field.
	 * @see #getAgentID
	 */
	public void setAgentID(String value) {
		agentID = value;
	}

	/**
	 * Returns the AgentLastName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentLastName presentation only field.
	 * @see #setAgentLastName
	 */
	public String getAgentLastName()
	{
		return agentLastName;
	}
		
	/**
	 * Sets the AgentLastName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentLastName presentation only field.
	 * @see #getAgentLastName
	 */
	public void setAgentLastName(String value) {
		agentLastName = value;
	}

	/**
	 * Returns the AgentFirstName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentFirstName presentation only field.
	 * @see #setAgentFirstName
	 */
	public String getAgentFirstName()
	{
		return agentFirstName;
	}
		
	/**
	 * Sets the AgentFirstName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentFirstName presentation only field.
	 * @see #getAgentFirstName
	 */
	public void setAgentFirstName(String value) {
		agentFirstName = value;
	}

	/**
	 * Returns the LastChangedBy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChangedBy presentation only field.
	 * @see #setLastChangedBy
	 */
	public String getLastChangedBy()
	{
		return lastChangedBy;
	}
		
	/**
	 * Sets the LastChangedBy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChangedBy presentation only field.
	 * @see #getLastChangedBy
	 */
	public void setLastChangedBy(String value) {
		lastChangedBy = value;
	}

	/**
	 * Returns the LastChangedDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChangedDate presentation only field.
	 * @see #setLastChangedDate
	 */
	public String getLastChangedDate()
	{
		return lastChangedDate;
	}
		
	/**
	 * Sets the LastChangedDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChangedDate presentation only field.
	 * @see #getLastChangedDate
	 */
	public void setLastChangedDate(String value) {
		lastChangedDate = value;
	}

	/**
	 * Returns the LastChangedTime presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChangedTime presentation only field.
	 * @see #setLastChangedTime
	 */
	public String getLastChangedTime()
	{
		return lastChangedTime;
	}
		
	/**
	 * Sets the LastChangedTime presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChangedTime presentation only field.
	 * @see #getLastChangedTime
	 */
	public void setLastChangedTime(String value) {
		lastChangedTime = value;
	}

	/**
	 * Returns the OriginalAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OriginalAmount presentation only field.
	 * @see #setOriginalAmount
	 */
	public Double getOriginalAmount()
	{
		return originalAmount;
	}
		
	/**
	 * Sets the OriginalAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OriginalAmount presentation only field.
	 * @see #getOriginalAmount
	 */
	public void setOriginalAmount(Double value) {
		originalAmount = value;
	}

	/**
	 * Returns the NotepadData presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NotepadData presentation only field.
	 * @see #setNotepadData
	 */
	public String getNotepadData()
	{
		return notepadData;
	}
		
	/**
	 * Sets the NotepadData presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NotepadData presentation only field.
	 * @see #getNotepadData
	 */
	public void setNotepadData(String value) {
		notepadData = value;
	}



    /**
	 * Returns the JSF UI component for the TimePeriod table.
	 * @return the JSF UI component for the TimePeriod table.
	 */
	public CustomHtmlDataTable getTimePeriodTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:TimePeriod"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTimePeriodColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for timePeriod table.
	 */
	private String timePeriodSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the TimePeriod table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setTimePeriodSelectedRows
	 */
		public String getTimePeriodSelectedRows() {
		return timePeriodSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void timePeriodClearSelectedRows(ActionEvent e) {
		//timePeriodSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the TimePeriod table. 
	 * @param value the new selected rows.
	 * @see #getTimePeriodSelectedRows
	 */
	public void setTimePeriodSelectedRows(String value) {
		timePeriodSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table timePeriod.
	 * @return the selected object from table timePeriod.
	 */
	protected TimePeriod getTimePeriodSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getTimePeriodSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (TimePeriod) timePeriodTableModel.get(Integer.parseInt(rowIndex));
	}

	private int timePeriodDataScrollerPage = 1;
    
    public int getTimePeriodDataScrollerPage() {
    	return timePeriodDataScrollerPage;
    }
    
    public void setTimePeriodDataScrollerPage(int page) {
    	this.timePeriodDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void timePeriodDataClearSelectedPage() {
    	timePeriodDataScrollerPage = 1;
    }
    
    /**
     *	Set the TimePeriodDataScroller to the last page.
     */
    public void setTimePeriodDataScrollerToLastPage()
    {
    	getTimePeriodTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for timePeriod table.
	 */
	protected SortHelper timePeriodSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TimePeriod table.
	 * @return the SortHelper object for the TimePeriod table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTimePeriodSorter() {
		return timePeriodSorter;
	}
	
    /**
	 * Data model for timePeriod table.
	 */
	protected List timePeriodTableModel = null;

    /**
	 * Returns the data model for the timePeriod table.
	 * @return the data model for the timePeriod table.
	 */
	public List getTimePeriodTableModel()
	{	
		List valuesBO = getPlanResults().getTimePeriod();

		// Build a new list so sorting doesn't affect business object.
		timePeriodTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			timePeriodTableModel.add(valuesBO.get(i));
		}

		// Sort list
		timePeriodSorter.sort(timePeriodTableModel);

		return timePeriodTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the PlanResult table.
	 * @return the JSF UI component for the PlanResult table.
	 */
	public CustomHtmlDataTable getPlanResultTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PlanResult"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPlanResultColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-center,");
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
	 * Selected rows for planResult table.
	 */
	private String planResultSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PlanResult table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPlanResultSelectedRows
	 */
		public String getPlanResultSelectedRows() {
		return planResultSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void planResultClearSelectedRows(ActionEvent e) {
		//planResultSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PlanResult table. 
	 * @param value the new selected rows.
	 * @see #getPlanResultSelectedRows
	 */
	public void setPlanResultSelectedRows(String value) {
		planResultSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table planResult.
	 * @return the selected object from table planResult.
	 */
	protected PlanResult getPlanResultSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPlanResultSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PlanResult) planResultTableModel.get(Integer.parseInt(rowIndex));
	}

	private int planResultDataScrollerPage = 1;
    
    public int getPlanResultDataScrollerPage() {
    	return planResultDataScrollerPage;
    }
    
    public void setPlanResultDataScrollerPage(int page) {
    	this.planResultDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void planResultDataClearSelectedPage() {
    	planResultDataScrollerPage = 1;
    }
    
    /**
     *	Set the PlanResultDataScroller to the last page.
     */
    public void setPlanResultDataScrollerToLastPage()
    {
    	getPlanResultTableComponent().gotoLastPage();
    }
    



	public String planResultGenerateCSVFile()
	{
		return "";
	}


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each row.<br>
	 *         For tables featuring conditionally styled rows, this list 
	 *         has to be dynamically adjusted .
	 */
	
	public String getPlanResultRowClasses()
	{
		return "rowOdd,rowEven";
	}


	
	/**
	 * Sorter for planResult table.
	 */
	protected SortHelper planResultSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PlanResult table.
	 * @return the SortHelper object for the PlanResult table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPlanResultSorter() {
		return planResultSorter;
	}
	
    /**
	 * Data model for planResult table.
	 */
	protected List planResultTableModel = null;

    /**
	 * Returns the data model for the planResult table.
	 * @return the data model for the planResult table.
	 */
	public List getPlanResultTableModel()
	{	
		List valuesBO = getPlanResults().getPlanResult();

		// Build a new list so sorting doesn't affect business object.
		planResultTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			planResultTableModel.add(valuesBO.get(i));
		}

		// Sort list
		planResultSorter.sort(planResultTableModel);

		return planResultTableModel;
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