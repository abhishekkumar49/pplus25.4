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
import com.csc.fsg.life.pplus.arch.bo.PendingEventsInq;
import com.csc.fsg.life.pplus.arch.bo.PendingEventsInqDcIndexLine;
import com.csc.fsg.life.pplus.arch.bo.ApproverModel;



// business services
import com.csc.fsg.life.pplus.arch.service.PendingEventsService;

/**
 * Basic backing bean for the PendingEvents event.
 */
@SuppressWarnings("unused")
public class PendingEventsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PendingEvents";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** PendingEventsInq Business Object. */
	protected PendingEventsInq pendingEventsInq;
	
	/** List supporting table for object ApproverModel. */
	protected List approverModel = new ArrayList();

	/** Presentation only field for property fieldChangeVal. */
	protected boolean fieldChangeVal;

	
	/** Presentation only field for property enableNextBtn. */
	protected String enableNextBtn;

	
	/** Presentation only field for property enablePrevBtn. */
	protected String enablePrevBtn;

	
	/** Presentation only field for property searchType. */
	protected String searchType;

	
	/** Presentation only field for property criteriaDisabled. */
	protected boolean criteriaDisabled;

	
	/** Presentation only field for property deleteStatus. */
	protected String deleteStatus;

	
	/** Presentation only field for property isUserIdPresent. */
	protected boolean isUserIdPresent;

	
	/** Presentation only field for property withdrawApproval. */
	protected boolean withdrawApproval;

	
	/** Presentation only field for property isAlreadyApprover. */
	protected boolean isAlreadyApprover;

	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property searchCompanyCode. */
	protected String searchCompanyCode;

	
	/** Presentation only field for property masterId. */
	protected String masterId;

	
	/** Presentation only field for property agentId. */
	protected String agentId;

	
	/** Presentation only field for property dcTrx. */
	protected String dcTrx;

	
	/** Presentation only field for property agentProfile. */
	protected String agentProfile;

	
	/** Presentation only field for property originatorCode. */
	protected String originatorCode;

	
	/** Presentation only field for property effectiveDate. */
	protected Date effectiveDate;

	
	/** Presentation only field for property isSearchForApprover. */
	protected boolean isSearchForApprover;

	
	/** Presentation only field for property revDelIndicator. */
	protected boolean revDelIndicator;

	
	/** Presentation only field for property isApproverInfoDialogVisible. */
	protected boolean isApproverInfoDialogVisible;

	
	/** Presentation only field for property transactionCode. */
	protected String transactionCode;

	
	/** Presentation only field for property transactionAmount. */
	protected Double transactionAmount;

	
	/** Presentation only field for property numOfApprovers. */
	protected String numOfApprovers;

	
	/** Presentation only field for property originalUserId. */
	protected String originalUserId;

	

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
		
		pendingEventsInq = (PendingEventsInq)initObject(pendingEventsInq, PendingEventsInq.class);

		
		// Presentation only default values
		searchType = SelectHelper.getDefaultValue(getUserContext(), "PendingEventsSearchOption");
		searchCompanyCode = SelectHelper.getDefaultValue(getUserContext(), "Search_Company_Code");
		dcTrx = SelectHelper.getDefaultValue(getUserContext(), "PendingEventCode");
		setInitialized(true);	
	}

	/**
	 * Gets the PendingEventsService business service.
	 * @return The service.
	 */
	public PendingEventsService getPendingEventsService() {
		return (PendingEventsService)getService("pendingEventsService");
	}

	/**
	 * Returns the PendingEventsInq business object.
	 * @return the PendingEventsInq business object.
	 * @see #setPendingEventsInq
	 */
	public PendingEventsInq getPendingEventsInq() {
		return pendingEventsInq;
	}
	
	/**
	 * Sets the PendingEventsInq business object.
	 * @param pendingEventsInq the new value for the PendingEventsInq business object.
	 * @see #getPendingEventsInq
	 */
	public void setPendingEventsInq(PendingEventsInq pendingEventsInq) {
		this.pendingEventsInq = pendingEventsInq;
	}

	/**
	 * Returns the list of ApproverModel objects. 
	 * @return the list of ApproverModel objects. 
	 */
	public List getApproverModel() {
		return approverModel;
	}

	/**
	 * Returns the FieldChangeVal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FieldChangeVal presentation only field.
	 * @see #setFieldChangeVal
	 */
	public boolean getFieldChangeVal()
	{
		return fieldChangeVal;
	}
		
	/**
	 * Sets the FieldChangeVal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FieldChangeVal presentation only field.
	 * @see #getFieldChangeVal
	 */
	public void setFieldChangeVal(boolean value) {
		fieldChangeVal = value;
	}

	/**
	 * Returns the EnableNextBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EnableNextBtn presentation only field.
	 * @see #setEnableNextBtn
	 */
	public String getEnableNextBtn()
	{
		return enableNextBtn;
	}
		
	/**
	 * Sets the EnableNextBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EnableNextBtn presentation only field.
	 * @see #getEnableNextBtn
	 */
	public void setEnableNextBtn(String value) {
		enableNextBtn = value;
	}

	/**
	 * Returns the EnablePrevBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EnablePrevBtn presentation only field.
	 * @see #setEnablePrevBtn
	 */
	public String getEnablePrevBtn()
	{
		return enablePrevBtn;
	}
		
	/**
	 * Sets the EnablePrevBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EnablePrevBtn presentation only field.
	 * @see #getEnablePrevBtn
	 */
	public void setEnablePrevBtn(String value) {
		enablePrevBtn = value;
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
	 * Returns the CriteriaDisabled presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CriteriaDisabled presentation only field.
	 * @see #setCriteriaDisabled
	 */
	public boolean getCriteriaDisabled()
	{
		return criteriaDisabled;
	}
		
	/**
	 * Sets the CriteriaDisabled presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CriteriaDisabled presentation only field.
	 * @see #getCriteriaDisabled
	 */
	public void setCriteriaDisabled(boolean value) {
		criteriaDisabled = value;
	}

	/**
	 * Returns the DeleteStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeleteStatus presentation only field.
	 * @see #setDeleteStatus
	 */
	public String getDeleteStatus()
	{
		return deleteStatus;
	}
		
	/**
	 * Sets the DeleteStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeleteStatus presentation only field.
	 * @see #getDeleteStatus
	 */
	public void setDeleteStatus(String value) {
		deleteStatus = value;
	}

	/**
	 * Returns the IsUserIdPresent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsUserIdPresent presentation only field.
	 * @see #setIsUserIdPresent
	 */
	public boolean getIsUserIdPresent()
	{
		return isUserIdPresent;
	}
		
	/**
	 * Sets the IsUserIdPresent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsUserIdPresent presentation only field.
	 * @see #getIsUserIdPresent
	 */
	public void setIsUserIdPresent(boolean value) {
		isUserIdPresent = value;
	}

	/**
	 * Returns the WithdrawApproval presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WithdrawApproval presentation only field.
	 * @see #setWithdrawApproval
	 */
	public boolean getWithdrawApproval()
	{
		return withdrawApproval;
	}
		
	/**
	 * Sets the WithdrawApproval presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WithdrawApproval presentation only field.
	 * @see #getWithdrawApproval
	 */
	public void setWithdrawApproval(boolean value) {
		withdrawApproval = value;
	}

	/**
	 * Returns the IsAlreadyApprover presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsAlreadyApprover presentation only field.
	 * @see #setIsAlreadyApprover
	 */
	public boolean getIsAlreadyApprover()
	{
		return isAlreadyApprover;
	}
		
	/**
	 * Sets the IsAlreadyApprover presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsAlreadyApprover presentation only field.
	 * @see #getIsAlreadyApprover
	 */
	public void setIsAlreadyApprover(boolean value) {
		isAlreadyApprover = value;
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
	 * Returns the SearchCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchCompanyCode presentation only field.
	 * @see #setSearchCompanyCode
	 */
	public String getSearchCompanyCode()
	{
		return searchCompanyCode;
	}
		
	/**
	 * Sets the SearchCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchCompanyCode presentation only field.
	 * @see #getSearchCompanyCode
	 */
	public void setSearchCompanyCode(String value) {
		searchCompanyCode = value;
	}

	/**
	 * Returns the MasterId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MasterId presentation only field.
	 * @see #setMasterId
	 */
	public String getMasterId()
	{
		return masterId;
	}
		
	/**
	 * Sets the MasterId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MasterId presentation only field.
	 * @see #getMasterId
	 */
	public void setMasterId(String value) {
		masterId = value;
	}

	/**
	 * Returns the AgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentId presentation only field.
	 * @see #setAgentId
	 */
	public String getAgentId()
	{
		return agentId;
	}
		
	/**
	 * Sets the AgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentId presentation only field.
	 * @see #getAgentId
	 */
	public void setAgentId(String value) {
		agentId = value;
	}

	/**
	 * Returns the DcTrx presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DcTrx presentation only field.
	 * @see #setDcTrx
	 */
	public String getDcTrx()
	{
		return dcTrx;
	}
		
	/**
	 * Sets the DcTrx presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DcTrx presentation only field.
	 * @see #getDcTrx
	 */
	public void setDcTrx(String value) {
		dcTrx = value;
	}

	/**
	 * Returns the AgentProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentProfile presentation only field.
	 * @see #setAgentProfile
	 */
	public String getAgentProfile()
	{
		return agentProfile;
	}
		
	/**
	 * Sets the AgentProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentProfile presentation only field.
	 * @see #getAgentProfile
	 */
	public void setAgentProfile(String value) {
		agentProfile = value;
	}

	/**
	 * Returns the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OriginatorCode presentation only field.
	 * @see #setOriginatorCode
	 */
	public String getOriginatorCode()
	{
		return originatorCode;
	}
		
	/**
	 * Sets the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OriginatorCode presentation only field.
	 * @see #getOriginatorCode
	 */
	public void setOriginatorCode(String value) {
		originatorCode = value;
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
	 * Returns the IsSearchForApprover presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsSearchForApprover presentation only field.
	 * @see #setIsSearchForApprover
	 */
	public boolean getIsSearchForApprover()
	{
		return isSearchForApprover;
	}
		
	/**
	 * Sets the IsSearchForApprover presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsSearchForApprover presentation only field.
	 * @see #getIsSearchForApprover
	 */
	public void setIsSearchForApprover(boolean value) {
		isSearchForApprover = value;
	}

	/**
	 * Returns the RevDelIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RevDelIndicator presentation only field.
	 * @see #setRevDelIndicator
	 */
	public boolean getRevDelIndicator()
	{
		return revDelIndicator;
	}
		
	/**
	 * Sets the RevDelIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RevDelIndicator presentation only field.
	 * @see #getRevDelIndicator
	 */
	public void setRevDelIndicator(boolean value) {
		revDelIndicator = value;
	}

	/**
	 * Returns the IsApproverInfoDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsApproverInfoDialogVisible presentation only field.
	 * @see #setIsApproverInfoDialogVisible
	 */
	public boolean getIsApproverInfoDialogVisible()
	{
		return isApproverInfoDialogVisible;
	}
		
	/**
	 * Sets the IsApproverInfoDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsApproverInfoDialogVisible presentation only field.
	 * @see #getIsApproverInfoDialogVisible
	 */
	public void setIsApproverInfoDialogVisible(boolean value) {
		isApproverInfoDialogVisible = value;
	}

	/**
	 * Returns the TransactionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransactionCode presentation only field.
	 * @see #setTransactionCode
	 */
	public String getTransactionCode()
	{
		return transactionCode;
	}
		
	/**
	 * Sets the TransactionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransactionCode presentation only field.
	 * @see #getTransactionCode
	 */
	public void setTransactionCode(String value) {
		transactionCode = value;
	}

	/**
	 * Returns the TransactionAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransactionAmount presentation only field.
	 * @see #setTransactionAmount
	 */
	public Double getTransactionAmount()
	{
		return transactionAmount;
	}
		
	/**
	 * Sets the TransactionAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransactionAmount presentation only field.
	 * @see #getTransactionAmount
	 */
	public void setTransactionAmount(Double value) {
		transactionAmount = value;
	}

	/**
	 * Returns the NumOfApprovers presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NumOfApprovers presentation only field.
	 * @see #setNumOfApprovers
	 */
	public String getNumOfApprovers()
	{
		return numOfApprovers;
	}
		
	/**
	 * Sets the NumOfApprovers presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NumOfApprovers presentation only field.
	 * @see #getNumOfApprovers
	 */
	public void setNumOfApprovers(String value) {
		numOfApprovers = value;
	}

	/**
	 * Returns the OriginalUserId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OriginalUserId presentation only field.
	 * @see #setOriginalUserId
	 */
	public String getOriginalUserId()
	{
		return originalUserId;
	}
		
	/**
	 * Sets the OriginalUserId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OriginalUserId presentation only field.
	 * @see #getOriginalUserId
	 */
	public void setOriginalUserId(String value) {
		originalUserId = value;
	}



    /**
	 * Returns the JSF UI component for the PendingEventsInqDcIndexLine table.
	 * @return the JSF UI component for the PendingEventsInqDcIndexLine table.
	 */
	public CustomHtmlDataTable getPendingEventsInqDcIndexLineTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PendingEventsInqDcIndexLine"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPendingEventsInqDcIndexLineColumnClasses()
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
		buf.append("list-column-right,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for pendingEventsInqDcIndexLine table.
	 */
	private String pendingEventsInqDcIndexLineSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PendingEventsInqDcIndexLine table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPendingEventsInqDcIndexLineSelectedRows
	 */
		public String getPendingEventsInqDcIndexLineSelectedRows() {
		return pendingEventsInqDcIndexLineSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void pendingEventsInqDcIndexLineClearSelectedRows(ActionEvent e) {
		//pendingEventsInqDcIndexLineSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PendingEventsInqDcIndexLine table. 
	 * @param value the new selected rows.
	 * @see #getPendingEventsInqDcIndexLineSelectedRows
	 */
	public void setPendingEventsInqDcIndexLineSelectedRows(String value) {
		pendingEventsInqDcIndexLineSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table pendingEventsInqDcIndexLine.
	 * @return the selected object from table pendingEventsInqDcIndexLine.
	 */
	protected PendingEventsInqDcIndexLine getPendingEventsInqDcIndexLineSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPendingEventsInqDcIndexLineSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PendingEventsInqDcIndexLine) pendingEventsInqDcIndexLineTableModel.get(Integer.parseInt(rowIndex));
	}

	private int pendingEventsInqDcIndexLineDataScrollerPage = 1;
    
    public int getPendingEventsInqDcIndexLineDataScrollerPage() {
    	return pendingEventsInqDcIndexLineDataScrollerPage;
    }
    
    public void setPendingEventsInqDcIndexLineDataScrollerPage(int page) {
    	this.pendingEventsInqDcIndexLineDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void pendingEventsInqDcIndexLineDataClearSelectedPage() {
    	pendingEventsInqDcIndexLineDataScrollerPage = 1;
    }
    
    /**
     *	Set the PendingEventsInqDcIndexLineDataScroller to the last page.
     */
    public void setPendingEventsInqDcIndexLineDataScrollerToLastPage()
    {
    	getPendingEventsInqDcIndexLineTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportPendingEventsInqDcIndexLineData()
	{
		return "";
	}



	
	/**
	 * Sorter for pendingEventsInqDcIndexLine table.
	 */
	protected SortHelper pendingEventsInqDcIndexLineSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PendingEventsInqDcIndexLine table.
	 * @return the SortHelper object for the PendingEventsInqDcIndexLine table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPendingEventsInqDcIndexLineSorter() {
		return pendingEventsInqDcIndexLineSorter;
	}
	
    /**
	 * Data model for pendingEventsInqDcIndexLine table.
	 */
	protected List pendingEventsInqDcIndexLineTableModel = null;

    /**
	 * Returns the data model for the pendingEventsInqDcIndexLine table.
	 * @return the data model for the pendingEventsInqDcIndexLine table.
	 */
	public List getPendingEventsInqDcIndexLineTableModel()
	{	
		List valuesBO = getPendingEventsInq().getPendingEventsInqDcIndexLine();

		// Build a new list so sorting doesn't affect business object.
		pendingEventsInqDcIndexLineTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			pendingEventsInqDcIndexLineTableModel.add(valuesBO.get(i));
		}

		// Sort list
		pendingEventsInqDcIndexLineSorter.sort(pendingEventsInqDcIndexLineTableModel);

		return pendingEventsInqDcIndexLineTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the ApproverModel table.
	 * @return the JSF UI component for the ApproverModel table.
	 */
	public CustomHtmlDataTable getApproverModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ApproverModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getApproverModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int approverModelDataScrollerPage = 1;
    
    public int getApproverModelDataScrollerPage() {
    	return approverModelDataScrollerPage;
    }
    
    public void setApproverModelDataScrollerPage(int page) {
    	this.approverModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void approverModelDataClearSelectedPage() {
    	approverModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the ApproverModelDataScroller to the last page.
     */
    public void setApproverModelDataScrollerToLastPage()
    {
    	getApproverModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportApproverModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for approverModel table.
	 */
	protected SortHelper approverModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ApproverModel table.
	 * @return the SortHelper object for the ApproverModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getApproverModelSorter() {
		return approverModelSorter;
	}
	
    /**
	 * Data model for approverModel table.
	 */
	protected List approverModelTableModel = null;

    /**
	 * Returns the data model for the approverModel table.
	 * @return the data model for the approverModel table.
	 */
	public List getApproverModelTableModel()
	{	
		List valuesBO = getApproverModel();

		// Build a new list so sorting doesn't affect business object.
		approverModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			approverModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		approverModelSorter.sort(approverModelTableModel);

		return approverModelTableModel;
	}
	

	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PendingEventsSearchOption");
	}
	/**
	 * Build list of choices for searchCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Search_Company_Code");
	}
	/**
	 * Build list of choices for dcTrx.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDcTrxOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PendingEventCode");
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