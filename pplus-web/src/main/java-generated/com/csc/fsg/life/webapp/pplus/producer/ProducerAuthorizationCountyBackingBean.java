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
import com.csc.fsg.life.pplus.producer.bo.ProducerCountyAppointmentSegment;
import com.csc.fsg.life.pplus.arch.bo.CountyIndex;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationCountyService;

/**
 * Basic backing bean for the ProducerAuthorizationCounty event.
 */
@SuppressWarnings("unused")
public class ProducerAuthorizationCountyBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerAuthorizationCounty";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** ProducerCountyAppointmentSegment Business Object. */
	protected ProducerCountyAppointmentSegment producerCountyAppointmentSegment;
	
	/** List supporting table for object CountyIndex. */
	protected List countyIndex = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property confirm. */
	protected String confirm;

	
	/** Presentation only field for property apptIndicatorField. */
	protected String apptIndicatorField;

	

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
		
		producerCountyAppointmentSegment = (ProducerCountyAppointmentSegment)initObject(producerCountyAppointmentSegment, ProducerCountyAppointmentSegment.class);

		setInitialized(true);	
	}

	/**
	 * Gets the ProducerAuthorizationCountyService business service.
	 * @return The service.
	 */
	public ProducerAuthorizationCountyService getProducerAuthorizationCountyService() {
		return (ProducerAuthorizationCountyService)getService("producerAuthorizationCountyService");
	}

	/**
	 * Returns the ProducerCountyAppointmentSegment business object.
	 * @return the ProducerCountyAppointmentSegment business object.
	 * @see #setProducerCountyAppointmentSegment
	 */
	public ProducerCountyAppointmentSegment getProducerCountyAppointmentSegment() {
		return producerCountyAppointmentSegment;
	}
	
	/**
	 * Sets the ProducerCountyAppointmentSegment business object.
	 * @param producerCountyAppointmentSegment the new value for the ProducerCountyAppointmentSegment business object.
	 * @see #getProducerCountyAppointmentSegment
	 */
	public void setProducerCountyAppointmentSegment(ProducerCountyAppointmentSegment producerCountyAppointmentSegment) {
		this.producerCountyAppointmentSegment = producerCountyAppointmentSegment;
	}

	/**
	 * Returns the list of CountyIndex objects. 
	 * @return the list of CountyIndex objects. 
	 */
	public List getCountyIndex() {
		return countyIndex;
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
	 * Returns the ApptIndicatorField presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ApptIndicatorField presentation only field.
	 * @see #setApptIndicatorField
	 */
	public String getApptIndicatorField()
	{
		return apptIndicatorField;
	}
		
	/**
	 * Sets the ApptIndicatorField presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ApptIndicatorField presentation only field.
	 * @see #getApptIndicatorField
	 */
	public void setApptIndicatorField(String value) {
		apptIndicatorField = value;
	}



    /**
	 * Returns the JSF UI component for the CountyIndex table.
	 * @return the JSF UI component for the CountyIndex table.
	 */
	public CustomHtmlDataTable getCountyIndexTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:CountyIndex"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getCountyIndexColumnClasses()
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
	 * Selected rows for countyIndex table.
	 */
	private String countyIndexSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the CountyIndex table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setCountyIndexSelectedRows
	 */
		public String getCountyIndexSelectedRows() {
		return countyIndexSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void countyIndexClearSelectedRows(ActionEvent e) {
		//countyIndexSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the CountyIndex table. 
	 * @param value the new selected rows.
	 * @see #getCountyIndexSelectedRows
	 */
	public void setCountyIndexSelectedRows(String value) {
		countyIndexSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table countyIndex.
	 * @return the selected object from table countyIndex.
	 */
	protected CountyIndex getCountyIndexSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getCountyIndexSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (CountyIndex) countyIndexTableModel.get(Integer.parseInt(rowIndex));
	}

	private int countyIndexDataScrollerPage = 1;
    
    public int getCountyIndexDataScrollerPage() {
    	return countyIndexDataScrollerPage;
    }
    
    public void setCountyIndexDataScrollerPage(int page) {
    	this.countyIndexDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void countyIndexDataClearSelectedPage() {
    	countyIndexDataScrollerPage = 1;
    }
    
    /**
     *	Set the CountyIndexDataScroller to the last page.
     */
    public void setCountyIndexDataScrollerToLastPage()
    {
    	getCountyIndexTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportCountyIndexData()
	{
		return "";
	}



	
	/**
	 * Sorter for countyIndex table.
	 */
	protected SortHelper countyIndexSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the CountyIndex table.
	 * @return the SortHelper object for the CountyIndex table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCountyIndexSorter() {
		return countyIndexSorter;
	}
	
    /**
	 * Data model for countyIndex table.
	 */
	protected List countyIndexTableModel = null;

    /**
	 * Returns the data model for the countyIndex table.
	 * @return the data model for the countyIndex table.
	 */
	public List getCountyIndexTableModel()
	{	
		List valuesBO = getCountyIndex();

		// Build a new list so sorting doesn't affect business object.
		countyIndexTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			countyIndexTableModel.add(valuesBO.get(i));
		}

		// Sort list
		countyIndexSorter.sort(countyIndexTableModel);

		return countyIndexTableModel;
	}
	

	/**
	 * Build list of choices for producerCountyAppointmentSegmentStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerCountyAppointmentSegmentStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerCountyAppointmentSegment(), "stateCode", getProducerCountyAppointmentSegment().getStateCode());
	}
	/**
	 * Build list of choices for producerCountyAppointmentSegmentStatutoryCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerCountyAppointmentSegmentStatutoryCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerCountyAppointmentSegment(), "statutoryCompanyCode", getProducerCountyAppointmentSegment().getStatutoryCompanyCode());
	}
	/**
	 * Build list of choices for producerCountyAppointmentSegmentAppointmentType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerCountyAppointmentSegmentAppointmentTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerCountyAppointmentSegment(), "appointmentType", getProducerCountyAppointmentSegment().getAppointmentType());
	}
	/**
	 * Build list of choices for producerCountyAppointmentSegmentCountyStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerCountyAppointmentSegmentCountyStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerCountyAppointmentSegment(), "countyStatus", getProducerCountyAppointmentSegment().getCountyStatus());
	}
	/**
	 * Build list of choices for producerCountyAppointmentSegmentCountyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerCountyAppointmentSegmentCountyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerCountyAppointmentSegment(), "countyCode", getProducerCountyAppointmentSegment().getCountyCode());
	}
	/**
	 * Build list of choices for producerCountyAppointmentSegmentCountyTermReasonCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerCountyAppointmentSegmentCountyTermReasonCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerCountyAppointmentSegment(), "countyTermReasonCode", getProducerCountyAppointmentSegment().getCountyTermReasonCode());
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