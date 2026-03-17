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
import com.csc.fsg.life.pplus.policy.bo.PolicyCoverageInq;
import com.csc.fsg.life.pplus.policy.bo.PolicyCoverageInqCoverageIoArea;




/**
 * Basic backing bean for the PolicyCoverage event.
 */
@SuppressWarnings("unused")
public class PolicyCoverageBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PolicyCoverage";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** PolicyCoverageInq Business Object. */
	protected PolicyCoverageInq policyCoverageInq;
	
	/** PolicyCoverageInqCoverageIoArea Business Object. */
	protected PolicyCoverageInqCoverageIoArea policyCoverageInqCoverageIoArea;
	
	/** Presentation only field for property planName. */
	protected String planName;

	
	/** Presentation only field for property statusCode. */
	protected String statusCode;

	
	/** Presentation only field for property duration. */
	protected String duration;

	
	/** Presentation only field for property targetPremium. */
	protected String targetPremium;

	
	/** Presentation only field for property covIssueState. */
	protected String covIssueState;

	
	/** Presentation only field for property covResidentState. */
	protected String covResidentState;

	
	/** Presentation only field for property covDeliveryState. */
	protected String covDeliveryState;

	
	/** Presentation only field for property covIssueCounty. */
	protected String covIssueCounty;

	
	/** Presentation only field for property covApplnState. */
	protected String covApplnState;

	
	/** Presentation only field for property annualPremium. */
	protected String annualPremium;

	
	/** Presentation only field for property firstYrDepositTotalDeposit. */
	protected Double firstYrDepositTotalDeposit;

	
	/** Presentation only field for property renewalDepositTotalDeposit. */
	protected Double renewalDepositTotalDeposit;

	
	/** Presentation only field for property firstYrDepositTotalCategoryDep. */
	protected Double firstYrDepositTotalCategoryDep;

	
	/** Presentation only field for property renewalDepositTotalCategoryDep. */
	protected Double renewalDepositTotalCategoryDep;

	
	/** Presentation only field for property standardDeposit. */
	protected Double standardDeposit;

	
	/** Presentation only field for property specialClassCode. */
	protected String specialClassCode;

	
	/** Presentation only field for property flatExtraCommissionCode. */
	protected String flatExtraCommissionCode;

	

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
		
		policyCoverageInq = (PolicyCoverageInq)initObject(policyCoverageInq, PolicyCoverageInq.class);
		policyCoverageInqCoverageIoArea = (PolicyCoverageInqCoverageIoArea)initObject(policyCoverageInqCoverageIoArea, PolicyCoverageInqCoverageIoArea.class);

		setInitialized(true);	
	}


	/**
	 * Returns the PolicyCoverageInq business object.
	 * @return the PolicyCoverageInq business object.
	 * @see #setPolicyCoverageInq
	 */
	public PolicyCoverageInq getPolicyCoverageInq() {
		return policyCoverageInq;
	}
	
	/**
	 * Sets the PolicyCoverageInq business object.
	 * @param policyCoverageInq the new value for the PolicyCoverageInq business object.
	 * @see #getPolicyCoverageInq
	 */
	public void setPolicyCoverageInq(PolicyCoverageInq policyCoverageInq) {
		this.policyCoverageInq = policyCoverageInq;
	}

	/**
	 * Returns the PolicyCoverageInqCoverageIoArea business object.
	 * @return the PolicyCoverageInqCoverageIoArea business object.
	 * @see #setPolicyCoverageInqCoverageIoArea
	 */
	public PolicyCoverageInqCoverageIoArea getPolicyCoverageInqCoverageIoArea() {
		return policyCoverageInqCoverageIoArea;
	}
	
	/**
	 * Sets the PolicyCoverageInqCoverageIoArea business object.
	 * @param policyCoverageInqCoverageIoArea the new value for the PolicyCoverageInqCoverageIoArea business object.
	 * @see #getPolicyCoverageInqCoverageIoArea
	 */
	public void setPolicyCoverageInqCoverageIoArea(PolicyCoverageInqCoverageIoArea policyCoverageInqCoverageIoArea) {
		this.policyCoverageInqCoverageIoArea = policyCoverageInqCoverageIoArea;
	}

	/**
	 * Returns the PlanName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanName presentation only field.
	 * @see #setPlanName
	 */
	public String getPlanName()
	{
		return planName;
	}
		
	/**
	 * Sets the PlanName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanName presentation only field.
	 * @see #getPlanName
	 */
	public void setPlanName(String value) {
		planName = value;
	}

	/**
	 * Returns the StatusCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatusCode presentation only field.
	 * @see #setStatusCode
	 */
	public String getStatusCode()
	{
		return statusCode;
	}
		
	/**
	 * Sets the StatusCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatusCode presentation only field.
	 * @see #getStatusCode
	 */
	public void setStatusCode(String value) {
		statusCode = value;
	}

	/**
	 * Returns the Duration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Duration presentation only field.
	 * @see #setDuration
	 */
	public String getDuration()
	{
		return duration;
	}
		
	/**
	 * Sets the Duration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Duration presentation only field.
	 * @see #getDuration
	 */
	public void setDuration(String value) {
		duration = value;
	}

	/**
	 * Returns the TargetPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TargetPremium presentation only field.
	 * @see #setTargetPremium
	 */
	public String getTargetPremium()
	{
		return targetPremium;
	}
		
	/**
	 * Sets the TargetPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TargetPremium presentation only field.
	 * @see #getTargetPremium
	 */
	public void setTargetPremium(String value) {
		targetPremium = value;
	}

	/**
	 * Returns the CovIssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CovIssueState presentation only field.
	 * @see #setCovIssueState
	 */
	public String getCovIssueState()
	{
		return covIssueState;
	}
		
	/**
	 * Sets the CovIssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CovIssueState presentation only field.
	 * @see #getCovIssueState
	 */
	public void setCovIssueState(String value) {
		covIssueState = value;
	}

	/**
	 * Returns the CovResidentState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CovResidentState presentation only field.
	 * @see #setCovResidentState
	 */
	public String getCovResidentState()
	{
		return covResidentState;
	}
		
	/**
	 * Sets the CovResidentState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CovResidentState presentation only field.
	 * @see #getCovResidentState
	 */
	public void setCovResidentState(String value) {
		covResidentState = value;
	}

	/**
	 * Returns the CovDeliveryState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CovDeliveryState presentation only field.
	 * @see #setCovDeliveryState
	 */
	public String getCovDeliveryState()
	{
		return covDeliveryState;
	}
		
	/**
	 * Sets the CovDeliveryState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CovDeliveryState presentation only field.
	 * @see #getCovDeliveryState
	 */
	public void setCovDeliveryState(String value) {
		covDeliveryState = value;
	}

	/**
	 * Returns the CovIssueCounty presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CovIssueCounty presentation only field.
	 * @see #setCovIssueCounty
	 */
	public String getCovIssueCounty()
	{
		return covIssueCounty;
	}
		
	/**
	 * Sets the CovIssueCounty presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CovIssueCounty presentation only field.
	 * @see #getCovIssueCounty
	 */
	public void setCovIssueCounty(String value) {
		covIssueCounty = value;
	}

	/**
	 * Returns the CovApplnState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CovApplnState presentation only field.
	 * @see #setCovApplnState
	 */
	public String getCovApplnState()
	{
		return covApplnState;
	}
		
	/**
	 * Sets the CovApplnState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CovApplnState presentation only field.
	 * @see #getCovApplnState
	 */
	public void setCovApplnState(String value) {
		covApplnState = value;
	}

	/**
	 * Returns the AnnualPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AnnualPremium presentation only field.
	 * @see #setAnnualPremium
	 */
	public String getAnnualPremium()
	{
		return annualPremium;
	}
		
	/**
	 * Sets the AnnualPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AnnualPremium presentation only field.
	 * @see #getAnnualPremium
	 */
	public void setAnnualPremium(String value) {
		annualPremium = value;
	}

	/**
	 * Returns the FirstYrDepositTotalDeposit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FirstYrDepositTotalDeposit presentation only field.
	 * @see #setFirstYrDepositTotalDeposit
	 */
	public Double getFirstYrDepositTotalDeposit()
	{
		return firstYrDepositTotalDeposit;
	}
		
	/**
	 * Sets the FirstYrDepositTotalDeposit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FirstYrDepositTotalDeposit presentation only field.
	 * @see #getFirstYrDepositTotalDeposit
	 */
	public void setFirstYrDepositTotalDeposit(Double value) {
		firstYrDepositTotalDeposit = value;
	}

	/**
	 * Returns the RenewalDepositTotalDeposit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewalDepositTotalDeposit presentation only field.
	 * @see #setRenewalDepositTotalDeposit
	 */
	public Double getRenewalDepositTotalDeposit()
	{
		return renewalDepositTotalDeposit;
	}
		
	/**
	 * Sets the RenewalDepositTotalDeposit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewalDepositTotalDeposit presentation only field.
	 * @see #getRenewalDepositTotalDeposit
	 */
	public void setRenewalDepositTotalDeposit(Double value) {
		renewalDepositTotalDeposit = value;
	}

	/**
	 * Returns the FirstYrDepositTotalCategoryDep presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FirstYrDepositTotalCategoryDep presentation only field.
	 * @see #setFirstYrDepositTotalCategoryDep
	 */
	public Double getFirstYrDepositTotalCategoryDep()
	{
		return firstYrDepositTotalCategoryDep;
	}
		
	/**
	 * Sets the FirstYrDepositTotalCategoryDep presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FirstYrDepositTotalCategoryDep presentation only field.
	 * @see #getFirstYrDepositTotalCategoryDep
	 */
	public void setFirstYrDepositTotalCategoryDep(Double value) {
		firstYrDepositTotalCategoryDep = value;
	}

	/**
	 * Returns the RenewalDepositTotalCategoryDep presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewalDepositTotalCategoryDep presentation only field.
	 * @see #setRenewalDepositTotalCategoryDep
	 */
	public Double getRenewalDepositTotalCategoryDep()
	{
		return renewalDepositTotalCategoryDep;
	}
		
	/**
	 * Sets the RenewalDepositTotalCategoryDep presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewalDepositTotalCategoryDep presentation only field.
	 * @see #getRenewalDepositTotalCategoryDep
	 */
	public void setRenewalDepositTotalCategoryDep(Double value) {
		renewalDepositTotalCategoryDep = value;
	}

	/**
	 * Returns the StandardDeposit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StandardDeposit presentation only field.
	 * @see #setStandardDeposit
	 */
	public Double getStandardDeposit()
	{
		return standardDeposit;
	}
		
	/**
	 * Sets the StandardDeposit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StandardDeposit presentation only field.
	 * @see #getStandardDeposit
	 */
	public void setStandardDeposit(Double value) {
		standardDeposit = value;
	}

	/**
	 * Returns the SpecialClassCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SpecialClassCode presentation only field.
	 * @see #setSpecialClassCode
	 */
	public String getSpecialClassCode()
	{
		return specialClassCode;
	}
		
	/**
	 * Sets the SpecialClassCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SpecialClassCode presentation only field.
	 * @see #getSpecialClassCode
	 */
	public void setSpecialClassCode(String value) {
		specialClassCode = value;
	}

	/**
	 * Returns the FlatExtraCommissionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FlatExtraCommissionCode presentation only field.
	 * @see #setFlatExtraCommissionCode
	 */
	public String getFlatExtraCommissionCode()
	{
		return flatExtraCommissionCode;
	}
		
	/**
	 * Sets the FlatExtraCommissionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FlatExtraCommissionCode presentation only field.
	 * @see #getFlatExtraCommissionCode
	 */
	public void setFlatExtraCommissionCode(String value) {
		flatExtraCommissionCode = value;
	}



    /**
	 * Returns the JSF UI component for the PolicyCoverageInqCoverageIoArea table.
	 * @return the JSF UI component for the PolicyCoverageInqCoverageIoArea table.
	 */
	public CustomHtmlDataTable getPolicyCoverageInqCoverageIoAreaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PolicyCoverageInqCoverageIoArea"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPolicyCoverageInqCoverageIoAreaColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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
	 * Selected rows for policyCoverageInqCoverageIoArea table.
	 */
	private String policyCoverageInqCoverageIoAreaSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolicyCoverageInqCoverageIoArea table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolicyCoverageInqCoverageIoAreaSelectedRows
	 */
		public String getPolicyCoverageInqCoverageIoAreaSelectedRows() {
		return policyCoverageInqCoverageIoAreaSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void policyCoverageInqCoverageIoAreaClearSelectedRows(ActionEvent e) {
		//policyCoverageInqCoverageIoAreaSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolicyCoverageInqCoverageIoArea table. 
	 * @param value the new selected rows.
	 * @see #getPolicyCoverageInqCoverageIoAreaSelectedRows
	 */
	public void setPolicyCoverageInqCoverageIoAreaSelectedRows(String value) {
		policyCoverageInqCoverageIoAreaSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table policyCoverageInqCoverageIoArea.
	 * @return the selected object from table policyCoverageInqCoverageIoArea.
	 */
	protected PolicyCoverageInqCoverageIoArea getPolicyCoverageInqCoverageIoAreaSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolicyCoverageInqCoverageIoAreaSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolicyCoverageInqCoverageIoArea) policyCoverageInqCoverageIoAreaTableModel.get(Integer.parseInt(rowIndex));
	}

	private int policyCoverageInqCoverageIoAreaDataScrollerPage = 1;
    
    public int getPolicyCoverageInqCoverageIoAreaDataScrollerPage() {
    	return policyCoverageInqCoverageIoAreaDataScrollerPage;
    }
    
    public void setPolicyCoverageInqCoverageIoAreaDataScrollerPage(int page) {
    	this.policyCoverageInqCoverageIoAreaDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void policyCoverageInqCoverageIoAreaDataClearSelectedPage() {
    	policyCoverageInqCoverageIoAreaDataScrollerPage = 1;
    }
    
    /**
     *	Set the PolicyCoverageInqCoverageIoAreaDataScroller to the last page.
     */
    public void setPolicyCoverageInqCoverageIoAreaDataScrollerToLastPage()
    {
    	getPolicyCoverageInqCoverageIoAreaTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportPolicyCoverageInqCoverageIoAreaData()
	{
		return "";
	}



	
	/**
	 * Sorter for policyCoverageInqCoverageIoArea table.
	 */
	protected SortHelper policyCoverageInqCoverageIoAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolicyCoverageInqCoverageIoArea table.
	 * @return the SortHelper object for the PolicyCoverageInqCoverageIoArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolicyCoverageInqCoverageIoAreaSorter() {
		return policyCoverageInqCoverageIoAreaSorter;
	}
	
    /**
	 * Data model for policyCoverageInqCoverageIoArea table.
	 */
	protected List policyCoverageInqCoverageIoAreaTableModel = null;

    /**
	 * Returns the data model for the policyCoverageInqCoverageIoArea table.
	 * @return the data model for the policyCoverageInqCoverageIoArea table.
	 */
	public List getPolicyCoverageInqCoverageIoAreaTableModel()
	{	
		List valuesBO = getPolicyCoverageInq().getPolicyCoverageInqCoverageIoArea();

		// Build a new list so sorting doesn't affect business object.
		policyCoverageInqCoverageIoAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			policyCoverageInqCoverageIoAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		policyCoverageInqCoverageIoAreaSorter.sort(policyCoverageInqCoverageIoAreaTableModel);

		return policyCoverageInqCoverageIoAreaTableModel;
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