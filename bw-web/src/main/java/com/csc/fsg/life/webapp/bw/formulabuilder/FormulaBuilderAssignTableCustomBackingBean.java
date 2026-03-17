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
import com.csc.fsg.life.bw.formulabuilder.bo.CodeListCrit;
import com.csc.fsg.life.bw.formulabuilder.bo.Criteria2;
import com.csc.fsg.life.bw.formulabuilder.bo.Formula;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaBuilder;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaBuilderInfo;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaBuilderRequest;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariable;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariableData;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaVariableVariable_dataCode;
import com.csc.fsg.life.bw.formulabuilder.bo.ReturnFormula;
import com.csc.fsg.life.bw.tablemanagement.bo.TableAccessCriteria;
import com.csc.fsg.life.bw.tablemanagement.bo.TableData;
import com.csc.fsg.life.bw.tablemanagement.bo.TableInfo;
import com.csc.fsg.life.bw.tablemanagement.bo.TableManagement;
import com.csc.fsg.life.bw.tablemanagement.bo.TableRequest;
import com.csc.fsg.life.bw.tablemanagement.bo.TableReturnValue;
import com.csc.fsg.life.bw.tablemanagement.bo.TableSearchResult;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaBuilderSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaState;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/*Modifications: T0180*/

public class FormulaBuilderAssignTableCustomBackingBean extends
		FormulaBuilderAssignTableBackingBean {
	
	/** List supporting table for object FormulaVariableData. */
	protected List<FormulaVariableData> formulaVariableData = new ArrayList<FormulaVariableData>();
	private FacesErrorUtil errorUtil = null;
	private TableReturnValue[] tableReturnValues;
	private boolean newFormulaDisabled;
	private boolean assignFormulaDisabled;
	private ReturnFormula selectedFormula;
	private FormulaVariableData selectedVariableData;
	private TableSearchResult selectedTableData;
		
	/**
	 * Default constructor.
	 */
	public FormulaBuilderAssignTableCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.formulabuilder.FormulaBuilderAssignTableCustom");
	}

	/**
	 * @return the selectedVariableData
	 */
	public FormulaVariableData getSelectedVariableData() {
		return selectedVariableData;
	}

	/**
	 * @param selectedVariableData the selectedVariableData to set
	 */
	public void setSelectedVariableData(FormulaVariableData selectedVariableData) {
		this.selectedVariableData = selectedVariableData;
	}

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
	 * @return the newFormulaDisabled
	 */
	public boolean isNewFormulaDisabled() {
		return newFormulaDisabled;
	}
	
	/**
	 * @return the assignFormulaDisabled
	 */
	public boolean isAssignFormulaDisabled() {
		return assignFormulaDisabled;
	}
	
	/**
	 * @return the viewFormulaDisabled
	 */
	public boolean isViewFormulaDisabled() {
		if (getFormulaVariableDataSelectedObject() != null && getFormulaVariableDataSelectedObject().getAssignedFormulaLabel() != null)
			return false;
		else
			return true;
	}

	/**
	 * @return the formulaVariableData
	 */
	public List<FormulaVariableData> getFormulaVariableData() {
		return formulaVariableData;
	}

	/**
	 * @param formulaVariableData the formulaVariableData to set
	 */
	public void setFormulaVariableData(List<FormulaVariableData> formulaVariableData) {
		this.formulaVariableData = formulaVariableData;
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
			initializeView();
		}
	}
	
	/**
	 * Initialize the view.
	 */	
	private void initializeView() {
		FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
		FormulaState formulaState = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
		
		if(formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_TABLE) {
			if (formulaState.getSelectedVariable() != null && formulaState.getSelectedVariable().getTable_oid() != null) {
				// If table is already assigned to the selected variable.
				TableData tableData = fetchTableColumns(formulaState.getSelectedVariable().getTable_oid());
				tableId  = tableData.getCode();
				tableName  = tableData.getLabel();
				// Populate the Return Value List.
				tableReturnValues = tableData.getReturnValueList();
				
				// Build the Table Index List Box.
				selectedTableData = (TableSearchResult) getBean("tableSearchResult");
				selectedTableData.setTableID(tableData.getCode());
				selectedTableData.setTableName(tableData.getLabel());
				selectedTableData.setOid(formulaState.getSelectedVariable().getTable_oid());
				tableSearchResult.add(selectedTableData);
				// Select the newly added row.
				setTableSearchResultSelectedRows("TableSearchResult_0");
				
				if (formulaState.getSelectedVariable().getFormula() != null 
						&& formulaState.getSelectedVariable().getFormula().getFormulaData() != null
						&& tableData.getCriteriaList() != null) {
					formulaVariableData.clear();
					for (int i = 0; i < tableData.getCriteriaList().length; i++) {
						FormulaVariableData varData = (FormulaVariableData) getBean("formulaVariableData");
						varData.setLabel(tableData.getCriteriaList()[i].getLabel());
						varData.setType(tableData.getCriteriaList()[i].getType());
						if (i < formulaState.getSelectedVariable().getFormula().getFormulaData().length) {
							varData.setAssignedFormulaLabel(formulaState.getSelectedVariable().getFormula().getFormulaData()[i].getLabel());
							varData.setFormula(formulaState.getSelectedVariable().getFormula().getFormulaData()[i]);
						}
						formulaVariableData.add(varData);
					}
					// Select the newly added row.
					setFormulaVariableDataSelectedRows("FormulaVariableData_0");
					selectedVariableData = formulaVariableData.get(0);
				}
			} else {
				newFormulaDisabled = true;
				assignFormulaDisabled = true;
			}
		} else if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.CANCEL_EXISTING_FORMULA_TO_TABLE
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_TABLE
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_FORMULA_TO_TABLE
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_ORIGINAL_FORMULA_TO_TABLE) {
			// Navigation from the Formula Search page.
			restorePageState();
			try {
				if (formulaSessData.getCurrentFormulaInfo() != null) {
					// Save the selected existing Formula to table.
					Formula formula = fetchFormulaResults(formulaSessData.getCurrentFormulaInfo());
					if (formula != null) {
						
						if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_TABLE
								|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_FORMULA_TO_TABLE) {
							// Assign new temporary Id as the selected existing formula/template needs to be cloned.
							formula.setId(generateTempUniqueFormulaId());
						}
						selectedVariableData.setFormula(formula);
						selectedVariableData.setAssignedFormulaLabel(formula.getLabel());
						setFieldChangeInd(true);
					}
				}
			} catch (WebServiceException e) {
				e.printStackTrace();
			}
		} else if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.SAVE_TABLE_FORMULA
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.CLOSE_TABLE_FORMULA) {
			// Navigation from the Sub Formula General page.
			restorePageState();
			formulaState =  formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
			//formulaState.setCurrentSubFormulaId(selectedVariableData.getFormula().getId());
			if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.SAVE_TABLE_FORMULA) {
				selectedVariableData.setFormula(formulaSessData.getFormulaState(formulaState.getCurrentSubFormulaId()).getFormula());
				selectedVariableData.setAssignedFormulaLabel(selectedVariableData.getFormula().getLabel());
				setFieldChangeInd(true);
			} else if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.CLOSE_TABLE_FORMULA) {
				selectedVariableData.setFormula(formulaSessData.getFormulaState(formulaState.getCurrentSubFormulaId()).getOriginalFormula());
			}
		} 
	}
	
	/**
	 * Fetch the input data for the Formula.
	 * 
	 * @throws WebServiceException
	 */
	private Formula fetchFormulaResults(FormulaBuilderInfo formulaInfo)
			throws WebServiceException {
		FormulaBuilder request = (FormulaBuilder) getBean("formulaBuilder");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		FormulaBuilderRequest formulaRequest = (FormulaBuilderRequest) getBean("formulaRequest");
		formulaRequest.setSourceInfo(formulaInfo);
		formulaRequest.setTransRefGUID("Formula");
		if (formulaInfo != null && formulaInfo.getSourceInfoOid() != null) {
			if (formulaInfo.getSourceInfoOid().contains("compensation_plan"))
				formulaRequest.setTransType("plan");
			else if (formulaInfo.getSourceInfoOid().contains("cmpste_frmla"))
				formulaRequest.setTransType("formula");
			else if (formulaInfo.getSourceInfoOid().contains("frmla_tmplte"))
				formulaRequest.setTransType("template");
		} else {
			formulaRequest.setTransType("template");
		}
		formulaRequest.setTransSubType("open");

		request.setFormulaRequest(formulaRequest);
		try {
			// Invoke Formula Builder Web Service
			FormulaBuilder response = (FormulaBuilder) getStub().process(request);
			if (response != null && response.getFormulaResponse() != null) {
				if (response.getFormulaResponse().getError_message() != null) {
					FacesUtils.addErrorMessage(response.getFormulaResponse().getError_message());
				} else if (response.getFormulaResponse().getFormulaReturn() != null
						&& response.getFormulaResponse().getFormulaReturn().getFormula() != null) {
					resolveFormulaVariables(response.getFormulaResponse().getFormulaReturn().getFormula());
					return response.getFormulaResponse().getFormulaReturn().getFormula();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
		}
		return null;
	}
	
	/**
	 * Mark all the variables of an existing Main formula and all its sub formulas
	 * as resolved.
	 * 
	 * @param formula
	 */
	 private void resolveFormulaVariables(Formula formula) {
		 FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
		 // All the variables of an existing main formula and all its sub formulas should be resolved.
		 // But all the variables of an existing template and all its sub formulas
		 // could not be resolved, so skipping the template variables.
		 if (!(formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_TABLE)) {
			 
			 if (formula.getVariable() != null && formula.getVariable().getVariable_data() != null) {
					for (int i = 0; i < formula.getVariable().getVariable_data().length; i++) {
						FormulaVariableData varData = formula.getVariable().getVariable_data()[i];
						if (varData.getEval_meth() != null 
								&& (varData.getEval_meth().equals("eval_field_single") 
										|| varData.getEval_meth().equals("eval_mthd_single"))
								&& (varData.getDomainList() == null
										|| varData.getDomainList().getClassname() == null) 
								&& varData.getDefaultValues() != null 
								&& varData.getDefaultValues().getDefaultValue() != null)
							varData.setResolved(FormulaBuilderGeneralCustomBackingBean.PARTIALLYRESOLVED);
						else
							varData.setResolved(FormulaBuilderGeneralCustomBackingBean.RESOLVED);
						if (varData.getFormula() != null) {
							if (varData.getTable_oid() != null) {
								// First check for the Formulas on the assigned table.
								if (varData.getFormula().getFormulaData() != null) {
									for (int j = 0; j < varData.getFormula().getFormulaData().length; j++) {
										if (varData.getFormula().getFormulaData()[j] != null)
											resolveFormulaVariables(varData.getFormula().getFormulaData()[j]);
									}
								}
							} else // Check for the assigned Formula.
								resolveFormulaVariables(varData.getFormula());
						}
					}
				}
		 }
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void tableSearchResultSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		selectedTableData = getTableSearchResultSelectedObject();
		if (selectedTableData != null) {
			if (formulaVariableData != null && !formulaVariableData.isEmpty())
				formulaVariableData.clear();
			TableData tableData = fetchTableColumns(selectedTableData.getOid());
			tableReturnValues = tableData.getReturnValueList();
			
			for (TableAccessCriteria criteria : tableData.getCriteriaList()) {
				FormulaVariableData data = (FormulaVariableData) getBean("formulaVariableData");
				data.setLabel(criteria.getLabel());
				data.setType(criteria.getType());
				formulaVariableData.add(data);
			}
			// Clear any row if selected earlier.
			setFormulaVariableDataSelectedRows("");
			newFormulaDisabled = true;
			assignFormulaDisabled = true;
		}
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "FORMULA_ASSIGNTABLE");
	}	
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void formulaVariableDataSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		selectedVariableData = getFormulaVariableDataSelectedObject();
		newFormulaDisabled = false;
		assignFormulaDisabled = false;
	}	
	
	/**
	 * Respond to a click on the <em>Search</em> button.
	 */
	public void search() {
		// Clear any row if selected earlier.
		setTableSearchResultSelectedRows("");
		setFormulaVariableDataSelectedRows("");
		// First clear the existing search data, if any.
		tableSearchResult.clear();
		formulaVariableData.clear();
		if (validateSearch()) {
			fetchTableSearchData(tableId, tableName);
		}
	}
	
	/**
	 * Validate search functionality
	 * 
	 * @return boolean to indicate whether validation is successful or not
	 */
	private boolean validateSearch() {
		
		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}
	
	/**
	 * Fetch the input data for Table Search
	 * 
	 * @throws WebServiceException
	 */
	private void fetchTableSearchData(String id, String label) {
		
		TableManagement request = (TableManagement) getBean("tableManagement");

		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		TableInfo tableInfo = (TableInfo) getBean("tableInfo");
		tableInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		
		if (id != null)
			tableInfo.setSourceInfoId(id.trim());
		
		if (label != null)
			tableInfo.setSourceInfoName(label.trim());
		
		TableRequest tableRequest = (TableRequest) getBean("tableRequest");
		tableRequest.setSourceInfo(tableInfo);
		tableRequest.setTransRefGUID("TableMgmt");
		tableRequest.setTransType("search");
		tableRequest.setTransSubType("search");
		request.setTableRequest(tableRequest);
		try {
			// Invoke Table Management Search Web Service
			TableManagement response = (TableManagement) getStub().process(request);
			if (response != null && response.getTableResponse() != null) {
				if(response.getTableResponse().getTableResults() != null) {
					tableSearchResult.addAll(Arrays.asList(response.getTableResponse().getTableResults().getTableSearchResults()));
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_table"));
				}
			} else {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		} 
	}
	
	/**
	 * Fetch the Table columns Information
	 * 
	 * @param tableOid
	 *            Oid of the Table whose information needs to be fetched.
	 * @throws WebServiceException
	 */
	private TableData fetchTableColumns(String tableOid) {

		TableManagement request = (TableManagement) getBean("tableManagement");
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		TableInfo tableInfo = (TableInfo) getBean("tableInfo");
		tableInfo.setSourceInfoDate(DateHelper.toFormattedNumericString0s9s(new Date()));
		tableInfo.setSourceInfoOid(tableOid);
		
		TableRequest tableRequest = (TableRequest) getBean("tableRequest");
		tableRequest.setSourceInfo(tableInfo);
		tableRequest.setTransRefGUID("TableMgmt");
		tableRequest.setTransType("open");
		tableRequest.setTransSubType("open");
		request.setTableRequest(tableRequest);
		try {
			// Invoke Table Management Open Web Service
			TableManagement response = (TableManagement) getStub().process(request);
			if (response != null && response.getTableResponse() != null && response.getTableResponse().getTableResults() != null) {
				return response.getTableResponse().getTableResults();
			} else {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			}
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		} 
		return null;
	}
	
	/**
	 * Build list of choices for tableReturnValueLabel.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getTableReturnValueLabelOptions() {
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		if (tableReturnValues != null) {
			for (TableReturnValue values : tableReturnValues) {
				selectItemsList.add(new SelectItem(values.getLabel(), values.getLabel()));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Returns the data model for the formulaVariableData table.
	 * 
	 * @return the data model for the formulaVariableData table.
	 */
	public List getFormulaVariableDataTableModel() {
		List valuesBO = getFormulaVariableData();

		// Build a new list so sorting doesn't affect business object.
		formulaVariableDataTableModel = new ArrayList();
		if (valuesBO != null)
			for (int i = 0; i < valuesBO.size(); i++) {
				formulaVariableDataTableModel.add(valuesBO.get(i));
			}
		// Sort list
		formulaVariableDataSorter.sort(formulaVariableDataTableModel);

		return formulaVariableDataTableModel;
	}
	
	/**
	 * Respond to a click on the <em>New Formula</em> button. Navigate to
	 * Formula General page.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws CloneNotSupportedException
	 */
	public String newFormula() throws CloneNotSupportedException {
		savePageState();
		FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
		String parentFormulaId = formulaSessData.getCurrentFormulaId();
		Formula formula = (Formula) getBean("formula");
		formula.setId(generateTempUniqueFormulaId());
		// Set the default Formula name.
		if (selectedTableData != null && selectedVariableData != null)
			formula.setLabel(selectedTableData.getTableID() + "->" + selectedVariableData.getLabel());
		
		formula.setVariable((FormulaVariable) getBean("formulaVariable"));
		// Set the Id of the new sub formula as the current Formula Id.
		formulaSessData.setCurrentFormulaId(formula.getId());
		FormulaState formulaState = new FormulaState();
		formulaState.setEventAssociated(FormulaBuilderSessionData.ASSIGN_NEW_FORMULA_TO_TABLE);
		// Get the Formula Return from the cached state of the Parent Formula.
		formulaState.setFormulaReturn(formulaSessData.getFormulaState(parentFormulaId).getFormulaReturn());
		formulaState.setFormula(formula);
		formulaState.setOriginalFormula(null); // since this is new formula.
		formulaState.setParentFormulaId(parentFormulaId);
		formulaSessData.cacheFormulaState(formulaSessData.getCurrentFormulaId(), formulaState);
		formulaSessData.setEventTriggered(FormulaBuilderSessionData.ASSIGN_NEW_FORMULA_TO_TABLE);
		return "FORMULA_GENERAL";
	}
	
	/**
	 * Respond to a click on the <em>View Formula</em> button. Navigate to
	 * Formula General page.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws CloneNotSupportedException 
	 */
	public String viewFormula() throws CloneNotSupportedException {
		// View the formula attached to Access Criteria Variable.
		if (selectedVariableData != null && selectedVariableData.getAssignedFormulaLabel() != null) {
			savePageState();
			FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
			String parentFormulaId = formulaSessData.getCurrentFormulaId();
			// Set the Id of the existing Sub Formula as the current Formula Id.
			formulaSessData.setCurrentFormulaId(selectedVariableData.getFormula().getId());
			if (formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()) == null) {
				FormulaState formulaState = new FormulaState();
				formulaState.setEventAssociated(FormulaBuilderSessionData.VIEW_TABLE_FORMULA);
				// Get the Formula Return from the cached state of the Parent Formula.
				formulaState.setFormulaReturn(formulaSessData.getFormulaState(parentFormulaId).getFormulaReturn());
				formulaState.setFormula(selectedVariableData.getFormula());
				formulaState.setOriginalFormula((Formula)formulaState.getFormula().clone());
				formulaState.setParentFormulaId(parentFormulaId);
				formulaSessData.cacheFormulaState(formulaSessData.getCurrentFormulaId(), formulaState);
			} else {
				FormulaState formulaState = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
				// Set the current Formula's State as the Original State before
				// navigating to view the Formula.
				formulaState.setOriginalFormula((Formula) formulaState.getFormula().clone());
				formulaState.setStateChange(false);
			}
			formulaSessData.setEventTriggered(FormulaBuilderSessionData.VIEW_TABLE_FORMULA);
			return "FORMULA_GENERAL";
		}
		return null;
	}
	
	/**
	 * Respond to a click on the <em>Assign Formula</em> button. Navigate to
	 * Formula Search page.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String assignFormula() {
		savePageState();
		((BWSessionData)getSessionData()).getFormulaSessionData().setEventTriggered(FormulaBuilderSessionData.ASSIGN_EXISTING_FORMULA_TO_TABLE);
		return "FORMULA_SEARCH";
	}
	
	/**
	 * Setting the current Page State before navigating to some other page so
	 * that the saved state could be restored later on returning back.
	 */
	private void savePageState() {
		Map<String, Object> pageState = new HashMap<String, Object>();
		pageState.put("tableSearchResults", getTableSearchResult());
		pageState.put("tableAccessCriterias", getFormulaVariableData());
		pageState.put("selectedTableRowIndex", getTableSearchResultSelectedRows());
		pageState.put("selectedTableData", selectedTableData);
		pageState.put("selectedTablePage", getTableSearchResultDataScrollerPage());
		pageState.put("selectedAccessCriteriaRowIndex", getFormulaVariableDataSelectedRows());
		pageState.put("selectedAccessCriteriaRow", getFormulaVariableDataSelectedObject());
		pageState.put("selectedAccessCriteriaPage", getFormulaVariableDataDataScrollerPage());
		pageState.put("tableReturnValues", tableReturnValues);
		pageState.put("tableId", tableId);
		pageState.put("tableName", tableName);
		pageState.put("fieldChangeInd", Boolean.valueOf(getFieldChangeInd()));	
		pageState.put("tableState", FacesContext.getCurrentInstance().getViewRoot().
				findComponent("mainform").findComponent("TableSearchResult").saveState(FacesContext.getCurrentInstance()));	
		FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
		formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()).setTableViewState(pageState);
	}
	
	/**
	 * Restores the page state.
	 */
	private void restorePageState() {
		// Retrieve the Page State.
		FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
		Map pageState = (HashMap)(formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()).getTableViewState());
		tableId =  (String) pageState.get("tableId");
		tableName =  (String) pageState.get("tableName");
		tableSearchResult = (List) pageState.get("tableSearchResults");
		formulaVariableData = (List) pageState.get("tableAccessCriterias");
		tableReturnValues = (TableReturnValue[]) pageState.get("tableReturnValues");
		setTableSearchResultSelectedRows((String) pageState.get("selectedTableRowIndex"));
		setFormulaVariableDataSelectedRows((String) pageState.get("selectedAccessCriteriaRowIndex"));
		selectedVariableData =  (FormulaVariableData)pageState.get("selectedAccessCriteriaRow");
		selectedTableData = (TableSearchResult) pageState.get("selectedTableData");
		fieldChangeInd = (Boolean) pageState.get("fieldChangeInd");
		setTableSearchResultDataScrollerPage((Integer) pageState.get("selectedTablePage"));
		setFormulaVariableDataDataScrollerPage((Integer) pageState.get("selectedAccessCriteriaPage"));
		FacesContext.getCurrentInstance().getViewRoot().findComponent("mainform").
			findComponent("TableSearchResult").restoreState(FacesContext.getCurrentInstance(), pageState.get("tableState"));
	}
	
	/**
	 * Validates on clicking the Save button.
	 * 
	 * @return <code>true</code>if the validation is successful, otherwise
	 *         <code>false</code>.
	 */
	private boolean validateOnSave() {
		
		if (formulaVariableData != null) {
			for (int i = 0; i < formulaVariableData.size(); i++)
				if (formulaVariableData.get(i).getFormula() != null && formulaVariableData.get(i).getFormula().getVariable() != null) {
					if (checkForUnresolvedVariables(formulaVariableData.get(i).getFormula().getVariable().getVariable_data()))
						FacesUtils.addErrorMessage(errorUtil.getMessage(
								"unresolved_variables", formulaVariableData.get(i).getFormula().getLabel()));
				}
		} 
		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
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
				if (varDataObj.getResolved() == null || varDataObj.getResolved().equals("")
						|| varDataObj.getResolved().equalsIgnoreCase(FormulaBuilderGeneralCustomBackingBean.UNRESOLVED)) {
					unResolvedVars = true;
					break;
				}
			}
		}
		return unResolvedVars;
	}
	
	/**
	 * Respond to a click on the <em>OK</em> button.Saves all the changes and
	 * navigate back to the General Page.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String save() {
		
		if (!validateOnSave())
			return null;
		
		FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
		FormulaState state = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()); 
		// Set the selected Table's Oid to the variable selected in the General Page.
		state.getSelectedVariable().setTable_oid(selectedTableData.getOid());
		if (formulaVariableData != null && formulaVariableData.size() > 0) {
			Formula formulas[] = new Formula[formulaVariableData.size()];
			for (int i = 0; i < formulaVariableData.size(); i++)
				formulas[i] = formulaVariableData.get(i).getFormula();
			// Set all the Formulas, to the variable selected in the General
			// Page, assigned to all the Access Criteria of the selected Table.
			Formula newFormula = new Formula();
			newFormula.setFormulaData(formulas);
			state.getSelectedVariable().setFormula(newFormula);
			state.getSelectedVariable().setItem_type("table");
			state.getSelectedVariable().setEval_meth("eval_table");
			state.getSelectedVariable().setResolved(FormulaBuilderGeneralCustomBackingBean.RESOLVED);
			state.getSelectedVariable().setDescription("Table->"+state.getSelectedVariable().getId());
			// Set the Code object of the selected variable.
			FormulaVariableVariable_dataCode code = state.getSelectedVariable().getCode2();
			if (code == null) {
				code = (FormulaVariableVariable_dataCode) getBean("formulaVariableVariable_dataCode");
				state.getSelectedVariable().setCode2(code);
			}
			code.setTableType("tbls");
			code.setTableID(selectedTableData.getTableID());
			if (formulaVariableData != null && formulaVariableData.size() > 0)
				code.setCritnum(Integer.valueOf(formulaVariableData.size()).toString());
			
			code.setCriteria(new CodeListCrit[formulas.length]);
			for (int i = 0; i < formulas.length; i++) {
				CodeListCrit codeCriteria = new CodeListCrit();
				codeCriteria.setCriteria1("nf");
				String formulaId = null;
				if (formulas[i].getId() != null
						&& formulas[i].getId().contains(FormulaBuilderGeneralCustomBackingBean.NEW_FORMULA))
					formulaId = "formula";
				else
					formulaId = formulas[i].getId();
				codeCriteria.setCriteria2(new Criteria2());
				codeCriteria.getCriteria2().setId(formulaId);
				code.getCriteria()[i] = codeCriteria;
			}
			resetVariableCodeFields(code);
			
		}
		
		// Set change indicator to true to indicate that the Formula data is changed.
		state.getFormulaReturn().setChangeIndicator(true);
		// Set state change to true to indicate that the current Formula data is changed.
		state.setStateChange(true);
		formulaSessData.setEventTriggered(FormulaBuilderSessionData.SAVE_OR_CANCEL_TABLE);
		return "FORMULA_GENERAL";
	}
	
	/**
	 * Reset all the fields of the Variable code which are not required for the
	 * Table.
	 * 
	 * @param code
	 *            Object of the Variable Code.
	 */
	private void resetVariableCodeFields(FormulaVariableVariable_dataCode code) {
		code.setType(null);
		code.setId(null);
		code.setMeth_name(null);
		code.setParameters(null);
		code.setCodeline(null);
		code.setInput(null);
		code.setOutput(null);
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Cancels all the changes
	 * and navigate back to the General Page.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String cancel() {
		((BWSessionData) getSessionData()).getFormulaSessionData()
				.setEventTriggered(FormulaBuilderSessionData.SAVE_OR_CANCEL_TABLE);
		return "FORMULA_GENERAL";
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
	 * @return the saveBtnRendered
	 */
	public boolean isSaveDisabled() {
		boolean isDisabled = false;
		if (formulaVariableData != null && formulaVariableData.size() > 0) {
			for (int i = 0; i < formulaVariableData.size(); i++)
				if (formulaVariableData.get(i).getFormula() == null) {
					isDisabled = true;
					break;
				}
		} else
			isDisabled = true;
		
		if(!isDisabled && fieldChangeInd)
			return false;
		else 
			return true;
	}
	
	/**
	 * @return the closeBtnRendered
	 */
	public boolean isCancelDisabled() {
		return false;
	}
}
