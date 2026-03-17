/*Modifications: T0180*/
package com.csc.fsg.life.webapp.bw.plan;

import java.util.ArrayList;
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
import com.csc.fsg.life.bw.plan.bo.Constraints;
import com.csc.fsg.life.bw.plan.bo.OtherConstraint;
import com.csc.fsg.life.bw.plan.bo.OtherConstraintSourceInfo;
import com.csc.fsg.life.bw.plan.bo.Plan;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.bw.plan.bo.PlanRequest;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class AdditionalConstraintsCustomBackingBean extends
		AdditionalConstraintsBackingBean {

	private FacesErrorUtil errorUtil = null;
	private static final String OPERATION_ADD = "new";
	private static final String OPERATION_UPDATE = "update";
	private static final String OPERATION_DELETE = "delete";
	private Constraints constraints;
	
	public Constraints getConstraints() {
		return constraints;
	}

	public void setConstraints(Constraints constraints) {
		this.constraints = constraints;
	}
	
	/**
	 * Default constructor.
	 */
	public AdditionalConstraintsCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.bw.plan.AdditionalConstraintsCustom");
	}
	
	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (!isInitialized()) {
			super.init();
			fetchConstraintsData();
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
	 * Fetch the input data for Plan Production Constraints
	 * 
	 * @throws WebServiceException
	 */
	private void fetchConstraintsData() throws WebServiceException {

		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData
				.getUserContext();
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
			if(response != null && response.getPlanResponse() != null)
				setOther(response.getPlanResponse().getConstraints().getOther());
			else{
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_constraints"));
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		}
	}
	
	/**
	 * Build list of choices for otherConstraintsClass.
	 * @return the list of choices.
	 */
	public List<SelectItem> getOtherConstraintsClassOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// Add blank value
		selectItemsList.add(new SelectItem("", ""));
		if (getOther() != null && getOther().getAvailableFields() != null) {
			for (int i = 0; i < getOther().getAvailableFields().size(); i++) {
				String value = getOther().getAvailableFields().get(i).getOtherConstraintsClass();
				String core = getOther().getAvailableFields().get(i).getOtherConstraintsTable();
				if (i == 0) {
					selectItemsList.add(new SelectItem(core,value));
					continue;
				} else if (!(getOther().getAvailableFields().get(i)
						.getOtherConstraintsClass().compareTo(getOther().getAvailableFields().get(i-1).getOtherConstraintsClass()) == 0)) {
					
					selectItemsList.add(new SelectItem(core, value));

				}
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for otherConstraintsDisplay.
	 * @return the list of choices.
	 */
	public List<SelectItem> getOtherConstraintsDisplayOptions(){
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// Add blank value
		selectItemsList.add(new SelectItem("", ""));
		if(getOtherConstraintsClass() != null && !getOtherConstraintsClass().equals("")) {
			if (getOther() != null && getOther().getAvailableFields() != null) {
				for (int i = 0; i < getOther().getAvailableFields().size(); i++) {
						if(getOther().getAvailableFields().get(i).getOtherConstraintsTable().equals(getOtherConstraintsClass())) {
							String value = getOther().getAvailableFields().get(i).getOtherConstraintsDisplay();
							String core = getOther().getAvailableFields().get(i).getOtherConstraintsField();
							selectItemsList.add(new SelectItem(core, value));
						}
				}
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for otherConstraintsOper.
	 * @return the list of choices.
	 */
	public List<SelectItem> getOtherConstraintsOperOptions() {
		// Add blank value
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// Add blank value
		selectItemsList.add(new SelectItem("", ""));
		if (getOther() != null && getOther().getOperators() != null) {
			for (int i = 0; i < getOther().getOperators().size(); i++) {
				selectItemsList.add(new SelectItem(getOther().getOperators().get(i)
						.getCode(), getOther().getOperators().get(i).getDisplay()));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Returns the data model for the otherConstraint table.
	 * 
	 * @return the data model for the otherConstraint table.
	 */
	public List<OtherConstraint> getOtherConstraintTableModel() {
		otherConstraintTableModel = new ArrayList<OtherConstraint>();
		if (other != null && other.getOtherConstraint() != null) {
			List<OtherConstraint> valueBO = getOther().getOtherConstraint();
			for (int i = 0; i < valueBO.size(); i++) {
				otherConstraintTableModel.add(valueBO.get(i));
			}
			otherConstraintSorter.sort(otherConstraintTableModel);
		}
		return otherConstraintTableModel;
	}
	
	/**
	 * Respond to a click on the <em>Add Constraints</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processAdd() {

		setOperation(OPERATION_ADD);
		setOtherConstraintSelectedRows("");
		setOtherConstraintsClass("");
		setOtherConstraintsDisplay("");
		setOtherConstraintsData("");
		setOtherConstraintsOper("");
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void otherConstraintSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getOtherConstraintSelectedObject() != null) {
			setOtherConstraintsClass(getOtherConstraintSelectedObject().getOtherConstraintsTable());
			setOtherConstraintsData(getOtherConstraintSelectedObject().getOtherConstraintsData());
			setOtherConstraintsDisplay(getOtherConstraintSelectedObject().getOtherConstraintsField());
			setOtherConstraintsOper(getOtherConstraintSelectedObject().getOtherConstraintsOper());
		}else{
			setOtherConstraintsClass("");
			setOtherConstraintsData("");
			setOtherConstraintsDisplay("");
			setOtherConstraintsOper("eqal");
		}

		setOperation(OPERATION_UPDATE);
		setFieldChangeInd(false);
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null,
						"ADDITIONALCONSTRAINTS");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Value Change Event for the value of Database Table changed by user.
	 */
	public void onDatabaseTableChange(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		setFieldChangeInd(true);
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Cancels all the Result
	 * changes
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("AdditionalConstraintsBackingBean");
		return "ADDITIONALCONSTRAINTS";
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
			Plan request = (Plan) getBean("plan");

			UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
			request.setUserAuthRequest(userAuthRequest);

			PlanInfo sourceInfo = (PlanInfo) getBean("planInfo");
			sourceInfo.setSourceInfoDate(userContext.getPlanInfo().getHistoryDate());
			sourceInfo.setSourceInfoAction(PlanInfo.ACTION_UPDATE);
			sourceInfo.setSourceInfoOid(userContext.getPlanInfo().getSourceInfoOid());
			sourceInfo.setSourceInfoConstraint("update");
			OtherConstraintSourceInfo othersourceInfo = new OtherConstraintSourceInfo();
			if (getOperation().equals(PlanInfo.ACTION_UPDATE) || getOperation().equals(PlanInfo.ACTION_DELETE)) {
				othersourceInfo.setOtherConstraintsOid(getOtherConstraintSelectedObject().getOtherConstraintsOid());
				othersourceInfo.setOtherConstraintsData(getOtherConstraintsData());
				othersourceInfo.setOtherConstraintsOper(getOtherConstraintsOper());
				othersourceInfo.setOtherConstraintsTable(getOtherConstraintsClass());
				othersourceInfo.setOtherConstraintsField(getOtherConstraintsDisplay());
				othersourceInfo.setOtherConstraintsAction(getOperation());
				for (int i = 0; i < getOther().getAvailableFields().size(); i++) {
					if (getOtherConstraintsClass() != null || getOtherConstraintsClass().equals(" ")) {
						if (getOtherConstraintsClass().equalsIgnoreCase(getOther().getAvailableFields().get(i).getOtherConstraintsTable())) {
							if (getOtherConstraintsDisplay().equalsIgnoreCase(getOther().getAvailableFields().get(i).getOtherConstraintsField())) {
								othersourceInfo.setOtherConstraintsType(getOther().getAvailableFields().get(i).getOtherConstraintsType());
							}
						}
					}
				}
			} else if (getOperation().equals(OPERATION_ADD)) {
				othersourceInfo.setOtherConstraintsData(getOtherConstraintsData().toUpperCase());
				othersourceInfo.setOtherConstraintsOper(getOtherConstraintsOper());
				othersourceInfo.setOtherConstraintsTable(getOtherConstraintsClass());
				othersourceInfo.setOtherConstraintsField(getOtherConstraintsDisplay());
				othersourceInfo.setOtherConstraintsAction(getOperation());
				for (int i = 0; i < getOther().getAvailableFields().size(); i++) {
					if (getOtherConstraintsClass() != null || getOtherConstraintsClass().equals(" ")) {
						if (getOtherConstraintsClass().equalsIgnoreCase(getOther().getAvailableFields().get(i).getOtherConstraintsTable())) {
							if (getOtherConstraintsDisplay().equalsIgnoreCase(getOther().getAvailableFields().get(i).getOtherConstraintsField())) {
								othersourceInfo.setOtherConstraintsType(getOther().getAvailableFields().get(i).getOtherConstraintsType());
							}
						}
					}
				}
			}
			if (othersourceInfo.getOtherConstraintsType() == null || othersourceInfo.getOtherConstraintsType().equals("")) {
				setOther(null);
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			}

			List<OtherConstraintSourceInfo> othersourceInfoList = new ArrayList<OtherConstraintSourceInfo>();
			othersourceInfoList.add(othersourceInfo);
			sourceInfo.setSourceOther(othersourceInfoList.toArray(new OtherConstraintSourceInfo[othersourceInfoList.size()]));

			PlanRequest planRequest = (PlanRequest) getBean("planRequest");
			planRequest.setSourceInfo(sourceInfo);
			planRequest.setTransRefGUID("PlanCons");
			planRequest.setTransSubType("constraints");
			request.setPlanRequest(planRequest);
			try {
				// Invoke Plan Production Constraints Web Service
				Plan response = (Plan) getStub().process(
						request);
				if (response.getPlanResponse().getConstraints().getOther() != null) {
					setOther(response.getPlanResponse().getConstraints().getOther());
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					FacesUtils.resetManagedBean("AdditionalConstraintsBackingBean");
				} else {
					setOther(null);
					FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new WebServiceException(e.getMessage());
			} catch (Throwable e) {
				e.printStackTrace();
			}
		}
			return "ADDITIONALCONSTRAINTS";
	}
	
	/**
	 * Respond to a click on the <em>Delete</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processDelete() throws WebServiceException {
			setOperation(OPERATION_DELETE);
			return processSubmit();
	}
	
	/**
	 * Validates form input data.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnSubmit() {

		if(getOtherConstraintsClass() == null || getOtherConstraintsClass().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_database_table"));
		}
		if(getOtherConstraintsDisplay() == null || getOtherConstraintsDisplay().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_data_item"));
		}
		if(getOtherConstraintsOper() == null || getOtherConstraintsOper().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_oper"));
		}
		if(getOtherConstraintsData() == null || getOtherConstraintsData().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_values"));
		}
	
		if(getOtherConstraintsDisplay() != null && !getOtherConstraintsDisplay().equals("")) {
			if (getOther() != null && getOther().getAvailableFields() != null) {
				for (int i = 0; i < getOther().getAvailableFields().size(); i++) {
						if(getOther().getAvailableFields().get(i).getOtherConstraintsField().equals(getOtherConstraintsDisplay())) {
						String datatype = getOther().getAvailableFields().get(i).getOtherConstraintsType();
							if(datatype.equalsIgnoreCase("integer")) {
								try{
									Integer.parseInt(getOtherConstraintsData());
								} catch (Exception e) {
									FacesUtils.addErrorMessage(errorUtil.getMessage("validate_msg"));
								}	
							}
							else if(datatype.equalsIgnoreCase("real")) {
								try{
									Double.parseDouble(getOtherConstraintsData());
								} catch (Exception e) {
									FacesUtils.addErrorMessage(errorUtil.getMessage("validate_msg"));
								}
							}
					}
				}
			}
		}
		
		if(FacesUtils.hasErrorMessages()) {
			return false;
		}
		return true;
	} 
}
