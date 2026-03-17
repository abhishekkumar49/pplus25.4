package com.csc.fsg.life.webapp.bw.planextractmanagement;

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
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractReturnHierList;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractPlanHierReturn;




/**
 * Basic backing bean for the PlanExtract event.
 */
@SuppressWarnings("unused")
public class PlanExtractBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PlanExtract";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** PlanExtractPlanHierReturn Business Object. */
	protected PlanExtractPlanHierReturn planExtractPlanHierReturn;
	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property effectiveDate. */
	protected Date effectiveDate;

	
	/** Presentation only field for property searchExtractId. */
	protected String searchExtractId;

	
	/** Presentation only field for property searchExtractName. */
	protected String searchExtractName;

	
	/** Presentation only field for property extractId. */
	protected String extractId;

	
	/** Presentation only field for property extractName. */
	protected String extractName;

	
	/** Presentation only field for property creationDate. */
	protected Date creationDate;

	
	/** Presentation only field for property terminationDate. */
	protected Date terminationDate;

	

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
		
		planExtractPlanHierReturn = (PlanExtractPlanHierReturn)initObject(planExtractPlanHierReturn, PlanExtractPlanHierReturn.class);

		setInitialized(true);	
	}


	/**
	 * Returns the PlanExtractPlanHierReturn business object.
	 * @return the PlanExtractPlanHierReturn business object.
	 * @see #setPlanExtractPlanHierReturn
	 */
	public PlanExtractPlanHierReturn getPlanExtractPlanHierReturn() {
		return planExtractPlanHierReturn;
	}
	
	/**
	 * Sets the PlanExtractPlanHierReturn business object.
	 * @param planExtractPlanHierReturn the new value for the PlanExtractPlanHierReturn business object.
	 * @see #getPlanExtractPlanHierReturn
	 */
	public void setPlanExtractPlanHierReturn(PlanExtractPlanHierReturn planExtractPlanHierReturn) {
		this.planExtractPlanHierReturn = planExtractPlanHierReturn;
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
	 * Returns the SearchExtractId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchExtractId presentation only field.
	 * @see #setSearchExtractId
	 */
	public String getSearchExtractId()
	{
		return searchExtractId;
	}
		
	/**
	 * Sets the SearchExtractId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchExtractId presentation only field.
	 * @see #getSearchExtractId
	 */
	public void setSearchExtractId(String value) {
		searchExtractId = value;
	}

	/**
	 * Returns the SearchExtractName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchExtractName presentation only field.
	 * @see #setSearchExtractName
	 */
	public String getSearchExtractName()
	{
		return searchExtractName;
	}
		
	/**
	 * Sets the SearchExtractName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchExtractName presentation only field.
	 * @see #getSearchExtractName
	 */
	public void setSearchExtractName(String value) {
		searchExtractName = value;
	}

	/**
	 * Returns the ExtractId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExtractId presentation only field.
	 * @see #setExtractId
	 */
	public String getExtractId()
	{
		return extractId;
	}
		
	/**
	 * Sets the ExtractId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExtractId presentation only field.
	 * @see #getExtractId
	 */
	public void setExtractId(String value) {
		extractId = value;
	}

	/**
	 * Returns the ExtractName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExtractName presentation only field.
	 * @see #setExtractName
	 */
	public String getExtractName()
	{
		return extractName;
	}
		
	/**
	 * Sets the ExtractName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExtractName presentation only field.
	 * @see #getExtractName
	 */
	public void setExtractName(String value) {
		extractName = value;
	}

	/**
	 * Returns the CreationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CreationDate presentation only field.
	 * @see #setCreationDate
	 */
	public Date getCreationDate()
	{
		return creationDate;
	}
		
	/**
	 * Sets the CreationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CreationDate presentation only field.
	 * @see #getCreationDate
	 */
	public void setCreationDate(Date value) {
		creationDate = value;
	}

	/**
	 * Returns the TerminationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TerminationDate presentation only field.
	 * @see #setTerminationDate
	 */
	public Date getTerminationDate()
	{
		return terminationDate;
	}
		
	/**
	 * Sets the TerminationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TerminationDate presentation only field.
	 * @see #getTerminationDate
	 */
	public void setTerminationDate(Date value) {
		terminationDate = value;
	}



    /**
	 * Returns the JSF UI component for the PlanExtractReturnHierList table.
	 * @return the JSF UI component for the PlanExtractReturnHierList table.
	 */
	public CustomHtmlDataTable getPlanExtractReturnHierListTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PlanExtractReturnHierList"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPlanExtractReturnHierListColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for planExtractReturnHierList table.
	 */
	private String planExtractReturnHierListSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PlanExtractReturnHierList table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPlanExtractReturnHierListSelectedRows
	 */
		public String getPlanExtractReturnHierListSelectedRows() {
		return planExtractReturnHierListSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void planExtractReturnHierListClearSelectedRows(ActionEvent e) {
		//planExtractReturnHierListSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PlanExtractReturnHierList table. 
	 * @param value the new selected rows.
	 * @see #getPlanExtractReturnHierListSelectedRows
	 */
	public void setPlanExtractReturnHierListSelectedRows(String value) {
		planExtractReturnHierListSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table planExtractReturnHierList.
	 * @return the selected object from table planExtractReturnHierList.
	 */
	protected PlanExtractReturnHierList getPlanExtractReturnHierListSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPlanExtractReturnHierListSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PlanExtractReturnHierList) planExtractReturnHierListTableModel.get(Integer.parseInt(rowIndex));
	}

	private int planExtractReturnHierListDataScrollerPage = 1;
    
    public int getPlanExtractReturnHierListDataScrollerPage() {
    	return planExtractReturnHierListDataScrollerPage;
    }
    
    public void setPlanExtractReturnHierListDataScrollerPage(int page) {
    	this.planExtractReturnHierListDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void planExtractReturnHierListDataClearSelectedPage() {
    	planExtractReturnHierListDataScrollerPage = 1;
    }
    
    /**
     *	Set the PlanExtractReturnHierListDataScroller to the last page.
     */
    public void setPlanExtractReturnHierListDataScrollerToLastPage()
    {
    	getPlanExtractReturnHierListTableComponent().gotoLastPage();
    }
    



	public String planExtractReturnHierListGenerateCSVFile()
	{
		return "";
	}


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each row.<br>
	 *         For tables featuring conditionally styled rows, this list 
	 *         has to be dynamically adjusted .
	 */
	
	public String getPlanExtractReturnHierListRowClasses()
	{
		return "rowOdd,rowEven";
	}


	
	/**
	 * Sorter for planExtractReturnHierList table.
	 */
	protected SortHelper planExtractReturnHierListSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PlanExtractReturnHierList table.
	 * @return the SortHelper object for the PlanExtractReturnHierList table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPlanExtractReturnHierListSorter() {
		return planExtractReturnHierListSorter;
	}
	
    /**
	 * Data model for planExtractReturnHierList table.
	 */
	protected List planExtractReturnHierListTableModel = null;

    /**
	 * Returns the data model for the planExtractReturnHierList table.
	 * @return the data model for the planExtractReturnHierList table.
	 */
	public List getPlanExtractReturnHierListTableModel()
	{	
		List valuesBO = getPlanExtractPlanHierReturn().getPlanExtractReturnHierList();

		// Build a new list so sorting doesn't affect business object.
		planExtractReturnHierListTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			planExtractReturnHierListTableModel.add(valuesBO.get(i));
		}

		// Sort list
		planExtractReturnHierListSorter.sort(planExtractReturnHierListTableModel);

		return planExtractReturnHierListTableModel;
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