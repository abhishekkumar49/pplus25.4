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
import com.csc.fsg.life.bw.hierarchy.bo.VirtualHierarchySourceInfo;
import com.csc.fsg.life.bw.hierarchy.bo.PhysicalHierarchyACRSearchResult;




/**
 * Basic backing bean for the VirtualHierarchyAssignAgreements event.
 */
@SuppressWarnings("unused")
public class VirtualHierarchyAssignAgreementsBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "VirtualHierarchyAssignAgreements";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** List supporting table for object PhysicalHierarchyACRSearchResult. */
	protected List physicalHierarchyACRSearchResult = new ArrayList();

	/** Presentation only field for property effectiveDate. */
	protected Date effectiveDate;

	
	/** Presentation only field for property companyName. */
	protected String companyName;

	
	/** Presentation only field for property agentID. */
	protected String agentID;

	
	/** Presentation only field for property selectAll. */
	protected boolean selectAll;

	
	/** Presentation only field for property id. */
	protected String id;

	
	/** Presentation only field for property profile. */
	protected String profile;

	
	/** Presentation only field for property hierLevel. */
	protected String hierLevel;

	
	/** Presentation only field for property effDt. */
	protected String effDt;

	
	/** Presentation only field for property termDate. */
	protected String termDate;

	
	/** Presentation only field for property contractType. */
	protected String contractType;

	
	/** Presentation only field for property supAgent. */
	protected String supAgent;

	
	/** Presentation only field for property supProfile. */
	protected String supProfile;

	
	/** Presentation only field for property positionType. */
	protected String positionType;

	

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
	 * Returns the list of PhysicalHierarchyACRSearchResult objects. 
	 * @return the list of PhysicalHierarchyACRSearchResult objects. 
	 */
	public List getPhysicalHierarchyACRSearchResult() {
		return physicalHierarchyACRSearchResult;
	}

	/**
	 * Returns the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffectiveDate presentation only field.
	 * @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return effectiveDate;
	}
		
	/**
	 * Sets the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffectiveDate presentation only field.
	 * @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value) {
		effectiveDate = value;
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
	 * Returns the AgentID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentID presentation only field.
	 * @see #setAgentID
	 */
	public String getAgentID()
	{
		return agentID;
	}
		
	/**
	 * Sets the AgentID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentID presentation only field.
	 * @see #getAgentID
	 */
	public void setAgentID(String value) {
		agentID = value;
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
	 * Returns the Id presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Id presentation only field.
	 * @see #setId
	 */
	public String getId()
	{
		return id;
	}
		
	/**
	 * Sets the Id presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Id presentation only field.
	 * @see #getId
	 */
	public void setId(String value) {
		id = value;
	}

	/**
	 * Returns the Profile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Profile presentation only field.
	 * @see #setProfile
	 */
	public String getProfile()
	{
		return profile;
	}
		
	/**
	 * Sets the Profile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Profile presentation only field.
	 * @see #getProfile
	 */
	public void setProfile(String value) {
		profile = value;
	}

	/**
	 * Returns the HierLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HierLevel presentation only field.
	 * @see #setHierLevel
	 */
	public String getHierLevel()
	{
		return hierLevel;
	}
		
	/**
	 * Sets the HierLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HierLevel presentation only field.
	 * @see #getHierLevel
	 */
	public void setHierLevel(String value) {
		hierLevel = value;
	}

	/**
	 * Returns the EffDt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffDt presentation only field.
	 * @see #setEffDt
	 */
	public String getEffDt()
	{
		return effDt;
	}
		
	/**
	 * Sets the EffDt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffDt presentation only field.
	 * @see #getEffDt
	 */
	public void setEffDt(String value) {
		effDt = value;
	}

	/**
	 * Returns the TermDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TermDate presentation only field.
	 * @see #setTermDate
	 */
	public String getTermDate()
	{
		return termDate;
	}
		
	/**
	 * Sets the TermDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TermDate presentation only field.
	 * @see #getTermDate
	 */
	public void setTermDate(String value) {
		termDate = value;
	}

	/**
	 * Returns the ContractType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ContractType presentation only field.
	 * @see #setContractType
	 */
	public String getContractType()
	{
		return contractType;
	}
		
	/**
	 * Sets the ContractType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ContractType presentation only field.
	 * @see #getContractType
	 */
	public void setContractType(String value) {
		contractType = value;
	}

	/**
	 * Returns the SupAgent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SupAgent presentation only field.
	 * @see #setSupAgent
	 */
	public String getSupAgent()
	{
		return supAgent;
	}
		
	/**
	 * Sets the SupAgent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SupAgent presentation only field.
	 * @see #getSupAgent
	 */
	public void setSupAgent(String value) {
		supAgent = value;
	}

	/**
	 * Returns the SupProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SupProfile presentation only field.
	 * @see #setSupProfile
	 */
	public String getSupProfile()
	{
		return supProfile;
	}
		
	/**
	 * Sets the SupProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SupProfile presentation only field.
	 * @see #getSupProfile
	 */
	public void setSupProfile(String value) {
		supProfile = value;
	}

	/**
	 * Returns the PositionType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PositionType presentation only field.
	 * @see #setPositionType
	 */
	public String getPositionType()
	{
		return positionType;
	}
		
	/**
	 * Sets the PositionType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PositionType presentation only field.
	 * @see #getPositionType
	 */
	public void setPositionType(String value) {
		positionType = value;
	}



    /**
	 * Returns the JSF UI component for the PhysicalHierarchyACRSearchResult table.
	 * @return the JSF UI component for the PhysicalHierarchyACRSearchResult table.
	 */
	public CustomHtmlDataTable getPhysicalHierarchyACRSearchResultTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PhysicalHierarchyACRSearchResult"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPhysicalHierarchyACRSearchResultColumnClasses()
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
	 * Selected rows for physicalHierarchyACRSearchResult table.
	 */
	private String physicalHierarchyACRSearchResultSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PhysicalHierarchyACRSearchResult table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPhysicalHierarchyACRSearchResultSelectedRows
	 */
		public String getPhysicalHierarchyACRSearchResultSelectedRows() {
		return physicalHierarchyACRSearchResultSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void physicalHierarchyACRSearchResultClearSelectedRows(ActionEvent e) {
		//physicalHierarchyACRSearchResultSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PhysicalHierarchyACRSearchResult table. 
	 * @param value the new selected rows.
	 * @see #getPhysicalHierarchyACRSearchResultSelectedRows
	 */
	public void setPhysicalHierarchyACRSearchResultSelectedRows(String value) {
		physicalHierarchyACRSearchResultSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table physicalHierarchyACRSearchResult.
	 * @return the selected object from table physicalHierarchyACRSearchResult.
	 */
	protected PhysicalHierarchyACRSearchResult getPhysicalHierarchyACRSearchResultSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPhysicalHierarchyACRSearchResultSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PhysicalHierarchyACRSearchResult) physicalHierarchyACRSearchResultTableModel.get(Integer.parseInt(rowIndex));
	}

	private int physicalHierarchyACRSearchResultDataScrollerPage = 1;
    
    public int getPhysicalHierarchyACRSearchResultDataScrollerPage() {
    	return physicalHierarchyACRSearchResultDataScrollerPage;
    }
    
    public void setPhysicalHierarchyACRSearchResultDataScrollerPage(int page) {
    	this.physicalHierarchyACRSearchResultDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void physicalHierarchyACRSearchResultDataClearSelectedPage() {
    	physicalHierarchyACRSearchResultDataScrollerPage = 1;
    }
    
    /**
     *	Set the PhysicalHierarchyACRSearchResultDataScroller to the last page.
     */
    public void setPhysicalHierarchyACRSearchResultDataScrollerToLastPage()
    {
    	getPhysicalHierarchyACRSearchResultTableComponent().gotoLastPage();
    }
    



	public String physicalHierarchyACRSearchResultGenerateCSVFile()
	{
		return "";
	}



	
	/**
	 * Sorter for physicalHierarchyACRSearchResult table.
	 */
	protected SortHelper physicalHierarchyACRSearchResultSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PhysicalHierarchyACRSearchResult table.
	 * @return the SortHelper object for the PhysicalHierarchyACRSearchResult table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPhysicalHierarchyACRSearchResultSorter() {
		return physicalHierarchyACRSearchResultSorter;
	}
	
    /**
	 * Data model for physicalHierarchyACRSearchResult table.
	 */
	protected List physicalHierarchyACRSearchResultTableModel = null;

    /**
	 * Returns the data model for the physicalHierarchyACRSearchResult table.
	 * @return the data model for the physicalHierarchyACRSearchResult table.
	 */
	public List getPhysicalHierarchyACRSearchResultTableModel()
	{	
		List valuesBO = getPhysicalHierarchyACRSearchResult();

		// Build a new list so sorting doesn't affect business object.
		physicalHierarchyACRSearchResultTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			physicalHierarchyACRSearchResultTableModel.add(valuesBO.get(i));
		}

		// Sort list
		physicalHierarchyACRSearchResultSorter.sort(physicalHierarchyACRSearchResultTableModel);

		return physicalHierarchyACRSearchResultTableModel;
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