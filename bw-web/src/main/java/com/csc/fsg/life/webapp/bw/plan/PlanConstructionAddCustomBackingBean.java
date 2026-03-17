package com.csc.fsg.life.webapp.bw.plan;

import java.util.ArrayList;
import java.util.List;

import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.plan.bo.Plan;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.bw.plan.bo.PlanRequest;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/*Modifications: T0180*/

public class PlanConstructionAddCustomBackingBean extends
		PlanConstructionAddBackingBean {

	private FacesErrorUtil errorUtil = null;
	
	/**
	 * Default constructor.
	 */
	public PlanConstructionAddCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.bw.plan.PlanConstructionAddCustom");
	}
	
	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (!isInitialized()) {
			super.init();
			fetchPlanResults();
		}
	}
		
	/**
	 * Fetch the input data for Plan Results
	 * 
	 * @throws WebServiceException
	 */
	private void fetchPlanResults() throws WebServiceException {

		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData
				.getUserContext();
		Plan request = (Plan) getBean("plan");
		
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		PlanRequest planRequest = (PlanRequest) getBean("planRequest");
		planRequest.setTransRefGUID("PlanCons");
		planRequest.setTransType("initial");
		planRequest.setTransSubType("create");
		request.setPlanRequest(planRequest);
		try {
			// Invoke Plan Results Web Service
			Plan response = (Plan) getStub().process(request);
			if(response != null && response.getPlanResponse() != null){
				setPlanResults(response.getPlanResponse().getPlanResults());
			}
			else{
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_constraints"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Build list of choices for getPlanResultsPlanTypeValueOptions.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanResultsPlanTypeValueOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("",""));
		if (getPlanResults() != null && getPlanResults().getPlanTypes() != null) {
			for (int i = 0; i < getPlanResults().getPlanTypes().size(); i++) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(getPlanResults().getPlanTypes().get(i)
						.getCode(), getPlanResults().getPlanTypes().get(i).getLabel()));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit() throws WebServiceException {
		String pageToNavigate = null;
		if (validateOnSubmit()) {
			
			BWSessionData sessionData = (BWSessionData) getSessionData();
			Plan request = (Plan) getBean("plan");

			UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
			request.setUserAuthRequest(userAuthRequest);

			PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
			sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getPlanResults().getPlanStartDate()));
			sourceInfo.setSourceInfoCode(getPlanResults().getPlanID());
			sourceInfo.setSourceInfoLabel(getPlanResults().getPlanName());
			sourceInfo.setSourceInfoPlanType(getPlanResults().getPlanTypeValue());
			if (getPlanResults().isFlowBasedPlan()) {
				sourceInfo.setSourceInfoFlowInd("yes");
			} else {
				sourceInfo.setSourceInfoFlowInd("no");
			}
			if (getPlanResults().isPlanReverseSearch()) {
				sourceInfo.setSourceInfoReverseSearch("yes");
			} else {
				sourceInfo.setSourceInfoReverseSearch("no");
			}
			sourceInfo.setPlanEffDate(getPlanResults().getPlanStartDate());
			String endDate=DateHelper.toFormattedNumericString(getPlanResults().getPlanEndDate());
			if(endDate.equals("99991231")){
				sourceInfo.setSourceInfoDateEnd("99999999");
			}else{
				sourceInfo.setSourceInfoDateEnd(endDate);
			}
			
			PlanRequest planRequest = (PlanRequest) getBean("planRequest");
			planRequest.setSourceInfo(sourceInfo);
			planRequest.setTransRefGUID("PlanCons");
			planRequest.setTransType("create");
			planRequest.setTransSubType("create");
			request.setPlanRequest(planRequest);
			try {
				// Invoke Plan Production Constraints Web Service
				Plan response = (Plan) getStub().process(request);
				if (response != null && response.getPlanResponse() != null) {
					if (response.getPlanResponse().getPlanResults().getError_message() != null) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("duplicate_product"));
						return null;
					} else {
						setPlanResults(response.getPlanResponse().getPlanResults());
						String responseEndDate=response.getPlanResponse().getPlanResults().getEndDate();
						if(responseEndDate.equals("99999999")){
							planResults.setPlanEndDate(DateHelper.parseDate("99991231"));
						}else{
							planResults.setPlanEndDate(DateHelper.parseDate(response.getPlanResponse().getPlanResults().getEndDate()));
						}
						planResults.setPlanStartDate(DateHelper.parseDate(response.getPlanResponse().getPlanResults().getEffectiveDate()));
						if (response.getPlanResponse().getPlanResults().getFlowInd().equalsIgnoreCase("yes")) {
							planResults.setFlowBasedPlan(true);
						} else {
							planResults.setFlowBasedPlan(false);
						}
						if (response.getPlanResponse().getPlanResults().getReverseSearch().equalsIgnoreCase("yes")) {
							planResults.setPlanReverseSearch(true);
						} else {
							planResults.setPlanReverseSearch(false);
						}						
						FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
						pageToNavigate = "PLAN_CONSTRUCTION_MAINTENANCE";
						// Add Plan Info to the session
						PlanInfo planInfo= new PlanInfo();
						planInfo.setSourceInfoId(planResults.getPlanID());
						planInfo.setSourceInfoDate(planResults.getEffectiveDate());
						planInfo.setSourceInfoOid(planResults.getPlanOid());
						planInfo.setPlanEffDate(planResults.getPlanStartDate());
						FacesUtils.setSessionAttribute("FROM_PAGE", "PLAN_CONSTRUCTION");
						sessionData.initPlanProduction(planInfo);
					}
				} else {
					FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
				}
				setFieldChangeInd(false);
			} catch (Exception e) {
				e.printStackTrace();
				throw new WebServiceException(e.getMessage());
			} catch (Throwable e) {
				e.printStackTrace();
			}
		}
		return pageToNavigate;
	}

	/**
	 * Validates form input data.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnSubmit() {

		if(getPlanResults().getPlanTypeValue() == null || getPlanResults().getPlanTypeValue().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_plan_type"));
		}	
		if(getPlanResults().getPlanEndDate() == null || getPlanResults().getPlanEndDate().equals("")) {
			getPlanResults().setPlanEndDate(DateHelper.parseDate("9999-12-31"));
		}	
		if(!(getPlanResults().getPlanEndDate() == null ||getPlanResults().getPlanEndDate().equals(""))) {
			if(!(getPlanResults().getPlanStartDate() == null || getPlanResults().getPlanStartDate().equals(""))) {
				if(getPlanResults().getPlanEndDate().compareTo(getPlanResults().getPlanStartDate())<0){
					FacesUtils.addErrorMessage(errorUtil.getMessage("error_date"));
				}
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
		FacesUtils.resetManagedBean("PlanConstructionAddBackingBean");
		return "ADDCONSTRAINTS";
	}
}
