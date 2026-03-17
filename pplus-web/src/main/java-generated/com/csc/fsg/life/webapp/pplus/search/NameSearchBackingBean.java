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
import com.csc.fsg.life.pplus.arch.bo.NameSearch;
import com.csc.fsg.life.pplus.arch.bo.NameSearchSearchReturn;




/**
 * Basic backing bean for the NameSearch event.
 */
@SuppressWarnings("unused")
public class NameSearchBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "NameSearch";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** NameSearch Business Object. */
	protected NameSearch nameSearch;
	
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
		
		nameSearch = (NameSearch)initObject(nameSearch, NameSearch.class);

		setInitialized(true);	
	}


	/**
	 * Returns the NameSearch business object.
	 * @return the NameSearch business object.
	 * @see #setNameSearch
	 */
	public NameSearch getNameSearch() {
		return nameSearch;
	}
	
	/**
	 * Sets the NameSearch business object.
	 * @param nameSearch the new value for the NameSearch business object.
	 * @see #getNameSearch
	 */
	public void setNameSearch(NameSearch nameSearch) {
		this.nameSearch = nameSearch;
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
	 * Returns the JSF UI component for the NameSearchSearchReturn table.
	 * @return the JSF UI component for the NameSearchSearchReturn table.
	 */
	public CustomHtmlDataTable getNameSearchSearchReturnTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:NameSearchSearchReturn"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getNameSearchSearchReturnColumnClasses()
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
	 * Selected rows for nameSearchSearchReturn table.
	 */
	private String nameSearchSearchReturnSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the NameSearchSearchReturn table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setNameSearchSearchReturnSelectedRows
	 */
		public String getNameSearchSearchReturnSelectedRows() {
		return nameSearchSearchReturnSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void nameSearchSearchReturnClearSelectedRows(ActionEvent e) {
		//nameSearchSearchReturnSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the NameSearchSearchReturn table. 
	 * @param value the new selected rows.
	 * @see #getNameSearchSearchReturnSelectedRows
	 */
	public void setNameSearchSearchReturnSelectedRows(String value) {
		nameSearchSearchReturnSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table nameSearchSearchReturn.
	 * @return the selected object from table nameSearchSearchReturn.
	 */
	protected NameSearchSearchReturn getNameSearchSearchReturnSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getNameSearchSearchReturnSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (NameSearchSearchReturn) nameSearchSearchReturnTableModel.get(Integer.parseInt(rowIndex));
	}

	private int nameSearchSearchReturnDataScrollerPage = 1;
    
    public int getNameSearchSearchReturnDataScrollerPage() {
    	return nameSearchSearchReturnDataScrollerPage;
    }
    
    public void setNameSearchSearchReturnDataScrollerPage(int page) {
    	this.nameSearchSearchReturnDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void nameSearchSearchReturnDataClearSelectedPage() {
    	nameSearchSearchReturnDataScrollerPage = 1;
    }
    
    /**
     *	Set the NameSearchSearchReturnDataScroller to the last page.
     */
    public void setNameSearchSearchReturnDataScrollerToLastPage()
    {
    	getNameSearchSearchReturnTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportNameSearchSearchReturnData()
	{
		return "";
	}



	
	/**
	 * Sorter for nameSearchSearchReturn table.
	 */
	protected SortHelper nameSearchSearchReturnSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the NameSearchSearchReturn table.
	 * @return the SortHelper object for the NameSearchSearchReturn table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getNameSearchSearchReturnSorter() {
		return nameSearchSearchReturnSorter;
	}
	
    /**
	 * Data model for nameSearchSearchReturn table.
	 */
	protected List nameSearchSearchReturnTableModel = null;

    /**
	 * Returns the data model for the nameSearchSearchReturn table.
	 * @return the data model for the nameSearchSearchReturn table.
	 */
	public List getNameSearchSearchReturnTableModel()
	{	
		List valuesBO = getNameSearch().getNameSearchSearchReturn();

		// Build a new list so sorting doesn't affect business object.
		nameSearchSearchReturnTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			nameSearchSearchReturnTableModel.add(valuesBO.get(i));
		}

		// Sort list
		nameSearchSearchReturnSorter.sort(nameSearchSearchReturnTableModel);

		return nameSearchSearchReturnTableModel;
	}
	

	/**
	 * Build list of choices for pageName.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPageNameOptions()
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