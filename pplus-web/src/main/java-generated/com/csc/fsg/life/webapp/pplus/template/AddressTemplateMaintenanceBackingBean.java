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
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;



// business services
import com.csc.fsg.life.pplus.arch.service.AddressTemplateMaintenanceService;

/**
 * Basic backing bean for the AddressTemplateMaintenance event.
 */
@SuppressWarnings("unused")
public class AddressTemplateMaintenanceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "AddressTemplateMaintenance";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** AddressDetail Business Object. */
	protected AddressDetail addressDetail;
	
	/** List supporting table for object CascadingErrorRecord. */
	protected List cascadingErrorRecord = new ArrayList();

	/** List supporting table for object AprAprPfContractAcrAddrModel. */
	protected List aprAprPfContractAcrAddrModel = new ArrayList();

	/** Presentation only field for property stateCode. */
	protected String stateCode;

	
	/** Presentation only field for property countryCode. */
	protected String countryCode;

	
	/** Presentation only field for property doNotMail. */
	protected boolean doNotMail;

	
	/** Presentation only field for property statusMessage. */
	protected String statusMessage;

	
	/** Presentation only field for property zipSuffix. */
	protected String zipSuffix;

	
	/** Presentation only field for property confirmMsg. */
	protected String confirmMsg;

	
	/** Presentation only field for property cascadingAction. */
	protected String cascadingAction;

	
	/** Presentation only field for property isCascadingDialogVisible. */
	protected boolean isCascadingDialogVisible;

	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property cascadeUpdateReportMessage. */
	protected String cascadeUpdateReportMessage;

	
	/** Presentation only field for property isCascadingUpdateReportDialogVisible. */
	protected boolean isCascadingUpdateReportDialogVisible;

	
	/** Presentation only field for property successfulRecords. */
	protected Long successfulRecords;

	
	/** Presentation only field for property successfulRecordMessage. */
	protected String successfulRecordMessage;

	
	/** Presentation only field for property totalErrCount. */
	protected Long totalErrCount;

	
	/** Presentation only field for property errorRecordMessage. */
	protected String errorRecordMessage;

	
	/** Presentation only field for property searchType. */
	protected String searchType;

	
	/** Presentation only field for property currentPage. */
	protected String currentPage;

	
	/** Presentation only field for property producerIdFrom. */
	protected String producerIdFrom;

	
	/** Presentation only field for property producerIdTo. */
	protected String producerIdTo;

	
	/** Presentation only field for property region. */
	protected String region;

	
	/** Presentation only field for property effDateFrom. */
	protected Date effDateFrom;

	
	/** Presentation only field for property effDateTo. */
	protected Date effDateTo;

	
	/** Presentation only field for property paymentMode. */
	protected String paymentMode;

	
	/** Presentation only field for property agentStatus. */
	protected String agentStatus;

	
	/** Presentation only field for property producerType. */
	protected String producerType;

	
	/** Presentation only field for property officeId. */
	protected String officeId;

	
	/** Presentation only field for property contractType. */
	protected String contractType;

	
	/** Presentation only field for property hierarchyLevel. */
	protected String hierarchyLevel;

	
	/** Presentation only field for property selectAll. */
	protected boolean selectAll;

	
	/** Presentation only field for property selectedRecordsCount. */
	protected Long selectedRecordsCount;

	
	/** Presentation only field for property selectAllClicked. */
	protected String selectAllClicked;

	
	/** Presentation only field for property totalRecordCount. */
	protected Long totalRecordCount;

	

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
		
		addressDetail = (AddressDetail)initObject(addressDetail, AddressDetail.class);

		
		// Presentation only default values
		stateCode = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		countryCode = SelectHelper.getDefaultValue(getUserContext(), "CountryCode");
		cascadingAction = SelectHelper.getDefaultValue(getUserContext(), "Cascadechanges");
		searchType = SelectHelper.getDefaultValue(getUserContext(), "ProducerCredentialsSearchOption");
		region = SelectHelper.getDefaultValue(getUserContext(), "RegionCode");
		paymentMode = SelectHelper.getDefaultValue(getUserContext(), "PaymentMethod");
		agentStatus = SelectHelper.getDefaultValue(getUserContext(), "StatusCode");
		producerType = SelectHelper.getDefaultValue(getUserContext(), "AgentType");
		setInitialized(true);	
	}

	/**
	 * Gets the AddressTemplateMaintenanceService business service.
	 * @return The service.
	 */
	public AddressTemplateMaintenanceService getAddressTemplateMaintenanceService() {
		return (AddressTemplateMaintenanceService)getService("addressTemplateMaintenanceService");
	}

	/**
	 * Returns the AddressDetail business object.
	 * @return the AddressDetail business object.
	 * @see #setAddressDetail
	 */
	public AddressDetail getAddressDetail() {
		return addressDetail;
	}
	
	/**
	 * Sets the AddressDetail business object.
	 * @param addressDetail the new value for the AddressDetail business object.
	 * @see #getAddressDetail
	 */
	public void setAddressDetail(AddressDetail addressDetail) {
		this.addressDetail = addressDetail;
	}

	/**
	 * Returns the list of CascadingErrorRecord objects. 
	 * @return the list of CascadingErrorRecord objects. 
	 */
	public List getCascadingErrorRecord() {
		return cascadingErrorRecord;
	}

	/**
	 * Returns the list of AprAprPfContractAcrAddrModel objects. 
	 * @return the list of AprAprPfContractAcrAddrModel objects. 
	 */
	public List getAprAprPfContractAcrAddrModel() {
		return aprAprPfContractAcrAddrModel;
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
	 * Returns the DoNotMail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DoNotMail presentation only field.
	 * @see #setDoNotMail
	 */
	public boolean getDoNotMail()
	{
		return doNotMail;
	}
		
	/**
	 * Sets the DoNotMail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DoNotMail presentation only field.
	 * @see #getDoNotMail
	 */
	public void setDoNotMail(boolean value) {
		doNotMail = value;
	}

	/**
	 * Returns the StatusMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatusMessage presentation only field.
	 * @see #setStatusMessage
	 */
	public String getStatusMessage()
	{
		return statusMessage;
	}
		
	/**
	 * Sets the StatusMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatusMessage presentation only field.
	 * @see #getStatusMessage
	 */
	public void setStatusMessage(String value) {
		statusMessage = value;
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
	 * Returns the ConfirmMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ConfirmMsg presentation only field.
	 * @see #setConfirmMsg
	 */
	public String getConfirmMsg()
	{
		return confirmMsg;
	}
		
	/**
	 * Sets the ConfirmMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ConfirmMsg presentation only field.
	 * @see #getConfirmMsg
	 */
	public void setConfirmMsg(String value) {
		confirmMsg = value;
	}

	/**
	 * Returns the CascadingAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CascadingAction presentation only field.
	 * @see #setCascadingAction
	 */
	public String getCascadingAction()
	{
		return cascadingAction;
	}
		
	/**
	 * Sets the CascadingAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CascadingAction presentation only field.
	 * @see #getCascadingAction
	 */
	public void setCascadingAction(String value) {
		cascadingAction = value;
	}

	/**
	 * Returns the IsCascadingDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsCascadingDialogVisible presentation only field.
	 * @see #setIsCascadingDialogVisible
	 */
	public boolean getIsCascadingDialogVisible()
	{
		return isCascadingDialogVisible;
	}
		
	/**
	 * Sets the IsCascadingDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsCascadingDialogVisible presentation only field.
	 * @see #getIsCascadingDialogVisible
	 */
	public void setIsCascadingDialogVisible(boolean value) {
		isCascadingDialogVisible = value;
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
	 * Returns the CascadeUpdateReportMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CascadeUpdateReportMessage presentation only field.
	 * @see #setCascadeUpdateReportMessage
	 */
	public String getCascadeUpdateReportMessage()
	{
		return cascadeUpdateReportMessage;
	}
		
	/**
	 * Sets the CascadeUpdateReportMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CascadeUpdateReportMessage presentation only field.
	 * @see #getCascadeUpdateReportMessage
	 */
	public void setCascadeUpdateReportMessage(String value) {
		cascadeUpdateReportMessage = value;
	}

	/**
	 * Returns the IsCascadingUpdateReportDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsCascadingUpdateReportDialogVisible presentation only field.
	 * @see #setIsCascadingUpdateReportDialogVisible
	 */
	public boolean getIsCascadingUpdateReportDialogVisible()
	{
		return isCascadingUpdateReportDialogVisible;
	}
		
	/**
	 * Sets the IsCascadingUpdateReportDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsCascadingUpdateReportDialogVisible presentation only field.
	 * @see #getIsCascadingUpdateReportDialogVisible
	 */
	public void setIsCascadingUpdateReportDialogVisible(boolean value) {
		isCascadingUpdateReportDialogVisible = value;
	}

	/**
	 * Returns the SuccessfulRecords presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SuccessfulRecords presentation only field.
	 * @see #setSuccessfulRecords
	 */
	public Long getSuccessfulRecords()
	{
		return successfulRecords;
	}
		
	/**
	 * Sets the SuccessfulRecords presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SuccessfulRecords presentation only field.
	 * @see #getSuccessfulRecords
	 */
	public void setSuccessfulRecords(Long value) {
		successfulRecords = value;
	}

	/**
	 * Returns the SuccessfulRecordMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SuccessfulRecordMessage presentation only field.
	 * @see #setSuccessfulRecordMessage
	 */
	public String getSuccessfulRecordMessage()
	{
		return successfulRecordMessage;
	}
		
	/**
	 * Sets the SuccessfulRecordMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SuccessfulRecordMessage presentation only field.
	 * @see #getSuccessfulRecordMessage
	 */
	public void setSuccessfulRecordMessage(String value) {
		successfulRecordMessage = value;
	}

	/**
	 * Returns the TotalErrCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalErrCount presentation only field.
	 * @see #setTotalErrCount
	 */
	public Long getTotalErrCount()
	{
		return totalErrCount;
	}
		
	/**
	 * Sets the TotalErrCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalErrCount presentation only field.
	 * @see #getTotalErrCount
	 */
	public void setTotalErrCount(Long value) {
		totalErrCount = value;
	}

	/**
	 * Returns the ErrorRecordMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ErrorRecordMessage presentation only field.
	 * @see #setErrorRecordMessage
	 */
	public String getErrorRecordMessage()
	{
		return errorRecordMessage;
	}
		
	/**
	 * Sets the ErrorRecordMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ErrorRecordMessage presentation only field.
	 * @see #getErrorRecordMessage
	 */
	public void setErrorRecordMessage(String value) {
		errorRecordMessage = value;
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
	 * Returns the CurrentPage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CurrentPage presentation only field.
	 * @see #setCurrentPage
	 */
	public String getCurrentPage()
	{
		return currentPage;
	}
		
	/**
	 * Sets the CurrentPage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CurrentPage presentation only field.
	 * @see #getCurrentPage
	 */
	public void setCurrentPage(String value) {
		currentPage = value;
	}

	/**
	 * Returns the ProducerIdFrom presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerIdFrom presentation only field.
	 * @see #setProducerIdFrom
	 */
	public String getProducerIdFrom()
	{
		return producerIdFrom;
	}
		
	/**
	 * Sets the ProducerIdFrom presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerIdFrom presentation only field.
	 * @see #getProducerIdFrom
	 */
	public void setProducerIdFrom(String value) {
		producerIdFrom = value;
	}

	/**
	 * Returns the ProducerIdTo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerIdTo presentation only field.
	 * @see #setProducerIdTo
	 */
	public String getProducerIdTo()
	{
		return producerIdTo;
	}
		
	/**
	 * Sets the ProducerIdTo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerIdTo presentation only field.
	 * @see #getProducerIdTo
	 */
	public void setProducerIdTo(String value) {
		producerIdTo = value;
	}

	/**
	 * Returns the Region presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Region presentation only field.
	 * @see #setRegion
	 */
	public String getRegion()
	{
		return region;
	}
		
	/**
	 * Sets the Region presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Region presentation only field.
	 * @see #getRegion
	 */
	public void setRegion(String value) {
		region = value;
	}

	/**
	 * Returns the EffDateFrom presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffDateFrom presentation only field.
	 * @see #setEffDateFrom
	 */
	public Date getEffDateFrom()
	{
		return effDateFrom;
	}
		
	/**
	 * Sets the EffDateFrom presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffDateFrom presentation only field.
	 * @see #getEffDateFrom
	 */
	public void setEffDateFrom(Date value) {
		effDateFrom = value;
	}

	/**
	 * Returns the EffDateTo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffDateTo presentation only field.
	 * @see #setEffDateTo
	 */
	public Date getEffDateTo()
	{
		return effDateTo;
	}
		
	/**
	 * Sets the EffDateTo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffDateTo presentation only field.
	 * @see #getEffDateTo
	 */
	public void setEffDateTo(Date value) {
		effDateTo = value;
	}

	/**
	 * Returns the PaymentMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PaymentMode presentation only field.
	 * @see #setPaymentMode
	 */
	public String getPaymentMode()
	{
		return paymentMode;
	}
		
	/**
	 * Sets the PaymentMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PaymentMode presentation only field.
	 * @see #getPaymentMode
	 */
	public void setPaymentMode(String value) {
		paymentMode = value;
	}

	/**
	 * Returns the AgentStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentStatus presentation only field.
	 * @see #setAgentStatus
	 */
	public String getAgentStatus()
	{
		return agentStatus;
	}
		
	/**
	 * Sets the AgentStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentStatus presentation only field.
	 * @see #getAgentStatus
	 */
	public void setAgentStatus(String value) {
		agentStatus = value;
	}

	/**
	 * Returns the ProducerType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerType presentation only field.
	 * @see #setProducerType
	 */
	public String getProducerType()
	{
		return producerType;
	}
		
	/**
	 * Sets the ProducerType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerType presentation only field.
	 * @see #getProducerType
	 */
	public void setProducerType(String value) {
		producerType = value;
	}

	/**
	 * Returns the OfficeId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OfficeId presentation only field.
	 * @see #setOfficeId
	 */
	public String getOfficeId()
	{
		return officeId;
	}
		
	/**
	 * Sets the OfficeId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OfficeId presentation only field.
	 * @see #getOfficeId
	 */
	public void setOfficeId(String value) {
		officeId = value;
	}

	/**
	 * Returns the ContractType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ContractType presentation only field.
	 * @see #setContractType
	 */
	public String getContractType()
	{
		return contractType;
	}
		
	/**
	 * Sets the ContractType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ContractType presentation only field.
	 * @see #getContractType
	 */
	public void setContractType(String value) {
		contractType = value;
	}

	/**
	 * Returns the HierarchyLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HierarchyLevel presentation only field.
	 * @see #setHierarchyLevel
	 */
	public String getHierarchyLevel()
	{
		return hierarchyLevel;
	}
		
	/**
	 * Sets the HierarchyLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HierarchyLevel presentation only field.
	 * @see #getHierarchyLevel
	 */
	public void setHierarchyLevel(String value) {
		hierarchyLevel = value;
	}

	/**
	 * Returns the SelectAll presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectAll presentation only field.
	 * @see #setSelectAll
	 */
	public boolean getSelectAll()
	{
		return selectAll;
	}
		
	/**
	 * Sets the SelectAll presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectAll presentation only field.
	 * @see #getSelectAll
	 */
	public void setSelectAll(boolean value) {
		selectAll = value;
	}

	/**
	 * Returns the SelectedRecordsCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectedRecordsCount presentation only field.
	 * @see #setSelectedRecordsCount
	 */
	public Long getSelectedRecordsCount()
	{
		return selectedRecordsCount;
	}
		
	/**
	 * Sets the SelectedRecordsCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectedRecordsCount presentation only field.
	 * @see #getSelectedRecordsCount
	 */
	public void setSelectedRecordsCount(Long value) {
		selectedRecordsCount = value;
	}

	/**
	 * Returns the SelectAllClicked presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectAllClicked presentation only field.
	 * @see #setSelectAllClicked
	 */
	public String getSelectAllClicked()
	{
		return selectAllClicked;
	}
		
	/**
	 * Sets the SelectAllClicked presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectAllClicked presentation only field.
	 * @see #getSelectAllClicked
	 */
	public void setSelectAllClicked(String value) {
		selectAllClicked = value;
	}

	/**
	 * Returns the TotalRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalRecordCount presentation only field.
	 * @see #setTotalRecordCount
	 */
	public Long getTotalRecordCount()
	{
		return totalRecordCount;
	}
		
	/**
	 * Sets the TotalRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalRecordCount presentation only field.
	 * @see #getTotalRecordCount
	 */
	public void setTotalRecordCount(Long value) {
		totalRecordCount = value;
	}



    /**
	 * Returns the JSF UI component for the CascadingErrorRecord table.
	 * @return the JSF UI component for the CascadingErrorRecord table.
	 */
	public CustomHtmlDataTable getCascadingErrorRecordTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:CascadingErrorRecord"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getCascadingErrorRecordColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int cascadingErrorRecordDataScrollerPage = 1;
    
    public int getCascadingErrorRecordDataScrollerPage() {
    	return cascadingErrorRecordDataScrollerPage;
    }
    
    public void setCascadingErrorRecordDataScrollerPage(int page) {
    	this.cascadingErrorRecordDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void cascadingErrorRecordDataClearSelectedPage() {
    	cascadingErrorRecordDataScrollerPage = 1;
    }
    
    /**
     *	Set the CascadingErrorRecordDataScroller to the last page.
     */
    public void setCascadingErrorRecordDataScrollerToLastPage()
    {
    	getCascadingErrorRecordTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for cascadingErrorRecord table.
	 */
	protected SortHelper cascadingErrorRecordSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the CascadingErrorRecord table.
	 * @return the SortHelper object for the CascadingErrorRecord table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCascadingErrorRecordSorter() {
		return cascadingErrorRecordSorter;
	}
	
    /**
	 * Data model for cascadingErrorRecord table.
	 */
	protected List cascadingErrorRecordTableModel = null;

    /**
	 * Returns the data model for the cascadingErrorRecord table.
	 * @return the data model for the cascadingErrorRecord table.
	 */
	public List getCascadingErrorRecordTableModel()
	{	
		List valuesBO = getCascadingErrorRecord();

		// Build a new list so sorting doesn't affect business object.
		cascadingErrorRecordTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			cascadingErrorRecordTableModel.add(valuesBO.get(i));
		}

		// Sort list
		cascadingErrorRecordSorter.sort(cascadingErrorRecordTableModel);

		return cascadingErrorRecordTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the AprAprPfContractAcrAddrModel table.
	 * @return the JSF UI component for the AprAprPfContractAcrAddrModel table.
	 */
	public CustomHtmlDataTable getAprAprPfContractAcrAddrModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AprAprPfContractAcrAddrModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAprAprPfContractAcrAddrModelColumnClasses()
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

	private int aprAprPfContractAcrAddrModelDataScrollerPage = 1;
    
    public int getAprAprPfContractAcrAddrModelDataScrollerPage() {
    	return aprAprPfContractAcrAddrModelDataScrollerPage;
    }
    
    public void setAprAprPfContractAcrAddrModelDataScrollerPage(int page) {
    	this.aprAprPfContractAcrAddrModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void aprAprPfContractAcrAddrModelDataClearSelectedPage() {
    	aprAprPfContractAcrAddrModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the AprAprPfContractAcrAddrModelDataScroller to the last page.
     */
    public void setAprAprPfContractAcrAddrModelDataScrollerToLastPage()
    {
    	getAprAprPfContractAcrAddrModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAprAprPfContractAcrAddrModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for aprAprPfContractAcrAddrModel table.
	 */
	protected SortHelper aprAprPfContractAcrAddrModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AprAprPfContractAcrAddrModel table.
	 * @return the SortHelper object for the AprAprPfContractAcrAddrModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAprAprPfContractAcrAddrModelSorter() {
		return aprAprPfContractAcrAddrModelSorter;
	}
	
    /**
	 * Data model for aprAprPfContractAcrAddrModel table.
	 */
	protected List aprAprPfContractAcrAddrModelTableModel = null;

    /**
	 * Returns the data model for the aprAprPfContractAcrAddrModel table.
	 * @return the data model for the aprAprPfContractAcrAddrModel table.
	 */
	public List getAprAprPfContractAcrAddrModelTableModel()
	{	
		List valuesBO = getAprAprPfContractAcrAddrModel();

		// Build a new list so sorting doesn't affect business object.
		aprAprPfContractAcrAddrModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			aprAprPfContractAcrAddrModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		aprAprPfContractAcrAddrModelSorter.sort(aprAprPfContractAcrAddrModelTableModel);

		return aprAprPfContractAcrAddrModelTableModel;
	}
	

	/**
	 * Build list of choices for addressDetailStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAddressDetailStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	/**
	 * Build list of choices for addressDetailCountryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAddressDetailCountryCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CountryCode");
	}
	/**
	 * Build list of choices for cascadingAction.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCascadingActionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Cascadechanges");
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
	 * Build list of choices for region.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRegionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RegionCode");
	}
	/**
	 * Build list of choices for paymentMode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPaymentModeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PaymentMethod");
	}
	/**
	 * Build list of choices for agentStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StatusCode");
	}
	/**
	 * Build list of choices for producerType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AgentType");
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