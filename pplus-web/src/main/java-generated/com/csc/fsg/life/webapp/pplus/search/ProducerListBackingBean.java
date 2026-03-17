package com.csc.fsg.life.webapp.pplus.search;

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
import com.csc.fsg.life.pplus.producer.bo.ProducerList;
import com.csc.fsg.life.pplus.producer.bo.ProducerListAgtList;




/**
 * Basic backing bean for the ProducerList event.
 */
@SuppressWarnings("unused")
public class ProducerListBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerList";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** ProducerList Business Object. */
	protected ProducerList producerList;
	
	/** Presentation only field for property pageName. */
	protected String pageName;

	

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
		
		producerList = (ProducerList)initObject(producerList, ProducerList.class);

		
		// Presentation only default values
		pageName = SelectHelper.getDefaultValue(getUserContext(), "ProducerTypeOfSearch");
		setInitialized(true);	
	}


	/**
	 * Returns the ProducerList business object.
	 * @return the ProducerList business object.
	 * @see #setProducerList
	 */
	public ProducerList getProducerList() {
		return producerList;
	}
	
	/**
	 * Sets the ProducerList business object.
	 * @param producerList the new value for the ProducerList business object.
	 * @see #getProducerList
	 */
	public void setProducerList(ProducerList producerList) {
		this.producerList = producerList;
	}

	/**
	 * Returns the PageName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PageName presentation only field.
	 * @see #setPageName
	 */
	public String getPageName()
	{
		return pageName;
	}
		
	/**
	 * Sets the PageName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PageName presentation only field.
	 * @see #getPageName
	 */
	public void setPageName(String value) {
		pageName = value;
	}



    /**
	 * Returns the JSF UI component for the ProducerListAgtList table.
	 * @return the JSF UI component for the ProducerListAgtList table.
	 */
	public CustomHtmlDataTable getProducerListAgtListTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ProducerListAgtList"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getProducerListAgtListColumnClasses()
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

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for producerListAgtList table.
	 */
	private String producerListAgtListSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProducerListAgtList table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProducerListAgtListSelectedRows
	 */
		public String getProducerListAgtListSelectedRows() {
		return producerListAgtListSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void producerListAgtListClearSelectedRows(ActionEvent e) {
		//producerListAgtListSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProducerListAgtList table. 
	 * @param value the new selected rows.
	 * @see #getProducerListAgtListSelectedRows
	 */
	public void setProducerListAgtListSelectedRows(String value) {
		producerListAgtListSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table producerListAgtList.
	 * @return the selected object from table producerListAgtList.
	 */
	protected ProducerListAgtList getProducerListAgtListSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProducerListAgtListSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProducerListAgtList) producerListAgtListTableModel.get(Integer.parseInt(rowIndex));
	}

	private int producerListAgtListDataScrollerPage = 1;
    
    public int getProducerListAgtListDataScrollerPage() {
    	return producerListAgtListDataScrollerPage;
    }
    
    public void setProducerListAgtListDataScrollerPage(int page) {
    	this.producerListAgtListDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void producerListAgtListDataClearSelectedPage() {
    	producerListAgtListDataScrollerPage = 1;
    }
    
    /**
     *	Set the ProducerListAgtListDataScroller to the last page.
     */
    public void setProducerListAgtListDataScrollerToLastPage()
    {
    	getProducerListAgtListTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportProducerListAgtListData()
	{
		return "";
	}



	
	/**
	 * Sorter for producerListAgtList table.
	 */
	protected SortHelper producerListAgtListSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProducerListAgtList table.
	 * @return the SortHelper object for the ProducerListAgtList table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProducerListAgtListSorter() {
		return producerListAgtListSorter;
	}
	
    /**
	 * Data model for producerListAgtList table.
	 */
	protected List producerListAgtListTableModel = null;

    /**
	 * Returns the data model for the producerListAgtList table.
	 * @return the data model for the producerListAgtList table.
	 */
	public List getProducerListAgtListTableModel()
	{	
		List valuesBO = getProducerList().getProducerListAgtList();

		// Build a new list so sorting doesn't affect business object.
		producerListAgtListTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			producerListAgtListTableModel.add(valuesBO.get(i));
		}

		// Sort list
		producerListAgtListSorter.sort(producerListAgtListTableModel);

		return producerListAgtListTableModel;
	}
	

	/**
	 * Build list of choices for pageName.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPageNameOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerTypeOfSearch");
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