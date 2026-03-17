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
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionServicingAgentsInfo;
import com.csc.fsg.life.pplus.producer.bo.CommissionHierarchyIndex;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;




/**
 * Basic backing bean for the PolicyServicingProducer event.
 */
@SuppressWarnings("unused")
public class PolicyServicingProducerBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PolicyServicingProducer";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** PolicyCommission Business Object. */
	protected PolicyCommission policyCommission;
	
	/** CommissionHierarchyIndex Business Object. */
	protected CommissionHierarchyIndex commissionHierarchyIndex;
	
	/** List supporting table for object AcrHindexModel. */
	protected List acrHindexModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property disableDefaultServProducer. */
	protected String disableDefaultServProducer;

	
	/** Presentation only field for property continueSubmit. */
	protected String continueSubmit;

	
	/** Presentation only field for property printEntireHierarchyBtnMode. */
	protected String printEntireHierarchyBtnMode;

	
	/** Presentation only field for property displayHierarchyBtnMode. */
	protected String displayHierarchyBtnMode;

	
	/** Presentation only field for property defaultServProdIndicator. */
	protected boolean defaultServProdIndicator;

	
	/** Presentation only field for property servicingAgentId. */
	protected String servicingAgentId;

	
	/** Presentation only field for property servicingAgentProfile. */
	protected String servicingAgentProfile;

	
	/** Presentation only field for property servProdEffDate. */
	protected Date servProdEffDate;

	
	/** Presentation only field for property servProdTermDate. */
	protected Date servProdTermDate;

	
	/** Presentation only field for property servicingProducerName. */
	protected String servicingProducerName;

	
	/** Presentation only field for property lastChgOperator. */
	protected String lastChgOperator;

	
	/** Presentation only field for property lastChgDate. */
	protected Date lastChgDate;

	
	/** Presentation only field for property realTimeErrwarningMsg. */
	protected String realTimeErrwarningMsg;

	
	/** Presentation only field for property isRealtimeValidationWarningMessageDialogVisible. */
	protected boolean isRealtimeValidationWarningMessageDialogVisible;

	
	/** Presentation only field for property warningMsg. */
	protected String warningMsg;

	
	/** Presentation only field for property isValidationWarningMessageDialogVisible. */
	protected boolean isValidationWarningMessageDialogVisible;

	
	/** Presentation only field for property hierarchyIndexDisplayMode. */
	protected String hierarchyIndexDisplayMode;

	
	/** Presentation only field for property hierarchyDate. */
	protected Date hierarchyDate;

	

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
		
		policyCommission = (PolicyCommission)initObject(policyCommission, PolicyCommission.class);
		commissionHierarchyIndex = (CommissionHierarchyIndex)initObject(commissionHierarchyIndex, CommissionHierarchyIndex.class);

		setInitialized(true);	
	}


	/**
	 * Returns the PolicyCommission business object.
	 * @return the PolicyCommission business object.
	 * @see #setPolicyCommission
	 */
	public PolicyCommission getPolicyCommission() {
		return policyCommission;
	}
	
	/**
	 * Sets the PolicyCommission business object.
	 * @param policyCommission the new value for the PolicyCommission business object.
	 * @see #getPolicyCommission
	 */
	public void setPolicyCommission(PolicyCommission policyCommission) {
		this.policyCommission = policyCommission;
	}

	/**
	 * Returns the CommissionHierarchyIndex business object.
	 * @return the CommissionHierarchyIndex business object.
	 * @see #setCommissionHierarchyIndex
	 */
	public CommissionHierarchyIndex getCommissionHierarchyIndex() {
		return commissionHierarchyIndex;
	}
	
	/**
	 * Sets the CommissionHierarchyIndex business object.
	 * @param commissionHierarchyIndex the new value for the CommissionHierarchyIndex business object.
	 * @see #getCommissionHierarchyIndex
	 */
	public void setCommissionHierarchyIndex(CommissionHierarchyIndex commissionHierarchyIndex) {
		this.commissionHierarchyIndex = commissionHierarchyIndex;
	}

	/**
	 * Returns the list of AcrHindexModel objects. 
	 * @return the list of AcrHindexModel objects. 
	 */
	public List getAcrHindexModel() {
		return acrHindexModel;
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
	 * Returns the DisableDefaultServProducer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisableDefaultServProducer presentation only field.
	 * @see #setDisableDefaultServProducer
	 */
	public String getDisableDefaultServProducer()
	{
		return disableDefaultServProducer;
	}
		
	/**
	 * Sets the DisableDefaultServProducer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisableDefaultServProducer presentation only field.
	 * @see #getDisableDefaultServProducer
	 */
	public void setDisableDefaultServProducer(String value) {
		disableDefaultServProducer = value;
	}

	/**
	 * Returns the ContinueSubmit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ContinueSubmit presentation only field.
	 * @see #setContinueSubmit
	 */
	public String getContinueSubmit()
	{
		return continueSubmit;
	}
		
	/**
	 * Sets the ContinueSubmit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ContinueSubmit presentation only field.
	 * @see #getContinueSubmit
	 */
	public void setContinueSubmit(String value) {
		continueSubmit = value;
	}

	/**
	 * Returns the PrintEntireHierarchyBtnMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PrintEntireHierarchyBtnMode presentation only field.
	 * @see #setPrintEntireHierarchyBtnMode
	 */
	public String getPrintEntireHierarchyBtnMode()
	{
		return printEntireHierarchyBtnMode;
	}
		
	/**
	 * Sets the PrintEntireHierarchyBtnMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PrintEntireHierarchyBtnMode presentation only field.
	 * @see #getPrintEntireHierarchyBtnMode
	 */
	public void setPrintEntireHierarchyBtnMode(String value) {
		printEntireHierarchyBtnMode = value;
	}

	/**
	 * Returns the DisplayHierarchyBtnMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisplayHierarchyBtnMode presentation only field.
	 * @see #setDisplayHierarchyBtnMode
	 */
	public String getDisplayHierarchyBtnMode()
	{
		return displayHierarchyBtnMode;
	}
		
	/**
	 * Sets the DisplayHierarchyBtnMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisplayHierarchyBtnMode presentation only field.
	 * @see #getDisplayHierarchyBtnMode
	 */
	public void setDisplayHierarchyBtnMode(String value) {
		displayHierarchyBtnMode = value;
	}

	/**
	 * Returns the DefaultServProdIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DefaultServProdIndicator presentation only field.
	 * @see #setDefaultServProdIndicator
	 */
	public boolean getDefaultServProdIndicator()
	{
		return defaultServProdIndicator;
	}
		
	/**
	 * Sets the DefaultServProdIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DefaultServProdIndicator presentation only field.
	 * @see #getDefaultServProdIndicator
	 */
	public void setDefaultServProdIndicator(boolean value) {
		defaultServProdIndicator = value;
	}

	/**
	 * Returns the ServicingAgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServicingAgentId presentation only field.
	 * @see #setServicingAgentId
	 */
	public String getServicingAgentId()
	{
		return servicingAgentId;
	}
		
	/**
	 * Sets the ServicingAgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServicingAgentId presentation only field.
	 * @see #getServicingAgentId
	 */
	public void setServicingAgentId(String value) {
		servicingAgentId = value;
	}

	/**
	 * Returns the ServicingAgentProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServicingAgentProfile presentation only field.
	 * @see #setServicingAgentProfile
	 */
	public String getServicingAgentProfile()
	{
		return servicingAgentProfile;
	}
		
	/**
	 * Sets the ServicingAgentProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServicingAgentProfile presentation only field.
	 * @see #getServicingAgentProfile
	 */
	public void setServicingAgentProfile(String value) {
		servicingAgentProfile = value;
	}

	/**
	 * Returns the ServProdEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServProdEffDate presentation only field.
	 * @see #setServProdEffDate
	 */
	public Date getServProdEffDate()
	{
		return servProdEffDate;
	}
		
	/**
	 * Sets the ServProdEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServProdEffDate presentation only field.
	 * @see #getServProdEffDate
	 */
	public void setServProdEffDate(Date value) {
		servProdEffDate = value;
	}

	/**
	 * Returns the ServProdTermDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServProdTermDate presentation only field.
	 * @see #setServProdTermDate
	 */
	public Date getServProdTermDate()
	{
		return servProdTermDate;
	}
		
	/**
	 * Sets the ServProdTermDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServProdTermDate presentation only field.
	 * @see #getServProdTermDate
	 */
	public void setServProdTermDate(Date value) {
		servProdTermDate = value;
	}

	/**
	 * Returns the ServicingProducerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServicingProducerName presentation only field.
	 * @see #setServicingProducerName
	 */
	public String getServicingProducerName()
	{
		return servicingProducerName;
	}
		
	/**
	 * Sets the ServicingProducerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServicingProducerName presentation only field.
	 * @see #getServicingProducerName
	 */
	public void setServicingProducerName(String value) {
		servicingProducerName = value;
	}

	/**
	 * Returns the LastChgOperator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChgOperator presentation only field.
	 * @see #setLastChgOperator
	 */
	public String getLastChgOperator()
	{
		return lastChgOperator;
	}
		
	/**
	 * Sets the LastChgOperator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChgOperator presentation only field.
	 * @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value) {
		lastChgOperator = value;
	}

	/**
	 * Returns the LastChgDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChgDate presentation only field.
	 * @see #setLastChgDate
	 */
	public Date getLastChgDate()
	{
		return lastChgDate;
	}
		
	/**
	 * Sets the LastChgDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChgDate presentation only field.
	 * @see #getLastChgDate
	 */
	public void setLastChgDate(Date value) {
		lastChgDate = value;
	}

	/**
	 * Returns the RealTimeErrwarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RealTimeErrwarningMsg presentation only field.
	 * @see #setRealTimeErrwarningMsg
	 */
	public String getRealTimeErrwarningMsg()
	{
		return realTimeErrwarningMsg;
	}
		
	/**
	 * Sets the RealTimeErrwarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RealTimeErrwarningMsg presentation only field.
	 * @see #getRealTimeErrwarningMsg
	 */
	public void setRealTimeErrwarningMsg(String value) {
		realTimeErrwarningMsg = value;
	}

	/**
	 * Returns the IsRealtimeValidationWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsRealtimeValidationWarningMessageDialogVisible presentation only field.
	 * @see #setIsRealtimeValidationWarningMessageDialogVisible
	 */
	public boolean getIsRealtimeValidationWarningMessageDialogVisible()
	{
		return isRealtimeValidationWarningMessageDialogVisible;
	}
		
	/**
	 * Sets the IsRealtimeValidationWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsRealtimeValidationWarningMessageDialogVisible presentation only field.
	 * @see #getIsRealtimeValidationWarningMessageDialogVisible
	 */
	public void setIsRealtimeValidationWarningMessageDialogVisible(boolean value) {
		isRealtimeValidationWarningMessageDialogVisible = value;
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
	 * Returns the IsValidationWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsValidationWarningMessageDialogVisible presentation only field.
	 * @see #setIsValidationWarningMessageDialogVisible
	 */
	public boolean getIsValidationWarningMessageDialogVisible()
	{
		return isValidationWarningMessageDialogVisible;
	}
		
	/**
	 * Sets the IsValidationWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsValidationWarningMessageDialogVisible presentation only field.
	 * @see #getIsValidationWarningMessageDialogVisible
	 */
	public void setIsValidationWarningMessageDialogVisible(boolean value) {
		isValidationWarningMessageDialogVisible = value;
	}

	/**
	 * Returns the HierarchyIndexDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HierarchyIndexDisplayMode presentation only field.
	 * @see #setHierarchyIndexDisplayMode
	 */
	public String getHierarchyIndexDisplayMode()
	{
		return hierarchyIndexDisplayMode;
	}
		
	/**
	 * Sets the HierarchyIndexDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HierarchyIndexDisplayMode presentation only field.
	 * @see #getHierarchyIndexDisplayMode
	 */
	public void setHierarchyIndexDisplayMode(String value) {
		hierarchyIndexDisplayMode = value;
	}

	/**
	 * Returns the HierarchyDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HierarchyDate presentation only field.
	 * @see #setHierarchyDate
	 */
	public Date getHierarchyDate()
	{
		return hierarchyDate;
	}
		
	/**
	 * Sets the HierarchyDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HierarchyDate presentation only field.
	 * @see #getHierarchyDate
	 */
	public void setHierarchyDate(Date value) {
		hierarchyDate = value;
	}



    /**
	 * Returns the JSF UI component for the PolicyCommissionServicingAgentsInfo table.
	 * @return the JSF UI component for the PolicyCommissionServicingAgentsInfo table.
	 */
	public CustomHtmlDataTable getPolicyCommissionServicingAgentsInfoTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PolicyCommissionServicingAgentsInfo"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPolicyCommissionServicingAgentsInfoColumnClasses()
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
	 * Selected rows for policyCommissionServicingAgentsInfo table.
	 */
	private String policyCommissionServicingAgentsInfoSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolicyCommissionServicingAgentsInfo table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolicyCommissionServicingAgentsInfoSelectedRows
	 */
		public String getPolicyCommissionServicingAgentsInfoSelectedRows() {
		return policyCommissionServicingAgentsInfoSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void policyCommissionServicingAgentsInfoClearSelectedRows(ActionEvent e) {
		//policyCommissionServicingAgentsInfoSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolicyCommissionServicingAgentsInfo table. 
	 * @param value the new selected rows.
	 * @see #getPolicyCommissionServicingAgentsInfoSelectedRows
	 */
	public void setPolicyCommissionServicingAgentsInfoSelectedRows(String value) {
		policyCommissionServicingAgentsInfoSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table policyCommissionServicingAgentsInfo.
	 * @return the selected object from table policyCommissionServicingAgentsInfo.
	 */
	protected PolicyCommissionServicingAgentsInfo getPolicyCommissionServicingAgentsInfoSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolicyCommissionServicingAgentsInfoSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolicyCommissionServicingAgentsInfo) policyCommissionServicingAgentsInfoTableModel.get(Integer.parseInt(rowIndex));
	}

	private int policyCommissionServicingAgentsInfoDataScrollerPage = 1;
    
    public int getPolicyCommissionServicingAgentsInfoDataScrollerPage() {
    	return policyCommissionServicingAgentsInfoDataScrollerPage;
    }
    
    public void setPolicyCommissionServicingAgentsInfoDataScrollerPage(int page) {
    	this.policyCommissionServicingAgentsInfoDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void policyCommissionServicingAgentsInfoDataClearSelectedPage() {
    	policyCommissionServicingAgentsInfoDataScrollerPage = 1;
    }
    
    /**
     *	Set the PolicyCommissionServicingAgentsInfoDataScroller to the last page.
     */
    public void setPolicyCommissionServicingAgentsInfoDataScrollerToLastPage()
    {
    	getPolicyCommissionServicingAgentsInfoTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for policyCommissionServicingAgentsInfo table.
	 */
	protected SortHelper policyCommissionServicingAgentsInfoSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolicyCommissionServicingAgentsInfo table.
	 * @return the SortHelper object for the PolicyCommissionServicingAgentsInfo table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolicyCommissionServicingAgentsInfoSorter() {
		return policyCommissionServicingAgentsInfoSorter;
	}
	
    /**
	 * Data model for policyCommissionServicingAgentsInfo table.
	 */
	protected List policyCommissionServicingAgentsInfoTableModel = null;

    /**
	 * Returns the data model for the policyCommissionServicingAgentsInfo table.
	 * @return the data model for the policyCommissionServicingAgentsInfo table.
	 */
	public List getPolicyCommissionServicingAgentsInfoTableModel()
	{	
		List valuesBO = getPolicyCommission().getPolicyCommissionServicingAgentsInfo();

		// Build a new list so sorting doesn't affect business object.
		policyCommissionServicingAgentsInfoTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			policyCommissionServicingAgentsInfoTableModel.add(valuesBO.get(i));
		}

		// Sort list
		policyCommissionServicingAgentsInfoSorter.sort(policyCommissionServicingAgentsInfoTableModel);

		return policyCommissionServicingAgentsInfoTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the AcrHindexModel table.
	 * @return the JSF UI component for the AcrHindexModel table.
	 */
	public CustomHtmlDataTable getAcrHindexModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AcrHindexModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAcrHindexModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-right,");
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
	 * Selected rows for acrHindexModel table.
	 */
	private String acrHindexModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AcrHindexModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAcrHindexModelSelectedRows
	 */
		public String getAcrHindexModelSelectedRows() {
		return acrHindexModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void acrHindexModelClearSelectedRows(ActionEvent e) {
		//acrHindexModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AcrHindexModel table. 
	 * @param value the new selected rows.
	 * @see #getAcrHindexModelSelectedRows
	 */
	public void setAcrHindexModelSelectedRows(String value) {
		acrHindexModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table acrHindexModel.
	 * @return the selected object from table acrHindexModel.
	 */
	protected AcrHindexModel getAcrHindexModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAcrHindexModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AcrHindexModel) acrHindexModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int acrHindexModelDataScrollerPage = 1;
    
    public int getAcrHindexModelDataScrollerPage() {
    	return acrHindexModelDataScrollerPage;
    }
    
    public void setAcrHindexModelDataScrollerPage(int page) {
    	this.acrHindexModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void acrHindexModelDataClearSelectedPage() {
    	acrHindexModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the AcrHindexModelDataScroller to the last page.
     */
    public void setAcrHindexModelDataScrollerToLastPage()
    {
    	getAcrHindexModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for acrHindexModel table.
	 */
	protected SortHelper acrHindexModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AcrHindexModel table.
	 * @return the SortHelper object for the AcrHindexModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAcrHindexModelSorter() {
		return acrHindexModelSorter;
	}
	
    /**
	 * Data model for acrHindexModel table.
	 */
	protected List acrHindexModelTableModel = null;

    /**
	 * Returns the data model for the acrHindexModel table.
	 * @return the data model for the acrHindexModel table.
	 */
	public List getAcrHindexModelTableModel()
	{	
		List valuesBO = getAcrHindexModel();

		// Build a new list so sorting doesn't affect business object.
		acrHindexModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			acrHindexModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		acrHindexModelSorter.sort(acrHindexModelTableModel);

		return acrHindexModelTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the CommissionHierarchyIndexCommHierIndex table.
	 * @return the JSF UI component for the CommissionHierarchyIndexCommHierIndex table.
	 */
	public CustomHtmlDataTable getCommissionHierarchyIndexCommHierIndexTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:CommissionHierarchyIndexCommHierIndex"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getCommissionHierarchyIndexCommHierIndexColumnClasses()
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

	private int commissionHierarchyIndexCommHierIndexDataScrollerPage = 1;
    
    public int getCommissionHierarchyIndexCommHierIndexDataScrollerPage() {
    	return commissionHierarchyIndexCommHierIndexDataScrollerPage;
    }
    
    public void setCommissionHierarchyIndexCommHierIndexDataScrollerPage(int page) {
    	this.commissionHierarchyIndexCommHierIndexDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void commissionHierarchyIndexCommHierIndexDataClearSelectedPage() {
    	commissionHierarchyIndexCommHierIndexDataScrollerPage = 1;
    }
    
    /**
     *	Set the CommissionHierarchyIndexCommHierIndexDataScroller to the last page.
     */
    public void setCommissionHierarchyIndexCommHierIndexDataScrollerToLastPage()
    {
    	getCommissionHierarchyIndexCommHierIndexTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportCommissionHierarchyIndexCommHierIndexData()
	{
		return "";
	}



	
	/**
	 * Sorter for commissionHierarchyIndexCommHierIndex table.
	 */
	protected SortHelper commissionHierarchyIndexCommHierIndexSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the CommissionHierarchyIndexCommHierIndex table.
	 * @return the SortHelper object for the CommissionHierarchyIndexCommHierIndex table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCommissionHierarchyIndexCommHierIndexSorter() {
		return commissionHierarchyIndexCommHierIndexSorter;
	}
	
    /**
	 * Data model for commissionHierarchyIndexCommHierIndex table.
	 */
	protected List commissionHierarchyIndexCommHierIndexTableModel = null;

    /**
	 * Returns the data model for the commissionHierarchyIndexCommHierIndex table.
	 * @return the data model for the commissionHierarchyIndexCommHierIndex table.
	 */
	public List getCommissionHierarchyIndexCommHierIndexTableModel()
	{	
		List valuesBO = getCommissionHierarchyIndex().getCommissionHierarchyIndexCommHierIndex();

		// Build a new list so sorting doesn't affect business object.
		commissionHierarchyIndexCommHierIndexTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			commissionHierarchyIndexCommHierIndexTableModel.add(valuesBO.get(i));
		}

		// Sort list
		commissionHierarchyIndexCommHierIndexSorter.sort(commissionHierarchyIndexCommHierIndexTableModel);

		return commissionHierarchyIndexCommHierIndexTableModel;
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