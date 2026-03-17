package com.csc.fsg.life.webapp.bw.hierarchy;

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
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchySourceInfo;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyOfficeSearchResult;




/**
 * Basic backing bean for the PhysicalHierarchyAssignAgencies event.
 */
@SuppressWarnings("unused")
public class PhysicalHierarchyAssignAgenciesBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PhysicalHierarchyAssignAgencies";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** PhysicalHierarchySourceInfo Business Object. */
	protected PhysicalHierarchySourceInfo physicalHierarchySourceInfo;
	
	/** List supporting table for object PhysicalHierarchyOfficeSearchResult. */
	protected List physicalHierarchyOfficeSearchResult = new ArrayList();

	/** Presentation only field for property allSelected. */
	protected String allSelected;

	
	/** Presentation only field for property effDate. */
	protected Date effDate;

	
	/** Presentation only field for property companyName. */
	protected String companyName;

	
	/** Presentation only field for property selectAll. */
	protected boolean selectAll;

	
	/** Presentation only field for property officeID. */
	protected String officeID;

	
	/** Presentation only field for property name. */
	protected String name;

	
	/** Presentation only field for property effDt. */
	protected Date effDt;

	
	/** Presentation only field for property termDate. */
	protected Date termDate;

	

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
		
		physicalHierarchySourceInfo = (PhysicalHierarchySourceInfo)initObject(physicalHierarchySourceInfo, PhysicalHierarchySourceInfo.class);

		setInitialized(true);	
	}


	/**
	 * Returns the PhysicalHierarchySourceInfo business object.
	 * @return the PhysicalHierarchySourceInfo business object.
	 * @see #setPhysicalHierarchySourceInfo
	 */
	public PhysicalHierarchySourceInfo getPhysicalHierarchySourceInfo() {
		return physicalHierarchySourceInfo;
	}
	
	/**
	 * Sets the PhysicalHierarchySourceInfo business object.
	 * @param physicalHierarchySourceInfo the new value for the PhysicalHierarchySourceInfo business object.
	 * @see #getPhysicalHierarchySourceInfo
	 */
	public void setPhysicalHierarchySourceInfo(PhysicalHierarchySourceInfo physicalHierarchySourceInfo) {
		this.physicalHierarchySourceInfo = physicalHierarchySourceInfo;
	}

	/**
	 * Returns the list of PhysicalHierarchyOfficeSearchResult objects. 
	 * @return the list of PhysicalHierarchyOfficeSearchResult objects. 
	 */
	public List getPhysicalHierarchyOfficeSearchResult() {
		return physicalHierarchyOfficeSearchResult;
	}

	/**
	 * Returns the AllSelected presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AllSelected presentation only field.
	 * @see #setAllSelected
	 */
	public String getAllSelected()
	{
		return allSelected;
	}
		
	/**
	 * Sets the AllSelected presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AllSelected presentation only field.
	 * @see #getAllSelected
	 */
	public void setAllSelected(String value) {
		allSelected = value;
	}

	/**
	 * Returns the EffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffDate presentation only field.
	 * @see #setEffDate
	 */
	public Date getEffDate()
	{
		return effDate;
	}
		
	/**
	 * Sets the EffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffDate presentation only field.
	 * @see #getEffDate
	 */
	public void setEffDate(Date value) {
		effDate = value;
	}

	/**
	 * Returns the CompanyName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompanyName presentation only field.
	 * @see #setCompanyName
	 */
	public String getCompanyName()
	{
		return companyName;
	}
		
	/**
	 * Sets the CompanyName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompanyName presentation only field.
	 * @see #getCompanyName
	 */
	public void setCompanyName(String value) {
		companyName = value;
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
	 * Returns the OfficeID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OfficeID presentation only field.
	 * @see #setOfficeID
	 */
	public String getOfficeID()
	{
		return officeID;
	}
		
	/**
	 * Sets the OfficeID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OfficeID presentation only field.
	 * @see #getOfficeID
	 */
	public void setOfficeID(String value) {
		officeID = value;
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
	 * Returns the EffDt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffDt presentation only field.
	 * @see #setEffDt
	 */
	public Date getEffDt()
	{
		return effDt;
	}
		
	/**
	 * Sets the EffDt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffDt presentation only field.
	 * @see #getEffDt
	 */
	public void setEffDt(Date value) {
		effDt = value;
	}

	/**
	 * Returns the TermDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TermDate presentation only field.
	 * @see #setTermDate
	 */
	public Date getTermDate()
	{
		return termDate;
	}
		
	/**
	 * Sets the TermDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TermDate presentation only field.
	 * @see #getTermDate
	 */
	public void setTermDate(Date value) {
		termDate = value;
	}



    /**
	 * Returns the JSF UI component for the PhysicalHierarchyOfficeSearchResult table.
	 * @return the JSF UI component for the PhysicalHierarchyOfficeSearchResult table.
	 */
	public CustomHtmlDataTable getPhysicalHierarchyOfficeSearchResultTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PhysicalHierarchyOfficeSearchResult"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPhysicalHierarchyOfficeSearchResultColumnClasses()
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
	 * Selected rows for physicalHierarchyOfficeSearchResult table.
	 */
	private String physicalHierarchyOfficeSearchResultSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PhysicalHierarchyOfficeSearchResult table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPhysicalHierarchyOfficeSearchResultSelectedRows
	 */
		public String getPhysicalHierarchyOfficeSearchResultSelectedRows() {
		return physicalHierarchyOfficeSearchResultSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void physicalHierarchyOfficeSearchResultClearSelectedRows(ActionEvent e) {
		//physicalHierarchyOfficeSearchResultSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PhysicalHierarchyOfficeSearchResult table. 
	 * @param value the new selected rows.
	 * @see #getPhysicalHierarchyOfficeSearchResultSelectedRows
	 */
	public void setPhysicalHierarchyOfficeSearchResultSelectedRows(String value) {
		physicalHierarchyOfficeSearchResultSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table physicalHierarchyOfficeSearchResult.
	 * @return the selected object from table physicalHierarchyOfficeSearchResult.
	 */
	protected PhysicalHierarchyOfficeSearchResult getPhysicalHierarchyOfficeSearchResultSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPhysicalHierarchyOfficeSearchResultSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PhysicalHierarchyOfficeSearchResult) physicalHierarchyOfficeSearchResultTableModel.get(Integer.parseInt(rowIndex));
	}

	private int physicalHierarchyOfficeSearchResultDataScrollerPage = 1;
    
    public int getPhysicalHierarchyOfficeSearchResultDataScrollerPage() {
    	return physicalHierarchyOfficeSearchResultDataScrollerPage;
    }
    
    public void setPhysicalHierarchyOfficeSearchResultDataScrollerPage(int page) {
    	this.physicalHierarchyOfficeSearchResultDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void physicalHierarchyOfficeSearchResultDataClearSelectedPage() {
    	physicalHierarchyOfficeSearchResultDataScrollerPage = 1;
    }
    
    /**
     *	Set the PhysicalHierarchyOfficeSearchResultDataScroller to the last page.
     */
    public void setPhysicalHierarchyOfficeSearchResultDataScrollerToLastPage()
    {
    	getPhysicalHierarchyOfficeSearchResultTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for physicalHierarchyOfficeSearchResult table.
	 */
	protected SortHelper physicalHierarchyOfficeSearchResultSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PhysicalHierarchyOfficeSearchResult table.
	 * @return the SortHelper object for the PhysicalHierarchyOfficeSearchResult table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPhysicalHierarchyOfficeSearchResultSorter() {
		return physicalHierarchyOfficeSearchResultSorter;
	}
	
    /**
	 * Data model for physicalHierarchyOfficeSearchResult table.
	 */
	protected List physicalHierarchyOfficeSearchResultTableModel = null;

    /**
	 * Returns the data model for the physicalHierarchyOfficeSearchResult table.
	 * @return the data model for the physicalHierarchyOfficeSearchResult table.
	 */
	public List getPhysicalHierarchyOfficeSearchResultTableModel()
	{	
		List valuesBO = getPhysicalHierarchyOfficeSearchResult();

		// Build a new list so sorting doesn't affect business object.
		physicalHierarchyOfficeSearchResultTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			physicalHierarchyOfficeSearchResultTableModel.add(valuesBO.get(i));
		}

		// Sort list
		physicalHierarchyOfficeSearchResultSorter.sort(physicalHierarchyOfficeSearchResultTableModel);

		return physicalHierarchyOfficeSearchResultTableModel;
	}
	

	/**
	 * Build list of choices for physicalHierarchySourceInfoSourceInfoState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPhysicalHierarchySourceInfoSourceInfoStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPhysicalHierarchySourceInfo(), "sourceInfoState", getPhysicalHierarchySourceInfo().getSourceInfoState());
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