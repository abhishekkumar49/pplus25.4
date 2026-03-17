package com.csc.fsg.life.webapp.bw.planextractmanagement;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtract;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractFrequencyData;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractInfo;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractPeriodType;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractPlanHierReturn;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractRequest;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/*Modifications: T0180*/

public class ExtractTimingCustomBackingBean extends ExtractTimingBackingBean {
	
	private FacesErrorUtil errorUtil = null;
	private PlanExtractPlanHierReturn planHierReturn;	

	/**
	 * @param planHierReturn the planHierReturn to set
	 */
	public void setPlanHierReturn(PlanExtractPlanHierReturn planHierReturn) {
		this.planHierReturn = planHierReturn;
	}

	/**
	 * @return the planHierReturn
	 */
	public PlanExtractPlanHierReturn getPlanHierReturn() {
		return planHierReturn;
	}
	
	/**
	 * Default constructor.
	 */
	public ExtractTimingCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
		"com.csc.fsg.life.webapp.bw.planextractmanagement.ExtractTimingCustom");
	}
	
	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (!isInitialized()) {
			super.init();
			initializePageElements();
			fetchPlanExtractData();
		}
	}

	/**
	 * Initialize the page fields
	 */
	private void initializePageElements() {
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		if (userContext != null && userContext.getPlanExtractInfo() != null) {
			setGroupId(userContext.getPlanExtractInfo().getGroupIdName());
			setEffectiveDate(userContext.getPlanExtractInfo().getEffectiveDate());
		}
	}
	
	/**
	 * Fetch the input data for Plan Extract
	 * @throws WebServiceException
	 */
	private void fetchPlanExtractData() throws WebServiceException {

		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		PlanExtract request = (PlanExtract) getBean("planExtract");
		
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		request.setUserAuthRequest(userAuthRequest);
		
		PlanExtractInfo sourceInfo = (PlanExtractInfo) getBean("planExtractInfo");
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		if (userContext != null && userContext.getPlanExtractInfo() != null)
			sourceInfo.setSourceInfoOid(userContext.getPlanExtractInfo().getSourceInfoOid());
		PlanExtractRequest planExtractRequest = (PlanExtractRequest) getBean("planExtractRequest");
		planExtractRequest.setSourceInfo(sourceInfo);
		planExtractRequest.setTransRefGUID("PlanHier");
		planExtractRequest.setTransType("get");
		planExtractRequest.setTransSubType("timing");
		request.setPlanExtractRequest(planExtractRequest);
		try {
			PlanExtract response = (PlanExtract) getStub().process(request);
			if (response != null && response.getPlanExtractResponse() != null && response.getPlanExtractResponse().getPlanHierReturn() != null
					&& response.getPlanExtractResponse().getPlanHierReturn().getTimingReturn() != null) {
				setPlanExtractTiming(response.getPlanExtractResponse().getPlanHierReturn().getTimingReturn());
				planExtractTiming.setStartDate(DateHelper.parseDate(getPlanExtractTiming().getEffectiveDate()));
				nextEffDate = DateHelper.parseDate0s9s(getPlanExtractTiming().getNextEffDate(), DateHelper.NUMERIC_FORMAT);
			} else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_data"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
		}
	}
	
	/**
	 * Build list of choices for planExtractTimingPeriodTypeValue.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanExtractTimingPeriodTypeValueOptions()
	{
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("", ""));
		if (getPlanExtractTiming() != null && getPlanExtractTiming().getPeriodtypeData() != null) {
			for (PlanExtractPeriodType periodType : getPlanExtractTiming().getPeriodtypeData()) {
				selectItemsList.add(new SelectItem(periodType.getPeriodTypeCode(), periodType.getPeriodTypeDisplay()));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for planExtractTimingFrequencyValue.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanExtractTimingFrequencyValueOptions()
	{
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("", ""));
		if (getPlanExtractTiming() != null && getPlanExtractTiming().getFrequencyData() != null) {
			for (PlanExtractFrequencyData frequencyType: getPlanExtractTiming().getFrequencyData()) {
				selectItemsList.add(new SelectItem(frequencyType.getFrequencyCode(), frequencyType.getFrequencyDisplay()));
			}
		}
		return selectItemsList;
	}
	
	/**
	 * Build list of choices for planExtractTimingBatchInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanExtractTimingBatchIndOptions()
	{
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem("yes", "Yes"));
		selectItemsList.add(new SelectItem("no", "No"));
		return selectItemsList;
	}

	/**
	 * Respond to a click on the <em>calc NextDate</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public void calcNextDate()throws WebServiceException {
		
		if (!validateOnSubmit()) 
			return;
		
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		
		UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
		
		PlanExtract request = (PlanExtract) getBean("planExtract");
		request.setUserAuthRequest(userAuthRequest);
		request.setTXLifeTest("yes");

		PlanExtractInfo sourceInfo = (PlanExtractInfo) getBean("planExtractInfo");
		
		sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
		sourceInfo.setSourceInfoOid(userContext.getPlanExtractInfo().getSourceInfoOid());
		sourceInfo.setPeriodType(getPlanExtractTiming().getPeriodTypeValue());
		sourceInfo.setFrequency(getPlanExtractTiming().getFrequencyValue());
		sourceInfo.setBatchInd(getPlanExtractTiming().getBatchInd());
		sourceInfo.setEffectiveDate(DateHelper.toFormattedNumericString0s9s(getPlanExtractTiming().getStartDate()));
		sourceInfo.setFrequencyFactor(getPlanExtractTiming().getFrequencyFactor());

		PlanExtractRequest planExtractRequest = (PlanExtractRequest) getBean("planExtractRequest");
		planExtractRequest.setSourceInfo(sourceInfo);
		planExtractRequest.setTransRefGUID("PlanHier");
		planExtractRequest.setTransType("update");
		planExtractRequest.setTransSubType("timing");
		
		request.setPlanExtractRequest(planExtractRequest);
		try {
			// Invoke Extract Timing Web Service
			PlanExtract response = (PlanExtract) getStub().process(request);
			if (response != null && response.getPlanExtractResponse() != null && response.getPlanExtractResponse().getPlanHierReturn() != null
					&& response.getPlanExtractResponse().getPlanHierReturn().getTimingReturn() != null)
				planExtractTiming.setNextEffDate(response.getPlanExtractResponse().getPlanHierReturn().getTimingReturn().getNextEffDate());
				nextEffDate = DateHelper.parseDate0s9s(getPlanExtractTiming().getNextEffDate(), DateHelper.NUMERIC_FORMAT);
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
		} catch (Throwable e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit()throws WebServiceException {
		
		if (validateOnSubmit()) {
			BWSessionData sessionData = (BWSessionData) getSessionData();
			BWUserContext userContext = (BWUserContext) sessionData
					.getUserContext();
			PlanExtract request = (PlanExtract) getBean("planExtract");
			UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
			request.setUserAuthRequest(userAuthRequest);
			
			PlanExtractInfo sourceInfo =(PlanExtractInfo) getBean("planExtractInfo");
			sourceInfo.setSourceInfoDate(DateHelper.toFormattedNumericString(new Date()));
			sourceInfo.setSourceInfoOid(userContext.getPlanExtractInfo().getSourceInfoOid());
			sourceInfo.setPeriodType(getPlanExtractTiming().getPeriodTypeValue());
			sourceInfo.setFrequency(getPlanExtractTiming().getFrequencyValue());
			sourceInfo.setBatchInd(getPlanExtractTiming().getBatchInd());
			sourceInfo.setEffectiveDate(DateHelper.toFormattedNumericString0s9s(getPlanExtractTiming().getStartDate()));
			sourceInfo.setFrequencyFactor(getPlanExtractTiming().getFrequencyFactor());
			
			PlanExtractRequest planExtractRequest = (PlanExtractRequest) getBean("planExtractRequest");
			planExtractRequest.setSourceInfo(sourceInfo);
			planExtractRequest.setTransRefGUID("PlanHier");
			planExtractRequest.setTransType("update");
			planExtractRequest.setTransSubType("timing");
			request.setPlanExtractRequest(planExtractRequest);
			try {
				// Invoke Extract Timing Web Service
				PlanExtract response = (PlanExtract) getStub().process(request);
				if (response != null && response.getPlanExtractResponse() != null
						&& response.getPlanExtractResponse().getPlanHierReturn() != null) {
					if (response.getPlanExtractResponse().getPlanHierReturn().getTimingReturn() != null) {
						if (response.getPlanExtractResponse().getPlanHierReturn().getTimingReturn().getTimingStatus().equalsIgnoreCase("updated")) {
							setPlanExtractTiming(response.getPlanExtractResponse().getPlanHierReturn().getTimingReturn());
							FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
						}  else {
							FacesUtils.addErrorMessage(response.getPlanExtractResponse().getPlanHierReturn().getTimingReturn().getTimingStatus());
						}
					}
				} else {
					FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
				}
				FacesUtils.resetManagedBean("ExtractTimingBackingBean");
			} catch (Exception e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			} catch (Throwable e){
				e.printStackTrace();
			}
		}
		return null;
	}
	
	/**
	 * Validates form input data.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnSubmit() {

		if (planExtractTiming.getPeriodTypeValue() == null || planExtractTiming.getPeriodTypeValue().trim().equals(""))
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_period_type"));
			
		if (planExtractTiming.getFrequencyValue() == null || planExtractTiming.getFrequencyValue().trim().equals(""))
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_frequency"));
				
		if (planExtractTiming.getFrequencyFactor() == null || planExtractTiming.getFrequencyFactor().trim().equals("")) 
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_frequency_factor"));
		
		if (planExtractTiming.getStartDate() == null || planExtractTiming.getStartDate().equals("")) 
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_start_date"));
		
		if (planExtractTiming.getStartDate() != null 
				&& effectiveDate != null 
				&& planExtractTiming.getStartDate().before(DateHelper.parseDate(effectiveDate))) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("start_date_before_effective_date"));
		}
		
		if (FacesUtils.hasErrorMessages()) 
			return false;
		
		return true;
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Cancels all the Result
	 * changes
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("ExtractTimingBackingBean");
		return "EXTRACT_TIMING";
	}
}
