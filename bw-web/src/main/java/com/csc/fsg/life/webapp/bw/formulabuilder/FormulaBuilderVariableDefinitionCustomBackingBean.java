package com.csc.fsg.life.webapp.bw.formulabuilder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.bw.formulabuilder.bo.AccessType;
import com.csc.fsg.life.bw.formulabuilder.bo.AggregationConstraints;
import com.csc.fsg.life.bw.formulabuilder.bo.Calendar;
import com.csc.fsg.life.bw.formulabuilder.bo.CodeListParameters;
import com.csc.fsg.life.bw.formulabuilder.bo.Commission;
import com.csc.fsg.life.bw.formulabuilder.bo.Context;
import com.csc.fsg.life.bw.formulabuilder.bo.Day;
import com.csc.fsg.life.bw.formulabuilder.bo.DirectionType;
import com.csc.fsg.life.bw.formulabuilder.bo.DomainList;
import com.csc.fsg.life.bw.formulabuilder.bo.DurationList;
import com.csc.fsg.life.bw.formulabuilder.bo.FirstLast;
import com.csc.fsg.life.bw.formulabuilder.bo.Formula;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaReturn;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariable;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariableData;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariableVariable_dataCode;
import com.csc.fsg.life.bw.formulabuilder.bo.Frequency;
import com.csc.fsg.life.bw.formulabuilder.bo.Operator;
import com.csc.fsg.life.bw.formulabuilder.bo.ParameterChoice;
import com.csc.fsg.life.bw.formulabuilder.bo.PremiumTypes;
import com.csc.fsg.life.bw.formulabuilder.bo.ReturnDomain;
import com.csc.fsg.life.bw.formulabuilder.bo.ReturnDomainItemsField;
import com.csc.fsg.life.bw.formulabuilder.bo.ReturnDomainItemsMethod;
import com.csc.fsg.life.bw.formulabuilder.bo.ReturnVariable;
import com.csc.fsg.life.bw.formulabuilder.bo.Role;
import com.csc.fsg.life.bw.formulabuilder.bo.Status;
import com.csc.fsg.life.bw.formulabuilder.bo.Type;
import com.csc.fsg.life.bw.formulabuilder.bo.Unit;
import com.csc.fsg.life.bw.formulabuilder.bo.Visibility;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaBuilderSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaState;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: PPLUSDEV-4400 */

