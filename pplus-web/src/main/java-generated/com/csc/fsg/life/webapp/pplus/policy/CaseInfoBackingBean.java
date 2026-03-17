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
import com.csc.fsg.life.pplus.policy.bo.PlanInfo;
import com.csc.fsg.life.pplus.policy.bo.PlanInfoIndex;
import com.csc.fsg.life.pplus.policy.bo.PlanInfoIndexPlanInformation;



// business services
import com.csc.fsg.life.pplus.arch.service.CaseInfoService;

/**
 * Basic backing bean for the CaseInfo event.
 */
@SuppressWarnings("unused")
public class CaseInfoBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "CaseInfo";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** PlanInfoIndex Business Object. */
	protected PlanInfoIndex planInfoIndex;
	
	/** PlanInfo Business Object. */
	protected PlanInfo planInfo;
	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property segment. */
	protected String segment;

	
	/** Presentation only field for property changeEffDate. */
	protected Date changeEffDate;

	
	/** Presentation only field for property advanceIndicator. */
	protected boolean advanceIndicator;

	
	/** Presentation only field for property preferredProducer. */
	protected boolean preferredProducer;

	
	/** Presentation only field for property specialCaseIndicator. */
	protected boolean specialCaseIndicator;

	
	/** Presentation only field for property billingIndicator. */
	protected boolean billingIndicator;

	
	/** Presentation only field for property planUsedByPcr. */
	protected String planUsedByPcr;

	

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
		
		planInfoIndex = (PlanInfoIndex)initObject(planInfoIndex, PlanInfoIndex.class);
		planInfo = (PlanInfo)initObject(planInfo, PlanInfo.class);

		setInitialized(true);	
	}

	/**
	 * Gets the CaseInfoService business service.
	 * @return The service.
	 */
	public CaseInfoService getCaseInfoService() {
		return (CaseInfoService)getService("caseInfoService");
	}

	/**
	 * Returns the PlanInfoIndex business object.
	 * @return the PlanInfoIndex business object.
	 * @see #setPlanInfoIndex
	 */
	public PlanInfoIndex getPlanInfoIndex() {
		return planInfoIndex;
	}
	
	/**
	 * Sets the PlanInfoIndex business object.
	 * @param planInfoIndex the new value for the PlanInfoIndex business object.
	 * @see #getPlanInfoIndex
	 */
	public void setPlanInfoIndex(PlanInfoIndex planInfoIndex) {
		this.planInfoIndex = planInfoIndex;
	}

	/**
	 * Returns the PlanInfo business object.
	 * @return the PlanInfo business object.
	 * @see #setPlanInfo
	 */
	public PlanInfo getPlanInfo() {
		return planInfo;
	}
	
	/**
	 * Sets the PlanInfo business object.
	 * @param planInfo the new value for the PlanInfo business object.
	 * @see #getPlanInfo
	 */
	public void setPlanInfo(PlanInfo planInfo) {
		this.planInfo = planInfo;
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
	 * Returns the Segment presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Segment presentation only field.
	 * @see #setSegment
	 */
	public String getSegment()
	{
		return segment;
	}
		
	/**
	 * Sets the Segment presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Segment presentation only field.
	 * @see #getSegment
	 */
	public void setSegment(String value) {
		segment = value;
	}

	/**
	 * Returns the ChangeEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ChangeEffDate presentation only field.
	 * @see #setChangeEffDate
	 */
	public Date getChangeEffDate()
	{
		return changeEffDate;
	}
		
	/**
	 * Sets the ChangeEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ChangeEffDate presentation only field.
	 * @see #getChangeEffDate
	 */
	public void setChangeEffDate(Date value) {
		changeEffDate = value;
	}

	/**
	 * Returns the AdvanceIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvanceIndicator presentation only field.
	 * @see #setAdvanceIndicator
	 */
	public boolean getAdvanceIndicator()
	{
		return advanceIndicator;
	}
		
	/**
	 * Sets the AdvanceIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvanceIndicator presentation only field.
	 * @see #getAdvanceIndicator
	 */
	public void setAdvanceIndicator(boolean value) {
		advanceIndicator = value;
	}

	/**
	 * Returns the PreferredProducer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PreferredProducer presentation only field.
	 * @see #setPreferredProducer
	 */
	public boolean getPreferredProducer()
	{
		return preferredProducer;
	}
		
	/**
	 * Sets the PreferredProducer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PreferredProducer presentation only field.
	 * @see #getPreferredProducer
	 */
	public void setPreferredProducer(boolean value) {
		preferredProducer = value;
	}

	/**
	 * Returns the SpecialCaseIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SpecialCaseIndicator presentation only field.
	 * @see #setSpecialCaseIndicator
	 */
	public boolean getSpecialCaseIndicator()
	{
		return specialCaseIndicator;
	}
		
	/**
	 * Sets the SpecialCaseIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SpecialCaseIndicator presentation only field.
	 * @see #getSpecialCaseIndicator
	 */
	public void setSpecialCaseIndicator(boolean value) {
		specialCaseIndicator = value;
	}

	/**
	 * Returns the BillingIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BillingIndicator presentation only field.
	 * @see #setBillingIndicator
	 */
	public boolean getBillingIndicator()
	{
		return billingIndicator;
	}
		
	/**
	 * Sets the BillingIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BillingIndicator presentation only field.
	 * @see #getBillingIndicator
	 */
	public void setBillingIndicator(boolean value) {
		billingIndicator = value;
	}

	/**
	 * Returns the PlanUsedByPcr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanUsedByPcr presentation only field.
	 * @see #setPlanUsedByPcr
	 */
	public String getPlanUsedByPcr()
	{
		return planUsedByPcr;
	}
		
	/**
	 * Sets the PlanUsedByPcr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanUsedByPcr presentation only field.
	 * @see #getPlanUsedByPcr
	 */
	public void setPlanUsedByPcr(String value) {
		planUsedByPcr = value;
	}



	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPlanInfoIndexPlanInformationColumnClasses()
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

	/**
	 * Selected rows for planInfoIndexPlanInformation table.
	 */
	private String planInfoIndexPlanInformationSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PlanInfoIndexPlanInformation table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPlanInfoIndexPlanInformationSelectedRows
	 */
		public String getPlanInfoIndexPlanInformationSelectedRows() {
		return planInfoIndexPlanInformationSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void planInfoIndexPlanInformationClearSelectedRows(ActionEvent e) {
		//planInfoIndexPlanInformationSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PlanInfoIndexPlanInformation table. 
	 * @param value the new selected rows.
	 * @see #getPlanInfoIndexPlanInformationSelectedRows
	 */
	public void setPlanInfoIndexPlanInformationSelectedRows(String value) {
		planInfoIndexPlanInformationSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table planInfoIndexPlanInformation.
	 * @return the selected object from table planInfoIndexPlanInformation.
	 */
	protected PlanInfoIndexPlanInformation getPlanInfoIndexPlanInformationSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPlanInfoIndexPlanInformationSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PlanInfoIndexPlanInformation) planInfoIndexPlanInformationTableModel.get(Integer.parseInt(rowIndex));
	}




	
	/**
	 * Sorter for planInfoIndexPlanInformation table.
	 */
	protected SortHelper planInfoIndexPlanInformationSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PlanInfoIndexPlanInformation table.
	 * @return the SortHelper object for the PlanInfoIndexPlanInformation table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPlanInfoIndexPlanInformationSorter() {
		return planInfoIndexPlanInformationSorter;
	}
	
    /**
	 * Data model for planInfoIndexPlanInformation table.
	 */
	protected List planInfoIndexPlanInformationTableModel = null;

    /**
	 * Returns the data model for the planInfoIndexPlanInformation table.
	 * @return the data model for the planInfoIndexPlanInformation table.
	 */
	public List getPlanInfoIndexPlanInformationTableModel()
	{	
		List valuesBO = getPlanInfoIndex().getPlanInfoIndexPlanInformation();

		// Build a new list so sorting doesn't affect business object.
		planInfoIndexPlanInformationTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			planInfoIndexPlanInformationTableModel.add(valuesBO.get(i));
		}

		// Sort list
		planInfoIndexPlanInformationSorter.sort(planInfoIndexPlanInformationTableModel);

		return planInfoIndexPlanInformationTableModel;
	}
	

	/**
	 * Build list of choices for segment.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSegmentOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for planInfoCommissionOptionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanInfoCommissionOptionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanInfo(), "commissionOptionCode", getPlanInfo().getCommissionOptionCode());
	}
	/**
	 * Build list of choices for planInfoTermReasonCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanInfoTermReasonCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanInfo(), "termReasonCode", getPlanInfo().getTermReasonCode());
	}
	/**
	 * Build list of choices for planInfoPlanDurDef.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanInfoPlanDurDefOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanInfo(), "planDurDef", getPlanInfo().getPlanDurDef());
	}
	/**
	 * Build list of choices for planInfoGroupParticipantInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanInfoGroupParticipantIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanInfo(), "groupParticipantInd", getPlanInfo().getGroupParticipantInd());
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