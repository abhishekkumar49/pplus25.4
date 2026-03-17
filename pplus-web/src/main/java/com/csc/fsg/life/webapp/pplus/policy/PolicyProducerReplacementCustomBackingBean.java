package com.csc.fsg.life.webapp.pplus.policy;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.copyobject.InquiryRequestCopyObject;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.AgentChangeTransaction;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissions;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionsAcrArea;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordsPolicyHierarchy;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecords;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecordsErrorDataArea;
import com.csc.fsg.life.pplus.policy.copyobject.AgentChangeTransactionCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.AgentCommissionsCopyObject;
import com.csc.fsg.life.pplus.producer.bo.AgentName;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: T0202, PPLUS-2537, ENH1273, PPLUS-3744, PPLUS-3694, PPLUS-3692,PPLUS-2599, ENH1292, PPLUSDEV-6074, PPLUSDEV-6391, PPLUSDEV-6924,
 * 					PPLUSDEV-6978 */

public class PolicyProducerReplacementCustomBackingBean extends
PolicyProducerReplacementBackingBean {

	private FacesErrorUtil errorUtil = null;
	
	private AgentCommissions filteredAgentComm;
	
	private PolicyProducerBackingBean policyProducerBackingBean ;
	public PolicyProducerBackingBean getPolicyProducerBackingBean() { return policyProducerBackingBean; }
	public void setPolicyProducerBackingBean(PolicyProducerBackingBean policyProdBackingBean) { policyProducerBackingBean = policyProdBackingBean; }

	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	private Object historyTrxObject;
	
	public Object getPendingEventTrxObject() { return pendingEventTrxObject; }
	public Object getErrorEventTrxObject() { return errorEventTrxObject; }
	public Object getHistoryTrxObject() { return historyTrxObject; }
	
	public void setPendingEventTrxObject(Object trxObj) { pendingEventTrxObject = trxObj; }
	public void setErrorEventTrxObject(Object trxObj) { errorEventTrxObject = trxObj; }
	public void setHistoryTrxObject(Object trxObj) { historyTrxObject = trxObj; }
	
	private static final String CONTINUE_SUBMIT = "CS";
	private static final String DISPLAY_ERRORS_AND_SUBMIT = "DS";
	private static final String DISPLAY_ERRORS_AND_CANCEL = "DC";
		
			
	/**
	 * 
	 */
	public PolicyProducerReplacementCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyProducerReplacementCustom");
	}


	@Override
	public void init() throws BusinessException {
		
		if(isInitialized()) {
			return ;
		}
		
		super.init();
		validationWarningErrorRecords = (ValidationWarningErrorRecords)getBean("validationWarningErrorRecords");
		validationWarningErrorRecords.init(getUserContext());
		PPlusUserContext context = (PPlusUserContext)getUserContext();
		if(context!=null){
		PolicyCommission polComm = context.getCurrentPolicy();
		setArchiveDate(polComm.getArchiveDate());
		}
		//if(agentChangeTransaction == null){
			if(getPendingEventTrxObject() != null || getErrorEventTrxObject() != null || getHistoryTrxObject() != null)
			{	
				setOperation("UPDATE");
				if(getErrorEventTrxObject() != null)					 
						agentChangeTransaction = (AgentChangeTransaction) getErrorEventTrxObject();
					else if(getPendingEventTrxObject() != null)
						agentChangeTransaction = (AgentChangeTransaction) getPendingEventTrxObject();
				  
					else
					{
						agentChangeTransaction = (AgentChangeTransaction) getHistoryTrxObject();
						setRequestedFromHistory(true);
					}
					setOperation("UPDATE");
					setOriginationDate(agentChangeTransaction.getProcessDate());
					if(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getLevel1AgentRoleCode() == null){
						setLevel1AgentRoleCode("");
					}else{
						setLevel1AgentRoleCode(SelectHelper.getDisplayValue(context, "RoleCode", agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getLevel1AgentRoleCode()));
					}
					getProfile();
					AgentName agentName = getAgentName(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getOldAgentId());
					if(agentName.getCorporateName()!=null && !agentName.getCorporateName().isEmpty()){
						setOldAgentName(agentName.getCorporateName());
					}else{
						setOldAgentName(agentName.getFirstName()+" "+agentName.getLastName());
					}
					
					

			}else{
				if(context!=null){
					PolicyHierarchyRecordsPolicyHierarchy hierarchyRecord = policyProducerBackingBean.getPolicyHierarchyRecordsPolicyHierarchySelectedObject();
					loadDefaultDetailValues();
					setOperation("ADD");
					if(hierarchyRecord!=null){
						setBOValues(hierarchyRecord.getPolicyNumber(),getUserContext().getCompanyCode(),
								hierarchyRecord.getAgentId(),hierarchyRecord.getProducerGroupCode(),hierarchyRecord.getLevel1AgentRoleCode(),
								hierarchyRecord.getAgentProfile(),hierarchyRecord.getHierarchyLevel());
								if(hierarchyRecord.getLevel1AgentRoleCode() == null){
									setLevel1AgentRoleCode("");
								}else{
									setLevel1AgentRoleCode(SelectHelper.getDisplayValue(context, "RoleCode", hierarchyRecord.getLevel1AgentRoleCode()));
								}
					}
				}
			}
	}


	private void setBOValues(String policyNumber,String company,String producerId, String group,String role,String profile,String level) throws BusinessObjectException {

		// Page view
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setProducerGroupCode(group);
		if(role == null){
			setLevel1AgentRoleCode("");
		}
		agentChangeTransaction.setOriginatorCode(getUserContext().getUserId());
		agentChangeTransaction.setReversalFileCode(Long.parseLong("00"));
		setOriginationDate(new Date());
		agentChangeTransaction.setReversalCode("");
		AgentName agentName = getAgentName(producerId);
		if(agentName.getSexCode().equalsIgnoreCase("E")){
			setOldAgentName(agentName.getCorporateName());
		}else{
			setOldAgentName(agentName.getFirstName()+" "+agentName.getLastName());
		}
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setOldAgentId(DAOUtils.getJustifiedString(producerId,10));
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setOldAgentProfile(profile);
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setOldAgentHierarchyLevel(Long.parseLong(level));
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setOldAgentRoleCode(role);
		//Rest of the data fields
		
		agentChangeTransaction.setTrxCode("CPH");
		agentChangeTransaction.setCompanyCode(company);
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setHierarchyReplacementInd("N");
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setCompanyCode(company);
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setPolicyNumber(DAOUtils.getJustifiedString(policyNumber,15));
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setLevel1AgentId(DAOUtils.getJustifiedString(policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentId(),10));
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setLevel1AgentProfile(policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentProfile());
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setLevel1AgentRoleCode(policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentRoleCode());
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setHierarchyLevel(Long.parseLong(level));
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setAgentId(DAOUtils.getJustifiedString(producerId,10));
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setAgentProfile(profile);
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentRoleCode(role);
	}

	public String getProfile() throws BusinessObjectException{
		boolean isNewAgentIdValid = true;
		String newAgentId = agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId();
		
		if(newAgentId.trim().equals("")){
			FacesUtils.addErrorMessage("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentId", errorUtil.getMessage("newAgentId_empty_error"));
			isNewAgentIdValid = false;
		}		
		Date effDate = null;
		Date termDate = new Date();
		try{
			termDate = DateHelper.parseDate9s("99999999", "yyyyMMdd");
		}catch (java.text.ParseException e) {
			e.printStackTrace();
		}
		if(agentChangeTransaction.getEffectiveDate()!=null){
			effDate = agentChangeTransaction.getEffectiveDate();
		}

		if(isNewAgentIdValid)
		{	
			AgentName newAgentName = getAgentName(newAgentId);
			if(newAgentName==null){
				return "ProducerReplacement";
			}
			if(newAgentName!=null){
				if(newAgentName.getSexCode()!=null && newAgentName.getSexCode().equalsIgnoreCase("E")){
					setNewAgentName(newAgentName.getCorporateName());
				}else{
					setNewAgentName(newAgentName.getFirstName()+ " "+newAgentName.getLastName());
				}
			}
			doInquiry(getUserContext().getCompanyCode(), newAgentId);
			if(effDate == null){
				filteredAgentComm = agentCommissions;
			}else{
				filteredAgentComm = new AgentCommissionsCopyObject();
				filteredAgentComm.init(getUserContext());
				Iterator<AgentCommissionsAcrArea> iterator = agentCommissions.getAgentCommissionsAcrArea().iterator();
				while(iterator.hasNext()){
					AgentCommissionsAcrArea agntComm = iterator.next();
					if(agntComm.getEffectiveDate()!= null && (agntComm.getEffectiveDate().equals(effDate)|| agntComm.getEffectiveDate().before(effDate))){
						if(agntComm.getTerminationDate() == null || agntComm.getTerminationDate().equals(termDate) || agntComm.getTerminationDate().after(effDate)){
							filteredAgentComm.getAgentCommissionsAcrArea().add(agntComm);
						}
					}
				}
			}
		}
		if(filteredAgentComm==null)
			filteredAgentComm = new AgentCommissionsCopyObject();					
		setAgentCommissionsAcrAreaSelectedRows("");
		return "ProducerReplacement";
	}


	private AgentName getAgentName(String agnt) throws BusinessObjectException{
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = new InquiryRequestCopyObject();
		inquiryRequest.init(getUserContext());
		inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
		inquiryRequest.setAgentId(agnt);
		AgentName agentName = null;
		try{
			agentName = (AgentName)getPolicyProducerReplacementService().inquireAgentName(param, inquiryRequest);
		}catch(BusinessException e){
			FacesUtils.addErrorMessages(e);
		}
		return agentName;
	}

	/**
	 * 
	 * @param companyCode
	 * @param agentId
	 * @return
	 * @throws BusinessObjectException
	 */
	private String doInquiry(String companyCode,String agentId) throws BusinessObjectException{
		ServiceParam param = buildServiceParam();
		try{
			InquiryRequest inquiryRequest = new InquiryRequestCopyObject();
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId,10));
			agentCommissions = (AgentCommissions)getPolicyProducerReplacementService().inquire(param, inquiryRequest);
		}catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "ERROR";
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "ERROR";
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "ERROR";
		}finally{
			loadDefaultDetailValues();
		}
		return "SUCCESS";
	}

	private void loadDefaultDetailValues() throws BusinessObjectException {
		if(agentCommissions == null){
			agentCommissions = new AgentCommissionsCopyObject();
			agentCommissions.init(getUserContext());
		}
		if(agentChangeTransaction == null){
			agentChangeTransaction = new AgentChangeTransactionCopyObject();
			agentChangeTransaction.init(getUserContext());
		}
		if(filteredAgentComm == null){
			filteredAgentComm = new AgentCommissionsCopyObject();
			filteredAgentComm.init(getUserContext());
		}
	}
	/**
	 * 
	 * @param event
	 * @throws BusinessObjectException 
	 * @throws ServiceManagerException
	 * @throws BusinessException
	 */
	public void agentCommissionsAcrAreaSelectedRowChanged(ValueChangeEvent event) throws BusinessObjectException 
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if(getAgentCommissionsAcrAreaSelectedObject()!=null){
			AgentCommissionsAcrArea selectedAgent = getAgentCommissionsAcrAreaSelectedObject();
			agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentProfile(selectedAgent.getAgentProfile());
			agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentHierarchyLevel(selectedAgent.getHierarchyLevel());
		}
		else{
			agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentProfile("");
			agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentHierarchyLevel(0L);
			setNewAgentName("");
			setAgentCommissionsAcrAreaSelectedRows("");
		}
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"ProducerReplacement");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Returns the JSF UI component for the ValidationWarningErrorRecordsErrorDataArea table.
	 * @return the JSF UI component for the ValidationWarningErrorRecordsErrorDataArea table.
	 */
	@Override
	public CustomHtmlDataTable getValidationWarningErrorRecordsErrorDataAreaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("validationWarningErrorRecordsModalDialogForm:ValidationWarningErrorRecordsErrorDataArea"); 
	}
	
	public String submitModalDialog() throws BusinessObjectException {
		if (isValidationErrorsWarningMessageDialogVisible) {
			isValidationErrorsWarningMessageDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			
			if (validationErrorsSelectedAction.equals("CONT")) {
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			} else if (validationErrorsSelectedAction.equals("ECAN")) {
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_CANCEL;
				isValidationWarningErrorRecordsDialogVisible = true;
			} else if (validationErrorsSelectedAction.equals("ECON")) {
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_SUBMIT;
				isValidationWarningErrorRecordsDialogVisible = true;
			}
		}else if (isValidationErrorsWarningMessageRealTimeDialogVisible) {
			isValidationErrorsWarningMessageRealTimeDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			
			if (validationErrorsSelectedAction.equals("CONT")) {
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			} else if (validationErrorsSelectedAction.equals("ECAN")) {
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_CANCEL;
				isValidationWarningErrorRecordsDialogVisible = true;
			} else if (validationErrorsSelectedAction.equals("ECON")) {
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_SUBMIT;
				isValidationWarningErrorRecordsDialogVisible = true;
			}
		} else if (isValidationErrorsMessageDialogVisible) {
			isValidationErrorsMessageDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			validationErrorsProcessAction = DISPLAY_ERRORS_AND_CANCEL;
			isValidationWarningErrorRecordsDialogVisible = true;
		} else if (isValidationErrorsMessageForRealTimeDialogVisible) {
			isValidationErrorsMessageForRealTimeDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");

			if (validationErrorsSelectedAction.equals("CONT")) {
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			} else if (validationErrorsSelectedAction.equals("ECAN")) {
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_CANCEL;
				isValidationWarningErrorRecordsDialogVisible = true;
			} else if (validationErrorsSelectedAction.equals("ECON")) {
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_SUBMIT;
				isValidationWarningErrorRecordsDialogVisible = true;
			}
		} 
		else if (isValidationWarningErrorRecordsDialogVisible) {
			isValidationWarningErrorRecordsDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			
			if (validationErrorsProcessAction.equals(DISPLAY_ERRORS_AND_SUBMIT))
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			else 
				validationErrorsProcessAction = null;
			
		}
		return "success";
	}

	public String cancelModalDialog() {
		if (isValidationErrorsWarningMessageDialogVisible) {
			isValidationErrorsWarningMessageDialogVisible = false;
		} else if (isValidationErrorsWarningMessageRealTimeDialogVisible) {
			isValidationErrorsWarningMessageRealTimeDialogVisible = false;
		} else if (isValidationErrorsMessageDialogVisible) {
			isValidationErrorsMessageDialogVisible = false;
		} else if (isValidationErrorsMessageForRealTimeDialogVisible) {
			isValidationErrorsMessageForRealTimeDialogVisible = false;
		} else if (isValidationWarningErrorRecordsDialogVisible) {
			isValidationWarningErrorRecordsDialogVisible = false;
			if (validationErrorsProcessAction.equals(DISPLAY_ERRORS_AND_SUBMIT))
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			else 
				validationErrorsProcessAction = null;
		}
		return "success";
	}

	/**
	 * Method called to process the Submit button click event
	 * @return 
	 * @throws BusinessException 
	 */
	public String processSubmit(){
		ServiceParam param = buildServiceParam();
		try {
			if (getRequestedFromHistory()) {
				if (getReversalCode()) {
					agentChangeTransaction.setActionInd("A");
					agentChangeTransaction.setReversalCode("R");
					
					if (getProcessAs().equalsIgnoreCase("1")){
						getPolicyProducerReplacementService().updateR(param, agentChangeTransaction);
					} else if(getProcessAs().equalsIgnoreCase("2")){
						getPolicyProducerReplacementService().update(param, agentChangeTransaction);
					}else if(getProcessAs().equalsIgnoreCase("3")){
						getPolicyProducerReplacementService().update(param, agentChangeTransaction);
					}
										
					FacesUtils.addInfoMessage("Reversal Processed");
				} else
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal Not Processed"));

				return "POLHISTORY";
			}
			
			boolean isValidate = false;
			if (validationErrorsProcessAction == null || validationErrorsProcessAction.equals("")) {
				preSubmitHook();
				isValidate = validate();
				if (!isValidate) {
					return "ERROR";
				}
			}
			
			if (isValidate || (validationErrorsProcessAction != null && validationErrorsProcessAction.equalsIgnoreCase(CONTINUE_SUBMIT))) {
				
				if (validationErrorsProcessAction != null && validationErrorsProcessAction.equalsIgnoreCase(CONTINUE_SUBMIT)) {
					agentChangeTransaction.setProcessInd("Y");
				} else if (isValidate) {
					agentChangeTransaction.setProcessInd("N");
				}
				
				if (operation.equalsIgnoreCase("ADD")) {
					if (getProcessAs().equalsIgnoreCase("1"))
						validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyProducerReplacementService()
								.addR(param, agentChangeTransaction);
					else
						validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyProducerReplacementService()
								.add(param, agentChangeTransaction);

				} else if (operation.equalsIgnoreCase("UPDATE")) {
					if (getProcessAs().equalsIgnoreCase("1"))
						validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyProducerReplacementService()
								.updateR(param, agentChangeTransaction);
					else
						validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyProducerReplacementService()
								.update(param, agentChangeTransaction);
				}
				
				if (validationWarningErrorRecords == null
						|| validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea() == null
						|| validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea().size() == 0) {
					
					setSuccessful(true);
					setFieldChangeInd(false);
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					if (getPendingEventTrxObject() != null) {
						FacesUtils.addInfoMessage(errorUtil.getMessage("approv_remov"));
					}
				} else if (validationWarningErrorRecords != null
						&& validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea() != null
						&& validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea().size() > 0) {
					
					getValidationWarningErrorRecordsErrorDataAreaTableComponent().setFirst(0);
					if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("W")
							&& getProcessAs().equalsIgnoreCase("2")) {
						validationErrorsSelectedAction = "CONT"; // Set Default
																	// Action
						isValidationErrorsWarningMessageDialogVisible = true;
					} else if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("W")
							&& getProcessAs().equalsIgnoreCase("1")) {
						validationErrorsSelectedAction = "CONT"; // Set Default
																	// Action
						isValidationErrorsWarningMessageRealTimeDialogVisible = true;
					} else if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("E")) {
						if (getProcessAs().equalsIgnoreCase("1")) {
							validationErrorsSelectedAction = "CONT";
							isValidationErrorsMessageForRealTimeDialogVisible = true;
						} else {
							isValidationErrorsMessageDialogVisible = true;
						}
					}
				}
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
		}
		validationErrorsProcessAction = null;
		if (validationWarningErrorRecords == null) {
			validationWarningErrorRecords = (ValidationWarningErrorRecords) getBean("validationWarningErrorRecords");
			try {
				validationWarningErrorRecords.init(getUserContext());
			} catch (BusinessObjectException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
			}
		}
		return "SUCCESS";
	}
	
	/**
	 * Method called to process the Delete button click event
	 * @return 
	 * @throws BusinessException 
	 */
	public String processDelete(){
		// delegate to business service for add processing
		try {
			setAfterDeleteInd(false);
			ServiceParam param = buildServiceParam();
			if(getPendingEventTrxObject() != null)
				agentChangeTransaction = (AgentChangeTransaction)getPendingEventTrxObject();
			else if (getErrorEventTrxObject() != null) {
				agentChangeTransaction = (AgentChangeTransaction)getErrorEventTrxObject();
				agentChangeTransaction.setRecordType("R");
			}
			agentChangeTransaction.setActionInd("D");
			if(agentChangeTransaction!=null && agentChangeTransaction.getOriginatorCode().equalsIgnoreCase("CPM")){
				FacesUtils.addErrorMessage(errorUtil.getMessage("CA13"));
				return "failure";
			}
			getPolicyProducerReplacementService().update(param, agentChangeTransaction);
			
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			setProcessAs(SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction"));
			if(agentChangeTransaction.getActionInd().equalsIgnoreCase("D"))
				setAfterDeleteInd(true);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
	        saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
	        saveMessages();
			return "failure";
		}
		
		return "ProducerReplacement";
	}



	private boolean validate() throws BusinessObjectException {
		boolean isValid = true;

		Date effDate = agentChangeTransaction.getEffectiveDate();
		if(effDate == null){
			FacesUtils.addErrorMessage("mainform:agentChangeTransactionEffectiveDate",errorUtil.getMessage("effectiveDate_empty_error"));
			isValid = false;
		}
		
		if(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentProfile()==null || agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentProfile().trim().equals("")){
			isValid = false;
			FacesUtils.addErrorMessage("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentProfile", errorUtil.getMessage("no_prod_prof"));
		}
		
		if(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId()==null || agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId().trim().equals("")){
			isValid = false;
			FacesUtils.addErrorMessage("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentId", errorUtil.getMessage("no_prod_id"));
		}
		
		if(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentProfile()!=null && agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId()!=null){
			{
				if(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getOldAgentProfile().equalsIgnoreCase(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentProfile()) && agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getOldAgentId().trim().equalsIgnoreCase(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId()))
				{
					isValid = false;
					FacesUtils.addErrorMessage("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentProfile", errorUtil.getMessage("same_prod_prof"));
				}
			}
		}
		
		if(getAgentChangeTransaction().getAgentChangeTransactionTransactionInformation().getNewAgentHierarchyLevel()== null || getAgentChangeTransaction().getAgentChangeTransactionTransactionInformation().getNewAgentHierarchyLevel()== 0){
			isValid = false;
			FacesUtils.addErrorMessage("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentHierarchyLevel", errorUtil.getMessage("no_prod_lvl"));
		} 
		
		if(agentChangeTransaction!=null && agentChangeTransaction.getOriginatorCode().equalsIgnoreCase("CPM")){
			FacesUtils.addErrorMessage(errorUtil.getMessage("CA13"));
			isValid = false;
		}
		return isValid;
	}
	
	private void preSubmitHook() throws BusinessObjectException {

		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentId(DAOUtils.getJustifiedString(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId(),10));
		if (getReversalCode()) {
			agentChangeTransaction.setReversalCode("R");
		} else {
			agentChangeTransaction.setReversalCode("");
		}
		if (operation.equalsIgnoreCase("ADD")) {
			agentChangeTransaction.setActionInd("A");
		} else if (operation.equalsIgnoreCase("UPDATE")) {
			agentChangeTransaction.setActionInd("R");
			if (getErrorEventTrxObject() != null) {
				agentChangeTransaction.setRecordType("R");
			}
		}
	}
	
	/**
	 * Cancel button click event
	 * @return
	 */
	public String processCancel()
	{
		try {
			agentChangeTransaction.setEffectiveDate(null);
			agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentId("");
			setNewAgentName("");
			agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentProfile("");
			agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentHierarchyLevel(0L);
			agentCommissions.getAgentCommissionsAcrArea().clear();
		} catch (BusinessObjectException e) {
			e.printStackTrace();
			}
		return "ProducerReplacement";
	}
	
	@Override
	public AgentCommissions getAgentCommissions() {
		try{
			if(filteredAgentComm==null)
				filteredAgentComm=new AgentCommissionsCopyObject();
			}catch(CopyObjectException e){}
		
		return filteredAgentComm;
			
	}
	
	@Override
	public String generateExcelFileToExportValidationWarningErrorRecordsErrorDataAreaData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("ValidationWarningError");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "CPH_WarningError Data.xlsx");
			workbook.write(os);
			os.flush();
			os.close();
			FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "success";
	}

	/**
	 * Add columns in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum
	 *            row number in which columns need to be added.
	 */
	private void addColumnsInExcelSheet(Sheet sheet, int rowNum) {
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("Producer Group");
		columnNames.add("Level 1 Role");
		columnNames.add("Level 1 Producer");
		columnNames.add("Level 1 Profile");
		columnNames.add("Producer ID");
		columnNames.add("Profile");
		columnNames.add("Level");
		columnNames.add("Error Code");
		columnNames.add("Error Message");
		columnNames.add("State");
		columnNames.add("Validation Date");
		columnNames.add("Lic LOA");
		columnNames.add("Appt LOA");
		columnNames.add("County Code");
		columnNames.add("Finra Series Code");
		columnNames.add("Product Training");
		columnNames.add("Company Code");
		columnNames.add("Policy Number");

		Cell cell = null;
		Row row = sheet.createRow(rowNum++);
		for (int i = 0; i < columnNames.size(); i++) {
			cell = row.createCell(i);
			cell.setCellValue(columnNames.get(i));
		}
	}

	/**
	 * Add rows in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum
	 *            Starting index of row from which all rows need to be added.
	 */
	private void addRowsInExcelSheet(Sheet sheet, int rowNum) {

		List<ValidationWarningErrorRecordsErrorDataArea> validationWarnningErrorList = validationWarningErrorRecords
				.getValidationWarningErrorRecordsErrorDataArea();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < validationWarnningErrorList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getProducerGroup());
			
			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "RoleCode",
					validationWarnningErrorList.get(i).getLevel1AgentRoleCd()));

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getLevel1AgentId());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getLevel1AgentProfile());

			cell = row.createCell(colNum++);
			cell.setCellValue(
					((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i)).getAgentId());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getAgentProfile());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getHierarchyLevel());

			cell = row.createCell(colNum++);
			cell.setCellValue(
					((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i)).getErrorCode());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getErrorDescription());

			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "LicenseStateCode",
					validationWarnningErrorList.get(i).getStateCode()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellValue(DateHelper.toFormattedString(validationWarnningErrorList.get(i).getValidationDate()));

			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "LobCode", validationWarnningErrorList.get(i).getLicenseLoa())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "LobCode", validationWarnningErrorList.get(i).getApptLoa())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "IssueCounty",
					validationWarnningErrorList.get(i).getCountyCode()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getFinraSeriesCode());

			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "ProductTraining",
					validationWarnningErrorList.get(i).getProductTraining()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellValue(
					((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i)).getCompanyCode());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getPolicyNumber());
		}
	}
}
