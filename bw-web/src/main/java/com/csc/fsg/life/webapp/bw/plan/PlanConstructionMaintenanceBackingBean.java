package com.csc.fsg.life.webapp.bw.plan;

import java.util.List;

import jakarta.faces.model.SelectItem;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.bw.plan.bo.PlanResults;
import com.csc.fsg.life.security.authorization.permissions.PermissionsList;
import com.csc.fsg.life.security.authorization.resourceidentity.ButtonAclIdentity;
import com.csc.fsg.life.webapp.bw.common.BWBaseBackingBean;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: ENH1220P, PPLUS-2608 */

/**
 * Basic backing bean for the PlanConstructionMaintenance event.
 */
public class PlanConstructionMaintenanceBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PlanConstructionMaintenance";

	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** PlanResults Business Object. */
	protected PlanResults planResults;
	
	/** Non-Business Object field for property fromPlanProd. */
	protected String fromPlanProd;

	/** Non-Business Object field for property blank. */
	protected String blank;

	/** Non-Business Object field for property blank1. */
	protected String blank1;

	/** Non-Business Object field for property bonus. */
	protected String bonus;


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
	public PlanResults getPlanResults()
	{
		return planResults;
	}
	
	/**
	 * Sets the PlanResults business object.
	 * @param planResults the new value for the PlanResults business object.
	 * @see #getPlanResults
	 */
	public void setPlanResults(PlanResults planResults)
	{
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
	public void setFromPlanProd(String value)
	{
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
	public void setBlank(String value)
	{
		blank = value;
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
	public void setBlank1(String value)
	{
		blank1 = value;
	}

	/**
	 * Returns the Bonus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Bonus presentation only field.
	 * @see #setBonus
	 */
	public String getBonus()
	{
		return bonus;
	}
		
	/**
	 * Sets the Bonus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Bonus presentation only field.
	 * @see #getBonus
	 */
	public void setBonus(String value)
	{
		bonus = value;
	}


	/**
	 * Build list of choices for planResultsBatchInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanResultsBatchIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanResults(), "batchInd", getPlanResults().getBatchInd());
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
	 * Build list of choices for planResultsHistoryDate.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanResultsHistoryDateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanResults(), "historyDate", getPlanResults().getHistoryDate());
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
	 * Returns Use Case ID used for security for this page.
	 * 
	 * @return Use Case ID used for security for this page.
	 */
	@Override
	public String getUseCaseId()
	{
		return USE_CASE_ID;
	}

	/**
	 * Returns the business event type for this event.
	 * 
	 * @return the business event type for this event.
	 */
	@Override
	public String getBusinessEventType() {
		return BUSINESS_EVENT_TYPE;
	}
	
	public boolean isCmdGetFormulaAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "getFormula");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
	public boolean isCmdCreateFormulaAllowed() {
		ButtonAclIdentity aclIdentity = ButtonAclIdentity.getInstance(getUserContext(), USE_CASE_ID, "createFormula");
		boolean isAuthorizedToUse = performSecurityCheck(aclIdentity, PermissionsList.GENERAL, true);
		return isAuthorizedToUse;
	}
	
}