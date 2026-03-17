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
import com.csc.fsg.life.pplus.policy.bo.AdvanceBalanceAdjustmentTrx;
import com.csc.fsg.life.pplus.policy.bo.PolicyAdvancesInqAdvanceArea;
import com.csc.fsg.life.pplus.arch.bo.AdvancesRecord;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyAdvancesService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the PolicyAdvances event.
 */
@SuppressWarnings("unused")
public class PolicyAdvancesBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PolicyAdvances";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** PolicyAdvancesInqAdvanceArea Business Object. */
	protected PolicyAdvancesInqAdvanceArea policyAdvancesInqAdvanceArea;
	
	/** AdvanceBalanceAdjustmentTrx Business Object. */
	protected AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx;
	
	/** List supporting table for object AdvancesRecord. */
	protected List advancesRecord = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property requestedFromHistory. */
	protected String requestedFromHistory;

	
	/** Presentation only field for property searchRadio. */
	protected String searchRadio;

	
	/** Presentation only field for property coverageSequenceNo. */
	protected String coverageSequenceNo;

	
	/** Presentation only field for property producerGrp. */
	protected String producerGrp;

	
	/** Presentation only field for property dateSearchType. */
	protected String dateSearchType;

	
	/** Presentation only field for property roleCode. */
	protected String roleCode;

	
	/** Presentation only field for property pplusDcWritingAgent. */
	protected String pplusDcWritingAgent;

	
	/** Presentation only field for property agentId. */
	protected String agentId;

	
	/** Presentation only field for property startDate. */
	protected Date startDate;

	
	/** Presentation only field for property endDate. */
	protected Date endDate;

	
	/** Presentation only field for property level1AgentNumber. */
	protected String level1AgentNumber;

	
	/** Presentation only field for property offsetRecoupTotal. */
	protected Double offsetRecoupTotal;

	
	/** Presentation only field for property agentNumber. */
	protected String agentNumber;

	
	/** Presentation only field for property adjustAdvanceEvent. */
	protected boolean adjustAdvanceEvent;

	
	/** Presentation only field for property trxDebitCredit. */
	protected String trxDebitCredit;

	
	/** Presentation only field for property processAs. */
	protected String processAs;

	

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
		
		policyAdvancesInqAdvanceArea = (PolicyAdvancesInqAdvanceArea)initObject(policyAdvancesInqAdvanceArea, PolicyAdvancesInqAdvanceArea.class);
		advanceBalanceAdjustmentTrx = (AdvanceBalanceAdjustmentTrx)initObject(advanceBalanceAdjustmentTrx, AdvanceBalanceAdjustmentTrx.class);

		
		// Presentation only default values
		searchRadio = SelectHelper.getDefaultValue(getUserContext(), "AdvancesSearchOpt");
		dateSearchType = SelectHelper.getDefaultValue(getUserContext(), "PolicyAdvancesSearchOption");
		roleCode = SelectHelper.getDefaultValue(getUserContext(), "RoleCode");
		trxDebitCredit = SelectHelper.getDefaultValue(getUserContext(), "AdvanceAmountAdjustmentOptions");
		processAs = SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction");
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
	 * Gets the PolicyAdvancesService business service.
	 * @return The service.
	 */
	public PolicyAdvancesService getPolicyAdvancesService() {
		return (PolicyAdvancesService)getService("policyAdvancesService");
	}

	/**
	 * Returns the PolicyAdvancesInqAdvanceArea business object.
	 * @return the PolicyAdvancesInqAdvanceArea business object.
	 * @see #setPolicyAdvancesInqAdvanceArea
	 */
	public PolicyAdvancesInqAdvanceArea getPolicyAdvancesInqAdvanceArea() {
		return policyAdvancesInqAdvanceArea;
	}
	
	/**
	 * Sets the PolicyAdvancesInqAdvanceArea business object.
	 * @param policyAdvancesInqAdvanceArea the new value for the PolicyAdvancesInqAdvanceArea business object.
	 * @see #getPolicyAdvancesInqAdvanceArea
	 */
	public void setPolicyAdvancesInqAdvanceArea(PolicyAdvancesInqAdvanceArea policyAdvancesInqAdvanceArea) {
		this.policyAdvancesInqAdvanceArea = policyAdvancesInqAdvanceArea;
	}

	/**
	 * Returns the AdvanceBalanceAdjustmentTrx business object.
	 * @return the AdvanceBalanceAdjustmentTrx business object.
	 * @see #setAdvanceBalanceAdjustmentTrx
	 */
	public AdvanceBalanceAdjustmentTrx getAdvanceBalanceAdjustmentTrx() {
		return advanceBalanceAdjustmentTrx;
	}
	
	/**
	 * Sets the AdvanceBalanceAdjustmentTrx business object.
	 * @param advanceBalanceAdjustmentTrx the new value for the AdvanceBalanceAdjustmentTrx business object.
	 * @see #getAdvanceBalanceAdjustmentTrx
	 */
	public void setAdvanceBalanceAdjustmentTrx(AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx) {
		this.advanceBalanceAdjustmentTrx = advanceBalanceAdjustmentTrx;
	}

	/**
	 * Returns the list of AdvancesRecord objects. 
	 * @return the list of AdvancesRecord objects. 
	 */
	public List getAdvancesRecord() {
		return advancesRecord;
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
	public String getRequestedFromHistory()
	{
		return requestedFromHistory;
	}
		
	/**
	 * Sets the RequestedFromHistory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RequestedFromHistory presentation only field.
	 * @see #getRequestedFromHistory
	 */
	public void setRequestedFromHistory(String value) {
		requestedFromHistory = value;
	}

	/**
	 * Returns the SearchRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchRadio presentation only field.
	 * @see #setSearchRadio
	 */
	public String getSearchRadio()
	{
		return searchRadio;
	}
		
	/**
	 * Sets the SearchRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchRadio presentation only field.
	 * @see #getSearchRadio
	 */
	public void setSearchRadio(String value) {
		searchRadio = value;
	}

	/**
	 * Returns the CoverageSequenceNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CoverageSequenceNo presentation only field.
	 * @see #setCoverageSequenceNo
	 */
	public String getCoverageSequenceNo()
	{
		return coverageSequenceNo;
	}
		
	/**
	 * Sets the CoverageSequenceNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CoverageSequenceNo presentation only field.
	 * @see #getCoverageSequenceNo
	 */
	public void setCoverageSequenceNo(String value) {
		coverageSequenceNo = value;
	}

	/**
	 * Returns the ProducerGrp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerGrp presentation only field.
	 * @see #setProducerGrp
	 */
	public String getProducerGrp()
	{
		return producerGrp;
	}
		
	/**
	 * Sets the ProducerGrp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerGrp presentation only field.
	 * @see #getProducerGrp
	 */
	public void setProducerGrp(String value) {
		producerGrp = value;
	}

	/**
	 * Returns the DateSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DateSearchType presentation only field.
	 * @see #setDateSearchType
	 */
	public String getDateSearchType()
	{
		return dateSearchType;
	}
		
	/**
	 * Sets the DateSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DateSearchType presentation only field.
	 * @see #getDateSearchType
	 */
	public void setDateSearchType(String value) {
		dateSearchType = value;
	}

	/**
	 * Returns the RoleCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RoleCode presentation only field.
	 * @see #setRoleCode
	 */
	public String getRoleCode()
	{
		return roleCode;
	}
		
	/**
	 * Sets the RoleCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RoleCode presentation only field.
	 * @see #getRoleCode
	 */
	public void setRoleCode(String value) {
		roleCode = value;
	}

	/**
	 * Returns the PplusDcWritingAgent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PplusDcWritingAgent presentation only field.
	 * @see #setPplusDcWritingAgent
	 */
	public String getPplusDcWritingAgent()
	{
		return pplusDcWritingAgent;
	}
		
	/**
	 * Sets the PplusDcWritingAgent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PplusDcWritingAgent presentation only field.
	 * @see #getPplusDcWritingAgent
	 */
	public void setPplusDcWritingAgent(String value) {
		pplusDcWritingAgent = value;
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
	 * Returns the StartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartDate presentation only field.
	 * @see #setStartDate
	 */
	public Date getStartDate()
	{
		return startDate;
	}
		
	/**
	 * Sets the StartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartDate presentation only field.
	 * @see #getStartDate
	 */
	public void setStartDate(Date value) {
		startDate = value;
	}

	/**
	 * Returns the EndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EndDate presentation only field.
	 * @see #setEndDate
	 */
	public Date getEndDate()
	{
		return endDate;
	}
		
	/**
	 * Sets the EndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EndDate presentation only field.
	 * @see #getEndDate
	 */
	public void setEndDate(Date value) {
		endDate = value;
	}

	/**
	 * Returns the Level1AgentNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Level1AgentNumber presentation only field.
	 * @see #setLevel1AgentNumber
	 */
	public String getLevel1AgentNumber()
	{
		return level1AgentNumber;
	}
		
	/**
	 * Sets the Level1AgentNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Level1AgentNumber presentation only field.
	 * @see #getLevel1AgentNumber
	 */
	public void setLevel1AgentNumber(String value) {
		level1AgentNumber = value;
	}

	/**
	 * Returns the OffsetRecoupTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OffsetRecoupTotal presentation only field.
	 * @see #setOffsetRecoupTotal
	 */
	public Double getOffsetRecoupTotal()
	{
		return offsetRecoupTotal;
	}
		
	/**
	 * Sets the OffsetRecoupTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OffsetRecoupTotal presentation only field.
	 * @see #getOffsetRecoupTotal
	 */
	public void setOffsetRecoupTotal(Double value) {
		offsetRecoupTotal = value;
	}

	/**
	 * Returns the AgentNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentNumber presentation only field.
	 * @see #setAgentNumber
	 */
	public String getAgentNumber()
	{
		return agentNumber;
	}
		
	/**
	 * Sets the AgentNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentNumber presentation only field.
	 * @see #getAgentNumber
	 */
	public void setAgentNumber(String value) {
		agentNumber = value;
	}

	/**
	 * Returns the AdjustAdvanceEvent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdjustAdvanceEvent presentation only field.
	 * @see #setAdjustAdvanceEvent
	 */
	public boolean getAdjustAdvanceEvent()
	{
		return adjustAdvanceEvent;
	}
		
	/**
	 * Sets the AdjustAdvanceEvent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdjustAdvanceEvent presentation only field.
	 * @see #getAdjustAdvanceEvent
	 */
	public void setAdjustAdvanceEvent(boolean value) {
		adjustAdvanceEvent = value;
	}

	/**
	 * Returns the TrxDebitCredit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TrxDebitCredit presentation only field.
	 * @see #setTrxDebitCredit
	 */
	public String getTrxDebitCredit()
	{
		return trxDebitCredit;
	}
		
	/**
	 * Sets the TrxDebitCredit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TrxDebitCredit presentation only field.
	 * @see #getTrxDebitCredit
	 */
	public void setTrxDebitCredit(String value) {
		trxDebitCredit = value;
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
	 * Returns the JSF UI component for the AdvancesRecord table.
	 * @return the JSF UI component for the AdvancesRecord table.
	 */
	public CustomHtmlDataTable getAdvancesRecordTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AdvancesRecord"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAdvancesRecordColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for advancesRecord table.
	 */
	private String advancesRecordSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AdvancesRecord table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAdvancesRecordSelectedRows
	 */
		public String getAdvancesRecordSelectedRows() {
		return advancesRecordSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void advancesRecordClearSelectedRows(ActionEvent e) {
		//advancesRecordSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AdvancesRecord table. 
	 * @param value the new selected rows.
	 * @see #getAdvancesRecordSelectedRows
	 */
	public void setAdvancesRecordSelectedRows(String value) {
		advancesRecordSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table advancesRecord.
	 * @return the selected object from table advancesRecord.
	 */
	protected AdvancesRecord getAdvancesRecordSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAdvancesRecordSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AdvancesRecord) advancesRecordTableModel.get(Integer.parseInt(rowIndex));
	}

	private int advancesRecordDataScrollerPage = 1;
    
    public int getAdvancesRecordDataScrollerPage() {
    	return advancesRecordDataScrollerPage;
    }
    
    public void setAdvancesRecordDataScrollerPage(int page) {
    	this.advancesRecordDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void advancesRecordDataClearSelectedPage() {
    	advancesRecordDataScrollerPage = 1;
    }
    
    /**
     *	Set the AdvancesRecordDataScroller to the last page.
     */
    public void setAdvancesRecordDataScrollerToLastPage()
    {
    	getAdvancesRecordTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAdvancesRecordData()
	{
		return "";
	}



	
	/**
	 * Sorter for advancesRecord table.
	 */
	protected SortHelper advancesRecordSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AdvancesRecord table.
	 * @return the SortHelper object for the AdvancesRecord table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAdvancesRecordSorter() {
		return advancesRecordSorter;
	}
	
    /**
	 * Data model for advancesRecord table.
	 */
	protected List advancesRecordTableModel = null;

    /**
	 * Returns the data model for the advancesRecord table.
	 * @return the data model for the advancesRecord table.
	 */
	public List getAdvancesRecordTableModel()
	{	
		List valuesBO = getAdvancesRecord();

		// Build a new list so sorting doesn't affect business object.
		advancesRecordTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			advancesRecordTableModel.add(valuesBO.get(i));
		}

		// Sort list
		advancesRecordSorter.sort(advancesRecordTableModel);

		return advancesRecordTableModel;
	}
	

	/**
	 * Build list of choices for searchRadio.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchRadioOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AdvancesSearchOpt");
	}
	/**
	 * Build list of choices for coverageSequenceNo.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCoverageSequenceNoOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for producerGrp.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerGrpOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for dateSearchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDateSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PolicyAdvancesSearchOption");
	}
	/**
	 * Build list of choices for roleCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRoleCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RoleCode");
	}
	/**
	 * Build list of choices for pplusDcWritingAgent.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPplusDcWritingAgentOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for agentId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for trxDebitCredit.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTrxDebitCreditOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AdvanceAmountAdjustmentOptions");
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