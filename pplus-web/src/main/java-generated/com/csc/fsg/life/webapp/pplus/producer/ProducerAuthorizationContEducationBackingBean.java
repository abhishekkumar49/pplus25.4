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
import com.csc.fsg.life.pplus.arch.bo.ProducerEducation;
import com.csc.fsg.life.pplus.producer.bo.ProducerContEducationSegment;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationContEducationService;

/**
 * Basic backing bean for the ProducerAuthorizationContEducation event.
 */
@SuppressWarnings("unused")
public class ProducerAuthorizationContEducationBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerAuthorizationContEducation";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** ProducerContEducationSegment Business Object. */
	protected ProducerContEducationSegment producerContEducationSegment;
	
	/** List supporting table for object ProducerEducation. */
	protected List producerEducation = new ArrayList();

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
		
		producerContEducationSegment = (ProducerContEducationSegment)initObject(producerContEducationSegment, ProducerContEducationSegment.class);

		setInitialized(true);	
	}

	/**
	 * Gets the ProducerAuthorizationContEducationService business service.
	 * @return The service.
	 */
	public ProducerAuthorizationContEducationService getProducerAuthorizationContEducationService() {
		return (ProducerAuthorizationContEducationService)getService("producerAuthorizationContEducationService");
	}

	/**
	 * Returns the ProducerContEducationSegment business object.
	 * @return the ProducerContEducationSegment business object.
	 * @see #setProducerContEducationSegment
	 */
	public ProducerContEducationSegment getProducerContEducationSegment() {
		return producerContEducationSegment;
	}
	
	/**
	 * Sets the ProducerContEducationSegment business object.
	 * @param producerContEducationSegment the new value for the ProducerContEducationSegment business object.
	 * @see #getProducerContEducationSegment
	 */
	public void setProducerContEducationSegment(ProducerContEducationSegment producerContEducationSegment) {
		this.producerContEducationSegment = producerContEducationSegment;
	}

	/**
	 * Returns the list of ProducerEducation objects. 
	 * @return the list of ProducerEducation objects. 
	 */
	public List getProducerEducation() {
		return producerEducation;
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
	 * Returns the JSF UI component for the ProducerEducation table.
	 * @return the JSF UI component for the ProducerEducation table.
	 */
	public CustomHtmlDataTable getProducerEducationTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ProducerEducation"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getProducerEducationColumnClasses()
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

	/**
	 * Selected rows for producerEducation table.
	 */
	private String producerEducationSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProducerEducation table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProducerEducationSelectedRows
	 */
		public String getProducerEducationSelectedRows() {
		return producerEducationSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void producerEducationClearSelectedRows(ActionEvent e) {
		//producerEducationSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProducerEducation table. 
	 * @param value the new selected rows.
	 * @see #getProducerEducationSelectedRows
	 */
	public void setProducerEducationSelectedRows(String value) {
		producerEducationSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table producerEducation.
	 * @return the selected object from table producerEducation.
	 */
	protected ProducerEducation getProducerEducationSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProducerEducationSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProducerEducation) producerEducationTableModel.get(Integer.parseInt(rowIndex));
	}

	private int producerEducationDataScrollerPage = 1;
    
    public int getProducerEducationDataScrollerPage() {
    	return producerEducationDataScrollerPage;
    }
    
    public void setProducerEducationDataScrollerPage(int page) {
    	this.producerEducationDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void producerEducationDataClearSelectedPage() {
    	producerEducationDataScrollerPage = 1;
    }
    
    /**
     *	Set the ProducerEducationDataScroller to the last page.
     */
    public void setProducerEducationDataScrollerToLastPage()
    {
    	getProducerEducationTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportProducerEducationData()
	{
		return "";
	}



	
	/**
	 * Sorter for producerEducation table.
	 */
	protected SortHelper producerEducationSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProducerEducation table.
	 * @return the SortHelper object for the ProducerEducation table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProducerEducationSorter() {
		return producerEducationSorter;
	}
	
    /**
	 * Data model for producerEducation table.
	 */
	protected List producerEducationTableModel = null;

    /**
	 * Returns the data model for the producerEducation table.
	 * @return the data model for the producerEducation table.
	 */
	public List getProducerEducationTableModel()
	{	
		List valuesBO = getProducerEducation();

		// Build a new list so sorting doesn't affect business object.
		producerEducationTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			producerEducationTableModel.add(valuesBO.get(i));
		}

		// Sort list
		producerEducationSorter.sort(producerEducationTableModel);

		return producerEducationTableModel;
	}
	

	/**
	 * Build list of choices for producerEducationRegistrationStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerEducationRegistrationStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), ProducerEducation.class, "registrationStatus");
	}
	/**
	 * Build list of choices for producerContEducationSegmentStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerContEducationSegmentStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerContEducationSegment(), "stateCode", getProducerContEducationSegment().getStateCode());
	}
	/**
	 * Build list of choices for producerContEducationSegmentProductTraining.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerContEducationSegmentProductTrainingOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerContEducationSegment(), "productTraining", getProducerContEducationSegment().getProductTraining());
	}
	/**
	 * Build list of choices for producerContEducationSegmentRegistrationStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerContEducationSegmentRegistrationStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerContEducationSegment(), "registrationStatus", getProducerContEducationSegment().getRegistrationStatus());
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