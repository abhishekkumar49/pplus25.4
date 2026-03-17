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
import com.csc.fsg.life.pplus.policy.bo.AgentCommissions;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionsAcrArea;
import com.csc.fsg.life.pplus.policy.bo.AgentChangeTransaction;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecords;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecordsErrorDataArea;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyProducerReplacementService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the PolicyProducerReplacement event.
 */
@SuppressWarnings("unused")
public class PolicyProducerReplacementBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PolicyProducerReplacement";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** AgentChangeTransaction Business Object. */
	protected AgentChangeTransaction agentChangeTransaction;
	
	/** AgentCommissions Business Object. */
	protected AgentCommissions agentCommissions;
	
	/** ValidationWarningErrorRecords Business Object. */
	protected ValidationWarningErrorRecords validationWarningErrorRecords;
	
	/** Presentation only field for property archiveDate. */
	protected Date archiveDate;

	
	/** Presentation only field for property validationErrorsProcessAction. */
	protected String validationErrorsProcessAction;

	
	/** Presentation only field for property afterDeleteInd. */
	protected boolean afterDeleteInd;

	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property requestedFromHistory. */
	protected boolean requestedFromHistory;

	
	/** Presentation only field for property level1AgentRoleCode. */
	protected String level1AgentRoleCode;

	
	/** Presentation only field for property originationDate. */
	protected Date originationDate;

	
	/** Presentation only field for property reversalCode. */
	protected boolean reversalCode;

	
	/** Presentation only field for property oldAgentName. */
	protected String oldAgentName;

	
	/** Presentation only field for property newAgentName. */
	protected String newAgentName;

	
	/** Presentation only field for property processAs. */
	protected String processAs;

	
	/** Presentation only field for property warningMsg. */
	protected String warningMsg;

	
	/** Presentation only field for property isValidationErrorsWarningMessageDialogVisible. */
	protected boolean isValidationErrorsWarningMessageDialogVisible;

	
	/** Presentation only field for property warningMsgRealTime. */
	protected String warningMsgRealTime;

	
	/** Presentation only field for property isValidationErrorsWarningMessageRealTimeDialogVisible. */
	protected boolean isValidationErrorsWarningMessageRealTimeDialogVisible;

	
	/** Presentation only field for property validationErrorsSelectedAction. */
	protected String validationErrorsSelectedAction;

	
	/** Presentation only field for property errorMsg. */
	protected String errorMsg;

	
	/** Presentation only field for property isValidationErrorsMessageDialogVisible. */
	protected boolean isValidationErrorsMessageDialogVisible;

	
	/** Presentation only field for property isValidationWarningErrorRecordsDialogVisible. */
	protected boolean isValidationWarningErrorRecordsDialogVisible;

	
	/** Presentation only field for property errorMsgForRealTime. */
	protected String errorMsgForRealTime;

	
	/** Presentation only field for property isValidationErrorsMessageForRealTimeDialogVisible. */
	protected boolean isValidationErrorsMessageForRealTimeDialogVisible;

	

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
		
		agentChangeTransaction = (AgentChangeTransaction)initObject(agentChangeTransaction, AgentChangeTransaction.class);
		agentCommissions = (AgentCommissions)initObject(agentCommissions, AgentCommissions.class);
		validationWarningErrorRecords = (ValidationWarningErrorRecords)initObject(validationWarningErrorRecords, ValidationWarningErrorRecords.class);

		
		// Presentation only default values
		processAs = SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction");
		validationErrorsSelectedAction = SelectHelper.getDefaultValue(getUserContext(), "ValidationProcessAction");
		setInitialized(true);	
	}

	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Pending Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Pending Events page. 
	 */
	@Override
	protected boolean isNavigationToPendingEventsSupported()
	{
		return true;
	}
	
	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Error Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Error Events page. 
	 */
	@Override
	protected boolean isNavigationToErrorEventsSupported()
	{
		return true;
	}
	
	/**
	 * Gets the PolicyProducerReplacementService business service.
	 * @return The service.
	 */
	public PolicyProducerReplacementService getPolicyProducerReplacementService() {
		return (PolicyProducerReplacementService)getService("policyProducerReplacementService");
	}

	/**
	 * Returns the AgentChangeTransaction business object.
	 * @return the AgentChangeTransaction business object.
	 * @see #setAgentChangeTransaction
	 */
	public AgentChangeTransaction getAgentChangeTransaction() {
		return agentChangeTransaction;
	}
	
	/**
	 * Sets the AgentChangeTransaction business object.
	 * @param agentChangeTransaction the new value for the AgentChangeTransaction business object.
	 * @see #getAgentChangeTransaction
	 */
	public void setAgentChangeTransaction(AgentChangeTransaction agentChangeTransaction) {
		this.agentChangeTransaction = agentChangeTransaction;
	}

	/**
	 * Returns the AgentCommissions business object.
	 * @return the AgentCommissions business object.
	 * @see #setAgentCommissions
	 */
	public AgentCommissions getAgentCommissions() {
		return agentCommissions;
	}
	
	/**
	 * Sets the AgentCommissions business object.
	 * @param agentCommissions the new value for the AgentCommissions business object.
	 * @see #getAgentCommissions
	 */
	public void setAgentCommissions(AgentCommissions agentCommissions) {
		this.agentCommissions = agentCommissions;
	}

	/**
	 * Returns the ValidationWarningErrorRecords business object.
	 * @return the ValidationWarningErrorRecords business object.
	 * @see #setValidationWarningErrorRecords
	 */
	public ValidationWarningErrorRecords getValidationWarningErrorRecords() {
		return validationWarningErrorRecords;
	}
	
	/**
	 * Sets the ValidationWarningErrorRecords business object.
	 * @param validationWarningErrorRecords the new value for the ValidationWarningErrorRecords business object.
	 * @see #getValidationWarningErrorRecords
	 */
	public void setValidationWarningErrorRecords(ValidationWarningErrorRecords validationWarningErrorRecords) {
		this.validationWarningErrorRecords = validationWarningErrorRecords;
	}

	/**
	 * Returns the ArchiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ArchiveDate presentation only field.
	 * @see #setArchiveDate
	 */
	public Date getArchiveDate()
	{
		return archiveDate;
	}
		
	/**
	 * Sets the ArchiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ArchiveDate presentation only field.
	 * @see #getArchiveDate
	 */
	public void setArchiveDate(Date value) {
		archiveDate = value;
	}

	/**
	 * Returns the ValidationErrorsProcessAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ValidationErrorsProcessAction presentation only field.
	 * @see #setValidationErrorsProcessAction
	 */
	public String getValidationErrorsProcessAction()
	{
		return validationErrorsProcessAction;
	}
		
	/**
	 * Sets the ValidationErrorsProcessAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ValidationErrorsProcessAction presentation only field.
	 * @see #getValidationErrorsProcessAction
	 */
	public void setValidationErrorsProcessAction(String value) {
		validationErrorsProcessAction = value;
	}

	/**
	 * Returns the AfterDeleteInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AfterDeleteInd presentation only field.
	 * @see #setAfterDeleteInd
	 */
	public boolean getAfterDeleteInd()
	{
		return afterDeleteInd;
	}
		
	/**
	 * Sets the AfterDeleteInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AfterDeleteInd presentation only field.
	 * @see #getAfterDeleteInd
	 */
	public void setAfterDeleteInd(boolean value) {
		afterDeleteInd = value;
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
	 * Returns the RequestedFromHistory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RequestedFromHistory presentation only field.
	 * @see #setRequestedFromHistory
	 */
	public boolean getRequestedFromHistory()
	{
		return requestedFromHistory;
	}
		
	/**
	 * Sets the RequestedFromHistory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RequestedFromHistory presentation only field.
	 * @see #getRequestedFromHistory
	 */
	public void setRequestedFromHistory(boolean value) {
		requestedFromHistory = value;
	}

	/**
	 * Returns the Level1AgentRoleCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Level1AgentRoleCode presentation only field.
	 * @see #setLevel1AgentRoleCode
	 */
	public String getLevel1AgentRoleCode()
	{
		return level1AgentRoleCode;
	}
		
	/**
	 * Sets the Level1AgentRoleCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Level1AgentRoleCode presentation only field.
	 * @see #getLevel1AgentRoleCode
	 */
	public void setLevel1AgentRoleCode(String value) {
		level1AgentRoleCode = value;
	}

	/**
	 * Returns the OriginationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OriginationDate presentation only field.
	 * @see #setOriginationDate
	 */
	public Date getOriginationDate()
	{
		return originationDate;
	}
		
	/**
	 * Sets the OriginationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OriginationDate presentation only field.
	 * @see #getOriginationDate
	 */
	public void setOriginationDate(Date value) {
		originationDate = value;
	}

	/**
	 * Returns the ReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReversalCode presentation only field.
	 * @see #setReversalCode
	 */
	public boolean getReversalCode()
	{
		return reversalCode;
	}
		
	/**
	 * Sets the ReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReversalCode presentation only field.
	 * @see #getReversalCode
	 */
	public void setReversalCode(boolean value) {
		reversalCode = value;
	}

	/**
	 * Returns the OldAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OldAgentName presentation only field.
	 * @see #setOldAgentName
	 */
	public String getOldAgentName()
	{
		return oldAgentName;
	}
		
	/**
	 * Sets the OldAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OldAgentName presentation only field.
	 * @see #getOldAgentName
	 */
	public void setOldAgentName(String value) {
		oldAgentName = value;
	}

	/**
	 * Returns the NewAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewAgentName presentation only field.
	 * @see #setNewAgentName
	 */
	public String getNewAgentName()
	{
		return newAgentName;
	}
		
	/**
	 * Sets the NewAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewAgentName presentation only field.
	 * @see #getNewAgentName
	 */
	public void setNewAgentName(String value) {
		newAgentName = value;
	}

	/**
	 * Returns the ProcessAs presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessAs presentation only field.
	 * @see #setProcessAs
	 */
	public String getProcessAs()
	{
		return processAs;
	}
		
	/**
	 * Sets the ProcessAs presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessAs presentation only field.
	 * @see #getProcessAs
	 */
	public void setProcessAs(String value) {
		processAs = value;
	}

	/**
	 * Returns the WarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WarningMsg presentation only field.
	 * @see #setWarningMsg
	 */
	public String getWarningMsg()
	{
		return warningMsg;
	}
		
	/**
	 * Sets the WarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WarningMsg presentation only field.
	 * @see #getWarningMsg
	 */
	public void setWarningMsg(String value) {
		warningMsg = value;
	}

	/**
	 * Returns the IsValidationErrorsWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsValidationErrorsWarningMessageDialogVisible presentation only field.
	 * @see #setIsValidationErrorsWarningMessageDialogVisible
	 */
	public boolean getIsValidationErrorsWarningMessageDialogVisible()
	{
		return isValidationErrorsWarningMessageDialogVisible;
	}
		
	/**
	 * Sets the IsValidationErrorsWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsValidationErrorsWarningMessageDialogVisible presentation only field.
	 * @see #getIsValidationErrorsWarningMessageDialogVisible
	 */
	public void setIsValidationErrorsWarningMessageDialogVisible(boolean value) {
		isValidationErrorsWarningMessageDialogVisible = value;
	}

	/**
	 * Returns the WarningMsgRealTime presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WarningMsgRealTime presentation only field.
	 * @see #setWarningMsgRealTime
	 */
	public String getWarningMsgRealTime()
	{
		return warningMsgRealTime;
	}
		
	/**
	 * Sets the WarningMsgRealTime presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WarningMsgRealTime presentation only field.
	 * @see #getWarningMsgRealTime
	 */
	public void setWarningMsgRealTime(String value) {
		warningMsgRealTime = value;
	}

	/**
	 * Returns the IsValidationErrorsWarningMessageRealTimeDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsValidationErrorsWarningMessageRealTimeDialogVisible presentation only field.
	 * @see #setIsValidationErrorsWarningMessageRealTimeDialogVisible
	 */
	public boolean getIsValidationErrorsWarningMessageRealTimeDialogVisible()
	{
		return isValidationErrorsWarningMessageRealTimeDialogVisible;
	}
		
	/**
	 * Sets the IsValidationErrorsWarningMessageRealTimeDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsValidationErrorsWarningMessageRealTimeDialogVisible presentation only field.
	 * @see #getIsValidationErrorsWarningMessageRealTimeDialogVisible
	 */
	public void setIsValidationErrorsWarningMessageRealTimeDialogVisible(boolean value) {
		isValidationErrorsWarningMessageRealTimeDialogVisible = value;
	}

	/**
	 * Returns the ValidationErrorsSelectedAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ValidationErrorsSelectedAction presentation only field.
	 * @see #setValidationErrorsSelectedAction
	 */
	public String getValidationErrorsSelectedAction()
	{
		return validationErrorsSelectedAction;
	}
		
	/**
	 * Sets the ValidationErrorsSelectedAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ValidationErrorsSelectedAction presentation only field.
	 * @see #getValidationErrorsSelectedAction
	 */
	public void setValidationErrorsSelectedAction(String value) {
		validationErrorsSelectedAction = value;
	}

	/**
	 * Returns the ErrorMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ErrorMsg presentation only field.
	 * @see #setErrorMsg
	 */
	public String getErrorMsg()
	{
		return errorMsg;
	}
		
	/**
	 * Sets the ErrorMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ErrorMsg presentation only field.
	 * @see #getErrorMsg
	 */
	public void setErrorMsg(String value) {
		errorMsg = value;
	}

	/**
	 * Returns the IsValidationErrorsMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsValidationErrorsMessageDialogVisible presentation only field.
	 * @see #setIsValidationErrorsMessageDialogVisible
	 */
	public boolean getIsValidationErrorsMessageDialogVisible()
	{
		return isValidationErrorsMessageDialogVisible;
	}
		
	/**
	 * Sets the IsValidationErrorsMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsValidationErrorsMessageDialogVisible presentation only field.
	 * @see #getIsValidationErrorsMessageDialogVisible
	 */
	public void setIsValidationErrorsMessageDialogVisible(boolean value) {
		isValidationErrorsMessageDialogVisible = value;
	}

	/**
	 * Returns the IsValidationWarningErrorRecordsDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsValidationWarningErrorRecordsDialogVisible presentation only field.
	 * @see #setIsValidationWarningErrorRecordsDialogVisible
	 */
	public boolean getIsValidationWarningErrorRecordsDialogVisible()
	{
		return isValidationWarningErrorRecordsDialogVisible;
	}
		
	/**
	 * Sets the IsValidationWarningErrorRecordsDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsValidationWarningErrorRecordsDialogVisible presentation only field.
	 * @see #getIsValidationWarningErrorRecordsDialogVisible
	 */
	public void setIsValidationWarningErrorRecordsDialogVisible(boolean value) {
		isValidationWarningErrorRecordsDialogVisible = value;
	}

	/**
	 * Returns the ErrorMsgForRealTime presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ErrorMsgForRealTime presentation only field.
	 * @see #setErrorMsgForRealTime
	 */
	public String getErrorMsgForRealTime()
	{
		return errorMsgForRealTime;
	}
		
	/**
	 * Sets the ErrorMsgForRealTime presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ErrorMsgForRealTime presentation only field.
	 * @see #getErrorMsgForRealTime
	 */
	public void setErrorMsgForRealTime(String value) {
		errorMsgForRealTime = value;
	}

	/**
	 * Returns the IsValidationErrorsMessageForRealTimeDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsValidationErrorsMessageForRealTimeDialogVisible presentation only field.
	 * @see #setIsValidationErrorsMessageForRealTimeDialogVisible
	 */
	public boolean getIsValidationErrorsMessageForRealTimeDialogVisible()
	{
		return isValidationErrorsMessageForRealTimeDialogVisible;
	}
		
	/**
	 * Sets the IsValidationErrorsMessageForRealTimeDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsValidationErrorsMessageForRealTimeDialogVisible presentation only field.
	 * @see #getIsValidationErrorsMessageForRealTimeDialogVisible
	 */
	public void setIsValidationErrorsMessageForRealTimeDialogVisible(boolean value) {
		isValidationErrorsMessageForRealTimeDialogVisible = value;
	}



    /**
	 * Returns the JSF UI component for the AgentCommissionsAcrArea table.
	 * @return the JSF UI component for the AgentCommissionsAcrArea table.
	 */
	public CustomHtmlDataTable getAgentCommissionsAcrAreaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AgentCommissionsAcrArea"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgentCommissionsAcrAreaColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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
	 * Selected rows for agentCommissionsAcrArea table.
	 */
	private String agentCommissionsAcrAreaSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentCommissionsAcrArea table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentCommissionsAcrAreaSelectedRows
	 */
		public String getAgentCommissionsAcrAreaSelectedRows() {
		return agentCommissionsAcrAreaSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentCommissionsAcrAreaClearSelectedRows(ActionEvent e) {
		//agentCommissionsAcrAreaSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentCommissionsAcrArea table. 
	 * @param value the new selected rows.
	 * @see #getAgentCommissionsAcrAreaSelectedRows
	 */
	public void setAgentCommissionsAcrAreaSelectedRows(String value) {
		agentCommissionsAcrAreaSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentCommissionsAcrArea.
	 * @return the selected object from table agentCommissionsAcrArea.
	 */
	protected AgentCommissionsAcrArea getAgentCommissionsAcrAreaSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentCommissionsAcrAreaSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentCommissionsAcrArea) agentCommissionsAcrAreaTableModel.get(Integer.parseInt(rowIndex));
	}

	private int agentCommissionsAcrAreaDataScrollerPage = 1;
    
    public int getAgentCommissionsAcrAreaDataScrollerPage() {
    	return agentCommissionsAcrAreaDataScrollerPage;
    }
    
    public void setAgentCommissionsAcrAreaDataScrollerPage(int page) {
    	this.agentCommissionsAcrAreaDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agentCommissionsAcrAreaDataClearSelectedPage() {
    	agentCommissionsAcrAreaDataScrollerPage = 1;
    }
    
    /**
     *	Set the AgentCommissionsAcrAreaDataScroller to the last page.
     */
    public void setAgentCommissionsAcrAreaDataScrollerToLastPage()
    {
    	getAgentCommissionsAcrAreaTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAgentCommissionsAcrAreaData()
	{
		return "";
	}



	
	/**
	 * Sorter for agentCommissionsAcrArea table.
	 */
	protected SortHelper agentCommissionsAcrAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentCommissionsAcrArea table.
	 * @return the SortHelper object for the AgentCommissionsAcrArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentCommissionsAcrAreaSorter() {
		return agentCommissionsAcrAreaSorter;
	}
	
    /**
	 * Data model for agentCommissionsAcrArea table.
	 */
	protected List agentCommissionsAcrAreaTableModel = null;

    /**
	 * Returns the data model for the agentCommissionsAcrArea table.
	 * @return the data model for the agentCommissionsAcrArea table.
	 */
	public List getAgentCommissionsAcrAreaTableModel()
	{	
		List valuesBO = getAgentCommissions().getAgentCommissionsAcrArea();

		// Build a new list so sorting doesn't affect business object.
		agentCommissionsAcrAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentCommissionsAcrAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentCommissionsAcrAreaSorter.sort(agentCommissionsAcrAreaTableModel);

		return agentCommissionsAcrAreaTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the ValidationWarningErrorRecordsErrorDataArea table.
	 * @return the JSF UI component for the ValidationWarningErrorRecordsErrorDataArea table.
	 */
	public CustomHtmlDataTable getValidationWarningErrorRecordsErrorDataAreaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ValidationWarningErrorRecordsErrorDataArea"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getValidationWarningErrorRecordsErrorDataAreaColumnClasses()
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

	private int validationWarningErrorRecordsErrorDataAreaDataScrollerPage = 1;
    
    public int getValidationWarningErrorRecordsErrorDataAreaDataScrollerPage() {
    	return validationWarningErrorRecordsErrorDataAreaDataScrollerPage;
    }
    
    public void setValidationWarningErrorRecordsErrorDataAreaDataScrollerPage(int page) {
    	this.validationWarningErrorRecordsErrorDataAreaDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void validationWarningErrorRecordsErrorDataAreaDataClearSelectedPage() {
    	validationWarningErrorRecordsErrorDataAreaDataScrollerPage = 1;
    }
    
    /**
     *	Set the ValidationWarningErrorRecordsErrorDataAreaDataScroller to the last page.
     */
    public void setValidationWarningErrorRecordsErrorDataAreaDataScrollerToLastPage()
    {
    	getValidationWarningErrorRecordsErrorDataAreaTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportValidationWarningErrorRecordsErrorDataAreaData()
	{
		return "";
	}



	
	/**
	 * Sorter for validationWarningErrorRecordsErrorDataArea table.
	 */
	protected SortHelper validationWarningErrorRecordsErrorDataAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ValidationWarningErrorRecordsErrorDataArea table.
	 * @return the SortHelper object for the ValidationWarningErrorRecordsErrorDataArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getValidationWarningErrorRecordsErrorDataAreaSorter() {
		return validationWarningErrorRecordsErrorDataAreaSorter;
	}
	
    /**
	 * Data model for validationWarningErrorRecordsErrorDataArea table.
	 */
	protected List validationWarningErrorRecordsErrorDataAreaTableModel = null;

    /**
	 * Returns the data model for the validationWarningErrorRecordsErrorDataArea table.
	 * @return the data model for the validationWarningErrorRecordsErrorDataArea table.
	 */
	public List getValidationWarningErrorRecordsErrorDataAreaTableModel()
	{	
		List valuesBO = getValidationWarningErrorRecords().getValidationWarningErrorRecordsErrorDataArea();

		// Build a new list so sorting doesn't affect business object.
		validationWarningErrorRecordsErrorDataAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			validationWarningErrorRecordsErrorDataAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		validationWarningErrorRecordsErrorDataAreaSorter.sort(validationWarningErrorRecordsErrorDataAreaTableModel);

		return validationWarningErrorRecordsErrorDataAreaTableModel;
	}
	

	/**
	 * Build list of choices for processAs.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProcessAsOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RealTimeAction");
	}
	/**
	 * Build list of choices for validationErrorsSelectedAction.
	 * @return the list of choices.
	 */
	public List<SelectItem> getValidationErrorsSelectedActionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ValidationProcessAction");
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
     * Callback that can be overridden to perform special
     * processing after a successful event.
     *
     * @exception BusinessException Thrown if a failure occurs 
     *            during processing. 
     */
    @Override
    protected void onSuccessfulEvent() 
        throws BusinessException
    {
        super.onSuccessfulEvent();

        PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
        PPlusNavigationHistory navigationHistory = sessionData.getNavigationHistory();

        if (navigationHistory.isReturnToPendingEventsApplicable())
		{
			PendingEventsCustomBackingBean pendingEventsBean = (PendingEventsCustomBackingBean) FacesUtils.getManagedBean("PendingEventsBackingBean");
			if (pendingEventsBean != null)
				pendingEventsBean.scheduleEventListRefresh();
		}

        if (navigationHistory.isReturnToErrorEventsApplicable())
		{
			ErrorEventsCustomBackingBean errorEventsBean = (ErrorEventsCustomBackingBean) FacesUtils.getManagedBean("ErrorEventsBackingBean");
			if (errorEventsBean != null)
				errorEventsBean.scheduleEventListRefresh();
		}
    }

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