/*Modifications: T0180*/
package com.csc.fsg.life.webapp.bw.plan;

import java.util.ArrayList;
import java.util.List;

import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.plan.bo.BypassFieldConstraintsSourceInfo;
import com.csc.fsg.life.bw.plan.bo.Constraints;
import com.csc.fsg.life.bw.plan.bo.Plan;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.bw.plan.bo.PlanRequest;
import com.csc.fsg.life.bw.plan.bo.StatusConstraintsSourceInfo;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class MiscellaneousConstraintsCustomBackingBean extends
		MiscellaneousConstraintsBackingBean {

	private FacesErrorUtil errorUtil = null;
	private Constraints constraints;
	private String calcMode;
	
	public Constraints getConstraints() {
		return constraints;
	}

	public void setConstraints(Constraints constraints) {
		this.constraints = constraints;
	}
	
	/**
	 * @param calcMode the calcMode to set
	 */
	public void setCalcMode(String calcMode) {
		this.calcMode = calcMode;
	}

	/**
	 * @return the calcMode
	 */
	public String getCalcMode() {
		return calcMode;
	}

	/**
	 * Default constructor.
	 */
	public MiscellaneousConstraintsCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.bw.plan.MiscellaneousConstraintsCustom");
	}
	
	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (!isInitialized()) {
			super.init();
			fetchConstraintsData();
		}
		if (FacesUtils.getSessionAttribute("FROM_PAGE") != null
				&& ((String) FacesUtils.getSessionAttribute("FROM_PAGE")).equals("PLAN_CONSTRUCTION")) {
			setFromPlanProd("N");
		} else {
			setFromPlanProd("Y");
		}
		planTypeCheck();
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext context = (BWUserContext) sessionData.getUserContext();

		PlanInfo planInfo = context.getPlanInfo();
		if (planInfo != null) {
			if (getConstraints().getStatus() != null && getConstraints().getStatus().getReturnTypeList() != null
					&& getConstraints().getStatus().getReturnTypeList().getReturnSelected() != null){
				if (getConstraints().getStatus().getPlanType().equals("premium")) {
					this.miscPremium = getConstraints().getStatus().getReturnTypeList().getReturnSelected();
				} else if (getConstraints().getStatus().getPlanType().equals("compensation")){
					this.miscCommission = getConstraints().getStatus().getReturnTypeList().getReturnSelected();
				}
			}
			if (getConstraints().getStatus() != null && getConstraints().getStatus().getReturnStatusList() != null
					&& getConstraints().getStatus().getReturnStatusList().getReturnSelected() != null)
				this.statusConstraint = getConstraints().getStatus().getReturnStatusList().getReturnSelected();
		}

	}
	
	/**
	 * Check for the planType for enabling and disabling of the Page fields
	 */
	private void planTypeCheck() {
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		if (userContext.getPlanInfo().getPlanType() != null) {
			String planType = userContext.getPlanInfo().getPlanType();
			String flowInd = userContext.getPlanInfo().getSourceInfoFlowInd();
			if ((planType.equalsIgnoreCase("surr") // Plan Type is Asset Base
					|| planType.equalsIgnoreCase("comp")  // Plan Type is Compensation
					|| planType.equalsIgnoreCase("cvrg")  // Plan Type is Coverage (Count)
					|| planType.equalsIgnoreCase("fcvrg") // Plan Type is Coverage (Face Amt)
					|| planType.equalsIgnoreCase("ccvrg") // Plan Type is Coverage (Cash Val)
					|| planType.equalsIgnoreCase("prm")   // Plan Type is Premium 
					|| planType.equalsIgnoreCase("premg") // Plan Type is Premium (Generic)
					|| planType.equalsIgnoreCase("cppe")  // Plan Type is Production (CPPE Prem)
					|| planType.equalsIgnoreCase("plcy")  // Plan Type is Production (Policy Count)
					|| planType.equalsIgnoreCase("fplcy") // Plan Type is Production (Volume) 
					|| planType.equalsIgnoreCase("sles")) // Plan Type is Sales Contest
					&& flowInd != null && flowInd.equalsIgnoreCase("yes")) {
				
				setPlanType(planType);
				setFlowInd("Y");
			} else if ((planType.equalsIgnoreCase("surr") // Plan Type is Asset Base
					|| planType.equalsIgnoreCase("comp")  // Plan Type is Compensation
					|| planType.equalsIgnoreCase("cvrg")  // Plan Type is Coverage (Count)
					|| planType.equalsIgnoreCase("fcvrg") // Plan Type is Coverage (Face Amt)
					|| planType.equalsIgnoreCase("ccvrg") // Plan Type is Coverage (Cash Val)
					|| planType.equalsIgnoreCase("usr")   // Plan Type is First Year Premium
					|| planType.equalsIgnoreCase("prm")   // Plan Type is Premium
					|| planType.equalsIgnoreCase("premg") // Plan Type is Premium (Generic)
					|| planType.equalsIgnoreCase("cppe")  // Plan Type is Production (CPPE Prem)
					|| planType.equalsIgnoreCase("plcy")  // Plan Type is Production (Policy Count)
					|| planType.equalsIgnoreCase("fplcy") // Plan Type is Production (Volume)
					|| planType.equalsIgnoreCase("sles")) // Plan Type is Sales Contest
					&& flowInd != null && flowInd.equalsIgnoreCase("no")) {
				
				setPlanType(planType);
				setFlowInd("N");
			}
		} else {
			setPlanType("Y");
		}
	}

	/**
	 * Fetch the input data for Plan Production Constraints
	 * 
	 * @throws WebServiceException
	 */
	private void fetchConstraintsData() throws WebServiceException {

		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		
		Plan request = (Plan) getBean("plan");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		PlanInfo sourceInfo = new PlanInfo(); 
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
			if(response != null && response.getPlanResponse() != null){
				setConstraints(response.getPlanResponse().getConstraints());
				setCalcMode(response.getPlanResponse().getConstraints().getBypassField().getBypassField());
				bypassField = getConstraints().getBypassField();
			}		
			else
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_constraints"));
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Build list of choices for statusPlanType.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatusPlanTypeOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();

		if (getConstraints() != null && getConstraints().getStatus().getPlanType() != null) {
			// create a JSF select item for each value
			String planType = getConstraints().getStatus().getPlanType();
			selectItemsList.add(new SelectItem(planType, planType));
		}
		return selectItemsList;
	}

	/**
	 * Build list of choices for statusConstraint.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatusConstraintOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		if (getConstraints() != null && getConstraints().getStatus() != null && getConstraints().getStatus().getReturnStatusList() != null)
			for (int i = 0; i < getConstraints().getStatus().getReturnStatusList().getReturnCodeList().size(); i++) {
				// create a JSF select item for each value
				String core = getConstraints().getStatus().getReturnStatusList().getReturnCodeList().get(i);
				String display = getConstraints().getStatus().getReturnStatusList().getReturnDisplayList().get(i);
				selectItemsList.add(new SelectItem(core, display));
			}
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for bypassFieldBypassField.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getBypassFieldBypassFieldOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		if (getConstraints() != null
				&& getConstraints().getBypassField() != null
				&& getConstraints().getBypassField().getBypassField() != null)
			for (int i = 0; i < getConstraints().getBypassField().getAvailableFields().length; i++) {
				// create a JSF select item for each value
				String core = getConstraints().getBypassField().getAvailableFields()[i].getFieldName();
				String display = getConstraints().getBypassField().getAvailableFields()[i].getFieldLabel();
				selectItemsList.add(new SelectItem(core, display));
			}
		return selectItemsList;
	}

	/**
	 * Build list of choices for bypassFieldBypassCalcMode.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getBypassFieldBypassCalcModeOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// Add blank value
		selectItemsList.add(new SelectItem("", ""));
		if (getConstraints() != null && getConstraints().getBypassField() != null
				&& getConstraints().getBypassField().getCalculationModes() != null)
			for (int i = 0; i < getConstraints().getBypassField().getCalculationModes().length; i++) {
				// create a JSF select item for each value
				String core = getConstraints().getBypassField().getCalculationModes()[i].getCode();
				String display = getConstraints().getBypassField().getCalculationModes()[i].getDisplay();
				selectItemsList.add(new SelectItem(core, display));
			}
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for miscPremium.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMiscPremiumOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		if (getConstraints() != null && getConstraints().getStatus() != null && getConstraints().getStatus().getReturnTypeList() != null
				&& getConstraints().getStatus().getPlanType().equals("premium"))
			for (int i = 0; i < getConstraints().getStatus()
					.getReturnTypeList().getReturnCodeList().size(); i++) {
				// create a JSF select item for each value
				String core = getConstraints().getStatus().getReturnTypeList().getReturnCodeList().get(i);
				String display = getConstraints().getStatus().getReturnTypeList().getReturnDisplayList().get(i);
				selectItemsList.add(new SelectItem(core, display));
			}
		return selectItemsList;
	}
	

	/**
	 * Build list of choices for miscCommission.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMiscCommissionOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		if (getConstraints() != null && getConstraints().getStatus() != null
				&& getConstraints().getStatus().getReturnTypeList() != null
				&& getConstraints().getStatus().getPlanType().equalsIgnoreCase("compensation"))
			for (int i = 0; i < getConstraints().getStatus().getReturnTypeList().getReturnCodeList().size(); i++) {
				// create a JSF select item for each value
				String core = getConstraints().getStatus().getReturnTypeList().getReturnCodeList().get(i);
				String display = getConstraints().getStatus().getReturnTypeList().getReturnDisplayList().get(i);
				selectItemsList.add(new SelectItem(core, display));
			}
		return selectItemsList;
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit()throws WebServiceException {
		
		if(validateOnSubmit()){
			BWSessionData sessionData = (BWSessionData) getSessionData();
			BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
			Plan request = (Plan) getBean("plan");
			UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
			request.setUserAuthRequest(userAuthRequest);
			
			PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
			sourceInfo.setSourceInfoDate(userContext.getPlanInfo().getHistoryDate());
			sourceInfo.setSourceInfoAction(PlanInfo.ACTION_UPDATE);
			sourceInfo.setSourceInfoOid(userContext.getPlanInfo().getSourceInfoOid());		
			sourceInfo.setSourceInfoConstraint("update");
			
			StatusConstraintsSourceInfo statusConstraint=new StatusConstraintsSourceInfo();
			statusConstraint.setPlanType(new String[]{getConstraints().getStatus().getPlanType()});
			statusConstraint.setStatusSelected(this.statusConstraint.toArray(new String[this.statusConstraint.size()]));
			
			if (getConstraints().getStatus().getPlanType().equalsIgnoreCase("premium")) {
				statusConstraint.setTypeSelected(this.miscPremium.toArray(new String[this.miscPremium.size()]));
			}
			if (getConstraints().getStatus().getPlanType().equalsIgnoreCase("compensation")) {
				statusConstraint.setTypeSelected(this.miscCommission.toArray(new String[this.miscCommission.size()]));
			}
			
			BypassFieldConstraintsSourceInfo bypassFieldConstraintsSourceInfo = new BypassFieldConstraintsSourceInfo();
			bypassFieldConstraintsSourceInfo.setBypassCalcMode(bypassField.getBypassCalcMode());
			String fieldToAccess = bypassField.getBypassField();
			
			for (int i = 0; i < getConstraints().getBypassField().getAvailableFields().length; i++) {
				String bypassFieldName = (getConstraints().getBypassField().getAvailableFields()[i].getFieldName());
				
				if (fieldToAccess != null && bypassFieldName != null && ! fieldToAccess.equals("") && ! bypassFieldName.equals("")
						&& fieldToAccess.equalsIgnoreCase(bypassFieldName)) {
					bypassFieldConstraintsSourceInfo.setBypassField(getConstraints().getBypassField().getAvailableFields()[i].getFieldName());
				}
			}
		
			sourceInfo.setSourceBypassField(bypassFieldConstraintsSourceInfo);
			sourceInfo.setSourceStatus(statusConstraint);
			PlanRequest planRequest = (PlanRequest) getBean("planRequest");
			planRequest.setSourceInfo(sourceInfo);
			planRequest.setTransRefGUID("PlanCons");
			planRequest.setTransSubType("constraints");
			request.setPlanRequest(planRequest);	
			try {
				// Invoke Plan Production Constraints Web Service
				Plan response = (Plan) getStub().process(
						request);
				if(response.getPlanResponse().getConstraints().getStatus()!= null){
					setConstraints(response.getPlanResponse().getConstraints());
					setCalcMode(response.getPlanResponse().getConstraints().getBypassField().getBypassField());
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					FacesUtils.resetManagedBean("MiscellaneousConstraintsBackingBean");
				}else{
					FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
				}
				setFieldChangeInd(false);
			} catch (Exception e) {
				e.printStackTrace();
				throw new WebServiceException(e.getMessage());
			}catch(Throwable e){
				e.printStackTrace();
			}
		}
		setFieldChangeInd(false);
		return null;
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Cancels all the Result
	 * changes
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("MiscellaneousConstraintsBackingBean");
		return "MISCELLANEOUSCONSTRAINTS";
	}

	/**
	 * Validates form input data.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnSubmit() {
		if(bypassField != null && !bypassField.equals("") && bypassField.getBypassField() != null && !bypassField.getBypassField().trim().equals("")) {
			if(! getCalcMode().equalsIgnoreCase(bypassField.getBypassField())){
				FacesUtils.addInfoMessage("Detail Level within the Line of Business Constraints automatically set to Cvrg / Grp Plan");
			}
		}
		if (FacesUtils.hasErrorMessages()) {
			return false;
		}
		return true;
	}

}
