package com.csc.fsg.life.webapp.bw.plan;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.faces.context.FacesContext;
import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaBuilderInfo;
import com.csc.fsg.life.bw.plan.bo.Plan;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.bw.plan.bo.PlanRequest;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaBuilderSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/*Modifications: T0180*/

public class PlanConstructionMaintenanceCustomBackingBean extends
		PlanConstructionMaintenanceBackingBean {

	private FacesErrorUtil errorUtil = null;
	private boolean historyDateSelected = false;
	DateFormat sdfFormat = new SimpleDateFormat("MM/dd/yyyy");
	 DateFormat sdfReFormat = new SimpleDateFormat("yyyyMMdd");
	/**
	 * @return the historyDateSelected
	 */
	public boolean isHistoryDateSelected() {
		return historyDateSelected;
	}

	/**
	 * @param historyDateSelected the historyDateSelected to set
	 */
	public void setHistoryDateSelected(boolean historyDateSelected) {
		this.historyDateSelected = historyDateSelected;
	}

	/**
	 * Default constructor.
	 */
	public PlanConstructionMaintenanceCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.bw.plan.PlanConstructionMaintenanceCustom");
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
		if(userContext.getPlanInfo().getHistoryDate() != null) {
			setHistoryDateSelected(true);
			sourceInfo.setSourceInfoDate(userContext.getPlanInfo().getHistoryDate());
		} else
			sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		sourceInfo.setPlanEffDate(userContext.getPlanInfo().getPlanEffDate());	
		sourceInfo.setSourceInfoCode(userContext.getPlanInfo().getSourceInfoId());
		sourceInfo.setSourceInfoOid(userContext.getPlanInfo().getSourceInfoOid());
				
		PlanRequest planRequest = (PlanRequest) getBean("planRequest");
		planRequest.setTransRefGUID("PlanCons");
		planRequest.setTransType("modify");
		planRequest.setTransSubType("modify");
		planRequest.setSourceInfo(sourceInfo);
		request.setPlanRequest(planRequest);
		try {
			// Invoke Plan Results Web Service
			Plan response = (Plan) getStub().process(request);
			if(response != null && response.getPlanResponse() != null && response.getPlanResponse().getPlanResults() != null){
				setPlanResults(response.getPlanResponse().getPlanResults());
				sourceInfo.setSourceInfoDate(getPlanResults().getHistoryDate());
				if(response.getPlanResponse().getPlanResults().getEndDate().equals("99999999")) {
					planResults.setPlanEndDate(DateHelper.parseDate("99991231"));
				} else {
					planResults.setPlanEndDate(DateHelper.parseDate(response.getPlanResponse().getPlanResults().getEndDate()));
				}		
				
				formatHistoryDate(response.getPlanResponse().getPlanResults().getHistoryDateList());	
				if(isHistoryDateSelected()) {
					planResults.setHistoryDate(formatHistoryDate(userContext.getPlanInfo().getHistoryDate()));
				}
				else {
					planResults.setHistoryDate(formatHistoryDate(getPlanResults().getHistoryDate()));
				}
				planResults.setPlanStartDate(DateHelper.parseDate(response.getPlanResponse().getPlanResults().getEffectiveDate()));
				if(response.getPlanResponse().getPlanResults().getFlowInd().equalsIgnoreCase("yes")) {
					planResults.setFlowBasedPlan(true);
				} else {
					planResults.setFlowBasedPlan(false);
				}
				if(response.getPlanResponse().getPlanResults().getReverseSearch().equalsIgnoreCase("yes")) {
					planResults.setPlanReverseSearch(true);
				} else {
					planResults.setPlanReverseSearch(false);
				}
				setBonusCredit(planResults.getFormulaDisplay());
				setContextElements();
			} else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_constraints"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Set the userContext elements
	 * 
	 */
	private void setContextElements(){
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		userContext.getPlanInfo().setSourceInfoPlanPurpose(getPlanResults().getBatchInd());
		userContext.getPlanInfo().setPlanType(getPlanResults().getPlanTypeValue());
		userContext.getPlanInfo().setSourceInfoFlowInd(getPlanResults().getFlowInd());
		userContext.getPlanInfo().setHistoryDate(reformatHistoryDate(getPlanResults().getHistoryDate()));
		userContext.getPlanInfo().setAgentDetailLevel(getPlanResults().getConstraints().getAgentHierarchy().getAgentDetailLevel());
		sessionData.getSummaryBarViewHelper().setPlanName(getPlanResults().getPlanName());
	}
	
	/**
	 * Format the historyDateList to MM/dd/yyyy
	 * 
	 */
	private void formatHistoryDate(List<String> historyDateList) {
		if (historyDateList != null) {			 
			sdfFormat.setLenient(false);
			 for (int i=0;i<historyDateList.size();i++){
				 Date d = DateHelper.parseDate(historyDateList.get(i));
				 historyDateList.set(i, sdfFormat.format(d));
			 }
		}	
	}

	/**
	 * Format the historyDate to MM/dd/yyyy
	 * 
	 */
	private String formatHistoryDate(String historyDateToFormat)  {	    
		sdfFormat.setLenient(false);
	    Date d = DateHelper.parseDate(historyDateToFormat);
		return sdfFormat.format(d);
	}
	
	/**
	 * Reformat the historyDate to yyyyMMdd
	 * 
	 */
	private String reformatHistoryDate(String hisotryDate) {
		 Date d = DateHelper.parseDate(hisotryDate);
		 return sdfReFormat.format(d);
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
	 * Build list of choices for planResultsHistoryDate.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanResultsHistoryDateOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		if (getPlanResults() != null && getPlanResults().getHistoryDateList() != null) {
			for (int i = 0; i < getPlanResults().getHistoryDateList().size(); i++) {
				// create a JSF select item for each value
				String historyDate=formatHistoryDate(getPlanResults().getHistoryDateList().get(i));
				selectItemsList.add(new SelectItem(getPlanResults().getHistoryDateList().get(i), getPlanResults().getHistoryDateList().get(i)));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for planResultsBatchInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanResultsBatchIndOptions()	{
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("",""));
		if (getPlanResults() != null && getPlanResults().getBatchTypes() != null) {
			for (int i = 0; i < getPlanResults().getBatchTypes().size(); i++) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(getPlanResults().getBatchTypes().get(i)
						.getCode(), getPlanResults().getBatchTypes().get(i).getLabel()));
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
		if (validateOnSubmit()) {

			BWSessionData sessionData = (BWSessionData) getSessionData();
			BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
			userContext.getPlanInfo().setSourceInfoPlanPurpose(getPlanResults().getBatchInd());
			
			Plan request = (Plan) getBean("plan");

			UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
			request.setUserAuthRequest(userAuthRequest);

			PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
			sourceInfo.setSourceInfoDate(reformatHistoryDate(getPlanResults().getHistoryDate()));
			sourceInfo.setSourceInfoCode(userContext.getPlanInfo().getSourceInfoId());
			sourceInfo.setSourceInfoLabel(getPlanResults().getPlanName());
			sourceInfo.setSourceInfoPlanType(getPlanResults().getPlanTypeValue());
			sourceInfo.setSourceInfoOid(userContext.getPlanInfo().getSourceInfoOid());
			sourceInfo.setPlanEffDate(getPlanResults().getPlanStartDate());
			sourceInfo.setSourceInfoFlowInd(getPlanResults().isFlowBasedPlan() ? "yes" : "no");
			sourceInfo.setSourceInfoReverseSearch(getPlanResults().isPlanReverseSearch() ? "yes" : "no");
			sourceInfo.setSourceInfoPlanPurpose(getPlanResults().getBatchInd());
			sourceInfo.setHistoryDate(reformatHistoryDate(getPlanResults().getHistoryDate()));
					
			if (DateHelper.toFormattedNumericString(getPlanResults().getPlanEndDate()).equals("99991231")){
				sourceInfo.setSourceInfoDateEnd("99999999");
			} else {
				sourceInfo.setSourceInfoDateEnd(DateHelper.toFormattedNumericString(getPlanResults().getPlanEndDate()));
			}
			PlanRequest planRequest = (PlanRequest) getBean("planRequest");
			planRequest.setSourceInfo(sourceInfo);
			planRequest.setTransRefGUID("PlanCons");
			planRequest.setTransType("modify");
			planRequest.setTransSubType("modify");
			request.setPlanRequest(planRequest);
			try {
				// Invoke Plan Construction Update Web Service
				Plan response = (Plan) getStub().process(request);
				if (response != null && response.getPlanResponse() != null) {
					sourceInfo.setSourceInfoDate(response.getPlanResponse().getPlanResults().getHistoryDate());
					setPlanResults(response.getPlanResponse().getPlanResults());
					planResults.setPlanTypeValue(response.getPlanResponse().getPlanResults().getPlanTypeValue());
					planResults.setPlanStartDate(DateHelper.parseDate(response.getPlanResponse().getPlanResults().getEffectiveDate()));
					planResults.setFlowBasedPlan(response.getPlanResponse().getPlanResults().getFlowInd().equalsIgnoreCase("yes") ? true : false);
					planResults.setPlanReverseSearch(response.getPlanResponse().getPlanResults().getReverseSearch().equalsIgnoreCase("yes") ? true : false);
					planResults.setHistoryDate(formatHistoryDate(getPlanResults().getHistoryDate()));
					if (response.getPlanResponse().getPlanResults().getEndDate().equals("99999999")) {
						planResults.setPlanEndDate(DateHelper.parseDate("99991231"));
					} else {
						planResults.setPlanEndDate(DateHelper.parseDate(response.getPlanResponse().getPlanResults().getEndDate()));
					}
					setBonusCredit(planResults.getFormulaDisplay());
					formatHistoryDate(response.getPlanResponse().getPlanResults().getHistoryDateList());						
					setContextElements();
						
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					FacesContext .getCurrentInstance().getApplication()
					.getNavigationHandler()	.handleNavigation(FacesContext.getCurrentInstance(), null,	"PLAN_CONSTRUCTION_MAINTENANCE");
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
		setFieldChangeInd(false);
		return null;
	}

	/**
	 * Sets the Bonus/Credit field value by separating the Id in planResults
	 */
	private void setBonusCredit(String formulaDisplay) {
		if(!formulaDisplay .equals("") ) {
			String [] bonus = formulaDisplay .split("-");
			planResults.setFormulaDisplay(bonus[1]);
		} 
	}

	/**
	 * Validates form input data.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnSubmit() {

		if (getPlanResults().getPlanTypeValue() == null || getPlanResults().getPlanTypeValue().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_plan_type"));
		}	
		if (getPlanResults().getPlanEndDate() == null || getPlanResults().getPlanEndDate().equals("")) {
			getPlanResults().setPlanEndDate(DateHelper.parseDate("9999-12-31"));
		}	
		if (getPlanResults().getPlanEndDate() != null && getPlanResults().getPlanStartDate() != null) {
			if (getPlanResults().getPlanEndDate().before(getPlanResults().getPlanStartDate())){
				FacesUtils.addErrorMessage(errorUtil.getMessage("error_date"));
			}
		}	
		if (getPlanResults().getBatchInd() == null || getPlanResults().getBatchInd().trim().equals("")){
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_processing_type"));
		}
		if (getPlanResults().getHistoryDate() != null || ! getPlanResults().getHistoryDate().equals("")){
			if (getPlanResults().getHistoryDate().length() < 10 || getPlanResults().getHistoryDate().length() > 10) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("valid_history_date"));
			}
			Date historyDate=DateHelper.parseDate(getPlanResults().getHistoryDate());
				if (historyDate.before(getPlanResults().getPlanStartDate())){
					FacesUtils.addErrorMessage(errorUtil.getMessage("history_date_less_start_date"));
				}
		} 
		if (getPlanResults().getPlanTypeValue() != null && ! getPlanResults().getPlanTypeValue().equals("")){
			if (getPlanResults().getPlanTypeValue().equalsIgnoreCase("surr")         // Plan Type is Asset Base
					|| getPlanResults().getPlanTypeValue().equalsIgnoreCase("comp")  // Plan Type is Compensation
					|| getPlanResults().getPlanTypeValue().equalsIgnoreCase("ccvrg") // Plan Type is Coverage (Count)
					|| getPlanResults().getPlanTypeValue().equalsIgnoreCase("cppe")  // Plan Type is Production (CPPE Prem)
					|| getPlanResults().getPlanTypeValue().equalsIgnoreCase("cvrg")	 // Plan Type is Coverage (Count)
					|| getPlanResults().getPlanTypeValue().equalsIgnoreCase("fcvrg") // Plan Type is Coverage (Face Amt)
					|| getPlanResults().getPlanTypeValue().equalsIgnoreCase("fplcy") // Plan Type is Production (Volume)
					|| getPlanResults().getPlanTypeValue().equalsIgnoreCase("plcy")  // Plan Type is Production (Policy Count)
					|| getPlanResults().getPlanTypeValue().equalsIgnoreCase("premg") // Plan Type is Premium (Generic)
					|| getPlanResults().getPlanTypeValue().equalsIgnoreCase("prm")   // Plan Type is Premium 
					|| getPlanResults().getPlanTypeValue().equalsIgnoreCase("sles")  // Plan Type is Sales Contest
					|| getPlanResults().getPlanTypeValue().equalsIgnoreCase("usr")) {// Plan Type is First Year Premium
				if (getPlanResults().isFlowBasedPlan()){
					setBonus("");
				}
			}
		}
		
		if (FacesUtils.hasErrorMessages()) {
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
		FacesUtils.resetManagedBean("PlanConstructionMaintenanceBackingBean");
		return "MAINTAINCONSTRAINTS";
	}
	
	/**
	 * Fetch the input data for Plan Results on basis of the historyDate
	 * 
	 * @throws WebServiceException
	 */				
	public void getHistory() throws WebServiceException {
		// TODO Auto-generated method stub
		if (validateGetHistory()) {	
			BWSessionData sessionData = (BWSessionData) getSessionData();
			BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		
			Plan request = (Plan) getBean("plan");
			UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
			request.setUserAuthRequest(userAuthRequest);
			request.setRollback("yes");
		
			PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
			sourceInfo.setSourceInfoDate(reformatHistoryDate(getPlanResults().getHistoryDate()));
			sourceInfo.setSourceInfoCode(userContext.getPlanInfo().getSourceInfoId());
			sourceInfo.setSourceInfoOid(userContext.getPlanInfo().getSourceInfoOid());
			sourceInfo.setPlanEffDate(userContext.getPlanInfo().getPlanEffDate());
				
			PlanRequest planRequest = (PlanRequest) getBean("planRequest");
			planRequest.setTransRefGUID("PlanCons");
			planRequest.setTransType("modify");
			planRequest.setTransSubType("modify");
			planRequest.setSourceInfo(sourceInfo);
			request.setPlanRequest(planRequest);
			try {
				// Invoke Plan Construction Update Web Service
				Plan response = (Plan) getStub().process(request);
				if (response != null && response.getPlanResponse() != null) {
					setPlanResults(response.getPlanResponse().getPlanResults());
					planResults.setPlanTypeValue(response.getPlanResponse().getPlanResults().getPlanTypeValue());
					setBonus(this.bonus);
					if (response.getPlanResponse().getPlanResults().getEndDate().equals("99999999")) {
						planResults.setPlanEndDate(DateHelper.parseDate("99991231"));
					} else {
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
					planResults.setHistoryDate(formatHistoryDate(getPlanResults().getHistoryDate()));
					setBonusCredit(planResults.getFormulaDisplay());
					formatHistoryDate(response.getPlanResponse().getPlanResults().getHistoryDateList());						
					setContextElements();	
					setFieldChangeInd(false);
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
	}
	
	/**
	 * Validates form input data.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateGetHistory() {
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		if (getPlanResults().getHistoryDate() != null || ! getPlanResults().getHistoryDate().equals("")) {
			if (getPlanResults().getHistoryDate().length() < 10 || getPlanResults().getHistoryDate().length() > 10) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("valid_history_date"));
			}
			Date historyDate=DateHelper.parseDate(getPlanResults().getHistoryDate());
				if (historyDate.before(userContext.getPlanInfo().getPlanEffDate())) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("history_date_less_start_date"));
				}
		} 
		if (FacesUtils.hasErrorMessages()) {
			return false;
		}
		return true;
	}
	
	/**
	 * Respond to a click on the <em>Get Formula</em> button. 
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void getFormula() {
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		FormulaBuilderInfo formulaInfo = (FormulaBuilderInfo) getBean("formulaInfo");
		PlanInfo planInfo = (PlanInfo)userContext.getPlanInfo();
		
		// View the Formula associated with the Plan.
		if (getPlanResults().getFormulaDisplay() != null && !getPlanResults().getFormulaDisplay().equals("")) {
			formulaInfo.setSourceInfoDate(reformatHistoryDate(getPlanResults().getHistoryDate()));
			formulaInfo.setSourceInfoOid(planInfo.getSourceInfoOid());
			sessionData.initFormulaBuilder(formulaInfo, planInfo);
			sessionData.getFormulaSessionData().setEventTriggered(FormulaBuilderSessionData.VIEW_PLAN_FORMULA);
			sessionData.getFormulaSessionData().setCurrentFormulaInfo(formulaInfo);
			sessionData.getFormulaSessionData().setPlanInfo(planInfo);
			FacesContext
					.getCurrentInstance()
					.getApplication()
					.getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "FORMULATEMPLATE_GENERAL");
		} else { // Assign existing Formula to the Plan.
			formulaInfo.setPlanOid(planInfo.getSourceInfoOid());
			formulaInfo.setSourceInfoDate(reformatHistoryDate(getPlanResults().getHistoryDate()));
			sessionData.initFormulaBuilder(formulaInfo, planInfo);
			sessionData.getFormulaSessionData().setEventTriggered(FormulaBuilderSessionData.ASSIGN_FORMULA_TO_PLAN);
			sessionData.getFormulaSessionData().setPlanInfo(planInfo);
			FacesContext
					.getCurrentInstance()
					.getApplication()
					.getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "FORMULATEMPLATE_SEARCH");
		}
	}
	
	/**
	 * Respond to a click on the <em>Create Formula</em> button. 
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void createFormula() {
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		PlanInfo planInfo = (PlanInfo)userContext.getPlanInfo();
		FormulaBuilderInfo formulaInfo = (FormulaBuilderInfo) getBean("formulaInfo");
		formulaInfo.setSourceInfoDate(reformatHistoryDate(getPlanResults().getHistoryDate()));
		formulaInfo.setSourceInfoOid(planInfo.getSourceInfoOid());
		sessionData.initFormulaBuilder(formulaInfo, planInfo);
		sessionData.getFormulaSessionData().setEventTriggered(FormulaBuilderSessionData.ASSIGN_NEW_FORMULA_TO_PLAN);
		sessionData.getFormulaSessionData().setPlanInfo(planInfo);
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "FORMULATEMPLATE_GENERAL");
	}
}
