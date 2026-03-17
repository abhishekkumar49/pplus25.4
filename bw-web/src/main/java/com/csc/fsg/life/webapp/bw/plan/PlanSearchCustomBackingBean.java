package com.csc.fsg.life.webapp.bw.plan;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.plan.bo.Plan;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.bw.plan.bo.PlanRequest;
import com.csc.fsg.life.bw.plan.bo.PlanResult;
import com.csc.fsg.life.bw.plan.bo.PlanType;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0180, PPLUS-2609, PPLUSDEV-4705 */

public class PlanSearchCustomBackingBean extends PlanSearchBackingBean {

	private FacesErrorUtil errorUtil = null;
	private PlanResult planResult;
	private boolean submitRendered;
	private boolean searchRendered;
	private boolean planPageTypeRendered;

	/**
	 * Default constructor.
	 */
	public PlanSearchCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.bw.plan.PlanSearchCustom");
	}

	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (isInitialized()) {
			return;
		}
		super.init();
		setSubmitRendered(false);
		setSearchRendered(false);
		planResults = null;
		// Set the Effective Date to the Current Date
		planInfo.setPlanEffDate(new Date());
		planInfo.setPlanType("");
		planInfo.setSourceInfoId("");
		planInfo.setSourceInfoName("");
		// Set Session to General
		BWSessionData sessionData = (BWSessionData) getSessionData();
		sessionData.initGeneral();
		
		if(FacesUtils.getRequestAttribute("FROM_EXPORT") != null && FacesUtils.getRequestAttribute("FROM_EXPORT").equals(true)){
			setPlanPageTypeRendered(true);
		}else{
			// Set Plan Page Type radio to "Plan Production".
			if(getPlanPageType() == null || getPlanPageType().equals("")) {
				setPlanPageType("PP");
			}
			setPlanPageTypeRendered(false);
		}
		FacesUtils.removeSessionAttribute("FROM_PAGE");
		//Clear the Formula Return and set Formula Info to null
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		userContext.setFormulaInfo(null);
		userContext.setPlanInfo(null);
	}

	/**
	 * Cancel button click event resets the page to initial state
	 * 
	 */
	public void processCancel() {
		FacesUtils.resetManagedBean("PlanProductionSearchBackingBean");
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null,null);
		FacesContext.getCurrentInstance().renderResponse();

	}

	/**
	 * Fetch the input data for Plan Production Search
	 * 
	 * @throws WebServiceException
	 */
	private void fetchPlanProdSearchData() throws WebServiceException {

		PlanRequest planRequest = (PlanRequest) getBean("planRequest");
		if(planInfo.getSourceInfoName() != null)
			planInfo.setSourceInfoName(planInfo.getSourceInfoName().toUpperCase());
		planInfo.getSourceInfoType().clear();
		planInfo.getSourceInfoType().add(planInfo.getPlanType() != null ? planInfo.getPlanType() : "");
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		planInfo.setSourceInfoLast(maxRecordCount);
		planRequest.setSourceInfo(planInfo);
		planRequest.setTransSubType("search");
		planRequest.setTransType("100");
		Plan request = (Plan) getBean("plan");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		request.setPlanRequest(planRequest);
		try {
			// Invoke Plan Production Search Web Service
			Plan response = (Plan) getStub().process(request);
			if (response != null && response.getPlanResponse() != null) {
				setPlanResults(response.getPlanResponse().getPlanResults());
				if (planResults == null)
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_record"));
				else if (response.getPlanResponse().getPlanResults().getMoreIndicator() != null
						&& response.getPlanResponse().getPlanResults().getMoreIndicator().equalsIgnoreCase("yes")) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("search_refinement_required", maxRecordCount));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * An override of the base class is provided in order to add
	 * the radio button options.
	 * 
	 * @return the list of choices.
	 */
	@Override
	public List<SelectItem> getPlanPageTypeOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// create a JSF select item for each value
		selectItemsList.add(new SelectItem("PC", "Plan Construction"));
		selectItemsList.add(new SelectItem("PP", "Plan Production"));
		return selectItemsList;
	}

	/**
	 * An override of the base class is provided in order to add logic required
	 * to sort the dropdown options.
	 * 
	 * @return A list of options to populate the dropdown
	 *         <em>Type of Search</em> in the Plan Type.
	 */
	@Override
	public List<SelectItem> getPlanInfoPlanTypeOptions() {
		List<PlanType> planTypes = fetchPlanTypeOptions();
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		
		selectItemsList.add(new SelectItem("", "All Plan Types"));
		if(planTypes != null && planTypes.size() > 0) {
			for (int i = 0; i < planTypes.size(); i++) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(planTypes.get(i).getCode(), planTypes.get(i).getLabel()));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Fetch all the Plan Type Available Options
	 * 
	 * @throws WebServiceException
	 */
	private List<PlanType> fetchPlanTypeOptions() {

		PlanRequest planRequest = (PlanRequest) getBean("planRequest");
		planRequest.setSourceInfo((PlanInfo)getBean("planInfo"));
		planRequest.setTransType("initial");
		planRequest.setTransSubType("search");
		
		Plan request = (Plan) getBean("plan");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		request.setPlanRequest(planRequest);
		try {
			// Invoke Plan Production Search Initial Web Service
			Plan response = (Plan) getStub().process(
					request);
			if(response != null && response.getPlanResponse() != null && response.getPlanResponse().getPlanResults() != null) {
				return response.getPlanResponse().getPlanResults().getPlanTypes();
			}

		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return null;
	}

	/**
	 * Search button click event
	 * 
	 * @throws WebServiceException
	 */
	public void search() {
		setSubmitRendered(false);
		planResultDataClearSelectedPage();
		if (validateSearch()) {
			planInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(planInfo.getPlanEffDate()));
			try {
				this.fetchPlanProdSearchData();

			} catch (WebServiceException e) {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			}
		}
	}
	
	/**
	 * Value Change Event for the radio button clicked by user.
	 */
	public void onPlanPageTypeChange(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		planPageType = event.getNewValue().toString();
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void planResultSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		planResult = getPlanResultSelectedObject();
		processSubmit();

	}

	public void setSubmitRendered(boolean b) {
		submitRendered = b;
	}

	/**
	 * @return the submitRendered
	 */
	public boolean isSubmitRendered() {
		return submitRendered;
	}

	/**
	 * @return the searchRendered
	 */
	public boolean isSearchRendered() {
		return searchRendered;
	}
	
	public boolean isCancelRendered() {
		return fieldChangeInd;
	}

	/**
	 * @return the planPageTypeRendered
	 */
	public boolean isPlanPageTypeRendered() {
		return planPageTypeRendered;
	}

	/**
	 * @param planPageTypeRendered the planPageTypeRendered to set
	 */
	public void setPlanPageTypeRendered(boolean planPageTypeRendered) {
		this.planPageTypeRendered = planPageTypeRendered;
	}

	/**
	 * @param searchRendered
	 *            the searchRendered to set
	 */
	public void setSearchRendered(boolean searchRendered) {
		this.searchRendered = searchRendered;
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processSubmit() {
		if (planResult != null) {
			planInfo.setSourceInfoOid(planResult.getOid());
			planInfo.setSourceInfoId(planResult.getPlanID());
			planInfo.setSourceInfoName(planResult.getPlanName());
			planInfo.setPlanEffDate(DateHelper.parseDate(planResult.getEffectiveDate()));
			planInfo.setPlanType(planResult.getPlanTypeCore());
			planInfo.setPlanTypeLabel(planResult.getPlanType());
			planInfo.getSourceInfoType().clear();
			planInfo.getSourceInfoType().add(planResult.getPlanTypeCore());			
			planInfo.setSigmaPlan(planResult.getPlanBypass() != null
					&& planResult.getPlanBypass().equals("none") ? true : false);
			BWSessionData sessionData = (BWSessionData) getSessionData();
			sessionData.initPlanProduction(planInfo);
			
			if (getPlanPageType() != null && getPlanPageType().equalsIgnoreCase("PC")) {
				FacesUtils.setSessionAttribute("FROM_PAGE", "PLAN_CONSTRUCTION");
			}
			if (planPageTypeRendered) {
				FacesUtils.setRequestAttribute("TO_EXPORT", true);
				FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(), null,"EXPORT");
			} else if (getPlanPageType().equals("PC")){
				FacesContext.getCurrentInstance().getApplication().getNavigationHandler().
				handleNavigation(FacesContext.getCurrentInstance(), null, "PLAN_CONSTRUCTION_MAINTENANCE");
			} else if (getPlanPageType().equals("PP")) {
				//set Batch Indicator required in Processing schedule Page in PP mode
				fetchPlanResults();
				FacesContext.getCurrentInstance().getApplication().getNavigationHandler().
				handleNavigation(FacesContext.getCurrentInstance(), null, "BONUSRESULTS");
			}
		}
	}
	
	/**
	 * Fetch the input data for Plan Results
	 * 
	 * @throws WebServiceException
	 */
	private void fetchPlanResults() {

		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		
		Plan request = (Plan) getBean("plan");
		
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
		if (userContext.getPlanInfo().getHistoryDate() != null) {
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
			if(response != null && response.getPlanResponse() != null && response.getPlanResponse().getPlanResults() != null) {
				userContext.getPlanInfo().setSourceInfoPlanPurpose(response.getPlanResponse().getPlanResults().getBatchInd());
				userContext.getPlanInfo().setPlanType(response.getPlanResponse().getPlanResults().getPlanTypeValue());
				userContext.getPlanInfo().setSourceInfoFlowInd(response.getPlanResponse().getPlanResults().getFlowInd());
				userContext.getPlanInfo().setHistoryDate(DateHelper.toFormattedNumericString(new Date()));
				userContext.getPlanInfo().setAgentDetailLevel(response.getPlanResponse().getPlanResults().getConstraints().getAgentHierarchy().getAgentDetailLevel());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Returns the data model for the bonusResult table.
	 * 
	 * @return the data model for the bonusResult table.
	 */
	public List<PlanResult> getPlanResultTableModel()

	{
		planResultTableModel = new ArrayList<PlanResult>();
		if (getPlanResults() != null
				&& getPlanResults().getPlanResult() != null) {
			List<PlanResult> valuesBO = getPlanResults().getPlanResult();

			// Build a new list so sorting doesn't affect business object.

			for (int i = 0; i < valuesBO.size(); i++) {
				PlanResult res = (PlanResult) valuesBO.get(i);

				planResultTableModel.add(res);
			}

			// Sort list
			planResultSorter.sort(planResultTableModel);
		}

		return planResultTableModel;
	}

	/**
	 * Validate search functionality
	 * 
	 * @return boolean to indicate whether validation is successful or not
	 */
	private boolean validateSearch() {

		if (planInfo.getPlanEffDate() == null) {
			FacesUtils.addErrorMessage(errorUtil
					.getMessage("no_effective_date"));
		}
//		if ((planInfo.getSourceInfoId() == null || planInfo.getSourceInfoId()
//				.equalsIgnoreCase("") )&& (planInfo.getSourceInfoId() == null ||
//			planInfo.getSourceInfoName().equalsIgnoreCase(""))){
//			FacesUtils.addErrorMessage(errorUtil
//					.getMessage("either_plan_id_or_plan_name"));
//		}
		
		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}

}