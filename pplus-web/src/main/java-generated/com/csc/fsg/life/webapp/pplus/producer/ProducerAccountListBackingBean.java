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
import com.csc.fsg.life.pplus.arch.bo.PolhierPcrCovcommPolhies1Pcrs3Model;




/**
 * Basic backing bean for the ProducerAccountList event.
 */
@SuppressWarnings("unused")
public class ProducerAccountListBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerAccountList";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** List supporting table for object PolhierPcrCovcommPolhies1Pcrs3Model. */
	protected List polhierPcrCovcommPolhies1Pcrs3Model = new ArrayList();

	/** Presentation only field for property displayActivePolicy. */
	protected boolean displayActivePolicy;

	
	/** Presentation only field for property searchType. */
	protected String searchType;

	
	/** Presentation only field for property planCode. */
	protected String planCode;

	
	/** Presentation only field for property policyStatus. */
	protected String policyStatus;

	
	/** Presentation only field for property productLine. */
	protected String productLine;

	
	/** Presentation only field for property productGrouping. */
	protected String productGrouping;

	
	/** Presentation only field for property issueState. */
	protected String issueState;

	
	/** Presentation only field for property residentState. */
	protected String residentState;

	
	/** Presentation only field for property producerType. */
	protected String producerType;

	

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
		searchType = SelectHelper.getDefaultValue(getUserContext(), "ProducerPolicyListSearchOption");
		policyStatus = SelectHelper.getDefaultValue(getUserContext(), "PolicyStatus");
		productLine = SelectHelper.getDefaultValue(getUserContext(), "PRODUCT_LINE");
		productGrouping = SelectHelper.getDefaultValue(getUserContext(), "PRODUCT_GROUPING");
		issueState = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		residentState = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		producerType = SelectHelper.getDefaultValue(getUserContext(), "PolicyListProducerType");
		setInitialized(true);	
	}


	/**
	 * Returns the list of PolhierPcrCovcommPolhies1Pcrs3Model objects. 
	 * @return the list of PolhierPcrCovcommPolhies1Pcrs3Model objects. 
	 */
	public List getPolhierPcrCovcommPolhies1Pcrs3Model() {
		return polhierPcrCovcommPolhies1Pcrs3Model;
	}

	/**
	 * Returns the DisplayActivePolicy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisplayActivePolicy presentation only field.
	 * @see #setDisplayActivePolicy
	 */
	public boolean getDisplayActivePolicy()
	{
		return displayActivePolicy;
	}
		
	/**
	 * Sets the DisplayActivePolicy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisplayActivePolicy presentation only field.
	 * @see #getDisplayActivePolicy
	 */
	public void setDisplayActivePolicy(boolean value) {
		displayActivePolicy = value;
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
	 * Returns the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanCode presentation only field.
	 * @see #setPlanCode
	 */
	public String getPlanCode()
	{
		return planCode;
	}
		
	/**
	 * Sets the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanCode presentation only field.
	 * @see #getPlanCode
	 */
	public void setPlanCode(String value) {
		planCode = value;
	}

	/**
	 * Returns the PolicyStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyStatus presentation only field.
	 * @see #setPolicyStatus
	 */
	public String getPolicyStatus()
	{
		return policyStatus;
	}
		
	/**
	 * Sets the PolicyStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyStatus presentation only field.
	 * @see #getPolicyStatus
	 */
	public void setPolicyStatus(String value) {
		policyStatus = value;
	}

	/**
	 * Returns the ProductLine presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductLine presentation only field.
	 * @see #setProductLine
	 */
	public String getProductLine()
	{
		return productLine;
	}
		
	/**
	 * Sets the ProductLine presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductLine presentation only field.
	 * @see #getProductLine
	 */
	public void setProductLine(String value) {
		productLine = value;
	}

	/**
	 * Returns the ProductGrouping presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductGrouping presentation only field.
	 * @see #setProductGrouping
	 */
	public String getProductGrouping()
	{
		return productGrouping;
	}
		
	/**
	 * Sets the ProductGrouping presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductGrouping presentation only field.
	 * @see #getProductGrouping
	 */
	public void setProductGrouping(String value) {
		productGrouping = value;
	}

	/**
	 * Returns the IssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IssueState presentation only field.
	 * @see #setIssueState
	 */
	public String getIssueState()
	{
		return issueState;
	}
		
	/**
	 * Sets the IssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IssueState presentation only field.
	 * @see #getIssueState
	 */
	public void setIssueState(String value) {
		issueState = value;
	}

	/**
	 * Returns the ResidentState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ResidentState presentation only field.
	 * @see #setResidentState
	 */
	public String getResidentState()
	{
		return residentState;
	}
		
	/**
	 * Sets the ResidentState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ResidentState presentation only field.
	 * @see #getResidentState
	 */
	public void setResidentState(String value) {
		residentState = value;
	}

	/**
	 * Returns the ProducerType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerType presentation only field.
	 * @see #setProducerType
	 */
	public String getProducerType()
	{
		return producerType;
	}
		
	/**
	 * Sets the ProducerType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerType presentation only field.
	 * @see #getProducerType
	 */
	public void setProducerType(String value) {
		producerType = value;
	}



    /**
	 * Returns the JSF UI component for the PolhierPcrCovcommPolhies1Pcrs3Model table.
	 * @return the JSF UI component for the PolhierPcrCovcommPolhies1Pcrs3Model table.
	 */
	public CustomHtmlDataTable getPolhierPcrCovcommPolhies1Pcrs3ModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PolhierPcrCovcommPolhies1Pcrs3Model"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPolhierPcrCovcommPolhies1Pcrs3ModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		if (isPolhierPcrCovcommPolhies1Pcrs3ModelCompanyCodeRendered())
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
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Default implementation of the method used to indicate whether 
	 * the column <code>polhierPcrCovcommPolhies1Pcrs3ModelCompanyCode</code> should be rendered.
	 * <p>
	 * This method is intended to be overridden in a subclass.
	 *
	 * @return A flag indicating whether the column 
	 *         <code>polhierPcrCovcommPolhies1Pcrs3ModelCompanyCode</code> should be rendered.
	 */
	public boolean isPolhierPcrCovcommPolhies1Pcrs3ModelCompanyCodeRendered()
	{
		return true;
	}

	/**
	 * Selected rows for polhierPcrCovcommPolhies1Pcrs3Model table.
	 */
	private String polhierPcrCovcommPolhies1Pcrs3ModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolhierPcrCovcommPolhies1Pcrs3Model table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolhierPcrCovcommPolhies1Pcrs3ModelSelectedRows
	 */
		public String getPolhierPcrCovcommPolhies1Pcrs3ModelSelectedRows() {
		return polhierPcrCovcommPolhies1Pcrs3ModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void polhierPcrCovcommPolhies1Pcrs3ModelClearSelectedRows(ActionEvent e) {
		//polhierPcrCovcommPolhies1Pcrs3ModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolhierPcrCovcommPolhies1Pcrs3Model table. 
	 * @param value the new selected rows.
	 * @see #getPolhierPcrCovcommPolhies1Pcrs3ModelSelectedRows
	 */
	public void setPolhierPcrCovcommPolhies1Pcrs3ModelSelectedRows(String value) {
		polhierPcrCovcommPolhies1Pcrs3ModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table polhierPcrCovcommPolhies1Pcrs3Model.
	 * @return the selected object from table polhierPcrCovcommPolhies1Pcrs3Model.
	 */
	protected PolhierPcrCovcommPolhies1Pcrs3Model getPolhierPcrCovcommPolhies1Pcrs3ModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolhierPcrCovcommPolhies1Pcrs3ModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolhierPcrCovcommPolhies1Pcrs3Model) polhierPcrCovcommPolhies1Pcrs3ModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int polhierPcrCovcommPolhies1Pcrs3ModelDataScrollerPage = 1;
    
    public int getPolhierPcrCovcommPolhies1Pcrs3ModelDataScrollerPage() {
    	return polhierPcrCovcommPolhies1Pcrs3ModelDataScrollerPage;
    }
    
    public void setPolhierPcrCovcommPolhies1Pcrs3ModelDataScrollerPage(int page) {
    	this.polhierPcrCovcommPolhies1Pcrs3ModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void polhierPcrCovcommPolhies1Pcrs3ModelDataClearSelectedPage() {
    	polhierPcrCovcommPolhies1Pcrs3ModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the PolhierPcrCovcommPolhies1Pcrs3ModelDataScroller to the last page.
     */
    public void setPolhierPcrCovcommPolhies1Pcrs3ModelDataScrollerToLastPage()
    {
    	getPolhierPcrCovcommPolhies1Pcrs3ModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportPolhierPcrCovcommPolhies1Pcrs3ModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for polhierPcrCovcommPolhies1Pcrs3Model table.
	 */
	protected SortHelper polhierPcrCovcommPolhies1Pcrs3ModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolhierPcrCovcommPolhies1Pcrs3Model table.
	 * @return the SortHelper object for the PolhierPcrCovcommPolhies1Pcrs3Model table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolhierPcrCovcommPolhies1Pcrs3ModelSorter() {
		return polhierPcrCovcommPolhies1Pcrs3ModelSorter;
	}
	
    /**
	 * Data model for polhierPcrCovcommPolhies1Pcrs3Model table.
	 */
	protected List polhierPcrCovcommPolhies1Pcrs3ModelTableModel = null;

    /**
	 * Returns the data model for the polhierPcrCovcommPolhies1Pcrs3Model table.
	 * @return the data model for the polhierPcrCovcommPolhies1Pcrs3Model table.
	 */
	public List getPolhierPcrCovcommPolhies1Pcrs3ModelTableModel()
	{	
		List valuesBO = getPolhierPcrCovcommPolhies1Pcrs3Model();

		// Build a new list so sorting doesn't affect business object.
		polhierPcrCovcommPolhies1Pcrs3ModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			polhierPcrCovcommPolhies1Pcrs3ModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		polhierPcrCovcommPolhies1Pcrs3ModelSorter.sort(polhierPcrCovcommPolhies1Pcrs3ModelTableModel);

		return polhierPcrCovcommPolhies1Pcrs3ModelTableModel;
	}
	

	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerPolicyListSearchOption");
	}
	/**
	 * Build list of choices for policyStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPolicyStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PolicyStatus");
	}
	/**
	 * Build list of choices for productLine.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductLineOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PRODUCT_LINE");
	}
	/**
	 * Build list of choices for productGrouping.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductGroupingOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PRODUCT_GROUPING");
	}
	/**
	 * Build list of choices for issueState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getIssueStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	/**
	 * Build list of choices for residentState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getResidentStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	/**
	 * Build list of choices for producerType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PolicyListProducerType");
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