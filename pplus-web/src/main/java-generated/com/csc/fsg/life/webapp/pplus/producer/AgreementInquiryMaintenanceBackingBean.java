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
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionPlanTableOverrideData;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.AddrModel;
import com.csc.fsg.life.pplus.producer.bo.CommissionHierarchyIndex;
import com.csc.fsg.life.pplus.arch.bo.ProductGroupingSchemaData;
import com.csc.fsg.life.pplus.arch.bo.FlexCompSchemaData;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupModel;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupPolicyModel;



// business services
import com.csc.fsg.life.pplus.arch.service.AgreementInquiryMaintenanceService;

/**
 * Basic backing bean for the AgreementInquiryMaintenance event.
 */
@SuppressWarnings("unused")
public class AgreementInquiryMaintenanceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "AgreementInquiryMaintenance";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** AgentCommission Business Object. */
	protected AgentCommission agentCommission;
	
	/** IdChange Business Object. */
	protected IdChange idChange;
	
	/** CommissionHierarchyIndex Business Object. */
	protected CommissionHierarchyIndex commissionHierarchyIndex;
	
	/** List supporting table for object AcrHindexModel. */
	protected List acrHindexModel = new ArrayList();

	/** List supporting table for object ObaRules. */
	protected List obaRules = new ArrayList();

	/** List supporting table for object Ob2Rules. */
	protected List ob2Rules = new ArrayList();

	/** List supporting table for object ObcRules. */
	protected List obcRules = new ArrayList();

	/** List supporting table for object Ob3Rules. */
	protected List ob3Rules = new ArrayList();

	/** List supporting table for object Ob4Rules. */
	protected List ob4Rules = new ArrayList();

	/** List supporting table for object Ob5Rules. */
	protected List ob5Rules = new ArrayList();

	/** List supporting table for object ObeRules. */
	protected List obeRules = new ArrayList();

	/** List supporting table for object ObvRules. */
	protected List obvRules = new ArrayList();

	/** List supporting table for object ObxRules. */
	protected List obxRules = new ArrayList();

	/** List supporting table for object Oc2Rules. */
	protected List oc2Rules = new ArrayList();

	/** List supporting table for object RateOverrides. */
	protected List rateOverrides = new ArrayList();

	/** List supporting table for object ProductGroupingSchemaData. */
	protected List productGroupingSchemaData = new ArrayList();

	/** List supporting table for object FlexCompSchemaData. */
	protected List flexCompSchemaData = new ArrayList();

	/** List supporting table for object AdvisorBillingAbility. */
	protected List advisorBillingAbility = new ArrayList();

	/** List supporting table for object RiaBillingGroupModel. */
	protected List riaBillingGroupModel = new ArrayList();

	/** List supporting table for object RiaBillingGroupPolicyModel. */
	protected List riaBillingGroupPolicyModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property supAgtInd. */
	protected String supAgtInd;

	
	/** Presentation only field for property printEntireHierarchyBtnMode. */
	protected String printEntireHierarchyBtnMode;

	
	/** Presentation only field for property displayHierarchyBtnMode. */
	protected String displayHierarchyBtnMode;

	
	/** Presentation only field for property flexOperation. */
	protected String flexOperation;

	
	/** Presentation only field for property attachFlexCompSchemaData. */
	protected String attachFlexCompSchemaData;

	
	/** Presentation only field for property flexCompSchemaDataRowCount. */
	protected String flexCompSchemaDataRowCount;

	
	/** Presentation only field for property currentPage. */
	protected String currentPage;

	
	/** Presentation only field for property billingPageOperation. */
	protected String billingPageOperation;

	
	/** Presentation only field for property displayAgreement. */
	protected String displayAgreement;

	
	/** Presentation only field for property replacementInd. */
	protected boolean replacementInd;

	
	/** Presentation only field for property noSuperiorAgent. */
	protected boolean noSuperiorAgent;

	
	/** Presentation only field for property moreIndicator. */
	protected String moreIndicator;

	
	/** Presentation only field for property previousIndicator. */
	protected String previousIndicator;

	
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

	
	/** Presentation only field for property payAtAcrLevel. */
	protected boolean payAtAcrLevel;

	
	/** Presentation only field for property houseAccount. */
	protected boolean houseAccount;

	
	/** Presentation only field for property ficaInd. */
	protected boolean ficaInd;

	
	/** Presentation only field for property statusMessage. */
	protected String statusMessage;

	
	/** Presentation only field for property idChangeDisplay. */
	protected boolean idChangeDisplay;

	
	/** Presentation only field for property changeType. */
	protected String changeType;

	
	/** Presentation only field for property hierarchyIndexDisplayMode. */
	protected String hierarchyIndexDisplayMode;

	
	/** Presentation only field for property hierarcyDate. */
	protected Date hierarcyDate;

	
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

	
	/** Presentation only field for property isRulesLookupInputDialogVisible. */
	protected boolean isRulesLookupInputDialogVisible;

	
	/** Presentation only field for property isRulesLookupPageVisible. */
	protected boolean isRulesLookupPageVisible;

	
	/** Presentation only field for property rulesLookupEffDate. */
	protected Date rulesLookupEffDate;

	
	/** Presentation only field for property rulesLookupProductCode. */
	protected String rulesLookupProductCode;

	
	/** Presentation only field for property rulesLookupPlanCode. */
	protected String rulesLookupPlanCode;

	
	/** Presentation only field for property rulesLookupIssueState. */
	protected String rulesLookupIssueState;

	
	/** Presentation only field for property rulesLookupCommOption. */
	protected String rulesLookupCommOption;

	
	/** Presentation only field for property rulesLookupRole. */
	protected String rulesLookupRole;

	
	/** Presentation only field for property ob2RulesMessage. */
	protected String ob2RulesMessage;

	
	/** Presentation only field for property ob3RulesMessage. */
	protected String ob3RulesMessage;

	
	/** Presentation only field for property ob4RulesMessage. */
	protected String ob4RulesMessage;

	
	/** Presentation only field for property flexCompSchemaDisplayMode. */
	protected boolean flexCompSchemaDisplayMode;

	
	/** Presentation only field for property flexCompDataTableErrorLabel. */
	protected String flexCompDataTableErrorLabel;

	
	/** Presentation only field for property availableProductGroups. */
	protected String availableProductGroups;

	
	/** Presentation only field for property schemaGroup. */
	protected String schemaGroup;

	
	/** Presentation only field for property advisorBillingAbilityDialogVisible. */
	protected boolean advisorBillingAbilityDialogVisible;

	
	/** Presentation only field for property totalRecordCount. */
	protected Long totalRecordCount;

	
	/** Presentation only field for property totalRecordCountAvailableForSelection. */
	protected Long totalRecordCountAvailableForSelection;

	
	/** Presentation only field for property selectedRecordCount. */
	protected Long selectedRecordCount;

	
	/** Presentation only field for property selectAll. */
	protected boolean selectAll;

	
	/** Presentation only field for property groupName. */
	protected String groupName;

	
	/** Presentation only field for property billingFrequency. */
	protected String billingFrequency;

	
	/** Presentation only field for property riaBillingGroupPolicyDialogVisible. */
	protected boolean riaBillingGroupPolicyDialogVisible;

	
	/** Presentation only field for property selectedPolicyIndex. */
	protected String selectedPolicyIndex;

	
	/** Presentation only field for property policyExistInGroup. */
	protected String policyExistInGroup;

	
	/** Presentation only field for property policyChecked. */
	protected String policyChecked;

	
	/** Presentation only field for property selectAllInd. */
	protected String selectAllInd;

	
	/** Presentation only field for property totalPolicyRecordCount. */
	protected Long totalPolicyRecordCount;

	
	/** Presentation only field for property selectedPolicyRecordCount. */
	protected Long selectedPolicyRecordCount;

	
	/** Presentation only field for property currentGroupName. */
	protected String currentGroupName;

	
	/** Presentation only field for property currentBillingFrequency. */
	protected String currentBillingFrequency;

	
	/** Presentation only field for property searchType. */
	protected String searchType;

	
	/** Presentation only field for property policyNumber. */
	protected String policyNumber;

	
	/** Presentation only field for property selectAllPolicy. */
	protected boolean selectAllPolicy;

	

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
		
		agentCommission = (AgentCommission)initObject(agentCommission, AgentCommission.class);
		idChange = (IdChange)initObject(idChange, IdChange.class);
		commissionHierarchyIndex = (CommissionHierarchyIndex)initObject(commissionHierarchyIndex, CommissionHierarchyIndex.class);

		
		// Presentation only default values
		displayAgreement = SelectHelper.getDefaultValue(getUserContext(), "DisplayAgreement");
		productCode = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		rulesLookupProductCode = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		rulesLookupIssueState = SelectHelper.getDefaultValue(getUserContext(), "STATE_CODE");
		rulesLookupCommOption = SelectHelper.getDefaultValue(getUserContext(), "CommOptionCode");
		rulesLookupRole = SelectHelper.getDefaultValue(getUserContext(), "RoleCode");
		availableProductGroups = SelectHelper.getDefaultValue(getUserContext(), "PRODUCT_GROUPING");
		schemaGroup = SelectHelper.getDefaultValue(getUserContext(), "SCHEMA_GROUP");
		billingFrequency = SelectHelper.getDefaultValue(getUserContext(), "RIABillingFrequency");
		searchType = SelectHelper.getDefaultValue(getUserContext(), "ProducerCredentialsSearchOption");
		setInitialized(true);	
	}

	/**
	 * Gets the AgreementInquiryMaintenanceService business service.
	 * @return The service.
	 */
	public AgreementInquiryMaintenanceService getAgreementInquiryMaintenanceService() {
		return (AgreementInquiryMaintenanceService)getService("agreementInquiryMaintenanceService");
	}

	/**
	 * Returns the AgentCommission business object.
	 * @return the AgentCommission business object.
	 * @see #setAgentCommission
	 */
	public AgentCommission getAgentCommission() {
		return agentCommission;
	}
	
	/**
	 * Sets the AgentCommission business object.
	 * @param agentCommission the new value for the AgentCommission business object.
	 * @see #getAgentCommission
	 */
	public void setAgentCommission(AgentCommission agentCommission) {
		this.agentCommission = agentCommission;
	}

	/**
	 * Returns the IdChange business object.
	 * @return the IdChange business object.
	 * @see #setIdChange
	 */
	public IdChange getIdChange() {
		return idChange;
	}
	
	/**
	 * Sets the IdChange business object.
	 * @param idChange the new value for the IdChange business object.
	 * @see #getIdChange
	 */
	public void setIdChange(IdChange idChange) {
		this.idChange = idChange;
	}

	/**
	 * Returns the CommissionHierarchyIndex business object.
	 * @return the CommissionHierarchyIndex business object.
	 * @see #setCommissionHierarchyIndex
	 */
	public CommissionHierarchyIndex getCommissionHierarchyIndex() {
		return commissionHierarchyIndex;
	}
	
	/**
	 * Sets the CommissionHierarchyIndex business object.
	 * @param commissionHierarchyIndex the new value for the CommissionHierarchyIndex business object.
	 * @see #getCommissionHierarchyIndex
	 */
	public void setCommissionHierarchyIndex(CommissionHierarchyIndex commissionHierarchyIndex) {
		this.commissionHierarchyIndex = commissionHierarchyIndex;
	}

	/**
	 * Returns the list of AcrHindexModel objects. 
	 * @return the list of AcrHindexModel objects. 
	 */
	public List getAcrHindexModel() {
		return acrHindexModel;
	}

	/**
	 * Returns the list of ObaRules objects. 
	 * @return the list of ObaRules objects. 
	 */
	public List getObaRules() {
		return obaRules;
	}

	/**
	 * Returns the list of Ob2Rules objects. 
	 * @return the list of Ob2Rules objects. 
	 */
	public List getOb2Rules() {
		return ob2Rules;
	}

	/**
	 * Returns the list of ObcRules objects. 
	 * @return the list of ObcRules objects. 
	 */
	public List getObcRules() {
		return obcRules;
	}

	/**
	 * Returns the list of Ob3Rules objects. 
	 * @return the list of Ob3Rules objects. 
	 */
	public List getOb3Rules() {
		return ob3Rules;
	}

	/**
	 * Returns the list of Ob4Rules objects. 
	 * @return the list of Ob4Rules objects. 
	 */
	public List getOb4Rules() {
		return ob4Rules;
	}

	/**
	 * Returns the list of Ob5Rules objects. 
	 * @return the list of Ob5Rules objects. 
	 */
	public List getOb5Rules() {
		return ob5Rules;
	}

	/**
	 * Returns the list of ObeRules objects. 
	 * @return the list of ObeRules objects. 
	 */
	public List getObeRules() {
		return obeRules;
	}

	/**
	 * Returns the list of ObvRules objects. 
	 * @return the list of ObvRules objects. 
	 */
	public List getObvRules() {
		return obvRules;
	}

	/**
	 * Returns the list of ObxRules objects. 
	 * @return the list of ObxRules objects. 
	 */
	public List getObxRules() {
		return obxRules;
	}

	/**
	 * Returns the list of Oc2Rules objects. 
	 * @return the list of Oc2Rules objects. 
	 */
	public List getOc2Rules() {
		return oc2Rules;
	}

	/**
	 * Returns the list of RateOverrides objects. 
	 * @return the list of RateOverrides objects. 
	 */
	public List getRateOverrides() {
		return rateOverrides;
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
	 * Returns the list of AdvisorBillingAbility objects. 
	 * @return the list of AdvisorBillingAbility objects. 
	 */
	public List getAdvisorBillingAbility() {
		return advisorBillingAbility;
	}

	/**
	 * Returns the list of RiaBillingGroupModel objects. 
	 * @return the list of RiaBillingGroupModel objects. 
	 */
	public List getRiaBillingGroupModel() {
		return riaBillingGroupModel;
	}

	/**
	 * Returns the list of RiaBillingGroupPolicyModel objects. 
	 * @return the list of RiaBillingGroupPolicyModel objects. 
	 */
	public List getRiaBillingGroupPolicyModel() {
		return riaBillingGroupPolicyModel;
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
	 * Returns the SupAgtInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SupAgtInd presentation only field.
	 * @see #setSupAgtInd
	 */
	public String getSupAgtInd()
	{
		return supAgtInd;
	}
		
	/**
	 * Sets the SupAgtInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SupAgtInd presentation only field.
	 * @see #getSupAgtInd
	 */
	public void setSupAgtInd(String value) {
		supAgtInd = value;
	}

	/**
	 * Returns the PrintEntireHierarchyBtnMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PrintEntireHierarchyBtnMode presentation only field.
	 * @see #setPrintEntireHierarchyBtnMode
	 */
	public String getPrintEntireHierarchyBtnMode()
	{
		return printEntireHierarchyBtnMode;
	}
		
	/**
	 * Sets the PrintEntireHierarchyBtnMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PrintEntireHierarchyBtnMode presentation only field.
	 * @see #getPrintEntireHierarchyBtnMode
	 */
	public void setPrintEntireHierarchyBtnMode(String value) {
		printEntireHierarchyBtnMode = value;
	}

	/**
	 * Returns the DisplayHierarchyBtnMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisplayHierarchyBtnMode presentation only field.
	 * @see #setDisplayHierarchyBtnMode
	 */
	public String getDisplayHierarchyBtnMode()
	{
		return displayHierarchyBtnMode;
	}
		
	/**
	 * Sets the DisplayHierarchyBtnMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisplayHierarchyBtnMode presentation only field.
	 * @see #getDisplayHierarchyBtnMode
	 */
	public void setDisplayHierarchyBtnMode(String value) {
		displayHierarchyBtnMode = value;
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
	 * Returns the BillingPageOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BillingPageOperation presentation only field.
	 * @see #setBillingPageOperation
	 */
	public String getBillingPageOperation()
	{
		return billingPageOperation;
	}
		
	/**
	 * Sets the BillingPageOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BillingPageOperation presentation only field.
	 * @see #getBillingPageOperation
	 */
	public void setBillingPageOperation(String value) {
		billingPageOperation = value;
	}

	/**
	 * Returns the DisplayAgreement presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisplayAgreement presentation only field.
	 * @see #setDisplayAgreement
	 */
	public String getDisplayAgreement()
	{
		return displayAgreement;
	}
		
	/**
	 * Sets the DisplayAgreement presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisplayAgreement presentation only field.
	 * @see #getDisplayAgreement
	 */
	public void setDisplayAgreement(String value) {
		displayAgreement = value;
	}

	/**
	 * Returns the ReplacementInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplacementInd presentation only field.
	 * @see #setReplacementInd
	 */
	public boolean getReplacementInd()
	{
		return replacementInd;
	}
		
	/**
	 * Sets the ReplacementInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplacementInd presentation only field.
	 * @see #getReplacementInd
	 */
	public void setReplacementInd(boolean value) {
		replacementInd = value;
	}

	/**
	 * Returns the NoSuperiorAgent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NoSuperiorAgent presentation only field.
	 * @see #setNoSuperiorAgent
	 */
	public boolean getNoSuperiorAgent()
	{
		return noSuperiorAgent;
	}
		
	/**
	 * Sets the NoSuperiorAgent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NoSuperiorAgent presentation only field.
	 * @see #getNoSuperiorAgent
	 */
	public void setNoSuperiorAgent(boolean value) {
		noSuperiorAgent = value;
	}

	/**
	 * Returns the MoreIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MoreIndicator presentation only field.
	 * @see #setMoreIndicator
	 */
	public String getMoreIndicator()
	{
		return moreIndicator;
	}
		
	/**
	 * Sets the MoreIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MoreIndicator presentation only field.
	 * @see #getMoreIndicator
	 */
	public void setMoreIndicator(String value) {
		moreIndicator = value;
	}

	/**
	 * Returns the PreviousIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PreviousIndicator presentation only field.
	 * @see #setPreviousIndicator
	 */
	public String getPreviousIndicator()
	{
		return previousIndicator;
	}
		
	/**
	 * Sets the PreviousIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PreviousIndicator presentation only field.
	 * @see #getPreviousIndicator
	 */
	public void setPreviousIndicator(String value) {
		previousIndicator = value;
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
	 * Returns the PayAtAcrLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayAtAcrLevel presentation only field.
	 * @see #setPayAtAcrLevel
	 */
	public boolean getPayAtAcrLevel()
	{
		return payAtAcrLevel;
	}
		
	/**
	 * Sets the PayAtAcrLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayAtAcrLevel presentation only field.
	 * @see #getPayAtAcrLevel
	 */
	public void setPayAtAcrLevel(boolean value) {
		payAtAcrLevel = value;
	}

	/**
	 * Returns the HouseAccount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HouseAccount presentation only field.
	 * @see #setHouseAccount
	 */
	public boolean getHouseAccount()
	{
		return houseAccount;
	}
		
	/**
	 * Sets the HouseAccount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HouseAccount presentation only field.
	 * @see #getHouseAccount
	 */
	public void setHouseAccount(boolean value) {
		houseAccount = value;
	}

	/**
	 * Returns the FicaInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FicaInd presentation only field.
	 * @see #setFicaInd
	 */
	public boolean getFicaInd()
	{
		return ficaInd;
	}
		
	/**
	 * Sets the FicaInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FicaInd presentation only field.
	 * @see #getFicaInd
	 */
	public void setFicaInd(boolean value) {
		ficaInd = value;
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
	 * Returns the IdChangeDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IdChangeDisplay presentation only field.
	 * @see #setIdChangeDisplay
	 */
	public boolean getIdChangeDisplay()
	{
		return idChangeDisplay;
	}
		
	/**
	 * Sets the IdChangeDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IdChangeDisplay presentation only field.
	 * @see #getIdChangeDisplay
	 */
	public void setIdChangeDisplay(boolean value) {
		idChangeDisplay = value;
	}

	/**
	 * Returns the ChangeType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ChangeType presentation only field.
	 * @see #setChangeType
	 */
	public String getChangeType()
	{
		return changeType;
	}
		
	/**
	 * Sets the ChangeType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ChangeType presentation only field.
	 * @see #getChangeType
	 */
	public void setChangeType(String value) {
		changeType = value;
	}

	/**
	 * Returns the HierarchyIndexDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HierarchyIndexDisplayMode presentation only field.
	 * @see #setHierarchyIndexDisplayMode
	 */
	public String getHierarchyIndexDisplayMode()
	{
		return hierarchyIndexDisplayMode;
	}
		
	/**
	 * Sets the HierarchyIndexDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HierarchyIndexDisplayMode presentation only field.
	 * @see #getHierarchyIndexDisplayMode
	 */
	public void setHierarchyIndexDisplayMode(String value) {
		hierarchyIndexDisplayMode = value;
	}

	/**
	 * Returns the HierarcyDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HierarcyDate presentation only field.
	 * @see #setHierarcyDate
	 */
	public Date getHierarcyDate()
	{
		return hierarcyDate;
	}
		
	/**
	 * Sets the HierarcyDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HierarcyDate presentation only field.
	 * @see #getHierarcyDate
	 */
	public void setHierarcyDate(Date value) {
		hierarcyDate = value;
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
	 * Returns the IsRulesLookupInputDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsRulesLookupInputDialogVisible presentation only field.
	 * @see #setIsRulesLookupInputDialogVisible
	 */
	public boolean getIsRulesLookupInputDialogVisible()
	{
		return isRulesLookupInputDialogVisible;
	}
		
	/**
	 * Sets the IsRulesLookupInputDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsRulesLookupInputDialogVisible presentation only field.
	 * @see #getIsRulesLookupInputDialogVisible
	 */
	public void setIsRulesLookupInputDialogVisible(boolean value) {
		isRulesLookupInputDialogVisible = value;
	}

	/**
	 * Returns the IsRulesLookupPageVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsRulesLookupPageVisible presentation only field.
	 * @see #setIsRulesLookupPageVisible
	 */
	public boolean getIsRulesLookupPageVisible()
	{
		return isRulesLookupPageVisible;
	}
		
	/**
	 * Sets the IsRulesLookupPageVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsRulesLookupPageVisible presentation only field.
	 * @see #getIsRulesLookupPageVisible
	 */
	public void setIsRulesLookupPageVisible(boolean value) {
		isRulesLookupPageVisible = value;
	}

	/**
	 * Returns the RulesLookupEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RulesLookupEffDate presentation only field.
	 * @see #setRulesLookupEffDate
	 */
	public Date getRulesLookupEffDate()
	{
		return rulesLookupEffDate;
	}
		
	/**
	 * Sets the RulesLookupEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RulesLookupEffDate presentation only field.
	 * @see #getRulesLookupEffDate
	 */
	public void setRulesLookupEffDate(Date value) {
		rulesLookupEffDate = value;
	}

	/**
	 * Returns the RulesLookupProductCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RulesLookupProductCode presentation only field.
	 * @see #setRulesLookupProductCode
	 */
	public String getRulesLookupProductCode()
	{
		return rulesLookupProductCode;
	}
		
	/**
	 * Sets the RulesLookupProductCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RulesLookupProductCode presentation only field.
	 * @see #getRulesLookupProductCode
	 */
	public void setRulesLookupProductCode(String value) {
		rulesLookupProductCode = value;
	}

	/**
	 * Returns the RulesLookupPlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RulesLookupPlanCode presentation only field.
	 * @see #setRulesLookupPlanCode
	 */
	public String getRulesLookupPlanCode()
	{
		return rulesLookupPlanCode;
	}
		
	/**
	 * Sets the RulesLookupPlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RulesLookupPlanCode presentation only field.
	 * @see #getRulesLookupPlanCode
	 */
	public void setRulesLookupPlanCode(String value) {
		rulesLookupPlanCode = value;
	}

	/**
	 * Returns the RulesLookupIssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RulesLookupIssueState presentation only field.
	 * @see #setRulesLookupIssueState
	 */
	public String getRulesLookupIssueState()
	{
		return rulesLookupIssueState;
	}
		
	/**
	 * Sets the RulesLookupIssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RulesLookupIssueState presentation only field.
	 * @see #getRulesLookupIssueState
	 */
	public void setRulesLookupIssueState(String value) {
		rulesLookupIssueState = value;
	}

	/**
	 * Returns the RulesLookupCommOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RulesLookupCommOption presentation only field.
	 * @see #setRulesLookupCommOption
	 */
	public String getRulesLookupCommOption()
	{
		return rulesLookupCommOption;
	}
		
	/**
	 * Sets the RulesLookupCommOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RulesLookupCommOption presentation only field.
	 * @see #getRulesLookupCommOption
	 */
	public void setRulesLookupCommOption(String value) {
		rulesLookupCommOption = value;
	}

	/**
	 * Returns the RulesLookupRole presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RulesLookupRole presentation only field.
	 * @see #setRulesLookupRole
	 */
	public String getRulesLookupRole()
	{
		return rulesLookupRole;
	}
		
	/**
	 * Sets the RulesLookupRole presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RulesLookupRole presentation only field.
	 * @see #getRulesLookupRole
	 */
	public void setRulesLookupRole(String value) {
		rulesLookupRole = value;
	}

	/**
	 * Returns the Ob2RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Ob2RulesMessage presentation only field.
	 * @see #setOb2RulesMessage
	 */
	public String getOb2RulesMessage()
	{
		return ob2RulesMessage;
	}
		
	/**
	 * Sets the Ob2RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Ob2RulesMessage presentation only field.
	 * @see #getOb2RulesMessage
	 */
	public void setOb2RulesMessage(String value) {
		ob2RulesMessage = value;
	}

	/**
	 * Returns the Ob3RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Ob3RulesMessage presentation only field.
	 * @see #setOb3RulesMessage
	 */
	public String getOb3RulesMessage()
	{
		return ob3RulesMessage;
	}
		
	/**
	 * Sets the Ob3RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Ob3RulesMessage presentation only field.
	 * @see #getOb3RulesMessage
	 */
	public void setOb3RulesMessage(String value) {
		ob3RulesMessage = value;
	}

	/**
	 * Returns the Ob4RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Ob4RulesMessage presentation only field.
	 * @see #setOb4RulesMessage
	 */
	public String getOb4RulesMessage()
	{
		return ob4RulesMessage;
	}
		
	/**
	 * Sets the Ob4RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Ob4RulesMessage presentation only field.
	 * @see #getOb4RulesMessage
	 */
	public void setOb4RulesMessage(String value) {
		ob4RulesMessage = value;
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
	 * Returns the AdvisorBillingAbilityDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvisorBillingAbilityDialogVisible presentation only field.
	 * @see #setAdvisorBillingAbilityDialogVisible
	 */
	public boolean getAdvisorBillingAbilityDialogVisible()
	{
		return advisorBillingAbilityDialogVisible;
	}
		
	/**
	 * Sets the AdvisorBillingAbilityDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvisorBillingAbilityDialogVisible presentation only field.
	 * @see #getAdvisorBillingAbilityDialogVisible
	 */
	public void setAdvisorBillingAbilityDialogVisible(boolean value) {
		advisorBillingAbilityDialogVisible = value;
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
	 * Returns the TotalRecordCountAvailableForSelection presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalRecordCountAvailableForSelection presentation only field.
	 * @see #setTotalRecordCountAvailableForSelection
	 */
	public Long getTotalRecordCountAvailableForSelection()
	{
		return totalRecordCountAvailableForSelection;
	}
		
	/**
	 * Sets the TotalRecordCountAvailableForSelection presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalRecordCountAvailableForSelection presentation only field.
	 * @see #getTotalRecordCountAvailableForSelection
	 */
	public void setTotalRecordCountAvailableForSelection(Long value) {
		totalRecordCountAvailableForSelection = value;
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
	 * Returns the GroupName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GroupName presentation only field.
	 * @see #setGroupName
	 */
	public String getGroupName()
	{
		return groupName;
	}
		
	/**
	 * Sets the GroupName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GroupName presentation only field.
	 * @see #getGroupName
	 */
	public void setGroupName(String value) {
		groupName = value;
	}

	/**
	 * Returns the BillingFrequency presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BillingFrequency presentation only field.
	 * @see #setBillingFrequency
	 */
	public String getBillingFrequency()
	{
		return billingFrequency;
	}
		
	/**
	 * Sets the BillingFrequency presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BillingFrequency presentation only field.
	 * @see #getBillingFrequency
	 */
	public void setBillingFrequency(String value) {
		billingFrequency = value;
	}

	/**
	 * Returns the RiaBillingGroupPolicyDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RiaBillingGroupPolicyDialogVisible presentation only field.
	 * @see #setRiaBillingGroupPolicyDialogVisible
	 */
	public boolean getRiaBillingGroupPolicyDialogVisible()
	{
		return riaBillingGroupPolicyDialogVisible;
	}
		
	/**
	 * Sets the RiaBillingGroupPolicyDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RiaBillingGroupPolicyDialogVisible presentation only field.
	 * @see #getRiaBillingGroupPolicyDialogVisible
	 */
	public void setRiaBillingGroupPolicyDialogVisible(boolean value) {
		riaBillingGroupPolicyDialogVisible = value;
	}

	/**
	 * Returns the SelectedPolicyIndex presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectedPolicyIndex presentation only field.
	 * @see #setSelectedPolicyIndex
	 */
	public String getSelectedPolicyIndex()
	{
		return selectedPolicyIndex;
	}
		
	/**
	 * Sets the SelectedPolicyIndex presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectedPolicyIndex presentation only field.
	 * @see #getSelectedPolicyIndex
	 */
	public void setSelectedPolicyIndex(String value) {
		selectedPolicyIndex = value;
	}

	/**
	 * Returns the PolicyExistInGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyExistInGroup presentation only field.
	 * @see #setPolicyExistInGroup
	 */
	public String getPolicyExistInGroup()
	{
		return policyExistInGroup;
	}
		
	/**
	 * Sets the PolicyExistInGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyExistInGroup presentation only field.
	 * @see #getPolicyExistInGroup
	 */
	public void setPolicyExistInGroup(String value) {
		policyExistInGroup = value;
	}

	/**
	 * Returns the PolicyChecked presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyChecked presentation only field.
	 * @see #setPolicyChecked
	 */
	public String getPolicyChecked()
	{
		return policyChecked;
	}
		
	/**
	 * Sets the PolicyChecked presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyChecked presentation only field.
	 * @see #getPolicyChecked
	 */
	public void setPolicyChecked(String value) {
		policyChecked = value;
	}

	/**
	 * Returns the SelectAllInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectAllInd presentation only field.
	 * @see #setSelectAllInd
	 */
	public String getSelectAllInd()
	{
		return selectAllInd;
	}
		
	/**
	 * Sets the SelectAllInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectAllInd presentation only field.
	 * @see #getSelectAllInd
	 */
	public void setSelectAllInd(String value) {
		selectAllInd = value;
	}

	/**
	 * Returns the TotalPolicyRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalPolicyRecordCount presentation only field.
	 * @see #setTotalPolicyRecordCount
	 */
	public Long getTotalPolicyRecordCount()
	{
		return totalPolicyRecordCount;
	}
		
	/**
	 * Sets the TotalPolicyRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalPolicyRecordCount presentation only field.
	 * @see #getTotalPolicyRecordCount
	 */
	public void setTotalPolicyRecordCount(Long value) {
		totalPolicyRecordCount = value;
	}

	/**
	 * Returns the SelectedPolicyRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectedPolicyRecordCount presentation only field.
	 * @see #setSelectedPolicyRecordCount
	 */
	public Long getSelectedPolicyRecordCount()
	{
		return selectedPolicyRecordCount;
	}
		
	/**
	 * Sets the SelectedPolicyRecordCount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectedPolicyRecordCount presentation only field.
	 * @see #getSelectedPolicyRecordCount
	 */
	public void setSelectedPolicyRecordCount(Long value) {
		selectedPolicyRecordCount = value;
	}

	/**
	 * Returns the CurrentGroupName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CurrentGroupName presentation only field.
	 * @see #setCurrentGroupName
	 */
	public String getCurrentGroupName()
	{
		return currentGroupName;
	}
		
	/**
	 * Sets the CurrentGroupName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CurrentGroupName presentation only field.
	 * @see #getCurrentGroupName
	 */
	public void setCurrentGroupName(String value) {
		currentGroupName = value;
	}

	/**
	 * Returns the CurrentBillingFrequency presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CurrentBillingFrequency presentation only field.
	 * @see #setCurrentBillingFrequency
	 */
	public String getCurrentBillingFrequency()
	{
		return currentBillingFrequency;
	}
		
	/**
	 * Sets the CurrentBillingFrequency presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CurrentBillingFrequency presentation only field.
	 * @see #getCurrentBillingFrequency
	 */
	public void setCurrentBillingFrequency(String value) {
		currentBillingFrequency = value;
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
	 * Returns the PolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyNumber presentation only field.
	 * @see #setPolicyNumber
	 */
	public String getPolicyNumber()
	{
		return policyNumber;
	}
		
	/**
	 * Sets the PolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyNumber presentation only field.
	 * @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value) {
		policyNumber = value;
	}

	/**
	 * Returns the SelectAllPolicy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SelectAllPolicy presentation only field.
	 * @see #setSelectAllPolicy
	 */
	public boolean getSelectAllPolicy()
	{
		return selectAllPolicy;
	}
		
	/**
	 * Sets the SelectAllPolicy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SelectAllPolicy presentation only field.
	 * @see #getSelectAllPolicy
	 */
	public void setSelectAllPolicy(boolean value) {
		selectAllPolicy = value;
	}



    /**
	 * Returns the JSF UI component for the AcrHindexModel table.
	 * @return the JSF UI component for the AcrHindexModel table.
	 */
	public CustomHtmlDataTable getAcrHindexModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AcrHindexModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAcrHindexModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-right,");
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
	 * Selected rows for acrHindexModel table.
	 */
	private String acrHindexModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AcrHindexModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAcrHindexModelSelectedRows
	 */
		public String getAcrHindexModelSelectedRows() {
		return acrHindexModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void acrHindexModelClearSelectedRows(ActionEvent e) {
		//acrHindexModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AcrHindexModel table. 
	 * @param value the new selected rows.
	 * @see #getAcrHindexModelSelectedRows
	 */
	public void setAcrHindexModelSelectedRows(String value) {
		acrHindexModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table acrHindexModel.
	 * @return the selected object from table acrHindexModel.
	 */
	protected AcrHindexModel getAcrHindexModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAcrHindexModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AcrHindexModel) acrHindexModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int acrHindexModelDataScrollerPage = 1;
    
    public int getAcrHindexModelDataScrollerPage() {
    	return acrHindexModelDataScrollerPage;
    }
    
    public void setAcrHindexModelDataScrollerPage(int page) {
    	this.acrHindexModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void acrHindexModelDataClearSelectedPage() {
    	acrHindexModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the AcrHindexModelDataScroller to the last page.
     */
    public void setAcrHindexModelDataScrollerToLastPage()
    {
    	getAcrHindexModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAcrHindexModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for acrHindexModel table.
	 */
	protected SortHelper acrHindexModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AcrHindexModel table.
	 * @return the SortHelper object for the AcrHindexModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAcrHindexModelSorter() {
		return acrHindexModelSorter;
	}
	
    /**
	 * Data model for acrHindexModel table.
	 */
	protected List acrHindexModelTableModel = null;

    /**
	 * Returns the data model for the acrHindexModel table.
	 * @return the data model for the acrHindexModel table.
	 */
	public List getAcrHindexModelTableModel()
	{	
		List valuesBO = getAcrHindexModel();

		// Build a new list so sorting doesn't affect business object.
		acrHindexModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			acrHindexModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		acrHindexModelSorter.sort(acrHindexModelTableModel);

		return acrHindexModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgentCommissionPlanTableOverrideDataColumnClasses()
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
	 * Selected rows for agentCommissionPlanTableOverrideData table.
	 */
	private String agentCommissionPlanTableOverrideDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentCommissionPlanTableOverrideData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentCommissionPlanTableOverrideDataSelectedRows
	 */
		public String getAgentCommissionPlanTableOverrideDataSelectedRows() {
		return agentCommissionPlanTableOverrideDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentCommissionPlanTableOverrideDataClearSelectedRows(ActionEvent e) {
		//agentCommissionPlanTableOverrideDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentCommissionPlanTableOverrideData table. 
	 * @param value the new selected rows.
	 * @see #getAgentCommissionPlanTableOverrideDataSelectedRows
	 */
	public void setAgentCommissionPlanTableOverrideDataSelectedRows(String value) {
		agentCommissionPlanTableOverrideDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentCommissionPlanTableOverrideData.
	 * @return the selected object from table agentCommissionPlanTableOverrideData.
	 */
	protected AgentCommissionPlanTableOverrideData getAgentCommissionPlanTableOverrideDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentCommissionPlanTableOverrideDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentCommissionPlanTableOverrideData) agentCommissionPlanTableOverrideDataTableModel.get(Integer.parseInt(rowIndex));
	}




	
	/**
	 * Sorter for agentCommissionPlanTableOverrideData table.
	 */
	protected SortHelper agentCommissionPlanTableOverrideDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentCommissionPlanTableOverrideData table.
	 * @return the SortHelper object for the AgentCommissionPlanTableOverrideData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentCommissionPlanTableOverrideDataSorter() {
		return agentCommissionPlanTableOverrideDataSorter;
	}
	
    /**
	 * Data model for agentCommissionPlanTableOverrideData table.
	 */
	protected List agentCommissionPlanTableOverrideDataTableModel = null;

    /**
	 * Returns the data model for the agentCommissionPlanTableOverrideData table.
	 * @return the data model for the agentCommissionPlanTableOverrideData table.
	 */
	public List getAgentCommissionPlanTableOverrideDataTableModel()
	{	
		List valuesBO = getAgentCommission().getAgentCommissionPlanTableOverrideData();

		// Build a new list so sorting doesn't affect business object.
		agentCommissionPlanTableOverrideDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentCommissionPlanTableOverrideDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentCommissionPlanTableOverrideDataSorter.sort(agentCommissionPlanTableOverrideDataTableModel);

		return agentCommissionPlanTableOverrideDataTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the CommissionHierarchyIndexCommHierIndex table.
	 * @return the JSF UI component for the CommissionHierarchyIndexCommHierIndex table.
	 */
	public CustomHtmlDataTable getCommissionHierarchyIndexCommHierIndexTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:CommissionHierarchyIndexCommHierIndex"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getCommissionHierarchyIndexCommHierIndexColumnClasses()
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

	private int commissionHierarchyIndexCommHierIndexDataScrollerPage = 1;
    
    public int getCommissionHierarchyIndexCommHierIndexDataScrollerPage() {
    	return commissionHierarchyIndexCommHierIndexDataScrollerPage;
    }
    
    public void setCommissionHierarchyIndexCommHierIndexDataScrollerPage(int page) {
    	this.commissionHierarchyIndexCommHierIndexDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void commissionHierarchyIndexCommHierIndexDataClearSelectedPage() {
    	commissionHierarchyIndexCommHierIndexDataScrollerPage = 1;
    }
    
    /**
     *	Set the CommissionHierarchyIndexCommHierIndexDataScroller to the last page.
     */
    public void setCommissionHierarchyIndexCommHierIndexDataScrollerToLastPage()
    {
    	getCommissionHierarchyIndexCommHierIndexTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportCommissionHierarchyIndexCommHierIndexData()
	{
		return "";
	}



	
	/**
	 * Sorter for commissionHierarchyIndexCommHierIndex table.
	 */
	protected SortHelper commissionHierarchyIndexCommHierIndexSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the CommissionHierarchyIndexCommHierIndex table.
	 * @return the SortHelper object for the CommissionHierarchyIndexCommHierIndex table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCommissionHierarchyIndexCommHierIndexSorter() {
		return commissionHierarchyIndexCommHierIndexSorter;
	}
	
    /**
	 * Data model for commissionHierarchyIndexCommHierIndex table.
	 */
	protected List commissionHierarchyIndexCommHierIndexTableModel = null;

    /**
	 * Returns the data model for the commissionHierarchyIndexCommHierIndex table.
	 * @return the data model for the commissionHierarchyIndexCommHierIndex table.
	 */
	public List getCommissionHierarchyIndexCommHierIndexTableModel()
	{	
		List valuesBO = getCommissionHierarchyIndex().getCommissionHierarchyIndexCommHierIndex();

		// Build a new list so sorting doesn't affect business object.
		commissionHierarchyIndexCommHierIndexTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			commissionHierarchyIndexCommHierIndexTableModel.add(valuesBO.get(i));
		}

		// Sort list
		commissionHierarchyIndexCommHierIndexSorter.sort(commissionHierarchyIndexCommHierIndexTableModel);

		return commissionHierarchyIndexCommHierIndexTableModel;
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
	 * Returns the JSF UI component for the AdvisorBillingAbility table.
	 * @return the JSF UI component for the AdvisorBillingAbility table.
	 */
	public CustomHtmlDataTable getAdvisorBillingAbilityTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AdvisorBillingAbility"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAdvisorBillingAbilityColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-right,");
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

	private int advisorBillingAbilityDataScrollerPage = 1;
    
    public int getAdvisorBillingAbilityDataScrollerPage() {
    	return advisorBillingAbilityDataScrollerPage;
    }
    
    public void setAdvisorBillingAbilityDataScrollerPage(int page) {
    	this.advisorBillingAbilityDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void advisorBillingAbilityDataClearSelectedPage() {
    	advisorBillingAbilityDataScrollerPage = 1;
    }
    
    /**
     *	Set the AdvisorBillingAbilityDataScroller to the last page.
     */
    public void setAdvisorBillingAbilityDataScrollerToLastPage()
    {
    	getAdvisorBillingAbilityTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAdvisorBillingAbilityData()
	{
		return "";
	}



	
	/**
	 * Sorter for advisorBillingAbility table.
	 */
	protected SortHelper advisorBillingAbilitySorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AdvisorBillingAbility table.
	 * @return the SortHelper object for the AdvisorBillingAbility table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAdvisorBillingAbilitySorter() {
		return advisorBillingAbilitySorter;
	}
	
    /**
	 * Data model for advisorBillingAbility table.
	 */
	protected List advisorBillingAbilityTableModel = null;

    /**
	 * Returns the data model for the advisorBillingAbility table.
	 * @return the data model for the advisorBillingAbility table.
	 */
	public List getAdvisorBillingAbilityTableModel()
	{	
		List valuesBO = getAdvisorBillingAbility();

		// Build a new list so sorting doesn't affect business object.
		advisorBillingAbilityTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			advisorBillingAbilityTableModel.add(valuesBO.get(i));
		}

		// Sort list
		advisorBillingAbilitySorter.sort(advisorBillingAbilityTableModel);

		return advisorBillingAbilityTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getObaRulesColumnClasses()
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
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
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
	public String generateExcelFileToExportObaRulesData()
	{
		return "";
	}



	
	/**
	 * Sorter for obaRules table.
	 */
	protected SortHelper obaRulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ObaRules table.
	 * @return the SortHelper object for the ObaRules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getObaRulesSorter() {
		return obaRulesSorter;
	}
	
    /**
	 * Data model for obaRules table.
	 */
	protected List obaRulesTableModel = null;

    /**
	 * Returns the data model for the obaRules table.
	 * @return the data model for the obaRules table.
	 */
	public List getObaRulesTableModel()
	{	
		List valuesBO = getObaRules();

		// Build a new list so sorting doesn't affect business object.
		obaRulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			obaRulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		obaRulesSorter.sort(obaRulesTableModel);

		return obaRulesTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getOb2RulesColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");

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
	public String generateExcelFileToExportOb2RulesData()
	{
		return "";
	}



	
	/**
	 * Sorter for ob2Rules table.
	 */
	protected SortHelper ob2RulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Ob2Rules table.
	 * @return the SortHelper object for the Ob2Rules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getOb2RulesSorter() {
		return ob2RulesSorter;
	}
	
    /**
	 * Data model for ob2Rules table.
	 */
	protected List ob2RulesTableModel = null;

    /**
	 * Returns the data model for the ob2Rules table.
	 * @return the data model for the ob2Rules table.
	 */
	public List getOb2RulesTableModel()
	{	
		List valuesBO = getOb2Rules();

		// Build a new list so sorting doesn't affect business object.
		ob2RulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			ob2RulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		ob2RulesSorter.sort(ob2RulesTableModel);

		return ob2RulesTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getObcRulesColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportObcRulesData()
	{
		return "";
	}



	
	/**
	 * Sorter for obcRules table.
	 */
	protected SortHelper obcRulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ObcRules table.
	 * @return the SortHelper object for the ObcRules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getObcRulesSorter() {
		return obcRulesSorter;
	}
	
    /**
	 * Data model for obcRules table.
	 */
	protected List obcRulesTableModel = null;

    /**
	 * Returns the data model for the obcRules table.
	 * @return the data model for the obcRules table.
	 */
	public List getObcRulesTableModel()
	{	
		List valuesBO = getObcRules();

		// Build a new list so sorting doesn't affect business object.
		obcRulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			obcRulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		obcRulesSorter.sort(obcRulesTableModel);

		return obcRulesTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getOb3RulesColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportOb3RulesData()
	{
		return "";
	}



	
	/**
	 * Sorter for ob3Rules table.
	 */
	protected SortHelper ob3RulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Ob3Rules table.
	 * @return the SortHelper object for the Ob3Rules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getOb3RulesSorter() {
		return ob3RulesSorter;
	}
	
    /**
	 * Data model for ob3Rules table.
	 */
	protected List ob3RulesTableModel = null;

    /**
	 * Returns the data model for the ob3Rules table.
	 * @return the data model for the ob3Rules table.
	 */
	public List getOb3RulesTableModel()
	{	
		List valuesBO = getOb3Rules();

		// Build a new list so sorting doesn't affect business object.
		ob3RulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			ob3RulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		ob3RulesSorter.sort(ob3RulesTableModel);

		return ob3RulesTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getOb4RulesColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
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
	public String generateExcelFileToExportOb4RulesData()
	{
		return "";
	}



	
	/**
	 * Sorter for ob4Rules table.
	 */
	protected SortHelper ob4RulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Ob4Rules table.
	 * @return the SortHelper object for the Ob4Rules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getOb4RulesSorter() {
		return ob4RulesSorter;
	}
	
    /**
	 * Data model for ob4Rules table.
	 */
	protected List ob4RulesTableModel = null;

    /**
	 * Returns the data model for the ob4Rules table.
	 * @return the data model for the ob4Rules table.
	 */
	public List getOb4RulesTableModel()
	{	
		List valuesBO = getOb4Rules();

		// Build a new list so sorting doesn't affect business object.
		ob4RulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			ob4RulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		ob4RulesSorter.sort(ob4RulesTableModel);

		return ob4RulesTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getOb5RulesColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");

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
	public String generateExcelFileToExportOb5RulesData()
	{
		return "";
	}



	
	/**
	 * Sorter for ob5Rules table.
	 */
	protected SortHelper ob5RulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Ob5Rules table.
	 * @return the SortHelper object for the Ob5Rules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getOb5RulesSorter() {
		return ob5RulesSorter;
	}
	
    /**
	 * Data model for ob5Rules table.
	 */
	protected List ob5RulesTableModel = null;

    /**
	 * Returns the data model for the ob5Rules table.
	 * @return the data model for the ob5Rules table.
	 */
	public List getOb5RulesTableModel()
	{	
		List valuesBO = getOb5Rules();

		// Build a new list so sorting doesn't affect business object.
		ob5RulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			ob5RulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		ob5RulesSorter.sort(ob5RulesTableModel);

		return ob5RulesTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getObeRulesColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");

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
	public String generateExcelFileToExportObeRulesData()
	{
		return "";
	}



	
	/**
	 * Sorter for obeRules table.
	 */
	protected SortHelper obeRulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ObeRules table.
	 * @return the SortHelper object for the ObeRules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getObeRulesSorter() {
		return obeRulesSorter;
	}
	
    /**
	 * Data model for obeRules table.
	 */
	protected List obeRulesTableModel = null;

    /**
	 * Returns the data model for the obeRules table.
	 * @return the data model for the obeRules table.
	 */
	public List getObeRulesTableModel()
	{	
		List valuesBO = getObeRules();

		// Build a new list so sorting doesn't affect business object.
		obeRulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			obeRulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		obeRulesSorter.sort(obeRulesTableModel);

		return obeRulesTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getObvRulesColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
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
	public String generateExcelFileToExportObvRulesData()
	{
		return "";
	}



	
	/**
	 * Sorter for obvRules table.
	 */
	protected SortHelper obvRulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ObvRules table.
	 * @return the SortHelper object for the ObvRules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getObvRulesSorter() {
		return obvRulesSorter;
	}
	
    /**
	 * Data model for obvRules table.
	 */
	protected List obvRulesTableModel = null;

    /**
	 * Returns the data model for the obvRules table.
	 * @return the data model for the obvRules table.
	 */
	public List getObvRulesTableModel()
	{	
		List valuesBO = getObvRules();

		// Build a new list so sorting doesn't affect business object.
		obvRulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			obvRulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		obvRulesSorter.sort(obvRulesTableModel);

		return obvRulesTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getObxRulesColumnClasses()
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
		buf.append("list-column-right,");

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
	public String generateExcelFileToExportObxRulesData()
	{
		return "";
	}



	
	/**
	 * Sorter for obxRules table.
	 */
	protected SortHelper obxRulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ObxRules table.
	 * @return the SortHelper object for the ObxRules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getObxRulesSorter() {
		return obxRulesSorter;
	}
	
    /**
	 * Data model for obxRules table.
	 */
	protected List obxRulesTableModel = null;

    /**
	 * Returns the data model for the obxRules table.
	 * @return the data model for the obxRules table.
	 */
	public List getObxRulesTableModel()
	{	
		List valuesBO = getObxRules();

		// Build a new list so sorting doesn't affect business object.
		obxRulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			obxRulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		obxRulesSorter.sort(obxRulesTableModel);

		return obxRulesTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getOc2RulesColumnClasses()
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
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportOc2RulesData()
	{
		return "";
	}



	
	/**
	 * Sorter for oc2Rules table.
	 */
	protected SortHelper oc2RulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Oc2Rules table.
	 * @return the SortHelper object for the Oc2Rules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getOc2RulesSorter() {
		return oc2RulesSorter;
	}
	
    /**
	 * Data model for oc2Rules table.
	 */
	protected List oc2RulesTableModel = null;

    /**
	 * Returns the data model for the oc2Rules table.
	 * @return the data model for the oc2Rules table.
	 */
	public List getOc2RulesTableModel()
	{	
		List valuesBO = getOc2Rules();

		// Build a new list so sorting doesn't affect business object.
		oc2RulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			oc2RulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		oc2RulesSorter.sort(oc2RulesTableModel);

		return oc2RulesTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getRateOverridesColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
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
	public String generateExcelFileToExportRateOverridesData()
	{
		return "";
	}



	
	/**
	 * Sorter for rateOverrides table.
	 */
	protected SortHelper rateOverridesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the RateOverrides table.
	 * @return the SortHelper object for the RateOverrides table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getRateOverridesSorter() {
		return rateOverridesSorter;
	}
	
    /**
	 * Data model for rateOverrides table.
	 */
	protected List rateOverridesTableModel = null;

    /**
	 * Returns the data model for the rateOverrides table.
	 * @return the data model for the rateOverrides table.
	 */
	public List getRateOverridesTableModel()
	{	
		List valuesBO = getRateOverrides();

		// Build a new list so sorting doesn't affect business object.
		rateOverridesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			rateOverridesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		rateOverridesSorter.sort(rateOverridesTableModel);

		return rateOverridesTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the RiaBillingGroupModel table.
	 * @return the JSF UI component for the RiaBillingGroupModel table.
	 */
	public CustomHtmlDataTable getRiaBillingGroupModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:RiaBillingGroupModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getRiaBillingGroupModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for riaBillingGroupModel table.
	 */
	private String riaBillingGroupModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the RiaBillingGroupModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setRiaBillingGroupModelSelectedRows
	 */
		public String getRiaBillingGroupModelSelectedRows() {
		return riaBillingGroupModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void riaBillingGroupModelClearSelectedRows(ActionEvent e) {
		//riaBillingGroupModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the RiaBillingGroupModel table. 
	 * @param value the new selected rows.
	 * @see #getRiaBillingGroupModelSelectedRows
	 */
	public void setRiaBillingGroupModelSelectedRows(String value) {
		riaBillingGroupModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table riaBillingGroupModel.
	 * @return the selected object from table riaBillingGroupModel.
	 */
	protected RiaBillingGroupModel getRiaBillingGroupModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getRiaBillingGroupModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (RiaBillingGroupModel) riaBillingGroupModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int riaBillingGroupModelDataScrollerPage = 1;
    
    public int getRiaBillingGroupModelDataScrollerPage() {
    	return riaBillingGroupModelDataScrollerPage;
    }
    
    public void setRiaBillingGroupModelDataScrollerPage(int page) {
    	this.riaBillingGroupModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void riaBillingGroupModelDataClearSelectedPage() {
    	riaBillingGroupModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the RiaBillingGroupModelDataScroller to the last page.
     */
    public void setRiaBillingGroupModelDataScrollerToLastPage()
    {
    	getRiaBillingGroupModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for riaBillingGroupModel table.
	 */
	protected SortHelper riaBillingGroupModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the RiaBillingGroupModel table.
	 * @return the SortHelper object for the RiaBillingGroupModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getRiaBillingGroupModelSorter() {
		return riaBillingGroupModelSorter;
	}
	
    /**
	 * Data model for riaBillingGroupModel table.
	 */
	protected List riaBillingGroupModelTableModel = null;

    /**
	 * Returns the data model for the riaBillingGroupModel table.
	 * @return the data model for the riaBillingGroupModel table.
	 */
	public List getRiaBillingGroupModelTableModel()
	{	
		List valuesBO = getRiaBillingGroupModel();

		// Build a new list so sorting doesn't affect business object.
		riaBillingGroupModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			riaBillingGroupModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		riaBillingGroupModelSorter.sort(riaBillingGroupModelTableModel);

		return riaBillingGroupModelTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the RiaBillingGroupPolicyModel table.
	 * @return the JSF UI component for the RiaBillingGroupPolicyModel table.
	 */
	public CustomHtmlDataTable getRiaBillingGroupPolicyModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:RiaBillingGroupPolicyModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getRiaBillingGroupPolicyModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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

	private int riaBillingGroupPolicyModelDataScrollerPage = 1;
    
    public int getRiaBillingGroupPolicyModelDataScrollerPage() {
    	return riaBillingGroupPolicyModelDataScrollerPage;
    }
    
    public void setRiaBillingGroupPolicyModelDataScrollerPage(int page) {
    	this.riaBillingGroupPolicyModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void riaBillingGroupPolicyModelDataClearSelectedPage() {
    	riaBillingGroupPolicyModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the RiaBillingGroupPolicyModelDataScroller to the last page.
     */
    public void setRiaBillingGroupPolicyModelDataScrollerToLastPage()
    {
    	getRiaBillingGroupPolicyModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportRiaBillingGroupPolicyModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for riaBillingGroupPolicyModel table.
	 */
	protected SortHelper riaBillingGroupPolicyModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the RiaBillingGroupPolicyModel table.
	 * @return the SortHelper object for the RiaBillingGroupPolicyModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getRiaBillingGroupPolicyModelSorter() {
		return riaBillingGroupPolicyModelSorter;
	}
	
    /**
	 * Data model for riaBillingGroupPolicyModel table.
	 */
	protected List riaBillingGroupPolicyModelTableModel = null;

    /**
	 * Returns the data model for the riaBillingGroupPolicyModel table.
	 * @return the data model for the riaBillingGroupPolicyModel table.
	 */
	public List getRiaBillingGroupPolicyModelTableModel()
	{	
		List valuesBO = getRiaBillingGroupPolicyModel();

		// Build a new list so sorting doesn't affect business object.
		riaBillingGroupPolicyModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			riaBillingGroupPolicyModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		riaBillingGroupPolicyModelSorter.sort(riaBillingGroupPolicyModelTableModel);

		return riaBillingGroupPolicyModelTableModel;
	}
	

	/**
	 * Build list of choices for displayAgreement.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDisplayAgreementOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "DisplayAgreement");
	}
	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataContractTypeCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataContractTypeCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "contractTypeCode", getAgentCommission().getAgentCommissionAgentCommissionData().getContractTypeCode());
	}
	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataDistTableId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataDistTableIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "distTableId", getAgentCommission().getAgentCommissionAgentCommissionData().getDistTableId());
	}
	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataAdvancePlanCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataAdvancePlanCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "advancePlanCode", getAgentCommission().getAgentCommissionAgentCommissionData().getAdvancePlanCode());
	}
	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataTerminationReason.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataTerminationReasonOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "terminationReason", getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason());
	}
	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataAgentTermStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataAgentTermStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "agentTermStatus", getAgentCommission().getAgentCommissionAgentCommissionData().getAgentTermStatus());
	}
	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataReversionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataReversionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "reversionCode", getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode());
	}
	/**
	 * Build list of choices for agentCommissionPaymentMethod.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionPaymentMethodOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission(), "paymentMethod", getAgentCommission().getPaymentMethod());
	}
	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataRegionNumber.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataRegionNumberOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "regionNumber", getAgentCommission().getAgentCommissionAgentCommissionData().getRegionNumber());
	}
	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataWaccIndicator.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataWaccIndicatorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "waccIndicator", getAgentCommission().getAgentCommissionAgentCommissionData().getWaccIndicator());
	}
	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataPositionTypeInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataPositionTypeIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "positionTypeInd", getAgentCommission().getAgentCommissionAgentCommissionData().getPositionTypeInd());
	}
	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataRoleType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataRoleTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "roleType", getAgentCommission().getAgentCommissionAgentCommissionData().getRoleType());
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
	 * Build list of choices for rulesLookupProductCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupProductCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProductCode");
	}
	/**
	 * Build list of choices for rulesLookupIssueState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupIssueStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "STATE_CODE");
	}
	/**
	 * Build list of choices for rulesLookupCommOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupCommOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CommOptionCode");
	}
	/**
	 * Build list of choices for rulesLookupRole.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupRoleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RoleCode");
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
	 * Build list of choices for billingFrequency.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBillingFrequencyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RIABillingFrequency");
	}
	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerCredentialsSearchOption");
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