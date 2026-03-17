package com.csc.fsg.life.webapp.bw.tablemanagement;

import java.util.Arrays;
import java.util.Date;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.tablemanagement.bo.TableData;
import com.csc.fsg.life.bw.tablemanagement.bo.TableInfo;
import com.csc.fsg.life.bw.tablemanagement.bo.TableManagement;
import com.csc.fsg.life.bw.tablemanagement.bo.TableRequest;
import com.csc.fsg.life.bw.tablemanagement.bo.TableSearchResult;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/*Modifications: T0180, PPLUSDEV-15904*/
public class MultiCriterionSearchCustomBackingBean extends MultiCriterionSearchBackingBean {

	private FacesErrorUtil errorUtil = null;
	private boolean fromExport;

	/**
	 * Default constructor.
	 */
	public MultiCriterionSearchCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.tablemanagement.MultiCriterionSearchCustom");
	}

	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (isInitialized()) {
			return;
		}
		super.init();
		
		// Set Session to General
		BWSessionData sessionData = (BWSessionData) getSessionData();
		sessionData.initGeneral();
		
		setActiveOn(new Date());
		fromExport = FacesUtils.getRequestAttribute("FROM_EXPORT") != null?(Boolean) FacesUtils.getRequestAttribute("FROM_EXPORT"):false;
	}
	
	/**
	 * Respond to a click on the <em>Search</em> button.
	 * 
	 * @throws WebServiceException
	 */
	public void search() {
		setFieldChangeInd(true);
		if (validateSearch()) {
			try {
				fetchTableSearchData();
			} catch (WebServiceException e) {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			}
		}
	}

	/**
	 * Fetch the input data for Table Search
	 * 
	 * @throws WebServiceException
	 */
	private void fetchTableSearchData() throws WebServiceException {
		
		// First clear the existing search data, if any.
		tableSearchResult.clear();
		TableManagement request = (TableManagement) getBean("tableManagement");

		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		TableInfo tableInfo = (TableInfo) getBean("tableInfo");
		tableInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(getActiveOn()));
		
		if(getTableId() != null) {
			tableInfo.setSourceInfoId(getTableId().trim().toUpperCase());
		}
		if(getTableIdName() != null) {
			tableInfo.setSourceInfoName(getTableIdName().trim().toUpperCase());
		}
		
		String maxRecordCount = ((BWUserContext) ((BWSessionData) getSessionData()).getUserContext()).getMaxRecordCount();
		tableInfo.setSourceInfoLast(maxRecordCount);
		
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
				if (response.getTableResponse().getTableResults() != null 
						&& response.getTableResponse().getTableResults().getTableSearchResults() != null) {
					tableSearchResult.addAll(Arrays.asList(response.getTableResponse().getTableResults().getTableSearchResults()));
					if (response.getTableResponse().getTableResults().getMoreIndicator() != null
							&& response.getTableResponse().getTableResults().getMoreIndicator().equalsIgnoreCase("yes")) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("search_refinement_required", maxRecordCount));
					}
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_table"));
				}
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
	 * Value Change Event for the radio button clicked by user.
	 */
	public void onPlanPageTypeChange(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, null);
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
		TableSearchResult tableSearchResult = getTableSearchResultSelectedObject();
		TableData tableData = new TableData();
		tableData.setTableOid(tableSearchResult.getOid());
		tableData.setCode(tableSearchResult.getTableID());
		tableData.setLabel(tableSearchResult.getTableName());
		
		// Add Table Info to the session
		BWSessionData sessionData = (BWSessionData) getSessionData();
		sessionData.initTableInfo(tableData);
		
		if(fromExport){
			FacesUtils.setRequestAttribute("TO_EXPORT", true);
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
			.handleNavigation(FacesContext.getCurrentInstance(), null, "EXPORT");
		} else {
		FacesContext.getCurrentInstance()
		.getApplication()
		.getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, "MULTICRITERIONMAINTENANCE");
		}
	}

	/**
	 * Validate search functionality
	 * 
	 * @return boolean to indicate whether validation is successful or not
	 */
	private boolean validateSearch() {
		
		if (getActiveOn() == null || getActiveOn().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_active_on_date"));
		}
		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}
	
	/**
	 * Cancel button click event resets the page to initial state
	 * 
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("MultiCriterionSearchBackingBean");
		return "MULTICRITERIONSEARCH";
	}

	/**
	 * @return the fromExport
	 */
	public boolean isFromExport() {
		return fromExport;
	}

	/**
	 * @param fromExport the fromExport to set
	 */
	public void setFromExport(boolean fromExport) {
		this.fromExport = fromExport;
	}

}