package com.csc.fsg.life.webapp.pplus.rules;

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
import com.csc.fsg.life.pplus.arch.bo.CtltotModel;




/**
 * Basic backing bean for the ExternalTotals event.
 */
@SuppressWarnings("unused")
public class ExternalTotalsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ExternalTotals";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object CtltotModel. */
	protected List ctltotModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property processDte. */
	protected Date processDte;

	
	/** Presentation only field for property processFileId. */
	protected String processFileId;

	
	/** Presentation only field for property recordCount. */
	protected Long recordCount;

	
	/** Presentation only field for property regularAmount. */
	protected Double regularAmount;

	
	/** Presentation only field for property reversalAmount. */
	protected Double reversalAmount;

	
	/** Presentation only field for property lastChangeDte. */
	protected Date lastChangeDte;

	
	/** Presentation only field for property lastChgOperator. */
	protected String lastChgOperator;

	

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
		processFileId = SelectHelper.getDefaultValue(getUserContext(), "ProcessFile");
		setInitialized(true);	
	}


	/**
	 * Returns the list of CtltotModel objects. 
	 * @return the list of CtltotModel objects. 
	 */
	public List getCtltotModel() {
		return ctltotModel;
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
	 * Returns the ProcessDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessDte presentation only field.
	 * @see #setProcessDte
	 */
	public Date getProcessDte()
	{
		return processDte;
	}
		
	/**
	 * Sets the ProcessDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessDte presentation only field.
	 * @see #getProcessDte
	 */
	public void setProcessDte(Date value) {
		processDte = value;
	}

	/**
	 * Returns the ProcessFileId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessFileId presentation only field.
	 * @see #setProcessFileId
	 */
	public String getProcessFileId()
	{
		return processFileId;
	}
		
	/**
	 * Sets the ProcessFileId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessFileId presentation only field.
	 * @see #getProcessFileId
	 */
	public void setProcessFileId(String value) {
		processFileId = value;
	}

	/**
	 * Returns the RecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RecordCount presentation only field.
	 * @see #setRecordCount
	 */
	public Long getRecordCount()
	{
		return recordCount;
	}
		
	/**
	 * Sets the RecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RecordCount presentation only field.
	 * @see #getRecordCount
	 */
	public void setRecordCount(Long value) {
		recordCount = value;
	}

	/**
	 * Returns the RegularAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RegularAmount presentation only field.
	 * @see #setRegularAmount
	 */
	public Double getRegularAmount()
	{
		return regularAmount;
	}
		
	/**
	 * Sets the RegularAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RegularAmount presentation only field.
	 * @see #getRegularAmount
	 */
	public void setRegularAmount(Double value) {
		regularAmount = value;
	}

	/**
	 * Returns the ReversalAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReversalAmount presentation only field.
	 * @see #setReversalAmount
	 */
	public Double getReversalAmount()
	{
		return reversalAmount;
	}
		
	/**
	 * Sets the ReversalAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReversalAmount presentation only field.
	 * @see #getReversalAmount
	 */
	public void setReversalAmount(Double value) {
		reversalAmount = value;
	}

	/**
	 * Returns the LastChangeDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChangeDte presentation only field.
	 * @see #setLastChangeDte
	 */
	public Date getLastChangeDte()
	{
		return lastChangeDte;
	}
		
	/**
	 * Sets the LastChangeDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChangeDte presentation only field.
	 * @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value) {
		lastChangeDte = value;
	}

	/**
	 * Returns the LastChgOperator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChgOperator presentation only field.
	 * @see #setLastChgOperator
	 */
	public String getLastChgOperator()
	{
		return lastChgOperator;
	}
		
	/**
	 * Sets the LastChgOperator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChgOperator presentation only field.
	 * @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value) {
		lastChgOperator = value;
	}



    /**
	 * Returns the JSF UI component for the CtltotModel table.
	 * @return the JSF UI component for the CtltotModel table.
	 */
	public CustomHtmlDataTable getCtltotModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:CtltotModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getCtltotModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for ctltotModel table.
	 */
	private String ctltotModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the CtltotModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setCtltotModelSelectedRows
	 */
		public String getCtltotModelSelectedRows() {
		return ctltotModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void ctltotModelClearSelectedRows(ActionEvent e) {
		//ctltotModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the CtltotModel table. 
	 * @param value the new selected rows.
	 * @see #getCtltotModelSelectedRows
	 */
	public void setCtltotModelSelectedRows(String value) {
		ctltotModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table ctltotModel.
	 * @return the selected object from table ctltotModel.
	 */
	protected CtltotModel getCtltotModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getCtltotModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (CtltotModel) ctltotModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int ctltotModelDataScrollerPage = 1;
    
    public int getCtltotModelDataScrollerPage() {
    	return ctltotModelDataScrollerPage;
    }
    
    public void setCtltotModelDataScrollerPage(int page) {
    	this.ctltotModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void ctltotModelDataClearSelectedPage() {
    	ctltotModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the CtltotModelDataScroller to the last page.
     */
    public void setCtltotModelDataScrollerToLastPage()
    {
    	getCtltotModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for ctltotModel table.
	 */
	protected SortHelper ctltotModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the CtltotModel table.
	 * @return the SortHelper object for the CtltotModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCtltotModelSorter() {
		return ctltotModelSorter;
	}
	
    /**
	 * Data model for ctltotModel table.
	 */
	protected List ctltotModelTableModel = null;

    /**
	 * Returns the data model for the ctltotModel table.
	 * @return the data model for the ctltotModel table.
	 */
	public List getCtltotModelTableModel()
	{	
		List valuesBO = getCtltotModel();

		// Build a new list so sorting doesn't affect business object.
		ctltotModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			ctltotModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		ctltotModelSorter.sort(ctltotModelTableModel);

		return ctltotModelTableModel;
	}
	

	/**
	 * Build list of choices for processFileId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProcessFileIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProcessFile");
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