package com.csc.fsg.life.webapp.pplus.organization;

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
import com.csc.fsg.life.pplus.producer.bo.AddressMain;
import com.csc.fsg.life.pplus.producer.bo.AddressMainAgentAddress;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;
import com.csc.fsg.life.pplus.office.bo.AgencyCBClientCentricData;



// business services
import com.csc.fsg.life.pplus.arch.service.OfficeMaintenanceMultiAddressService;

/**
 * Basic backing bean for the OfficeMaintenanceMultiAddress event.
 */
@SuppressWarnings("unused")
public class OfficeMaintenanceMultiAddressBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "OfficeMaintenanceMultiAddress";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** AgencyCB Business Object. */
	protected AgencyCB agencyCB;
	
	/** AgencyCBClientCentricData Business Object. */
	protected AgencyCBClientCentricData agencyCBClientCentricData;
	
	/** AddressMain Business Object. */
	protected AddressMain addressMain;
	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property operationCommNum. */
	protected String operationCommNum;

	
	/** Presentation only field for property addressType. */
	protected String addressType;

	
	/** Presentation only field for property physicalRefer. */
	protected String physicalRefer;

	
	/** Presentation only field for property referRecordType. */
	protected String referRecordType;

	
	/** Presentation only field for property referAddressId. */
	protected String referAddressId;

	
	/** Presentation only field for property referAddressType. */
	protected String referAddressType;

	
	/** Presentation only field for property invalidAddressInd. */
	protected boolean invalidAddressInd;

	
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

	
	/** Presentation only field for property countryCode. */
	protected String countryCode;

	
	/** Presentation only field for property zipPrefix. */
	protected String zipPrefix;

	
	/** Presentation only field for property zipSuffix. */
	protected String zipSuffix;

	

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
		
		agencyCB = (AgencyCB)initObject(agencyCB, AgencyCB.class);
		agencyCBClientCentricData = (AgencyCBClientCentricData)initObject(agencyCBClientCentricData, AgencyCBClientCentricData.class);
		addressMain = (AddressMain)initObject(addressMain, AddressMain.class);

		
		// Presentation only default values
		addressType = SelectHelper.getDefaultValue(getUserContext(), "AddressType");
		physicalRefer = SelectHelper.getDefaultValue(getUserContext(), "PhysicalReferential");
		referRecordType = SelectHelper.getDefaultValue(getUserContext(), "AddressRecordType");
		referAddressType = SelectHelper.getDefaultValue(getUserContext(), "AddressType");
		stateCode = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		countryCode = SelectHelper.getDefaultValue(getUserContext(), "CountryCode");
		setInitialized(true);	
	}

	/**
	 * Gets the OfficeMaintenanceMultiAddressService business service.
	 * @return The service.
	 */
	public OfficeMaintenanceMultiAddressService getOfficeMaintenanceMultiAddressService() {
		return (OfficeMaintenanceMultiAddressService)getService("officeMaintenanceMultiAddressService");
	}

	/**
	 * Returns the AgencyCB business object.
	 * @return the AgencyCB business object.
	 * @see #setAgencyCB
	 */
	public AgencyCB getAgencyCB() {
		return agencyCB;
	}
	
	/**
	 * Sets the AgencyCB business object.
	 * @param agencyCB the new value for the AgencyCB business object.
	 * @see #getAgencyCB
	 */
	public void setAgencyCB(AgencyCB agencyCB) {
		this.agencyCB = agencyCB;
	}

	/**
	 * Returns the AgencyCBClientCentricData business object.
	 * @return the AgencyCBClientCentricData business object.
	 * @see #setAgencyCBClientCentricData
	 */
	public AgencyCBClientCentricData getAgencyCBClientCentricData() {
		return agencyCBClientCentricData;
	}
	
	/**
	 * Sets the AgencyCBClientCentricData business object.
	 * @param agencyCBClientCentricData the new value for the AgencyCBClientCentricData business object.
	 * @see #getAgencyCBClientCentricData
	 */
	public void setAgencyCBClientCentricData(AgencyCBClientCentricData agencyCBClientCentricData) {
		this.agencyCBClientCentricData = agencyCBClientCentricData;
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
	 * Returns the OperationCommNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationCommNum presentation only field.
	 * @see #setOperationCommNum
	 */
	public String getOperationCommNum()
	{
		return operationCommNum;
	}
		
	/**
	 * Sets the OperationCommNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationCommNum presentation only field.
	 * @see #getOperationCommNum
	 */
	public void setOperationCommNum(String value) {
		operationCommNum = value;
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
	 * Returns the PhysicalRefer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PhysicalRefer presentation only field.
	 * @see #setPhysicalRefer
	 */
	public String getPhysicalRefer()
	{
		return physicalRefer;
	}
		
	/**
	 * Sets the PhysicalRefer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PhysicalRefer presentation only field.
	 * @see #getPhysicalRefer
	 */
	public void setPhysicalRefer(String value) {
		physicalRefer = value;
	}

	/**
	 * Returns the ReferRecordType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReferRecordType presentation only field.
	 * @see #setReferRecordType
	 */
	public String getReferRecordType()
	{
		return referRecordType;
	}
		
	/**
	 * Sets the ReferRecordType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReferRecordType presentation only field.
	 * @see #getReferRecordType
	 */
	public void setReferRecordType(String value) {
		referRecordType = value;
	}

	/**
	 * Returns the ReferAddressId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReferAddressId presentation only field.
	 * @see #setReferAddressId
	 */
	public String getReferAddressId()
	{
		return referAddressId;
	}
		
	/**
	 * Sets the ReferAddressId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReferAddressId presentation only field.
	 * @see #getReferAddressId
	 */
	public void setReferAddressId(String value) {
		referAddressId = value;
	}

	/**
	 * Returns the ReferAddressType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReferAddressType presentation only field.
	 * @see #setReferAddressType
	 */
	public String getReferAddressType()
	{
		return referAddressType;
	}
		
	/**
	 * Sets the ReferAddressType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReferAddressType presentation only field.
	 * @see #getReferAddressType
	 */
	public void setReferAddressType(String value) {
		referAddressType = value;
	}

	/**
	 * Returns the InvalidAddressInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InvalidAddressInd presentation only field.
	 * @see #setInvalidAddressInd
	 */
	public boolean getInvalidAddressInd()
	{
		return invalidAddressInd;
	}
		
	/**
	 * Sets the InvalidAddressInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InvalidAddressInd presentation only field.
	 * @see #getInvalidAddressInd
	 */
	public void setInvalidAddressInd(boolean value) {
		invalidAddressInd = value;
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
	 * Returns the JSF UI component for the AgencyCBClientCentricData table.
	 * @return the JSF UI component for the AgencyCBClientCentricData table.
	 */
	public CustomHtmlDataTable getAgencyCBClientCentricDataTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AgencyCBClientCentricData"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgencyCBClientCentricDataColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for agencyCBClientCentricData table.
	 */
	private String agencyCBClientCentricDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgencyCBClientCentricData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgencyCBClientCentricDataSelectedRows
	 */
		public String getAgencyCBClientCentricDataSelectedRows() {
		return agencyCBClientCentricDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agencyCBClientCentricDataClearSelectedRows(ActionEvent e) {
		//agencyCBClientCentricDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgencyCBClientCentricData table. 
	 * @param value the new selected rows.
	 * @see #getAgencyCBClientCentricDataSelectedRows
	 */
	public void setAgencyCBClientCentricDataSelectedRows(String value) {
		agencyCBClientCentricDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agencyCBClientCentricData.
	 * @return the selected object from table agencyCBClientCentricData.
	 */
	protected AgencyCBClientCentricData getAgencyCBClientCentricDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgencyCBClientCentricDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgencyCBClientCentricData) agencyCBClientCentricDataTableModel.get(Integer.parseInt(rowIndex));
	}

	private int agencyCBClientCentricDataDataScrollerPage = 1;
    
    public int getAgencyCBClientCentricDataDataScrollerPage() {
    	return agencyCBClientCentricDataDataScrollerPage;
    }
    
    public void setAgencyCBClientCentricDataDataScrollerPage(int page) {
    	this.agencyCBClientCentricDataDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agencyCBClientCentricDataDataClearSelectedPage() {
    	agencyCBClientCentricDataDataScrollerPage = 1;
    }
    
    /**
     *	Set the AgencyCBClientCentricDataDataScroller to the last page.
     */
    public void setAgencyCBClientCentricDataDataScrollerToLastPage()
    {
    	getAgencyCBClientCentricDataTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAgencyCBClientCentricDataData()
	{
		return "";
	}



	
	/**
	 * Sorter for agencyCBClientCentricData table.
	 */
	protected SortHelper agencyCBClientCentricDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgencyCBClientCentricData table.
	 * @return the SortHelper object for the AgencyCBClientCentricData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgencyCBClientCentricDataSorter() {
		return agencyCBClientCentricDataSorter;
	}
	
    /**
	 * Data model for agencyCBClientCentricData table.
	 */
	protected List agencyCBClientCentricDataTableModel = null;

    /**
	 * Returns the data model for the agencyCBClientCentricData table.
	 * @return the data model for the agencyCBClientCentricData table.
	 */
	public List getAgencyCBClientCentricDataTableModel()
	{	
		List valuesBO = getAgencyCB().getAgencyCBClientCentricData();

		// Build a new list so sorting doesn't affect business object.
		agencyCBClientCentricDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agencyCBClientCentricDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agencyCBClientCentricDataSorter.sort(agencyCBClientCentricDataTableModel);

		return agencyCBClientCentricDataTableModel;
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
	 * Build list of choices for agencyCBClientCentricDataCommunicationType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgencyCBClientCentricDataCommunicationTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgencyCBClientCentricData(), "communicationType", getAgencyCBClientCentricData().getCommunicationType());
	}
	/**
	 * Build list of choices for addressType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAddressTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AddressType");
	}
	/**
	 * Build list of choices for physicalRefer.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPhysicalReferOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PhysicalReferential");
	}
	/**
	 * Build list of choices for referRecordType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getReferRecordTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AddressRecordType");
	}
	/**
	 * Build list of choices for referAddressType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getReferAddressTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AddressType");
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
    // Utility to retrieve the index of the selected Accordion Panel Tab.
    protected String selectedPanelIndex = "0";
    
    /**
	 * @return the selectedPanelIndex
	 */
	public String getSelectedPanelIndex() {
		return selectedPanelIndex;
	}

	/**
	 * @param selectedPanelIndex the selectedPanelIndex to set
	 */
	public void setSelectedPanelIndex(String selectedPanelIndex) {
		this.selectedPanelIndex = selectedPanelIndex;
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