package com.csc.fsg.life.webapp.pplus.template;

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
import com.csc.fsg.life.pplus.arch.bo.BgcheckModel;
import com.csc.fsg.life.pplus.template.bo.ProducerOnBoardingTemplateRecord;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerOnBoardingTemplateService;

/**
 * Basic backing bean for the ProducerOnBoardingTemplate event.
 */
@SuppressWarnings("unused")
public class ProducerOnBoardingTemplateBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerOnBoardingTemplate";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** ProducerOnBoardingTemplateRecord Business Object. */
	protected ProducerOnBoardingTemplateRecord producerOnBoardingTemplateRecord;
	
	/** List supporting table for object BgcheckModel. */
	protected List bgcheckModel = new ArrayList();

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
		
		producerOnBoardingTemplateRecord = (ProducerOnBoardingTemplateRecord)initObject(producerOnBoardingTemplateRecord, ProducerOnBoardingTemplateRecord.class);

		setInitialized(true);	
	}

	/**
	 * Gets the ProducerOnBoardingTemplateService business service.
	 * @return The service.
	 */
	public ProducerOnBoardingTemplateService getProducerOnBoardingTemplateService() {
		return (ProducerOnBoardingTemplateService)getService("producerOnBoardingTemplateService");
	}

	/**
	 * Returns the ProducerOnBoardingTemplateRecord business object.
	 * @return the ProducerOnBoardingTemplateRecord business object.
	 * @see #setProducerOnBoardingTemplateRecord
	 */
	public ProducerOnBoardingTemplateRecord getProducerOnBoardingTemplateRecord() {
		return producerOnBoardingTemplateRecord;
	}
	
	/**
	 * Sets the ProducerOnBoardingTemplateRecord business object.
	 * @param producerOnBoardingTemplateRecord the new value for the ProducerOnBoardingTemplateRecord business object.
	 * @see #getProducerOnBoardingTemplateRecord
	 */
	public void setProducerOnBoardingTemplateRecord(ProducerOnBoardingTemplateRecord producerOnBoardingTemplateRecord) {
		this.producerOnBoardingTemplateRecord = producerOnBoardingTemplateRecord;
	}

	/**
	 * Returns the list of BgcheckModel objects. 
	 * @return the list of BgcheckModel objects. 
	 */
	public List getBgcheckModel() {
		return bgcheckModel;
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
	 * Returns the JSF UI component for the BgcheckModel table.
	 * @return the JSF UI component for the BgcheckModel table.
	 */
	public CustomHtmlDataTable getBgcheckModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:BgcheckModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getBgcheckModelColumnClasses()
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
	 * Selected rows for bgcheckModel table.
	 */
	private String bgcheckModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the BgcheckModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setBgcheckModelSelectedRows
	 */
		public String getBgcheckModelSelectedRows() {
		return bgcheckModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void bgcheckModelClearSelectedRows(ActionEvent e) {
		//bgcheckModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the BgcheckModel table. 
	 * @param value the new selected rows.
	 * @see #getBgcheckModelSelectedRows
	 */
	public void setBgcheckModelSelectedRows(String value) {
		bgcheckModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table bgcheckModel.
	 * @return the selected object from table bgcheckModel.
	 */
	protected BgcheckModel getBgcheckModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getBgcheckModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (BgcheckModel) bgcheckModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int bgcheckModelDataScrollerPage = 1;
    
    public int getBgcheckModelDataScrollerPage() {
    	return bgcheckModelDataScrollerPage;
    }
    
    public void setBgcheckModelDataScrollerPage(int page) {
    	this.bgcheckModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void bgcheckModelDataClearSelectedPage() {
    	bgcheckModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the BgcheckModelDataScroller to the last page.
     */
    public void setBgcheckModelDataScrollerToLastPage()
    {
    	getBgcheckModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportBgcheckModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for bgcheckModel table.
	 */
	protected SortHelper bgcheckModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the BgcheckModel table.
	 * @return the SortHelper object for the BgcheckModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getBgcheckModelSorter() {
		return bgcheckModelSorter;
	}
	
    /**
	 * Data model for bgcheckModel table.
	 */
	protected List bgcheckModelTableModel = null;

    /**
	 * Returns the data model for the bgcheckModel table.
	 * @return the data model for the bgcheckModel table.
	 */
	public List getBgcheckModelTableModel()
	{	
		List valuesBO = getBgcheckModel();

		// Build a new list so sorting doesn't affect business object.
		bgcheckModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			bgcheckModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		bgcheckModelSorter.sort(bgcheckModelTableModel);

		return bgcheckModelTableModel;
	}
	

	/**
	 * Build list of choices for producerOnBoardingTemplateRecordRequestType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerOnBoardingTemplateRecordRequestTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerOnBoardingTemplateRecord(), "requestType", getProducerOnBoardingTemplateRecord().getRequestType());
	}
	/**
	 * Build list of choices for producerOnBoardingTemplateRecordRequestStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerOnBoardingTemplateRecordRequestStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerOnBoardingTemplateRecord(), "requestStatus", getProducerOnBoardingTemplateRecord().getRequestStatus());
	}
	/**
	 * Build list of choices for producerOnBoardingTemplateRecordResults.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerOnBoardingTemplateRecordResultsOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerOnBoardingTemplateRecord(), "results", getProducerOnBoardingTemplateRecord().getResults());
	}
	/**
	 * Build list of choices for producerOnBoardingTemplateRecordVendor.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerOnBoardingTemplateRecordVendorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerOnBoardingTemplateRecord(), "vendor", getProducerOnBoardingTemplateRecord().getVendor());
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