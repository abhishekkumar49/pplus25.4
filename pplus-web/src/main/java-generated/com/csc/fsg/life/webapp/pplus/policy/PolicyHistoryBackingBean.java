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
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModel;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.PolhistValidationModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_AdvanceModelImpl;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyHistoryService;

/**
 * Basic backing bean for the PolicyHistory event.
 */
@SuppressWarnings("unused")
public class PolicyHistoryBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PolicyHistory";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** List supporting table for object PolHistPremiumModel. */
	protected List polHistPremiumModel = new ArrayList();

	/** List supporting table for object AgthistModel. */
	protected List agthistModel = new ArrayList();

	/** List supporting table for object PolhistValidationModel. */
	protected List polhistValidationModel = new ArrayList();

	/** Presentation only field for property archiveDate. */
	protected Date archiveDate;

	
	/** Presentation only field for property hasValidationErrors. */
	protected boolean hasValidationErrors;

	
	/** Presentation only field for property searchType. */
	protected String searchType;

	
	/** Presentation only field for property coverageSeqCode. */
	protected String coverageSeqCode;

	
	/** Presentation only field for property dateSearchType. */
	protected String dateSearchType;

	
	/** Presentation only field for property events. */
	protected String events;

	
	/** Presentation only field for property startDate. */
	protected Date startDate;

	
	/** Presentation only field for property endDate. */
	protected Date endDate;

	
	/** Presentation only field for property scrollInstruction. */
	protected String scrollInstruction;

	
	/** Presentation only field for property showReversals. */
	protected boolean showReversals;

	
	/** Presentation only field for property processDate. */
	protected Date processDate;

	
	/** Presentation only field for property issueState. */
	protected String issueState;

	
	/** Presentation only field for property effectiveDate. */
	protected Date effectiveDate;

	
	/** Presentation only field for property coverageSequenceNo. */
	protected String coverageSequenceNo;

	
	/** Presentation only field for property trxCode. */
	protected String trxCode;

	
	/** Presentation only field for property planCode. */
	protected String planCode;

	
	/** Presentation only field for property trxAmount. */
	protected Double trxAmount;

	
	/** Presentation only field for property booleanReversalCode. */
	protected boolean booleanReversalCode;

	
	/** Presentation only field for property basisAmount. */
	protected Double basisAmount;

	
	/** Presentation only field for property fileCode. */
	protected String fileCode;

	
	/** Presentation only field for property admnPostNumber. */
	protected String admnPostNumber;

	
	/** Presentation only field for property reversalFileCode. */
	protected Long reversalFileCode;

	
	/** Presentation only field for property fundNumber. */
	protected String fundNumber;

	
	/** Presentation only field for property ten35Ind. */
	protected String ten35Ind;

	
	/** Presentation only field for property advanceBasics. */
	protected Double advanceBasics;

	
	/** Presentation only field for property addInCommVar. */
	protected String addInCommVar;

	
	/** Presentation only field for property targetBasicForAdvance. */
	protected Double targetBasicForAdvance;

	
	/** Presentation only field for property numberOfLives. */
	protected String numberOfLives;

	
	/** Presentation only field for property premiumBasicsForAdvance. */
	protected Double premiumBasicsForAdvance;

	
	/** Presentation only field for property contraPremiumInd. */
	protected String contraPremiumInd;

	
	/** Presentation only field for property mipBasicsForAdvance. */
	protected Double mipBasicsForAdvance;

	
	/** Presentation only field for property insuredLastName. */
	protected String insuredLastName;

	
	/** Presentation only field for property isValidationErrorInfoDialogVisible. */
	protected boolean isValidationErrorInfoDialogVisible;

	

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
		searchType = SelectHelper.getDefaultValue(getUserContext(), "ProducerHistorySearchOptions");
		dateSearchType = SelectHelper.getDefaultValue(getUserContext(), "PendingPaySearchDateOptions");
		events = SelectHelper.getDefaultValue(getUserContext(), "TrxCode");
		setInitialized(true);	
	}

	/**
	 * Gets the PolicyHistoryService business service.
	 * @return The service.
	 */
	public PolicyHistoryService getPolicyHistoryService() {
		return (PolicyHistoryService)getService("policyHistoryService");
	}

	/**
	 * Returns the list of PolHistPremiumModel objects. 
	 * @return the list of PolHistPremiumModel objects. 
	 */
	public List getPolHistPremiumModel() {
		return polHistPremiumModel;
	}

	/**
	 * Returns the list of AgthistModel objects. 
	 * @return the list of AgthistModel objects. 
	 */
	public List getAgthistModel() {
		return agthistModel;
	}

	/**
	 * Returns the list of PolhistValidationModel objects. 
	 * @return the list of PolhistValidationModel objects. 
	 */
	public List getPolhistValidationModel() {
		return polhistValidationModel;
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
	 * Returns the HasValidationErrors presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HasValidationErrors presentation only field.
	 * @see #setHasValidationErrors
	 */
	public boolean getHasValidationErrors()
	{
		return hasValidationErrors;
	}
		
	/**
	 * Sets the HasValidationErrors presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HasValidationErrors presentation only field.
	 * @see #getHasValidationErrors
	 */
	public void setHasValidationErrors(boolean value) {
		hasValidationErrors = value;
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
	 * Returns the CoverageSeqCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CoverageSeqCode presentation only field.
	 * @see #setCoverageSeqCode
	 */
	public String getCoverageSeqCode()
	{
		return coverageSeqCode;
	}
		
	/**
	 * Sets the CoverageSeqCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CoverageSeqCode presentation only field.
	 * @see #getCoverageSeqCode
	 */
	public void setCoverageSeqCode(String value) {
		coverageSeqCode = value;
	}

	/**
	 * Returns the DateSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DateSearchType presentation only field.
	 * @see #setDateSearchType
	 */
	public String getDateSearchType()
	{
		return dateSearchType;
	}
		
	/**
	 * Sets the DateSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DateSearchType presentation only field.
	 * @see #getDateSearchType
	 */
	public void setDateSearchType(String value) {
		dateSearchType = value;
	}

	/**
	 * Returns the Events presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Events presentation only field.
	 * @see #setEvents
	 */
	public String getEvents()
	{
		return events;
	}
		
	/**
	 * Sets the Events presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Events presentation only field.
	 * @see #getEvents
	 */
	public void setEvents(String value) {
		events = value;
	}

	/**
	 * Returns the StartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartDate presentation only field.
	 * @see #setStartDate
	 */
	public Date getStartDate()
	{
		return startDate;
	}
		
	/**
	 * Sets the StartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartDate presentation only field.
	 * @see #getStartDate
	 */
	public void setStartDate(Date value) {
		startDate = value;
	}

	/**
	 * Returns the EndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EndDate presentation only field.
	 * @see #setEndDate
	 */
	public Date getEndDate()
	{
		return endDate;
	}
		
	/**
	 * Sets the EndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EndDate presentation only field.
	 * @see #getEndDate
	 */
	public void setEndDate(Date value) {
		endDate = value;
	}

	/**
	 * Returns the ScrollInstruction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ScrollInstruction presentation only field.
	 * @see #setScrollInstruction
	 */
	public String getScrollInstruction()
	{
		return scrollInstruction;
	}
		
	/**
	 * Sets the ScrollInstruction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ScrollInstruction presentation only field.
	 * @see #getScrollInstruction
	 */
	public void setScrollInstruction(String value) {
		scrollInstruction = value;
	}

	/**
	 * Returns the ShowReversals presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ShowReversals presentation only field.
	 * @see #setShowReversals
	 */
	public boolean getShowReversals()
	{
		return showReversals;
	}
		
	/**
	 * Sets the ShowReversals presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ShowReversals presentation only field.
	 * @see #getShowReversals
	 */
	public void setShowReversals(boolean value) {
		showReversals = value;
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
	 * Returns the IssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IssueState presentation only field.
	 * @see #setIssueState
	 */
	public String getIssueState()
	{
		return issueState;
	}
		
	/**
	 * Sets the IssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IssueState presentation only field.
	 * @see #getIssueState
	 */
	public void setIssueState(String value) {
		issueState = value;
	}

	/**
	 * Returns the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffectiveDate presentation only field.
	 * @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return effectiveDate;
	}
		
	/**
	 * Sets the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffectiveDate presentation only field.
	 * @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value) {
		effectiveDate = value;
	}

	/**
	 * Returns the CoverageSequenceNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CoverageSequenceNo presentation only field.
	 * @see #setCoverageSequenceNo
	 */
	public String getCoverageSequenceNo()
	{
		return coverageSequenceNo;
	}
		
	/**
	 * Sets the CoverageSequenceNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CoverageSequenceNo presentation only field.
	 * @see #getCoverageSequenceNo
	 */
	public void setCoverageSequenceNo(String value) {
		coverageSequenceNo = value;
	}

	/**
	 * Returns the TrxCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TrxCode presentation only field.
	 * @see #setTrxCode
	 */
	public String getTrxCode()
	{
		return trxCode;
	}
		
	/**
	 * Sets the TrxCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TrxCode presentation only field.
	 * @see #getTrxCode
	 */
	public void setTrxCode(String value) {
		trxCode = value;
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
	 * Returns the TrxAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TrxAmount presentation only field.
	 * @see #setTrxAmount
	 */
	public Double getTrxAmount()
	{
		return trxAmount;
	}
		
	/**
	 * Sets the TrxAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TrxAmount presentation only field.
	 * @see #getTrxAmount
	 */
	public void setTrxAmount(Double value) {
		trxAmount = value;
	}

	/**
	 * Returns the BooleanReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BooleanReversalCode presentation only field.
	 * @see #setBooleanReversalCode
	 */
	public boolean getBooleanReversalCode()
	{
		return booleanReversalCode;
	}
		
	/**
	 * Sets the BooleanReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BooleanReversalCode presentation only field.
	 * @see #getBooleanReversalCode
	 */
	public void setBooleanReversalCode(boolean value) {
		booleanReversalCode = value;
	}

	/**
	 * Returns the BasisAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BasisAmount presentation only field.
	 * @see #setBasisAmount
	 */
	public Double getBasisAmount()
	{
		return basisAmount;
	}
		
	/**
	 * Sets the BasisAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BasisAmount presentation only field.
	 * @see #getBasisAmount
	 */
	public void setBasisAmount(Double value) {
		basisAmount = value;
	}

	/**
	 * Returns the FileCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FileCode presentation only field.
	 * @see #setFileCode
	 */
	public String getFileCode()
	{
		return fileCode;
	}
		
	/**
	 * Sets the FileCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FileCode presentation only field.
	 * @see #getFileCode
	 */
	public void setFileCode(String value) {
		fileCode = value;
	}

	/**
	 * Returns the AdmnPostNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdmnPostNumber presentation only field.
	 * @see #setAdmnPostNumber
	 */
	public String getAdmnPostNumber()
	{
		return admnPostNumber;
	}
		
	/**
	 * Sets the AdmnPostNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdmnPostNumber presentation only field.
	 * @see #getAdmnPostNumber
	 */
	public void setAdmnPostNumber(String value) {
		admnPostNumber = value;
	}

	/**
	 * Returns the ReversalFileCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReversalFileCode presentation only field.
	 * @see #setReversalFileCode
	 */
	public Long getReversalFileCode()
	{
		return reversalFileCode;
	}
		
	/**
	 * Sets the ReversalFileCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReversalFileCode presentation only field.
	 * @see #getReversalFileCode
	 */
	public void setReversalFileCode(Long value) {
		reversalFileCode = value;
	}

	/**
	 * Returns the FundNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FundNumber presentation only field.
	 * @see #setFundNumber
	 */
	public String getFundNumber()
	{
		return fundNumber;
	}
		
	/**
	 * Sets the FundNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FundNumber presentation only field.
	 * @see #getFundNumber
	 */
	public void setFundNumber(String value) {
		fundNumber = value;
	}

	/**
	 * Returns the Ten35Ind presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Ten35Ind presentation only field.
	 * @see #setTen35Ind
	 */
	public String getTen35Ind()
	{
		return ten35Ind;
	}
		
	/**
	 * Sets the Ten35Ind presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Ten35Ind presentation only field.
	 * @see #getTen35Ind
	 */
	public void setTen35Ind(String value) {
		ten35Ind = value;
	}

	/**
	 * Returns the AdvanceBasics presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvanceBasics presentation only field.
	 * @see #setAdvanceBasics
	 */
	public Double getAdvanceBasics()
	{
		return advanceBasics;
	}
		
	/**
	 * Sets the AdvanceBasics presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvanceBasics presentation only field.
	 * @see #getAdvanceBasics
	 */
	public void setAdvanceBasics(Double value) {
		advanceBasics = value;
	}

	/**
	 * Returns the AddInCommVar presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddInCommVar presentation only field.
	 * @see #setAddInCommVar
	 */
	public String getAddInCommVar()
	{
		return addInCommVar;
	}
		
	/**
	 * Sets the AddInCommVar presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddInCommVar presentation only field.
	 * @see #getAddInCommVar
	 */
	public void setAddInCommVar(String value) {
		addInCommVar = value;
	}

	/**
	 * Returns the TargetBasicForAdvance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TargetBasicForAdvance presentation only field.
	 * @see #setTargetBasicForAdvance
	 */
	public Double getTargetBasicForAdvance()
	{
		return targetBasicForAdvance;
	}
		
	/**
	 * Sets the TargetBasicForAdvance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TargetBasicForAdvance presentation only field.
	 * @see #getTargetBasicForAdvance
	 */
	public void setTargetBasicForAdvance(Double value) {
		targetBasicForAdvance = value;
	}

	/**
	 * Returns the NumberOfLives presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NumberOfLives presentation only field.
	 * @see #setNumberOfLives
	 */
	public String getNumberOfLives()
	{
		return numberOfLives;
	}
		
	/**
	 * Sets the NumberOfLives presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NumberOfLives presentation only field.
	 * @see #getNumberOfLives
	 */
	public void setNumberOfLives(String value) {
		numberOfLives = value;
	}

	/**
	 * Returns the PremiumBasicsForAdvance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PremiumBasicsForAdvance presentation only field.
	 * @see #setPremiumBasicsForAdvance
	 */
	public Double getPremiumBasicsForAdvance()
	{
		return premiumBasicsForAdvance;
	}
		
	/**
	 * Sets the PremiumBasicsForAdvance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PremiumBasicsForAdvance presentation only field.
	 * @see #getPremiumBasicsForAdvance
	 */
	public void setPremiumBasicsForAdvance(Double value) {
		premiumBasicsForAdvance = value;
	}

	/**
	 * Returns the ContraPremiumInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ContraPremiumInd presentation only field.
	 * @see #setContraPremiumInd
	 */
	public String getContraPremiumInd()
	{
		return contraPremiumInd;
	}
		
	/**
	 * Sets the ContraPremiumInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ContraPremiumInd presentation only field.
	 * @see #getContraPremiumInd
	 */
	public void setContraPremiumInd(String value) {
		contraPremiumInd = value;
	}

	/**
	 * Returns the MipBasicsForAdvance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MipBasicsForAdvance presentation only field.
	 * @see #setMipBasicsForAdvance
	 */
	public Double getMipBasicsForAdvance()
	{
		return mipBasicsForAdvance;
	}
		
	/**
	 * Sets the MipBasicsForAdvance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MipBasicsForAdvance presentation only field.
	 * @see #getMipBasicsForAdvance
	 */
	public void setMipBasicsForAdvance(Double value) {
		mipBasicsForAdvance = value;
	}

	/**
	 * Returns the InsuredLastName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InsuredLastName presentation only field.
	 * @see #setInsuredLastName
	 */
	public String getInsuredLastName()
	{
		return insuredLastName;
	}
		
	/**
	 * Sets the InsuredLastName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InsuredLastName presentation only field.
	 * @see #getInsuredLastName
	 */
	public void setInsuredLastName(String value) {
		insuredLastName = value;
	}

	/**
	 * Returns the IsValidationErrorInfoDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsValidationErrorInfoDialogVisible presentation only field.
	 * @see #setIsValidationErrorInfoDialogVisible
	 */
	public boolean getIsValidationErrorInfoDialogVisible()
	{
		return isValidationErrorInfoDialogVisible;
	}
		
	/**
	 * Sets the IsValidationErrorInfoDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsValidationErrorInfoDialogVisible presentation only field.
	 * @see #getIsValidationErrorInfoDialogVisible
	 */
	public void setIsValidationErrorInfoDialogVisible(boolean value) {
		isValidationErrorInfoDialogVisible = value;
	}



    /**
	 * Returns the JSF UI component for the PolHistPremiumModel table.
	 * @return the JSF UI component for the PolHistPremiumModel table.
	 */
	public CustomHtmlDataTable getPolHistPremiumModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PolHistPremiumModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPolHistPremiumModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for polHistPremiumModel table.
	 */
	private String polHistPremiumModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolHistPremiumModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolHistPremiumModelSelectedRows
	 */
		public String getPolHistPremiumModelSelectedRows() {
		return polHistPremiumModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void polHistPremiumModelClearSelectedRows(ActionEvent e) {
		//polHistPremiumModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolHistPremiumModel table. 
	 * @param value the new selected rows.
	 * @see #getPolHistPremiumModelSelectedRows
	 */
	public void setPolHistPremiumModelSelectedRows(String value) {
		polHistPremiumModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table polHistPremiumModel.
	 * @return the selected object from table polHistPremiumModel.
	 */
	protected PolHistPremiumModel getPolHistPremiumModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolHistPremiumModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolHistPremiumModel) polHistPremiumModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int polHistPremiumModelDataScrollerPage = 1;
    
    public int getPolHistPremiumModelDataScrollerPage() {
    	return polHistPremiumModelDataScrollerPage;
    }
    
    public void setPolHistPremiumModelDataScrollerPage(int page) {
    	this.polHistPremiumModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void polHistPremiumModelDataClearSelectedPage() {
    	polHistPremiumModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the PolHistPremiumModelDataScroller to the last page.
     */
    public void setPolHistPremiumModelDataScrollerToLastPage()
    {
    	getPolHistPremiumModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportPolHistPremiumModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for polHistPremiumModel table.
	 */
	protected SortHelper polHistPremiumModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolHistPremiumModel table.
	 * @return the SortHelper object for the PolHistPremiumModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolHistPremiumModelSorter() {
		return polHistPremiumModelSorter;
	}
	
    /**
	 * Data model for polHistPremiumModel table.
	 */
	protected List polHistPremiumModelTableModel = null;

    /**
	 * Returns the data model for the polHistPremiumModel table.
	 * @return the data model for the polHistPremiumModel table.
	 */
	public List getPolHistPremiumModelTableModel()
	{	
		List valuesBO = getPolHistPremiumModel();

		// Build a new list so sorting doesn't affect business object.
		polHistPremiumModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			polHistPremiumModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		polHistPremiumModelSorter.sort(polHistPremiumModelTableModel);

		return polHistPremiumModelTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the AgthistModel table.
	 * @return the JSF UI component for the AgthistModel table.
	 */
	public CustomHtmlDataTable getAgthistModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AgthistModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgthistModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for agthistModel table.
	 */
	private String agthistModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgthistModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgthistModelSelectedRows
	 */
		public String getAgthistModelSelectedRows() {
		return agthistModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agthistModelClearSelectedRows(ActionEvent e) {
		//agthistModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgthistModel table. 
	 * @param value the new selected rows.
	 * @see #getAgthistModelSelectedRows
	 */
	public void setAgthistModelSelectedRows(String value) {
		agthistModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agthistModel.
	 * @return the selected object from table agthistModel.
	 */
	protected AgthistModel getAgthistModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgthistModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgthistModel) agthistModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int agthistModelDataScrollerPage = 1;
    
    public int getAgthistModelDataScrollerPage() {
    	return agthistModelDataScrollerPage;
    }
    
    public void setAgthistModelDataScrollerPage(int page) {
    	this.agthistModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agthistModelDataClearSelectedPage() {
    	agthistModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the AgthistModelDataScroller to the last page.
     */
    public void setAgthistModelDataScrollerToLastPage()
    {
    	getAgthistModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAgthistModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for agthistModel table.
	 */
	protected SortHelper agthistModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgthistModel table.
	 * @return the SortHelper object for the AgthistModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgthistModelSorter() {
		return agthistModelSorter;
	}
	
    /**
	 * Data model for agthistModel table.
	 */
	protected List agthistModelTableModel = null;

    /**
	 * Returns the data model for the agthistModel table.
	 * @return the data model for the agthistModel table.
	 */
	public List getAgthistModelTableModel()
	{	
		List valuesBO = getAgthistModel();

		// Build a new list so sorting doesn't affect business object.
		agthistModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agthistModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agthistModelSorter.sort(agthistModelTableModel);

		return agthistModelTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the PolhistValidationModel table.
	 * @return the JSF UI component for the PolhistValidationModel table.
	 */
	public CustomHtmlDataTable getPolhistValidationModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PolhistValidationModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPolhistValidationModelColumnClasses()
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
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int polhistValidationModelDataScrollerPage = 1;
    
    public int getPolhistValidationModelDataScrollerPage() {
    	return polhistValidationModelDataScrollerPage;
    }
    
    public void setPolhistValidationModelDataScrollerPage(int page) {
    	this.polhistValidationModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void polhistValidationModelDataClearSelectedPage() {
    	polhistValidationModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the PolhistValidationModelDataScroller to the last page.
     */
    public void setPolhistValidationModelDataScrollerToLastPage()
    {
    	getPolhistValidationModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportPolhistValidationModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for polhistValidationModel table.
	 */
	protected SortHelper polhistValidationModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolhistValidationModel table.
	 * @return the SortHelper object for the PolhistValidationModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolhistValidationModelSorter() {
		return polhistValidationModelSorter;
	}
	
    /**
	 * Data model for polhistValidationModel table.
	 */
	protected List polhistValidationModelTableModel = null;

    /**
	 * Returns the data model for the polhistValidationModel table.
	 * @return the data model for the polhistValidationModel table.
	 */
	public List getPolhistValidationModelTableModel()
	{	
		List valuesBO = getPolhistValidationModel();

		// Build a new list so sorting doesn't affect business object.
		polhistValidationModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			polhistValidationModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		polhistValidationModelSorter.sort(polhistValidationModelTableModel);

		return polhistValidationModelTableModel;
	}
	

	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerHistorySearchOptions");
	}
	/**
	 * Build list of choices for coverageSeqCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCoverageSeqCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for dateSearchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDateSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PendingPaySearchDateOptions");
	}
	/**
	 * Build list of choices for events.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEventsOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TrxCode");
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