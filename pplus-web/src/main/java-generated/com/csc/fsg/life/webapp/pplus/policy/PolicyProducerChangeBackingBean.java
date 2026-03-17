package com.csc.fsg.life.webapp.pplus.policy;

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
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroups;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroupsProducerRecord;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransaction;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransactionNewProducerCtr;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecords;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecordsErrorDataArea;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyProducerChangeService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the PolicyProducerChange event.
 */
@SuppressWarnings("unused")
public class PolicyProducerChangeBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PolicyProducerChange";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** WritingAgentChangeTransaction Business Object. */
	protected WritingAgentChangeTransaction writingAgentChangeTransaction;
	
	/** ProducerGroupRecordsProducerGroups Business Object. */
	protected ProducerGroupRecordsProducerGroups producerGroupRecordsProducerGroups;
	
	/** ValidationWarningErrorRecords Business Object. */
	protected ValidationWarningErrorRecords validationWarningErrorRecords;
	
	/** Presentation only field for property archiveDate. */
	protected Date archiveDate;

	
	/** Presentation only field for property validationErrorsProcessAction. */
	protected String validationErrorsProcessAction;

	
	/** Presentation only field for property afterDeleteInd. */
	protected boolean afterDeleteInd;

	
	/** Presentation only field for property ifOldTeamIdExist. */
	protected boolean ifOldTeamIdExist;

	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property requestedFromHistory. */
	protected boolean requestedFromHistory;

	
	/** Presentation only field for property producerGp. */
	protected String producerGp;

	
	/** Presentation only field for property restrictAccount. */
	protected boolean restrictAccount;

	
	/** Presentation only field for property processDate. */
	protected Date processDate;

	
	/** Presentation only field for property originatorCode. */
	protected String originatorCode;

	
	/** Presentation only field for property reverseEvent. */
	protected boolean reverseEvent;

	
	/** Presentation only field for property teamIdChangeInd. */
	protected boolean teamIdChangeInd;

	
	/** Presentation only field for property teamId. */
	protected String teamId;

	
	/** Presentation only field for property newTeamId. */
	protected String newTeamId;

	
	/** Presentation only field for property role. */
	protected String role;

	
	/** Presentation only field for property displayOrigProducers_Pending. */
	protected boolean displayOrigProducers_Pending;

	
	/** Presentation only field for property prodRecAgentId1. */
	protected String prodRecAgentId1;

	
	/** Presentation only field for property prodRecAgentProfile1. */
	protected String prodRecAgentProfile1;

	
	/** Presentation only field for property prodRecAgentName1. */
	protected String prodRecAgentName1;

	
	/** Presentation only field for property commFirstYear1. */
	protected Double commFirstYear1;

	
	/** Presentation only field for property commSplitRen1. */
	protected Double commSplitRen1;

	
	/** Presentation only field for property prodFirstYear1. */
	protected Double prodFirstYear1;

	
	/** Presentation only field for property prodSplitRen1. */
	protected Double prodSplitRen1;

	
	/** Presentation only field for property replaceHierarchy1. */
	protected boolean replaceHierarchy1;

	
	/** Presentation only field for property prodRecAgentId2. */
	protected String prodRecAgentId2;

	
	/** Presentation only field for property prodRecAgentProfile2. */
	protected String prodRecAgentProfile2;

	
	/** Presentation only field for property prodRecAgentName2. */
	protected String prodRecAgentName2;

	
	/** Presentation only field for property commFirstYear2. */
	protected Double commFirstYear2;

	
	/** Presentation only field for property commSplitRen2. */
	protected Double commSplitRen2;

	
	/** Presentation only field for property prodFirstYear2. */
	protected Double prodFirstYear2;

	
	/** Presentation only field for property prodSplitRen2. */
	protected Double prodSplitRen2;

	
	/** Presentation only field for property replaceHierarchy2. */
	protected boolean replaceHierarchy2;

	
	/** Presentation only field for property prodRecAgentId3. */
	protected String prodRecAgentId3;

	
	/** Presentation only field for property prodRecAgentProfile3. */
	protected String prodRecAgentProfile3;

	
	/** Presentation only field for property prodRecAgentName3. */
	protected String prodRecAgentName3;

	
	/** Presentation only field for property commFirstYear3. */
	protected Double commFirstYear3;

	
	/** Presentation only field for property commSplitRen3. */
	protected Double commSplitRen3;

	
	/** Presentation only field for property prodFirstYear3. */
	protected Double prodFirstYear3;

	
	/** Presentation only field for property prodSplitRen3. */
	protected Double prodSplitRen3;

	
	/** Presentation only field for property replaceHierarchy3. */
	protected boolean replaceHierarchy3;

	
	/** Presentation only field for property prodRecAgentId4. */
	protected String prodRecAgentId4;

	
	/** Presentation only field for property prodRecAgentProfile4. */
	protected String prodRecAgentProfile4;

	
	/** Presentation only field for property prodRecAgentName4. */
	protected String prodRecAgentName4;

	
	/** Presentation only field for property commFirstYear4. */
	protected Double commFirstYear4;

	
	/** Presentation only field for property commSplitRen4. */
	protected Double commSplitRen4;

	
	/** Presentation only field for property prodFirstYear4. */
	protected Double prodFirstYear4;

	
	/** Presentation only field for property prodSplitRen4. */
	protected Double prodSplitRen4;

	
	/** Presentation only field for property replaceHierarchy4. */
	protected boolean replaceHierarchy4;

	
	/** Presentation only field for property prodRecAgentId5. */
	protected String prodRecAgentId5;

	
	/** Presentation only field for property prodRecAgentProfile5. */
	protected String prodRecAgentProfile5;

	
	/** Presentation only field for property prodRecAgentName5. */
	protected String prodRecAgentName5;

	
	/** Presentation only field for property commFirstYear5. */
	protected Double commFirstYear5;

	
	/** Presentation only field for property commSplitRen5. */
	protected Double commSplitRen5;

	
	/** Presentation only field for property prodFirstYear5. */
	protected Double prodFirstYear5;

	
	/** Presentation only field for property prodSplitRen5. */
	protected Double prodSplitRen5;

	
	/** Presentation only field for property replaceHierarchy5. */
	protected boolean replaceHierarchy5;

	
	/** Presentation only field for property prodRecAgentId6. */
	protected String prodRecAgentId6;

	
	/** Presentation only field for property prodRecAgentProfile6. */
	protected String prodRecAgentProfile6;

	
	/** Presentation only field for property prodRecAgentName6. */
	protected String prodRecAgentName6;

	
	/** Presentation only field for property commFirstYear6. */
	protected Double commFirstYear6;

	
	/** Presentation only field for property commSplitRen6. */
	protected Double commSplitRen6;

	
	/** Presentation only field for property prodFirstYear6. */
	protected Double prodFirstYear6;

	
	/** Presentation only field for property prodSplitRen6. */
	protected Double prodSplitRen6;

	
	/** Presentation only field for property replaceHierarchy6. */
	protected boolean replaceHierarchy6;

	
	/** Presentation only field for property prodRecAgentId7. */
	protected String prodRecAgentId7;

	
	/** Presentation only field for property prodRecAgentProfile7. */
	protected String prodRecAgentProfile7;

	
	/** Presentation only field for property prodRecAgentName7. */
	protected String prodRecAgentName7;

	
	/** Presentation only field for property commFirstYear7. */
	protected Double commFirstYear7;

	
	/** Presentation only field for property commSplitRen7. */
	protected Double commSplitRen7;

	
	/** Presentation only field for property prodFirstYear7. */
	protected Double prodFirstYear7;

	
	/** Presentation only field for property prodSplitRen7. */
	protected Double prodSplitRen7;

	
	/** Presentation only field for property replaceHierarchy7. */
	protected boolean replaceHierarchy7;

	
	/** Presentation only field for property prodRecAgentId8. */
	protected String prodRecAgentId8;

	
	/** Presentation only field for property prodRecAgentProfile8. */
	protected String prodRecAgentProfile8;

	
	/** Presentation only field for property prodRecAgentName8. */
	protected String prodRecAgentName8;

	
	/** Presentation only field for property commFirstYear8. */
	protected Double commFirstYear8;

	
	/** Presentation only field for property commSplitRen8. */
	protected Double commSplitRen8;

	
	/** Presentation only field for property prodFirstYear8. */
	protected Double prodFirstYear8;

	
	/** Presentation only field for property prodSplitRen8. */
	protected Double prodSplitRen8;

	
	/** Presentation only field for property replaceHierarchy8. */
	protected boolean replaceHierarchy8;

	
	/** Presentation only field for property prodRecAgentId9. */
	protected String prodRecAgentId9;

	
	/** Presentation only field for property prodRecAgentProfile9. */
	protected String prodRecAgentProfile9;

	
	/** Presentation only field for property prodRecAgentName9. */
	protected String prodRecAgentName9;

	
	/** Presentation only field for property commFirstYear9. */
	protected Double commFirstYear9;

	
	/** Presentation only field for property commSplitRen9. */
	protected Double commSplitRen9;

	
	/** Presentation only field for property prodFirstYear9. */
	protected Double prodFirstYear9;

	
	/** Presentation only field for property prodSplitRen9. */
	protected Double prodSplitRen9;

	
	/** Presentation only field for property replaceHierarchy9. */
	protected boolean replaceHierarchy9;

	
	/** Presentation only field for property prodRecAgentId10. */
	protected String prodRecAgentId10;

	
	/** Presentation only field for property prodRecAgentProfile10. */
	protected String prodRecAgentProfile10;

	
	/** Presentation only field for property prodRecAgentName10. */
	protected String prodRecAgentName10;

	
	/** Presentation only field for property commFirstYear10. */
	protected Double commFirstYear10;

	
	/** Presentation only field for property commSplitRen10. */
	protected Double commSplitRen10;

	
	/** Presentation only field for property prodFirstYear10. */
	protected Double prodFirstYear10;

	
	/** Presentation only field for property prodSplitRen10. */
	protected Double prodSplitRen10;

	
	/** Presentation only field for property replaceHierarchy10. */
	protected boolean replaceHierarchy10;

	
	/** Presentation only field for property prodRecCommSplit1st_Total. */
	protected Double prodRecCommSplit1st_Total;

	
	/** Presentation only field for property prodRecCommSplitRen_Total. */
	protected Double prodRecCommSplitRen_Total;

	
	/** Presentation only field for property prodRecProdSplit1st_Total. */
	protected Double prodRecProdSplit1st_Total;

	
	/** Presentation only field for property prodRecProdSplitRen_Total. */
	protected Double prodRecProdSplitRen_Total;

	
	/** Presentation only field for property warningMsg. */
	protected String warningMsg;

	
	/** Presentation only field for property isValidationErrorsWarningMessageDialogVisible. */
	protected boolean isValidationErrorsWarningMessageDialogVisible;

	
	/** Presentation only field for property realTimewarningMsg. */
	protected String realTimewarningMsg;

	
	/** Presentation only field for property isRealtimeValidationErrorsWarningMessageDialogVisible. */
	protected boolean isRealtimeValidationErrorsWarningMessageDialogVisible;

	
	/** Presentation only field for property realTimeErrwarningMsg. */
	protected String realTimeErrwarningMsg;

	
	/** Presentation only field for property isRealtimeValidationWarningMessageDialogVisible. */
	protected boolean isRealtimeValidationWarningMessageDialogVisible;

	
	/** Presentation only field for property validationErrorsSelectedAction. */
	protected String validationErrorsSelectedAction;

	
	/** Presentation only field for property errorMsg. */
	protected String errorMsg;

	
	/** Presentation only field for property isValidationErrorsMessageDialogVisible. */
	protected boolean isValidationErrorsMessageDialogVisible;

	
	/** Presentation only field for property isValidationWarningErrorRecordsDialogVisible. */
	protected boolean isValidationWarningErrorRecordsDialogVisible;

	
	/** Presentation only field for property processAs. */
	protected String processAs;

	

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
		
		writingAgentChangeTransaction = (WritingAgentChangeTransaction)initObject(writingAgentChangeTransaction, WritingAgentChangeTransaction.class);
		producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups)initObject(producerGroupRecordsProducerGroups, ProducerGroupRecordsProducerGroups.class);
		validationWarningErrorRecords = (ValidationWarningErrorRecords)initObject(validationWarningErrorRecords, ValidationWarningErrorRecords.class);

		
		// Presentation only default values
		role = SelectHelper.getDefaultValue(getUserContext(), "RoleCode");
		validationErrorsSelectedAction = SelectHelper.getDefaultValue(getUserContext(), "ValidationProcessAction");
		processAs = SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction");
		setInitialized(true);	
	}

	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Pending Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Pending Events page. 
	 */
	@Override
	protected boolean isNavigationToPendingEventsSupported()
	{
		return true;
	}
	
	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Error Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Error Events page. 
	 */
	@Override
	protected boolean isNavigationToErrorEventsSupported()
	{
		return true;
	}
	
	/**
	 * Gets the PolicyProducerChangeService business service.
	 * @return The service.
	 */
	public PolicyProducerChangeService getPolicyProducerChangeService() {
		return (PolicyProducerChangeService)getService("policyProducerChangeService");
	}

	/**
	 * Returns the WritingAgentChangeTransaction business object.
	 * @return the WritingAgentChangeTransaction business object.
	 * @see #setWritingAgentChangeTransaction
	 */
	public WritingAgentChangeTransaction getWritingAgentChangeTransaction() {
		return writingAgentChangeTransaction;
	}
	
	/**
	 * Sets the WritingAgentChangeTransaction business object.
	 * @param writingAgentChangeTransaction the new value for the WritingAgentChangeTransaction business object.
	 * @see #getWritingAgentChangeTransaction
	 */
	public void setWritingAgentChangeTransaction(WritingAgentChangeTransaction writingAgentChangeTransaction) {
		this.writingAgentChangeTransaction = writingAgentChangeTransaction;
	}

	/**
	 * Returns the ProducerGroupRecordsProducerGroups business object.
	 * @return the ProducerGroupRecordsProducerGroups business object.
	 * @see #setProducerGroupRecordsProducerGroups
	 */
	public ProducerGroupRecordsProducerGroups getProducerGroupRecordsProducerGroups() {
		return producerGroupRecordsProducerGroups;
	}
	
	/**
	 * Sets the ProducerGroupRecordsProducerGroups business object.
	 * @param producerGroupRecordsProducerGroups the new value for the ProducerGroupRecordsProducerGroups business object.
	 * @see #getProducerGroupRecordsProducerGroups
	 */
	public void setProducerGroupRecordsProducerGroups(ProducerGroupRecordsProducerGroups producerGroupRecordsProducerGroups) {
		this.producerGroupRecordsProducerGroups = producerGroupRecordsProducerGroups;
	}

	/**
	 * Returns the ValidationWarningErrorRecords business object.
	 * @return the ValidationWarningErrorRecords business object.
	 * @see #setValidationWarningErrorRecords
	 */
	public ValidationWarningErrorRecords getValidationWarningErrorRecords() {
		return validationWarningErrorRecords;
	}
	
	/**
	 * Sets the ValidationWarningErrorRecords business object.
	 * @param validationWarningErrorRecords the new value for the ValidationWarningErrorRecords business object.
	 * @see #getValidationWarningErrorRecords
	 */
	public void setValidationWarningErrorRecords(ValidationWarningErrorRecords validationWarningErrorRecords) {
		this.validationWarningErrorRecords = validationWarningErrorRecords;
	}

	/**
	 * Returns the ArchiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ArchiveDate presentation only field.
	 * @see #setArchiveDate
	 */
	public Date getArchiveDate()
	{
		return archiveDate;
	}
		
	/**
	 * Sets the ArchiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ArchiveDate presentation only field.
	 * @see #getArchiveDate
	 */
	public void setArchiveDate(Date value) {
		archiveDate = value;
	}

	/**
	 * Returns the ValidationErrorsProcessAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ValidationErrorsProcessAction presentation only field.
	 * @see #setValidationErrorsProcessAction
	 */
	public String getValidationErrorsProcessAction()
	{
		return validationErrorsProcessAction;
	}
		
	/**
	 * Sets the ValidationErrorsProcessAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ValidationErrorsProcessAction presentation only field.
	 * @see #getValidationErrorsProcessAction
	 */
	public void setValidationErrorsProcessAction(String value) {
		validationErrorsProcessAction = value;
	}

	/**
	 * Returns the AfterDeleteInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AfterDeleteInd presentation only field.
	 * @see #setAfterDeleteInd
	 */
	public boolean getAfterDeleteInd()
	{
		return afterDeleteInd;
	}
		
	/**
	 * Sets the AfterDeleteInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AfterDeleteInd presentation only field.
	 * @see #getAfterDeleteInd
	 */
	public void setAfterDeleteInd(boolean value) {
		afterDeleteInd = value;
	}

	/**
	 * Returns the IfOldTeamIdExist presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IfOldTeamIdExist presentation only field.
	 * @see #setIfOldTeamIdExist
	 */
	public boolean getIfOldTeamIdExist()
	{
		return ifOldTeamIdExist;
	}
		
	/**
	 * Sets the IfOldTeamIdExist presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IfOldTeamIdExist presentation only field.
	 * @see #getIfOldTeamIdExist
	 */
	public void setIfOldTeamIdExist(boolean value) {
		ifOldTeamIdExist = value;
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
	 * Returns the RequestedFromHistory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RequestedFromHistory presentation only field.
	 * @see #setRequestedFromHistory
	 */
	public boolean getRequestedFromHistory()
	{
		return requestedFromHistory;
	}
		
	/**
	 * Sets the RequestedFromHistory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RequestedFromHistory presentation only field.
	 * @see #getRequestedFromHistory
	 */
	public void setRequestedFromHistory(boolean value) {
		requestedFromHistory = value;
	}

	/**
	 * Returns the ProducerGp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerGp presentation only field.
	 * @see #setProducerGp
	 */
	public String getProducerGp()
	{
		return producerGp;
	}
		
	/**
	 * Sets the ProducerGp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerGp presentation only field.
	 * @see #getProducerGp
	 */
	public void setProducerGp(String value) {
		producerGp = value;
	}

	/**
	 * Returns the RestrictAccount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RestrictAccount presentation only field.
	 * @see #setRestrictAccount
	 */
	public boolean getRestrictAccount()
	{
		return restrictAccount;
	}
		
	/**
	 * Sets the RestrictAccount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RestrictAccount presentation only field.
	 * @see #getRestrictAccount
	 */
	public void setRestrictAccount(boolean value) {
		restrictAccount = value;
	}

	/**
	 * Returns the ProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessDate presentation only field.
	 * @see #setProcessDate
	 */
	public Date getProcessDate()
	{
		return processDate;
	}
		
	/**
	 * Sets the ProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessDate presentation only field.
	 * @see #getProcessDate
	 */
	public void setProcessDate(Date value) {
		processDate = value;
	}

	/**
	 * Returns the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OriginatorCode presentation only field.
	 * @see #setOriginatorCode
	 */
	public String getOriginatorCode()
	{
		return originatorCode;
	}
		
	/**
	 * Sets the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OriginatorCode presentation only field.
	 * @see #getOriginatorCode
	 */
	public void setOriginatorCode(String value) {
		originatorCode = value;
	}

	/**
	 * Returns the ReverseEvent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReverseEvent presentation only field.
	 * @see #setReverseEvent
	 */
	public boolean getReverseEvent()
	{
		return reverseEvent;
	}
		
	/**
	 * Sets the ReverseEvent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReverseEvent presentation only field.
	 * @see #getReverseEvent
	 */
	public void setReverseEvent(boolean value) {
		reverseEvent = value;
	}

	/**
	 * Returns the TeamIdChangeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TeamIdChangeInd presentation only field.
	 * @see #setTeamIdChangeInd
	 */
	public boolean getTeamIdChangeInd()
	{
		return teamIdChangeInd;
	}
		
	/**
	 * Sets the TeamIdChangeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TeamIdChangeInd presentation only field.
	 * @see #getTeamIdChangeInd
	 */
	public void setTeamIdChangeInd(boolean value) {
		teamIdChangeInd = value;
	}

	/**
	 * Returns the TeamId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TeamId presentation only field.
	 * @see #setTeamId
	 */
	public String getTeamId()
	{
		return teamId;
	}
		
	/**
	 * Sets the TeamId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TeamId presentation only field.
	 * @see #getTeamId
	 */
	public void setTeamId(String value) {
		teamId = value;
	}

	/**
	 * Returns the NewTeamId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewTeamId presentation only field.
	 * @see #setNewTeamId
	 */
	public String getNewTeamId()
	{
		return newTeamId;
	}
		
	/**
	 * Sets the NewTeamId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewTeamId presentation only field.
	 * @see #getNewTeamId
	 */
	public void setNewTeamId(String value) {
		newTeamId = value;
	}

	/**
	 * Returns the Role presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Role presentation only field.
	 * @see #setRole
	 */
	public String getRole()
	{
		return role;
	}
		
	/**
	 * Sets the Role presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Role presentation only field.
	 * @see #getRole
	 */
	public void setRole(String value) {
		role = value;
	}

	/**
	 * Returns the DisplayOrigProducers_Pending presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisplayOrigProducers_Pending presentation only field.
	 * @see #setDisplayOrigProducers_Pending
	 */
	public boolean getDisplayOrigProducers_Pending()
	{
		return displayOrigProducers_Pending;
	}
		
	/**
	 * Sets the DisplayOrigProducers_Pending presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisplayOrigProducers_Pending presentation only field.
	 * @see #getDisplayOrigProducers_Pending
	 */
	public void setDisplayOrigProducers_Pending(boolean value) {
		displayOrigProducers_Pending = value;
	}

	/**
	 * Returns the ProdRecAgentId1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId1 presentation only field.
	 * @see #setProdRecAgentId1
	 */
	public String getProdRecAgentId1()
	{
		return prodRecAgentId1;
	}
		
	/**
	 * Sets the ProdRecAgentId1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId1 presentation only field.
	 * @see #getProdRecAgentId1
	 */
	public void setProdRecAgentId1(String value) {
		prodRecAgentId1 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile1 presentation only field.
	 * @see #setProdRecAgentProfile1
	 */
	public String getProdRecAgentProfile1()
	{
		return prodRecAgentProfile1;
	}
		
	/**
	 * Sets the ProdRecAgentProfile1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile1 presentation only field.
	 * @see #getProdRecAgentProfile1
	 */
	public void setProdRecAgentProfile1(String value) {
		prodRecAgentProfile1 = value;
	}

	/**
	 * Returns the ProdRecAgentName1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName1 presentation only field.
	 * @see #setProdRecAgentName1
	 */
	public String getProdRecAgentName1()
	{
		return prodRecAgentName1;
	}
		
	/**
	 * Sets the ProdRecAgentName1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName1 presentation only field.
	 * @see #getProdRecAgentName1
	 */
	public void setProdRecAgentName1(String value) {
		prodRecAgentName1 = value;
	}

	/**
	 * Returns the CommFirstYear1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear1 presentation only field.
	 * @see #setCommFirstYear1
	 */
	public Double getCommFirstYear1()
	{
		return commFirstYear1;
	}
		
	/**
	 * Sets the CommFirstYear1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear1 presentation only field.
	 * @see #getCommFirstYear1
	 */
	public void setCommFirstYear1(Double value) {
		commFirstYear1 = value;
	}

	/**
	 * Returns the CommSplitRen1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen1 presentation only field.
	 * @see #setCommSplitRen1
	 */
	public Double getCommSplitRen1()
	{
		return commSplitRen1;
	}
		
	/**
	 * Sets the CommSplitRen1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen1 presentation only field.
	 * @see #getCommSplitRen1
	 */
	public void setCommSplitRen1(Double value) {
		commSplitRen1 = value;
	}

	/**
	 * Returns the ProdFirstYear1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear1 presentation only field.
	 * @see #setProdFirstYear1
	 */
	public Double getProdFirstYear1()
	{
		return prodFirstYear1;
	}
		
	/**
	 * Sets the ProdFirstYear1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear1 presentation only field.
	 * @see #getProdFirstYear1
	 */
	public void setProdFirstYear1(Double value) {
		prodFirstYear1 = value;
	}

	/**
	 * Returns the ProdSplitRen1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen1 presentation only field.
	 * @see #setProdSplitRen1
	 */
	public Double getProdSplitRen1()
	{
		return prodSplitRen1;
	}
		
	/**
	 * Sets the ProdSplitRen1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen1 presentation only field.
	 * @see #getProdSplitRen1
	 */
	public void setProdSplitRen1(Double value) {
		prodSplitRen1 = value;
	}

	/**
	 * Returns the ReplaceHierarchy1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy1 presentation only field.
	 * @see #setReplaceHierarchy1
	 */
	public boolean getReplaceHierarchy1()
	{
		return replaceHierarchy1;
	}
		
	/**
	 * Sets the ReplaceHierarchy1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy1 presentation only field.
	 * @see #getReplaceHierarchy1
	 */
	public void setReplaceHierarchy1(boolean value) {
		replaceHierarchy1 = value;
	}

	/**
	 * Returns the ProdRecAgentId2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId2 presentation only field.
	 * @see #setProdRecAgentId2
	 */
	public String getProdRecAgentId2()
	{
		return prodRecAgentId2;
	}
		
	/**
	 * Sets the ProdRecAgentId2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId2 presentation only field.
	 * @see #getProdRecAgentId2
	 */
	public void setProdRecAgentId2(String value) {
		prodRecAgentId2 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile2 presentation only field.
	 * @see #setProdRecAgentProfile2
	 */
	public String getProdRecAgentProfile2()
	{
		return prodRecAgentProfile2;
	}
		
	/**
	 * Sets the ProdRecAgentProfile2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile2 presentation only field.
	 * @see #getProdRecAgentProfile2
	 */
	public void setProdRecAgentProfile2(String value) {
		prodRecAgentProfile2 = value;
	}

	/**
	 * Returns the ProdRecAgentName2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName2 presentation only field.
	 * @see #setProdRecAgentName2
	 */
	public String getProdRecAgentName2()
	{
		return prodRecAgentName2;
	}
		
	/**
	 * Sets the ProdRecAgentName2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName2 presentation only field.
	 * @see #getProdRecAgentName2
	 */
	public void setProdRecAgentName2(String value) {
		prodRecAgentName2 = value;
	}

	/**
	 * Returns the CommFirstYear2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear2 presentation only field.
	 * @see #setCommFirstYear2
	 */
	public Double getCommFirstYear2()
	{
		return commFirstYear2;
	}
		
	/**
	 * Sets the CommFirstYear2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear2 presentation only field.
	 * @see #getCommFirstYear2
	 */
	public void setCommFirstYear2(Double value) {
		commFirstYear2 = value;
	}

	/**
	 * Returns the CommSplitRen2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen2 presentation only field.
	 * @see #setCommSplitRen2
	 */
	public Double getCommSplitRen2()
	{
		return commSplitRen2;
	}
		
	/**
	 * Sets the CommSplitRen2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen2 presentation only field.
	 * @see #getCommSplitRen2
	 */
	public void setCommSplitRen2(Double value) {
		commSplitRen2 = value;
	}

	/**
	 * Returns the ProdFirstYear2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear2 presentation only field.
	 * @see #setProdFirstYear2
	 */
	public Double getProdFirstYear2()
	{
		return prodFirstYear2;
	}
		
	/**
	 * Sets the ProdFirstYear2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear2 presentation only field.
	 * @see #getProdFirstYear2
	 */
	public void setProdFirstYear2(Double value) {
		prodFirstYear2 = value;
	}

	/**
	 * Returns the ProdSplitRen2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen2 presentation only field.
	 * @see #setProdSplitRen2
	 */
	public Double getProdSplitRen2()
	{
		return prodSplitRen2;
	}
		
	/**
	 * Sets the ProdSplitRen2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen2 presentation only field.
	 * @see #getProdSplitRen2
	 */
	public void setProdSplitRen2(Double value) {
		prodSplitRen2 = value;
	}

	/**
	 * Returns the ReplaceHierarchy2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy2 presentation only field.
	 * @see #setReplaceHierarchy2
	 */
	public boolean getReplaceHierarchy2()
	{
		return replaceHierarchy2;
	}
		
	/**
	 * Sets the ReplaceHierarchy2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy2 presentation only field.
	 * @see #getReplaceHierarchy2
	 */
	public void setReplaceHierarchy2(boolean value) {
		replaceHierarchy2 = value;
	}

	/**
	 * Returns the ProdRecAgentId3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId3 presentation only field.
	 * @see #setProdRecAgentId3
	 */
	public String getProdRecAgentId3()
	{
		return prodRecAgentId3;
	}
		
	/**
	 * Sets the ProdRecAgentId3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId3 presentation only field.
	 * @see #getProdRecAgentId3
	 */
	public void setProdRecAgentId3(String value) {
		prodRecAgentId3 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile3 presentation only field.
	 * @see #setProdRecAgentProfile3
	 */
	public String getProdRecAgentProfile3()
	{
		return prodRecAgentProfile3;
	}
		
	/**
	 * Sets the ProdRecAgentProfile3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile3 presentation only field.
	 * @see #getProdRecAgentProfile3
	 */
	public void setProdRecAgentProfile3(String value) {
		prodRecAgentProfile3 = value;
	}

	/**
	 * Returns the ProdRecAgentName3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName3 presentation only field.
	 * @see #setProdRecAgentName3
	 */
	public String getProdRecAgentName3()
	{
		return prodRecAgentName3;
	}
		
	/**
	 * Sets the ProdRecAgentName3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName3 presentation only field.
	 * @see #getProdRecAgentName3
	 */
	public void setProdRecAgentName3(String value) {
		prodRecAgentName3 = value;
	}

	/**
	 * Returns the CommFirstYear3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear3 presentation only field.
	 * @see #setCommFirstYear3
	 */
	public Double getCommFirstYear3()
	{
		return commFirstYear3;
	}
		
	/**
	 * Sets the CommFirstYear3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear3 presentation only field.
	 * @see #getCommFirstYear3
	 */
	public void setCommFirstYear3(Double value) {
		commFirstYear3 = value;
	}

	/**
	 * Returns the CommSplitRen3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen3 presentation only field.
	 * @see #setCommSplitRen3
	 */
	public Double getCommSplitRen3()
	{
		return commSplitRen3;
	}
		
	/**
	 * Sets the CommSplitRen3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen3 presentation only field.
	 * @see #getCommSplitRen3
	 */
	public void setCommSplitRen3(Double value) {
		commSplitRen3 = value;
	}

	/**
	 * Returns the ProdFirstYear3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear3 presentation only field.
	 * @see #setProdFirstYear3
	 */
	public Double getProdFirstYear3()
	{
		return prodFirstYear3;
	}
		
	/**
	 * Sets the ProdFirstYear3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear3 presentation only field.
	 * @see #getProdFirstYear3
	 */
	public void setProdFirstYear3(Double value) {
		prodFirstYear3 = value;
	}

	/**
	 * Returns the ProdSplitRen3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen3 presentation only field.
	 * @see #setProdSplitRen3
	 */
	public Double getProdSplitRen3()
	{
		return prodSplitRen3;
	}
		
	/**
	 * Sets the ProdSplitRen3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen3 presentation only field.
	 * @see #getProdSplitRen3
	 */
	public void setProdSplitRen3(Double value) {
		prodSplitRen3 = value;
	}

	/**
	 * Returns the ReplaceHierarchy3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy3 presentation only field.
	 * @see #setReplaceHierarchy3
	 */
	public boolean getReplaceHierarchy3()
	{
		return replaceHierarchy3;
	}
		
	/**
	 * Sets the ReplaceHierarchy3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy3 presentation only field.
	 * @see #getReplaceHierarchy3
	 */
	public void setReplaceHierarchy3(boolean value) {
		replaceHierarchy3 = value;
	}

	/**
	 * Returns the ProdRecAgentId4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId4 presentation only field.
	 * @see #setProdRecAgentId4
	 */
	public String getProdRecAgentId4()
	{
		return prodRecAgentId4;
	}
		
	/**
	 * Sets the ProdRecAgentId4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId4 presentation only field.
	 * @see #getProdRecAgentId4
	 */
	public void setProdRecAgentId4(String value) {
		prodRecAgentId4 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile4 presentation only field.
	 * @see #setProdRecAgentProfile4
	 */
	public String getProdRecAgentProfile4()
	{
		return prodRecAgentProfile4;
	}
		
	/**
	 * Sets the ProdRecAgentProfile4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile4 presentation only field.
	 * @see #getProdRecAgentProfile4
	 */
	public void setProdRecAgentProfile4(String value) {
		prodRecAgentProfile4 = value;
	}

	/**
	 * Returns the ProdRecAgentName4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName4 presentation only field.
	 * @see #setProdRecAgentName4
	 */
	public String getProdRecAgentName4()
	{
		return prodRecAgentName4;
	}
		
	/**
	 * Sets the ProdRecAgentName4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName4 presentation only field.
	 * @see #getProdRecAgentName4
	 */
	public void setProdRecAgentName4(String value) {
		prodRecAgentName4 = value;
	}

	/**
	 * Returns the CommFirstYear4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear4 presentation only field.
	 * @see #setCommFirstYear4
	 */
	public Double getCommFirstYear4()
	{
		return commFirstYear4;
	}
		
	/**
	 * Sets the CommFirstYear4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear4 presentation only field.
	 * @see #getCommFirstYear4
	 */
	public void setCommFirstYear4(Double value) {
		commFirstYear4 = value;
	}

	/**
	 * Returns the CommSplitRen4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen4 presentation only field.
	 * @see #setCommSplitRen4
	 */
	public Double getCommSplitRen4()
	{
		return commSplitRen4;
	}
		
	/**
	 * Sets the CommSplitRen4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen4 presentation only field.
	 * @see #getCommSplitRen4
	 */
	public void setCommSplitRen4(Double value) {
		commSplitRen4 = value;
	}

	/**
	 * Returns the ProdFirstYear4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear4 presentation only field.
	 * @see #setProdFirstYear4
	 */
	public Double getProdFirstYear4()
	{
		return prodFirstYear4;
	}
		
	/**
	 * Sets the ProdFirstYear4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear4 presentation only field.
	 * @see #getProdFirstYear4
	 */
	public void setProdFirstYear4(Double value) {
		prodFirstYear4 = value;
	}

	/**
	 * Returns the ProdSplitRen4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen4 presentation only field.
	 * @see #setProdSplitRen4
	 */
	public Double getProdSplitRen4()
	{
		return prodSplitRen4;
	}
		
	/**
	 * Sets the ProdSplitRen4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen4 presentation only field.
	 * @see #getProdSplitRen4
	 */
	public void setProdSplitRen4(Double value) {
		prodSplitRen4 = value;
	}

	/**
	 * Returns the ReplaceHierarchy4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy4 presentation only field.
	 * @see #setReplaceHierarchy4
	 */
	public boolean getReplaceHierarchy4()
	{
		return replaceHierarchy4;
	}
		
	/**
	 * Sets the ReplaceHierarchy4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy4 presentation only field.
	 * @see #getReplaceHierarchy4
	 */
	public void setReplaceHierarchy4(boolean value) {
		replaceHierarchy4 = value;
	}

	/**
	 * Returns the ProdRecAgentId5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId5 presentation only field.
	 * @see #setProdRecAgentId5
	 */
	public String getProdRecAgentId5()
	{
		return prodRecAgentId5;
	}
		
	/**
	 * Sets the ProdRecAgentId5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId5 presentation only field.
	 * @see #getProdRecAgentId5
	 */
	public void setProdRecAgentId5(String value) {
		prodRecAgentId5 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile5 presentation only field.
	 * @see #setProdRecAgentProfile5
	 */
	public String getProdRecAgentProfile5()
	{
		return prodRecAgentProfile5;
	}
		
	/**
	 * Sets the ProdRecAgentProfile5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile5 presentation only field.
	 * @see #getProdRecAgentProfile5
	 */
	public void setProdRecAgentProfile5(String value) {
		prodRecAgentProfile5 = value;
	}

	/**
	 * Returns the ProdRecAgentName5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName5 presentation only field.
	 * @see #setProdRecAgentName5
	 */
	public String getProdRecAgentName5()
	{
		return prodRecAgentName5;
	}
		
	/**
	 * Sets the ProdRecAgentName5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName5 presentation only field.
	 * @see #getProdRecAgentName5
	 */
	public void setProdRecAgentName5(String value) {
		prodRecAgentName5 = value;
	}

	/**
	 * Returns the CommFirstYear5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear5 presentation only field.
	 * @see #setCommFirstYear5
	 */
	public Double getCommFirstYear5()
	{
		return commFirstYear5;
	}
		
	/**
	 * Sets the CommFirstYear5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear5 presentation only field.
	 * @see #getCommFirstYear5
	 */
	public void setCommFirstYear5(Double value) {
		commFirstYear5 = value;
	}

	/**
	 * Returns the CommSplitRen5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen5 presentation only field.
	 * @see #setCommSplitRen5
	 */
	public Double getCommSplitRen5()
	{
		return commSplitRen5;
	}
		
	/**
	 * Sets the CommSplitRen5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen5 presentation only field.
	 * @see #getCommSplitRen5
	 */
	public void setCommSplitRen5(Double value) {
		commSplitRen5 = value;
	}

	/**
	 * Returns the ProdFirstYear5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear5 presentation only field.
	 * @see #setProdFirstYear5
	 */
	public Double getProdFirstYear5()
	{
		return prodFirstYear5;
	}
		
	/**
	 * Sets the ProdFirstYear5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear5 presentation only field.
	 * @see #getProdFirstYear5
	 */
	public void setProdFirstYear5(Double value) {
		prodFirstYear5 = value;
	}

	/**
	 * Returns the ProdSplitRen5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen5 presentation only field.
	 * @see #setProdSplitRen5
	 */
	public Double getProdSplitRen5()
	{
		return prodSplitRen5;
	}
		
	/**
	 * Sets the ProdSplitRen5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen5 presentation only field.
	 * @see #getProdSplitRen5
	 */
	public void setProdSplitRen5(Double value) {
		prodSplitRen5 = value;
	}

	/**
	 * Returns the ReplaceHierarchy5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy5 presentation only field.
	 * @see #setReplaceHierarchy5
	 */
	public boolean getReplaceHierarchy5()
	{
		return replaceHierarchy5;
	}
		
	/**
	 * Sets the ReplaceHierarchy5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy5 presentation only field.
	 * @see #getReplaceHierarchy5
	 */
	public void setReplaceHierarchy5(boolean value) {
		replaceHierarchy5 = value;
	}

	/**
	 * Returns the ProdRecAgentId6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId6 presentation only field.
	 * @see #setProdRecAgentId6
	 */
	public String getProdRecAgentId6()
	{
		return prodRecAgentId6;
	}
		
	/**
	 * Sets the ProdRecAgentId6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId6 presentation only field.
	 * @see #getProdRecAgentId6
	 */
	public void setProdRecAgentId6(String value) {
		prodRecAgentId6 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile6 presentation only field.
	 * @see #setProdRecAgentProfile6
	 */
	public String getProdRecAgentProfile6()
	{
		return prodRecAgentProfile6;
	}
		
	/**
	 * Sets the ProdRecAgentProfile6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile6 presentation only field.
	 * @see #getProdRecAgentProfile6
	 */
	public void setProdRecAgentProfile6(String value) {
		prodRecAgentProfile6 = value;
	}

	/**
	 * Returns the ProdRecAgentName6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName6 presentation only field.
	 * @see #setProdRecAgentName6
	 */
	public String getProdRecAgentName6()
	{
		return prodRecAgentName6;
	}
		
	/**
	 * Sets the ProdRecAgentName6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName6 presentation only field.
	 * @see #getProdRecAgentName6
	 */
	public void setProdRecAgentName6(String value) {
		prodRecAgentName6 = value;
	}

	/**
	 * Returns the CommFirstYear6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear6 presentation only field.
	 * @see #setCommFirstYear6
	 */
	public Double getCommFirstYear6()
	{
		return commFirstYear6;
	}
		
	/**
	 * Sets the CommFirstYear6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear6 presentation only field.
	 * @see #getCommFirstYear6
	 */
	public void setCommFirstYear6(Double value) {
		commFirstYear6 = value;
	}

	/**
	 * Returns the CommSplitRen6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen6 presentation only field.
	 * @see #setCommSplitRen6
	 */
	public Double getCommSplitRen6()
	{
		return commSplitRen6;
	}
		
	/**
	 * Sets the CommSplitRen6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen6 presentation only field.
	 * @see #getCommSplitRen6
	 */
	public void setCommSplitRen6(Double value) {
		commSplitRen6 = value;
	}

	/**
	 * Returns the ProdFirstYear6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear6 presentation only field.
	 * @see #setProdFirstYear6
	 */
	public Double getProdFirstYear6()
	{
		return prodFirstYear6;
	}
		
	/**
	 * Sets the ProdFirstYear6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear6 presentation only field.
	 * @see #getProdFirstYear6
	 */
	public void setProdFirstYear6(Double value) {
		prodFirstYear6 = value;
	}

	/**
	 * Returns the ProdSplitRen6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen6 presentation only field.
	 * @see #setProdSplitRen6
	 */
	public Double getProdSplitRen6()
	{
		return prodSplitRen6;
	}
		
	/**
	 * Sets the ProdSplitRen6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen6 presentation only field.
	 * @see #getProdSplitRen6
	 */
	public void setProdSplitRen6(Double value) {
		prodSplitRen6 = value;
	}

	/**
	 * Returns the ReplaceHierarchy6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy6 presentation only field.
	 * @see #setReplaceHierarchy6
	 */
	public boolean getReplaceHierarchy6()
	{
		return replaceHierarchy6;
	}
		
	/**
	 * Sets the ReplaceHierarchy6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy6 presentation only field.
	 * @see #getReplaceHierarchy6
	 */
	public void setReplaceHierarchy6(boolean value) {
		replaceHierarchy6 = value;
	}

	/**
	 * Returns the ProdRecAgentId7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId7 presentation only field.
	 * @see #setProdRecAgentId7
	 */
	public String getProdRecAgentId7()
	{
		return prodRecAgentId7;
	}
		
	/**
	 * Sets the ProdRecAgentId7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId7 presentation only field.
	 * @see #getProdRecAgentId7
	 */
	public void setProdRecAgentId7(String value) {
		prodRecAgentId7 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile7 presentation only field.
	 * @see #setProdRecAgentProfile7
	 */
	public String getProdRecAgentProfile7()
	{
		return prodRecAgentProfile7;
	}
		
	/**
	 * Sets the ProdRecAgentProfile7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile7 presentation only field.
	 * @see #getProdRecAgentProfile7
	 */
	public void setProdRecAgentProfile7(String value) {
		prodRecAgentProfile7 = value;
	}

	/**
	 * Returns the ProdRecAgentName7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName7 presentation only field.
	 * @see #setProdRecAgentName7
	 */
	public String getProdRecAgentName7()
	{
		return prodRecAgentName7;
	}
		
	/**
	 * Sets the ProdRecAgentName7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName7 presentation only field.
	 * @see #getProdRecAgentName7
	 */
	public void setProdRecAgentName7(String value) {
		prodRecAgentName7 = value;
	}

	/**
	 * Returns the CommFirstYear7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear7 presentation only field.
	 * @see #setCommFirstYear7
	 */
	public Double getCommFirstYear7()
	{
		return commFirstYear7;
	}
		
	/**
	 * Sets the CommFirstYear7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear7 presentation only field.
	 * @see #getCommFirstYear7
	 */
	public void setCommFirstYear7(Double value) {
		commFirstYear7 = value;
	}

	/**
	 * Returns the CommSplitRen7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen7 presentation only field.
	 * @see #setCommSplitRen7
	 */
	public Double getCommSplitRen7()
	{
		return commSplitRen7;
	}
		
	/**
	 * Sets the CommSplitRen7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen7 presentation only field.
	 * @see #getCommSplitRen7
	 */
	public void setCommSplitRen7(Double value) {
		commSplitRen7 = value;
	}

	/**
	 * Returns the ProdFirstYear7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear7 presentation only field.
	 * @see #setProdFirstYear7
	 */
	public Double getProdFirstYear7()
	{
		return prodFirstYear7;
	}
		
	/**
	 * Sets the ProdFirstYear7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear7 presentation only field.
	 * @see #getProdFirstYear7
	 */
	public void setProdFirstYear7(Double value) {
		prodFirstYear7 = value;
	}

	/**
	 * Returns the ProdSplitRen7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen7 presentation only field.
	 * @see #setProdSplitRen7
	 */
	public Double getProdSplitRen7()
	{
		return prodSplitRen7;
	}
		
	/**
	 * Sets the ProdSplitRen7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen7 presentation only field.
	 * @see #getProdSplitRen7
	 */
	public void setProdSplitRen7(Double value) {
		prodSplitRen7 = value;
	}

	/**
	 * Returns the ReplaceHierarchy7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy7 presentation only field.
	 * @see #setReplaceHierarchy7
	 */
	public boolean getReplaceHierarchy7()
	{
		return replaceHierarchy7;
	}
		
	/**
	 * Sets the ReplaceHierarchy7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy7 presentation only field.
	 * @see #getReplaceHierarchy7
	 */
	public void setReplaceHierarchy7(boolean value) {
		replaceHierarchy7 = value;
	}

	/**
	 * Returns the ProdRecAgentId8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId8 presentation only field.
	 * @see #setProdRecAgentId8
	 */
	public String getProdRecAgentId8()
	{
		return prodRecAgentId8;
	}
		
	/**
	 * Sets the ProdRecAgentId8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId8 presentation only field.
	 * @see #getProdRecAgentId8
	 */
	public void setProdRecAgentId8(String value) {
		prodRecAgentId8 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile8 presentation only field.
	 * @see #setProdRecAgentProfile8
	 */
	public String getProdRecAgentProfile8()
	{
		return prodRecAgentProfile8;
	}
		
	/**
	 * Sets the ProdRecAgentProfile8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile8 presentation only field.
	 * @see #getProdRecAgentProfile8
	 */
	public void setProdRecAgentProfile8(String value) {
		prodRecAgentProfile8 = value;
	}

	/**
	 * Returns the ProdRecAgentName8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName8 presentation only field.
	 * @see #setProdRecAgentName8
	 */
	public String getProdRecAgentName8()
	{
		return prodRecAgentName8;
	}
		
	/**
	 * Sets the ProdRecAgentName8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName8 presentation only field.
	 * @see #getProdRecAgentName8
	 */
	public void setProdRecAgentName8(String value) {
		prodRecAgentName8 = value;
	}

	/**
	 * Returns the CommFirstYear8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear8 presentation only field.
	 * @see #setCommFirstYear8
	 */
	public Double getCommFirstYear8()
	{
		return commFirstYear8;
	}
		
	/**
	 * Sets the CommFirstYear8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear8 presentation only field.
	 * @see #getCommFirstYear8
	 */
	public void setCommFirstYear8(Double value) {
		commFirstYear8 = value;
	}

	/**
	 * Returns the CommSplitRen8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen8 presentation only field.
	 * @see #setCommSplitRen8
	 */
	public Double getCommSplitRen8()
	{
		return commSplitRen8;
	}
		
	/**
	 * Sets the CommSplitRen8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen8 presentation only field.
	 * @see #getCommSplitRen8
	 */
	public void setCommSplitRen8(Double value) {
		commSplitRen8 = value;
	}

	/**
	 * Returns the ProdFirstYear8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear8 presentation only field.
	 * @see #setProdFirstYear8
	 */
	public Double getProdFirstYear8()
	{
		return prodFirstYear8;
	}
		
	/**
	 * Sets the ProdFirstYear8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear8 presentation only field.
	 * @see #getProdFirstYear8
	 */
	public void setProdFirstYear8(Double value) {
		prodFirstYear8 = value;
	}

	/**
	 * Returns the ProdSplitRen8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen8 presentation only field.
	 * @see #setProdSplitRen8
	 */
	public Double getProdSplitRen8()
	{
		return prodSplitRen8;
	}
		
	/**
	 * Sets the ProdSplitRen8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen8 presentation only field.
	 * @see #getProdSplitRen8
	 */
	public void setProdSplitRen8(Double value) {
		prodSplitRen8 = value;
	}

	/**
	 * Returns the ReplaceHierarchy8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy8 presentation only field.
	 * @see #setReplaceHierarchy8
	 */
	public boolean getReplaceHierarchy8()
	{
		return replaceHierarchy8;
	}
		
	/**
	 * Sets the ReplaceHierarchy8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy8 presentation only field.
	 * @see #getReplaceHierarchy8
	 */
	public void setReplaceHierarchy8(boolean value) {
		replaceHierarchy8 = value;
	}

	/**
	 * Returns the ProdRecAgentId9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId9 presentation only field.
	 * @see #setProdRecAgentId9
	 */
	public String getProdRecAgentId9()
	{
		return prodRecAgentId9;
	}
		
	/**
	 * Sets the ProdRecAgentId9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId9 presentation only field.
	 * @see #getProdRecAgentId9
	 */
	public void setProdRecAgentId9(String value) {
		prodRecAgentId9 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile9 presentation only field.
	 * @see #setProdRecAgentProfile9
	 */
	public String getProdRecAgentProfile9()
	{
		return prodRecAgentProfile9;
	}
		
	/**
	 * Sets the ProdRecAgentProfile9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile9 presentation only field.
	 * @see #getProdRecAgentProfile9
	 */
	public void setProdRecAgentProfile9(String value) {
		prodRecAgentProfile9 = value;
	}

	/**
	 * Returns the ProdRecAgentName9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName9 presentation only field.
	 * @see #setProdRecAgentName9
	 */
	public String getProdRecAgentName9()
	{
		return prodRecAgentName9;
	}
		
	/**
	 * Sets the ProdRecAgentName9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName9 presentation only field.
	 * @see #getProdRecAgentName9
	 */
	public void setProdRecAgentName9(String value) {
		prodRecAgentName9 = value;
	}

	/**
	 * Returns the CommFirstYear9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear9 presentation only field.
	 * @see #setCommFirstYear9
	 */
	public Double getCommFirstYear9()
	{
		return commFirstYear9;
	}
		
	/**
	 * Sets the CommFirstYear9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear9 presentation only field.
	 * @see #getCommFirstYear9
	 */
	public void setCommFirstYear9(Double value) {
		commFirstYear9 = value;
	}

	/**
	 * Returns the CommSplitRen9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen9 presentation only field.
	 * @see #setCommSplitRen9
	 */
	public Double getCommSplitRen9()
	{
		return commSplitRen9;
	}
		
	/**
	 * Sets the CommSplitRen9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen9 presentation only field.
	 * @see #getCommSplitRen9
	 */
	public void setCommSplitRen9(Double value) {
		commSplitRen9 = value;
	}

	/**
	 * Returns the ProdFirstYear9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear9 presentation only field.
	 * @see #setProdFirstYear9
	 */
	public Double getProdFirstYear9()
	{
		return prodFirstYear9;
	}
		
	/**
	 * Sets the ProdFirstYear9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear9 presentation only field.
	 * @see #getProdFirstYear9
	 */
	public void setProdFirstYear9(Double value) {
		prodFirstYear9 = value;
	}

	/**
	 * Returns the ProdSplitRen9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen9 presentation only field.
	 * @see #setProdSplitRen9
	 */
	public Double getProdSplitRen9()
	{
		return prodSplitRen9;
	}
		
	/**
	 * Sets the ProdSplitRen9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen9 presentation only field.
	 * @see #getProdSplitRen9
	 */
	public void setProdSplitRen9(Double value) {
		prodSplitRen9 = value;
	}

	/**
	 * Returns the ReplaceHierarchy9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy9 presentation only field.
	 * @see #setReplaceHierarchy9
	 */
	public boolean getReplaceHierarchy9()
	{
		return replaceHierarchy9;
	}
		
	/**
	 * Sets the ReplaceHierarchy9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy9 presentation only field.
	 * @see #getReplaceHierarchy9
	 */
	public void setReplaceHierarchy9(boolean value) {
		replaceHierarchy9 = value;
	}

	/**
	 * Returns the ProdRecAgentId10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId10 presentation only field.
	 * @see #setProdRecAgentId10
	 */
	public String getProdRecAgentId10()
	{
		return prodRecAgentId10;
	}
		
	/**
	 * Sets the ProdRecAgentId10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId10 presentation only field.
	 * @see #getProdRecAgentId10
	 */
	public void setProdRecAgentId10(String value) {
		prodRecAgentId10 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile10 presentation only field.
	 * @see #setProdRecAgentProfile10
	 */
	public String getProdRecAgentProfile10()
	{
		return prodRecAgentProfile10;
	}
		
	/**
	 * Sets the ProdRecAgentProfile10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile10 presentation only field.
	 * @see #getProdRecAgentProfile10
	 */
	public void setProdRecAgentProfile10(String value) {
		prodRecAgentProfile10 = value;
	}

	/**
	 * Returns the ProdRecAgentName10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName10 presentation only field.
	 * @see #setProdRecAgentName10
	 */
	public String getProdRecAgentName10()
	{
		return prodRecAgentName10;
	}
		
	/**
	 * Sets the ProdRecAgentName10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName10 presentation only field.
	 * @see #getProdRecAgentName10
	 */
	public void setProdRecAgentName10(String value) {
		prodRecAgentName10 = value;
	}

	/**
	 * Returns the CommFirstYear10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommFirstYear10 presentation only field.
	 * @see #setCommFirstYear10
	 */
	public Double getCommFirstYear10()
	{
		return commFirstYear10;
	}
		
	/**
	 * Sets the CommFirstYear10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommFirstYear10 presentation only field.
	 * @see #getCommFirstYear10
	 */
	public void setCommFirstYear10(Double value) {
		commFirstYear10 = value;
	}

	/**
	 * Returns the CommSplitRen10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommSplitRen10 presentation only field.
	 * @see #setCommSplitRen10
	 */
	public Double getCommSplitRen10()
	{
		return commSplitRen10;
	}
		
	/**
	 * Sets the CommSplitRen10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommSplitRen10 presentation only field.
	 * @see #getCommSplitRen10
	 */
	public void setCommSplitRen10(Double value) {
		commSplitRen10 = value;
	}

	/**
	 * Returns the ProdFirstYear10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdFirstYear10 presentation only field.
	 * @see #setProdFirstYear10
	 */
	public Double getProdFirstYear10()
	{
		return prodFirstYear10;
	}
		
	/**
	 * Sets the ProdFirstYear10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdFirstYear10 presentation only field.
	 * @see #getProdFirstYear10
	 */
	public void setProdFirstYear10(Double value) {
		prodFirstYear10 = value;
	}

	/**
	 * Returns the ProdSplitRen10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdSplitRen10 presentation only field.
	 * @see #setProdSplitRen10
	 */
	public Double getProdSplitRen10()
	{
		return prodSplitRen10;
	}
		
	/**
	 * Sets the ProdSplitRen10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdSplitRen10 presentation only field.
	 * @see #getProdSplitRen10
	 */
	public void setProdSplitRen10(Double value) {
		prodSplitRen10 = value;
	}

	/**
	 * Returns the ReplaceHierarchy10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy10 presentation only field.
	 * @see #setReplaceHierarchy10
	 */
	public boolean getReplaceHierarchy10()
	{
		return replaceHierarchy10;
	}
		
	/**
	 * Sets the ReplaceHierarchy10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy10 presentation only field.
	 * @see #getReplaceHierarchy10
	 */
	public void setReplaceHierarchy10(boolean value) {
		replaceHierarchy10 = value;
	}

	/**
	 * Returns the ProdRecCommSplit1st_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplit1st_Total presentation only field.
	 * @see #setProdRecCommSplit1st_Total
	 */
	public Double getProdRecCommSplit1st_Total()
	{
		return prodRecCommSplit1st_Total;
	}
		
	/**
	 * Sets the ProdRecCommSplit1st_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplit1st_Total presentation only field.
	 * @see #getProdRecCommSplit1st_Total
	 */
	public void setProdRecCommSplit1st_Total(Double value) {
		prodRecCommSplit1st_Total = value;
	}

	/**
	 * Returns the ProdRecCommSplitRen_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplitRen_Total presentation only field.
	 * @see #setProdRecCommSplitRen_Total
	 */
	public Double getProdRecCommSplitRen_Total()
	{
		return prodRecCommSplitRen_Total;
	}
		
	/**
	 * Sets the ProdRecCommSplitRen_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplitRen_Total presentation only field.
	 * @see #getProdRecCommSplitRen_Total
	 */
	public void setProdRecCommSplitRen_Total(Double value) {
		prodRecCommSplitRen_Total = value;
	}

	/**
	 * Returns the ProdRecProdSplit1st_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplit1st_Total presentation only field.
	 * @see #setProdRecProdSplit1st_Total
	 */
	public Double getProdRecProdSplit1st_Total()
	{
		return prodRecProdSplit1st_Total;
	}
		
	/**
	 * Sets the ProdRecProdSplit1st_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplit1st_Total presentation only field.
	 * @see #getProdRecProdSplit1st_Total
	 */
	public void setProdRecProdSplit1st_Total(Double value) {
		prodRecProdSplit1st_Total = value;
	}

	/**
	 * Returns the ProdRecProdSplitRen_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplitRen_Total presentation only field.
	 * @see #setProdRecProdSplitRen_Total
	 */
	public Double getProdRecProdSplitRen_Total()
	{
		return prodRecProdSplitRen_Total;
	}
		
	/**
	 * Sets the ProdRecProdSplitRen_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplitRen_Total presentation only field.
	 * @see #getProdRecProdSplitRen_Total
	 */
	public void setProdRecProdSplitRen_Total(Double value) {
		prodRecProdSplitRen_Total = value;
	}

	/**
	 * Returns the WarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WarningMsg presentation only field.
	 * @see #setWarningMsg
	 */
	public String getWarningMsg()
	{
		return warningMsg;
	}
		
	/**
	 * Sets the WarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WarningMsg presentation only field.
	 * @see #getWarningMsg
	 */
	public void setWarningMsg(String value) {
		warningMsg = value;
	}

	/**
	 * Returns the IsValidationErrorsWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsValidationErrorsWarningMessageDialogVisible presentation only field.
	 * @see #setIsValidationErrorsWarningMessageDialogVisible
	 */
	public boolean getIsValidationErrorsWarningMessageDialogVisible()
	{
		return isValidationErrorsWarningMessageDialogVisible;
	}
		
	/**
	 * Sets the IsValidationErrorsWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsValidationErrorsWarningMessageDialogVisible presentation only field.
	 * @see #getIsValidationErrorsWarningMessageDialogVisible
	 */
	public void setIsValidationErrorsWarningMessageDialogVisible(boolean value) {
		isValidationErrorsWarningMessageDialogVisible = value;
	}

	/**
	 * Returns the RealTimewarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RealTimewarningMsg presentation only field.
	 * @see #setRealTimewarningMsg
	 */
	public String getRealTimewarningMsg()
	{
		return realTimewarningMsg;
	}
		
	/**
	 * Sets the RealTimewarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RealTimewarningMsg presentation only field.
	 * @see #getRealTimewarningMsg
	 */
	public void setRealTimewarningMsg(String value) {
		realTimewarningMsg = value;
	}

	/**
	 * Returns the IsRealtimeValidationErrorsWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsRealtimeValidationErrorsWarningMessageDialogVisible presentation only field.
	 * @see #setIsRealtimeValidationErrorsWarningMessageDialogVisible
	 */
	public boolean getIsRealtimeValidationErrorsWarningMessageDialogVisible()
	{
		return isRealtimeValidationErrorsWarningMessageDialogVisible;
	}
		
	/**
	 * Sets the IsRealtimeValidationErrorsWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsRealtimeValidationErrorsWarningMessageDialogVisible presentation only field.
	 * @see #getIsRealtimeValidationErrorsWarningMessageDialogVisible
	 */
	public void setIsRealtimeValidationErrorsWarningMessageDialogVisible(boolean value) {
		isRealtimeValidationErrorsWarningMessageDialogVisible = value;
	}

	/**
	 * Returns the RealTimeErrwarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RealTimeErrwarningMsg presentation only field.
	 * @see #setRealTimeErrwarningMsg
	 */
	public String getRealTimeErrwarningMsg()
	{
		return realTimeErrwarningMsg;
	}
		
	/**
	 * Sets the RealTimeErrwarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RealTimeErrwarningMsg presentation only field.
	 * @see #getRealTimeErrwarningMsg
	 */
	public void setRealTimeErrwarningMsg(String value) {
		realTimeErrwarningMsg = value;
	}

	/**
	 * Returns the IsRealtimeValidationWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsRealtimeValidationWarningMessageDialogVisible presentation only field.
	 * @see #setIsRealtimeValidationWarningMessageDialogVisible
	 */
	public boolean getIsRealtimeValidationWarningMessageDialogVisible()
	{
		return isRealtimeValidationWarningMessageDialogVisible;
	}
		
	/**
	 * Sets the IsRealtimeValidationWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsRealtimeValidationWarningMessageDialogVisible presentation only field.
	 * @see #getIsRealtimeValidationWarningMessageDialogVisible
	 */
	public void setIsRealtimeValidationWarningMessageDialogVisible(boolean value) {
		isRealtimeValidationWarningMessageDialogVisible = value;
	}

	/**
	 * Returns the ValidationErrorsSelectedAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ValidationErrorsSelectedAction presentation only field.
	 * @see #setValidationErrorsSelectedAction
	 */
	public String getValidationErrorsSelectedAction()
	{
		return validationErrorsSelectedAction;
	}
		
	/**
	 * Sets the ValidationErrorsSelectedAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ValidationErrorsSelectedAction presentation only field.
	 * @see #getValidationErrorsSelectedAction
	 */
	public void setValidationErrorsSelectedAction(String value) {
		validationErrorsSelectedAction = value;
	}

	/**
	 * Returns the ErrorMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ErrorMsg presentation only field.
	 * @see #setErrorMsg
	 */
	public String getErrorMsg()
	{
		return errorMsg;
	}
		
	/**
	 * Sets the ErrorMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ErrorMsg presentation only field.
	 * @see #getErrorMsg
	 */
	public void setErrorMsg(String value) {
		errorMsg = value;
	}

	/**
	 * Returns the IsValidationErrorsMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsValidationErrorsMessageDialogVisible presentation only field.
	 * @see #setIsValidationErrorsMessageDialogVisible
	 */
	public boolean getIsValidationErrorsMessageDialogVisible()
	{
		return isValidationErrorsMessageDialogVisible;
	}
		
	/**
	 * Sets the IsValidationErrorsMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsValidationErrorsMessageDialogVisible presentation only field.
	 * @see #getIsValidationErrorsMessageDialogVisible
	 */
	public void setIsValidationErrorsMessageDialogVisible(boolean value) {
		isValidationErrorsMessageDialogVisible = value;
	}

	/**
	 * Returns the IsValidationWarningErrorRecordsDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsValidationWarningErrorRecordsDialogVisible presentation only field.
	 * @see #setIsValidationWarningErrorRecordsDialogVisible
	 */
	public boolean getIsValidationWarningErrorRecordsDialogVisible()
	{
		return isValidationWarningErrorRecordsDialogVisible;
	}
		
	/**
	 * Sets the IsValidationWarningErrorRecordsDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsValidationWarningErrorRecordsDialogVisible presentation only field.
	 * @see #getIsValidationWarningErrorRecordsDialogVisible
	 */
	public void setIsValidationWarningErrorRecordsDialogVisible(boolean value) {
		isValidationWarningErrorRecordsDialogVisible = value;
	}

	/**
	 * Returns the ProcessAs presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessAs presentation only field.
	 * @see #setProcessAs
	 */
	public String getProcessAs()
	{
		return processAs;
	}
		
	/**
	 * Sets the ProcessAs presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessAs presentation only field.
	 * @see #getProcessAs
	 */
	public void setProcessAs(String value) {
		processAs = value;
	}



    /**
	 * Returns the JSF UI component for the ProducerGroupRecordsProducerGroupsProducerRecord table.
	 * @return the JSF UI component for the ProducerGroupRecordsProducerGroupsProducerRecord table.
	 */
	public CustomHtmlDataTable getProducerGroupRecordsProducerGroupsProducerRecordTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ProducerGroupRecordsProducerGroupsProducerRecord"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getProducerGroupRecordsProducerGroupsProducerRecordColumnClasses()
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

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	private String producerGroupRecordsProducerGroupsProducerRecordSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProducerGroupRecordsProducerGroupsProducerRecord table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProducerGroupRecordsProducerGroupsProducerRecordSelectedRows
	 */
		public String getProducerGroupRecordsProducerGroupsProducerRecordSelectedRows() {
		return producerGroupRecordsProducerGroupsProducerRecordSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void producerGroupRecordsProducerGroupsProducerRecordClearSelectedRows(ActionEvent e) {
		//producerGroupRecordsProducerGroupsProducerRecordSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProducerGroupRecordsProducerGroupsProducerRecord table. 
	 * @param value the new selected rows.
	 * @see #getProducerGroupRecordsProducerGroupsProducerRecordSelectedRows
	 */
	public void setProducerGroupRecordsProducerGroupsProducerRecordSelectedRows(String value) {
		producerGroupRecordsProducerGroupsProducerRecordSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table producerGroupRecordsProducerGroupsProducerRecord.
	 * @return the selected object from table producerGroupRecordsProducerGroupsProducerRecord.
	 */
	protected ProducerGroupRecordsProducerGroupsProducerRecord getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProducerGroupRecordsProducerGroupsProducerRecordSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProducerGroupRecordsProducerGroupsProducerRecord) producerGroupRecordsProducerGroupsProducerRecordTableModel.get(Integer.parseInt(rowIndex));
	}

	private int producerGroupRecordsProducerGroupsProducerRecordDataScrollerPage = 1;
    
    public int getProducerGroupRecordsProducerGroupsProducerRecordDataScrollerPage() {
    	return producerGroupRecordsProducerGroupsProducerRecordDataScrollerPage;
    }
    
    public void setProducerGroupRecordsProducerGroupsProducerRecordDataScrollerPage(int page) {
    	this.producerGroupRecordsProducerGroupsProducerRecordDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void producerGroupRecordsProducerGroupsProducerRecordDataClearSelectedPage() {
    	producerGroupRecordsProducerGroupsProducerRecordDataScrollerPage = 1;
    }
    
    /**
     *	Set the ProducerGroupRecordsProducerGroupsProducerRecordDataScroller to the last page.
     */
    public void setProducerGroupRecordsProducerGroupsProducerRecordDataScrollerToLastPage()
    {
    	getProducerGroupRecordsProducerGroupsProducerRecordTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportProducerGroupRecordsProducerGroupsProducerRecordData()
	{
		return "";
	}



	
	/**
	 * Sorter for producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	protected SortHelper producerGroupRecordsProducerGroupsProducerRecordSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProducerGroupRecordsProducerGroupsProducerRecord table.
	 * @return the SortHelper object for the ProducerGroupRecordsProducerGroupsProducerRecord table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProducerGroupRecordsProducerGroupsProducerRecordSorter() {
		return producerGroupRecordsProducerGroupsProducerRecordSorter;
	}
	
    /**
	 * Data model for producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	protected List producerGroupRecordsProducerGroupsProducerRecordTableModel = null;

    /**
	 * Returns the data model for the producerGroupRecordsProducerGroupsProducerRecord table.
	 * @return the data model for the producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	public List getProducerGroupRecordsProducerGroupsProducerRecordTableModel()
	{	
		List valuesBO = getProducerGroupRecordsProducerGroups().getProducerGroupRecordsProducerGroupsProducerRecord();

		// Build a new list so sorting doesn't affect business object.
		producerGroupRecordsProducerGroupsProducerRecordTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			producerGroupRecordsProducerGroupsProducerRecordTableModel.add(valuesBO.get(i));
		}

		// Sort list
		producerGroupRecordsProducerGroupsProducerRecordSorter.sort(producerGroupRecordsProducerGroupsProducerRecordTableModel);

		return producerGroupRecordsProducerGroupsProducerRecordTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the ValidationWarningErrorRecordsErrorDataArea table.
	 * @return the JSF UI component for the ValidationWarningErrorRecordsErrorDataArea table.
	 */
	public CustomHtmlDataTable getValidationWarningErrorRecordsErrorDataAreaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ValidationWarningErrorRecordsErrorDataArea"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getValidationWarningErrorRecordsErrorDataAreaColumnClasses()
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

	private int validationWarningErrorRecordsErrorDataAreaDataScrollerPage = 1;
    
    public int getValidationWarningErrorRecordsErrorDataAreaDataScrollerPage() {
    	return validationWarningErrorRecordsErrorDataAreaDataScrollerPage;
    }
    
    public void setValidationWarningErrorRecordsErrorDataAreaDataScrollerPage(int page) {
    	this.validationWarningErrorRecordsErrorDataAreaDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void validationWarningErrorRecordsErrorDataAreaDataClearSelectedPage() {
    	validationWarningErrorRecordsErrorDataAreaDataScrollerPage = 1;
    }
    
    /**
     *	Set the ValidationWarningErrorRecordsErrorDataAreaDataScroller to the last page.
     */
    public void setValidationWarningErrorRecordsErrorDataAreaDataScrollerToLastPage()
    {
    	getValidationWarningErrorRecordsErrorDataAreaTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportValidationWarningErrorRecordsErrorDataAreaData()
	{
		return "";
	}



	
	/**
	 * Sorter for validationWarningErrorRecordsErrorDataArea table.
	 */
	protected SortHelper validationWarningErrorRecordsErrorDataAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ValidationWarningErrorRecordsErrorDataArea table.
	 * @return the SortHelper object for the ValidationWarningErrorRecordsErrorDataArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getValidationWarningErrorRecordsErrorDataAreaSorter() {
		return validationWarningErrorRecordsErrorDataAreaSorter;
	}
	
    /**
	 * Data model for validationWarningErrorRecordsErrorDataArea table.
	 */
	protected List validationWarningErrorRecordsErrorDataAreaTableModel = null;

    /**
	 * Returns the data model for the validationWarningErrorRecordsErrorDataArea table.
	 * @return the data model for the validationWarningErrorRecordsErrorDataArea table.
	 */
	public List getValidationWarningErrorRecordsErrorDataAreaTableModel()
	{	
		List valuesBO = getValidationWarningErrorRecords().getValidationWarningErrorRecordsErrorDataArea();

		// Build a new list so sorting doesn't affect business object.
		validationWarningErrorRecordsErrorDataAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			validationWarningErrorRecordsErrorDataAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		validationWarningErrorRecordsErrorDataAreaSorter.sort(validationWarningErrorRecordsErrorDataAreaTableModel);

		return validationWarningErrorRecordsErrorDataAreaTableModel;
	}
	

	/**
	 * Build list of choices for role.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRoleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RoleCode");
	}
	/**
	 * Build list of choices for validationErrorsSelectedAction.
	 * @return the list of choices.
	 */
	public List<SelectItem> getValidationErrorsSelectedActionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ValidationProcessAction");
	}
	/**
	 * Build list of choices for processAs.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProcessAsOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RealTimeAction");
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
     * Callback that can be overridden to perform special
     * processing after a successful event.
     *
     * @exception BusinessException Thrown if a failure occurs 
     *            during processing. 
     */
    @Override
    protected void onSuccessfulEvent() 
        throws BusinessException
    {
        super.onSuccessfulEvent();

        PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
        PPlusNavigationHistory navigationHistory = sessionData.getNavigationHistory();

        if (navigationHistory.isReturnToPendingEventsApplicable())
		{
			PendingEventsCustomBackingBean pendingEventsBean = (PendingEventsCustomBackingBean) FacesUtils.getManagedBean("PendingEventsBackingBean");
			if (pendingEventsBean != null)
				pendingEventsBean.scheduleEventListRefresh();
		}

        if (navigationHistory.isReturnToErrorEventsApplicable())
		{
			ErrorEventsCustomBackingBean errorEventsBean = (ErrorEventsCustomBackingBean) FacesUtils.getManagedBean("ErrorEventsBackingBean");
			if (errorEventsBean != null)
				errorEventsBean.scheduleEventListRefresh();
		}
    }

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