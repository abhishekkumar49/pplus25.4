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
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.CascadingErrorRecord;




/**
 * Basic backing bean for the ProducerTemplateMaintenance event.
 */
@SuppressWarnings("unused")
public class ProducerTemplateMaintenanceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerTemplateMaintenance";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** AgentTemplate Business Object. */
	protected AgentTemplate agentTemplate;
	
	/** List supporting table for object CascadingErrorRecord. */
	protected List cascadingErrorRecord = new ArrayList();

	/** List supporting table for object AprAprPfContractAcrAddrModel. */
	protected List aprAprPfContractAcrAddrModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property currentPage. */
	protected String currentPage;

	
	/** Presentation only field for property podExclusion. */
	protected boolean podExclusion;

	
	/** Presentation only field for property paymentMethod. */
	protected String paymentMethod;

	
	/** Presentation only field for property statementMethod. */
	protected String statementMethod;

	
	/** Presentation only field for property frequencyCode. */
	protected String frequencyCode;

	
	/** Presentation only field for property netCommissionInd. */
	protected boolean netCommissionInd;

	
	/** Presentation only field for property employeeInd. */
	protected boolean employeeInd;

	
	/** Presentation only field for property confirmMsg. */
	protected String confirmMsg;

	
	/** Presentation only field for property cascadingAction. */
	protected String cascadingAction;

	
	/** Presentation only field for property isCascadingDialogVisible. */
	protected boolean isCascadingDialogVisible;

	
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

	
	/** Presentation only field for property contractType. */
	protected String contractType;

	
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
		
		agentTemplate = (AgentTemplate)initObject(agentTemplate, AgentTemplate.class);

		
		// Presentation only default values
		paymentMethod = SelectHelper.getDefaultValue(getUserContext(), "PaymentMethod");
		statementMethod = SelectHelper.getDefaultValue(getUserContext(), "StatementMethod");
		frequencyCode = SelectHelper.getDefaultValue(getUserContext(), "FrequencyCode");
		cascadingAction = SelectHelper.getDefaultValue(getUserContext(), "Cascadechanges");
		searchType = SelectHelper.getDefaultValue(getUserContext(), "ProducerCredentialsSearchOption");
		region = SelectHelper.getDefaultValue(getUserContext(), "RegionCode");
		paymentMode = SelectHelper.getDefaultValue(getUserContext(), "PaymentMethod");
		status = SelectHelper.getDefaultValue(getUserContext(), "StatusCode");
		producerType = SelectHelper.getDefaultValue(getUserContext(), "AgentType");
		setInitialized(true);	
	}


	/**
	 * Returns the AgentTemplate business object.
	 * @return the AgentTemplate business object.
	 * @see #setAgentTemplate
	 */
	public AgentTemplate getAgentTemplate() {
		return agentTemplate;
	}
	
	/**
	 * Sets the AgentTemplate business object.
	 * @param agentTemplate the new value for the AgentTemplate business object.
	 * @see #getAgentTemplate
	 */
	public void setAgentTemplate(AgentTemplate agentTemplate) {
		this.agentTemplate = agentTemplate;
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
	 * Returns the PodExclusion presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PodExclusion presentation only field.
	 * @see #setPodExclusion
	 */
	public boolean getPodExclusion()
	{
		return podExclusion;
	}
		
	/**
	 * Sets the PodExclusion presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PodExclusion presentation only field.
	 * @see #getPodExclusion
	 */
	public void setPodExclusion(boolean value) {
		podExclusion = value;
	}

	/**
	 * Returns the PaymentMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PaymentMethod presentation only field.
	 * @see #setPaymentMethod
	 */
	public String getPaymentMethod()
	{
		return paymentMethod;
	}
		
	/**
	 * Sets the PaymentMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PaymentMethod presentation only field.
	 * @see #getPaymentMethod
	 */
	public void setPaymentMethod(String value) {
		paymentMethod = value;
	}

	/**
	 * Returns the StatementMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatementMethod presentation only field.
	 * @see #setStatementMethod
	 */
	public String getStatementMethod()
	{
		return statementMethod;
	}
		
	/**
	 * Sets the StatementMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatementMethod presentation only field.
	 * @see #getStatementMethod
	 */
	public void setStatementMethod(String value) {
		statementMethod = value;
	}

	/**
	 * Returns the FrequencyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FrequencyCode presentation only field.
	 * @see #setFrequencyCode
	 */
	public String getFrequencyCode()
	{
		return frequencyCode;
	}
		
	/**
	 * Sets the FrequencyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FrequencyCode presentation only field.
	 * @see #getFrequencyCode
	 */
	public void setFrequencyCode(String value) {
		frequencyCode = value;
	}

	/**
	 * Returns the NetCommissionInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NetCommissionInd presentation only field.
	 * @see #setNetCommissionInd
	 */
	public boolean getNetCommissionInd()
	{
		return netCommissionInd;
	}
		
	/**
	 * Sets the NetCommissionInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NetCommissionInd presentation only field.
	 * @see #getNetCommissionInd
	 */
	public void setNetCommissionInd(boolean value) {
		netCommissionInd = value;
	}

	/**
	 * Returns the EmployeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EmployeeInd presentation only field.
	 * @see #setEmployeeInd
	 */
	public boolean getEmployeeInd()
	{
		return employeeInd;
	}
		
	/**
	 * Sets the EmployeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EmployeeInd presentation only field.
	 * @see #getEmployeeInd
	 */
	public void setEmployeeInd(boolean value) {
		employeeInd = value;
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
	 * Build list of choices for agentTemplateAgentType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentTemplateAgentTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentTemplate(), "agentType", getAgentTemplate().getAgentType());
	}
	/**
	 * Build list of choices for agentTemplateRegionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentTemplateRegionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentTemplate(), "regionCode", getAgentTemplate().getRegionCode());
	}
	/**
	 * Build list of choices for paymentMethod.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPaymentMethodOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PaymentMethod");
	}
	/**
	 * Build list of choices for statementMethod.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatementMethodOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StatementMethod");
	}
	/**
	 * Build list of choices for frequencyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFrequencyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "FrequencyCode");
	}
	/**
	 * Build list of choices for agentTemplateAdvanceInterestRateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentTemplateAdvanceInterestRateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentTemplate(), "advanceInterestRateCode", getAgentTemplate().getAdvanceInterestRateCode());
	}
	/**
	 * Build list of choices for agentTemplateHoldCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentTemplateHoldCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentTemplate(), "holdCode", getAgentTemplate().getHoldCode());
	}
	/**
	 * Build list of choices for agentTemplateStatementInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentTemplateStatementIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentTemplate(), "statementInd", getAgentTemplate().getStatementInd());
	}
	/**
	 * Build list of choices for agentTemplateOriginalCompCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentTemplateOriginalCompCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentTemplate(), "originalCompCode", getAgentTemplate().getOriginalCompCode());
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