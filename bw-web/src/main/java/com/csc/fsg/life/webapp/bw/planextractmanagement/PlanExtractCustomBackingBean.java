package com.csc.fsg.life.webapp.bw.planextractmanagement;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtract;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractInfo;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractPlanHierReturn;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractRequest;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractReturnHierList;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/*Modifications: T0180*/
public class PlanExtractCustomBackingBean extends PlanExtractBackingBean {
	private FacesErrorUtil errorUtil = null;
	private static final String OPERATION_ADD = "new";
	private static final String OPERATION_UPDATE = "update";

	/**
	 * @return the planExtractPlanHierReturn
	 */
	public PlanExtractPlanHierReturn getPlanExtractPlanHierReturn() {
		return planExtractPlanHierReturn;
	}
	
	/**
	 * @param planExtractPlanHierReturn the planExtractPlanHierReturn to set
	 */
	public void setPlanExtractPlanHierReturn(
			PlanExtractPlanHierReturn planExtractPlanHierReturn) {
		this.planExtractPlanHierReturn = planExtractPlanHierReturn;
	}

	/**
	 * Default constructor.
	 */
	public PlanExtractCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.bw.planextractmanagement.PlanExtractCustom");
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
			planExtractPlanHierReturn = null;
			setEffectiveDate(new Date());
		}
	}

	/**
	 * Fetch the input data for Plan Extract Search
	 * 
	 * @throws WebServiceException
	 */
	private void fetchPlanExtractSearchData() throws WebServiceException {
		if (!validateSearch()) 
			return;
		
		setPlanExtractPlanHierReturn(null);
		PlanExtract request = (PlanExtract) getBean("planExtract");
		
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		PlanExtractInfo sourceInfo = (PlanExtractInfo) getBean("planExtractInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString0s9s(effectiveDate));
		
		if (searchExtractId != null) 
			sourceInfo.setSourceInfoId(searchExtractId.trim().toUpperCase());
		
		if (searchExtractName != null) 
			sourceInfo.setSourceInfoName(searchExtractName.trim().toUpperCase());
				
		PlanExtractRequest planExtractRequest = (PlanExtractRequest) getBean("planExtractRequest");
		planExtractRequest.setSourceInfo(sourceInfo);
		planExtractRequest.setTransRefGUID("PlanHier");
		planExtractRequest.setTransType("100");
		planExtractRequest.setTransSubType("search");
		request.setPlanExtractRequest(planExtractRequest);
		try {
			// Invoke Plan Extract Web Service
			PlanExtract response = (PlanExtract) getStub().process(request);
			
			if (response != null && response.getPlanExtractResponse() != null 
					&& response.getPlanExtractResponse().getPlanHierReturn() != null) {
				
				if (response.getPlanExtractResponse().getPlanHierReturn().getPlanExtractReturnHierList() != null) 
					planExtractPlanHierReturn = response.getPlanExtractResponse().getPlanHierReturn();
				
				if (planExtractPlanHierReturn == null)
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_record"));
				
			} else {
				FacesUtils.addErrorMessage(response.getPlanExtractResponse().getError_message());
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
		}
	}
	
	  /**
	 * Returns the data model for the planExtractReturnHierList table.
	 * @return the data model for the planExtractReturnHierList table.
	 */
	public List getPlanExtractReturnHierListTableModel() {	
		planExtractReturnHierListTableModel = new ArrayList<PlanExtractReturnHierList>();
		if (planExtractPlanHierReturn != null && planExtractPlanHierReturn.getPlanExtractReturnHierList() != null) {
			List<PlanExtractReturnHierList> valuesBO = getPlanExtractPlanHierReturn().getPlanExtractReturnHierList();
			for (int i = 0; i < valuesBO.size(); i++) {
				planExtractReturnHierListTableModel.add(valuesBO.get(i));
			}
			// Sort list
			planExtractReturnHierListSorter.sort(planExtractReturnHierListTableModel);
		}
		return planExtractReturnHierListTableModel;
	}
	
	/**
	 * Search button click event
	 * 
	 * @throws WebServiceException
	 */
	public void search() {
		try {
			fetchPlanExtractSearchData();
		} catch (WebServiceException e) {
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
		}
	}
	
	/**
	 * Respond to a click on the <em>Add Extract</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void processAddExtract() {
		PlanExtractInfo planExtractInfo = (PlanExtractInfo) getBean("planExtractInfo");
		planExtractInfo.setEnablePlanInclusion(false);
		planExtractInfo.setDiasbleOtherExtractTabs(true);
		BWSessionData sessionData = (BWSessionData) getSessionData();
		sessionData.initPlanExtract(planExtractInfo);
		setOperation(OPERATION_ADD);
		setPlanExtractReturnHierListSelectedRows("");
		setExtractId("");
		setExtractName("");
		setCreationDate(null);
		setTerminationDate(DateHelper.parseDate("12/31/9999"));
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(), null, null);
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void planExtractReturnHierListSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getPlanExtractReturnHierListSelectedObject() != null) {
			setExtractId(getPlanExtractReturnHierListSelectedObject().getReturnHierId());
			setExtractName(getPlanExtractReturnHierListSelectedObject().getReturnHierName());
			try {
				creationDate = DateHelper.parseDate0s9s(getPlanExtractReturnHierListSelectedObject().getReturnHierEffDate(), DateHelper.NUMERIC_FORMAT);
				terminationDate = DateHelper.parseDate0s9s(getPlanExtractReturnHierListSelectedObject().getReturnHierEndDate(), DateHelper.NUMERIC_FORMAT);
			} catch (ParseException e) {
				e.printStackTrace();
			}
			setContextElements(getPlanExtractReturnHierListSelectedObject());
			setFieldChangeInd(false);
		} else {
			setContextElements(null);
			setExtractId("");
			setExtractName("");
			setCreationDate(null);
			setTerminationDate(null);
		}
		setOperation(OPERATION_UPDATE);
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(), null,"PLANEXTRACT");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Sets values to the user context.
	 */
	private void setContextElements(PlanExtractReturnHierList planExtractReturnHierList) {
		if (planExtractReturnHierList != null) {
					PlanExtractInfo planExtractInfo = (PlanExtractInfo) getBean("planExtractInfo");
					planExtractInfo.setGroupIdName(planExtractReturnHierList.getReturnHierId()+"-"+planExtractReturnHierList.getReturnHierName());
					planExtractInfo.setEffectiveDate(planExtractReturnHierList.getReturnHierEffDate());
					planExtractInfo.setSourceInfoOid(new String[]{planExtractReturnHierList.getReturnHierParent()});
					planExtractInfo.setSourceInfoTermination(getPlanExtractReturnHierListSelectedObject().getReturnHierEndDate());
					planExtractInfo.setEnablePlanInclusion(true);
					if (planExtractReturnHierList.getPlanHierIndicator().equals("true"))
						planExtractInfo.setDiasbleOtherExtractTabs(false);
					else
						planExtractInfo.setDiasbleOtherExtractTabs(true);
					BWSessionData sessionData = (BWSessionData) getSessionData();
					sessionData.initPlanExtract(planExtractInfo);
				} else {
						PlanExtractInfo planExtractInfo = null;
						BWSessionData sessionData = (BWSessionData) getSessionData();
						sessionData.initPlanExtract(planExtractInfo);
		}
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * Submits all the changes done in the Plan Inclusion
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws WebServiceException 
	 */
	public String processSubmit() throws WebServiceException {
		if (operation.equals(OPERATION_ADD)) {
			if (validateOnSubmit()) {
				PlanExtract request = (PlanExtract) getBean("planExtract");
				
				UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
				request.setUserAuthRequest(userAuthRequest);
				
				PlanExtractInfo sourceInfo = (PlanExtractInfo) getBean("planExtractInfo");
				sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString0s9s(creationDate));
				sourceInfo.setSourceInfoID(extractId.toUpperCase());
				sourceInfo.setSourceInfoName(extractName.toUpperCase());
				if (terminationDate != null )
					sourceInfo.setSourceInfoTermination(DateHelper.toFormattedNumericString0s9s(terminationDate));
				else
					sourceInfo.setSourceInfoTermination("99999999");

				PlanExtractRequest planExtractRequest = (PlanExtractRequest) getBean("planExtractRequest");
				planExtractRequest.setSourceInfo(sourceInfo);
				planExtractRequest.setTransRefGUID("PlanHier");
				planExtractRequest.setTransType("100");
				planExtractRequest.setTransSubType("addgroup");
				request.setPlanExtractRequest(planExtractRequest);
				try {
					// Invoke Plan Extract Web Service
					PlanExtract response = (PlanExtract) getStub().process(request);
					if (response != null && response.getPlanExtractResponse() != null) {
						if (response.getPlanExtractResponse().getPlanHierStatus() != null && 
								response.getPlanExtractResponse().getPlanHierStatus().equals("error")) {
							FacesUtils.addErrorMessage(response.getPlanExtractResponse().getError_message());
						}
						if (response.getPlanExtractResponse().getPlanHierReturn() != null && 
								response.getPlanExtractResponse().getPlanHierReturn().getPlanHierStatus().equalsIgnoreCase("added")) {
							FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
							clearExtractDetail();
						}
						fetchPlanExtractSearchData();
					} else {
						setPlanExtractPlanHierReturn(null);
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
					}
				} catch (Exception e) {
					e.printStackTrace();
					FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
				}
			}
		} else if (operation.equals(OPERATION_UPDATE)) {
			PlanExtract request = (PlanExtract) getBean("planExtract");
			
			UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
			request.setUserAuthRequest(userAuthRequest);
			
			PlanExtractInfo sourceInfo = (PlanExtractInfo) getBean("planExtractInfo");
			if (new Date().before(DateHelper.parseDate(getPlanExtractReturnHierListSelectedObject().getReturnHierEffDate()))) {
				 sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString0s9s(DateHelper.parseDate(getPlanExtractReturnHierListSelectedObject().getReturnHierEffDate())));
			} else {
				sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
			}
			sourceInfo.setSourceInfoName(extractName.toUpperCase());
			sourceInfo.setSourceInfoOid(new String[]{getPlanExtractReturnHierListSelectedObject().getReturnHierParent()});
			if (terminationDate != null)
				sourceInfo.setSourceInfoTermination(DateHelper.toFormattedNumericString0s9s(terminationDate));
			else
				sourceInfo.setSourceInfoTermination("99999999");
			PlanExtractRequest planExtractRequest = (PlanExtractRequest) getBean("planExtractRequest");
			planExtractRequest.setSourceInfo(sourceInfo);
			planExtractRequest.setTransRefGUID("PlanHier");
			planExtractRequest.setTransType("100");
			planExtractRequest.setTransSubType("updategroup");
			request.setPlanExtractRequest(planExtractRequest);
			try {
				// Invoke Plan Extract Web Service
				PlanExtract response = (PlanExtract) getStub().process(request);
				if (response != null && response.getPlanExtractResponse() != null) {
					if (response.getPlanExtractResponse().getPlanHierStatus() != null && 
							response.getPlanExtractResponse().getPlanHierStatus().equals("error")) {
						FacesUtils.addErrorMessage(response.getPlanExtractResponse().getError_message());
					}
					if (response.getPlanExtractResponse().getPlanHierReturn() != null && 
							response.getPlanExtractResponse().getPlanHierReturn().getPlanHierStatus().equalsIgnoreCase("updated")) {
						planExtractPlanHierReturn = response.getPlanExtractResponse().getPlanHierReturn();
						FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					}
					fetchPlanExtractSearchData();
				} else {
					setPlanExtractPlanHierReturn(null);
					FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
				}
			} catch (Exception e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			}
			clearExtractDetail();
			PlanExtractInfo planExtractInfo = (PlanExtractInfo) getBean("planExtractInfo");
			planExtractInfo.setEnablePlanInclusion(false);
			planExtractInfo.setDiasbleOtherExtractTabs(true);
			BWSessionData sessionData = (BWSessionData) getSessionData();
			sessionData.initPlanExtract(planExtractInfo);
		}
		return null;
	}
	
	
	/**
	 * Validate search functionality
	 * 
	 * @return boolean to indicate whether validation is successful or not
	 */
	private boolean validateSearch() {

		if (effectiveDate == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_effective_date"));
		}
		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}
	
	/**
	 * Validates form input data.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnSubmit() {
		if (extractId == null || extractId.equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_extractId"));
		}
		if (extractName == null || extractName.equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_extractName"));
		}
		if (creationDate == null || creationDate.equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_creationDate"));
		}
		if (terminationDate != null && !terminationDate.equals("")) {
			if (terminationDate .before(new Date())) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("termination_before"));
			}
			if (creationDate != null && !creationDate.equals("")){
				if (terminationDate.before(creationDate))
					FacesUtils.addErrorMessage(errorUtil.getMessage("termination_before_creation"));
			}
		}
		if (FacesUtils.hasErrorMessages()) {
			return false;
		}
		return true;
	}
	/**
	 * Respond to a click on the <em>Cancel</em> button. Cancels all the Result
	 * changes
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws WebServiceException 
	 */
	public String processCancel() throws WebServiceException {
		PlanExtractInfo planExtractInfo = (PlanExtractInfo) getBean("planExtractInfo");
		planExtractInfo.setEnablePlanInclusion(false);
		planExtractInfo.setDiasbleOtherExtractTabs(true);
		setPlanExtractReturnHierListSelectedRows("");
		BWSessionData sessionData = (BWSessionData) getSessionData();
		sessionData.initPlanExtract(planExtractInfo);
		clearExtractDetail();
		fetchPlanExtractSearchData();
		return "PLANEXTRACT";
	}
	
	
	/**
	 * Respond to a click on the <em>Delete</em> button. 
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws WebServiceException 
	 */
	public String processDelete() throws WebServiceException {
		PlanExtract request = (PlanExtract) getBean("planExtract");
		
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		PlanExtractInfo sourceInfo = (PlanExtractInfo) getBean("planExtractInfo");
		if (new Date().before(DateHelper.parseDate(getPlanExtractReturnHierListSelectedObject().getReturnHierEffDate()))) {
			 sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString0s9s(DateHelper.parseDate(getPlanExtractReturnHierListSelectedObject().getReturnHierEffDate())));
		} else {
			sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		}
		sourceInfo.setSourceInfoOid(new String[]{getPlanExtractReturnHierListSelectedObject().getReturnHierParent()});
		PlanExtractRequest planExtractRequest = (PlanExtractRequest) getBean("planExtractRequest");
		planExtractRequest.setSourceInfo(sourceInfo);
		planExtractRequest.setTransRefGUID("PlanHier");
		planExtractRequest.setTransType("100");
		planExtractRequest.setTransSubType("delete");
		
		request.setPlanExtractRequest(planExtractRequest);
		try {
			// Invoke Plan Extract Web Service
			PlanExtract response = (PlanExtract) getStub().process(request);
			if (response != null && response.getPlanExtractResponse() != null 
					&& response.getPlanExtractResponse().getPlanHierReturn() != null 
					&& response.getPlanExtractResponse().getPlanHierReturn().getPlanHierDelete() != null) {
				if (response.getPlanExtractResponse().getPlanHierReturn().getPlanHierDelete()[0].getPlanHierStatus().equals("deleted")) {
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					PlanExtractInfo planExtractInfo = (PlanExtractInfo) getBean("planExtractInfo");
					planExtractInfo.setEnablePlanInclusion(false);
					planExtractInfo.setDiasbleOtherExtractTabs(true);
					BWSessionData sessionData = (BWSessionData) getSessionData();
					sessionData.initPlanExtract(planExtractInfo);
					clearExtractDetail();
				} else {
					FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
				}	
			} else {
				FacesUtils.addErrorMessage(response.getPlanExtractResponse().getError_message());
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
		}
		fetchPlanExtractSearchData();
		return "PLANEXTRACT";
	}
	
	/**
	 * Clears the Extract Detail Section
	 * 
	 */
	public void clearExtractDetail() {
		setOperation("");
		setExtractId("");
		setExtractName("");
		setCreationDate(null);
		setTerminationDate(null);
		setPlanExtractReturnHierListSelectedRows("");
	}
}
