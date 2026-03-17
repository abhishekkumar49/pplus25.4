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
import com.csc.fsg.life.bw.plan.bo.Timing;
import com.csc.fsg.life.bw.plan.bo.PeriodType;
import com.csc.fsg.life.bw.plan.bo.Role;
import com.csc.fsg.life.bw.plan.bo.FrequencyType;




/**
 * Basic backing bean for the MainConstraints event.
 */
@SuppressWarnings("unused")
public class MainConstraintsBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "MainConstraints";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** Timing Business Object. */
	protected Timing timing;
	
	/** Role Business Object. */
	protected Role role;
	
	/** Presentation only field for property fromPlanProd. */
	protected String fromPlanProd;

	
	/** Presentation only field for property planType. */
	protected String planType;

	
	/** Presentation only field for property flowInd. */
	protected String flowInd;

	
	/** Presentation only field for property timingTypeValue. */
	protected String timingTypeValue;

	
	/** Presentation only field for property cumulativeFrequency. */
	protected boolean cumulativeFrequency;

	
	/** Presentation only field for property blank1. */
	protected String blank1;

	
	/** Presentation only field for property blank2. */
	protected String blank2;

	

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
		
		timing = (Timing)initObject(timing, Timing.class);
		role = (Role)initObject(role, Role.class);

		setInitialized(true);	
	}


	/**
	 * Returns the Timing business object.
	 * @return the Timing business object.
	 * @see #setTiming
	 */
	public Timing getTiming() {
		return timing;
	}
	
	/**
	 * Sets the Timing business object.
	 * @param timing the new value for the Timing business object.
	 * @see #getTiming
	 */
	public void setTiming(Timing timing) {
		this.timing = timing;
	}

	/**
	 * Returns the Role business object.
	 * @return the Role business object.
	 * @see #setRole
	 */
	public Role getRole() {
		return role;
	}
	
	/**
	 * Sets the Role business object.
	 * @param role the new value for the Role business object.
	 * @see #getRole
	 */
	public void setRole(Role role) {
		this.role = role;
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
	 * Returns the TimingTypeValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TimingTypeValue presentation only field.
	 * @see #setTimingTypeValue
	 */
	public String getTimingTypeValue()
	{
		return timingTypeValue;
	}
		
	/**
	 * Sets the TimingTypeValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TimingTypeValue presentation only field.
	 * @see #getTimingTypeValue
	 */
	public void setTimingTypeValue(String value) {
		timingTypeValue = value;
	}

	/**
	 * Returns the CumulativeFrequency presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CumulativeFrequency presentation only field.
	 * @see #setCumulativeFrequency
	 */
	public boolean getCumulativeFrequency()
	{
		return cumulativeFrequency;
	}
		
	/**
	 * Sets the CumulativeFrequency presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CumulativeFrequency presentation only field.
	 * @see #getCumulativeFrequency
	 */
	public void setCumulativeFrequency(boolean value) {
		cumulativeFrequency = value;
	}

	/**
	 * Returns the Blank1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Blank1 presentation only field.
	 * @see #setBlank1
	 */
	public String getBlank1()
	{
		return blank1;
	}
		
	/**
	 * Sets the Blank1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Blank1 presentation only field.
	 * @see #getBlank1
	 */
	public void setBlank1(String value) {
		blank1 = value;
	}

	/**
	 * Returns the Blank2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Blank2 presentation only field.
	 * @see #setBlank2
	 */
	public String getBlank2()
	{
		return blank2;
	}
		
	/**
	 * Sets the Blank2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Blank2 presentation only field.
	 * @see #getBlank2
	 */
	public void setBlank2(String value) {
		blank2 = value;
	}


	/**
	 * Build list of choices for timingTimingTypeValue.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTimingTimingTypeValueOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for timingPeriodTypeValue.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTimingPeriodTypeValueOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getTiming(), "periodTypeValue", getTiming().getPeriodTypeValue());
	}
	/**
	 * Build list of choices for timingFrequencyValue.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTimingFrequencyValueOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getTiming(), "frequencyValue", getTiming().getFrequencyValue());
	}
	/**
	 * Build list of choices for roleRoleSelected.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRoleRoleSelectedOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRole(), "roleSelected", getRole().getRoleSelected());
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