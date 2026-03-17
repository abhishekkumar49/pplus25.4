package com.csc.fsg.life.webapp.bw.formulabuilder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaBuilder;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaBuilderInfo;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaBuilderRequest;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaReturn;
import com.csc.fsg.life.bw.formulabuilder.bo.ReturnFormula;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaBuilderSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/*Modifications: T0180*/

public class FormulaBuilderSearchCustomBackingBean extends FormulaBuilderSearchBackingBean {
	
	private FacesErrorUtil errorUtil = null;
	private boolean planIdDisabled;
	private boolean cloneTemplateDisabled;
	//enabled only form Plan Construction
	private boolean cloneFormulaDisabled;
	private boolean reuseFormulaDisabled;
	private boolean fromTablePage;
	private boolean fromPlanConstruction;
	private FormulaReturn formulaReturn;
	private ReturnFormula selectedFormula;

	/**
	 * @return the selectedFormula
	 */
	public ReturnFormula getSelectedFormula() {
		return selectedFormula;
	}

	/**
	 * @param selectedFormula the selectedFormula to set
	 */
	public void setSelectedFormula(ReturnFormula selectedFormula) {
		this.selectedFormula = selectedFormula;
	}

	/**
	 * @return the formulaReturn
	 */
	public FormulaReturn getFormulaReturn() {
		return formulaReturn;
	}

	/**
	 * @param formulaReturn the formulaReturn to set
	 */
	public void setFormulaReturn(FormulaReturn formulaReturn) {
		this.formulaReturn = formulaReturn;
	}

	/**
	 * @return the planIdDisabled
	 */
	public boolean isPlanIdDisabled() {
		return planIdDisabled;
	}

	/**
	 * @param planIdDisabled the planIdDisabled to set
	 */
	public void setPlanIdDisabled(boolean planIdDisabled) {
		this.planIdDisabled = planIdDisabled;
	}

	/**
	 * @return the cloneTemplateDisabled
	 */
	public boolean isCloneTemplateDisabled() {
		return cloneTemplateDisabled;
	}

	/**
	 * @param cloneTemplateDisabled the cloneTemplateDisabled to set
	 */
	public void setCloneTemplateDisabled(boolean cloneTemplateDisabled) {
		this.cloneTemplateDisabled = cloneTemplateDisabled;
	}

	/**
	 * @return the cloneFormulaDisabled
	 */
	public boolean isCloneFormulaDisabled() {
		return cloneFormulaDisabled;
	}

	/**
	 * @param cloneFormulaDisabled the cloneFormulaDisabled to set
	 */
	public void setCloneFormulaDisabled(boolean cloneFormulaDisabled) {
		this.cloneFormulaDisabled = cloneFormulaDisabled;
	}

	/**
	 * @return the reuseFormulaDisabled
	 */
	public boolean isReuseFormulaDisabled() {
		return reuseFormulaDisabled;
	}

	/**
	 * @param reuseFormulaDisabled the reuseFormulaDisabled to set
	 */
	public void setReuseFormulaDisabled(boolean reuseFormulaDisabled) {
		this.reuseFormulaDisabled = reuseFormulaDisabled;
	}
	