public class FormulaBuilderVariableDefinitionCustomBackingBean extends
		FormulaBuilderVariableDefinitionBackingBean {
	
	private FormulaReturn formulaReturn;
	private Formula currentFormula;
	private List<SelectItem> visibilityOptions;
	private List<SelectItem> durationBasisOptions = new ArrayList<SelectItem>();
	private List<SelectItem> durationUnitOptions = new ArrayList<SelectItem>();
	private List<SelectItem> formulaVariableDataUnitOptions = new ArrayList<SelectItem>();
	private List<SelectItem> formulaVariableDataFrequencyOptions = new ArrayList<SelectItem>();
	private List<SelectItem> formulaVariableDataDirectionOptions= new ArrayList<SelectItem>();
	private List<SelectItem> formulaVariableDataPeriodOptions= new ArrayList<SelectItem>();
	private List<SelectItem> formulaVariableDataPeriodTypeOptions= new ArrayList<SelectItem>();
	private List<SelectItem> formulaVariableDataDayTypeOptions= new ArrayList<SelectItem>();
	private List<SelectItem> formulaVariableDataCommissionOptions= new ArrayList<SelectItem>();
	private List<SelectItem> formulaVariableDataPremiumOptions= new ArrayList<SelectItem>();
	private List<SelectItem> formulaVariableDataStatusOptions= new ArrayList<SelectItem>();
	private List<SelectItem> formulaVariableDataRoleOptions= new ArrayList<SelectItem>();
	
	// List to hold the ReturnDomainItemsMethod
	private List<ReturnDomainItemsMethod> domainItemMethods = new ArrayList<ReturnDomainItemsMethod>();
	// List to hold the ReturnDomainItemsField
	private List<ReturnDomainItemsField> domainItemFields = new ArrayList<ReturnDomainItemsField>();
	
	private boolean variableSelected;
	private boolean  entriesDisabled;
	private boolean parameterDisabled;
	
	// domain/ Item parameters disabling conditions
	private boolean durationBasisDisabled = true;
	private boolean unitDisabled = true;
	private boolean frequencyDisabled = true;
	private boolean directionDisabled = true;
	private boolean periodDisabled = true;
	private boolean periodTypeDisabled = true;
	private boolean dayTypeDisabled = true;
	private boolean fixedDayDisabled = true;
	private boolean adjustmentPeriodDisabled = true;
	private boolean commissionDisabled = true;
	private boolean premiumDisabled = true;
	private boolean statusDisabled = true;
	private boolean roleDisabled = true;
	private boolean domainTypeDisabled;
	private boolean domainDisabled;
	private boolean contextDisabled;
	private boolean operatorDisabled;
	private boolean itemTypeDisabled;
	private boolean domainItemDisabled;	
	
	/**
	 * @return the durationBasisDisabled
	 */
	public boolean isDurationBasisDisabled() {
		return durationBasisDisabled;
	}

	/**
	 * @param durationBasisDisabled the durationBasisDisabled to set
	 */
	public void setDurationBasisDisabled(boolean durationBasisDisabled) {
		this.durationBasisDisabled = durationBasisDisabled;
	}

	/**
	 * @return the unitDisabled
	 */
	public boolean isUnitDisabled() {
		return unitDisabled;
	}

	/**
	 * @return the frequencyDisabled
	 */
	public boolean isFrequencyDisabled() {
		return frequencyDisabled;
	}

	/**
	 * @return the directionDisabled
	 */
	public boolean isDirectionDisabled() {
		return directionDisabled;
	}

	/**
	 * @return the periodDisabled
	 */
	public boolean isPeriodDisabled() {
		return periodDisabled;
	}

	/**
	 * @return the periodTypeDisabled
	 */
	public boolean isPeriodTypeDisabled() {
		return periodTypeDisabled;
	}

	/**
	 * @return the dayTypeDisabled
	 */
	public boolean isDayTypeDisabled() {
		return dayTypeDisabled;
	}

	/**
	 * @return the fixedDayDisabled
	 */
	public boolean isFixedDayDisabled() {
		return fixedDayDisabled;
	}

	/**
	 * @return the adjustmentPeriodDisabled
	 */
	public boolean isAdjustmentPeriodDisabled() {
		return adjustmentPeriodDisabled;
	}

	/**
	 * @return the commissionDisabled
	 */
	public boolean isCommissionDisabled() {
		return commissionDisabled;
	}

	/**
	 * @return the premiumDisabled
	 */
	public boolean isPremiumDisabled() {
		return premiumDisabled;
	}

	/**
	 * @return the statusDisabled
	 */
	public boolean isStatusDisabled() {
		return statusDisabled;
	}

	/**
	 * @return the roleDisabled
	 */
	public boolean isRoleDisabled() {
		return roleDisabled;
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
	 * @param variableSelected the variableSelected to set
	 */
	public void setVariableSelected(boolean variableSelected) {
		this.variableSelected = variableSelected;
	}

	/**
	 * @return the entriesDisabled
	 */
	public boolean isEntriesDisabled() {
		return entriesDisabled;
	}

	/**
	 * @param entriesDisabled the entriesDisabled to set
	 */
	public void setEntriesDisabled(boolean entriesDisabled) {
		this.entriesDisabled = entriesDisabled;
	}

	/**
	 * @return the parameterDisabled
	 */
	public boolean isParameterDisabled() {
		return parameterDisabled;
	}

	/**
	 * @param parameterDisabled the parameterDisabled to set
	 */
	public void setParameterDisabled(boolean parameterDisabled) {
		this.parameterDisabled = parameterDisabled;
	}

	/**
	 * @return the domainTypeDisabled
	 */
	public boolean isDomainTypeDisabled() {
		return domainTypeDisabled;
	}

	/**
	 * @param domainTypeDisabled the domainTypeDisabled to set
	 */
	public void setDomainTypeDisabled(boolean domainTypeDisabled) {
		this.domainTypeDisabled = domainTypeDisabled;
	}

	/**
	 * @return the domainDisabled
	 */
	public boolean isDomainDisabled() {
		return domainDisabled;
	}

	/**
	 * @param domainDisabled the domainDisabled to set
	 */
	public void setDomainDisabled(boolean domainDisabled) {
		this.domainDisabled = domainDisabled;
	}

	/**
	 * @return the contextDisabled
	 */
	public boolean isContextDisabled() {
		return contextDisabled;
	}

	/**
	 * @param contextDisabled the contextDisabled to set
	 */
	public void setContextDisabled(boolean contextDisabled) {
		this.contextDisabled = contextDisabled;
	}

	/**
	 * @return the operatorDisabled
	 */
	public boolean isOperatorDisabled() {
		return operatorDisabled;
	}

	/**
	 * @param operatorDisabled the operatorDisabled to set
	 */
	public void setOperatorDisabled(boolean operatorDisabled) {
		this.operatorDisabled = operatorDisabled;
	}

	/**
	 * @return the itemTypeDisabled
	 */
	public boolean isItemTypeDisabled() {
		return itemTypeDisabled;
	}

	/**
	 * @param itemTypeDisabled the itemTypeDisabled to set
	 */
	public void setItemTypeDisabled(boolean itemTypeDisabled) {
		this.itemTypeDisabled = itemTypeDisabled;
	}

	/**
	 * @return the domainItemDisabled
	 */
	public boolean isDomainItemDisabled() {
		return domainItemDisabled;
	}

	/**
	 * @param domainItemDisabled the domainItemDisabled to set
	 */
	public void setDomainItemDisabled(boolean domainItemDisabled) {
		this.domainItemDisabled = domainItemDisabled;
	}
	
	/**
	 * Build list of choices for durationBasis.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDurationBasisOptions() {
		return durationBasisOptions;
	}

	/**
	 * @return the durationUnitOptions
	 */
	public List<SelectItem> getDurationUnitOptions() {
		return durationUnitOptions;
	}

	/**
	 * @param formulaVariableDataUnitOptions the formulaVariableDataUnitOptions to set
	 */
	public void setFormulaVariableDataUnitOptions(
			List<SelectItem> formulaVariableDataUnitOptions) {
		this.formulaVariableDataUnitOptions = formulaVariableDataUnitOptions;
	}

	/**
	 * @param formulaVariableDataDirectionOptions the formulaVariableDataDirectionOptions to set
	 */
	public void setFormulaVariableDataDirectionOptions(
			List<SelectItem> formulaVariableDataDirectionOptions) {
		this.formulaVariableDataDirectionOptions = formulaVariableDataDirectionOptions;
	}

	/**
	 * @param formulaVariableDataPeriodOptions the formulaVariableDataPeriodOptions to set
	 */
	public void setFormulaVariableDataPeriodOptions(
			List<SelectItem> formulaVariableDataPeriodOptions) {
		this.formulaVariableDataPeriodOptions = formulaVariableDataPeriodOptions;
	}

	/**
	 * @param formulaVariableDataPeriodTypeOptions the formulaVariableDataPeriodTypeOptions to set
	 */
	public void setFormulaVariableDataPeriodTypeOptions(
			List<SelectItem> formulaVariableDataPeriodTypeOptions) {
		this.formulaVariableDataPeriodTypeOptions = formulaVariableDataPeriodTypeOptions;
	}

	/**
	 * @param formulaVariableDataDayTypeOptions the formulaVariableDataDayTypeOptions to set
	 */
	public void setFormulaVariableDataDayTypeOptions(
			List<SelectItem> formulaVariableDataDayTypeOptions) {
		this.formulaVariableDataDayTypeOptions = formulaVariableDataDayTypeOptions;
	}

	/**
	 * @param formulaVariableDataCommissionOptions the formulaVariableDataCommissionOptions to set
	 */
	public void setFormulaVariableDataCommissionOptions(
			List<SelectItem> formulaVariableDataCommissionOptions) {
		this.formulaVariableDataCommissionOptions = formulaVariableDataCommissionOptions;
	}

	/**
	 * @param formulaVariableDataPremiumOptions the formulaVariableDataPremiumOptions to set
	 */
	public void setFormulaVariableDataPremiumOptions(
			List<SelectItem> formulaVariableDataPremiumOptions) {
		this.formulaVariableDataPremiumOptions = formulaVariableDataPremiumOptions;
	}

	/**
	 * @param formulaVariableDataStatusOptions the formulaVariableDataStatusOptions to set
	 */
	public void setFormulaVariableDataStatusOptions(
			List<SelectItem> formulaVariableDataStatusOptions) {
		this.formulaVariableDataStatusOptions = formulaVariableDataStatusOptions;
	}

	/**
	 * @param formulaVariableDataRoleOptions the formulaVariableDataRoleOptions to set
	 */
	public void setFormulaVariableDataRoleOptions(
			List<SelectItem> formulaVariableDataRoleOptions) {
		this.formulaVariableDataRoleOptions = formulaVariableDataRoleOptions;
	}
	
	/**
	 * @param formulaVariableDataFrequencyOptions the formulaVariableDataFrequencyOptions to set
	 */
	public void setFormulaVariableDataFrequencyOptions(
			List<SelectItem> formulaVariableDataFrequencyOptions) {
		this.formulaVariableDataFrequencyOptions = formulaVariableDataFrequencyOptions;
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
		if(! isInitialized()) {
			FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
			// Get the View's state from the cache.
			if(formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()) != null) {
				FormulaState formulaState =  formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
				formulaReturn = formulaState.getFormulaReturn();
				try {
					// Set the copy of the cached Formula, so that the cached Formula
					// won't be changed unless the Save button is clicked.
					currentFormula = (Formula)formulaState.getFormula().clone();
				} catch (CloneNotSupportedException e) {
					e.printStackTrace();
				}
				if (formulaState.getSelectedVariable() != null && formulaState.getSelectedVariableRowIndex() == null) {
					formulaVariableData = formulaState.getSelectedVariable();
					itemType = formulaState.getItemType();
					if(formulaSessData.getEventTriggered() == FormulaBuilderSessionData.SAVE_OR_CLOSE_ENTRIES_FORMULA) {
						// Reset after restoring the state.
						formulaState.setSelectedVariable(null);
						setFieldChangeInd(true);
					} 
				}
			} 
			initializeView();
		} 
	}
	
	/**
	 * Initialize the page fields
	 */
	private void initializeView() {
		if (formulaVariableData == null) {
			formulaVariableData = (FormulaVariableData) getBean("formulaVariableData");
			formulaVariableData.setDomainList((DomainList) getBean("domainList"));
			//setVisibility("v_all");
			setEntriesDisabled(true);
			setParameterDisabled(true);
			setDurationBasisDisabled(true);
			fixedDayDisabled = true;
			adjustmentPeriodDisabled = true;
		} else
			populatePageElements();
		
		setVisibility("v_all"); 
		visibilityOptions = new ArrayList<SelectItem>();
		if (formulaReturn != null && formulaReturn.getVisibilityType() != null) {
			for (Visibility visibilty : formulaReturn.getVisibilityType()) {
				// create a JSF select item for each value
				visibilityOptions.add(new SelectItem(visibilty.getCode(), visibilty.getDisplay()));
			}
		}
	
	}
	
	/**
	 * Populate all the page elements corresponding to a selected Formula
	 * variable.
	 */
	private void populatePageElements() {
		setVariable(formulaVariableData.getId());
		setDomain(formulaVariableData.getDomainList().getClassname());
		itemType = new ArrayList<String>();
		for (Type type : formulaReturn.getType())
			itemType.add(type.getCode());
		if (formulaVariableData.getCode2() != null) {
			//set Item Drop down
			if(formulaVariableData.getDomain_type() != null && formulaVariableData.getDomain_type().equals("tech"))
				setDomainItem(getFormulaVariableData().getCode2().getMeth_name());
			else if(formulaVariableData.getDomain_type() != null && formulaVariableData.getDomain_type().equals("user")
					&& formulaVariableData.getCode2().getCodeline() != null)
				setDomainItem(formulaVariableData.getCode2().getCodeline()[0]);				
		}
		//Check for the domains to enable and disable Entries and Parameter buttons
		checkForDomain(domainItem);
		if (!parameterDisabled) {
			getDomainItemOptions();
			processArguments();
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
	public List<SelectItem> getVisibilityOptions()
	{
		return visibilityOptions;	
	}

	/**
	 * Build list of choices for formulaVariableDataDomain_Type.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getFormulaVariableDataDomain_typeOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("",""));
		if(formulaReturn != null  && formulaReturn.getAccessType() != null 
				&& isVariableSelected() && formulaVariableData != null
				&& enableVariableDefinition(formulaVariableData)) {
			for(AccessType accessType : formulaReturn.getAccessType()) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(accessType.getCode(), accessType.getDisplay()));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for formulaVariableDataDomain.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDomainOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("", ""));
		if(formulaVariableData != null && formulaVariableData.getDomain_type() != null && formulaReturn != null && formulaReturn.getReturnDomain() != null  && isVariableSelected()){
				// create a JSF select item for each value
					for(ReturnDomain domain : formulaReturn.getReturnDomain()) {
						// to populate Access fields drop down
						if(formulaVariableData.getDomain_type().equals("user") && domain.getItems() != null && domain.getItems().getField() != null) 
							selectItemsList.add(new SelectItem(domain.get_class(),domain.getDisplay()));
						// to populate Access Services drop down
						else if(formulaVariableData.getDomain_type().equals("tech") && domain.getItems() != null && domain.getItems().getMethod() != null)
							selectItemsList.add(new SelectItem(domain.get_class(),domain.getDisplay()));
					}
		}
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for formulaVariableDataContext.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getFormulaVariableDataContextOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("", ""));
		if(formulaReturn != null && formulaReturn.getContexts() != null  && isVariableSelected() && formulaVariableData != null
				&& enableVariableDefinition(formulaVariableData)) {
			for(Context context: formulaReturn.getContexts()) {
				// create a JSF select domainItem for each value
				selectItemsList.add(new SelectItem(context.getCode(), context.getDisplay()));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for formulaVariableDataOperator.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getFormulaVariableDataOpeOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("", ""));
		if(formulaReturn != null && formulaReturn.getOperators() != null  && isVariableSelected() && formulaVariableData != null 
			&& enableVariableDefinition(formulaVariableData)) {
			for(Operator operator : formulaReturn.getOperators()) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(operator.getCode(), operator.getDisplay()));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for itemType.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem>  getItemTypeOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		if(formulaReturn != null && formulaReturn.getType() != null && formulaVariableData != null 
				&& formulaVariableData.getFlow_type() != null && isVariableSelected() && !formulaVariableData.getFlow_type().equals("internal")) {
			for (Type type : formulaReturn.getType()) {
				// create a JSF select item for each value
				selectItemsList.add(new SelectItem(type.getCode(), type.getDisplay()));
			}
		} 
		return selectItemsList;	
	}
	
	/**
	 * Build list of choices for domainItem.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getDomainItemOptions() {
		domainItemMethods.clear();
		domainItemFields.clear();
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("", ""));
		if(isVariableSelected() && formulaVariableData != null && formulaVariableData.getDomain_type() != null && getDomain() != null
				&& formulaReturn != null && formulaReturn.getReturnDomain() != null) {
			
			for(ReturnDomain returnDomain : formulaReturn.getReturnDomain()) {
				if (returnDomain.get_class().equals(getDomain()) && returnDomain.getItems() != null) {
					//populate Access Field Domain Items
					if (returnDomain.getItems().getField() != null)
						for (ReturnDomainItemsField field : returnDomain.getItems().getField()) {
							for (String type : itemType) {
								if (type.equals(field.getData())) {
									selectItemsList.add(new SelectItem(field.getName(), field.getDisplay()));
									domainItemFields.add(field);
									}
								}
							}
					//populate Access Services Domain Items
					if (returnDomain.getItems().getMethod() != null)
						for (ReturnDomainItemsMethod method : returnDomain.getItems().getMethod()) {
							selectItemsList.add(new SelectItem(method.getName(), method.getDisplay()));
							//if (method.getParameterChoice() != null)
							domainItemMethods.add(method);
					}
				}
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for unit.
	 * @return the list of choices.
	 */
	public List<SelectItem> getUnitOptions() {
		return formulaVariableDataUnitOptions;
	}
	
	/**
	 * Build list of choices for frequency.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFrequencyOptions() {
		return formulaVariableDataFrequencyOptions;
	}
	
	/**
	 * Build list of choices for direction.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDirectionOptions() {
		return formulaVariableDataDirectionOptions;
	}
	
	/**
	 * Build list of choices for period.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPeriodOptions() {
		return formulaVariableDataPeriodOptions;
	}

	/**
	 * Build list of choices for periodType.
	 * 
	 * @return the list of choices.
	 */	
	public List<SelectItem> getPeriodTypeOptions() {
		return formulaVariableDataPeriodTypeOptions;	
	}

	/**
	 * Build list of choices for formulaVariableDataDayType.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getDayTypeOptions() {
		return formulaVariableDataDayTypeOptions;
	}

	/**
	 * Build list of choices for formulaVariableDataCommission.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCommissionOptions() {
		return formulaVariableDataCommissionOptions;
	}
	
	/**
	 * Build list of choices for formulaVariableDataPremium.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPremiumOptions() {
		return formulaVariableDataPremiumOptions;
	}
	
	/**
	 * Build list of choices for formulaVariableDataStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatusOptions() {
		return formulaVariableDataStatusOptions;
	}
	
	/**
	 * Build list of choices for formulaVariableDataRole.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRolesOptions() {
		return formulaVariableDataRoleOptions;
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
		setEntriesDisabled(true);
		setParameterDisabled(true);
		clearDomainItemParameters();
		setInitialized(true);
		setFieldChangeInd(false);
		noChangeInd = "Y";
		setVariable("");
		setDescription("");
		FacesContext
		.getCurrentInstance()
		.getApplication()
		.getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null,
				null);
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
		setParameterDisabled(true);
		setEntriesDisabled(true);
		clearDomainItemParameters();
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			setData(event.getNewValue().toString());
		} else {
			resetVariableData();
		}		
		setFieldChangeInd(false);
		noChangeInd = "Y";
		setInitialized(true);
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, null);
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Sets data.
	 */
	private void setData(String variable) {
		FormulaVariable formulaVariable = null;
		try {
			formulaVariable = (FormulaVariable)currentFormula.getVariable().clone();
		} catch (CloneNotSupportedException e) {
			e.printStackTrace();
		}
		boolean isSetData = false;
		for (FormulaVariableData varData : formulaVariable.getVariable_data()) {
			if (varData.getId().equals(variable) && enableVariableDefinition(varData)) {
					disableVariableInformation(false);
					formulaVariableData = varData;
					setDescription(formulaVariableData.getDescription());					
					if (formulaVariableData.getDomainList() != null && formulaVariableData.getDomainList().getClassname() != null)
						setDomain(formulaVariableData.getDomainList().getClassname());
					else
						setDomain("");					
				initializeInnerObjects();	
				setDurationBasis(formulaVariableData.getCode2().getParameters().getDuratn_basis());
				if (formulaVariableData.getCode2() != null && formulaVariableData.getDomain_type() != null) {
					if (formulaVariableData.getDomain_type().equals("tech"))
						setDomainItem(formulaVariableData.getCode2().getMeth_name());
					else if (formulaVariableData.getDomain_type().equals("user") && formulaVariableData.getCode2().getCodeline() != null) 
						setDomainItem(formulaVariableData.getCode2().getCodeline()[0]);
		 			checkForDomain(domainItem);
				} else 
					setDomainItem("");
				
				if (itemType == null)
					itemType = new ArrayList<String>();
				else
					itemType.clear();
				itemType.add(varData.getType());
				
				isSetData = true;
				break;
			} 
		}
		if (!isSetData) {
			formulaVariableData = null;
			resetVariableData();
			getItemTypeOptions();
			getItemTypeOptions().clear();
			getFormulaVariableDataDomain_typeOptions().clear();
			getDomainOptions().clear();
			getFormulaVariableDataContextOptions().clear();
			getFormulaVariableDataOpeOptions().clear();
			getDomainItemOptions().clear();
			disableVariableInformation(true);
			disableAllDomainItemParameters();
			if (itemType != null)
				itemType.clear();
		} 
	}
	
	private boolean enableVariableDefinition(FormulaVariableData varData) {
		if (varData.getFlow_type().equals("internal") 
		|| varData.getItem_type().equals("table")
		|| varData.getItem_type().equals("frmla")
		||(varData.getFlow_type().equals("output") && !varData.getResolved().equalsIgnoreCase(FormulaBuilderGeneralCustomBackingBean.UNRESOLVED)
				&& !(varData.getItem_type().equals("mthd") || 
						(varData.getEval_meth() != null && varData.getEval_meth().equals("eval_field_single")))))
			return false;
		return true;
	}

	/**
	 * Disables VariableInformation section
	 */
	private void disableVariableInformation(boolean value) {
		domainTypeDisabled = value;
		domainDisabled = value;
		contextDisabled = value;
		operatorDisabled = value;
		itemTypeDisabled = value;
		domainItemDisabled= value;		
	}

	/**
	 * Set the Role, Status and Premium types values in formulaVariableData
	 */
	private void initializeInnerObjects() {
		FormulaVariableVariable_dataCode code = formulaVariableData.getCode2();
		CodeListParameters parameters;
		
		if (code == null) {
			parameters = (CodeListParameters) getBean("codeListParameters");
			code = (FormulaVariableVariable_dataCode) getBean("formulaVariableVariable_dataCode");
			parameters.setAggregationConstraints((AggregationConstraints) getBean("aggregationConstraints"));
			code.setParameters(parameters);
		}
		if (code.getParameters() == null ){
			parameters = (CodeListParameters) getBean("codeListParameters");
			parameters.setAggregationConstraints((AggregationConstraints) getBean("aggregationConstraints"));
			code.setParameters(parameters);
		}
		if (code.getParameters().getAggregationConstraints() == null) {
			code.getParameters().setAggregationConstraints((AggregationConstraints) getBean("aggregationConstraints"));
		}
		if (formulaVariableData.getDomainList() == null)
			formulaVariableData.setDomainList((DomainList) getBean("domainList"));
		formulaVariableData.setCode2(code);
	}

	/**
	 * Resets the variable_data
	 */
	private void resetVariableData() {
		setDomain("");
		setDescription("");
		setDurationBasis(null);
		setDomainItem("");
		setUnit("");
		setFrequency("");
		setDirection("");
		setPeriodType("");
		setDayType("");
		setFixedDay("");
		setAdjustmentPeriod("");
	}

	/**
	 * Value Change Event for the domainType changed by user.
	 */
	public void onDomainTypeChange(ValueChangeEvent event) {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
			return;
		} 
		setEntriesDisabled(true);
		setParameterDisabled(true);
		setFieldChangeInd(true);
		noChangeInd = ""; 
		setInitialized(true);
		setDomain("");
		disableAllDomainItemParameters();
		clearDomainItemParameters();
	}
	
	/**
	 * Value Change Event for the domain changed by user.
	 */
	public void onDomainChange(ValueChangeEvent event) {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
			return;
		}
		clearDomainItemParameters();
		disableAllDomainItemParameters();
		setEntriesDisabled(true);
		setParameterDisabled(true);
		setFieldChangeInd(true);
		noChangeInd = "";
		setInitialized(true);
		if (domain.equals(formulaVariableData.getDomain()) && formulaVariableData.getDomain_type().equals("tech") && formulaVariableData.getCode2() != null && formulaVariableData.getCode2().getMeth_name() != null)
			setDomainItem(formulaVariableData.getCode2().getMeth_name());
		else if (domain.equals(formulaVariableData.getDomain()) && formulaVariableData.getDomain_type().equals("user") && formulaVariableData.getCode2() != null && formulaVariableData.getCode2().getCodeline() != null)
			setDomainItem(formulaVariableData.getCode2().getCodeline()[0]);
		else
			setDomainItem("");
		checkForDomain(domainItem);
	}
	
	/**
	 * Value Change Event for the item changed by user.
	 */
	public void onItemChange(ValueChangeEvent event) {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
			return;
		}
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			checkForDomain(event.getNewValue().toString());
		}
		setFieldChangeInd(true);
		noChangeInd = "";
		setInitialized(true);
		disableAllDomainItemParameters();
		clearDomainItemParameters();
	}
	
	/**
	 * Value Change Event for the item type changed by user.
	 */
	public void onItemTypeChange (ValueChangeEvent event) {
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
		setFieldChangeInd(true);
		noChangeInd = "";
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, null);
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Clear the values of Domain/ Item Parameters
	 */
	private void clearDomainItemParameters() {
		fixedDay = null;
		adjustmentPeriod = null;
		start = null;
		end = null;
		durationBasis = null;
		formulaVariableDataUnitOptions.clear();
		durationBasisOptions.clear();
		formulaVariableDataFrequencyOptions.clear();
		formulaVariableDataDirectionOptions.clear();
		formulaVariableDataPeriodOptions.clear();
		formulaVariableDataPeriodTypeOptions.clear();
		formulaVariableDataDayTypeOptions.clear();
		formulaVariableDataCommissionOptions.clear();
		formulaVariableDataPremiumOptions.clear();
		formulaVariableDataStatusOptions.clear();
		formulaVariableDataRoleOptions.clear();		
	}

	/**
	 * Check for the domains to enable and disable Entries and Parameter buttons
	 */
	private void checkForDomain(String itemSelected) {
		if (itemSelected != null && !itemSelected.equals("") && getDomain() != null 
				&& (getDomain().equals("$frmla:srvc_date2")
						|| getDomain().equals("$pims:fn_sigma_cmmssn_frmla") 
						||getDomain().equals("$pims:fn_sigma_premium_frmla") 
						|| getDomain().equals("$pims:fn_sigma_policy_frmla") 
						|| getDomain().equals("$pims:fn_sigma_cvrg_frmla")
						|| getDomain().equals("$pims:fn_comp_plan_frmla"))) {
			disableEntries(itemSelected);
			disableParameter(itemSelected);
		} else {
			setEntriesDisabled(true);
			setParameterDisabled(true);
		}
		 
	}

	/**
	 * Enable and disable the Parameter button on basis of value selected in Item drop-down
	 */
	private void disableParameter(String itemSelected) {
		if (itemSelected.equals("return") || itemSelected.equals("efft_dt") || itemSelected.equals("fllw_an")
				|| itemSelected.equals("each_dd") || itemSelected.equals("each_ddmm") || itemSelected.equals("srvc_indv_ttl_com")
				|| itemSelected.equals("scrv_agent_prstncy") || itemSelected.equals("srvc_grp_undrwrt_dt") || itemSelected.equals("srvc_paid_issd_policy")
				|| itemSelected.equals("srvc_indv_policy") || itemSelected.equals("srvc_ttl_cash_value") || itemSelected.equals("srvc_cvrg_comp_rate") 
				|| itemSelected.equals("srvc_cvrg_comp_rate") || itemSelected.equals("srvc_get_plan_credit")) {
			setParameterDisabled(true);
		}  else {
			setParameterDisabled(false);
		}
	}
	
	/**
	 * Disable the Domain/Item Parameters
	 */
	private void disableAllDomainItemParameters() {
		 statusDisabled = true;
		 unitDisabled = true;
		 frequencyDisabled = true;
		 directionDisabled = true;
		 periodDisabled = true;
		 periodTypeDisabled = true;
		 dayTypeDisabled = true;
		 fixedDayDisabled = true;
		 adjustmentPeriodDisabled = true;
		 commissionDisabled = true;
		 premiumDisabled = true;
		 roleDisabled = true;
		 durationBasisDisabled = true;
	}

	/**
	 * Enable and disable the Entries button on basis of value selected in Item drop-down
	 */
	private void disableEntries(String itemSelected) {
		if (itemSelected.equals("return") ||itemSelected.equals("efft_dt") ||itemSelected.equals("frequency") 
				|| itemSelected.equals("srvc_ttl_commission_1") || itemSelected.equals("srvc_ttl_com_subord") || itemSelected.equals("srvc_ttl_frst_yr_com")
				|| itemSelected.equals("srvc_indv_ttl_com") || itemSelected.equals("srvc_ttl_premium_1") || itemSelected.equals("srvc_ttl_fy_premium") 
				|| itemSelected.equals("srvc_dtrmn_pt_time") ||itemSelected.equals("srvc_ttl_agg_rnwl_prem") || itemSelected.equals("srvc_ttl_agg_fy_prem") || itemSelected.equals("srvc_ttl_prem_plan_dt")
				|| itemSelected.equals("srvc_ttl_premium_by_dur") || itemSelected.equals("srvc_grp_undrwrt_dt") || itemSelected.equals("srvc_ttl_policy") 
				|| itemSelected.equals("srvc_paid_issd_policy") || itemSelected.equals("srvc_ttl_cash_value")  || itemSelected.equals("srvc_ttl_face_amount") 
			    || itemSelected.equals("srvc_policy_duration") || itemSelected.equals("srvc_ttl_antcptd_prem") || itemSelected.equals("srvc_bu_unit") 
			    || itemSelected.equals("srvc_lob") || itemSelected.equals("srvc_cvrg_duration")) {
			setEntriesDisabled(true);
		}  else
			setEntriesDisabled(false);
	}
	
	/**
	 * Respond to a click on the <em>Save</em> button.Temporarily saves the data
	 * which actually gets submitted to the database on clicking of the Submit
	 * button in the Main Formula's General Page.
	 * @throws CloneNotSupportedException 
	 */
	public void processSave() throws CloneNotSupportedException {
		FormulaState formulaState = ((BWSessionData) getSessionData()).getFormulaSessionData().getFormulaState(((BWSessionData) getSessionData()).getFormulaSessionData().getCurrentFormulaId());
		FormulaVariable formulaVariable = formulaState.getFormula().getVariable();		
		populateVariableData();
		setCalc_Flag();
		for (FormulaVariableData varData : formulaVariable.getVariable_data()) {
			if (enableVariableDefinition(varData)) {
				if (formulaVariableData.getId() != null && formulaVariableData.getId().equals(varData.getId())) {
					if (formulaVariableData.getFormula() != null)
						varData.setFormula((Formula) formulaVariableData.getFormula().clone());
					else
						varData.setFormula(null);
					
					varData.setOpe(formulaVariableData.getOpe());
					varData.setContext(formulaVariableData.getContext());
					varData.setType(formulaVariableData.getType());
					varData.setDomain_type(formulaVariableData.getDomain_type());
					varData.setItem_type(formulaVariableData.getItem_type());
					varData.setEval_meth(formulaVariableData.getEval_meth());
					varData.setDescription(formulaVariableData.getDescription());
					varData.setCalc_flag(formulaVariableData.getCalc_flag());
					
					if (formulaVariableData.getFormula() != null && formulaVariableData.getEval_meth() != null
							&& formulaVariableData.getEval_meth().equals("eval_mthd_single")) {
						// Flow type of the variable required by the formula service will always be "output".
						varData.setFlow_type("output");	
					}
					
					if (formulaVariableData.getDomainList() != null)
						varData.setDomainList((DomainList) formulaVariableData.getDomainList().clone());
					
					if (formulaVariableData.getCode2() != null)
						varData.setCode2((FormulaVariableVariable_dataCode)formulaVariableData.getCode2().clone());
					
					if ( (varData.getDomainList() == null || varData.getDomainList().getClassname() == null )
							&& varData.getDefaultValues() != null 
							&& varData.getDefaultValues().getDefaultValue() != null)
						varData.setResolved(FormulaBuilderGeneralCustomBackingBean.PARTIALLYRESOLVED);
					else
						varData.setResolved(isDefined(varData) ? FormulaBuilderGeneralCustomBackingBean.RESOLVED
							: FormulaBuilderGeneralCustomBackingBean.UNRESOLVED);	
					formulaVariableData.setResolved(varData.getResolved());
					break;
				}				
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
	
	private void setCalc_Flag() {
		
		for (FormulaVariableData varData : currentFormula.getVariable().getVariable_data()) {
			if (varData.getId().equals(formulaVariableData.getId())) {
				if (varData.getDomain_type() != null && !varData.getDomain_type().equals(formulaVariableData.getDomain_type())) {
					// Indicates domain type is changed.
					formulaVariableData.setCalc_flag("yes");
				} else if (formulaVariableData.getDomain_type() != null && formulaVariableData.getDomain_type().equals("tech")) {
					if (varData.getCode2() == null
							|| varData.getCode2().getMeth_name() == null
							|| !varData.getCode2().getMeth_name().equals(formulaVariableData.getCode2().getMeth_name())) {
						// Indicates service method is changed.
						formulaVariableData.setCalc_flag("yes");
					}
				}
				break;
			} 
		}
	}
	
	private boolean isDefined(FormulaVariableData varData) {
		if (domainItem != null && itemType.size() > 0 && domain != null && varData.getDomain_type() != null) {
			if (!entriesDisabled && varData.getFormula() == null) {
				return false;
			}
			if (!parameterDisabled) {
				return isParametersDefined();
			}
			return true;
		}
		return false;
	}

	private boolean isParametersDefined() {
		 if (!statusDisabled && status.isEmpty()) {
			 return false;
		 }
		 if (!unitDisabled  && unit != null && unit.trim().equals("")) {
			 return false;
		 }
		 if (!frequencyDisabled && frequency != null && frequency.trim().equals("")) {
			 return false;
		 }
		 if (!directionDisabled && direction != null && direction.trim().equals("")) {
			 return false;
		 }
		 if (!periodDisabled && period != null && period.trim().equals("")) {
			 return false;
		 }
		 if (!periodTypeDisabled && periodType != null && periodType.trim().equals("")) {
			 return false;
		 }
		 if (!dayTypeDisabled && dayType != null && dayType.trim().equals("")) {
			 return false;
		 }
		 if (!fixedDayDisabled && fixedDay != null && fixedDay.trim().equals("")) {
			 return false;
		 }
		 if (!adjustmentPeriodDisabled && adjustmentPeriod != null && adjustmentPeriod.equals("")) {
			 return false;
		 }
		 if (!commissionDisabled && commission.isEmpty()) {
			 return false;
		 }
		 if (!premiumDisabled && premium.isEmpty()) {
			 return false; 
		 }
		 if (!durationBasisDisabled && durationBasis != null) {
			 return false; 
		 }
		 //roles not a mandatory field
//		 if (!roleDisabled && roles.isEmpty()) {
//			 return false; 
//		 }
		return true;
	}

	/**
	 * Populate all the data entered corresponding to a selected Formula
	 * variable.
	 */
	private void populateVariableData() {
		if (entriesDisabled)
			formulaVariableData.setFormula(null);
		
		if (formulaVariableData.getCode2() != null ) {
			resetVariableCodeFields();
			//set Domain and Item
			formulaVariableData.getDomainList().setClassname(domain);
			if (formulaReturn != null && formulaReturn.getReturnDomain() != null) {
				for (ReturnDomain retDomain : formulaReturn.getReturnDomain()) {
					if (retDomain.get_class().equals(domain)) {	
						formulaVariableData.getDomainList().setDomain(retDomain.getIdentifier());
						break;
					}
				}
			}
			if (formulaVariableData.getDomain_type().equals("tech")) { // Selected Domain is Services.
				formulaVariableData.setItem_type("mthd");
				formulaVariableData.setEval_meth("eval_mthd_single");
				formulaVariableData.getCode2().setMeth_name(domainItem);
				formulaVariableData.getCode2().setCodeline(null);
				for (ReturnDomainItemsMethod method : domainItemMethods) {
					if (method.getName().equals(domainItem)) {
						formulaVariableData.setDescription(method.getDisplay());
						if (method.getParameters() != null && method.getParameters().length > 0) {
							// Parameters array should contain only 1 item.
							formulaVariableData.setType(method.getParameters()[0].getDatatype());
							formulaVariableData.getCode2().setType(method.getParameters()[0].getDatatype());
							formulaVariableData.getCode2().setOutput(method.getParameters()[0].getDisplay());
						}
						break;
					}
				}
			} else if (formulaVariableData.getDomain_type().equals("user")) { // Selected Domain is Fields.
				formulaVariableData.setItem_type("field");
				formulaVariableData.setEval_meth("eval_field_single");
				formulaVariableData.getCode2().setMeth_name(null);
				formulaVariableData.getCode2().setParameters(null);
				for (ReturnDomainItemsField field : domainItemFields) {
					if (field.getName().equals(domainItem)) {
						formulaVariableData.setType(field.getData());
						formulaVariableData.setDescription(field.getDisplay());
						break;
					}
				}
				formulaVariableData.getCode2().setCodeline(new String[] {domainItem, formulaVariableData.getType()});
			}			
			// Set Item Parameters
			if (formulaVariableData.getCode2().getParameters() != null) {
				formulaVariableData.getCode2().getParameters().setParameterline(unit);
				formulaVariableData.getCode2().getParameters().setFreq(frequency);
				formulaVariableData.getCode2().getParameters().setType(getDirection());
				formulaVariableData.getCode2().getParameters().setDay(getDayType());
				formulaVariableData.getCode2().getParameters().setMode(getPeriodType());
				formulaVariableData.getCode2().getParameters().setFixed_day(fixedDay);
				formulaVariableData.getCode2().getParameters().setNb(adjustmentPeriod);
				if (!durationBasisDisabled) {
					formulaVariableData.getCode2().getParameters().setDuratn_basis(durationBasis);
					formulaVariableData.getCode2().getParameters().setDuratn_unit(unit);
					formulaVariableData.getCode2().getParameters().setDuratn_start(start);
					formulaVariableData.getCode2().getParameters().setDuratn_end(end);
				}
				if (formulaVariableData.getCode2().getParameters().getAggregationConstraints() != null) {
					if (commission!= null && !commission.isEmpty())
						formulaVariableData.getCode2().getParameters().getAggregationConstraints().setTypes(commission.toArray(new String[commission.size()]));
					else if (premium!= null && !premium.isEmpty())
						formulaVariableData.getCode2().getParameters().getAggregationConstraints().setTypes(premium.toArray(new String[premium.size()]));
					if (roles != null)
						formulaVariableData.getCode2().getParameters().getAggregationConstraints().setRoles(roles.toArray(new String[roles.size()]));
					if (status != null)
						formulaVariableData.getCode2().getParameters().getAggregationConstraints().setStatuses(status.toArray(new String[status.size()]));
				}
			}
		}
	}
	
	/**
	 * Reset all the fields of the Table specific Variable code 
	 * @param code
	 *            Object of the Variable Code.
	 */
	private void resetVariableCodeFields() {
		formulaVariableData.getCode2().setTableID(null);
		formulaVariableData.getCode2().setTableType(null);
		formulaVariableData.getCode2().setCriteria(null);
		formulaVariableData.getCode2().setType(null);
		formulaVariableData.getCode2().setId(null);		
		formulaVariableData.getCode2().setInput(null);
		formulaVariableData.getCode2().setOutput(null);		
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button. 
	 * Cancels all the Result changes.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("FormulaBuilderVariableDefinitionBackingBean");
		return null;
	}
	
	/**
	 * Respond to a click on the <em>Entries</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws CloneNotSupportedException 
	 */
	public String processEntries() throws CloneNotSupportedException {
		
		FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
		String parentFormulaId = formulaSessData.getCurrentFormulaId();
		Formula formulaObj = null;
		
		if (formulaVariableData.getFormula() != null && formulaVariableData.getEval_meth() != null
				&& formulaVariableData.getEval_meth().equals("eval_mthd_single")) {
			formulaSessData.setCurrentFormulaId(formulaVariableData.getFormula().getId());
			formulaObj = formulaVariableData.getFormula();
		} else if (formulaVariableData.getId() != null && !formulaVariableData.getId().equals("")) {
			formulaObj = (Formula) getBean("formula");
			buildNewSubFormula(formulaObj);
			formulaSessData.setCurrentFormulaId(formulaObj.getId());
		} else
			return null;
		
		FormulaState formulaState = null;		
		boolean isFormulaBuilt = true;
		if (formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()) == null) {
			// If state does not exist in the cache.
			if (formulaObj.getId() != null && !formulaObj.getId().equals("")) {
				formulaState = new FormulaState();
				formulaState.setEventAssociated(FormulaBuilderSessionData.VIEW_ENTRIES_FORMULA);
				formulaState.setFormulaReturn(formulaReturn);
				formulaState.setFormula(formulaObj);
				formulaState.setOriginalFormula(null);
				formulaState.setParentFormulaId(parentFormulaId);
				formulaSessData.cacheFormulaState(formulaSessData.getCurrentFormulaId(), formulaState);
			} else {
				formulaSessData.setCurrentFormulaId(parentFormulaId);
				isFormulaBuilt = false;
			}
		} else if (formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()).getFormula() == null) {
			if (formulaObj.getId() != null && !formulaObj.getId().equals("")) {
				formulaState = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
				formulaState.setFormula(formulaObj);
				formulaState.setOriginalFormula(null);
			} else {
				formulaSessData.setCurrentFormulaId(parentFormulaId);
				isFormulaBuilt = false;
			}
		} else {
			formulaState = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
			formulaState.setStateChange(false);
		}
		
		if (isFormulaBuilt) {
			populateVariableData();
			// Save the State of the Parent Formula before navigating to the Sub
			// Entries Formula.
			formulaSessData.getFormulaState(parentFormulaId).setSelectedVariable(formulaVariableData);
			formulaSessData.getFormulaState(parentFormulaId).setItemType(itemType);
			formulaSessData.setEventTriggered(FormulaBuilderSessionData.VIEW_ENTRIES_FORMULA);
			return "FORMULA_GENERAL";
		} 
		return null;
	}
	
	/**
	 * Build new Sub Formula object with default values on click of Entries button.
	 */
	private void buildNewSubFormula(Formula formulaObj) {
		FormulaVariable formulaVariable = (FormulaVariable) getBean("formulaVariable");
		List<FormulaVariableData> varDataList = new ArrayList<FormulaVariableData>();

		// Build Formula Object
		String item = getDomainItem();
		for (ReturnDomainItemsMethod method : domainItemMethods) {
			if (method != null && method.getName() != null && method.getName().equals(item)) {
				formulaObj.setId(generateTempUniqueFormulaId());
				formulaObj.setLabel(currentFormula.getLabel()+"->"+formulaVariableData.getId());
				for (ReturnVariable returnVariable : method.getVariables()) {
					FormulaVariableData varData = (FormulaVariableData) getBean("formulaVariableData");
					varData.setId(returnVariable.getDisplay());
					varData.setLabel(returnVariable.getDisplay());
					varData.setDescription(returnVariable.getDisplay());
					varData.setItem_type(returnVariable.getDatatype());
					varData.setDomain_type("user");
					varData.setFlow_type("output");
					varData.setResolved(FormulaBuilderGeneralCustomBackingBean.UNRESOLVED);
					varData.setAdded_flag(FormulaBuilderGeneralCustomBackingBean.VARIABLE_ADDED_MANUALLY);
					varDataList.add(varData);
					formulaVariable.setVariable_data(varDataList.toArray(new FormulaVariableData[varDataList.size()]));
					formulaObj.setVariable(formulaVariable);
				}
			}
		}
	}
	
	/**
	 * Generates temporary formula id for the newly created Formula.
	 * 
	 * @return the temporary Formula Id
	 */
	private String generateTempUniqueFormulaId() {
		return FormulaBuilderGeneralCustomBackingBean.NEW_FORMULA + "_" + new Long(System.currentTimeMillis()).toString();
	}
	
	/**
	 * Respond to a click on the <em>Parameters</em> button.
	 * 
	 */
	public void processArguments() {
		disableAllDomainItemParameters();
		initializeSelectedArguments();
		
		// policy aggregation services
		if (domain.equals("$pims:fn_sigma_policy_frmla")) {
			if (domainItem.equals("srvc_ttl_policy")|| domainItem.equals("srvc_ttl_face_amount")|| domainItem.equals("srvc_policy_duration") || domainItem.equals("srvc_ttl_antcptd_prem")) {
				statusDisabled = false;
				if (domainItem.equals("srvc_policy_duration")) {
					durationBasisDisabled = false;
					unitDisabled = false;
				}
				//Agent Policy Persistency -- Pending item(no core val found)
			}
		}
		else if (domain.equals("$pims:fn_sigma_cvrg_frmla") && domainItem.equals("srvc_cvrg_duration")) {
			this.statusDisabled = false;
		}//Premium Aggregation Service  
		else if (domain.equals("$pims:fn_sigma_premium_frmla")) {
			if (domainItem.equals("srvc_dtrmn_pt_time")) {
				 frequencyDisabled = false;
			} else if (domainItem.equals("srvc_ttl_premium_1") || domainItem.equals("srvc_ttl_premium_at_date") || domainItem.equals("srvc_ttl_fy_premium") || domainItem.equals("srvc_ttl_agg_fy_prem")
					|| domainItem.equals("srvc_ttl_agg_rnwl_prem") || domainItem.equals("srvc_ttl_premium_by_dur") || domainItem.equals("srvc_ttl_prem_plan_dt") || domainItem.equals("srvc_prem_at_date_grp")) {
				 statusDisabled = false;
				 premiumDisabled = false;
				 roleDisabled = false;
				 if (domainItem.equals("srvc_ttl_premium_by_dur")) {
					 durationBasisDisabled = false;
					 unitDisabled = false;
				 }
			} 
		} // Commission aggregation services
		else if (domain.equals("$pims:fn_sigma_cmmssn_frmla")) {
						if(domainItem.equals("srvc_ttl_commission_1") || domainItem.equals("srvc_ttl_com_subord") || domainItem.equals("srvc_ttl_com_at") || domainItem.equals("srvc_ttl_frst_yr_com")) {
				commissionDisabled = false;
				roleDisabled = false;
			} 
		}// service date 
		else if (domain.equals("$frmla:srvc_date2")) {
			if (domainItem.equals("dtepdur") || domainItem.equals("subt_sl")) {
				unitDisabled = false;
			} else if (domainItem.equals("calc_dt")) {
				 directionDisabled = false;
				 periodDisabled = false;
				 periodTypeDisabled = false;
				 dayTypeDisabled = false;
				 fixedDayDisabled = false;
				 adjustmentPeriodDisabled = false;
			} else if (domainItem.equals("ddmm_fx")) {
				directionDisabled = false;
			} else if (domainItem.equals("rel_lim")) {
				formulaVariableDataFrequencyOptions.add(new SelectItem("",""));
				 directionDisabled = false;
				 periodDisabled = false;
				 dayTypeDisabled = false;
			} else if (domainItem.equals("frequency")) {
				periodDisabled = false;
			}
		}
		//coverage aggregation services
		else if (domain.equals("$pims:fn_sigma_cvrg_frmla")) {
			if (domainItem.equals("srvc_cvrg_duration")) {
				statusDisabled = false;
			}
		}
		
		FormulaVariableVariable_dataCode codeList = formulaVariableData.getCode2();
		if (codeList != null && codeList.getParameters() != null) {
			if (!fixedDayDisabled)
				setFixedDay(codeList.getParameters().getFixed_day());
			if (!adjustmentPeriodDisabled)
				setAdjustmentPeriod(codeList.getParameters().getNb());
		}
		// build the drop down values for Domain/Item Parameters based on the Item selected on click of Argument button
		if (domainItemMethods != null) {
			for (ReturnDomainItemsMethod method : domainItemMethods) {
				if (method.getName().equals(domainItem)) {
					for (ParameterChoice paramChoice : method.getParameterChoice()) {
						if (domain.equals("$frmla:srvc_date2") && paramChoice.getFrequencyList() != null && formulaVariableDataPeriodOptions.size() == 0) {
							for (Frequency frequency : paramChoice.getFrequencyList()) {
								formulaVariableDataPeriodOptions.add(new SelectItem(frequency.getCode(), frequency.getDisplay()));
							}
							if (formulaVariableData != null && formulaVariableData.getCode2() != null 
									&& formulaVariableData.getCode2().getParameters() != null
									&& formulaVariableData.getCode2().getParameters().getFreq() != null)
								period = formulaVariableData.getCode2().getParameters().getFreq();
						} else if (domain.equals("$pims:fn_sigma_premium_frmla") && paramChoice.getFrequencyList() != null && formulaVariableDataFrequencyOptions.size() == 0) {
							for (Frequency frequency : paramChoice.getFrequencyList()) {
								formulaVariableDataFrequencyOptions.add(new SelectItem(frequency.getCode(), frequency.getDisplay()));
							}
							if (formulaVariableData != null && formulaVariableData.getCode2() != null 
									&& formulaVariableData.getCode2().getParameters() != null
									&& formulaVariableData.getCode2().getParameters().getFreq() != null)
								frequency = formulaVariableData.getCode2().getParameters().getFreq();
						} else if (!durationBasisDisabled && paramChoice.getDurationList() != null) {
							for (DurationList duration : paramChoice.getDurationList()) {
								durationBasisOptions.add(new SelectItem(duration.getCode(), duration.getDisplay()));
							}
							start = formulaVariableData.getCode2().getParameters().getDuratn_start();
							end = formulaVariableData.getCode2().getParameters().getDuratn_end();
							durationBasis = formulaVariableData.getCode2().getParameters().getDuratn_basis();
							unit = formulaVariableData.getCode2().getParameters().getDuratn_unit();
						}
						if (paramChoice.getCalendarTypes() != null && formulaVariableDataPeriodTypeOptions.size() == 0) {
							for (Calendar calender : paramChoice.getCalendarTypes()) {
								formulaVariableDataPeriodTypeOptions.add(new SelectItem(calender.getCode(),calender.getDisplay()));
							}
							if (formulaVariableData != null && formulaVariableData.getCode2() != null 
									&& formulaVariableData.getCode2().getParameters() != null
									&& formulaVariableData.getCode2().getParameters().getMode() != null)
								periodType = formulaVariableData.getCode2().getParameters().getMode();
						}
						if (paramChoice.getUnit() != null && formulaVariableDataUnitOptions.size() == 0) {
							for (Unit unit : paramChoice.getUnit()) {
								formulaVariableDataUnitOptions.add(new SelectItem(unit.getCode(),unit.getDisplay()));
							}
							if (durationBasisDisabled && formulaVariableData != null 
									&& formulaVariableData.getCode2() != null 
									&& formulaVariableData.getCode2().getParameters() != null 
									&& formulaVariableData.getCode2().getParameters().getParameterline() != null)
									unit = formulaVariableData.getCode2().getParameters().getParameterline();
						}
						if (paramChoice.getDirection() != null && formulaVariableDataDirectionOptions.size() == 0 ) {
							for (DirectionType direction : paramChoice.getDirection()) {
								formulaVariableDataDirectionOptions.add(new SelectItem(direction.getCode(), direction.getDisplay()));
							}
							if (formulaVariableData != null && formulaVariableData.getCode2() != null 
									&& formulaVariableData.getCode2().getParameters() != null
									&& formulaVariableData.getCode2().getParameters().getType() != null)
								direction = formulaVariableData.getCode2().getParameters().getType();
						}
						if (formulaVariableDataDayTypeOptions.size() == 0) {							
							if (domainItem.equals("rel_lim") && paramChoice.getFirstLastList() != null) {
								for (FirstLast day : paramChoice.getFirstLastList()) 
									formulaVariableDataDayTypeOptions.add(new SelectItem(day.getCode(), day.getDisplay()));
							} else if (paramChoice.getDayList() != null) {
								for (Day day : paramChoice.getDayList()) 
									formulaVariableDataDayTypeOptions.add(new SelectItem(day.getCode(), day.getDisplay()));
							}
							if (formulaVariableData != null && formulaVariableData.getCode2() != null 
									&& formulaVariableData.getCode2().getParameters() != null
									&& formulaVariableData.getCode2().getParameters().getDay() != null)
								dayType = formulaVariableData.getCode2().getParameters().getDay();
						}
						if (paramChoice.getCommissionTypes() != null && formulaVariableDataCommissionOptions.isEmpty()) {
							for (Commission commType : paramChoice.getCommissionTypes()) {
								formulaVariableDataCommissionOptions.add(new SelectItem(commType.getCode(),commType.getDisplay()));
							}
							if (codeList != null && codeList.getParameters() != null && formulaVariableData.getCode2() != null && formulaVariableData.getCode2().getMeth_name() != null 
									&& formulaVariableData.getCode2().getMeth_name().contains("com")) {
								if (codeList.getParameters().getAggregationConstraints().getTypes() != null)
									commission = Arrays.asList(codeList.getParameters().getAggregationConstraints().getTypes());
							}
						}
						if (paramChoice.getPremiumTypes() != null && formulaVariableDataPremiumOptions.isEmpty()) {
							for (PremiumTypes premium : paramChoice.getPremiumTypes()) {
								formulaVariableDataPremiumOptions.add(new SelectItem(premium.getCode(),premium.getDisplay()));
							}
							if (codeList != null && codeList.getParameters() != null && formulaVariableData.getCode2() != null && formulaVariableData.getCode2().getMeth_name() != null
									&& formulaVariableData.getCode2().getMeth_name().contains("prem")) {
								if (codeList.getParameters().getAggregationConstraints().getTypes() != null)
									premium = Arrays.asList(codeList.getParameters().getAggregationConstraints().getTypes());
							}
						}
						if (paramChoice.getStatusList() != null && formulaVariableDataStatusOptions.isEmpty()) {
							for (Status status : paramChoice.getStatusList()) {
								formulaVariableDataStatusOptions.add(new SelectItem(status.getCode(),status.getDisplay()));
							}
							if (codeList != null && codeList.getParameters() != null
									&& formulaVariableData.getCode2().getParameters().getAggregationConstraints() != null 
									&& formulaVariableData.getCode2().getParameters().getAggregationConstraints().getStatuses() != null)
								status = Arrays.asList(formulaVariableData.getCode2().getParameters().getAggregationConstraints().getStatuses());
						}
						if (paramChoice.getRoleList() != null && formulaVariableDataRoleOptions.isEmpty()) {
							for (Role role : paramChoice.getRoleList()) {
								formulaVariableDataRoleOptions.add(new SelectItem(role.getCode(),role.getDisplay()));
							}
							if (codeList != null && codeList.getParameters() != null 
									&& formulaVariableData.getCode2().getParameters().getAggregationConstraints() != null 
									&& formulaVariableData.getCode2().getParameters().getAggregationConstraints().getRoles() != null)
								roles = Arrays.asList(formulaVariableData.getCode2().getParameters().getAggregationConstraints().getRoles());
						}
					}
				break;
			}
			}
		} 
		
	}

	private void initializeSelectedArguments() {
		if (commission != null)
			commission.clear();
		if (premium != null)
			premium.clear();
		if (roles != null)
			roles.clear();
		if (status != null)
			status.clear();
	}

}
