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



// business services
import com.csc.fsg.life.pplus.arch.service.CaseAddService;

/**
 * Basic backing bean for the CaseAdd event.
 */
@SuppressWarnings("unused")
public class CaseAddBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "CaseAdd";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "ADD";
	
	/** PlanInfo Business Object. */
	protected PlanInfo planInfo;
	
	/** Presentation only field for property advanceIndicator. */
	protected boolean advanceIndicator;

	
	/** Presentation only field for property billingIndicator. */
	protected boolean billingIndicator;

	
	/** Presentation only field for property specialCaseIndicator. */
	protected boolean specialCaseIndicator;

	
	/** Presentation only field for property preferredProducer. */
	protected boolean preferredProducer;

	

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
		
		planInfo = (PlanInfo)initObject(planInfo, PlanInfo.class);

		setInitialized(true);	
	}

	/**
	 * Gets the CaseAddService business service.
	 * @return The service.
	 */
	public CaseAddService getCaseAddService() {
		return (CaseAddService)getService("caseAddService");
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
	 * Build list of choices for planInfoCommissionOptionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanInfoCommissionOptionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanInfo(), "commissionOptionCode", getPlanInfo().getCommissionOptionCode());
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
	 * Build list of choices for planInfoPlanDurDef.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanInfoPlanDurDefOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanInfo(), "planDurDef", getPlanInfo().getPlanDurDef());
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
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String add() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getCaseAddService().add(param, planInfo);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return "failure";
		} catch (Exception e) {
			log.error(e.getMessage());		
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return "failure";
		}
 		
		return "success";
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