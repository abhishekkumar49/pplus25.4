package com.csc.fsg.life.webapp.pplus.policy;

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
import com.csc.fsg.life.pplus.arch.bo.PolicyProducerOverview;
import com.csc.fsg.life.pplus.arch.bo.PolicyProducerDetails;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyProducerQTService;

/**
 * Basic backing bean for the PolicyProducerQT event.
 */
@SuppressWarnings("unused")
public class PolicyProducerQTBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PolicyProducerQT";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** PolicyProducerOverview Business Object. */
	protected PolicyProducerOverview policyProducerOverview;
	
	/** PolicyProducerDetails Business Object. */
	protected PolicyProducerDetails policyProducerDetails;
	
	/** Presentation only field for property skipCommissionCalc. */
	protected String skipCommissionCalc;

	
	/** Presentation only field for property navigateTo. */
	protected String navigateTo;

	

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
		
		policyProducerOverview = (PolicyProducerOverview)initObject(policyProducerOverview, PolicyProducerOverview.class);
		policyProducerDetails = (PolicyProducerDetails)initObject(policyProducerDetails, PolicyProducerDetails.class);

		
		// Presentation only default values
		navigateTo = SelectHelper.getDefaultValue(getUserContext(), "ProducerTypeOfSearch");
		setInitialized(true);	
	}

	/**
	 * This method is used to indicate that the page is displayed 
	 * in a quick view tab.
	 * 
	 * @return A flag indicating that the page supported by this  
	 *         backing bean is rendered in a quick view tab.
	 */
	@Override
	protected boolean isQuickView()
	{
		return true;
	}

	/**
	 * Gets the PolicyProducerQTService business service.
	 * @return The service.
	 */
	public PolicyProducerQTService getPolicyProducerQTService() {
		return (PolicyProducerQTService)getService("policyProducerQTService");
	}

	/**
	 * Returns the PolicyProducerOverview business object.
	 * @return the PolicyProducerOverview business object.
	 * @see #setPolicyProducerOverview
	 */
	public PolicyProducerOverview getPolicyProducerOverview() {
		return policyProducerOverview;
	}
	
	/**
	 * Sets the PolicyProducerOverview business object.
	 * @param policyProducerOverview the new value for the PolicyProducerOverview business object.
	 * @see #getPolicyProducerOverview
	 */
	public void setPolicyProducerOverview(PolicyProducerOverview policyProducerOverview) {
		this.policyProducerOverview = policyProducerOverview;
	}

	/**
	 * Returns the PolicyProducerDetails business object.
	 * @return the PolicyProducerDetails business object.
	 * @see #setPolicyProducerDetails
	 */
	public PolicyProducerDetails getPolicyProducerDetails() {
		return policyProducerDetails;
	}
	
	/**
	 * Sets the PolicyProducerDetails business object.
	 * @param policyProducerDetails the new value for the PolicyProducerDetails business object.
	 * @see #getPolicyProducerDetails
	 */
	public void setPolicyProducerDetails(PolicyProducerDetails policyProducerDetails) {
		this.policyProducerDetails = policyProducerDetails;
	}

	/**
	 * Returns the SkipCommissionCalc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SkipCommissionCalc presentation only field.
	 * @see #setSkipCommissionCalc
	 */
	public String getSkipCommissionCalc()
	{
		return skipCommissionCalc;
	}
		
	/**
	 * Sets the SkipCommissionCalc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SkipCommissionCalc presentation only field.
	 * @see #getSkipCommissionCalc
	 */
	public void setSkipCommissionCalc(String value) {
		skipCommissionCalc = value;
	}

	/**
	 * Returns the NavigateTo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NavigateTo presentation only field.
	 * @see #setNavigateTo
	 */
	public String getNavigateTo()
	{
		return navigateTo;
	}
		
	/**
	 * Sets the NavigateTo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NavigateTo presentation only field.
	 * @see #getNavigateTo
	 */
	public void setNavigateTo(String value) {
		navigateTo = value;
	}



    /**
	 * Returns the JSF UI component for the PolicyProducerDetails table.
	 * @return the JSF UI component for the PolicyProducerDetails table.
	 */
	public CustomHtmlDataTable getPolicyProducerDetailsTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PolicyProducerDetails"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPolicyProducerDetailsColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for policyProducerDetails table.
	 */
	private String policyProducerDetailsSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolicyProducerDetails table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolicyProducerDetailsSelectedRows
	 */
		public String getPolicyProducerDetailsSelectedRows() {
		return policyProducerDetailsSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void policyProducerDetailsClearSelectedRows(ActionEvent e) {
		//policyProducerDetailsSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolicyProducerDetails table. 
	 * @param value the new selected rows.
	 * @see #getPolicyProducerDetailsSelectedRows
	 */
	public void setPolicyProducerDetailsSelectedRows(String value) {
		policyProducerDetailsSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table policyProducerDetails.
	 * @return the selected object from table policyProducerDetails.
	 */
	protected PolicyProducerDetails getPolicyProducerDetailsSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolicyProducerDetailsSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolicyProducerDetails) policyProducerDetailsTableModel.get(Integer.parseInt(rowIndex));
	}

	private int policyProducerDetailsDataScrollerPage = 1;
    
    public int getPolicyProducerDetailsDataScrollerPage() {
    	return policyProducerDetailsDataScrollerPage;
    }
    
    public void setPolicyProducerDetailsDataScrollerPage(int page) {
    	this.policyProducerDetailsDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void policyProducerDetailsDataClearSelectedPage() {
    	policyProducerDetailsDataScrollerPage = 1;
    }
    
    /**
     *	Set the PolicyProducerDetailsDataScroller to the last page.
     */
    public void setPolicyProducerDetailsDataScrollerToLastPage()
    {
    	getPolicyProducerDetailsTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportPolicyProducerDetailsData()
	{
		return "";
	}



	
	/**
	 * Sorter for policyProducerDetails table.
	 */
	protected SortHelper policyProducerDetailsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolicyProducerDetails table.
	 * @return the SortHelper object for the PolicyProducerDetails table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolicyProducerDetailsSorter() {
		return policyProducerDetailsSorter;
	}
	
    /**
	 * Data model for policyProducerDetails table.
	 */
	protected List policyProducerDetailsTableModel = null;

    /**
	 * Returns the data model for the policyProducerDetails table.
	 * @return the data model for the policyProducerDetails table.
	 */
	public List getPolicyProducerDetailsTableModel()
	{	
		List valuesBO = getPolicyProducerOverview().getPolicyProducerDetails();

		// Build a new list so sorting doesn't affect business object.
		policyProducerDetailsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			policyProducerDetailsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		policyProducerDetailsSorter.sort(policyProducerDetailsTableModel);

		return policyProducerDetailsTableModel;
	}
	

	/**
	 * Build list of choices for navigateTo.
	 * @return the list of choices.
	 */
	public List<SelectItem> getNavigateToOptions()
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