package com.csc.fsg.life.webapp.bw.formulabuilder;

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
import com.csc.fsg.life.bw.tablemanagement.bo.TableSearchResult;
import com.csc.fsg.life.bw.tablemanagement.bo.TableReturnValue;
import com.csc.fsg.life.bw.tablemanagement.bo.TableAccessCriteria;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariableData;




/**
 * Basic backing bean for the FormulaBuilderAssignTable event.
 */
@SuppressWarnings("unused")
public class FormulaBuilderAssignTableBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "FormulaBuilderAssignTable";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object TableSearchResult. */
	protected List tableSearchResult = new ArrayList();

	/** List supporting table for object FormulaVariableData. */
	protected List formulaVariableData = new ArrayList();

	/** Presentation only field for property tableId. */
	protected String tableId;

	
	/** Presentation only field for property tableName. */
	protected String tableName;

	
	/** Presentation only field for property tableReturnValueLabel. */
	protected String tableReturnValueLabel;

	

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
		

		setInitialized(true);	
	}


	/**
	 * Returns the list of TableSearchResult objects. 
	 * @return the list of TableSearchResult objects. 
	 */
	public List getTableSearchResult() {
		return tableSearchResult;
	}

	/**
	 * Returns the list of FormulaVariableData objects. 
	 * @return the list of FormulaVariableData objects. 
	 */
	public List getFormulaVariableData() {
		return formulaVariableData;
	}

	/**
	 * Returns the TableId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TableId presentation only field.
	 * @see #setTableId
	 */
	public String getTableId()
	{
		return tableId;
	}
		
	/**
	 * Sets the TableId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TableId presentation only field.
	 * @see #getTableId
	 */
	public void setTableId(String value) {
		tableId = value;
	}

	/**
	 * Returns the TableName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TableName presentation only field.
	 * @see #setTableName
	 */
	public String getTableName()
	{
		return tableName;
	}
		
	/**
	 * Sets the TableName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TableName presentation only field.
	 * @see #getTableName
	 */
	public void setTableName(String value) {
		tableName = value;
	}

	/**
	 * Returns the TableReturnValueLabel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TableReturnValueLabel presentation only field.
	 * @see #setTableReturnValueLabel
	 */
	public String getTableReturnValueLabel()
	{
		return tableReturnValueLabel;
	}
		
	/**
	 * Sets the TableReturnValueLabel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TableReturnValueLabel presentation only field.
	 * @see #getTableReturnValueLabel
	 */
	public void setTableReturnValueLabel(String value) {
		tableReturnValueLabel = value;
	}



    /**
	 * Returns the JSF UI component for the TableSearchResult table.
	 * @return the JSF UI component for the TableSearchResult table.
	 */
	public CustomHtmlDataTable getTableSearchResultTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:TableSearchResult"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTableSearchResultColumnClasses()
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
	 * Selected rows for tableSearchResult table.
	 */
	private String tableSearchResultSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the TableSearchResult table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setTableSearchResultSelectedRows
	 */
		public String getTableSearchResultSelectedRows() {
		return tableSearchResultSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void tableSearchResultClearSelectedRows(ActionEvent e) {
		//tableSearchResultSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the TableSearchResult table. 
	 * @param value the new selected rows.
	 * @see #getTableSearchResultSelectedRows
	 */
	public void setTableSearchResultSelectedRows(String value) {
		tableSearchResultSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table tableSearchResult.
	 * @return the selected object from table tableSearchResult.
	 */
	protected TableSearchResult getTableSearchResultSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getTableSearchResultSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (TableSearchResult) tableSearchResultTableModel.get(Integer.parseInt(rowIndex));
	}

	private int tableSearchResultDataScrollerPage = 1;
    
    public int getTableSearchResultDataScrollerPage() {
    	return tableSearchResultDataScrollerPage;
    }
    
    public void setTableSearchResultDataScrollerPage(int page) {
    	this.tableSearchResultDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void tableSearchResultDataClearSelectedPage() {
    	tableSearchResultDataScrollerPage = 1;
    }
    
    /**
     *	Set the TableSearchResultDataScroller to the last page.
     */
    public void setTableSearchResultDataScrollerToLastPage()
    {
    	getTableSearchResultTableComponent().gotoLastPage();
    }
    



	public String tableSearchResultGenerateCSVFile()
	{
		return "";
	}



	
	/**
	 * Sorter for tableSearchResult table.
	 */
	protected SortHelper tableSearchResultSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TableSearchResult table.
	 * @return the SortHelper object for the TableSearchResult table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTableSearchResultSorter() {
		return tableSearchResultSorter;
	}
	
    /**
	 * Data model for tableSearchResult table.
	 */
	protected List tableSearchResultTableModel = null;

    /**
	 * Returns the data model for the tableSearchResult table.
	 * @return the data model for the tableSearchResult table.
	 */
	public List getTableSearchResultTableModel()
	{	
		List valuesBO = getTableSearchResult();

		// Build a new list so sorting doesn't affect business object.
		tableSearchResultTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tableSearchResultTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tableSearchResultSorter.sort(tableSearchResultTableModel);

		return tableSearchResultTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the FormulaVariableData table.
	 * @return the JSF UI component for the FormulaVariableData table.
	 */
	public CustomHtmlDataTable getFormulaVariableDataTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:FormulaVariableData"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getFormulaVariableDataColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for formulaVariableData table.
	 */
	private String formulaVariableDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the FormulaVariableData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setFormulaVariableDataSelectedRows
	 */
		public String getFormulaVariableDataSelectedRows() {
		return formulaVariableDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void formulaVariableDataClearSelectedRows(ActionEvent e) {
		//formulaVariableDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the FormulaVariableData table. 
	 * @param value the new selected rows.
	 * @see #getFormulaVariableDataSelectedRows
	 */
	public void setFormulaVariableDataSelectedRows(String value) {
		formulaVariableDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table formulaVariableData.
	 * @return the selected object from table formulaVariableData.
	 */
	protected FormulaVariableData getFormulaVariableDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getFormulaVariableDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (FormulaVariableData) formulaVariableDataTableModel.get(Integer.parseInt(rowIndex));
	}

	private int formulaVariableDataDataScrollerPage = 1;
    
    public int getFormulaVariableDataDataScrollerPage() {
    	return formulaVariableDataDataScrollerPage;
    }
    
    public void setFormulaVariableDataDataScrollerPage(int page) {
    	this.formulaVariableDataDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void formulaVariableDataDataClearSelectedPage() {
    	formulaVariableDataDataScrollerPage = 1;
    }
    
    /**
     *	Set the FormulaVariableDataDataScroller to the last page.
     */
    public void setFormulaVariableDataDataScrollerToLastPage()
    {
    	getFormulaVariableDataTableComponent().gotoLastPage();
    }
    



	public String formulaVariableDataGenerateCSVFile()
	{
		return "";
	}



	
	/**
	 * Sorter for formulaVariableData table.
	 */
	protected SortHelper formulaVariableDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the FormulaVariableData table.
	 * @return the SortHelper object for the FormulaVariableData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getFormulaVariableDataSorter() {
		return formulaVariableDataSorter;
	}
	
    /**
	 * Data model for formulaVariableData table.
	 */
	protected List formulaVariableDataTableModel = null;

    /**
	 * Returns the data model for the formulaVariableData table.
	 * @return the data model for the formulaVariableData table.
	 */
	public List getFormulaVariableDataTableModel()
	{	
		List valuesBO = getFormulaVariableData();

		// Build a new list so sorting doesn't affect business object.
		formulaVariableDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			formulaVariableDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		formulaVariableDataSorter.sort(formulaVariableDataTableModel);

		return formulaVariableDataTableModel;
	}
	

	/**
	 * Build list of choices for tableReturnValueLabel.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTableReturnValueLabelOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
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