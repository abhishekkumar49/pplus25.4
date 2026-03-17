/*Modifications: T0180, PPLUSDEV-15924*/
package com.csc.fsg.life.webapp.bw.plan;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.plan.bo.Plan;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.bw.plan.bo.PlanRequest;
import com.csc.fsg.life.bw.plan.bo.TimingConstraintsSourceInfo;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class ProcessingScheduleCustomBackingBean extends
		ProcessingScheduleBackingBean {
	private FacesErrorUtil errorUtil = null;

	/**
	 * Default constructor.
	 */
	public ProcessingScheduleCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.bw.plan.ProcessingScheduleCustom");
	}

	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (!isInitialized()) {
			super.init();
			fetchPlanResults();
		}
		if (FacesUtils.getSessionAttribute("FROM_PAGE") != null
				&& ((String) FacesUtils.getSessionAttribute("FROM_PAGE"))
						.equals("PLAN_CONSTRUCTION")) {
			setFromPlanProd("N");
		} else {
			setFromPlanProd("Y");
		}
		
	}

	/**
	 * Fetch the input data for Plan Results
	 * 
	 * @throws WebServiceException
	 */
	private void fetchPlanResults() throws WebServiceException {

		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		Plan request = (Plan) getBean("plan");
		
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
		sourceInfo.setSourceInfoDate(userContext.getPlanInfo().getHistoryDate());
		sourceInfo.setSourceInfoCode(userContext.getPlanInfo().getSourceInfoId());
		sourceInfo.setSourceInfoLabel(userContext.getPlanInfo().getSourceInfoName());
		if(userContext.getPlanInfo().getSourceInfoType().size() > 0)
			sourceInfo.setSourceInfoPlanType(userContext.getPlanInfo().getSourceInfoType().get(0));
		else
			sourceInfo.setSourceInfoPlanType("");
		sourceInfo.setSourceInfoOid(userContext.getPlanInfo().getSourceInfoOid());
		
		PlanRequest planRequest = (PlanRequest) getBean("planRequest");
		planRequest.setTransRefGUID("PlanCons");
		planRequest.setTransType("open");
		planRequest.setTransSubType("modify");
		planRequest.setSourceInfo(sourceInfo);
		request.setPlanRequest(planRequest);
		try {
			// Invoke Plan Construction Results Web Service
			Plan response = (Plan) getStub().process(request);
			if(response != null && response.getPlanResponse() != null){
				setPlanResults(response.getPlanResponse().getPlanResults());
				setPlanResultsTiming(response.getPlanResponse().getPlanResults().getReturnTiming());
				planResultsTiming.setPlanStartDate(DateHelper.parseDate(response.getPlanResponse().getPlanResults().getReturnTiming().getEffectiveDate()));
			}else{
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_constraints"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}

	/**
	 * Build list of choices for planResultsTimingTimingTypeValue.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanResultsTimingPeriodTypeValueOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("", ""));
		if (getPlanResultsTiming() != null && getPlanResultsTiming().getPeriodTypeData() != null) {
			for (int i = 0; i < getPlanResultsTiming().getPeriodTypeData().size(); i++) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(getPlanResultsTiming().getPeriodTypeData().get(i).getPeriodTypeCode(),
						getPlanResultsTiming().getPeriodTypeData().get(i).getPeriodTypeDisplay()));
			}
		}
		return selectItemsList;
	}
		
	/**
	 * Build list of choices for planResultsTimingFrequencyValue.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanResultsTimingFrequencyValueOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("", ""));
		if (getPlanResultsTiming() != null && getPlanResultsTiming().getFrequencyData() != null) {
			for (int i = 0; i < getPlanResultsTiming().getFrequencyData().size(); i++) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(getPlanResultsTiming().getFrequencyData().get(i).getFrequencyCode(),
						getPlanResultsTiming().getFrequencyData().get(i).getFrequencyDisplay()));
			}
		}
		return selectItemsList;
	}
		
	/**
	 * Build list of choices for planResultsOutputTrx.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanResultsOutputTrxOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("", ""));
		if (getPlanResults() != null && getPlanResults().getPlanOutputTrxList() != null) {
			for (int i = 0; i < getPlanResults().getPlanOutputTrxList().size(); i++) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(getPlanResults().getPlanOutputTrxList().get(i).getCode(), getPlanResults().getPlanOutputTrxList().get(i).getLabel()));
			}
		}
		return selectItemsList;
	}	
	
	/**
	 * Respond to a click on the <em>Calculate Next Date</em> button.
	 * 
	 */
	public void calcNextDate()throws WebServiceException {
		if(validateOnSubmit()){
			BWSessionData sessionData = (BWSessionData) getSessionData();
			BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		
			Plan request = (Plan) getBean("plan");
			request.setRollback("yes");
		
			UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
			request.setUserAuthRequest(userAuthRequest);
		
			PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
			sourceInfo.setSourceInfoDate(userContext.getPlanInfo().getHistoryDate());
			sourceInfo.setSourceInfoCode(userContext.getPlanInfo().getSourceInfoId());
			sourceInfo.setSourceInfoLabel(userContext.getPlanInfo().getSourceInfoName());
			sourceInfo.setSourceInfoOid(userContext.getPlanInfo().getSourceInfoOid());
		
			TimingConstraintsSourceInfo planInfoConstraintsTiming = new TimingConstraintsSourceInfo();
			planInfoConstraintsTiming.setPeriodType(planResultsTiming.getPeriodTypeValue());
			planInfoConstraintsTiming.setFrequencyFactor(planResultsTiming.getFrequencyFactor()); 
			planInfoConstraintsTiming.setFrequency(planResultsTiming.getFrequencyValue());
			planInfoConstraintsTiming.setEffectiveDate((DateHelper.toFormattedNumericString(planResultsTiming.getPlanStartDate())));
			sourceInfo.setSourceTiming(planInfoConstraintsTiming);
		
			PlanRequest planRequest = (PlanRequest) getBean("planRequest");
			planRequest.setTransRefGUID("PlanCons");
			planRequest.setTransType("modify");
			planRequest.setTransSubType("modify");
			planRequest.setSourceInfo(sourceInfo);
			request.setPlanRequest(planRequest);
			try {
			// Invoke Calculate Next Date Web Service
				Plan response = (Plan) getStub().process(
						request);
				if (response.getPlanResponse() != null
						&& response.getPlanResponse().getPlanResults() != null
						&& response.getPlanResponse().getPlanResults().getReturnTiming() != null) {
					planResultsTiming.setTerminationDate(response.getPlanResponse().getPlanResults().getReturnTiming().getTerminationDate());
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new WebServiceException(e.getMessage());
			}catch(Throwable e){
				e.printStackTrace();
			}
		}
	}

	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit() throws WebServiceException {
		
		if (validateOnSubmit()) {
			BWSessionData sessionData = (BWSessionData) getSessionData();
			BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
			userContext.getPlanInfo().setSourceInfoPlanPurpose(getPlanResults().getBatchInd());
			Plan request = (Plan) getBean("plan");

			UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
			request.setUserAuthRequest(userAuthRequest);

			PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
			sourceInfo.setSourceInfoDate(userContext.getPlanInfo().getHistoryDate());
			sourceInfo.setSourceInfoOid(userContext.getPlanInfo().getSourceInfoOid());
			
			TimingConstraintsSourceInfo planInfoConstraintsTiming = new TimingConstraintsSourceInfo();
			planInfoConstraintsTiming.setPeriodType(planResultsTiming.getPeriodTypeValue());
			planInfoConstraintsTiming.setFrequencyFactor(planResultsTiming.getFrequencyFactor()); 
			planInfoConstraintsTiming.setFrequency(planResultsTiming.getFrequencyValue());
			planInfoConstraintsTiming.setEffectiveDate((DateHelper.toFormattedNumericString(planResultsTiming.getPlanStartDate())));
			
			sourceInfo.setSourceTiming(planInfoConstraintsTiming);
			sourceInfo.setSourceInfoAccountNumber(planResults.getAccountNumber());
			sourceInfo.setSourceInfoOutputTrx(planResults.getOutputTrx());
			
			PlanRequest planRequest = (PlanRequest) getBean("planRequest");
			planRequest.setSourceInfo(sourceInfo);
			planRequest.setTransRefGUID("PlanCons");
			planRequest.setTransType("modify");
			planRequest.setTransSubType("modify");
			request.setPlanRequest(planRequest);
			try {
				// Invoke Processing Schedule update Web Service
				Plan response = (Plan) getStub().process(request);
				if (response != null && response.getPlanResponse() != null) {
					setPlanResultsTiming(response.getPlanResponse().getPlanResults().getReturnTiming());
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					FacesUtils.resetManagedBean("ProcessingScheduleBackingBean");
				} else {
					FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new WebServiceException(e.getMessage());
			} catch (Throwable e) {
				e.printStackTrace();
			}
		}
		return null;
	}

	/**
	 * Validates form input data.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnSubmit() {

		if(planResultsTiming.getPeriodTypeValue() == null || planResultsTiming.getPeriodTypeValue().trim().equals("")){
			planResultsTiming.setPeriodTypeValue("cal");
		}	
		
		if(planResultsTiming.getFrequencyValue() == null || planResultsTiming.getFrequencyValue().trim().equals("")){
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_frequency"));
		}	
				
		if(planResults.getOutputTrx() == null || planResults.getOutputTrx().equals("")){
			planResults.setOutputTrx("no_trx");
		}
		
		if(planResultsTiming.getFrequencyFactor() == null || planResultsTiming.getFrequencyFactor().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_frequency_factor"));
		}
		
		if (planResultsTiming.getPlanStartDate() != null || !planResultsTiming.getPlanStartDate().equals("")){
			Date effectiveDate=DateHelper.parseDate(planResults.getEffectiveDate());
			if(planResultsTiming.getPlanStartDate().before(effectiveDate)){
				FacesUtils.addErrorMessage(errorUtil.getMessage("start_date_before_effective_date"));
			}
		}
		if(FacesUtils.hasErrorMessages()) {
			return false;
		}
		return true;
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button. Cancels all the Result
	 * changes
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("ProcessingScheduleBackingBean");
		return "PROCESSINGSCHEDULE";
	}
}
