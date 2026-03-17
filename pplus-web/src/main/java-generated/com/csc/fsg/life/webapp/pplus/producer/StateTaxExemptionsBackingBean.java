package com.csc.fsg.life.webapp.pplus.producer;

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
import com.csc.fsg.life.pplus.arch.bo.StateTaxExemptionsModel;
import com.csc.fsg.life.pplus.producer.bo.StateTaxExemptions;




/**
 * Basic backing bean for the StateTaxExemptions event.
 */
@SuppressWarnings("unused")
public class StateTaxExemptionsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "StateTaxExemptions";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object StateTaxExemptionsModel. */
	protected List stateTaxExemptionsModel = new ArrayList();

	/** Presentation only field for property operations. */
	protected String operations;

	
	/** Presentation only field for property stateDisabling. */
	protected String stateDisabling;

	
	/** Presentation only field for property stateCodes. */
	protected String stateCodes;

	
	/** Presentation only field for property stateExemptIndicator. */
	protected boolean stateExemptIndicator;

	
	/** Presentation only field for property overridePercent. */
	protected Double overridePercent;

	
	/** Presentation only field for property exemptionTermination. */
	protected Date exemptionTermination;

	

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
		stateCodes = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		setInitialized(true);	
	}


	/**
	 * Returns the list of StateTaxExemptionsModel objects. 
	 * @return the list of StateTaxExemptionsModel objects. 
	 */
	public List getStateTaxExemptionsModel() {
		return stateTaxExemptionsModel;
	}

	/**
	 * Returns the Operations presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Operations presentation only field.
	 * @see #setOperations
	 */
	public String getOperations()
	{
		return operations;
	}
		
	/**
	 * Sets the Operations presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Operations presentation only field.
	 * @see #getOperations
	 */
	public void setOperations(String value) {
		operations = value;
	}

	/**
	 * Returns the StateDisabling presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StateDisabling presentation only field.
	 * @see #setStateDisabling
	 */
	public String getStateDisabling()
	{
		return stateDisabling;
	}
		
	/**
	 * Sets the StateDisabling presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StateDisabling presentation only field.
	 * @see #getStateDisabling
	 */
	public void setStateDisabling(String value) {
		stateDisabling = value;
	}

	/**
	 * Returns the StateCodes presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StateCodes presentation only field.
	 * @see #setStateCodes
	 */
	public String getStateCodes()
	{
		return stateCodes;
	}
		
	/**
	 * Sets the StateCodes presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StateCodes presentation only field.
	 * @see #getStateCodes
	 */
	public void setStateCodes(String value) {
		stateCodes = value;
	}

	/**
	 * Returns the StateExemptIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StateExemptIndicator presentation only field.
	 * @see #setStateExemptIndicator
	 */
	public boolean getStateExemptIndicator()
	{
		return stateExemptIndicator;
	}
		
	/**
	 * Sets the StateExemptIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StateExemptIndicator presentation only field.
	 * @see #getStateExemptIndicator
	 */
	public void setStateExemptIndicator(boolean value) {
		stateExemptIndicator = value;
	}

	/**
	 * Returns the OverridePercent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OverridePercent presentation only field.
	 * @see #setOverridePercent
	 */
	public Double getOverridePercent()
	{
		return overridePercent;
	}
		
	/**
	 * Sets the OverridePercent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OverridePercent presentation only field.
	 * @see #getOverridePercent
	 */
	public void setOverridePercent(Double value) {
		overridePercent = value;
	}

	/**
	 * Returns the ExemptionTermination presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExemptionTermination presentation only field.
	 * @see #setExemptionTermination
	 */
	public Date getExemptionTermination()
	{
		return exemptionTermination;
	}
		
	/**
	 * Sets the ExemptionTermination presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExemptionTermination presentation only field.
	 * @see #getExemptionTermination
	 */
	public void setExemptionTermination(Date value) {
		exemptionTermination = value;
	}



    /**
	 * Returns the JSF UI component for the StateTaxExemptionsModel table.
	 * @return the JSF UI component for the StateTaxExemptionsModel table.
	 */
	public CustomHtmlDataTable getStateTaxExemptionsModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:StateTaxExemptionsModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getStateTaxExemptionsModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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
	 * Selected rows for stateTaxExemptionsModel table.
	 */
	private String stateTaxExemptionsModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the StateTaxExemptionsModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setStateTaxExemptionsModelSelectedRows
	 */
		public String getStateTaxExemptionsModelSelectedRows() {
		return stateTaxExemptionsModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void stateTaxExemptionsModelClearSelectedRows(ActionEvent e) {
		//stateTaxExemptionsModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the StateTaxExemptionsModel table. 
	 * @param value the new selected rows.
	 * @see #getStateTaxExemptionsModelSelectedRows
	 */
	public void setStateTaxExemptionsModelSelectedRows(String value) {
		stateTaxExemptionsModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table stateTaxExemptionsModel.
	 * @return the selected object from table stateTaxExemptionsModel.
	 */
	protected StateTaxExemptionsModel getStateTaxExemptionsModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getStateTaxExemptionsModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (StateTaxExemptionsModel) stateTaxExemptionsModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int stateTaxExemptionsModelDataScrollerPage = 1;
    
    public int getStateTaxExemptionsModelDataScrollerPage() {
    	return stateTaxExemptionsModelDataScrollerPage;
    }
    
    public void setStateTaxExemptionsModelDataScrollerPage(int page) {
    	this.stateTaxExemptionsModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void stateTaxExemptionsModelDataClearSelectedPage() {
    	stateTaxExemptionsModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the StateTaxExemptionsModelDataScroller to the last page.
     */
    public void setStateTaxExemptionsModelDataScrollerToLastPage()
    {
    	getStateTaxExemptionsModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for stateTaxExemptionsModel table.
	 */
	protected SortHelper stateTaxExemptionsModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the StateTaxExemptionsModel table.
	 * @return the SortHelper object for the StateTaxExemptionsModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getStateTaxExemptionsModelSorter() {
		return stateTaxExemptionsModelSorter;
	}
	
    /**
	 * Data model for stateTaxExemptionsModel table.
	 */
	protected List stateTaxExemptionsModelTableModel = null;

    /**
	 * Returns the data model for the stateTaxExemptionsModel table.
	 * @return the data model for the stateTaxExemptionsModel table.
	 */
	public List getStateTaxExemptionsModelTableModel()
	{	
		List valuesBO = getStateTaxExemptionsModel();

		// Build a new list so sorting doesn't affect business object.
		stateTaxExemptionsModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			stateTaxExemptionsModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		stateTaxExemptionsModelSorter.sort(stateTaxExemptionsModelTableModel);

		return stateTaxExemptionsModelTableModel;
	}
	

	/**
	 * Build list of choices for stateCodes.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStateCodesOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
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