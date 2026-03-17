package com.csc.fsg.life.webapp.pplus.logging;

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
import com.csc.fsg.life.pplus.arch.bo.VlogModel;
import com.csc.fsg.life.pplus.arch.bo.VlogaModel;
import com.csc.fsg.life.pplus.arch.bo.VlogtModel;
import com.csc.fsg.life.pplus.arch.bo.VlogeModel;
import com.csc.fsg.life.pplus.arch.bo.VlogsModel;



// business services
import com.csc.fsg.life.pplus.arch.service.HostLoggingService;

/**
 * Basic backing bean for the HostLogging event.
 */
@SuppressWarnings("unused")
public class HostLoggingBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "HostLogging";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** VlogModel Business Object. */
	protected VlogModel vlogModel;
	
	/** VlogaModel Business Object. */
	protected VlogaModel vlogaModel;
	
	/** VlogsModel Business Object. */
	protected VlogsModel vlogsModel;
	
	/** VlogtModel Business Object. */
	protected VlogtModel vlogtModel;
	
	/** VlogeModel Business Object. */
	protected VlogeModel vlogeModel;
	
	/** List supporting table for object LogItems. */
	protected List logItems = new ArrayList();

	/** List supporting table for object TrxLogItems. */
	protected List trxLogItems = new ArrayList();

	/** List supporting table for object TransactionLoggingDetailItem. */
	protected List transactionLoggingDetailItem = new ArrayList();

	/** List supporting table for object MaintenanceEventLogItems. */
	protected List maintenanceEventLogItems = new ArrayList();

	/** List supporting table for object MaintenanceEventLoggingDetailItem. */
	protected List maintenanceEventLoggingDetailItem = new ArrayList();

	/** List supporting table for object BusinessRuleLogItems. */
	protected List businessRuleLogItems = new ArrayList();

	/** List supporting table for object BusinessRuleLoggingDetailItem. */
	protected List businessRuleLoggingDetailItem = new ArrayList();

	/** List supporting table for object ExtractLogItems. */
	protected List extractLogItems = new ArrayList();

	/** List supporting table for object ExtractLoggingDetailItem. */
	protected List extractLoggingDetailItem = new ArrayList();

	/** Presentation only field for property logLabel. */
	protected String logLabel;

	
	/** Presentation only field for property logMsgImage. */
	protected String logMsgImage;

	
	/** Presentation only field for property logDetails. */
	protected String logDetails;

	
	/** Presentation only field for property logTrxOriginatorCode. */
	protected String logTrxOriginatorCode;

	
	/** Presentation only field for property logTrxCode. */
	protected String logTrxCode;

	
	/** Presentation only field for property logTrxPolicyNumber. */
	protected String logTrxPolicyNumber;

	
	/** Presentation only field for property logTrxAgentId. */
	protected String logTrxAgentId;

	
	/** Presentation only field for property logSegOriginatorCode. */
	protected String logSegOriginatorCode;

	
	/** Presentation only field for property logSegPolicyNumber. */
	protected String logSegPolicyNumber;

	
	/** Presentation only field for property logSegAgentId. */
	protected String logSegAgentId;

	
	/** Presentation only field for property logItaxTableId. */
	protected String logItaxTableId;

	
	/** Presentation only field for property logItaxRequestType. */
	protected String logItaxRequestType;

	
	/** Presentation only field for property logItaxReturnStatus. */
	protected String logItaxReturnStatus;

	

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
		
		vlogModel = (VlogModel)initObject(vlogModel, VlogModel.class);
		vlogaModel = (VlogaModel)initObject(vlogaModel, VlogaModel.class);
		vlogsModel = (VlogsModel)initObject(vlogsModel, VlogsModel.class);
		vlogtModel = (VlogtModel)initObject(vlogtModel, VlogtModel.class);
		vlogeModel = (VlogeModel)initObject(vlogeModel, VlogeModel.class);

		
		// Presentation only default values
		logItaxRequestType = SelectHelper.getDefaultValue(getUserContext(), "Log_Request_Type");
		logItaxReturnStatus = SelectHelper.getDefaultValue(getUserContext(), "Log_Return_Status");
		setInitialized(true);	
	}

	/**
	 * Gets the HostLoggingService business service.
	 * @return The service.
	 */
	public HostLoggingService getHostLoggingService() {
		return (HostLoggingService)getService("hostLoggingService");
	}

	/**
	 * Returns the VlogModel business object.
	 * @return the VlogModel business object.
	 * @see #setVlogModel
	 */
	public VlogModel getVlogModel() {
		return vlogModel;
	}
	
	/**
	 * Sets the VlogModel business object.
	 * @param vlogModel the new value for the VlogModel business object.
	 * @see #getVlogModel
	 */
	public void setVlogModel(VlogModel vlogModel) {
		this.vlogModel = vlogModel;
	}

	/**
	 * Returns the VlogaModel business object.
	 * @return the VlogaModel business object.
	 * @see #setVlogaModel
	 */
	public VlogaModel getVlogaModel() {
		return vlogaModel;
	}
	
	/**
	 * Sets the VlogaModel business object.
	 * @param vlogaModel the new value for the VlogaModel business object.
	 * @see #getVlogaModel
	 */
	public void setVlogaModel(VlogaModel vlogaModel) {
		this.vlogaModel = vlogaModel;
	}

	/**
	 * Returns the VlogsModel business object.
	 * @return the VlogsModel business object.
	 * @see #setVlogsModel
	 */
	public VlogsModel getVlogsModel() {
		return vlogsModel;
	}
	
	/**
	 * Sets the VlogsModel business object.
	 * @param vlogsModel the new value for the VlogsModel business object.
	 * @see #getVlogsModel
	 */
	public void setVlogsModel(VlogsModel vlogsModel) {
		this.vlogsModel = vlogsModel;
	}

	/**
	 * Returns the VlogtModel business object.
	 * @return the VlogtModel business object.
	 * @see #setVlogtModel
	 */
	public VlogtModel getVlogtModel() {
		return vlogtModel;
	}
	
	/**
	 * Sets the VlogtModel business object.
	 * @param vlogtModel the new value for the VlogtModel business object.
	 * @see #getVlogtModel
	 */
	public void setVlogtModel(VlogtModel vlogtModel) {
		this.vlogtModel = vlogtModel;
	}

	/**
	 * Returns the VlogeModel business object.
	 * @return the VlogeModel business object.
	 * @see #setVlogeModel
	 */
	public VlogeModel getVlogeModel() {
		return vlogeModel;
	}
	
	/**
	 * Sets the VlogeModel business object.
	 * @param vlogeModel the new value for the VlogeModel business object.
	 * @see #getVlogeModel
	 */
	public void setVlogeModel(VlogeModel vlogeModel) {
		this.vlogeModel = vlogeModel;
	}

	/**
	 * Returns the list of LogItems objects. 
	 * @return the list of LogItems objects. 
	 */
	public List getLogItems() {
		return logItems;
	}

	/**
	 * Returns the list of TrxLogItems objects. 
	 * @return the list of TrxLogItems objects. 
	 */
	public List getTrxLogItems() {
		return trxLogItems;
	}

	/**
	 * Returns the list of TransactionLoggingDetailItem objects. 
	 * @return the list of TransactionLoggingDetailItem objects. 
	 */
	public List getTransactionLoggingDetailItem() {
		return transactionLoggingDetailItem;
	}

	/**
	 * Returns the list of MaintenanceEventLogItems objects. 
	 * @return the list of MaintenanceEventLogItems objects. 
	 */
	public List getMaintenanceEventLogItems() {
		return maintenanceEventLogItems;
	}

	/**
	 * Returns the list of MaintenanceEventLoggingDetailItem objects. 
	 * @return the list of MaintenanceEventLoggingDetailItem objects. 
	 */
	public List getMaintenanceEventLoggingDetailItem() {
		return maintenanceEventLoggingDetailItem;
	}

	/**
	 * Returns the list of BusinessRuleLogItems objects. 
	 * @return the list of BusinessRuleLogItems objects. 
	 */
	public List getBusinessRuleLogItems() {
		return businessRuleLogItems;
	}

	/**
	 * Returns the list of BusinessRuleLoggingDetailItem objects. 
	 * @return the list of BusinessRuleLoggingDetailItem objects. 
	 */
	public List getBusinessRuleLoggingDetailItem() {
		return businessRuleLoggingDetailItem;
	}

	/**
	 * Returns the list of ExtractLogItems objects. 
	 * @return the list of ExtractLogItems objects. 
	 */
	public List getExtractLogItems() {
		return extractLogItems;
	}

	/**
	 * Returns the list of ExtractLoggingDetailItem objects. 
	 * @return the list of ExtractLoggingDetailItem objects. 
	 */
	public List getExtractLoggingDetailItem() {
		return extractLoggingDetailItem;
	}

	/**
	 * Returns the LogLabel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogLabel presentation only field.
	 * @see #setLogLabel
	 */
	public String getLogLabel()
	{
		return logLabel;
	}
		
	/**
	 * Sets the LogLabel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogLabel presentation only field.
	 * @see #getLogLabel
	 */
	public void setLogLabel(String value) {
		logLabel = value;
	}

	/**
	 * Returns the LogMsgImage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogMsgImage presentation only field.
	 * @see #setLogMsgImage
	 */
	public String getLogMsgImage()
	{
		return logMsgImage;
	}
		
	/**
	 * Sets the LogMsgImage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogMsgImage presentation only field.
	 * @see #getLogMsgImage
	 */
	public void setLogMsgImage(String value) {
		logMsgImage = value;
	}

	/**
	 * Returns the LogDetails presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogDetails presentation only field.
	 * @see #setLogDetails
	 */
	public String getLogDetails()
	{
		return logDetails;
	}
		
	/**
	 * Sets the LogDetails presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogDetails presentation only field.
	 * @see #getLogDetails
	 */
	public void setLogDetails(String value) {
		logDetails = value;
	}

	/**
	 * Returns the LogTrxOriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogTrxOriginatorCode presentation only field.
	 * @see #setLogTrxOriginatorCode
	 */
	public String getLogTrxOriginatorCode()
	{
		return logTrxOriginatorCode;
	}
		
	/**
	 * Sets the LogTrxOriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogTrxOriginatorCode presentation only field.
	 * @see #getLogTrxOriginatorCode
	 */
	public void setLogTrxOriginatorCode(String value) {
		logTrxOriginatorCode = value;
	}

	/**
	 * Returns the LogTrxCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogTrxCode presentation only field.
	 * @see #setLogTrxCode
	 */
	public String getLogTrxCode()
	{
		return logTrxCode;
	}
		
	/**
	 * Sets the LogTrxCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogTrxCode presentation only field.
	 * @see #getLogTrxCode
	 */
	public void setLogTrxCode(String value) {
		logTrxCode = value;
	}

	/**
	 * Returns the LogTrxPolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogTrxPolicyNumber presentation only field.
	 * @see #setLogTrxPolicyNumber
	 */
	public String getLogTrxPolicyNumber()
	{
		return logTrxPolicyNumber;
	}
		
	/**
	 * Sets the LogTrxPolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogTrxPolicyNumber presentation only field.
	 * @see #getLogTrxPolicyNumber
	 */
	public void setLogTrxPolicyNumber(String value) {
		logTrxPolicyNumber = value;
	}

	/**
	 * Returns the LogTrxAgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogTrxAgentId presentation only field.
	 * @see #setLogTrxAgentId
	 */
	public String getLogTrxAgentId()
	{
		return logTrxAgentId;
	}
		
	/**
	 * Sets the LogTrxAgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogTrxAgentId presentation only field.
	 * @see #getLogTrxAgentId
	 */
	public void setLogTrxAgentId(String value) {
		logTrxAgentId = value;
	}

	/**
	 * Returns the LogSegOriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogSegOriginatorCode presentation only field.
	 * @see #setLogSegOriginatorCode
	 */
	public String getLogSegOriginatorCode()
	{
		return logSegOriginatorCode;
	}
		
	/**
	 * Sets the LogSegOriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogSegOriginatorCode presentation only field.
	 * @see #getLogSegOriginatorCode
	 */
	public void setLogSegOriginatorCode(String value) {
		logSegOriginatorCode = value;
	}

	/**
	 * Returns the LogSegPolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogSegPolicyNumber presentation only field.
	 * @see #setLogSegPolicyNumber
	 */
	public String getLogSegPolicyNumber()
	{
		return logSegPolicyNumber;
	}
		
	/**
	 * Sets the LogSegPolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogSegPolicyNumber presentation only field.
	 * @see #getLogSegPolicyNumber
	 */
	public void setLogSegPolicyNumber(String value) {
		logSegPolicyNumber = value;
	}

	/**
	 * Returns the LogSegAgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogSegAgentId presentation only field.
	 * @see #setLogSegAgentId
	 */
	public String getLogSegAgentId()
	{
		return logSegAgentId;
	}
		
	/**
	 * Sets the LogSegAgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogSegAgentId presentation only field.
	 * @see #getLogSegAgentId
	 */
	public void setLogSegAgentId(String value) {
		logSegAgentId = value;
	}

	/**
	 * Returns the LogItaxTableId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogItaxTableId presentation only field.
	 * @see #setLogItaxTableId
	 */
	public String getLogItaxTableId()
	{
		return logItaxTableId;
	}
		
	/**
	 * Sets the LogItaxTableId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogItaxTableId presentation only field.
	 * @see #getLogItaxTableId
	 */
	public void setLogItaxTableId(String value) {
		logItaxTableId = value;
	}

	/**
	 * Returns the LogItaxRequestType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogItaxRequestType presentation only field.
	 * @see #setLogItaxRequestType
	 */
	public String getLogItaxRequestType()
	{
		return logItaxRequestType;
	}
		
	/**
	 * Sets the LogItaxRequestType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogItaxRequestType presentation only field.
	 * @see #getLogItaxRequestType
	 */
	public void setLogItaxRequestType(String value) {
		logItaxRequestType = value;
	}

	/**
	 * Returns the LogItaxReturnStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LogItaxReturnStatus presentation only field.
	 * @see #setLogItaxReturnStatus
	 */
	public String getLogItaxReturnStatus()
	{
		return logItaxReturnStatus;
	}
		
	/**
	 * Sets the LogItaxReturnStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LogItaxReturnStatus presentation only field.
	 * @see #getLogItaxReturnStatus
	 */
	public void setLogItaxReturnStatus(String value) {
		logItaxReturnStatus = value;
	}



    /**
	 * Returns the JSF UI component for the LogItems table.
	 * @return the JSF UI component for the LogItems table.
	 */
	public CustomHtmlDataTable getLogItemsTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:LogItems"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getLogItemsColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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
	 * Selected rows for logItems table.
	 */
	private String logItemsSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the LogItems table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setLogItemsSelectedRows
	 */
		public String getLogItemsSelectedRows() {
		return logItemsSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void logItemsClearSelectedRows(ActionEvent e) {
		//logItemsSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the LogItems table. 
	 * @param value the new selected rows.
	 * @see #getLogItemsSelectedRows
	 */
	public void setLogItemsSelectedRows(String value) {
		logItemsSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table logItems.
	 * @return the selected object from table logItems.
	 */
	protected VlogModel getLogItemsSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getLogItemsSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (VlogModel) logItemsTableModel.get(Integer.parseInt(rowIndex));
	}

	private int logItemsDataScrollerPage = 1;
    
    public int getLogItemsDataScrollerPage() {
    	return logItemsDataScrollerPage;
    }
    
    public void setLogItemsDataScrollerPage(int page) {
    	this.logItemsDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void logItemsDataClearSelectedPage() {
    	logItemsDataScrollerPage = 1;
    }
    
    /**
     *	Set the LogItemsDataScroller to the last page.
     */
    public void setLogItemsDataScrollerToLastPage()
    {
    	getLogItemsTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportLogItemsData()
	{
		return "";
	}



	
	/**
	 * Sorter for logItems table.
	 */
	protected SortHelper logItemsSorter = new SortHelper("logEndTimestamp", true);

    /**
	 * Returns the SortHelper object for the LogItems table.
	 * @return the SortHelper object for the LogItems table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getLogItemsSorter() {
		return logItemsSorter;
	}
	
    /**
	 * Data model for logItems table.
	 */
	protected List logItemsTableModel = null;

    /**
	 * Returns the data model for the logItems table.
	 * @return the data model for the logItems table.
	 */
	public List getLogItemsTableModel()
	{	
		List valuesBO = getLogItems();

		// Build a new list so sorting doesn't affect business object.
		logItemsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			logItemsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		logItemsSorter.sort(logItemsTableModel);

		return logItemsTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the TrxLogItems table.
	 * @return the JSF UI component for the TrxLogItems table.
	 */
	public CustomHtmlDataTable getTrxLogItemsTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:TrxLogItems"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTrxLogItemsColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-right,");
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
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for trxLogItems table.
	 */
	private String trxLogItemsSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the TrxLogItems table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setTrxLogItemsSelectedRows
	 */
		public String getTrxLogItemsSelectedRows() {
		return trxLogItemsSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void trxLogItemsClearSelectedRows(ActionEvent e) {
		//trxLogItemsSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the TrxLogItems table. 
	 * @param value the new selected rows.
	 * @see #getTrxLogItemsSelectedRows
	 */
	public void setTrxLogItemsSelectedRows(String value) {
		trxLogItemsSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table trxLogItems.
	 * @return the selected object from table trxLogItems.
	 */
	protected VlogaModel getTrxLogItemsSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getTrxLogItemsSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (VlogaModel) trxLogItemsTableModel.get(Integer.parseInt(rowIndex));
	}

	private int trxLogItemsDataScrollerPage = 1;
    
    public int getTrxLogItemsDataScrollerPage() {
    	return trxLogItemsDataScrollerPage;
    }
    
    public void setTrxLogItemsDataScrollerPage(int page) {
    	this.trxLogItemsDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void trxLogItemsDataClearSelectedPage() {
    	trxLogItemsDataScrollerPage = 1;
    }
    
    /**
     *	Set the TrxLogItemsDataScroller to the last page.
     */
    public void setTrxLogItemsDataScrollerToLastPage()
    {
    	getTrxLogItemsTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTrxLogItemsData()
	{
		return "";
	}



	
	/**
	 * Sorter for trxLogItems table.
	 */
	protected SortHelper trxLogItemsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TrxLogItems table.
	 * @return the SortHelper object for the TrxLogItems table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTrxLogItemsSorter() {
		return trxLogItemsSorter;
	}
	
    /**
	 * Data model for trxLogItems table.
	 */
	protected List trxLogItemsTableModel = null;

    /**
	 * Returns the data model for the trxLogItems table.
	 * @return the data model for the trxLogItems table.
	 */
	public List getTrxLogItemsTableModel()
	{	
		List valuesBO = getTrxLogItems();

		// Build a new list so sorting doesn't affect business object.
		trxLogItemsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			trxLogItemsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		trxLogItemsSorter.sort(trxLogItemsTableModel);

		return trxLogItemsTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the TransactionLoggingDetailItem table.
	 * @return the JSF UI component for the TransactionLoggingDetailItem table.
	 */
	public CustomHtmlDataTable getTransactionLoggingDetailItemTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:TransactionLoggingDetailItem"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTransactionLoggingDetailItemColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int transactionLoggingDetailItemDataScrollerPage = 1;
    
    public int getTransactionLoggingDetailItemDataScrollerPage() {
    	return transactionLoggingDetailItemDataScrollerPage;
    }
    
    public void setTransactionLoggingDetailItemDataScrollerPage(int page) {
    	this.transactionLoggingDetailItemDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void transactionLoggingDetailItemDataClearSelectedPage() {
    	transactionLoggingDetailItemDataScrollerPage = 1;
    }
    
    /**
     *	Set the TransactionLoggingDetailItemDataScroller to the last page.
     */
    public void setTransactionLoggingDetailItemDataScrollerToLastPage()
    {
    	getTransactionLoggingDetailItemTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTransactionLoggingDetailItemData()
	{
		return "";
	}



	
	/**
	 * Sorter for transactionLoggingDetailItem table.
	 */
	protected SortHelper transactionLoggingDetailItemSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TransactionLoggingDetailItem table.
	 * @return the SortHelper object for the TransactionLoggingDetailItem table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTransactionLoggingDetailItemSorter() {
		return transactionLoggingDetailItemSorter;
	}
	
    /**
	 * Data model for transactionLoggingDetailItem table.
	 */
	protected List transactionLoggingDetailItemTableModel = null;

    /**
	 * Returns the data model for the transactionLoggingDetailItem table.
	 * @return the data model for the transactionLoggingDetailItem table.
	 */
	public List getTransactionLoggingDetailItemTableModel()
	{	
		List valuesBO = getTransactionLoggingDetailItem();

		// Build a new list so sorting doesn't affect business object.
		transactionLoggingDetailItemTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			transactionLoggingDetailItemTableModel.add(valuesBO.get(i));
		}

		// Sort list
		transactionLoggingDetailItemSorter.sort(transactionLoggingDetailItemTableModel);

		return transactionLoggingDetailItemTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the MaintenanceEventLogItems table.
	 * @return the JSF UI component for the MaintenanceEventLogItems table.
	 */
	public CustomHtmlDataTable getMaintenanceEventLogItemsTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:MaintenanceEventLogItems"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getMaintenanceEventLogItemsColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-right,");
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
		buf.append("list-column-right,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for maintenanceEventLogItems table.
	 */
	private String maintenanceEventLogItemsSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the MaintenanceEventLogItems table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setMaintenanceEventLogItemsSelectedRows
	 */
		public String getMaintenanceEventLogItemsSelectedRows() {
		return maintenanceEventLogItemsSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void maintenanceEventLogItemsClearSelectedRows(ActionEvent e) {
		//maintenanceEventLogItemsSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the MaintenanceEventLogItems table. 
	 * @param value the new selected rows.
	 * @see #getMaintenanceEventLogItemsSelectedRows
	 */
	public void setMaintenanceEventLogItemsSelectedRows(String value) {
		maintenanceEventLogItemsSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table maintenanceEventLogItems.
	 * @return the selected object from table maintenanceEventLogItems.
	 */
	protected VlogsModel getMaintenanceEventLogItemsSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getMaintenanceEventLogItemsSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (VlogsModel) maintenanceEventLogItemsTableModel.get(Integer.parseInt(rowIndex));
	}

	private int maintenanceEventLogItemsDataScrollerPage = 1;
    
    public int getMaintenanceEventLogItemsDataScrollerPage() {
    	return maintenanceEventLogItemsDataScrollerPage;
    }
    
    public void setMaintenanceEventLogItemsDataScrollerPage(int page) {
    	this.maintenanceEventLogItemsDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void maintenanceEventLogItemsDataClearSelectedPage() {
    	maintenanceEventLogItemsDataScrollerPage = 1;
    }
    
    /**
     *	Set the MaintenanceEventLogItemsDataScroller to the last page.
     */
    public void setMaintenanceEventLogItemsDataScrollerToLastPage()
    {
    	getMaintenanceEventLogItemsTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportMaintenanceEventLogItemsData()
	{
		return "";
	}



	
	/**
	 * Sorter for maintenanceEventLogItems table.
	 */
	protected SortHelper maintenanceEventLogItemsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the MaintenanceEventLogItems table.
	 * @return the SortHelper object for the MaintenanceEventLogItems table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getMaintenanceEventLogItemsSorter() {
		return maintenanceEventLogItemsSorter;
	}
	
    /**
	 * Data model for maintenanceEventLogItems table.
	 */
	protected List maintenanceEventLogItemsTableModel = null;

    /**
	 * Returns the data model for the maintenanceEventLogItems table.
	 * @return the data model for the maintenanceEventLogItems table.
	 */
	public List getMaintenanceEventLogItemsTableModel()
	{	
		List valuesBO = getMaintenanceEventLogItems();

		// Build a new list so sorting doesn't affect business object.
		maintenanceEventLogItemsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			maintenanceEventLogItemsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		maintenanceEventLogItemsSorter.sort(maintenanceEventLogItemsTableModel);

		return maintenanceEventLogItemsTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the MaintenanceEventLoggingDetailItem table.
	 * @return the JSF UI component for the MaintenanceEventLoggingDetailItem table.
	 */
	public CustomHtmlDataTable getMaintenanceEventLoggingDetailItemTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:MaintenanceEventLoggingDetailItem"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getMaintenanceEventLoggingDetailItemColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int maintenanceEventLoggingDetailItemDataScrollerPage = 1;
    
    public int getMaintenanceEventLoggingDetailItemDataScrollerPage() {
    	return maintenanceEventLoggingDetailItemDataScrollerPage;
    }
    
    public void setMaintenanceEventLoggingDetailItemDataScrollerPage(int page) {
    	this.maintenanceEventLoggingDetailItemDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void maintenanceEventLoggingDetailItemDataClearSelectedPage() {
    	maintenanceEventLoggingDetailItemDataScrollerPage = 1;
    }
    
    /**
     *	Set the MaintenanceEventLoggingDetailItemDataScroller to the last page.
     */
    public void setMaintenanceEventLoggingDetailItemDataScrollerToLastPage()
    {
    	getMaintenanceEventLoggingDetailItemTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportMaintenanceEventLoggingDetailItemData()
	{
		return "";
	}



	
	/**
	 * Sorter for maintenanceEventLoggingDetailItem table.
	 */
	protected SortHelper maintenanceEventLoggingDetailItemSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the MaintenanceEventLoggingDetailItem table.
	 * @return the SortHelper object for the MaintenanceEventLoggingDetailItem table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getMaintenanceEventLoggingDetailItemSorter() {
		return maintenanceEventLoggingDetailItemSorter;
	}
	
    /**
	 * Data model for maintenanceEventLoggingDetailItem table.
	 */
	protected List maintenanceEventLoggingDetailItemTableModel = null;

    /**
	 * Returns the data model for the maintenanceEventLoggingDetailItem table.
	 * @return the data model for the maintenanceEventLoggingDetailItem table.
	 */
	public List getMaintenanceEventLoggingDetailItemTableModel()
	{	
		List valuesBO = getMaintenanceEventLoggingDetailItem();

		// Build a new list so sorting doesn't affect business object.
		maintenanceEventLoggingDetailItemTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			maintenanceEventLoggingDetailItemTableModel.add(valuesBO.get(i));
		}

		// Sort list
		maintenanceEventLoggingDetailItemSorter.sort(maintenanceEventLoggingDetailItemTableModel);

		return maintenanceEventLoggingDetailItemTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the BusinessRuleLogItems table.
	 * @return the JSF UI component for the BusinessRuleLogItems table.
	 */
	public CustomHtmlDataTable getBusinessRuleLogItemsTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:BusinessRuleLogItems"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getBusinessRuleLogItemsColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-right,");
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
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for businessRuleLogItems table.
	 */
	private String businessRuleLogItemsSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the BusinessRuleLogItems table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setBusinessRuleLogItemsSelectedRows
	 */
		public String getBusinessRuleLogItemsSelectedRows() {
		return businessRuleLogItemsSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void businessRuleLogItemsClearSelectedRows(ActionEvent e) {
		//businessRuleLogItemsSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the BusinessRuleLogItems table. 
	 * @param value the new selected rows.
	 * @see #getBusinessRuleLogItemsSelectedRows
	 */
	public void setBusinessRuleLogItemsSelectedRows(String value) {
		businessRuleLogItemsSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table businessRuleLogItems.
	 * @return the selected object from table businessRuleLogItems.
	 */
	protected VlogtModel getBusinessRuleLogItemsSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getBusinessRuleLogItemsSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (VlogtModel) businessRuleLogItemsTableModel.get(Integer.parseInt(rowIndex));
	}

	private int businessRuleLogItemsDataScrollerPage = 1;
    
    public int getBusinessRuleLogItemsDataScrollerPage() {
    	return businessRuleLogItemsDataScrollerPage;
    }
    
    public void setBusinessRuleLogItemsDataScrollerPage(int page) {
    	this.businessRuleLogItemsDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void businessRuleLogItemsDataClearSelectedPage() {
    	businessRuleLogItemsDataScrollerPage = 1;
    }
    
    /**
     *	Set the BusinessRuleLogItemsDataScroller to the last page.
     */
    public void setBusinessRuleLogItemsDataScrollerToLastPage()
    {
    	getBusinessRuleLogItemsTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportBusinessRuleLogItemsData()
	{
		return "";
	}



	
	/**
	 * Sorter for businessRuleLogItems table.
	 */
	protected SortHelper businessRuleLogItemsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the BusinessRuleLogItems table.
	 * @return the SortHelper object for the BusinessRuleLogItems table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getBusinessRuleLogItemsSorter() {
		return businessRuleLogItemsSorter;
	}
	
    /**
	 * Data model for businessRuleLogItems table.
	 */
	protected List businessRuleLogItemsTableModel = null;

    /**
	 * Returns the data model for the businessRuleLogItems table.
	 * @return the data model for the businessRuleLogItems table.
	 */
	public List getBusinessRuleLogItemsTableModel()
	{	
		List valuesBO = getBusinessRuleLogItems();

		// Build a new list so sorting doesn't affect business object.
		businessRuleLogItemsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			businessRuleLogItemsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		businessRuleLogItemsSorter.sort(businessRuleLogItemsTableModel);

		return businessRuleLogItemsTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the BusinessRuleLoggingDetailItem table.
	 * @return the JSF UI component for the BusinessRuleLoggingDetailItem table.
	 */
	public CustomHtmlDataTable getBusinessRuleLoggingDetailItemTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:BusinessRuleLoggingDetailItem"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getBusinessRuleLoggingDetailItemColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int businessRuleLoggingDetailItemDataScrollerPage = 1;
    
    public int getBusinessRuleLoggingDetailItemDataScrollerPage() {
    	return businessRuleLoggingDetailItemDataScrollerPage;
    }
    
    public void setBusinessRuleLoggingDetailItemDataScrollerPage(int page) {
    	this.businessRuleLoggingDetailItemDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void businessRuleLoggingDetailItemDataClearSelectedPage() {
    	businessRuleLoggingDetailItemDataScrollerPage = 1;
    }
    
    /**
     *	Set the BusinessRuleLoggingDetailItemDataScroller to the last page.
     */
    public void setBusinessRuleLoggingDetailItemDataScrollerToLastPage()
    {
    	getBusinessRuleLoggingDetailItemTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportBusinessRuleLoggingDetailItemData()
	{
		return "";
	}



	
	/**
	 * Sorter for businessRuleLoggingDetailItem table.
	 */
	protected SortHelper businessRuleLoggingDetailItemSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the BusinessRuleLoggingDetailItem table.
	 * @return the SortHelper object for the BusinessRuleLoggingDetailItem table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getBusinessRuleLoggingDetailItemSorter() {
		return businessRuleLoggingDetailItemSorter;
	}
	
    /**
	 * Data model for businessRuleLoggingDetailItem table.
	 */
	protected List businessRuleLoggingDetailItemTableModel = null;

    /**
	 * Returns the data model for the businessRuleLoggingDetailItem table.
	 * @return the data model for the businessRuleLoggingDetailItem table.
	 */
	public List getBusinessRuleLoggingDetailItemTableModel()
	{	
		List valuesBO = getBusinessRuleLoggingDetailItem();

		// Build a new list so sorting doesn't affect business object.
		businessRuleLoggingDetailItemTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			businessRuleLoggingDetailItemTableModel.add(valuesBO.get(i));
		}

		// Sort list
		businessRuleLoggingDetailItemSorter.sort(businessRuleLoggingDetailItemTableModel);

		return businessRuleLoggingDetailItemTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the ExtractLogItems table.
	 * @return the JSF UI component for the ExtractLogItems table.
	 */
	public CustomHtmlDataTable getExtractLogItemsTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ExtractLogItems"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getExtractLogItemsColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-right,");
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
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for extractLogItems table.
	 */
	private String extractLogItemsSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ExtractLogItems table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setExtractLogItemsSelectedRows
	 */
		public String getExtractLogItemsSelectedRows() {
		return extractLogItemsSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void extractLogItemsClearSelectedRows(ActionEvent e) {
		//extractLogItemsSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ExtractLogItems table. 
	 * @param value the new selected rows.
	 * @see #getExtractLogItemsSelectedRows
	 */
	public void setExtractLogItemsSelectedRows(String value) {
		extractLogItemsSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table extractLogItems.
	 * @return the selected object from table extractLogItems.
	 */
	protected VlogeModel getExtractLogItemsSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getExtractLogItemsSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (VlogeModel) extractLogItemsTableModel.get(Integer.parseInt(rowIndex));
	}

	private int extractLogItemsDataScrollerPage = 1;
    
    public int getExtractLogItemsDataScrollerPage() {
    	return extractLogItemsDataScrollerPage;
    }
    
    public void setExtractLogItemsDataScrollerPage(int page) {
    	this.extractLogItemsDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void extractLogItemsDataClearSelectedPage() {
    	extractLogItemsDataScrollerPage = 1;
    }
    
    /**
     *	Set the ExtractLogItemsDataScroller to the last page.
     */
    public void setExtractLogItemsDataScrollerToLastPage()
    {
    	getExtractLogItemsTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportExtractLogItemsData()
	{
		return "";
	}



	
	/**
	 * Sorter for extractLogItems table.
	 */
	protected SortHelper extractLogItemsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ExtractLogItems table.
	 * @return the SortHelper object for the ExtractLogItems table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getExtractLogItemsSorter() {
		return extractLogItemsSorter;
	}
	
    /**
	 * Data model for extractLogItems table.
	 */
	protected List extractLogItemsTableModel = null;

    /**
	 * Returns the data model for the extractLogItems table.
	 * @return the data model for the extractLogItems table.
	 */
	public List getExtractLogItemsTableModel()
	{	
		List valuesBO = getExtractLogItems();

		// Build a new list so sorting doesn't affect business object.
		extractLogItemsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			extractLogItemsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		extractLogItemsSorter.sort(extractLogItemsTableModel);

		return extractLogItemsTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the ExtractLoggingDetailItem table.
	 * @return the JSF UI component for the ExtractLoggingDetailItem table.
	 */
	public CustomHtmlDataTable getExtractLoggingDetailItemTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ExtractLoggingDetailItem"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getExtractLoggingDetailItemColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int extractLoggingDetailItemDataScrollerPage = 1;
    
    public int getExtractLoggingDetailItemDataScrollerPage() {
    	return extractLoggingDetailItemDataScrollerPage;
    }
    
    public void setExtractLoggingDetailItemDataScrollerPage(int page) {
    	this.extractLoggingDetailItemDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void extractLoggingDetailItemDataClearSelectedPage() {
    	extractLoggingDetailItemDataScrollerPage = 1;
    }
    
    /**
     *	Set the ExtractLoggingDetailItemDataScroller to the last page.
     */
    public void setExtractLoggingDetailItemDataScrollerToLastPage()
    {
    	getExtractLoggingDetailItemTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportExtractLoggingDetailItemData()
	{
		return "";
	}



	
	/**
	 * Sorter for extractLoggingDetailItem table.
	 */
	protected SortHelper extractLoggingDetailItemSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ExtractLoggingDetailItem table.
	 * @return the SortHelper object for the ExtractLoggingDetailItem table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getExtractLoggingDetailItemSorter() {
		return extractLoggingDetailItemSorter;
	}
	
    /**
	 * Data model for extractLoggingDetailItem table.
	 */
	protected List extractLoggingDetailItemTableModel = null;

    /**
	 * Returns the data model for the extractLoggingDetailItem table.
	 * @return the data model for the extractLoggingDetailItem table.
	 */
	public List getExtractLoggingDetailItemTableModel()
	{	
		List valuesBO = getExtractLoggingDetailItem();

		// Build a new list so sorting doesn't affect business object.
		extractLoggingDetailItemTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			extractLoggingDetailItemTableModel.add(valuesBO.get(i));
		}

		// Sort list
		extractLoggingDetailItemSorter.sort(extractLoggingDetailItemTableModel);

		return extractLoggingDetailItemTableModel;
	}
	

	/**
	 * Build list of choices for logLabel.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLogLabelOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for logItaxTableId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLogItaxTableIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for logItaxRequestType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLogItaxRequestTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Log_Request_Type");
	}
	/**
	 * Build list of choices for logItaxReturnStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLogItaxReturnStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Log_Return_Status");
	}
	/**
	 * Build list of choices for businessRuleLogItemsLogItaxRequestType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBusinessRuleLogItemsLogItaxRequestTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), VlogtModel.class, "logItaxRequestType");
	}
	/**
	 * Build list of choices for businessRuleLogItemsLogItaxReturnStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBusinessRuleLogItemsLogItaxReturnStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), VlogtModel.class, "logItaxReturnStatus");
	}
	/**
	 * Build list of choices for vlogtModelLogItaxRequestType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getVlogtModelLogItaxRequestTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getVlogtModel(), "logItaxRequestType", getVlogtModel().getLogItaxRequestType());
	}
	/**
	 * Build list of choices for vlogtModelLogItaxEntryNumber.
	 * @return the list of choices.
	 */
	public List<SelectItem> getVlogtModelLogItaxEntryNumberOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getVlogtModel(), "logItaxEntryNumber", getVlogtModel().getLogItaxEntryNumber());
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