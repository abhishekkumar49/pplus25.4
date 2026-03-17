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
import com.csc.fsg.life.pplus.producer.bo.ProducerOnBoarding;
import com.csc.fsg.life.pplus.producer.bo.ProducerOnBoardingAgentBgchecks;
import com.csc.fsg.life.pplus.producer.bo.ProducerOnBoardingRecord;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerMaintenanceOnBoardingService;

/**
 * Basic backing bean for the ProducerMaintenanceOnBoarding event.
 */
@SuppressWarnings("unused")
public class ProducerMaintenanceOnBoardingBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerMaintenanceOnBoarding";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** ProducerOnBoarding Business Object. */
	protected ProducerOnBoarding producerOnBoarding;
	
	/** ProducerOnBoardingRecord Business Object. */
	protected ProducerOnBoardingRecord producerOnBoardingRecord;
	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property confirm. */
	protected String confirm;

	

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
		
		producerOnBoarding = (ProducerOnBoarding)initObject(producerOnBoarding, ProducerOnBoarding.class);
		producerOnBoardingRecord = (ProducerOnBoardingRecord)initObject(producerOnBoardingRecord, ProducerOnBoardingRecord.class);

		setInitialized(true);	
	}

	/**
	 * Gets the ProducerMaintenanceOnBoardingService business service.
	 * @return The service.
	 */
	public ProducerMaintenanceOnBoardingService getProducerMaintenanceOnBoardingService() {
		return (ProducerMaintenanceOnBoardingService)getService("producerMaintenanceOnBoardingService");
	}

	/**
	 * Returns the ProducerOnBoarding business object.
	 * @return the ProducerOnBoarding business object.
	 * @see #setProducerOnBoarding
	 */
	public ProducerOnBoarding getProducerOnBoarding() {
		return producerOnBoarding;
	}
	
	/**
	 * Sets the ProducerOnBoarding business object.
	 * @param producerOnBoarding the new value for the ProducerOnBoarding business object.
	 * @see #getProducerOnBoarding
	 */
	public void setProducerOnBoarding(ProducerOnBoarding producerOnBoarding) {
		this.producerOnBoarding = producerOnBoarding;
	}

	/**
	 * Returns the ProducerOnBoardingRecord business object.
	 * @return the ProducerOnBoardingRecord business object.
	 * @see #setProducerOnBoardingRecord
	 */
	public ProducerOnBoardingRecord getProducerOnBoardingRecord() {
		return producerOnBoardingRecord;
	}
	
	/**
	 * Sets the ProducerOnBoardingRecord business object.
	 * @param producerOnBoardingRecord the new value for the ProducerOnBoardingRecord business object.
	 * @see #getProducerOnBoardingRecord
	 */
	public void setProducerOnBoardingRecord(ProducerOnBoardingRecord producerOnBoardingRecord) {
		this.producerOnBoardingRecord = producerOnBoardingRecord;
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
	 * Returns the Confirm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Confirm presentation only field.
	 * @see #setConfirm
	 */
	public String getConfirm()
	{
		return confirm;
	}
		
	/**
	 * Sets the Confirm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Confirm presentation only field.
	 * @see #getConfirm
	 */
	public void setConfirm(String value) {
		confirm = value;
	}



    /**
	 * Returns the JSF UI component for the ProducerOnBoardingAgentBgchecks table.
	 * @return the JSF UI component for the ProducerOnBoardingAgentBgchecks table.
	 */
	public CustomHtmlDataTable getProducerOnBoardingAgentBgchecksTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ProducerOnBoardingAgentBgchecks"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getProducerOnBoardingAgentBgchecksColumnClasses()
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
	 * Selected rows for producerOnBoardingAgentBgchecks table.
	 */
	private String producerOnBoardingAgentBgchecksSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProducerOnBoardingAgentBgchecks table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProducerOnBoardingAgentBgchecksSelectedRows
	 */
		public String getProducerOnBoardingAgentBgchecksSelectedRows() {
		return producerOnBoardingAgentBgchecksSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void producerOnBoardingAgentBgchecksClearSelectedRows(ActionEvent e) {
		//producerOnBoardingAgentBgchecksSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProducerOnBoardingAgentBgchecks table. 
	 * @param value the new selected rows.
	 * @see #getProducerOnBoardingAgentBgchecksSelectedRows
	 */
	public void setProducerOnBoardingAgentBgchecksSelectedRows(String value) {
		producerOnBoardingAgentBgchecksSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table producerOnBoardingAgentBgchecks.
	 * @return the selected object from table producerOnBoardingAgentBgchecks.
	 */
	protected ProducerOnBoardingAgentBgchecks getProducerOnBoardingAgentBgchecksSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProducerOnBoardingAgentBgchecksSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProducerOnBoardingAgentBgchecks) producerOnBoardingAgentBgchecksTableModel.get(Integer.parseInt(rowIndex));
	}

	private int producerOnBoardingAgentBgchecksDataScrollerPage = 1;
    
    public int getProducerOnBoardingAgentBgchecksDataScrollerPage() {
    	return producerOnBoardingAgentBgchecksDataScrollerPage;
    }
    
    public void setProducerOnBoardingAgentBgchecksDataScrollerPage(int page) {
    	this.producerOnBoardingAgentBgchecksDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void producerOnBoardingAgentBgchecksDataClearSelectedPage() {
    	producerOnBoardingAgentBgchecksDataScrollerPage = 1;
    }
    
    /**
     *	Set the ProducerOnBoardingAgentBgchecksDataScroller to the last page.
     */
    public void setProducerOnBoardingAgentBgchecksDataScrollerToLastPage()
    {
    	getProducerOnBoardingAgentBgchecksTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportProducerOnBoardingAgentBgchecksData()
	{
		return "";
	}



	
	/**
	 * Sorter for producerOnBoardingAgentBgchecks table.
	 */
	protected SortHelper producerOnBoardingAgentBgchecksSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProducerOnBoardingAgentBgchecks table.
	 * @return the SortHelper object for the ProducerOnBoardingAgentBgchecks table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProducerOnBoardingAgentBgchecksSorter() {
		return producerOnBoardingAgentBgchecksSorter;
	}
	
    /**
	 * Data model for producerOnBoardingAgentBgchecks table.
	 */
	protected List producerOnBoardingAgentBgchecksTableModel = null;

    /**
	 * Returns the data model for the producerOnBoardingAgentBgchecks table.
	 * @return the data model for the producerOnBoardingAgentBgchecks table.
	 */
	public List getProducerOnBoardingAgentBgchecksTableModel()
	{	
		List valuesBO = getProducerOnBoarding().getProducerOnBoardingAgentBgchecks();

		// Build a new list so sorting doesn't affect business object.
		producerOnBoardingAgentBgchecksTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			producerOnBoardingAgentBgchecksTableModel.add(valuesBO.get(i));
		}

		// Sort list
		producerOnBoardingAgentBgchecksSorter.sort(producerOnBoardingAgentBgchecksTableModel);

		return producerOnBoardingAgentBgchecksTableModel;
	}
	

	/**
	 * Build list of choices for producerOnBoardingRecordRequestType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerOnBoardingRecordRequestTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerOnBoardingRecord(), "requestType", getProducerOnBoardingRecord().getRequestType());
	}
	/**
	 * Build list of choices for producerOnBoardingRecordRequestStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerOnBoardingRecordRequestStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerOnBoardingRecord(), "requestStatus", getProducerOnBoardingRecord().getRequestStatus());
	}
	/**
	 * Build list of choices for producerOnBoardingRecordResults.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerOnBoardingRecordResultsOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerOnBoardingRecord(), "results", getProducerOnBoardingRecord().getResults());
	}
	/**
	 * Build list of choices for producerOnBoardingRecordVendor.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerOnBoardingRecordVendorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerOnBoardingRecord(), "vendor", getProducerOnBoardingRecord().getVendor());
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