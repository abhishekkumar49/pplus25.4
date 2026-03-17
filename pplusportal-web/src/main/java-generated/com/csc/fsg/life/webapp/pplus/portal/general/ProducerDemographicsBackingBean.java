package com.csc.fsg.life.webapp.pplus.portal.general;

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
import com.csc.fsg.life.webapp.pplus.portal.common.*;

// business objects
import com.csc.fsg.life.pplus.portal.producer.bo.AddressMain;
import com.csc.fsg.life.pplus.portal.producer.bo.AddressMainAgentAddress;
import com.csc.fsg.life.pplus.portal.producer.bo.AddressDetail;




/**
 * Basic backing bean for the ProducerDemographics event.
 */
@SuppressWarnings("unused")
public class ProducerDemographicsBackingBean 
    extends PPlusPortalBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerDemographics";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** AddressMain Business Object. */
	protected AddressMain addressMain;
	
	/** Presentation only field for property operationAddress. */
	protected String operationAddress;

	
	/** Presentation only field for property confirm. */
	protected String confirm;

	
	/** Presentation only field for property communicationAction. */
	protected String communicationAction;

	
	/** Presentation only field for property addressType. */
	protected String addressType;

	
	/** Presentation only field for property addressLine1. */
	protected String addressLine1;

	
	/** Presentation only field for property addressLine2. */
	protected String addressLine2;

	
	/** Presentation only field for property addressLine3. */
	protected String addressLine3;

	
	/** Presentation only field for property addressLine4. */
	protected String addressLine4;

	
	/** Presentation only field for property cityCode. */
	protected String cityCode;

	
	/** Presentation only field for property stateCode. */
	protected String stateCode;

	
	/** Presentation only field for property zipPrefix. */
	protected String zipPrefix;

	
	/** Presentation only field for property zipSuffix. */
	protected String zipSuffix;

	
	/** Presentation only field for property countryCode. */
	protected String countryCode;

	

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
		
		addressMain = (AddressMain)initObject(addressMain, AddressMain.class);

		
		// Presentation only default values
		communicationAction = SelectHelper.getDefaultValue(getUserContext(), "SelectAddressAction");
		addressType = SelectHelper.getDefaultValue(getUserContext(), "ACORDAddressType");
		stateCode = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		countryCode = SelectHelper.getDefaultValue(getUserContext(), "CountryCode");
		setInitialized(true);	
	}


	/**
	 * Returns the AddressMain business object.
	 * @return the AddressMain business object.
	 * @see #setAddressMain
	 */
	public AddressMain getAddressMain() {
		return addressMain;
	}
	
	/**
	 * Sets the AddressMain business object.
	 * @param addressMain the new value for the AddressMain business object.
	 * @see #getAddressMain
	 */
	public void setAddressMain(AddressMain addressMain) {
		this.addressMain = addressMain;
	}

	/**
	 * Returns the OperationAddress presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationAddress presentation only field.
	 * @see #setOperationAddress
	 */
	public String getOperationAddress()
	{
		return operationAddress;
	}
		
	/**
	 * Sets the OperationAddress presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationAddress presentation only field.
	 * @see #getOperationAddress
	 */
	public void setOperationAddress(String value) {
		operationAddress = value;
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
	 * Returns the CommunicationAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommunicationAction presentation only field.
	 * @see #setCommunicationAction
	 */
	public String getCommunicationAction()
	{
		return communicationAction;
	}
		
	/**
	 * Sets the CommunicationAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommunicationAction presentation only field.
	 * @see #getCommunicationAction
	 */
	public void setCommunicationAction(String value) {
		communicationAction = value;
	}

	/**
	 * Returns the AddressType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressType presentation only field.
	 * @see #setAddressType
	 */
	public String getAddressType()
	{
		return addressType;
	}
		
	/**
	 * Sets the AddressType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressType presentation only field.
	 * @see #getAddressType
	 */
	public void setAddressType(String value) {
		addressType = value;
	}

	/**
	 * Returns the AddressLine1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressLine1 presentation only field.
	 * @see #setAddressLine1
	 */
	public String getAddressLine1()
	{
		return addressLine1;
	}
		
	/**
	 * Sets the AddressLine1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressLine1 presentation only field.
	 * @see #getAddressLine1
	 */
	public void setAddressLine1(String value) {
		addressLine1 = value;
	}

	/**
	 * Returns the AddressLine2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressLine2 presentation only field.
	 * @see #setAddressLine2
	 */
	public String getAddressLine2()
	{
		return addressLine2;
	}
		
	/**
	 * Sets the AddressLine2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressLine2 presentation only field.
	 * @see #getAddressLine2
	 */
	public void setAddressLine2(String value) {
		addressLine2 = value;
	}

	/**
	 * Returns the AddressLine3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressLine3 presentation only field.
	 * @see #setAddressLine3
	 */
	public String getAddressLine3()
	{
		return addressLine3;
	}
		
	/**
	 * Sets the AddressLine3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressLine3 presentation only field.
	 * @see #getAddressLine3
	 */
	public void setAddressLine3(String value) {
		addressLine3 = value;
	}

	/**
	 * Returns the AddressLine4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressLine4 presentation only field.
	 * @see #setAddressLine4
	 */
	public String getAddressLine4()
	{
		return addressLine4;
	}
		
	/**
	 * Sets the AddressLine4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressLine4 presentation only field.
	 * @see #getAddressLine4
	 */
	public void setAddressLine4(String value) {
		addressLine4 = value;
	}

	/**
	 * Returns the CityCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CityCode presentation only field.
	 * @see #setCityCode
	 */
	public String getCityCode()
	{
		return cityCode;
	}
		
	/**
	 * Sets the CityCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CityCode presentation only field.
	 * @see #getCityCode
	 */
	public void setCityCode(String value) {
		cityCode = value;
	}

	/**
	 * Returns the StateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StateCode presentation only field.
	 * @see #setStateCode
	 */
	public String getStateCode()
	{
		return stateCode;
	}
		
	/**
	 * Sets the StateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StateCode presentation only field.
	 * @see #getStateCode
	 */
	public void setStateCode(String value) {
		stateCode = value;
	}

	/**
	 * Returns the ZipPrefix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ZipPrefix presentation only field.
	 * @see #setZipPrefix
	 */
	public String getZipPrefix()
	{
		return zipPrefix;
	}
		
	/**
	 * Sets the ZipPrefix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ZipPrefix presentation only field.
	 * @see #getZipPrefix
	 */
	public void setZipPrefix(String value) {
		zipPrefix = value;
	}

	/**
	 * Returns the ZipSuffix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ZipSuffix presentation only field.
	 * @see #setZipSuffix
	 */
	public String getZipSuffix()
	{
		return zipSuffix;
	}
		
	/**
	 * Sets the ZipSuffix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ZipSuffix presentation only field.
	 * @see #getZipSuffix
	 */
	public void setZipSuffix(String value) {
		zipSuffix = value;
	}

	/**
	 * Returns the CountryCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CountryCode presentation only field.
	 * @see #setCountryCode
	 */
	public String getCountryCode()
	{
		return countryCode;
	}
		
	/**
	 * Sets the CountryCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CountryCode presentation only field.
	 * @see #getCountryCode
	 */
	public void setCountryCode(String value) {
		countryCode = value;
	}



    /**
	 * Returns the JSF UI component for the AddressMainAgentAddress table.
	 * @return the JSF UI component for the AddressMainAgentAddress table.
	 */
	public CustomHtmlDataTable getAddressMainAgentAddressTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AddressMainAgentAddress"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAddressMainAgentAddressColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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
	 * Selected rows for addressMainAgentAddress table.
	 */
	private String addressMainAgentAddressSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AddressMainAgentAddress table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAddressMainAgentAddressSelectedRows
	 */
		public String getAddressMainAgentAddressSelectedRows() {
		return addressMainAgentAddressSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void addressMainAgentAddressClearSelectedRows(ActionEvent e) {
		//addressMainAgentAddressSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AddressMainAgentAddress table. 
	 * @param value the new selected rows.
	 * @see #getAddressMainAgentAddressSelectedRows
	 */
	public void setAddressMainAgentAddressSelectedRows(String value) {
		addressMainAgentAddressSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table addressMainAgentAddress.
	 * @return the selected object from table addressMainAgentAddress.
	 */
	protected AddressMainAgentAddress getAddressMainAgentAddressSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAddressMainAgentAddressSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AddressMainAgentAddress) addressMainAgentAddressTableModel.get(Integer.parseInt(rowIndex));
	}

	private int addressMainAgentAddressDataScrollerPage = 1;
    
    public int getAddressMainAgentAddressDataScrollerPage() {
    	return addressMainAgentAddressDataScrollerPage;
    }
    
    public void setAddressMainAgentAddressDataScrollerPage(int page) {
    	this.addressMainAgentAddressDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void addressMainAgentAddressDataClearSelectedPage() {
    	addressMainAgentAddressDataScrollerPage = 1;
    }
    
    /**
     *	Set the AddressMainAgentAddressDataScroller to the last page.
     */
    public void setAddressMainAgentAddressDataScrollerToLastPage()
    {
    	getAddressMainAgentAddressTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAddressMainAgentAddressData()
	{
		return "";
	}



	
	/**
	 * Sorter for addressMainAgentAddress table.
	 */
	protected SortHelper addressMainAgentAddressSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AddressMainAgentAddress table.
	 * @return the SortHelper object for the AddressMainAgentAddress table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAddressMainAgentAddressSorter() {
		return addressMainAgentAddressSorter;
	}
	
    /**
	 * Data model for addressMainAgentAddress table.
	 */
	protected List addressMainAgentAddressTableModel = null;

    /**
	 * Returns the data model for the addressMainAgentAddress table.
	 * @return the data model for the addressMainAgentAddress table.
	 */
	public List getAddressMainAgentAddressTableModel()
	{	
		List valuesBO = getAddressMain().getAddressMainAgentAddress();

		// Build a new list so sorting doesn't affect business object.
		addressMainAgentAddressTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			addressMainAgentAddressTableModel.add(valuesBO.get(i));
		}

		// Sort list
		addressMainAgentAddressSorter.sort(addressMainAgentAddressTableModel);

		return addressMainAgentAddressTableModel;
	}
	

	/**
	 * Build list of choices for communicationAction.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCommunicationActionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SelectAddressAction");
	}
	/**
	 * Build list of choices for addressType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAddressTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ACORDAddressType");
	}
	/**
	 * Build list of choices for stateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	/**
	 * Build list of choices for countryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCountryCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CountryCode");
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