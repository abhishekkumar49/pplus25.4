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
import com.csc.fsg.life.pplus.producer.bo.ProducerLicenseSegment;
import com.csc.fsg.life.pplus.producer.bo.ProducerLicenseLoaSegment;
import com.csc.fsg.life.pplus.arch.bo.LicenseIndex;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationLicenseService;

/**
 * Basic backing bean for the ProducerAuthorizationLicense event.
 */
@SuppressWarnings("unused")
public class ProducerAuthorizationLicenseBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerAuthorizationLicense";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** ProducerLicenseSegment Business Object. */
	protected ProducerLicenseSegment producerLicenseSegment;
	
	/** ProducerLicenseLoaSegment Business Object. */
	protected ProducerLicenseLoaSegment producerLicenseLoaSegment;
	
	/** List supporting table for object LicenseIndex. */
	protected List licenseIndex = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property checkActive. */
	protected boolean checkActive;

	
	/** Presentation only field for property confirm. */
	protected String confirm;

	
	/** Presentation only field for property actionfield. */
	protected String actionfield;

	
	/** Presentation only field for property residentInd. */
	protected boolean residentInd;

	
	/** Presentation only field for property licLOA. */
	protected String licLOA;

	
	/** Presentation only field for property loaEffDate. */
	protected Date loaEffDate;

	
	/** Presentation only field for property loaStatus. */
	protected String loaStatus;

	
	/** Presentation only field for property loaTerminationDate. */
	protected Date loaTerminationDate;

	
	/** Presentation only field for property loaTermReason. */
	protected String loaTermReason;

	
	/** Presentation only field for property comments. */
	protected String comments;

	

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
		
		producerLicenseSegment = (ProducerLicenseSegment)initObject(producerLicenseSegment, ProducerLicenseSegment.class);
		producerLicenseLoaSegment = (ProducerLicenseLoaSegment)initObject(producerLicenseLoaSegment, ProducerLicenseLoaSegment.class);

		
		// Presentation only default values
		actionfield = SelectHelper.getDefaultValue(getUserContext(), "ActionFieldLicense");
		licLOA = SelectHelper.getDefaultValue(getUserContext(), "LobCode");
		loaStatus = SelectHelper.getDefaultValue(getUserContext(), "LicenseStatus");
		loaTermReason = SelectHelper.getDefaultValue(getUserContext(), "TerminationReason");
		setInitialized(true);	
	}

	/**
	 * Gets the ProducerAuthorizationLicenseService business service.
	 * @return The service.
	 */
	public ProducerAuthorizationLicenseService getProducerAuthorizationLicenseService() {
		return (ProducerAuthorizationLicenseService)getService("producerAuthorizationLicenseService");
	}

	/**
	 * Returns the ProducerLicenseSegment business object.
	 * @return the ProducerLicenseSegment business object.
	 * @see #setProducerLicenseSegment
	 */
	public ProducerLicenseSegment getProducerLicenseSegment() {
		return producerLicenseSegment;
	}
	
	/**
	 * Sets the ProducerLicenseSegment business object.
	 * @param producerLicenseSegment the new value for the ProducerLicenseSegment business object.
	 * @see #getProducerLicenseSegment
	 */
	public void setProducerLicenseSegment(ProducerLicenseSegment producerLicenseSegment) {
		this.producerLicenseSegment = producerLicenseSegment;
	}

	/**
	 * Returns the ProducerLicenseLoaSegment business object.
	 * @return the ProducerLicenseLoaSegment business object.
	 * @see #setProducerLicenseLoaSegment
	 */
	public ProducerLicenseLoaSegment getProducerLicenseLoaSegment() {
		return producerLicenseLoaSegment;
	}
	
	/**
	 * Sets the ProducerLicenseLoaSegment business object.
	 * @param producerLicenseLoaSegment the new value for the ProducerLicenseLoaSegment business object.
	 * @see #getProducerLicenseLoaSegment
	 */
	public void setProducerLicenseLoaSegment(ProducerLicenseLoaSegment producerLicenseLoaSegment) {
		this.producerLicenseLoaSegment = producerLicenseLoaSegment;
	}

	/**
	 * Returns the list of LicenseIndex objects. 
	 * @return the list of LicenseIndex objects. 
	 */
	public List getLicenseIndex() {
		return licenseIndex;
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
	 * Returns the CheckActive presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CheckActive presentation only field.
	 * @see #setCheckActive
	 */
	public boolean getCheckActive()
	{
		return checkActive;
	}
		
	/**
	 * Sets the CheckActive presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CheckActive presentation only field.
	 * @see #getCheckActive
	 */
	public void setCheckActive(boolean value) {
		checkActive = value;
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
	 * Returns the Actionfield presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Actionfield presentation only field.
	 * @see #setActionfield
	 */
	public String getActionfield()
	{
		return actionfield;
	}
		
	/**
	 * Sets the Actionfield presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Actionfield presentation only field.
	 * @see #getActionfield
	 */
	public void setActionfield(String value) {
		actionfield = value;
	}

	/**
	 * Returns the ResidentInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ResidentInd presentation only field.
	 * @see #setResidentInd
	 */
	public boolean getResidentInd()
	{
		return residentInd;
	}
		
	/**
	 * Sets the ResidentInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ResidentInd presentation only field.
	 * @see #getResidentInd
	 */
	public void setResidentInd(boolean value) {
		residentInd = value;
	}

	/**
	 * Returns the LicLOA presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LicLOA presentation only field.
	 * @see #setLicLOA
	 */
	public String getLicLOA()
	{
		return licLOA;
	}
		
	/**
	 * Sets the LicLOA presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LicLOA presentation only field.
	 * @see #getLicLOA
	 */
	public void setLicLOA(String value) {
		licLOA = value;
	}

	/**
	 * Returns the LoaEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LoaEffDate presentation only field.
	 * @see #setLoaEffDate
	 */
	public Date getLoaEffDate()
	{
		return loaEffDate;
	}
		
	/**
	 * Sets the LoaEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LoaEffDate presentation only field.
	 * @see #getLoaEffDate
	 */
	public void setLoaEffDate(Date value) {
		loaEffDate = value;
	}

	/**
	 * Returns the LoaStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LoaStatus presentation only field.
	 * @see #setLoaStatus
	 */
	public String getLoaStatus()
	{
		return loaStatus;
	}
		
	/**
	 * Sets the LoaStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LoaStatus presentation only field.
	 * @see #getLoaStatus
	 */
	public void setLoaStatus(String value) {
		loaStatus = value;
	}

	/**
	 * Returns the LoaTerminationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LoaTerminationDate presentation only field.
	 * @see #setLoaTerminationDate
	 */
	public Date getLoaTerminationDate()
	{
		return loaTerminationDate;
	}
		
	/**
	 * Sets the LoaTerminationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LoaTerminationDate presentation only field.
	 * @see #getLoaTerminationDate
	 */
	public void setLoaTerminationDate(Date value) {
		loaTerminationDate = value;
	}

	/**
	 * Returns the LoaTermReason presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LoaTermReason presentation only field.
	 * @see #setLoaTermReason
	 */
	public String getLoaTermReason()
	{
		return loaTermReason;
	}
		
	/**
	 * Sets the LoaTermReason presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LoaTermReason presentation only field.
	 * @see #getLoaTermReason
	 */
	public void setLoaTermReason(String value) {
		loaTermReason = value;
	}

	/**
	 * Returns the Comments presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Comments presentation only field.
	 * @see #setComments
	 */
	public String getComments()
	{
		return comments;
	}
		
	/**
	 * Sets the Comments presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Comments presentation only field.
	 * @see #getComments
	 */
	public void setComments(String value) {
		comments = value;
	}



	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getLicenseIndexColumnClasses()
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
	 * Selected rows for licenseIndex table.
	 */
	private String licenseIndexSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the LicenseIndex table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setLicenseIndexSelectedRows
	 */
		public String getLicenseIndexSelectedRows() {
		return licenseIndexSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void licenseIndexClearSelectedRows(ActionEvent e) {
		//licenseIndexSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the LicenseIndex table. 
	 * @param value the new selected rows.
	 * @see #getLicenseIndexSelectedRows
	 */
	public void setLicenseIndexSelectedRows(String value) {
		licenseIndexSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table licenseIndex.
	 * @return the selected object from table licenseIndex.
	 */
	protected LicenseIndex getLicenseIndexSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getLicenseIndexSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (LicenseIndex) licenseIndexTableModel.get(Integer.parseInt(rowIndex));
	}


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportLicenseIndexData()
	{
		return "";
	}



	
	/**
	 * Sorter for licenseIndex table.
	 */
	protected SortHelper licenseIndexSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the LicenseIndex table.
	 * @return the SortHelper object for the LicenseIndex table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getLicenseIndexSorter() {
		return licenseIndexSorter;
	}
	
    /**
	 * Data model for licenseIndex table.
	 */
	protected List licenseIndexTableModel = null;

    /**
	 * Returns the data model for the licenseIndex table.
	 * @return the data model for the licenseIndex table.
	 */
	public List getLicenseIndexTableModel()
	{	
		List valuesBO = getLicenseIndex();

		// Build a new list so sorting doesn't affect business object.
		licenseIndexTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			licenseIndexTableModel.add(valuesBO.get(i));
		}

		// Sort list
		licenseIndexSorter.sort(licenseIndexTableModel);

		return licenseIndexTableModel;
	}
	

	/**
	 * Build list of choices for actionfield.
	 * @return the list of choices.
	 */
	public List<SelectItem> getActionfieldOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ActionFieldLicense");
	}
	/**
	 * Build list of choices for producerLicenseSegmentStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerLicenseSegmentStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerLicenseSegment(), "stateCode", getProducerLicenseSegment().getStateCode());
	}
	/**
	 * Build list of choices for producerLicenseSegmentLicenseType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerLicenseSegmentLicenseTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerLicenseSegment(), "licenseType", getProducerLicenseSegment().getLicenseType());
	}
	/**
	 * Build list of choices for producerLicenseLoaSegmentLicenseLoa.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerLicenseLoaSegmentLicenseLoaOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerLicenseLoaSegment(), "licenseLoa", getProducerLicenseLoaSegment().getLicenseLoa());
	}
	/**
	 * Build list of choices for producerLicenseLoaSegmentLicenseLoaStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerLicenseLoaSegmentLicenseLoaStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerLicenseLoaSegment(), "licenseLoaStatus", getProducerLicenseLoaSegment().getLicenseLoaStatus());
	}
	/**
	 * Build list of choices for producerLicenseSegmentCountryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerLicenseSegmentCountryCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerLicenseSegment(), "countryCode", getProducerLicenseSegment().getCountryCode());
	}
	/**
	 * Build list of choices for producerLicenseLoaSegmentLoaTermReason.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerLicenseLoaSegmentLoaTermReasonOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerLicenseLoaSegment(), "loaTermReason", getProducerLicenseLoaSegment().getLoaTermReason());
	}
	/**
	 * Build list of choices for licLOA.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLicLOAOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "LobCode");
	}
	/**
	 * Build list of choices for loaStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLoaStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "LicenseStatus");
	}
	/**
	 * Build list of choices for loaTermReason.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLoaTermReasonOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TerminationReason");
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