	/**
	 * Default constructor.
	 */
	public FormulaBuilderSearchCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.formulabuilder.FormulaBuilderSearchCustom");
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (!isInitialized()) {
			super.init();
			FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
			if (formulaSessData != null) {
				if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_EXISTING_FORMULA_TO_TABLE) {
					fromTablePage = true;
					setCriteria("T"); // Set Criteria as Template.
					disableButtons();
				} else if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_FORMULA_TO_PLAN) {
					fromPlanConstruction = true;
					setCriteria("F");
					if (formulaSessData.getSearchViewState() != null) {
						// Retrieves the Page State.
						restorePageState((HashMap)(formulaSessData.getSearchViewState()));
					}
					disableButtons();
				}
			} else if (FacesUtils.getRequestAttribute("SEARCH_STATE") != null) {
				// Retrieves the Page State.
				restorePageState((HashMap)(FacesUtils.getRequestAttribute("SEARCH_STATE")));
				disableButtons();
				setFieldChangeInd(true);
			} else
				setDefaults();
		} // End if isInitialized.
	}
	
	/**
	 * Sets the default values
	 * 
	 */
	private void setDefaults() {
		// Set Formula Search Criteria radio to "Template".
		if (getCriteria() == null || getCriteria().equals("")) {
			setCriteria("T");
			setPlanId("");
			setPlanIdDisabled(true);
		}
		setCloneFormulaDisabled(true);
		setCloneTemplateDisabled(true);
		setReuseFormulaDisabled(true);
	}

	/**
	 * Search button click event
	 * 
	 * @throws WebServiceException
	 */
	public void search() {
		try {
			fetchFormulaSearchData();			
		} catch (WebServiceException e) {
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
		}
		disableButtons();
	}
	
	/**
	 * Returns the data model for the returnPlans table.
	 * @return the data model for the returnPlans table.
	 */
	@Override
	public List getReturnPlansTableModel()
	{	
		List valuesBO = getReturnPlans();
		// Build a new list so sorting doesn't affect business object.
		returnPlansTableModel = new ArrayList();
		if (getReturnPlans() != null)
			for(int i = 0; i < getReturnPlans().size(); i++) {
				returnPlansTableModel.add(valuesBO.get(i));
			}
		// Sort list
		returnPlansSorter.sort(returnPlansTableModel);

		return returnPlansTableModel;
	}
	
	/**
	 * Fetch the input data for Plan Extract Search
	 * 
	 * @throws WebServiceException
	 */
	private void fetchFormulaSearchData() throws WebServiceException {
		
		setFormulaReturn(null);
		returnPlans = null;
		setReturnFormulaSelectedRows("");
		setReturnPlansSelectedRows("");
		FormulaBuilder request = (FormulaBuilder) getBean("formulaBuilder");
		
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		FormulaBuilderInfo sourceInfo = (FormulaBuilderInfo) getBean("formulaInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		if (name != null) {
			sourceInfo.setSourceInfoName(name);
		}
		if (planId != null) {
			sourceInfo.setSourceInfoId(planId.trim().toUpperCase());
		}
		
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		sourceInfo.setSourceInfoLast(maxRecordCount);
		FormulaBuilderRequest formulaRequest = (FormulaBuilderRequest) getBean("formulaRequest");
		formulaRequest.setSourceInfo(sourceInfo);
		formulaRequest.setTransRefGUID("Formula");
		formulaRequest.setTransSubType("search");
		if(getCriteria() != null && getCriteria().equalsIgnoreCase("T")) {
			formulaRequest.setTransType("template");
		} else if(getCriteria() != null && getCriteria().equalsIgnoreCase("F")) {
			formulaRequest.setTransType("formula");
		} else {
			formulaRequest.setTransType("all");
		}
		request.setFormulaRequest(formulaRequest);
		try {
			// Invoke Formula Builder Web Service
			FormulaBuilder response = (FormulaBuilder) getStub().process(request);
			if (response != null && response.getFormulaResponse() != null) {
				if (response.getFormulaResponse().getError_message() != null) 
					FacesUtils.addErrorMessage(response.getFormulaResponse().getError_message());
				else if (response.getFormulaResponse().getFormulaReturn() != null) {
					formulaReturn = response.getFormulaResponse().getFormulaReturn();
					
					if (response.getFormulaResponse().getFormulaReturn().getFormulaList() != null
							&& response.getFormulaResponse().getFormulaReturn().getFormulaList().getMoreIndicator() != null
							&& response.getFormulaResponse().getFormulaReturn().getFormulaList().getMoreIndicator().equalsIgnoreCase("yes")) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("search_refinement_required", maxRecordCount));
					}
				}
				if (formulaReturn == null
						|| formulaReturn.getFormulaList() == null
						|| formulaReturn.getFormulaList().getReturnFormulas() == null
						|| formulaReturn.getFormulaList().getReturnFormulas().length == 0)
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_record"));
				else
					setFieldChangeInd(true);
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
		}
	}
	
	/**
	 * Returns the data model for the returnFormula table.
	 * @return the data model for the returnFormula table.
	 */
	public List getReturnFormulaTableModel() {
		returnFormulaTableModel = new ArrayList<ReturnFormula>();

		if (formulaReturn != null 
				&& formulaReturn.getFormulaList() != null 
				&& formulaReturn.getFormulaList().getReturnFormulas() != null) {
			ReturnFormula[] valuesBO = getFormulaReturn().getFormulaList().getReturnFormulas();
			for (int i = 0; i < valuesBO.length; i++) {
				returnFormulaTableModel.add(valuesBO[i]);
			}
			// Sort list
			returnFormulaSorter.sort(returnFormulaTableModel);
		}
		return returnFormulaTableModel;

	}
	
	/**
	 * Build list of choices for criteria.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getCriteriaOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		SelectItem templateItem = new SelectItem("T", "Template");
		SelectItem formulaItem = new SelectItem("F", "Formula");
		/*if (fromTablePage) {
			formulaItem.setDisabled(true);
		}*/
		selectItemsList.add(templateItem);
		selectItemsList.add(formulaItem);
		return selectItemsList;
	}

	/**
	 * Value Change Event for the radio button clicked by user.
	 */
	public void onCriteriaTypeChange(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (event.getNewValue().equals("T"))
			setPlanIdDisabled(true);
		else
			setPlanIdDisabled(false);
		
		setName("");
		setPlanId("");
		setFormulaReturn(null);
		// Initialized to clear the data from Plan Associated to Formulas table.
		returnPlans = null;
		setReturnFormulaSelectedRows("");
		setReturnPlansSelectedRows("");
		setCloneFormulaDisabled(true);
		setReuseFormulaDisabled(true);
		setCloneTemplateDisabled(true);
		setFieldChangeInd(true);
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "FORMULA_SEARCH");
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void returnFormulaSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		selectedFormula = getReturnFormulaSelectedObject();
		setReturnPlansSelectedRows("");
		setPlans();
		disableButtons();
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "FORMULA_SEARCH");
	}
	
	/**
	 * 
	 */
	private void setPlans() {
		if (selectedFormula != null && selectedFormula.getReturnPlans() != null)
			returnPlans = Arrays.asList(selectedFormula.getReturnPlans());
		else
			returnPlans = null;
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void returnPlansSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getReturnPlansSelectedObject() != null) 
			 disableButtons();
		else
			setReuseFormulaDisabled(true);
	}
	
	private void disableButtons() {
		if (getReturnFormulaSelectedObject() != null ) {
			if (getCriteria() != null && getCriteria().equals("F") && getReturnPlansSelectedObject() != null) {
				setCloneTemplateDisabled(true);
				setCloneFormulaDisabled(fromPlanConstruction || fromTablePage ? false : true);
				setReuseFormulaDisabled(false);
			} else if (getCriteria() != null && getCriteria().equals("T"))	{
				setCloneTemplateDisabled(false);
				setCloneFormulaDisabled(true);
				setReuseFormulaDisabled(true);
			} else {
				setCloneTemplateDisabled(true);
				setCloneFormulaDisabled(true);
				setReuseFormulaDisabled(true);
			}
		} else {
			setCloneTemplateDisabled(true);
			setCloneFormulaDisabled(true);
			setReuseFormulaDisabled(true);
		}
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Cancels all the Result
	 * changes
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws WebServiceException 
	 */
	public String processCancel() throws WebServiceException {
		FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
		if (formulaSessData == null) {
			FacesUtils.resetManagedBean("FormulaBuilderSearchBackingBean");
			return "FORMULA_SEARCH";
		} else if (fromTablePage) {
			formulaSessData.setCurrentFormulaInfo(null);
			formulaSessData.setEventTriggered(FormulaBuilderSessionData.CANCEL_EXISTING_FORMULA_TO_TABLE);
			return "FORMULA_ASSIGNTABLE";
		} else if(fromPlanConstruction) {
			((BWSessionData) getSessionData()).initPlanProduction(formulaSessData.getPlanInfo());
			return "PLAN_CONSTRUCTION_MAINTENANCE";
		}
		return null;
	}
	
	/**
	 * Respond to a click on the <em>Clone Template</em> button. 
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processCloneTemplate() {
		FormulaBuilderInfo formulaInfo = ((BWUserContext) getUserContext()).getFormulaInfo();
		if (fromPlanConstruction)
			((BWSessionData) getSessionData()).getFormulaSessionData().setEventTriggered(FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_PLAN);
		else if (fromTablePage) {
			FormulaBuilderInfo assignFormulaInfo = (FormulaBuilderInfo) getBean("formulaInfo");
			assignFormulaInfo.setSourceInfoOid(getReturnFormulaSelectedObject().getReturnFormulaOid());	
			assignFormulaInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
			((BWSessionData) getSessionData()).getFormulaSessionData()
					.setEventTriggered(FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_TABLE);
			navigateBackToTablePage(assignFormulaInfo);
			return;
		} else {		
			// Formula Builder mode has not been initialized yet.
			if (formulaInfo == null) {
				formulaInfo = (FormulaBuilderInfo) getBean("formulaInfo");
				((BWSessionData) getSessionData()).initFormulaBuilder(formulaInfo, null);
				((BWSessionData) getSessionData()).getFormulaSessionData().setEventTriggered(FormulaBuilderSessionData.CLONE_TEMPLATE);
			}
		}
		formulaInfo.setSourceInfoOid(getReturnFormulaSelectedObject().getReturnFormulaOid());
		navigateToGeneral(formulaInfo);
	}
	
	/**
	 * Respond to a click on the <em>Clone Formula</em> button. 
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processCloneFormula() {
		FormulaBuilderInfo formulaInfo = ((BWUserContext) getUserContext()).getFormulaInfo();
		// Formula Builder mode has not been initialized yet.
		if (formulaInfo == null) {
			formulaInfo = (FormulaBuilderInfo) getBean("formulaInfo");
			((BWSessionData) getSessionData()).initFormulaBuilder(formulaInfo, null);
		} 
		if (fromPlanConstruction && getReturnPlansSelectedObject() != null) {
			formulaInfo.setSourceInfoOid(getReturnFormulaSelectedObject().getReturnFormulaOid());
			((BWSessionData) getSessionData()).getFormulaSessionData().setEventTriggered(FormulaBuilderSessionData.ASSIGN_CLONED_FORMULA_TO_PLAN);
		} else if (fromTablePage && getReturnPlansSelectedObject() != null) {
			FormulaBuilderInfo assignFormulaInfo = (FormulaBuilderInfo) getBean("formulaInfo");
			assignFormulaInfo.setSourceInfoOid(getReturnPlansSelectedObject().getAssocPlanOid());	
			assignFormulaInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
			((BWSessionData) getSessionData()).getFormulaSessionData()
					.setEventTriggered(FormulaBuilderSessionData.ASSIGN_CLONED_FORMULA_TO_TABLE);
			navigateBackToTablePage(assignFormulaInfo);
			return;
		}
		navigateToGeneral(formulaInfo);
	}
	
	/**
	 * Respond to a click on the <em>Reuse Formula</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processReuseFormula() {
		FormulaBuilderInfo formulaInfo = ((BWUserContext) getUserContext()).getFormulaInfo();
		// Formula Builder mode has not been initialized yet.
		if (formulaInfo == null) {
			formulaInfo = (FormulaBuilderInfo) getBean("formulaInfo");
			((BWSessionData) getSessionData()).initFormulaBuilder(formulaInfo, null);
		} 
		if (fromPlanConstruction && getReturnPlansSelectedObject() != null) {
			formulaInfo.setSourceInfoOid(getReturnFormulaSelectedObject().getReturnFormulaOid());
			((BWSessionData) getSessionData()).getFormulaSessionData().setEventTriggered(FormulaBuilderSessionData.ASSIGN_EXISTING_FORMULA_TO_PLAN);
		} else if (fromTablePage && getReturnPlansSelectedObject() != null) {
			FormulaBuilderInfo assignFormulaInfo = (FormulaBuilderInfo) getBean("formulaInfo");
			assignFormulaInfo.setSourceInfoOid(getReturnPlansSelectedObject().getAssocPlanOid());	
			assignFormulaInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
			((BWSessionData) getSessionData()).getFormulaSessionData()
					.setEventTriggered(FormulaBuilderSessionData.ASSIGN_ORIGINAL_FORMULA_TO_TABLE);
			navigateBackToTablePage(assignFormulaInfo);
			return;
		} else {
			formulaInfo.setSourceInfoOid(getReturnPlansSelectedObject().getAssocPlanOid());	
			((BWSessionData) getSessionData()).getFormulaSessionData().setEventTriggered(FormulaBuilderSessionData.RESUSE_FORMULA);
		}
		
		navigateToGeneral(formulaInfo);
	}
	
	/**
	 * Saves the selected Formula and navigates back to the Table page.
	 */
	private void navigateBackToTablePage(FormulaBuilderInfo formulaInfo) {
		((BWSessionData) getSessionData()).getFormulaSessionData().setCurrentFormulaInfo(formulaInfo);
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "FORMULA_ASSIGNTABLE");
	}
	
	/**
	 * Respond to a click on the <em>Reuse Formula</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void navigateToGeneral(FormulaBuilderInfo formulaInfo) {
		if (formulaInfo.getSourceInfoDate() == null)
			formulaInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));		
		((BWSessionData) getSessionData()).getFormulaSessionData().setCurrentFormulaInfo(formulaInfo);
		savePageState();
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "FORMULA_GENERAL");
	}
	
	/**
	 * Setting the current Page State before navigating to some other page so
	 * that the saved state could be restored later on returning back.
	 */
	private void savePageState() {
		Map<String, Object> pageState = new HashMap<String, Object>();
		pageState.put("selectedCriteria", getCriteria());
		pageState.put("formulaReturn", formulaReturn);
		pageState.put("selectedFormula", selectedFormula);
		pageState.put("selectedFormulaRowIndex", getReturnFormulaSelectedRows());
		pageState.put("selectedPlanRowIndex", getReturnPlansSelectedRows());
		FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
		formulaSessData.setSearchViewState(pageState);
	}
	
	/**
	 * Restores the page state.
	 */
	private void restorePageState(Map pageState) {
		setCriteria((String) pageState.get("selectedCriteria"));
		formulaReturn =  (FormulaReturn) pageState.get("formulaReturn");
		selectedFormula =  (ReturnFormula) pageState.get("selectedFormula");
		setPlans();
		setReturnFormulaSelectedRows((String) pageState.get("selectedFormulaRowIndex"));
		setReturnPlansSelectedRows((String) pageState.get("selectedPlanRowIndex"));
		getReturnFormulaTableModel();
		getReturnPlansTableModel();
	}
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {
		return false;
	}
	
	/**
	 * Override in derived class if necessary to programmatically determine when
	 * the delete button is rendered.
	 * 
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isCancelRendered() {
		if (fromPlanConstruction || fromTablePage) {
			return true;
		} else {
			if (getFieldChangeInd())
				return true;
			else
				return false;
		}
	}
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the delete button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isDeleteRendered() {	
		return false; 
	}
	
}
