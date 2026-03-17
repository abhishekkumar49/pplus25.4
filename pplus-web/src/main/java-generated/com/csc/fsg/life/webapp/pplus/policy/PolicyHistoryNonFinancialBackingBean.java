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
import com.csc.fsg.life.pplus.producer.bo.NonFinancialEvents;
import com.csc.fsg.life.pplus.producer.bo.NonFinancialEventsOnlMaintHistOccursData;
import com.csc.fsg.life.pplus.arch.bo.NonFinancialHistoryRecord;
import com.csc.fsg.life.pplus.arch.bo.NonFinancialRecordList;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyHistoryNonFinancialService;

/**
 * Basic backing bean for the PolicyHistoryNonFinancial event.
 */
@SuppressWarnings("unused")
public class PolicyHistoryNonFinancialBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PolicyHistoryNonFinancial";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** NonFinancialHistoryRecord Business Object. */
	protected NonFinancialHistoryRecord nonFinancialHistoryRecord;
	
	/** Presentation only field for property searchType. */
	protected String searchType;

	
	/** Presentation only field for property userId. */
	protected String userId;

	
	/** Presentation only field for property startDate. */
	protected Date startDate;

	
	/** Presentation only field for property endDate. */
	protected Date endDate;

	
	/** Presentation only field for property histRecType. */
	protected String histRecType;

	
	/** Presentation only field for property fieldId. */
	protected String fieldId;

	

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
		
		nonFinancialHistoryRecord = (NonFinancialHistoryRecord)initObject(nonFinancialHistoryRecord, NonFinancialHistoryRecord.class);

		
		// Presentation only default values
		searchType = SelectHelper.getDefaultValue(getUserContext(), "ProducerHistorySearchOptions");
		histRecType = SelectHelper.getDefaultValue(getUserContext(), "PolicyNFHistoryType");
		fieldId = SelectHelper.getDefaultValue(getUserContext(), "avmFieldName");
		setInitialized(true);	
	}

	/**
	 * Gets the PolicyHistoryNonFinancialService business service.
	 * @return The service.
	 */
	public PolicyHistoryNonFinancialService getPolicyHistoryNonFinancialService() {
		return (PolicyHistoryNonFinancialService)getService("policyHistoryNonFinancialService");
	}

	/**
	 * Returns the NonFinancialHistoryRecord business object.
	 * @return the NonFinancialHistoryRecord business object.
	 * @see #setNonFinancialHistoryRecord
	 */
	public NonFinancialHistoryRecord getNonFinancialHistoryRecord() {
		return nonFinancialHistoryRecord;
	}
	
	/**
	 * Sets the NonFinancialHistoryRecord business object.
	 * @param nonFinancialHistoryRecord the new value for the NonFinancialHistoryRecord business object.
	 * @see #getNonFinancialHistoryRecord
	 */
	public void setNonFinancialHistoryRecord(NonFinancialHistoryRecord nonFinancialHistoryRecord) {
		this.nonFinancialHistoryRecord = nonFinancialHistoryRecord;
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
	 * Returns the UserId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the UserId presentation only field.
	 * @see #setUserId
	 */
	public String getUserId()
	{
		return userId;
	}
		
	/**
	 * Sets the UserId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the UserId presentation only field.
	 * @see #getUserId
	 */
	public void setUserId(String value) {
		userId = value;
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
	 * Returns the HistRecType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HistRecType presentation only field.
	 * @see #setHistRecType
	 */
	public String getHistRecType()
	{
		return histRecType;
	}
		
	/**
	 * Sets the HistRecType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HistRecType presentation only field.
	 * @see #getHistRecType
	 */
	public void setHistRecType(String value) {
		histRecType = value;
	}

	/**
	 * Returns the FieldId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FieldId presentation only field.
	 * @see #setFieldId
	 */
	public String getFieldId()
	{
		return fieldId;
	}
		
	/**
	 * Sets the FieldId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FieldId presentation only field.
	 * @see #getFieldId
	 */
	public void setFieldId(String value) {
		fieldId = value;
	}



    /**
	 * Returns the JSF UI component for the NonFinancialRecordList table.
	 * @return the JSF UI component for the NonFinancialRecordList table.
	 */
	public CustomHtmlDataTable getNonFinancialRecordListTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:NonFinancialRecordList"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getNonFinancialRecordListColumnClasses()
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

	/**
	 * Selected rows for nonFinancialRecordList table.
	 */
	private String nonFinancialRecordListSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the NonFinancialRecordList table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setNonFinancialRecordListSelectedRows
	 */
		public String getNonFinancialRecordListSelectedRows() {
		return nonFinancialRecordListSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void nonFinancialRecordListClearSelectedRows(ActionEvent e) {
		//nonFinancialRecordListSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the NonFinancialRecordList table. 
	 * @param value the new selected rows.
	 * @see #getNonFinancialRecordListSelectedRows
	 */
	public void setNonFinancialRecordListSelectedRows(String value) {
		nonFinancialRecordListSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table nonFinancialRecordList.
	 * @return the selected object from table nonFinancialRecordList.
	 */
	protected NonFinancialRecordList getNonFinancialRecordListSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getNonFinancialRecordListSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (NonFinancialRecordList) nonFinancialRecordListTableModel.get(Integer.parseInt(rowIndex));
	}

	private int nonFinancialRecordListDataScrollerPage = 1;
    
    public int getNonFinancialRecordListDataScrollerPage() {
    	return nonFinancialRecordListDataScrollerPage;
    }
    
    public void setNonFinancialRecordListDataScrollerPage(int page) {
    	this.nonFinancialRecordListDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void nonFinancialRecordListDataClearSelectedPage() {
    	nonFinancialRecordListDataScrollerPage = 1;
    }
    
    /**
     *	Set the NonFinancialRecordListDataScroller to the last page.
     */
    public void setNonFinancialRecordListDataScrollerToLastPage()
    {
    	getNonFinancialRecordListTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportNonFinancialRecordListData()
	{
		return "";
	}



	
	/**
	 * Sorter for nonFinancialRecordList table.
	 */
	protected SortHelper nonFinancialRecordListSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the NonFinancialRecordList table.
	 * @return the SortHelper object for the NonFinancialRecordList table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getNonFinancialRecordListSorter() {
		return nonFinancialRecordListSorter;
	}
	
    /**
	 * Data model for nonFinancialRecordList table.
	 */
	protected List nonFinancialRecordListTableModel = null;

    /**
	 * Returns the data model for the nonFinancialRecordList table.
	 * @return the data model for the nonFinancialRecordList table.
	 */
	public List getNonFinancialRecordListTableModel()
	{	
		List valuesBO = getNonFinancialHistoryRecord().getNonFinancialRecordList();

		// Build a new list so sorting doesn't affect business object.
		nonFinancialRecordListTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			nonFinancialRecordListTableModel.add(valuesBO.get(i));
		}

		// Sort list
		nonFinancialRecordListSorter.sort(nonFinancialRecordListTableModel);

		return nonFinancialRecordListTableModel;
	}
	

	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerHistorySearchOptions");
	}
	/**
	 * Build list of choices for histRecType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getHistRecTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PolicyNFHistoryType");
	}
	/**
	 * Build list of choices for fieldId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFieldIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "avmFieldName");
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