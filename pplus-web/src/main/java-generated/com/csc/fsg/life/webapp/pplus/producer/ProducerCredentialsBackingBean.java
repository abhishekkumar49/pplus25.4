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
import com.csc.fsg.life.pplus.arch.bo.ContedMprModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseLicLoaMprModel;
import com.csc.fsg.life.pplus.arch.bo.AppointmentApptLoaMprLicenseModel;




/**
 * Basic backing bean for the ProducerCredentials event.
 */
@SuppressWarnings("unused")
public class ProducerCredentialsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerCredentials";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** List supporting table for object ContedMprModel. */
	protected List contedMprModel = new ArrayList();

	/** List supporting table for object LicenseLicLoaMprModel. */
	protected List licenseLicLoaMprModel = new ArrayList();

	/** List supporting table for object AppointmentApptLoaMprLicenseModel. */
	protected List appointmentApptLoaMprLicenseModel = new ArrayList();

	/** Presentation only field for property fieldChangeVal. */
	protected boolean fieldChangeVal;

	
	/** Presentation only field for property enableNextBtn. */
	protected String enableNextBtn;

	
	/** Presentation only field for property enablePrevBtn. */
	protected String enablePrevBtn;

	
	/** Presentation only field for property reportType. */
	protected String reportType;

	
	/** Presentation only field for property searchType. */
	protected String searchType;

	
	/** Presentation only field for property idType. */
	protected String idType;

	
	/** Presentation only field for property id. */
	protected String id;

	
	/** Presentation only field for property typeOfDate. */
	protected String typeOfDate;

	
	/** Presentation only field for property fromDate. */
	protected Date fromDate;

	
	/** Presentation only field for property toDate. */
	protected Date toDate;

	
	/** Presentation only field for property state. */
	protected String state;

	
	/** Presentation only field for property status. */
	protected String status;

	
	/** Presentation only field for property licenseType. */
	protected String licenseType;

	
	/** Presentation only field for property appointmentType. */
	protected String appointmentType;

	
	/** Presentation only field for property licenseLoa. */
	protected String licenseLoa;

	
	/** Presentation only field for property appointmentLoa. */
	protected String appointmentLoa;

	
	/** Presentation only field for property licenseNumber. */
	protected String licenseNumber;

	
	/** Presentation only field for property statutoryCompany. */
	protected String statutoryCompany;

	
	/** Presentation only field for property residentLicense. */
	protected String residentLicense;

	
	/** Presentation only field for property continuingEducationType. */
	protected String continuingEducationType;

	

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
		

		
		// Presentation only default values
		reportType = SelectHelper.getDefaultValue(getUserContext(), "ReportSearchType");
		searchType = SelectHelper.getDefaultValue(getUserContext(), "ProducerCredentialsSearchOption");
		idType = SelectHelper.getDefaultValue(getUserContext(), "IdType");
		state = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		status = SelectHelper.getDefaultValue(getUserContext(), "LicenseStatus");
		licenseType = SelectHelper.getDefaultValue(getUserContext(), "LicenseType");
		appointmentType = SelectHelper.getDefaultValue(getUserContext(), "LicenseType");
		licenseLoa = SelectHelper.getDefaultValue(getUserContext(), "LobCode");
		appointmentLoa = SelectHelper.getDefaultValue(getUserContext(), "LobCode");
		statutoryCompany = SelectHelper.getDefaultValue(getUserContext(), "StatCompanyCode");
		residentLicense = SelectHelper.getDefaultValue(getUserContext(), "ResidentLicense");
		continuingEducationType = SelectHelper.getDefaultValue(getUserContext(), "ProductTraining");
		setInitialized(true);	
	}


	/**
	 * Returns the list of ContedMprModel objects. 
	 * @return the list of ContedMprModel objects. 
	 */
	public List getContedMprModel() {
		return contedMprModel;
	}

	/**
	 * Returns the list of LicenseLicLoaMprModel objects. 
	 * @return the list of LicenseLicLoaMprModel objects. 
	 */
	public List getLicenseLicLoaMprModel() {
		return licenseLicLoaMprModel;
	}

	/**
	 * Returns the list of AppointmentApptLoaMprLicenseModel objects. 
	 * @return the list of AppointmentApptLoaMprLicenseModel objects. 
	 */
	public List getAppointmentApptLoaMprLicenseModel() {
		return appointmentApptLoaMprLicenseModel;
	}

	/**
	 * Returns the FieldChangeVal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FieldChangeVal presentation only field.
	 * @see #setFieldChangeVal
	 */
	public boolean getFieldChangeVal()
	{
		return fieldChangeVal;
	}
		
	/**
	 * Sets the FieldChangeVal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FieldChangeVal presentation only field.
	 * @see #getFieldChangeVal
	 */
	public void setFieldChangeVal(boolean value) {
		fieldChangeVal = value;
	}

	/**
	 * Returns the EnableNextBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EnableNextBtn presentation only field.
	 * @see #setEnableNextBtn
	 */
	public String getEnableNextBtn()
	{
		return enableNextBtn;
	}
		
	/**
	 * Sets the EnableNextBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EnableNextBtn presentation only field.
	 * @see #getEnableNextBtn
	 */
	public void setEnableNextBtn(String value) {
		enableNextBtn = value;
	}

	/**
	 * Returns the EnablePrevBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EnablePrevBtn presentation only field.
	 * @see #setEnablePrevBtn
	 */
	public String getEnablePrevBtn()
	{
		return enablePrevBtn;
	}
		
	/**
	 * Sets the EnablePrevBtn presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EnablePrevBtn presentation only field.
	 * @see #getEnablePrevBtn
	 */
	public void setEnablePrevBtn(String value) {
		enablePrevBtn = value;
	}

	/**
	 * Returns the ReportType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReportType presentation only field.
	 * @see #setReportType
	 */
	public String getReportType()
	{
		return reportType;
	}
		
	/**
	 * Sets the ReportType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReportType presentation only field.
	 * @see #getReportType
	 */
	public void setReportType(String value) {
		reportType = value;
	}

	/**
	 * Returns the SearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchType presentation only field.
	 * @see #setSearchType
	 */
	public String getSearchType()
	{
		return searchType;
	}
		
	/**
	 * Sets the SearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchType presentation only field.
	 * @see #getSearchType
	 */
	public void setSearchType(String value) {
		searchType = value;
	}

	/**
	 * Returns the IdType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IdType presentation only field.
	 * @see #setIdType
	 */
	public String getIdType()
	{
		return idType;
	}
		
	/**
	 * Sets the IdType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IdType presentation only field.
	 * @see #getIdType
	 */
	public void setIdType(String value) {
		idType = value;
	}

	/**
	 * Returns the Id presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Id presentation only field.
	 * @see #setId
	 */
	public String getId()
	{
		return id;
	}
		
	/**
	 * Sets the Id presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Id presentation only field.
	 * @see #getId
	 */
	public void setId(String value) {
		id = value;
	}

	/**
	 * Returns the TypeOfDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TypeOfDate presentation only field.
	 * @see #setTypeOfDate
	 */
	public String getTypeOfDate()
	{
		return typeOfDate;
	}
		
	/**
	 * Sets the TypeOfDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TypeOfDate presentation only field.
	 * @see #getTypeOfDate
	 */
	public void setTypeOfDate(String value) {
		typeOfDate = value;
	}

	/**
	 * Returns the FromDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FromDate presentation only field.
	 * @see #setFromDate
	 */
	public Date getFromDate()
	{
		return fromDate;
	}
		
	/**
	 * Sets the FromDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FromDate presentation only field.
	 * @see #getFromDate
	 */
	public void setFromDate(Date value) {
		fromDate = value;
	}

	/**
	 * Returns the ToDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ToDate presentation only field.
	 * @see #setToDate
	 */
	public Date getToDate()
	{
		return toDate;
	}
		
	/**
	 * Sets the ToDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ToDate presentation only field.
	 * @see #getToDate
	 */
	public void setToDate(Date value) {
		toDate = value;
	}

	/**
	 * Returns the State presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the State presentation only field.
	 * @see #setState
	 */
	public String getState()
	{
		return state;
	}
		
	/**
	 * Sets the State presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the State presentation only field.
	 * @see #getState
	 */
	public void setState(String value) {
		state = value;
	}

	/**
	 * Returns the Status presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Status presentation only field.
	 * @see #setStatus
	 */
	public String getStatus()
	{
		return status;
	}
		
	/**
	 * Sets the Status presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Status presentation only field.
	 * @see #getStatus
	 */
	public void setStatus(String value) {
		status = value;
	}

	/**
	 * Returns the LicenseType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LicenseType presentation only field.
	 * @see #setLicenseType
	 */
	public String getLicenseType()
	{
		return licenseType;
	}
		
	/**
	 * Sets the LicenseType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LicenseType presentation only field.
	 * @see #getLicenseType
	 */
	public void setLicenseType(String value) {
		licenseType = value;
	}

	/**
	 * Returns the AppointmentType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AppointmentType presentation only field.
	 * @see #setAppointmentType
	 */
	public String getAppointmentType()
	{
		return appointmentType;
	}
		
	/**
	 * Sets the AppointmentType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AppointmentType presentation only field.
	 * @see #getAppointmentType
	 */
	public void setAppointmentType(String value) {
		appointmentType = value;
	}

	/**
	 * Returns the LicenseLoa presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LicenseLoa presentation only field.
	 * @see #setLicenseLoa
	 */
	public String getLicenseLoa()
	{
		return licenseLoa;
	}
		
	/**
	 * Sets the LicenseLoa presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LicenseLoa presentation only field.
	 * @see #getLicenseLoa
	 */
	public void setLicenseLoa(String value) {
		licenseLoa = value;
	}

	/**
	 * Returns the AppointmentLoa presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AppointmentLoa presentation only field.
	 * @see #setAppointmentLoa
	 */
	public String getAppointmentLoa()
	{
		return appointmentLoa;
	}
		
	/**
	 * Sets the AppointmentLoa presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AppointmentLoa presentation only field.
	 * @see #getAppointmentLoa
	 */
	public void setAppointmentLoa(String value) {
		appointmentLoa = value;
	}

	/**
	 * Returns the LicenseNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LicenseNumber presentation only field.
	 * @see #setLicenseNumber
	 */
	public String getLicenseNumber()
	{
		return licenseNumber;
	}
		
	/**
	 * Sets the LicenseNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LicenseNumber presentation only field.
	 * @see #getLicenseNumber
	 */
	public void setLicenseNumber(String value) {
		licenseNumber = value;
	}

	/**
	 * Returns the StatutoryCompany presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatutoryCompany presentation only field.
	 * @see #setStatutoryCompany
	 */
	public String getStatutoryCompany()
	{
		return statutoryCompany;
	}
		
	/**
	 * Sets the StatutoryCompany presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatutoryCompany presentation only field.
	 * @see #getStatutoryCompany
	 */
	public void setStatutoryCompany(String value) {
		statutoryCompany = value;
	}

	/**
	 * Returns the ResidentLicense presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ResidentLicense presentation only field.
	 * @see #setResidentLicense
	 */
	public String getResidentLicense()
	{
		return residentLicense;
	}
		
	/**
	 * Sets the ResidentLicense presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ResidentLicense presentation only field.
	 * @see #getResidentLicense
	 */
	public void setResidentLicense(String value) {
		residentLicense = value;
	}

	/**
	 * Returns the ContinuingEducationType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ContinuingEducationType presentation only field.
	 * @see #setContinuingEducationType
	 */
	public String getContinuingEducationType()
	{
		return continuingEducationType;
	}
		
	/**
	 * Sets the ContinuingEducationType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ContinuingEducationType presentation only field.
	 * @see #getContinuingEducationType
	 */
	public void setContinuingEducationType(String value) {
		continuingEducationType = value;
	}



    /**
	 * Returns the JSF UI component for the ContedMprModel table.
	 * @return the JSF UI component for the ContedMprModel table.
	 */
	public CustomHtmlDataTable getContedMprModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ContedMprModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getContedMprModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int contedMprModelDataScrollerPage = 1;
    
    public int getContedMprModelDataScrollerPage() {
    	return contedMprModelDataScrollerPage;
    }
    
    public void setContedMprModelDataScrollerPage(int page) {
    	this.contedMprModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void contedMprModelDataClearSelectedPage() {
    	contedMprModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the ContedMprModelDataScroller to the last page.
     */
    public void setContedMprModelDataScrollerToLastPage()
    {
    	getContedMprModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportContedMprModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for contedMprModel table.
	 */
	protected SortHelper contedMprModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ContedMprModel table.
	 * @return the SortHelper object for the ContedMprModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getContedMprModelSorter() {
		return contedMprModelSorter;
	}
	
    /**
	 * Data model for contedMprModel table.
	 */
	protected List contedMprModelTableModel = null;

    /**
	 * Returns the data model for the contedMprModel table.
	 * @return the data model for the contedMprModel table.
	 */
	public List getContedMprModelTableModel()
	{	
		List valuesBO = getContedMprModel();

		// Build a new list so sorting doesn't affect business object.
		contedMprModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			contedMprModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		contedMprModelSorter.sort(contedMprModelTableModel);

		return contedMprModelTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the LicenseLicLoaMprModel table.
	 * @return the JSF UI component for the LicenseLicLoaMprModel table.
	 */
	public CustomHtmlDataTable getLicenseLicLoaMprModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:LicenseLicLoaMprModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getLicenseLicLoaMprModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int licenseLicLoaMprModelDataScrollerPage = 1;
    
    public int getLicenseLicLoaMprModelDataScrollerPage() {
    	return licenseLicLoaMprModelDataScrollerPage;
    }
    
    public void setLicenseLicLoaMprModelDataScrollerPage(int page) {
    	this.licenseLicLoaMprModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void licenseLicLoaMprModelDataClearSelectedPage() {
    	licenseLicLoaMprModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the LicenseLicLoaMprModelDataScroller to the last page.
     */
    public void setLicenseLicLoaMprModelDataScrollerToLastPage()
    {
    	getLicenseLicLoaMprModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportLicenseLicLoaMprModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for licenseLicLoaMprModel table.
	 */
	protected SortHelper licenseLicLoaMprModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the LicenseLicLoaMprModel table.
	 * @return the SortHelper object for the LicenseLicLoaMprModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getLicenseLicLoaMprModelSorter() {
		return licenseLicLoaMprModelSorter;
	}
	
    /**
	 * Data model for licenseLicLoaMprModel table.
	 */
	protected List licenseLicLoaMprModelTableModel = null;

    /**
	 * Returns the data model for the licenseLicLoaMprModel table.
	 * @return the data model for the licenseLicLoaMprModel table.
	 */
	public List getLicenseLicLoaMprModelTableModel()
	{	
		List valuesBO = getLicenseLicLoaMprModel();

		// Build a new list so sorting doesn't affect business object.
		licenseLicLoaMprModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			licenseLicLoaMprModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		licenseLicLoaMprModelSorter.sort(licenseLicLoaMprModelTableModel);

		return licenseLicLoaMprModelTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the AppointmentApptLoaMprLicenseModel table.
	 * @return the JSF UI component for the AppointmentApptLoaMprLicenseModel table.
	 */
	public CustomHtmlDataTable getAppointmentApptLoaMprLicenseModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AppointmentApptLoaMprLicenseModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAppointmentApptLoaMprLicenseModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int appointmentApptLoaMprLicenseModelDataScrollerPage = 1;
    
    public int getAppointmentApptLoaMprLicenseModelDataScrollerPage() {
    	return appointmentApptLoaMprLicenseModelDataScrollerPage;
    }
    
    public void setAppointmentApptLoaMprLicenseModelDataScrollerPage(int page) {
    	this.appointmentApptLoaMprLicenseModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void appointmentApptLoaMprLicenseModelDataClearSelectedPage() {
    	appointmentApptLoaMprLicenseModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the AppointmentApptLoaMprLicenseModelDataScroller to the last page.
     */
    public void setAppointmentApptLoaMprLicenseModelDataScrollerToLastPage()
    {
    	getAppointmentApptLoaMprLicenseModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAppointmentApptLoaMprLicenseModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for appointmentApptLoaMprLicenseModel table.
	 */
	protected SortHelper appointmentApptLoaMprLicenseModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AppointmentApptLoaMprLicenseModel table.
	 * @return the SortHelper object for the AppointmentApptLoaMprLicenseModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAppointmentApptLoaMprLicenseModelSorter() {
		return appointmentApptLoaMprLicenseModelSorter;
	}
	
    /**
	 * Data model for appointmentApptLoaMprLicenseModel table.
	 */
	protected List appointmentApptLoaMprLicenseModelTableModel = null;

    /**
	 * Returns the data model for the appointmentApptLoaMprLicenseModel table.
	 * @return the data model for the appointmentApptLoaMprLicenseModel table.
	 */
	public List getAppointmentApptLoaMprLicenseModelTableModel()
	{	
		List valuesBO = getAppointmentApptLoaMprLicenseModel();

		// Build a new list so sorting doesn't affect business object.
		appointmentApptLoaMprLicenseModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			appointmentApptLoaMprLicenseModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		appointmentApptLoaMprLicenseModelSorter.sort(appointmentApptLoaMprLicenseModelTableModel);

		return appointmentApptLoaMprLicenseModelTableModel;
	}
	

	/**
	 * Build list of choices for reportType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getReportTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ReportSearchType");
	}
	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerCredentialsSearchOption");
	}
	/**
	 * Build list of choices for idType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getIdTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "IdType");
	}
	/**
	 * Build list of choices for typeOfDate.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTypeOfDateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for state.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	/**
	 * Build list of choices for status.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "LicenseStatus");
	}
	/**
	 * Build list of choices for licenseType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLicenseTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "LicenseType");
	}
	/**
	 * Build list of choices for appointmentType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAppointmentTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "LicenseType");
	}
	/**
	 * Build list of choices for licenseLoa.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLicenseLoaOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "LobCode");
	}
	/**
	 * Build list of choices for appointmentLoa.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAppointmentLoaOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "LobCode");
	}
	/**
	 * Build list of choices for statutoryCompany.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatutoryCompanyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StatCompanyCode");
	}
	/**
	 * Build list of choices for residentLicense.
	 * @return the list of choices.
	 */
	public List<SelectItem> getResidentLicenseOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ResidentLicense");
	}
	/**
	 * Build list of choices for continuingEducationType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContinuingEducationTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProductTraining");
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
	
	protected boolean contedIndexGrp = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the ContinuingEducation panelBarItem is rendered.
	 */
	public void renderContedIndexGrp(boolean contedIndexGrp) {	
		this.contedIndexGrp = contedIndexGrp;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the ContinuingEducation panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isContedIndexGrp() {
		return contedIndexGrp;
	}
	
	protected boolean licIndexGrp = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the LicenseIndex panelBarItem is rendered.
	 */
	public void renderLicIndexGrp(boolean licIndexGrp) {	
		this.licIndexGrp = licIndexGrp;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the LicenseIndex panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isLicIndexGrp() {
		return licIndexGrp;
	}
	
	protected boolean apptIndexGrp = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the AppointmentIndex panelBarItem is rendered.
	 */
	public void renderApptIndexGrp(boolean apptIndexGrp) {	
		this.apptIndexGrp = apptIndexGrp;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the AppointmentIndex panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isApptIndexGrp() {
		return apptIndexGrp;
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