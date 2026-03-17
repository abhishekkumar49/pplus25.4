package com.csc.fsg.life.webapp.bw.plan;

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
import com.csc.fsg.life.webapp.bw.common.*;

// business objects
import com.csc.fsg.life.bw.plan.bo.BypassField;
import com.csc.fsg.life.bw.plan.bo.Status;




/**
 * Basic backing bean for the MiscellaneousConstraints event.
 */
@SuppressWarnings("unused")
public class MiscellaneousConstraintsBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "MiscellaneousConstraints";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** BypassField Business Object. */
	protected BypassField bypassField;
	
	/** Presentation only field for property fromPlanProd. */
	protected String fromPlanProd;

	
	/** Presentation only field for property planType. */
	protected String planType;

	
	/** Presentation only field for property flowInd. */
	protected String flowInd;

	
	/** Presentation only field for property statusConstraint. */
	protected List<String> statusConstraint;

	
	/** Presentation only field for property miscPremium. */
	protected List<String> miscPremium;

	
	/** Presentation only field for property miscCommission. */
	protected List<String> miscCommission;

	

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
		
		bypassField = (BypassField)initObject(bypassField, BypassField.class);

		setInitialized(true);	
	}


	/**
	 * Returns the BypassField business object.
	 * @return the BypassField business object.
	 * @see #setBypassField
	 */
	public BypassField getBypassField() {
		return bypassField;
	}
	
	/**
	 * Sets the BypassField business object.
	 * @param bypassField the new value for the BypassField business object.
	 * @see #getBypassField
	 */
	public void setBypassField(BypassField bypassField) {
		this.bypassField = bypassField;
	}

	/**
	 * Returns the FromPlanProd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FromPlanProd presentation only field.
	 * @see #setFromPlanProd
	 */
	public String getFromPlanProd()
	{
		return fromPlanProd;
	}
		
	/**
	 * Sets the FromPlanProd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FromPlanProd presentation only field.
	 * @see #getFromPlanProd
	 */
	public void setFromPlanProd(String value) {
		fromPlanProd = value;
	}

	/**
	 * Returns the PlanType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanType presentation only field.
	 * @see #setPlanType
	 */
	public String getPlanType()
	{
		return planType;
	}
		
	/**
	 * Sets the PlanType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanType presentation only field.
	 * @see #getPlanType
	 */
	public void setPlanType(String value) {
		planType = value;
	}

	/**
	 * Returns the FlowInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FlowInd presentation only field.
	 * @see #setFlowInd
	 */
	public String getFlowInd()
	{
		return flowInd;
	}
		
	/**
	 * Sets the FlowInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FlowInd presentation only field.
	 * @see #getFlowInd
	 */
	public void setFlowInd(String value) {
		flowInd = value;
	}

	/**
	 * Returns the StatusConstraint presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatusConstraint presentation only field.
	 * @see #setStatusConstraint
	 */
	public List<String> getStatusConstraint()
	{
		return statusConstraint;
	}
		
	/**
	 * Sets the StatusConstraint presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatusConstraint presentation only field.
	 * @see #getStatusConstraint
	 */
	public void setStatusConstraint(List<String> value) {
		statusConstraint = value;
	}

	/**
	 * Returns the MiscPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MiscPremium presentation only field.
	 * @see #setMiscPremium
	 */
	public List<String> getMiscPremium()
	{
		return miscPremium;
	}
		
	/**
	 * Sets the MiscPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MiscPremium presentation only field.
	 * @see #getMiscPremium
	 */
	public void setMiscPremium(List<String> value) {
		miscPremium = value;
	}

	/**
	 * Returns the MiscCommission presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MiscCommission presentation only field.
	 * @see #setMiscCommission
	 */
	public List<String> getMiscCommission()
	{
		return miscCommission;
	}
		
	/**
	 * Sets the MiscCommission presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MiscCommission presentation only field.
	 * @see #getMiscCommission
	 */
	public void setMiscCommission(List<String> value) {
		miscCommission = value;
	}


	/**
	 * Build list of choices for statusConstraint.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatusConstraintOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for miscPremium.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMiscPremiumOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for miscCommission.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMiscCommissionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for bypassFieldBypassField.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBypassFieldBypassFieldOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getBypassField(), "bypassField", getBypassField().getBypassField());
	}
	/**
	 * Build list of choices for bypassFieldBypassCalcMode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBypassFieldBypassCalcModeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getBypassField(), "bypassCalcMode", getBypassField().getBypassCalcMode());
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