package com.csc.fsg.life.webapp.bw.formulabuilder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.formulabuilder.bo.DomainList;
import com.csc.fsg.life.bw.formulabuilder.bo.ErrorList;
import com.csc.fsg.life.bw.formulabuilder.bo.FlowType;
import com.csc.fsg.life.bw.formulabuilder.bo.Formula;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaBuilder;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaBuilderInfo;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaBuilderRequest;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaReturn;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariable;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariableData;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariableVariable_dataCode;
import com.csc.fsg.life.bw.formulabuilder.bo.ReturnDomain;
import com.csc.fsg.life.bw.formulabuilder.bo.ReturnDomainItemsField;
import com.csc.fsg.life.bw.formulabuilder.bo.ReturnDomainItemsMethod;
import com.csc.fsg.life.bw.formulabuilder.bo.ReturnVariable;
import com.csc.fsg.life.bw.formulabuilder.bo.SourceInfoCode;
import com.csc.fsg.life.bw.formulabuilder.bo.SourceInfoTypes;
import com.csc.fsg.life.bw.formulabuilder.bo.Type;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaBuilderSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaState;
import com.csc.fsg.life.webapp.navigation.NavigationBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0180, ENH1281 */

public class FormulaBuilderGeneralCustomBackingBean extends
		FormulaBuilderGeneralBackingBean {
	 
	 private FacesErrorUtil errorUtil = null;
	 private boolean fromFormulaPages;
	 private static final String OPERATION_ADD 							= "Add";
	 private static final String OPERATION_REFRESH 						= "Refresh";
	 private static final String OPERATION_REMOVE 						= "Remove";
	 private static final String OPERATION_UPDATE 						= "Update";
	 public static final String RESOLVED 								= "Y";
	 public static final String UNRESOLVED 								= "N";
	 public static final String PARTIALLYRESOLVED 						= "P";
	 public static final String VARIABLE_ADDED_MANUALLY 				= "yes";
	 public static final String VARIABLE_ADDED_THROUGH_FORMULA_CODE 	= "no";
	 public static final String DEFAULT_LABEL 							= "Formula Builder";
	 
	 private boolean addVariableDisabled;
	 private boolean refreshVariableDisabled;
	 private boolean removeVariableDisabled;
	 private boolean assignTableDisabled;
	 private boolean assignFormulaDisabled;
	 private FormulaReturn formulaReturn;
	 private Formula formula;
	 private FormulaBuilderInfo formulaInfo;
	 FormulaBuilderSessionData formulaSessData;
	 private List<FormulaVariableData> variableDataList = new ArrayList<FormulaVariableData>();
	 private FormulaVariableData defaultVariable;
	 private static final String[] typeCodes = {"c_string", "date", "ident", "integer", "real", "s_integer", "s_real", "string", "term", "unknown"};
	 
	 public static final String NEW_FORMULA = "NewFormula";
	
	 //managed property while navigating to Table Page
	 private FormulaVariableData tableVariableData;
	 private boolean variableIdDisabled;
	 private boolean variableLabelDisabled;
	 private boolean flowTypeDisabled;
	 private boolean resolutionDisabled;
	 private boolean descriptionDisabled;
	 
	 
	/**
	 * @return the tableVariableData
	 */
	public FormulaVariableData getTableVariableData() {
		return tableVariableData;
	}

	/**
	 * @param tableVariableData the tableVariableData to set
	 */
	public void setTableVariableData(FormulaVariableData tableVariableData) {
		this.tableVariableData = tableVariableData;
	}

	/**
	 * @return the fromFormulaPages
	 */
	public boolean isFromFormulaPages() {
		return fromFormulaPages;
	}

	/**
	 * @param fromFormulaPages the fromFormulaPages to set
	 */
	public void setFromFormulaPages(boolean fromFormulaPages) {
		this.fromFormulaPages = fromFormulaPages;
	}
	
	/**
	 * @return the addVariableDisabled
	 */
	public boolean isAddVariableDisabled() {
		return addVariableDisabled;
	}

	/**
	 * @param addVariableDisabled the addVariableDisabled to set
	 */
	public void setAddVariableDisabled(boolean addVariableDisabled) {
		this.addVariableDisabled = addVariableDisabled;
	}

	/**
	 * @return the refreshVariableDisabled
	 */
	public boolean isRefreshVariableDisabled() {
		return refreshVariableDisabled;
	}

	/**
	 * @param refreshVariableDisabled the refreshVariableDisabled to set
	 */
	public void setRefreshVariableDisabled(boolean refreshVariableDisabled) {
		this.refreshVariableDisabled = refreshVariableDisabled;
	}

	/**
	 * @return the removeVariableDisabled
	 */
	public boolean isRemoveVariableDisabled() {
		return removeVariableDisabled;
	}

	/**
	 * @param removeVariableDisabled the removeVariableDisabled to set
	 */
	public void setRemoveVariableDisabled(boolean removeVariableDisabled) {
		this.removeVariableDisabled = removeVariableDisabled;
	}

	/**
	 * @return the assignTableDisabled
	 */
	public boolean isAssignTableDisabled() {
		return assignTableDisabled;
	}

	/**
	 * @param assignTableDisabled the assignTableDisabled to set
	 */
	public void setAssignTableDisabled(boolean assignTableDisabled) {
		this.assignTableDisabled = assignTableDisabled;
	}

	/**
	 * @return the assignFormulaDisabled
	 */
	public boolean isAssignFormulaDisabled() {
		return assignFormulaDisabled;
	}

	/**
	 * @param assignFormulaDisabled the assignFormulaDisabled to set
	 */
	public void setAssignFormulaDisabled(boolean assignFormulaDisabled) {
		this.assignFormulaDisabled = assignFormulaDisabled;
	}

	/**
	 * @return the formulaInfo
	 */
	public FormulaBuilderInfo getFormulaInfo() {
		return formulaInfo;
	}

	/**
	 * @param formulaInfo the formulaInfo to set
	 */
	public void setFormulaInfo(FormulaBuilderInfo formulaInfo) {
		this.formulaInfo = formulaInfo;
	}

	/**
	 * @return the variableIdDisabled
	 */
	public boolean isVariableIdDisabled() {
		return variableIdDisabled;
	}

	/**
	 * @param variableIdDisabled the variableIdDisabled to set
	 */
	public void setVariableIdDisabled(boolean variableIdDisabled) {
		this.variableIdDisabled = variableIdDisabled;
	}

	/**
	 * @return the variableLabelDisabled
	 */
	public boolean isVariableLabelDisabled() {
		return variableLabelDisabled;
	}

	/**
	 * @param variableLabelDisabled the variableLabelDisabled to set
	 */
	public void setVariableLabelDisabled(boolean variableLabelDisabled) {
		this.variableLabelDisabled = variableLabelDisabled;
	}
	
	/**
	 * @return the flowTypeDisabled
	 */
	public boolean isFlowTypeDisabled() {
		return flowTypeDisabled;
	}

	/**
	 * @param flowTypeDisabled the flowTypeDisabled to set
	 */
	public void setFlowTypeDisabled(boolean flowTypeDisabled) {
		this.flowTypeDisabled = flowTypeDisabled;
	}

	/**
	 * @return the resolutionDisabled
	 */
	public boolean isResolutionDisabled() {
		return resolutionDisabled;
	}

	/**
	 * @param resolutionDisabled the resolutionDisabled to set
	 */
	public void setResolutionDisabled(boolean resolutionDisabled) {
		this.resolutionDisabled = resolutionDisabled;
	}

	/**
	 * @return the descriptionDisabled
	 */
	public boolean isDescriptionDisabled() {
		return descriptionDisabled;
	}

	/**
	 * @param descriptionDisabled the descriptionDisabled to set
	 */
	public void setDescriptionDisabled(boolean descriptionDisabled) {
		this.descriptionDisabled = descriptionDisabled;
	}

	/**
	 * Default constructor.
	 */
	 public FormulaBuilderGeneralCustomBackingBean() {
			errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.formulabuilder.FormulaBuilderGeneralCustom");
	}
	 
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		
		if (operation == null) {
			// First time navigation from the another view.
			disableButtons();
			initializeView();
			addDefaultVariable();
			setFieldChangeInd(false);
			if (formulaReturn == null && formula == null)
				setAddVariableDisabled(true);
			else {
				processValidateFormula(false);
				buildVariablesResolvedOnValidateObject();
				markVariablesResolvedOrUnresolved();
			}
				
		}
	}
	
	/**
	 * Initialize the view based on the different triggered events or from the
	 * cache.
	 * 
	 * @throws WebServiceException
	 */
	private void initializeView() throws WebServiceException {
		
		BWUserContext userContext = (BWUserContext) ((BWSessionData) getSessionData()).getUserContext();
		formulaInfo = userContext.getFormulaInfo();
		formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
		FormulaState formulaState = null;
		
		// Restore the View's state from the cache, if exists in the Cache.
		if (formulaSessData != null && formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()) != null) {
			formulaState =  formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
			formulaReturn = formulaState.getFormulaReturn();
			formula = formulaState.getFormula();
			setFormulaId(formula.getId());
			if(formula.getLabel() != null && formula.getLabel().equalsIgnoreCase(DEFAULT_LABEL))
				setLabel("");
			else
				setLabel(formula.getLabel());			
			setCoding(getFormulaCoding(formula.getCodeList()));
			if (formula.getVariable().getVariable_data() !=  null) {
				variableDataList = new ArrayList<FormulaVariableData>(Arrays.asList(formula.getVariable().getVariable_data()));
				if (formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_SUB_FORMULA)
					defaultVariable = formula.getVariable().getVariable_data(0);
			} else {
				variableDataList.clear();
			}
			if (formulaState.getSelectedVariable() != null) {
				setDetailVariableFields(formulaState.getSelectedVariable());
				setFormulaVariableDataSelectedRows(formulaState.getSelectedVariableRowIndex());
				if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.SAVE_OR_CLOSE_SUB_FORMULA
						|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.SAVE_OR_CANCEL_TABLE) {
					// Reset after restoring the state.
					formulaState.setSelectedVariable(null);
					formulaState.setSelectedVariableRowIndex(null);
				} 
			}
		} else { // Build new state for the Main Formula.
			if (formulaInfo == null) { // Create new Formula
				//New Formula Template
				FormulaBuilderRequest formulaRequest = (FormulaBuilderRequest) getBean("formulaRequest");
				formulaRequest.setTransType("initial");
				formulaInfo = (FormulaBuilderInfo) getBean("formulaInfo");
				formulaInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
				initialWebservice(formulaRequest);
				((BWSessionData) getSessionData()).initFormulaBuilder(formulaInfo, null);
				// Since we are changing the mode, so need to set the "navigation.initialized" to
				// false, so that the formula builder navigation items could be build.
				FacesUtils.setRequestAttribute(NavigationBackingBean.INIT_REQUEST_KEY, Boolean.valueOf(false));
				formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
				formulaSessData.setEventTriggered(FormulaBuilderSessionData.CREATE_FORMULA_TEMPLATE);
				// Create new Formula Object.
				createNewFormulaObject(formulaSessData);
			} else if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_FORMULA_TO_PLAN 
					|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_PLAN
					|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.VIEW_PLAN_FORMULA
					|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_EXISTING_FORMULA_TO_PLAN) {
				
				// navigation from Formula Search page or Plan Construction page.
				fetchFormulaResults(formulaSessData.getCurrentFormulaInfo());
				if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_FORMULA_TO_PLAN 
					|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_PLAN) {
					// Since cloned Formula needs to be assigned, set temporary Id to the formula.
					formula.setId(generateTempUniqueFormulaId());
				}
				if (!(formulaSessData.getEventTriggered() == FormulaBuilderSessionData.VIEW_PLAN_FORMULA)) {
					formulaReturn.setChangeIndicator(true);
				}
			} else if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_NEW_FORMULA_TO_PLAN 
					|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_NEW_FORMULA_TO_TABLE) {
				
				// navigation from Plan Construction Maintenance Page create Formula button
				FormulaBuilderRequest formulaRequest = (FormulaBuilderRequest) getBean("formulaRequest");
				if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_NEW_FORMULA_TO_PLAN)
					formulaRequest.setTransType("plan");
				else
					formulaRequest.setTransType("initial");
				initialWebservice(formulaRequest);
				createNewFormulaObject(formulaSessData);
			} else if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.RESUSE_FORMULA
					|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.CLONE_TEMPLATE) {
				// navigation from Formula Search Page
				fetchFormulaResults(formulaSessData.getCurrentFormulaInfo());
				// For Clone Template/Formula events, set new temporary Id to the formula.
				if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.CLONE_TEMPLATE	&& formula != null) {
					formula.setId(generateTempUniqueFormulaId());
				}
			}
			// After fetching the formula information, save it to the cache.
			if (formulaReturn != null && formula != null) {
				setFormulaId(formula.getId());
				formulaSessData.setCurrentFormulaId(formulaReturn.getFormula().getId());
				formulaState = new FormulaState();
				formulaState.setEventAssociated(formulaSessData.getEventTriggered());
				formulaState.setFormulaReturn(formulaReturn);
				formulaState.setFormula(formula);
				try {
					// Set the copy of the Formula, so that original Formula
					// could be restored when required.
					formulaState.setOriginalFormula((Formula)formula.clone());
				} catch (CloneNotSupportedException e) {
					e.printStackTrace();
				}
				formulaSessData.cacheFormulaState(formulaSessData.getCurrentFormulaId(), formulaState);
				formulaSessData.setMainFormulaId(formulaSessData.getCurrentFormulaId());
			}
		}
	}	

	/**
	 * Create new Formula object
	 */
	private void createNewFormulaObject(FormulaBuilderSessionData formulaSessData) {
		formula = (Formula) getBean("formula");
		formula.setId(generateTempUniqueFormulaId());
		formula.setVariable(new FormulaVariable());
		formulaSessData.setCurrentFormulaId(formula.getId());
		formulaReturn.setFormula(formula);
	}

	/**
	 * Set the Formula Id based on the associated events.
	 * 
	 * @param associatedEvent
	 *            Event associated with a Formula.
	 * @param formulaId
	 *            Id of the Formula.
	 */
	private void setFormulaId(String formulaId) {
		
		if (formulaId != null && formulaId.contains(NEW_FORMULA))
			setId(null);
		else
			setId(formulaId);
	}
	
	/**
	 * Fetch the input data for New Formula
	 * 
	 * @throws WebServiceException
	 */
	private void initialWebservice(FormulaBuilderRequest formulaRequest) {
		FormulaBuilder request = (FormulaBuilder) getBean("formulaBuilder");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);	
		formulaRequest.setTransSubType("open");
		formulaRequest.setTransRefGUID("Formula");
		formulaRequest.setSourceInfo(formulaInfo);
		request.setFormulaRequest(formulaRequest);
		try {
			// Invoke Formula Builder Web Service
			FormulaBuilder response = (FormulaBuilder) getStub().process(request);
			if (response != null && response.getFormulaResponse() != null && response.getFormulaResponse().getFormulaReturn()!= null) {
				formulaReturn = response.getFormulaResponse().getFormulaReturn();
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
		}
	}

	/**
	 * Fetch the input data for Formula
	 * 
	 * @throws WebServiceException
	 */
	private void fetchFormulaResults(FormulaBuilderInfo formulaInfo) throws WebServiceException {
		FormulaBuilder request = (FormulaBuilder) getBean("formulaBuilder");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);	
		
		FormulaBuilderRequest formulaRequest = (FormulaBuilderRequest) getBean("formulaRequest");			
		formulaRequest.setTransRefGUID("Formula");
		
		if (formulaInfo != null && formulaInfo.getSourceInfoOid() != null) {
			if (formulaInfo.getSourceInfoOid() != null && formulaInfo.getSourceInfoOid().contains("compensation_plan")) {
				formulaRequest.setTransType("plan");
			}else if (formulaInfo.getSourceInfoOid() != null && formulaInfo.getSourceInfoOid().contains("cmpste_frmla")) 
				formulaRequest.setTransType("formula");
			else if( formulaInfo.getSourceInfoOid() != null && formulaInfo.getSourceInfoOid().contains("frmla_tmplte")) 
				formulaRequest.setTransType("template");
		} else {
			formulaRequest.setTransType("template");
		}
		formulaRequest.setTransSubType("open");
		formulaRequest.setSourceInfo(formulaInfo);		
		request.setFormulaRequest(formulaRequest);
		try {
			// Invoke Formula Builder Web Service
			FormulaBuilder response = (FormulaBuilder) getStub().process(request);
			if (response != null && response.getFormulaResponse() != null) {
				if (response.getFormulaResponse().getError_message() != null) {
					FacesUtils.addErrorMessage(response.getFormulaResponse().getError_message());
					setAddVariableDisabled(true);
				} else if (response.getFormulaResponse().getFormulaReturn() != null
						&& response.getFormulaResponse().getFormulaReturn().getFormula() != null) {
						setAddVariableDisabled(false);
 						formulaReturn = response.getFormulaResponse().getFormulaReturn();
 						formula = formulaReturn.getFormula();
 						//fetch Plan related domains
 						if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_PLAN
 								|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.CLONE_TEMPLATE
 								|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_EXISTING_FORMULA_TO_PLAN) 
 							fetchPlanDomainService();
 						 // All the variables of an existing main formula and all its sub formulas should be resolved.
 						 // But all the variables of an existing template and all its sub formulas
 						 // could not be resolved, so skipping the template variables.
 						if (!(formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_PLAN
 								|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.CLONE_TEMPLATE)) 
 						resolveFormulaVariables(formula);
 						if (formula.getLabel() != null && formula.getLabel().equals(""))
 							setLabel("");
 						else
 							setLabel(formula.getLabel());
 						
 						if (formula.getVariable() != null && formula.getVariable().getVariable_data() != null) {
 							variableDataList = new ArrayList<FormulaVariableData> ();
 							for (FormulaVariableData var : formula.getVariable().getVariable_data()) {
 								variableDataList.add(var);
 							} 							
 						} else {
 							// if there is no variable then initialize the variable_data
 							formula.getVariable().setVariable_data(variableDataList.toArray(new FormulaVariableData[0]));
							variableDataList =  new ArrayList<FormulaVariableData>(Arrays.asList(formula.getVariable().getVariable_data()));
 						}
 						coding = getFormulaCoding(formula.getCodeList());
 					}
			}
		}  catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
		}
	}
	
	/**
	 * Build the object which Stores all the variables which are used to store
	 * the formula output.
	 **/
	private void buildVariablesResolvedOnValidateObject() {
		if (formulaReturn.getReturnVariable() != null) {
			Set<String> variablesResolvedOnValidate = formulaSessData.getFormulaState(formula.getId()).getVariablesResolvedOnValidate();
			
			for (int i = 0; i < formulaReturn.getReturnVariable().length; i++) {
				if (formulaReturn.getReturnVariable()[i].getResolved().equalsIgnoreCase("yes"))
					variablesResolvedOnValidate.add(formulaReturn.getReturnVariable()[i].getId());
			} // End For loop.
		} // End If.
	}
	
	/**
	 * Mark the variables as resolved or unresolved, if they are not marked yet.
	 **/
	private void markVariablesResolvedOrUnresolved() {
		Set<String> variablesResolvedOnValidate = formulaSessData.getFormulaState(formula.getId()).getVariablesResolvedOnValidate();
		if (formula.getVariable() != null && formula.getVariable().getVariable_data() != null) {
			for (int i = 0; i < formula.getVariable().getVariable_data().length; i++) {
				FormulaVariableData varData = formula.getVariable().getVariable_data()[i];
				if (varData.getResolved() == null || varData.getResolved().equals("")) {
					if (variablesResolvedOnValidate.contains(varData.getId()))
						varData.setResolved(RESOLVED);
					else
						varData.setResolved(UNRESOLVED);
				}
			}
		}
	}
	
	/**
	 * Mark all the variables of an existing Main formula and all its sub formulas
	 * as resolved.
	 * 
	 * @param formula
	 */
	 private String resolveFormulaVariables(Formula formula) {
		String resolutionStatus = null;		
		 if (formula.getVariable() != null && formula.getVariable().getVariable_data() != null) {
			for (int i = 0; i < formula.getVariable().getVariable_data().length; i++) {
				FormulaVariableData varData = formula.getVariable().getVariable_data()[i];
				
				if (varData.getEval_meth() != null 
						&& (varData.getEval_meth().equals("eval_field_single") 
										|| varData.getEval_meth().equals("eval_mthd_single"))) {
						if ((varData.getDomainList() == null
										|| varData.getDomainList().getClassname() == null) 
										&& varData.getDefaultValues() != null 
										&& varData.getDefaultValues().getDefaultValue() != null) {
							varData.setResolved(PARTIALLYRESOLVED);
						} else	if (domainExists(varData) && itemExists(varData))
							varData.setResolved(RESOLVED);
				} else
					varData.setResolved(RESOLVED);
				
				if (varData.getFormula() != null) {
					boolean isSubFormulaResolved = false;
					if (varData.getTable_oid() != null) {
					// First check for the Formulas on the assigned table.
						if (varData.getFormula().getFormulaData() != null) {
							for (int j = 0; j < varData.getFormula().getFormulaData().length; j++) {
								if (varData.getFormula().getFormulaData()[j] != null) {
									String status = resolveFormulaVariables(varData.getFormula().getFormulaData()[j]);
									if (!isSubFormulaResolved && status == UNRESOLVED)
										isSubFormulaResolved = true;
									}
								}
							}
					} else {
					// Check for the assigned Formula.
						String status = resolveFormulaVariables(varData.getFormula());
						if (!isSubFormulaResolved && status == UNRESOLVED)
							isSubFormulaResolved = true;
					}
					if (isSubFormulaResolved) 
						varData.setResolved(UNRESOLVED);
				}
				resolutionStatus =  varData.getResolved();
			}					
		}
		return resolutionStatus;
	}			

	private boolean itemExists(FormulaVariableData varData) {
		boolean itemExists = false;
		
		if (varData.getCode2() != null) {
			if (varData.getDomain_type().equals("tech") && varData.getCode2().getMeth_name() != null) {
				for (ReturnDomain retDom : formulaReturn.getReturnDomain()) {
					if(retDom.getItems() != null && retDom.getItems().getMethod() != null) {
						for (ReturnDomainItemsMethod meth : retDom.getItems().getMethod())
							if (meth.getName().equals(varData.getCode2().getMeth_name())) {
								itemExists = true;
								break;
						}
						if (itemExists) 
							break;
					}
				}
			} else if (varData.getDomain_type().equals("user") && varData.getCode2().getCodeline() != null) {
				for (ReturnDomain retDom : formulaReturn.getReturnDomain()) {
					if (retDom.getItems() != null && retDom.getItems().getField() != null) {
						for (ReturnDomainItemsField field : retDom.getItems().getField())
							if (field.getName().equals(varData.getCode2().getCodeline()[0])) {
								itemExists = true;
								break;
							}
						if (itemExists)
							break;
					}
				}
			}
		}
		
		return itemExists;
	}

	private boolean domainExists(FormulaVariableData varData) {
		boolean domainExists = false;
		if (varData.getDomainList() != null && varData.getDomainList().getClassname() != null) {
			for (ReturnDomain retDom : formulaReturn.getReturnDomain()) {
				if (retDom.get_class().equals(varData.getDomainList().getClassname())) {
					domainExists = true;
					break;
				}
			}
		}
		return domainExists;
	}

	/**
	 * @return the formulaCoding
	 */
	private String getFormulaCoding(String[] codeList) {
		String formulaStr = "";
		if(codeList != null && codeList.length > 0) {
			for (int i = 0; i < codeList.length; i++) {
				formulaStr = formulaStr + codeList[i]+"\n";
			}
		}
		return formulaStr;
	}
	
	/**
	 * @return the array of the formula Coding
	 */
	private String[] getFormulaCodingArray() {
		if (coding != null && !coding.trim().equals("")) {
			if (coding.contains("\r\n")) {
				return coding.split("\\r\\n");
			} else if (coding.contains("\n")) {
				return coding.split("\\n");
			} else
				return new String[] { coding };
		}
		return null;
	}
	
	/**
	 * Disable the buttons
	 */
	private void disableButtons() {
		setRemoveVariableDisabled(true);
		setRefreshVariableDisabled(true);
		setAssignFormulaDisabled(true);
		setAssignTableDisabled(true);
	}

	/**
	 * Returns the data model for the formulaVariableData table.
	 * @return the data model for the formulaVariableData table.
	 */
	public List getFormulaVariableDataTableModel() {	
		formulaVariableDataTableModel = new ArrayList<FormulaVariableData>();
			if (variableDataList != null) {
				for (FormulaVariableData valuesBO : variableDataList) {
					formulaVariableDataTableModel.add(valuesBO);
				}
				// Sort list
				formulaVariableDataSorter.sort(formulaVariableDataTableModel);
			}
		return formulaVariableDataTableModel;
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void formulaVariableDataSelectedRowChanged(ValueChangeEvent event) {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
			return;
		}
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getFormulaVariableDataSelectedObject() != null) {
			setDetailVariableFields(getFormulaVariableDataSelectedObject());
			setFieldChangeInd(true);
		} else {
			setOperation("");
			disableButtons();
		}
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Set all the detail fields associated with a selected Variable.
	 * 
	 * @param variableData
	 *            Contains the data corresponding to a selected Variable.
	 */
	private void setDetailVariableFields(FormulaVariableData variableData) {
		setTableVariableData(variableData);
		setVariable(variableData.getId());
		setVarLabel(variableData.getLabel());
		setType(variableData.getType());
		setRestype(variableData.getItem_type());
		setFlowType(variableData.getFlow_type());
		setDescription(variableData.getDescription());
		
		if (variableData.getFlow_type() != null && variableData.getFlow_type().equals("internal")) {
			setAssignFormulaDisabled(true);
			setAssignTableDisabled(true);
		} else if (variableData.getItem_type().equals("table") && variableData.getTable_oid() != null) {
			setAssignFormulaDisabled(true);
			setAssignTableDisabled(false);
		} else if (variableData.getItem_type().equals("frmla")) {
			setAssignFormulaDisabled(false);
			setAssignTableDisabled(true);
		} else {
			setAssignFormulaDisabled(false);
			setAssignTableDisabled(false);
		}
		
		Set<String> variablesResolvedOnValidate = formulaSessData.getFormulaState(formula.getId()).getVariablesResolvedOnValidate();
		if (variablesResolvedOnValidate.contains(variableData.getId())) {
			setAssignFormulaDisabled(true);
			setAssignTableDisabled(true);
		}
		
		String mainFormulaId = formulaSessData.getMainFormulaId();
		// In case of Formula Templates, when not assigning to a Plan, the Assign Table button will always be disabled.
		if (formulaSessData.getFormulaState(mainFormulaId).getEventAssociated() == FormulaBuilderSessionData.CREATE_FORMULA_TEMPLATE
				|| formulaSessData.getFormulaState(mainFormulaId).getEventAssociated() == FormulaBuilderSessionData.CLONE_TEMPLATE)
			setAssignTableDisabled(true);
		
		if (variableData.getId().equals("Value") || (defaultVariable != null && variableData.getId().equals(defaultVariable.getId()))) {
			disableOnRowSelection();
		} else if (variableUsedInFormulaCode(variableData.getId())) {
			disableOnRowSelection();
		} else if (variableData.getAdded_flag().equalsIgnoreCase(VARIABLE_ADDED_MANUALLY)) {
			enableOnRowSelection();
		}
		
		if (variableData.getFormula() != null && variableData.getEval_meth() != null
				&& variableData.getEval_meth().equals("eval_mthd_single")) {
			// Flow type of the variable required by the formula service will always be "output", so disable it.
			setFlowTypeDisabled(true);
		} else
			setFlowTypeDisabled(false);
		
		setRefreshVariableDisabled(false);
		setOperation(OPERATION_UPDATE);
	}
	
	private void enableOnRowSelection() {
		setRemoveVariableDisabled(false);
		setVariableIdDisabled(false);
		setVariableLabelDisabled(false);
		setResolutionDisabled(false);
		setDescriptionDisabled(false);
	}
	
	private void disableOnRowSelection() {
		setRemoveVariableDisabled(true);
		setVariableIdDisabled(true);
		setVariableLabelDisabled(true);
		setResolutionDisabled(true);
		setDescriptionDisabled(true);
	}
	
	/**
	 * 
	 * @param variableId
	 *            Id of the Formula's Variable.
	 * @return <code>true</code> if the Variable exists in the Formula Code,
	 *         otherwise <code>false</code>.
	 */
	private boolean variableUsedInFormulaCode(String variableId) {
		
		if (formulaReturn != null && formulaReturn.getReturnVariable() != null) {
			for (int i = 0; i < formulaReturn.getReturnVariable().length; i++) {
				if (formulaReturn.getReturnVariable()[i].getId().equals(variableId))
					return true;
			}
		}
		return false;
	}
	
	/**
	 * Respond to a click on the <em>Add Variable</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processAddVariable() {
		setFieldChangeInd(true);
		resetVariableDetails();
		setOperation(OPERATION_ADD);
		setRefreshVariableDisabled(false);
		setRemoveVariableDisabled(true);
		setAssignFormulaDisabled(true);
		setAssignTableDisabled(true);
		setFormulaVariableDataSelectedRows("");
		setVariableIdDisabled(false);
		setVariableLabelDisabled(false);
		setResolutionDisabled(false);
		setDescriptionDisabled(false);
	}
	
	/**
	 * Respond to a click on the <em>Remove Variable</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processRemoveVariable() {
		FormulaVariableData selectedVariableData = getFormulaVariableDataSelectedObject();
		if (selectedVariableData == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_row_selected"));
			return;
		}
		for (int i = 0; i < this.variableDataList.size(); i++) {
			if (variableDataList.get(i).getId().equals(selectedVariableData.getId())) {
				variableDataList.remove(variableDataList.get(i));
				break;
			}
		}
		resetVariableDetails();
		setFormulaVariableDataSelectedRows("");
		setOperation(OPERATION_REMOVE);
		formula.getVariable().setVariable_data(variableDataList.toArray(new FormulaVariableData[variableDataList.size()]));
		disableButtons();
		
		formulaReturn.setChangeIndicator(true);
		((BWSessionData) getSessionData()).getFormulaSessionData()
		.getFormulaState(formula.getId()).setStateChange(true);
	}

	/**
	 * Respond to a click on the <em>Assign Table</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String assignTable() {
		FormulaBuilderSessionData formulaSessData = ((BWSessionData)getSessionData()).getFormulaSessionData();
		FormulaState formulaState = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
		if (getFormulaVariableDataSelectedObject() != null) { 
				formulaState.setSelectedVariable(getFormulaVariableDataSelectedObject());
				formulaState.setSelectedVariableRowIndex(getFormulaVariableDataSelectedRows());
				formulaSessData.setEventTriggered(FormulaBuilderSessionData.ASSIGN_TABLE);
		}
		return "FORMULA_ASSIGNTABLE";
	}
	
	/**
	 * Respond to a click on the <em>Assign Formula</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws CloneNotSupportedException 
	 */
	public String assignFormula() throws CloneNotSupportedException {
		BWSessionData sessionData = (BWSessionData)getSessionData();
		FormulaBuilderSessionData formulaSessData = sessionData.getFormulaSessionData();
		String parentFormulaId = formulaSessData.getCurrentFormulaId();
		FormulaState formulaState = null;
		
		// In case a formula has already been assigned to the selected variable.
		if (getFormulaVariableDataSelectedObject() != null 
				&& getFormulaVariableDataSelectedObject().getFormula() != null 
				&& getFormulaVariableDataSelectedObject().getEval_meth() != null
				&& getFormulaVariableDataSelectedObject().getEval_meth().equals("eval_frmla")) { 
			formulaSessData.setCurrentFormulaId(getFormulaVariableDataSelectedObject().getFormula().getId());
			// If state does not exist in the cache.
			if (formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()) == null) {
				formulaState = new FormulaState();
				formulaState.setEventAssociated(FormulaBuilderSessionData.VIEW_SUB_FORMULA);
				formulaState.setFormulaReturn(formulaReturn);
				formulaState.setFormula(getFormulaVariableDataSelectedObject().getFormula());
				formulaState.setOriginalFormula((Formula)formulaState.getFormula().clone());
				formulaState.setParentFormulaId(parentFormulaId);
				formulaSessData.cacheFormulaState(formulaSessData.getCurrentFormulaId(), formulaState);
			} else {
				formulaState = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
				formulaState.setOriginalFormula((Formula)formulaState.getFormula().clone());
				formulaState.setStateChange(false);
			}
		} else { // In case no formula has been assigned to the selected variable.
			Formula formula = (Formula) getBean("formula");
			formula.setId(generateTempUniqueFormulaId());
			formula.setLabel("Formula ->"+getFormulaVariableDataSelectedObject().getId());
			defaultVariable = (FormulaVariableData) getBean("formulaVariableData");
			defaultVariable.setId(getFormulaVariableDataSelectedObject().getId());
			defaultVariable.setLabel(getFormulaVariableDataSelectedObject().getLabel());
			defaultVariable.setDescription(getFormulaVariableDataSelectedObject().getLabel());
			defaultVariable.setFlow_type("output");
			defaultVariable.setItem_type(getRestype());
			defaultVariable.setResolved(UNRESOLVED);
			defaultVariable.setType(getType());
			defaultVariable.setDomain_type("user");
			defaultVariable.setEval_meth("eval_not");
			defaultVariable.setAdded_flag(VARIABLE_ADDED_MANUALLY);
			
			FormulaVariable formulaVariable = (FormulaVariable)getBean("formulaVariable");
			formulaVariable.setVariable_data(new FormulaVariableData [] {defaultVariable});
			formula.setVariable(formulaVariable);
			formulaSessData.setCurrentFormulaId(formula.getId());
			
			formulaState = new FormulaState();
			formulaState.setEventAssociated(FormulaBuilderSessionData.ASSIGN_SUB_FORMULA);
			formulaState.setFormulaReturn(formulaReturn);
			formulaState.setFormula(formula);
			formulaState.setOriginalFormula(null);
			formulaState.setParentFormulaId(parentFormulaId);
			formulaSessData.cacheFormulaState(formulaSessData.getCurrentFormulaId(), formulaState);
			resetVariableDetails();
		}
		// Save the State of the Parent Formula before navigating to the Sub Formula.
		saveParentFormulaState(formulaSessData, parentFormulaId);
		setOperation(null);
		setFormulaVariableDataSelectedRows("");
		sessionData.getFormulaSessionData().setEventTriggered(FormulaBuilderSessionData.ASSIGN_SUB_FORMULA);
		return "FORMULA_GENERAL";
		
	}
	
	/**
	 * Save the current state of the parent Formula.
	 * 
	 * @param formulaSessData
	 *            Object of FormulaBuilderSessionData.
	 * @param formulaId
	 *            ID of the Formula whose state needs to be cached.
	 */
	private void saveParentFormulaState(FormulaBuilderSessionData formulaSessData, String formulaId) {
		FormulaState formulaState =  formulaSessData.getFormulaState(formulaId);
		formulaState.setSelectedVariable(getFormulaVariableDataSelectedObject());
		formulaState.setSelectedVariableRowIndex(getFormulaVariableDataSelectedRows());
	}
	
	/**
	 * Respond to a click on the <em>Refresh Access Criteria</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processRefreshVariable() {

		if (validateOnRefresh()) {
			boolean flag;
			if (getOperation().equals(OPERATION_UPDATE)) {
				boolean preCheckPass;
				/*if (getFormulaVariableDataSelectedObject() != null && getFormulaVariableDataSelectedObject().getType() != null
						&& getFormulaVariableDataSelectedObject().getType().equalsIgnoreCase("unknown")) {
					formulaReturn.setChangeIndicator(false);
				} else
					formulaReturn.setChangeIndicator(true);
				 */
				if (getFormulaVariableDataSelectedObject().getId().equals(getVariable())) {
					preCheckPass = checkUpdatedFields(getFormulaVariableDataSelectedObject());
					if (preCheckPass) {
						getFormulaVariableDataSelectedObject().setId(getVariable());
						getFormulaVariableDataSelectedObject().setLabel(getVarLabel());
						getFormulaVariableDataSelectedObject().setDescription(getDescription());
						getFormulaVariableDataSelectedObject().setFlow_type(getFlowType());
						getFormulaVariableDataSelectedObject().setItem_type(getRestype());
						getFormulaVariableDataSelectedObject().setType(getType());
					}
				} else {
					flag = checkDuplicateVariables(getVariable());
					if (!flag) {
						getFormulaVariableDataSelectedObject().setId(getVariable());
						getFormulaVariableDataSelectedObject().setLabel(getVarLabel());
						getFormulaVariableDataSelectedObject().setDescription(getDescription());
						getFormulaVariableDataSelectedObject().setFlow_type(getFlowType());
						getFormulaVariableDataSelectedObject().setItem_type(getRestype());
						getFormulaVariableDataSelectedObject().setType(getType());
					}
				}
			}
			if (getOperation().equals(OPERATION_ADD)) {
				FormulaVariableData data = (FormulaVariableData) getBean("formulaVariableData");
				data.setId(getVariable().substring(0,1).toUpperCase()+getVariable().substring(1));
				data.setLabel(getVarLabel());
				data.setDescription(getVariable().substring(0,1).toUpperCase()+getVariable().substring(1));
				data.setFlow_type(getFlowType());
				data.setItem_type(getRestype());
				data.setResolved(UNRESOLVED);
				data.setType(getType());
				data.setDomain_type("user");
				data.setAdded_flag(VARIABLE_ADDED_MANUALLY);
				flag = checkDuplicateVariables(getVariable());
				if (!flag) {
					if (variableDataList.size() == 0) {
						FormulaVariable var = (FormulaVariable) getBean("formulaVariable");
						var.setVariable_data(variableDataList.toArray(new FormulaVariableData[0]));
						formula.setVariable(var);
					}
					variableDataList.add(data);
					int index = variableDataList.size();
					formula.getVariable().setVariable_data(variableDataList.toArray(new FormulaVariableData[index]));
				}
			}
			resetVariableDetails();
			setOperation(OPERATION_REFRESH);
			disableButtons();
			setFormulaVariableDataSelectedRows("");
			formulaReturn.setChangeIndicator(true);
			((BWSessionData) getSessionData()).getFormulaSessionData()
			.getFormulaState(formula.getId()).setStateChange(true);
		}
	}
	
	/**
	 * Check if any fields have been updated
	 */
	private boolean checkUpdatedFields(FormulaVariableData formulaVariableDataSelectedObject) {
		boolean fieldChanged = false;
		if(formulaVariableDataSelectedObject.getLabel().equals(getVarLabel()) || formulaVariableDataSelectedObject.getDescription().equals(getDescription()) || formulaVariableDataSelectedObject.getFlow_type().equals(getFlowType()) ||formulaVariableDataSelectedObject.getItem_type().equals(getRestype()) ||formulaVariableDataSelectedObject.getType().equals(getType()))
			fieldChanged = true;
		return fieldChanged;
	}

	/**
	 * Check for the duplicate variables
	 */
	private boolean checkDuplicateVariables(String varId) {
		boolean flag = false;
		if (variableDataList != null) {
			for (FormulaVariableData varObj : variableDataList) {
				if (varObj.getId().equalsIgnoreCase(getVariable())) {
					variableDataList.remove(varObj.getId());
					FacesUtils.addErrorMessage(errorUtil.getMessage("duplicate_variable"));
					flag = true;
					break;
				}
			}
		}
		return flag;
	}

	/**
	 * Validates form input data.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnRefresh() {
		if (getVariable().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_variable"));
		}
		if (getVarLabel().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_varLabel"));
		}
		if (FacesUtils.hasErrorMessages()) {
			return false;
		}
		if (getRestype() == null || getRestype().equals(""))
			setRestype("field");
		
		if (getType() == null || getType().equals("")) 
			setType("unknown");
		
		if (getFlowType() == null || getFlowType().equals(""))
			setFlowType("output");
				
		if (getDescription().equals(""))
			setDescription(getVariable());
		return true;
	}

	/**
	 * Reset all the Variable Detail Fields to null
	 */
	private void resetVariableDetails() {
		setVariable(null);
		setVarLabel(null);
		setDescription(null);
		setFlowType(null);
		setRestype(null);
		setType(null);
	}

	/**
	 * Validates the current Formula Code.
	 * 
	 * @param onFormulaCodeChange
	 *            <code>true</code> if Formula code has been changed,
	 *            <code>false</code> otherwise.
	 */
	public void processValidateFormula(boolean onFormulaCodeChange) {
		
		if (coding == null || coding.trim().equals("")) {
			if (onFormulaCodeChange) {
				formulaReturn.setReturnVariable(null);
				updateCurrentFormulaState(null);
			}
			return;
		}
		
		FormulaBuilder request = (FormulaBuilder) getBean("formulaBuilder");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		FormulaBuilderInfo sourceInfo = (FormulaBuilderInfo) getBean("formulaInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		
		if (formulaInfo != null && formulaInfo.getSourceInfoOid() != null)
			sourceInfo.setSourceInfoTarget(formulaInfo.getSourceInfoOid());
		else
			sourceInfo.setSourceInfoTarget("");// Formula Template Add
		
		//				
		if (onFormulaCodeChange) {
			if (formulaSessData != null) {
				FormulaState state = formulaSessData.getFormulaState(formulaSessData.getMainFormulaId());
				if (state != null) {
					FormulaVariableData formulaVariableData = state.getSelectedVariable();
					if(formulaVariableData != null){
					FormulaVariableVariable_dataCode dataCode = formulaVariableData.getCode2();
					DomainList domainList = formulaVariableData.getDomainList();
					sourceInfo.setDomainType(formulaVariableData.getDomain_type());
					if (domainList != null) {
						sourceInfo.setDomain(domainList.getClassname());
					}					
					sourceInfo.setItem(dataCode.getMeth_name());
				} else {
					sourceInfo.setDomainType("");
					sourceInfo.setDomain("");
					sourceInfo.setItem("");
				}
				}
			}

		}
		//
		
		SourceInfoCode code = (SourceInfoCode) getBean("sourceInfoCode");
		if (coding.contains("\n")) {
			String[] parts = coding.split("\\n");
			for (int i = 0; i < parts.length; i++) {
				code.setCodeline(parts);
			}
		} else
			code.setCodeline(new String[] { coding });
		
		sourceInfo.setSourceInfoCode(code);
		
		FormulaBuilderRequest formulaRequest = (FormulaBuilderRequest) getBean("formulaRequest");
		formulaRequest.setSourceInfo(sourceInfo);
		formulaRequest.setTransRefGUID("Formula");
		formulaRequest.setTransType("100");
		formulaRequest.setTransSubType("checkcode");
		
		request.setFormulaRequest(formulaRequest);
		try {
			// Invoke Formula Builder Web Service
			FormulaBuilder response = (FormulaBuilder) getStub().process(request);
			if (response != null && response.getFormulaResponse() != null) {
				if (response.getFormulaResponse().getError_message() != null) {
					FacesUtils.addErrorMessage(response.getFormulaResponse().getError_message());
					return;
				}
				if (response.getFormulaResponse().getFormulaReturn() != null) {
					if (response.getFormulaResponse().getFormulaReturn().getError_message() != null
							&& !response.getFormulaResponse().getFormulaReturn().getError_message().equals("none")) {
						if (response.getFormulaResponse().getFormulaReturn().getError_message().equals("syntax_error"))
							FacesUtils.addErrorMessage(errorUtil.getMessage("syntax_error"));
						else
							FacesUtils.addErrorMessage(response.getFormulaResponse().getFormulaReturn().getError_string());
						((BWSessionData) getSessionData()).getFormulaSessionData().getFormulaState(formula.getId()).setFormulaCodeValid(false);
					} else if (response.getFormulaResponse().getFormulaReturn().getReturnVariable() != null) {
						formulaReturn.setReturnVariable(response.getFormulaResponse().getFormulaReturn().getReturnVariable());
						if (onFormulaCodeChange) {
							updateCurrentFormulaState(new ArrayList(
									Arrays.asList(response.getFormulaResponse().getFormulaReturn().getReturnVariable())));
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
		}
	}
	
	/**
	 * Update the state of the current formula on the change of formula coding.
	 * 
	 * @param returnVariableList
	 */
	private void updateCurrentFormulaState(List<ReturnVariable> returnVariableList) {
		
		updateCurrentVariableList(returnVariableList);
		formula.setCodeList(getFormulaCodingArray());
		formula.getVariable().setVariable_data(variableDataList.toArray(new FormulaVariableData[variableDataList.size()]));
		((BWSessionData) getSessionData()).getFormulaSessionData().getFormulaState(formula.getId()).setStateChange(true);
		((BWSessionData) getSessionData()).getFormulaSessionData().getFormulaState(formula.getId()).setFormulaCodeValid(true);
		formulaReturn.setChangeIndicator(true);
		setFieldChangeInd(false);
		setOperation("");
		resetVariableDetails();
		setFormulaVariableDataSelectedRows("");
		disableButtons();
	}
	
	/**
	 * Update the current variables list after fetching list of return variables
	 * on the change of formula coding.
	 * 
	 * @param returnVariableList
	 */
	private void updateCurrentVariableList(List<ReturnVariable> returnVariableList) {
		
		Set<String> variablesResolvedOnValidate = ((BWSessionData) getSessionData())
				.getFormulaSessionData().getFormulaState(formula.getId()).getVariablesResolvedOnValidate();
		Iterator<FormulaVariableData> currentVarListItt = null;
		Iterator<ReturnVariable> returnVarListItt = null;
		// To remove duplicate variables from Formula Variable Index.
		if (variableDataList != null) {
			currentVarListItt = variableDataList.iterator();
			while (currentVarListItt.hasNext()) {
				boolean variableRemovedInFrmlaCode = true;
				FormulaVariableData currentVariable = currentVarListItt.next();
				
				if (returnVariableList != null) {
					returnVarListItt = returnVariableList.iterator();
					while (returnVarListItt.hasNext()) {
						ReturnVariable returnVariable = returnVarListItt.next();
						if (currentVariable.getId().equals(returnVariable.getId())) {
							variableRemovedInFrmlaCode = false;
							if (returnVariable.getResolved().equalsIgnoreCase("yes")) { // Variable is Resolved
								currentVariable.setResolved(RESOLVED);
								currentVariable.setLabel(returnVariable.getLabel());
								currentVariable.setType(returnVariable.getDatatype());
								currentVariable.setDescription(returnVariable.getDescription());
								setVariableFlowType(currentVariable, returnVariable);
								currentVariable.setItem_type("field");
								currentVariable.setEval_meth("eval_not");
								currentVariable.setDomain("");
								currentVariable.setContext("");
								currentVariable.setOpe("");
								currentVariable.setFormula(null);
								currentVariable.setCode2(null);
								currentVariable.setTable_oid(null);
								currentVariable.setTerm_wrk_ls(null);
								variablesResolvedOnValidate.add(returnVariable.getId());
							} else if (returnVariable.getResolved().equalsIgnoreCase("no")) { // Variable is not Resolved
								setVariableFlowType(currentVariable, returnVariable);
								if (variablesResolvedOnValidate.contains(returnVariable.getId())) {
									currentVariable.setResolved(UNRESOLVED);
									currentVariable.setDescription(returnVariable.getDescription());
									variablesResolvedOnValidate.remove(returnVariable.getId());
								}
							}
							returnVarListItt.remove();
							break;
						}
					} // End Inner While loop.
				}
				
				if (variableRemovedInFrmlaCode) {
					// If the set contains the current variable, then remove from it.
					if (variablesResolvedOnValidate.contains(currentVariable.getId())) {
						variablesResolvedOnValidate.remove(currentVariable.getId());
						currentVariable.setResolved(UNRESOLVED);
						currentVariable.setDescription(currentVariable.getLabel());
					}
					if (currentVariable.getAdded_flag().equalsIgnoreCase(VARIABLE_ADDED_THROUGH_FORMULA_CODE)) {
						// Remove the variable from the current variable list.
						currentVarListItt.remove();
					}
				} // End If Variable removed from the Formula Code.
			} // End Outer While loop.
		}
		
		if (returnVariableList != null) {
			// Add the remaining variables in the current variable list which are created
			// through formula code.
			returnVarListItt = returnVariableList.iterator();
			while (returnVarListItt.hasNext()) {
				ReturnVariable returnVariable = returnVarListItt.next();
				FormulaVariableData varData = (FormulaVariableData) getBean("formulaVariableData");
				varData.setLabel(returnVariable.getLabel());
				varData.setId(returnVariable.getId());
				varData.setType(returnVariable.getDatatype());
				varData.setDescription(returnVariable.getDescription());
				setVariableFlowType(varData, returnVariable);
				varData.setAdded_flag(VARIABLE_ADDED_THROUGH_FORMULA_CODE);
				varData.setItem_type("field");
				varData.setEval_meth("eval_not");
				varData.setDomain_type("user");
				if (returnVariable.getResolved().equals("yes")) {
					varData.setResolved(RESOLVED);
					variablesResolvedOnValidate.add(returnVariable.getId());
				} else if (returnVariable.getResolved().equals("no")) {
					varData.setResolved(UNRESOLVED);
				}
				variableDataList.add(varData);
			}
		}
	}
	
	/**
	 * Set the <em>Flow Type</em> of the Formula's variable.
	 * 
	 * @param currentVariable
	 *            Object of the current variable.
	 * @param returnVariable
	 *            Object of the returned variable.
	 */
	private void setVariableFlowType(
			FormulaVariableData currentVariable, ReturnVariable returnVariable) {
		if (getMainFormula().equals("Y")) {
			if (returnVariable.getId().equals("Value")) {
				// Flow type of variable Value will always be output for the Main formula.
				currentVariable.setFlow_type("output");					
			} else {
				currentVariable.setFlow_type(returnVariable.getInternalexternal());
			}
		} else {
			// Flow type of default variable will always be output for the Sub formula.
			if (defaultVariable != null && returnVariable.getId().equals(defaultVariable.getId()))
				currentVariable.setFlow_type("output");
			else
				currentVariable.setFlow_type(returnVariable.getInternalexternal());
		}
	}
	
	/**
	 * Build list of choices for formulaVariableDataType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTypeOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("",""));
		if (formulaReturn != null && formulaReturn.getType() != null) {
			for (Type type : formulaReturn.getType()) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(type.getCode(), type.getDisplay()));
			}
		}
		return selectItemsList;	
	}

	/**
	 * Build list of choices for formulaVariableDataFlow_type.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFlowTypeOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("",""));
		if (formulaReturn != null && formulaReturn.getFlowtype() != null) {
			for (FlowType flowtype : formulaReturn.getFlowtype()) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(flowtype.getCode(), flowtype.getDisplay()));
			}
		}
		return selectItemsList;	
	}
	
	/**
	 * Build list of choices for restype.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRestypeOptions()
	{
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("",""));
		selectItemsList.add(new SelectItem("table","Table"));
		selectItemsList.add(new SelectItem("field","Field"));
		selectItemsList.add(new SelectItem("mthd","Method"));
		selectItemsList.add(new SelectItem("frmla","Subformula"));
		return selectItemsList;
	}

	/**
	 * Value Change Event for the value of Formula name changed by user.
	 */
	public void onFormulaNameChange(ValueChangeEvent event) {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
			return;
		}
		if (formulaReturn != null && formula != null && event.getNewValue() != null) {
				label = event.getNewValue().toString();
				if(!event.getNewValue().equals(""))
					formula.setLabel(label);
				else
					formula.setLabel(DEFAULT_LABEL);
				formulaReturn.setChangeIndicator(true);
				((BWSessionData) getSessionData()).getFormulaSessionData().setEventTriggered(FormulaBuilderSessionData.UPDATE_FORMULA_NAME);
				setFieldChangeInd(true);
				((BWSessionData) getSessionData()).getFormulaSessionData()
						.getFormulaState(formula.getId()).setStateChange(true);
				setOperation("");
		}			
	}
	
	/**
	 * Value Change Event for the value of Formula Code changed by user.
	 */
	public void onFormulaCodingChange(ValueChangeEvent event) {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
			return;
		}
		if (formulaReturn != null && formula != null && event.getNewValue() != null) {
			if (codingChangedManually != null && codingChangedManually.equalsIgnoreCase("Y")) {
				coding = event.getNewValue().toString();
				formula.setCodeList(getFormulaCodingArray());
				codingChangedManually = null;
				processValidateFormula(true);
				setOperation("");
			}
		}		
	}
	
	/**
	 * Check whether a Formula has any unresolved variables or not.
	 * 
	 * @param variableData
	 * @return <code>true</code> if unresolved variables exists, otherwise
	 *         <code>false</code>.
	 */
	private boolean checkForUnresolvedVariables(FormulaVariableData[] variableData) {
		boolean unResolvedVars = false;
		if (variableData != null) {
			for (FormulaVariableData varDataObj : variableData) {
				if (varDataObj.getResolved() == null || varDataObj.getResolved().equalsIgnoreCase(UNRESOLVED)) {
					unResolvedVars = true;
					break;
				} 
			}
		}
		return unResolvedVars;
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button. Cancels all the
	 * changes.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws CloneNotSupportedException
	 */
	public String processCancel() throws CloneNotSupportedException {
		FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
		if (formulaSessData != null) {
			FormulaState formulaState = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
			if(formulaState.getEventAssociated() == FormulaBuilderSessionData.CREATE_FORMULA_TEMPLATE) {
				// Restored the Original Formula object by cloning the Original Formula,
				// so that the actual Original Formula can never be changed.
				formulaState.setFormula((Formula) formulaState.getOriginalFormula().clone());
				formulaState.getFormulaReturn().setChangeIndicator(false);
				formulaState.setSelectedVariable(null);
				setFormulaVariableDataSelectedRows("");
				resetVariableDetails();
				setOperation(null);
				formulaSessData.setEventTriggered(formulaState.getEventAssociated());
				return "FORMULA_GENERAL";
			} else if (formulaState.getEventAssociated() == FormulaBuilderSessionData.VIEW_PLAN_FORMULA
					|| formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_NEW_FORMULA_TO_PLAN) {
				((BWSessionData) getSessionData()).initPlanProduction(formulaSessData.getPlanInfo());
				return "PLAN_CONSTRUCTION_MAINTENANCE";
			} else if (formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_CLONED_FORMULA_TO_PLAN
					|| formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_PLAN
					|| formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_EXISTING_FORMULA_TO_PLAN) {
				// Reintialize Formula Builder mode.
				((BWSessionData) getSessionData()).initFormulaBuilder(formulaInfo, formulaSessData.getPlanInfo());
				((BWSessionData) getSessionData()).getFormulaSessionData().setEventTriggered(FormulaBuilderSessionData.ASSIGN_FORMULA_TO_PLAN);
				((BWSessionData) getSessionData()).getFormulaSessionData().setPlanInfo(formulaSessData.getPlanInfo());
				((BWSessionData) getSessionData()).getFormulaSessionData().setSearchViewState(formulaSessData.getSearchViewState());
				// Null the reference so that unused old object of
				// FormulaBuilderSessionData could be eligible for garbage collection.
				formulaSessData = null; 
				return "FORMULA_SEARCH";
			} else if (formulaState.getEventAssociated() == FormulaBuilderSessionData.CLONE_TEMPLATE
					|| formulaState.getEventAssociated() == FormulaBuilderSessionData.RESUSE_FORMULA) {
				((BWSessionData) getSessionData()).initGeneral();
				FacesUtils.setRequestAttribute("SEARCH_STATE", formulaSessData.getSearchViewState());
				formulaSessData = null; 
				return "FORMULA_SEARCH";
			}
		}
		return null;
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws CloneNotSupportedException 
	 */
	public String processSubmit()throws WebServiceException, CloneNotSupportedException {
		if (!validateFormulaSubmit()) {
			return null;
		}
		boolean isSuccessful = false;
		FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
		FormulaState formulaState = formulaSessData.getFormulaState(formulaSessData.getMainFormulaId());
		
		// Send the cloned formula object for the transaction, so that New
		// Formula's Id won't change.
		Formula formulaObj = (Formula) formulaState.getFormula().clone();
		formulaObj.setCodeList(getFormulaCodingArray());
		setNewFormulasId(formulaState, formulaObj);
		
		FormulaBuilder request = (FormulaBuilder) getBean("formulaBuilder");
		FormulaBuilderInfo formulaInfoObj = (FormulaBuilderInfo) getBean("formulaInfo");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);	
		FormulaBuilderRequest formulaRequest = (FormulaBuilderRequest) getBean("formulaRequest");
		formulaRequest.setTransRefGUID("Formula");	
		formulaRequest.setTransSubType("create");
		
		for(FormulaVariableData varData : formulaObj.getVariable().getVariable_data()) {
			if(varData.getDomainList() != null)
				varData.setLabel(varData.getDescription());
		}
		if (formulaState.getEventAssociated() == FormulaBuilderSessionData.CREATE_FORMULA_TEMPLATE
				|| formulaState.getEventAssociated() == FormulaBuilderSessionData.CLONE_TEMPLATE) {
			formulaObj.setTemplate("yes");
			formulaInfoObj.setSourceInfoOid(formulaInfo.getSourceInfoOid());
			formulaRequest.setTransType("template");
		} else if (formulaState.getEventAssociated() == FormulaBuilderSessionData.VIEW_PLAN_FORMULA
				|| formulaState.getEventAssociated() == FormulaBuilderSessionData.RESUSE_FORMULA				
				|| formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_NEW_FORMULA_TO_PLAN) {
			formulaRequest.setTransType("plan");
			formulaInfoObj.setSourceInfoOid(formulaInfo.getSourceInfoOid());
		} else if (formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_EXISTING_FORMULA_TO_PLAN
				|| formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_CLONED_FORMULA_TO_PLAN
				|| formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_PLAN) {
			formulaRequest.setTransType("plan");
			formulaInfoObj.setSourceInfoOid(formulaInfo.getPlanOid());
		}
		    // Set Formula ID as formula for the new formula's.
			if (formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_CLONED_FORMULA_TO_PLAN
				|| formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_NEW_FORMULA_TO_PLAN
				|| formulaState.getEventAssociated() == FormulaBuilderSessionData.CREATE_FORMULA_TEMPLATE
				|| formulaState.getEventAssociated() == FormulaBuilderSessionData.CLONE_TEMPLATE				
				|| formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_PLAN)
			formulaObj.setId("formula");
			if (formulaInfo.getSourceInfoDate() != null) 
				formulaInfoObj.setSourceInfoDate(formulaInfo.getSourceInfoDate());
			 else
				formulaInfoObj.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
			
		formulaInfoObj.setFormula(formulaObj);
		formulaRequest.setSourceInfo(formulaInfoObj);
		request.setFormulaRequest(formulaRequest);
		//request.setTXLifeTest("yes");
			try {
				// Invoke Formula builder Web Service
				FormulaBuilder response = (FormulaBuilder) getStub().process(request);
				if (response != null && response.getFormulaResponse() != null) {
					if (response.getFormulaResponse().getErrorList() != null) {
						for (ErrorList errorListObj : response.getFormulaResponse().getErrorList()) {
							for(String error : errorListObj.getError())
								FacesUtils.addErrorMessage(error);
						}
					}
					if (response.getFormulaResponse().getError_message() != null) {
						FacesUtils.addErrorMessage(response.getFormulaResponse().getError_message());
					}
					if (response.getFormulaResponse().getStatus() != null && response.getFormulaResponse().getStatus().equals("updated")) {
						FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
						isSuccessful = true;
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			}catch(Throwable e){
				e.printStackTrace();
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			}
			setFieldChangeInd(false);
			formulaReturn.setChangeIndicator(false);
			if(isSuccessful) {
				if (formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_CLONED_FORMULA_TO_PLAN
						|| formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_PLAN
						|| formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_NEW_FORMULA_TO_PLAN
						|| formulaState.getEventAssociated() == FormulaBuilderSessionData.VIEW_PLAN_FORMULA
						|| formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_EXISTING_FORMULA_TO_PLAN) {
					((BWSessionData) getSessionData()).initPlanProduction(formulaSessData.getPlanInfo());
					return "PLAN_CONSTRUCTION_MAINTENANCE";
				}
			}
			
			return null;
	}
	
	private boolean validateFormulaSubmit() {
		if (label == null || label.trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_formula_label"));
		}
		if (coding != null && !coding.trim().equals("")) {
			if (!((BWSessionData) getSessionData()).getFormulaSessionData()
					.getFormulaState(formula.getId()).isFormulaCodeValid()) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_formula_code"));
			}
		}
		if (FacesUtils.hasErrorMessages()) {
			return false;
		}
		return true;
	}
	
	/**
	 * Sets the default temporary Id of new Main Formula and all its new Sub
	 * Formulas only.
	 * 
	 * @param formula
	 *            Object of Main Formula which could also contains the objects
	 *            of the Sub Formulas.
	 */
	private void setNewFormulasId(FormulaState formulaState, Formula formula) {
		
		if (formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_CLONED_FORMULA_TO_PLAN
				|| formulaState.getEventAssociated() == FormulaBuilderSessionData.CLONE_TEMPLATE				
				|| formulaState.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_PLAN
				|| formula.getId() != null && formula.getId().contains(NEW_FORMULA))
			formula.setId("formula");

		// Now check all the sub formulas.
		if (formula.getVariable() != null && formula.getVariable().getVariable_data() != null) {
			for (int i = 0; i < formula.getVariable().getVariable_data().length; i++) {
				FormulaVariableData varData = formula.getVariable().getVariable_data()[i];
				if (varData.getFormula() != null) {
					if (varData.getTable_oid() != null) {
						// First check for the Formulas on the assigned table.
						if (varData.getFormula().getFormulaData() != null) {
							for (int j = 0; j < varData.getFormula().getFormulaData().length; j++) {
								if (varData.getFormula().getFormulaData()[j] != null)
									setNewFormulasId(formulaState, varData.getFormula().getFormulaData()[j]);
							}
						}
					} else // Check for the assigned Formula.
						setNewFormulasId(formulaState, varData.getFormula());
				}
			}
		}
	}

	/**
	 * Respond to a click on the <em>Save</em> button to save the sub Formula state and
	 * hide the Sub Formula Tab and navigates back to the Parent Formula Tab.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws CloneNotSupportedException 
	 */
	public String saveFormula() throws CloneNotSupportedException {
		
		if (!validateFormulaSubmit()) {
			return null;
		}
		
		// Get the state of the sub formula.
		FormulaState state = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
		if (state != null &&(state.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_SUB_FORMULA
				|| state.getEventAssociated() == FormulaBuilderSessionData.VIEW_SUB_FORMULA)) {
			setOperation(null);
			formulaSessData.setEventTriggered(FormulaBuilderSessionData.SAVE_OR_CLOSE_SUB_FORMULA);
			Formula subFormula = state.getFormula();
			subFormula.setCodeList(getFormulaCodingArray());
			// Now set the parent Formula as the current formula.
			formulaSessData.setCurrentFormulaId(state.getParentFormulaId());
			// Get the state of the parent formula.
			state = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
			state.getSelectedVariable().setFormula(subFormula);
			state.getSelectedVariable().setDescription("Formula->"+state.getSelectedVariable().getId());
			//Either Formula or Table could be assigned to a Variable.
			state.getSelectedVariable().setTable_oid(null);
			// No need to set any code data of the selected variable.
			state.getSelectedVariable().setCode2(null);
			state.getSelectedVariable().setItem_type("frmla");
			state.getSelectedVariable().setEval_meth("eval_frmla");
			state.getSelectedVariable().setResolved(RESOLVED);
			state.setCurrentSubFormulaId(subFormula.getId());
			
			// Set change indicator to true to indicate that the Main Formula data
			// is changed to enable the submit button.
			state.getFormulaReturn().setChangeIndicator(true);
			// Set state change to true to indicate that the current Formula data is
			// changed to enable the save button of the sub Formula.
			state.setStateChange(true);
			return "FORMULA_GENERAL";
		} else if (state != null && state.getEventAssociated() == FormulaBuilderSessionData.VIEW_ENTRIES_FORMULA) {
			formulaSessData.setEventTriggered(FormulaBuilderSessionData.SAVE_OR_CLOSE_ENTRIES_FORMULA);
			
			Formula subFormula = state.getFormula();
			subFormula.setCodeList(getFormulaCodingArray());
			state.setOriginalFormula((Formula)subFormula.clone());
			// Now set the parent Formula as the current formula.
			formulaSessData.setCurrentFormulaId(state.getParentFormulaId());
			// Get the state of the parent formula.
			state = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
			state.getSelectedVariable().setFormula(subFormula);
			state.setCurrentSubFormulaId(subFormula.getId());
			// Set change indicator to true to indicate that the Main Formula data
			// is changed to enable the submit button.
			state.getFormulaReturn().setChangeIndicator(true);
			// Set state change to true to indicate that the current Formula data is
			// changed to enable the save button of the sub Formula.
			state.setStateChange(true);
			return "VARIABLEDEFINITION";
		} else if (state != null &&(state.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_NEW_FORMULA_TO_TABLE
				|| state.getEventAssociated() == FormulaBuilderSessionData.VIEW_TABLE_FORMULA)) {
			formulaSessData.setEventTriggered(FormulaBuilderSessionData.SAVE_TABLE_FORMULA);
			String subFormulaId = state.getFormula().getId();
			// Now set the parent Formula as the current formula.
			formulaSessData.setCurrentFormulaId(state.getParentFormulaId());
			// Get the state of the parent formula.
			state = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
			state.setCurrentSubFormulaId(subFormulaId);
			return "FORMULA_ASSIGNTABLE";
		}
		return null;
	}
	
	/**
	 * Respond to a click on the <em>Close</em> button. Cancels all the changes
	 * and close/hide the Sub Formula Tab and navigates back to the Parent Formula Tab.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws CloneNotSupportedException
	 */
	public String closeFormula() throws CloneNotSupportedException{
		FormulaState state = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
		if (state.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_SUB_FORMULA
				|| state.getEventAssociated() == FormulaBuilderSessionData.VIEW_SUB_FORMULA) {
			setOperation(null);
			formulaSessData.setEventTriggered(FormulaBuilderSessionData.SAVE_OR_CLOSE_SUB_FORMULA);
			String subFormulaId = state.getFormula().getId();
			// Set the copy of the original Formula.
			if (state.getOriginalFormula() != null)
				state.setFormula((Formula) state.getOriginalFormula().clone());
			else
				state.setFormula(null);
			Formula subFormula = state.getFormula();
			// Now set the parent Formula as the current formula.
			formulaSessData.setCurrentFormulaId(state.getParentFormulaId());
			// Get the state of the parent formula.
			state = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
			state.getSelectedVariable().setFormula(subFormula);
			state.setCurrentSubFormulaId(subFormulaId);
			return "FORMULA_GENERAL";
		} else if (state.getEventAssociated() == FormulaBuilderSessionData.VIEW_ENTRIES_FORMULA) {
			formulaSessData.setEventTriggered(FormulaBuilderSessionData.SAVE_OR_CLOSE_ENTRIES_FORMULA);
			String subFormulaId = state.getFormula().getId();
			// Set the copy of the original Formula.
			if (state.getOriginalFormula() != null)
				state.setFormula((Formula) state.getOriginalFormula().clone());
			else
				state.setFormula(null);
			Formula subFormula = state.getFormula();
			// Now set the parent Formula as the current formula.
			formulaSessData.setCurrentFormulaId(state.getParentFormulaId());
			// Get the state of the parent formula.
			state = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
			state.getSelectedVariable().setFormula(subFormula);
			state.setCurrentSubFormulaId(subFormulaId);
			return "VARIABLEDEFINITION";
		} else if (state.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_NEW_FORMULA_TO_TABLE
				|| state.getEventAssociated() == FormulaBuilderSessionData.VIEW_TABLE_FORMULA) {
			formulaSessData.setEventTriggered(FormulaBuilderSessionData.CLOSE_TABLE_FORMULA);
			String subFormulaId = state.getFormula().getId();
			// Set the original Formula.
			if (state.getOriginalFormula() != null)
				state.setFormula(state.getOriginalFormula());
			else
				state.setFormula(null);
			// Now set the parent Formula as the current formula.
			formulaSessData.setCurrentFormulaId(state.getParentFormulaId());
			// Get the state of the parent formula and set the current sub formula Id.
			formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()).setCurrentSubFormulaId(subFormulaId);
			return "FORMULA_ASSIGNTABLE";
		}
		return null;
	}
	
	/**
	 * Generates temporary formula id for the newly created Formula.
	 * 
	 * @return the temporary Formula Id
	 */
	private String generateTempUniqueFormulaId() {
			return NEW_FORMULA + "_" + new Long(System.currentTimeMillis()).toString();
	}
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {	
		
		if (formulaSessData != null && formulaSessData.isMainFormula() && formulaReturn != null) {
			FormulaState mainFormulaState = formulaSessData.getFormulaState(formulaSessData.getMainFormulaId());
			if (mainFormulaState.getEventAssociated() == FormulaBuilderSessionData.CREATE_FORMULA_TEMPLATE
					|| mainFormulaState.getEventAssociated() == FormulaBuilderSessionData.CLONE_TEMPLATE) {
				return formulaReturn.isChangeIndicator() ;
			} else
				return (formulaReturn.isChangeIndicator() && !checkForUnresolvedVariables(formula.getVariable().getVariable_data()));
		} else
			return false;
	}
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the delete button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isDeleteRendered() {	
		return false; 
	}
	
	/**
	 * Override in derived class if necessary to programmatically determine when
	 * the delete button is rendered.
	 * 
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isCancelRendered() {
		if (formulaSessData != null && formulaSessData.isMainFormula()) {
			return true;
			/*if (state.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_CLONED_FORMULA_TO_PLAN
					|| state.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_PLAN
					|| state.getEventAssociated() == FormulaBuilderSessionData.VIEW_PLAN_FORMULA
					|| state.getEventAssociated() == FormulaBuilderSessionData.ASSIGN_NEW_FORMULA_TO_PLAN
					|| state.getEventAssociated() == FormulaBuilderSessionData.RESUSE_FORMULA
					|| state.getEventAssociated() == FormulaBuilderSessionData.CLONE_TEMPLATE) {
				return true;
			} else if (formulaReturn != null)
			 	return formulaReturn.isChangeIndicator();*/
		} else
			return false;
		
	}
	
	
	/**
	 * Returns the MainFormula presentation only field. This field is not
	 * directly associated with a business object.
	 * 
	 * @return the MainFormula presentation only field.
	 */
	@Override
	public String getMainFormula() {
		if (formulaSessData != null && formulaSessData.isMainFormula())
			return "Y";
		else
			return "N";
	}
	
	/**
	 * @return the saveBtnRendered
	 */
	public boolean isSaveBtnRendered() {
		if (formulaSessData != null) {
			if (formulaSessData.isMainFormula())
				return false;
			else
				return true;
		}
		return false;
	}
	
	/**
	 * @return the closeBtnRendered
	 */
	public boolean isCloseBtnRendered() {
		if (formulaSessData != null) {
			if (formulaSessData.isMainFormula())
				return false;
			else
				return true;
		}
		return false;
	}
	
	/**
	 * @return the saveBtnDisabled
	 */
	public boolean isSaveBtnDisabled() {
		
		if (formulaSessData != null && formulaSessData.getCurrentFormulaId() != null) {
			FormulaState mainFormulaState = formulaSessData.getFormulaState(formulaSessData.getMainFormulaId());
			boolean stateChange = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()).isStateChange();
			
			if (mainFormulaState.getEventAssociated() == FormulaBuilderSessionData.CREATE_FORMULA_TEMPLATE
					|| mainFormulaState.getEventAssociated() == FormulaBuilderSessionData.CLONE_TEMPLATE) {
				return !stateChange ;
			} else
				return !(!checkForUnresolvedVariables(formula.getVariable().getVariable_data()) && stateChange);
			
		}
		return true;
	}
	
	/**
	 * Add the default variable to main Formula if it does not exists in Formula
	 * Variable section
	 */
	private void addDefaultVariable() {
		if (formula != null && variableDataList.isEmpty()) {
				FormulaVariable var = (FormulaVariable) getBean("formulaVariable");
				FormulaVariableData varData = (FormulaVariableData)getBean("formulaVariableData");
				varData.setId("Value");
				varData.setLabel("Value");
				varData.setType("unknown");
				varData.setFlow_type("output");
				varData.setDescription("Value");
				varData.setItem_type("field");
				varData.setEval_meth("eval_not");
				varData.setResolved(UNRESOLVED);
				varData.setDomain_type("user");
				varData.setAdded_flag(VARIABLE_ADDED_MANUALLY);
				variableDataList.add(varData);
				var.setVariable_data(variableDataList.toArray(new FormulaVariableData[variableDataList.size()]));
				formula.setVariable(var);
		}
	}
	
	private void fetchPlanDomainService() {
		FormulaBuilder request = (FormulaBuilder) getBean("formulaBuilder");
		FormulaBuilderInfo formulaInfoObj = (FormulaBuilderInfo) getBean("formulaInfo");
		SourceInfoTypes types = (SourceInfoTypes) getBean("sourceInfoTypes");
		types.setCode(typeCodes);
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);	
		FormulaBuilderRequest formulaRequest = (FormulaBuilderRequest) getBean("formulaRequest");
		formulaRequest.setTransRefGUID("Formula");	
		formulaRequest.setTransType("all");
		formulaRequest.setTransSubType("domains");
		formulaInfoObj.setSourceInfoDate(formulaInfo.getSourceInfoDate());
		formulaInfoObj.setSourceInfoOid(formulaInfo.getPlanOid());		
		formulaInfoObj.setTypes(types);
		formulaRequest.setSourceInfo(formulaInfoObj);
		request.setFormulaRequest(formulaRequest);
		try {
			// Invoke Formula builder domains Web Service
			FormulaBuilder response = (FormulaBuilder) getStub().process(request);
			if (response != null && response.getFormulaResponse() != null 
					&& response.getFormulaResponse().getFormulaReturn() != null
					&& response.getFormulaResponse().getFormulaReturn().getReturnDomain() != null) 
				 formulaReturn.setReturnDomain(response.getFormulaResponse().getFormulaReturn().getReturnDomain());
			} catch (Exception e) {
				e.printStackTrace();
			}
	    }
}
