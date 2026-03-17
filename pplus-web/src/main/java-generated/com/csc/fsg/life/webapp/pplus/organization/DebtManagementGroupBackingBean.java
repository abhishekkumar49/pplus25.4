package com.csc.fsg.life.webapp.pplus.organization;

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
import com.csc.fsg.life.pplus.arch.bo.RtrxTempModel;
import com.csc.fsg.life.pplus.arch.bo.AprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.MprAprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.DebtManagementGroupModel;
import com.csc.fsg.life.pplus.producer.bo.DebtManagementGroup;




/**
 * Basic backing bean for the DebtManagementGroup event.
 */
@SuppressWarnings("unused")
public class DebtManagementGroupBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "DebtManagementGroup";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object DebtManagementGroupModel. */
	protected List debtManagementGroupModel = new ArrayList();

	/** List supporting table for object MprAprAprpfModel. */
	protected List mprAprAprpfModel = new ArrayList();

	/** List supporting table for object AprAprpfModel. */
	protected List aprAprpfModel = new ArrayList();

	/** Presentation only field for property page. */
	protected String page;

	
	/** Presentation only field for property previousPage. */
	protected String previousPage;

	
	/** Presentation only field for property grpName. */
	protected String grpName;

	
	/** Presentation only field for property searchByNumber. */
	protected String searchByNumber;

	
	/** Presentation only field for property searchByName. */
	protected String searchByName;

	
	/** Presentation only field for property groupNumberDisplay. */
	protected String groupNumberDisplay;

	
	/** Presentation only field for property groupNameDisplay. */
	protected String groupNameDisplay;

	
	/** Presentation only field for property searchType. */
	protected String searchType;

	
	/** Presentation only field for property taxId. */
	protected String taxId;

	
	/** Presentation only field for property corpName. */
	protected String corpName;

	
	/** Presentation only field for property producerId. */
	protected String producerId;

	
	/** Presentation only field for property selectAll. */
	protected boolean selectAll;

	
	/** Presentation only field for property disabledRecordCount. */
	protected Long disabledRecordCount;

	
	/** Presentation only field for property totalRecordCount. */
	protected Long totalRecordCount;

	
	/** Presentation only field for property selectedRecordCount. */
	protected Long selectedRecordCount;

	
	/** Presentation only field for property selectAllClicked. */
	protected String selectAllClicked;

	
	/** Presentation only field for property selectedRecordsCount. */
	protected Long selectedRecordsCount;

	
	/** Presentation only field for property totalRecordsCount. */
	protected Long totalRecordsCount;

	
	/** Presentation only field for property totalRecordsRemoved. */
	protected Long totalRecordsRemoved;

	
	/** Presentation only field for property selectedGroupNumber. */
	protected String selectedGroupNumber;

	
	/** Presentation only field for property selectedGroupName. */
	protected String selectedGroupName;

	
	/** Presentation only field for property selectAllProducers. */
	protected boolean selectAllProducers;

	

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
		searchType = SelectHelper.getDefaultValue(getUserContext(), "DebtMgmtSearchType");
		setInitialized(true);	
	}


	/**
	 * Returns the list of DebtManagementGroupModel objects. 
	 * @return the list of DebtManagementGroupModel objects. 
	 */
	public List getDebtManagementGroupModel() {
		return debtManagementGroupModel;
	}

	/**
	 * Returns the list of MprAprAprpfModel objects. 
	 * @return the list of MprAprAprpfModel objects. 
	 */
	public List getMprAprAprpfModel() {
		return mprAprAprpfModel;
	}

	/**
	 * Returns the list of AprAprpfModel objects. 
	 * @return the list of AprAprpfModel objects. 
	 */
	public List getAprAprpfModel() {
		return aprAprpfModel;
	}

	/**
	 * Returns the Page presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Page presentation only field.
	 * @see #setPage
	 */
	public String getPage()
	{
		return page;
	}
		
	/**
	 * Sets the Page presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Page presentation only field.
	 * @see #getPage
	 */
	public void setPage(String value) {
		page = value;
	}

	/**
	 * Returns the PreviousPage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PreviousPage presentation only field.
	 * @see #setPreviousPage
	 */
	public String getPreviousPage()
	{
		return previousPage;
	}
		
	/**
	 * Sets the PreviousPage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PreviousPage presentation only field.
	 * @see #getPreviousPage
	 */
	public void setPreviousPage(String value) {
		previousPage = value;
	}

	/**
	 * Returns the GrpName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GrpName presentation only field.
	 * @see #setGrpName
	 */
	public String getGrpName()
	{
		return grpName;
	}
		
	/**
	 * Sets the GrpName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GrpName presentation only field.
	 * @see #getGrpName
	 */
	public void setGrpName(String value) {
		grpName = value;
	}

	/**
	 * Returns the SearchByNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchByNumber presentation only field.
	 * @see #setSearchByNumber
	 */
	public String getSearchByNumber()
	{
		return searchByNumber;
	}
		
	/**
	 * Sets the SearchByNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchByNumber presentation only field.
	 * @see #getSearchByNumber
	 */
	public void setSearchByNumber(String value) {
		searchByNumber = value;
	}

	/**
	 * Returns the SearchByName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchByName presentation only field.
	 * @see #setSearchByName
	 */
	public String getSearchByName()
	{
		return searchByName;
	}
		
	/**
	 * Sets the SearchByName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchByName presentation only field.
	 * @see #getSearchByName
	 */
	public void setSearchByName(String value) {
		searchByName = value;
	}

	/**
	 * Returns the GroupNumberDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GroupNumberDisplay presentation only field.
	 * @see #setGroupNumberDisplay
	 */
	public String getGroupNumberDisplay()
	{
		return groupNumberDisplay;
	}
		
	/**
	 * Sets the GroupNumberDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GroupNumberDisplay presentation only field.
	 * @see #getGroupNumberDisplay
	 */
	public void setGroupNumberDisplay(String value) {
		groupNumberDisplay = value;
	}

	/**
	 * Returns the GroupNameDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GroupNameDisplay presentation only field.
	 * @see #setGroupNameDisplay
	 */
	public String getGroupNameDisplay()
	{
		return groupNameDisplay;
	}
		
	/**
	 * Sets the GroupNameDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GroupNameDisplay presentation only field.
	 * @see #getGroupNameDisplay
	 */
	public void setGroupNameDisplay(String value) {
		groupNameDisplay = value;
	}

	/**
	 * Returns the SearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchType presentation only field.
	 * @see #setSearchType
	 */
	public String getSearchType()
	{
		return searchType;
	}
		
	/**
	 * Sets the SearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchType presentation only field.
	 * @see #getSearchType
	 */
	public void setSearchType(String value) {
		searchType = value;
	}

	/**
	 * Returns the TaxId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TaxId presentation only field.
	 * @see #setTaxId
	 */
	public String getTaxId()
	{
		return taxId;
	}
		
	/**
	 * Sets the TaxId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TaxId presentation only field.
	 * @see #getTaxId
	 */
	public void setTaxId(String value) {
		taxId = value;
	}

	/**
	 * Returns the CorpName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CorpName presentation only field.
	 * @see #setCorpName
	 */
	public String getCorpName()
	{
		return corpName;
	}
		
	/**
	 * Sets the CorpName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CorpName presentation only field.
	 * @see #getCorpName
	 */
	public void setCorpName(String value) {
		corpName = value;
	}

	/**
	 * Returns the ProducerId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerId presentation only field.
	 * @see #setProducerId
	 */
	public String getProducerId()
	{
		return producerId;
	}
		
	/**
	 * Sets the ProducerId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerId presentation only field.
	 * @see #getProducerId
	 */
	public void setProducerId(String value) {
		producerId = value;
	}

	/**
	 * Returns the SelectAll presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectAll presentation only field.
	 * @see #setSelectAll
	 */
	public boolean getSelectAll()
	{
		return selectAll;
	}
		
	/**
	 * Sets the SelectAll presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectAll presentation only field.
	 * @see #getSelectAll
	 */
	public void setSelectAll(boolean value) {
		selectAll = value;
	}

	/**
	 * Returns the DisabledRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisabledRecordCount presentation only field.
	 * @see #setDisabledRecordCount
	 */
	public Long getDisabledRecordCount()
	{
		return disabledRecordCount;
	}
		
	/**
	 * Sets the DisabledRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisabledRecordCount presentation only field.
	 * @see #getDisabledRecordCount
	 */
	public void setDisabledRecordCount(Long value) {
		disabledRecordCount = value;
	}

	/**
	 * Returns the TotalRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalRecordCount presentation only field.
	 * @see #setTotalRecordCount
	 */
	public Long getTotalRecordCount()
	{
		return totalRecordCount;
	}
		
	/**
	 * Sets the TotalRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalRecordCount presentation only field.
	 * @see #getTotalRecordCount
	 */
	public void setTotalRecordCount(Long value) {
		totalRecordCount = value;
	}

	/**
	 * Returns the SelectedRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectedRecordCount presentation only field.
	 * @see #setSelectedRecordCount
	 */
	public Long getSelectedRecordCount()
	{
		return selectedRecordCount;
	}
		
	/**
	 * Sets the SelectedRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectedRecordCount presentation only field.
	 * @see #getSelectedRecordCount
	 */
	public void setSelectedRecordCount(Long value) {
		selectedRecordCount = value;
	}

	/**
	 * Returns the SelectAllClicked presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectAllClicked presentation only field.
	 * @see #setSelectAllClicked
	 */
	public String getSelectAllClicked()
	{
		return selectAllClicked;
	}
		
	/**
	 * Sets the SelectAllClicked presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectAllClicked presentation only field.
	 * @see #getSelectAllClicked
	 */
	public void setSelectAllClicked(String value) {
		selectAllClicked = value;
	}

	/**
	 * Returns the SelectedRecordsCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectedRecordsCount presentation only field.
	 * @see #setSelectedRecordsCount
	 */
	public Long getSelectedRecordsCount()
	{
		return selectedRecordsCount;
	}
		
	/**
	 * Sets the SelectedRecordsCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectedRecordsCount presentation only field.
	 * @see #getSelectedRecordsCount
	 */
	public void setSelectedRecordsCount(Long value) {
		selectedRecordsCount = value;
	}

	/**
	 * Returns the TotalRecordsCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalRecordsCount presentation only field.
	 * @see #setTotalRecordsCount
	 */
	public Long getTotalRecordsCount()
	{
		return totalRecordsCount;
	}
		
	/**
	 * Sets the TotalRecordsCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalRecordsCount presentation only field.
	 * @see #getTotalRecordsCount
	 */
	public void setTotalRecordsCount(Long value) {
		totalRecordsCount = value;
	}

	/**
	 * Returns the TotalRecordsRemoved presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalRecordsRemoved presentation only field.
	 * @see #setTotalRecordsRemoved
	 */
	public Long getTotalRecordsRemoved()
	{
		return totalRecordsRemoved;
	}
		
	/**
	 * Sets the TotalRecordsRemoved presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalRecordsRemoved presentation only field.
	 * @see #getTotalRecordsRemoved
	 */
	public void setTotalRecordsRemoved(Long value) {
		totalRecordsRemoved = value;
	}

	/**
	 * Returns the SelectedGroupNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectedGroupNumber presentation only field.
	 * @see #setSelectedGroupNumber
	 */
	public String getSelectedGroupNumber()
	{
		return selectedGroupNumber;
	}
		
	/**
	 * Sets the SelectedGroupNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectedGroupNumber presentation only field.
	 * @see #getSelectedGroupNumber
	 */
	public void setSelectedGroupNumber(String value) {
		selectedGroupNumber = value;
	}

	/**
	 * Returns the SelectedGroupName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectedGroupName presentation only field.
	 * @see #setSelectedGroupName
	 */
	public String getSelectedGroupName()
	{
		return selectedGroupName;
	}
		
	/**
	 * Sets the SelectedGroupName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectedGroupName presentation only field.
	 * @see #getSelectedGroupName
	 */
	public void setSelectedGroupName(String value) {
		selectedGroupName = value;
	}

	/**
	 * Returns the SelectAllProducers presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectAllProducers presentation only field.
	 * @see #setSelectAllProducers
	 */
	public boolean getSelectAllProducers()
	{
		return selectAllProducers;
	}
		
	/**
	 * Sets the SelectAllProducers presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectAllProducers presentation only field.
	 * @see #getSelectAllProducers
	 */
	public void setSelectAllProducers(boolean value) {
		selectAllProducers = value;
	}



    /**
	 * Returns the JSF UI component for the DebtManagementGroupModel table.
	 * @return the JSF UI component for the DebtManagementGroupModel table.
	 */
	public CustomHtmlDataTable getDebtManagementGroupModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:DebtManagementGroupModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getDebtManagementGroupModelColumnClasses()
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
	 * Selected rows for debtManagementGroupModel table.
	 */
	private String debtManagementGroupModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the DebtManagementGroupModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setDebtManagementGroupModelSelectedRows
	 */
		public String getDebtManagementGroupModelSelectedRows() {
		return debtManagementGroupModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void debtManagementGroupModelClearSelectedRows(ActionEvent e) {
		//debtManagementGroupModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the DebtManagementGroupModel table. 
	 * @param value the new selected rows.
	 * @see #getDebtManagementGroupModelSelectedRows
	 */
	public void setDebtManagementGroupModelSelectedRows(String value) {
		debtManagementGroupModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table debtManagementGroupModel.
	 * @return the selected object from table debtManagementGroupModel.
	 */
	protected DebtManagementGroupModel getDebtManagementGroupModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getDebtManagementGroupModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (DebtManagementGroupModel) debtManagementGroupModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int debtManagementGroupModelDataScrollerPage = 1;
    
    public int getDebtManagementGroupModelDataScrollerPage() {
    	return debtManagementGroupModelDataScrollerPage;
    }
    
    public void setDebtManagementGroupModelDataScrollerPage(int page) {
    	this.debtManagementGroupModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void debtManagementGroupModelDataClearSelectedPage() {
    	debtManagementGroupModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the DebtManagementGroupModelDataScroller to the last page.
     */
    public void setDebtManagementGroupModelDataScrollerToLastPage()
    {
    	getDebtManagementGroupModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for debtManagementGroupModel table.
	 */
	protected SortHelper debtManagementGroupModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the DebtManagementGroupModel table.
	 * @return the SortHelper object for the DebtManagementGroupModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getDebtManagementGroupModelSorter() {
		return debtManagementGroupModelSorter;
	}
	
    /**
	 * Data model for debtManagementGroupModel table.
	 */
	protected List debtManagementGroupModelTableModel = null;

    /**
	 * Returns the data model for the debtManagementGroupModel table.
	 * @return the data model for the debtManagementGroupModel table.
	 */
	public List getDebtManagementGroupModelTableModel()
	{	
		List valuesBO = getDebtManagementGroupModel();

		// Build a new list so sorting doesn't affect business object.
		debtManagementGroupModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			debtManagementGroupModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		debtManagementGroupModelSorter.sort(debtManagementGroupModelTableModel);

		return debtManagementGroupModelTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the AprAprpfModel table.
	 * @return the JSF UI component for the AprAprpfModel table.
	 */
	public CustomHtmlDataTable getAprAprpfModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AprAprpfModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAprAprpfModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int aprAprpfModelDataScrollerPage = 1;
    
    public int getAprAprpfModelDataScrollerPage() {
    	return aprAprpfModelDataScrollerPage;
    }
    
    public void setAprAprpfModelDataScrollerPage(int page) {
    	this.aprAprpfModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void aprAprpfModelDataClearSelectedPage() {
    	aprAprpfModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the AprAprpfModelDataScroller to the last page.
     */
    public void setAprAprpfModelDataScrollerToLastPage()
    {
    	getAprAprpfModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAprAprpfModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for aprAprpfModel table.
	 */
	protected SortHelper aprAprpfModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AprAprpfModel table.
	 * @return the SortHelper object for the AprAprpfModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAprAprpfModelSorter() {
		return aprAprpfModelSorter;
	}
	
    /**
	 * Data model for aprAprpfModel table.
	 */
	protected List aprAprpfModelTableModel = null;

    /**
	 * Returns the data model for the aprAprpfModel table.
	 * @return the data model for the aprAprpfModel table.
	 */
	public List getAprAprpfModelTableModel()
	{	
		List valuesBO = getAprAprpfModel();

		// Build a new list so sorting doesn't affect business object.
		aprAprpfModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			aprAprpfModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		aprAprpfModelSorter.sort(aprAprpfModelTableModel);

		return aprAprpfModelTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the MprAprAprpfModel table.
	 * @return the JSF UI component for the MprAprAprpfModel table.
	 */
	public CustomHtmlDataTable getMprAprAprpfModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:MprAprAprpfModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getMprAprAprpfModelColumnClasses()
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
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int mprAprAprpfModelDataScrollerPage = 1;
    
    public int getMprAprAprpfModelDataScrollerPage() {
    	return mprAprAprpfModelDataScrollerPage;
    }
    
    public void setMprAprAprpfModelDataScrollerPage(int page) {
    	this.mprAprAprpfModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void mprAprAprpfModelDataClearSelectedPage() {
    	mprAprAprpfModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the MprAprAprpfModelDataScroller to the last page.
     */
    public void setMprAprAprpfModelDataScrollerToLastPage()
    {
    	getMprAprAprpfModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for mprAprAprpfModel table.
	 */
	protected SortHelper mprAprAprpfModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the MprAprAprpfModel table.
	 * @return the SortHelper object for the MprAprAprpfModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getMprAprAprpfModelSorter() {
		return mprAprAprpfModelSorter;
	}
	
    /**
	 * Data model for mprAprAprpfModel table.
	 */
	protected List mprAprAprpfModelTableModel = null;

    /**
	 * Returns the data model for the mprAprAprpfModel table.
	 * @return the data model for the mprAprAprpfModel table.
	 */
	public List getMprAprAprpfModelTableModel()
	{	
		List valuesBO = getMprAprAprpfModel();

		// Build a new list so sorting doesn't affect business object.
		mprAprAprpfModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			mprAprAprpfModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		mprAprAprpfModelSorter.sort(mprAprAprpfModelTableModel);

		return mprAprAprpfModelTableModel;
	}
	

	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "DebtMgmtSearchType");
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