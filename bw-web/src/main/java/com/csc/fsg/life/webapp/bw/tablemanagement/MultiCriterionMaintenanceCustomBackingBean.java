
package com.csc.fsg.life.webapp.bw.tablemanagement;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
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
import com.csc.fsg.life.bw.tablemanagement.bo.AccessCriteriaInfo;
import com.csc.fsg.life.bw.tablemanagement.bo.ReturnValueInfo;
import com.csc.fsg.life.bw.tablemanagement.bo.TableAccessCriteria;
import com.csc.fsg.life.bw.tablemanagement.bo.TableData;
import com.csc.fsg.life.bw.tablemanagement.bo.TableInfo;
import com.csc.fsg.life.bw.tablemanagement.bo.TableManagement;
import com.csc.fsg.life.bw.tablemanagement.bo.TableRequest;
import com.csc.fsg.life.bw.tablemanagement.bo.TableReturnValue;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/*Modifications: T0180, PPLUSDEV-4826 */

public class MultiCriterionMaintenanceCustomBackingBean extends
		MultiCriterionMaintenanceBackingBean {

	private FacesErrorUtil errorUtil = null;
	private TableData tableData = null;
	
	private static final String OPERATION_ADD = "Add";
	private static final String OPERATION_REFRESH = "Refresh";
	private static final String OPERATION_REMOVE = "Remove";
	private static final String OPERATION_UPDATE = "Update";
	
	/**
	 * Default constructor.
	 */
	public MultiCriterionMaintenanceCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.bw.tablemanagement.MultiCriterionMaintenanceCustom");
	}
	
	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (!isInitialized()) {
			super.init();
			BWSessionData sessionData = (BWSessionData) getSessionData();
			fetchTableColumns(((BWUserContext) sessionData.getUserContext()).getTableData().getTableOid());
			
			setTableId(tableData.getCode());
			setTableIdName(tableData.getLabel());
			try {
				setCreationDate(DateHelper.parseDate0s9s(tableData.getEffectiveDate(), "yyyyMMdd"));
				setEndDate(DateHelper.parseDate0s9s(tableData.getEndDate(), "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
			if(tableData.getCriteriaList() != null && tableData.getCriteriaList().length > 0) {
				tableAccessCriteria.addAll(Arrays.asList(tableData.getCriteriaList()));
			}
			if(tableData.getReturnValueList() != null && tableData.getReturnValueList().length > 0) {
				tableReturnValue.addAll(Arrays.asList(tableData.getReturnValueList()));
			}
			if(tableAccessCriteria.size() > 0 && tableReturnValue.size() > 0) {
				setPageMode("ViewOnly");
			}
		}
	}
	
	/**
	 * Fetch the Table columns Information
	 * 
	 * @param tableOid
	 * @throws WebServiceException
	 */
	private void fetchTableColumns(String tableOid) throws WebServiceException {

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
				tableData = response.getTableResponse().getTableResults();
			} else {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			}
			setFieldChangeInd(false);
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebServiceException(e.getMessage());
		} catch (Throwable e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Build list of choices for accessCriteriaType.
	 * @return the list of choices.
	 */
	@Override
	public List<SelectItem> getAccessCriteriaTypeOptions() {
		return getColumnTypeOptions();
	}
	
	/**
	 * Build list of choices for sampling.
	 * @return the list of choices.
	 */
	@Override
	public List<SelectItem> getSamplingOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// create a JSF select item for each value
		selectItemsList.add(new SelectItem("dscrt1", "Discrete"));
		selectItemsList.add(new SelectItem("cnt2", "Continuous"));
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for returnedValueType.
	 * @return the list of choices.
	 */
	@Override
	public List<SelectItem> getReturnedValueTypeOptions() {
		return getColumnTypeOptions();
	}
	
	/**
	 * Build list of choices for Column Type.
	 * @return the list of choices.
	 */
	private List<SelectItem> getColumnTypeOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// create a JSF select item for each value
		selectItemsList.add(new SelectItem("Integer", "Integer"));
		selectItemsList.add(new SelectItem("Real", "Real"));
		selectItemsList.add(new SelectItem("Date", "Date"));
		selectItemsList.add(new SelectItem("String", "String"));
		return selectItemsList;
	}
	
	/**
	 * Respond to a click on the <em>Add Access Criteria</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processAddAccessCriteria() {
		resetAccessCriteriaFields();
		setOperationAccessCriteria(OPERATION_ADD);
		
		//Set Default values
		setSampling("cnt2");
		setAccessCriteriaType("Integer");
		setFieldChangeInd(true);
		setTableAccessCriteriaSelectedRows("");
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Respond to a click on the <em>Remove Access Criteria</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processRemoveAccessCriteria() {
		
		TableAccessCriteria selectedAccessCriteria = getTableAccessCriteriaSelectedObject();
		if(selectedAccessCriteria == null) {
			FacesUtils.addErrorMessage("Select");
			return;
		}
		if(tableAccessCriteria != null) {
			Iterator<TableAccessCriteria> iter = tableAccessCriteria.iterator();
			while(iter.hasNext()) {
				TableAccessCriteria accessCriteria = iter.next();
				if(accessCriteria.equals(selectedAccessCriteria)) {
					iter.remove();
					break;
				}
			}
		}
		resetAccessCriteriaFields();
		setOperationAccessCriteria(OPERATION_REMOVE);
		setTableAccessCriteriaSelectedRows("");
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Respond to a click on the <em>Refresh Access Criteria</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processRefreshAccessCriteria() {
		
		if(validateOnRefreshAccessCriteria()) {
			
			TableAccessCriteria accessCriteria = null;
			
			if(getOperationAccessCriteria().equals(OPERATION_ADD)) {
				accessCriteria = new TableAccessCriteria();
			} else if(getOperationAccessCriteria().equals(OPERATION_UPDATE)) {
				accessCriteria = getTableAccessCriteriaSelectedObject();
			}
			
			accessCriteria.setType(getAccessCriteriaType());
			accessCriteria.setLabel(getAccessCriteriaLabel().toUpperCase());
			if(getAccessCriteriaIntegerPart() != null) {
				accessCriteria.setInteger(getAccessCriteriaIntegerPart().toString());
			}
			if(getAccessCriteriaDecimalPart() != null) {
				accessCriteria.setDecimal(getAccessCriteriaDecimalPart().toString());
			}
			if(getAccessCriteriaLength() != null) {
				accessCriteria.setLength(getAccessCriteriaLength().toString());
			}
			if(getAccessCriteriaUnit() != null) {
				accessCriteria.setUnit(getAccessCriteriaUnit().toString());
			}
			if(getAccessCriteriaRatio() != null) {
				accessCriteria.setRatio(getAccessCriteriaRatio().toString());
			}
			accessCriteria.setSampling(getSampling());
			
			if(getAccessCriteriaType().equalsIgnoreCase("Date")) {
				accessCriteria.setFrom(DateHelper.toFormattedNumericString0s9s(getFromDate()));
				if(getToDate() != null && !getToDate().equals(""))
					accessCriteria.setTo(DateHelper.toFormattedNumericString0s9s(getToDate()));
				else
					accessCriteria.setTo("99999999");
			} else {
				accessCriteria.setFrom(getFrom());
				accessCriteria.setTo(getTo());
			}
			if(getOperationAccessCriteria().equals(OPERATION_ADD)) {
				tableAccessCriteria.add(accessCriteria);
			}
			
			resetAccessCriteriaFields();
			setOperationAccessCriteria(OPERATION_REFRESH);
			setTableAccessCriteriaSelectedRows("");
		}
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Reset all the Access Criteria Fields to null
	 */
	private void resetAccessCriteriaFields() {
		setAccessCriteriaDecimalPart(null);
		setAccessCriteriaIntegerPart(null);
		setAccessCriteriaLabel(null);
		setAccessCriteriaLength(null);
		setAccessCriteriaRatio(null);
		setAccessCriteriaType(null);
		setAccessCriteriaUnit(null);
		setFrom(null);
		setTo(null);
		setFromDate(null);
		setToDate(null);
		setValidationStatus("");
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void tableAccessCriteriaSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		// First clear all the fields populated on previous selection, if any.
		resetAccessCriteriaFields();
		if (getTableAccessCriteriaSelectedObject() != null) {
			
			setAccessCriteriaType(getTableAccessCriteriaSelectedObject().getType());
			setAccessCriteriaLabel(getTableAccessCriteriaSelectedObject().getLabel());
			
			if(getTableAccessCriteriaSelectedObject().getDecimal() != null && !getTableAccessCriteriaSelectedObject().getDecimal().trim().equals("")) {
				setAccessCriteriaDecimalPart(new Long(getTableAccessCriteriaSelectedObject().getDecimal()));
			}
			if(getTableAccessCriteriaSelectedObject().getInteger() != null && !getTableAccessCriteriaSelectedObject().getInteger().trim().equals("")) {
				setAccessCriteriaIntegerPart(new Long(getTableAccessCriteriaSelectedObject().getInteger()));
			}
			if(getTableAccessCriteriaSelectedObject().getLength() != null && !getTableAccessCriteriaSelectedObject().getLength().trim().equals("")) {
				setAccessCriteriaLength(new Long(getTableAccessCriteriaSelectedObject().getLength()));
			}
			if(getTableAccessCriteriaSelectedObject().getRatio() != null && !getTableAccessCriteriaSelectedObject().getRatio().trim().equals("")) {
				setAccessCriteriaRatio(new Double(getTableAccessCriteriaSelectedObject().getRatio()));
			}
			if(getTableAccessCriteriaSelectedObject().getUnit() != null && !getTableAccessCriteriaSelectedObject().getUnit().trim().equals("")) {
				setAccessCriteriaUnit(getTableAccessCriteriaSelectedObject().getUnit());
			}
			if(getTableAccessCriteriaSelectedObject().getSampling() != null) {
				setSampling(getTableAccessCriteriaSelectedObject().getSampling());
				if(getSampling() != null && getSampling().equalsIgnoreCase("Continuous"))
					setSampling("cnt2");
				else if(getSampling() != null && getSampling().equalsIgnoreCase("Discrete"))
					setSampling("dscrt1");
			}
			
			if(getAccessCriteriaType() != null && getAccessCriteriaType().equalsIgnoreCase("Date")) {
				try {
					setFromDate(DateHelper.parseDate0s9s(getTableAccessCriteriaSelectedObject().getFrom(), "yyyyMMdd"));
					if(getTableAccessCriteriaSelectedObject().getTo() != null && !getTableAccessCriteriaSelectedObject().getTo().equals(""))
						setToDate(DateHelper.parseDate0s9s(getTableAccessCriteriaSelectedObject().getTo(), "yyyyMMdd"));
				} catch (ParseException e) {
					e.printStackTrace();
				}
			} else {
				setFrom(getTableAccessCriteriaSelectedObject().getFrom());
				setTo(getTableAccessCriteriaSelectedObject().getTo());
			}
			
		}

		setOperationAccessCriteria(OPERATION_UPDATE);
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null,
						"MULTICRITERIONMAINTENANCE");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Respond to a click on the <em>Add Returned Value</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processAddReturnedValue() {
		
		resetReturnedValueFields();
		setOperationReturnedValue(OPERATION_ADD);
		setReturnedValueType("Real");
		setFieldChangeInd(true);
		setTableReturnValueSelectedRows("");
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Respond to a click on the <em>Remove Returned Value</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processRemoveReturnedValue() {
		
		TableReturnValue selectedReturnValue = getTableReturnValueSelectedObject();
		if(selectedReturnValue == null) {
			FacesUtils.addErrorMessage("Select");
			return;
		}
		if(tableReturnValue != null) {
			Iterator<TableReturnValue> it = tableReturnValue.iterator();
			while(it.hasNext()) {
				TableReturnValue returnValue = it.next();
				if(returnValue.equals(selectedReturnValue)) {
					it.remove();
					break;
				}
			}
			
		}
		resetReturnedValueFields();
		setOperationReturnedValue(OPERATION_REMOVE);
		setTableReturnValueSelectedRows("");
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Respond to a click on the <em>Refresh Returned Value</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processRefreshReturnedValue() {
		
		setValidationStatus("");
		if(validateOnRefreshReturnedValue()) {
			
			TableReturnValue returnValue = null;
			
			if(getOperationReturnedValue().equals(OPERATION_ADD)) {
				returnValue = new TableReturnValue();
			} else if(getOperationReturnedValue().equals(OPERATION_UPDATE)) {
				returnValue = getTableReturnValueSelectedObject();
			}
			
			returnValue.setType(getReturnedValueType());
			returnValue.setLabel(getReturnedValueLabel().toUpperCase());
			
			if(getReturnedValueIntegerPart() != null) {
				returnValue.setInteger(getReturnedValueIntegerPart().toString());
			}
			if(getReturnedValueDecimalPart() != null) {
				returnValue.setDecimal(getReturnedValueDecimalPart().toString());
			}
			if(getReturnedValueLength() != null) {
				returnValue.setLength(getReturnedValueLength().toString());
			}
			if(getReturnedValueUnit() != null) {
				returnValue.setUnit(getReturnedValueUnit().toString());
			}
			if(getReturnedValueRatio() != null) {
				returnValue.setRatio(getReturnedValueRatio().toString());
			}
			
			if(getOperationReturnedValue().equals(OPERATION_ADD)) {
				tableReturnValue.add(returnValue);
			}
			
			resetReturnedValueFields();
			setOperationReturnedValue(OPERATION_REFRESH);
			setTableReturnValueSelectedRows("");
		}

		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Reset all the Returned Value Fields to null
	 */
	private void resetReturnedValueFields() {
		setReturnedValueDecimalPart(null);
		setReturnedValueIntegerPart(null);
		setReturnedValueLabel(null);
		setReturnedValueLength(null);
		setReturnedValueRatio(null);
		setReturnedValueType(null);
		setReturnedValueUnit(null);
		setValidationStatus("");
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void tableReturnValueSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		// First clear all the fields populated on previous selection, if any.
		resetReturnedValueFields();
		
		if (getTableReturnValueSelectedObject() != null) {
			
			setReturnedValueType(getTableReturnValueSelectedObject().getType());
			setReturnedValueLabel(getTableReturnValueSelectedObject().getLabel());
			
			if(getTableReturnValueSelectedObject().getDecimal() != null && !getTableReturnValueSelectedObject().getDecimal().trim().equals("")) {
				setReturnedValueDecimalPart(new Long(getTableReturnValueSelectedObject().getDecimal()));
			}
			if(getTableReturnValueSelectedObject().getInteger() != null && !getTableReturnValueSelectedObject().getInteger().trim().equals("")) {
				setReturnedValueIntegerPart(new Long(getTableReturnValueSelectedObject().getInteger()));
			}
			if(getTableReturnValueSelectedObject().getLength() != null && !getTableReturnValueSelectedObject().getLength().trim().equals("")) {
				setReturnedValueLength(new Long(getTableReturnValueSelectedObject().getLength()));
			}
			if(getTableReturnValueSelectedObject().getRatio() != null && !getTableReturnValueSelectedObject().getRatio().trim().equals("")) {
				setReturnedValueRatio(new Double(getTableReturnValueSelectedObject().getRatio()));
			}
			if(getTableReturnValueSelectedObject().getUnit() != null && !getTableReturnValueSelectedObject().getUnit().trim().equals("")) {
				setReturnedValueUnit(getTableReturnValueSelectedObject().getUnit());
			}
		}

		setOperationReturnedValue(OPERATION_UPDATE);
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null,
						"MULTICRITERIONMAINTENANCE");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	public void processDelete() throws WebServiceException{
		BWSessionData sessionData = (BWSessionData) getSessionData();
		TableManagement request = (TableManagement) getBean("tableManagement");

		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);

		TableInfo tableInfo = (TableInfo) getBean("tableInfo");
		
		tableInfo.setSourceInfoOid(((BWUserContext) sessionData.getUserContext()).getTableData().getTableOid());
		tableInfo.setSourceInfoDate(tableData.getEffectiveDate());
		tableInfo.setSourceInfoLabel(getTableIdName().toUpperCase());
		if(getEndDate() == null || getEndDate().equals(""))
			tableInfo.setSourceInfoEndDate("99999999");
		else
			tableInfo.setSourceInfoEndDate(DateHelper.toFormattedNumericString0s9s(getEndDate()));
		
		TableRequest tableRequest = (TableRequest) getBean("tableRequest");
		tableRequest.setSourceInfo(tableInfo);
		tableRequest.setTransRefGUID("TableMgmt");
		tableRequest.setTransType("delete");
		tableRequest.setTransSubType("modify");
		request.setTableRequest(tableRequest);
		
		try {
			// Invoke Table Management Create Web Service
			TableManagement response = (TableManagement) getStub().process(request);
			if (response != null && response.getTableResponse() != null && response.getTableResponse().getTableResults() != null) {
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("MultiCriterionMaintenanceBackingBean");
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
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit() throws WebServiceException {
		
			if(!validateOnSubmit()) {
				return "MULTICRITERIONMAINTENANCE";
			}
			
			BWSessionData sessionData = (BWSessionData) getSessionData();
			TableManagement request = (TableManagement) getBean("tableManagement");

			UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
			request.setUserAuthRequest(userAuthRequest);

			TableInfo tableInfo = (TableInfo) getBean("tableInfo");
			
			tableInfo.setSourceInfoOid(((BWUserContext) sessionData.getUserContext()).getTableData().getTableOid());
			tableInfo.setSourceInfoDate(tableData.getEffectiveDate());
			tableInfo.setSourceInfoLabel(getTableIdName().toUpperCase());
			if(getEndDate() == null || getEndDate().equals(""))
				tableInfo.setSourceInfoEndDate("99999999");
			else
				tableInfo.setSourceInfoEndDate(DateHelper.toFormattedNumericString0s9s(getEndDate()));
			
			if(tableAccessCriteria != null) {
				AccessCriteriaInfo[] accessCriterias = new AccessCriteriaInfo[tableAccessCriteria.size()];
				for (int i = 0; i < tableAccessCriteria.size(); i++) {
					TableAccessCriteria accessCriteria = (TableAccessCriteria)tableAccessCriteria.get(i);
					AccessCriteriaInfo accessCriteriaInfo = new AccessCriteriaInfo();
					accessCriteriaInfo.setType(accessCriteria.getType());
					accessCriteriaInfo.setLabel(accessCriteria.getLabel());
					accessCriteriaInfo.setInteger(accessCriteria.getInteger());
					accessCriteriaInfo.setDecimal(accessCriteria.getDecimal());
					accessCriteriaInfo.setLength(accessCriteria.getLength());
					accessCriteriaInfo.setUnit(accessCriteria.getUnit());
					accessCriteriaInfo.setRatio(accessCriteria.getRatio());
					accessCriteriaInfo.setSampling(accessCriteria.getSampling());
					
					if(accessCriteria.getUnit() != null && !accessCriteria.getUnit().equals("")) {
						accessCriteriaInfo.setFrom(accessCriteria.getFrom().replace(accessCriteria.getUnit(), ""));
						accessCriteriaInfo.setTo(accessCriteria.getTo().replace(accessCriteria.getUnit(), ""));
					} else {
						accessCriteriaInfo.setFrom(accessCriteria.getFrom());
						accessCriteriaInfo.setTo(accessCriteria.getTo());
					}
					accessCriterias[i] = accessCriteriaInfo;
				}
				tableInfo.setAccessCriterias(accessCriterias);
			}
			
			if(tableReturnValue != null) {
				ReturnValueInfo[] returnValues = new ReturnValueInfo[tableReturnValue.size()];
				for (int i = 0; i < tableReturnValue.size(); i++) {
					TableReturnValue returnValue = (TableReturnValue)tableReturnValue.get(i);
					ReturnValueInfo returnValueInfo = new ReturnValueInfo();
					returnValueInfo.setType(returnValue.getType());
					returnValueInfo.setLabel(returnValue.getLabel());
					returnValueInfo.setInteger(returnValue.getInteger());
					returnValueInfo.setDecimal(returnValue.getDecimal());
					returnValueInfo.setLength(returnValue.getLength());
					returnValueInfo.setUnit(returnValue.getUnit());
					returnValueInfo.setRatio(returnValue.getRatio());
					
					returnValues[i] = returnValueInfo;
				}
				tableInfo.setReturnValues(returnValues);
			}
			
			TableRequest tableRequest = (TableRequest) getBean("tableRequest");
			tableRequest.setSourceInfo(tableInfo);
			tableRequest.setTransRefGUID("TableMgmt");
			tableRequest.setTransType("create2");
			tableRequest.setTransSubType("create");
			request.setTableRequest(tableRequest);
			try {
				// Invoke Table Management Create Web Service
				TableManagement response = (TableManagement) getStub().process(request);
				if (response != null && response.getTableResponse() != null && response.getTableResponse().getTableResults() != null) {
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					FacesUtils.resetManagedBean("MultiCriterionMaintenanceBackingBean");
				} else {
					FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new WebServiceException(e.getMessage());
			} catch (Throwable e) {
				e.printStackTrace();
			}
		return "MULTICRITERIONMAINTENANCE";
	}
	
	/**
	 * Validates form input data for the Access Criteria fields.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnRefreshAccessCriteria() {
		
		if(tableAccessCriteria.size() == 6 && getOperationAccessCriteria().equals(OPERATION_ADD)) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("six_access_criteria_allowed"));
		}
		
		if(getAccessCriteriaType() == null || getAccessCriteriaType().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_access_criteria_type"));
		}
		if(getAccessCriteriaLabel() == null || getAccessCriteriaLabel().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_access_criteria_label"));
		}
		
		if(getAccessCriteriaType() != null && !getAccessCriteriaType().equals("")) {
			if(getAccessCriteriaType().equalsIgnoreCase("Real")) {
				if(getAccessCriteriaIntegerPart() == null || getAccessCriteriaIntegerPart().equals("") || getAccessCriteriaIntegerPart().equals(new Long("0"))) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_access_criteria_integer_part"));
				}
				if(getAccessCriteriaDecimalPart() == null || getAccessCriteriaDecimalPart().equals("") || getAccessCriteriaDecimalPart().equals(new Long("0"))) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_access_criteria_decimal_part"));
				}
				if(getAccessCriteriaRatio() == null || getAccessCriteriaRatio().equals("") || getAccessCriteriaRatio().equals(new Double("0.0"))) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_access_criteria_ratio"));
				} else if(getAccessCriteriaRatio() > 1) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("ratio_greater_than_1"));
				}
			} else if(getAccessCriteriaType().equalsIgnoreCase("Integer")) {
				if(getAccessCriteriaIntegerPart() == null || getAccessCriteriaIntegerPart().equals("") || getAccessCriteriaIntegerPart().equals(new Long("0"))) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_access_criteria_integer_part"));
				}
			} else if(getAccessCriteriaType().equalsIgnoreCase("String")) {
				if(getAccessCriteriaLength() == null || getAccessCriteriaLength().equals("")) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_access_criteria_length"));
				}
			}

			if(getAccessCriteriaUnit() != null && !getAccessCriteriaUnit().equals("")) {
				if(getAccessCriteriaUnit().matches(".*\\d.*")) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_access_criteria_unit"));
				}
			}
			
			if(getSampling() == null || getSampling().equals("")) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_access_criteria_sampling"));
			} else if(getSampling().equals("cnt2") && !getAccessCriteriaType().equalsIgnoreCase("String")) {
				
				if(getAccessCriteriaType().equalsIgnoreCase("Date")) {
					if(getFromDate() == null || getFromDate().equals("")) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("no_access_criteria_from_date"));
					}
				} else {
					if(getFrom() == null || getFrom().equals(""))
						FacesUtils.addErrorMessage(errorUtil.getMessage("no_access_criteria_from"));
					else {
						if (getAccessCriteriaType().equalsIgnoreCase("Integer")
								&& getAccessCriteriaIntegerPart() != null && !getAccessCriteriaIntegerPart().equals(new Long("0"))) {
							if (getFrom().length() > getAccessCriteriaIntegerPart()) {
								FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_access_criteria_from"));
							}
						} else if (getAccessCriteriaType().equalsIgnoreCase("Decimal")) {
							String frmArr[] = getFrom().split(".");
							boolean isValid = true;
							if(getAccessCriteriaIntegerPart() != null && !getAccessCriteriaIntegerPart().equals(new Long("0"))) {
								if (frmArr[0].length() > getAccessCriteriaIntegerPart())
									isValid = false;
							}
							if(getAccessCriteriaDecimalPart() != null && !getAccessCriteriaDecimalPart().equals(new Long("0"))) {
								if (frmArr.length == 2 && frmArr[1].length() > getAccessCriteriaDecimalPart())
									isValid = false;
							}
							if(!isValid)
								FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_access_criteria_from"));
						}
					}
						
					if(getTo() == null || getTo().equals(""))
						FacesUtils.addErrorMessage(errorUtil.getMessage("no_access_criteria_to"));
					else {
						if (getAccessCriteriaType().equalsIgnoreCase("Integer")
								&& getAccessCriteriaIntegerPart() != null && !getAccessCriteriaIntegerPart().equals(new Long("0"))) {
							if (getTo().length() > getAccessCriteriaIntegerPart())
								FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_access_criteria_to"));
						} else if (getAccessCriteriaType().equalsIgnoreCase("Decimal")) {
							String toArr[] = getTo().split(".");
							boolean isValid = true;
							if(getAccessCriteriaIntegerPart() != null && !getAccessCriteriaIntegerPart().equals(new Long("0"))) {
								if (toArr[0].length() > getAccessCriteriaIntegerPart())
									isValid = false;
							}
							if(getAccessCriteriaDecimalPart() != null && !getAccessCriteriaDecimalPart().equals(new Long("0"))) {
								if (toArr.length == 2 && toArr[1].length() > getAccessCriteriaDecimalPart())
									isValid = false;
							}
							if(!isValid)
								FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_access_criteria_to"));
						}
					}
				}
			}
		}

		if(FacesUtils.hasErrorMessages()) {
			// Set the "Validation Status" property which is mapped to the hidden
			// field in the Page.
			setValidationStatus("Fail");
			return false;
		}
		setValidationStatus("");
		return true;
	}
	
	/**
	 * Validates form input data for the Returned Value fields.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnRefreshReturnedValue() {
		
		if(tableReturnValue.size() == 6 && getOperationReturnedValue().equals(OPERATION_ADD)) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("six_returned_value_allowed"));
		}
		
		if(getReturnedValueType() == null || getReturnedValueType().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_returned_value_type"));
		}
		if(getReturnedValueLabel() == null || getReturnedValueLabel().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_returned_value_label"));
		}
		
		if(getReturnedValueType() != null && !getReturnedValueType().equals("")) {
			if(getReturnedValueType().equalsIgnoreCase("Real")) {
				if(getReturnedValueIntegerPart() == null || getReturnedValueIntegerPart().equals("") || getReturnedValueIntegerPart().equals(new Long("0"))) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_returned_value_integer_part"));
				}
				if(getReturnedValueDecimalPart() == null || getReturnedValueDecimalPart().equals("") || getReturnedValueDecimalPart().equals(new Long("0"))) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_returned_value_decimal_part"));
				}
				if(getReturnedValueRatio() == null || getReturnedValueRatio().equals("") || getReturnedValueRatio().equals(new Double("0.0"))) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_returned_value_ratio"));
				} else if(getReturnedValueRatio() > 1) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("ratio_greater_than_1"));
				}
			} else if(getReturnedValueType().equalsIgnoreCase("Integer")) {
				if(getReturnedValueIntegerPart() == null || getReturnedValueIntegerPart().equals("") || getReturnedValueIntegerPart().equals(new Long("0"))) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_returned_value_integer_part"));
				}
			} else if(getReturnedValueType().equalsIgnoreCase("String")) {
				if(getReturnedValueLength() == null || getReturnedValueLength().equals("")) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_returned_value_length"));
				}
			}
			
			if(getReturnedValueUnit() != null && !getReturnedValueUnit().equals("")) {
				if(getReturnedValueUnit().matches(".*\\d.*")) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_returned_value_unit"));
				}
			}
		}

		if(FacesUtils.hasErrorMessages()) {
			setValidationStatus("Fail");
			return false;
		}
		return true;
	}
	
	/**
	 * Validates form input data.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnSubmit() {
		
		if(getTableIdName() == null || getTableIdName().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_table_id_name"));
		}
		
		if(FacesUtils.hasErrorMessages()) {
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
		FacesUtils.resetManagedBean("MultiCriterionMaintenanceBackingBean");
		return "MULTICRITERIONMAINTENANCE";
	}
	
}
