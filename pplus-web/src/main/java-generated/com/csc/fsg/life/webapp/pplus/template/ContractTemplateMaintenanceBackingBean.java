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
import com.csc.fsg.life.pplus.template.bo.ContractsTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplateContracts;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.CascadingErrorRecord;



// business services
import com.csc.fsg.life.pplus.arch.service.ContractTemplateMaintenanceService;

/**
 * Basic backing bean for the ContractTemplateMaintenance event.
 */
@SuppressWarnings("unused")
public class ContractTemplateMaintenanceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ContractTemplateMaintenance";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** ContractsTemplate Business Object. */
	protected ContractsTemplate contractsTemplate;
	
	/** ContractTemplate Business Object. */
	protected ContractTemplate contractTemplate;
	
	/** List supporting table for object CascadingErrorRecord. */
	protected List cascadingErrorRecord = new ArrayList();

	/** List supporting table for object AprAprPfContractAcrAddrModel. */
	protected List aprAprPfContractAcrAddrModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property currentPage. */
	protected String currentPage;

	
	/** Presentation only field for property templateName. */
	protected String templateName;

	
	/** Presentation only field for property contractType. */
	protected SelectItem contractType;

	
	/** Presentation only field for property abcFactor1. */
	protected String abcFactor1;

	
	/** Presentation only field for property abcFactor. */
	protected String abcFactor;

	
	/** Presentation only field for property commissionVestingDuration. */
	protected String commissionVestingDuration;

	
	/** Presentation only field for property serviceFeeVestingDuration. */
	protected String serviceFeeVestingDuration;

	
	/** Presentation only field for property expAllowanceVestingDuration. */
	protected String expAllowanceVestingDuration;

	
	/** Presentation only field for property abcVestingDuration. */
	protected String abcVestingDuration;

	
	/** Presentation only field for property confirmMsg. */
	protected String confirmMsg;

	
	/** Presentation only field for property cascadingAction. */
	protected String cascadingAction;

	
	/** Presentation only field for property isCascadingDialogVisible. */
	protected boolean isCascadingDialogVisible;

	
	/** Presentation only field for property filterOperation. */
	protected String filterOperation;

	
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

	
	/** Presentation only field for property status. */
	protected String status;

	
	/** Presentation only field for property producerType. */
	protected String producerType;

	
	/** Presentation only field for property officeId. */
	protected String officeId;

	
	/** Presentation only field for property typeOfContract. */
	protected SelectItem typeOfContract;

	
	/** Presentation only field for property hierarchyLevel. */
	protected String hierarchyLevel;

	
	/** Presentation only field for property selectAll. */
	protected boolean selectAll;

	
	/** Presentation only field for property selectedRecordCount. */
	protected Long selectedRecordCount;

	
	/** Presentation only field for property totalRecordCount. */
	protected Long totalRecordCount;

	
	/** Presentation only field for property selectAllClicked. */
	protected String selectAllClicked;

	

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
		
		contractsTemplate = (ContractsTemplate)initObject(contractsTemplate, ContractsTemplate.class);
		contractTemplate = (ContractTemplate)initObject(contractTemplate, ContractTemplate.class);

		
		// Presentation only default values
		abcFactor1 = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		abcFactor = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		commissionVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		serviceFeeVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		expAllowanceVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		abcVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		cascadingAction = SelectHelper.getDefaultValue(getUserContext(), "Cascadechanges");
		searchType = SelectHelper.getDefaultValue(getUserContext(), "ProducerCredentialsSearchOption");
		region = SelectHelper.getDefaultValue(getUserContext(), "RegionCode");
		paymentMode = SelectHelper.getDefaultValue(getUserContext(), "PaymentMethod");
		status = SelectHelper.getDefaultValue(getUserContext(), "StatusCode");
		producerType = SelectHelper.getDefaultValue(getUserContext(), "AgentType");
		setInitialized(true);	
	}

	/**
	 * Gets the ContractTemplateMaintenanceService business service.
	 * @return The service.
	 */
	public ContractTemplateMaintenanceService getContractTemplateMaintenanceService() {
		return (ContractTemplateMaintenanceService)getService("contractTemplateMaintenanceService");
	}

	/**
	 * Returns the ContractsTemplate business object.
	 * @return the ContractsTemplate business object.
	 * @see #setContractsTemplate
	 */
	public ContractsTemplate getContractsTemplate() {
		return contractsTemplate;
	}
	
	/**
	 * Sets the ContractsTemplate business object.
	 * @param contractsTemplate the new value for the ContractsTemplate business object.
	 * @see #getContractsTemplate
	 */
	public void setContractsTemplate(ContractsTemplate contractsTemplate) {
		this.contractsTemplate = contractsTemplate;
	}

	/**
	 * Returns the ContractTemplate business object.
	 * @return the ContractTemplate business object.
	 * @see #setContractTemplate
	 */
	public ContractTemplate getContractTemplate() {
		return contractTemplate;
	}
	
	/**
	 * Sets the ContractTemplate business object.
	 * @param contractTemplate the new value for the ContractTemplate business object.
	 * @see #getContractTemplate
	 */
	public void setContractTemplate(ContractTemplate contractTemplate) {
		this.contractTemplate = contractTemplate;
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
	 * Returns the TemplateName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TemplateName presentation only field.
	 * @see #setTemplateName
	 */
	public String getTemplateName()
	{
		return templateName;
	}
		
	/**
	 * Sets the TemplateName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TemplateName presentation only field.
	 * @see #getTemplateName
	 */
	public void setTemplateName(String value) {
		templateName = value;
	}

	/**
	 * Returns the ContractType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ContractType presentation only field.
	 * @see #setContractType
	 */
	public SelectItem getContractType()
	{
		return contractType;
	}
		
	/**
	 * Sets the ContractType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ContractType presentation only field.
	 * @see #getContractType
	 */
	public void setContractType(SelectItem value) {
		contractType = value;
	}

	/**
	 * Returns the AbcFactor1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AbcFactor1 presentation only field.
	 * @see #setAbcFactor1
	 */
	public String getAbcFactor1()
	{
		return abcFactor1;
	}
		
	/**
	 * Sets the AbcFactor1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AbcFactor1 presentation only field.
	 * @see #getAbcFactor1
	 */
	public void setAbcFactor1(String value) {
		abcFactor1 = value;
	}

	/**
	 * Returns the AbcFactor presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AbcFactor presentation only field.
	 * @see #setAbcFactor
	 */
	public String getAbcFactor()
	{
		return abcFactor;
	}
		
	/**
	 * Sets the AbcFactor presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AbcFactor presentation only field.
	 * @see #getAbcFactor
	 */
	public void setAbcFactor(String value) {
		abcFactor = value;
	}

	/**
	 * Returns the CommissionVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionVestingDuration presentation only field.
	 * @see #setCommissionVestingDuration
	 */
	public String getCommissionVestingDuration()
	{
		return commissionVestingDuration;
	}
		
	/**
	 * Sets the CommissionVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionVestingDuration presentation only field.
	 * @see #getCommissionVestingDuration
	 */
	public void setCommissionVestingDuration(String value) {
		commissionVestingDuration = value;
	}

	/**
	 * Returns the ServiceFeeVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServiceFeeVestingDuration presentation only field.
	 * @see #setServiceFeeVestingDuration
	 */
	public String getServiceFeeVestingDuration()
	{
		return serviceFeeVestingDuration;
	}
		
	/**
	 * Sets the ServiceFeeVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServiceFeeVestingDuration presentation only field.
	 * @see #getServiceFeeVestingDuration
	 */
	public void setServiceFeeVestingDuration(String value) {
		serviceFeeVestingDuration = value;
	}

	/**
	 * Returns the ExpAllowanceVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExpAllowanceVestingDuration presentation only field.
	 * @see #setExpAllowanceVestingDuration
	 */
	public String getExpAllowanceVestingDuration()
	{
		return expAllowanceVestingDuration;
	}
		
	/**
	 * Sets the ExpAllowanceVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExpAllowanceVestingDuration presentation only field.
	 * @see #getExpAllowanceVestingDuration
	 */
	public void setExpAllowanceVestingDuration(String value) {
		expAllowanceVestingDuration = value;
	}

	/**
	 * Returns the AbcVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AbcVestingDuration presentation only field.
	 * @see #setAbcVestingDuration
	 */
	public String getAbcVestingDuration()
	{
		return abcVestingDuration;
	}
		
	/**
	 * Sets the AbcVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AbcVestingDuration presentation only field.
	 * @see #getAbcVestingDuration
	 */
	public void setAbcVestingDuration(String value) {
		abcVestingDuration = value;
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
	 * Returns the FilterOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FilterOperation presentation only field.
	 * @see #setFilterOperation
	 */
	public String getFilterOperation()
	{
		return filterOperation;
	}
		
	/**
	 * Sets the FilterOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FilterOperation presentation only field.
	 * @see #getFilterOperation
	 */
	public void setFilterOperation(String value) {
		filterOperation = value;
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
	 * Returns the TypeOfContract presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TypeOfContract presentation only field.
	 * @see #setTypeOfContract
	 */
	public SelectItem getTypeOfContract()
	{
		return typeOfContract;
	}
		
	/**
	 * Sets the TypeOfContract presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TypeOfContract presentation only field.
	 * @see #getTypeOfContract
	 */
	public void setTypeOfContract(SelectItem value) {
		typeOfContract = value;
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
	 * Returns the SelectedRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectedRecordCount presentation only field.
	 * @see #setSelectedRecordCount
	 */
	public Long getSelectedRecordCount()
	{
		return selectedRecordCount;
	}
		
	/**
	 * Sets the SelectedRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectedRecordCount presentation only field.
	 * @see #getSelectedRecordCount
	 */
	public void setSelectedRecordCount(Long value) {
		selectedRecordCount = value;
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
	 * Returns the JSF UI component for the ContractsTemplateContracts table.
	 * @return the JSF UI component for the ContractsTemplateContracts table.
	 */
	public CustomHtmlDataTable getContractsTemplateContractsTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ContractsTemplateContracts"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getContractsTemplateContractsColumnClasses()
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
	 * Selected rows for contractsTemplateContracts table.
	 */
	private String contractsTemplateContractsSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ContractsTemplateContracts table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setContractsTemplateContractsSelectedRows
	 */
		public String getContractsTemplateContractsSelectedRows() {
		return contractsTemplateContractsSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void contractsTemplateContractsClearSelectedRows(ActionEvent e) {
		//contractsTemplateContractsSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ContractsTemplateContracts table. 
	 * @param value the new selected rows.
	 * @see #getContractsTemplateContractsSelectedRows
	 */
	public void setContractsTemplateContractsSelectedRows(String value) {
		contractsTemplateContractsSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table contractsTemplateContracts.
	 * @return the selected object from table contractsTemplateContracts.
	 */
	protected ContractsTemplateContracts getContractsTemplateContractsSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getContractsTemplateContractsSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ContractsTemplateContracts) contractsTemplateContractsTableModel.get(Integer.parseInt(rowIndex));
	}

	private int contractsTemplateContractsDataScrollerPage = 1;
    
    public int getContractsTemplateContractsDataScrollerPage() {
    	return contractsTemplateContractsDataScrollerPage;
    }
    
    public void setContractsTemplateContractsDataScrollerPage(int page) {
    	this.contractsTemplateContractsDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void contractsTemplateContractsDataClearSelectedPage() {
    	contractsTemplateContractsDataScrollerPage = 1;
    }
    
    /**
     *	Set the ContractsTemplateContractsDataScroller to the last page.
     */
    public void setContractsTemplateContractsDataScrollerToLastPage()
    {
    	getContractsTemplateContractsTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for contractsTemplateContracts table.
	 */
	protected SortHelper contractsTemplateContractsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ContractsTemplateContracts table.
	 * @return the SortHelper object for the ContractsTemplateContracts table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getContractsTemplateContractsSorter() {
		return contractsTemplateContractsSorter;
	}
	
    /**
	 * Data model for contractsTemplateContracts table.
	 */
	protected List contractsTemplateContractsTableModel = null;

    /**
	 * Returns the data model for the contractsTemplateContracts table.
	 * @return the data model for the contractsTemplateContracts table.
	 */
	public List getContractsTemplateContractsTableModel()
	{	
		List valuesBO = getContractsTemplate().getContractsTemplateContracts();

		// Build a new list so sorting doesn't affect business object.
		contractsTemplateContractsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			contractsTemplateContractsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		contractsTemplateContractsSorter.sort(contractsTemplateContractsTableModel);

		return contractsTemplateContractsTableModel;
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
	 * Build list of choices for contractsTemplateContractsTemplateContractsVestingRule.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractsTemplateContractsTemplateContractsVestingRuleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), ContractsTemplateContracts.class, "vestingRule");
	}
	/**
	 * Build list of choices for contractTemplateAbcQualifier.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractTemplateAbcQualifierOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContractTemplate(), "abcQualifier", getContractTemplate().getAbcQualifier());
	}
	/**
	 * Build list of choices for abcFactor1.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAbcFactor1Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	/**
	 * Build list of choices for abcFactor.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAbcFactorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	/**
	 * Build list of choices for contractTemplateVestingRule.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractTemplateVestingRuleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContractTemplate(), "vestingRule", getContractTemplate().getVestingRule());
	}
	/**
	 * Build list of choices for contractTemplateCommissionVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractTemplateCommissionVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContractTemplate(), "commissionVestingCode", getContractTemplate().getCommissionVestingCode());
	}
	/**
	 * Build list of choices for commissionVestingDuration.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCommissionVestingDurationOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	/**
	 * Build list of choices for contractTemplateServiceFeeVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractTemplateServiceFeeVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContractTemplate(), "serviceFeeVestingCode", getContractTemplate().getServiceFeeVestingCode());
	}
	/**
	 * Build list of choices for serviceFeeVestingDuration.
	 * @return the list of choices.
	 */
	public List<SelectItem> getServiceFeeVestingDurationOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	/**
	 * Build list of choices for contractTemplateExpAllowanceVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractTemplateExpAllowanceVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContractTemplate(), "expAllowanceVestingCode", getContractTemplate().getExpAllowanceVestingCode());
	}
	/**
	 * Build list of choices for expAllowanceVestingDuration.
	 * @return the list of choices.
	 */
	public List<SelectItem> getExpAllowanceVestingDurationOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	/**
	 * Build list of choices for contractTemplateAbcVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractTemplateAbcVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContractTemplate(), "abcVestingCode", getContractTemplate().getAbcVestingCode());
	}
	/**
	 * Build list of choices for abcVestingDuration.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAbcVestingDurationOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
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
	 * Build list of choices for status.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatusOptions()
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
	/**
	 * Get a list of suggestions for contractType.
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * the actual data.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with contractType.   
	 */
	public List<SelectItem> getContractTypeSuggestions(String partialInput) {
		return new ArrayList<SelectItem>();
	}

	/**
	 * Get a list of suggestions for typeOfContract.
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * the actual data.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with typeOfContract.   
	 */
	public List<SelectItem> getTypeOfContractSuggestions(String partialInput) {
		return new ArrayList<SelectItem>();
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