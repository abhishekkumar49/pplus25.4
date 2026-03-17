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
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;




/**
 * Basic backing bean for the PreCalcCompensationHistory event.
 */
@SuppressWarnings("unused")
public class PreCalcCompensationHistoryBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PreCalcCompensationHistory";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** List supporting table for object AgthistModel. */
	protected List agthistModel = new ArrayList();

	/** Presentation only field for property scrollInstruction. */
	protected String scrollInstruction;

	
	/** Presentation only field for property searchTypeOption. */
	protected String searchTypeOption;

	
	/** Presentation only field for property dateSearchType. */
	protected String dateSearchType;

	
	/** Presentation only field for property startDate. */
	protected Date startDate;

	
	/** Presentation only field for property endDate. */
	protected Date endDate;

	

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
		searchTypeOption = SelectHelper.getDefaultValue(getUserContext(), "ProducerHistorySearchOptions");
		dateSearchType = SelectHelper.getDefaultValue(getUserContext(), "PendingPaySearchDateOptions");
		setInitialized(true);	
	}


	/**
	 * Returns the list of AgthistModel objects. 
	 * @return the list of AgthistModel objects. 
	 */
	public List getAgthistModel() {
		return agthistModel;
	}

	/**
	 * Returns the ScrollInstruction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ScrollInstruction presentation only field.
	 * @see #setScrollInstruction
	 */
	public String getScrollInstruction()
	{
		return scrollInstruction;
	}
		
	/**
	 * Sets the ScrollInstruction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ScrollInstruction presentation only field.
	 * @see #getScrollInstruction
	 */
	public void setScrollInstruction(String value) {
		scrollInstruction = value;
	}

	/**
	 * Returns the SearchTypeOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchTypeOption presentation only field.
	 * @see #setSearchTypeOption
	 */
	public String getSearchTypeOption()
	{
		return searchTypeOption;
	}
		
	/**
	 * Sets the SearchTypeOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchTypeOption presentation only field.
	 * @see #getSearchTypeOption
	 */
	public void setSearchTypeOption(String value) {
		searchTypeOption = value;
	}

	/**
	 * Returns the DateSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DateSearchType presentation only field.
	 * @see #setDateSearchType
	 */
	public String getDateSearchType()
	{
		return dateSearchType;
	}
		
	/**
	 * Sets the DateSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DateSearchType presentation only field.
	 * @see #getDateSearchType
	 */
	public void setDateSearchType(String value) {
		dateSearchType = value;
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
	 * Returns the JSF UI component for the AgthistModel table.
	 * @return the JSF UI component for the AgthistModel table.
	 */
	public CustomHtmlDataTable getAgthistModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AgthistModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgthistModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for agthistModel table.
	 */
	private String agthistModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgthistModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgthistModelSelectedRows
	 */
		public String getAgthistModelSelectedRows() {
		return agthistModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agthistModelClearSelectedRows(ActionEvent e) {
		//agthistModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgthistModel table. 
	 * @param value the new selected rows.
	 * @see #getAgthistModelSelectedRows
	 */
	public void setAgthistModelSelectedRows(String value) {
		agthistModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agthistModel.
	 * @return the selected object from table agthistModel.
	 */
	protected AgthistModel getAgthistModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgthistModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgthistModel) agthistModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int agthistModelDataScrollerPage = 1;
    
    public int getAgthistModelDataScrollerPage() {
    	return agthistModelDataScrollerPage;
    }
    
    public void setAgthistModelDataScrollerPage(int page) {
    	this.agthistModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agthistModelDataClearSelectedPage() {
    	agthistModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the AgthistModelDataScroller to the last page.
     */
    public void setAgthistModelDataScrollerToLastPage()
    {
    	getAgthistModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAgthistModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for agthistModel table.
	 */
	protected SortHelper agthistModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgthistModel table.
	 * @return the SortHelper object for the AgthistModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgthistModelSorter() {
		return agthistModelSorter;
	}
	
    /**
	 * Data model for agthistModel table.
	 */
	protected List agthistModelTableModel = null;

    /**
	 * Returns the data model for the agthistModel table.
	 * @return the data model for the agthistModel table.
	 */
	public List getAgthistModelTableModel()
	{	
		List valuesBO = getAgthistModel();

		// Build a new list so sorting doesn't affect business object.
		agthistModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agthistModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agthistModelSorter.sort(agthistModelTableModel);

		return agthistModelTableModel;
	}
	

	/**
	 * Build list of choices for searchTypeOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerHistorySearchOptions");
	}
	/**
	 * Build list of choices for dateSearchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDateSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PendingPaySearchDateOptions");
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