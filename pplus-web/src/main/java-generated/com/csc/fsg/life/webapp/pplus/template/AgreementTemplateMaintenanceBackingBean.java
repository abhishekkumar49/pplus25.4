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
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplates;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatesAcrData;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatePlanTableOverrideData;
import com.csc.fsg.life.pplus.arch.bo.ProductGroupingSchemaData;
import com.csc.fsg.life.pplus.arch.bo.FlexCompSchemaData;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.CascadingErrorRecord;



// business services
import com.csc.fsg.life.pplus.arch.service.AgreementTemplateMaintenanceService;

/**
 * Basic backing bean for the AgreementTemplateMaintenance event.
 */
@SuppressWarnings("unused")
public class AgreementTemplateMaintenanceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "AgreementTemplateMaintenance";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** AgentCommissionTemplate Business Object. */
	protected AgentCommissionTemplate agentCommissionTemplate;
	
	/** AgentCommissionTemplates Business Object. */
	protected AgentCommissionTemplates agentCommissionTemplates;
	
	/** List supporting table for object ProductGroupingSchemaData. */
	protected List productGroupingSchemaData = new ArrayList();

	/** List supporting table for object FlexCompSchemaData. */
	protected List flexCompSchemaData = new ArrayList();

	/** List supporting table for object CascadingErrorRecord. */
	protected List cascadingErrorRecord = new ArrayList();

	/** List supporting table for object AprAprPfContractAcrAddrModel. */
	protected List aprAprPfContractAcrAddrModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property flexOperation. */
	protected String flexOperation;

	
	/** Presentation only field for property attachFlexCompSchemaData. */
	protected String attachFlexCompSchemaData;

	
	/** Presentation only field for property flexCompSchemaDataRowCount. */
	protected String flexCompSchemaDataRowCount;

	
	/** Presentation only field for property currentPage. */
	protected String currentPage;

	
	/** Presentation only field for property flexCompDataChanged. */
	protected String flexCompDataChanged;

	
	/** Presentation only field for property advancePlanCode. */
	protected String advancePlanCode;

	
	/** Presentation only field for property templateInd. */
	protected boolean templateInd;

	
	/** Presentation only field for property skipCalculationsInd. */
	protected boolean skipCalculationsInd;

	
	/** Presentation only field for property referralFeeInd. */
	protected boolean referralFeeInd;

	
	/** Presentation only field for property expenseAllowanceInd. */
	protected boolean expenseAllowanceInd;

	
	/** Presentation only field for property serviceFeeInd. */
	protected boolean serviceFeeInd;

	
	/** Presentation only field for property netCommissionInd. */
	protected boolean netCommissionInd;

	
	/** Presentation only field for property waccIndicator. */
	protected String waccIndicator;

	
	/** Presentation only field for property reversionCode. */
	protected String reversionCode;

	
	/** Presentation only field for property statusMessage. */
	protected String statusMessage;

	
	/** Presentation only field for property rateOverrideDisplayMode. */
	protected String rateOverrideDisplayMode;

	
	/** Presentation only field for property coveragePlanCode. */
	protected String coveragePlanCode;

	
	/** Presentation only field for property productCode. */
	protected String productCode;

	
	/** Presentation only field for property commissionRateOverride. */
	protected Double commissionRateOverride;

	
	/** Presentation only field for property tableEntryOverride. */
	protected String tableEntryOverride;

	
	/** Presentation only field for property flexCompSchemaDisplayMode. */
	protected boolean flexCompSchemaDisplayMode;

	
	/** Presentation only field for property flexCompDataTableErrorLabel. */
	protected String flexCompDataTableErrorLabel;

	
	/** Presentation only field for property availableProductGroups. */
	protected String availableProductGroups;

	
	/** Presentation only field for property schemaGroup. */
	protected String schemaGroup;

	
	/** Presentation only field for property infoMsg. */
	protected String infoMsg;

	
	/** Presentation only field for property cascadingAction. */
	protected String cascadingAction;

	
	/** Presentation only field for property cascadingChangeType. */
	protected String cascadingChangeType;

	
	/** Presentation only field for property cascadingEffDate. */
	protected Date cascadingEffDate;

	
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
	protected SelectItem contractType;

	
	/** Presentation only field for property hierarchyLevel. */
	protected Long hierarchyLevel;

	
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
		
		agentCommissionTemplate = (AgentCommissionTemplate)initObject(agentCommissionTemplate, AgentCommissionTemplate.class);
		agentCommissionTemplates = (AgentCommissionTemplates)initObject(agentCommissionTemplates, AgentCommissionTemplates.class);

		
		// Presentation only default values
		advancePlanCode = SelectHelper.getDefaultValue(getUserContext(), "AdvancePlanCode");
		waccIndicator = SelectHelper.getDefaultValue(getUserContext(), "WaccIndicator");
		reversionCode = SelectHelper.getDefaultValue(getUserContext(), "ReversionCode");
		productCode = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		availableProductGroups = SelectHelper.getDefaultValue(getUserContext(), "PRODUCT_GROUPING");
		schemaGroup = SelectHelper.getDefaultValue(getUserContext(), "SCHEMA_GROUP");
		cascadingAction = SelectHelper.getDefaultValue(getUserContext(), "Cascadechanges");
		cascadingChangeType = SelectHelper.getDefaultValue(getUserContext(), "cascaderadiobutton");
		searchType = SelectHelper.getDefaultValue(getUserContext(), "ProducerCredentialsSearchOption");
		region = SelectHelper.getDefaultValue(getUserContext(), "RegionCode");
		paymentMode = SelectHelper.getDefaultValue(getUserContext(), "PaymentMethod");
		status = SelectHelper.getDefaultValue(getUserContext(), "StatusCode");
		producerType = SelectHelper.getDefaultValue(getUserContext(), "AgentType");
		setInitialized(true);	
	}

	/**
	 * Gets the AgreementTemplateMaintenanceService business service.
	 * @return The service.
	 */
	public AgreementTemplateMaintenanceService getAgreementTemplateMaintenanceService() {
		return (AgreementTemplateMaintenanceService)getService("agreementTemplateMaintenanceService");
	}

	/**
	 * Returns the AgentCommissionTemplate business object.
	 * @return the AgentCommissionTemplate business object.
	 * @see #setAgentCommissionTemplate
	 */
	public AgentCommissionTemplate getAgentCommissionTemplate() {
		return agentCommissionTemplate;
	}
	
	/**
	 * Sets the AgentCommissionTemplate business object.
	 * @param agentCommissionTemplate the new value for the AgentCommissionTemplate business object.
	 * @see #getAgentCommissionTemplate
	 */
	public void setAgentCommissionTemplate(AgentCommissionTemplate agentCommissionTemplate) {
		this.agentCommissionTemplate = agentCommissionTemplate;
	}

	/**
	 * Returns the AgentCommissionTemplates business object.
	 * @return the AgentCommissionTemplates business object.
	 * @see #setAgentCommissionTemplates
	 */
	public AgentCommissionTemplates getAgentCommissionTemplates() {
		return agentCommissionTemplates;
	}
	
	/**
	 * Sets the AgentCommissionTemplates business object.
	 * @param agentCommissionTemplates the new value for the AgentCommissionTemplates business object.
	 * @see #getAgentCommissionTemplates
	 */
	public void setAgentCommissionTemplates(AgentCommissionTemplates agentCommissionTemplates) {
		this.agentCommissionTemplates = agentCommissionTemplates;
	}

	/**
	 * Returns the list of ProductGroupingSchemaData objects. 
	 * @return the list of ProductGroupingSchemaData objects. 
	 */
	public List getProductGroupingSchemaData() {
		return productGroupingSchemaData;
	}

	/**
	 * Returns the list of FlexCompSchemaData objects. 
	 * @return the list of FlexCompSchemaData objects. 
	 */
	public List getFlexCompSchemaData() {
		return flexCompSchemaData;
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
	 * Returns the FlexOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FlexOperation presentation only field.
	 * @see #setFlexOperation
	 */
	public String getFlexOperation()
	{
		return flexOperation;
	}
		
	/**
	 * Sets the FlexOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FlexOperation presentation only field.
	 * @see #getFlexOperation
	 */
	public void setFlexOperation(String value) {
		flexOperation = value;
	}

	/**
	 * Returns the AttachFlexCompSchemaData presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AttachFlexCompSchemaData presentation only field.
	 * @see #setAttachFlexCompSchemaData
	 */
	public String getAttachFlexCompSchemaData()
	{
		return attachFlexCompSchemaData;
	}
		
	/**
	 * Sets the AttachFlexCompSchemaData presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AttachFlexCompSchemaData presentation only field.
	 * @see #getAttachFlexCompSchemaData
	 */
	public void setAttachFlexCompSchemaData(String value) {
		attachFlexCompSchemaData = value;
	}

	/**
	 * Returns the FlexCompSchemaDataRowCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FlexCompSchemaDataRowCount presentation only field.
	 * @see #setFlexCompSchemaDataRowCount
	 */
	public String getFlexCompSchemaDataRowCount()
	{
		return flexCompSchemaDataRowCount;
	}
		
	/**
	 * Sets the FlexCompSchemaDataRowCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FlexCompSchemaDataRowCount presentation only field.
	 * @see #getFlexCompSchemaDataRowCount
	 */
	public void setFlexCompSchemaDataRowCount(String value) {
		flexCompSchemaDataRowCount = value;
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
	 * Returns the FlexCompDataChanged presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FlexCompDataChanged presentation only field.
	 * @see #setFlexCompDataChanged
	 */
	public String getFlexCompDataChanged()
	{
		return flexCompDataChanged;
	}
		
	/**
	 * Sets the FlexCompDataChanged presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FlexCompDataChanged presentation only field.
	 * @see #getFlexCompDataChanged
	 */
	public void setFlexCompDataChanged(String value) {
		flexCompDataChanged = value;
	}

	/**
	 * Returns the AdvancePlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvancePlanCode presentation only field.
	 * @see #setAdvancePlanCode
	 */
	public String getAdvancePlanCode()
	{
		return advancePlanCode;
	}
		
	/**
	 * Sets the AdvancePlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvancePlanCode presentation only field.
	 * @see #getAdvancePlanCode
	 */
	public void setAdvancePlanCode(String value) {
		advancePlanCode = value;
	}

	/**
	 * Returns the TemplateInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TemplateInd presentation only field.
	 * @see #setTemplateInd
	 */
	public boolean getTemplateInd()
	{
		return templateInd;
	}
		
	/**
	 * Sets the TemplateInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TemplateInd presentation only field.
	 * @see #getTemplateInd
	 */
	public void setTemplateInd(boolean value) {
		templateInd = value;
	}

	/**
	 * Returns the SkipCalculationsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SkipCalculationsInd presentation only field.
	 * @see #setSkipCalculationsInd
	 */
	public boolean getSkipCalculationsInd()
	{
		return skipCalculationsInd;
	}
		
	/**
	 * Sets the SkipCalculationsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SkipCalculationsInd presentation only field.
	 * @see #getSkipCalculationsInd
	 */
	public void setSkipCalculationsInd(boolean value) {
		skipCalculationsInd = value;
	}

	/**
	 * Returns the ReferralFeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReferralFeeInd presentation only field.
	 * @see #setReferralFeeInd
	 */
	public boolean getReferralFeeInd()
	{
		return referralFeeInd;
	}
		
	/**
	 * Sets the ReferralFeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReferralFeeInd presentation only field.
	 * @see #getReferralFeeInd
	 */
	public void setReferralFeeInd(boolean value) {
		referralFeeInd = value;
	}

	/**
	 * Returns the ExpenseAllowanceInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExpenseAllowanceInd presentation only field.
	 * @see #setExpenseAllowanceInd
	 */
	public boolean getExpenseAllowanceInd()
	{
		return expenseAllowanceInd;
	}
		
	/**
	 * Sets the ExpenseAllowanceInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExpenseAllowanceInd presentation only field.
	 * @see #getExpenseAllowanceInd
	 */
	public void setExpenseAllowanceInd(boolean value) {
		expenseAllowanceInd = value;
	}

	/**
	 * Returns the ServiceFeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServiceFeeInd presentation only field.
	 * @see #setServiceFeeInd
	 */
	public boolean getServiceFeeInd()
	{
		return serviceFeeInd;
	}
		
	/**
	 * Sets the ServiceFeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServiceFeeInd presentation only field.
	 * @see #getServiceFeeInd
	 */
	public void setServiceFeeInd(boolean value) {
		serviceFeeInd = value;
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
	 * Returns the WaccIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WaccIndicator presentation only field.
	 * @see #setWaccIndicator
	 */
	public String getWaccIndicator()
	{
		return waccIndicator;
	}
		
	/**
	 * Sets the WaccIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WaccIndicator presentation only field.
	 * @see #getWaccIndicator
	 */
	public void setWaccIndicator(String value) {
		waccIndicator = value;
	}

	/**
	 * Returns the ReversionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReversionCode presentation only field.
	 * @see #setReversionCode
	 */
	public String getReversionCode()
	{
		return reversionCode;
	}
		
	/**
	 * Sets the ReversionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReversionCode presentation only field.
	 * @see #getReversionCode
	 */
	public void setReversionCode(String value) {
		reversionCode = value;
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
	 * Returns the RateOverrideDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RateOverrideDisplayMode presentation only field.
	 * @see #setRateOverrideDisplayMode
	 */
	public String getRateOverrideDisplayMode()
	{
		return rateOverrideDisplayMode;
	}
		
	/**
	 * Sets the RateOverrideDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RateOverrideDisplayMode presentation only field.
	 * @see #getRateOverrideDisplayMode
	 */
	public void setRateOverrideDisplayMode(String value) {
		rateOverrideDisplayMode = value;
	}

	/**
	 * Returns the CoveragePlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CoveragePlanCode presentation only field.
	 * @see #setCoveragePlanCode
	 */
	public String getCoveragePlanCode()
	{
		return coveragePlanCode;
	}
		
	/**
	 * Sets the CoveragePlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CoveragePlanCode presentation only field.
	 * @see #getCoveragePlanCode
	 */
	public void setCoveragePlanCode(String value) {
		coveragePlanCode = value;
	}

	/**
	 * Returns the ProductCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductCode presentation only field.
	 * @see #setProductCode
	 */
	public String getProductCode()
	{
		return productCode;
	}
		
	/**
	 * Sets the ProductCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductCode presentation only field.
	 * @see #getProductCode
	 */
	public void setProductCode(String value) {
		productCode = value;
	}

	/**
	 * Returns the CommissionRateOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionRateOverride presentation only field.
	 * @see #setCommissionRateOverride
	 */
	public Double getCommissionRateOverride()
	{
		return commissionRateOverride;
	}
		
	/**
	 * Sets the CommissionRateOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionRateOverride presentation only field.
	 * @see #getCommissionRateOverride
	 */
	public void setCommissionRateOverride(Double value) {
		commissionRateOverride = value;
	}

	/**
	 * Returns the TableEntryOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TableEntryOverride presentation only field.
	 * @see #setTableEntryOverride
	 */
	public String getTableEntryOverride()
	{
		return tableEntryOverride;
	}
		
	/**
	 * Sets the TableEntryOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TableEntryOverride presentation only field.
	 * @see #getTableEntryOverride
	 */
	public void setTableEntryOverride(String value) {
		tableEntryOverride = value;
	}

	/**
	 * Returns the FlexCompSchemaDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FlexCompSchemaDisplayMode presentation only field.
	 * @see #setFlexCompSchemaDisplayMode
	 */
	public boolean getFlexCompSchemaDisplayMode()
	{
		return flexCompSchemaDisplayMode;
	}
		
	/**
	 * Sets the FlexCompSchemaDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FlexCompSchemaDisplayMode presentation only field.
	 * @see #getFlexCompSchemaDisplayMode
	 */
	public void setFlexCompSchemaDisplayMode(boolean value) {
		flexCompSchemaDisplayMode = value;
	}

	/**
	 * Returns the FlexCompDataTableErrorLabel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FlexCompDataTableErrorLabel presentation only field.
	 * @see #setFlexCompDataTableErrorLabel
	 */
	public String getFlexCompDataTableErrorLabel()
	{
		return flexCompDataTableErrorLabel;
	}
		
	/**
	 * Sets the FlexCompDataTableErrorLabel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FlexCompDataTableErrorLabel presentation only field.
	 * @see #getFlexCompDataTableErrorLabel
	 */
	public void setFlexCompDataTableErrorLabel(String value) {
		flexCompDataTableErrorLabel = value;
	}

	/**
	 * Returns the AvailableProductGroups presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AvailableProductGroups presentation only field.
	 * @see #setAvailableProductGroups
	 */
	public String getAvailableProductGroups()
	{
		return availableProductGroups;
	}
		
	/**
	 * Sets the AvailableProductGroups presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AvailableProductGroups presentation only field.
	 * @see #getAvailableProductGroups
	 */
	public void setAvailableProductGroups(String value) {
		availableProductGroups = value;
	}

	/**
	 * Returns the SchemaGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SchemaGroup presentation only field.
	 * @see #setSchemaGroup
	 */
	public String getSchemaGroup()
	{
		return schemaGroup;
	}
		
	/**
	 * Sets the SchemaGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SchemaGroup presentation only field.
	 * @see #getSchemaGroup
	 */
	public void setSchemaGroup(String value) {
		schemaGroup = value;
	}

	/**
	 * Returns the InfoMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InfoMsg presentation only field.
	 * @see #setInfoMsg
	 */
	public String getInfoMsg()
	{
		return infoMsg;
	}
		
	/**
	 * Sets the InfoMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InfoMsg presentation only field.
	 * @see #getInfoMsg
	 */
	public void setInfoMsg(String value) {
		infoMsg = value;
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
	 * Returns the CascadingChangeType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CascadingChangeType presentation only field.
	 * @see #setCascadingChangeType
	 */
	public String getCascadingChangeType()
	{
		return cascadingChangeType;
	}
		
	/**
	 * Sets the CascadingChangeType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CascadingChangeType presentation only field.
	 * @see #getCascadingChangeType
	 */
	public void setCascadingChangeType(String value) {
		cascadingChangeType = value;
	}

	/**
	 * Returns the CascadingEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CascadingEffDate presentation only field.
	 * @see #setCascadingEffDate
	 */
	public Date getCascadingEffDate()
	{
		return cascadingEffDate;
	}
		
	/**
	 * Sets the CascadingEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CascadingEffDate presentation only field.
	 * @see #getCascadingEffDate
	 */
	public void setCascadingEffDate(Date value) {
		cascadingEffDate = value;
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
	 * Returns the HierarchyLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HierarchyLevel presentation only field.
	 * @see #setHierarchyLevel
	 */
	public Long getHierarchyLevel()
	{
		return hierarchyLevel;
	}
		
	/**
	 * Sets the HierarchyLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HierarchyLevel presentation only field.
	 * @see #getHierarchyLevel
	 */
	public void setHierarchyLevel(Long value) {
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
	 * Returns the JSF UI component for the AgentCommissionTemplatesAcrData table.
	 * @return the JSF UI component for the AgentCommissionTemplatesAcrData table.
	 */
	public CustomHtmlDataTable getAgentCommissionTemplatesAcrDataTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AgentCommissionTemplatesAcrData"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgentCommissionTemplatesAcrDataColumnClasses()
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
	 * Selected rows for agentCommissionTemplatesAcrData table.
	 */
	private String agentCommissionTemplatesAcrDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentCommissionTemplatesAcrData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentCommissionTemplatesAcrDataSelectedRows
	 */
		public String getAgentCommissionTemplatesAcrDataSelectedRows() {
		return agentCommissionTemplatesAcrDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentCommissionTemplatesAcrDataClearSelectedRows(ActionEvent e) {
		//agentCommissionTemplatesAcrDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentCommissionTemplatesAcrData table. 
	 * @param value the new selected rows.
	 * @see #getAgentCommissionTemplatesAcrDataSelectedRows
	 */
	public void setAgentCommissionTemplatesAcrDataSelectedRows(String value) {
		agentCommissionTemplatesAcrDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentCommissionTemplatesAcrData.
	 * @return the selected object from table agentCommissionTemplatesAcrData.
	 */
	protected AgentCommissionTemplatesAcrData getAgentCommissionTemplatesAcrDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentCommissionTemplatesAcrDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentCommissionTemplatesAcrData) agentCommissionTemplatesAcrDataTableModel.get(Integer.parseInt(rowIndex));
	}

	private int agentCommissionTemplatesAcrDataDataScrollerPage = 1;
    
    public int getAgentCommissionTemplatesAcrDataDataScrollerPage() {
    	return agentCommissionTemplatesAcrDataDataScrollerPage;
    }
    
    public void setAgentCommissionTemplatesAcrDataDataScrollerPage(int page) {
    	this.agentCommissionTemplatesAcrDataDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agentCommissionTemplatesAcrDataDataClearSelectedPage() {
    	agentCommissionTemplatesAcrDataDataScrollerPage = 1;
    }
    
    /**
     *	Set the AgentCommissionTemplatesAcrDataDataScroller to the last page.
     */
    public void setAgentCommissionTemplatesAcrDataDataScrollerToLastPage()
    {
    	getAgentCommissionTemplatesAcrDataTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for agentCommissionTemplatesAcrData table.
	 */
	protected SortHelper agentCommissionTemplatesAcrDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentCommissionTemplatesAcrData table.
	 * @return the SortHelper object for the AgentCommissionTemplatesAcrData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentCommissionTemplatesAcrDataSorter() {
		return agentCommissionTemplatesAcrDataSorter;
	}
	
    /**
	 * Data model for agentCommissionTemplatesAcrData table.
	 */
	protected List agentCommissionTemplatesAcrDataTableModel = null;

    /**
	 * Returns the data model for the agentCommissionTemplatesAcrData table.
	 * @return the data model for the agentCommissionTemplatesAcrData table.
	 */
	public List getAgentCommissionTemplatesAcrDataTableModel()
	{	
		List valuesBO = getAgentCommissionTemplates().getAgentCommissionTemplatesAcrData();

		// Build a new list so sorting doesn't affect business object.
		agentCommissionTemplatesAcrDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentCommissionTemplatesAcrDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentCommissionTemplatesAcrDataSorter.sort(agentCommissionTemplatesAcrDataTableModel);

		return agentCommissionTemplatesAcrDataTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgentCommissionTemplatePlanTableOverrideDataColumnClasses()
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
	 * Selected rows for agentCommissionTemplatePlanTableOverrideData table.
	 */
	private String agentCommissionTemplatePlanTableOverrideDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentCommissionTemplatePlanTableOverrideData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentCommissionTemplatePlanTableOverrideDataSelectedRows
	 */
		public String getAgentCommissionTemplatePlanTableOverrideDataSelectedRows() {
		return agentCommissionTemplatePlanTableOverrideDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentCommissionTemplatePlanTableOverrideDataClearSelectedRows(ActionEvent e) {
		//agentCommissionTemplatePlanTableOverrideDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentCommissionTemplatePlanTableOverrideData table. 
	 * @param value the new selected rows.
	 * @see #getAgentCommissionTemplatePlanTableOverrideDataSelectedRows
	 */
	public void setAgentCommissionTemplatePlanTableOverrideDataSelectedRows(String value) {
		agentCommissionTemplatePlanTableOverrideDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentCommissionTemplatePlanTableOverrideData.
	 * @return the selected object from table agentCommissionTemplatePlanTableOverrideData.
	 */
	protected AgentCommissionTemplatePlanTableOverrideData getAgentCommissionTemplatePlanTableOverrideDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentCommissionTemplatePlanTableOverrideDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentCommissionTemplatePlanTableOverrideData) agentCommissionTemplatePlanTableOverrideDataTableModel.get(Integer.parseInt(rowIndex));
	}




	
	/**
	 * Sorter for agentCommissionTemplatePlanTableOverrideData table.
	 */
	protected SortHelper agentCommissionTemplatePlanTableOverrideDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentCommissionTemplatePlanTableOverrideData table.
	 * @return the SortHelper object for the AgentCommissionTemplatePlanTableOverrideData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentCommissionTemplatePlanTableOverrideDataSorter() {
		return agentCommissionTemplatePlanTableOverrideDataSorter;
	}
	
    /**
	 * Data model for agentCommissionTemplatePlanTableOverrideData table.
	 */
	protected List agentCommissionTemplatePlanTableOverrideDataTableModel = null;

    /**
	 * Returns the data model for the agentCommissionTemplatePlanTableOverrideData table.
	 * @return the data model for the agentCommissionTemplatePlanTableOverrideData table.
	 */
	public List getAgentCommissionTemplatePlanTableOverrideDataTableModel()
	{	
		List valuesBO = getAgentCommissionTemplate().getAgentCommissionTemplatePlanTableOverrideData();

		// Build a new list so sorting doesn't affect business object.
		agentCommissionTemplatePlanTableOverrideDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentCommissionTemplatePlanTableOverrideDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentCommissionTemplatePlanTableOverrideDataSorter.sort(agentCommissionTemplatePlanTableOverrideDataTableModel);

		return agentCommissionTemplatePlanTableOverrideDataTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the ProductGroupingSchemaData table.
	 * @return the JSF UI component for the ProductGroupingSchemaData table.
	 */
	public CustomHtmlDataTable getProductGroupingSchemaDataTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ProductGroupingSchemaData"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getProductGroupingSchemaDataColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for productGroupingSchemaData table.
	 */
	private String productGroupingSchemaDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProductGroupingSchemaData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProductGroupingSchemaDataSelectedRows
	 */
		public String getProductGroupingSchemaDataSelectedRows() {
		return productGroupingSchemaDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void productGroupingSchemaDataClearSelectedRows(ActionEvent e) {
		//productGroupingSchemaDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProductGroupingSchemaData table. 
	 * @param value the new selected rows.
	 * @see #getProductGroupingSchemaDataSelectedRows
	 */
	public void setProductGroupingSchemaDataSelectedRows(String value) {
		productGroupingSchemaDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table productGroupingSchemaData.
	 * @return the selected object from table productGroupingSchemaData.
	 */
	protected ProductGroupingSchemaData getProductGroupingSchemaDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProductGroupingSchemaDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProductGroupingSchemaData) productGroupingSchemaDataTableModel.get(Integer.parseInt(rowIndex));
	}

	private int productGroupingSchemaDataDataScrollerPage = 1;
    
    public int getProductGroupingSchemaDataDataScrollerPage() {
    	return productGroupingSchemaDataDataScrollerPage;
    }
    
    public void setProductGroupingSchemaDataDataScrollerPage(int page) {
    	this.productGroupingSchemaDataDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void productGroupingSchemaDataDataClearSelectedPage() {
    	productGroupingSchemaDataDataScrollerPage = 1;
    }
    
    /**
     *	Set the ProductGroupingSchemaDataDataScroller to the last page.
     */
    public void setProductGroupingSchemaDataDataScrollerToLastPage()
    {
    	getProductGroupingSchemaDataTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportProductGroupingSchemaDataData()
	{
		return "";
	}



	
	/**
	 * Sorter for productGroupingSchemaData table.
	 */
	protected SortHelper productGroupingSchemaDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProductGroupingSchemaData table.
	 * @return the SortHelper object for the ProductGroupingSchemaData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProductGroupingSchemaDataSorter() {
		return productGroupingSchemaDataSorter;
	}
	
    /**
	 * Data model for productGroupingSchemaData table.
	 */
	protected List productGroupingSchemaDataTableModel = null;

    /**
	 * Returns the data model for the productGroupingSchemaData table.
	 * @return the data model for the productGroupingSchemaData table.
	 */
	public List getProductGroupingSchemaDataTableModel()
	{	
		List valuesBO = getProductGroupingSchemaData();

		// Build a new list so sorting doesn't affect business object.
		productGroupingSchemaDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			productGroupingSchemaDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		productGroupingSchemaDataSorter.sort(productGroupingSchemaDataTableModel);

		return productGroupingSchemaDataTableModel;
	}
	

	
	/** Stores the dynamic columns. */
	protected List columns = new ArrayList();
	
    /**
	 * @return the dynamic columns for the FlexCompSchemaData table.
	 */
	public List getColumns() {
		return columns;
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getFlexCompSchemaDataColumnClasses()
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportFlexCompSchemaDataData()
	{
		return "";
	}



	
	/**
	 * Sorter for flexCompSchemaData table.
	 */
	protected SortHelper flexCompSchemaDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the FlexCompSchemaData table.
	 * @return the SortHelper object for the FlexCompSchemaData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getFlexCompSchemaDataSorter() {
		return flexCompSchemaDataSorter;
	}
	
    /**
	 * Data model for flexCompSchemaData table.
	 */
	protected List flexCompSchemaDataTableModel = null;

    /**
	 * Returns the data model for the flexCompSchemaData table.
	 * @return the data model for the flexCompSchemaData table.
	 */
	public List getFlexCompSchemaDataTableModel()
	{	
		List valuesBO = getFlexCompSchemaData();

		// Build a new list so sorting doesn't affect business object.
		flexCompSchemaDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			flexCompSchemaDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		flexCompSchemaDataSorter.sort(flexCompSchemaDataTableModel);

		return flexCompSchemaDataTableModel;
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
	 * Build list of choices for agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataContractTypeCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionTemplateAgentCommissionTemplateAgentCommissionDataContractTypeCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData(), "contractTypeCode", getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getContractTypeCode());
	}
	/**
	 * Build list of choices for agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataAdvancePlanCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionTemplateAgentCommissionTemplateAgentCommissionDataAdvancePlanCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AdvancePlanCode");
	}
	/**
	 * Build list of choices for agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataWaccIndicator.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionTemplateAgentCommissionTemplateAgentCommissionDataWaccIndicatorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "WaccIndicator");
	}
	/**
	 * Build list of choices for agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataReversionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionTemplateAgentCommissionTemplateAgentCommissionDataReversionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ReversionCode");
	}
	/**
	 * Build list of choices for agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataPositionTypeInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionTemplateAgentCommissionTemplateAgentCommissionDataPositionTypeIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData(), "positionTypeInd", getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getPositionTypeInd());
	}
	/**
	 * Build list of choices for productCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProductCode");
	}
	/**
	 * Build list of choices for availableProductGroups.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAvailableProductGroupsOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PRODUCT_GROUPING");
	}
	/**
	 * Build list of choices for schemaGroup.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSchemaGroupOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SCHEMA_GROUP");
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
	 * Build list of choices for cascadingChangeType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCascadingChangeTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "cascaderadiobutton");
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