/* Modifications: PPLUSREL1301-1954, PPLUSREL1301-2199, PPREL14-19,PP1402-78 */
package com.csc.fsg.life.webapp.pplus.policy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.PolicyProducerChangeService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.AgentPolicyCommissionAdjustment;
import com.csc.fsg.life.pplus.policy.bo.AgentPolicyCommissionAdjustmentTransactionData;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecord;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecords;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroups;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroupsProducerRecord;
import com.csc.fsg.life.pplus.producer.bo.AgentName;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: PP1402-79, PPLUS-2537, PPLUSDEV-363, ENH1292, PPLUSDEV-6246, ENH1466-PPLUSDEV-21404 */

public class PolicyAdjustmentsCustomBackingBean extends PolicyAdjustmentsBackingBean {

	private String companyCode = null;
	private String policyNumber = null;
	private ProducerGroupRecords producerGroupRecords = null;
	private List<SelectItem> producerGroupsList;
	private List<SelectItem> producerRoleList = new ArrayList<SelectItem>();
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public PolicyAdjustmentsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyAdjustmentsCustom");
	}
	
	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	private Object historyTrxObject;
	
	public Object getPendingEventTrxObject() { return pendingEventTrxObject; }
	public Object getErrorEventTrxObject() { return errorEventTrxObject; }
	public Object getHistoryTrxObject() { return historyTrxObject; }
	
	public void setPendingEventTrxObject(Object trxObj) { pendingEventTrxObject = trxObj; }
	public void setErrorEventTrxObject(Object trxObj) { errorEventTrxObject = trxObj; }
	public void setHistoryTrxObject(Object trxObj) { historyTrxObject = trxObj; }


	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (isInitialized())
			return;
		
		super.init();
		requestedFromHistory = "N" ;
		
		if(agentPolicyCommissionAdjustment == null){
			if(getPendingEventTrxObject() != null || getErrorEventTrxObject() != null || getHistoryTrxObject() != null)
			{
				setOperation("UPDATE");
				
				if(getErrorEventTrxObject() != null)
					agentPolicyCommissionAdjustment = (AgentPolicyCommissionAdjustment) getErrorEventTrxObject();
				else if(getPendingEventTrxObject() != null)
					agentPolicyCommissionAdjustment = (AgentPolicyCommissionAdjustment) getPendingEventTrxObject();
				else{
					agentPolicyCommissionAdjustment = (AgentPolicyCommissionAdjustment) getHistoryTrxObject();
					requestedFromHistory = "Y" ;
					
				setFieldChangeInd(false);
				}
					
				
				policyNumber = agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getPolicyNumber();
				companyCode = agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getCompanyCde();
				if (agentPolicyCommissionAdjustment.getFundNumber().equalsIgnoreCase("000")
						|| agentPolicyCommissionAdjustment.getFundNumber().equalsIgnoreCase(""))
					agentPolicyCommissionAdjustment.setFundNumber("");
				if(getGroups(policyNumber,null).equalsIgnoreCase("SUCCESS") && producerGroupRecords!=null){
					//setProducerGroupOptions();
					setProducerGroup(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getProducerGroup());
					setProducerRoleListOptions();
					selectedProducerRole(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getWritingAgentRoleCode());
					setWritingAgentRoleCode(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getWritingAgentRoleCode());
				}
				doConversions();
			}
			else{
				setOperation("ADD");
				PPlusUserContext context = (PPlusUserContext) getUserContext();
				PolicyCommission polComm = context.getCurrentPolicy();
				companyCode = polComm.getCompanyCode();
				policyNumber = polComm.getPolicyNumber();
				setArchiveDate(polComm.getArchiveDate());
				policyHierarchyRecord = (PolicyHierarchyRecord)getBean("policyHierarchyRecord");
				agentPolicyCommissionAdjustment = (AgentPolicyCommissionAdjustment)getBean("agentPolicyCommissionAdjustment");
				agentPolicyCommissionAdjustment.init(getUserContext());
				AgentPolicyCommissionAdjustmentTransactionData transactionData = (AgentPolicyCommissionAdjustmentTransactionData)getBean("agentPolicyCommissionAdjustmentTransactionData");
				transactionData.init(getUserContext());
				agentPolicyCommissionAdjustment.setAgentPolicyCommissionAdjustmentTransactionData(transactionData);
				getGroups(policyNumber,null);
					//setProducerGroupOptions();
				//}
			}
		}
	}
	
	
	private void selectedProducerRole(String value) {
		if (!getOperation().equalsIgnoreCase("ADD")) {
			producerRoleList.clear();
			if (value != null && value.trim().length()>0) {			
					Map<String,String> map = new HashMap<String, String>();
					map.put("", "");		
					map.put(value,value);	
					producerRoleList = SelectHelper.setUpSelectItem(map);
			} else 
				value = null;
				//FacesUtils.addErrorMessage(errorUtil.getMessage("no_prod_role"));
	}
   }
	
	/**
	 * Common conversions required at the startup
	 * Populates the fields with the actuals in case redirected from Pending events page 
	 */
	private void doConversions(){
		if(agentPolicyCommissionAdjustment.getReversalCode().equalsIgnoreCase("R")){
			setReversalCode(true);
		}else{
			setReversalCode(false);
		}
		if(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getJournalizationInd().equalsIgnoreCase("Y")){
			setJournalizationInd(true);
		}else{
			setJournalizationInd(false);
		}
		if(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getReportToStatementInd().equalsIgnoreCase("Y")){
			setReportToStatementInd(true);
		}else{
			setReportToStatementInd(false);
		}
		if(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getAdjEarningsInd().equalsIgnoreCase("Y")){
			setAdjEarningsInd(true);
		}else{
			setReportToStatementInd(false);
		}

		String categoryInd = agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getCommCategoryInd();
		String eraServiceFeeCode = agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getEraServiceFeeCode();
		if((categoryInd==null || categoryInd.trim().equals(""))&& eraServiceFeeCode.trim().equals(""))
		{
			categoryInd = " ";
		}
		else if (categoryInd!=null){
		
			 if(categoryInd.trim().equalsIgnoreCase("1")&& eraServiceFeeCode.trim().equals(""))
			{
				categoryInd = "C1";
			}else if(categoryInd.trim().equalsIgnoreCase("2")&& eraServiceFeeCode.trim().equals(""))
			{
				categoryInd ="C2";
			}else if(categoryInd.trim().equalsIgnoreCase("3")&& eraServiceFeeCode.trim().equals(""))
			{
				categoryInd ="C3";
			}else if(categoryInd.trim().equalsIgnoreCase("1")&& eraServiceFeeCode.trim().equals("S"))
			{
				categoryInd ="S1";
	
			}else if(categoryInd.trim().equalsIgnoreCase("2")&& eraServiceFeeCode.trim().equals("S"))
			{
				categoryInd ="S2";
			}else if(categoryInd.trim().equalsIgnoreCase("3")&& eraServiceFeeCode.trim().equals("S"))
			{
				categoryInd ="S3";
			}else if(categoryInd.trim().equalsIgnoreCase("")&& eraServiceFeeCode.trim().equals("E"))
			{
				categoryInd ="E"; 
			}
		}
		setCommCategoryInd(categoryInd);
	}

	/**
	 * Method to get the various groups available for a Policy and/or Producer
	 * @return
	 */
	private String getGroups(String policy, String group) {
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest;
		try {
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyNumber, 15));
			if(group!=null){
				inquiryRequest.setProducerGrp(group);
			}
			producerGroupRecords = (ProducerGroupRecords)((PolicyProducerChangeService)getService("policyProducerChangeService")).inquireProducerGroup(param, inquiryRequest);
		} catch (CopyObjectException e) {
			FacesUtils.addErrorMessages(e);
			return "ERROR";
			//e.printStackTrace();
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			return "ERROR";
			//e.printStackTrace();
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			return "ERROR";
			//e.printStackTrace();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "ERROR";
		}catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
			return "ERROR";
		}
		return "SUCCESS";
	}

	

	/**
	 * Processes the group change event
	 * @param event
	 */
	public void processGroupChange(ValueChangeEvent event) {
		
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			 event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			 event.queue();
			 return;
		} 
		// Ignore this event, if the user is navigating away from the page.
		if (isAllInputDiscarded())
			return;
		if (event.getNewValue() != null) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
			setProducerRoleListOptions();
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"ADJUSTMENT");
			FacesContext.getCurrentInstance().renderResponse(); 
		}
	}

	private void setProducerRoleListOptions() {
		producerRoleList.clear();
		if (getOperation().equalsIgnoreCase("ADD")) {
			if (getProducerGroup() != null && getProducerGroup().trim().length()>0) {
				if(producerGroupRecords != null) {
					Map<String,String> map = new HashMap<String, String>();
					map.put("", "");
					for(ProducerGroupRecordsProducerGroups prod : producerGroupRecords.getProducerGroupRecordsProducerGroups()) {
						if(prod.getProdGroupCode().equals(producerGroup)) {
							for(ProducerGroupRecordsProducerGroupsProducerRecord rec : prod.getProducerGroupRecordsProducerGroupsProducerRecord()) 
								map.put(rec.getProdRecAgentRoleCode(), rec.getProdRecAgentRoleCode());
						}
					}
					producerRoleList = SelectHelper.setUpSelectItem(map);
				}
			} else 
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_prod_group"));
		}
	}

	private boolean isPolicyHierarchySame(){
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest;
		boolean flag = false;
		try {
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setProducerGrp(producerGroup);
			inquiryRequest.setRoleCode(getWritingAgentRoleCode()); 
			inquiryRequest.setPplusDcWritingAgent(DAOUtils.getJustifiedString(getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTransactionData().getWritingAgentId(),10));
			inquiryRequest.setWritingAgentProfile(getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTransactionData().getWritingAgentProfile());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getAgentId(),10));
			inquiryRequest.setAgentProfile(getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getAgentProfile());
			inquiryRequest.setEffectiveDate(null);
			inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(policyNumber,15));
			policyHierarchyRecord = (PolicyHierarchyRecord)getPolicyAdjustmentsService().getPolicyHierarchy(param, inquiryRequest);
			flag = true;
		} catch (CopyObjectException e) {
			FacesUtils.addErrorMessages(e);
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return flag;
	}

	/**
	 * Method called to process the Submit button click event
	 * @return 
	 * @throws BusinessException 
	 */
	public String processSubmit(){
		ServiceParam param = buildServiceParam();
		try {
			if(getRequestedFromHistory().equalsIgnoreCase("Y"))
			{
				if(getReversalCode())
				{
					agentPolicyCommissionAdjustment.setActionInd("A");
					agentPolicyCommissionAdjustment.setReversalCode("R");
					agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().setWritingAgentId(DAOUtils.getJustifiedString(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getWritingAgentId(),10));
					getPolicyAdjustmentsService().update(param, agentPolicyCommissionAdjustment);
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal_Processed"));
				}
				else
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal_Not_Processed"));
				
				return "POLHISTORY";
			}
			else
			{
				if(!validate()){
					return "ERROR";
				}
				preSubmitHook();			
				if (operation.equalsIgnoreCase("ADD")) {
					if (!getProcessAs().equalsIgnoreCase("1"))
						getPolicyAdjustmentsService().add(param, agentPolicyCommissionAdjustment);
					else
						getPolicyAdjustmentsService().addRealTime(param, agentPolicyCommissionAdjustment);
				} else if (operation.equalsIgnoreCase("UPDATE")) {
					if (!getProcessAs().equalsIgnoreCase("1"))
						getPolicyAdjustmentsService().update(param, agentPolicyCommissionAdjustment);
					else
						getPolicyAdjustmentsService().updateRealTime(param, agentPolicyCommissionAdjustment);
				}
				FacesUtils.resetManagedBean("PolicyAdjustmentsBackingBean");
				setSuccessful(true);
				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				if (getPendingEventTrxObject() != null) {
					FacesUtils.addInfoMessage(errorUtil.getMessage("approv_remov"));
				}
			}
			
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "ERROR";
		}catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "ERROR";
		}catch (Exception e) {
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "ERROR";
		}
		return "SUCCESS";
	}

	private boolean validate() throws BusinessObjectException {
		boolean flag = true;
		boolean validForHierarchySearch = true;
				
		if(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getDurationInd() == null || agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getDurationInd()==0){
			FacesUtils.addErrorMessage("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataDurationInd",errorUtil.getMessage("non_numeric_duration"));
			flag = false;
		}
		if(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getDurationInd()>99){
			FacesUtils.addErrorMessage("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataDurationInd",errorUtil.getMessage("invalid_duration"));
			flag = false;
		}
		
		if(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getEffectiveDate() == null){
			FacesUtils.addErrorMessage("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTrxCommonAreaKeyEffectiveDate",errorUtil.getMessage("no_eff_dte"));
			flag = false;
		}else if(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getEffectiveDate().after(new Date())){
			FacesUtils.addErrorMessage("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTrxCommonAreaKeyEffectiveDate",errorUtil.getMessage("invalid_eff_dte"));
			flag = false;
		}
		
		if (getPendingEventTrxObject() == null)
			if (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getReasonCodeInd()
					.equalsIgnoreCase("AB")
					|| agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData()
							.getReasonCodeInd().equalsIgnoreCase("CI")) {
				if (!getCommCategoryInd().trim().equalsIgnoreCase("")) {
					FacesUtils.addErrorMessage("commCategoryInd", errorUtil.getMessage("invalid_cat"));
					flag = false;
				}
			} else {
				if (getCommCategoryInd().trim().equalsIgnoreCase("")) {
					FacesUtils.addErrorMessage("commCategoryInd", errorUtil.getMessage("no_cat"));
					flag = false;
				}
			}
	
		if(getProducerGroup().trim().equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("producerGroup",errorUtil.getMessage("no_prod_group"));
			flag = false;
		}
		if(getWritingAgentRoleCodeOptions().size()>1 && getWritingAgentRoleCode().trim().equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("writingAgentRoleCodeOptions",errorUtil.getMessage("no_prod_role"));
			flag = false;
		}
		
		if(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getWritingAgentId() == null || agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getWritingAgentId().trim().equals("")){
			FacesUtils.addErrorMessage("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataWritingAgentId",errorUtil.getMessage("no_wrt_prod"));
			flag = false;
			validForHierarchySearch = false;
		}
		if(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getWritingAgentProfile() == null || agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getWritingAgentProfile().trim().equals("")){
			FacesUtils.addErrorMessage("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataWritingAgentProfile",errorUtil.getMessage("no_wrt_prod_prof"));
			flag = false;
			validForHierarchySearch = false;
		}
		if(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getAgentId() == null || agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getAgentId().trim().equals("")){
			FacesUtils.addErrorMessage("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTrxCommonAreaKeyAgentId",errorUtil.getMessage("no_adj_prod"));
			flag = false;
			validForHierarchySearch = false;
		}
		if(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getAgentProfile() == null || agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getAgentProfile().trim().equals("")){
			FacesUtils.addErrorMessage("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTrxCommonAreaKeyAgentProfile",errorUtil.getMessage("no_adj_prod_prof"));
			flag = false;
			validForHierarchySearch = false;
		}
		
		if(getReportToStatementInd()==true && (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getReasonCodeInd().equalsIgnoreCase("CV") ||agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getReasonCodeInd().equalsIgnoreCase("AD"))){
			FacesUtils.addErrorMessage("reportToStatementInd",errorUtil.getMessage("invalid_report_statement"));
			flag = false;
		} 
		if(getAdjEarningsInd()==true && (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getReasonCodeInd().equalsIgnoreCase("CV") ||agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getReasonCodeInd().equalsIgnoreCase("AD"))){
			FacesUtils.addErrorMessage("adjEarningsInd",errorUtil.getMessage("invalid_adj_prod_earn"));
			flag = false;
		}
		if(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getCommAdjAmt() != null 
                && agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData()
                   .getCommAdjAmt().doubleValue() < 0){
                 FacesUtils.addErrorMessage("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataCommAdjAmt",
                                            errorUtil.getMessage("invalid_amount_negative"));
                 flag = false;
             }
		if(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getCommAdjAmt().intValue()==0.0){
			FacesUtils.addErrorMessage("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataCommAdjAmt",errorUtil.getMessage("no_amt"));
			flag = false;
		}
		if(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getDbCrInd() == null || agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getDbCrInd().trim().equals("")){
			FacesUtils.addErrorMessage("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataDbCrInd",errorUtil.getMessage("no_inc_dec"));
			flag = false;
		}

		if(validForHierarchySearch){
			if(!isPolicyHierarchySame())
				flag = false;	
		}
		
		return flag;
	}

	private void preSubmitHook() throws BusinessObjectException {
		String categoryInd = getCommCategoryInd();
		String eraServiceFeeCode = "";
		if(categoryInd==null || categoryInd.trim().equals(""))
		{
			categoryInd = " ";
			eraServiceFeeCode = " "; 
		}else if(categoryInd.equalsIgnoreCase("C1"))
		{
			categoryInd ="1";
			eraServiceFeeCode = " "; 

		}else if(categoryInd.equalsIgnoreCase("C2"))
		{
			categoryInd ="2";
			eraServiceFeeCode = " "; 

		}else if(categoryInd.equalsIgnoreCase("C3"))
		{
			categoryInd ="3";
			eraServiceFeeCode = " "; 

		}else if(categoryInd.equalsIgnoreCase("S1"))
		{
			categoryInd ="1";
			eraServiceFeeCode = "S";

		}else if(categoryInd.equalsIgnoreCase("S2"))
		{
			categoryInd ="2";
			eraServiceFeeCode = "S";

		}else if(categoryInd.equalsIgnoreCase("S3"))
		{
			categoryInd ="3";
			eraServiceFeeCode = "S";

		}else if(categoryInd.equalsIgnoreCase("E"))
		{
			categoryInd =" "; 
			eraServiceFeeCode = "E";
		}

		agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().setCommCategoryInd(categoryInd);
		agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().setEraServiceFeeCode(eraServiceFeeCode);


		if(getReversalCode()==true){
			agentPolicyCommissionAdjustment.setReversalCode("R");
		}else{
			agentPolicyCommissionAdjustment.setReversalCode(" ");
		}
		if(getJournalizationInd()==true){
			agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().setJournalizationInd("Y");
		}else{
			agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().setJournalizationInd("N");
		}
		if(getReportToStatementInd()==true){
			agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().setReportToStatementInd("Y");
		}else{
			agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().setReportToStatementInd("N");
		}
		if(getAdjEarningsInd()==true){
			agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().setAdjEarningsInd("Y");
		}else{
			agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().setAdjEarningsInd("N");
		}

		if(getProducerGroup()!=null){
			agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().setProducerGroup(getProducerGroup());
		}
		if(getWritingAgentRoleCode()!=null && getWritingAgentRoleCode().trim().length()>0){
			agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().setWritingAgentRoleCode(getWritingAgentRoleCode());
		}

		agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().setTrxCode("CPK");
		agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().setAgentId(DAOUtils.getJustifiedString(getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getAgentId(),10));
		agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().setWritingAgentId(DAOUtils.getJustifiedString(getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTransactionData().getWritingAgentId(),10));

		if(operation.equalsIgnoreCase("Add")){
			agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().setCompanyCde(companyCode);
			agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().setPolicyNumber(DAOUtils.getJustifiedString(policyNumber,15));
			agentPolicyCommissionAdjustment.setActionInd("A");
		}else{
			agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().setPolicyNumber(DAOUtils.getJustifiedString(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getPolicyNumber(),15));
			
			if(getErrorEventTrxObject()!=null)
				agentPolicyCommissionAdjustment.setRecordType("R");
			
			if(operation.equalsIgnoreCase("UPDATE")){
				agentPolicyCommissionAdjustment.setActionInd("R");
			}
		}
	}

	public void getEarnedCommissions() throws BusinessObjectException{
		String writingAgentId = agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getWritingAgentId();
		String adjustedAgentId = agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getAgentId();
		if(writingAgentId!=null && writingAgentId.trim().length()>0){
			AgentName writingAgentName = (AgentName)inquire(writingAgentId);
			if(writingAgentName!=null){
				if (StringUtils.hasText(writingAgentName.getCorporateName()))
					agentName = writingAgentName.getCorporateName();
				else
					agentName = checkNullName(writingAgentName.getNamePrefix()) + " " + checkNullName(writingAgentName.getFirstName()) + " " + checkNullName(null) + " "
							+ checkNullName(writingAgentName.getLastName()) + " " + checkNullName(writingAgentName.getNameSuffix());
			}
		}
		if(adjustedAgentId!=null && adjustedAgentId.trim().length()>0){
			AgentName adjustedAgentName = (AgentName)inquire(adjustedAgentId);
			if(adjustedAgentName!=null){
				if (StringUtils.hasText(adjustedAgentName.getCorporateName()))
					adjustedProducerName = adjustedAgentName.getCorporateName();
				else
					adjustedProducerName = checkNullName(adjustedAgentName.getNamePrefix()) + " " + checkNullName(adjustedAgentName.getFirstName()) + " "
							+ checkNullName(null) + " " + checkNullName(adjustedAgentName.getLastName()) + " " + checkNullName(adjustedAgentName.getNameSuffix());
			}
		}
		if(!isPolicyHierarchySame()){
			FacesUtils.addErrorMessage(errorUtil.getMessage("prod_diff_hier"));
		}
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, null);
		FacesContext.getCurrentInstance().renderResponse();
	}

	private AgentName inquire(String agnt) throws BusinessObjectException{
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		inquiryRequest.init(getUserContext());
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(agnt);
		AgentName agentName = null;
		try{
			agentName = (AgentName)((PolicyProducerChangeService)getService("policyProducerChangeService")).inquireAgentName(param,inquiryRequest);
		}catch(Exception e){
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return agentName;
	}

	private String checkNullName(String str){
		int i = 0;
		if(str == null || str.equals(""))
			return " ";
		while((i=str.indexOf(",")) != -1){
			str = str.substring(0,i);
		}
		return str;
	}

	public String processDelete()
	{	
		if(!operation.equalsIgnoreCase("UPDATE")){
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_trx_sel"));
			return "ERROR";
		}
		setOperation("DELETE");
		try 
		{
			agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().setPolicyNumber(DAOUtils.getJustifiedString(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getPolicyNumber(),15));
			
			if(getErrorEventTrxObject()!=null)
				agentPolicyCommissionAdjustment.setRecordType("R");
			
			agentPolicyCommissionAdjustment.setActionInd("D");
			
			ServiceParam param = buildServiceParam();
			getPolicyAdjustmentsService().update(param, agentPolicyCommissionAdjustment);
			
			setSuccessful(true);
			setFieldChangeInd(false);
			setProcessAs(SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction"));
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
			
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "ERROR";
		}catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "ERROR";
		}catch (Exception e) {
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "ERROR";
		}
		return "ADJUSTMENT";
	}


	public String processCancel()
	{
		if(super.isInitialized())
		{
			FacesUtils.resetManagedBean("PolicyAdjustmentsBackingBean");
		}
		return "ADJUSTMENT";
	}

	@Override
	public List<SelectItem> getWritingAgentRoleCodeOptions() {
		return producerRoleList;
	}

	@Override
	public List<SelectItem> getProducerGroupOptions() {
		Map<String,String> map = new HashMap<String, String>();
		if (producerGroupRecords!=null) {
				for(ProducerGroupRecordsProducerGroups rec : producerGroupRecords.getProducerGroupRecordsProducerGroups()) {
					map.put(rec.getProdGroupCode(), rec.getProdGroupCode());
				}
		}	
		map.put("","");
		producerGroupsList = SelectHelper.setUpSelectItem(map);
		return producerGroupsList;
	}

	@Override
	public boolean isDeleteRendered() {
		if(operation.equalsIgnoreCase("UPDATE")){
			return true;
		}else{
			return false;
		} 
	}
	/**
	 * Build list of choices for agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataDbCrInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataDbCrIndOptions()
	{
		List<SelectItem> items = SelectHelper.setUpSelectItem(getUserContext(), getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTransactionData(), "dbCrInd", getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTransactionData().getDbCrInd());
		if(items!=null && items.size()== 2)
		Collections.swap(items, 0, 1);
		return items;
	}
	

}
