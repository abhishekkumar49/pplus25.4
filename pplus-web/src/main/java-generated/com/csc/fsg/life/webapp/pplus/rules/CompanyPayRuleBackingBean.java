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
import com.csc.fsg.life.pplus.producer.bo.PayFrequencies;
import com.csc.fsg.life.pplus.producer.bo.PayFrequenciesMpayfreqInqReturnRec;
import com.csc.fsg.life.pplus.producer.bo.PayFrequency;
import com.csc.fsg.life.pplus.producer.bo.PayFrequencyTrx;
import com.csc.fsg.life.pplus.producer.bo.PayFrequencyTrxCalendarAppointedArea;



// business services
import com.csc.fsg.life.pplus.arch.service.CompanyPayRuleService;

/**
 * Basic backing bean for the CompanyPayRule event.
 */
@SuppressWarnings("unused")
public class CompanyPayRuleBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "CompanyPayRule";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** PayFrequencies Business Object. */
	protected PayFrequencies payFrequencies;
	
	/** PayFrequencyTrx Business Object. */
	protected PayFrequencyTrx payFrequencyTrx;
	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property frequencyDayRange. */
	protected String frequencyDayRange;

	
	/** Presentation only field for property calenderDateDisplayMode. */
	protected String calenderDateDisplayMode;

	
	/** Presentation only field for property calendarAppointedDate. */
	protected Date calendarAppointedDate;

	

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
		
		payFrequencies = (PayFrequencies)initObject(payFrequencies, PayFrequencies.class);
		payFrequencyTrx = (PayFrequencyTrx)initObject(payFrequencyTrx, PayFrequencyTrx.class);

		setInitialized(true);	
	}

	/**
	 * Gets the CompanyPayRuleService business service.
	 * @return The service.
	 */
	public CompanyPayRuleService getCompanyPayRuleService() {
		return (CompanyPayRuleService)getService("companyPayRuleService");
	}

	/**
	 * Returns the PayFrequencies business object.
	 * @return the PayFrequencies business object.
	 * @see #setPayFrequencies
	 */
	public PayFrequencies getPayFrequencies() {
		return payFrequencies;
	}
	
	/**
	 * Sets the PayFrequencies business object.
	 * @param payFrequencies the new value for the PayFrequencies business object.
	 * @see #getPayFrequencies
	 */
	public void setPayFrequencies(PayFrequencies payFrequencies) {
		this.payFrequencies = payFrequencies;
	}

	/**
	 * Returns the PayFrequencyTrx business object.
	 * @return the PayFrequencyTrx business object.
	 * @see #setPayFrequencyTrx
	 */
	public PayFrequencyTrx getPayFrequencyTrx() {
		return payFrequencyTrx;
	}
	
	/**
	 * Sets the PayFrequencyTrx business object.
	 * @param payFrequencyTrx the new value for the PayFrequencyTrx business object.
	 * @see #getPayFrequencyTrx
	 */
	public void setPayFrequencyTrx(PayFrequencyTrx payFrequencyTrx) {
		this.payFrequencyTrx = payFrequencyTrx;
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
	 * Returns the FrequencyDayRange presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FrequencyDayRange presentation only field.
	 * @see #setFrequencyDayRange
	 */
	public String getFrequencyDayRange()
	{
		return frequencyDayRange;
	}
		
	/**
	 * Sets the FrequencyDayRange presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FrequencyDayRange presentation only field.
	 * @see #getFrequencyDayRange
	 */
	public void setFrequencyDayRange(String value) {
		frequencyDayRange = value;
	}

	/**
	 * Returns the CalenderDateDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CalenderDateDisplayMode presentation only field.
	 * @see #setCalenderDateDisplayMode
	 */
	public String getCalenderDateDisplayMode()
	{
		return calenderDateDisplayMode;
	}
		
	/**
	 * Sets the CalenderDateDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CalenderDateDisplayMode presentation only field.
	 * @see #getCalenderDateDisplayMode
	 */
	public void setCalenderDateDisplayMode(String value) {
		calenderDateDisplayMode = value;
	}

	/**
	 * Returns the CalendarAppointedDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CalendarAppointedDate presentation only field.
	 * @see #setCalendarAppointedDate
	 */
	public Date getCalendarAppointedDate()
	{
		return calendarAppointedDate;
	}
		
	/**
	 * Sets the CalendarAppointedDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CalendarAppointedDate presentation only field.
	 * @see #getCalendarAppointedDate
	 */
	public void setCalendarAppointedDate(Date value) {
		calendarAppointedDate = value;
	}



    /**
	 * Returns the JSF UI component for the PayFrequenciesMpayfreqInqReturnRec table.
	 * @return the JSF UI component for the PayFrequenciesMpayfreqInqReturnRec table.
	 */
	public CustomHtmlDataTable getPayFrequenciesMpayfreqInqReturnRecTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PayFrequenciesMpayfreqInqReturnRec"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPayFrequenciesMpayfreqInqReturnRecColumnClasses()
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
	 * Selected rows for payFrequenciesMpayfreqInqReturnRec table.
	 */
	private String payFrequenciesMpayfreqInqReturnRecSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PayFrequenciesMpayfreqInqReturnRec table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPayFrequenciesMpayfreqInqReturnRecSelectedRows
	 */
		public String getPayFrequenciesMpayfreqInqReturnRecSelectedRows() {
		return payFrequenciesMpayfreqInqReturnRecSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void payFrequenciesMpayfreqInqReturnRecClearSelectedRows(ActionEvent e) {
		//payFrequenciesMpayfreqInqReturnRecSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PayFrequenciesMpayfreqInqReturnRec table. 
	 * @param value the new selected rows.
	 * @see #getPayFrequenciesMpayfreqInqReturnRecSelectedRows
	 */
	public void setPayFrequenciesMpayfreqInqReturnRecSelectedRows(String value) {
		payFrequenciesMpayfreqInqReturnRecSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table payFrequenciesMpayfreqInqReturnRec.
	 * @return the selected object from table payFrequenciesMpayfreqInqReturnRec.
	 */
	protected PayFrequenciesMpayfreqInqReturnRec getPayFrequenciesMpayfreqInqReturnRecSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPayFrequenciesMpayfreqInqReturnRecSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PayFrequenciesMpayfreqInqReturnRec) payFrequenciesMpayfreqInqReturnRecTableModel.get(Integer.parseInt(rowIndex));
	}

	private int payFrequenciesMpayfreqInqReturnRecDataScrollerPage = 1;
    
    public int getPayFrequenciesMpayfreqInqReturnRecDataScrollerPage() {
    	return payFrequenciesMpayfreqInqReturnRecDataScrollerPage;
    }
    
    public void setPayFrequenciesMpayfreqInqReturnRecDataScrollerPage(int page) {
    	this.payFrequenciesMpayfreqInqReturnRecDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void payFrequenciesMpayfreqInqReturnRecDataClearSelectedPage() {
    	payFrequenciesMpayfreqInqReturnRecDataScrollerPage = 1;
    }
    
    /**
     *	Set the PayFrequenciesMpayfreqInqReturnRecDataScroller to the last page.
     */
    public void setPayFrequenciesMpayfreqInqReturnRecDataScrollerToLastPage()
    {
    	getPayFrequenciesMpayfreqInqReturnRecTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for payFrequenciesMpayfreqInqReturnRec table.
	 */
	protected SortHelper payFrequenciesMpayfreqInqReturnRecSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PayFrequenciesMpayfreqInqReturnRec table.
	 * @return the SortHelper object for the PayFrequenciesMpayfreqInqReturnRec table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPayFrequenciesMpayfreqInqReturnRecSorter() {
		return payFrequenciesMpayfreqInqReturnRecSorter;
	}
	
    /**
	 * Data model for payFrequenciesMpayfreqInqReturnRec table.
	 */
	protected List payFrequenciesMpayfreqInqReturnRecTableModel = null;

    /**
	 * Returns the data model for the payFrequenciesMpayfreqInqReturnRec table.
	 * @return the data model for the payFrequenciesMpayfreqInqReturnRec table.
	 */
	public List getPayFrequenciesMpayfreqInqReturnRecTableModel()
	{	
		List valuesBO = getPayFrequencies().getPayFrequenciesMpayfreqInqReturnRec();

		// Build a new list so sorting doesn't affect business object.
		payFrequenciesMpayfreqInqReturnRecTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			payFrequenciesMpayfreqInqReturnRecTableModel.add(valuesBO.get(i));
		}

		// Sort list
		payFrequenciesMpayfreqInqReturnRecSorter.sort(payFrequenciesMpayfreqInqReturnRecTableModel);

		return payFrequenciesMpayfreqInqReturnRecTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the PayFrequencyTrxCalendarAppointedArea table.
	 * @return the JSF UI component for the PayFrequencyTrxCalendarAppointedArea table.
	 */
	public CustomHtmlDataTable getPayFrequencyTrxCalendarAppointedAreaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PayFrequencyTrxCalendarAppointedArea"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPayFrequencyTrxCalendarAppointedAreaColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for payFrequencyTrxCalendarAppointedArea table.
	 */
	private String payFrequencyTrxCalendarAppointedAreaSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PayFrequencyTrxCalendarAppointedArea table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPayFrequencyTrxCalendarAppointedAreaSelectedRows
	 */
		public String getPayFrequencyTrxCalendarAppointedAreaSelectedRows() {
		return payFrequencyTrxCalendarAppointedAreaSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void payFrequencyTrxCalendarAppointedAreaClearSelectedRows(ActionEvent e) {
		//payFrequencyTrxCalendarAppointedAreaSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PayFrequencyTrxCalendarAppointedArea table. 
	 * @param value the new selected rows.
	 * @see #getPayFrequencyTrxCalendarAppointedAreaSelectedRows
	 */
	public void setPayFrequencyTrxCalendarAppointedAreaSelectedRows(String value) {
		payFrequencyTrxCalendarAppointedAreaSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table payFrequencyTrxCalendarAppointedArea.
	 * @return the selected object from table payFrequencyTrxCalendarAppointedArea.
	 */
	protected PayFrequencyTrxCalendarAppointedArea getPayFrequencyTrxCalendarAppointedAreaSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPayFrequencyTrxCalendarAppointedAreaSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PayFrequencyTrxCalendarAppointedArea) payFrequencyTrxCalendarAppointedAreaTableModel.get(Integer.parseInt(rowIndex));
	}

	private int payFrequencyTrxCalendarAppointedAreaDataScrollerPage = 1;
    
    public int getPayFrequencyTrxCalendarAppointedAreaDataScrollerPage() {
    	return payFrequencyTrxCalendarAppointedAreaDataScrollerPage;
    }
    
    public void setPayFrequencyTrxCalendarAppointedAreaDataScrollerPage(int page) {
    	this.payFrequencyTrxCalendarAppointedAreaDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void payFrequencyTrxCalendarAppointedAreaDataClearSelectedPage() {
    	payFrequencyTrxCalendarAppointedAreaDataScrollerPage = 1;
    }
    
    /**
     *	Set the PayFrequencyTrxCalendarAppointedAreaDataScroller to the last page.
     */
    public void setPayFrequencyTrxCalendarAppointedAreaDataScrollerToLastPage()
    {
    	getPayFrequencyTrxCalendarAppointedAreaTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for payFrequencyTrxCalendarAppointedArea table.
	 */
	protected SortHelper payFrequencyTrxCalendarAppointedAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PayFrequencyTrxCalendarAppointedArea table.
	 * @return the SortHelper object for the PayFrequencyTrxCalendarAppointedArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPayFrequencyTrxCalendarAppointedAreaSorter() {
		return payFrequencyTrxCalendarAppointedAreaSorter;
	}
	
    /**
	 * Data model for payFrequencyTrxCalendarAppointedArea table.
	 */
	protected List payFrequencyTrxCalendarAppointedAreaTableModel = null;

    /**
	 * Returns the data model for the payFrequencyTrxCalendarAppointedArea table.
	 * @return the data model for the payFrequencyTrxCalendarAppointedArea table.
	 */
	public List getPayFrequencyTrxCalendarAppointedAreaTableModel()
	{	
		List valuesBO = getPayFrequencyTrx().getPayFrequencyTrxCalendarAppointedArea();

		// Build a new list so sorting doesn't affect business object.
		payFrequencyTrxCalendarAppointedAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			payFrequencyTrxCalendarAppointedAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		payFrequencyTrxCalendarAppointedAreaSorter.sort(payFrequencyTrxCalendarAppointedAreaTableModel);

		return payFrequencyTrxCalendarAppointedAreaTableModel;
	}
	

	/**
	 * Build list of choices for payFrequencyTrxFrequencyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayFrequencyTrxFrequencyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPayFrequencyTrx(), "frequencyCode", getPayFrequencyTrx().getFrequencyCode());
	}
	/**
	 * Build list of choices for payFrequencyTrxFrequencyValue.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayFrequencyTrxFrequencyValueOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPayFrequencyTrx(), "frequencyValue", getPayFrequencyTrx().getFrequencyValue());
	}
	protected String componentsToRerender;
	
	/**
	 * @return Comma-delimited list of components to be rerendered on submitting
	 *         the modal dialog.
	 */
	public String getComponentsToRerender() {	
		if(componentsToRerender == null || componentsToRerender.trim().equals(""))
			return ":mainform";
		return componentsToRerender;
	}
	
	/**
	 * Set the Comma-delimited list of components to be rerendered on submitting
	 * the modal dialog.
	 */
	public void setComponentsToRerender(String value) {
		componentsToRerender = value;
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