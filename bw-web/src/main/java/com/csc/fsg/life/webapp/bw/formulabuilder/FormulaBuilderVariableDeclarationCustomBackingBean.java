package com.csc.fsg.life.webapp.bw.formulabuilder;

import java.util.ArrayList;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.bw.formulabuilder.bo.DefaultValues;
import com.csc.fsg.life.bw.formulabuilder.bo.FlowType;
import com.csc.fsg.life.bw.formulabuilder.bo.Formula;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaReturn;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariable;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariableData;
import com.csc.fsg.life.bw.formulabuilder.bo.GenericType;
import com.csc.fsg.life.bw.formulabuilder.bo.OutputFormat;
import com.csc.fsg.life.bw.formulabuilder.bo.Type;
import com.csc.fsg.life.bw.formulabuilder.bo.Visibility;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaBuilderSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaState;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1281 */

public class FormulaBuilderVariableDeclarationCustomBackingBean extends	FormulaBuilderVariableDeclarationBackingBean {
	
	private static final long serialVersionUID = -6585743343804549820L;
	private FacesErrorUtil errorUtil = null;
	private FormulaReturn formulaReturn;
	private List<SelectItem> visibilityOptions;	
	private boolean variableSelected;
	private Formula currentFormula;

	/**
	 * Default constructor.
	 */
	public FormulaBuilderVariableDeclarationCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.bw.formulabuilder.FormulaBuilderVariableDeclarationCustom");
	}
	/**
	 * @return the variableSelected
	 */
	public boolean isVariableSelected() {
		if (variable != null && !variable.equals("")) 
			variableSelected = true;
		else 
			variableSelected = false;
		
		return variableSelected;
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		if (!isInitialized()) {
			FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
			// Restore the View's state from the cache, if exists in the Cache.
			if (formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()) != null) {
				FormulaState formulaState =  formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
				formulaReturn = formulaState.getFormulaReturn();
				if (formulaState.getSelectedVariable() != null && formulaState.getSelectedVariableRowIndex() == null) 
					formulaVariableData = formulaState.getSelectedVariable();
				try {
					// Set the copy of the cached Formula, so that the cached Formula
					// won't be changed unless the Save button is clicked.
					currentFormula = (Formula)formulaState.getFormula().clone();
				} catch (CloneNotSupportedException e) {
					e.printStackTrace();
				}
			}
			initialize();
		}
	}

	/**
	 * Initialize the page fields
	 */	
	private void initialize() {
		setVisibility("v_all"); 
		setVariable("");
		visibilityOptions = new ArrayList<SelectItem>();
		if (formulaReturn != null && formulaReturn.getVisibilityType() != null) {
			for (Visibility visibilty : formulaReturn.getVisibilityType()) {
				// create a JSF select item for each value
				visibilityOptions.add(new SelectItem(visibilty.getCode(), visibilty.getDisplay()));
			}
		}		
	}

	/**
	 * Depends on Visibility Drop down selection
	 * Build list of choices for variable.
	 * @return the list of choices.
	 */	
	public List<SelectItem> getVariableOptions() {

		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("", ""));
		
		for (FormulaVariableData data : currentFormula.getVariable().getVariable_data()) 
			if (getVisibility().equals("v_all")) {
				selectItemsList.add(new SelectItem(data.getId(), data.getId()));
			} else if (getVisibility().equals("v_un") && data.getResolved().equals(FormulaBuilderGeneralCustomBackingBean.UNRESOLVED)) {
				selectItemsList.add(new SelectItem(data.getId(), data.getId()));
			} else if (getVisibility().equals("v_def") && !data.getResolved().equals(FormulaBuilderGeneralCustomBackingBean.UNRESOLVED)) {
				selectItemsList.add(new SelectItem(data.getId(), data.getId()));
			}
				
		return selectItemsList;
	}

	/**
	 * Build list of choices for visibility.
	 * @return the list of choices.
	 */	
	public List<SelectItem> getVisibilityOptions() {
		return visibilityOptions;	
	}

	/**
	 * Build list of choices for type.
	 * @return the list of choices.
	 */	
	public List<SelectItem> getFormulaVariableDataTypeOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("",""));
		if (formulaReturn != null && formulaReturn.getType() != null && isVariableSelected()) {
			for (Type type : formulaReturn.getType()) {
				// create a JSF select item for each value
				if (type.getCode() != null)
					selectItemsList.add(new SelectItem(type.getCode(), type.getDisplay()));
			}
		}
		return selectItemsList;	
	}	

	/**
	 * Build list of choices for genericType.
	 * @return the list of choices.
	 */	
	public List<SelectItem> getFormulaVariableDataGenericTypeOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("", ""));
		if (formulaReturn.getGenericTypes() != null && isVariableSelected())
			for (GenericType genericType: formulaReturn.getGenericTypes()) {
				// create a JSF select item for each value
				if (genericType.getCode() != null)
					selectItemsList.add(new SelectItem(genericType.getCode(), genericType.getDisplay()));
			}
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for authorizedValues.
	 * @return the list of choices.
	 */	
	public List<SelectItem> getAuthorizedValuesOptions() {
		List<SelectItem> authorizedValuesList = new ArrayList<SelectItem>();
		if (formulaVariableData != null && formulaVariableData.getDefaultValues() != null 
				&& formulaVariableData.getDefaultValues().getAuthorizedValues() != null && isVariableSelected())
			for (int i = 0; i < formulaVariableData.getDefaultValues().getAuthorizedValues().length; i++) {
				// create a JSF select item for each value
				authorizedValuesList.add(new SelectItem(formulaVariableData.getDefaultValues().getAuthorizedValues()[i], 
						formulaVariableData.getDefaultValues().getAuthorizedValues()[i]));
			}
		return authorizedValuesList;
	}		
	
	/**
	 * Build list of choices for flowType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFormulaVariableDataFlow_typeOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("",""));
		if (formulaReturn.getFlowtype() != null)
		if (formulaReturn != null && formulaReturn.getFlowtype() != null && isVariableSelected()) {
			for (FlowType flowtype : formulaReturn.getFlowtype()) {
				// create a JSF select item for each value
				if (flowtype.getCode() != null)
					selectItemsList.add(new SelectItem(flowtype.getCode(), flowtype.getDisplay()));
			}
		}
		return selectItemsList;	
	}	

	/**
	 * Build list of choices for enumerator.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEnumeratorOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		if (formulaVariableData!=null && isVariableSelected()) {
		// create a JSF select item for each value
			selectItemsList.add(new SelectItem("C", "Code"));
			selectItemsList.add(new SelectItem("D", "Display"));
		}
		return selectItemsList;
	}

	/**
	 * Build list of choices for separator radio.
	 * 
	 * @return the list of choices.
	 */
	@Override
	public List<SelectItem> getSeparatorRadioOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		if (formulaVariableData != null && isVariableSelected()) {
			selectItemsList.add(new SelectItem("S", "Seperator"));
			selectItemsList.add(new SelectItem("N", "Number Of Columns"));
		}
		return selectItemsList;
	}

	/**
	 * Respond to a click on the <em>Save</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws CloneNotSupportedException 
	 */
	public String processSave() throws CloneNotSupportedException {
		if(validateOnSave()) {
			FormulaState formulaState = ((BWSessionData) getSessionData()).getFormulaSessionData().getFormulaState(((BWSessionData) getSessionData()).getFormulaSessionData().getCurrentFormulaId());
			FormulaVariable formulaVariable = formulaState.getFormula().getVariable();
			populateVariableData();
			for (FormulaVariableData varData : formulaVariable.getVariable_data()) {
				if (formulaVariableData.getId() != null && formulaVariableData.getId().equals(varData.getId())) {
					if (formulaVariableData.getFormula() != null)
						varData.setFormula((Formula)formulaVariableData.getFormula().clone());
					varData.setLabel(getVarLabel());
					varData.setType(formulaVariableData.getType());
					varData.setGenericType(formulaVariableData.getGenericType());
					varData.setOutputFormat(formulaVariableData.getOutputFormat());
					varData.setFlow_type(formulaVariableData.getFlow_type());	
					varData.setDefaultValues(formulaVariableData.getDefaultValues());
					varData.setResolved(formulaVariableData.getResolved());
					break;
				}
			}
			// Update the cloned current formula to save the updated variable information.
			for (int i = 0; i < currentFormula.getVariable().getVariable_data().length; i++) {
				if (currentFormula.getVariable().getVariable_data()[i].getId().equals(formulaVariableData.getId())) {
					currentFormula.getVariable().getVariable_data()[i] = (FormulaVariableData)formulaVariableData.clone();
					break;
				}
			}
			formulaState.getFormula().setVariable(formulaVariable);
			// Set change indicator to true to indicate that the Main Formula data
			// is changed to enable the submit button.
			formulaState.getFormulaReturn().setChangeIndicator(true);
			// Set state change to true to indicate that the current Formula data is
			// changed to enable the save button of the sub Formula.
			formulaState.setStateChange(true);
			setFieldChangeInd(false);
		}
		return null;
	}	

	private void populateVariableData() {
		if (formulaVariableData.getDefaultValues() == null) 
			formulaVariableData.setDefaultValues((DefaultValues) getBean("defaultValues"));
		formulaVariableData.getDefaultValues().setDefaultValue(dflt_values);
		//formulaVariableData.getDefaultValues().setAuthorizedValues(getAuthorizedValues());
		formulaVariableData.getDefaultValues().setMax(maxValue != null ? String.valueOf(maxValue) : null);
		formulaVariableData.getDefaultValues().setMin(minValue != null ? String.valueOf(minValue) : null);
		
		if (formulaVariableData.getOutputFormat() == null)
			formulaVariableData.setOutputFormat(new OutputFormat());
		if (getSeparatorRadio() != null && getSeparatorRadio().trim().equals("S")) {
			 formulaVariableData.getOutputFormat().setSeparator(columnNumbers);
		} else if (getSeparatorRadio() != null && getSeparatorRadio().trim().equals("N")) {
			formulaVariableData.getOutputFormat().setNumberOfColumns(columnNumbers);
		}
		
		if (formulaVariableData.getDomain_type().equals("tech")) { // Selected Domain is Services.
			formulaVariableData.setItem_type("mthd");
			formulaVariableData.setEval_meth("eval_mthd_single");
		} else if (formulaVariableData.getDomain_type().equals("user")) { // Selected Domain is Fields.
			formulaVariableData.setItem_type("field");
			formulaVariableData.setEval_meth("eval_field_single");
		}
		
		if (formulaVariableData.getDefaultValues().getDefaultValue() != null 
				&& formulaVariableData.getEval_meth() != null 
				&& (formulaVariableData.getEval_meth().equals("eval_field_single") || formulaVariableData.getEval_meth().equals("eval_meth_single"))
				&& 	(formulaVariableData.getDomain() == null || formulaVariableData.getDomain().equals(""))) {
			formulaVariableData.setResolved(FormulaBuilderGeneralCustomBackingBean.PARTIALLYRESOLVED);
		}
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		resetVariableData();
		FacesUtils.resetManagedBean("FormulaBuilderVariableDeclarationBackingBean");
		return "VARIABLEDECLARATION";
	}
	
	/**
	 * Value Change Event for the visibility changed by user.
	 */
	public void onVisibilityChange(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		setVariable("");
		setDescription("");
		setVarLabel("");
		setSeparatorRadio(null);
		setDflt_values("");
		setColumnNumbers(null);
		setFieldChangeInd(false);
		setInitialized(true);
		FacesContext
		.getCurrentInstance()
		.getApplication()
		.getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null,
				"VARIABLEDECLARATION");
		FacesContext.getCurrentInstance().renderResponse();
	}	
	
	/**
	 * Value Change Event for the variable changed by user.
	 */
	public void onVariableChange(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			setData(event.getNewValue().toString());
		} else {
			resetVariableData();
		}
		setFieldChangeInd(false);
		setInitialized(true);
		FacesContext
		.getCurrentInstance()
		.getApplication()
		.getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null,
				"VARIABLEDECLARATION");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Sets data.
	 * @throws CloneNotSupportedException 
	 */
	private void setData(String variable) {
		FormulaVariable formulaVariable = null;
		try {
			formulaVariable = (FormulaVariable)currentFormula.getVariable().clone();
		} catch (CloneNotSupportedException e) {
			e.printStackTrace();
		}
		for (FormulaVariableData varData : formulaVariable.getVariable_data()) {
			if (variable != null && varData.getId().equals(variable)) {
				formulaVariableData = varData;
				setDescription(formulaVariableData.getDescription());
				setVarLabel(formulaVariableData.getLabel());
				if (formulaVariableData.getOutputFormat() != null) {
					if (formulaVariableData.getOutputFormat().getSeparator() != null && !formulaVariableData.getOutputFormat().getSeparator().trim().equals("")) {
						columnNumbers = formulaVariableData.getOutputFormat().getSeparator();
						setSeparatorRadio("S");
					} else if (formulaVariableData.getOutputFormat().getNumberOfColumns() != null && !formulaVariableData.getOutputFormat().getNumberOfColumns().trim().equals("")) {
						columnNumbers = formulaVariableData.getOutputFormat().getNumberOfColumns();
						setSeparatorRadio("N");
					}  else {
						setSeparatorRadio(null);
						setColumnNumbers(null);
					}
				}
				if (formulaVariableData.getDefaultValues() != null) {
					setMinValue(formulaVariableData.getDefaultValues().getMin());
					setMaxValue(formulaVariableData.getDefaultValues().getMax());
					dflt_values = formulaVariableData.getDefaultValues().getDefaultValue();
				} else {
					setMinValue(null);
					setMaxValue(null);
					dflt_values = null;
				}
				break;
			}
		}
	}

	/**
	 * Resets the variable_data
	 */
	private void resetVariableData() {
		setDescription("");
		setVarLabel("");
		setVariable("");
		getSeparatorRadioOptions().clear();
		setColumnNumbers(null);
		setMinValue(null);
		setMaxValue(null);
		dflt_values = null;
	}
	
	/**
	 * Value Change Event for the radio button clicked by user.
	 */
	public void onListOfOutputChange(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		setColumnNumbers(null);
		setFieldChangeInd(true);
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, "VARIABLEDECLARATION");
	}
	
	/**
	 * Validates form input data.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnSave() {

		if(getSeparatorRadio() != null && getSeparatorRadio().equals("N")) {
			if(!columnNumbers.matches("[0-9]+"))
			 FacesUtils.addErrorMessage(errorUtil.getMessage("no_digit"));
		}
		
		if(FacesUtils.hasErrorMessages()) {
			return false;
		}
		return true;
	} 
}
