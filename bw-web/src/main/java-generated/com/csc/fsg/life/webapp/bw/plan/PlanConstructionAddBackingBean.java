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
import com.csc.fsg.life.bw.plan.bo.PlanResults;




/**
 * Basic backing bean for the PlanConstructionAdd event.
 */
@SuppressWarnings("unused")
public class PlanConstructionAddBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PlanConstructionAdd";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "ADD";
	
	/** PlanResults Business Object. */
	protected PlanResults planResults;
	
	/** Presentation only field for property fromPlanProd. */
	protected String fromPlanProd;

	
	/** Presentation only field for property blank. */
	protected String blank;

	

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
		
		planResults = (PlanResults)initObject(planResults, PlanResults.class);

		setInitialized(true);	
	}


	/**
	 * Returns the PlanResults business object.
	 * @return the PlanResults business object.
	 * @see #setPlanResults
	 */
	public PlanResults getPlanResults() {
		return planResults;
	}
	
	/**
	 * Sets the PlanResults business object.
	 * @param planResults the new value for the PlanResults business object.
	 * @see #getPlanResults
	 */
	public void setPlanResults(PlanResults planResults) {
		this.planResults = planResults;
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
	 * Returns the Blank presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Blank presentation only field.
	 * @see #setBlank
	 */
	public String getBlank()
	{
		return blank;
	}
		
	/**
	 * Sets the Blank presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Blank presentation only field.
	 * @see #getBlank
	 */
	public void setBlank(String value) {
		blank = value;
	}


	/**
	 * Build list of choices for planResultsPlanTypeValue.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanResultsPlanTypeValueOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanResults(), "planTypeValue", getPlanResults().getPlanTypeValue());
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