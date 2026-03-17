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
import com.csc.fsg.life.bw.formulabuilder.bo.Formula;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariable;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariableData;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaReturn;




/**
 * Basic backing bean for the FormulaBuilderGeneral event.
 */
@SuppressWarnings("unused")
public class FormulaBuilderGeneralBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "FormulaBuilderGeneral";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object FormulaVariableData. */
	protected List formulaVariableData = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property mainFormula. */
	protected String mainFormula;

	
	/** Presentation only field for property codingChangedManually. */
	protected String codingChangedManually;

	
	/** Presentation only field for property id. */
	protected String id;

	
	/** Presentation only field for property label. */
	protected String label;

	
	/** Presentation only field for property coding. */
	protected String coding;

	
	/** Presentation only field for property variable. */
	protected String variable;

	
	/** Presentation only field for property varLabel. */
	protected String varLabel;

	
	/** Presentation only field for property type. */
	protected String type;

	
	/** Presentation only field for property restype. */
	protected String restype;

	
	/** Presentation only field for property flowType. */
	protected String flowType;

	
	/** Presentation only field for property description. */
	protected String description;

	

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
	 * Returns the list of FormulaVariableData objects. 
	 * @return the list of FormulaVariableData objects. 
	 */
	public List getFormulaVariableData() {
		return formulaVariableData;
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
	 * Returns the MainFormula presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MainFormula presentation only field.
	 * @see #setMainFormula
	 */
	public String getMainFormula()
	{
		return mainFormula;
	}
		
	/**
	 * Sets the MainFormula presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MainFormula presentation only field.
	 * @see #getMainFormula
	 */
	public void setMainFormula(String value) {
		mainFormula = value;
	}

	/**
	 * Returns the CodingChangedManually presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CodingChangedManually presentation only field.
	 * @see #setCodingChangedManually
	 */
	public String getCodingChangedManually()
	{
		return codingChangedManually;
	}
		
	/**
	 * Sets the CodingChangedManually presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CodingChangedManually presentation only field.
	 * @see #getCodingChangedManually
	 */
	public void setCodingChangedManually(String value) {
		codingChangedManually = value;
	}

	/**
	 * Returns the Id presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Id presentation only field.
	 * @see #setId
	 */
	public String getId()
	{
		return id;
	}
		
	/**
	 * Sets the Id presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Id presentation only field.
	 * @see #getId
	 */
	public void setId(String value) {
		id = value;
	}

	/**
	 * Returns the Label presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Label presentation only field.
	 * @see #setLabel
	 */
	public String getLabel()
	{
		return label;
	}
		
	/**
	 * Sets the Label presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Label presentation only field.
	 * @see #getLabel
	 */
	public void setLabel(String value) {
		label = value;
	}

	/**
	 * Returns the Coding presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Coding presentation only field.
	 * @see #setCoding
	 */
	public String getCoding()
	{
		return coding;
	}
		
	/**
	 * Sets the Coding presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Coding presentation only field.
	 * @see #getCoding
	 */
	public void setCoding(String value) {
		coding = value;
	}

	/**
	 * Returns the Variable presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Variable presentation only field.
	 * @see #setVariable
	 */
	public String getVariable()
	{
		return variable;
	}
		
	/**
	 * Sets the Variable presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Variable presentation only field.
	 * @see #getVariable
	 */
	public void setVariable(String value) {
		variable = value;
	}

	/**
	 * Returns the VarLabel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the VarLabel presentation only field.
	 * @see #setVarLabel
	 */
	public String getVarLabel()
	{
		return varLabel;
	}
		
	/**
	 * Sets the VarLabel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the VarLabel presentation only field.
	 * @see #getVarLabel
	 */
	public void setVarLabel(String value) {
		varLabel = value;
	}

	/**
	 * Returns the Type presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Type presentation only field.
	 * @see #setType
	 */
	public String getType()
	{
		return type;
	}
		
	/**
	 * Sets the Type presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Type presentation only field.
	 * @see #getType
	 */
	public void setType(String value) {
		type = value;
	}

	/**
	 * Returns the Restype presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Restype presentation only field.
	 * @see #setRestype
	 */
	public String getRestype()
	{
		return restype;
	}
		
	/**
	 * Sets the Restype presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Restype presentation only field.
	 * @see #getRestype
	 */
	public void setRestype(String value) {
		restype = value;
	}

	/**
	 * Returns the FlowType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FlowType presentation only field.
	 * @see #setFlowType
	 */
	public String getFlowType()
	{
		return flowType;
	}
		
	/**
	 * Sets the FlowType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FlowType presentation only field.
	 * @see #getFlowType
	 */
	public void setFlowType(String value) {
		flowType = value;
	}

	/**
	 * Returns the Description presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Description presentation only field.
	 * @see #setDescription
	 */
	public String getDescription()
	{
		return description;
	}
		
	/**
	 * Sets the Description presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Description presentation only field.
	 * @see #getDescription
	 */
	public void setDescription(String value) {
		description = value;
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
	 * @return Comma-delimited list of CSS class names to be applied to each row.<br>
	 *         For tables featuring conditionally styled rows, this list 
	 *         has to be dynamically adjusted .
	 */
	
	public String getFormulaVariableDataRowClasses()
	{
		return "rowOdd,rowEven";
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
	 * Build list of choices for type.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for restype.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRestypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for flowType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFlowTypeOptions()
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