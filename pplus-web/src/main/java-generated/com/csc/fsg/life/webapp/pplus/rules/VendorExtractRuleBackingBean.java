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
import com.csc.fsg.life.pplus.arch.bo.VenextModel;
import com.csc.fsg.life.pplus.arch.bo.VendorExtract;




/**
 * Basic backing bean for the VendorExtractRule event.
 */
@SuppressWarnings("unused")
public class VendorExtractRuleBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "VendorExtractRule";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object VenextModel. */
	protected List venextModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property vendorId. */
	protected String vendorId;

	
	/** Presentation only field for property extractFrequencyCode. */
	protected String extractFrequencyCode;

	
	/** Presentation only field for property extractType. */
	protected String extractType;

	
	/** Presentation only field for property nextExtractDate. */
	protected Date nextExtractDate;

	
	/** Presentation only field for property courseId. */
	protected String courseId;

	
	/** Presentation only field for property lastExtractDate. */
	protected Date lastExtractDate;

	
	/** Presentation only field for property vendorCourseId. */
	protected String vendorCourseId;

	
	/** Presentation only field for property lastChgOperator. */
	protected String lastChgOperator;

	
	/** Presentation only field for property lastChgDate. */
	protected Date lastChgDate;

	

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
		vendorId = SelectHelper.getDefaultValue(getUserContext(), "Vendor");
		extractFrequencyCode = SelectHelper.getDefaultValue(getUserContext(), "ExtractFrequency");
		extractType = SelectHelper.getDefaultValue(getUserContext(), "ExtractType");
		setInitialized(true);	
	}


	/**
	 * Returns the list of VenextModel objects. 
	 * @return the list of VenextModel objects. 
	 */
	public List getVenextModel() {
		return venextModel;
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
	 * Returns the VendorId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the VendorId presentation only field.
	 * @see #setVendorId
	 */
	public String getVendorId()
	{
		return vendorId;
	}
		
	/**
	 * Sets the VendorId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the VendorId presentation only field.
	 * @see #getVendorId
	 */
	public void setVendorId(String value) {
		vendorId = value;
	}

	/**
	 * Returns the ExtractFrequencyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExtractFrequencyCode presentation only field.
	 * @see #setExtractFrequencyCode
	 */
	public String getExtractFrequencyCode()
	{
		return extractFrequencyCode;
	}
		
	/**
	 * Sets the ExtractFrequencyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExtractFrequencyCode presentation only field.
	 * @see #getExtractFrequencyCode
	 */
	public void setExtractFrequencyCode(String value) {
		extractFrequencyCode = value;
	}

	/**
	 * Returns the ExtractType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExtractType presentation only field.
	 * @see #setExtractType
	 */
	public String getExtractType()
	{
		return extractType;
	}
		
	/**
	 * Sets the ExtractType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExtractType presentation only field.
	 * @see #getExtractType
	 */
	public void setExtractType(String value) {
		extractType = value;
	}

	/**
	 * Returns the NextExtractDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NextExtractDate presentation only field.
	 * @see #setNextExtractDate
	 */
	public Date getNextExtractDate()
	{
		return nextExtractDate;
	}
		
	/**
	 * Sets the NextExtractDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NextExtractDate presentation only field.
	 * @see #getNextExtractDate
	 */
	public void setNextExtractDate(Date value) {
		nextExtractDate = value;
	}

	/**
	 * Returns the CourseId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CourseId presentation only field.
	 * @see #setCourseId
	 */
	public String getCourseId()
	{
		return courseId;
	}
		
	/**
	 * Sets the CourseId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CourseId presentation only field.
	 * @see #getCourseId
	 */
	public void setCourseId(String value) {
		courseId = value;
	}

	/**
	 * Returns the LastExtractDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastExtractDate presentation only field.
	 * @see #setLastExtractDate
	 */
	public Date getLastExtractDate()
	{
		return lastExtractDate;
	}
		
	/**
	 * Sets the LastExtractDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastExtractDate presentation only field.
	 * @see #getLastExtractDate
	 */
	public void setLastExtractDate(Date value) {
		lastExtractDate = value;
	}

	/**
	 * Returns the VendorCourseId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the VendorCourseId presentation only field.
	 * @see #setVendorCourseId
	 */
	public String getVendorCourseId()
	{
		return vendorCourseId;
	}
		
	/**
	 * Sets the VendorCourseId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the VendorCourseId presentation only field.
	 * @see #getVendorCourseId
	 */
	public void setVendorCourseId(String value) {
		vendorCourseId = value;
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
	 * Returns the LastChgDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChgDate presentation only field.
	 * @see #setLastChgDate
	 */
	public Date getLastChgDate()
	{
		return lastChgDate;
	}
		
	/**
	 * Sets the LastChgDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChgDate presentation only field.
	 * @see #getLastChgDate
	 */
	public void setLastChgDate(Date value) {
		lastChgDate = value;
	}



    /**
	 * Returns the JSF UI component for the VenextModel table.
	 * @return the JSF UI component for the VenextModel table.
	 */
	public CustomHtmlDataTable getVenextModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:VenextModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getVenextModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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
	 * Selected rows for venextModel table.
	 */
	private String venextModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the VenextModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setVenextModelSelectedRows
	 */
		public String getVenextModelSelectedRows() {
		return venextModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void venextModelClearSelectedRows(ActionEvent e) {
		//venextModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the VenextModel table. 
	 * @param value the new selected rows.
	 * @see #getVenextModelSelectedRows
	 */
	public void setVenextModelSelectedRows(String value) {
		venextModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table venextModel.
	 * @return the selected object from table venextModel.
	 */
	protected VenextModel getVenextModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getVenextModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (VenextModel) venextModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int venextModelDataScrollerPage = 1;
    
    public int getVenextModelDataScrollerPage() {
    	return venextModelDataScrollerPage;
    }
    
    public void setVenextModelDataScrollerPage(int page) {
    	this.venextModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void venextModelDataClearSelectedPage() {
    	venextModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the VenextModelDataScroller to the last page.
     */
    public void setVenextModelDataScrollerToLastPage()
    {
    	getVenextModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for venextModel table.
	 */
	protected SortHelper venextModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the VenextModel table.
	 * @return the SortHelper object for the VenextModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getVenextModelSorter() {
		return venextModelSorter;
	}
	
    /**
	 * Data model for venextModel table.
	 */
	protected List venextModelTableModel = null;

    /**
	 * Returns the data model for the venextModel table.
	 * @return the data model for the venextModel table.
	 */
	public List getVenextModelTableModel()
	{	
		List valuesBO = getVenextModel();

		// Build a new list so sorting doesn't affect business object.
		venextModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			venextModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		venextModelSorter.sort(venextModelTableModel);

		return venextModelTableModel;
	}
	

	/**
	 * Build list of choices for vendorId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getVendorIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Vendor");
	}
	/**
	 * Build list of choices for extractFrequencyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getExtractFrequencyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ExtractFrequency");
	}
	/**
	 * Build list of choices for extractType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getExtractTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ExtractType");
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