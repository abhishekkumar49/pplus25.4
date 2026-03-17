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
import com.csc.fsg.life.bw.plan.bo.Other;
import com.csc.fsg.life.bw.plan.bo.OtherConstraint;




/**
 * Basic backing bean for the AdditionalConstraints event.
 */
@SuppressWarnings("unused")
public class AdditionalConstraintsBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "AdditionalConstraints";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** Other Business Object. */
	protected Other other;
	
	/** Presentation only field for property fromPlanProd. */
	protected String fromPlanProd;

	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property otherConstraintsClass. */
	protected String otherConstraintsClass;

	
	/** Presentation only field for property otherConstraintsDisplay. */
	protected String otherConstraintsDisplay;

	
	/** Presentation only field for property otherConstraintsOper. */
	protected String otherConstraintsOper;

	
	/** Presentation only field for property otherConstraintsData. */
	protected String otherConstraintsData;

	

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
		
		other = (Other)initObject(other, Other.class);

		setInitialized(true);	
	}


	/**
	 * Returns the Other business object.
	 * @return the Other business object.
	 * @see #setOther
	 */
	public Other getOther() {
		return other;
	}
	
	/**
	 * Sets the Other business object.
	 * @param other the new value for the Other business object.
	 * @see #getOther
	 */
	public void setOther(Other other) {
		this.other = other;
	}

	/**
	 * Returns the FromPlanProd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FromPlanProd presentation only field.
	 * @see #setFromPlanProd
	 */
	public String getFromPlanProd()
	{
		return fromPlanProd;
	}
		
	/**
	 * Sets the FromPlanProd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FromPlanProd presentation only field.
	 * @see #getFromPlanProd
	 */
	public void setFromPlanProd(String value) {
		fromPlanProd = value;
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
	 * Returns the OtherConstraintsClass presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OtherConstraintsClass presentation only field.
	 * @see #setOtherConstraintsClass
	 */
	public String getOtherConstraintsClass()
	{
		return otherConstraintsClass;
	}
		
	/**
	 * Sets the OtherConstraintsClass presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OtherConstraintsClass presentation only field.
	 * @see #getOtherConstraintsClass
	 */
	public void setOtherConstraintsClass(String value) {
		otherConstraintsClass = value;
	}

	/**
	 * Returns the OtherConstraintsDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OtherConstraintsDisplay presentation only field.
	 * @see #setOtherConstraintsDisplay
	 */
	public String getOtherConstraintsDisplay()
	{
		return otherConstraintsDisplay;
	}
		
	/**
	 * Sets the OtherConstraintsDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OtherConstraintsDisplay presentation only field.
	 * @see #getOtherConstraintsDisplay
	 */
	public void setOtherConstraintsDisplay(String value) {
		otherConstraintsDisplay = value;
	}

	/**
	 * Returns the OtherConstraintsOper presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OtherConstraintsOper presentation only field.
	 * @see #setOtherConstraintsOper
	 */
	public String getOtherConstraintsOper()
	{
		return otherConstraintsOper;
	}
		
	/**
	 * Sets the OtherConstraintsOper presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OtherConstraintsOper presentation only field.
	 * @see #getOtherConstraintsOper
	 */
	public void setOtherConstraintsOper(String value) {
		otherConstraintsOper = value;
	}

	/**
	 * Returns the OtherConstraintsData presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OtherConstraintsData presentation only field.
	 * @see #setOtherConstraintsData
	 */
	public String getOtherConstraintsData()
	{
		return otherConstraintsData;
	}
		
	/**
	 * Sets the OtherConstraintsData presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OtherConstraintsData presentation only field.
	 * @see #getOtherConstraintsData
	 */
	public void setOtherConstraintsData(String value) {
		otherConstraintsData = value;
	}



    /**
	 * Returns the JSF UI component for the OtherConstraint table.
	 * @return the JSF UI component for the OtherConstraint table.
	 */
	public CustomHtmlDataTable getOtherConstraintTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:OtherConstraint"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getOtherConstraintColumnClasses()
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
	 * Selected rows for otherConstraint table.
	 */
	private String otherConstraintSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the OtherConstraint table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setOtherConstraintSelectedRows
	 */
		public String getOtherConstraintSelectedRows() {
		return otherConstraintSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void otherConstraintClearSelectedRows(ActionEvent e) {
		//otherConstraintSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the OtherConstraint table. 
	 * @param value the new selected rows.
	 * @see #getOtherConstraintSelectedRows
	 */
	public void setOtherConstraintSelectedRows(String value) {
		otherConstraintSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table otherConstraint.
	 * @return the selected object from table otherConstraint.
	 */
	protected OtherConstraint getOtherConstraintSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getOtherConstraintSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (OtherConstraint) otherConstraintTableModel.get(Integer.parseInt(rowIndex));
	}

	private int otherConstraintDataScrollerPage = 1;
    
    public int getOtherConstraintDataScrollerPage() {
    	return otherConstraintDataScrollerPage;
    }
    
    public void setOtherConstraintDataScrollerPage(int page) {
    	this.otherConstraintDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void otherConstraintDataClearSelectedPage() {
    	otherConstraintDataScrollerPage = 1;
    }
    
    /**
     *	Set the OtherConstraintDataScroller to the last page.
     */
    public void setOtherConstraintDataScrollerToLastPage()
    {
    	getOtherConstraintTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for otherConstraint table.
	 */
	protected SortHelper otherConstraintSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the OtherConstraint table.
	 * @return the SortHelper object for the OtherConstraint table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getOtherConstraintSorter() {
		return otherConstraintSorter;
	}
	
    /**
	 * Data model for otherConstraint table.
	 */
	protected List otherConstraintTableModel = null;

    /**
	 * Returns the data model for the otherConstraint table.
	 * @return the data model for the otherConstraint table.
	 */
	public List getOtherConstraintTableModel()
	{	
		List valuesBO = getOther().getOtherConstraint();

		// Build a new list so sorting doesn't affect business object.
		otherConstraintTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			otherConstraintTableModel.add(valuesBO.get(i));
		}

		// Sort list
		otherConstraintSorter.sort(otherConstraintTableModel);

		return otherConstraintTableModel;
	}
	

	/**
	 * Build list of choices for otherConstraintsClass.
	 * @return the list of choices.
	 */
	public List<SelectItem> getOtherConstraintsClassOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for otherConstraintsDisplay.
	 * @return the list of choices.
	 */
	public List<SelectItem> getOtherConstraintsDisplayOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for otherConstraintsOper.
	 * @return the list of choices.
	 */
	public List<SelectItem> getOtherConstraintsOperOptions()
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