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
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAgentPlan;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAllocationArea;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerAddService;

/**
 * Basic backing bean for the ProducerAdd event.
 */
@SuppressWarnings("unused")
public class ProducerAddBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerAdd";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "ADD";
	
	/** AgentPersonal Business Object. */
	protected AgentPersonal agentPersonal;
	
	/** AgentPersonalAgentPlan Business Object. */
	protected AgentPersonalAgentPlan agentPersonalAgentPlan;
	
	/** Presentation only field for property hasContracts. */
	protected boolean hasContracts;

	
	/** Presentation only field for property hiddenAmountPercentRadio. */
	protected String hiddenAmountPercentRadio;

	
	/** Presentation only field for property masterInd. */
	protected String masterInd;

	
	/** Presentation only field for property templateId. */
	protected String templateId;

	
	/** Presentation only field for property templateName. */
	protected String templateName;

	
	/** Presentation only field for property debtManagementExclusion. */
	protected boolean debtManagementExclusion;

	
	/** Presentation only field for property ssnVerifyInd. */
	protected boolean ssnVerifyInd;

	
	/** Presentation only field for property mprPodEligibility. */
	protected boolean mprPodEligibility;

	
	/** Presentation only field for property podExclusion. */
	protected boolean podExclusion;

	
	/** Presentation only field for property payInfoFlag. */
	protected String payInfoFlag;

	
	/** Presentation only field for property payNameCodeErr. */
	protected String payNameCodeErr;

	
	/** Presentation only field for property savedTaxId. */
	protected String savedTaxId;

	
	/** Presentation only field for property savedCompanyCode. */
	protected String savedCompanyCode;

	
	/** Presentation only field for property doNotMail. */
	protected boolean doNotMail;

	
	/** Presentation only field for property maximumAdvanceBalance. */
	protected Double maximumAdvanceBalance;

	
	/** Presentation only field for property maxPolAdvAmt. */
	protected Double maxPolAdvAmt;

	
	/** Presentation only field for property advanceInterestRateCode. */
	protected String advanceInterestRateCode;

	
	/** Presentation only field for property netCommissionInd. */
	protected boolean netCommissionInd;

	
	/** Presentation only field for property protectedCommissionLimit. */
	protected Double protectedCommissionLimit;

	
	/** Presentation only field for property holdCode. */
	protected String holdCode;

	
	/** Presentation only field for property employeeInd. */
	protected boolean employeeInd;

	
	/** Presentation only field for property agentIdentifyNum. */
	protected String agentIdentifyNum;

	
	/** Presentation only field for property entityId. */
	protected String entityId;

	
	/** Presentation only field for property paymentMethod. */
	protected String paymentMethod;

	
	/** Presentation only field for property eftIndOrg. */
	protected String eftIndOrg;

	
	/** Presentation only field for property statementMethod. */
	protected String statementMethod;

	
	/** Presentation only field for property frequencyCode. */
	protected String frequencyCode;

	
	/** Presentation only field for property accountNumberOrg. */
	protected String accountNumberOrg;

	
	/** Presentation only field for property transitRoutingNumber. */
	protected String transitRoutingNumber;

	
	/** Presentation only field for property eftstatus. */
	protected String eftstatus;

	
	/** Presentation only field for property isPaymentMethodEFT. */
	protected boolean isPaymentMethodEFT;

	
	/** Presentation only field for property submitAction. */
	protected String submitAction;

	
	/** Presentation only field for property commOptionOperation. */
	protected String commOptionOperation;

	
	/** Presentation only field for property commOptionsDisplayMode. */
	protected String commOptionsDisplayMode;

	
	/** Presentation only field for property planCode. */
	protected String planCode;

	
	/** Presentation only field for property commissionOptInd1. */
	protected boolean commissionOptInd1;

	
	/** Presentation only field for property commissionOptInd2. */
	protected boolean commissionOptInd2;

	
	/** Presentation only field for property commissionOptInd3. */
	protected boolean commissionOptInd3;

	
	/** Presentation only field for property commissionOptInd4. */
	protected boolean commissionOptInd4;

	
	/** Presentation only field for property commissionOptInd5. */
	protected boolean commissionOptInd5;

	
	/** Presentation only field for property commissionOptInd6. */
	protected boolean commissionOptInd6;

	
	/** Presentation only field for property isAdditionalEFTAllocationDialogVisible. */
	protected boolean isAdditionalEFTAllocationDialogVisible;

	
	/** Presentation only field for property isEFTRecordAddedUpdated. */
	protected boolean isEFTRecordAddedUpdated;

	
	/** Presentation only field for property isPaymentMethodCheck. */
	protected boolean isPaymentMethodCheck;

	
	/** Presentation only field for property eftOperation. */
	protected String eftOperation;

	
	/** Presentation only field for property priorityNumber. */
	protected String priorityNumber;

	
	/** Presentation only field for property paymentAccount. */
	protected String paymentAccount;

	
	/** Presentation only field for property amountPercentRadio. */
	protected String amountPercentRadio;

	
	/** Presentation only field for property allocationAmount. */
	protected Double allocationAmount;

	
	/** Presentation only field for property transRouteNumber. */
	protected String transRouteNumber;

	
	/** Presentation only field for property accountNumber. */
	protected String accountNumber;

	
	/** Presentation only field for property status. */
	protected String status;

	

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
		
		agentPersonal = (AgentPersonal)initObject(agentPersonal, AgentPersonal.class);
		agentPersonalAgentPlan = (AgentPersonalAgentPlan)initObject(agentPersonalAgentPlan, AgentPersonalAgentPlan.class);

		
		// Presentation only default values
		advanceInterestRateCode = SelectHelper.getDefaultValue(getUserContext(), "InterestRateCode");
		holdCode = SelectHelper.getDefaultValue(getUserContext(), "HoldCode");
		paymentMethod = SelectHelper.getDefaultValue(getUserContext(), "PaymentMethod");
		eftIndOrg = SelectHelper.getDefaultValue(getUserContext(), "EftInd");
		statementMethod = SelectHelper.getDefaultValue(getUserContext(), "StatementMethod");
		frequencyCode = SelectHelper.getDefaultValue(getUserContext(), "FrequencyCode");
		eftstatus = SelectHelper.getDefaultValue(getUserContext(), "EFT_STATUS");
		planCode = SelectHelper.getDefaultValue(getUserContext(), "PlanCode");
		paymentAccount = SelectHelper.getDefaultValue(getUserContext(), "EFT_ACCOUNT_TYPE");
		amountPercentRadio = SelectHelper.getDefaultValue(getUserContext(), "PayeeDefinitionCode");
		status = SelectHelper.getDefaultValue(getUserContext(), "EFT_STATUS");
		setInitialized(true);	
	}

	/**
	 * Gets the ProducerAddService business service.
	 * @return The service.
	 */
	public ProducerAddService getProducerAddService() {
		return (ProducerAddService)getService("producerAddService");
	}

	/**
	 * Returns the AgentPersonal business object.
	 * @return the AgentPersonal business object.
	 * @see #setAgentPersonal
	 */
	public AgentPersonal getAgentPersonal() {
		return agentPersonal;
	}
	
	/**
	 * Sets the AgentPersonal business object.
	 * @param agentPersonal the new value for the AgentPersonal business object.
	 * @see #getAgentPersonal
	 */
	public void setAgentPersonal(AgentPersonal agentPersonal) {
		this.agentPersonal = agentPersonal;
	}

	/**
	 * Returns the AgentPersonalAgentPlan business object.
	 * @return the AgentPersonalAgentPlan business object.
	 * @see #setAgentPersonalAgentPlan
	 */
	public AgentPersonalAgentPlan getAgentPersonalAgentPlan() {
		return agentPersonalAgentPlan;
	}
	
	/**
	 * Sets the AgentPersonalAgentPlan business object.
	 * @param agentPersonalAgentPlan the new value for the AgentPersonalAgentPlan business object.
	 * @see #getAgentPersonalAgentPlan
	 */
	public void setAgentPersonalAgentPlan(AgentPersonalAgentPlan agentPersonalAgentPlan) {
		this.agentPersonalAgentPlan = agentPersonalAgentPlan;
	}

	/**
	 * Returns the HasContracts presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HasContracts presentation only field.
	 * @see #setHasContracts
	 */
	public boolean getHasContracts()
	{
		return hasContracts;
	}
		
	/**
	 * Sets the HasContracts presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HasContracts presentation only field.
	 * @see #getHasContracts
	 */
	public void setHasContracts(boolean value) {
		hasContracts = value;
	}

	/**
	 * Returns the HiddenAmountPercentRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HiddenAmountPercentRadio presentation only field.
	 * @see #setHiddenAmountPercentRadio
	 */
	public String getHiddenAmountPercentRadio()
	{
		return hiddenAmountPercentRadio;
	}
		
	/**
	 * Sets the HiddenAmountPercentRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HiddenAmountPercentRadio presentation only field.
	 * @see #getHiddenAmountPercentRadio
	 */
	public void setHiddenAmountPercentRadio(String value) {
		hiddenAmountPercentRadio = value;
	}

	/**
	 * Returns the MasterInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MasterInd presentation only field.
	 * @see #setMasterInd
	 */
	public String getMasterInd()
	{
		return masterInd;
	}
		
	/**
	 * Sets the MasterInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MasterInd presentation only field.
	 * @see #getMasterInd
	 */
	public void setMasterInd(String value) {
		masterInd = value;
	}

	/**
	 * Returns the TemplateId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TemplateId presentation only field.
	 * @see #setTemplateId
	 */
	public String getTemplateId()
	{
		return templateId;
	}
		
	/**
	 * Sets the TemplateId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TemplateId presentation only field.
	 * @see #getTemplateId
	 */
	public void setTemplateId(String value) {
		templateId = value;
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
	 * Returns the DebtManagementExclusion presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DebtManagementExclusion presentation only field.
	 * @see #setDebtManagementExclusion
	 */
	public boolean getDebtManagementExclusion()
	{
		return debtManagementExclusion;
	}
		
	/**
	 * Sets the DebtManagementExclusion presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DebtManagementExclusion presentation only field.
	 * @see #getDebtManagementExclusion
	 */
	public void setDebtManagementExclusion(boolean value) {
		debtManagementExclusion = value;
	}

	/**
	 * Returns the SsnVerifyInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SsnVerifyInd presentation only field.
	 * @see #setSsnVerifyInd
	 */
	public boolean getSsnVerifyInd()
	{
		return ssnVerifyInd;
	}
		
	/**
	 * Sets the SsnVerifyInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SsnVerifyInd presentation only field.
	 * @see #getSsnVerifyInd
	 */
	public void setSsnVerifyInd(boolean value) {
		ssnVerifyInd = value;
	}

	/**
	 * Returns the MprPodEligibility presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MprPodEligibility presentation only field.
	 * @see #setMprPodEligibility
	 */
	public boolean getMprPodEligibility()
	{
		return mprPodEligibility;
	}
		
	/**
	 * Sets the MprPodEligibility presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MprPodEligibility presentation only field.
	 * @see #getMprPodEligibility
	 */
	public void setMprPodEligibility(boolean value) {
		mprPodEligibility = value;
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
	 * Returns the PayInfoFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayInfoFlag presentation only field.
	 * @see #setPayInfoFlag
	 */
	public String getPayInfoFlag()
	{
		return payInfoFlag;
	}
		
	/**
	 * Sets the PayInfoFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayInfoFlag presentation only field.
	 * @see #getPayInfoFlag
	 */
	public void setPayInfoFlag(String value) {
		payInfoFlag = value;
	}

	/**
	 * Returns the PayNameCodeErr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayNameCodeErr presentation only field.
	 * @see #setPayNameCodeErr
	 */
	public String getPayNameCodeErr()
	{
		return payNameCodeErr;
	}
		
	/**
	 * Sets the PayNameCodeErr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayNameCodeErr presentation only field.
	 * @see #getPayNameCodeErr
	 */
	public void setPayNameCodeErr(String value) {
		payNameCodeErr = value;
	}

	/**
	 * Returns the SavedTaxId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SavedTaxId presentation only field.
	 * @see #setSavedTaxId
	 */
	public String getSavedTaxId()
	{
		return savedTaxId;
	}
		
	/**
	 * Sets the SavedTaxId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SavedTaxId presentation only field.
	 * @see #getSavedTaxId
	 */
	public void setSavedTaxId(String value) {
		savedTaxId = value;
	}

	/**
	 * Returns the SavedCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SavedCompanyCode presentation only field.
	 * @see #setSavedCompanyCode
	 */
	public String getSavedCompanyCode()
	{
		return savedCompanyCode;
	}
		
	/**
	 * Sets the SavedCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SavedCompanyCode presentation only field.
	 * @see #getSavedCompanyCode
	 */
	public void setSavedCompanyCode(String value) {
		savedCompanyCode = value;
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
	 * Returns the MaximumAdvanceBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MaximumAdvanceBalance presentation only field.
	 * @see #setMaximumAdvanceBalance
	 */
	public Double getMaximumAdvanceBalance()
	{
		return maximumAdvanceBalance;
	}
		
	/**
	 * Sets the MaximumAdvanceBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MaximumAdvanceBalance presentation only field.
	 * @see #getMaximumAdvanceBalance
	 */
	public void setMaximumAdvanceBalance(Double value) {
		maximumAdvanceBalance = value;
	}

	/**
	 * Returns the MaxPolAdvAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MaxPolAdvAmt presentation only field.
	 * @see #setMaxPolAdvAmt
	 */
	public Double getMaxPolAdvAmt()
	{
		return maxPolAdvAmt;
	}
		
	/**
	 * Sets the MaxPolAdvAmt presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MaxPolAdvAmt presentation only field.
	 * @see #getMaxPolAdvAmt
	 */
	public void setMaxPolAdvAmt(Double value) {
		maxPolAdvAmt = value;
	}

	/**
	 * Returns the AdvanceInterestRateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvanceInterestRateCode presentation only field.
	 * @see #setAdvanceInterestRateCode
	 */
	public String getAdvanceInterestRateCode()
	{
		return advanceInterestRateCode;
	}
		
	/**
	 * Sets the AdvanceInterestRateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvanceInterestRateCode presentation only field.
	 * @see #getAdvanceInterestRateCode
	 */
	public void setAdvanceInterestRateCode(String value) {
		advanceInterestRateCode = value;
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
	 * Returns the ProtectedCommissionLimit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProtectedCommissionLimit presentation only field.
	 * @see #setProtectedCommissionLimit
	 */
	public Double getProtectedCommissionLimit()
	{
		return protectedCommissionLimit;
	}
		
	/**
	 * Sets the ProtectedCommissionLimit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProtectedCommissionLimit presentation only field.
	 * @see #getProtectedCommissionLimit
	 */
	public void setProtectedCommissionLimit(Double value) {
		protectedCommissionLimit = value;
	}

	/**
	 * Returns the HoldCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HoldCode presentation only field.
	 * @see #setHoldCode
	 */
	public String getHoldCode()
	{
		return holdCode;
	}
		
	/**
	 * Sets the HoldCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HoldCode presentation only field.
	 * @see #getHoldCode
	 */
	public void setHoldCode(String value) {
		holdCode = value;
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
	 * Returns the AgentIdentifyNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentIdentifyNum presentation only field.
	 * @see #setAgentIdentifyNum
	 */
	public String getAgentIdentifyNum()
	{
		return agentIdentifyNum;
	}
		
	/**
	 * Sets the AgentIdentifyNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentIdentifyNum presentation only field.
	 * @see #getAgentIdentifyNum
	 */
	public void setAgentIdentifyNum(String value) {
		agentIdentifyNum = value;
	}

	/**
	 * Returns the EntityId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EntityId presentation only field.
	 * @see #setEntityId
	 */
	public String getEntityId()
	{
		return entityId;
	}
		
	/**
	 * Sets the EntityId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EntityId presentation only field.
	 * @see #getEntityId
	 */
	public void setEntityId(String value) {
		entityId = value;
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
	 * Returns the EftIndOrg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EftIndOrg presentation only field.
	 * @see #setEftIndOrg
	 */
	public String getEftIndOrg()
	{
		return eftIndOrg;
	}
		
	/**
	 * Sets the EftIndOrg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EftIndOrg presentation only field.
	 * @see #getEftIndOrg
	 */
	public void setEftIndOrg(String value) {
		eftIndOrg = value;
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
	 * Returns the AccountNumberOrg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountNumberOrg presentation only field.
	 * @see #setAccountNumberOrg
	 */
	public String getAccountNumberOrg()
	{
		return accountNumberOrg;
	}
		
	/**
	 * Sets the AccountNumberOrg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountNumberOrg presentation only field.
	 * @see #getAccountNumberOrg
	 */
	public void setAccountNumberOrg(String value) {
		accountNumberOrg = value;
	}

	/**
	 * Returns the TransitRoutingNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransitRoutingNumber presentation only field.
	 * @see #setTransitRoutingNumber
	 */
	public String getTransitRoutingNumber()
	{
		return transitRoutingNumber;
	}
		
	/**
	 * Sets the TransitRoutingNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransitRoutingNumber presentation only field.
	 * @see #getTransitRoutingNumber
	 */
	public void setTransitRoutingNumber(String value) {
		transitRoutingNumber = value;
	}

	/**
	 * Returns the Eftstatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Eftstatus presentation only field.
	 * @see #setEftstatus
	 */
	public String getEftstatus()
	{
		return eftstatus;
	}
		
	/**
	 * Sets the Eftstatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Eftstatus presentation only field.
	 * @see #getEftstatus
	 */
	public void setEftstatus(String value) {
		eftstatus = value;
	}

	/**
	 * Returns the IsPaymentMethodEFT presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsPaymentMethodEFT presentation only field.
	 * @see #setIsPaymentMethodEFT
	 */
	public boolean getIsPaymentMethodEFT()
	{
		return isPaymentMethodEFT;
	}
		
	/**
	 * Sets the IsPaymentMethodEFT presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsPaymentMethodEFT presentation only field.
	 * @see #getIsPaymentMethodEFT
	 */
	public void setIsPaymentMethodEFT(boolean value) {
		isPaymentMethodEFT = value;
	}

	/**
	 * Returns the SubmitAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SubmitAction presentation only field.
	 * @see #setSubmitAction
	 */
	public String getSubmitAction()
	{
		return submitAction;
	}
		
	/**
	 * Sets the SubmitAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SubmitAction presentation only field.
	 * @see #getSubmitAction
	 */
	public void setSubmitAction(String value) {
		submitAction = value;
	}

	/**
	 * Returns the CommOptionOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommOptionOperation presentation only field.
	 * @see #setCommOptionOperation
	 */
	public String getCommOptionOperation()
	{
		return commOptionOperation;
	}
		
	/**
	 * Sets the CommOptionOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommOptionOperation presentation only field.
	 * @see #getCommOptionOperation
	 */
	public void setCommOptionOperation(String value) {
		commOptionOperation = value;
	}

	/**
	 * Returns the CommOptionsDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommOptionsDisplayMode presentation only field.
	 * @see #setCommOptionsDisplayMode
	 */
	public String getCommOptionsDisplayMode()
	{
		return commOptionsDisplayMode;
	}
		
	/**
	 * Sets the CommOptionsDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommOptionsDisplayMode presentation only field.
	 * @see #getCommOptionsDisplayMode
	 */
	public void setCommOptionsDisplayMode(String value) {
		commOptionsDisplayMode = value;
	}

	/**
	 * Returns the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanCode presentation only field.
	 * @see #setPlanCode
	 */
	public String getPlanCode()
	{
		return planCode;
	}
		
	/**
	 * Sets the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanCode presentation only field.
	 * @see #getPlanCode
	 */
	public void setPlanCode(String value) {
		planCode = value;
	}

	/**
	 * Returns the CommissionOptInd1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd1 presentation only field.
	 * @see #setCommissionOptInd1
	 */
	public boolean getCommissionOptInd1()
	{
		return commissionOptInd1;
	}
		
	/**
	 * Sets the CommissionOptInd1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd1 presentation only field.
	 * @see #getCommissionOptInd1
	 */
	public void setCommissionOptInd1(boolean value) {
		commissionOptInd1 = value;
	}

	/**
	 * Returns the CommissionOptInd2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd2 presentation only field.
	 * @see #setCommissionOptInd2
	 */
	public boolean getCommissionOptInd2()
	{
		return commissionOptInd2;
	}
		
	/**
	 * Sets the CommissionOptInd2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd2 presentation only field.
	 * @see #getCommissionOptInd2
	 */
	public void setCommissionOptInd2(boolean value) {
		commissionOptInd2 = value;
	}

	/**
	 * Returns the CommissionOptInd3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd3 presentation only field.
	 * @see #setCommissionOptInd3
	 */
	public boolean getCommissionOptInd3()
	{
		return commissionOptInd3;
	}
		
	/**
	 * Sets the CommissionOptInd3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd3 presentation only field.
	 * @see #getCommissionOptInd3
	 */
	public void setCommissionOptInd3(boolean value) {
		commissionOptInd3 = value;
	}

	/**
	 * Returns the CommissionOptInd4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd4 presentation only field.
	 * @see #setCommissionOptInd4
	 */
	public boolean getCommissionOptInd4()
	{
		return commissionOptInd4;
	}
		
	/**
	 * Sets the CommissionOptInd4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd4 presentation only field.
	 * @see #getCommissionOptInd4
	 */
	public void setCommissionOptInd4(boolean value) {
		commissionOptInd4 = value;
	}

	/**
	 * Returns the CommissionOptInd5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd5 presentation only field.
	 * @see #setCommissionOptInd5
	 */
	public boolean getCommissionOptInd5()
	{
		return commissionOptInd5;
	}
		
	/**
	 * Sets the CommissionOptInd5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd5 presentation only field.
	 * @see #getCommissionOptInd5
	 */
	public void setCommissionOptInd5(boolean value) {
		commissionOptInd5 = value;
	}

	/**
	 * Returns the CommissionOptInd6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd6 presentation only field.
	 * @see #setCommissionOptInd6
	 */
	public boolean getCommissionOptInd6()
	{
		return commissionOptInd6;
	}
		
	/**
	 * Sets the CommissionOptInd6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd6 presentation only field.
	 * @see #getCommissionOptInd6
	 */
	public void setCommissionOptInd6(boolean value) {
		commissionOptInd6 = value;
	}

	/**
	 * Returns the IsAdditionalEFTAllocationDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsAdditionalEFTAllocationDialogVisible presentation only field.
	 * @see #setIsAdditionalEFTAllocationDialogVisible
	 */
	public boolean getIsAdditionalEFTAllocationDialogVisible()
	{
		return isAdditionalEFTAllocationDialogVisible;
	}
		
	/**
	 * Sets the IsAdditionalEFTAllocationDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsAdditionalEFTAllocationDialogVisible presentation only field.
	 * @see #getIsAdditionalEFTAllocationDialogVisible
	 */
	public void setIsAdditionalEFTAllocationDialogVisible(boolean value) {
		isAdditionalEFTAllocationDialogVisible = value;
	}

	/**
	 * Returns the IsEFTRecordAddedUpdated presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsEFTRecordAddedUpdated presentation only field.
	 * @see #setIsEFTRecordAddedUpdated
	 */
	public boolean getIsEFTRecordAddedUpdated()
	{
		return isEFTRecordAddedUpdated;
	}
		
	/**
	 * Sets the IsEFTRecordAddedUpdated presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsEFTRecordAddedUpdated presentation only field.
	 * @see #getIsEFTRecordAddedUpdated
	 */
	public void setIsEFTRecordAddedUpdated(boolean value) {
		isEFTRecordAddedUpdated = value;
	}

	/**
	 * Returns the IsPaymentMethodCheck presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsPaymentMethodCheck presentation only field.
	 * @see #setIsPaymentMethodCheck
	 */
	public boolean getIsPaymentMethodCheck()
	{
		return isPaymentMethodCheck;
	}
		
	/**
	 * Sets the IsPaymentMethodCheck presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsPaymentMethodCheck presentation only field.
	 * @see #getIsPaymentMethodCheck
	 */
	public void setIsPaymentMethodCheck(boolean value) {
		isPaymentMethodCheck = value;
	}

	/**
	 * Returns the EftOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EftOperation presentation only field.
	 * @see #setEftOperation
	 */
	public String getEftOperation()
	{
		return eftOperation;
	}
		
	/**
	 * Sets the EftOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EftOperation presentation only field.
	 * @see #getEftOperation
	 */
	public void setEftOperation(String value) {
		eftOperation = value;
	}

	/**
	 * Returns the PriorityNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PriorityNumber presentation only field.
	 * @see #setPriorityNumber
	 */
	public String getPriorityNumber()
	{
		return priorityNumber;
	}
		
	/**
	 * Sets the PriorityNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PriorityNumber presentation only field.
	 * @see #getPriorityNumber
	 */
	public void setPriorityNumber(String value) {
		priorityNumber = value;
	}

	/**
	 * Returns the PaymentAccount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PaymentAccount presentation only field.
	 * @see #setPaymentAccount
	 */
	public String getPaymentAccount()
	{
		return paymentAccount;
	}
		
	/**
	 * Sets the PaymentAccount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PaymentAccount presentation only field.
	 * @see #getPaymentAccount
	 */
	public void setPaymentAccount(String value) {
		paymentAccount = value;
	}

	/**
	 * Returns the AmountPercentRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AmountPercentRadio presentation only field.
	 * @see #setAmountPercentRadio
	 */
	public String getAmountPercentRadio()
	{
		return amountPercentRadio;
	}
		
	/**
	 * Sets the AmountPercentRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AmountPercentRadio presentation only field.
	 * @see #getAmountPercentRadio
	 */
	public void setAmountPercentRadio(String value) {
		amountPercentRadio = value;
	}

	/**
	 * Returns the AllocationAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AllocationAmount presentation only field.
	 * @see #setAllocationAmount
	 */
	public Double getAllocationAmount()
	{
		return allocationAmount;
	}
		
	/**
	 * Sets the AllocationAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AllocationAmount presentation only field.
	 * @see #getAllocationAmount
	 */
	public void setAllocationAmount(Double value) {
		allocationAmount = value;
	}

	/**
	 * Returns the TransRouteNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransRouteNumber presentation only field.
	 * @see #setTransRouteNumber
	 */
	public String getTransRouteNumber()
	{
		return transRouteNumber;
	}
		
	/**
	 * Sets the TransRouteNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransRouteNumber presentation only field.
	 * @see #getTransRouteNumber
	 */
	public void setTransRouteNumber(String value) {
		transRouteNumber = value;
	}

	/**
	 * Returns the AccountNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountNumber presentation only field.
	 * @see #setAccountNumber
	 */
	public String getAccountNumber()
	{
		return accountNumber;
	}
		
	/**
	 * Sets the AccountNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountNumber presentation only field.
	 * @see #getAccountNumber
	 */
	public void setAccountNumber(String value) {
		accountNumber = value;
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
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgentPersonalAgentPlanColumnClasses()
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
	 * Selected rows for agentPersonalAgentPlan table.
	 */
	private String agentPersonalAgentPlanSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentPersonalAgentPlan table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentPersonalAgentPlanSelectedRows
	 */
		public String getAgentPersonalAgentPlanSelectedRows() {
		return agentPersonalAgentPlanSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentPersonalAgentPlanClearSelectedRows(ActionEvent e) {
		//agentPersonalAgentPlanSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentPersonalAgentPlan table. 
	 * @param value the new selected rows.
	 * @see #getAgentPersonalAgentPlanSelectedRows
	 */
	public void setAgentPersonalAgentPlanSelectedRows(String value) {
		agentPersonalAgentPlanSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentPersonalAgentPlan.
	 * @return the selected object from table agentPersonalAgentPlan.
	 */
	protected AgentPersonalAgentPlan getAgentPersonalAgentPlanSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentPersonalAgentPlanSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentPersonalAgentPlan) agentPersonalAgentPlanTableModel.get(Integer.parseInt(rowIndex));
	}


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAgentPersonalAgentPlanData()
	{
		return "";
	}



	
	/**
	 * Sorter for agentPersonalAgentPlan table.
	 */
	protected SortHelper agentPersonalAgentPlanSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentPersonalAgentPlan table.
	 * @return the SortHelper object for the AgentPersonalAgentPlan table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentPersonalAgentPlanSorter() {
		return agentPersonalAgentPlanSorter;
	}
	
    /**
	 * Data model for agentPersonalAgentPlan table.
	 */
	protected List agentPersonalAgentPlanTableModel = null;

    /**
	 * Returns the data model for the agentPersonalAgentPlan table.
	 * @return the data model for the agentPersonalAgentPlan table.
	 */
	public List getAgentPersonalAgentPlanTableModel()
	{	
		List valuesBO = getAgentPersonal().getAgentPersonalAgentPlan();

		// Build a new list so sorting doesn't affect business object.
		agentPersonalAgentPlanTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentPersonalAgentPlanTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentPersonalAgentPlanSorter.sort(agentPersonalAgentPlanTableModel);

		return agentPersonalAgentPlanTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the AgentPersonalAllocationArea table.
	 * @return the JSF UI component for the AgentPersonalAllocationArea table.
	 */
	public CustomHtmlDataTable getAgentPersonalAllocationAreaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AgentPersonalAllocationArea"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgentPersonalAllocationAreaColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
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
	 * Selected rows for agentPersonalAllocationArea table.
	 */
	private String agentPersonalAllocationAreaSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentPersonalAllocationArea table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentPersonalAllocationAreaSelectedRows
	 */
		public String getAgentPersonalAllocationAreaSelectedRows() {
		return agentPersonalAllocationAreaSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentPersonalAllocationAreaClearSelectedRows(ActionEvent e) {
		//agentPersonalAllocationAreaSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentPersonalAllocationArea table. 
	 * @param value the new selected rows.
	 * @see #getAgentPersonalAllocationAreaSelectedRows
	 */
	public void setAgentPersonalAllocationAreaSelectedRows(String value) {
		agentPersonalAllocationAreaSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentPersonalAllocationArea.
	 * @return the selected object from table agentPersonalAllocationArea.
	 */
	protected AgentPersonalAllocationArea getAgentPersonalAllocationAreaSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentPersonalAllocationAreaSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentPersonalAllocationArea) agentPersonalAllocationAreaTableModel.get(Integer.parseInt(rowIndex));
	}

	private int agentPersonalAllocationAreaDataScrollerPage = 1;
    
    public int getAgentPersonalAllocationAreaDataScrollerPage() {
    	return agentPersonalAllocationAreaDataScrollerPage;
    }
    
    public void setAgentPersonalAllocationAreaDataScrollerPage(int page) {
    	this.agentPersonalAllocationAreaDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agentPersonalAllocationAreaDataClearSelectedPage() {
    	agentPersonalAllocationAreaDataScrollerPage = 1;
    }
    
    /**
     *	Set the AgentPersonalAllocationAreaDataScroller to the last page.
     */
    public void setAgentPersonalAllocationAreaDataScrollerToLastPage()
    {
    	getAgentPersonalAllocationAreaTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for agentPersonalAllocationArea table.
	 */
	protected SortHelper agentPersonalAllocationAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentPersonalAllocationArea table.
	 * @return the SortHelper object for the AgentPersonalAllocationArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentPersonalAllocationAreaSorter() {
		return agentPersonalAllocationAreaSorter;
	}
	
    /**
	 * Data model for agentPersonalAllocationArea table.
	 */
	protected List agentPersonalAllocationAreaTableModel = null;

    /**
	 * Returns the data model for the agentPersonalAllocationArea table.
	 * @return the data model for the agentPersonalAllocationArea table.
	 */
	public List getAgentPersonalAllocationAreaTableModel()
	{	
		List valuesBO = getAgentPersonal().getAgentPersonalAllocationArea();

		// Build a new list so sorting doesn't affect business object.
		agentPersonalAllocationAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentPersonalAllocationAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentPersonalAllocationAreaSorter.sort(agentPersonalAllocationAreaTableModel);

		return agentPersonalAllocationAreaTableModel;
	}
	

	/**
	 * Build list of choices for agentPersonalSexCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalSexCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "sexCode", getAgentPersonal().getSexCode());
	}
	/**
	 * Build list of choices for agentPersonalMprPayNameCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalMprPayNameCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "mprPayNameCode", getAgentPersonal().getMprPayNameCode());
	}
	/**
	 * Build list of choices for agentPersonalAgentType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "agentType", getAgentPersonal().getAgentType());
	}
	/**
	 * Build list of choices for agentPersonalDebtMgmtGroupNum.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalDebtMgmtGroupNumOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "debtMgmtGroupNum", getAgentPersonal().getDebtMgmtGroupNum());
	}
	/**
	 * Build list of choices for agentPersonalLangPref.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalLangPrefOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "langPref", getAgentPersonal().getLangPref());
	}
	/**
	 * Build list of choices for agentPersonalRegionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalRegionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "regionCode", getAgentPersonal().getRegionCode());
	}
	/**
	 * Build list of choices for agentPersonalStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "stateCode", getAgentPersonal().getStateCode());
	}
	/**
	 * Build list of choices for agentPersonalCountryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalCountryCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "countryCode", getAgentPersonal().getCountryCode());
	}
	/**
	 * Build list of choices for agentPersonalAdvanceInterestRateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAdvanceInterestRateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "InterestRateCode");
	}
	/**
	 * Build list of choices for agentPersonalHoldCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalHoldCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "HoldCode");
	}
	/**
	 * Build list of choices for agentPersonalStatementInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalStatementIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "statementInd", getAgentPersonal().getStatementInd());
	}
	/**
	 * Build list of choices for agentPersonalOriginalCompCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalOriginalCompCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "originalCompCode", getAgentPersonal().getOriginalCompCode());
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
	 * Build list of choices for eftIndOrg.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEftIndOrgOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "EftInd");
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
	 * Build list of choices for eftstatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEftstatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "EFT_STATUS");
	}
	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd1.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd1Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd1");
	}
	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd2.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd2Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd2");
	}
	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd3.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd3Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd3");
	}
	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd4.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd4Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd4");
	}
	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd5.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd5Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd5");
	}
	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd6.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd6Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd6");
	}
	/**
	 * Build list of choices for agentPersonalAgentPlanPlanCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPlanPlanCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PlanCode");
	}
	/**
	 * Build list of choices for paymentAccount.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPaymentAccountOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "EFT_ACCOUNT_TYPE");
	}
	/**
	 * Build list of choices for amountPercentRadio.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAmountPercentRadioOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PayeeDefinitionCode");
	}
	/**
	 * Build list of choices for status.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "EFT_STATUS");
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