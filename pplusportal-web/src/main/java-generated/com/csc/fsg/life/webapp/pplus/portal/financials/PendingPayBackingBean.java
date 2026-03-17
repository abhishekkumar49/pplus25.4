package com.csc.fsg.life.webapp.pplus.portal.financials;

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
import com.csc.fsg.life.webapp.pplus.portal.common.*;

// business objects
import com.csc.fsg.life.pplus.portal.arch.bo.ProducerPaymentRecords;
import com.csc.fsg.life.pplus.portal.arch.bo.ProducerPaymentRecordsApayOccursData;
import com.csc.fsg.life.pplus.portal.arch.bo.PolicySuggestions;




/**
 * Basic backing bean for the PendingPay event.
 */
@SuppressWarnings("unused")
public class PendingPayBackingBean 
    extends PPlusPortalBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PendingPay";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** ProducerPaymentRecords Business Object. */
	protected ProducerPaymentRecords producerPaymentRecords;
	
	/** Presentation only field for property searchType1. */
	protected String searchType1;

	
	/** Presentation only field for property searchType2. */
	protected String searchType2;

	
	/** Presentation only field for property dateSearchType. */
	protected String dateSearchType;

	
	/** Presentation only field for property startDate. */
	protected Date startDate;

	
	/** Presentation only field for property endDate. */
	protected Date endDate;

	
	/** Presentation only field for property policy. */
	protected SelectItem policy;

	
	/** Presentation only field for property agntPriAcctBal. */
	protected Double agntPriAcctBal;

	
	/** Presentation only field for property netPendPayBal. */
	protected Double netPendPayBal;

	
	/** Presentation only field for property nextPayDate. */
	protected Date nextPayDate;

	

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
		
		producerPaymentRecords = (ProducerPaymentRecords)initObject(producerPaymentRecords, ProducerPaymentRecords.class);

		
		// Presentation only default values
		searchType1 = SelectHelper.getDefaultValue(getUserContext(), "SearchOptionsPendingPay");
		searchType2 = SelectHelper.getDefaultValue(getUserContext(), "AgentPortalPendingPayLowLevelSearchOptions");
		dateSearchType = SelectHelper.getDefaultValue(getUserContext(), "PendingPaySearchDateOptions");
		setInitialized(true);	
	}


	/**
	 * Returns the ProducerPaymentRecords business object.
	 * @return the ProducerPaymentRecords business object.
	 * @see #setProducerPaymentRecords
	 */
	public ProducerPaymentRecords getProducerPaymentRecords() {
		return producerPaymentRecords;
	}
	
	/**
	 * Sets the ProducerPaymentRecords business object.
	 * @param producerPaymentRecords the new value for the ProducerPaymentRecords business object.
	 * @see #getProducerPaymentRecords
	 */
	public void setProducerPaymentRecords(ProducerPaymentRecords producerPaymentRecords) {
		this.producerPaymentRecords = producerPaymentRecords;
	}


	/**
	 * Returns the SearchType1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchType1 presentation only field.
	 * @see #setSearchType1
	 */
	public String getSearchType1()
	{
		return searchType1;
	}
		
	/**
	 * Sets the SearchType1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchType1 presentation only field.
	 * @see #getSearchType1
	 */
	public void setSearchType1(String value) {
		searchType1 = value;
	}

	/**
	 * Returns the SearchType2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchType2 presentation only field.
	 * @see #setSearchType2
	 */
	public String getSearchType2()
	{
		return searchType2;
	}
		
	/**
	 * Sets the SearchType2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchType2 presentation only field.
	 * @see #getSearchType2
	 */
	public void setSearchType2(String value) {
		searchType2 = value;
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
	 * Returns the Policy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Policy presentation only field.
	 * @see #setPolicy
	 */
	public SelectItem getPolicy()
	{
		return policy;
	}
		
	/**
	 * Sets the Policy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Policy presentation only field.
	 * @see #getPolicy
	 */
	public void setPolicy(SelectItem value) {
		policy = value;
	}

	/**
	 * Returns the AgntPriAcctBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgntPriAcctBal presentation only field.
	 * @see #setAgntPriAcctBal
	 */
	public Double getAgntPriAcctBal()
	{
		return agntPriAcctBal;
	}
		
	/**
	 * Sets the AgntPriAcctBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgntPriAcctBal presentation only field.
	 * @see #getAgntPriAcctBal
	 */
	public void setAgntPriAcctBal(Double value) {
		agntPriAcctBal = value;
	}

	/**
	 * Returns the NetPendPayBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NetPendPayBal presentation only field.
	 * @see #setNetPendPayBal
	 */
	public Double getNetPendPayBal()
	{
		return netPendPayBal;
	}
		
	/**
	 * Sets the NetPendPayBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NetPendPayBal presentation only field.
	 * @see #getNetPendPayBal
	 */
	public void setNetPendPayBal(Double value) {
		netPendPayBal = value;
	}

	/**
	 * Returns the NextPayDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NextPayDate presentation only field.
	 * @see #setNextPayDate
	 */
	public Date getNextPayDate()
	{
		return nextPayDate;
	}
		
	/**
	 * Sets the NextPayDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NextPayDate presentation only field.
	 * @see #getNextPayDate
	 */
	public void setNextPayDate(Date value) {
		nextPayDate = value;
	}



    /**
	 * Returns the JSF UI component for the ProducerPaymentRecordsApayOccursData table.
	 * @return the JSF UI component for the ProducerPaymentRecordsApayOccursData table.
	 */
	public CustomHtmlDataTable getProducerPaymentRecordsApayOccursDataTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ProducerPaymentRecordsApayOccursData"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getProducerPaymentRecordsApayOccursDataColumnClasses()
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
		buf.append("list-column-right,");
		buf.append("list-column-right,");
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
	 * Selected rows for producerPaymentRecordsApayOccursData table.
	 */
	private String producerPaymentRecordsApayOccursDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProducerPaymentRecordsApayOccursData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProducerPaymentRecordsApayOccursDataSelectedRows
	 */
		public String getProducerPaymentRecordsApayOccursDataSelectedRows() {
		return producerPaymentRecordsApayOccursDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void producerPaymentRecordsApayOccursDataClearSelectedRows(ActionEvent e) {
		//producerPaymentRecordsApayOccursDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProducerPaymentRecordsApayOccursData table. 
	 * @param value the new selected rows.
	 * @see #getProducerPaymentRecordsApayOccursDataSelectedRows
	 */
	public void setProducerPaymentRecordsApayOccursDataSelectedRows(String value) {
		producerPaymentRecordsApayOccursDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table producerPaymentRecordsApayOccursData.
	 * @return the selected object from table producerPaymentRecordsApayOccursData.
	 */
	protected ProducerPaymentRecordsApayOccursData getProducerPaymentRecordsApayOccursDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProducerPaymentRecordsApayOccursDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProducerPaymentRecordsApayOccursData) producerPaymentRecordsApayOccursDataTableModel.get(Integer.parseInt(rowIndex));
	}

	private int producerPaymentRecordsApayOccursDataDataScrollerPage = 1;
    
    public int getProducerPaymentRecordsApayOccursDataDataScrollerPage() {
    	return producerPaymentRecordsApayOccursDataDataScrollerPage;
    }
    
    public void setProducerPaymentRecordsApayOccursDataDataScrollerPage(int page) {
    	this.producerPaymentRecordsApayOccursDataDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void producerPaymentRecordsApayOccursDataDataClearSelectedPage() {
    	producerPaymentRecordsApayOccursDataDataScrollerPage = 1;
    }
    
    /**
     *	Set the ProducerPaymentRecordsApayOccursDataDataScroller to the last page.
     */
    public void setProducerPaymentRecordsApayOccursDataDataScrollerToLastPage()
    {
    	getProducerPaymentRecordsApayOccursDataTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportProducerPaymentRecordsApayOccursDataData()
	{
		return "";
	}



	
	/**
	 * Sorter for producerPaymentRecordsApayOccursData table.
	 */
	protected SortHelper producerPaymentRecordsApayOccursDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProducerPaymentRecordsApayOccursData table.
	 * @return the SortHelper object for the ProducerPaymentRecordsApayOccursData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProducerPaymentRecordsApayOccursDataSorter() {
		return producerPaymentRecordsApayOccursDataSorter;
	}
	
    /**
	 * Data model for producerPaymentRecordsApayOccursData table.
	 */
	protected List producerPaymentRecordsApayOccursDataTableModel = null;

    /**
	 * Returns the data model for the producerPaymentRecordsApayOccursData table.
	 * @return the data model for the producerPaymentRecordsApayOccursData table.
	 */
	public List getProducerPaymentRecordsApayOccursDataTableModel()
	{	
		List valuesBO = getProducerPaymentRecords().getProducerPaymentRecordsApayOccursData();

		// Build a new list so sorting doesn't affect business object.
		producerPaymentRecordsApayOccursDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			producerPaymentRecordsApayOccursDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		producerPaymentRecordsApayOccursDataSorter.sort(producerPaymentRecordsApayOccursDataTableModel);

		return producerPaymentRecordsApayOccursDataTableModel;
	}
	

	/**
	 * Build list of choices for searchType1.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchType1Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SearchOptionsPendingPay");
	}
	/**
	 * Build list of choices for searchType2.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchType2Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AgentPortalPendingPayLowLevelSearchOptions");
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
	 * Get a list of suggestions for policy.
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * the actual data.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with policy.   
	 */
	public List<SelectItem> getPolicySuggestions(String partialInput) {
		return new ArrayList<SelectItem>();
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