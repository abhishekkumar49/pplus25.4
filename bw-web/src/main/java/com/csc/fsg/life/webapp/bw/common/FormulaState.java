package com.csc.fsg.life.webapp.bw.common;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.csc.fsg.life.bw.formulabuilder.bo.Formula;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaReturn;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariableData;

/** Stores the Formula's State and other Formula related information in a session associated with the Formula Builder mode. **/
public class FormulaState {
	
	private FormulaReturn formulaReturn;
	
	/** Keeps the current state of a Formula. **/
	private Formula formula;
	
	/** Keeps the original state of a Formula. **/
	private Formula originalFormula;
	
	private FormulaVariableData selectedVariable;
	private String selectedVariableRowIndex;
	private int eventAssociated = 0;
	private String parentFormulaId;
	private String currentSubFormulaId;
	private Map<String, Object> tableViewState = new HashMap<String, Object>();
	private boolean stateChange;
	private boolean formulaCodeValid = true;
	private List<String> itemType;
	
	/**
	 * Stores all the variables which are used to store the formula output.
	 * For example, If the Formula code is Goal = Premium + 2, then it will
	 * store the variable Goal.
	 **/
	private Set<String> variablesResolvedOnValidate = new HashSet<String>();
	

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
	 * @return the formula
	 */
	public Formula getFormula() {
		return formula;
	}
	
	/**
	 * @param formula the formula to set
	 */
	public void setFormula(Formula formula) {
		this.formula = formula;
	}
	
	/**
	 * @return the originalFormula
	 */
	public Formula getOriginalFormula() {
		return originalFormula;
	}
	
	/**
	 * @param originalFormula the originalFormula to set
	 */
	public void setOriginalFormula(Formula originalFormula) {
		this.originalFormula = originalFormula;
	}
	
	/**
	 * @return the selectedVariable
	 */
	public FormulaVariableData getSelectedVariable() {
		return selectedVariable;
	}
	
	/**
	 * @param selectedVariable the selectedVariable to set
	 */
	public void setSelectedVariable(FormulaVariableData selectedVariable) {
		this.selectedVariable = selectedVariable;
	}
	
	/**
	 * @return the selectedVariableRowIndex
	 */
	public String getSelectedVariableRowIndex() {
		return selectedVariableRowIndex;
	}

	/**
	 * @param selectedVariableRowIndex the selectedVariableRowIndex to set
	 */
	public void setSelectedVariableRowIndex(String selectedVariableRowIndex) {
		this.selectedVariableRowIndex = selectedVariableRowIndex;
	}
	
	/**
	 * @return the eventAssociated
	 */
	public int getEventAssociated() {
		return eventAssociated;
	}
	
	/**
	 * @param eventAssociated the eventAssociated to set
	 */
	public void setEventAssociated(int eventAssociated) {
		this.eventAssociated = eventAssociated;
	}
	
	/**
	 * @return the parentFormulaId
	 */
	public String getParentFormulaId() {
		return parentFormulaId;
	}

	/**
	 * @param parentFormulaId the parentFormulaId to set
	 */
	public void setParentFormulaId(String parentFormulaId) {
		this.parentFormulaId = parentFormulaId;
	}
	
	/**
	 * @return the currentSubFormulaId
	 */
	public String getCurrentSubFormulaId() {
		return currentSubFormulaId;
	}

	/**
	 * @param currentSubFormulaId the currentSubFormulaId to set
	 */
	public void setCurrentSubFormulaId(String currentSubFormulaId) {
		this.currentSubFormulaId = currentSubFormulaId;
	}
	
	/**
	 * @return the tableViewState
	 */
	public Map<String, Object> getTableViewState() {
		return tableViewState;
	}

	/**
	 * @param tableViewState the tableViewState to set
	 */
	public void setTableViewState(Map<String, Object> tableViewState) {
		this.tableViewState = tableViewState;
	}
	
	/**
	 * @return the stateChange
	 */
	public boolean isStateChange() {
		return stateChange;
	}

	/**
	 * @param stateChange the stateChange to set
	 */
	public void setStateChange(boolean stateChange) {
		this.stateChange = stateChange;
	}
	
	/**
	 * @return the formulaCodeValid
	 */
	public boolean isFormulaCodeValid() {
		return formulaCodeValid;
	}

	/**
	 * @param formulaCodeValid the formulaCodeValid to set
	 */
	public void setFormulaCodeValid(boolean formulaCodeValid) {
		this.formulaCodeValid = formulaCodeValid;
	}
	
	/**
	 * @return the variablesResolvedOnValidate
	 */
	public Set<String> getVariablesResolvedOnValidate() {
		return variablesResolvedOnValidate;
	}

	/**
	 * @param variablesResolvedOnValidate the variablesResolvedOnValidate to set
	 */
	public void setVariablesResolvedOnValidate(
			Set<String> variablesResolvedOnValidate) {
		this.variablesResolvedOnValidate = variablesResolvedOnValidate;
	}

	/**
	 * @return the itemType
	 */
	public List<String> getItemType() {
		return itemType;
	}

	/**
	 * @param itemType the itemType to set
	 */
	public void setItemType(List<String> itemType) {
		this.itemType = itemType;
	}
	
}