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
import com.csc.fsg.life.bw.formulabuilder.bo.ReturnFormula;
import com.csc.fsg.life.bw.formulabuilder.bo.ReturnPlans;




/**
 * Basic backing bean for the FormulaBuilderSearch event.
 */
@SuppressWarnings("unused")
public class FormulaBuilderSearchBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "FormulaBuilderSearch";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** List supporting table for object ReturnFormula. */
	protected List returnFormula = new ArrayList();

	/** List supporting table for object ReturnPlans. */
	protected List returnPlans = new ArrayList();

	/** Presentation only field for property criteria. */
	protected String criteria;

	
	/** Presentation only field for property name. */
	protected String name;

	
	/** Presentation only field for property planId. */
	protected String planId;

	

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
	 * Returns the list of ReturnFormula objects. 
	 * @return the list of ReturnFormula objects. 
	 */
	public List getReturnFormula() {
		return returnFormula;
	}

	/**
	 * Returns the list of ReturnPlans objects. 
	 * @return the list of ReturnPlans objects. 
	 */
	public List getReturnPlans() {
		return returnPlans;
	}

	/**
	 * Returns the Criteria presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Criteria presentation only field.
	 * @see #setCriteria
	 */
	public String getCriteria()
	{
		return criteria;
	}
		
	/**
	 * Sets the Criteria presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Criteria presentation only field.
	 * @see #getCriteria
	 */
	public void setCriteria(String value) {
		criteria = value;
	}

	/**
	 * Returns the Name presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Name presentation only field.
	 * @see #setName
	 */
	public String getName()
	{
		return name;
	}
		
	/**
	 * Sets the Name presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Name presentation only field.
	 * @see #getName
	 */
	public void setName(String value) {
		name = value;
	}

	/**
	 * Returns the PlanId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanId presentation only field.
	 * @see #setPlanId
	 */
	public String getPlanId()
	{
		return planId;
	}
		
	/**
	 * Sets the PlanId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanId presentation only field.
	 * @see #getPlanId
	 */
	public void setPlanId(String value) {
		planId = value;
	}



    /**
	 * Returns the JSF UI component for the ReturnFormula table.
	 * @return the JSF UI component for the ReturnFormula table.
	 */
	public CustomHtmlDataTable getReturnFormulaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ReturnFormula"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getReturnFormulaColumnClasses()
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
	 * Selected rows for returnFormula table.
	 */
	private String returnFormulaSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ReturnFormula table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setReturnFormulaSelectedRows
	 */
		public String getReturnFormulaSelectedRows() {
		return returnFormulaSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void returnFormulaClearSelectedRows(ActionEvent e) {
		//returnFormulaSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ReturnFormula table. 
	 * @param value the new selected rows.
	 * @see #getReturnFormulaSelectedRows
	 */
	public void setReturnFormulaSelectedRows(String value) {
		returnFormulaSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table returnFormula.
	 * @return the selected object from table returnFormula.
	 */
	protected ReturnFormula getReturnFormulaSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getReturnFormulaSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ReturnFormula) returnFormulaTableModel.get(Integer.parseInt(rowIndex));
	}

	private int returnFormulaDataScrollerPage = 1;
    
    public int getReturnFormulaDataScrollerPage() {
    	return returnFormulaDataScrollerPage;
    }
    
    public void setReturnFormulaDataScrollerPage(int page) {
    	this.returnFormulaDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void returnFormulaDataClearSelectedPage() {
    	returnFormulaDataScrollerPage = 1;
    }
    
    /**
     *	Set the ReturnFormulaDataScroller to the last page.
     */
    public void setReturnFormulaDataScrollerToLastPage()
    {
    	getReturnFormulaTableComponent().gotoLastPage();
    }
    



	public String returnFormulaGenerateCSVFile()
	{
		return "";
	}



	
	/**
	 * Sorter for returnFormula table.
	 */
	protected SortHelper returnFormulaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ReturnFormula table.
	 * @return the SortHelper object for the ReturnFormula table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getReturnFormulaSorter() {
		return returnFormulaSorter;
	}
	
    /**
	 * Data model for returnFormula table.
	 */
	protected List returnFormulaTableModel = null;

    /**
	 * Returns the data model for the returnFormula table.
	 * @return the data model for the returnFormula table.
	 */
	public List getReturnFormulaTableModel()
	{	
		List valuesBO = getReturnFormula();

		// Build a new list so sorting doesn't affect business object.
		returnFormulaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			returnFormulaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		returnFormulaSorter.sort(returnFormulaTableModel);

		return returnFormulaTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the ReturnPlans table.
	 * @return the JSF UI component for the ReturnPlans table.
	 */
	public CustomHtmlDataTable getReturnPlansTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ReturnPlans"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getReturnPlansColumnClasses()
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
	 * Selected rows for returnPlans table.
	 */
	private String returnPlansSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ReturnPlans table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setReturnPlansSelectedRows
	 */
		public String getReturnPlansSelectedRows() {
		return returnPlansSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void returnPlansClearSelectedRows(ActionEvent e) {
		//returnPlansSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ReturnPlans table. 
	 * @param value the new selected rows.
	 * @see #getReturnPlansSelectedRows
	 */
	public void setReturnPlansSelectedRows(String value) {
		returnPlansSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table returnPlans.
	 * @return the selected object from table returnPlans.
	 */
	protected ReturnPlans getReturnPlansSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getReturnPlansSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ReturnPlans) returnPlansTableModel.get(Integer.parseInt(rowIndex));
	}

	private int returnPlansDataScrollerPage = 1;
    
    public int getReturnPlansDataScrollerPage() {
    	return returnPlansDataScrollerPage;
    }
    
    public void setReturnPlansDataScrollerPage(int page) {
    	this.returnPlansDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void returnPlansDataClearSelectedPage() {
    	returnPlansDataScrollerPage = 1;
    }
    
    /**
     *	Set the ReturnPlansDataScroller to the last page.
     */
    public void setReturnPlansDataScrollerToLastPage()
    {
    	getReturnPlansTableComponent().gotoLastPage();
    }
    



	public String returnPlansGenerateCSVFile()
	{
		return "";
	}



	
	/**
	 * Sorter for returnPlans table.
	 */
	protected SortHelper returnPlansSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ReturnPlans table.
	 * @return the SortHelper object for the ReturnPlans table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getReturnPlansSorter() {
		return returnPlansSorter;
	}
	
    /**
	 * Data model for returnPlans table.
	 */
	protected List returnPlansTableModel = null;

    /**
	 * Returns the data model for the returnPlans table.
	 * @return the data model for the returnPlans table.
	 */
	public List getReturnPlansTableModel()
	{	
		List valuesBO = getReturnPlans();

		// Build a new list so sorting doesn't affect business object.
		returnPlansTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			returnPlansTableModel.add(valuesBO.get(i));
		}

		// Sort list
		returnPlansSorter.sort(returnPlansTableModel);

		return returnPlansTableModel;
	}
	

	/**
	 * Build list of choices for criteria.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCriteriaOptions()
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