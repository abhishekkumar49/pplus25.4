/*Modifications: T0180*/
package com.csc.fsg.life.webapp.bw.plan;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.plan.bo.Constraints;
import com.csc.fsg.life.bw.plan.bo.Frequency;
import com.csc.fsg.life.bw.plan.bo.PeriodType;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.bw.plan.bo.Plan;
import com.csc.fsg.life.bw.plan.bo.PlanRequest;
import com.csc.fsg.life.bw.plan.bo.RoleData;
import com.csc.fsg.life.bw.plan.bo.TimingConstraintsSourceInfo;
import com.csc.fsg.life.bw.plan.bo.TimingType;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;


public class MainConstraintsCustomBackingBean extends
		MainConstraintsBackingBean {

	private FacesErrorUtil errorUtil = null;
	private Constraints constraints;
	private boolean timingRendered;
	private Date planEffDate;
	
	
	/**
	 * @return the constraints
	 */
	public Constraints getConstraints() {
		return constraints;
	}

	/**
	 * @param constraints
	 *            the constraints to set
	 */
	public void setConstraints(Constraints constraints) {
		this.constraints = constraints;
	}
	
	/**
	 * @return the timingRendered
	 */
	public boolean isTimingRendered() {
		return timingRendered;
	}

	/**
	 * @param timingRendered the timingRendered to set
	 */
	public void setTimingRendered(boolean timingRendered) {
		this.timingRendered = timingRendered;
	}

	/**
	 * Default constructor.
	 */
	public MainConstraintsCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.bw.plan.MainConstraintsCustom");
	}

	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (!isInitialized()) {
			super.init();
			fetchConstraintsData();
			initializePageElements();
			BWSessionData sessionData = (BWSessionData) getSessionData();
			BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
			planEffDate = userContext.getPlanInfo().getPlanEffDate();
		}
		
		if (FacesUtils.getSessionAttribute("FROM_PAGE") != null
				&& ((String) FacesUtils.getSessionAttribute("FROM_PAGE")).equals("PLAN_CONSTRUCTION")) {
			setFromPlanProd("N");
		} else {
			setFromPlanProd("Y");
		}
		planTypeCheck();
	}
	
	/**
	 * Check for the planType for enabling and disabling of the Page fields
	 */
	private void planTypeCheck() {
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		if (userContext.getPlanInfo().getPlanType() != null) {
			String planType = userContext.getPlanInfo().getPlanType();
			if (planType.equalsIgnoreCase("surr")        // Plan Type is Asset Base
					|| planType.equalsIgnoreCase("cvrg") // Plan Type is Coverage (Count)
					|| planType.equalsIgnoreCase("fcvrg")// Plan Type is Coverage (Face Amt)
					|| planType.equalsIgnoreCase("ccvrg")// Plan Type is Coverage (Cash Val)
					|| planType.equalsIgnoreCase("cppe") // Plan Type is Production (CPPE Prem)
					|| planType.equalsIgnoreCase("plcy") // Plan Type is Production (Policy Count)
					|| planType.equalsIgnoreCase("sles"))// Plan Type is Sales Contest
				setPlanType("N");
			 else {
				setPlanType("Y");
			}
		}
	}
	
	/**
	 * Initialize the page fields
	 */
	private void initializePageElements() {
		setTimingRendered(true);
		timing = getConstraints().getTiming();
		if (timing != null) {
			timing.setStartDate(DateHelper.parseDate(timing.getEffectiveDate()));
			if (timing.getFrequencyFactor() == null
					|| timing.getFrequencyFactor().trim().equals("")) {
				timing.setFrequencyFactor("01");
			}
		}
		
		if (getConstraints().getRole() != null) {
			setRole(getConstraints().getRole());
			if (getConstraints().getRole().getRoleSelected() == null
					|| getConstraints().getRole().getRoleSelected().size() == 0) {
				List<String> roleSelected = new ArrayList<String>();
				roleSelected.add("(No Role)");
				role.setRoleSelected(roleSelected);
			} 
		}
	}

	/**
	 * Fetch the input data for Plan Production Constraints
	 * @throws WebServiceException
	 */
	private void fetchConstraintsData() throws WebServiceException {

		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData
				.getUserContext();
		Plan request = (Plan) getBean("plan");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
		sourceInfo.setSourceInfoDate(userContext.getPlanInfo().getHistoryDate());
		sourceInfo.setSourceInfoOid(userContext.getPlanInfo().getSourceInfoOid());
		sourceInfo.setSourceInfoConstraint("all");
		PlanRequest planRequest = (PlanRequest) getBean("planRequest");

		planRequest.setSourceInfo(sourceInfo);
		planRequest.setTransRefGUID("PlanCons");
		planRequest.setTransSubType("constraints");
		request.setPlanRequest(planRequest);
		try {
			// Invoke Plan Production Constraints Web Service
			Plan response = (Plan) getStub().process(
					request);
			if(response != null && response.getPlanResponse() != null) {
				setConstraints(response.getPlanResponse().getConstraints());
			} else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_constraints"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Build list of choices for timingPeriodTypeValue.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getTimingPeriodTypeValueOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("", ""));
		if (getConstraints() != null && getConstraints().getTiming() != null
				&& getConstraints().getTiming().getPeriodtypeData() != null) {
			for (PeriodType periodType : getConstraints().getTiming().getPeriodtypeData()) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(periodType.getPeriodTypeCode(), periodType.getPeriodTypeDisplay()));
			}
		}
		return selectItemsList;
	}

	/**
	 * Build list of choices for periodTypePeriodTypeDisplay.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getTimingTimingTypeValueOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("", ""));
		if (getConstraints() != null && getConstraints().getTiming() != null
				&& getConstraints().getTiming().getTimingtypeData() != null) {
			for (TimingType timingType : getConstraints().getTiming()
					.getTimingtypeData()) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(timingType.getTimingTypeCode(),
								timingType.getTimingTypeDisplay()));
			}
		}
		return selectItemsList;
	}

	/**
	 * Build list of choices for timingFrequencyValue..
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getTimingFrequencyValueOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("", ""));
		if (getConstraints() != null) {
			for (Frequency frequencyType : getConstraints().getTiming().getFrequencyData()) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(frequencyType.getFrequencyCode(), frequencyType.getFrequencyDisplay()));
			}
		}
		return selectItemsList;
	}

	/**
	 * @return A list of all Plan Names.
	 */
	public List<SelectItem> getRoleRoleSelectedOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		if (getConstraints() != null) {
			for (RoleData role : getConstraints().getRole().getRoleData()) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(role.getCode(), role.getDisplay()));
			}
		}
		return selectItemsList;
	}

	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit()throws WebServiceException {
		
		if(validateOnSubmit()) {
			BWSessionData sessionData = (BWSessionData) getSessionData();
			BWUserContext userContext = (BWUserContext) sessionData
					.getUserContext();
			Plan request = (Plan) getBean("plan");
			UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
			request.setUserAuthRequest(userAuthRequest);
			PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
			sourceInfo.setSourceInfoDate(userContext.getPlanInfo().getHistoryDate());
			sourceInfo.setSourceInfoAction(PlanInfo.ACTION_UPDATE);
			sourceInfo.setSourceInfoOid(userContext.getPlanInfo().getSourceInfoOid());		
			sourceInfo.setSourceInfoConstraint("update");
			TimingConstraintsSourceInfo planInfoConstraintsTiming = new TimingConstraintsSourceInfo();
			planInfoConstraintsTiming.setTimingType(getTiming().getTimingTypeValue());
			planInfoConstraintsTiming.setPeriodType(getTiming().getPeriodTypeValue());
			planInfoConstraintsTiming.setFrequencyFactor(getTiming().getFrequencyFactor()); 
			planInfoConstraintsTiming.setFrequency(getTiming().getFrequencyValue());
			planInfoConstraintsTiming.setEffectiveDate((DateHelper.toFormattedNumericString(getTiming().getStartDate())));
			sourceInfo.setSourceTiming(planInfoConstraintsTiming);
			sourceInfo.setSourceRole(getRole().getRoleSelected());
			PlanRequest planRequest = (PlanRequest) getBean("planRequest");
			planRequest.setSourceInfo(sourceInfo);
			planRequest.setTransRefGUID("PlanCons");
			planRequest.setTransSubType("constraints");
			request.setPlanRequest(planRequest);	
			try {
				// Invoke Plan Production Constraints Web Service
				Plan response = (Plan) getStub().process(
						request);
				if(response.getPlanResponse().getConstraints().getTiming()!= null){
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				}else{
					FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
				}
				FacesUtils.resetManagedBean("MainConstraintsBackingBean");
			} catch (Exception e) {
				e.printStackTrace();
				throw new WebServiceException(e.getMessage());
			}catch(Throwable e){
				e.printStackTrace();
			}
			
		}
		return null;
	}
	
	/**
	 * Respond to a click on the <em>Calculate Next Date</em> button.
	 * 
	 */
	public void calcNextDate()throws WebServiceException {
		
		if(!validateOnSubmit()) {
			return;
		}
		
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		
		Plan request = (Plan) getBean("plan");
		request.setRollback("yes");
		
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		sourceInfo.setSourceInfoAction(PlanInfo.ACTION_UPDATE);
		sourceInfo.setSourceInfoOid(userContext.getPlanInfo().getSourceInfoOid());		
		sourceInfo.setSourceInfoConstraint("update");
		
		TimingConstraintsSourceInfo planInfoConstraintsTiming = new TimingConstraintsSourceInfo();
		planInfoConstraintsTiming.setTimingType(getTiming().getTimingTypeValue());
		planInfoConstraintsTiming.setPeriodType(getTiming().getPeriodTypeValue());
		planInfoConstraintsTiming.setFrequencyFactor(getTiming().getFrequencyFactor()); 
		planInfoConstraintsTiming.setFrequency(getTiming().getFrequencyTypeValue());
		planInfoConstraintsTiming.setFrequency(getTiming().getFrequencyValue());
		planInfoConstraintsTiming.setEffectiveDate((DateHelper.toFormattedNumericString(getTiming().getStartDate())));
		sourceInfo.setSourceTiming(planInfoConstraintsTiming);
		sourceInfo.setSourceRole(getRole().getRoleSelected());
		PlanRequest planRequest = (PlanRequest) getBean("planRequest");
		planRequest.setSourceInfo(sourceInfo);
		planRequest.setTransRefGUID("PlanCons");
		planRequest.setTransSubType("constraints");
		request.setPlanRequest(planRequest);	
		try {
			// Invoke Plan Production Constraints Web Service
			Plan response = (Plan) getStub().process(
					request);
			if(response.getPlanResponse().getConstraints().getTiming() != null) {
				getConstraints().getTiming().setTerminationDate(response.getPlanResponse().getConstraints().getTiming().getTerminationDate());
			} 
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}catch(Throwable e){
			e.printStackTrace();
		}
		
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. 
	 * Cancels all the Result changes
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("MainConstraintsBackingBean");
		return "MAINCONSTRAINTS";
	}
	
	/**
	 * Validates form input data.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnSubmit() {

		if(timing.getStartDate() == null || timing.getStartDate().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_start_date"));
		}
		
		if(timing.getStartDate() != null && planEffDate != null && timing.getStartDate().before(planEffDate)) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("start_date_before_plan_date"));
		}

		if(timing.getTimingTypeValue() == null || timing.getTimingTypeValue().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_timing_type"));
		}
		if(timing.getFrequencyFactor() == null || timing.getFrequencyFactor().trim().equals("")) {
			timing.setFrequencyFactor("01");
		}
		
		if (timing.getPeriodTypeValue() == null || timing.getPeriodTypeValue().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_period_type"));
		}
		if (timing.getFrequencyValue() == null || timing.getFrequencyValue().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_frequency"));
		}
		if(FacesUtils.hasErrorMessages()) {
			return false;
		}
		return true;
	} 
}